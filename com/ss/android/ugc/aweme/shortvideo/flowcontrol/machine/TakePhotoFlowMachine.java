package com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine;

import X.C08VT;
import X.C0R23;
import X.C0R43;
import X.C0R45;
import X.C0R46;
import X.C0R49;
import X.C0R4A;
import X.C0R4D;
import X.C0R4I;
import X.C0R4O;
import X.C0R4S;
import X.C0R4W;
import X.C1339120kqJ;
import X.C680160QfL;
import X.C680170QfM;
import X.C694010R4a;
import X.C694030R4c;
import X.InterfaceC686860Qq9;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import X.InterfaceC690810QwW;
import X.InterfaceC690940Qwj;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.photo.jump.PhotoJumper;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCamera;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.TakePhotoFlowMachine;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS145S1200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TakePhotoFlowMachine extends C0R46 {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12478m;
    public final C680160QfL n;
    public final Lazy o;
    public long p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C0R43 f12479t;

    @Override // X.C0R46
    public final void LJII() {
        super.LJII();
        this.a.LIZIZ = C0R4A.LIZ;
    }

    public final RecordRatioApiComponent LJIIZILJ() {
        return (RecordRatioApiComponent) this.f12478m.getValue(this, u[4]);
    }

    @Override // X.C0R46, X.C0R44
    public final void LIZ() {
        LJFF().x2.LIZ(this.f12479t);
        LJFF().x2.observe((LifecycleOwner) this.o.getValue(), this.f12479t);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TakePhotoFlowMachine.class, "shootModeManagerApi", "getShootModeManagerApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TakePhotoFlowMachine.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TakePhotoFlowMachine.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TakePhotoFlowMachine.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TakePhotoFlowMachine.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TakePhotoFlowMachine.class, "recordToolBarRootApi", "getRecordToolBarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0R46
    public final C0R4D LJIIIZ(C0R4S event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C0R4A.LIZ;
    }

    @Override // X.C0R46
    public final C0R4D LJIIJ(C0R4W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJ(event, LiveAudienceAvatarConfig.DEFAULT);
        return C0R49.LIZ;
    }

    @Override // X.C0R46
    public final C0R4D LJIILJJIL(C694030R4c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.LIZIZ instanceof C0R4A) {
            String str = LJFF().S;
            AwemeRecordControlComponent awemeRecordControlComponentLJFF = LJFF();
            awemeRecordControlComponentLJFF.getClass();
            awemeRecordControlComponentLJFF.S = "general";
            LJIJ(event, str);
            return C0R49.LIZ;
        }
        return null;
    }

    @Override // X.C0R46
    public final C0R4D LJIIJJI(C694010R4a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((LifecycleOwner) this.o.getValue()).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoFlowMachine", "activity state forbid in proceedEndLongPress");
            return C0R4A.LIZ;
        }
        if (this.a.LIZIZ instanceof C0R4A) {
            String str = LJFF().S;
            AwemeRecordControlComponent awemeRecordControlComponentLJFF = LJFF();
            awemeRecordControlComponentLJFF.getClass();
            awemeRecordControlComponentLJFF.S = "general";
            LJIJ(event, str);
            return C0R49.LIZ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJ(InterfaceC690810QwW interfaceC690810QwW, String str) {
        InterfaceC690730QwO interfaceC690730QwOLJ;
        C0R4O c0r4oWt;
        ALambdaS145S1200000_16 aLambdaS145S1200000_16 = new ALambdaS145S1200000_16(this, interfaceC690810QwW, str, 0);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitForStopRecord, isRecording: ");
        sb.append(LJFF().y1.getValue());
        ToolsLogUtil.i(c1339120kqJ, "TakePhotoFlowMachine", StringBuilderCache.release(sb));
        if (!((Boolean) LJFF().y1.getValue()).booleanValue()) {
            aLambdaS145S1200000_16.invoke();
        } else {
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(aLambdaS145S1200000_16, (Function0<Unit>) 487);
            if (!C0R4I.LIZIZ) {
                aLambdaS847S0100000_16.invoke();
            } else {
                C0R4I.LIZ = aLambdaS847S0100000_16;
            }
        }
        if (LJ() != null && this.a.LIZLLL && (interfaceC690730QwOLJ = LJ()) != null && (c0r4oWt = interfaceC690730QwOLJ.Wt()) != null) {
            c0r4oWt.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0R43] */
    public TakePhotoFlowMachine(C0R45 context, ObjectContainer diContainer) {
        super(context, diContainer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.i = C680170QfM.LIZIZ(this.b, InterfaceC687510QrC.class);
        this.j = C680170QfM.LIZIZ(this.b, InterfaceC688630Qt0.class);
        this.k = C680170QfM.LIZIZ(this.b, InterfaceC690940Qwj.class);
        this.l = C680170QfM.LIZIZ(this.b, C0R23.class);
        this.f12478m = C680170QfM.LIZIZ(this.b, RecordRatioApiComponent.class);
        this.n = C680170QfM.LIZIZ(this.b, InterfaceC686860Qq9.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(diContainer, this, 45));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, diContainer, 46));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 486));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, diContainer, 44));
        this.f12479t = new C08VT() { // from class: X.0R43
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean z;
                boolean zAreEqual;
                FlowConfig flowConfig;
                FlowCamera flowCamera;
                FlowControl nextFlowControl;
                InterfaceC686860Qq9 interfaceC686860Qq9;
                InterfaceC692730Qzc interfaceC692730QzcUQ;
                C693820R3h c693820R3h = (C693820R3h) obj;
                if (!this.a.LJI().LJJIJIIJI()) {
                    IPM.LIZ.LJFF("tool_perf_start_record", "click_record", null, null, null, new ALambdaS900S0100000_16(this.a, 486));
                    CameraVBoost.LIZ();
                    if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                        TakePhotoFlowMachine takePhotoFlowMachine = this.a;
                        try {
                            if (Build.VERSION.SDK_INT >= 26) {
                                ((Vibrator) takePhotoFlowMachine.r.getValue()).vibrate(VibrationEffect.createOneShot(35L, -1));
                            } else {
                                ((Vibrator) takePhotoFlowMachine.r.getValue()).vibrate(35L);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.flowcontrol.machine.TakePhotoFlowMachine$takePhotoObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    TakePhotoFlowMachine takePhotoFlowMachine2 = this.a;
                    String str = c693820R3h.LIZ;
                    boolean z2 = c693820R3h.LIZIZ;
                    if (!((LifecycleOwner) takePhotoFlowMachine2.o.getValue()).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoFlowMachine", "activity state forbid");
                        return;
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildTakePhotoProcess, scene: ");
                    sb.append(str);
                    ToolsLogUtil.i(c1339120kqJ, "TakePhotoFlowMachine", StringBuilderCache.release(sb));
                    C680160QfL c680160QfL = takePhotoFlowMachine2.n;
                    KProperty<?>[] kPropertyArr = TakePhotoFlowMachine.u;
                    InterfaceC686860Qq9 interfaceC686860Qq92 = (InterfaceC686860Qq9) c680160QfL.getValue(takePhotoFlowMachine2, kPropertyArr[5]);
                    boolean z3 = false;
                    if (interfaceC686860Qq92 != null && interfaceC686860Qq92.oC0() && (interfaceC686860Qq9 = (InterfaceC686860Qq9) takePhotoFlowMachine2.n.getValue(takePhotoFlowMachine2, kPropertyArr[5])) != null && (interfaceC692730QzcUQ = interfaceC686860Qq9.UQ()) != null) {
                        interfaceC692730QzcUQ.LIZ(new ALambdaS900S0100000_16(takePhotoFlowMachine2, 485));
                    }
                    AVPerformance.a.start("av_video_edit_first_frame", "takePhotoStart");
                    takePhotoFlowMachine2.p = System.currentTimeMillis();
                    InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) takePhotoFlowMachine2.j.getValue(takePhotoFlowMachine2, kPropertyArr[1]);
                    if (interfaceC688630Qt0 != null && (interfaceC688630Qt0.getCurrentEffect() != null || interfaceC688630Qt0.graySticker(interfaceC688630Qt0.De().LIZ()))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Creation creation = takePhotoFlowMachine2.LJI().U6;
                    if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null) {
                        zAreEqual = Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    ShortVideoContext shortVideoContextLJI = takePhotoFlowMachine2.LJI();
                    if (shortVideoContextLJI != null) {
                        C0RE4.LJJI(shortVideoContextLJI);
                        if (!zAreEqual) {
                            z3 = true;
                        }
                    }
                    if (RecordRatioUtils.LIZIZ(takePhotoFlowMachine2.LJI()) && takePhotoFlowMachine2.LJIIZILJ() != null) {
                        if (z3) {
                            PhotoJumper photoJumper = (PhotoJumper) takePhotoFlowMachine2.s.getValue();
                            long j = takePhotoFlowMachine2.p;
                            RecordRatioApiComponent recordRatioApiComponentLJIIZILJ = takePhotoFlowMachine2.LJIIZILJ();
                            Intrinsics.checkNotNull(recordRatioApiComponentLJIIZILJ);
                            photoJumper.LIZIZ("NORMAL_PHOTO_NET", j, str, z, z2, Float.valueOf(recordRatioApiComponentLJIIZILJ.Au()));
                            return;
                        }
                        Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> function6 = takePhotoFlowMachine2.a.LJ;
                        if (function6 != null) {
                            Boolean bool = Boolean.TRUE;
                            RecordRatioApiComponent recordRatioApiComponentLJIIZILJ2 = takePhotoFlowMachine2.LJIIZILJ();
                            Intrinsics.checkNotNull(recordRatioApiComponentLJIIZILJ2);
                            function6.invoke(bool, str, Float.valueOf(recordRatioApiComponentLJIIZILJ2.Au()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(takePhotoFlowMachine2.LJI().N6));
                            return;
                        }
                        return;
                    }
                    if (z3) {
                        ((PhotoJumper) takePhotoFlowMachine2.s.getValue()).LIZIZ("NORMAL_PHOTO_NET", takePhotoFlowMachine2.p, str, z, z2, null);
                        return;
                    }
                    Function6<? super Boolean, ? super String, ? super Float, ? super Boolean, ? super Boolean, ? super Integer, Unit> function62 = takePhotoFlowMachine2.a.LJ;
                    if (function62 != null) {
                        function62.invoke(Boolean.FALSE, str, Float.valueOf(1.0f), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(takePhotoFlowMachine2.LJI().N6));
                    }
                }
            }
        };
    }
}
