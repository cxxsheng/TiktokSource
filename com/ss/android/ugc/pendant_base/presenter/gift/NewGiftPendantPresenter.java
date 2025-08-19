package com.ss.android.ugc.pendant_base.presenter.gift;

import X.AbstractC1131440fRL;
import X.C0CXJ;
import X.C0XNL;
import X.C1126270fJ0;
import X.C1126400fJD;
import X.C1128930fNI;
import X.C1129130fNc;
import X.C1129430fO6;
import X.C1131430fRK;
import X.C1131450fRM;
import X.C1131460fRN;
import X.C1131470fRO;
import X.C1131490fRQ;
import X.C1131500fRR;
import X.C1131510fRS;
import X.C1131540fRV;
import X.C1131590fRa;
import X.C1131610fRc;
import X.C1131640fRf;
import X.C1132100fSP;
import X.C1132410fSu;
import X.C405440FoJ;
import X.C782650UgG;
import X.InterfaceC1125270fHO;
import X.InterfaceC1126420fJF;
import X.InterfaceC1127140fKP;
import X.InterfaceC1128920fNH;
import X.InterfaceC1129440fO7;
import X.InterfaceC1129490fOC;
import X.InterfaceC1129580fOL;
import X.InterfaceC1130900fQT;
import X.InterfaceC1131620fRd;
import X.InterfaceC1131650fRg;
import X.InterfaceC1131670fRi;
import X.InterfaceC1131680fRj;
import X.InterfaceC1131700fRl;
import X.InterfaceC1131710fRm;
import X.InterfaceC1131720fRn;
import X.InterfaceC1131730fRo;
import X.InterfaceC1131740fRp;
import X.InterfaceC779920Ubr;
import X.InterfaceViewOnClickListenerC1127150fKQ;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.growth_shopping_api.DefaultTaskPanelServiceImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService;
import com.ss.android.ugc.aweme.growth_shopping_api.ITaskPanelService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.adapt.FloatServiceAdapterComponent;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import com.ss.android.ugc.pendant_base.view.gift.RightExtendNewGiftBlock;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS43S0310000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class NewGiftPendantPresenter extends BasePendantPresenter implements InterfaceC1131710fRm, InterfaceC779920Ubr, InterfaceC1131700fRl, InterfaceC1129490fOC, View.OnClickListener, InterfaceC1128920fNH {
    public final C1126400fJD A;
    public final String o;
    public final C1129430fO6 p;
    public final String q;
    public final ConcurrentHashMap<Class<? extends InterfaceC1127140fKP>, InterfaceC1127140fKP> r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f14069t;
    public final C1131610fRc u;
    public final C1131500fRR v;
    public final C1131590fRa w;
    public final NewGiftPendantBottomPresenter x;
    public final C1131510fRS y;
    public final FloatServiceAdapterComponent z;

    @Override // X.InterfaceC1128920fNH
    public final void LLLJ(String clickEnterFrom, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
    }

    @Override // X.InterfaceC1126420fJF
    public final List<InterfaceC1130900fQT> LLJL() {
        return this.b;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, X.AbstractC1130810fQK
    public final String LLZLLLL() {
        return this.o;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final C1129430fO6 b() {
        return this.p;
    }

    @Override // X.InterfaceC1131710fRm
    public final void LLZ() {
        ALog.i(this.q, "onActiveStatusChange");
    }

    @Override // X.InterfaceC1126420fJF
    public final String getEnterFrom() {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        return GiftPendantStatusManager.LIZJ();
    }

    @Override // X.InterfaceC1126420fJF
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final NewGiftPendant getTopView() {
        InterfaceC1130900fQT topView = super.getTopView();
        if (topView instanceof NewGiftPendant) {
            return (NewGiftPendant) topView;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void stopPendantCount() {
        super.stopPendantCount();
        C782650UgG.LIZ.LIZIZ(this);
    }

    @Override // X.InterfaceC1131700fRl
    public final void LJJJZ() {
        if (C1131490fRQ.LIZ() > 0) {
            C782650UgG.LIZ.LIZ(this);
        } else {
            C782650UgG.LIZ.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC1129490fOC
    public final boolean LJJLJ() {
        AbstractC1131440fRL currentBlock;
        NewGiftPendant topView = getTopView();
        if (topView == null || (currentBlock = topView.getCurrentBlock()) == null || !currentBlock.LJJJZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void c() {
        ALog.i(this.q, "onCoolDownFinish");
        InterfaceC1129440fO7 interfaceC1129440fO7 = this.p.LIZJ;
        if (interfaceC1129440fO7 instanceof InterfaceC1129580fOL) {
            Intrinsics.checkNotNull(interfaceC1129440fO7, "null cannot be cast to non-null type com.ss.android.ugc.pendant.pipline.ICoolDownTimerPipeline");
            ((InterfaceC1129580fOL) interfaceC1129440fO7).LJII();
        } else {
            super.c();
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void startPendantCount() {
        ALog.i(this.q, "startPendantCount");
        this.w.getClass();
        super.startPendantCount();
        C782650UgG.LIZ.LIZ(this);
    }

    public final void h() {
        Integer numValueOf;
        this.v.getClass();
        this.u.getClass();
        NewGiftPendantBottomPresenter newGiftPendantBottomPresenter = this.x;
        String str = newGiftPendantBottomPresenter.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncPendantBottomWidget ");
        C1131460fRN c1131460fRN = newGiftPendantBottomPresenter.b;
        if (c1131460fRN != null) {
            numValueOf = Integer.valueOf(c1131460fRN.LJ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i(str, StringBuilderCache.release(sb));
        this.y.LJJJI();
        InterfaceC1131620fRd interfaceC1131620fRd = (InterfaceC1131620fRd) C1128930fNI.LIZ(InterfaceC1131620fRd.class);
        if (interfaceC1131620fRd != null) {
            IShoppingAllowanceService iShoppingAllowanceService = (IShoppingAllowanceService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IShoppingAllowanceService.class));
            if (iShoppingAllowanceService != null) {
                iShoppingAllowanceService.LIZ();
            }
            interfaceC1131620fRd.LJJLIIIJL(false, null);
        }
    }

    @Override // X.InterfaceC779920Ubr
    public final void LIZLLL() {
        long jLIZ = C1131490fRQ.LIZ();
        C405440FoJ c405440FoJ = this.w.c;
        long j = c405440FoJ.LIZLLL + 1000;
        c405440FoJ.LIZLLL = j;
        if (jLIZ > 0 && j >= jLIZ) {
            String str = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("longVideoLimitTime = ");
            sb.append(C1131490fRQ.LIZ());
            ALog.i(str, StringBuilderCache.release(sb));
            C1132100fSP.LJ(this.w.c.LIZIZ, "limit_reach", getCurShowScene());
            C1131590fRa c1131590fRa = this.w;
            String str2 = c1131590fRa.c.LIZIZ;
            synchronized (c1131590fRa) {
                String str3 = c1131590fRa.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPlayCompleted tag:");
                sb2.append(str2);
                sb2.append("  scene:");
                sb2.append("scene_video");
                ALog.i(str3, StringBuilderCache.release(sb2));
                c1131590fRa.c.LIZIZ(String.valueOf(str2));
                c1131590fRa.a.stopPendantCount();
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null) {
                    iGoldBoosterServiceLIZ.stopTimer();
                }
                ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).pauseCountingForScene("scene_video");
            }
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void updateProgress(float f) {
        super.updateProgress(f);
        C1132410fSu.LIZIZ(this.w.c.LIZIZ, f, false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            f(this, view);
        } else {
            OperateMonitor.onClick(view, NewGiftPendantPresenter.class.getName());
            f(this, view);
        }
    }

    @Override // X.AbstractC1130810fQK
    public final void a(InterfaceC1130900fQT view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ALog.i(this.q, "syncViewState");
        if (!AccountProxyService.userService().isLogin()) {
            NewGiftPendant topView = getTopView();
            if (topView != null) {
                topView.e();
                return;
            }
            return;
        }
        NewGiftPendant topView2 = getTopView();
        if (topView2 != null) {
            topView2.c();
        }
        h();
        LJJLIIIJ(0.0f, VideoPendantPosition.LIZIZ);
        updateProgress(this.p.LIZJ.getProgress());
    }

    @Override // X.InterfaceC1129490fOC
    public final <T extends InterfaceC1127140fKP> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.r.get(clazz) == null) {
            InterfaceC1125270fHO interfaceC1125270fHOQuery = this.A.query(clazz);
            if (!(interfaceC1125270fHOQuery instanceof InterfaceC1127140fKP)) {
                return null;
            }
            return (T) interfaceC1125270fHOQuery;
        }
        InterfaceC1127140fKP interfaceC1127140fKP = this.r.get(clazz);
        if (!(interfaceC1127140fKP instanceof InterfaceC1127140fKP)) {
            return null;
        }
        return (T) interfaceC1127140fKP;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void d(InterfaceC1130900fQT view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.LIZLLL(0.0f, VideoPendantPosition.LIZIZ);
        if (!this.s) {
            this.s = true;
            this.r.put(InterfaceC1131740fRp.class, this.u);
            this.r.put(InterfaceC1131680fRj.class, this.v);
            this.r.put(InterfaceC1131730fRo.class, this.x);
            this.r.put(InterfaceC1131720fRn.class, this.w);
            this.r.put(InterfaceC1131670fRi.class, this.y);
            C1126400fJD c1126400fJD = this.A;
            c1126400fJD.LJJIJL(InterfaceC1131620fRd.class, new C1131430fRK(c1126400fJD));
            this.A.LJJIJL(InterfaceC1126420fJF.class, this);
            this.A.LJJIJL(InterfaceC1128920fNH.class, this);
            this.A.LJJIJL(InterfaceViewOnClickListenerC1127150fKQ.class, new C1126270fJ0(this.A));
        }
        View view2 = view.getView();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        }
    }

    @Override // X.InterfaceC1129490fOC
    public final void LJJIJL(boolean z) {
        RightExtendNewGiftBlock rightExtendGiftBlock;
        String str = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" changeUserStatus isLogin : ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        GiftPendantStatusManager.LJIIIZ = false;
        if (z) {
            NewGiftPendant topView = getTopView();
            if (topView != null) {
                topView.c();
            }
        } else {
            this.f14069t = -1;
            updateProgress(0.0f);
            NewGiftPendant topView2 = getTopView();
            if (topView2 != null) {
                topView2.e();
            }
        }
        GiftPendantStatusManager.LJI = false;
        C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZ;
        C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZ;
        GiftPendantStatusManager.LJIIIIZZ(null);
        NewGiftPendantBottomPresenter newGiftPendantBottomPresenter = this.x;
        AFLambdaS323S0000000_25.get$arr$(621);
        ALog.i(newGiftPendantBottomPresenter.a, "hidePendantBottomWidget");
        newGiftPendantBottomPresenter.b = null;
        newGiftPendantBottomPresenter.c = null;
        C1131610fRc c1131610fRc = this.u;
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(622);
        NewGiftPendant topView3 = c1131610fRc.a.getTopView();
        if (topView3 != null && (rightExtendGiftBlock = topView3.getRightExtendGiftBlock()) != null) {
            rightExtendGiftBlock.LJ(new ALambdaS43S0310000_25(c1131610fRc, (C1131610fRc) null, (C1131540fRV) false, (boolean) aFLambdaS323S0000000_25, (Function0<Unit>) 7), false);
        }
        this.v.LJLLI(AFLambdaS323S0000000_25.get$arr$(623));
        this.y.LJJIJL();
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void hidePendant(boolean z, boolean z2) {
        String str = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePendant withAnimation:");
        sb.append(z);
        sb.append("  hideAll:");
        sb.append(z2);
        ALog.i(str, StringBuilderCache.release(sb));
        if (z2) {
            LLZZJLIL();
        } else {
            NewGiftPendant topView = getTopView();
            if (topView != null) {
                topView.LJJIJL(true, z, null, 0.0f);
            }
        }
        C1131590fRa c1131590fRa = this.w;
        ALog.i(c1131590fRa.b, "stopPendantCount ");
        c1131590fRa.a.stopPendantCount();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGiftPendantPresenter(C1129430fO6 pipelineConfig, String key) {
        super(pipelineConfig, key);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.o = key;
        this.p = pipelineConfig;
        this.q = "NewGiftPendantPresenter";
        this.r = new ConcurrentHashMap<>();
        this.f14069t = -1;
        this.u = new C1131610fRc(this);
        this.v = new C1131500fRR(this);
        this.w = new C1131590fRa(this);
        this.x = new NewGiftPendantBottomPresenter(this);
        this.y = new C1131510fRS(this);
        this.z = new FloatServiceAdapterComponent(this);
        this.A = new C1126400fJD();
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void LJJLIIIJ(float f, float f2) {
        PointF pointFLIZ;
        IPendantConfig iPendantConfigLIZ;
        String str = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updatePosition : ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        ALog.i(str, StringBuilderCache.release(sb));
        VideoPendantPosition.LIZJ = f;
        VideoPendantPosition.LIZIZ = f2;
        FloatServiceAdapterComponent floatServiceAdapterComponent = this.z;
        PointF pointF = new PointF(f, f2);
        floatServiceAdapterComponent.getClass();
        String str2 = floatServiceAdapterComponent.e;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePosition ");
        C1129130fNc c1129130fNc = floatServiceAdapterComponent.a;
        if (c1129130fNc != null) {
            pointFLIZ = c1129130fNc.LIZ();
        } else {
            pointFLIZ = null;
        }
        sb2.append(pointFLIZ);
        sb2.append(' ');
        sb2.append(pointF);
        sb2.append(' ');
        ALog.i(str2, StringBuilderCache.release(sb2));
        IPendantConfig iPendantConfigLIZ2 = PendantConfigImpl.LIZ();
        if (iPendantConfigLIZ2 != null && iPendantConfigLIZ2.isHitAllowancePendant() && (iPendantConfigLIZ = PendantConfigImpl.LIZ()) != null && iPendantConfigLIZ.isGiftPendantEnable()) {
            C1129130fNc c1129130fNc2 = floatServiceAdapterComponent.a;
            if (c1129130fNc2 == null) {
                floatServiceAdapterComponent.f = pointF;
            } else {
                c1129130fNc2.LIZIZ(pointF);
            }
        }
        super.LJJLIIIJ(f, f2);
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void showPendant(boolean z, boolean z2) {
        String str = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGiftPendant withAnimation:");
        sb.append(z);
        sb.append("  showAll:");
        sb.append(z2);
        ALog.i(str, StringBuilderCache.release(sb));
        NewGiftPendant topView = getTopView();
        if (topView != null) {
            topView.LJJIJL(false, z, new C1131640fRf() { // from class: X.0fRI
                public DelegateAnimatorListener _d_p;

                @Override // X.C1131640fRf
                public final void LIZ() {
                    Iterator<InterfaceC1130900fQT> it = this.b.b.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        InterfaceC1130900fQT next = it.next();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.IAnimationStateView");
                        ((InterfaceC1130730fQC) next).LJJIJL(false, false, null, 0.0f);
                    }
                    this.b.h();
                }
            }, 0.0f);
        }
        if (!z) {
            h();
        }
        C1131590fRa c1131590fRa = this.w;
        ALog.i(c1131590fRa.b, "start pendant count");
        if (GiftPendantStatusManager.LJI && !c1131590fRa.c.LIZ()) {
            c1131590fRa.c.getClass();
        }
        ALog.i(c1131590fRa.b, "cant startPendantCount ,not needStart");
    }

    public static void f(final NewGiftPendantPresenter newGiftPendantPresenter, View view) {
        Map<String, String> mapLIZIZ;
        String strLLLJIL;
        Map<String, String> mapLIZIZ2;
        Map<String, String> mapLIZIZ3;
        NewGiftPendant topView;
        Map<String, String> mapLIZIZ4;
        ALog.i(newGiftPendantPresenter.q, " onClick");
        String simpleName = null;
        if (newGiftPendantPresenter.u.b) {
            C1131460fRN c1131460fRN = newGiftPendantPresenter.x.b;
            if (c1131460fRN != null) {
                mapLIZIZ4 = c1131460fRN.LIZIZ();
            } else {
                mapLIZIZ4 = null;
            }
            C1131450fRM.LIZ("", true, null, mapLIZIZ4);
        } else {
            C1131500fRR c1131500fRR = newGiftPendantPresenter.v;
            if (c1131500fRR.b) {
                Map<String, String> map = c1131500fRR.c;
                C1131460fRN c1131460fRN2 = newGiftPendantPresenter.x.b;
                if (c1131460fRN2 != null) {
                    mapLIZIZ3 = c1131460fRN2.LIZIZ();
                } else {
                    mapLIZIZ3 = null;
                }
                C1131450fRM.LIZ(null, true, map, mapLIZIZ3);
            } else {
                InterfaceC1131650fRg interfaceC1131650fRg = (InterfaceC1131650fRg) newGiftPendantPresenter.A.LJJ(InterfaceC1131650fRg.class);
                if (interfaceC1131650fRg != null && interfaceC1131650fRg.LJJJJI()) {
                    InterfaceC1131650fRg interfaceC1131650fRg2 = (InterfaceC1131650fRg) newGiftPendantPresenter.A.LJJ(InterfaceC1131650fRg.class);
                    if (interfaceC1131650fRg2 != null) {
                        strLLLJIL = interfaceC1131650fRg2.LLLJIL();
                    } else {
                        strLLLJIL = null;
                    }
                    C1131460fRN c1131460fRN3 = newGiftPendantPresenter.x.b;
                    if (c1131460fRN3 != null) {
                        mapLIZIZ2 = c1131460fRN3.LIZIZ();
                    } else {
                        mapLIZIZ2 = null;
                    }
                    C1131450fRM.LIZ(strLLLJIL, true, null, mapLIZIZ2);
                } else {
                    C1131460fRN c1131460fRN4 = newGiftPendantPresenter.x.b;
                    if (c1131460fRN4 != null) {
                        mapLIZIZ = c1131460fRN4.LIZIZ();
                    } else {
                        mapLIZIZ = null;
                    }
                    C1131450fRM.LIZ(null, false, null, mapLIZIZ);
                }
            }
        }
        if (AccountProxyService.userService().isLogin()) {
            NewGiftPendant topView2 = newGiftPendantPresenter.getTopView();
            if (topView2 != null) {
                ALog.i(topView2.E, "isNotActivatedViewShow");
                if (topView2.F.getVisibility() == 0 && (topView = newGiftPendantPresenter.getTopView()) != null) {
                    topView.c();
                }
            }
            InterfaceC1129490fOC interfaceC1129490fOCLJ = PendantFactoryImpl.LJII().LJ();
            if (interfaceC1129490fOCLJ != null) {
                interfaceC1129490fOCLJ.LLLLL(null, true, false, false);
            }
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
            AccountProxyService.showLogin(currentActivity, GiftPendantStatusManager.LIZJ(), "ecom_shopping_pendant", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: X.0fRZ
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    ALog.i(this.a.q, "showLogin onResultOK");
                    NewGiftPendant topView3 = this.a.getTopView();
                    if (topView3 != null) {
                        topView3.c();
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    ALog.i(this.a.q, "showLogin onResultCancelled");
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(newGiftPendantPresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pre.gi.NewGiftPendantPresenter", "com_ss_android_ugc_pendant_base_presenter_gift_NewGiftPendantPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1129490fOC
    public final void LLLLL(final JsonObject jsonObject, final boolean z, final boolean z2, boolean z3) {
        final FragmentActivity fragmentActivity;
        long j;
        ALog.i(this.q, "showTaskPanel");
        NewGiftPendant topView = getTopView();
        Context context = null;
        if (topView != null) {
            context = topView.getContext();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
            C0CXJ c0cxj = GiftPendantStatusManager.LJIIIIZZ;
            if (c0cxj != null && c0cxj.LIZ()) {
                C1131590fRa c1131590fRa = this.w;
                ALog.i(c1131590fRa.b, "stopPendantCount ");
                c1131590fRa.a.stopPendantCount();
                final String strLIZJ = GiftPendantStatusManager.LIZJ();
                if (z3) {
                    j = 300;
                } else {
                    j = 0;
                }
                Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter$showTaskPanel$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        ITaskPanelService iTaskPanelServiceLIZJ;
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPanelService.class, false);
                        if (serviceFromMap != null) {
                            iTaskPanelServiceLIZJ = (ITaskPanelService) serviceFromMap;
                        } else {
                            iTaskPanelServiceLIZJ = DefaultTaskPanelServiceImpl.LIZJ();
                        }
                        if (iTaskPanelServiceLIZJ != null) {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            String str = strLIZJ;
                            JsonObject jsonObject2 = jsonObject;
                            if (jsonObject2 != null) {
                                MapsKt__MapsKt.mutableMapOf(TuplesKt.to("task_panel_info", FastJSONObject.LIZIZ(jsonObject2)));
                            }
                            iTaskPanelServiceLIZJ.LIZ(fragmentActivity2, str, "shoppingTab");
                        }
                        return Unit.INSTANCE;
                    }
                }, 168), new AConsumerS112S0100000_25((Function1) NewGiftPendantPresenter$showTaskPanel$2.INSTANCE, 168));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.l.add(disposableSubscribe);
                return;
            }
            ALog.i(this.q, "showTaskPanel  canOpen is false");
        }
    }
}
