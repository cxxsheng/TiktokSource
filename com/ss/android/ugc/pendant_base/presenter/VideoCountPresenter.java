package com.ss.android.ugc.pendant_base.presenter;

import X.AbstractC303550BoM;
import X.C0ZM8;
import X.C1106430en0;
import X.C1125990fIY;
import X.C1126400fJD;
import X.C1126430fJG;
import X.C1126450fJI;
import X.C1127330fKi;
import X.C1128330fMK;
import X.C1128530fMe;
import X.C1129430fO6;
import X.C1129640fOR;
import X.C1129660fOT;
import X.C1129840fOl;
import X.C1130750fQE;
import X.C1131490fRQ;
import X.C1131800fRv;
import X.C1131810fRw;
import X.C1131850fS0;
import X.C1132100fSP;
import X.C1132110fSQ;
import X.C1132200fSZ;
import X.C1132240fSd;
import X.C1132250fSe;
import X.C1132310fSk;
import X.C1132350fSo;
import X.C1132410fSu;
import X.C1132440fSx;
import X.C1132470fT0;
import X.C1132520fT5;
import X.C1132640fTH;
import X.C1132650fTI;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133130fU4;
import X.C1133560fUl;
import X.C1133620fUr;
import X.C1133870fVG;
import X.C1134430fWA;
import X.C1134450fWC;
import X.C1134510fWI;
import X.C1135020fX7;
import X.C1135420fXl;
import X.C1138440fcd;
import X.C1138670fd0;
import X.C1143870flO;
import X.C1146580fpl;
import X.C2002107m4;
import X.C2293861Ejl;
import X.C779860Ubl;
import X.C782650UgG;
import X.C943390aY2;
import X.InterfaceC1106330emq;
import X.InterfaceC1120970fAS;
import X.InterfaceC1123930fFE;
import X.InterfaceC1126000fIZ;
import X.InterfaceC1126420fJF;
import X.InterfaceC1128600fMl;
import X.InterfaceC1128920fNH;
import X.InterfaceC1129680fOV;
import X.InterfaceC1129910fOs;
import X.InterfaceC1130040fP5;
import X.InterfaceC1130140fPF;
import X.InterfaceC1130730fQC;
import X.InterfaceC1130900fQT;
import X.InterfaceC1130990fQc;
import X.InterfaceC1131700fRl;
import X.InterfaceC1131710fRm;
import X.InterfaceC1131880fS3;
import X.InterfaceC1131890fS4;
import X.InterfaceC1131910fS6;
import X.InterfaceC1131920fS7;
import X.InterfaceC1131930fS8;
import X.InterfaceC1131940fS9;
import X.InterfaceC1131950fSA;
import X.InterfaceC1131960fSB;
import X.InterfaceC1131980fSD;
import X.InterfaceC1132000fSF;
import X.InterfaceC1132010fSG;
import X.InterfaceC1132030fSI;
import X.InterfaceC1132060fSL;
import X.InterfaceC1132070fSM;
import X.InterfaceC1132130fSS;
import X.InterfaceC1132140fST;
import X.InterfaceC1132150fSU;
import X.InterfaceC1132170fSW;
import X.InterfaceC1132180fSX;
import X.InterfaceC1132210fSa;
import X.InterfaceC1132230fSc;
import X.InterfaceC1132280fSh;
import X.InterfaceC1132430fSw;
import X.InterfaceC1132510fT4;
import X.InterfaceC1133180fU9;
import X.InterfaceC1133280fUJ;
import X.InterfaceC1133300fUL;
import X.InterfaceC1133320fUN;
import X.InterfaceC1134090fVc;
import X.InterfaceC1135330fXc;
import X.InterfaceC1137700fbR;
import X.InterfaceC1141740fhx;
import X.InterfaceC1690730tzQ;
import X.InterfaceC779920Ubr;
import X.InterfaceC971940bI5;
import X.ViewOnClickListenerC1129860fOn;
import X.ViewOnClickListenerC1129930fOu;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.MainPendantStyle;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant_base.ad_coins_task.ad_coins_capsule.AdCoinsCapsuleComponent;
import com.ss.android.ugc.pendant_base.ad_coins_task.icon.AdCoinsIconComponent;
import com.ss.android.ugc.pendant_base.dylite_video_task.DyliteBoxVideoTaskComponent;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceMainSwitch;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhanceVideoData;
import com.ss.android.ugc.pendant_base.experiment.IsShowNotActiveViewWhenUnLoginExp;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.new_user.NewUserPendantComponent;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.android.ugc.pendant_base.presenter.PendantHideComponent;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowTimeLimitComponent;
import com.ss.android.ugc.pendant_base.red_packet.RedPacketForLoginComponent;
import com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneComponent;
import com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskComponent;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import com.ss.android.ugc.pendant_base.view.base.ScanLightView;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS19S0120000_25;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class VideoCountPresenter extends BasePendantPresenter implements IVideoPendant, InterfaceC1131710fRm, InterfaceC779920Ubr, InterfaceC1131700fRl, InterfaceC1128920fNH {
    public final C1126400fJD A;
    public float B;
    public float C;
    public Disposable D;
    public boolean E;
    public Function0<Boolean> F;
    public final String o;
    public final C1129430fO6 p;
    public final C1131800fRv q;
    public final PendantHideComponent r;
    public final IPendantConfig s;

    /* renamed from: t, reason: collision with root package name */
    public int f14068t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final CopyOnWriteArrayList<String> z;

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

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final C1129430fO6 getPendantPipelineConfig() {
        return this.p;
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onShowEcomPendantOrTopViewPendant() {
        int i = C1131490fRQ.LIZ;
    }

    @Override // X.InterfaceC1126420fJF
    /* renamed from: g, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ViewOnClickListenerC1129930fOu getTopView() {
        InterfaceC1130900fQT topView = super.getTopView();
        if (topView instanceof ViewOnClickListenerC1129930fOu) {
            return (ViewOnClickListenerC1129930fOu) topView;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void triggerVideoPendantShow() {
        InterfaceC1132030fSI interfaceC1132030fSI = (InterfaceC1132030fSI) this.A.query(InterfaceC1132030fSI.class);
        if (interfaceC1132030fSI != null) {
            interfaceC1132030fSI.LJJJJIZL();
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void tryStartPendantCount() {
        if (this.q.c) {
            startPendantCount();
        }
    }

    public static boolean j() {
        IPendantTypeService iPendantTypeServiceLJIIJ;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || !PendantController.a.LIZLLL() || (iPendantTypeServiceLJIIJ = PendantTypeService.LJIIJ()) == null || !iPendantTypeServiceLJIIJ.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1131700fRl
    public final void LJJJZ() {
        if (C1131490fRQ.LIZ() > 0) {
            C782650UgG.LIZ.LIZ(this);
        } else {
            C782650UgG.LIZ.LIZIZ(this);
        }
    }

    @Override // X.AbstractC1130810fQK
    public final void LLZZJLIL() {
        super.LLZZJLIL();
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            this.r.getClass();
            ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
            if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, false, null, 0.0f);
            }
        }
    }

    @Override // X.InterfaceC1126420fJF
    public final String getEnterFrom() {
        Function0<String> eventPageProvider;
        String strInvoke;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ == null || (eventPageProvider = viewOnClickListenerC1129930fOuLLZZ.getEventPageProvider()) == null || (strInvoke = eventPageProvider.invoke()) == null) {
            return "";
        }
        return strInvoke;
    }

    public static boolean f() {
        boolean z;
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ.isUnLoginActive() && !iGoldBoosterServiceLIZ.isCoinTipsShowing()) {
            z = true;
        } else {
            z = false;
        }
        if ((!AccountProxyService.userService().isLogin() && !z) || !FloatViewActiveStatusManager.a.LJJIJL() || C1131490fRQ.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final Activity h() {
        Context context;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            context = viewOnClickListenerC1129930fOuLLZZ.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (!(baseContext instanceof Activity)) {
            return null;
        }
        return (Activity) baseContext;
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onFollowFeedWindowShow() {
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            float y = viewOnClickListenerC1129930fOuLLZZ.getY();
            float f = this.u;
            if (y > f && f > 0.0f) {
                return;
            }
            float f2 = VideoPendantPosition.LIZJ;
            Iterator<InterfaceC1130900fQT> it = this.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LJJJZ(f2, f);
            }
            VideoPendantPosition.LIZIZ = this.u;
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void checkPendantState() {
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ == null) {
            return;
        }
        if (Intrinsics.areEqual(((LinkedHashMap) this.c).get(viewOnClickListenerC1129930fOuLLZZ), Boolean.FALSE)) {
            i();
            this.r.getClass();
            ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
            if (viewOnClickListenerC1129860fOnLLLIIL == null) {
                return;
            }
            viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, false, null, 0.0f);
            return;
        }
        if (C1131490fRQ.LIZIZ()) {
            i();
            PendantHideComponent pendantHideComponent = this.r;
            pendantHideComponent.getClass();
            pendantHideComponent.LLLFF(viewOnClickListenerC1129930fOuLLZZ).LJJIJL(false, false, null, 0.0f);
            return;
        }
        showPendant(false, false);
        this.r.getClass();
        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL2 = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
        if (viewOnClickListenerC1129860fOnLLLIIL2 == null) {
            return;
        }
        viewOnClickListenerC1129860fOnLLLIIL2.LJJIJL(true, false, null, 0.0f);
    }

    public final void i() {
        InterfaceC1130730fQC interfaceC1130730fQC;
        try {
            Iterator<InterfaceC1130900fQT> it = this.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC1130900fQT next = it.next();
                if ((next instanceof InterfaceC1130730fQC) && (interfaceC1130730fQC = (InterfaceC1130730fQC) next) != null) {
                    interfaceC1130730fQC.LJJIJL(true, false, null, 0.0f);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pre.vid213", "hinorpen", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideNormalPendant err, t=");
            sb.append(th);
            ALog.e("VideoCountPresenter", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant, X.AnonymousClass1931
    public final void onAdUnSelected() {
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ == null) {
            return;
        }
        if (this.C == VideoPendantPosition.LIZIZ) {
            if (!C1131490fRQ.LIZIZ()) {
                viewOnClickListenerC1129930fOuLLZZ.animate().y(this.B).setDuration(300L).start();
            } else {
                this.r.getClass();
                ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
                if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                    viewOnClickListenerC1129860fOnLLLIIL.animate().y(this.B).setDuration(300L).start();
                }
            }
            VideoPendantPosition.LIZIZ = this.B;
        }
        float statusBarHeight = UIUtils.getStatusBarHeight(r2) + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 32.0f);
        viewOnClickListenerC1129930fOuLLZZ.g = statusBarHeight;
        this.r.getClass();
        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL2 = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
        if (viewOnClickListenerC1129860fOnLLLIIL2 != null) {
            viewOnClickListenerC1129860fOnLLLIIL2.g = statusBarHeight;
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onSkyLightShow() {
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSkyLightShow: ");
            sb.append(this.v);
            sb.append("y ");
            sb.append(viewOnClickListenerC1129930fOuLLZZ.getY());
            ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
            float y = viewOnClickListenerC1129930fOuLLZZ.getY();
            float f = this.v;
            if (y <= f) {
                float f2 = VideoPendantPosition.LIZJ;
                Iterator<InterfaceC1130900fQT> it = this.b.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJJJZ(f2, f);
                }
                VideoPendantPosition.LIZIZ = this.v;
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void showLightAnimation() {
        boolean z;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            Bitmap bitmapLJIIL = C2293861Ejl.LJIIL(viewOnClickListenerC1129930fOuLLZZ.a(R.id.k23));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playLightAnimation bitmap ");
            if (bitmapLJIIL != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALog.i("VideoCountPendant", StringBuilderCache.release(sb));
            if (bitmapLJIIL != null) {
                ((ScanLightView) viewOnClickListenerC1129930fOuLLZZ.a(R.id.wu9)).setSrcBitmap(bitmapLJIIL);
                final ScanLightView scanLightView = (ScanLightView) viewOnClickListenerC1129930fOuLLZZ.a(R.id.wu9);
                if (scanLightView.d != null) {
                    TimonTransmit.android_view_View_post(scanLightView, new Runnable() { // from class: X.0Wmm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ValueAnimator valueAnimator;
                            ValueAnimator valueAnimator2 = scanLightView.e;
                            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = scanLightView.e) != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator valueAnimator3 = scanLightView.e;
                            if (valueAnimator3 != null) {
                                valueAnimator3.start();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void stopPendantCount() {
        if (!j()) {
            LLZZJLIL();
        }
        if (EnhanceMainSwitch.LIZ()) {
            InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
            if (interfaceC1132130fSS != null) {
                interfaceC1132130fSS.LLLLZIL();
            }
            this.p.LIZJ.LIZIZ();
        }
        super.stopPendantCount();
        InterfaceC1135330fXc interfaceC1135330fXc = (InterfaceC1135330fXc) this.A.query(InterfaceC1135330fXc.class);
        if (interfaceC1135330fXc != null) {
            interfaceC1135330fXc.LJJZZIII();
        }
        InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
        if (interfaceC1131880fS3 != null) {
            interfaceC1131880fS3.LJJIJLIJ();
        }
        InterfaceC1131960fSB interfaceC1131960fSB = (InterfaceC1131960fSB) this.A.query(InterfaceC1131960fSB.class);
        if (interfaceC1131960fSB != null) {
            interfaceC1131960fSB.LJJIL();
        }
        if (C1131490fRQ.LIZ() > 0) {
            C782650UgG.LIZ.LIZIZ(this);
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void tryHidePendantAndShowArrow() {
        IPendantConfig iPendantConfig = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
        if (iPendantConfig != null && iPendantConfig.isPendantFold()) {
            return;
        }
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null && Intrinsics.areEqual(((LinkedHashMap) this.c).get(viewOnClickListenerC1129930fOuLLZZ), Boolean.TRUE)) {
            final PendantHideComponent pendantHideComponent = this.r;
            pendantHideComponent.getClass();
            C1128530fMe.LIZ("hidePendantAndShowArrow");
            final ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = pendantHideComponent.a.LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ2 != null) {
                VideoCountPresenter videoCountPresenter = pendantHideComponent.a;
                Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0fQA
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PendantHideComponent pendantHideComponent2 = pendantHideComponent;
                        ViewOnClickListenerC1129930fOu view = viewOnClickListenerC1129930fOuLLZZ2;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.IFloatView");
                        pendantHideComponent2.getClass();
                        Intrinsics.checkNotNullParameter(view, "view");
                        pendantHideComponent2.LLLFF(view).LJJIJL(false, true, new C1130720fQB(), 0.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PendantHideComponent pendantHideComponent2 = pendantHideComponent;
                        ViewOnClickListenerC1129930fOu view = viewOnClickListenerC1129930fOuLLZZ2;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.IFloatView");
                        pendantHideComponent2.getClass();
                        Intrinsics.checkNotNullParameter(view, "view");
                        pendantHideComponent2.LLLFF(view).LJJIJL(false, true, new C1130720fQB(), 0.0f);
                    }
                };
                videoCountPresenter.getClass();
                ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ3 = videoCountPresenter.LLZZ();
                if ((viewOnClickListenerC1129930fOuLLZZ3 instanceof InterfaceC1130730fQC) && viewOnClickListenerC1129930fOuLLZZ3 != null) {
                    viewOnClickListenerC1129930fOuLLZZ3.LJJIJL(true, true, animatorListener, 0.0f);
                }
            }
        }
        IPendantConfig iPendantConfig2 = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
        if (iPendantConfig2 != null) {
            iPendantConfig2.setPendantHideStatus(true);
        }
    }

    @Override // X.InterfaceC1131710fRm
    public final void LLZ() {
        InterfaceC1130040fP5 currentBlock;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu;
        InterfaceC1130040fP5 currentBlock2;
        if (FloatViewActiveStatusManager.a.LJJIJL()) {
            Iterator<InterfaceC1130900fQT> it = this.b.iterator();
            while (it.hasNext()) {
                InterfaceC1130900fQT next = it.next();
                if ((next instanceof ViewOnClickListenerC1129930fOu) && (viewOnClickListenerC1129930fOu = (ViewOnClickListenerC1129930fOu) next) != null && (currentBlock2 = viewOnClickListenerC1129930fOu.getCurrentBlock()) != null) {
                    currentBlock2.LIZLLL(true);
                }
            }
            C1131800fRv c1131800fRv = this.q;
            if (c1131800fRv.c) {
                onStartPlayVideo(c1131800fRv.LIZLLL());
            } else {
                ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
                if (viewOnClickListenerC1129930fOuLLZZ != null) {
                    viewOnClickListenerC1129930fOuLLZZ.updateProgress(0.0f);
                }
            }
            InterfaceC1131930fS8 interfaceC1131930fS8 = (InterfaceC1131930fS8) this.A.query(InterfaceC1131930fS8.class);
            if (interfaceC1131930fS8 != null) {
                interfaceC1131930fS8.LIZJ();
            }
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ2 != null) {
                InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc != null) {
                    interfaceC1132230fSc.LJIJI(C1127330fKi.LJ.LIZIZ);
                }
                UIUtils.setViewVisibility(viewOnClickListenerC1129930fOuLLZZ2.getMNotActivatedView(), 8);
                return;
            }
            return;
        }
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ3 = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ3 != null && (currentBlock = viewOnClickListenerC1129930fOuLLZZ3.getCurrentBlock()) != null) {
            currentBlock.LIZLLL(false);
        }
        o("process_bar");
        stopPendantCount();
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void tryHideArrowAndShowPendant() {
        AbstractC303550BoM abstractC303550BoM;
        IPendantConfig iPendantConfig = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
        if (iPendantConfig != null && iPendantConfig.isPendantFold()) {
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ != null && Intrinsics.areEqual(((LinkedHashMap) this.c).get(viewOnClickListenerC1129930fOuLLZZ), Boolean.TRUE)) {
                final PendantHideComponent pendantHideComponent = this.r;
                VideoCountPresenter videoCountPresenter = pendantHideComponent.a;
                videoCountPresenter.p.LIZJ.LJ(0.0f);
                videoCountPresenter.updateProgress(0.0f);
                final ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = pendantHideComponent.a.LLZZ();
                AbstractC303550BoM abstractC303550BoM2 = new AbstractC303550BoM() { // from class: X.0fQ6
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ Animator.AnimatorListener d = null;

                    @Override // X.AbstractC303550BoM
                    public final void LIZ() {
                        AnimatorListenerAdapter animatorListenerAdapter;
                        pendantHideComponent.a.getClass();
                        if (VideoCountPresenter.j()) {
                            Iterator<InterfaceC1130900fQT> it = pendantHideComponent.a.b.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC1130900fQT next = it.next();
                                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.IAnimationStateView");
                                InterfaceC1130730fQC interfaceC1130730fQC = (InterfaceC1130730fQC) next;
                                if (Intrinsics.areEqual(next, viewOnClickListenerC1129930fOuLLZZ2)) {
                                    final Animator.AnimatorListener animatorListener = this.d;
                                    animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0BJh
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            Animator.AnimatorListener animatorListener2 = animatorListener;
                                            if (animatorListener2 != null) {
                                                animatorListener2.onAnimationEnd(animation);
                                            }
                                        }
                                    };
                                } else {
                                    animatorListenerAdapter = null;
                                }
                                interfaceC1130730fQC.LJJIJL(false, true, animatorListenerAdapter, 0.0f);
                            }
                            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ3 = pendantHideComponent.a.LLZZ();
                            if (viewOnClickListenerC1129930fOuLLZZ3 != null) {
                                pendantHideComponent.a.c.put(viewOnClickListenerC1129930fOuLLZZ3, Boolean.TRUE);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                    }
                };
                Iterator<InterfaceC1130900fQT> it = pendantHideComponent.a.b.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object obj = (InterfaceC1130900fQT) it.next();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                    ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL((View) obj);
                    if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                        if (Intrinsics.areEqual(obj, viewOnClickListenerC1129930fOuLLZZ2)) {
                            abstractC303550BoM = abstractC303550BoM2;
                        } else {
                            abstractC303550BoM = null;
                        }
                        viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, true, abstractC303550BoM, 0.0f);
                    }
                }
            }
            IPendantConfig iPendantConfig2 = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
            if (iPendantConfig2 != null) {
                iPendantConfig2.setPendantHideStatus(false);
            }
        }
    }

    @Override // X.InterfaceC779920Ubr
    public final void LIZLLL() {
        long jLIZJ;
        int i;
        if (!j()) {
            LLZZJLIL();
            return;
        }
        C0ZM8[] c0zm8Arr = C1146580fpl.LIZ;
        C0ZM8 c0zm8LIZ = C1146580fpl.LIZ(getCurShowScene(), getCurFromPage());
        if (c0zm8LIZ != null) {
            jLIZJ = c0zm8LIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        long j = 1000;
        long jLIZ = jLIZJ * j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLongVideoLimitTime, PlayletIncentiveNetHelper.isInPlayletIncentive.get()=");
        C1134430fWA.LIZ.getClass();
        AtomicBoolean atomicBoolean = C1134430fWA.LJIILLIIL;
        sb.append(atomicBoolean.get());
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
        if (atomicBoolean.get()) {
            long j2 = C1134430fWA.LJIIZILJ;
            if (j2 == 0) {
                if (jLIZ <= 0) {
                    jLIZ = C1131490fRQ.LIZ();
                }
            } else {
                jLIZ = j2 * j;
            }
        } else if (jLIZ <= 0) {
            jLIZ = C1131490fRQ.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onProgressUpdate, limitTime=");
        sb2.append(jLIZ);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb2));
        if (jLIZ <= 0) {
            return;
        }
        C1131800fRv c1131800fRv = this.q;
        long j3 = c1131800fRv.f + 1000;
        c1131800fRv.f = j3;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onProgressUpdate, count=");
        sb3.append(j3);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb3));
        if (j3 >= jLIZ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onProgressUpdate, longVideoLimitTime = ");
            sb4.append(C1131490fRQ.LIZ());
            ALog.i("VideoCountPresenter", StringBuilderCache.release(sb4));
            if (f()) {
                if (C1146580fpl.LIZ(getCurShowScene(), getCurFromPage()) != null) {
                    i = 3;
                } else {
                    i = 1;
                }
                C1146580fpl.LIZ(getCurShowScene(), getCurFromPage());
                int iLIZ = PolarisKevaHelper.LIZ("key_show_scene_video_tips_times", 0);
                if (iLIZ < i) {
                    PolarisKevaHelper.LIZJ("key_show_scene_video_tips_times", iLIZ + 1);
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.A.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        interfaceC1132230fSc.LLLLLLLLL("本视频奖励已达上限", null);
                    }
                }
            }
            C1132100fSP.LJ(this.q.d, "limit_reach", getEnterFrom());
            l(this.q.d);
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void startPendantCount() {
        boolean z;
        boolean z2;
        String strLIZJ;
        C1132900fTh c1132900fTh;
        List<C1132940fTl> list;
        C1132940fTl c1132940fTl;
        String strLIZJ2;
        C1132900fTh c1132900fTh2;
        List<C1132940fTl> list2;
        C1132940fTl c1132940fTl2;
        InterfaceC1131890fS4 interfaceC1131890fS4;
        ICoinAwardExitService coinAwardExitService;
        FloatViewActiveStatusManager floatViewActiveStatusManager = FloatViewActiveStatusManager.a;
        if (!floatViewActiveStatusManager.LJJIJL()) {
            ALog.i("VideoCountPresenter", "tryVideoTaskStart not start count for inactive");
        } else if (!j()) {
            LLZZJLIL();
            ALog.i("VideoCountPresenter", "tryVideoTaskStart pendant not enable");
        } else if (!topViewMatch(null)) {
            ALog.i("VideoCountPresenter", "tryVideoTaskStart top view activity not match");
        } else if (!AccountProxyService.userService().isLogin()) {
            ALog.i("VideoCountPresenter", "tryVideoTaskStart not login");
        } else if (this.q.LJJIJL()) {
            ALog.i("VideoCountPresenter", "tryVideoTaskStart not playing again");
        } else {
            ALog.i("VideoCountPresenter", "tryVideoTaskStart start video task count");
            InterfaceC1131960fSB interfaceC1131960fSB = (InterfaceC1131960fSB) this.A.query(InterfaceC1131960fSB.class);
            if (interfaceC1131960fSB != null) {
                interfaceC1131960fSB.LJJJ();
            }
        }
        if (!floatViewActiveStatusManager.LJJIJL()) {
            ALog.i("VideoCountPresenter", "not start count for inactive");
            return;
        }
        if (!j()) {
            LLZZJLIL();
            ALog.i("VideoCountPresenter", "pendant not enable");
            return;
        }
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) goldPendantService.query(InterfaceC1131880fS3.class);
        if (interfaceC1131880fS3 != null && interfaceC1131880fS3.LLL() != null && !this.q.LJJIJL()) {
            C1134430fWA.LIZ.getClass();
            if (C1134430fWA.LJIILLIIL.get() && PlayletIncentiveAb.LIZ()) {
                ALog.i("VideoCountPresenter", "playlet incentive task, dont resume box pendant");
            } else {
                InterfaceC1131880fS3 interfaceC1131880fS32 = (InterfaceC1131880fS3) goldPendantService.query(InterfaceC1131880fS3.class);
                if (interfaceC1131880fS32 != null) {
                    interfaceC1131880fS32.LJJLJLI();
                    return;
                }
                return;
            }
        }
        InterfaceC1131890fS4 interfaceC1131890fS42 = (InterfaceC1131890fS4) this.A.query(InterfaceC1131890fS4.class);
        if (interfaceC1131890fS42 != null && interfaceC1131890fS42.LJJJJZ()) {
            ALog.i("VideoCountPresenter", "unlogin stop loop");
            return;
        }
        InterfaceC1690730tzQ interfaceC1690730tzQ = (InterfaceC1690730tzQ) this.A.query(InterfaceC1690730tzQ.class);
        if (interfaceC1690730tzQ != null && interfaceC1690730tzQ.LLLLLZL()) {
            C1134430fWA.LIZ.getClass();
            if (!C1134430fWA.LJIILLIIL.get()) {
                ALog.i("VideoCountPresenter", "uploadStroke stop loop");
                return;
            }
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (coinAwardExitService = iGoldBoosterServiceLIZ.getCoinAwardExitService()) != null && coinAwardExitService.LJFF()) {
            ALog.i("VideoCountPresenter", "coin award exit");
            return;
        }
        if (!topViewMatch(null)) {
            ALog.i("VideoCountPresenter", "top view activity not match");
            stopPendantCount();
            return;
        }
        InterfaceC1131930fS8 interfaceC1131930fS8 = (InterfaceC1131930fS8) this.A.query(InterfaceC1131930fS8.class);
        if (interfaceC1131930fS8 != null && interfaceC1131930fS8.LLLIIIL()) {
            ALog.i("VideoCountPresenter", "watch video task, needStopPendant");
            stopPendantCount();
            return;
        }
        if (this.q.LJJIJL()) {
            ALog.i("VideoCountPresenter", "playing again");
            return;
        }
        InterfaceC1131930fS8 interfaceC1131930fS82 = (InterfaceC1131930fS8) this.A.query(InterfaceC1131930fS8.class);
        if (interfaceC1131930fS82 != null && interfaceC1131930fS82.LJIJJLI()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (AccountProxyService.userService().isLogin() || GoldBoosterDowngradeImpl.LIZ().isUnLoginActive() || ((interfaceC1131890fS4 = (InterfaceC1131890fS4) this.A.query(InterfaceC1131890fS4.class)) != null && interfaceC1131890fS4.LJLLILLLL())) {
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ != null && Intrinsics.areEqual(((LinkedHashMap) this.c).get(viewOnClickListenerC1129930fOuLLZZ), Boolean.TRUE)) {
                this.x = false;
            }
            int i = C1131490fRQ.LIZ;
            if (C1131490fRQ.LJ || this.x || (viewOnClickListenerC1129930fOuLLZZ != null && Intrinsics.areEqual(((LinkedHashMap) this.c).get(viewOnClickListenerC1129930fOuLLZZ), Boolean.TRUE))) {
                if (!z) {
                    if (EnhanceMainSwitch.LIZ()) {
                        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
                        String videoTag = EnhanceVideoInfoManager.LIZJ;
                        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
                        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                        if (interfaceC1132130fSS != null && interfaceC1132130fSS.LLIIIZ()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("canEnhanceCircle,");
                            sb.append(videoTag);
                            sb.append(" canEnhanceCircle fail, isEnhanceVersion false");
                            C1135420fXl.LIZ(StringBuilderCache.release(sb));
                        } else if (TextUtils.isEmpty(videoTag)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("canEnhanceCircle,");
                            sb2.append(videoTag);
                            sb2.append(" canEnhanceCircle fail, videotag is empty");
                            C1135420fXl.LIZ(StringBuilderCache.release(sb2));
                        } else if (!EnhanceVideoInfoManager.LJ()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("canEnhanceCircle,");
                            sb3.append(videoTag);
                            sb3.append(" canEnhanceCircle fail, EnhanceVideoInfoManager.isHomePageHot: false");
                            C1135420fXl.LIZ(StringBuilderCache.release(sb3));
                        } else if (!EnhanceVideoInfoManager.LIZ.containsKey(videoTag)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("canEnhanceCircle,");
                            sb4.append(videoTag);
                            sb4.append(" canEnhanceCircle fail, isEnhanceVideo=false");
                            C1135420fXl.LIZ(StringBuilderCache.release(sb4));
                        } else if (!EnhanceVideoInfoManager.LIZLLL(videoTag)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("canEnhanceCircle,");
                            sb5.append(videoTag);
                            sb5.append(" canEnhanceCircle fail, isEnhanceVideoTimeLimitReached");
                            C1135420fXl.LIZ(StringBuilderCache.release(sb5));
                        } else {
                            InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) this.A.query(InterfaceC1132130fSS.class);
                            if (interfaceC1132130fSS2 != null && interfaceC1132130fSS2.LLJJI()) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("canEnhanceCircle,");
                                sb6.append(videoTag);
                                sb6.append(" isReachManualMax");
                                C1135420fXl.LIZ(StringBuilderCache.release(sb6));
                            } else if (this.z.contains(EnhanceVideoInfoManager.LIZJ)) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("canEnhanceCircle,");
                                sb7.append(videoTag);
                                sb7.append(" shownNormalVideoPendantList.contains");
                                C1135420fXl.LIZ(StringBuilderCache.release(sb7));
                            } else {
                                InterfaceC1132130fSS interfaceC1132130fSS3 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                                if (interfaceC1132130fSS3 != null) {
                                    interfaceC1132130fSS3.LJJZZI(VideoPendantCircleStyle.ENHANCE);
                                }
                                boolean z3 = C1134510fWI.LIZ;
                                C1134510fWI.LIZ = true;
                                String awemeId = EnhanceVideoInfoManager.LIZJ;
                                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                                EnhanceVideoData enhanceVideoData = EnhanceVideoInfoManager.LIZ.get(awemeId);
                                if (enhanceVideoData != null) {
                                    enhanceVideoData.LJFF = true;
                                }
                                String videoTag2 = EnhanceVideoInfoManager.LIZJ;
                                Intrinsics.checkNotNullParameter(videoTag2, "videoTag");
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("showEnhanceExtend,");
                                sb8.append(videoTag2);
                                C1135420fXl.LIZ(StringBuilderCache.release(sb8));
                                if (!C1132310fSk.LJI) {
                                    C1135420fXl.LIZ("showEnhanceExtend canShowEnhanceVideoExpand = false");
                                } else if (!Intrinsics.areEqual(C1132310fSk.LIZLLL, "playlet_pendant_guide")) {
                                    if (Intrinsics.areEqual(((LinkedHashMap) C1132310fSk.LJII).get(videoTag2), Boolean.TRUE)) {
                                        C1135420fXl.LIZ("showEnhanceExtend hadShownVideo");
                                    } else if (System.currentTimeMillis() - C1132310fSk.LIZ < 30000) {
                                        C1135420fXl.LIZ("showEnhanceExtend lastShowTime is near");
                                    } else {
                                        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
                                        NormalizedExtendData normalizedExtendData = C1132310fSk.LIZJ;
                                        if (normalizedExtendData != null) {
                                            if (interfaceC1132230fSc != null) {
                                                interfaceC1132230fSc.LLLLZ(normalizedExtendData, new C1126450fJI() { // from class: com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoExpandManager$showEnhanceExtend$1$1
                                                    @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                                                    public final InterfaceC1133320fUN LIZLLL() {
                                                        return new C1126450fJI() { // from class: X.0fTL
                                                            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                                                            public final void LIZJ(boolean z4) {
                                                                C1132310fSk.LJ = false;
                                                            }
                                                        };
                                                    }

                                                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                                                    public final void LIZIZ(boolean z4) {
                                                        C1132310fSk.LJ = true;
                                                        C1132310fSk.LIZ = System.currentTimeMillis();
                                                        EnhanceInfoRequest enhanceInfoRequest = C1132640fTH.LIZ;
                                                        String str2 = C1132310fSk.LIZLLL;
                                                        if (str2 == null) {
                                                            str2 = "";
                                                        }
                                                        C1132640fTH.LIZ.getUserEduInfo("/luckycat/aweme/v1/enhance_pendant/user_edu_info", str2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(628), 155));
                                                    }
                                                });
                                            }
                                            C1133130fU4 c1133130fU4 = normalizedExtendData.LIZ;
                                            if (c1133130fU4 == null || (c1132900fTh2 = c1133130fU4.LIZ) == null || (list2 = c1132900fTh2.LIZ) == null || (c1132940fTl2 = (C1132940fTl) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (strLIZJ = c1132940fTl2.LIZJ()) == null) {
                                                strLIZJ = "";
                                            }
                                            C1133130fU4 c1133130fU42 = normalizedExtendData.LIZ;
                                            if (c1133130fU42 != null && (c1132900fTh = c1133130fU42.LIZIZ) != null && (list = c1132900fTh.LIZ) != null && (c1132940fTl = (C1132940fTl) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (strLIZJ2 = c1132940fTl.LIZJ()) != null) {
                                                str = strLIZJ2;
                                            }
                                            C1132100fSP.LIZJ("notice", strLIZJ, str);
                                        }
                                    }
                                }
                                this.p.LIZJ.LJIIZILJ(1000L, EnhanceVideoInfoManager.LIZJ);
                            }
                        }
                        if (!this.z.contains(EnhanceVideoInfoManager.LIZJ) && EnhanceVideoInfoManager.LJ()) {
                            this.z.add(EnhanceVideoInfoManager.LIZJ);
                        }
                        InterfaceC1132130fSS interfaceC1132130fSS4 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                        if (interfaceC1132130fSS4 != null) {
                            interfaceC1132130fSS4.LJJZZI(VideoPendantCircleStyle.NORMAL);
                        }
                        if (!EnhanceVideoInfoManager.LJFF()) {
                            boolean z4 = C1134510fWI.LIZ;
                            C1134510fWI.LIZ = false;
                        }
                        C1132310fSk.LIZ();
                        super.startPendantCount();
                    } else {
                        super.startPendantCount();
                    }
                } else {
                    ALog.i("VideoCountPresenter", "blockCountDown");
                }
                InterfaceC1135330fXc interfaceC1135330fXc = (InterfaceC1135330fXc) this.A.query(InterfaceC1135330fXc.class);
                if (interfaceC1135330fXc != null) {
                    interfaceC1135330fXc.LLLZZ();
                }
            }
            if (C1131490fRQ.LIZ() > 0) {
                C782650UgG.LIZ.LIZ(this);
                return;
            }
            return;
        }
        o("");
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void enableCountDownWhenHide(boolean z) {
        this.x = z;
    }

    /* renamed from: com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter$onStopPlayVideo$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final <T extends IGoldPendantAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.A.query(clazz);
    }

    @Override // X.AbstractC1130810fQK
    public final void LLZZLLIL(View floatView) {
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu;
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        if ((floatView instanceof ViewOnClickListenerC1129930fOu) && (viewOnClickListenerC1129930fOu = (ViewOnClickListenerC1129930fOu) floatView) != null) {
            viewOnClickListenerC1129930fOu.setNoDragFunc(this.F);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onStartPlayVideo(String tag) {
        InterfaceC1131910fS6 playerStatusProxy;
        Intrinsics.checkNotNullParameter(tag, "tag");
        m(tag, "scene_video");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (playerStatusProxy = iGoldBoosterServiceLIZ.getPlayerStatusProxy()) != null) {
            playerStatusProxy.onStartPlayVideo(tag);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onStopPlayVideo(String str) {
        InterfaceC1131910fS6 playerStatusProxy;
        n(str, "scene_video");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (playerStatusProxy = iGoldBoosterServiceLIZ.getPlayerStatusProxy()) != null) {
            if (str == null) {
                str = "";
            }
            playerStatusProxy.onStopPlayVideo(str);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void setLiveWindowShowInFeed(Function0<Boolean> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        this.F = func;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            viewOnClickListenerC1129930fOuLLZZ.setNoDragFunc(this.F);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void updateFeedTopMargin(float f) {
        this.u = f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f) + UIUtils.getStatusBarHeight(r0.getApplicationContext());
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onReceiveColdBootBubble(boolean z) {
        C1128530fMe.LIZ("BubbleTipsPresenter-showBubbleFromApi");
        int i = C1131490fRQ.LIZ;
        if (C1131490fRQ.LJ) {
            C1128530fMe.LIZ("BubbleTipsPresenter-showBubbleFromApi, return for topview");
        } else {
            if (this.w) {
                if (!z) {
                    checkPendantState();
                    return;
                }
                return;
            }
            C1128530fMe.LIZ("BubbleTipsPresenter,pendant count is null");
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onStopPlayLive(String tag) {
        InterfaceC1131910fS6 playerStatusProxy;
        Intrinsics.checkNotNullParameter(tag, "tag");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (playerStatusProxy = iGoldBoosterServiceLIZ.getPlayerStatusProxy()) != null) {
            playerStatusProxy.onStopPlayLive(tag);
        }
        if (!this.E) {
            return;
        }
        this.E = false;
        Disposable disposable = this.D;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            disposable.dispose();
            this.D = null;
        }
        n(tag, "scene_feed_live");
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final boolean topViewMatch(Activity activity) {
        if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            activity = ActivityStack.getTopActivity();
        }
        Activity activityH = h();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topViewMatch, topActivity=");
        sb.append(activity);
        sb.append(", topViewActivity=");
        sb.append(activityH);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
        if (activity != null && activityH != null && Intrinsics.areEqual(activity, activityH)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void updateProgress(float f) {
        if (this.s.getPendantHideStatus() != 2) {
            super.updateProgress(f);
            InterfaceC1131920fS7 interfaceC1131920fS7 = (InterfaceC1131920fS7) this.A.query(InterfaceC1131920fS7.class);
            if (interfaceC1131920fS7 != null) {
                interfaceC1131920fS7.updateProgress(f);
            }
            C1132410fSu.LIZIZ(this.q.LIZLLL(), f, false);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void updateSkyLightTopMargin(float f) {
        this.v = f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f) + UIUtils.getStatusBarHeight(r0.getApplicationContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skyLightTopMargin: ");
        sb.append(this.v);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void d(InterfaceC1130900fQT view) {
        Map<String, String> mapLJ;
        C1132990fTq c1132990fTqLLLZI;
        C1133000fTr c1133000fTrLJ;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnContentClickListener(new ACListenerS42S0100000_4(this, 594));
        view.LLLFF(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
        view.setOnMoveListener(this.r);
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null && (c1132990fTqLLLZI = interfaceC1132230fSc.LLLZI()) != null && (c1133000fTrLJ = c1132990fTqLLLZI.LJ()) != null) {
            mapLJ = c1133000fTrLJ.LJ();
        } else {
            mapLJ = null;
        }
        C1132100fSP.LJIIIZ(mapLJ);
        if (!PendantController.a.LIZLLL() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            C1132100fSP.LIZLLL("widget_disable");
            ((View) view).setVisibility(8);
        }
    }

    public final synchronized void l(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (EnhanceMainSwitch.LIZ() && !this.q.LJJIJL() && EnhanceVideoInfoManager.LIZLLL(tag)) {
            EnhanceVideoInfoManager.LJII(false);
        }
        this.q.LJJLIIJ(tag);
        stopPendantCount();
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.stopTimer();
        }
        ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).pauseCountingForScene("scene_video");
    }

    public final void o(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1128530fMe.LIZ("showNotActivatedView");
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ != null) {
            UIUtils.setViewVisibility(viewOnClickListenerC1129930fOuLLZZ.getMNotActivatedView(), 0);
            viewOnClickListenerC1129930fOuLLZZ.getCurrentBlock().hide();
            if (Intrinsics.areEqual(enterFrom, "process_bar")) {
                GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc != null) {
                    interfaceC1132230fSc.enable();
                }
                InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc2 != null) {
                    interfaceC1132230fSc2.LJIILJJIL(C1127330fKi.LJ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant, X.AnonymousClass1931
    public final void onAdSelected(float f) {
        float fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 25.0f) + f;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ == null) {
            return;
        }
        float f2 = VideoPendantPosition.LIZIZ;
        this.B = f2;
        if (f2 < fDip2Px) {
            if (!C1131490fRQ.LIZIZ()) {
                viewOnClickListenerC1129930fOuLLZZ.animate().y(fDip2Px).setDuration(300L).start();
                this.r.getClass();
                ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
                if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                    viewOnClickListenerC1129860fOnLLLIIL.setY(fDip2Px);
                }
            } else {
                this.r.getClass();
                ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL2 = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
                if (viewOnClickListenerC1129860fOnLLLIIL2 != null) {
                    viewOnClickListenerC1129860fOnLLLIIL2.animate().y(fDip2Px).setDuration(300L).start();
                }
                viewOnClickListenerC1129930fOuLLZZ.setY(fDip2Px);
            }
            VideoPendantPosition.LIZIZ = fDip2Px;
        }
        this.C = VideoPendantPosition.LIZIZ;
        viewOnClickListenerC1129930fOuLLZZ.g = fDip2Px;
        this.r.getClass();
        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL3 = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ);
        if (viewOnClickListenerC1129860fOnLLLIIL3 != null) {
            viewOnClickListenerC1129860fOnLLLIIL3.g = f;
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onStartPlayLive(String tag) {
        InterfaceC1131910fS6 playerStatusProxy;
        Intrinsics.checkNotNullParameter(tag, "tag");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (playerStatusProxy = iGoldBoosterServiceLIZ.getPlayerStatusProxy()) != null) {
            playerStatusProxy.onStartPlayLive(tag);
        }
        this.E = true;
        m(tag, "scene_feed_live");
        this.D = Observable.timer(60L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS150S1100000_25(this, tag, 15), 166));
    }

    @Override // X.AbstractC1130810fQK
    public final void a(InterfaceC1130900fQT view) {
        InterfaceC1131920fS7 interfaceC1131920fS7;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!j()) {
            hidePendant(false, false);
        }
        if (AccountProxyService.userService().isLogin() && !FloatViewActiveStatusManager.a.LJJIJL()) {
            o("");
            return;
        }
        if (!AccountProxyService.userService().isLogin() && !GoldBoosterDowngradeImpl.LIZ().isUnLoginActive() && !FloatViewActiveStatusManager.a.LJJIJL() && (((Boolean) IsShowNotActiveViewWhenUnLoginExp.LIZ.getValue()).booleanValue() || !C1131490fRQ.LIZIZ())) {
            o("");
            return;
        }
        InterfaceC1130990fQc interfaceC1130990fQc = (InterfaceC1130990fQc) this.A.query(InterfaceC1130990fQc.class);
        if (interfaceC1130990fQc != null) {
            interfaceC1130990fQc.LLJJJIL();
        }
        triggerVideoPendantShow();
        ALog.i("VideoCountPresenter", "syncViewState triggerVideoPendantShow is called.");
        if (!this.y) {
            this.y = true;
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ2 != null) {
                this.c.put(viewOnClickListenerC1129930fOuLLZZ2, Boolean.FALSE);
            }
        }
        checkPendantState();
        if (this.f14068t > 1 && (viewOnClickListenerC1129930fOuLLZZ = LLZZ()) != null) {
            viewOnClickListenerC1129930fOuLLZZ.G.LJJLIIJ().LJI(this.f14068t);
        }
        updateProgress(this.p.LIZJ.getProgress());
        InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) this.A.query(InterfaceC1132510fT4.class);
        if (interfaceC1132510fT4 != null) {
            interfaceC1132510fT4.LLJIJIL();
        }
        int i = C1131490fRQ.LIZ;
        if (C1131490fRQ.LJ) {
            LLZZJLIL();
        }
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) goldPendantService.query(InterfaceC1131880fS3.class);
        if (interfaceC1131880fS3 != null && interfaceC1131880fS3.LLL() != null && (interfaceC1131920fS7 = (InterfaceC1131920fS7) goldPendantService.query(InterfaceC1131920fS7.class)) != null) {
            interfaceC1131920fS7.LLLLIL(false);
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void onPlayCompleted(String tag) {
        Map mapMutableMapOf;
        InterfaceC1131910fS6 playerStatusProxy;
        Intrinsics.checkNotNullParameter(tag, "tag");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (playerStatusProxy = iGoldBoosterServiceLIZ.getPlayerStatusProxy()) != null) {
            playerStatusProxy.onPlayCompleted(tag);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted");
        sb.append(tag);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        if (!j()) {
            LLZZJLIL();
            return;
        }
        boolean zLIZIZ = C1143870flO.LIZ().LIZIZ("first_complete_play_video", Boolean.TRUE);
        if (!this.q.LJJIJL()) {
            C1132100fSP.LJ(tag, "video_over", getEnterFrom());
        }
        if (f() && zLIZIZ) {
            C1143870flO.LIZ().LIZLLL("first_complete_play_video", false);
            InterfaceC1131930fS8 interfaceC1131930fS8 = (InterfaceC1131930fS8) this.A.query(InterfaceC1131930fS8.class);
            if (interfaceC1131930fS8 != null && interfaceC1131930fS8.LJIJJLI()) {
                mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("countdown_status_type", "pause"));
            } else {
                mapMutableMapOf = null;
            }
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.A.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LLLLLLLLL("重复当前视频不计时", mapMutableMapOf);
            }
        }
        l(tag);
    }

    public static void k(String clickEnterFrom, Map map) {
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
        GoldBoosterDowngradeImpl.LIZ().jumpToTaskPage(clickEnterFrom, map, null);
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
    public final void LJJLIIIJ(float f, float f2) {
        super.LJJLIIIJ(f, f2);
        Lazy lazy = VideoPendantPosition.LIZ;
        VideoPendantPosition.LIZJ = f;
        VideoPendantPosition.LIZIZ = f2;
    }

    public final synchronized void n(String str, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoCountPresenter-onStopPlayVideo");
        sb.append(str);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        if (this.q.c) {
            Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS150S1100000_25(str, this, 16), 166), new AConsumerS112S0100000_25((Function1) AnonymousClass2.INSTANCE, 166));
        }
        this.q.LJJJZ();
        stopPendantCount();
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.stopTimer();
        }
        ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).pauseCountingForScene(scene);
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void hidePendant(boolean z, boolean z2) {
        InterfaceC1130730fQC interfaceC1130730fQC;
        C1129840fOl.LIZ("VideoCounterPresenter", "hidePendant");
        if (GoldBoosterDowngradeImpl.LIZ().addNormalPendantDelayTask(new ALambdaS19S0120000_25(this, z, z2, 0))) {
            this.y = false;
            ALog.i("VideoCountPresenter", "match dealy init pendant, need add to task list: hidePendant");
            return;
        }
        if (z) {
            Iterator<InterfaceC1130900fQT> it = this.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC1130900fQT next = it.next();
                if ((next instanceof InterfaceC1130730fQC) && (interfaceC1130730fQC = (InterfaceC1130730fQC) next) != null) {
                    interfaceC1130730fQC.LJJIJL(true, Intrinsics.areEqual(next, LLZZ()), null, 0.0f);
                }
            }
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
            if (viewOnClickListenerC1129930fOuLLZZ != null) {
                this.c.put(viewOnClickListenerC1129930fOuLLZZ, Boolean.FALSE);
            }
        } else {
            super.hidePendant(false, z2);
        }
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ2 != null) {
            this.r.getClass();
            ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ2);
            if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, false, null, 0.0f);
            }
        }
        if (!this.x) {
            int i = C1131490fRQ.LIZ;
            if (!C1131490fRQ.LJ) {
                stopPendantCount();
            }
        }
        if (this.b.size() == 0 && !GoldBoosterDowngradeImpl.LIZ().pendantViewHasPreCreated() && GoldBoosterDowngradeImpl.LIZ().enableColdStartGoldBoosterOpt()) {
            ALog.d("VideoCountPresenter", "hidePendant : from launcher");
            this.y = false;
        }
        InterfaceC1131940fS9 interfaceC1131940fS9 = (InterfaceC1131940fS9) this.A.query(InterfaceC1131940fS9.class);
        if (interfaceC1131940fS9 != null) {
            interfaceC1131940fS9.LJLIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCountPresenter(C1129430fO6 pipelineConfig, String key) {
        super(pipelineConfig, key);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.o = key;
        this.p = pipelineConfig;
        C1131800fRv c1131800fRv = new C1131800fRv();
        this.q = c1131800fRv;
        PendantHideComponent pendantHideComponent = new PendantHideComponent(this);
        this.r = pendantHideComponent;
        this.s = PendantConfigImpl.LIZ();
        this.f14068t = 1;
        this.y = true;
        this.z = new CopyOnWriteArrayList<>();
        C1126400fJD c1126400fJD = new C1126400fJD();
        this.A = c1126400fJD;
        FloatViewActiveStatusManager floatViewActiveStatusManager = FloatViewActiveStatusManager.a;
        FloatViewActiveStatusManager.d = this;
        C1131490fRQ.LJFF = this;
        c1126400fJD.LJJIJL(InterfaceC1120970fAS.class, new C1128330fMK(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1128920fNH.class, this);
        c1126400fJD.LJJIJL(InterfaceC1126420fJF.class, this);
        c1126400fJD.LJJIJL(InterfaceC1132070fSM.class, PendantController.a);
        c1126400fJD.LJJIJL(InterfaceC1132030fSI.class, new C1132200fSZ(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1133180fU9.class, new RedPacketComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132510fT4.class, new C1132520fT5(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1135330fXc.class, new InterfaceC1135330fXc() { // from class: X.0fXM
            public static final Set<InterfaceC1135480fXr> b = new LinkedHashSet();
            public static boolean c;

            @Override // X.InterfaceC1135330fXc
            public final void LJJZZIII() {
                c = false;
                Iterator<InterfaceC1135480fXr> it = b.iterator();
                while (it.hasNext()) {
                    it.next().onPause();
                }
            }

            @Override // X.InterfaceC1135330fXc
            public final void LLLZZ() {
                c = true;
                Iterator<InterfaceC1135480fXr> it = b.iterator();
                while (it.hasNext()) {
                    it.next().onStart();
                }
            }

            @Override // X.InterfaceC1135330fXc
            public final void LLJI(C1135350fXe c1135350fXe) {
                if (c1135350fXe != null) {
                    b.remove(c1135350fXe);
                }
            }

            @Override // X.InterfaceC1135330fXc
            public final void LLLIILIL(InterfaceC1135480fXr interfaceC1135480fXr, boolean z) {
                if (interfaceC1135480fXr != null) {
                    Set<InterfaceC1135480fXr> set = b;
                    if (!set.contains(interfaceC1135480fXr)) {
                        set.add(interfaceC1135480fXr);
                        if (z) {
                            if (c) {
                                interfaceC1135480fXr.onStart();
                            } else {
                                interfaceC1135480fXr.onPause();
                            }
                        }
                    }
                }
            }
        });
        c1126400fJD.LJJIJL(InterfaceC1131960fSB.class, C1106430en0.a);
        c1126400fJD.LJJIJL(InterfaceC1130990fQc.class, new PendantPipelineComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132180fSX.class, c1131800fRv);
        c1126400fJD.LJJIJL(InterfaceC1132150fSU.class, new C1132350fSo(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1106330emq.class, new C1125990fIY(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1130140fPF.class, new C1132440fSx(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1128600fMl.class, new C1133620fUr(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1129680fOV.class, new C1129660fOT(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1123930fFE.class, floatViewActiveStatusManager);
        c1126400fJD.LJJIJL(InterfaceC1132210fSa.class, new NewUserPendantComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131880fS3.class, new DyliteBoxVideoTaskComponent(c1126400fJD));
        c1126400fJD.LJJIJL(ISafeZoneComponent.class, new PendantSafeZoneComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1129910fOs.class, pendantHideComponent);
        c1126400fJD.LJJIJL(InterfaceC1132230fSc.class, new NormalizedPendantAdapter(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1133300fUL.class, new C1135020fX7(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1133280fUJ.class, new C1133870fVG(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131920fS7.class, new C1131810fRw(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1126000fIZ.class, new C1126430fJG(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132280fSh.class, new C1132240fSd(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1137700fbR.class, new PhotoFlowPlayerComponent(this));
        c1126400fJD.LJJIJL(InterfaceC971940bI5.class, new PhotoFlowTimeLimitComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131890fS4.class, new UnloginTaskComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1690730tzQ.class, new UploadStrokeTaskComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132060fSL.class, new C1131850fS0(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131930fS8.class, new WatchVideoTaskComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1141740fhx.class, new RedPacketForLoginComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131940fS9.class, new C1132250fSe(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132170fSW.class, new C1132110fSQ(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1131950fSA.class, new C1129640fOR(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132000fSF.class, new AdCoinsIconComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132010fSG.class, new AdCoinsCapsuleComponent(c1126400fJD));
        c1126400fJD.LJJIJL(InterfaceC1132430fSw.class, new C1134450fWC(c1126400fJD));
        if (EnhanceMainSwitch.LIZ()) {
            c1126400fJD.LJJIJL(InterfaceC1132130fSS.class, new C1132650fTI(c1126400fJD));
        }
        MainPendantStyle mainPendantStyle = MainPendantStyle.WATCH_VIDEO;
        this.F = AFLambdaS323S0000000_25.get$arr$(617);
    }

    @Override // X.InterfaceC1128920fNH
    public final void LLLJ(final String clickEnterFrom, final Map<String, String> map) {
        Map<String, String> mapLJ;
        Map linkedHashMap;
        InterfaceC1132140fST pendantBubbleTipsManager;
        InterfaceC1131890fS4 interfaceC1131890fS4;
        C1132990fTq c1132990fTqLLLZI;
        C1133000fTr c1133000fTrLJ;
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
        String enterFrom = getEnterFrom();
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null && (c1132990fTqLLLZI = interfaceC1132230fSc.LLLZI()) != null && (c1133000fTrLJ = c1132990fTqLLLZI.LJ()) != null) {
            mapLJ = c1133000fTrLJ.LJ();
        } else {
            mapLJ = null;
        }
        C1132100fSP.LJI(enterFrom, mapLJ, false);
        if (getCurShowScene().equals("multiple_content")) {
            TrackerAttributionWrapper.LIZJ("click_combine_tab_gold_icon", "com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter", "com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter", "mobMultiplePendantClick", "()V", "0", EventMapBuilder.newBuilder().builder());
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isInterceptClickEvent()) {
            InterfaceC1141740fhx interfaceC1141740fhx = (InterfaceC1141740fhx) this.A.query(InterfaceC1141740fhx.class);
            if (interfaceC1141740fhx != null) {
                interfaceC1141740fhx.LJIIJ();
                return;
            }
            return;
        }
        InterfaceC1131890fS4 interfaceC1131890fS42 = (InterfaceC1131890fS4) this.A.query(InterfaceC1131890fS4.class);
        if (interfaceC1131890fS42 != null) {
            interfaceC1131890fS42.LJIL(clickEnterFrom);
        }
        if (AccountProxyService.userService().isLogin() || GoldBoosterDowngradeImpl.LIZ().isUnLoginActive() || ((interfaceC1131890fS4 = (InterfaceC1131890fS4) this.A.query(InterfaceC1131890fS4.class)) != null && interfaceC1131890fS4.LLIIL())) {
            IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
            if (iGoldBoosterService != null && (pendantBubbleTipsManager = iGoldBoosterService.getPendantBubbleTipsManager()) != null) {
                pendantBubbleTipsManager.LJIIJ();
            }
            if (FloatViewActiveStatusManager.a.LJJIJL()) {
                InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS != null && interfaceC1132130fSS.LLIIIZ() && EnhanceVideoInfoManager.LIZJ() && AccountProxyService.userService().isLogin()) {
                    if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put("feed_video_type", "playlet");
                    k(clickEnterFrom, linkedHashMap);
                    EnhanceVideoInfoManager.LJII(false);
                } else {
                    k(clickEnterFrom, map);
                }
                InterfaceC1131980fSD interfaceC1131980fSD = (InterfaceC1131980fSD) GoldService.INSTANCE.query(InterfaceC1131980fSD.class);
                if (interfaceC1131980fSD != null) {
                    interfaceC1131980fSD.LIZIZ(clickEnterFrom);
                }
                InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) this.A.query(InterfaceC1132150fSU.class);
                if (interfaceC1132150fSU != null) {
                    interfaceC1132150fSU.LJIL(clickEnterFrom);
                    return;
                }
                return;
            }
            UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
            UGAllLinksManager.ID id = UGAllLinksManager.ID.DYLITE_PENDANT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("抖极挂件处于老的非激活状态,enterFrom=");
            sb.append(getEnterFrom());
            String strRelease = StringBuilderCache.release(sb);
            uGAllLinksManager.getClass();
            UGAllLinksManager.LJI(id, strRelease);
            FloatViewActiveStatusManager.LIZLLL(true, false);
            InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) this.A.query(InterfaceC1132510fT4.class);
            if (interfaceC1132510fT4 != null) {
                interfaceC1132510fT4.LLJIJIL();
            }
            C1138670fd0 c1138670fd0 = C1138670fd0.LIZ;
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams("/luckycat/aweme/v1/widget/activation/process_bar", true);
            Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
            c1138670fd0.activeProgressBar(strAddCommonParams);
            return;
        }
        UGAllLinksManager uGAllLinksManager2 = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id2 = UGAllLinksManager.ID.DYLITE_PENDANT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("用户未登录,enterFrom=");
        sb2.append(getEnterFrom());
        String strRelease2 = StringBuilderCache.release(sb2);
        uGAllLinksManager2.getClass();
        UGAllLinksManager.LJI(id2, strRelease2);
        AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "", "red_packet_page", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: X.0fRy
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                ALog.i("VideoCountPresenter", "onResultOK is called.");
                VideoCountPresenter videoCountPresenter = this.a;
                String str = clickEnterFrom;
                Map<String, String> map2 = map;
                videoCountPresenter.getClass();
                VideoCountPresenter.k(str, map2);
            }
        });
    }

    public final synchronized void m(String tag, String scene) {
        TopViewPresenter topViewPresenter;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoCountPresenter-onStartPlayVideo:");
        sb.append(tag);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onStartPlayVideo tag:");
        sb2.append(tag);
        sb2.append(", isTopview:");
        int i = C1131490fRQ.LIZ;
        sb2.append(C1131490fRQ.LJ);
        splashAdLogger.d("VideoCountPresenter", StringBuilderCache.release(sb2));
        if (!this.w) {
            this.w = true;
        }
        if (C1131490fRQ.LJ) {
            IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchTopView");
            if ((iPendantLIZ instanceof TopViewPresenter) && (topViewPresenter = (TopViewPresenter) iPendantLIZ) != null) {
                topViewPresenter.f(true);
                topViewPresenter.LLLIIL(tag);
            }
            checkPendantState();
            LJJLIIIJ(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
            C1131490fRQ.LJ = false;
        }
        this.q.LJJLJ(tag);
        C1131800fRv c1131800fRv = this.q;
        System.currentTimeMillis();
        c1131800fRv.getClass();
        C1132100fSP.LJFF(this.q, this.p.LIZJ.getProgress(), getEnterFrom());
        if (this.q.LLIFFJFJJ(tag)) {
            ALog.i("VideoCountPresenter", "playVideoAgain");
            return;
        }
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS != null && interfaceC1132130fSS.LLIIIZ() && AccountProxyService.userService().isLogin()) {
            ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
            ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap2 = EnhanceVideoInfoManager.LIZ;
            if (!concurrentHashMap2.containsKey(tag)) {
                String videoTag = EnhanceVideoInfoManager.LIZJ;
                Intrinsics.checkNotNullParameter(videoTag, "videoTag");
                if (concurrentHashMap2.containsKey(videoTag) && !this.z.contains(EnhanceVideoInfoManager.LIZJ) && EnhanceVideoInfoManager.LJ()) {
                    EnhanceVideoInfoManager.LJII(false);
                }
            }
        }
        splashAdLogger.d("VideoCountPresenter", "start pendant count");
        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap3 = EnhanceVideoInfoManager.LIZ;
        EnhanceVideoInfoManager.LIZJ = tag;
        startPendantCount();
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.startTimer();
        }
        ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).startCountingForScene(scene);
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void showPendant(boolean z, boolean z2) {
        Float fValueOf;
        String strCurrentShowTab;
        Activity activity;
        ICoinAwardExitService coinAwardExitService;
        InterfaceC1130730fQC interfaceC1130730fQC;
        C1132990fTq c1132990fTqLLLZI;
        C1132980fTp c1132980fTpLIZJ;
        String strLIZIZ;
        InterfaceC1132230fSc interfaceC1132230fSc;
        boolean z3;
        InterfaceC1132230fSc interfaceC1132230fSc2;
        C1129840fOl.LIZ("VideoCounterPresenter", "showPendant");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scale=");
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null) {
            fValueOf = Float.valueOf(iUgLargeFontServiceLIZ.fontScale());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        StringBuilderCache.release(sb);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_playlet_stream");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        boolean z4 = currentActivity instanceof IMainActivity;
        if (zAreEqual && z4) {
            C943390aY2 value = C1133560fUl.LJ.getValue();
            if (value != null && value.LIZ() != null) {
                C1129840fOl.LIZ("VideoCounterPresenter", "showPendant: 实验没有拦截到");
            }
        } else {
            C1129840fOl.LIZ("VideoCounterPresenter", "非短剧场景");
        }
        if (appMonitor.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        if (currentActivity instanceof FragmentActivity) {
            activity = currentActivity;
        } else {
            activity = null;
        }
        if (activity != null) {
            Aweme awemeAl1 = C2002107m4.al1((FragmentActivity) currentActivity);
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isAvoidLiveRoom(awemeAl1)) {
                ALog.i("VideoCountPresenter", "avoid live room id");
                return;
            }
        }
        if (GoldBoosterDowngradeImpl.LIZ().addNormalPendantDelayTask(new ALambdaS19S0120000_25(this, z, z2, 1))) {
            this.y = true;
            ALog.i("VideoCountPresenter", "match dealy init pendant, need add to task list: showPendant");
            return;
        }
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            if (C1134430fWA.LIZLLL != null) {
                GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) goldPendantService.query(InterfaceC1131880fS3.class);
                if (interfaceC1131880fS3 != null && interfaceC1131880fS3.LLL() != null && !this.q.LJJIJL()) {
                    ALog.i("VideoCountPresenter", "has box task, dont resume feed pendant");
                    InterfaceC1131880fS3 interfaceC1131880fS32 = (InterfaceC1131880fS3) goldPendantService.query(InterfaceC1131880fS3.class);
                    if (interfaceC1131880fS32 != null && !interfaceC1131880fS32.isFinished() && C1134430fWA.LJIIJJI.get()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (C1134430fWA.LJFF != null && (interfaceC1132230fSc2 = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class)) != null) {
                        interfaceC1132230fSc2.LLJJJJLIIL(C1134430fWA.LJFF, z3, null);
                    }
                    C1134430fWA.LIZLLL = null;
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "VideoCountPresenter_showPendant_needShowExtent");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0fRx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1132990fTq c1132990fTqLLLZI2;
                            InterfaceC1132230fSc interfaceC1132230fSc3;
                            String strLIZIZ2;
                            GoldPendantService goldPendantService2 = GoldPendantService.INSTANCE;
                            InterfaceC1132230fSc interfaceC1132230fSc4 = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class);
                            if (interfaceC1132230fSc4 != null && (c1132990fTqLLLZI2 = interfaceC1132230fSc4.LLLZI()) != null && (interfaceC1132230fSc3 = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class)) != null) {
                                C1132980fTp c1132980fTpLIZJ2 = c1132990fTqLLLZI2.LIZJ();
                                if (c1132980fTpLIZJ2 != null) {
                                    strLIZIZ2 = c1132980fTpLIZJ2.LIZIZ();
                                } else {
                                    strLIZIZ2 = null;
                                }
                                interfaceC1132230fSc3.LJIJI(strLIZIZ2);
                            }
                            InterfaceC1132230fSc interfaceC1132230fSc5 = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class);
                            if (interfaceC1132230fSc5 != null) {
                                C1134430fWA.LIZ.getClass();
                                interfaceC1132230fSc5.LLJJJJLIIL(C1134430fWA.LIZLLL, true, null);
                            }
                            C1134430fWA.LIZ.getClass();
                            C1134430fWA.LIZLLL = null;
                        }
                    }, 200L);
                }
            } else {
                GoldPendantService goldPendantService2 = GoldPendantService.INSTANCE;
                InterfaceC1132230fSc interfaceC1132230fSc3 = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc3 != null && (c1132990fTqLLLZI = interfaceC1132230fSc3.LLLZI()) != null && (c1132980fTpLIZJ = c1132990fTqLLLZI.LIZJ()) != null && (strLIZIZ = c1132980fTpLIZJ.LIZIZ()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "playlet", false, 2, (Object) null) && (interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class)) != null) {
                    interfaceC1132230fSc.LJIJI(null);
                }
            }
        }
        InterfaceC1131950fSA interfaceC1131950fSA = (InterfaceC1131950fSA) this.A.query(InterfaceC1131950fSA.class);
        if (interfaceC1131950fSA != null) {
            interfaceC1131950fSA.LLILZLL();
        }
        if (j()) {
            if (!C1131490fRQ.LIZIZ()) {
                if (z) {
                    if (z2) {
                        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            InterfaceC1130900fQT next = it.next();
                            if ((next instanceof InterfaceC1130730fQC) && (interfaceC1130730fQC = (InterfaceC1130730fQC) next) != null) {
                                interfaceC1130730fQC.LJJIJL(false, Intrinsics.areEqual(next, LLZZ()), null, 0.0f);
                            }
                        }
                    } else {
                        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = LLZZ();
                        if (viewOnClickListenerC1129930fOuLLZZ != null) {
                            viewOnClickListenerC1129930fOuLLZZ.LJJIJL(false, true, null, 0.0f);
                        }
                    }
                    ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ2 = LLZZ();
                    if (viewOnClickListenerC1129930fOuLLZZ2 != null) {
                        this.c.put(viewOnClickListenerC1129930fOuLLZZ2, Boolean.TRUE);
                    }
                } else {
                    ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ3 = LLZZ();
                    if (viewOnClickListenerC1129930fOuLLZZ3 != null) {
                        viewOnClickListenerC1129930fOuLLZZ3.setTranslationX(0.0f);
                        viewOnClickListenerC1129930fOuLLZZ3.setAlpha(1.0f);
                        viewOnClickListenerC1129930fOuLLZZ3.LLZZZZ(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
                        this.r.getClass();
                        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ3);
                        if ((viewOnClickListenerC1129860fOnLLLIIL instanceof InterfaceC1130730fQC) && viewOnClickListenerC1129860fOnLLLIIL != null) {
                            viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, false, null, 0.0f);
                        }
                    }
                    super.showPendant(false, z2);
                }
                InterfaceC1132230fSc interfaceC1132230fSc4 = (InterfaceC1132230fSc) this.A.query(InterfaceC1132230fSc.class);
                if (interfaceC1132230fSc4 != null) {
                    interfaceC1132230fSc4.LLFII();
                }
            } else {
                ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ4 = LLZZ();
                if (viewOnClickListenerC1129930fOuLLZZ4 != null) {
                    this.c.put(viewOnClickListenerC1129930fOuLLZZ4, Boolean.TRUE);
                    this.r.getClass();
                    ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL2 = PendantHideComponent.LLLIIL(viewOnClickListenerC1129930fOuLLZZ4);
                    if (viewOnClickListenerC1129860fOnLLLIIL2 == null) {
                        return;
                    } else {
                        viewOnClickListenerC1129860fOnLLLIIL2.LJJIJL(false, false, null, 0.0f);
                    }
                }
            }
            int i = C1131490fRQ.LIZ;
            if (!C1131490fRQ.LJ && this.q.c) {
                startPendantCount();
            }
            IGoldBoosterService iGoldBoosterServiceLIZ2 = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ2 != null && (coinAwardExitService = iGoldBoosterServiceLIZ2.getCoinAwardExitService()) != null) {
                coinAwardExitService.LIZ();
            }
            InterfaceC1129680fOV interfaceC1129680fOV = (InterfaceC1129680fOV) this.A.query(InterfaceC1129680fOV.class);
            if (interfaceC1129680fOV != null) {
                interfaceC1129680fOV.LJZ();
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.IVideoPendant
    public final void showPendantBubble(String text, long j, InterfaceC1134090fVc interfaceC1134090fVc) {
        float f;
        Intrinsics.checkNotNullParameter(text, "text");
        C1130750fQE c1130750fQELLZZ = LLZZ();
        if (c1130750fQELLZZ == null) {
            C779860Ubl.LIZLLL("VideoCountPresenter", "showPendantBubble, topview=null");
            return;
        }
        if (C1131490fRQ.LIZIZ()) {
            this.r.getClass();
            c1130750fQELLZZ = PendantHideComponent.LLLIIL(c1130750fQELLZZ);
            f = -21.0f;
        } else {
            f = -3.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendantBubble, anchor=");
        sb.append(c1130750fQELLZZ);
        sb.append(", bubbleText=");
        sb.append(text);
        sb.append(", duration=");
        sb.append(j);
        ALog.i("VideoCountPresenter", StringBuilderCache.release(sb));
        if (c1130750fQELLZZ != null) {
            C1138440fcd.LIZ.getClass();
            C1138440fcd.LIZ(c1130750fQELLZZ, text, j, f, interfaceC1134090fVc);
        }
    }

    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, com.ss.android.ugc.pendant.IPendant
    public final void mobPendantVisible(boolean z, String pageName, Activity activity) {
        String str;
        String str2;
        String str3;
        String simpleName;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Activity activityH = h();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        boolean zLJJIJL = FloatViewActiveStatusManager.a.LJJIJL();
        String str7 = ProfileManager.VERSION;
        if (!zLJJIJL) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("active_status", str);
        if (!j()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("pendant_enable", str2);
        if (z) {
            str3 = "show";
        } else {
            str3 = "hide";
        }
        eventMapBuilderNewBuilder.appendParam("pendant_visible", str3);
        String simpleName2 = "";
        if (activity == null) {
            simpleName = "";
        } else {
            simpleName = activity.getClass().getSimpleName();
        }
        eventMapBuilderNewBuilder.appendParam("activity", simpleName);
        Activity activityH2 = h();
        if (activityH2 != null) {
            simpleName2 = activityH2.getClass().getSimpleName();
        }
        eventMapBuilderNewBuilder.appendParam("topview_activity", simpleName2);
        eventMapBuilderNewBuilder.appendParam("page", pageName);
        if (!Intrinsics.areEqual(activity, activityH)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str4);
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ == null || !iGoldBoosterServiceLIZ.isTaskTabPageVisible()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("task_page_visible", str5);
        if (!AccountProxyService.userService().isLogin()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_login", str6);
        int pendantHideStatus = PendantConfigImpl.LIZ().getPendantHideStatus();
        if (pendantHideStatus != 0 && pendantHideStatus != 1 && pendantHideStatus == 2) {
            str7 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("fold_status", str7);
        eventMapBuilderNewBuilder.appendParam("widget_style", C1132470fT0.LIZ);
        TrackerAttributionWrapper.LIZJ("dylite_gold_pendant_visible", "com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter", "com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter", "mobPendantVisible", "(ZLjava/lang/String;Landroid/app/Activity;)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
