package com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.ui;

import X.AbstractC21573019Ob;
import X.C19OA;
import X.C19OE;
import X.C19OF;
import X.C19OM;
import X.C19OP;
import X.C19OV;
import Y.AConsumerS131S0100000_44;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.DrawV2FullscreenAb;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawRewardDoneApi;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.ui.DrawAdV2PendantPresenter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegateProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.rewarded_ad.draw.DrawRewardAdDelegateProviderDefaultImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DrawAdV2PendantPresenter extends AbstractC21573019Ob<AdDetailFeedParam> {
    public final AtomicBoolean j;
    public final C19OV k;

    @Override // X.AbstractC21573019Ob
    public final C19OA T() {
        C19OP c19opY;
        IDrawRewardAdDelegateProvider iDrawRewardAdDelegateProviderLIZ;
        try {
            c19opY = Y();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.det2.v2.ui.dra62", "cpen", "java/lang/Throwable", ProfileManager.VERSION);
            c19opY = null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDrawRewardAdDelegateProvider.class, false);
        if (serviceFromMap != null) {
            iDrawRewardAdDelegateProviderLIZ = (IDrawRewardAdDelegateProvider) serviceFromMap;
        } else {
            iDrawRewardAdDelegateProviderLIZ = DrawRewardAdDelegateProviderDefaultImpl.LIZ();
        }
        if (iDrawRewardAdDelegateProviderLIZ == null) {
            return null;
        }
        return iDrawRewardAdDelegateProviderLIZ.create(getDetailFeedContext().getActivity(), getFeedContext().feedDataContext().v3(), c19opY, this.k);
    }

    public final C19OP Y() {
        int todayRewardAmount;
        int roundSecond;
        int maxReward;
        AdDetailFeedRewardModel adDetailFeedRewardModel = getFeedParam().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel == null) {
            return null;
        }
        if (adDetailFeedRewardModel.isV3()) {
            return new C19OE(getFeedParam().getAdDetailFeedRewardModel(), getFeedParam().getTaskCache(), getFeedParam().getTrackModel(), getFeedParam().getSchemaMap(), getFeedParam().isFallbackAd(), new ALambdaS875S0100000_44(this, 102), new ALambdaS875S0100000_44(this, 103), new ALambdaS875S0100000_44(this, 104));
        }
        DrawAdExtraModel extra = adDetailFeedRewardModel.getExtra();
        if (extra != null) {
            todayRewardAmount = extra.getTodayRewardAmount();
        } else {
            todayRewardAmount = 0;
        }
        DrawAdExtraModel extra2 = adDetailFeedRewardModel.getExtra();
        if (extra2 != null) {
            roundSecond = extra2.getRoundSecond();
        } else {
            roundSecond = 0;
        }
        DrawAdExtraModel extra3 = adDetailFeedRewardModel.getExtra();
        if (extra3 != null) {
            maxReward = extra3.getMaxReward();
        } else {
            maxReward = 0;
        }
        return new C19OF(todayRewardAmount, roundSecond, maxReward, getFeedParam().getTaskCache(), new ALambdaS875S0100000_44(this, 105), new ALambdaS875S0100000_44(this, 106), getFeedParam().getTrackModel());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19OV] */
    public DrawAdV2PendantPresenter(IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = new AtomicBoolean(false);
        this.k = new C19OM() { // from class: X.19OV
            @Override // X.C19OM
            public final void LIZ(C19OU params) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                AdDetailFeedRewardModel adDetailFeedRewardModel = this.LIZ.getFeedParam().getAdDetailFeedRewardModel();
                if (adDetailFeedRewardModel != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("current_round", Integer.valueOf(params.LIZ));
                    jSONObject.putOpt("current_round_time", Integer.valueOf(params.LIZIZ));
                    jSONObject.putOpt("next_round_time", Integer.valueOf(params.LIZJ));
                    jSONObject.putOpt("round_amount", Integer.valueOf(params.LIZLLL));
                    C21488518wS.LIZ(adDetailFeedRewardModel, "bdar_draw_v2_round_complete", jSONObject);
                }
            }

            @Override // X.C19OM
            public final void LIZIZ(C21542119Ce params) {
                String enterFrom;
                int rewardType;
                DrawAdExtraModel extra;
                String adSession;
                Intrinsics.checkNotNullParameter(params, "params");
                DrawAdV2PendantPresenter drawAdV2PendantPresenter = this.LIZ;
                boolean z = params.LIZ;
                drawAdV2PendantPresenter.b = z;
                drawAdV2PendantPresenter.c = params.LIZIZ;
                if (z && !drawAdV2PendantPresenter.j.getAndSet(true)) {
                    this.LIZ.getFeedParam().setTasksCompleted(true);
                    DrawAdV2PendantPresenter drawAdV2PendantPresenter2 = this.LIZ;
                    drawAdV2PendantPresenter2.getClass();
                    DrawRewardDoneApi.ReadApi readApi = DrawRewardDoneApi.LIZ;
                    AdDetailFeedRewardModel adDetailFeedRewardModel = drawAdV2PendantPresenter2.getFeedParam().getAdDetailFeedRewardModel();
                    String str = "";
                    if (adDetailFeedRewardModel == null || (enterFrom = adDetailFeedRewardModel.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    AdDetailFeedRewardModel adDetailFeedRewardModel2 = drawAdV2PendantPresenter2.getFeedParam().getAdDetailFeedRewardModel();
                    if (adDetailFeedRewardModel2 != null) {
                        rewardType = adDetailFeedRewardModel2.getRewardType();
                    } else {
                        rewardType = 3;
                    }
                    boolean z2 = params.LIZJ;
                    String contextTrace = drawAdV2PendantPresenter2.getFeedParam().getContextTrace();
                    AdDetailFeedRewardModel adDetailFeedRewardModel3 = drawAdV2PendantPresenter2.getFeedParam().getAdDetailFeedRewardModel();
                    if (adDetailFeedRewardModel3 != null && (extra = adDetailFeedRewardModel3.getExtra()) != null && (adSession = extra.getAdSession()) != null) {
                        str = adSession;
                    }
                    DrawRewardDoneApi.LIZ(rewardType, enterFrom, contextTrace, str, z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(drawAdV2PendantPresenter2, 41), 15), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(260), 15));
                    return;
                }
                InterfaceC21574319Oo adDetailFeedCallback = this.LIZ.getFeedParam().getAdDetailFeedCallback();
                if (adDetailFeedCallback == null) {
                    return;
                }
                adDetailFeedCallback.LIZJ(new C969820bEf(5, "DRAW_REWARD_AD_SKIP", 4));
            }
        };
    }

    @Override // X.AbstractC21573019Ob, com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (DrawV2FullscreenAb.INSTANCE.get()) {
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            View rootView = getView().getRootView();
            detailFeedManager.getClass();
            DetailFeedManager.LIZ().moveBottomProgressBarView(rootView, 0.0f);
        }
    }
}
