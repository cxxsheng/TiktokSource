package com.bytedance.android.shopping.events;

import X.C0D2G;
import X.C0D2K;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UserBehavior {

    @SerializedName("view_micro_time")
    public final long LIZ = System.currentTimeMillis() * 1000;

    @SerializedName("base_Info")
    public C0D2G LIZIZ;

    @SerializedName("extra_info")
    public C0D2K LIZJ;

    public final void LIZ() {
        String json;
        RealApi realApi = (RealApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", RealApi.class);
        try {
            json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.eve1.use93", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        realApi.post(json).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Yk
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(163), 57));
    }

    public final void LIZIZ(C0D2G c0d2g) {
        this.LIZIZ = c0d2g;
    }

    public final void LIZJ(C0D2K c0d2k) {
        this.LIZJ = c0d2k;
    }
}
