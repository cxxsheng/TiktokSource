package com.bytedance.ies.xbridge.ui.idl;

import X.AbstractC1499070p0I;
import X.C1499130p0O;
import X.C1499270p0c;
import X.C851730XMq;
import X.InterfaceC1499080p0J;
import X.InterfaceC1499100p0L;
import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public final class XConfigureStatusBarMethod extends AbstractC1499070p0I {

    public enum StatusBarStyle {
        DARK("dark"),
        LIGHT("light"),
        UNKNOWN(null);

        public static final C1499130p0O Companion = new Object() { // from class: X.0p0O
        };
        public final String style;

        public final String getStyle() {
            return this.style;
        }

        StatusBarStyle(String str) {
            this.style = str;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void handle(InterfaceC1499100p0L params, CompletionBlock<InterfaceC1499080p0J> callback, XBridgePlatformType type) {
        StatusBarStyle statusBarStyleValueOf;
        Window window;
        boolean z;
        Window window2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        String style = params.getStyle();
        Boolean visible = params.getVisible();
        try {
            StatusBarStyle.Companion.getClass();
            if (style != null) {
                try {
                    String upperCase = style.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    statusBarStyleValueOf = StatusBarStyle.valueOf(upperCase);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.ui.idl3.xco1", "gstybna", "java/lang/Throwable", ProfileManager.VERSION);
                    statusBarStyleValueOf = StatusBarStyle.UNKNOWN;
                }
            } else {
                statusBarStyleValueOf = StatusBarStyle.UNKNOWN;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.ui.idl3.XConfigureStatusBarMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle: ");
            sb.append(e.getMessage());
            C1499270p0c.LIZ(StringBuilderCache.release(sb));
        }
        if (statusBarStyleValueOf == StatusBarStyle.UNKNOWN) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "StatusBar style can only be dark or light", null, 4, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handle: style = ");
        sb2.append(style);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb2));
        if (activityLIZ == null) {
            window = null;
        } else {
            window = activityLIZ.getWindow();
        }
        if (statusBarStyleValueOf == StatusBarStyle.DARK) {
            z = true;
        } else {
            z = false;
        }
        C851730XMq.LJ(activityLIZ, window, z);
        Intrinsics.checkNotNull(visible);
        if (visible.booleanValue()) {
            if (activityLIZ != null && (window2 = activityLIZ.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 1024);
            }
        } else {
            C851730XMq.LIZIZ(activityLIZ);
        }
        String backgroundColor = params.getBackgroundColor();
        if (activityLIZ != null && backgroundColor != null && backgroundColor.length() != 0) {
            C851730XMq.LIZLLL(activityLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C851730XMq.LIZJ(backgroundColor)));
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1499080p0J.class)), null, 2, null);
    }
}
