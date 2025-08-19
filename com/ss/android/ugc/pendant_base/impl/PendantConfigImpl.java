package com.ss.android.ugc.pendant_base.impl;

import X.C1129430fO6;
import X.C1129720fOZ;
import X.C1130820fQL;
import X.C1130850fQO;
import X.C1130970fQa;
import X.C1131000fQd;
import X.C1131470fRO;
import X.C1131490fRQ;
import X.C1131780fRt;
import X.C1133640fUt;
import X.C1139710feg;
import X.C1147020fqT;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.experiment.IsShowPendantWhenLoginExp;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.pipeline.DefaultAnimationPipeline;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.PendantController;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantConfigImpl implements IPendantConfig {
    public static final PublishSubject<C1139710feg<C1133640fUt>> LIZLLL;
    public static volatile PendantConfigImpl LJ;
    public boolean LIZ = true;
    public Disposable LIZIZ;
    public C1130970fQa LIZJ;

    public static PendantConfigImpl LIZIZ() {
        if (LJ == null) {
            synchronized (PendantConfigImpl.class) {
                if (LJ == null) {
                    LJ = new PendantConfigImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final String getVideoCountPendantNitaViewTag() {
        return "dylite_video_count_pendant_nitaview";
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final PublishSubject<C1139710feg<C1133640fUt>> videoTaskDone() {
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final float getCurrentX() {
        Lazy lazy = VideoPendantPosition.LIZ;
        return VideoPendantPosition.LIZJ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final float getCurrentY() {
        Lazy lazy = VideoPendantPosition.LIZ;
        return VideoPendantPosition.LIZIZ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final int getPendantHideStatus() {
        int i = C1131490fRQ.LIZ;
        return C1131490fRQ.LIZ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final AbsGlobalNitaView getVideoCountPendantNitaView() {
        return new C1147020fqT();
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isGiftPendantEnable() {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        return GiftPendantStatusManager.LJFF;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isPendantFold() {
        return C1131490fRQ.LIZIZ();
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isTopViewPendant() {
        int i = C1131490fRQ.LIZ;
        return C1131490fRQ.LJ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isUserActive() {
        int i = C1131490fRQ.LIZ;
        return C1131490fRQ.LIZIZ;
    }

    static {
        PublishSubject<C1139710feg<C1133640fUt>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZLLL = publishSubjectCreate;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isHitAllowancePendant() {
        return PendantTypeService.LJIIJ().LJI();
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final boolean isHitPendantPerformance() {
        return GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp();
    }

    public static IPendantConfig LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantConfig.class, false);
        if (serviceFromMap != null) {
            return (IPendantConfig) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final float getCenterX() {
        Lazy lazy = VideoPendantPosition.LIZ;
        return VideoPendantPosition.LIZJ + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 36.0f);
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final float getCenterY() {
        Lazy lazy = VideoPendantPosition.LIZ;
        return VideoPendantPosition.LIZIZ + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 36.0f);
    }

    public PendantConfigImpl() {
        if (GoldBoosterDowngradeImpl.LIZ().isMatchPendantDelayStrategy()) {
            C1131000fQd.LIZ.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 295), 156));
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final void init() {
        Intrinsics.checkNotNullExpressionValue(GoldBoosterDowngradeImpl.LIZ().processBarResponse().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 293), 156), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 294), 156)), "subscribe(...)");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0fOM
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PendantConfigImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                InterfaceC1128920fNH interfaceC1128920fNH;
                if (AccountProxyService.userService().isLogin()) {
                    FloatViewActiveStatusManager floatViewActiveStatusManager = FloatViewActiveStatusManager.a;
                    if (!Intrinsics.areEqual(FloatViewActiveStatusManager.c, AccountProxyService.userService().getCurUserId())) {
                        FloatViewActiveStatusManager.c = AccountProxyService.userService().getCurUserId();
                        FloatViewActiveStatusManager.b = FloatViewActiveStatusManager.Status.ACTIVATED;
                        if (((Boolean) IsShowPendantWhenLoginExp.LIZ.getValue()).booleanValue() && (interfaceC1128920fNH = (InterfaceC1128920fNH) GoldPendantService.INSTANCE.query(InterfaceC1128920fNH.class)) != null) {
                            interfaceC1128920fNH.tryHideArrowAndShowPendant();
                        }
                        GoldBoosterDowngradeImpl.LIZ().requestProcessBar(true, "login_state_change");
                        InterfaceC1129490fOC interfaceC1129490fOCLJ = PendantFactoryImpl.LJII().LJ();
                        if (interfaceC1129490fOCLJ != null) {
                            interfaceC1129490fOCLJ.LJJIJL(true);
                        }
                    }
                } else {
                    FloatViewActiveStatusManager floatViewActiveStatusManager2 = FloatViewActiveStatusManager.a;
                    FloatViewActiveStatusManager.c = "";
                    FloatViewActiveStatusManager.b = FloatViewActiveStatusManager.Status.UNKNOWN;
                    GoldBoosterDowngradeImpl.LIZ().requestProcessBar(true, "login_state_change");
                    InterfaceC1129490fOC interfaceC1129490fOCLJ2 = PendantFactoryImpl.LJII().LJ();
                    if (interfaceC1129490fOCLJ2 != null) {
                        interfaceC1129490fOCLJ2.LJJIJL(false);
                    }
                }
                InterfaceViewOnClickListenerC1126320fJ5 interfaceViewOnClickListenerC1126320fJ5 = (InterfaceViewOnClickListenerC1126320fJ5) C1128380fMP.LIZ(InterfaceViewOnClickListenerC1126320fJ5.class);
                if (interfaceViewOnClickListenerC1126320fJ5 != null) {
                    interfaceViewOnClickListenerC1126320fJ5.Le(true);
                }
            }
        });
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            ALog.i("PendantConfigImpl", "isUserAgreePrivacyPolicy true");
            C1131490fRQ.LIZLLL = true;
        } else {
            ALog.i("PendantConfigImpl", "isUserAgreePrivacyPolicy false");
            C1131490fRQ.LIZLLL = false;
            this.LIZIZ = DowngradeTriggerServiceImpl.LJI().LJ().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 292), 156));
        }
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final void setPendantHideStatus(boolean z) {
        C1131490fRQ.LIZLLL(z);
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final void setUserActive(boolean z) {
        C1131490fRQ.LIZIZ = false;
        Keva.getRepo("pendant").storeBoolean("is_user_active", false);
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final IPendant createTopViewPendant(Integer num) {
        ICoinAwardExitService coinAwardExitService;
        Boolean boolValueOf;
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            coinAwardExitService = iGoldBoosterServiceLIZ.getCoinAwardExitService();
        } else {
            coinAwardExitService = null;
        }
        PendantController pendantController = PendantController.a;
        if (pendantController.LIZLLL()) {
            int iIntValue = 0;
            if (coinAwardExitService == null || !coinAwardExitService.LIZJ()) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                PendantType pendantType = PendantType.TOPVIEW;
                float fDip2Px = UIUtils.dip2Px(applicationContext, 3.0f);
                float statusBarHeight = UIUtils.getStatusBarHeight(applicationContext) + UIUtils.dip2Px(applicationContext, 32.0f);
                float fDip2Px2 = UIUtils.dip2Px(applicationContext, 0.0f) + applicationContext.getResources().getDimension(R.dimen.__res_0x7f0708e5);
                float fDip2Px3 = UIUtils.dip2Px(applicationContext, 128.0f);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return new C1129430fO6(new C1130850fQO(pendantType, 0, fDip2Px3, fDip2Px, statusBarHeight, fDip2Px2, iIntValue, 258686), new C1130820fQL(), new C1131780fRt() { // from class: X.0fQb
                    public String c = "";
                    public boolean d;

                    @Override // X.C1131780fRt, X.InterfaceC1129440fO7
                    public final void LJIILLIIL(long j) {
                        if (this.d) {
                            return;
                        }
                        super.LJIILLIIL(j);
                    }

                    @Override // X.C1131780fRt, X.InterfaceC1102320egN
                    public final void onProgressUpdate(float f) {
                        super.onProgressUpdate(f);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((int) Math.ceil(((1 - f) * this.b.LJ) / 1000));
                        sb.append((char) 31186);
                        this.c = StringBuilderCache.release(sb);
                        BasePendantPresenter basePendantPresenterLJJI = LJJI();
                        if (basePendantPresenterLJJI != null) {
                            basePendantPresenterLJJI.updateText(this.c);
                        }
                        if (f >= 1.0f) {
                            this.d = true;
                        }
                    }
                }, new C1129720fOZ(), new DefaultAnimationPipeline()).LIZ("watchTopView");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topview pendant disable, enable=");
        sb.append(pendantController.LIZLLL());
        sb.append(", exit=");
        if (coinAwardExitService != null) {
            boolValueOf = Boolean.valueOf(coinAwardExitService.LIZJ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.w("PendantConfigImpl", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final void showVideoPendantWithDefaultConfig(ViewGroup rootView, String enterFrom) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        showVideoPendantWithDefaultConfig(rootView, new ALambdaS120S1000000_25(enterFrom, 8), null);
    }

    @Override // com.ss.android.ugc.pendant.IPendantConfig
    public final C1129430fO6 getWatchVideoDefaultConfig(Function0<String> eventPageProvider, PendantType pendantType) {
        PendantType pendantType2 = pendantType;
        Intrinsics.checkNotNullParameter(eventPageProvider, "eventPageProvider");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (pendantType2 == null) {
            pendantType2 = PendantType.VIDEO;
        }
        C1130850fQO c1130850fQO = new C1130850fQO(pendantType2, 20, UIUtils.dip2Px(applicationContext, 128.0f), UIUtils.dip2Px(applicationContext, 3.0f), UIUtils.getStatusBarHeight(applicationContext) + UIUtils.dip2Px(applicationContext, 32.0f), UIUtils.dip2Px(applicationContext, 0.0f) + applicationContext.getResources().getDimension(R.dimen.__res_0x7f0708e5), 0, 520822);
        C1130820fQL c1130820fQL = new C1130820fQL();
        c1130820fQL.LIZ = new WeakReference<>(eventPageProvider);
        return new C1129430fO6(c1130850fQO, c1130820fQL, new C1131780fRt(), new VideoAwardPipeline(), new DefaultAnimationPipeline() { // from class: X.0fOf
            public DelegateAnimatorListener _d_p;

            @Override // com.ss.android.ugc.pendant_base.pipeline.DefaultAnimationPipeline
            public final boolean LJJIFFI() {
                int i = C1131490fRQ.LIZ;
                if (C1131490fRQ.LIZ != 2) {
                    return true;
                }
                return false;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    @Override // com.ss.android.ugc.pendant.IPendantConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showVideoPendantWithDefaultConfig(android.view.ViewGroup r6, kotlin.jvm.functions.Function0<java.lang.String> r7, kotlin.jvm.functions.Function2<? super android.view.ViewGroup, ? super android.view.View, kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.impl.PendantConfigImpl.showVideoPendantWithDefaultConfig(android.view.ViewGroup, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):void");
    }
}
