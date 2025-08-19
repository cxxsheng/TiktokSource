package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C089500Fe;
import X.C0R0Z;
import X.C0R17;
import X.C0R1H;
import X.C0R1K;
import X.C0RLL;
import X.C1386110m46;
import X.C1386130m48;
import X.C2004707mU;
import X.C2004807mV;
import X.C2268221DjV;
import X.C423810Gcq;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683990QlW;
import X.C692300Qyv;
import X.C693630R2o;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import X.InterfaceC1386200m4F;
import X.InterfaceC680210QfQ;
import X.InterfaceC684040Qlb;
import X.InterfaceC684340Qm5;
import X.InterfaceC684570QmS;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC692980R0b;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.base.ScanBEFViewComponent;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import defpackage.ScanUiHintStyleExp;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS76S0200100_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public final class ScanShootScene extends Scene implements InterfaceC680210QfQ, BaseJediView {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12527t;
    public final ObjectContainer a;
    public View b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12528m;
    public final Lazy n;
    public InterfaceC1386040m3z o;
    public final Lazy p;
    public final int q;
    public boolean r;
    public int s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.r = false;
    }

    public final View LLJJIJIIJIL() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shootIcon");
        return null;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, f12527t[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i3() {
        Boolean boolValueOf;
        C692300Qyv c692300QyvSO;
        C683990QlW c683990QlW;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C680160QfL c680160QfL = this.k;
        KProperty<?>[] kPropertyArr = f12527t;
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) c680160QfL.getValue(this, kPropertyArr[8]);
        if (interfaceC684040Qlb != null && (c692300QyvSO = interfaceC684040Qlb.SO()) != null && (c683990QlW = (C683990QlW) c692300QyvSO.getValue()) != null) {
            boolValueOf = Boolean.valueOf(c683990QlW.LIZ);
        } else {
            boolValueOf = null;
        }
        C0R0Z c0r0zLJLLJ = C2268221DjV.LIZ().LJLLJ();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ShortVideoContext shortVideoContext = getShortVideoContext();
        Object objLJII = this.a.LJII(null, LifecycleOwner.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        String str = getShortVideoContext().F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        c0r0zLJLLJ.LIZ((FragmentActivity) activity, shortVideoContext, (LifecycleOwner) objLJII, str, ((C0R1H) this.d.getValue(this, kPropertyArr[1])).l0().getMediaController(), new ALambdaS76S0200100_16(this, jCurrentTimeMillis, boolValueOf, 1));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanShootScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanShootScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanShootScene.class, "qrIntermediateComponent", "getQrIntermediateComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/qrcode/ScanQRCodeResultComponent2;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanShootScene.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanShootScene.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ScanShootScene.class, "scanCoreApi", "getScanCoreApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ScanShootScene.class, "scanBefViewApi", "getScanBefViewApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanBEFViewComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ScanShootScene.class, "scanGuideApi", "getScanGuideApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/ScanGuideApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ScanShootScene.class, "scanOrientationApiComponent", "getScanOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ScanShootScene.class, "bottomHintApi", "getBottomHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanBottomHintApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        f12527t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        if (!z) {
            ls(false);
        }
    }

    public ScanShootScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0RLL.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.h = C680170QfM.LIZ(diContainer, C0R17.class);
        this.i = C680170QfM.LIZIZ(diContainer, ScanBEFViewComponent.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC692980R0b.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC684570QmS.class);
        this.f12528m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(578));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(577));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ScanShootViewModel.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 24));
        this.q = C423810Gcq.LIZ(54.0d);
        this.s = 2;
    }

    public final void ls(boolean z) {
        int measuredWidth;
        int measuredHeight;
        int measuredHeight2;
        int measuredWidth2;
        String string;
        if (z) {
            C0RLL c0rll = (C0RLL) this.e.getValue(this, f12527t[2]);
            if (c0rll != null && c0rll.a.isShowing(c0rll.p)) {
                return;
            }
            if (this.o == null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                C1386130m48 c1386130m48 = new C1386130m48();
                boolean z2 = ScanUiHintStyleExp.LIZIZ;
                if (z2) {
                    string = C089500Fe.LIZ;
                } else {
                    string = requireActivity().getResources().getString(R.string.__res_0x7f1177a2);
                    Intrinsics.checkNotNull(string);
                }
                c1386130m48.LIZ.LJIIL = string;
                c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireActivity().getResources(), R.color.ConstTextInverse));
                c1386130m48.LIZ.LIZIZ = 5000L;
                if (z2) {
                    c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                    c1386130m48.LIZ.LJIILL = Float.valueOf(10.0f);
                    c1386130m48.LIZJ(14.0f);
                }
                InterfaceC1386200m4F interfaceC1386200m4F = new InterfaceC1386200m4F() { // from class: X.0R0X
                    @Override // X.InterfaceC1386200m4F
                    public final void bubbleShow() {
                        ScanShootScene scanShootScene = this.LIZ;
                        InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) scanShootScene.l.getValue(scanShootScene, ScanShootScene.f12527t[9]);
                        if (interfaceC684570QmS != null) {
                            interfaceC684570QmS.st(false);
                        }
                    }
                };
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LJJI = interfaceC1386200m4F;
                c1386110m46.LJJ = new InterfaceC1386190m4E() { // from class: X.0R0Y
                    @Override // X.InterfaceC1386190m4E
                    public final void bubbleDismiss() {
                        ScanShootScene scanShootScene = this.LIZ;
                        InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) scanShootScene.l.getValue(scanShootScene, ScanShootScene.f12527t[9]);
                        if (interfaceC684570QmS != null) {
                            interfaceC684570QmS.st(true);
                        }
                    }
                };
                this.o = CreativeStylePopoverFactory.LIZ(activityRequireActivity, 1402, c1386130m48);
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LLJJIJIIJIL(), iArr);
            int i = iArr[0];
            int measuredWidth3 = LLJJIJIIJIL().getMeasuredWidth();
            InterfaceC1386040m3z interfaceC1386040m3z = this.o;
            if (interfaceC1386040m3z != null) {
                measuredWidth = interfaceC1386040m3z.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i2 = i + ((measuredWidth3 - measuredWidth) / 2);
            if (ScanUiHintStyleExp.LIZIZ) {
                measuredHeight = iArr[1] - (LLJJIJIIJIL().getMeasuredHeight() / 2);
                measuredHeight2 = C423810Gcq.LIZ(12.0d);
            } else {
                measuredHeight = iArr[1];
                measuredHeight2 = LLJJIJIIJIL().getMeasuredHeight() / 2;
            }
            int i3 = measuredHeight - measuredHeight2;
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.o;
            if (interfaceC1386040m3z2 != null) {
                measuredWidth2 = interfaceC1386040m3z2.getMeasuredWidth();
            } else {
                measuredWidth2 = 0;
            }
            Pair pair = new Pair(48, new int[]{i2, i3, measuredWidth2 / 2});
            C2004707mU c2004707mULIZ = C2004807mV.LIZ(SceneExtensionsKt.LIZ(this));
            if (c2004707mULIZ != null) {
                c2004707mULIZ.Yk1(1402, new ALambdaS541S0200000_16(this, (ScanShootScene) pair, (Pair<Integer, int[]>) 65));
                return;
            }
            return;
        }
        InterfaceC1386040m3z interfaceC1386040m3z3 = this.o;
        if (interfaceC1386040m3z3 != null) {
            interfaceC1386040m3z3.dismiss();
        }
        this.o = null;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.onViewCreated(r5, r6)
            r0 = 2131400055(0x7f0a9577, float:1.8420953E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.b = r1
            android.view.View r0 = r4.LLJJIJIIJIL()
            X.C1473905j4.LIZIZ(r0)
            android.view.View r2 = r4.LLJJIJIIJIL()
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 620(0x26c, float:8.69E-43)
            r1.<init>(r4, r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            X.C1373670lk2.LJ(r2, r0, r1)
            r0 = 2131381762(0x7f0a4e02, float:1.838385E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            boolean r0 = defpackage.ScanUiShootBtnStyleExp.LIZIZ
            if (r0 == 0) goto L42
            if (r1 == 0) goto L42
            r0 = 2131243074(0x7f083042, float:1.8102558E38)
            r1.setImageResource(r0)
        L42:
            kotlin.Lazy r0 = r4.p
            java.lang.Object r3 = r0.getValue()
            com.bytedance.jedi.arch.JediViewModel r3 = (com.bytedance.jedi.arch.JediViewModel) r3
            com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1
                static {
                    /*
                        com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1 r0 = new com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1) com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1.INSTANCE com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootState> r3 = com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootState.class
                        java.lang.String r2 = "getShowTip()Ljava/lang/Boolean;"
                        r1 = 0
                        java.lang.String r0 = "showTip"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootState r2 = (com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootState) r2
                        java.lang.Boolean r0 = r2.getShowTip()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene$initObserver$1.get(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.jvm.internal.ALambdaS953S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS953S0100000_16
            r0 = 42
            r1.<init>(r4, r0)
            com.bytedance.jedi.arch.SubscriptionConfig r0 = new com.bytedance.jedi.arch.SubscriptionConfig
            r0.<init>()
            r4.selectNonNullSubscribe(r3, r2, r0, r1)
            com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable r0 = com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable.INSTANCE
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto La8
            X.0QfL r2 = r4.f
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene.f12527t
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0Qm5 r0 = (X.InterfaceC684340Qm5) r0
            if (r0 == 0) goto L87
            androidx.lifecycle.MutableLiveData r2 = r0.sa()
        L76:
            if (r2 == 0) goto L87
            kotlin.jvm.internal.ALambdaS900S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 576(0x240, float:8.07E-43)
            r1.<init>(r4, r0)
            X.03Gt r0 = new X.03Gt
            r0.<init>(r1)
            r2.observe(r4, r0)
        L87:
            X.0QfL r2 = r4.k
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene.f12527t
            r0 = 8
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0Qlb r0 = (X.InterfaceC684040Qlb) r0
            if (r0 == 0) goto La7
            X.0Qyv r2 = r0.vI0()
            if (r2 == 0) goto La7
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 254(0xfe, float:3.56E-43)
            r1.<init>(r4, r0)
            r2.observe(r4, r1)
        La7:
            return
        La8:
            X.0QfL r2 = r4.g
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene.f12527t
            r0 = 4
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0Qss r0 = (X.InterfaceC688550Qss) r0
            if (r0 == 0) goto L87
            androidx.lifecycle.MutableLiveData r2 = r0.sa()
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ea0, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
