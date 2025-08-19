package com.ss.android.ugc.aweme.feed.anchor.framework;

import X.AbstractC1321470kNq;
import X.AbstractC21640019fn;
import X.AnonymousClass0857;
import X.C02FS;
import X.C03AQ;
import X.C1007470cDO;
import X.C1025120cfr;
import X.C1033390ctC;
import X.C1080250e6m;
import X.C1348690l5k;
import X.C1655800t55;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C1701720uH9;
import X.C1701730uHA;
import X.C1BN0;
import X.C20200013u7;
import X.C20201513uM;
import X.C20224913y8;
import X.C21638419fX;
import X.C21638519fY;
import X.C21638719fa;
import X.C21639719fk;
import X.C21640119fo;
import X.C21640219fp;
import X.C21640319fq;
import X.C21640919fw;
import X.C21641019fx;
import X.C21641119fy;
import X.C21641219fz;
import X.C513820Jyj;
import X.CallableC1080270e6o;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC1672090tVM;
import X.InterfaceC21562519Ka;
import X.InterfaceC21638619fZ;
import X.InterfaceC807190Vek;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import X.InterfaceC987230bgk;
import X.InterpolatorC836940Wld;
import X.RunnableC20200213u9;
import X.ViewOnLayoutChangeListenerC21641919g6;
import Y.ACListenerS41S0300000_44;
import Y.ACallableS431S0100000_44;
import Y.AObjectS170S0100000_33;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.AnchorDescTextView;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorFrameworkItemTag;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorAnimationOpt;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorDoubleLineAnimationIdlUpdate;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkOverwriteSourceEnable;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkPageSelectedOnUiThread;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkProtectAweme;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.TemplateAnchorLineHeightAdapt;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorDoubleLineReverse;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorDoubleLineRevertHelperEnable;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorDoubleLineRevertHelperPreload;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorEnableFilterAds;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkExtension;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.FeedAnchorUnregisteredRevertHelper;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.ModuleTypeEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckExp;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorDisplayControl;
import com.ss.ugc.aweme.AnchorIconInfo;
import com.ss.ugc.aweme.AnchorPreSeparator;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.AnchorTextStyle;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS155S0110000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS98S0210000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class FeedAnchorFrameworkPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC21562519Ka, InterfaceC860503Hs> implements InterfaceC21562519Ka, InterfaceC1672090tVM, InterfaceC21638619fZ, ByteXGenericLifecycleObserver {
    public boolean A;
    public boolean B;
    public ValueAnimator C;
    public RunnableC20200213u9 D;
    public long E;
    public boolean F;
    public final Lazy G;
    public final Lazy H;
    public final ViewOnLayoutChangeListenerC21641919g6 I;

    /* renamed from: J, reason: collision with root package name */
    public final C21640319fq f9792J;
    public final C1655800t55 K;
    public final AObjectS170S0100000_33 L;
    public final C20200013u7 M;
    public final C1701730uHA N;

    /* renamed from: O, reason: collision with root package name */
    public final C21638519fY f9793O;
    public final C21638419fX P;
    public final QUIModuleBusinessScene d;
    public IFeedAnchorFrameworkService e;
    public CommonAnchorBasicInfoStruct f;
    public Aweme g;
    public FeedItemFragmentVM h;
    public C20224913y8 i;
    public C21639719fk j;
    public final C21638719fa k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f9794m;
    public LinearLayout n;
    public RemoteImageView o;
    public DuxTextView p;
    public View q;
    public DuxTextView r;
    public AnchorDescTextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f9795t;
    public DuxTextView u;
    public View v;
    public DuxTextView w;
    public DuxTextView x;
    public View y;
    public DuxTextView z;

    @Override // X.InterfaceC1672090tVM
    public final String LLJJJJ() {
        return "anchor";
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final InterfaceC861103Hy T() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1672090tVM
    public final Aweme G() {
        return this.g;
    }

    @Override // X.InterfaceC21638619fZ
    public final Aweme LLJILJIL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC21562519Ka> U() {
        return InterfaceC21562519Ka.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC860503Hs> W() {
        return InterfaceC860503Hs.class;
    }

    @Override // X.InterfaceC21562519Ka
    public final AnchorAnimation E() {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
        if (commonAnchorBasicInfoStruct != null) {
            return commonAnchorBasicInfoStruct.animation;
        }
        return null;
    }

    @Override // X.InterfaceC1672090tVM
    public final void LJLIL() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final InterfaceC987230bgk c0() {
        return (InterfaceC987230bgk) this.H.getValue();
    }

    @Override // X.InterfaceC21562519Ka
    public final AnchorTextInfo LLL() {
        AnchorTextInfo anchorTextInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.subDesc) != null) {
            if (anchorTextInfo.textStyle == null) {
                AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
                anchorTextInfo.textStyle = C21640119fo.LIZLLL;
            }
            if (anchorTextInfo.preSeparator == null) {
                AnchorTextStyle anchorTextStyle2 = C21640119fo.LIZ;
                anchorTextInfo.preSeparator = C21640119fo.LJIIIIZZ;
            }
            return anchorTextInfo;
        }
        return null;
    }

    @Override // X.InterfaceC21562519Ka
    public final C1033390ctC LLLIIII() {
        DuxTextView duxTextView = this.u;
        boolean z = false;
        if (duxTextView != null && duxTextView.getVisibility() == 0) {
            z = true;
        }
        return new C1033390ctC(z, this.A, this.B);
    }

    @Override // X.InterfaceC1672090tVM
    public final Object LLLLZLL() {
        CharSequence text;
        DuxTextView duxTextView = this.p;
        if (duxTextView != null && (text = duxTextView.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    public final boolean b0() {
        C21639719fk c21639719fk;
        if (this.A || ((c21639719fk = this.j) != null && c21639719fk.LIZIZ(ModuleTypeEnum.SubDesc))) {
            return true;
        }
        DuxTextView duxTextView = this.u;
        if (duxTextView != null && duxTextView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21562519Ka
    public final C1007470cDO e() {
        IFeedAnchorFrameworkService iFeedAnchorFrameworkService = this.e;
        if (iFeedAnchorFrameworkService != null) {
            iFeedAnchorFrameworkService.LJII();
        }
        return C1080250e6m.LIZ(this.videoItemParams, true, b0(), this.d, this.g);
    }

    public final boolean f0() {
        Lazy lazy = FeedAnchorEnableFilterAds.LIZ;
        Aweme aweme = this.g;
        if (!((Boolean) FeedAnchorEnableFilterAds.LIZ.getValue()).booleanValue() || aweme == null || !aweme.isAd()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21562519Ka
    public final AnchorTextInfo getSuffix() {
        AnchorTextInfo anchorTextInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.suffix) != null) {
            if (anchorTextInfo.textStyle == null) {
                AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
                anchorTextInfo.textStyle = C21640119fo.LJ;
            }
            if (anchorTextInfo.preSeparator == null) {
                AnchorTextStyle anchorTextStyle2 = C21640119fo.LIZ;
                anchorTextInfo.preSeparator = C21640119fo.LJFF;
            }
            return anchorTextInfo;
        }
        return null;
    }

    @Override // X.InterfaceC1672090tVM
    public final boolean isAvailable() {
        DuxTextView duxTextView;
        CharSequence text;
        DuxTextView duxTextView2 = this.p;
        if (duxTextView2 != null && duxTextView2.getVisibility() == 0 && (duxTextView = this.p) != null && (text = duxTextView.getText()) != null && text.length() > 0) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ComponentActivity componentActivity;
        LifecycleOwner lifecycleOwnerLIZIZ;
        Lifecycle lifecycle;
        C02FS.LIZJ.clear();
        Context context = getQContext().context();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycleOwnerLIZIZ = AnonymousClass0857.LIZIZ(componentActivity, this.videoItemParams)) != null && (lifecycle = lifecycleOwnerLIZIZ.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final void k0() {
        Integer type;
        AnchorInfo anchorInfo;
        Task.call(new ACallableS431S0100000_44(this, 1), MobClickHelper.getExecutorService());
        C1080250e6m.LJFF(this.videoItemParams, this.d, "common_anchor");
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme = this.g;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        C1080250e6m.LJI(videoItemParams, aweme, type);
    }

    public final void q0() {
        if (!FeedAnchorDoubleLineAnimationIdlUpdate.LIZ()) {
            if (this.A) {
                View view = this.f9795t;
                if (view != null) {
                    C21640219fp.LIZJ(8, view);
                }
                DuxTextView duxTextView = this.u;
                if (duxTextView != null) {
                    C21640219fp.LIZJ(8, duxTextView);
                }
            } else {
                this.B = true;
            }
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.getLayoutParams().height = -2;
        }
    }

    @Override // X.InterfaceC21562519Ka
    @Deprecated(message = "迁移至resetAnchorAnimation")
    public final void LLIIIL() {
        AbstractC21640019fn abstractC21640019fn;
        View view;
        View view2 = null;
        if (FeedAnchorDoubleLineAnimationIdlUpdate.LIZ()) {
            C21639719fk c21639719fk = this.j;
            if (c21639719fk != null) {
                ModuleTypeEnum moduleTypeEnum = ModuleTypeEnum.SubDesc;
                Intrinsics.checkNotNullParameter(moduleTypeEnum, "moduleTypeEnum");
                Map<ModuleTypeEnum, AbstractC21640019fn> map = c21639719fk.LIZ;
                if (map != null) {
                    int i = C21641019fx.LIZ[moduleTypeEnum.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                AbstractC21640019fn abstractC21640019fn2 = (AbstractC21640019fn) ((LinkedHashMap) map).get(ModuleTypeEnum.Suffix);
                                if (abstractC21640019fn2 != null) {
                                    C21640919fw c21640919fw = c21639719fk.LIZJ;
                                    if (c21640919fw != null) {
                                        view2 = c21640919fw.LIZJ;
                                    }
                                    abstractC21640019fn2.LIZLLL(view2, new View[0]);
                                }
                            }
                        } else {
                            AbstractC21640019fn abstractC21640019fn3 = (AbstractC21640019fn) ((LinkedHashMap) map).get(moduleTypeEnum);
                            if (abstractC21640019fn3 != null) {
                                C21640919fw c21640919fw2 = c21639719fk.LIZJ;
                                if (c21640919fw2 != null) {
                                    view = c21640919fw2.LJFF;
                                } else {
                                    view = null;
                                }
                                View[] viewArr = new View[1];
                                if (c21640919fw2 != null) {
                                    view2 = c21640919fw2.LJII;
                                }
                                viewArr[0] = view2;
                                abstractC21640019fn3.LIZLLL(view, viewArr);
                            }
                        }
                    } else {
                        AbstractC21640019fn abstractC21640019fn4 = (AbstractC21640019fn) ((LinkedHashMap) map).get(ModuleTypeEnum.Anchor);
                        if (abstractC21640019fn4 != null) {
                            C21640919fw c21640919fw3 = c21639719fk.LIZJ;
                            if (c21640919fw3 != null) {
                                view2 = c21640919fw3.LIZ;
                            }
                            abstractC21640019fn4.LIZLLL(view2, new View[0]);
                        }
                    }
                }
                Map<ModuleTypeEnum, AbstractC21640019fn> map2 = c21639719fk.LIZ;
                if (map2 != null && (abstractC21640019fn = (AbstractC21640019fn) ((LinkedHashMap) map2).get(moduleTypeEnum)) != null) {
                    abstractC21640019fn.LIZ();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.B) {
            return;
        }
        q0();
        this.B = false;
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.C = null;
        this.D = null;
    }

    public final void d0() {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        DuxTextView duxTextView5 = this.p;
        if (duxTextView5 != null && duxTextView5.getVisibility() == 8 && (duxTextView4 = this.r) != null) {
            C21640219fp.LIZJ(8, duxTextView4);
        }
        DuxTextView duxTextView6 = this.u;
        if (duxTextView6 != null && duxTextView6.getVisibility() == 8 && (duxTextView3 = this.z) != null && duxTextView3.getVisibility() == 0) {
            DuxTextView duxTextView7 = this.z;
            if (duxTextView7 != null) {
                C21640219fp.LIZJ(8, duxTextView7);
            }
            View view = this.y;
            if (view != null) {
                C21640219fp.LIZJ(8, view);
            }
        }
        DuxTextView duxTextView8 = this.u;
        if (duxTextView8 != null && duxTextView8.getVisibility() == 0 && (duxTextView = this.w) != null && duxTextView.getVisibility() == 0 && (duxTextView2 = this.z) != null && duxTextView2.getVisibility() == 0) {
            DuxTextView duxTextView9 = this.w;
            if (duxTextView9 != null) {
                C21640219fp.LIZJ(8, duxTextView9);
            }
            DuxTextView duxTextView10 = this.x;
            if (duxTextView10 != null) {
                C21640219fp.LIZJ(8, duxTextView10);
            }
            View view2 = this.v;
            if (view2 != null) {
                C21640219fp.LIZJ(8, view2);
            }
        }
        LinearLayout linearLayout = this.f9794m;
        if (linearLayout != null) {
            DuxTextView duxTextView11 = this.z;
            if (duxTextView11 != null && duxTextView11.getVisibility() == 0) {
                IMExtKt.LJIILLIIL(1.0f, linearLayout);
                linearLayout.getLayoutParams().width = 0;
            } else {
                IMExtKt.LJIILLIIL(0.0f, linearLayout);
                linearLayout.getLayoutParams().width = -2;
            }
        }
        q0();
    }

    public final void e0() {
        MaxWidthFrameLayout maxWidthFrameLayout;
        View view = getView();
        if ((view instanceof MaxWidthFrameLayout) && (maxWidthFrameLayout = (MaxWidthFrameLayout) view) != null) {
            maxWidthFrameLayout.a = this.g;
        }
        this.l = getQuery().find(R.id.pfm).viewNullable();
        this.f9794m = (LinearLayout) getQuery().find(R.id.pfp).viewNullable();
        this.n = (LinearLayout) getQuery().find(R.id.pfo).viewNullable();
        this.o = (RemoteImageView) getQuery().find(R.id.msu).viewNullable();
        this.p = (DuxTextView) getQuery().find(R.id._10a_res_0x7f0ab5e5).viewNullable();
        this.q = getQuery().find(R.id.pfn).viewNullable();
        this.r = (DuxTextView) getQuery().find(R.id._1z8_res_0x7f0ab5df).viewNullable();
        this.s = (AnchorDescTextView) getQuery().find(R.id._1z7_res_0x7f0ab5de).viewNullable();
        this.f9795t = getQuery().find(R.id.pfr).viewNullable();
        this.u = (DuxTextView) getQuery().find(R.id._1z__res_0x7f0ab5e2).viewNullable();
        this.v = getQuery().find(R.id.pfs).viewNullable();
        this.w = (DuxTextView) getQuery().find(R.id._1z__res_0x7f0ab5e3).viewNullable();
        this.x = (DuxTextView) getQuery().find(R.id._1z__res_0x7f0ab5e4).viewNullable();
        this.y = getQuery().find(R.id.pfq).viewNullable();
        this.z = (DuxTextView) getQuery().find(R.id._1z9_res_0x7f0ab5e0).viewNullable();
        Query queryFind = getQuery().find(R.id._1z__res_0x7f0ab5e1);
        if (queryFind != null) {
            queryFind.visibility(8);
        }
    }

    @Override // X.C818150VwQ
    public void unBindSafe() {
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        String aid;
        FeedPlayerContext feedPlayerContext;
        AnchorTextInfo anchorTextInfo;
        MaxWidthFrameLayout maxWidthFrameLayout;
        Collection<AbstractC21640019fn> collectionValues;
        C21640919fw c21640919fw;
        View view;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData qLiveData;
        IFeedAnchorFrameworkService iFeedAnchorFrameworkService;
        AnchorTextInfo anchorTextInfo2;
        super.unBindSafe();
        super.mustUnbind();
        C21638719fa c21638719fa = this.k;
        c21638719fa.LIZ = null;
        c21638719fa.LIZLLL = null;
        c21638719fa.LIZIZ = 0L;
        c21638719fa.LIZJ = false;
        EventBusWrapper.unregister(c21638719fa);
        c21638719fa.LJ = null;
        Aweme aweme = this.g;
        if (aweme != null) {
            aweme.setShowCommonAnchorType(-1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[anchor v2 onAsyncUnBind]anchor name = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
        if (commonAnchorBasicInfoStruct != null) {
            str = commonAnchorBasicInfoStruct.name;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",type = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
        if (commonAnchorBasicInfoStruct2 != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct2.type);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",title = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = this.f;
        if (commonAnchorBasicInfoStruct3 != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) != null) {
            str2 = anchorTextInfo2.content;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append('@');
        sb.append(System.identityHashCode(this));
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        View view2 = this.l;
        if (view2 != null) {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4 = this.f;
            if (commonAnchorBasicInfoStruct4 != null && (iFeedAnchorFrameworkService = this.e) != null) {
                VideoItemParams videoItemParams = this.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
                iFeedAnchorFrameworkService.LJIJJ(view2, videoItemParams, this.d, commonAnchorBasicInfoStruct4);
            }
            view2.setVisibility(8);
            if (FeedConsistencyCheckExp.LIZ("anchor") && (feedItemFragmentVM = this.h) != null && (qLiveData = (QLiveData) feedItemFragmentVM.Y6.getValue()) != null) {
                qLiveData.postValue(TuplesKt.to(Boolean.FALSE, this));
            }
        } else {
            EnsureManager.ensureNotReachHere("unBindButAnchorViewNull");
        }
        C21639719fk c21639719fk = this.j;
        if (c21639719fk != null) {
            Map<ModuleTypeEnum, AbstractC21640019fn> map = c21639719fk.LIZ;
            if (map != null && (collectionValues = ((LinkedHashMap) map).values()) != null) {
                for (AbstractC21640019fn abstractC21640019fn : collectionValues) {
                    Runnable runnable = abstractC21640019fn.LIZIZ;
                    if (runnable != null && (c21640919fw = c21639719fk.LIZJ) != null && (view = c21640919fw.LIZ) != null) {
                        TimonTransmit.android_view_View_removeCallbacks(view, runnable);
                    }
                    abstractC21640019fn.LJI();
                }
            }
            c21639719fk.LIZ = null;
            c21639719fk.LIZJ = null;
            c21639719fk.LIZLLL = false;
            c21639719fk.LIZIZ = "";
        }
        this.j = null;
        DuxTextView duxTextView = this.p;
        if (duxTextView != null) {
            duxTextView.removeOnLayoutChangeListener(this.I);
        }
        this.g = null;
        this.e = null;
        this.f = null;
        this.l = null;
        DuxTextView duxTextView2 = this.p;
        if (duxTextView2 != null) {
            duxTextView2.setText("");
        }
        this.p = null;
        this.q = null;
        this.r = null;
        AnchorDescTextView anchorDescTextView = this.s;
        if (anchorDescTextView != null) {
            anchorDescTextView.i = null;
            anchorDescTextView.j = false;
        }
        this.s = null;
        this.f9795t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.y = null;
        this.z = null;
        this.A = false;
        this.B = false;
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.C = null;
        this.D = null;
        View view3 = getView();
        if ((view3 instanceof MaxWidthFrameLayout) && (maxWidthFrameLayout = (MaxWidthFrameLayout) view3) != null) {
            maxWidthFrameLayout.a = null;
        }
        StringBuilder sb2 = new StringBuilder("移除监听,title = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct5 = this.f;
        if (commonAnchorBasicInfoStruct5 != null && (anchorTextInfo = commonAnchorBasicInfoStruct5.title) != null) {
            str3 = anchorTextInfo.content;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(",aid =");
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append('@');
        sb2.append(System.identityHashCode(this));
        C21641219fz.LIZ(sb2.toString());
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.M);
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (feedItemFragmentVM2 != null) {
            feedItemFragmentVM2.b.removeObserver(this.f9792J);
            feedItemFragmentVM2.p.removeObserver(this.K);
            feedItemFragmentVM2.P3.removeObserver(this.K);
            feedItemFragmentVM2.M4.removeObserver(this.P);
            feedItemFragmentVM2.N4.removeObserver(this.f9793O);
        }
        QContext qContext2 = getQContext();
        C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        C1655810t56 c1655810t56 = (C1655810t56) qContext2.asyncVmOfFragment(C1655810t56.class, feedItemFragment2);
        if (c1655810t56 != null) {
            c1655810t56.B.removeObserver(this.L);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(this.N);
        }
        C1701720uH9.LIZIZ.LJ("unbind");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Z() {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter.Z():void");
    }

    public static boolean E0(AnchorTextInfo anchorTextInfo) {
        String str;
        String str2;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        if (str == null || (str2 = anchorTextInfo.content) == null || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1672090tVM
    public final Object LLIIJLIL(Aweme aweme) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.title) != null) {
            return anchorTextInfo.content;
        }
        return null;
    }

    @Override // X.InterfaceC21562519Ka
    public final void LLLLZLLLI(AnchorTextInfo anchorTextInfo) {
        MapModeKtxKt.runOnUiThread(getQuery(), 0L, new ALambdaS569S0200000_44(anchorTextInfo, this, 36));
    }

    public final void i0(String str) {
        VideoItemParams videoItemParams = this.videoItemParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception_scene_");
        sb.append(str);
        C1080250e6m.LJ(videoItemParams, StringBuilderCache.release(sb), true, this.d);
    }

    public void x0(AnchorIconInfo anchorIconInfo) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        UrlModel urlModel;
        RemoteImageView remoteImageView;
        if (anchorIconInfo != null && (urlModel = anchorIconInfo.iconUrl) != null && (remoteImageView = this.o) != null) {
            FrescoHelper.LJIIJJI(urlModel, remoteImageView);
            Y(remoteImageView, this.f, false);
        }
        if (FeedAnchorFrameworkOverwriteSourceEnable.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null) {
            commonAnchorBasicInfoStruct.icon = anchorIconInfo;
        }
    }

    public void B0(AnchorTextInfo anchorTextInfo) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        v0(null, this.p, anchorTextInfo, C21640119fo.LIZ, true, AnchorFrameworkItemTag.Title);
        Y(this.p, this.f, false);
        if (FeedAnchorFrameworkOverwriteSourceEnable.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null) {
            commonAnchorBasicInfoStruct.title = anchorTextInfo;
        }
    }

    public final void D0(String str) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAnimation anchorAnimation;
        String aid;
        View view;
        C21639719fk c21639719fk = this.j;
        if (c21639719fk != null) {
            c21639719fk.LIZLLL(str, StrategyTypeEnum.ShowAfterWatchFullVideo, this.f);
        }
        if (!FeedAnchorDoubleLineAnimationIdlUpdate.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null && anchorAnimation.type == AnchorAnimationType.VideoCompleteObserverControl.getValue() && str != null) {
            Aweme aweme = this.g;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid) && (view = this.l) != null) {
                TimonTransmit.android_view_View_post(view, this.D);
            }
        }
    }

    @Override // X.InterfaceC21638619fZ
    public final void LLJJ(String duration) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        VideoItemParams videoItemParams = this.videoItemParams;
        boolean zB0 = b0();
        duration.toString();
        QUIModuleBusinessScene scene = this.d;
        Aweme aweme = this.g;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Task.call(new CallableC1080270e6o(aweme, videoItemParams, scene, duration, zB0), MobClickHelper.getExecutorService());
    }

    public void w0(AnchorTextInfo anchorTextInfo) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        u0(this.q, this.s, this.r, anchorTextInfo, C21640119fo.LIZIZ, C21640119fo.LIZJ, AnchorFrameworkItemTag.Desc);
        Y(this.q, this.f, false);
        AnchorDescTextView anchorDescTextView = this.s;
        if (anchorDescTextView != null) {
            anchorDescTextView.setImportantForAccessibility(2);
        }
        if (FeedAnchorFrameworkOverwriteSourceEnable.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null) {
            commonAnchorBasicInfoStruct.desc = anchorTextInfo;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.19fq] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0t55] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.13u7] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0uHA] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.19fY] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.19fX] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.19g6] */
    public FeedAnchorFrameworkPresenter(QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.d = mUiModuleBusinessScene;
        this.k = new C21638719fa();
        this.F = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 280));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(468));
        this.I = new View.OnLayoutChangeListener() { // from class: X.19g6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                View view2;
                if (i != i5 && (view2 = this.a.f9795t) != null) {
                    LayoutParamsExtKt.LIZJ(view2, i);
                }
            }
        };
        this.f9792J = new AbstractC1321470kNq<Boolean>() { // from class: X.19fq
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                String str;
                AnchorTextInfo anchorTextInfo;
                boolean zBooleanValue = bool.booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("来自监听,desc = ");
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.a.f;
                String aid = null;
                if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
                    str = anchorTextInfo.content;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(",aid =");
                Aweme aweme = this.a.g;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                sb.append(aid);
                sb.append(",data = ");
                sb.append(zBooleanValue);
                sb.append(" @");
                sb.append(System.identityHashCode(this));
                C21641219fz.LIZ(StringBuilderCache.release(sb));
                if (((Boolean) FeedAnchorFrameworkPageSelectedOnUiThread.LIZ.getValue()).booleanValue()) {
                    MapModeKtxKt.runOnUiThread(this.a.getQuery(), 0L, new ALambdaS155S0110000_44(this.a, zBooleanValue, 0));
                } else {
                    this.a.o0(zBooleanValue);
                }
            }
        };
        this.K = new AbstractC1321470kNq<String>() { // from class: X.0t55
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                String data = str;
                Intrinsics.checkNotNullParameter(data, "data");
                this.a.D0(data);
            }
        };
        this.L = new AObjectS170S0100000_33(this, 161);
        this.M = new FeedPlayContextObserver() { // from class: X.13u7
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.F0 | FeedPlayContextObserver.D0;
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
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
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
            public final void ip(FeedPlayCompletedParam param) {
                String aid;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                AnchorAnimation anchorAnimation;
                AnchorAnimation anchorAnimation2;
                AnchorAnimation anchorAnimation3;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                String id = param.getId();
                Aweme aweme = this.a.g;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(id, aid) && (commonAnchorBasicInfoStruct = this.a.f) != null && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null && anchorAnimation.type == AnchorAnimationType.VideoProgressObserverControl.getValue()) {
                    FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = feedAnchorFrameworkPresenter.f;
                    long j = 0;
                    if (commonAnchorBasicInfoStruct2 != null && (anchorAnimation2 = commonAnchorBasicInfoStruct2.animation) != null && anchorAnimation2.playProgress != 0 && !feedAnchorFrameworkPresenter.B) {
                        long jLJFF = param.LJFF() * param.LJII();
                        FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter2 = this.a;
                        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = feedAnchorFrameworkPresenter2.f;
                        if (commonAnchorBasicInfoStruct3 != null && (anchorAnimation3 = commonAnchorBasicInfoStruct3.animation) != null) {
                            j = anchorAnimation3.playProgress;
                        }
                        if (jLJFF >= j) {
                            View view = feedAnchorFrameworkPresenter2.l;
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, feedAnchorFrameworkPresenter2.D);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayCompleted ");
                            sb.append(param);
                            C21641219fz.LIZ(StringBuilderCache.release(sb));
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam param, String str) {
                String aid;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                AnchorAnimation anchorAnimation;
                AnchorAnimation anchorAnimation2;
                AnchorAnimation anchorAnimation3;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
                Aweme aweme = this.a.g;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid) && (commonAnchorBasicInfoStruct = this.a.f) != null && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null && anchorAnimation.type == AnchorAnimationType.VideoProgressObserverControl.getValue()) {
                    FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = feedAnchorFrameworkPresenter.f;
                    long j = 0;
                    if (commonAnchorBasicInfoStruct2 != null && (anchorAnimation2 = commonAnchorBasicInfoStruct2.animation) != null && anchorAnimation2.playProgress != 0 && !feedAnchorFrameworkPresenter.B) {
                        long jLJ = param.LJ();
                        FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter2 = this.a;
                        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = feedAnchorFrameworkPresenter2.f;
                        if (commonAnchorBasicInfoStruct3 != null && (anchorAnimation3 = commonAnchorBasicInfoStruct3.animation) != null) {
                            j = anchorAnimation3.playProgress;
                        }
                        if (jLJ >= j) {
                            View view = feedAnchorFrameworkPresenter2.l;
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, feedAnchorFrameworkPresenter2.D);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayProgressChanged ");
                            sb.append(param);
                            C21641219fz.LIZ(StringBuilderCache.release(sb));
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.N = new InterfaceC1234520i7b() { // from class: X.0uHA
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                C1701720uH9.LIZIZ.LJ("tabChange");
            }
        };
        this.f9793O = new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.19fY
            @Override // X.AbstractC1321470kNq
            public final void LIZ(C1690660tzJ data) {
                CommonAnchorStruct commonAnchorStruct;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                AnchorAction anchorAction;
                Intrinsics.checkNotNullParameter(data, "data");
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.a.f;
                if (commonAnchorBasicInfoStruct2 != null && (anchorAction = commonAnchorBasicInfoStruct2.action) != null && anchorAction.schemaType == AnchorSchemaType.DetailPageTemplate.getValue()) {
                    return;
                }
                C21638719fa c21638719fa = this.a.k;
                InterfaceC21638619fZ interfaceC21638619fZ = c21638719fa.LIZ;
                Aweme awemeLLJILJIL = null;
                if (interfaceC21638619fZ != null) {
                    awemeLLJILJIL = interfaceC21638619fZ.LLJILJIL();
                }
                if (!(awemeLLJILJIL instanceof Aweme) || awemeLLJILJIL == null || (commonAnchorStruct = awemeLLJILJIL.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null) {
                    return;
                }
                if (ArraysKt___ArraysKt.contains(c21638719fa.LJFF, Integer.valueOf(commonAnchorBasicInfoStruct.type))) {
                    return;
                }
                c21638719fa.LIZJ(DetailPageState.CLOSE_LIFECYCLE);
            }
        };
        this.P = new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.19fX
            @Override // X.AbstractC1321470kNq
            public final void LIZ(C1690660tzJ data) {
                CommonAnchorStruct commonAnchorStruct;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                AnchorAction anchorAction;
                Intrinsics.checkNotNullParameter(data, "data");
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.a.f;
                if (commonAnchorBasicInfoStruct2 != null && (anchorAction = commonAnchorBasicInfoStruct2.action) != null && anchorAction.schemaType == AnchorSchemaType.DetailPageTemplate.getValue()) {
                    return;
                }
                C21638719fa c21638719fa = this.a.k;
                InterfaceC21638619fZ interfaceC21638619fZ = c21638719fa.LIZ;
                Aweme awemeLLJILJIL = null;
                if (interfaceC21638619fZ != null) {
                    awemeLLJILJIL = interfaceC21638619fZ.LLJILJIL();
                }
                if (!(awemeLLJILJIL instanceof Aweme) || awemeLLJILJIL == null || (commonAnchorStruct = awemeLLJILJIL.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null) {
                    return;
                }
                if (ArraysKt___ArraysKt.contains(c21638719fa.LJFF, Integer.valueOf(commonAnchorBasicInfoStruct.type))) {
                    return;
                }
                c21638719fa.LIZJ(DetailPageState.OPEN_LIFECYCLE);
            }
        };
    }

    @Override // X.InterfaceC21562519Ka
    @Deprecated(message = "移动至startAnimationOnStrategyManualControl")
    public final void L(AnchorAnimationType anchorAnimationType) {
        Integer numValueOf;
        String str;
        AnchorAnimation anchorAnimation;
        AnchorTextInfo anchorTextInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务startAnchorAnimation,anchorType = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
        String aid = null;
        if (commonAnchorBasicInfoStruct != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(',');
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
        if (commonAnchorBasicInfoStruct2 != null && (anchorTextInfo = commonAnchorBasicInfoStruct2.desc) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = this.f;
        if (commonAnchorBasicInfoStruct3 != null && (anchorAnimation = commonAnchorBasicInfoStruct3.animation) != null && anchorAnimation.type == AnchorAnimationType.ManualControl.getValue()) {
            if (FeedAnchorDoubleLineAnimationIdlUpdate.LIZ()) {
                C21639719fk c21639719fk = this.j;
                if (c21639719fk != null) {
                    Aweme aweme = this.g;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    c21639719fk.LIZLLL(aid, StrategyTypeEnum.ManualControl, this.f);
                    return;
                }
                return;
            }
            C0(anchorAnimationType);
        }
    }

    @Override // X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        Aweme aweme;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        int i;
        CommonAnchorStruct commonAnchorStruct;
        getQContext().getUiManager();
        super.mustBind(this.videoItemParams, getQContext().getUiManager());
        super.onBindSafe(qModel);
        if (((Boolean) FeedAnchorFrameworkProtectAweme.LIZ.getValue()).booleanValue()) {
            aweme = this.videoItemParams.getAweme().m838clone();
        } else {
            aweme = this.videoItemParams.getAweme();
        }
        this.g = aweme;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        this.f = commonAnchorBasicInfoStruct;
        List<Integer> list = C02FS.LIZ;
        if (commonAnchorBasicInfoStruct != null) {
            i = commonAnchorBasicInfoStruct.type;
        } else {
            i = 0;
        }
        this.e = C02FS.LIZ(i);
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.19Ya
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                Aweme aweme2 = feedAnchorFrameworkPresenter.g;
                if (aweme2 != null) {
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = feedAnchorFrameworkPresenter.f;
                    if (commonAnchorBasicInfoStruct2 != null) {
                        i2 = commonAnchorBasicInfoStruct2.type;
                    } else {
                        i2 = -1;
                    }
                    aweme2.setShowCommonAnchorType(i2);
                }
                FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter2 = this.a;
                AbstractC21596919Xg abstractC21596919XgLIZ = C21596819Xf.LIZ(this.a.getQContext().context(), feedAnchorFrameworkPresenter2.g, feedAnchorFrameworkPresenter2.videoItemParams.getEventType(), this.a.videoItemParams.getPageType());
                Aweme aweme3 = this.a.g;
                if (aweme3 != null) {
                    aweme3.setAnchorType(abstractC21596919XgLIZ.a);
                }
                C1318760kJT c1318760kJT = this.a.videoItemParams.mDataCenter;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Integer.valueOf(abstractC21596919XgLIZ.a), "show_poi_distance");
                }
            }
        });
        Z();
    }

    public final void z0(AnchorTextInfo anchorTextInfo) {
        String str;
        String str2;
        String str3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSuffixInner ");
        String aid = null;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(' ');
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
        if (commonAnchorBasicInfoStruct2 != null) {
            str2 = commonAnchorBasicInfoStruct2.name;
        } else {
            str2 = null;
        }
        sb.append(str2);
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = this.f;
        if (commonAnchorBasicInfoStruct3 != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct3.suffix) != null) {
            str3 = anchorTextInfo2.content;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(" aid=");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        u0(this.v, this.w, this.x, anchorTextInfo, C21640119fo.LJ, C21640119fo.LJFF, AnchorFrameworkItemTag.Suffix);
        Y(this.v, this.f, false);
        if (FeedAnchorFrameworkOverwriteSourceEnable.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null) {
            commonAnchorBasicInfoStruct.suffix = anchorTextInfo;
        }
    }

    @Override // X.InterfaceC21562519Ka
    @Deprecated(message = "移动至setAnimationOnStrategyManualControl")
    public final void k(AnchorAnimation anchorAnimation) {
        Integer numValueOf;
        AnchorDisplayControl anchorDisplayControl;
        Boolean boolValueOf;
        AbstractC21640019fn abstractC21640019fnLIZJ;
        if (FeedAnchorDoubleLineAnimationIdlUpdate.LIZ()) {
            StrategyTypeEnum strategyTypeEnum = null;
            if (anchorAnimation != null) {
                numValueOf = Integer.valueOf(anchorAnimation.type);
            } else {
                numValueOf = null;
            }
            int value = AnchorAnimationType.ManualControl.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                ModuleTypeEnum moduleTypeEnum = ModuleTypeEnum.SubDesc;
                Intrinsics.checkNotNullParameter(moduleTypeEnum, "moduleTypeEnum");
                C21639719fk c21639719fk = this.j;
                if (c21639719fk != null) {
                    if (c21639719fk.LIZ == null) {
                        c21639719fk.LIZ = new LinkedHashMap();
                    }
                    Map<ModuleTypeEnum, AbstractC21640019fn> map = c21639719fk.LIZ;
                    if (map != null) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                        if (linkedHashMap.get(moduleTypeEnum) == null && (abstractC21640019fnLIZJ = c21639719fk.LIZJ(moduleTypeEnum)) != null) {
                            map.put(moduleTypeEnum, abstractC21640019fnLIZJ);
                        }
                        AbstractC21640019fn abstractC21640019fn = (AbstractC21640019fn) linkedHashMap.get(moduleTypeEnum);
                        if (abstractC21640019fn != null) {
                            C21641119fy c21641119fy = abstractC21640019fn.LIZ;
                            if (c21641119fy != null) {
                                anchorDisplayControl = c21641119fy.LIZ;
                            } else {
                                anchorDisplayControl = null;
                            }
                            abstractC21640019fn.LIZ = new C21641119fy(anchorDisplayControl, true, StrategyTypeEnum.ManualControl, 0L);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("changeAnimationForManualControl=");
                            sb.append(abstractC21640019fn.LIZJ());
                            sb.append(',');
                            C21641119fy c21641119fy2 = abstractC21640019fn.LIZ;
                            if (c21641119fy2 != null) {
                                boolValueOf = Boolean.valueOf(c21641119fy2.LIZIZ);
                            } else {
                                boolValueOf = null;
                            }
                            sb.append(boolValueOf);
                            sb.append(',');
                            C21641119fy c21641119fy3 = abstractC21640019fn.LIZ;
                            if (c21641119fy3 != null) {
                                strategyTypeEnum = c21641119fy3.LIZJ;
                            }
                            sb.append(strategyTypeEnum);
                            C21641219fz.LIZ(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            AnchorAnimationType.Double.getValue();
            if (numValueOf == null) {
                return;
            }
            numValueOf.intValue();
            return;
        }
        r0(anchorAnimation);
    }

    public final void n0(boolean z) {
        boolean z2;
        boolean z3;
        IFeedAnchorFrameworkService iFeedAnchorFrameworkService;
        String strP0;
        C21639719fk c21639719fk = this.j;
        boolean z4 = true;
        if (c21639719fk != null && c21639719fk.LIZIZ(ModuleTypeEnum.Anchor)) {
            z2 = true;
        } else {
            z2 = false;
        }
        C21639719fk c21639719fk2 = this.j;
        if (c21639719fk2 != null && c21639719fk2.LIZIZ(ModuleTypeEnum.Suffix)) {
            z3 = true;
        } else {
            z3 = false;
        }
        try {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
            if (commonAnchorBasicInfoStruct != null) {
                String strP02 = null;
                if (z2) {
                    String str = commonAnchorBasicInfoStruct.tracerInfo;
                    if (str != null) {
                        strP0 = p0(str, "if_delay_anchor_show", z);
                    } else {
                        strP0 = null;
                    }
                    commonAnchorBasicInfoStruct.tracerInfo = strP0;
                    C21641219fz.LIZ("checkDelayParams change if_delay_anchor_show = " + z);
                }
                if (z3) {
                    if (IMExtKt.LJIIIIZZ(this.v)) {
                        z4 = false;
                    }
                    String str2 = commonAnchorBasicInfoStruct.tracerInfo;
                    if (str2 != null) {
                        strP02 = p0(str2, "if_delay_suffix_show", z4);
                    }
                    commonAnchorBasicInfoStruct.tracerInfo = strP02;
                    C21641219fz.LIZ("checkDelayParams change if_delay_suffix_show = " + z4);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.FeedAnchorFrameworkPresenter", "checkDelayParams", "java/lang/Exception", ProfileManager.VERSION);
            C21641219fz.LIZJ("[checkDelayParams tracerInfo error]", e);
        }
        k0();
        View view = this.l;
        if (view != null && (iFeedAnchorFrameworkService = this.e) != null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            iFeedAnchorFrameworkService.LJIIJJI(videoItemParams, view, this.d, z);
        }
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.19fS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Set services = ServiceManager.get().getServices(IFeedAnchorFrameworkExtension.class);
                Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().getServices(T::class.java)");
                FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                Iterator it = services.iterator();
                while (it.hasNext()) {
                    ((IFeedAnchorFrameworkExtension) it.next()).LIZ(feedAnchorFrameworkPresenter.g, feedAnchorFrameworkPresenter.d);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r0(com.ss.ugc.aweme.AnchorAnimation r9) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter.r0(com.ss.ugc.aweme.AnchorAnimation):void");
    }

    public final void C0(AnchorAnimationType anchorAnimationType) {
        AnchorTextInfo anchorTextInfo;
        int iLIZIZ;
        int iLIZ;
        String str;
        AnchorTextInfo anchorTextInfo2;
        if (anchorAnimationType != null && anchorAnimationType != AnchorAnimationType.Default) {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
            String aid = null;
            if (commonAnchorBasicInfoStruct != null) {
                anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
            } else {
                anchorTextInfo = null;
            }
            if (!E0(anchorTextInfo)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startAnchorAnimationInner return@");
                sb.append(System.identityHashCode(this));
                C21641219fz.LIZ(StringBuilderCache.release(sb));
                return;
            }
            if (C20201513uM.LIZ[anchorAnimationType.ordinal()] == 1 && !this.B) {
                ValueAnimator valueAnimator = this.C;
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.C = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration(320L);
                }
                ValueAnimator valueAnimator2 = this.C;
                if (valueAnimator2 != null) {
                    valueAnimator2.setInterpolator(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
                }
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    iLIZIZ = linearLayout.getMeasuredHeight();
                } else {
                    AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
                    iLIZIZ = C21640119fo.LIZIZ(c0());
                }
                Lazy lazy = TemplateAnchorLineHeightAdapt.LIZ;
                final int dpInt = iLIZIZ + (UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZ(c0())) * 2);
                DuxTextView duxTextView = this.u;
                if (duxTextView != null) {
                    iLIZ = (int) duxTextView.getTextSize();
                } else {
                    AnchorTextStyle anchorTextStyle2 = C21640119fo.LIZ;
                    iLIZ = C21640119fo.LIZ(c0());
                }
                final int dpInt2 = UtilityKotlinExtentionsKt.getDpInt(4) + UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZIZ(c0())) + iLIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[realExpandAnimation]startHeight = ");
                sb2.append(dpInt);
                sb2.append(",heightDis = ");
                sb2.append(dpInt2);
                sb2.append(",title = ");
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
                if (commonAnchorBasicInfoStruct2 != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct2.title) != null) {
                    str = anchorTextInfo2.content;
                } else {
                    str = null;
                }
                sb2.append(str);
                sb2.append(",aid =");
                Aweme aweme = this.g;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                sb2.append(aid);
                String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg, "msg");
                FeedCommonLogger.LIZ.LJIIIZ(5, "FeedAnchorFramework", msg);
                ValueAnimator valueAnimator3 = this.C;
                if (valueAnimator3 != null) {
                    valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1465
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            float animatedFraction = animation.getAnimatedFraction();
                            View view = this.a.f9795t;
                            if (view != null) {
                                view.setAlpha(animatedFraction);
                                view.requestLayout();
                            }
                            View view2 = this.a.l;
                            if (view2 != null) {
                                view2.getLayoutParams().height = (int) (dpInt + (dpInt2 * animatedFraction));
                                view2.requestLayout();
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator4 = this.C;
                if (valueAnimator4 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator4, new Animator.AnimatorListener() { // from class: X.19ff
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("realExpandAnimation onAnimationCancel ");
                            sb3.append(animation);
                            C21641219fz.LJ(StringBuilderCache.release(sb3));
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            int i;
                            String str2;
                            InterfaceC21639419fh interfaceC21639419fhLJIIJ;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                            View view = feedAnchorFrameworkPresenter.l;
                            if (view != null) {
                                int i2 = dpInt;
                                int i3 = dpInt2;
                                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = feedAnchorFrameworkPresenter.f;
                                if (commonAnchorBasicInfoStruct3 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("realExpandAnimation onAnimationEnd,title = ");
                                    AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct3.title;
                                    String aid2 = null;
                                    if (anchorTextInfo3 != null) {
                                        str2 = anchorTextInfo3.content;
                                    } else {
                                        str2 = null;
                                    }
                                    sb3.append(str2);
                                    sb3.append(",aid =");
                                    Aweme aweme2 = feedAnchorFrameworkPresenter.g;
                                    if (aweme2 != null) {
                                        aid2 = aweme2.getAid();
                                    }
                                    sb3.append(aid2);
                                    C21641219fz.LJ(StringBuilderCache.release(sb3));
                                    feedAnchorFrameworkPresenter.B = true;
                                    IFeedAnchorFrameworkService iFeedAnchorFrameworkService = feedAnchorFrameworkPresenter.e;
                                    if (iFeedAnchorFrameworkService != null && (interfaceC21639419fhLJIIJ = iFeedAnchorFrameworkService.LJIIJ()) != null) {
                                        VideoItemParams videoItemParams = feedAnchorFrameworkPresenter.videoItemParams;
                                        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s990678461(...)");
                                        interfaceC21639419fhLJIIJ.LIZJ(view, videoItemParams, feedAnchorFrameworkPresenter.d, commonAnchorBasicInfoStruct3);
                                    }
                                }
                                if (((Boolean) FeedAnchorAnimationOpt.LIZ.getValue()).booleanValue() && view.getLayoutParams().height != (i = i2 + i3)) {
                                    view.getLayoutParams().height = i;
                                }
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
                            String str2;
                            InterfaceC21639419fh interfaceC21639419fhLJIIJ;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = this.a;
                            View view = feedAnchorFrameworkPresenter.l;
                            if (view != null && (commonAnchorBasicInfoStruct3 = feedAnchorFrameworkPresenter.f) != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("realExpandAnimation onAnimationStart,title = ");
                                AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct3.title;
                                String aid2 = null;
                                if (anchorTextInfo3 != null) {
                                    str2 = anchorTextInfo3.content;
                                } else {
                                    str2 = null;
                                }
                                sb3.append(str2);
                                sb3.append(",aid =");
                                Aweme aweme2 = feedAnchorFrameworkPresenter.g;
                                if (aweme2 != null) {
                                    aid2 = aweme2.getAid();
                                }
                                sb3.append(aid2);
                                C21641219fz.LJ(StringBuilderCache.release(sb3));
                                View view2 = feedAnchorFrameworkPresenter.f9795t;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                                DuxTextView duxTextView2 = feedAnchorFrameworkPresenter.u;
                                if (duxTextView2 != null) {
                                    duxTextView2.setVisibility(0);
                                }
                                IFeedAnchorFrameworkService iFeedAnchorFrameworkService = feedAnchorFrameworkPresenter.e;
                                if (iFeedAnchorFrameworkService != null && (interfaceC21639419fhLJIIJ = iFeedAnchorFrameworkService.LJIIJ()) != null) {
                                    VideoItemParams videoItemParams = feedAnchorFrameworkPresenter.videoItemParams;
                                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s990678461(...)");
                                    interfaceC21639419fhLJIIJ.LIZLLL(view, videoItemParams, feedAnchorFrameworkPresenter.d, commonAnchorBasicInfoStruct3);
                                }
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator5 = this.C;
                if (valueAnimator5 != null) {
                    valueAnimator5.start();
                }
            }
        }
    }

    public final void m0(C1025120cfr fragment) {
        String str;
        String aid;
        boolean z;
        QLiveData<C1348690l5k> qLiveData;
        AnchorDescTextView anchorDescTextView;
        AnchorAnimation anchorAnimation;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAnimation anchorAnimation2;
        AnchorTextInfo anchorTextInfo;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注册监听,title = ");
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
        if (commonAnchorBasicInfoStruct2 != null && (anchorTextInfo = commonAnchorBasicInfoStruct2.title) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",aid =");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('@');
        sb.append(System.identityHashCode(this));
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM = this.h;
        if (feedItemFragmentVM == null) {
            feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
            this.h = feedItemFragmentVM;
            if (feedItemFragmentVM == null) {
                return;
            }
        }
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().asyncVmOfFragment(C1655810t56.class, fragment);
        if (feedItemFragmentVM.b.getValue() != null && getComponentContext() != null) {
            z = true;
        } else {
            z = false;
        }
        feedItemFragmentVM.b.observe(fragment, this.f9792J, z);
        if (FeedAnchorDoubleLineAnimationIdlUpdate.LIZ() || ((commonAnchorBasicInfoStruct = this.f) != null && (anchorAnimation2 = commonAnchorBasicInfoStruct.animation) != null && anchorAnimation2.type == AnchorAnimationType.VideoCompleteObserverControl.getValue())) {
            feedItemFragmentVM.p.observe(fragment, this.K);
            feedItemFragmentVM.P3.observe(fragment, this.K);
            if (c1655810t56 != null && (qLiveData = c1655810t56.B) != null) {
                qLiveData.observe(fragment, this.L);
            }
        }
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = this.f;
        if (commonAnchorBasicInfoStruct3 != null && (anchorAnimation = commonAnchorBasicInfoStruct3.animation) != null && anchorAnimation.type == AnchorAnimationType.VideoProgressObserverControl.getValue() && (interfaceC1659530tB6 = this.videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.M);
        }
        feedItemFragmentVM.N4.observe(fragment, this.f9793O);
        feedItemFragmentVM.M4.observe(fragment, this.P);
        if (FeedConsistencyCheckExp.LIZ("anchor")) {
            ((QLiveData) feedItemFragmentVM.Y6.getValue()).postValue(TuplesKt.to(Boolean.TRUE, this));
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(this.N);
        }
        if (C03AQ.LIZ(this.f) && (anchorDescTextView = this.s) != null) {
            anchorDescTextView.setEllipsisListener(new InterfaceC807190Vek() { // from class: X.19g5
                @Override // X.InterfaceC807190Vek
                public final void start() {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS875S0100000_44(this.LIZ, 283));
                }
            });
        }
        feedItemFragmentVM.Yk1().observe(fragment, new C513820Jyj(new ALambdaS928S0100000_44(this, 98)));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[PHI: r3
      0x00f2: PHI (r3v3 com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType) = 
      (r3v2 com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType)
      (r3v5 com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType)
      (r3v6 com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType)
      (r3v7 com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType)
     binds: [B:55:0x00d8, B:57:0x00e0, B:59:0x00e8, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.13u9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(boolean r14) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter.o0(boolean):void");
    }

    @Override // X.InterfaceC1672090tVM
    public final void LLLZL(Aweme safeData, VideoItemParams safeModel) {
        Intrinsics.checkNotNullParameter(safeModel, "safeModel");
        Intrinsics.checkNotNullParameter(safeData, "safeData");
        onBindSafe(safeModel);
    }

    @Override // X.InterfaceC21562519Ka
    public final void LJLIIL(AnchorTextInfo anchorTextInfo, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSubDesc ");
        sb.append(anchorTextInfo.content);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        MapModeKtxKt.runOnUiThread(getQuery(), 0L, new ALambdaS98S0210000_44(anchorTextInfo, this, z, 3));
    }

    public final void y0(AnchorTextInfo anchorTextInfo, boolean z) {
        String str;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        boolean z2 = z;
        String aid = null;
        a0(this, anchorTextInfo, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSubDescInner ");
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" aid=");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        if (this.B) {
            z2 = true;
        }
        v0(this.f9795t, this.u, anchorTextInfo, C21640119fo.LIZLLL, z2, AnchorFrameworkItemTag.SubDesc);
        Y(this.f9795t, this.f, false);
        if (FeedAnchorFrameworkOverwriteSourceEnable.LIZ() && (commonAnchorBasicInfoStruct = this.f) != null) {
            commonAnchorBasicInfoStruct.subDesc = anchorTextInfo;
        }
    }

    public final void Y(View view, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        int i;
        if (commonAnchorBasicInfoStruct != null && view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0300000_44(view, this, commonAnchorBasicInfoStruct, 1));
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    public static String p0(String str, String key, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(\"");
        sb.append(key);
        sb.append("\":)(\"[01]\")");
        return new Regex(StringBuilderCache.release(sb)).replace(str, new ALambdaS62S1000000_11(str2, 4));
    }

    public static void a0(FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter, AnchorTextInfo anchorTextInfo, AnchorAnimation anchorAnimation, int i) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if ((i & 1) != 0) {
            anchorTextInfo = null;
        }
        if ((i & 2) != 0) {
            anchorAnimation = null;
        }
        if (!feedAnchorFrameworkPresenter.f0()) {
            Lazy lazy = FeedAnchorUnregisteredRevertHelper.LIZ;
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = feedAnchorFrameworkPresenter.f;
            if (commonAnchorBasicInfoStruct != null && (numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type)) != null && ((Boolean) FeedAnchorDoubleLineRevertHelperEnable.LIZ.getValue()).booleanValue() && ArraysKt___ArraysKt.contains((int[]) FeedAnchorDoubleLineRevertHelperPreload.LIZIZ.getValue(), numValueOf.intValue())) {
                int iIntValue = numValueOf.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed_anchor_double_line_revert_exempt_");
                sb.append(iIntValue);
                if (FeedAnchorUnregisteredRevertHelper.LIZ(StringBuilderCache.release(sb))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doubleLineReverseRevert = anchorType");
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = feedAnchorFrameworkPresenter.f;
                    if (commonAnchorBasicInfoStruct2 != null) {
                        numValueOf2 = Integer.valueOf(commonAnchorBasicInfoStruct2.type);
                    }
                    sb2.append(numValueOf2);
                    C21641219fz.LIZ(StringBuilderCache.release(sb2));
                    return;
                }
            }
            if (!((Boolean) FeedAnchorDoubleLineReverse.LIZ.getValue()).booleanValue()) {
                return;
            }
            if (anchorTextInfo != null) {
                anchorTextInfo.content = "";
            }
            if (anchorAnimation == null) {
                return;
            }
            anchorAnimation.type = AnchorAnimationType.Default.getValue();
        }
    }

    public final void v0(View view, DuxTextView duxTextView, AnchorTextInfo anchorTextInfo, AnchorTextStyle defaultTextStyle, boolean z, AnchorFrameworkItemTag itemTag) {
        Intrinsics.checkNotNullParameter(defaultTextStyle, "defaultTextStyle");
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
        s0(view, duxTextView, null, anchorTextInfo, defaultTextStyle, C21640119fo.LJIIIIZZ, null, z, itemTag);
    }

    public final void u0(View view, DuxTextView duxTextView, DuxTextView duxTextView2, AnchorTextInfo anchorTextInfo, AnchorTextStyle defaultTextStyle, AnchorPreSeparator defaultPreSeparator, AnchorFrameworkItemTag itemTag) {
        Intrinsics.checkNotNullParameter(defaultTextStyle, "defaultTextStyle");
        Intrinsics.checkNotNullParameter(defaultPreSeparator, "defaultPreSeparator");
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        s0(view, duxTextView, duxTextView2, anchorTextInfo, defaultTextStyle, defaultPreSeparator, null, true, itemTag);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[PHI: r0
      0x0029: PHI (r0v69 int) = (r0v66 int), (r0v70 int) binds: [B:93:0x0131, B:15:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[PHI: r1
      0x005b: PHI (r1v12 java.lang.Integer) = (r1v3 java.lang.Integer), (r1v13 java.lang.Integer) binds: [B:89:0x0127, B:25:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079 A[PHI: r0
      0x0079: PHI (r0v58 int) = (r0v12 int), (r0v59 int) binds: [B:86:0x0119, B:34:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[PHI: r0 r2
      0x007d: PHI (r0v13 int) = (r0v58 int), (r0v59 int) binds: [B:36:0x007b, B:34:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r2v1 java.lang.String) = (r2v7 java.lang.String), (r2v8 java.lang.String) binds: [B:36:0x007b, B:34:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010e A[PHI: r0 r2
      0x010e: PHI (r0v57 int) = (r0v13 int), (r0v58 int) binds: [B:38:0x0087, B:36:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r2v6 java.lang.String) = (r2v1 java.lang.String), (r2v7 java.lang.String) binds: [B:38:0x0087, B:36:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114 A[PHI: r0 r1 r2
      0x0114: PHI (r0v56 int) = (r0v14 int), (r0v57 int) binds: [B:41:0x0097, B:82:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r1v9 int) = (r1v7 int), (r1v10 int) binds: [B:41:0x0097, B:82:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:41:0x0097, B:82:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(android.view.View r11, com.bytedance.dux.text.DuxTextView r12, com.bytedance.dux.text.DuxTextView r13, com.ss.ugc.aweme.AnchorTextInfo r14, com.ss.ugc.aweme.AnchorTextStyle r15, com.ss.ugc.aweme.AnchorPreSeparator r16, com.ss.ugc.aweme.AnchorTextBackGround r17, boolean r18, com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorFrameworkItemTag r19) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter.s0(android.view.View, com.bytedance.dux.text.DuxTextView, com.bytedance.dux.text.DuxTextView, com.ss.ugc.aweme.AnchorTextInfo, com.ss.ugc.aweme.AnchorTextStyle, com.ss.ugc.aweme.AnchorPreSeparator, com.ss.ugc.aweme.AnchorTextBackGround, boolean, com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorFrameworkItemTag):void");
    }
}
