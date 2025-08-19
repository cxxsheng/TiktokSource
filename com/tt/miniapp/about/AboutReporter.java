package com.tt.miniapp.about;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;

/* loaded from: classes4.dex */
public final class AboutReporter {
    public static final AboutReporter INSTANCE = new AboutReporter();

    public final void reportAboutClick(BdpAppContext bdpAppContext, String str) {
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportAboutClick ");
        if (bdpAppContext == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("AboutReporter", objArr);
        Event.Builder builder = Event.builder("mp_about_subject_info_click", bdpAppContext, null, null);
        builder.kv("subject_name", str);
        builder.flush();
    }

    public final void reportMerchantClick(BdpAppContext bdpAppContext, String str, String str2) {
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportMerchantClick ");
        if (bdpAppContext == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("AboutReporter", objArr);
        Event.Builder builder = Event.builder("mp_about_authorized_serv_click", bdpAppContext, null, null);
        builder.kv("subject_name", str);
        builder.kv("authorized_serv_name", str2);
        builder.flush();
    }
}
