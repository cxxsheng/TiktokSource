package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C1223610hq0;
import X.C1234550i7e;
import X.C146D;
import X.C1566690qlM;
import X.C1569150qpK;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C197303121i;
import X.C19AE;
import X.C19AG;
import X.C19AK;
import X.C19AO;
import X.C21401018iL;
import X.C21489318wa;
import X.C21489418wb;
import X.C399680Ff1;
import X.C412430Fza;
import X.C929060aAv;
import X.C929260aBF;
import X.InterfaceC1141280fhD;
import X.InterfaceC944310aZW;
import Y.AConsumerS131S0100000_44;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogRawAdInterceptorServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdRewardConvertService;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdRewardConvertService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.FeedAdRewardComponentData;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardApi;
import com.ss.android.ugc.aweme.rewarded_ad.model.FeedAdRewardState;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class FeedAdRewardComponent extends BaseAdFeedComponent implements InterfaceC1141280fhD {
    public static final List<WeakReference<FeedAdRewardComponent>> I = new ArrayList();
    public boolean A;
    public RewardedAdTimer B;
    public C19AG C;
    public C21489418wb D;
    public C21401018iL E;
    public C929060aAv F;
    public final AObjectS181S0100000_44 G;
    public final AObjectS181S0100000_44 H;

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.RewardControlComponent;
    }

    public final Aweme LJJLIIIJJIZ() {
        return this.a.getAweme();
    }

    public final InspireInfo LJJLIIIJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
            return awemeRawAdLIZIZ.getInspireInfo();
        }
        return null;
    }

    public final void LJJLIIJ() {
        RewardedAdTimer rewardedAdTimer = this.B;
        if (rewardedAdTimer == null || rewardedAdTimer.LIZIZ() || !rewardedAdTimer.LIZ()) {
            return;
        }
        rewardedAdTimer.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        C21401018iL c21401018iL = this.E;
        if (c21401018iL != null) {
            c21401018iL.a.removeObserver(this.G);
        }
        this.E = null;
        C929060aAv c929060aAv = this.F;
        if (c929060aAv != null) {
            c929060aAv.c.removeObserver(this.H);
        }
        this.F = null;
        AdLogRawAdInterceptorServiceImpl.LIZJ().LIZ(C21489318wa.LIZ);
    }

    public final boolean LJJLIIIJLJLI() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1;
        C1673830tYA<C929260aBF> c1673830tYA2;
        C929260aBF value;
        C1673740tY1 c1673740tY12;
        C1673830tYA<C929260aBF> c1673830tYA3;
        C929260aBF value2;
        Aweme awemeLJJLIIIJJIZ;
        C1673740tY1 c1673740tY13 = this.b;
        if (c1673740tY13 == null || (c1673830tYA = c1673740tY13.d) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE) || (c1673740tY1 = this.b) == null || (c1673830tYA2 = c1673740tY1.j) == null || (value = c1673830tYA2.getValue()) == null || value.LIZ || (c1673740tY12 = this.b) == null || (c1673830tYA3 = c1673740tY12.j) == null || (value2 = c1673830tYA3.getValue()) == null || value2.LIZIZ != 2 || (awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) == null || !awemeLJJLIIIJJIZ.withFakeUser()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        FeedAdRewardComponentData componentData;
        String templateUrl;
        GeckoClient normalGeckoXClient;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ != null && awemeLJJLIIIJJIZ.isLive()) {
                C929060aAv c929060aAv = (C929060aAv) ViewModelProviders.of(fragment).get(C929060aAv.class);
                c929060aAv.c.observe(fragment, this.H, false);
                this.F = c929060aAv;
            } else {
                C21401018iL c21401018iL = (C21401018iL) ViewModelProviders.of(fragment).get(C21401018iL.class);
                c21401018iL.a.observe(fragment, this.G);
                this.E = c21401018iL;
            }
        }
        AdLogRawAdInterceptorServiceImpl.LIZJ().LIZIZ(C21489318wa.LIZ);
        if (!C19AK.LIZ() && (normalGeckoXClient = GeckoUtils.getNormalGeckoXClient()) != null) {
            normalGeckoXClient.checkUpdateTarget(CollectionsKt__CollectionsJVMKt.listOf("aweme_lite_commerce_widget_resource"), new C197303121i());
        }
        InspireInfo inspireInfoLJJLIIIJL = LJJLIIIJL();
        if (inspireInfoLJJLIIIJL != null && inspireInfoLJJLIIIJL.isLynxPendantStyle()) {
            int i = FeedAdRewardLynxPendant.j;
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(ActivityStack.getTopActivity(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            String json = null;
            if (feedAdRewardLynxPendantLIZ != null) {
                InspireInfo inspireInfoLJJLIIIJL2 = LJJLIIIJL();
                if (inspireInfoLJJLIIIJL2 != null) {
                    templateUrl = inspireInfoLJJLIIIJL2.getTemplateUrl();
                } else {
                    templateUrl = null;
                }
                feedAdRewardLynxPendantLIZ.LIZ(templateUrl);
            }
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ2 = C1223610hq0.LIZ(ActivityStack.getTopActivity(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            if (feedAdRewardLynxPendantLIZ2 != null) {
                Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                InspireInfo inspireInfoLJJLIIIJL3 = LJJLIIIJL();
                if (inspireInfoLJJLIIIJL3 != null && (componentData = inspireInfoLJJLIIIJL3.getComponentData()) != null) {
                    json = componentData.toJson();
                }
                feedAdRewardLynxPendantLIZ2.LIZIZ(awemeLJJLIIIJJIZ2, json);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        FragmentActivity activity;
        Aweme awemeLJJLIIIJJIZ;
        User author;
        super.LJJJJLI();
        if (!this.A) {
            return;
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        C19AO c19aoLIZ = C1234550i7e.LIZ(activity);
        if (c19aoLIZ != null) {
            c19aoLIZ.j = false;
        }
        RewardedAdTimer rewardedAdTimer = this.B;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LIZLLL();
        }
        this.B = null;
        C19AG c19ag = this.C;
        if (c19ag != null) {
            c19ag.release();
            this.C = null;
        }
        Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if ((awemeLJJLIIIJJIZ2 != null && awemeLJJLIIIJJIZ2.isLive()) || ((awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) != null && (author = awemeLJJLIIIJJIZ.getAuthor()) != null && author.roomId > 0)) {
            C21489418wb c21489418wb = this.D;
            if (c21489418wb != null) {
                Disposable disposable = c21489418wb.LJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c21489418wb.LJ = null;
            }
            this.D = null;
        }
        InspireInfo inspireInfoLJJLIIIJL = LJJLIIIJL();
        if (inspireInfoLJJLIIIJL != null && inspireInfoLJJLIIIJL.isLynxPendantStyle()) {
            int i = FeedAdRewardLynxPendant.j;
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(ActivityStack.getTopActivity(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            if (feedAdRewardLynxPendantLIZ != null) {
                feedAdRewardLynxPendantLIZ.LIZJ(LJJLIIIJJIZ(), false);
            }
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
        Long adId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        InspireInfo inspireInfoLJJLIIIJL = LJJLIIIJL();
        if (inspireInfoLJJLIIIJL == null) {
            return;
        }
        Map<String, FeedAdRewardState> map = C19AE.LIZ;
        if (((LinkedHashMap) map).get(inspireInfoLJJLIIIJL.getLogId()) == FeedAdRewardState.UNSENT) {
            if (map.containsKey(inspireInfoLJJLIIIJL.getLogId())) {
                map.put(inspireInfoLJJLIIIJL.getLogId(), FeedAdRewardState.SENT);
            }
            FeedAdRewardApi.ReadApi readApi = FeedAdRewardApi.LIZ;
            Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
            Long creativeId = null;
            if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                adId = awemeRawAdLIZIZ2.getAdId();
            } else {
                adId = null;
            }
            Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null) {
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            }
            FeedAdRewardApi.LIZ.postRewardResult(new C412430Fza(inspireInfoLJJLIIIJL.getLogId(), Integer.valueOf(inspireInfoLJJLIIIJL.getStyleType()), adId, creativeId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 181), 68), new AConsumerS131S0100000_44((Function1) AnonymousClass2.INSTANCE, 68));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL() {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardComponent.LJJJJJL():void");
    }

    /* renamed from: com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardComponent$onComplete$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        if (!LJJLIIIJLJLI()) {
            LJJLIIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdRewardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.G = new AObjectS181S0100000_44(this, 229);
        this.H = new AObjectS181S0100000_44(this, 228);
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        long j;
        boolean z2;
        QArchLiveData<Integer> qArchLiveData;
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData2;
        Integer value;
        RewardedAdTimer rewardedAdTimer = this.B;
        if (rewardedAdTimer == null || rewardedAdTimer.LIZIZ() || rewardedAdTimer.LIZ()) {
            return;
        }
        if (z) {
            Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ != null && awemeLJJLIIIJJIZ.isLive()) {
                z2 = true;
            } else {
                z2 = false;
            }
            QArchLiveData<Integer> qArchLiveData3 = null;
            if (z2) {
                C929060aAv c929060aAv = this.F;
                if (c929060aAv == null || c929060aAv.c == null) {
                    return;
                }
            } else {
                C21401018iL c21401018iL2 = this.E;
                if (c21401018iL2 == null || (qArchLiveData = c21401018iL2.a) == null || qArchLiveData.getValue() == null || ((c21401018iL = this.E) != null && (qArchLiveData2 = c21401018iL.a) != null && (value = qArchLiveData2.getValue()) != null && value.intValue() == 2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video startTimer failed: playerState=");
                    C21401018iL c21401018iL3 = this.E;
                    if (c21401018iL3 != null) {
                        qArchLiveData3 = c21401018iL3.a;
                    }
                    sb.append(qArchLiveData3);
                    StringBuilderCache.release(sb);
                    return;
                }
            }
        }
        InspireInfo inspireInfoLJJLIIIJL = LJJLIIIJL();
        if (inspireInfoLJJLIIIJL != null && inspireInfoLJJLIIIJL.isNativePendantStyle()) {
            j = 100;
        } else {
            j = 500;
        }
        rewardedAdTimer.LJ(j);
    }

    @Subscribe
    public final void buttonClick(C1566690qlM buttonClickEvent) {
        InspireInfo inspireInfoLJJLIIIJL;
        AnnieXLynxView lynxView;
        Aweme awemeLJJLIIIJJIZ;
        Activity topActivity;
        IFeedAdRewardConvertService iFeedAdRewardConvertServiceLIZIZ;
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        if (this.A && (inspireInfoLJJLIIIJL = LJJLIIIJL()) != null && inspireInfoLJJLIIIJL.isLynxPendantStyle()) {
            int i = FeedAdRewardLynxPendant.j;
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(ActivityStack.getTopActivity(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            if (feedAdRewardLynxPendantLIZ == null || (lynxView = feedAdRewardLynxPendantLIZ.getLynxView()) == null || buttonClickEvent.LIZIZ != lynxView.hashCode() || (awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) == null || (topActivity = ActivityStack.getTopActivity()) == null) {
                return;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdRewardConvertService.class, false);
            if (serviceFromMap != null) {
                iFeedAdRewardConvertServiceLIZIZ = (IFeedAdRewardConvertService) serviceFromMap;
            } else {
                iFeedAdRewardConvertServiceLIZIZ = FeedAdRewardConvertService.LIZIZ();
            }
            if (iFeedAdRewardConvertServiceLIZIZ != null) {
                Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), C399680Ff1.LIZIZ(buttonClickEvent.LIZ), (Class<Object>) C1569150qpK.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                iFeedAdRewardConvertServiceLIZIZ.LIZ((C1569150qpK) objFromJson, awemeLJJLIIIJJIZ, topActivity, this.a.LIZLLL(), this.a.LJ());
            }
        }
    }
}
