package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC992160boh;
import X.C1000350c1u;
import X.C1002310c54;
import X.C1111104Gc;
import X.C972830bJW;
import X.C980760bWJ;
import X.C982680bZP;
import X.C985020bdB;
import X.C988120biB;
import X.C994180brx;
import X.InterfaceC997190bwo;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS161S0100000_23;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS91S1300000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class NearbyC2DiggPresenter extends AbstractC992160boh {
    public DuxTextView n;
    public NearbyDualFeedViewModel o;
    public boolean p;
    public int q;
    public long r;

    public abstract void LJJIFFI(boolean z);

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
    }

    public final Aweme getCurrentAweme() {
        C2Model c2Model;
        NearbyC2CardData nearbyC2CardData;
        C988120biB c988120biB = this.e;
        if (c988120biB != null) {
            c2Model = c988120biB.c;
        } else {
            c2Model = null;
        }
        if (!(c2Model instanceof NearbyC2CardData) || (nearbyC2CardData = (NearbyC2CardData) c2Model) == null) {
            return null;
        }
        return nearbyC2CardData.getAweme();
    }

    public final void LJJI() {
        int userDigg;
        long diggCount;
        AwemeStatistics statistics;
        Aweme currentAweme = getCurrentAweme();
        boolean z = false;
        if (currentAweme != null) {
            userDigg = currentAweme.getUserDigg();
        } else {
            userDigg = 0;
        }
        this.q = userDigg;
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && (statistics = currentAweme2.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.r = diggCount;
        if (this.q == 1) {
            z = true;
        }
        LJJIFFI(z);
    }

    public final void LJJ() {
        boolean z;
        Object obj;
        Map<String, String> map;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        ALambdaS91S1300000_23 aLambdaS91S1300000_23 = new ALambdaS91S1300000_23(currentAweme, this, "click_like", new AccountProxyService.OnLoginCallback() { // from class: X.0by7
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LJJ();
            }
        }, 1);
        boolean z2 = false;
        if (Intrinsics.areEqual("click_like", "click_like")) {
            if (DiggNotCheckLoginExperiment.LJFF()) {
                aLambdaS91S1300000_23.invoke();
                return;
            }
        } else if (!AccountProxyService.userService().isLogin()) {
            aLambdaS91S1300000_23.invoke();
            return;
        }
        if (currentAweme.getUserDigg() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!this.p) {
            if (z) {
                if (!currentAweme.isCanPlay() || currentAweme.isDelete() || PrivacyPermissionService.LIZIZ.LIZ(currentAweme)) {
                    return;
                }
                LJJIFFI(true);
                DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
                NearbyDualFeedViewModel nearbyDualFeedViewModel = this.o;
                if (nearbyDualFeedViewModel != null) {
                    nearbyDualFeedViewModel.Yk1(this.d, currentAweme, 1);
                }
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    NearbyPageType pageType = this.c.getPageType();
                    C980760bWJ c980760bWJ = this.j;
                    C988120biB c988120biB = this.e;
                    NearbyC2CardData nearbyC2CardData = null;
                    if (c988120biB != null) {
                        obj = c988120biB.c;
                    } else {
                        obj = null;
                    }
                    if (obj instanceof NearbyC2CardData) {
                        nearbyC2CardData = (NearbyC2CardData) obj;
                    }
                    Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(currentAweme2, pageType, c980760bWJ, nearbyC2CardData, false);
                    if (MobUtil.LJ(currentAweme2) == NearbyPageType.TAB_NEARBY) {
                        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.c.getPageType());
                        if (nearbyMobCommonManagerLIZ != null) {
                            map = nearbyMobCommonManagerLIZ.LIZIZ(currentAweme2);
                        } else {
                            map = new HashMap<>();
                        }
                        mapLIZIZ.putAll(map);
                    }
                    C1002310c54.LIZJ("like", mapLIZIZ);
                    return;
                }
                return;
            }
        } else if (!z) {
            LJJIFFI(false);
            DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
            NearbyDualFeedViewModel nearbyDualFeedViewModel2 = this.o;
            if (nearbyDualFeedViewModel2 != null) {
                nearbyDualFeedViewModel2.Yk1(this.d, currentAweme, 0);
                return;
            }
            return;
        }
        if (currentAweme.getUserDigg() == 1) {
            z2 = true;
        }
        this.p = z2;
        LJJIFFI(z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DiggPresenter(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJJI();
    }

    @Override // X.AbstractC992160boh
    public void LJIIJJI(View itemView) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0o);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 331));
        }
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0p);
        if (NearbyLargeFontModeCompat.LIZ() && (duxTextView = this.n) != null) {
            C1111104Gc.LIZJ(duxTextView, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView.getTextSize())));
        }
    }

    public String LJIJJ(boolean z) {
        long j;
        boolean z2 = false;
        if (z) {
            j = this.r;
            if (this.q == 0) {
                z2 = true;
            }
            if (z2) {
                j++;
            }
        } else {
            j = this.r;
            if (this.q == 1) {
                z2 = true;
            }
            if (z2) {
                j--;
            }
        }
        return CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS854S0100000_23(this, 213));
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<C1000350c1u> mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        this.o = (NearbyDualFeedViewModel) ViewModelProviders.of(fragment).get(NearbyDualFeedViewModel.class);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModelLIZ = C982680bZP.LIZ(fragment, this.c.getPageType());
        if (nearbyC2BridgeViewModelLIZ != null && (mutableLiveData3 = nearbyC2BridgeViewModelLIZ.d) != null) {
            mutableLiveData3.observe(lifecycleOwner, new C994180brx(this));
        }
        NearbyDualFeedViewModel nearbyDualFeedViewModel = this.o;
        if (nearbyDualFeedViewModel != null && (mutableLiveData2 = nearbyDualFeedViewModel.d) != null) {
            mutableLiveData2.observe(lifecycleOwner, new AObjectS161S0100000_23(this, 20));
        }
        NearbyDualFeedViewModel nearbyDualFeedViewModel2 = this.o;
        if (nearbyDualFeedViewModel2 != null && (mutableLiveData = nearbyDualFeedViewModel2.e) != null) {
            mutableLiveData.observe(lifecycleOwner, new AObjectS161S0100000_23(this, 21));
        }
    }
}
