package com.ss.android.ugc.aweme.shortvideo.scan.qrcode;

import X.C0R17;
import X.C0RLP;
import X.C0RN7;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684050Qlc;
import X.C692300Qyv;
import X.C697550RHq;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684380Qm9;
import X.InterfaceC687550QrG;
import X.InterfaceC694490R5w;
import X.InterfaceC698430RLa;
import X.InterfaceC698440RLb;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Intent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeAutoZoomItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes9.dex */
public final class ScanQRCodeResultComponent extends LogicComponent<InterfaceC684380Qm9> implements InterfaceC684380Qm9, InterfaceC680210QfQ, InterfaceC698440RLb {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12521m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;
    public final Lazy j;
    public QRCodeResultHandler k;
    public final Lazy l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.i.getValue();
        this.j.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        this.i.getValue();
        this.j.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "gestureComponent", "getGestureComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/gesture/ScanGestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ScanQRCodeResultComponent.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl7);
        f12521m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = f12521m;
        ((C0R17) c680150QfK.getValue(this, kPropertyArr[0])).T21(this);
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((InterfaceC698430RLa) this.l.getValue()).log();
        this.k = new QRCodeResultHandler((FragmentActivity) activityLJ, C697550RHq.LIZ, ((ShortVideoContext) this.e.getValue(this, kPropertyArr[3])).LJJ().j, (LifecycleOwner) this.g.getValue(this, kPropertyArr[5]), (Intent) this.h.getValue(this, kPropertyArr[6]), (InterfaceC694490R5w) this.f.getValue(this, kPropertyArr[4]));
        C692300Qyv c692300QyvP20 = ((C0RLP) this.d.getValue(this, kPropertyArr[2])).P20();
        Activity activityLJ2 = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c692300QyvP20.observe((ComponentActivity) activityLJ2, new AObjectS286S0100000_16(this, 232));
    }

    @Override // X.InterfaceC698440RLb
    public final boolean LLLLLLZZ(ScanResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        handleQRCodeScan(new Pair<>(resultModel, Boolean.FALSE));
        return false;
    }

    public ScanQRCodeResultComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0R17.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.d = C680170QfM.LIZ(diContainer, C0RLP.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
        this.g = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.h = C680170QfM.LIZ(diContainer, Intent.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 595));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 594));
        C2268221DjV.LIZ().LJLJJLL();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(573));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleQRCodeScan(Pair<ScanResultModel, Boolean> pair) {
        ScanFrom scanFrom;
        QRCodeAutoZoomItem qrCodeAutoZoomItem;
        QRCodeAutoZoomHelper qRCodeAutoZoomHelper;
        Intrinsics.checkNotNullParameter(pair, "pair");
        ScanResultModel first = pair.getFirst();
        boolean zBooleanValue = pair.getSecond().booleanValue();
        ((InterfaceC698430RLa) this.l.getValue()).config();
        if (C0RN7.LIZ.LJIIL() && (qrCodeAutoZoomItem = first.getQrCodeAutoZoomItem()) != null && (qRCodeAutoZoomHelper = (QRCodeAutoZoomHelper) this.j.getValue()) != null) {
            qRCodeAutoZoomHelper.LIZ(qrCodeAutoZoomItem);
        }
        if (first.getQrcodeItems().isEmpty()) {
            return;
        }
        QRCodeItem qRCodeItem = first.getQrcodeItems().get(0);
        Intrinsics.checkNotNullExpressionValue(qRCodeItem, "get(...)");
        QRCodeItem qRCodeItem2 = qRCodeItem;
        C684050Qlc c684050Qlc = C684050Qlc.LIZ;
        if (zBooleanValue) {
            scanFrom = ScanFrom.SCAN_ALBUM;
        } else {
            scanFrom = ScanFrom.SCAN_CAMERA;
        }
        String sourceType = scanFrom.getSourceType();
        c684050Qlc.getClass();
        Intrinsics.checkNotNullParameter(sourceType, "<set-?>");
        C684050Qlc.LIZJ = sourceType;
        QRCodeResultHandler qRCodeResultHandler = this.k;
        if (qRCodeResultHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeHandler");
            qRCodeResultHandler = null;
        }
        qRCodeResultHandler.SK(qRCodeItem2, zBooleanValue, ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ(), true);
    }
}
