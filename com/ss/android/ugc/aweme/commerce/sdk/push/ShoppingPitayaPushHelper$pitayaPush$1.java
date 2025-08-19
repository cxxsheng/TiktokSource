package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0NDV;
import Y.AConsumerS112S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShoppingPitayaPushHelper$pitayaPush$1 implements Runnable {
    public static final ShoppingPitayaPushHelper$pitayaPush$1 a = new ShoppingPitayaPushHelper$pitayaPush$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PitayaCoreFactory.getCore("2329").registerMessageHandler("lite_coupon_dispatch", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPitayaPushHelper$pitayaPush$1.1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) throws JSONException {
                String string;
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    string = JSONObjectProtectorUtils.getString(message, Scene.SCENE_SERVICE);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.sho69", "gsce", "org/json/JSONException", ProfileManager.VERSION);
                    ThreadPoolHelper.getIOExecutor().submit(C0NDV.a);
                    string = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(string) && string != null) {
                    PitayaPushApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://growth.ecombdapi.com").create(PitayaPushApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    ((PitayaPushApi) objCreate).ptayaPush(string).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25(new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPitayaPushHelper$pitayaPush$1$1$onMessage$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                            return Unit.INSTANCE;
                        }
                    }, 37), new AConsumerS112S0100000_25(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPitayaPushHelper$pitayaPush$1$1$onMessage$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            return Unit.INSTANCE;
                        }
                    }, 37));
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ret", StringUtilsKt.isNonNullOrEmpty(string));
                return jSONObject;
            }
        });
    }
}
