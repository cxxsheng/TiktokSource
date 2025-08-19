package com.ss.android.ugc.aweme.lancet.webview;

import android.content.Context;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class WebSettingsLancet {
    public static String getDefaultUserAgent(Context context) {
        if (EnableWebUserAgentOpt.enable() && !WebSettingsUserAgentOptHelper.fetchDefaultUserAgentDirect()) {
            return WebSettingsUserAgentOptHelper.getDefaultUserAgent(context, false);
        }
        return (String) Origin.call();
    }
}
