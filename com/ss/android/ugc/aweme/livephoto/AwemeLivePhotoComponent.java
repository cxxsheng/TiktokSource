package com.ss.android.ugc.aweme.livephoto;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.AbstractC691900QyH;
import X.AbstractC692230Qyo;
import X.AbstractC692340Qyz;
import X.C0R03;
import X.C0R8G;
import X.C0ROP;
import X.C0RQX;
import X.C0RSA;
import X.C1339120kqJ;
import X.C1369600ldT;
import X.C1496380ovx;
import X.C1G59;
import X.C2274291DtI;
import X.C304700zy;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680530Qfw;
import X.C681040Qgl;
import X.C684080Qlf;
import X.C687710QrW;
import X.C688760QtD;
import X.C690170QvU;
import X.C690820QwX;
import X.C691760Qy3;
import X.C691830QyA;
import X.C691840QyB;
import X.C691850QyC;
import X.C691880QyF;
import X.C691950QyM;
import X.C692010QyS;
import X.C694510R5y;
import X.C694900R7l;
import X.C694950R7q;
import X.C695360R9f;
import X.C695600RAd;
import X.C699860RQn;
import X.C701330RWe;
import X.C703930Rca;
import X.C704130Rcu;
import X.C705310Reo;
import X.C705360Ret;
import X.C706770RhA;
import X.InterfaceC383470Ety;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC685010QnA;
import X.InterfaceC686500QpZ;
import X.InterfaceC686840Qq7;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC688730QtA;
import X.InterfaceC688860QtN;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC691100Qwz;
import X.InterfaceC691920QyJ;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleA;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.property.ToolsRecordFixSocialCameraChangePreview;
import com.ss.android.ugc.aweme.property.UnifiedPromptTextUI;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS6S0111000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes9.dex */
public final class AwemeLivePhotoComponent extends BaseLivePhotoComponent<InterfaceC688730QtA> implements InterfaceC688730QtA {
    public static final C688760QtD L1;
    public static final /* synthetic */ KProperty<Object>[] P1;
    public static volatile boolean T1;
    public final C694510R5y<Unit> A;
    public final C694510R5y B;
    public final C680160QfL C;
    public final C691950QyM C1;
    public final C680530Qfw D;
    public final C680160QfL E;
    public final LivePhotoModel F;
    public final C694510R5y<Boolean> G;
    public final Lazy H;
    public final Lazy H0;
    public final C691840QyB H1;
    public final C694900R7l I;

    /* renamed from: J, reason: collision with root package name */
    public C0R8G f11084J;
    public String K;
    public boolean L;
    public final Lazy L0;
    public boolean M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public Effect f11085O;
    public volatile boolean P;
    public final AObjectS350S0200000_16 P0;
    public volatile boolean Q;
    public volatile long R;
    public volatile long S;
    public final MutableLiveData<Long> T;
    public final MutableLiveData<Long> U;
    public long V;
    public final C691850QyC V0;
    public AbstractC684070Qle W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f11086X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f11087Y;
    public final LivePhotoDurationHelper Z;
    public final Lazy b1;
    public final C680150QfK g1;
    public Function2<? super C0R8G, ? super String, Unit> p1;
    public Function2<? super C0R8G, ? super String, Unit> u1;
    public Function1<? super String, Unit> v1;
    public Function0<Unit> x1;
    public Function0<Unit> y1;
    public final C691830QyA z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC691210QxA
    public final C694510R5y<Boolean> B00() {
        return this.G;
    }

    @Override // X.InterfaceC688730QtA
    public final boolean I91() {
        return this.P;
    }

    @Override // X.InterfaceC688730QtA
    public final C694510R5y ag0() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final LivePhotoModel t0() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final int T0() {
        int iT0 = super.T0();
        getShortVideoContext().LJIIJJI().setCurrentMotionPhotoDuration(iT0);
        return iT0;
    }

    public final C681040Qgl X0() {
        return (C681040Qgl) this.H0.getValue();
    }

    public final RecordRatioApiComponent Z0() {
        return (RecordRatioApiComponent) this.C.getValue(this, P1[0]);
    }

    public final boolean a1() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.g1.getValue(this, P1[4]);
    }

    public final boolean DY0() {
        if (!aa1()) {
            if (this.V > 0 && SystemClock.uptimeMillis() - this.V <= PageSessionHandleDelay.DEFAULT) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        InterfaceC690730QwO interfaceC690730QwO;
        super.onStop();
        if (RecordLivePhotoShootButtonStyleB.LIZ() && (interfaceC690730QwO = (InterfaceC690730QwO) findReadyComponent(this, InterfaceC690730QwO.class)) != null) {
            interfaceC690730QwO.T8();
        }
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void B0() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto status: shootMode change to live origin: ");
        sb.append(getShortVideoContext().x2);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        getShortVideoContext().x2 = 27;
        this.N = getShortVideoContext().getEditReportModel().getContentType();
        getShortVideoContext().getEditReportModel().setContentType("live_photo");
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void F0() {
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "livephoto: reset record after prerecord stoped");
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1(this, this.R, null), 3, null);
        l0().getCameraController().LLJJL(C691760Qy3.LIZ(getShortVideoContext()));
        super.F0();
    }

    public final boolean V0() {
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) this.D.getValue(this, P1[1]);
        if (interfaceC688630Qt0 != null) {
            if (interfaceC688630Qt0.getCurrentEffect() != null || interfaceC688630Qt0.graySticker(interfaceC688630Qt0.De().LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC691210QxA
    public final boolean aa1() {
        T value = this.e.LIZJ.getValue();
        if (value != LivePhotoState.PHOTO_TAKING && value != LivePhotoState.AFTER_RECORDING && value != LivePhotoState.WAITING_PHOTO && value != LivePhotoState.RETRY_PHOTO_TAKING_FROM_WAITING && value != LivePhotoState.PHOTO_TAKING_NO_AFTER && value != LivePhotoState.INFINI_JUMP_NEXT && value != LivePhotoState.GO_NEXT_PAGE && !this.q) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.e.LIZJ.LIZ(this.P0);
        C0ROP.LIZIZ(l0().getEffectController(), this.V0);
        if (this.a.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 297));
        }
        this.x1 = null;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0QtD] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeLivePhotoComponent.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AwemeLivePhotoComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AwemeLivePhotoComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AwemeLivePhotoComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AwemeLivePhotoComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl5);
        P1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        L1 = new Object() { // from class: X.0QtD
        };
    }

    public final boolean c1() {
        Creation creation;
        boolean z = true;
        if (this.M) {
            this.M = false;
            C694900R7l c694900R7l = this.I;
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext != null) {
                creation = shortVideoContext.U6;
            } else {
                creation = null;
            }
            boolean zLIZIZ = C694900R7l.LIZIZ(creation);
            c694900R7l.getClass();
            if (!C694900R7l.LIZJ(true, zLIZIZ) || !U0(this.f11085O) || b1(this.f11085O)) {
                z = false;
            }
            this.I.getClass();
            C694900R7l.LIZLLL(z);
            return z;
        }
        if (this.P) {
            this.P = false;
            return true;
        }
        this.I.getClass();
        return C694900R7l.LIZ();
    }

    public final void d1() {
        if (vs()) {
            if (sF() || mE0() || this.P) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livephoto: switchLivePhoto :");
                sb.append(this.R);
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                this.G.LJI(Boolean.TRUE);
                this.R++;
                i51(false, false, false, true);
                this.Q = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent, X.InterfaceC691210QxA
    public void onFirstFrameEvent() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: onFirstFrameEvent reOpenLiveStatus:");
        sb.append(this.G.LIZLLL());
        sb.append(" isPreRecordStatus:");
        sb.append(jF());
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        this.n = false;
        if ((Intrinsics.areEqual(this.G.LIZLLL(), Boolean.TRUE) || jF()) && a1()) {
            return;
        }
        super.onFirstFrameEvent();
    }

    @Override // X.InterfaceC691210QxA
    public final boolean vs() {
        boolean z;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) findReadyComponent(this, InterfaceC689590QuY.class);
        if (interfaceC689590QuY != null) {
            String strP1 = interfaceC689590QuY.P1();
            FamiliarRecordPageUtil.LIZJ.getClass();
            String str = FamiliarRecordPageUtil.LIZLLL;
            boolean zAreEqual = Intrinsics.areEqual(strP1, str);
            if (interfaceC689590QuY.ck() || zAreEqual) {
                if ((Intrinsics.areEqual(str, interfaceC689590QuY.t8()) || zAreEqual) && C687710QrW.LIZ(getShortVideoContext())) {
                    return true;
                }
                return false;
            }
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null) {
            if (interfaceC687510QrC.d2() == CameraShootMode.SHOOT_MODE_PHOTO) {
                z = true;
            } else {
                z = false;
            }
            if (interfaceC687510QrC.Oc0(null) || z) {
                String uiTag = interfaceC687510QrC.d2().getUiTag();
                FamiliarRecordPageUtil.LIZJ.getClass();
                if ((Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, uiTag) || z) && C687710QrW.LIZ(getShortVideoContext())) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void z0() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: onCloseCamera blockAutoSwitchWithDelay:");
        sb.append(this.S);
        sb.append(", reOpenLiveStatus:");
        sb.append(this.G.LIZLLL());
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if ((this.S > 0 || Intrinsics.areEqual(this.G.LIZLLL(), Boolean.TRUE)) && a1()) {
            return;
        }
        super.z0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (RecordLivePhotoShootButtonStyleA.LIZ() || RecordLivePhotoShootButtonStyleB.LIZ()) {
            LivePhotoDurationHelper livePhotoDurationHelper = this.Z;
            livePhotoDurationHelper.getClass();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordDurationDiff, needRecordOnce value ");
            sb.append(livePhotoDurationHelper.LJFF);
            C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb));
            if (livePhotoDurationHelper.LJFF) {
                if (livePhotoDurationHelper.LIZ != null) {
                    int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - livePhotoDurationHelper.LIZIZ) - r0.intValue());
                    if (iCurrentTimeMillis >= 0 && iCurrentTimeMillis <= 500) {
                        int i = livePhotoDurationHelper.LJ;
                        int i2 = livePhotoDurationHelper.LIZLLL;
                        int i3 = (i * i2) + iCurrentTimeMillis;
                        int i4 = i2 + 1;
                        livePhotoDurationHelper.LIZLLL = i4;
                        livePhotoDurationHelper.LJ = i3 / i4;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("recordStartAnim realDuration: ");
                        sb2.append(System.currentTimeMillis() - livePhotoDurationHelper.LIZIZ);
                        sb2.append(", animDuration: ");
                        sb2.append(livePhotoDurationHelper.LIZ);
                        sb2.append(", recordCount: ");
                        sb2.append(livePhotoDurationHelper.LIZLLL);
                        sb2.append(", newDurationDiff: ");
                        sb2.append(iCurrentTimeMillis);
                        C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" === durationDiff ===: ");
                        sb3.append(livePhotoDurationHelper.LJ);
                        C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb3));
                        ((Keva) livePhotoDurationHelper.LIZJ.getValue()).storeInt("key_duration_diff_count", livePhotoDurationHelper.LIZLLL);
                        Keva keva = (Keva) livePhotoDurationHelper.LIZJ.getValue();
                        int i5 = livePhotoDurationHelper.LJ + 1;
                        livePhotoDurationHelper.LJ = i5;
                        keva.storeInt("key_duration_diff", i5);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("durationDiff is error, value is : ");
                        sb4.append(iCurrentTimeMillis);
                        C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb4));
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("needRecordOnce set value ");
                sb5.append(false);
                C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb5));
                livePhotoDurationHelper.LJFF = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        AbstractC684070Qle abstractC684070QleQ1;
        super.onCreate();
        if (T1 && a1()) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto onCreate forceStatus:");
            sb.append(T1);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            boolean z = false;
            T1 = false;
            if (sF() || mE0() || this.P) {
                z = true;
            }
            h11(z);
        }
        if (this.a.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 279));
        }
        whenReady(this, InterfaceC686840Qq7.class, new ALambdaS900S0100000_16(this, 290));
        if (RecordRatioUtils.LIZIZ(getShortVideoContext())) {
            if (this.a.LIZLLL(RecordRatioApiComponent.class)) {
                whenReadyOrThrowInternal(this.a, RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 280));
            }
            if (ToolsRecordFixSocialCameraChangePreview.LIZ() && a1() && this.a.LIZLLL(InterfaceC687510QrC.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 281));
            }
        } else {
            if (this.a.LIZLLL(InterfaceC689590QuY.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 282));
            }
            if (this.a.LIZLLL(InterfaceC687510QrC.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 283));
            }
        }
        whenReady(this, InterfaceC686500QpZ.class, new ALambdaS900S0100000_16(this, 292));
        whenReady(this, InterfaceC688860QtN.class, new ALambdaS900S0100000_16(this, 294));
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 296));
        if (this.a.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 284));
        }
        if (this.a.LIZLLL(InterfaceC683350QkU.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC683350QkU.class, new ALambdaS900S0100000_16(this, 285));
        }
        if (this.a.LIZLLL(C0R03.class)) {
            whenReadyOrThrowInternal(this.a, C0R03.class, new ALambdaS900S0100000_16(this, 286));
        }
        this.e.LJ.observe(this, new AObjectS286S0100000_16(this, 97));
        this.e.LIZJ.LIZIZ(this.P0);
        C0ROP.LIZ(l0().getEffectController(), this.V0);
        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) findReadyComponent(this, InterfaceC688720Qt9.class);
        if (interfaceC688720Qt9 != null && (abstractC684070QleQ1 = interfaceC688720Qt9.Q1()) != null) {
            this.W = abstractC684070QleQ1;
        }
        C690170QvU.LJFF(this.T, this.U).observe(this, new C690820QwX(new ALambdaS900S0100000_16(this, 288)));
        getCameraApiComponent().VX0().observe(this, new AObjectS286S0100000_16(this, 98));
        if (this.a.LIZLLL(RecordMusicRootComponent.class)) {
            whenReadyOrThrowInternal(this.a, RecordMusicRootComponent.class, new ALambdaS900S0100000_16(this, 287));
        }
        this.G.observe(this, new AObjectS286S0100000_16(this, 100));
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void N0(boolean z) {
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "livephoto stopRecordAndClearData");
        E0(new ALambdaS86S0110000_16(this, z, 7));
        this.q = false;
    }

    public static boolean U0(Effect effect) {
        ArrayList<String> arrayList;
        if (effect != null) {
            if (!C0RQX.LJIJ(effect)) {
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    arrayList = C304700zy.LIZ;
                    ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("livephoto_disable_effects", ArrayList.class, arrayList);
                    if (arrayList2 != null) {
                        arrayList = arrayList2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.liv448", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    arrayList = C304700zy.LIZ;
                }
                if (!arrayList.contains(effect.getEffectId())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean b1(Effect effect) {
        if (effect != null) {
            if (C0RQX.LJJIJLIJ(effect) || C0RQX.LJJIII(effect) || C0RQX.LJIL(effect) || C699860RQn.LJIILJJIL(effect.getSdkExtra(), "time_consuming_generate_prop_block_livephoto")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void D0(float f) {
        this.h = false;
        String strLJ = C701330RWe.LJ(getShortVideoContext());
        this.F.setVideoPath(strLJ);
        this.F.setRecordMp4(true);
        l0().getMediaController().startRecordMp4(strLJ, f, new ALambdaS893S0100000_9(this, 224));
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void E0(Function1<? super Integer, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (!this.o) {
            if (this.h) {
                return;
            }
            this.q = false;
            this.h = true;
            C705360Ret c705360Ret = (C705360Ret) getCameraApiComponent().Ep();
            c705360Ret.LJII();
            ScheduledExecutorService scheduledExecutorService = c705360Ret.LJJ;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            InterfaceC691920QyJ interfaceC691920QyJEp = getCameraApiComponent().Ep();
            C691880QyF c691880QyF = new C691880QyF();
            C705360Ret c705360Ret2 = (C705360Ret) interfaceC691920QyJEp;
            c705360Ret2.getClass();
            if (!c705360Ret2.LJIJ) {
                c705360Ret2.LJJIII = c691880QyF;
            }
            if (RecordLivePhotoOptimize.LIZ()) {
                IAudioController.DefaultImpls.enableAudioRecorder$default(l0().getAudioController(), false, null, 2, null);
            }
            super.E0(onDone);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new AwemeLivePhotoComponent$realStopPreRecordLivePhoto$1(onDone, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(boolean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L54
            X.0Qfw r1 = r4.D
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent.P1
            r2 = 1
            r0 = r3[r2]
            java.lang.Object r0 = r1.getValue(r4, r0)
            X.0Qt0 r0 = (X.InterfaceC688630Qt0) r0
            if (r0 == 0) goto L54
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getCurrentEffect()
            if (r0 == 0) goto L54
            X.0Qfw r1 = r4.D
            r0 = r3[r2]
            java.lang.Object r0 = r1.getValue(r4, r0)
            X.0Qt0 r0 = (X.InterfaceC688630Qt0) r0
            if (r0 == 0) goto L54
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r0.getCurrentEffect()
            if (r1 == 0) goto L54
            java.util.List r0 = r1.getTypes()
            if (r0 == 0) goto L54
            java.util.List r1 = r1.getTypes()
            java.lang.String r0 = "AR"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L54
        L3b:
            X.0QrG r0 = r4.getCameraApiComponent()
            X.0Rca r0 = r0.Of1()
            r0.enableDoubleClick(r5)
            java.lang.Class<X.0R03> r0 = X.C0R03.class
            X.0Ety r0 = r4.findReadyComponent(r4, r0)
            X.0R03 r0 = (X.C0R03) r0
            if (r0 == 0) goto L53
            r0.t5(r5)
        L53:
            return
        L54:
            X.0QrG r0 = r4.getCameraApiComponent()
            r0.Ah1(r5)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent.W0(boolean):void");
    }

    public final void h1(boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: before try clear cache blockAutoSwitchWithDelay:");
        sb.append(this.S);
        sb.append(", reOpenLiveStatus:");
        sb.append(this.G.LIZLLL());
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if ((this.S > 0 || Intrinsics.areEqual(this.G.LIZLLL(), Boolean.TRUE)) && a1()) {
            return;
        }
        C1G59.LJIILIIL(c1339120kqJ, "livephoto: try clear cache");
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new AwemeLivePhotoComponent$tryClearLivePhotoCache$1(this, z, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u0(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$gotoNextPage$1
            if (r0 == 0) goto L71
            r5 = r7
            com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$gotoNextPage$1 r5 = (com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$gotoNextPage$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L71
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L47
            if (r0 != r4) goto L77
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent r0 = (com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.livephoto.LivePhotoDurationHelper r3 = r0.Z
            r3.getClass()
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needRecordOnce set value "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LivePhotoDurationHelper"
            X.C1G59.LJIILJJIL(r2, r0, r1)
            r3.LJFF = r4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Class<X.0Qzs> r0 = X.InterfaceC692890Qzs.class
            X.0Ety r0 = r6.findReadyComponent(r6, r0)
            X.0Qzs r0 = (X.InterfaceC692890Qzs) r0
            if (r0 == 0) goto L57
            r0.iO()
        L57:
            X.0R8G r2 = r6.f11084J
            if (r2 == 0) goto L64
            kotlin.jvm.functions.Function2<? super X.0R8G, ? super java.lang.String, kotlin.Unit> r1 = r6.u1
            if (r1 == 0) goto L64
            java.lang.String r0 = r6.K
            r1.invoke(r2, r0)
        L64:
            r5.L$0 = r6
            r5.label = r4
            java.lang.Object r0 = super.u0(r5)
            if (r0 != r3) goto L6f
            return r3
        L6f:
            r0 = r6
            goto L26
        L71:
            com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$gotoNextPage$1 r5 = new com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$gotoNextPage$1
            r5.<init>(r6, r7)
            goto L12
        L77:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent.u0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC688730QtA
    public final void h11(boolean z) {
        long j;
        if (!a1()) {
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: forceChangeLivePhotoState turnOn:");
        sb.append(z);
        sb.append(", isOpenStatus:");
        sb.append(sF());
        sb.append(", isPreStartLivePhotoStatus:");
        sb.append(mE0());
        sb.append(", openWhenFirstFrame:");
        sb.append(this.P);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (z && (sF() || mE0() || this.P)) {
            this.S = SystemClock.uptimeMillis();
            QmiHandler.removeCallbacks2((Handler) this.f11086X.getValue(), (Runnable) this.f11087Y.getValue());
            Handler handler = (Handler) this.f11086X.getValue();
            Runnable runnable = (Runnable) this.f11087Y.getValue();
            if (mE0()) {
                j = 1200;
            } else {
                j = 500;
            }
            handler.postDelayed(runnable, j);
            return;
        }
        this.o = false;
        this.h = false;
        P0();
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final void A0(int i, boolean z) {
        if (!z) {
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
            if (interfaceC692890Qzs != null) {
                interfaceC692890Qzs.iO();
            }
            getCameraApiComponent().gR(new C704130Rcu(true, false, false));
            InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) findReadyComponent(this, InterfaceC690730QwO.class);
            if (interfaceC690730QwO != null) {
                InterfaceC685010QnA interfaceC685010QnACl0 = interfaceC690730QwO.Cl0();
                if (interfaceC685010QnACl0 != null) {
                    interfaceC685010QnACl0.Da(true);
                }
                if (C701330RWe.LJJLI(getShortVideoContext())) {
                    interfaceC690730QwO.R7(1000, true);
                } else {
                    interfaceC690730QwO.Pi(4);
                    interfaceC690730QwO.R7(1, true);
                }
                interfaceC690730QwO.Tv0(true);
                interfaceC690730QwO.gk(true);
            }
        }
        this.q = false;
        if (this.F.getEffect() == null && this.s == 0) {
            this.s = 2;
        }
        CreativeMonitorExperiment.LJII("live_photo_take_photo_done", new ALambdaS6S0111000_16(z, this, i, 1));
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    public final Object I0(boolean z, Continuation continuation) {
        boolean z2;
        C705310Reo c705310Reo;
        if (z) {
            B0();
        }
        InterfaceC691920QyJ interfaceC691920QyJEp = getCameraApiComponent().Ep();
        final int i = this.z.LJ;
        AbstractC691900QyH abstractC691900QyH = new AbstractC691900QyH(i) { // from class: X.0QyE
        };
        C705360Ret c705360Ret = (C705360Ret) interfaceC691920QyJEp;
        c705360Ret.getClass();
        if (!c705360Ret.LJIJ) {
            c705360Ret.LJJIII = abstractC691900QyH;
        }
        c705360Ret.LJIIZILJ.clearAllFramesAndFiles();
        InterfaceC691100Qwz interfaceC691100Qwz = (InterfaceC691100Qwz) findReadyComponent(this, InterfaceC691100Qwz.class);
        boolean z3 = false;
        if (interfaceC691100Qwz != null && interfaceC691100Qwz.WO()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            c705310Reo = new C705310Reo();
            VESize.Ratio ratioLIZ = C695600RAd.LIZ(this.a, true);
            if (ratioLIZ == VESize.Ratio.RATIO_1_1) {
                c705310Reo.LIZ(RecordRatioApiComponent.StrategyTag.ONE_TO_ONE);
            } else if (ratioLIZ == VESize.Ratio.RATIO_4_3) {
                c705310Reo.LIZ(RecordRatioApiComponent.StrategyTag.PHOTO);
            } else {
                c705310Reo.LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
            }
        } else {
            c705310Reo = null;
        }
        getCameraApiComponent().l0().getMediaController().LJJJJLI(new ALambdaS900S0100000_16(c705310Reo, 298));
        if (CreativePermissionManager.LIZLLL(60, AppContextManager.INSTANCE.getApplicationContext()) && RecordLivePhotoOptimize.LIZ() && !getShortVideoContext().isMuted()) {
            z3 = true;
        }
        IAudioController.DefaultImpls.enableAudioRecorder$default(l0().getAudioController(), z3, null, 2, null);
        getCameraApiComponent().fo(C1496380ovx.LIZ("bpea-creative_record_live_photo_audio"), z3);
        if (getShortVideoContext().b.q || l0().getMediaController().LJJJJZ()) {
            IMediaController.DefaultImpls.stopPrePlay$default(l0().getMediaController(), null, 1, null);
        }
        l0().getCameraController().LLJJL(CameraRecordMode.LIVE_PHOTO);
        Object objI0 = super.I0(z, continuation);
        if (objI0 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objI0;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0118  */
    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q0(java.lang.String r14, kotlin.coroutines.Continuation<? super java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent.Q0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1(String scene, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        AVPerformance.a.start("av_video_edit_first_frame", "takePhotoStart");
        this.q = true;
        getCameraApiComponent().gR(new C704130Rcu(false, false, false));
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null) {
            interfaceC692890Qzs.nP0();
        }
        this.l = scene;
        C691830QyA c691830QyA = this.b;
        this.g = c691830QyA.LJFF;
        if (!c691830QyA.LIZLLL) {
            T0();
            C691830QyA c691830QyA2 = this.b;
            if (c691830QyA2.LIZ >= c691830QyA2.LIZJ) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p = z2;
        }
        if (this.p) {
            C692010QyS c692010QyS = this.e;
            T value = c692010QyS.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            final LivePhotoState livePhotoState = (LivePhotoState) value;
            c692010QyS.LIZ(new AbstractC692230Qyo(livePhotoState) { // from class: X.0Qyk
                @Override // X.AbstractC692230Qyo
                public final LivePhotoState LIZ() {
                    if (C692090Qya.LIZ[this.LIZ.ordinal()] == 1) {
                        return LivePhotoState.PHOTO_TAKING_NO_AFTER;
                    }
                    return this.LIZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(livePhotoState);
                    Intrinsics.checkNotNullParameter(livePhotoState, "originState");
                }
            });
        } else {
            C692010QyS c692010QyS2 = this.e;
            T value2 = c692010QyS2.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            final LivePhotoState livePhotoState2 = (LivePhotoState) value2;
            c692010QyS2.LIZ(new AbstractC692230Qyo(livePhotoState2) { // from class: X.0Qyd
                @Override // X.AbstractC692230Qyo
                public final LivePhotoState LIZ() {
                    int i = C692020QyT.LIZ[this.LIZ.ordinal()];
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            return this.LIZ;
                        }
                        return LivePhotoState.END;
                    }
                    return LivePhotoState.PHOTO_TAKING;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(livePhotoState2);
                    Intrinsics.checkNotNullParameter(livePhotoState2, "originState");
                }
            });
        }
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) findReadyComponent(this, InterfaceC690730QwO.class);
        if (!this.p) {
            if (!RecordLivePhotoShootButtonStyleA.LIZ() && !RecordLivePhotoShootButtonStyleB.LIZ()) {
                if (interfaceC690730QwO != null) {
                    interfaceC690730QwO.R7(4, true);
                }
            } else {
                int i = 1000;
                int currentMotionPhotoDuration = this.z.LIZJ - (l0().getMediaController().getCurrentMotionPhotoDuration() / 1000);
                if (currentMotionPhotoDuration > 0) {
                    this.Z.getClass();
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getDurationDiff: ");
                    sb.append(r2.LJ - 100);
                    C1G59.LJIILJJIL(c1339120kqJ, "LivePhotoDurationHelper", StringBuilderCache.release(sb));
                    i = (r2.LJ - 100) + currentMotionPhotoDuration;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livephoto: animTime: ");
                    sb2.append(i);
                    sb2.append(", liveRecordingLeftDur: ");
                    sb2.append(currentMotionPhotoDuration);
                    C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb2));
                    this.Z.LIZ(Integer.valueOf(currentMotionPhotoDuration));
                } else {
                    this.Z.LIZ(null);
                }
                if (interfaceC690730QwO != null) {
                    interfaceC690730QwO.nh(i);
                    interfaceC690730QwO.R7(4, true);
                }
            }
        } else if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Tv0(false);
            interfaceC690730QwO.gk(false);
        }
        Function0<Unit> function0 = this.x1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0QyC] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0QyM] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0QyB] */
    public AwemeLivePhotoComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C691830QyA config) {
        super(diContainer, parentScene, config);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.z = config;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.A = c694510R5y;
        this.B = c694510R5y;
        this.C = C680170QfM.LIZIZ(this.a, RecordRatioApiComponent.class);
        ObjectContainer objectContainer = this.a;
        this.D = new C680530Qfw(objectContainer);
        C680170QfM.LIZIZ(objectContainer, InterfaceC689590QuY.class);
        this.E = C680170QfM.LIZIZ(this.a, InterfaceC687510QrC.class);
        LivePhotoModel livePhotoModelLJIIJJI = getShortVideoContext().LJIIJJI();
        Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI, "getLivePhotoModel(...)");
        this.F = livePhotoModelLJIIJJI;
        this.G = new C694510R5y<>();
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(ReportExperiment.MASK_REPORT));
        this.I = C694900R7l.LIZ;
        this.M = true;
        this.S = -1L;
        this.T = new MutableLiveData<>();
        this.U = new MutableLiveData<>();
        this.V = -1L;
        this.W = C684080Qlf.LIZ;
        this.f11086X = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 328));
        this.f11087Y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 325));
        this.Z = new LivePhotoDurationHelper();
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 326));
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 329));
        this.P0 = new AObjectS350S0200000_16(diContainer, this, 14);
        this.V0 = new IStickerRequestCallback() { // from class: X.0QyC
            @Override // com.ss.android.medialib.presenter.IStickerRequestCallback
            public final void onStickerRequested(long j, boolean z) {
                this.LIZ.h1(false);
            }
        };
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, diContainer, 37));
        this.g1 = C680170QfM.LIZ(this.a, FragmentActivity.class);
        final FragmentActivity activity = getActivity();
        this.C1 = new AbstractC692340Qyz(activity) { // from class: X.0QyM
            @Override // X.AbstractC692340Qyz
            public final void LIZJ() {
                Context context = this.LIZ;
                CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1152c9, ToolsLivePhotoName.LIZ()));
            }

            @Override // X.AbstractC692340Qyz
            public final boolean LIZIZ(C700680RTr request) {
                Intrinsics.checkNotNullParameter(request, "request");
                AwemeLivePhotoComponent awemeLivePhotoComponent = this.LJFF;
                Effect effect = request.LIZ;
                awemeLivePhotoComponent.getClass();
                if (AwemeLivePhotoComponent.U0(effect)) {
                    AwemeLivePhotoComponent awemeLivePhotoComponent2 = this.LJFF;
                    Effect effect2 = request.LIZ;
                    awemeLivePhotoComponent2.getClass();
                    if (!AwemeLivePhotoComponent.b1(effect2)) {
                        return false;
                    }
                }
                if (this.LJFF.sF()) {
                    return true;
                }
                return false;
            }
        };
        this.H1 = new C0RSA() { // from class: X.0QyB
            @Override // X.C0RSA
            public final void LIZ(C700320RSh session) {
                Intrinsics.checkNotNullParameter(session, "session");
                this.LIZ.f11085O = null;
            }

            @Override // X.C0RSA
            public final void LIZIZ(C700330RSi session) {
                Intrinsics.checkNotNullParameter(session, "session");
                this.LIZ.f11085O = session.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent, X.InterfaceC691210QxA
    public final void i51(boolean z, boolean z2, boolean z3, boolean z4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CameraShootMode cameraShootModeD2;
        C695360R9f c695360R9fRK0;
        String string;
        int i = 0;
        if (U0(this.f11085O) && !b1(this.f11085O)) {
            if (!z) {
                this.L = z4;
            } else {
                this.L = false;
            }
            super.i51(z, z2, z3, z4);
            if (z2) {
                if (UnifiedPromptTextUI.LIZ()) {
                    if (((View) this.L0.getValue()).getParent() == null) {
                        C703930Rca c703930RcaOf1 = getCameraApiComponent().Of1();
                        View view = (View) this.L0.getValue();
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        layoutParams.bottomMargin = (int) UIUtils.dip2Px(C2274291DtI.LJFF(this), 10.0f);
                        C694950R7q.LIZ(c703930RcaOf1, view, layoutParams);
                    }
                    C1369600ldT c1369600ldT = (C1369600ldT) this.L0.getValue();
                    if (z) {
                        string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1152cb, ToolsLivePhotoName.LIZ());
                    } else {
                        string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1152c2, ToolsLivePhotoName.LIZ());
                    }
                    c1369600ldT.LIZ(string, null);
                } else {
                    if (X0().getParent() == null) {
                        C703930Rca c703930RcaOf12 = getCameraApiComponent().Of1();
                        C681040Qgl c681040QglX0 = X0();
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 49;
                        layoutParams2.topMargin = (int) (C706770RhA.LJI(getActivity()) * 0.2f);
                        C694950R7q.LIZ(c703930RcaOf12, c681040QglX0, layoutParams2);
                    }
                    ViewGroup.LayoutParams layoutParams3 = X0().getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.E.getValue(this, P1[3]);
                        if (interfaceC687510QrC != null) {
                            cameraShootModeD2 = interfaceC687510QrC.d2();
                        } else {
                            cameraShootModeD2 = null;
                        }
                        if (cameraShootModeD2 == CameraShootMode.SHOOT_MODE_PHOTO_M) {
                            RecordRatioApiComponent recordRatioApiComponentZ0 = Z0();
                            if (recordRatioApiComponentZ0 != null && (c695360R9fRK0 = recordRatioApiComponentZ0.RK0()) != null) {
                                i = c695360R9fRK0.LIZ;
                            }
                            marginLayoutParams.topMargin = ((int) (C706770RhA.LJI(getActivity()) * 0.2f)) + i;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(X0(), marginLayoutParams);
                        } else {
                            marginLayoutParams.topMargin = (int) (C706770RhA.LJI(getActivity()) * 0.2f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(X0(), marginLayoutParams);
                        }
                    }
                    C681040Qgl c681040QglX02 = X0();
                    c681040QglX02.b = z;
                    c681040QglX02.f.invoke(null);
                }
            }
            if (!z && z3 && getShortVideoContext().x2 == 27) {
                getShortVideoContext().x2 = 2;
                return;
            }
            return;
        }
        if (!z4) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C2274291DtI.LJFF(this).getString(R.string.__res_0x7f1152ca, ToolsLivePhotoName.LIZ()));
        }
    }
}
