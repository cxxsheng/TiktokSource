package com.bytedance.sdk.xbridge.cn.system;

import X.AbstractC1499360p0l;
import X.C1500390p2Q;
import X.InterfaceC1499370p0m;
import X.InterfaceC1499400p0p;
import android.app.Activity;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public final class XVibrateMethod extends AbstractC1499360p0l {

    public enum VibrationStyle {
        LIGHT(50),
        MEDIUM(125),
        HEAVY(255),
        UNKNOWN(0);

        public static final C1500390p2Q Companion = new Object() { // from class: X.0p2Q
        };
        public final int amplitude;

        public final int getAmplitude() {
            return this.amplitude;
        }

        VibrationStyle(int i) {
            this.amplitude = i;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        VibrationStyle vibrationStyleValueOf;
        Long lValueOf;
        VibrationEffect vibrationEffectCreateOneShot;
        InterfaceC1499400p0p params = (InterfaceC1499400p0p) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            XBridge.LIZ("Context is null");
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context is null.", null, 4, null);
            return;
        }
        try {
            C1500390p2Q c1500390p2Q = VibrationStyle.Companion;
            String style = params.getStyle();
            c1500390p2Q.getClass();
            if (style != null) {
                try {
                    String upperCase = style.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    vibrationStyleValueOf = VibrationStyle.valueOf(upperCase);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.xvi1", "gvib2stybna", "java/lang/Exception", ProfileManager.VERSION);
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
            Object systemService = ownerActivity.getSystemService("vibrator");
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
            XBridge.LIZ("Vibrate success");
            callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1499370p0m.class)), "vibrate execute success.");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.sys3.xvi", "h", "java/lang/Exception", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Can not get vibrate service.", null, 4, null);
            XBridge.LIZ(String.valueOf(e2.getMessage()));
        }
    }
}
