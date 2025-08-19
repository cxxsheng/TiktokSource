package com.tt.miniapp.jsbridge;

import android.app.Application;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS21S0010000_11;
import kotlin.jvm.internal.ALambdaS81S0110000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class V8Env {
    public static final V8Env INSTANCE = new V8Env();
    public static final String TAG = "V8Env";

    /* JADX WARN: Removed duplicated region for block: B:51:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject runtimeEnv(com.bytedance.bdp.appbase.context.BdpAppContext r14, com.tt.miniapp.jsbridge.JsRuntime r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsbridge.V8Env.runtimeEnv(com.bytedance.bdp.appbase.context.BdpAppContext, com.tt.miniapp.jsbridge.JsRuntime):org.json.JSONObject");
    }

    public final Function1<ObjectSerializer, Unit> initEnv(BaseBundleModel baseBundle, boolean z, JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        final ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(application, 117);
        final AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(82);
        final ALambdaS81S0110000_11 aLambdaS81S0110000_11 = new ALambdaS81S0110000_11(baseBundle, z, 1);
        boolean z2 = false;
        if (jsRuntime != null && jsRuntime.isLynxMergeRuntime()) {
            z2 = true;
        }
        final ALambdaS21S0010000_11 aLambdaS21S0010000_11 = new ALambdaS21S0010000_11(z2, 0);
        return new Function1<ObjectSerializer, Unit>() { // from class: com.tt.miniapp.jsbridge.V8Env.initEnv.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ObjectSerializer objectSerializer) {
                ObjectSerializer objectSerializer2 = objectSerializer;
                Intrinsics.checkNotNullParameter(objectSerializer2, "$this$null");
                objectSerializer2.key("deviceInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS895S0100000_11);
                objectSerializer2.key("hostInfo").value((Function1<? super ObjectSerializer, Unit>) aFLambdaS364S0000000_11);
                objectSerializer2.key("sdkInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS81S0110000_11);
                objectSerializer2.key("appInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS21S0010000_11);
                return Unit.INSTANCE;
            }
        };
    }
}
