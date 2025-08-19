package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class IXPayBaseMethod extends XCoreBridgeMethod implements StatefulMethod {
    public static final Companion f = new Companion(0);
    public static final Lazy<PlugInContainerService> g = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(102));
    public XBridgePlatformType b;
    public IJSBMethod c;
    public final ALogService a = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 93));
    public String e = "default";

    public interface ICJPayXBridgeCallback {
        void fail(Map<String, Object> map);

        void success(Map<String, Object> map);
    }

    public abstract void LIZ(Context context, JSONObject jSONObject, AnonymousClass2 anonymousClass2);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.PRIVATE;
    }

    public final IBulletHelper LIZIZ() {
        return (IBulletHelper) this.d.getValue();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        IJSBMethod iJSBMethod = this.c;
        if (iJSBMethod != null) {
            iJSBMethod.release();
        }
    }

    /* renamed from: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 implements ICJPayXBridgeCallback {
        public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

        @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.ICJPayXBridgeCallback
        public final void fail(Map<String, Object> ret) {
            Intrinsics.checkNotNullParameter(ret, "ret");
            ret.put("cj_jsb_native_callback_timestamp", Long.valueOf(System.currentTimeMillis()));
            IXPayBaseMethod.this.onFailure(this.LIZIZ, 0, "fail", ret);
        }

        @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.ICJPayXBridgeCallback
        public final void success(Map<String, Object> successRet) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(successRet, "successRet");
            successRet.put("cj_jsb_native_callback_timestamp", Long.valueOf(System.currentTimeMillis()));
            IXPayBaseMethod iXPayBaseMethod = IXPayBaseMethod.this;
            XBridgeMethod.Callback callback = this.LIZIZ;
            try {
                if (successRet.get("msg") != null && (successRet.get("msg") instanceof String)) {
                    iXPayBaseMethod.onSuccess(callback, successRet, String.valueOf(successRet.get("msg")));
                } else {
                    XCoreBridgeMethod.onSuccess$default(iXPayBaseMethod, callback, successRet, null, 4, null);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.ba.IXPayBaseMethod$handle$2", "su", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            IXPayBaseMethod iXPayBaseMethod2 = IXPayBaseMethod.this;
            XBridgeMethod.Callback callback2 = this.LIZIZ;
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                XCoreBridgeMethod.onSuccess$default(iXPayBaseMethod2, callback2, successRet, null, 4, null);
            }
        }

        public AnonymousClass2(XBridgeMethod.Callback callback) {
            this.LIZIZ = callback;
        }
    }

    public final IXPayBaseMethod$getIJSBCallback$1 LIZJ(ICJPayXBridgeCallback callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new IXPayBaseMethod$getIJSBCallback$1(this, z, callback);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(1:4)|5|(3:98|6|(1:8)(1:9))|(2:100|10)|(2:20|(6:22|92|24|(1:26)(2:30|(2:35|(2:42|(1:47)(1:46))(1:41))(1:34))|27|(1:29)))|53|96|54|57|(4:102|58|(3:66|(2:74|(1:76))|77)|78)|94|81|82|(2:(0)|(2:51|52))) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ff, code lost:
    
        if (r11 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011f, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0120, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.cai.sd.inf1.ba.im.js.xb.ut.pay15", "con1rea4matj", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = new org.json.JSONObject();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0175 A[Catch: all -> 0x01ab, TryCatch #5 {all -> 0x01ab, blocks: (B:58:0x012f, B:60:0x0139, B:66:0x0149, B:68:0x0175, B:74:0x0185, B:76:0x0193, B:77:0x019a, B:78:0x019d, B:70:0x0179, B:72:0x0181, B:62:0x013d, B:64:0x0145), top: B:102:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0179 A[Catch: all -> 0x01ab, TryCatch #5 {all -> 0x01ab, blocks: (B:58:0x012f, B:60:0x0139, B:66:0x0149, B:68:0x0175, B:74:0x0185, B:76:0x0193, B:77:0x019a, B:78:0x019d, B:70:0x0179, B:72:0x0181, B:62:0x013d, B:64:0x0145), top: B:102:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0193 A[Catch: all -> 0x01ab, TryCatch #5 {all -> 0x01ab, blocks: (B:58:0x012f, B:60:0x0139, B:66:0x0149, B:68:0x0175, B:74:0x0185, B:76:0x0193, B:77:0x019a, B:78:0x019d, B:70:0x0179, B:72:0x0181, B:62:0x013d, B:64:0x0145), top: B:102:0x012f }] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r16, com.bytedance.ies.xbridge.XBridgeMethod.Callback r17, com.bytedance.ies.xbridge.XBridgePlatformType r18) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
