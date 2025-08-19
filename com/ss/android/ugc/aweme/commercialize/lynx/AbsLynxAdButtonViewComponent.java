package com.ss.android.ugc.aweme.commercialize.lynx;

import X.AnonymousClass1916;
import X.C0G0D;
import X.C1227770hwi;
import X.C1318760kJT;
import X.C146D;
import X.C14IO;
import X.C1526730piu;
import X.C1541590q6s;
import X.C1550810qLk;
import X.C1555580qTR;
import X.C1555590qTS;
import X.C1555610qTU;
import X.C1556990qVi;
import X.C1566690qlM;
import X.C1567830qnC;
import X.C1567840qnD;
import X.C1569790qqM;
import X.C1570200qr1;
import X.C1571090qsS;
import X.C1572910qvO;
import X.C1572940qvR;
import X.C1573050qvc;
import X.C1573440qwF;
import X.C1673100tWz;
import X.C1673720tXz;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C1678560tfn;
import X.C18UZ;
import X.C191Y;
import X.C192F;
import X.C192H;
import X.C193I;
import X.C193J;
import X.C194A;
import X.C194O;
import X.C194Q;
import X.C194R;
import X.C194V;
import X.C194X;
import X.C194Y;
import X.C194Z;
import X.C195J;
import X.C196Y;
import X.C19818112Zc;
import X.C2128408Fj;
import X.C21401518iQ;
import X.C21403418ij;
import X.C21426618mT;
import X.C215289197c;
import X.C21615119bm;
import X.C501040Je7;
import X.C877410YNk;
import X.C951810alc;
import X.InterfaceC373400Edj;
import X.InterfaceC537170KvI;
import X.InterfaceC951730alU;
import Y.AObjectS166S0100000_29;
import Y.AObjectS181S0100000_44;
import Y.AUListenerS28S0101000_29;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.monitor.AdComponentMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS45S1400000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public abstract class AbsLynxAdButtonViewComponent extends BaseAdFeedComponent implements IBulletLifeCycle {
    public final Lazy A;
    public IKitViewService B;
    public final Lazy C;
    public final Lazy C1;
    public final Lazy D;
    public BulletContainerView E;
    public C194O F;
    public float G;
    public String H;
    public boolean H0;
    public long H1;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C194Y f9192J;
    public final Lazy K;
    public final AdComponentMonitor L;
    public int L0;
    public Runnable L1;
    public C194Z M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public C1567830qnC f9193O;
    public C1567840qnD P;
    public String P0;
    public C194A Q;
    public C195J R;
    public C1673720tXz S;
    public C1572910qvO T;
    public C1573050qvc U;
    public C194V V;
    public final Lazy V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9194X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9195Y;
    public boolean Z;
    public final AObjectS166S0100000_29 b1;
    public final AObjectS166S0100000_29 g1;
    public final AObjectS166S0100000_29 p1;
    public final AObjectS166S0100000_29 u1;
    public final AObjectS181S0100000_44 v1;
    public final AObjectS181S0100000_44 x1;
    public ILynxClientDelegate y1;

    public JSONObject LJJZ() {
        return null;
    }

    public abstract void LJLLILLLL(C1566690qlM c1566690qlM);

    public boolean LLD() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.y1;
    }

    public final Aweme LJJLIL() {
        return this.a.getAweme();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsJVMKt.listOf(LJJLJ());
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null && awemeRawAdLJLIIL.canShowLynxBtn2CardAnim()) {
            return true;
        }
        return false;
    }

    public final FrameLayout LJJLJ() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final Context LJJLL() {
        return (Context) this.A.getValue();
    }

    public final LinearLayout LJJZZI() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public String LJLI() {
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null) {
            return awemeRawAdLJLIIL.getLynxRawData();
        }
        return null;
    }

    public String LJLILLLLZI() {
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null) {
            return awemeRawAdLJLIIL.getLynxButtonUrl();
        }
        return null;
    }

    public boolean LJZ() {
        C14IO c14io = C14IO.LIZ;
        Aweme awemeLJJLIL = LJJLIL();
        c14io.getClass();
        return C14IO.LIZ(awemeLJJLIL);
    }

    public final int LJJZZIII() {
        return C215289197c.LIZ(LJJLL()) - ((int) UIUtils.dip2Px(LJJLL(), 100.0f));
    }

    public final boolean LJLJJL() {
        String type;
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL == null || (type = awemeRawAdLJLIIL.getType()) == null || !type.equals("live_appoint")) {
            return false;
        }
        return true;
    }

    public final boolean LJLJJLL() {
        if (LJJLIL() != null) {
            Lazy lazy = FollowModelHelper.LIZ;
            Aweme awemeLJJLIL = LJJLIL();
            Intrinsics.checkNotNull(awemeLJJLIL);
            if (!TextUtils.isEmpty(FollowModelHelper.LIZ(awemeLJJLIL))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJLJLJ() {
        QArchLiveData<Object> qArchLiveData;
        C194A c194a = this.Q;
        if (c194a != null && (qArchLiveData = c194a.a) != null) {
            return Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    public final void LJLLI() {
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        Object objLIZIZ = this.a.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            c1318760kJT.bl1(this, "lynx_button_layout_change");
        }
    }

    public final void LJJLIIIJJIZ() {
        FrameLayout frameLayoutLJJLJ;
        String strLJLILLLLZI = LJLILLLLZI();
        if (strLJLILLLLZI == null) {
            return;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.abs21", "useautwid1con4", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!Uri.parse(strLJLILLLLZI).getBooleanQueryParameter("auto_width", false)) {
            frameLayoutLJJLJ = this.E;
        } else {
            frameLayoutLJJLJ = LJJLJ();
        }
        LJJLIIIJL(-2, LJJLJ());
        LJJLIIIJL(-2, this.E);
        LJJLIIIJL(LJJZZIII(), frameLayoutLJJLJ);
    }

    public final AwemeRawAd LJLIIL() {
        Aweme awemeLJJLIL;
        AwemeNationalTask awemeNationalTask;
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && AwemeRawAdExtensions.LIZIZ(awemeLJJLIL2) != null) {
            Aweme awemeLJJLIL3 = LJJLIL();
            if (awemeLJJLIL3 == null) {
                return null;
            }
            return AwemeRawAdExtensions.LIZIZ(awemeLJJLIL3);
        }
        if (!LJLJL() || (awemeLJJLIL = LJJLIL()) == null || (awemeNationalTask = awemeLJJLIL.getAwemeNationalTask()) == null) {
            return null;
        }
        return awemeNationalTask.getLiveAppointment();
    }

    public final boolean LJLJL() {
        Aweme awemeLJJLIL;
        AwemeNationalTask awemeNationalTask;
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && awemeLJJLIL2.getAwemeNationalTask() != null && (awemeLJJLIL = LJJLIL()) != null && (awemeNationalTask = awemeLJJLIL.getAwemeNationalTask()) != null && awemeNationalTask.getLiveAppointment() != null) {
            return true;
        }
        return false;
    }

    public final void LJLZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        SplashAdLogger.SHOW.d("LynxAdButton", "lynx 和lynx交互，lynx加载成功，发送feedButtonStartUnfold消息通知展示lynx button");
        C21426618mT.LIZ("LynxButton", "通知前端展示button");
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJI(awemeRawAdLIZIZ, LJJL(), 5);
        IKitViewService iKitViewService = this.B;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("feedButtonStartUnfold", null);
        }
    }

    public final int LJLIL() {
        int showButtonSeconds;
        int iLIZ = AnonymousClass1916.LIZ(this.a, true, false);
        if (iLIZ != -1) {
            return iLIZ * 1000;
        }
        C191Y c191yLIZ = C1569790qqM.LIZ(this.a.getFragment());
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null) {
            showButtonSeconds = awemeRawAdLJLIIL.getShowButtonSeconds();
        } else {
            showButtonSeconds = 0;
        }
        if (c191yLIZ != null && c191yLIZ.Yk1() && c191yLIZ.e.LJII > 0) {
            showButtonSeconds -= c191yLIZ.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx button new show button second = ");
            sb.append(showButtonSeconds);
            StringBuilderCache.release(sb);
        }
        int i = (int) ((showButtonSeconds * 1000) - this.H1);
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final void LJLLLL() {
        if (this.G <= 0.0f) {
            return;
        }
        float fFloatValue = C1227770hwi.LIZIZ(LJJZZI(), this.a.getRootView())[1] - (((Number) this.K.getValue()).floatValue() + this.G);
        if (fFloatValue != LJJLJ().getY()) {
            LJJLJ().setY(fFloatValue);
            LJLLI();
            LJJLJ().requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set<X.InterfaceC21422818lr> LJJ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJJLIL()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        La:
            boolean r0 = LJLJJI(r0)
            if (r0 == 0) goto L17
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
            return r0
        L15:
            r0 = 0
            goto La
        L17:
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 261(0x105, float:3.66E-43)
            r1.<init>(r7, r0)
            kotlin.Lazy r6 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            X.18in r3 = new X.18in
            r3.<init>()
            r0 = 325(0x145, float:4.55E-43)
            kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS342S0000000_44.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS342S0000000_44) r0
            kotlin.Lazy r5 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            X.193J r0 = X.C193J.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r7.LJJLIL()
            r0.getClass()
            r4 = 1
            if (r1 == 0) goto L5f
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.IndicatorData r0 = r0.getIndicatorData()
            if (r0 == 0) goto L5f
        L57:
            java.lang.Object r0 = r5.getValue()
            r2.add(r0)
            return r2
        L5f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJJLIL()
            boolean r0 = X.C193J.LJII(r0)
            if (r0 != 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r7.LJJLIL()
            X.146D r0 = r7.a
            java.lang.String r0 = r0.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLIIL(r1, r0)
            r4 = r4 ^ r0
            if (r4 == 0) goto L57
            int r0 = r7.LJLIL()
            if (r0 > 0) goto L87
            java.lang.Object r0 = r6.getValue()
            r2.add(r0)
        L87:
            X.146D r0 = r7.a
            X.19bm r0 = r0.LIZLLL()
            boolean r0 = r7.LJJLIIIJLJLI(r0)
            if (r0 == 0) goto La1
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 260(0x104, float:3.64E-43)
            r1.<init>(r7, r0)
            X.18Tc r0 = X.C21405218j1.LIZ(r1)
            r2.add(r0)
        La1:
            X.146D r0 = r7.a
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L57
            X.146D r0 = r7.a
            X.19bm r0 = r0.LIZLLL()
            boolean r0 = r7.LJJLIIIJLJLI(r0)
            if (r0 == 0) goto L57
            r2.add(r3)
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent.LJJ():java.util.Set");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJJL() {
        String string;
        Uri currentUri;
        String aid;
        super.LJJJJJL();
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        String desc = null;
        if (adFeedPlayerVM != null) {
            Aweme awemeLJJLIL = LJJLIL();
            if (awemeLJJLIL != null) {
                aid = awemeLJJLIL.getAid();
            } else {
                aid = null;
            }
            C18UZ c18uz = adFeedPlayerVM.C;
            if (c18uz != null) {
                c18uz.b1(aid);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSelected desc:");
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null) {
            desc = awemeLJJLIL2.getDesc();
        }
        sb.append(desc);
        Logger.d("LynxAdButton", StringBuilderCache.release(sb));
        this.H0 = false;
        this.L0 = 0;
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL3 = LJJLIL();
        c193j.getClass();
        if (!C193J.LIZLLL(awemeLJJLIL3) && LJLIL() > 0) {
            LJJLJ().setVisibility(4);
            SplashAdLogger.SHOW.d("LynxAdButton", "lynx onSelected ,lynx 容器被gone掉");
        } else {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx onSelected ,lynx 容器保持可见性不变 ");
            sb2.append(LJJLJ().getVisibility());
            splashAdLogger.d("LynxAdButton", StringBuilderCache.release(sb2));
        }
        if (LJZ()) {
            LJJLJ().setTranslationX(0.0f);
            LJJLJ().setAlpha(1.0f);
            LJJZZI().addOnLayoutChangeListener(this.f9192J);
            AdComponentMonitor adComponentMonitor = this.L;
            if (adComponentMonitor != null) {
                LJJLIL();
                adComponentMonitor.LJFF.getClass();
                C194Q.LIZ("select");
            }
            if (LJLIL() <= 0) {
                LJLLLL();
            }
            EventBusWrapper.register(this);
            if (LJJLIIIJLLLLLLLZ()) {
                if (this.B == null) {
                    LJLL();
                    return;
                }
                if (!this.f9195Y) {
                    return;
                }
                AdALogHelper.LJIIIIZZ("LynxAdButton", "reLoadUri");
                AdComponentMonitor adComponentMonitor2 = this.L;
                if (adComponentMonitor2 != null) {
                    BulletContainerView bulletContainerView = this.E;
                    if (bulletContainerView == null || (currentUri = bulletContainerView.getCurrentUri()) == null || (string = currentUri.toString()) == null) {
                        string = "";
                    }
                    adComponentMonitor2.LIZIZ(string);
                }
                BulletContainerView bulletContainerView2 = this.E;
                if (bulletContainerView2 == null) {
                    return;
                }
                bulletContainerView2.reLoadUri();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJLI() {
        String desc;
        super.LJJJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnSelected desc:");
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null) {
            desc = awemeLJJLIL.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        Logger.d("LynxAdButton", StringBuilderCache.release(sb));
        this.N = 1;
        this.H0 = false;
        this.L0 = 0;
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL2 = LJJLIL();
        c193j.getClass();
        if (!C193J.LIZLLL(awemeLJJLIL2) && LJLIL() > 0) {
            LJJLJ().setVisibility(8);
            SplashAdLogger.SHOW.d("LynxAdButton", "lynx onUnSelected ,lynx 容器被gone掉");
        } else {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx onUnSelected ,lynx 容器保持可见性不变 ");
            sb2.append(LJJLJ().getVisibility());
            splashAdLogger.d("LynxAdButton", StringBuilderCache.release(sb2));
        }
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            LJJLIL();
            adComponentMonitor.LJFF.getClass();
            C194Q.LIZ("unSelect");
        }
        EventBusWrapper.unregister(this);
        LJJZZI().removeOnLayoutChangeListener(this.f9192J);
        if (this.F != null) {
            TimonTransmit.android_view_View_removeCallbacks(LJJLJ(), this.F);
            this.F = null;
        }
        this.I = false;
        this.W = false;
        this.f9194X = false;
        this.f9195Y = true;
        if (LJJLIIIJLLLLLLLZ()) {
            LL(0.0f, 1.0f, 200L);
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
    }

    public Bundle LJJLJLI() {
        List<String> urlList;
        Bundle bundle = new Bundle();
        AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
        if (awemeRawAdLJLIIL != null) {
            if (awemeRawAdLJLIIL.getCreativeId() != null) {
                bundle.putLong("ad_id", C0G0D.LJII(awemeRawAdLJLIIL.getCreativeId()));
            }
            if (awemeRawAdLJLIIL.getGroupId() != null) {
                bundle.putString("aweme_group_id", String.valueOf(awemeRawAdLJLIIL.getGroupId()));
            }
            UrlModel clickTrackUrlList = awemeRawAdLJLIIL.getClickTrackUrlList();
            if (clickTrackUrlList != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = urlList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                bundle.putString("track_url_list", jSONArray.toString());
            }
            bundle.putString("bundle_download_app_log_extra", awemeRawAdLJLIIL.getLogExtra());
            String strLJLILLLLZI = LJLILLLLZI();
            boolean booleanQueryParameter = false;
            if (strLJLILLLLZI != null) {
                try {
                    booleanQueryParameter = Uri.parse(strLJLILLLLZI).getBooleanQueryParameter("auto_width", false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.abs21", "useautwid1con4", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (booleanQueryParameter) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(LJJZZIII(), Integer.MIN_VALUE);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                bundle.putInt("lynx_preset_width_spec", iMakeMeasureSpec);
                bundle.putInt("lynx_preset_height_spec", iMakeMeasureSpec2);
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLL() {
        Activity activity;
        SplashAdLogger.SHOW.d("LynxAdButton", "加载lynx url...");
        String strLJLILLLLZI = LJLILLLLZI();
        if (strLJLILLLLZI == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl ");
        sb.append(strLJLILLLLZI);
        AdALogHelper.LJIIIIZZ("LynxAdButton", StringBuilderCache.release(sb));
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            adComponentMonitor.LIZIZ(strLJLILLLLZI);
        }
        BulletContainerView bulletContainerView = this.E;
        if (bulletContainerView != null) {
            Context context = bulletContainerView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = 0;
            }
            if (activity instanceof LifecycleOwner) {
                C1541590q6s c1541590q6s = new C1541590q6s(activity);
                c1541590q6s.LJFF((LifecycleOwner) activity);
                bulletContainerView.setActivityWrapper(c1541590q6s);
            }
            Bundle bundleLJJLJLI = LJJLJLI();
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(Fragment.class, this.a.getFragment());
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.194S
                @Override // X.InterfaceC373400Edj
                public final Map<String, Object> OD() {
                    HashMap map = new HashMap();
                    map.put("ad_type", Integer.valueOf(AwemeRawAdExtensions.LJIIJ(this.a.LJJLIL()) ? 1 : 0));
                    return map;
                }
            });
            if (LLD()) {
                C1550810qLk.LIZIZ(strLJLILLLLZI, FeedAdLynxOptScene.AD_BUTTON, new ALambdaS45S1400000_44(this, bulletContainerView, strLJLILLLLZI, bundleLJJLJLI, contextProviderFactory, 0));
            } else {
                LJLJLLL(bulletContainerView, strLJLILLLLZI, bundleLJJLJLI, contextProviderFactory);
            }
        }
        this.f9195Y = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x019d  */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.194Z] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() throws JSONException {
        String desc;
        Long creativeId;
        QArchLiveData<C1673100tWz> qArchLiveData;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<C192F> c1673830tYA2;
        QArchLiveData<Object> qArchLiveData2;
        QArchLiveData<Object> qArchLiveData3;
        super.LJJJJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind desc:");
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null) {
            desc = awemeLJJLIL.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        Logger.d("LynxAdButton", StringBuilderCache.release(sb));
        if (this.a.getFragment() != null) {
            C194A c194a = this.Q;
            if (c194a != null && (qArchLiveData3 = c194a.b) != null) {
                qArchLiveData3.removeObserver(this.g1);
            }
            C194A c194a2 = this.Q;
            if (c194a2 != null && (qArchLiveData2 = c194a2.a) != null) {
                qArchLiveData2.removeObserver(this.p1);
            }
            C195J c195j = this.R;
            if (c195j != null && (c1673830tYA2 = c195j.a) != null) {
                c1673830tYA2.removeObserver(this.u1);
            }
            C1673720tXz c1673720tXz = this.S;
            if (c1673720tXz != null && (c1673830tYA = c1673720tXz.b) != null) {
                c1673830tYA.removeObserver(this.b1);
            }
            C1572910qvO c1572910qvO = this.T;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null) {
                qArchLiveData.removeObserver(this.x1);
            }
        }
        BulletContainerView bulletContainerView = this.E;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJJLJ());
        if (LJJLJ().getVisibility() == 0) {
            LJJLJ().setVisibility(8);
        }
        if (this.F != null) {
            TimonTransmit.android_view_View_removeCallbacks(LJJLJ(), this.F);
            this.F = null;
        }
        this.W = false;
        this.f9194X = false;
        this.f9195Y = true;
        this.B = null;
        this.G = 0.0f;
        this.I = false;
        C194Z c194z = this.M;
        if (c194z != null) {
            C215289197c.LIZJ(c194z);
            this.M = null;
        }
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            C194Q c194q = adComponentMonitor.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unbind shouldLoad:");
            sb2.append(adComponentMonitor.LJ.LIZ);
            sb2.append(" check:");
            sb2.append(adComponentMonitor.LJ.LIZ(true));
            String msg = StringBuilderCache.release(sb2);
            c194q.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            C194Q.LIZ(msg);
            String strLIZ = adComponentMonitor.LJ.LIZ(adComponentMonitor.LIZ);
            if (strLIZ != null) {
                if (adComponentMonitor.LIZJ) {
                    C1571090qsS c1571090qsS = adComponentMonitor.LIZLLL;
                    c1571090qsS.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ad_error_msg", strLIZ);
                        Aweme aweme = c1571090qsS.LIZIZ;
                        if (aweme != null && aweme.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c1571090qsS.LIZIZ);
                            if (awemeRawAdLIZIZ != null) {
                                creativeId = awemeRawAdLIZIZ.getCreativeId();
                            } else {
                                creativeId = null;
                            }
                            jSONObject.put("ad_creative_id", creativeId);
                        }
                        jSONObject.put("ad_error_detail", (Object) null);
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(c1571090qsS.LIZIZ);
                        if (awemeRawAdLIZIZ2 != null) {
                            jSONObject.put("ad_log_extra", awemeRawAdLIZIZ2.getLogExtra());
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.mon.adt4", "moere", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    TerminalMonitor.monitorCommonLog("adtrace_component_error", jSONObject);
                }
                C1571090qsS c1571090qsS2 = adComponentMonitor.LIZLLL;
                boolean z = adComponentMonitor.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adComponentMonitor.LJ.LJIIIIZZ);
                String componentStatus = adComponentMonitor.LJ.LIZJ();
                c1571090qsS2.getClass();
                Intrinsics.checkNotNullParameter(componentStatus, "componentStatus");
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(c1571090qsS2.LIZIZ);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("component", "lynx_button");
                    jSONObject2.put("type", "type");
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.mon.adt4", "senadtra1l", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", "adtrace_component_error", awemeRawAdLIZIZ3, c1571090qsS2.LIZ);
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(null, "type");
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(strLIZ, "error_reason");
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(jSONObject2, MiPushMessage.KEY_EXTRA);
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(z ? 1 : 0), "strict_mode");
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "error_detail");
                c1570200qr1LIZIZ.LJIILIIL.LIZJ(componentStatus, "component_status");
                c1570200qr1LIZIZ.LIZIZ();
            }
            C1571090qsS c1571090qsS3 = adComponentMonitor.LIZLLL;
            c1571090qsS3.LIZIZ = null;
            c1571090qsS3.LIZJ = null;
            C194R c194r = adComponentMonitor.LJ;
            C194Q c194q2 = c194r.LJIIIZ.LJFF;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("reset ");
            sb3.append(c194r.LIZIZ());
            c194q2.LIZJ(StringBuilderCache.release(sb3));
            c194r.LIZLLL = 0;
            c194r.LIZIZ = 0L;
            c194r.LIZJ = 0L;
            c194r.LJ = 0;
            c194r.LJFF = 0;
            c194r.LJI = 0;
            c194r.LJII = 0;
            c194r.LJIIIIZZ = new JSONObject();
            c194r.LIZ = false;
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.y1 = iLynxClientDelegate;
    }

    public final void LJLJI(boolean z) {
        if (LJZ()) {
            if (z) {
                LJJLJ().setVisibility(4);
            } else {
                LJJLJ().setVisibility(0);
                LJLLLL();
            }
        }
    }

    public static String LJL(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("button_info");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optString("live_group_id");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.abs21", "glivgrid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LJLJJI(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
            for (Object obj : adLynxContainerModel) {
                AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) obj;
                if (adLynxContainerModel2.getLynxType() == 5 || adLynxContainerModel2.getLynxType() == 13) {
                    if (obj != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) throws JSONException {
        String aid;
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        long j = 0;
        if (AwemeRawAdExtensions.LJIIJ(LJJLIL())) {
            LJLLL(0L);
            return;
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null) {
            Aweme awemeLJJLIL = LJJLIL();
            if (awemeLJJLIL != null) {
                aid = awemeLJJLIL.getAid();
            } else {
                aid = null;
            }
            C1674810tZk c1674810tZkZk1 = adFeedPlayerVM.Zk1(aid);
            if (c1674810tZkZk1 != null) {
                j = c1674810tZkZk1.LIZJ;
            }
        }
        LJLLL(j);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        c193j.getClass();
        if (C193J.LIZLLL(awemeLJJLIL)) {
            SplashAdLogger.SHOW.d("LynxAdButton", "lynx onPause 原生开屏，设置 hasSendUpdateEvent false");
            this.I = false;
        }
        IKitViewService iKitViewService = this.B;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("viewDisappear", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
        if (!params.LIZJ && this.W) {
            JSONObject jSONObject = new JSONObject();
            int i = this.N + 1;
            this.N = i;
            jSONObject.put("number", i);
            IKitViewService iKitViewService = this.B;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("feedVideoPlay", jSONObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) throws JSONException {
        IKitViewService iKitViewService;
        IKitViewService iKitViewService2 = this.B;
        if (iKitViewService2 != null) {
            iKitViewService2.sendEvent("viewAppear", null);
        }
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        c193j.getClass();
        if (!C193J.LIZLLL(awemeLJJLIL)) {
            SplashAdLogger.SHOW.d("LynxAdButton", "lynx onResume 非原生开屏，return");
            return;
        }
        this.I = false;
        String strLJLI = LJLI();
        if (strLJLI != null && (iKitViewService = this.B) != null) {
            LJLLLLLL(iKitViewService, strLJLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        String strLJLI;
        IKitViewService iKitViewService;
        super.LJJJJJ(str);
        if (Intrinsics.areEqual(this.a.getEventType(), "general_search") && LJJLIIIJLJLI(this.a.LIZLLL()) && LJLJL() && LJLJL() && (strLJLI = LJLI()) != null && (iKitViewService = this.B) != null) {
            iKitViewService.sendEvent("feedButtonDataUpdate", new JSONObject(strLJLI));
        }
    }

    public final void LJJLIIJ(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("live_group_id", LJL(LJLI()));
            TerminalMonitor.monitorStatusRate("aweme_live_lynx_show_error_rate", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ly.abs21", "climo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final String LJLIIIL(C194X c194x) {
        String strLIZJ;
        String strLIZJ2;
        if (c194x != null) {
            strLIZJ = c194x.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            if (c194x == null || (strLIZJ2 = c194x.LIZJ()) == null) {
                return "";
            }
            return strLIZJ2;
        }
        if (LJLJJL()) {
            return "live_appoint";
        }
        if (LJLJJLL()) {
            return "follow_module";
        }
        return "button";
    }

    public final void LJZL(long j) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<Long> c1673830tYA;
        C21426618mT.LIZ("LynxButton", "执行fallback逻辑");
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJI(awemeRawAdLIZIZ, LJJL(), 8);
        AdALogHelper.LJIIIIZZ("*****_lite_brand_trace splash_top_x_lynx", "lynx 失败，展示nativie button");
        C1567830qnC c1567830qnC = this.f9193O;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.postValue(Long.valueOf(j));
        }
        this.f9194X = true;
    }

    @Subscribe
    public final void buttonClick(C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        AdALogHelper.LJIIIIZZ("LynxAdButton", "buttonClick");
        BulletContainerView bulletContainerView = this.E;
        if (bulletContainerView != null && buttonClickEvent.LIZIZ == bulletContainerView.hashCode()) {
            if (LJZ()) {
                LJLLILLLL(buttonClickEvent);
                return;
            }
            return;
        }
        AdALogHelper.LIZJ("LynxAdButton", "hash 不匹配");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1555580qTR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.E;
        int i = 0;
        if (bulletContainerView != null && event.LIZIZ == bulletContainerView.hashCode()) {
            int i2 = event.LIZ;
            if (i2 > 0) {
                i = i2;
            }
            C196Y.LIZIZ.LJIIJ(i * 1000, new ALambdaS875S0100000_44(this, 263));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        int i = 4;
        if (this.W) {
            if (z || !LJLJLJ()) {
                FrameLayout frameLayoutLJJLJ = LJJLJ();
                if (!z) {
                    i = 0;
                }
                frameLayoutLJJLJ.setVisibility(i);
            }
        } else {
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIL = LJJLIL();
            c193j.getClass();
            if (C193J.LIZLLL(awemeLJJLIL) && C193J.LIZIZ(LJJLIL())) {
                FrameLayout frameLayoutLJJLJ2 = LJJLJ();
                if (!z) {
                    i = 0;
                }
                frameLayoutLJJLJ2.setVisibility(i);
            }
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedTopButtonAnimationEvent(C1555590qTS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.E;
        if (bulletContainerView != null && event.LIZIZ == bulletContainerView.hashCode()) {
            LL((float) Math.floor(UIUtils.dip2Px(LJJLL(), (float) event.LIZ.optDouble("yOffset", 0.0d))), (float) event.LIZ.optDouble("alpha"), (long) (event.LIZ.optDouble("duration") * 1000));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.194Y] */
    public AbsLynxAdButtonViewComponent(C146D provider) {
        AdComponentMonitor adComponentMonitor;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 259));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 262));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 258));
        this.H = "";
        this.f9192J = new View.OnLayoutChangeListener() { // from class: X.194Y
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJLLLL();
            }
        };
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 228));
        if (!AdDisableUnusedTraceExp.LIZ()) {
            adComponentMonitor = new AdComponentMonitor();
        } else {
            adComponentMonitor = null;
        }
        this.L = adComponentMonitor;
        this.N = 1;
        this.P0 = "";
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 29));
        this.b1 = new AObjectS166S0100000_29(this, 108);
        this.g1 = new AObjectS166S0100000_29(this, 105);
        this.p1 = new AObjectS166S0100000_29(this, 106);
        this.u1 = new AObjectS166S0100000_29(this, 107);
        this.v1 = new AObjectS181S0100000_44(this, 143);
        this.x1 = new AObjectS181S0100000_44(this, 144);
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(323));
    }

    public final boolean LJJLIIIJLJLI(C21615119bm c21615119bm) {
        AwemeRawAd awemeRawAdLIZIZ;
        String eventType;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL == null) {
            return false;
        }
        if (!c21615119bm.hasLandPage() && !c21615119bm.hasAdPhone() && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) == null || !Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType())) && !CommonAdDataBaseUtils.LJJZ(awemeLJJLIL))) {
            AwemeNationalTask awemeNationalTask = awemeLJJLIL.getAwemeNationalTask();
            String openUrl = null;
            if ((awemeNationalTask == null || awemeNationalTask.getLiveAppointment() == null) && ((!CommonAdDataBaseUtils.LJJJJL(awemeLJJLIL) || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) == null || awemeRawAdLIZIZ2.getLynxRawData() == null) && !AwemeRawAdExtensions.LJIILLIIL(awemeLJJLIL))) {
                C146D c146d = this.a;
                if (c146d != null) {
                    eventType = c146d.getEventType();
                } else {
                    eventType = null;
                }
                if (!C193I.LJIIJJI(eventType)) {
                    return false;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
                if (awemeRawAdLIZIZ3 != null) {
                    numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getLocalAssetType());
                } else {
                    numValueOf = null;
                }
                if (C0G0D.LJI(numValueOf) <= 0 || !C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(awemeLJJLIL))) {
                    return false;
                }
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
                if (awemeRawAdLIZIZ4 != null) {
                    openUrl = awemeRawAdLIZIZ4.getOpenUrl();
                }
                if (!StringExtKt.isNotNullOrEmpty(openUrl)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LJLLL(long j) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1673830tYA<Integer> c1673830tYA;
        String strLJLI;
        if (this.f && !this.f9194X && !this.W) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            C21426618mT.LIZ("LynxButton", "开始延迟展示button");
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme awemeLJJLIL = LJJLIL();
            String aid = null;
            if (awemeLJJLIL != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ComponentTraceHelper.LJI(awemeRawAdLIZIZ, LJJL(), 3);
            Aweme awemeLJJLIL2 = LJJLIL();
            if (awemeLJJLIL2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL2);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            if (LJLJJI(awemeRawAdLIZIZ2)) {
                return;
            }
            if (!LJZ()) {
                LJZL(j);
                return;
            }
            if (LJJLIIIJLLLLLLLZ() && UIUtils.isViewVisible(LJJLJ())) {
                LJLLLL();
                return;
            }
            this.H1 = j;
            IKitViewService iKitViewService = this.B;
            if (iKitViewService != null && (strLJLI = LJLI()) != null) {
                SplashAdLogger.SHOW.d("LynxAdButton", "首帧回调开始发送feedButtonDataUpdate事件");
                LJLLLLLL(iKitViewService, strLJLI);
            }
            if (this.F == null) {
                this.F = new C194O(this, intRef);
            }
            C1567830qnC c1567830qnC = this.f9193O;
            if (c1567830qnC != null && (c1673830tYA = c1567830qnC.a) != null) {
                c1673830tYA.setValue(Integer.valueOf(intRef.element));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx 首帧回调，showButtonAfterSeconds ，延时 ");
            sb.append(intRef.element);
            sb.append(" ms，尝试展示lynx button");
            AdALogHelper.LJIIIIZZ("splash_topp_x_lynx", StringBuilderCache.release(sb));
            if (intRef.element <= 0) {
                C194O c194o = this.F;
                if (c194o != null) {
                    c194o.run();
                    return;
                }
                return;
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null) {
                Aweme aweme = this.a.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                adFeedPlayerVM.Yk1(new C501040Je7(aid, intRef.element, 0, new ALambdaS981S0100000_44(this, 27), null, 20), true);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void animationParams(C1556990qVi feedButtonAnimationEvent) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        AdFeedUIControlVM adFeedUIControlVM;
        C1673830tYA<C21401518iQ> c1673830tYA;
        C21401518iQ value;
        Intrinsics.checkNotNullParameter(feedButtonAnimationEvent, "feedButtonAnimationEvent");
        AdALogHelper.LJIIIIZZ("LynxAdButton", "animationParams, receive event");
        BulletContainerView bulletContainerView = this.E;
        if (bulletContainerView != null && feedButtonAnimationEvent.LIZIZ == bulletContainerView.hashCode()) {
            C21426618mT.LIZ("LynxButton", "真正展示button，并且开始动画");
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme awemeLJJLIL = LJJLIL();
            if (awemeLJJLIL != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ComponentTraceHelper.LJI(awemeRawAdLIZIZ, LJJL(), 6);
            if (LJLJLJ()) {
                this.V = new C194V(this, feedButtonAnimationEvent);
                return;
            }
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIL2 = LJJLIL();
            c193j.getClass();
            if (C193J.LIZLLL(awemeLJJLIL2) && C193J.LIZIZ(LJJLIL()) && (adFeedUIControlVM = this.c) != null && (c1673830tYA = adFeedUIControlVM.f) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) {
                LJJLJ().setVisibility(4);
                return;
            } else {
                LJZI(feedButtonAnimationEvent.LIZ);
                return;
            }
        }
        AdALogHelper.LIZJ("LynxAdButton", "hash 不匹配");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedElementStatusEvent(C1555610qTU event) throws JSONException {
        int iAreEqual;
        int iAreEqual2;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.E;
        int iAreEqual3 = 0;
        iAreEqual3 = 0;
        if (bulletContainerView != null && event.LIZ == bulletContainerView.hashCode() && (event.LIZIZ instanceof InterfaceC537170KvI)) {
            JSONObject jSONObject = new JSONObject();
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.q) != null) {
                iAreEqual = Intrinsics.areEqual(c1673830tYA3.getValue(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            jSONObject.put("sharePanel", iAreEqual);
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.q) != null) {
                iAreEqual2 = Intrinsics.areEqual(c1673830tYA2.getValue(), Boolean.TRUE);
            } else {
                iAreEqual2 = 0;
            }
            jSONObject.put("commentPanel", iAreEqual2);
            jSONObject.put("similarRecommend", LJLJLJ() ? 1 : 0);
            C1567840qnD c1567840qnD = this.P;
            if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
                iAreEqual3 = Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE);
            }
            jSONObject.put("lightLanding", iAreEqual3);
            jSONObject.put("buttonOffset", UIUtils.px2dip(LJJLL(), LJJZZI().getMeasuredHeight()));
            Object obj = event.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.bridge.BaseBridgeMethod.IReturn");
            ((InterfaceC537170KvI) obj).onSuccess(jSONObject);
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    public void LJZI(C194X animationParams) throws JSONException {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C21401518iQ> c1673830tYA2;
        C21401518iQ value;
        long jCurrentTimeMillis;
        AwemeRawAd awemeRawAdLIZIZ;
        Long l;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<AdQpons> adQpons;
        String aid;
        long millis;
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show animation ");
        sb.append(animationParams.LIZ());
        sb.append(" height: ");
        sb.append(animationParams.LIZIZ());
        AdALogHelper.LJIIIIZZ("LynxAdButton", StringBuilderCache.release(sb));
        int iDip2Px = (int) UIUtils.dip2Px(LJJLL(), 12.0f);
        this.G = UIUtils.dip2Px(LJJLL(), animationParams.LIZIZ());
        LJLLLL();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDip2Px, (int) this.G);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        valueAnimatorOfInt.setDuration(animationParams.LIZ());
        LJJLJ().setPivotY(this.G);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS28S0101000_29(iDip2Px, this, 0));
        if (!CommonAdDataBaseUtils.LJLIIL(LJJLIL(), this.a.getEventType())) {
            Runnable runnable = new Runnable() { // from class: X.194W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IKitViewService iKitViewService = this.a.B;
                    if (iKitViewService != null) {
                        iKitViewService.sendEvent("feedButtonStartFlash", null);
                    }
                }
            };
            this.L1 = runnable;
            Handler handlerLJIIIIZZ = this.a.LJIIIIZZ(0, null);
            if (LJLIIL() != null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
                Intrinsics.checkNotNull(awemeRawAdLJLIIL);
                int showButtonColorSeconds = awemeRawAdLJLIIL.getShowButtonColorSeconds();
                Intrinsics.checkNotNull(LJLIIL());
                millis = timeUnit.toMillis(showButtonColorSeconds - r0.getShowButtonSeconds());
            } else {
                millis = 0;
            }
            handlerLJIIIIZZ.postDelayed(runnable, millis);
        }
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        c193j.getClass();
        if (C193J.LIZLLL(awemeLJJLIL)) {
            if (C193J.LIZIZ(LJJLIL())) {
                LJJLJ().setVisibility(0);
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx showButton 真正展示button时，依据开屏是否结束，设置lynx 容器可见性 ");
            sb2.append(C193J.LIZIZ(LJJLIL()));
            splashAdLogger.d("LynxAdButton", StringBuilderCache.release(sb2));
        } else {
            if (LJLIL() > 0) {
                valueAnimatorOfInt.start();
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                AdFeedUIControlVM adFeedUIControlVM = this.c;
                if ((adFeedUIControlVM == null || (c1673830tYA2 = adFeedUIControlVM.f) == null || (value = c1673830tYA2.getValue()) == null || !value.LIZ) && ((c1673740tY1 = this.b) == null || (c1673830tYA = c1673740tY1.l) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE))) {
                    LJJLJ().setVisibility(0);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        this.W = true;
        this.H = LJLIIIL(animationParams);
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && awemeLJJLIL2.isAd()) {
            HashMap map = new HashMap();
            Aweme awemeLJJLIL3 = LJJLIL();
            if (awemeLJJLIL3 != null && (aid = awemeLJJLIL3.getAid()) != null) {
                C21403418ij.LIZIZ(aid, map);
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", LJLIIL(), "othershow", null);
            c19818112ZcLJ.LIZLLL(this.H, "refer");
            if (LJJLIIIJLLLLLLLZ()) {
                c19818112ZcLJ.LIZJ("button_lynx_optimization", "sub_refer");
            } else {
                c19818112ZcLJ.LIZJ("button_lynx", "sub_refer");
            }
            c19818112ZcLJ.LIZJ(1, "is_from_component");
            Aweme awemeLJJLIL4 = LJJLIL();
            if (awemeLJJLIL4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL4)) != null && (adQpons = awemeRawAdLIZIZ2.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
                c19818112ZcLJ.LIZJ("bonus", "click_type");
            }
            if (CommonAdDataBaseUtils.LJJLJ(LJJLIL())) {
                Aweme awemeLJJLIL5 = LJJLIL();
                if (awemeLJJLIL5 != null) {
                    l = awemeLJJLIL5.authorUserId;
                } else {
                    l = null;
                }
                c19818112ZcLJ.LIZJ(String.valueOf(l), "anchor_id");
            }
            Aweme awemeLJJLIL6 = LJJLIL();
            if (awemeLJJLIL6 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL6)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getShouldMigrateNative(), Boolean.FALSE)) {
                c19818112ZcLJ.LIZJ("native_btn_exp", "render_type");
            }
            c19818112ZcLJ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ(this.a, true)), "is_scroll_back");
            c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(this.a, true)), "is_direct_show");
            c19818112ZcLJ.LIZ(map);
            c19818112ZcLJ.LJIIIZ();
            C1678560tfn.LIZ("mp_show", LJJLIL(), this.a.getEventType(), null);
        } else if (LJLJL() && LJLI() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("live_appoint_groupid", LJL(LJLI()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_liveappoint_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent", "com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent", "logButtonShow", "()V", "0");
            LJJLIIJ(1);
        }
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            C194R c194r = adComponentMonitor.LJ;
            c194r.LJI++;
            C194Q c194q = c194r.LJIIIZ.LJFF;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("showed ");
            sb3.append(c194r.LIZIZ());
            c194q.LIZJ(StringBuilderCache.release(sb3));
            if (adComponentMonitor.LJ.LIZJ != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - adComponentMonitor.LJ.LIZJ;
            } else {
                jCurrentTimeMillis = -1;
            }
            C1571090qsS c1571090qsS = adComponentMonitor.LIZLLL;
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            c1571090qsS.getClass();
            c1571090qsS.LIZ(0, "show_result", null, null, lValueOf).LIZIZ();
        }
        C192H.LIZIZ(LJJLIL(), "lynx_button", LJLILLLLZI());
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.Z = false;
    }

    public static final void LJJLIIIJL(int i, View view) {
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        SplashAdLogger.SHOW.d("LynxAdButton", "url 加载失败");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail ");
        sb.append(uri);
        AdALogHelper.LIZJ("LynxAdButton", StringBuilderCache.release(sb));
        this.Z = true;
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            adComponentMonitor.LIZ(AdComponentMonitor.ErrorFrom.LOAD, "onLoadFail", uri.toString(), e.getMessage());
        }
        if (this.H0) {
            this.H0 = false;
            LJLLJ(this.L0, uri.toString());
        }
    }

    public final void LJLLLLLL(IKitViewService iKitViewService, String str) throws JSONException {
        User author;
        if (this.I) {
            return;
        }
        C21426618mT.LIZ("LynxButton", "将打包数据发送给前端");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJI(AwemeRawAdExtensions.LIZIZ(LJJLIL()), LJJL(), 4);
        JSONObject jSONObject = new JSONObject(str);
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        c193j.getClass();
        if (C193J.LJFF(awemeLJJLIL)) {
            jSONObject.putOpt("is_live", Boolean.valueOf(C193J.LJI(LJJLIL())));
        }
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && (author = awemeLJJLIL2.getAuthor()) != null && author.isLive()) {
            jSONObject.put("is_live", true);
        }
        JSONObject jSONObjectLJJZ = LJJZ();
        if (jSONObjectLJJZ != null) {
            Iterator<String> itKeys = jSONObjectLJJZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLJJZ.opt(next));
            }
        }
        if (iKitViewService != null) {
            iKitViewService.sendEvent("feedButtonDataUpdate", jSONObject);
        }
        this.I = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SplashAdLogger.SHOW.d("LynxAdButton", "url 加载成功");
        AdComponentMonitor adComponentMonitor = this.L;
        Boolean boolValueOf = null;
        if (adComponentMonitor != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C194R c194r = adComponentMonitor.LJ;
            c194r.getClass();
            c194r.LJ++;
            C194Q c194q = c194r.LJIIIZ.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loaded ");
            sb.append(c194r.LIZIZ());
            sb.append(" url:");
            sb.append(string);
            c194q.LIZJ(StringBuilderCache.release(sb));
            adComponentMonitor.LIZLLL.LIZ(0, "preload_result", null, string, Long.valueOf(System.currentTimeMillis() - adComponentMonitor.LJ.LIZIZ)).LIZIZ();
        }
        this.B = iKitViewService;
        this.Z = false;
        String strLJLI = LJLI();
        if (strLJLI != null) {
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            Class<?> cls = (Class) this.C1.getValue();
            if (cls != null) {
                if (viewRealView != null) {
                    boolValueOf = Boolean.valueOf(viewRealView.getClass().isAssignableFrom(cls));
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    LJLLLLLL(this.B, strLJLI);
                }
            }
        }
        if (this.H0) {
            this.H0 = false;
            LJLZ();
        }
    }

    public final void LJLLJ(int i, String str) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        String str2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long l;
        String aid;
        SplashAdLogger.SHOW.d("LynxAdButton", "lynx 和lynx交互，lynx加载失败，展示普通button");
        C21426618mT.LIZ("LynxButton", "展示button失败");
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJI(awemeRawAdLIZIZ, LJJL(), 7);
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && awemeLJJLIL2.isAd()) {
            if (LJLJJLL()) {
                str2 = "follow_module";
            } else {
                str2 = "button";
            }
            if (LJLJJL()) {
                str2 = "live_appoint";
            }
            HashMap map = new HashMap();
            Aweme awemeLJJLIL3 = LJJLIL();
            if (awemeLJJLIL3 != null && (aid = awemeLJJLIL3.getAid()) != null) {
                C21403418ij.LIZIZ(aid, map);
            }
            map.put("is_scroll_back", Boolean.valueOf(SlideBackExperiment.LIZ(this.a, true)));
            map.put("is_direct_show", Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(this.a, true)));
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme awemeLJJLIL4 = LJJLIL();
            if (awemeLJJLIL4 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL4);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ2, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL(str2, "refer");
            if (LJJLIIIJLLLLLLLZ()) {
                c19818112ZcLJ.LIZJ("button_lynx_optimization", "sub_refer");
            } else {
                c19818112ZcLJ.LIZJ("button_lynx", "sub_refer");
            }
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIL5 = LJJLIL();
            c193j.getClass();
            if (C193J.LJFF(awemeLJJLIL5)) {
                Aweme awemeLJJLIL6 = LJJLIL();
                if (awemeLJJLIL6 != null) {
                    l = awemeLJJLIL6.authorUserId;
                } else {
                    l = null;
                }
                c19818112ZcLJ.LIZJ(String.valueOf(l), "anchor_id");
            }
            if (C193J.LIZLLL(LJJLIL())) {
                c19818112ZcLJ.LIZJ("load_fail", "fail_reason");
            }
            c19818112ZcLJ.LIZ(map);
            c19818112ZcLJ.LJIIIZ();
            if (LJJLIIIJLLLLLLLZ()) {
                IAdLogService iAdLogServiceLJI2 = AdLogService.LJI();
                Aweme awemeLJJLIL7 = LJJLIL();
                if (awemeLJJLIL7 != null) {
                    awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL7);
                } else {
                    awemeRawAdLIZIZ3 = null;
                }
                C19818112Zc c19818112ZcLJ2 = iAdLogServiceLJI2.LJ("draw_ad", awemeRawAdLIZIZ3, "othershow_fail", null);
                c19818112ZcLJ2.LIZLLL("card", "refer");
                c19818112ZcLJ2.LIZJ("card_lynx_optimization", "sub_refer");
                c19818112ZcLJ2.LIZJ("data_load_fail", "fail_reason");
                c19818112ZcLJ2.LIZ(map);
                c19818112ZcLJ2.LJIIIZ();
            }
            LJZL(this.H1 + i);
        } else if (LJLJL() && LJLI() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("live_appoint_groupid", LJL(LJLI()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_liveappoint_showfailed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent", "com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent", "showLynxFailInner", "(I)V", "0");
            LJJLIIJ(0);
        }
        AdComponentMonitor adComponentMonitor = this.L;
        if (adComponentMonitor != null) {
            adComponentMonitor.LIZ(AdComponentMonitor.ErrorFrom.SHOW, "fallback_to_button", str, null);
        }
    }

    public final void LL(final float f, float f2, long j) {
        LJJZZI().setPivotY(LJJZZI().getMeasuredHeight());
        C2128408Fj.LIZIZ(LJJZZI(), j, LJJZZI().getAlpha(), f2);
        LinearLayout linearLayoutLJJZZI = LJJZZI();
        float[] fArr = new float[2];
        fArr[0] = LJJZZI().getScaleY();
        float f3 = 0.0f;
        if (f <= 0.0f) {
            f3 = 1.0f;
        }
        fArr[1] = f3;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayoutLJJZZI, "scaleY", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08Fy
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                float f4 = f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startLynxButtonTransAnim, fraction:");
                sb.append(animation.getAnimatedFraction());
                sb.append(", targetYOffset:");
                sb.append(f4);
                AdALogHelper.LIZJ("LynxButton", StringBuilderCache.release(sb));
            }
        });
        AdALogHelper.LIZJ("LynxButton", "enable Auto Cancel");
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.start();
    }

    public final void LJLJLLL(BulletContainerView bulletContainerView, String str, Bundle bundle, ContextProviderFactory contextProviderFactory) {
        if (!LJFF()) {
            return;
        }
        bulletContainerView.loadUri(BulletUriBuilder.LIZIZ(str, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundle, new C1526730piu(LJJLL())), bundle, contextProviderFactory, this);
    }
}
