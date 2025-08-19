package com.bytedance.android.livesdk.unify.business;

import X.C1DG2;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.livesdk.unify.business.UnifyLiveMessageManagerProvider;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 implements C1DG2 {
    public final /* synthetic */ UnifyLiveMessageManagerProvider.UnifyMessageManager a;

    @Override // X.C1DG2
    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
    }

    public UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1(UnifyLiveMessageManagerProvider.UnifyMessageManager unifyMessageManager) {
        this.a = unifyMessageManager;
    }

    @Override // X.C1DG2
    public final void LIZ(LiveWsMessage liveWsMessage) {
        Single.just(liveWsMessage).map(new AFunctionS463S0100000_30((Function1) new ALambdaS932S0100000_48(this, 35), 53)).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this.a, 1168), 556), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(333), 556));
    }
}
