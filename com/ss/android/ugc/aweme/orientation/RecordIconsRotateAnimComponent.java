package com.ss.android.ugc.aweme.orientation;

import X.C1339120kqJ;
import X.C1761540vpd;
import X.C19865312hE;
import X.C1A1R;
import X.C1A1S;
import X.C1A1W;
import X.C2274291DtI;
import X.C2276761DxH;
import X.C680150QfK;
import X.C680170QfM;
import X.C682140QiX;
import X.C689040Qtf;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686370QpM;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC691590Qxm;
import X.InterfaceC692890Qzs;
import Y.AObjectS292S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Property;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.property.AdaptMotoFoldScreen;
import com.ss.android.ugc.aweme.property.AdaptXiaomiFlipScreen;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS113S0110000_49;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RecordIconsRotateAnimComponent extends LogicComponent<InterfaceC686370QpM> implements InterfaceC686370QpM, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public AnimatorSet b;
    public final Lazy c;
    public C2276761DxH d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C689040Qtf<Boolean> f11482m;
    public final C680150QfK n;
    public InterfaceC688630Qt0 o;
    public final C680150QfK p;
    public final Lazy q;

    @ABKey("record_support_landscape_enable")
    /* loaded from: classes9.dex */
    public static final class RecordSupportLandscapeEnable {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(249));
    }

    @ABKey("record_support_landscape_in_sticker_enable")
    /* loaded from: classes44.dex */
    public static final class RecordSupportLandscapeInStickerEnable {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(427));
    }

    @ABKey("record_support_landscape_record_enable")
    /* loaded from: classes44.dex */
    public static final class RecordSupportLandscapeRecordEnable {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(428));
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.n.getValue(this, r[0]);
    }

    public final C1A1S t0() {
        return (C1A1S) this.e.getValue();
    }

    public static boolean s0() {
        if (((Boolean) AdaptMotoFoldScreen.LIZ.getValue()).booleanValue() && C19865312hE.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0().LIZIZ();
        getShortVideoContext().O6 = -1;
        getShortVideoContext().N6 = -1;
        C1761540vpd.LIZ = -1;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (u0()) {
            return;
        }
        t0().LIZIZ();
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            C2276761DxH c2276761DxH = this.d;
            if (c2276761DxH != null) {
                TimonTransmit.android_animation_Animator_removeListener(animatorSet, c2276761DxH);
            }
            animatorSet.resume();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (u0()) {
            return;
        }
        t0().LIZ();
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            C2276761DxH c2276761DxH = this.d;
            if (c2276761DxH != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet, c2276761DxH);
            }
            animatorSet.resume();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordIconsRotateAnimComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordIconsRotateAnimComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean u0() {
        boolean zAreEqual;
        boolean z;
        C689040Qtf<Boolean> c689040Qtf = this.f11482m;
        if (c689040Qtf != null) {
            zAreEqual = Intrinsics.areEqual(c689040Qtf.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean zLJLLLL = getShortVideoContext().LJLLLL();
        InterfaceC688630Qt0 interfaceC688630Qt0 = this.o;
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.getCurrentEffect() != null && !((Boolean) RecordSupportLandscapeInStickerEnable.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordIconsRotateAnimApiComponent -> stickerChosenShouldReset: ");
        sb.append(z);
        sb.append(", hasRecordSegment: ");
        sb.append(zAreEqual);
        sb.append(", isSupportDuetModule: ");
        sb.append(zLJLLLL);
        sb.append(", ");
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        if (!z && !zAreEqual && !zLJLLLL) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            if (this.a.LJIILJJIL(RecordDockBarSlotComponent.class) == null) {
                if (this.a.LJIILJJIL(RecordToolbarRootComponent.class) == null) {
                    if (this.a.LJIILJJIL(InterfaceC688630Qt0.class) == null) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
                        z0(this, null, null, null, null, 2);
                        return;
                    } else {
                        if (!this.a.LIZLLL(InterfaceC688630Qt0.class)) {
                            return;
                        }
                        whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS271S0300000_49(this, (RecordToolbarRootComponent) null, (RecordDockBarSlotComponent) null, 14));
                        return;
                    }
                }
                if (!this.a.LIZLLL(RecordToolbarRootComponent.class)) {
                    return;
                }
                whenReadyOrThrowInternal(this.a, RecordToolbarRootComponent.class, new ALambdaS521S0200000_49(this, (RecordDockBarSlotComponent) null, 40));
                return;
            }
            if (!this.a.LIZLLL(RecordDockBarSlotComponent.class)) {
                return;
            }
            whenReadyOrThrowInternal(this.a, RecordDockBarSlotComponent.class, new ALambdaS933S0100000_49(this, 223));
            return;
        }
        if (this.a.LJIILJJIL(C682140QiX.class) == null) {
            if (this.a.LJIILJJIL(RecordToolbarRootComponent.class) == null) {
                if (this.a.LJIILJJIL(InterfaceC688630Qt0.class) == null) {
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
                    z0(this, null, null, null, null, 8);
                    return;
                } else {
                    if (!this.a.LIZLLL(InterfaceC688630Qt0.class)) {
                        return;
                    }
                    whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS271S0300000_49(this, (C682140QiX) null, (RecordToolbarRootComponent) null, 15));
                    return;
                }
            }
            if (!this.a.LIZLLL(RecordToolbarRootComponent.class)) {
                return;
            }
            whenReadyOrThrowInternal(this.a, RecordToolbarRootComponent.class, new ALambdaS521S0200000_49(this, (C682140QiX) null, 41));
            return;
        }
        if (!this.a.LIZLLL(C682140QiX.class)) {
            return;
        }
        whenReadyOrThrowInternal(this.a, C682140QiX.class, new ALambdaS933S0100000_49(this, 224));
    }

    public final void A0(int i) {
        getShortVideoContext().N6 = i;
        C1761540vpd.LIZ = i;
        int i2 = this.j;
        int i3 = this.k;
        if (i2 != i3) {
            this.j = i3;
        }
        this.k = i;
        B0(this.j, i);
    }

    public RecordIconsRotateAnimComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(785));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(14));
        this.h = -1;
        this.i = -1;
        this.n = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 196));
    }

    public final void B0(int i, int i2) {
        if (i == 0) {
            if (i2 == 270) {
                i2 = -90;
            }
        } else if (i == 270 && i2 == 0) {
            i = -90;
        }
        if (i != i2 && !this.f) {
            this.h = i2;
            this.g = false;
            AnimatorSet animatorSet = this.b;
            if (animatorSet != null) {
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                if (childAnimations != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Animator> it = childAnimations.iterator();
                    while (it.hasNext()) {
                        Animator next = it.next();
                        if (next instanceof ObjectAnimator) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ObjectAnimator objectAnimator = (ObjectAnimator) it2.next();
                        float f = -i;
                        float f2 = -i2;
                        objectAnimator.setFloatValues(f, f2);
                        Object target = objectAnimator.getTarget();
                        if (target != null && (target instanceof View) && ((View) target).getTag(R.id._0ts_res_0x7f0aae93) == OptimizedRecordToolbarLocalPosition.REVERSE_POSITION) {
                            ((View) target).setTag(R.id._0tr_res_0x7f0aae92, new Pair(Float.valueOf(f), Float.valueOf(f2)));
                        }
                    }
                }
                MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF(this), 0L, new ALambdaS880S0100000_49(animatorSet, 197));
                return;
            }
            return;
        }
        if (this.f) {
            this.i = i2;
            this.g = true;
        }
    }

    public final void x0(List<View> list, boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordIconsRotateAnimApiComponent -> notifyAnim: retakeModeFromDraft:");
        sb.append(z);
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        for (View view : list) {
            if (!((List) this.c.getValue()).contains(view)) {
                ((List) this.c.getValue()).add(view);
                view.setTag(R.id._0tr_res_0x7f0aae92, new Pair(Float.valueOf(-1.0f), Float.valueOf(-1.0f)));
                AnimatorSet animatorSet = this.b;
                if (animatorSet != null) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, 0.0f, 0.0f));
                }
                int i = this.h;
                if (i != -1) {
                    view.setRotation(-i);
                } else if (z) {
                    view.setRotation(-getShortVideoContext().N6);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.1DxH] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.1A1V] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1DxF] */
    public static void z0(final RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, InterfaceC688630Qt0 interfaceC688630Qt0, C682140QiX c682140QiX, RecordToolbarRootComponent recordToolbarRootComponent, RecordDockBarSlotComponent recordDockBarSlotComponent, int i) {
        boolean z;
        boolean z2;
        C694510R5y c694510R5yUh;
        if ((i & 2) != 0) {
            c682140QiX = null;
        }
        if ((i & 8) != 0) {
            recordDockBarSlotComponent = null;
        }
        recordIconsRotateAnimComponent.getClass();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        ToolsLogUtil.i(c1339120kqJ, "RecordIconsRotateAnimApiComponent -> initOrientation");
        C1A1S c1a1sT0 = recordIconsRotateAnimComponent.t0();
        final Context applicationContext = C2274291DtI.LJFF(recordIconsRotateAnimComponent).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final ?? r1 = new C1A1W() { // from class: X.1DxF
            @Override // X.C1A1W
            public final void LIZ(int i2) {
                C1A1V c1a1v;
                Boolean bool;
                boolean zBooleanValue;
                if (((Boolean) AdaptXiaomiFlipScreen.LIZ.getValue()).booleanValue() && (c1a1v = this.LIZ.t0().LIZ) != null && (bool = c1a1v.LJI) != null && bool.booleanValue() && C19865312hE.LJ()) {
                    Boolean bool2 = C19865312hE.LIZ;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        try {
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.RomUtilKt", "isXiaomiFlipDevice", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (!(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.util.MiuiMultiDisplayTypeInfo").getMethod("isFlipDevice", new Class[0]), null, new Object[0]) instanceof Boolean)) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                        C19865312hE.LIZ = Boolean.valueOf(zBooleanValue);
                    }
                    if (zBooleanValue && i2 == 180) {
                        i2 = 0;
                    }
                }
                this.LIZ.getClass();
                if (RecordIconsRotateAnimComponent.s0() && (i2 == 0 || i2 == 180)) {
                    C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RecordIconsRotateAnimApiComponent -> handleDeviceRotation degree: ");
                    sb.append(i2);
                    ToolsLogUtil.i(c1339120kqJ2, StringBuilderCache.release(sb));
                    ((ICameraController) this.LIZ.q.getValue()).LJFF(i2);
                }
                RecordIconsRotateAnimComponent recordIconsRotateAnimComponent2 = this.LIZ;
                recordIconsRotateAnimComponent2.l = i2;
                C689040Qtf<Boolean> c689040Qtf = recordIconsRotateAnimComponent2.f11482m;
                if (c689040Qtf == null || !Intrinsics.areEqual(c689040Qtf.getValue(), Boolean.TRUE)) {
                    C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RecordIconsRotateAnimApiComponent -> deviceDegreeForStatistic: ");
                    sb2.append(i2);
                    ToolsLogUtil.i(c1339120kqJ3, StringBuilderCache.release(sb2));
                    this.LIZ.getShortVideoContext().O6 = i2;
                }
                if (((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeRecordEnable.LIZ.getValue()).booleanValue() && !this.LIZ.u0()) {
                    this.LIZ.getClass();
                    if (!RecordIconsRotateAnimComponent.s0()) {
                        this.LIZ.A0(i2);
                    }
                }
            }
        };
        c1a1sT0.getClass();
        if (c1a1sT0.LIZ == null) {
            c1a1sT0.LIZ = new C1A1R(applicationContext) { // from class: X.1A1V
                public int LJIIIZ = -1;

                @Override // X.C1A1R
                public final void LIZIZ(float f, int i2) {
                    if (Math.abs(f) > 8.0f) {
                        return;
                    }
                    int i3 = 0;
                    if (i2 < 315 && i2 >= 45) {
                        i3 = i2 < 135 ? 90 : i2 < 225 ? 180 : 270;
                    }
                    int i4 = i3 - i2;
                    if ((Math.abs(i4) < 30.0f || Math.abs(i4) > 315) && this.LJIIIZ != i3) {
                        this.LJIIIZ = i3;
                        r1.LIZ(i3);
                    }
                }
            };
        }
        recordIconsRotateAnimComponent.t0().LIZ();
        if (recordIconsRotateAnimComponent.a.LIZLLL(InterfaceC692890Qzs.class)) {
            recordIconsRotateAnimComponent.whenReadyOrThrowInternal(recordIconsRotateAnimComponent.a, InterfaceC692890Qzs.class, new ALambdaS521S0200000_49(recordIconsRotateAnimComponent, interfaceC688630Qt0, 39));
        }
        if (((Boolean) RecordSupportLandscapeRecordEnable.LIZ.getValue()).booleanValue() && !s0()) {
            boolean z3 = true;
            if (recordIconsRotateAnimComponent.getShortVideoContext().b.k && recordIconsRotateAnimComponent.getShortVideoContext().u1) {
                z = true;
            } else {
                z = false;
            }
            if ((recordIconsRotateAnimComponent.getShortVideoContext().x2 == 8 || recordIconsRotateAnimComponent.getShortVideoContext().x2 == 10 || recordIconsRotateAnimComponent.getShortVideoContext().x2 == 11 || recordIconsRotateAnimComponent.getShortVideoContext().x2 == 14) && recordIconsRotateAnimComponent.getShortVideoContext().u1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                z3 = false;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordIconsRotateAnimApiComponent -> initAnimation: restore from draft isRetakeFromDraft: ");
                sb.append(z);
                sb.append(", isCombineShootFromDraft: ");
                sb.append(z2);
                ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
                int i2 = recordIconsRotateAnimComponent.getShortVideoContext().N6;
                C1761540vpd.LIZ = i2;
                recordIconsRotateAnimComponent.k = i2;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            recordIconsRotateAnimComponent.b = animatorSet;
            recordIconsRotateAnimComponent.d = new Animator.AnimatorListener() { // from class: X.1DxH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.f = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RecordIconsRotateAnimComponent recordIconsRotateAnimComponent2 = this.a;
                    recordIconsRotateAnimComponent2.f = false;
                    if (recordIconsRotateAnimComponent2.g) {
                        recordIconsRotateAnimComponent2.B0(recordIconsRotateAnimComponent2.h, recordIconsRotateAnimComponent2.i);
                    }
                }
            };
            if (interfaceC688630Qt0 != null) {
                interfaceC688630Qt0.provideRotateViews(new ALambdaS113S0110000_49(recordIconsRotateAnimComponent, z3, 0));
            }
            if (c682140QiX != null) {
                c682140QiX.provideRotateViews(new ALambdaS113S0110000_49(recordIconsRotateAnimComponent, z3, 1));
            }
            if (recordDockBarSlotComponent != null) {
                recordDockBarSlotComponent.provideRotateViews(new ALambdaS113S0110000_49(recordIconsRotateAnimComponent, z3, 2));
            }
            if (recordToolbarRootComponent != null) {
                recordToolbarRootComponent.provideRotateViews(new ALambdaS113S0110000_49(recordIconsRotateAnimComponent, z3, 3));
            }
            if (recordIconsRotateAnimComponent.a.LIZLLL(InterfaceC691590Qxm.class)) {
                recordIconsRotateAnimComponent.whenReadyOrThrowInternal(recordIconsRotateAnimComponent.a, InterfaceC691590Qxm.class, new ALambdaS900S0100000_16(recordIconsRotateAnimComponent, 313));
            }
            if (interfaceC688630Qt0 != null && (c694510R5yUh = interfaceC688630Qt0.uh()) != null) {
                c694510R5yUh.observe(recordIconsRotateAnimComponent, new AObjectS292S0100000_49(recordIconsRotateAnimComponent, 1));
            }
            if (s0()) {
                C2274291DtI.LJ(recordIconsRotateAnimComponent).registerComponentCallbacks(new ComponentCallbacks() { // from class: X.1DxE
                    @Override // android.content.ComponentCallbacks
                    public final void onLowMemory() {
                    }

                    @Override // android.content.ComponentCallbacks
                    public final void onConfigurationChanged(Configuration newConfig) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("RecordIconsRotateAnimApiComponent -> onConfigurationChanged, orientation: ");
                        sb2.append(newConfig.orientation);
                        ToolsLogUtil.i(c1339120kqJ2, StringBuilderCache.release(sb2));
                        if (newConfig.orientation == 2) {
                            this.a.getShortVideoContext().N6 = -1;
                            C1761540vpd.LIZ = -1;
                        }
                    }
                });
            }
            recordIconsRotateAnimComponent.o = interfaceC688630Qt0;
        }
    }
}
