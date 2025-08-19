package com.bytedance.ies.xbridge.system.idl_bridge;

import X.AbstractC1499330p0i;
import X.C1500380p2P;
import X.InterfaceC1499340p0j;
import X.InterfaceC1499390p0o;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public final class XVibrateMethod extends AbstractC1499330p0i {
    public final String d = "XVibrateMethod";

    public enum VibrationStyle {
        LIGHT(50),
        MEDIUM(125),
        HEAVY(255),
        UNKNOWN(0);

        public static final C1500380p2P Companion = new Object() { // from class: X.0p2P
        };
        public final int amplitude;

        public final int getAmplitude() {
            return this.amplitude;
        }

        VibrationStyle(int i) {
            this.amplitude = i;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        VibrationStyle vibrationStyleValueOf;
        Long lValueOf;
        VibrationEffect vibrationEffectCreateOneShot;
        InterfaceC1499390p0o params = (InterfaceC1499390p0o) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            ALog.i(this.d, "Context is null");
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context is null.", null, 4, null);
            return;
        }
        try {
            C1500380p2P c1500380p2P = VibrationStyle.Companion;
            String style = params.getStyle();
            c1500380p2P.getClass();
            if (style != null) {
                try {
                    String upperCase = style.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    vibrationStyleValueOf = VibrationStyle.valueOf(upperCase);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xb.sys3.idl2.xvi1", "gvib2stybna", "java/lang/Exception", ProfileManager.VERSION);
                    vibrationStyleValueOf = VibrationStyle.UNKNOWN;
                }
            } else {
                vibrationStyleValueOf = VibrationStyle.UNKNOWN;
            }
            if (vibrationStyleValueOf == VibrationStyle.UNKNOWN) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Illegal style", null, 4, null);
                return;
            }
            int amplitude = vibrationStyleValueOf.getAmplitude();
            Number duration = params.getDuration();
            if (duration != null) {
                lValueOf = Long.valueOf(duration.longValue());
            } else {
                lValueOf = null;
            }
            Object systemService = context.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator vibrator = (Vibrator) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                if (lValueOf == null) {
                    vibrationEffectCreateOneShot = null;
                } else {
                    vibrationEffectCreateOneShot = VibrationEffect.createOneShot(lValueOf.longValue(), amplitude);
                }
                vibrator.vibrate(vibrationEffectCreateOneShot, (AudioAttributes) null);
            } else if (lValueOf != null) {
                vibrator.vibrate(lValueOf.longValue());
            }
            ALog.i(this.d, "Vibrate success");
            callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1499340p0j.class)), "vibrate execute success.");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.sys3.idl2.xvi", "h", "java/lang/Exception", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Can not get vibrate service.", null, 4, null);
            ALog.e(this.d, e2);
        }
    }
}
