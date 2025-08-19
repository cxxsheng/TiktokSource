package com.ss.android.ugc.aweme.rewarded_ad.feed.nonad;

import X.AnonymousClass0195;
import X.C1234550i7e;
import X.C146D;
import X.C1673830tYA;
import X.C19AL;
import X.C19AO;
import X.C448801i7;
import X.C449001i9;
import X.C787810Uoa;
import X.C929060aAv;
import X.C951690alQ;
import X.InterfaceC1141280fhD;
import X.InterfaceC787820Uob;
import X.InterfaceC944310aZW;
import Y.AConsumerS131S0100000_44;
import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardComponent;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedRewardComponent extends BaseAdFeedComponent implements InterfaceC1141280fhD {
    public RewardedAdTimer A;
    public Integer B;
    public final C19AL C;
    public final AObjectS181S0100000_44 D;
    public boolean E;

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.FeedRewardControlComponent;
    }

    public final Aweme LJJLIIIJJIZ() {
        return this.a.getAweme();
    }

    public final C19AO LJJLIIIJL() {
        FragmentActivity activity;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        return C1234550i7e.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.E = false;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && awemeLJJLIIIJJIZ.isLive()) {
            Fragment fragment = this.a.getFragment();
            if (fragment != null) {
                ((C929060aAv) ViewModelProviders.of(fragment).get(C929060aAv.class)).c.removeObserver(this.D);
            }
            C787810Uoa.LJII(this.C);
        }
        RewardedAdTimer rewardedAdTimer = this.A;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LIZLLL();
        }
        this.A = null;
    }

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
        String aid;
        RewardedAdTimer rewardedAdTimer;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ == null || (aid = awemeLJJLIIIJJIZ.getAid()) == null || (rewardedAdTimer = this.A) == null) {
            return;
        }
        Integer num = null;
        this.A = null;
        C19AO c19aoLJJLIIIJL = LJJLIIIJL();
        if (c19aoLJJLIIIJL != null) {
            Map<String, Long> value = c19aoLJJLIIIJL.b.getValue();
            if (value == null) {
                value = new HashMap<>();
            }
            if (!value.containsKey(aid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme_time: ");
                Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ2 != null) {
                    num = awemeLJJLIIIJJIZ2.duration;
                }
                sb.append(num);
                sb.append(", reward_time: ");
                sb.append(rewardedAdTimer.LIZIZ);
                Logger.i("FeedRewardComponent", StringBuilderCache.release(sb));
                value.put(aid, Long.valueOf(rewardedAdTimer.LIZIZ));
                c19aoLJJLIIIJL.g.remove(aid);
                Set<String> value2 = c19aoLJJLIIIJL.c.getValue();
                if (value2 != null) {
                    value2.clear();
                }
                c19aoLJJLIIIJL.b.setValue(value);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Fragment fragment;
        FragmentActivity activity;
        float fFloatValue;
        SmartOutputData smartOutputDataLJII;
        Float value;
        super.LJJIJLIJ();
        C19AO c19aoLJJLIIIJL = LJJLIIIJL();
        if (c19aoLJJLIIIJL != null && (fragment = this.a.getFragment()) != null && (activity = fragment.getActivity()) != null && c19aoLJJLIIIJL.a.get() < AnonymousClass0195.LIZ().LIZLLL() && c19aoLJJLIIIJL.d == null && !c19aoLJJLIIIJL.h.get() && !c19aoLJJLIIIJL.i.get() && AccountProxyService.userService().isLogin() && !c19aoLJJLIIIJL.j) {
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_app_exit_predict");
            if (service != null && service.enable() && (smartOutputDataLJII = service.LJII()) != null && (value = smartOutputDataLJII.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int i = (int) (fFloatValue * 1000);
            if (i >= AnonymousClass0195.LIZ().LIZ() && c19aoLJJLIIIJL.d == null) {
                AtomicReference<Boolean> atomicReference = c19aoLJJLIIIJL.f;
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                while (!atomicReference.compareAndSet(bool, bool2)) {
                    if (atomicReference.get() != bool) {
                        return;
                    }
                }
                FeedRewardVideoApi.LIZ.postFeedRewardFetch(new C448801i7<>("feed_exit_retention_incentive", new C449001i9(i), "query", "ad_link")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(c19aoLJJLIIIJL, activity, 41), 70), new AConsumerS131S0100000_44((Function1) new ALambdaS911S0100000_27(c19aoLJJLIIIJL, 74), 70));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C19AO c19aoLJJLIIIJL;
        Aweme awemeLJJLIIIJJIZ;
        String aid;
        ViewModelProvider viewModelProviderLIZ;
        C929060aAv c929060aAv;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJLI();
        if (this.E) {
            RewardedAdTimer rewardedAdTimer = this.A;
            if (rewardedAdTimer != null) {
                rewardedAdTimer.LJFF();
            }
            Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
            if ((awemeLJJLIIIJJIZ2 == null || !awemeLJJLIIIJJIZ2.isLive() || ((viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true)) != null && (c929060aAv = (C929060aAv) viewModelProviderLIZ.get(C929060aAv.class)) != null && (c1673830tYA = c929060aAv.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE))) && (c19aoLJJLIIIJL = LJJLIIIJL()) != null && (awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) != null && (aid = awemeLJJLIIIJJIZ.getAid()) != null) {
                Map<String, Long> value = c19aoLJJLIIIJL.b.getValue();
                if (value != null && value.containsKey(aid)) {
                    return;
                }
                Set<String> value2 = c19aoLJJLIIIJL.c.getValue();
                if (value2 == null) {
                    value2 = new HashSet<>();
                }
                if (!value2.contains(aid)) {
                    value2.add(aid);
                    c19aoLJJLIIIJL.c.setValue(value2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a7  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardComponent.LJJJJJL():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        RewardedAdTimer rewardedAdTimer = this.A;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        super.LJJJ(str);
        RewardedAdTimer rewardedAdTimer = this.A;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        RewardedAdTimer rewardedAdTimer = this.A;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LJ(1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        RewardedAdTimer rewardedAdTimer = this.A;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LJ(1000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.19AL] */
    public FeedRewardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = new InterfaceC787820Uob() { // from class: X.19AL
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                FeedRewardComponent feedRewardComponent = this.a;
                if (feedRewardComponent.B == null) {
                    feedRewardComponent.B = Integer.valueOf(i);
                }
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                Integer num = this.a.B;
                if (num != null && num.intValue() == i) {
                    FeedRewardComponent feedRewardComponent = this.a;
                    feedRewardComponent.B = null;
                    RewardedAdTimer rewardedAdTimer = feedRewardComponent.A;
                    if (rewardedAdTimer != null && !rewardedAdTimer.LIZIZ()) {
                        rewardedAdTimer.LJI(rewardedAdTimer.LIZ + j);
                    }
                }
            }
        };
        this.D = new AObjectS181S0100000_44(this, 231);
    }
}
