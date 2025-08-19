package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui;

import O.O;
import X.C085A;
import X.C09IS;
import X.C09IT;
import X.C1027820ckD;
import X.C13HX;
import X.C13IA;
import X.C13IG;
import X.C14L0;
import X.C19518411Hv;
import X.C20186713ry;
import X.C20191113sg;
import X.C20191713sm;
import X.C2209211BRs;
import X.C2227308hI;
import X.C905303Yy;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668770tQ0;
import X.InterfaceC20190913se;
import X.InterfaceC20191313si;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideDirection;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes36.dex */
public final class TabLandGuideModule extends QUIModule implements InterfaceC20191313si {
    public static long F;
    public static final /* synthetic */ int G = 0;
    public float A;
    public final CoroutineScope B;
    public final CoroutineScope C;
    public final TabLandGuideModule$tabLandGuideQuickMudulePresenter$1 D;
    public final C20186713ry E;
    public final View a;
    public final int b;
    public final String c;
    public final Lazy d;
    public boolean e;
    public TabLandGuideTriggerEventType f;
    public View g;
    public DuxTextView h;
    public View i;
    public DuxImageView j;
    public DuxTextView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9983m;
    public final Lazy n;
    public final Lazy o;
    public final AObjectS162S0100000_24 p;
    public String q;
    public C1027820ckD r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f9984t;
    public Integer u;
    public final AtomicBoolean v;
    public TabLandGuideDirection w;
    public TabLandGuideTriggerEventConsumer x;
    public VideoItemParams y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TabLandGuideModule";
    }

    @Override // X.InterfaceC20191313si
    public final String b21() {
        return this.q;
    }

    @Override // X.InterfaceC20191313si
    public final TabLandGuideType iy0() {
        return TabLandGuideType.Recomment2OtherTab;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.D;
    }

    public final ViewGroup LJIL() {
        return (ViewGroup) this.d.getValue();
    }

    @Override // X.InterfaceC20191313si
    public final String Is0() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.y;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            return aweme.getAuthorUid();
        }
        return null;
    }

    public final void LJJ() {
        Aweme aweme;
        Integer num = this.s;
        String str = this.q;
        VideoItemParams videoItemParams = this.y;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        C13HX.LIZIZ(aweme, num, str, "TabLandGuideModule");
    }

    @Override // X.InterfaceC20191313si
    public final String getAwemeId() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.y;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final TabLandGuideDirection LJIIZILJ() {
        String strLIZJ;
        String str = "unknow";
        try {
            VideoItemParams videoItemParams = this.y;
            if (videoItemParams != null) {
                try {
                    FragmentActivity activity = videoItemParams.fragment.getActivity();
                    Intrinsics.checkNotNull(activity);
                    strLIZJ = C2209211BRs.LIZ(activity).d.LIZJ("HOME");
                    if (strLIZJ == null) {
                        strLIZJ = "unknow";
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.qui8.ui.tab22", "cal3tabdir5", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
                    strLIZJ = "unknow";
                }
                String str2 = this.q;
                if (str2 != null) {
                    str = str2;
                }
                FragmentActivity activity2 = videoItemParams.fragment.getActivity();
                Intrinsics.checkNotNull(activity2);
                TabLandGuideDirection tabLandGuideDirectionLIZJ = C20191113sg.LIZJ(activity2, str, strLIZJ);
                if (tabLandGuideDirectionLIZJ != null) {
                    return tabLandGuideDirectionLIZJ;
                }
            }
            ALog.i(this.c, "videoItemParams is null when calTabDirection");
            return TabLandGuideDirection.UnKnow;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.qui8.ui.tab22", "cal3tabdir5", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e2.getMessage()));
            ALog.e(this.c, "tab direction get exception occur");
            return TabLandGuideDirection.UnKnow;
        }
    }

    public final String LJIJJLI() {
        String str;
        C1027820ckD c1027820ckD = this.r;
        Aweme aweme = null;
        if (c1027820ckD == null) {
            return null;
        }
        String str2 = c1027820ckD.LJFF;
        if (str2 != null && str2.length() != 0 && (str = this.q) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1051643920) {
                if (iHashCode != 226429261) {
                    if (iHashCode == 910603205 && str.equals("homepage_mall")) {
                        Lazy lazy = BusinessTabLandGuide.LIZ;
                        VideoItemParams videoItemParams = this.y;
                        if (videoItemParams != null) {
                            aweme = videoItemParams.getAweme();
                        }
                        return BusinessTabLandGuide.LIZ(aweme, str2);
                    }
                    return str2;
                }
                if (!str.equals("homepage_groupon")) {
                    return str2;
                }
            } else if (!str.equals("homepage_nearby")) {
                return str2;
            }
            VideoItemParams videoItemParams2 = this.y;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            }
            return C13HX.LIZ(aweme, str2);
        }
        return str2;
    }

    public final void LJIJ() {
        String aid;
        String authorUid;
        Aweme aweme;
        String aid2;
        String authorUid2;
        String value;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        String value2 = MobEventParamsKey.EnterMethod.getValue();
        VideoItemParams videoItemParams = this.y;
        TabLandGuideStyleType tabLandGuideStyleType = null;
        if (videoItemParams != null && (aweme5 = videoItemParams.getAweme()) != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        VideoItemParams videoItemParams2 = this.y;
        if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        C20191713sm.LIZLLL = new C19518411Hv(value2, aid, authorUid);
        InterfaceC20190913se interfaceC20190913se = new InterfaceC20190913se() { // from class: X.13sb
            @Override // X.InterfaceC20190913se
            public final void onFail() {
            }

            /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
            @Override // X.InterfaceC20190913se
            public final void onSuccess() {
                String aid3;
                Aweme aweme6;
                VideoItemParams videoItemParams3 = this.LIZ.y;
                if (videoItemParams3 != null && (aweme6 = videoItemParams3.getAweme()) != null) {
                    aid3 = aweme6.getAid();
                } else {
                    aid3 = null;
                }
                C20191713sm.LIZ = "homepage_hot";
                C20191713sm.LIZJ = aid3;
                C20191713sm.LIZIZ = this.LIZ.q;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                Lazy lazy = TabLandGuideStrategy.LIZ;
                TabLandGuideStrategy.LJ(this.LIZ.q);
                if (C20210113vk.LIZIZ.LIZ()) {
                    TabLandGuideSettings.LIZ.getClass();
                    if (TabLandGuideSettings.LIZIZ().LIZ() != null) {
                        new C14E1(TabLandGuideSettings.LIZIZ().LIZ()).LJ(C20191713sm.LIZIZ, C20191713sm.LIZ, this.LIZ.LJIJJLI());
                    }
                }
            }
        };
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = this.x;
        if (tabLandGuideTriggerEventConsumer != null) {
            tabLandGuideTriggerEventConsumer.LIZ(this.q, LJIJJLI(), new ALambdaS513S0200000_40(interfaceC20190913se, this, 14));
        }
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickBtn");
            view = null;
        }
        VideoItemParams videoItemParams3 = this.y;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        String value3 = TabLandGuideMobEvent.Click.getValue();
        VideoItemParams videoItemParams4 = this.y;
        if (videoItemParams4 != null && (aweme3 = videoItemParams4.getAweme()) != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        VideoItemParams videoItemParams5 = this.y;
        if (videoItemParams5 != null && (aweme2 = videoItemParams5.getAweme()) != null) {
            authorUid2 = aweme2.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        String str = this.q;
        C1027820ckD c1027820ckD = this.r;
        if (c1027820ckD != null) {
            tabLandGuideStyleType = c1027820ckD.LJ;
        }
        if (tabLandGuideStyleType == TabLandGuideStyleType.GuideMask) {
            if (c1027820ckD != null && c1027820ckD.LJI != null) {
                value = "new_btn";
            } else {
                value = MobEventParamsKey.TransTypeBtn.getValue();
            }
        } else {
            value = MobEventParamsKey.TransTypeBubble.getValue();
        }
        C13IG.LIZ(view, aweme, this.f, value3, "homepage_hot", aid2, authorUid2, str, value);
    }

    public final void LJJII(String str) {
        ALog.i(this.c, str);
    }

    public final void LJJIIJ(CharSequence charSequence) {
        DuxTextView duxTextView = null;
        if (charSequence != null && charSequence.length() > 0) {
            DuxTextView duxTextView2 = this.k;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickBtnTitle");
                duxTextView2 = null;
            }
            duxTextView2.setMaxEms(charSequence.length());
        }
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickBtnTitle");
        } else {
            duxTextView = duxTextView3;
        }
        duxTextView.setText(charSequence);
    }

    public final void LJJIFFI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCleanMode , open = ");
        sb.append(z);
        LJJII(StringBuilderCache.release(sb));
        if (z) {
            VideoItemParams videoItemParams = this.y;
            if (videoItemParams != null) {
                ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
                Fragment fragment = videoItemParams.fragment;
                String eventType = videoItemParams.getEventType();
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "TabLandGuideModule");
                cleanModeCommand.LIZJ();
                cleanModeCommand.LIZ();
                cleanModeCommand.LIZLLL();
                cleanModeCommand.LIZLLL = 2;
                iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, eventType, cleanModeCommand);
                return;
            }
            return;
        }
        VideoItemParams videoItemParams2 = this.y;
        if (videoItemParams2 == null) {
            return;
        }
        ICleanModeService iCleanModeServiceLJJIIJZLJL2 = CleanModeServiceImpl.LJJIIJZLJL();
        Fragment fragment2 = videoItemParams2.fragment;
        String eventType2 = videoItemParams2.getEventType();
        CleanModeCommand cleanModeCommand2 = new CleanModeCommand(false, "TabLandGuideModule");
        cleanModeCommand2.LIZJ();
        cleanModeCommand2.LIZ();
        cleanModeCommand2.LIZLLL();
        cleanModeCommand2.LIZLLL = 2;
        iCleanModeServiceLJJIIJZLJL2.toggleCleanMode(fragment2, eventType2, cleanModeCommand2);
    }

    public final void LJJIII(UrlModel urlModel) {
        DuxImageView duxImageView = null;
        if (urlModel != null) {
            DuxImageView duxImageView2 = this.l;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickIcon");
                duxImageView2 = null;
            }
            CJPayViewExtensionsKt.viewVisible(duxImageView2);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(C085A.LIZIZ(6));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            DisplayMetrics displayMetrics = C09IS.LIZ;
            DuxImageView duxImageView3 = this.l;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickIcon");
                duxImageView3 = null;
            }
            lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(duxImageView3));
            DuxImageView duxImageView4 = this.l;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickIcon");
            } else {
                duxImageView = duxImageView4;
            }
            lightenImageRequestBuilderLoad.intoImageView(duxImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        DuxImageView duxImageView5 = this.l;
        if (duxImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickIcon");
        } else {
            duxImageView = duxImageView5;
        }
        CJPayViewExtensionsKt.viewGone(duxImageView);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        this.g = view;
        View view2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zwm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zwk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.g;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zwn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view5 = this.g;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zwi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view6 = this.g;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view2 = view6;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zwh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        IMFPageAbility iMFPageAbility;
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return 8;
        }
        Aweme aweme = ((VideoItemParams) qModel).getAweme();
        Intrinsics.checkNotNull(aweme);
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (C20191113sg.LJ(aweme) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.XP0() == 0) {
            boolean zLIZLLL = C20191113sg.LIZLLL(aweme);
            Lazy lazy = TabLandGuideStrategy.LIZ;
            Pair pairLIZ = TabLandGuideStrategy.LIZ();
            if (!((Boolean) pairLIZ.getFirst()).booleanValue()) {
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                String strLIZIZ = C20191113sg.LIZIZ(aweme);
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                EventBusWrapper.post(new C13IA(aid, str, (TabLandNotShowReason) pairLIZ.getSecond()));
            }
            if (((Boolean) pairLIZ.getFirst()).booleanValue() && zLIZLLL) {
                return 0;
            }
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.13ry] */
    public TabLandGuideModule(View mRootView) {
        super(R.id.zwl);
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.a = mRootView;
        this.b = R.id.zwl;
        this.c = "TabLandGuideModule";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 119));
        this.f9983m = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(428));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(259));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 120));
        this.p = new AObjectS162S0100000_24(this, 64);
        this.v = new AtomicBoolean(false);
        this.w = TabLandGuideDirection.UnKnow;
        this.B = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        this.C = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.D = new TabLandGuideModule$tabLandGuideQuickMudulePresenter$1(this);
        this.E = new FeedPlayContextObserver() { // from class: X.13ry
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.G0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                String aid;
                Integer num;
                int duration;
                Aweme aweme;
                Video video;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (this.a.A < param.LJFF()) {
                    this.a.A = param.LJFF();
                }
                TabLandGuideModule tabLandGuideModule = this.a;
                if (tabLandGuideModule.y != null) {
                    String strLIZJ = param.LIZJ();
                    VideoItemParams videoItemParams = tabLandGuideModule.y;
                    Intrinsics.checkNotNull(videoItemParams);
                    Aweme aweme2 = videoItemParams.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, aid) && !tabLandGuideModule.v.get() && tabLandGuideModule.q != null && (num = tabLandGuideModule.s) != null) {
                        num.intValue();
                        if (tabLandGuideModule.f9984t != null) {
                            float fLJFF = (param.LJFF() / 100) * (param.LIZLLL() / 1000.0f);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cur curPlayTime ");
                            sb.append(fLJFF);
                            tabLandGuideModule.LJJII(StringBuilderCache.release(sb));
                            Intrinsics.checkNotNull(tabLandGuideModule.f9984t);
                            if (fLJFF >= r0.intValue()) {
                                EventBusWrapper.post(TabLandGuideTriggerEventType.PlayDuration);
                                tabLandGuideModule.LJJ();
                                tabLandGuideModule.v.set(true);
                            }
                        }
                        if (tabLandGuideModule.u != null) {
                            VideoItemParams videoItemParams2 = tabLandGuideModule.y;
                            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (video = aweme.getVideo()) != null) {
                                duration = video.getDuration();
                            } else {
                                duration = 0;
                            }
                            Integer num2 = tabLandGuideModule.u;
                            Intrinsics.checkNotNull(num2);
                            if (duration < num2.intValue() * 1000) {
                                return;
                            }
                        }
                        float fLJFF2 = param.LJFF();
                        Intrinsics.checkNotNull(tabLandGuideModule.s);
                        if (fLJFF2 - r0.intValue() < 0.01d) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("post trigger player progress for ");
                        sb2.append(TabLandGuideType.Recomment2OtherTab);
                        tabLandGuideModule.LJJII(StringBuilderCache.release(sb2));
                        EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                        tabLandGuideModule.LJJ();
                        tabLandGuideModule.v.set(true);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                String aid;
                Integer num;
                int duration;
                Aweme aweme;
                Video video;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                TabLandGuideModule tabLandGuideModule = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onplayCompletedFirst ,aid = ");
                VideoItemParams videoItemParams = this.a.y;
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                tabLandGuideModule.LJJII(StringBuilderCache.release(sb));
                TabLandGuideModule tabLandGuideModule2 = this.a;
                tabLandGuideModule2.A = 100.0f;
                if (tabLandGuideModule2.v.get()) {
                    return;
                }
                TabLandGuideModule tabLandGuideModule3 = this.a;
                if (tabLandGuideModule3.q != null && (num = tabLandGuideModule3.s) != null) {
                    num.intValue();
                    TabLandGuideModule tabLandGuideModule4 = this.a;
                    if (tabLandGuideModule4.u != null) {
                        VideoItemParams videoItemParams2 = tabLandGuideModule4.y;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (video = aweme.getVideo()) != null) {
                            duration = video.getDuration();
                        } else {
                            duration = 0;
                        }
                        Integer num2 = this.a.u;
                        Intrinsics.checkNotNull(num2);
                        if (duration < num2.intValue() * 1000) {
                            EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                            this.a.LJJ();
                            this.a.v.set(true);
                            return;
                        }
                    }
                    Integer num3 = this.a.s;
                    if (num3 != null && num3.intValue() == 100) {
                        TabLandGuideModule tabLandGuideModule5 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("post trigger player progress for ");
                        this.a.getClass();
                        sb2.append(TabLandGuideType.Recomment2OtherTab);
                        tabLandGuideModule5.LJJII(StringBuilderCache.release(sb2));
                        EventBusWrapper.post(TabLandGuideTriggerEventType.PlayProgress);
                        this.a.LJJ();
                        this.a.v.set(true);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d09d1);
    }

    @Override // X.InterfaceC20191313si
    public final void nc1(boolean z, TabLandGuideTriggerEventType tabLandGuideTriggerEventType) {
        boolean z2;
        String aid;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        String aid2;
        Object second;
        Aweme aweme2;
        InterfaceC1668770tQ0 interfaceC1668770tQ0;
        String aid3;
        Aweme aweme3;
        String aid4;
        Aweme aweme4;
        Aweme aweme5;
        FragmentActivity fragmentActivityRequireActivity;
        String eventType;
        Fragment fragment;
        Fragment fragment2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTabLandGuideLanding ");
        sb.append(z);
        LJJII(StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = this.y;
        if (videoItemParams != null && (fragment2 = videoItemParams.fragment) != null && fragment2.isAdded()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String aid5 = null;
        if (z2) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            VideoItemParams videoItemParams2 = this.y;
            if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null) {
                fragmentActivityRequireActivity = fragment.requireActivity();
            } else {
                fragmentActivityRequireActivity = null;
            }
            VideoItemParams videoItemParams3 = this.y;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivityRequireActivity, eventType);
            if (pinchViewModel != null && pinchViewModel.Eg1()) {
                return;
            }
        }
        if (LJIL().getVisibility() == 0) {
            if (z) {
                return;
            }
        } else if (z) {
            if (this.y == null) {
                return;
            }
            if (this.z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("had show before for same aid ");
                VideoItemParams videoItemParams4 = this.y;
                if (videoItemParams4 != null && (aweme5 = videoItemParams4.getAweme()) != null) {
                    aid5 = aweme5.getAid();
                }
                sb2.append(aid5);
                LJJII(StringBuilderCache.release(sb2));
                return;
            }
            C905303Yy c905303Yy = FeedTabLandingExperiment.LIZ;
            String str = "";
            if (!FeedTabLandingExperiment.LIZ(this.q)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("don't in exp for ");
                sb3.append(this.q);
                LJJII(StringBuilderCache.release(sb3));
                VideoItemParams videoItemParams5 = this.y;
                if (videoItemParams5 == null || (aweme4 = videoItemParams5.getAweme()) == null || (aid4 = aweme4.getAid()) == null) {
                    aid4 = "";
                }
                String str2 = this.q;
                if (str2 != null) {
                    str = str2;
                }
                EventBusWrapper.post(new C13IA(aid4, str, TabLandNotShowReason.NotHitAb));
                return;
            }
            VideoItemParams videoItemParams6 = this.y;
            if (videoItemParams6 != null && (interfaceC1659530tB6 = videoItemParams6.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                VideoItemParams videoItemParams7 = this.y;
                if (videoItemParams7 != null && (interfaceC1668770tQ0 = videoItemParams7.mECVideoViewHolder) != null && interfaceC1668770tQ0.isVisible()) {
                    ALog.i(this.c, "because mECVideoViewHolder showing , don't show tabland guide");
                    VideoItemParams videoItemParams8 = this.y;
                    if (videoItemParams8 == null || (aweme3 = videoItemParams8.getAweme()) == null || (aid3 = aweme3.getAid()) == null) {
                        aid3 = "";
                    }
                    String str3 = this.q;
                    if (str3 != null) {
                        str = str3;
                    }
                    EventBusWrapper.post(new C13IA(aid3, str, TabLandNotShowReason.ECCardShowing));
                    return;
                }
                Lazy lazy = TabLandGuideStrategy.LIZ;
                Pair pairLIZ = TabLandGuideStrategy.LIZ();
                String str4 = this.q;
                if (str4 == null) {
                    str4 = "none";
                }
                Pair pairLIZJ = TabLandGuideStrategy.LIZJ(str4);
                if (((Boolean) pairLIZ.getFirst()).booleanValue() && ((Boolean) pairLIZJ.getFirst()).booleanValue()) {
                    TabLandGuideDirection tabLandGuideDirectionLJIIZILJ = LJIIZILJ();
                    this.w = tabLandGuideDirectionLJIIZILJ;
                    if (tabLandGuideDirectionLJIIZILJ == TabLandGuideDirection.UnKnow) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.async$default(this.C, null, null, new TabLandGuideModule$showOrhide$2$1(this, tabLandGuideTriggerEventType, null), 3, null);
                    this.z = true;
                    return;
                }
                VideoItemParams videoItemParams9 = this.y;
                if (videoItemParams9 == null || (aweme2 = videoItemParams9.getAweme()) == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                String str5 = this.q;
                if (str5 != null) {
                    str = str5;
                }
                if (((Boolean) pairLIZ.getFirst()).booleanValue()) {
                    second = pairLIZJ.getSecond();
                } else {
                    second = pairLIZ.getSecond();
                }
                EventBusWrapper.post(new C13IA(aid2, str, (TabLandNotShowReason) second));
                return;
            }
            LJJII("because cur vh is not selected ,so don't show");
            VideoItemParams videoItemParams10 = this.y;
            if (videoItemParams10 == null || (aweme = videoItemParams10.getAweme()) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            String str6 = this.q;
            if (str6 != null) {
                str = str6;
            }
            EventBusWrapper.post(new C13IA(aid, str, TabLandNotShowReason.VideoNotShow));
            return;
        }
        BuildersKt__Builders_commonKt.async$default(this.C, null, null, new TabLandGuideModule$showOrhide$3(this, null), 3, null);
    }
}
