package com.tt.miniapp.kernel;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SwitcherReporter {
    public static final SwitcherReporter INSTANCE = new SwitcherReporter();

    public final void reportTTWebNotReady(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpLogger.i("SwitcherReporter", "reportTTWebNotReady");
        Event.builder("mp_ttwebview_trigger", appContext, null, null).flush();
    }

    public final void reportToastShow(MiniAppContext miniAppContext) {
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportToastShow ");
        if (miniAppContext == null) {
            z = false;
        }
        sb.append(z);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SwitcherReporter", objArr);
        Event.builder("mp_ttwebview_toast_show", miniAppContext, null, null).flush();
    }

    public final void reportPopupShow(MiniAppContext miniAppContext, String fromPath) {
        Intrinsics.checkNotNullParameter(fromPath, "fromPath");
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportPopupShow ");
        if (miniAppContext == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(fromPath);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SwitcherReporter", objArr);
        Event.Builder builder = Event.builder("mp_ttwebview_popup_show", miniAppContext, null, null);
        builder.kv("from_path", fromPath);
        builder.flush();
    }

    public final void reportToastClick(MiniAppContext miniAppContext, String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportToastClick ");
        if (miniAppContext == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(clickPosition);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SwitcherReporter", objArr);
        Event.Builder builder = Event.builder("mp_ttwebview_toast_click", miniAppContext, null, null);
        builder.kv("click_position", clickPosition);
        builder.flush();
    }

    public final void reportPopupClick(MiniAppContext miniAppContext, String clickPosition, String fromPath) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(fromPath, "fromPath");
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportPopupClick ");
        if (miniAppContext == null) {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(clickPosition);
        sb.append(", ");
        sb.append(fromPath);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SwitcherReporter", objArr);
        Event.Builder builder = Event.builder("mp_ttwebview_popup_click", miniAppContext, null, null);
        builder.kv("click_position", clickPosition);
        builder.kv("from_path", fromPath);
        builder.flush();
    }

    public final void reportTTWebViewResult(BdpAppContext appContext, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportTTwebViewResult: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(str);
        BdpLogger.i("SwitcherReporter", StringBuilderCache.release(sb));
        Event.Builder builder = Event.builder("mp_ttwebview_result", appContext, null, null);
        builder.kv("result", Integer.valueOf(i));
        builder.kv("error_code", Integer.valueOf(i2));
        builder.kv("error_msg", str);
        builder.flush();
    }
}
