package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0S1H;
import X.C0SOF;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C706770RhA;
import X.C719460S3x;
import X.C719470S3y;
import X.C736190SnW;
import X.C736420Snt;
import X.C736460Snx;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC736130SnQ;
import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.vesdk.VESize;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PreviewApiDelegate implements IPreviewApiDelegate, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Ad(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Cd(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Fd() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Hd(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx Jd(IPreviewApiDelegate.WindowSizeStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Kd(IPreviewApiDelegate.GestureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Integer Md(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Nd() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Long Od(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736420Snt Pd() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Qd(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final PreviewRenderInfo Rd(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Vd(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Wd() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Xd() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getPlayProgress() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean isPlaying() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void xd(String str, boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean yd(String str) {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final InterfaceC736130SnQ Bd() {
        return (InterfaceC736130SnQ) this.c.getValue();
    }

    public final InterfaceC716300RwX LIZIZ() {
        return (InterfaceC716300RwX) this.b.getValue(this, d[0]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Ud() {
        return (int) (C0SOF.LIZJ() * 243.0f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C0S1H getEditor() {
        return (C0S1H) LIZIZ().Ll().getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewApiDelegate.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Dd() {
        return new Pair<>(Integer.valueOf(LIZIZ().G61()), Integer.valueOf(LIZIZ().RF()));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getDuration() {
        C0S1H c0s1h = (C0S1H) LIZIZ().Ll().getValue();
        if (c0s1h != null) {
            return c0s1h.getDuration();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Triple<Integer, Integer, int[]> getPreviewInfo() {
        int[] iArr = new int[2];
        View view = (View) LIZIZ().wF0().getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        return new Triple<>(Integer.valueOf(LIZIZ().G61()), Integer.valueOf(LIZIZ().RF()), iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736190SnW Ed() {
        VESize vESize;
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLIZ = aVScreenAdaptPresenter.LIZ();
        int iLJIIIZ = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
        C0S1H c0s1h = (C0S1H) LIZIZ().Ll().getValue();
        if (c0s1h == null || (vESize = c0s1h.LJJ()) == null) {
            vESize = new VESize(LIZIZ().G61(), iLIZ);
        }
        int iPx2dip = UIUtils.px2dip(C2268221DjV.LIZIZ(), (iLJIIIZ - vESize.width) / 2.0f);
        if (iPx2dip < 0) {
            iPx2dip = 0;
        }
        if (iLJIIIZ > vESize.width && aVScreenAdaptPresenter.LJIIIZ() != 0) {
            iLJIIIZ = vESize.width;
        }
        int[] iArr = new int[2];
        View view = (View) LIZIZ().wF0().getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        return new C736190SnW(iLJIIIZ, iLIZ, iPx2dip, iArr);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void t3(boolean z) {
        LIZIZ().t3(z);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final LiveData Td(String str) {
        return LIZIZ().cT0(1560560);
    }

    public PreviewApiDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1138));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Gd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ().E30().observe(owner, new AObjectS155S0100000_17(observer, 192));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Id(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ().NE().observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Yd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ().QQ().observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void tc(boolean z, boolean z2, boolean z3) {
        LIZIZ().tc(z, z2, z3);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Ld(int i, int i2, int i3, int i4, int i5) {
        LIZIZ().ib0(C719470S3y.LIZ(i, i2, i3, i4, i5));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void zd(int i, int i2, int i3, int i4, int i5, boolean z) {
        LIZIZ().ib0(C719470S3y.LIZIZ(i, i2, i3, i4, i5, z));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Sd(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5) {
        InterfaceC716300RwX interfaceC716300RwXLIZIZ = LIZIZ();
        C719460S3x c719460S3x = new C719460S3x(1, i, z, z2);
        c719460S3x.LJ = i6;
        c719460S3x.LJFF = i2;
        c719460S3x.LJI = i3;
        c719460S3x.LJII = i4;
        c719460S3x.LJIIIIZZ = z3;
        c719460S3x.LJIIIZ = z4;
        interfaceC716300RwXLIZIZ.ib0(c719460S3x);
    }
}
