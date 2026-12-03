package com.android.incallui

import com.duc1607.bb10dialer.telecom.CallService

/**
 * The component Telecom binds for the in-call UI.
 *
 * It exists under this package/class name because this ROM's Telecom (MediaTek build) builds the
 * component as `<default dialer package>/com.android.incallui.InCallServiceImpl` instead of asking
 * the PackageManager for the service that handles `android.telecom.InCallService`. Anything else and
 * the bind is skipped without an error the user can see, leaving a call running with no screen.
 *
 * All behaviour lives in [CallService]; this is only the name Telecom looks for.
 */
class InCallServiceImpl : CallService()
