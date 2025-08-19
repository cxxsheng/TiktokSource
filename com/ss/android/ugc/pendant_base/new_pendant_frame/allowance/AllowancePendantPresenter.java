package com.ss.android.ugc.pendant_base.new_pendant_frame.allowance;

import X.C08RV;
import X.C1126350fJ8;
import X.C1126380fJB;
import X.C1127460fKv;
import X.C1127600fL9;
import X.C1127740fLN;
import X.C1128110fLy;
import X.C1128120fLz;
import X.C1128350fMM;
import X.C1128360fMN;
import X.C1128380fMP;
import X.C1128420fMT;
import X.C1128560fMh;
import X.C1128690fMu;
import X.C1128870fNC;
import X.C1129130fNc;
import X.C1130450fPk;
import X.C1131490fRQ;
import X.C1132960fTn;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133060fTx;
import X.C1133620fUr;
import X.C1677560teB;
import X.C2002107m4;
import X.InterfaceC1106560enD;
import X.InterfaceC1126340fJ7;
import X.InterfaceC1126360fJ9;
import X.InterfaceC1126390fJC;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126760fJn;
import X.InterfaceC1128410fMS;
import X.InterfaceC1128600fMl;
import X.InterfaceC1128610fMm;
import X.InterfaceC1128640fMp;
import X.InterfaceC1128660fMr;
import X.InterfaceC1128680fMt;
import X.InterfaceC1134090fVc;
import X.InterfaceViewOnClickListenerC1126320fJ5;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.component.SwitchComponent;
import com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.component.VideoTimeLimitComponent;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.ugc.aweme.FeedEventCardInfo;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS35S0010000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class AllowancePendantPresenter extends C1128560fMh implements InterfaceC1126360fJ9 {
    public final String k;
    public final C1128420fMT l;

    /* renamed from: m, reason: collision with root package name */
    public final C1126380fJB f14058m;
    public final String n;

    @Override // X.C1128560fMh
    public final String LLZ() {
        return this.k;
    }

    @Override // X.C1128560fMh
    public final C1128420fMT LLZLLLL() {
        return this.l;
    }

    @Override // X.C1128560fMh, X.InterfaceC1126760fJn
    public final void startPendantCount() {
        if (LLZZJLIL()) {
            super.startPendantCount();
        }
    }

    @Override // X.C1128560fMh, X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1128680fMt interfaceC1128680fMt = (InterfaceC1128680fMt) C1128380fMP.LIZ(InterfaceC1128680fMt.class);
        if (interfaceC1128680fMt != null) {
            interfaceC1128680fMt.LLIIJI();
        }
    }

    public final boolean LLZZJLIL() {
        InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.f14058m.query(InterfaceC1128640fMp.class);
        if (interfaceC1128640fMp != null && interfaceC1128640fMp.isPendantFold()) {
            ALog.i(this.n, "startPendantCount, pendant is fold");
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            ALog.i(this.n, "startPendantCount, not login");
            return false;
        }
        C1128350fMM c1128350fMM = C1128350fMM.LIZ;
        C1128360fMN c1128360fMNLIZ = c1128350fMM.LIZ();
        if (c1128360fMNLIZ == null || c1128360fMNLIZ.LIZJ) {
            int i = C1131490fRQ.LIZ;
            if (C1131490fRQ.LJII != 0) {
                C1128360fMN c1128360fMNLIZ2 = c1128350fMM.LIZ();
                if (c1128360fMNLIZ2 != null && !c1128360fMNLIZ2.LIZLLL) {
                    ALog.i(this.n, "startPendantCount not showing view");
                    return false;
                }
                C1128360fMN c1128360fMNLIZ3 = c1128350fMM.LIZ();
                if (c1128360fMNLIZ3 == null || !c1128360fMNLIZ3.LJI) {
                    return true;
                }
                ALog.i(this.n, "startPendantCount, blockPendantCount=true");
                return false;
            }
        }
        ALog.i(this.n, "startPendantCount, needStartCycle = false");
        return false;
    }

    @Override // X.InterfaceC1126360fJ9
    public final void LLLLILI(boolean z) {
        C1128350fMM.LIZ.LIZIZ(new ALambdaS35S0010000_25(z, 3));
    }

    @Override // X.C1128560fMh, X.InterfaceC1128400fMR
    public final <T extends IGoldPendantAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.f14058m.query(clazz);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLIIL(C1129130fNc info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = info;
        InterfaceC1128680fMt interfaceC1128680fMt = (InterfaceC1128680fMt) C1128380fMP.LIZ(InterfaceC1128680fMt.class);
        if (interfaceC1128680fMt != null) {
            interfaceC1128680fMt.LLZIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllowancePendantPresenter(C1128420fMT pipelineConfig) {
        super(pipelineConfig);
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.k = "shopping_allowance";
        this.l = pipelineConfig;
        final C1126380fJB c1126380fJB = new C1126380fJB();
        this.f14058m = c1126380fJB;
        this.n = "ShoppingAllowancePendantPresenter";
        c1126380fJB.LJJIJL(InterfaceC1126760fJn.class, this);
        c1126380fJB.LJJIJL(InterfaceC1126360fJ9.class, this);
        c1126380fJB.LJJIJL(InterfaceC1126420fJF.class, this);
        c1126380fJB.LJJIJL(InterfaceC1128600fMl.class, new C1133620fUr(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceC1128640fMp.class, new C1128690fMu(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceC1128410fMS.class, new SwitchComponent(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceViewOnClickListenerC1126320fJ5.class, new InterfaceViewOnClickListenerC1126320fJ5(c1126380fJB) { // from class: X.0fJ4
            public final InterfaceC1126290fJ2 a;

            @Override // X.InterfaceC1126330fJ6
            public final void activate() {
                List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1126340fJ7.class);
                if (listLLJZIJLIL != null) {
                    Iterator it = listLLJZIJLIL.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1126330fJ6) it.next()).activate();
                    }
                }
            }

            @Override // X.InterfaceC1126330fJ6
            public final void deactivate() {
                List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1126340fJ7.class);
                if (listLLJZIJLIL != null) {
                    Iterator it = listLLJZIJLIL.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1126330fJ6) it.next()).deactivate();
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1126380fJB, "pContext");
                this.a = c1126380fJB;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZLLL(this, view);
                } else {
                    OperateMonitor.onClick(view, C1126310fJ4.class.getName());
                    LIZLLL(this, view);
                }
            }

            @Override // X.InterfaceViewOnClickListenerC1126320fJ5
            public final void Le(boolean z) {
                if (AccountProxyService.userService().isLogin()) {
                    if (z) {
                        C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
                        if (c1128360fMNLIZ != null) {
                            c1128360fMNLIZ.LIZIZ = true;
                        }
                        activate();
                        return;
                    }
                    InterfaceC1126330fJ6 interfaceC1126330fJ6 = (InterfaceC1126330fJ6) this.a.LJJ(InterfaceC1126340fJ7.class);
                    if (interfaceC1126330fJ6 == null) {
                        return;
                    }
                    interfaceC1126330fJ6.activate();
                    return;
                }
                if (z) {
                    C1128360fMN c1128360fMNLIZ2 = C1128350fMM.LIZ.LIZ();
                    if (c1128360fMNLIZ2 != null) {
                        c1128360fMNLIZ2.LIZIZ = true;
                    }
                    deactivate();
                    return;
                }
                InterfaceC1126330fJ6 interfaceC1126330fJ62 = (InterfaceC1126330fJ6) this.a.LJJ(InterfaceC1126340fJ7.class);
                if (interfaceC1126330fJ62 == null) {
                    return;
                }
                interfaceC1126330fJ62.deactivate();
            }

            public static void LIZLLL(C1126310fJ4 c1126310fJ4, View view) {
                String simpleName;
                C08RV c08rv = (C08RV) c1126310fJ4.a.query(C08RV.class);
                if (c08rv != null) {
                    c08rv.LJJLIIIJLLLLLLLZ();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1126310fJ4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.com3.ActivateComponent", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_component_ActivateComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        c1126380fJB.LJJIJL(C08RV.class, new C08RV(c1126380fJB) { // from class: X.0fN8
            public final InterfaceC1126290fJ2 a;

            @Override // X.C08RV
            public final void LJIILL() {
                String enterFrom;
                C1132990fTq c1132990fTq;
                C1133060fTx c1133060fTxLJI;
                C1132960fTn c1132960fTnLIZ;
                C1132930fTk c1132930fTkLJIIJJI;
                String strLJII;
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                String str = "";
                if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
                if (c1128360fMNLIZ != null && (c1132990fTq = c1128360fMNLIZ.LIZ) != null && (c1133060fTxLJI = c1132990fTq.LJI()) != null && (c1132960fTnLIZ = c1133060fTxLJI.LIZ()) != null && (c1132930fTkLJIIJJI = c1132960fTnLIZ.LJIIJJI()) != null && (strLJII = c1132930fTkLJIIJJI.LJII()) != null) {
                    str = strLJII;
                }
                C1128870fNC.LIZJ(enterFrom, str, "enter_task_page");
                LIZLLL("icon_guide_bubble");
            }

            @Override // X.C08RV
            public final void LJJLIIIJLLLLLLLZ() {
                String enterFrom;
                String enterFrom2;
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                if (interfaceC1126420fJF != null) {
                    enterFrom = interfaceC1126420fJF.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                ALog.i("Allowance_Click", enterFrom);
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                InterfaceC1126420fJF interfaceC1126420fJF2 = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                if (interfaceC1126420fJF2 == null || (enterFrom2 = interfaceC1126420fJF2.getEnterFrom()) == null) {
                    enterFrom2 = "";
                }
                C1128870fNC.LIZIZ(0, 0, 0, enterFrom2, null, null);
                if (currentActivity != null) {
                    AccountProxyService.showLogin(currentActivity, "allowance", "allowance", null);
                }
            }

            @Override // X.C08RV
            public final void LLLZLZ() {
                String enterFrom;
                String enterFrom2;
                C1132990fTq c1132990fTq;
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                String strLIZ = null;
                if (interfaceC1126420fJF != null) {
                    enterFrom = interfaceC1126420fJF.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                ALog.i("Allowance_Click", enterFrom);
                InterfaceC1126420fJF interfaceC1126420fJF2 = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                if (interfaceC1126420fJF2 == null || (enterFrom2 = interfaceC1126420fJF2.getEnterFrom()) == null) {
                    enterFrom2 = "";
                }
                C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
                if (c1128360fMNLIZ != null && (c1132990fTq = c1128360fMNLIZ.LIZ) != null) {
                    strLIZ = c1132990fTq.LIZ();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_name", enterFrom2);
                eventMapBuilderNewBuilder.appendParam(C1128870fNC.LIZ(strLIZ));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_reshow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobAllowancePendantReShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.a.query(InterfaceC1128640fMp.class);
                if (interfaceC1128640fMp != null) {
                    interfaceC1128640fMp.LLJJJJJIL(false, true, true, true, true, true, null);
                }
            }

            @Override // X.C08RV
            public final void LJJJJJ() {
                String enterFrom;
                String strLJII;
                C1132930fTk c1132930fTkLJII;
                int i;
                C1132990fTq c1132990fTq;
                C1133060fTx c1133060fTxLJI;
                C1132960fTn c1132960fTnLIZ;
                C1132990fTq c1132990fTq2;
                C1132990fTq c1132990fTq3;
                C1132970fTo c1132970fToLJFF;
                C1133010fTs c1133010fTsLJI;
                C1132990fTq c1132990fTq4;
                C1132970fTo c1132970fToLJFF2;
                C1133010fTs c1133010fTsLJI2;
                C1132930fTk c1132930fTkLJII2;
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126760fJn.class);
                if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                C1128350fMM c1128350fMM = C1128350fMM.LIZ;
                C1128360fMN c1128360fMNLIZ = c1128350fMM.LIZ();
                String strLIZ = null;
                if (c1128360fMNLIZ != null && (c1132990fTq4 = c1128360fMNLIZ.LIZ) != null && (c1132970fToLJFF2 = c1132990fTq4.LJFF()) != null && (c1133010fTsLJI2 = c1132970fToLJFF2.LJI()) != null && (c1132930fTkLJII2 = c1133010fTsLJI2.LJII()) != null) {
                    strLJII = c1132930fTkLJII2.LJII();
                } else {
                    strLJII = null;
                }
                C1128360fMN c1128360fMNLIZ2 = c1128350fMM.LIZ();
                if (c1128360fMNLIZ2 != null && (c1132990fTq3 = c1128360fMNLIZ2.LIZ) != null && (c1132970fToLJFF = c1132990fTq3.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null) {
                    c1132930fTkLJII = c1133010fTsLJI.LJII();
                } else {
                    c1132930fTkLJII = null;
                }
                int i2 = 1;
                if (c1132930fTkLJII != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                boolean zIsLogin = AccountProxyService.userService().isLogin();
                C1128360fMN c1128360fMNLIZ3 = c1128350fMM.LIZ();
                if (c1128360fMNLIZ3 != null && (c1132990fTq2 = c1128360fMNLIZ3.LIZ) != null) {
                    strLIZ = c1132990fTq2.LIZ();
                }
                C1128360fMN c1128360fMNLIZ4 = c1128350fMM.LIZ();
                if (c1128360fMNLIZ4 == null || (c1132990fTq = c1128360fMNLIZ4.LIZ) == null || (c1133060fTxLJI = c1132990fTq.LJI()) == null || (c1132960fTnLIZ = c1133060fTxLJI.LIZ()) == null || c1132960fTnLIZ.LJIIJJI() == null) {
                    i2 = 0;
                }
                C1128870fNC.LIZIZ(i, zIsLogin ? 1 : 0, i2, enterFrom, strLJII, strLIZ);
                if (AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity) {
                    LIZLLL("main_float_pendant");
                } else {
                    LIZLLL("detail_float_pendant");
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1126380fJB, "pContext");
                this.a = c1126380fJB;
            }

            public static void LIZLLL(String str) {
                C1138780fdB.LIZ("lucky_allowance_progress");
                GoldBoosterDowngradeImpl.LIZ().jumpToTaskPage(str, null, null);
            }
        });
        c1126380fJB.LJJIJL(InterfaceC1128680fMt.class, new C1126350fJ8(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceC1106560enD.class, new VideoTimeLimitComponent(c1126380fJB));
    }

    @Override // X.InterfaceC1126360fJ9
    public final void LLIILZL(boolean z) {
        boolean z2;
        int i;
        if (C1131490fRQ.LIZ == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantDragConfig canDrag:");
        sb.append(z);
        sb.append("  isFold:");
        sb.append(z2);
        ALog.i(str, StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            C1130450fPk c1130450fPk = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -1);
            c1130450fPk.LJJIII = z;
            c1130450fPk.LJJIIJZLJL = z2;
            C1127600fL9.LIZLLL.getClass();
            C1130450fPk c1130450fPk2 = C1127600fL9.LJFF;
            c1130450fPk.LJIIJ = c1130450fPk2.LJIIJ;
            c1130450fPk.LJIIJJI = c1130450fPk2.LJIIJJI;
            if (z2) {
                i = 0;
            } else {
                i = c1130450fPk2.LJJIIZ;
            }
            c1130450fPk.LJJIIZ = i;
            c1130450fPk.LJJ = c1130450fPk2.LJJ;
            c1130450fPk.LJIIIIZZ = c1130450fPk2.LJIIIIZZ;
            c1130450fPk.LJIIIZ = c1130450fPk2.LJIIIZ;
            c1129130fNc.LJ.setValue(c1129130fNc, C1129130fNc.LJI[0], c1130450fPk);
        }
    }

    @Override // X.InterfaceC1126360fJ9
    public final void LLJJL(Map<String, ? extends Object> params) {
        Object objFromJson;
        Object objCreateFailure;
        C1128360fMN c1128360fMNLIZ;
        C1132990fTq c1132990fTq;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            objFromJson = GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(params), (Class<Object>) C1132970fTo.class);
        } catch (Throwable th) {
            th = th;
            objFromJson = null;
        }
        try {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.new15.all7.all11", "spenext3are", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1872isFailureimpl(objCreateFailure);
            if (objFromJson == null) {
                return;
            } else {
                return;
            }
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (objFromJson == null && (c1128360fMNLIZ = C1128350fMM.LIZ.LIZ()) != null && (c1132990fTq = c1128360fMNLIZ.LIZ) != null) {
            C1132970fTo c1132970fTo = (C1132970fTo) objFromJson;
            c1132990fTq.LJIIL(c1132970fTo);
            c1132990fTq.LJIIJ(c1132970fTo.LIZJ());
            c1132990fTq.LJIILIIL(Boolean.TRUE);
            InterfaceC1126360fJ9 interfaceC1126360fJ9 = (InterfaceC1126360fJ9) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
            if (interfaceC1126360fJ9 != null) {
                interfaceC1126360fJ9.LLLFZ(c1132990fTq);
            }
        }
    }

    @Override // X.InterfaceC1126360fJ9
    public final void LLLFZ(C1132990fTq c1132990fTq) {
        C1133060fTx c1133060fTxLJI;
        C1132960fTn c1132960fTnLIZ;
        InterfaceC1128600fMl interfaceC1128600fMl;
        String str = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uiTemplateConfig:");
        sb.append(c1132990fTq);
        ALog.i(str, StringBuilderCache.release(sb));
        C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
        if (c1128360fMNLIZ != null && !c1128360fMNLIZ.LJ && c1132990fTq != null && (c1133060fTxLJI = c1132990fTq.LJI()) != null && (c1132960fTnLIZ = c1133060fTxLJI.LIZ()) != null && (interfaceC1128600fMl = (InterfaceC1128600fMl) C1128380fMP.LIZ(InterfaceC1128600fMl.class)) != null) {
            interfaceC1128600fMl.LJJJJLL(c1132960fTnLIZ, 48, new InterfaceC1134090fVc() { // from class: X.0fMk
                @Override // X.InterfaceC1134090fVc
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1134090fVc
                public final void LJIILL() {
                    C08RV c08rv = (C08RV) C1128380fMP.LIZ(C08RV.class);
                    if (c08rv != null) {
                        c08rv.LJIILL();
                    }
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZIZ() {
                    C1132990fTq c1132990fTq2;
                    C1133060fTx c1133060fTxLJI2;
                    C1128360fMN c1128360fMNLIZ2 = C1128350fMM.LIZ.LIZ();
                    if (c1128360fMNLIZ2 != null && (c1132990fTq2 = c1128360fMNLIZ2.LIZ) != null && (c1133060fTxLJI2 = c1132990fTq2.LJI()) != null) {
                        c1133060fTxLJI2.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZ() {
                    String enterFrom;
                    C1132990fTq c1132990fTq2;
                    C1133060fTx c1133060fTxLJI2;
                    C1132960fTn c1132960fTnLIZ2;
                    C1132930fTk c1132930fTkLJIIJJI;
                    String strLJII;
                    InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.LIZ.f14058m.query(InterfaceC1126760fJn.class);
                    String str2 = "";
                    if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    C1128360fMN c1128360fMNLIZ2 = C1128350fMM.LIZ.LIZ();
                    if (c1128360fMNLIZ2 != null && (c1132990fTq2 = c1128360fMNLIZ2.LIZ) != null && (c1133060fTxLJI2 = c1132990fTq2.LJI()) != null && (c1132960fTnLIZ2 = c1133060fTxLJI2.LIZ()) != null && (c1132930fTkLJIIJJI = c1132960fTnLIZ2.LJIIJJI()) != null && (strLJII = c1132930fTkLJIIJJI.LJII()) != null) {
                        str2 = strLJII;
                    }
                    C1128870fNC.LIZLLL(enterFrom, str2, "enter_task_page");
                }
            });
        }
    }

    @Override // X.C1128560fMh, X.InterfaceC1129150fNe
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        Object obj;
        int i;
        String str;
        String str2;
        String str3;
        String string;
        String type;
        IGrowthShoppingService iGrowthShoppingServiceLJIL;
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        String str4 = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchRules :");
        C1127740fLN c1127740fLNLIZ = layerContext.LIZ();
        String str5 = null;
        if (c1127740fLNLIZ != null && (map = c1127740fLNLIZ.LIZIZ) != null) {
            obj = map.get("VideoInfoEvent");
        } else {
            obj = null;
        }
        sb.append(obj);
        ALog.i(str4, StringBuilderCache.release(sb));
        Activity activity = layerContext.getActivity().get();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Aweme awemeAl1 = C2002107m4.al1((FragmentActivity) activity);
        C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
        if (c1128360fMNLIZ != null) {
            i = c1128360fMNLIZ.LJFF;
        } else {
            i = 0;
        }
        if (i > 0) {
            ALog.i(this.n, "isGoldPendantShow");
            if (PendantTypeService.LJIIJ().LIZJ()) {
                return false;
            }
        }
        C1127460fKv c1127460fKvLIZJ = layerContext.LIZJ();
        if (c1127460fKvLIZJ != null) {
            str = c1127460fKvLIZJ.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "luckyBag") && (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) != null) {
            iGrowthShoppingServiceLJIL.LJIJI();
        }
        if (awemeAl1 == null) {
            ALog.i(this.n, "aweme is null");
        } else {
            if (CommonAdDataBaseUtils.LJIILLIIL(awemeAl1) != null) {
                String str6 = this.n;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not match ad type:");
                sb2.append(awemeAl1.getAid());
                ALog.i(str6, StringBuilderCache.release(sb2));
                return false;
            }
            if (RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdRewardPendant(awemeAl1)) {
                String str7 = this.n;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not match RewardedAd:");
                sb3.append(awemeAl1.getAid());
                ALog.i(str7, StringBuilderCache.release(sb3));
                return false;
            }
            if (awemeAl1.isAd()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeAl1);
                if (awemeRawAdLIZIZ != null) {
                    type = awemeRawAdLIZIZ.getType();
                } else {
                    type = null;
                }
                if (TextUtils.equals(type, "app")) {
                    String str8 = this.n;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("not match download ad type:");
                    sb4.append(awemeAl1.getAid());
                    ALog.i(str8, StringBuilderCache.release(sb4));
                    return false;
                }
            }
            if (C1677560teB.LIZ(awemeAl1)) {
                String str9 = this.n;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("not match antiAddiction type:");
                sb5.append(awemeAl1.getAid());
                ALog.i(str9, StringBuilderCache.release(sb5));
                return false;
            }
            FeedEventCardInfo feedEventCardInfo = awemeAl1.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str2 = feedEventCardInfo.feData;
            } else {
                str2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                try {
                    FeedEventCardInfo feedEventCardInfo2 = awemeAl1.feedEventCardInfo;
                    if (feedEventCardInfo2 != null) {
                        str3 = feedEventCardInfo2.feData;
                    } else {
                        str3 = null;
                    }
                    string = JSONObjectProtectorUtils.getString(new JSONObject(str3), "card_key");
                    Intrinsics.checkNotNull(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol10.fee276.fee277", "gcarkffed", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("FeedCardKey", "fe_data parse failed " + awemeAl1.feedEventCardInfo + "?.feData, exception:" + e.getMessage());
                }
                if (Intrinsics.areEqual("homepage_allowance_task_card", string) && !Intrinsics.areEqual("homepage_allowance_product_card", string)) {
                    C1127460fKv c1127460fKvLIZIZ = layerContext.LIZIZ();
                    if (c1127460fKvLIZIZ != null) {
                        str5 = c1127460fKvLIZIZ.LIZ;
                    }
                    if (Intrinsics.areEqual(str5, "detail") && awemeAl1.isLive()) {
                        ALog.i(this.n, "detail activity not show when is live");
                        return false;
                    }
                } else {
                    String str10 = this.n;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("not match feed card:");
                    sb6.append(string);
                    ALog.i(str10, StringBuilderCache.release(sb6));
                    return false;
                }
            } else {
                string = "";
                if (Intrinsics.areEqual("homepage_allowance_task_card", string)) {
                }
                String str102 = this.n;
                StringBuilder sb62 = StringBuilderCache.get();
                sb62.append("not match feed card:");
                sb62.append(string);
                ALog.i(str102, StringBuilderCache.release(sb62));
                return false;
            }
        }
        return true;
    }

    @Override // X.C1128560fMh, X.InterfaceC1126760fJn
    public final void LJJLIIIJ(float f, float f2) {
        super.LJJLIIIJ(0.0f, f2);
        VideoPendantPosition.LIZIZ = f2;
    }

    @Override // X.C1128560fMh, X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJLIIJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String str = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated, ");
        sb.append(this.f14058m.LJJ(InterfaceC1126340fJ7.class));
        ALog.i(str, StringBuilderCache.release(sb));
        InterfaceViewOnClickListenerC1126320fJ5 interfaceViewOnClickListenerC1126320fJ5 = (InterfaceViewOnClickListenerC1126320fJ5) this.f14058m.query(InterfaceViewOnClickListenerC1126320fJ5.class);
        if (interfaceViewOnClickListenerC1126320fJ5 != null) {
            interfaceViewOnClickListenerC1126320fJ5.Le(false);
        }
        float progress = this.l.LIZJ.getProgress();
        InterfaceC1126390fJC topView = getTopView();
        if (topView != null) {
            ((InterfaceC1128660fMr) topView).updateProgress(progress);
        }
        InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.f14058m.query(InterfaceC1128640fMp.class);
        if (interfaceC1128640fMp != null) {
            interfaceC1128640fMp.LLJJJJJIL(interfaceC1128640fMp.isPendantFold(), true, true, false, false, false, null);
        }
    }

    @Override // X.C1128560fMh, X.AbstractC1128570fMi
    public final boolean LLLLLLIL(C1128120fLz viewHolder, boolean z) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String str = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdsorption ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (z) {
            InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.f14058m.query(InterfaceC1128640fMp.class);
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.f14058m.query(InterfaceC1126760fJn.class);
            if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                enterFrom = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page_name", enterFrom);
            eventMapBuilderNewBuilder.appendParam(C1128870fNC.LIZ(null));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_hide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobAllowancePendantFold", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (interfaceC1128640fMp != null) {
                interfaceC1128640fMp.LIZLLL(new C1128110fLy(viewHolder, interfaceC1128640fMp));
                return true;
            }
            return true;
        }
        super.LLLLLLIL(viewHolder, z);
        return false;
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        ALog.i(this.n, "onReShow");
        startPendantCount();
        C1128350fMM.LIZ.LIZIZ(AFLambdaS383S0000000_25.get$arr$(633));
        super.LJJLJ(layerContext, viewHolder, showCallback);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        ALog.i(this.n, "onHide");
        stopPendantCount();
        C1128350fMM.LIZ.LIZIZ(AFLambdaS383S0000000_25.get$arr$(632));
        super.LLLLJ(layerContext, viewHolder, hideCallback);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Boolean boolValueOf;
        C1132990fTq c1132990fTq;
        C1128360fMN c1128360fMNLIZ;
        String enterFrom;
        String str;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        super.LLLLLIL(layerContext, viewHolder, showCallback);
        String str2 = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow isPreLoadView ");
        C1128350fMM c1128350fMM = C1128350fMM.LIZ;
        C1128360fMN c1128360fMNLIZ2 = c1128350fMM.LIZ();
        if (c1128360fMNLIZ2 != null) {
            boolValueOf = Boolean.valueOf(c1128360fMNLIZ2.LJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i(str2, StringBuilderCache.release(sb));
        c1128350fMM.LIZIZ(AFLambdaS383S0000000_25.get$arr$(634));
        EventBusWrapper.post(new Object() { // from class: X.0fMd
        });
        C1128360fMN c1128360fMNLIZ3 = c1128350fMM.LIZ();
        if (c1128360fMNLIZ3 != null && c1128360fMNLIZ3.LJ) {
            stopPendantCount();
        } else {
            startPendantCount();
            C1128360fMN c1128360fMNLIZ4 = c1128350fMM.LIZ();
            if (c1128360fMNLIZ4 != null) {
                c1132990fTq = c1128360fMNLIZ4.LIZ;
            } else {
                c1132990fTq = null;
            }
            LLLFZ(c1132990fTq);
        }
        InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.f14058m.query(InterfaceC1128640fMp.class);
        if ((interfaceC1128640fMp == null || !interfaceC1128640fMp.isPendantFold()) && (c1128360fMNLIZ = c1128350fMM.LIZ()) != null && c1128360fMNLIZ.LIZIZ) {
            C1128360fMN c1128360fMNLIZ5 = c1128350fMM.LIZ();
            if (c1128360fMNLIZ5 != null) {
                c1128360fMNLIZ5.LIZIZ = false;
            }
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.f14058m.query(InterfaceC1126760fJn.class);
            if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                enterFrom = "";
            }
            boolean zIsLogin = AccountProxyService.userService().isLogin();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page_name", enterFrom);
            if (zIsLogin) {
                str = "LI";
            } else {
                str = "NLI";
            }
            eventMapBuilderNewBuilder.appendParam("user_type", str);
            eventMapBuilderNewBuilder.appendParam(C1128870fNC.LIZ(null));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_ui_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobAllowancePendantShow", "(Ljava/lang/String;)V", "0");
        }
        String str3 = this.n;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("run: pendant on show ");
        sb2.append(System.currentTimeMillis());
        ALog.i(str3, StringBuilderCache.release(sb2));
    }
}
