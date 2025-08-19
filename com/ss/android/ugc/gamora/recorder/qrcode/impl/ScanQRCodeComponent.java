package com.ss.android.ugc.gamora.recorder.qrcode.impl;

import X.AbstractC686590Qpi;
import X.C0GR4;
import X.C0GX3;
import X.C0RMR;
import X.C0RMU;
import X.C0RMV;
import X.C0RMX;
import X.C2274291DtI;
import X.C2325508x8;
import X.C680160QfL;
import X.C680170QfM;
import X.C680690QgC;
import X.C690530Qw4;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686440QpT;
import X.InterfaceC688550Qss;
import X.InterfaceC694490R5w;
import X.InterfaceC699930RQu;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.qrcode.QRCodeEffectBridgeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanQRCodeComponent extends LogicComponent<InterfaceC686440QpT> implements InterfaceC686440QpT, InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final ScanQRCodeComponent b;
    public final C680690QgC c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C690530Qw4 f;
    public QRCodeEffectBridgeManager g;
    public AbstractC686590Qpi h;
    public boolean i;
    public final String j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f14031m;
    public final Lazy n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.i = true;
        ((IScanPresenter) this.f14031m.getValue()).onDestroy();
        getLifecycle().removeObserver((C0RMR) this.l.getValue());
        if (this.g != null) {
            Lifecycle lifecycle = getLifecycle();
            QRCodeEffectBridgeManager qRCodeEffectBridgeManager = this.g;
            if (qRCodeEffectBridgeManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectBridgeManager");
                qRCodeEffectBridgeManager = null;
            }
            lifecycle.removeObserver(qRCodeEffectBridgeManager);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQRCodeComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQRCodeComponent.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanQRCodeComponent.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanQRCodeComponent.class, "smartISmartScanApi", "getSmartISmartScanApi()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0GX3 c0gx3;
        super.onCreate();
        this.h = C0RMX.LIZ;
        ((IScanPresenter) this.f14031m.getValue()).onCreate();
        QRCodeEffectBridgeManager qRCodeEffectBridgeManager = new QRCodeEffectBridgeManager(this.a);
        qRCodeEffectBridgeManager.d = new ALambdaS953S0100000_16(this, 122);
        this.g = qRCodeEffectBridgeManager;
        Lifecycle lifecycle = getLifecycle();
        QRCodeEffectBridgeManager qRCodeEffectBridgeManager2 = this.g;
        if (qRCodeEffectBridgeManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectBridgeManager");
            qRCodeEffectBridgeManager2 = null;
        }
        lifecycle.addObserver(qRCodeEffectBridgeManager2);
        getLifecycle().addObserver((C0RMR) this.l.getValue());
        if (C2274291DtI.LJ(this) instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
                c0gx3.LLIIZ(this);
                return;
            }
            return;
        }
        C0GX3 c0gx32 = (C0GX3) this.d.getValue(this, o[1]);
        if (c0gx32 == null) {
            return;
        }
        c0gx32.LLIIZ(this);
    }

    public ScanQRCodeComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C0RMV proxy = new InterfaceC699930RQu() { // from class: X.0RMV
            @Override // X.InterfaceC699930RQu
            public final void LIZ(Throwable th) {
                C1G59.LJIIIIZZ(C1339120kqJ.LIZIZ, "QrCodeScanLog", th);
            }

            @Override // X.InterfaceC699930RQu
            public final void d(String str) {
                C1G59.LIZLLL(C1339120kqJ.LIZIZ, "QrCodeScanLog", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void e(String str) {
                C1G59.LJII(C1339120kqJ.LIZIZ, "QrCodeScanLog", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void i(String str) {
                C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QrCodeScanLog", str);
            }

            @Override // X.InterfaceC699930RQu
            public final void w(String str) {
                C1G59.LJIJI(C1339120kqJ.LIZIZ, "QrCodeScanLog", str);
            }
        };
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        C0RMU.LIZ = proxy;
        this.b = this;
        this.c = new C680690QgC(diContainer);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        diContainer.LJII(null, ShortVideoContext.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
        this.f = new C690530Qw4(diContainer);
        this.h = C0RMX.LIZ;
        this.j = "video_shoot_page";
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1271));
        this.f14031m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1272));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(855));
    }

    public final void s0(String str, boolean z) {
        AVEnigma[] result;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanQRCodeComponent parseQRCode content: ");
        sb.append(str);
        C0RMU.LIZ(StringBuilderCache.release(sb));
        if (str != null) {
            this.k = z;
            AVEnigmaResult aVEnigmaResult = (AVEnigmaResult) C2325508x8.LIZ(str, AVEnigmaResult.class);
            if (aVEnigmaResult != null && (result = aVEnigmaResult.getResult()) != null && result.length != 0) {
                AVEnigma aVEnigma = aVEnigmaResult.getResult()[0];
                Intrinsics.checkNotNullExpressionValue(aVEnigma, "get(...)");
                String text = aVEnigma.getText();
                if (text != null && text.length() != 0) {
                    IScanPresenter iScanPresenter = (IScanPresenter) this.f14031m.getValue();
                    int type = aVEnigma.getType();
                    String text2 = aVEnigma.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    iScanPresenter.LIZJ(type, 5, text2, this.j, z);
                    return;
                }
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f1173b3));
                return;
            }
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f1173b3));
        }
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanQRCodeComponent onActivityResult [requestCode, resultCode, hasQRContent] | [");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        if (intent != null) {
            boolValueOf = Boolean.valueOf(intent.hasExtra("qr_code_content"));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(']');
        C0RMU.LIZ(StringBuilderCache.release(sb));
        if (i == 10006 && i2 == -1) {
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra("qr_code_content")) {
                s0(intent.getStringExtra("qr_code_content"), true);
                return false;
            }
            return false;
        }
        return false;
    }
}
