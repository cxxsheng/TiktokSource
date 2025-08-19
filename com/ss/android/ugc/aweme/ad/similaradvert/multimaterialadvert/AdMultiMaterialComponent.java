package com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert;

import X.AbstractC215359199u;
import X.C146D;
import X.C193J;
import X.C194A;
import X.C19779812Kj;
import X.C19818112Zc;
import X.C19A0;
import X.C21401518iQ;
import X.C215357199s;
import X.C215361199w;
import X.C215362199x;
import X.C415601cl;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC1572150quA;
import X.InterfaceC541490L5k;
import X.InterfaceC944310aZW;
import X.RunnableC215360199v;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialApi;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.ALambdaS169S1200000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdMultiMaterialComponent extends AbstractC215359199u {

    /* renamed from: O, reason: collision with root package name */
    public boolean f8515O;
    public boolean P;
    public RunnableC215360199v Q;
    public C194A R;
    public final AdMultiMaterialComponent$dataCallback$1 S;
    public final C215357199s T;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.MultiMaterial;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.R = null;
    }

    @Override // X.AbstractC215359199u, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C194A c194a = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c194a = (C194A) viewModelProviderLIZ.get(C194A.class);
        }
        this.R = c194a;
    }

    public final void LJJLIIJ() {
        if (!this.D) {
            this.Q = new RunnableC215360199v(this);
            return;
        }
        if (this.f8515O) {
            this.P = true;
            return;
        }
        AdSimilarAdvertView adSimilarAdvertView = this.A;
        if (adSimilarAdvertView != null) {
            adSimilarAdvertView.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        this.H = false;
        C215362199x.LIZ.getClass();
        ConcurrentSkipListSet<String> concurrentSkipListSet = C215362199x.LIZIZ;
        concurrentSkipListSet.clear();
        C215362199x.LIZJ = 0L;
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Boolean boolValueOf = Boolean.valueOf(aweme.isAd());
            AdMultiMaterialComponent$dataCallback$1 adMultiMaterialComponent$dataCallback$1 = this.S;
            if (awemeRawAdLIZIZ != null && boolValueOf != null) {
                boolValueOf.booleanValue();
                InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                if (interfaceC1572150quALIZ != null && interfaceC1572150quALIZ.isTeenModeON()) {
                    concurrentSkipListSet.add("pure_mode");
                    return;
                }
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || awemeRawAdLIZIZ.getGetAdStatus() != 2) {
                    return;
                }
                concurrentSkipListSet.add("request_in_air");
                C215362199x.LIZJ = System.currentTimeMillis();
                AdMultiMaterialApi.MultiMaterialApi multiMaterialApi = AdMultiMaterialApi.LIZ;
                AdMultiMaterialApi.LIZ(awemeRawAdLIZIZ.getRecommendExtra(), adMultiMaterialComponent$dataCallback$1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        C193J c193j = C193J.LIZIZ;
        Aweme aweme = this.a.getAweme();
        c193j.getClass();
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            if (awemeRawAdLIZIZ.getGetAdStatus() == 2 && !this.H) {
                C215362199x.LIZ.getClass();
                ConcurrentSkipListSet<String> concurrentSkipListSet = C215362199x.LIZIZ;
                if (!concurrentSkipListSet.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it = concurrentSkipListSet.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    LJJLIIIJJIZ(string);
                }
            }
        }
        this.D = false;
        this.E = false;
        AdSimilarAdvertView adSimilarAdvertView = this.A;
        if (adSimilarAdvertView != null) {
            adSimilarAdvertView.LJ();
        }
        this.Q = null;
        C215362199x.LIZ.getClass();
        C215362199x.LIZIZ.clear();
        LJJLIIIJLLLLLLLZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent$dataCallback$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.199s] */
    public AdMultiMaterialComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.S = new C19A0() { // from class: com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent$dataCallback$1
            public static void LIZIZ() {
                C215362199x.LIZ.getClass();
                ConcurrentSkipListSet<String> concurrentSkipListSet = C215362199x.LIZIZ;
                if (concurrentSkipListSet.contains("request_in_air")) {
                    concurrentSkipListSet.remove("request_in_air");
                }
            }

            @Override // X.C19A0
            public final void onCancel(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                LIZIZ();
                this.LIZ.LJJLIIIJJIZ(msg);
            }

            @Override // X.C19A0
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                LIZIZ();
                this.LIZ.LJJLIIIJJIZ(msg);
            }

            @Override // X.C19A0
            public final void LIZ(C215361199w data) {
                String recommendTitle;
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                Intrinsics.checkNotNullParameter(data, "data");
                AdMultiMaterialComponent adMultiMaterialComponent = this.LIZ;
                List<Aweme> listLIZ = data.LIZ();
                if (listLIZ == null) {
                    return;
                }
                adMultiMaterialComponent.getClass();
                adMultiMaterialComponent.B = listLIZ;
                LIZIZ();
                C215362199x.LIZ.getClass();
                C215362199x.LIZIZ.add("scroll_to_next_video");
                Aweme aweme = provider.getAweme();
                if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (recommendTitle = awemeRawAdLIZIZ2.getRecommendTitle()) == null) {
                    recommendTitle = "";
                }
                C415601cl.LIZ(new ALambdaS169S1200000_44(this.LIZ, data, recommendTitle, 1));
                AdMultiMaterialComponent adMultiMaterialComponent2 = this.LIZ;
                adMultiMaterialComponent2.getClass();
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme2 = adMultiMaterialComponent2.a.getAweme();
                if (aweme2 != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "data_received", null);
                c19818112ZcLJ.LIZLLL("additional_area", "refer");
                c19818112ZcLJ.LIZJ(Long.valueOf(System.currentTimeMillis() - C215362199x.LIZJ), "duration");
                c19818112ZcLJ.LJIIIZ();
                C215362199x.LIZJ = 0L;
            }
        };
        this.T = new InterfaceC541490L5k() { // from class: X.199s
            @Override // X.InterfaceC541490L5k
            public final void LIZJ() {
                QArchLiveData<Object> qArchLiveData;
                C194A c194a = this.LIZ.R;
                if (c194a != null && (qArchLiveData = c194a.d) != null) {
                    qArchLiveData.setValue(null);
                }
            }

            @Override // X.InterfaceC541490L5k
            public final void LIZIZ() {
                C1673830tYA<Integer> c1673830tYA;
                QArchLiveData<Object> qArchLiveData;
                C194A c194a = this.LIZ.R;
                if (c194a != null && (qArchLiveData = c194a.b) != null) {
                    qArchLiveData.setValue(null);
                }
                this.LIZ.LJJLIIIJLLLLLLLZ();
                AdFeedUIControlVM adFeedUIControlVM = this.LIZ.c;
                if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
                    c1673830tYA.setValue(2);
                }
            }

            @Override // X.InterfaceC541490L5k
            public final void onShowEnd() {
                AwemeRawAd awemeRawAdLIZIZ;
                AdMultiMaterialComponent adMultiMaterialComponent = this.LIZ;
                adMultiMaterialComponent.F = true;
                if (adMultiMaterialComponent.C) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Aweme aweme = adMultiMaterialComponent.a.getAweme();
                    if (aweme != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
                    c19818112ZcLJ.LIZLLL("additional_area", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
                AdMultiMaterialComponent adMultiMaterialComponent2 = this.LIZ;
                if (!adMultiMaterialComponent2.E && !adMultiMaterialComponent2.C) {
                    adMultiMaterialComponent2.LJJLIIIJLJLI("additional_area");
                }
            }

            @Override // X.InterfaceC541490L5k
            public final void onShowStart() {
                int i;
                C1673830tYA<Integer> c1673830tYA;
                QArchLiveData<Object> qArchLiveData;
                AdSimilarAdvertView adSimilarAdvertView = this.LIZ.A;
                if (adSimilarAdvertView != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(adSimilarAdvertView, iArr);
                    i = iArr[1];
                } else {
                    i = 0;
                }
                C194A c194a = this.LIZ.R;
                if (c194a != null && (qArchLiveData = c194a.a) != null) {
                    qArchLiveData.setValue(Integer.valueOf(i));
                }
                AdFeedUIControlVM adFeedUIControlVM = this.LIZ.c;
                if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
                    c1673830tYA.setValue(1);
                }
            }

            @Override // X.InterfaceC541490L5k
            public final void LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                QArchLiveData<Object> qArchLiveData;
                C194A c194a = this.LIZ.R;
                if (c194a != null && (qArchLiveData = c194a.c) != null) {
                    qArchLiveData.setValue(null);
                }
                AdMultiMaterialComponent adMultiMaterialComponent = this.LIZ;
                adMultiMaterialComponent.getClass();
                AdSimilarAdvertView adSimilarAdvertView = adMultiMaterialComponent.A;
                long j = 0;
                if (adSimilarAdvertView != null) {
                    long stayTime = adSimilarAdvertView.getStayTime();
                    adSimilarAdvertView.setStayTime(0L);
                    j = stayTime;
                }
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = adMultiMaterialComponent.a.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "close", null);
                c19818112ZcLJ.LIZLLL("additional_area", "refer");
                c19818112ZcLJ.LIZJ(Long.valueOf(j), "duration");
                c19818112ZcLJ.LJIIIZ();
                this.LIZ.F = false;
            }

            @Override // X.InterfaceC541490L5k
            public final void LIZLLL(int i, boolean z) {
                if (z) {
                    this.LIZ.LJJLIIIJL(i, "additional_ads");
                } else {
                    this.LIZ.K.put(Integer.valueOf(i), Boolean.TRUE);
                }
            }
        };
    }

    @Override // X.AbstractC215359199u, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (Intrinsics.areEqual(Boolean.valueOf(command.LIZ), Boolean.TRUE)) {
            this.f8515O = true;
            C215362199x.LIZ.getClass();
            C215362199x.LIZIZ.add("block_by_panel");
            return;
        }
        this.f8515O = false;
        C215362199x.LIZ.getClass();
        C215362199x.LIZIZ.remove("block_by_panel");
        if (!this.P) {
            return;
        }
        LJJLIIJ();
        this.P = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        int showAttachMaterial;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            showAttachMaterial = awemeRawAdLIZIZ.getShowAttachMaterial();
        } else {
            showAttachMaterial = 0;
        }
        long j = showAttachMaterial;
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null) {
            adFeedPlayerVM.Yk1(new C501040Je7(str, j, 0, new ALambdaS981S0100000_44(this, 12), null, 20), true);
        }
    }

    @Override // X.AbstractC215359199u
    public final void LJJLIIIJL(int i, String refer) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        Aweme aweme = this.B.get(i);
        if (aweme != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
            c19818112ZcLJ.LIZLLL(refer, "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }
}
