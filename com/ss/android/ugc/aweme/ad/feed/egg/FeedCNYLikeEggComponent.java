package com.ss.android.ugc.aweme.ad.feed.egg;

import X.C1356440lIF;
import X.C1358360lLL;
import X.C1358410lLQ;
import X.C146D;
import X.C1569020qp7;
import X.C1672950tWk;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21393218h5;
import X.C951690alQ;
import X.C951810alc;
import X.InterfaceC944310aZW;
import X.RunnableC21390818gh;
import X.RunnableC21391218gl;
import X.RunnableC21391318gm;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS160S0100000_22;
import Y.AObjectS181S0100000_44;
import Y.AObjectS78S0200000_22;
import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.FeedNormalLikeEggData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0110000_44;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public final class FeedCNYLikeEggComponent extends BaseAdFeedComponent {
    public C1569020qp7 A;
    public final List<BaseAdFeedComponent> B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public View H;
    public final AObjectS181S0100000_44 H0;
    public final Handler I;

    /* renamed from: J, reason: collision with root package name */
    public Animator f8482J;
    public Animator K;
    public SimpleDraweeView L;
    public final AObjectS78S0200000_22 L0;
    public DuxTextView M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public Long f8483O;
    public Long P;
    public final AObjectS160S0100000_22 P0;
    public String Q;
    public boolean R;
    public int S;
    public int T;
    public View U;
    public View V;
    public final AObjectS181S0100000_44 V0;
    public Animator W;

    /* renamed from: X, reason: collision with root package name */
    public final RunnableC21391218gl f8484X;

    /* renamed from: Y, reason: collision with root package name */
    public final RunnableC21391318gm f8485Y;
    public final RunnableC21390818gh Z;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.CNYLikeEgg;
    }

    public final View LJJLIIIJLJLI() {
        return (View) this.F.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.R = true;
        QmiHandler.removeCallbacks2(this.I, this.Z);
        LJJLIIJ();
        LJJLIIIJJIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C951810alc> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C1672950tWk> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJJJL();
        EventBusWrapper.unregister(this);
        C1569020qp7 c1569020qp7 = this.A;
        if (c1569020qp7 != null && (c1673830tYA4 = c1569020qp7.b) != null) {
            c1673830tYA4.removeObserver(this.V0);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.g) != null) {
            c1673830tYA3.removeObserver(this.H0);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.l) != null) {
            c1673830tYA2.removeObserver(this.L0);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.i) != null) {
            c1673830tYA.removeObserver(this.P0);
        }
        LJJLIIIJL();
    }

    public final void LJJLIIIJL() {
        View viewLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (viewLJJLIIIJLJLI != null) {
            viewLJJLIIIJLJLI.setScaleX(1.0f);
        }
        View viewLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (viewLJJLIIIJLJLI2 != null) {
            viewLJJLIIIJLJLI2.setScaleY(1.0f);
        }
        View view = (View) this.G.getValue();
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        Long l;
        long jLongValue;
        if (this.a.getAweme() != null && (l = this.f8483O) != null && l.longValue() >= 0) {
            Handler handler = this.I;
            RunnableC21391218gl runnableC21391218gl = this.f8484X;
            Long l2 = this.f8483O;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 2000;
            }
            handler.postDelayed(runnableC21391218gl, jLongValue);
        }
    }

    public final void LJJLIIJ() {
        ViewParent parent;
        ViewGroup viewGroup;
        Animator animator;
        Animator animator2;
        Animator animator3 = this.f8482J;
        if (animator3 != null && animator3.isRunning() && (animator2 = this.f8482J) != null) {
            animator2.cancel();
        }
        Animator animator4 = this.K;
        if (animator4 != null && animator4.isRunning() && (animator = this.K) != null) {
            animator.cancel();
        }
        View view = this.H;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.H);
        }
        LJJLIIIJL();
        QmiHandler.removeCallbacks2(this.I, this.f8484X);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        String absolutePath;
        C1673830tYA<C951810alc> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C1672950tWk> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJIJLIJ();
        if (this.a.getAweme() == null) {
            return;
        }
        EventBusWrapper.register(this);
        C21393218h5 c21393218h5 = C21393218h5.LIZ;
        Context context = this.a.getContext();
        Aweme aweme = this.a.getAweme();
        Context context2 = this.a.getContext();
        if (CommonAdDataBaseUtils.LJJJ(this.a.getAweme())) {
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2).getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
        } else {
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2).getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
        }
        c21393218h5.getClass();
        C21393218h5.LIZ(context, aweme, absolutePath);
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1569020qp7 c1569020qp7 = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1569020qp7 = (C1569020qp7) viewModelProviderLIZ.get(C1569020qp7.class);
        }
        this.A = c1569020qp7;
        if (c1569020qp7 != null && (c1673830tYA4 = c1569020qp7.b) != null) {
            c1673830tYA4.observe(fragment, this.V0, false);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.g) != null) {
            c1673830tYA3.observe(fragment, this.H0, false);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.l) != null) {
            c1673830tYA2.observe(fragment, this.L0, false);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.i) != null) {
            c1673830tYA.observe(fragment, this.P0, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d1fdc, (ViewGroup) this.C.getValue(), false);
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 1382));
        }
        ((ArrayList) this.B).clear();
        Iterator it = ((ConcurrentHashSet) SubFeedEggRegister.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            Object objInvoke = ((Function1) it.next()).invoke(this.a);
            if (objInvoke != null) {
                ((ArrayList) this.B).add(objInvoke);
            }
        }
        Iterator it2 = ((ArrayList) this.B).iterator();
        while (it2.hasNext()) {
            ((BaseAdFeedLifecycleDispatcher) it2.next()).LJJIIZ();
        }
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ig__res_0x7f0a3aac);
        this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._1r_res_0x7f0a04aa);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        List<CommerceConfigData> commerceConfigDataList;
        List<CommerceConfigData> commerceConfigDataList2;
        String data;
        String likeButtonAnimationUrl;
        Long lValueOf;
        Long lValueOf2;
        String likeIconTitle;
        String str;
        Long lValueOf3;
        Long lValueOf4;
        String str2;
        int i;
        ItemLikeEggData itemLikeEggData;
        ItemLikeEggData itemLikeEggData2;
        super.LJJJJJL();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (commerceConfigDataList2 = aweme.getCommerceConfigDataList()) != null) {
            for (CommerceConfigData commerceConfigData : commerceConfigDataList2) {
                this.T = commerceConfigData.getType();
                if ((commerceConfigData.getType() == 1 && (((itemLikeEggData = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData.subType == 2) || ((itemLikeEggData2 = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData2.subType == 3))) || commerceConfigData.getType() == 25) {
                    ItemLikeEggData itemLikeEggData3 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData3 != null) {
                        str = itemLikeEggData3.likeButtonAnimationUrl;
                    } else {
                        str = null;
                    }
                    this.N = str;
                    ItemLikeEggData itemLikeEggData4 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData4 != null) {
                        lValueOf3 = Long.valueOf(itemLikeEggData4.appearCountDown);
                    } else {
                        lValueOf3 = null;
                    }
                    this.f8483O = lValueOf3;
                    ItemLikeEggData itemLikeEggData5 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData5 != null) {
                        lValueOf4 = Long.valueOf(itemLikeEggData5.disappearCountDown);
                    } else {
                        lValueOf4 = null;
                    }
                    this.P = lValueOf4;
                    ItemLikeEggData itemLikeEggData6 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData6 != null) {
                        str2 = itemLikeEggData6.likeIconTitle;
                    } else {
                        str2 = null;
                    }
                    this.Q = str2;
                    ItemLikeEggData itemLikeEggData7 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData7 != null) {
                        i = itemLikeEggData7.subType;
                    } else {
                        i = 0;
                    }
                    this.S = i;
                } else if (commerceConfigData.getType() == 22 && (data = commerceConfigData.getData()) != null && StringExtKt.isNotNullOrEmpty(data)) {
                    try {
                        FeedNormalLikeEggData feedNormalLikeEggData = (FeedNormalLikeEggData) new Gson().fromJson(commerceConfigData.getData(), FeedNormalLikeEggData.class);
                        if (feedNormalLikeEggData != null) {
                            likeButtonAnimationUrl = feedNormalLikeEggData.getLikeButtonAnimationUrl();
                        } else {
                            likeButtonAnimationUrl = null;
                        }
                        this.N = likeButtonAnimationUrl;
                        if (feedNormalLikeEggData == null) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(feedNormalLikeEggData.getAppearCountDown());
                        }
                        this.f8483O = lValueOf;
                        if (feedNormalLikeEggData == null) {
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(feedNormalLikeEggData.getDisappearCountDown());
                        }
                        this.P = lValueOf2;
                        if (feedNormalLikeEggData == null) {
                            likeIconTitle = null;
                        } else {
                            likeIconTitle = feedNormalLikeEggData.getLikeIconTitle();
                        }
                        this.Q = likeIconTitle;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.eg.fee255", "gres2ur", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    this.S = 0;
                }
            }
        }
        if (!CommonAdDataBaseUtils.LJJJ(this.a.getAweme()) || CommonAdDataBaseUtils.LJJJI(this.a.getAweme())) {
            LJJLIIIJLLLLLLLZ();
        }
        if (!CommonAdUtilsKt.LJIIIIZZ(this.a.getAweme())) {
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null && (commerceConfigDataList = aweme2.getCommerceConfigDataList()) != null) {
                Iterator<T> it = commerceConfigDataList.iterator();
                while (it.hasNext()) {
                    if (((CommerceConfigData) it.next()).getType() == 25) {
                    }
                }
                return;
            }
            return;
        }
        this.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.0am4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                ViewModelProvider viewModelProviderLIZ;
                AdFeedPlayerVM adFeedPlayerVM;
                FeedCNYLikeEggComponent feedCNYLikeEggComponent = this.a;
                feedCNYLikeEggComponent.getClass();
                Aweme aweme3 = feedCNYLikeEggComponent.a.getAweme();
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                C501040Je7 c501040Je7 = new C501040Je7(aid, 500L, UserPublishActiveness.INVALID_VALUE, new ALambdaS959S0100000_22(feedCNYLikeEggComponent, 29), null, 16);
                Fragment fragment = feedCNYLikeEggComponent.a.getFragment();
                if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null) {
                    adFeedPlayerVM.Yk1(c501040Je7, false);
                }
            }
        }, 1000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.18gl] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.18gm] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.18gh] */
    public FeedCNYLikeEggComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new ArrayList();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 112));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 111));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 58));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 57));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 56));
        this.I = provider.LJIIIIZZ(0, null);
        this.R = true;
        this.f8484X = new Runnable() { // from class: X.18gl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                SimpleDraweeView simpleDraweeView;
                DuxTextView duxTextView;
                final FeedCNYLikeEggComponent feedCNYLikeEggComponent = this.a;
                Aweme aweme = feedCNYLikeEggComponent.a.getAweme();
                if (aweme != null && aweme.getUserDigg() == 1) {
                    return;
                }
                String str = feedCNYLikeEggComponent.N;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && FrescoHelper.isDownloaded(Uri.parse(feedCNYLikeEggComponent.N))) {
                    View view = feedCNYLikeEggComponent.H;
                    Integer numValueOf = null;
                    if (view != null) {
                        simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gjr);
                    } else {
                        simpleDraweeView = null;
                    }
                    feedCNYLikeEggComponent.L = simpleDraweeView;
                    View view2 = feedCNYLikeEggComponent.H;
                    if (view2 != null) {
                        duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0az_res_0x7f0aab89);
                    } else {
                        duxTextView = null;
                    }
                    feedCNYLikeEggComponent.M = duxTextView;
                    String str2 = feedCNYLikeEggComponent.Q;
                    if (str2 != null && duxTextView != null) {
                        duxTextView.setText(str2);
                    }
                    DuxTextView duxTextView2 = feedCNYLikeEggComponent.M;
                    if (duxTextView2 != null) {
                        duxTextView2.setAlpha(0.0f);
                    }
                    SimpleDraweeView simpleDraweeView2 = feedCNYLikeEggComponent.L;
                    if (simpleDraweeView2 != null) {
                        simpleDraweeView2.setScaleX(1.0f);
                    }
                    SimpleDraweeView simpleDraweeView3 = feedCNYLikeEggComponent.L;
                    if (simpleDraweeView3 != null) {
                        simpleDraweeView3.setScaleY(1.0f);
                    }
                    View view3 = (View) feedCNYLikeEggComponent.E.getValue();
                    if (view3 != null) {
                        numValueOf = Integer.valueOf(LayoutParamExtensionsKt.LJFF(view3));
                    }
                    View view4 = feedCNYLikeEggComponent.H;
                    if (view4 != null && view4.getParent() == null) {
                        if (numValueOf != null) {
                            LayoutParamExtensionsKt.LJIIL(view4, numValueOf.intValue());
                        }
                        ViewGroup viewGroup = (ViewGroup) feedCNYLikeEggComponent.D.getValue();
                        if (viewGroup != null) {
                            viewGroup.addView(view4);
                        }
                    }
                    if (feedCNYLikeEggComponent.LJJLIIIJLJLI() != null && feedCNYLikeEggComponent.G.getValue() != null && feedCNYLikeEggComponent.M != null) {
                        C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(new C1356440lIF((View) feedCNYLikeEggComponent.G.getValue(), 1.0f, 0.0f), new C1356440lIF(feedCNYLikeEggComponent.M, 0.0f, 1.0f), new C21390718gg(feedCNYLikeEggComponent.LJJLIIIJLJLI(), 1.0f, 0.0f));
                        c1358360lLLLIZ.LJI = new ALambdaS928S0100000_44(feedCNYLikeEggComponent, 44);
                        c1358360lLLLIZ.LIZ(300L);
                        feedCNYLikeEggComponent.f8482J = c1358360lLLLIZ.LIZJ();
                    } else {
                        feedCNYLikeEggComponent.LJJLIL("show_likeicon_fail", "view layout is error");
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(feedCNYLikeEggComponent.N));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.18go
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str3, Throwable th) {
                            String message;
                            FeedCNYLikeEggComponent feedCNYLikeEggComponent2 = feedCNYLikeEggComponent;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Fresco: ");
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            feedCNYLikeEggComponent2.LJJLIL("show_likeicon_fail", StringBuilderCache.release(sb));
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                            AnimatedDrawable2 animatedDrawable2;
                            Animator animator;
                            DraweeController controller;
                            Animatable animatable2;
                            long frameDurationMs;
                            final FeedCNYLikeEggComponent feedCNYLikeEggComponent2 = feedCNYLikeEggComponent;
                            feedCNYLikeEggComponent2.getClass();
                            final Ref.LongRef longRef = new Ref.LongRef();
                            if (animatable instanceof AnimatedDrawable2) {
                                animatedDrawable2 = (AnimatedDrawable2) animatable;
                            } else {
                                animatedDrawable2 = null;
                            }
                            if (animatedDrawable2 != null) {
                                animatedDrawable2.setAnimationBackend(new C1891100zCb(animatedDrawable2.getAnimationBackend(), animatedDrawable2.getFrameCount(), true));
                                int frameCount = animatedDrawable2.getFrameCount();
                                for (int i = 0; i < frameCount; i++) {
                                    long j = longRef.element;
                                    AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                                    if (animationBackend != null) {
                                        frameDurationMs = animationBackend.getFrameDurationMs(i);
                                    } else {
                                        frameDurationMs = 0;
                                    }
                                    longRef.element = j + frameDurationMs;
                                }
                                animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.18gi
                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i2) {
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                        FeedCNYLikeEggComponent feedCNYLikeEggComponent3 = feedCNYLikeEggComponent2;
                                        feedCNYLikeEggComponent3.I.postDelayed(feedCNYLikeEggComponent3.f8485Y, longRef.element + 100);
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                        long jLongValue;
                                        FeedCNYLikeEggComponent feedCNYLikeEggComponent3 = feedCNYLikeEggComponent2;
                                        QmiHandler.removeCallbacks2(feedCNYLikeEggComponent3.I, feedCNYLikeEggComponent3.f8485Y);
                                        FeedCNYLikeEggComponent feedCNYLikeEggComponent4 = feedCNYLikeEggComponent2;
                                        Handler handler = feedCNYLikeEggComponent4.I;
                                        RunnableC21390818gh runnableC21390818gh = feedCNYLikeEggComponent4.Z;
                                        Long l = feedCNYLikeEggComponent4.P;
                                        if (l != null) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = 5000;
                                        }
                                        handler.postDelayed(runnableC21390818gh, jLongValue);
                                    }
                                });
                            }
                            FeedCNYLikeEggComponent feedCNYLikeEggComponent3 = feedCNYLikeEggComponent;
                            Aweme aweme2 = feedCNYLikeEggComponent3.a.getAweme();
                            if (aweme2 != null && aweme2.getUserDigg() == 1) {
                                feedCNYLikeEggComponent3.LJJLIL("show_likeicon_fail", "this aweme is digg true");
                                return;
                            }
                            Animator animator2 = feedCNYLikeEggComponent3.f8482J;
                            if ((animator2 == null || !animator2.isRunning()) && (animator = feedCNYLikeEggComponent3.f8482J) != null) {
                                animator.start();
                            }
                            SimpleDraweeView simpleDraweeView4 = feedCNYLikeEggComponent3.L;
                            if (simpleDraweeView4 != null && (controller = simpleDraweeView4.getController()) != null && (animatable2 = controller.getAnimatable()) != null) {
                                animatable2.start();
                            }
                            feedCNYLikeEggComponent3.LJJLIL("show_likeicon", null);
                        }
                    });
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    SimpleDraweeView simpleDraweeView4 = feedCNYLikeEggComponent.L;
                    if (simpleDraweeView4 == null) {
                        return;
                    }
                    simpleDraweeView4.setController(abstractDraweeControllerBuild);
                    return;
                }
                feedCNYLikeEggComponent.LJJLIL("show_likeicon_fail", "file is not downloaded");
            }
        };
        this.f8485Y = new Runnable() { // from class: X.18gm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraweeController controller;
                Animatable animatable;
                SimpleDraweeView simpleDraweeView = this.a.L;
                if (simpleDraweeView != null && (controller = simpleDraweeView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                    animatable.stop();
                }
            }
        };
        this.Z = new Runnable() { // from class: X.18gh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedCNYLikeEggComponent feedCNYLikeEggComponent = this.a;
                if (feedCNYLikeEggComponent.LJJLIIIJLJLI() != null && feedCNYLikeEggComponent.G.getValue() != null && feedCNYLikeEggComponent.M != null && feedCNYLikeEggComponent.L != null) {
                    C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(new C1356440lIF((View) feedCNYLikeEggComponent.G.getValue(), 0.0f, 1.0f), new C21390718gg(feedCNYLikeEggComponent.LJJLIIIJLJLI(), 0.0f, 1.0f), new C1356440lIF(feedCNYLikeEggComponent.M, 1.0f, 0.0f), new C21390718gg(feedCNYLikeEggComponent.L, 1.0f, 0.0f));
                    c1358360lLLLIZ.LIZ(300L);
                    c1358360lLLLIZ.LJI = new ALambdaS928S0100000_44(feedCNYLikeEggComponent, 45);
                    c1358360lLLLIZ.LJII = new ALambdaS928S0100000_44(feedCNYLikeEggComponent, 46);
                    Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
                    feedCNYLikeEggComponent.K = animatorLIZJ;
                    if (animatorLIZJ != null) {
                        animatorLIZJ.start();
                    }
                }
            }
        };
        this.H0 = new AObjectS181S0100000_44(this, 23);
        this.L0 = new AObjectS78S0200000_22(provider, this, 8);
        this.P0 = new AObjectS160S0100000_22(this, 207);
        this.V0 = new AObjectS181S0100000_44(this, 24);
    }

    public final void LJJLIIIJJIZ(boolean z) {
        C1356440lIF c1356440lIF;
        C1356440lIF c1356440lIF2;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.U != null && this.V != null) {
            Animator animator = this.W;
            if (animator != null && animator.isRunning()) {
                return;
            }
            if (z) {
                c1356440lIF = new C1356440lIF(this.U, 1.0f, 0.0f);
                c1356440lIF2 = new C1356440lIF(this.V, 1.0f, 0.0f);
            } else {
                c1356440lIF = new C1356440lIF(this.U, 0.0f, 1.0f);
                c1356440lIF2 = new C1356440lIF(this.V, 0.0f, 1.0f);
            }
            C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(c1356440lIF, c1356440lIF2);
            c1358360lLLLIZ.LIZ(300L);
            c1358360lLLLIZ.LJI = new ALambdaS110S0110000_44(z, this, 5);
            c1358360lLLLIZ.LJII = new ALambdaS110S0110000_44(z, this, 6);
            Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
            this.W = animatorLIZJ;
            if (animatorLIZJ != null) {
                animatorLIZJ.start();
            }
            if (z && (rootView = this.a.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._07_res_0x7f0a0492)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }

    public final void LJJLIL(String str, String str2) {
        String groupIdForMob;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        eventMapBuilderNewBuilder.appendParam("fail_reason", str2);
        eventMapBuilderNewBuilder.appendParam("sub_type", this.S);
        eventMapBuilderNewBuilder.appendParam("type", this.T);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent", "com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent", "sendLog", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
