package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C701690RXo;
import X.C715170Rui;
import X.InterfaceC678660Qcv;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC720390S7m;
import X.InterfaceC738250Sqq;
import Y.AObjectS155S0100000_17;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class LyricStickerDependenciesDelegate implements InterfaceC680210QfQ, InterfaceC738250Sqq {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738250Sqq
    public final AVMusic getCurMusic() {
        return C701690RXo.LJ().LIZ;
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZ() {
        C701690RXo.LJ().LJI(null, false);
    }

    public final InterfaceC716520Rwt LJII() {
        return (InterfaceC716520Rwt) this.b.getValue(this, g[0]);
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJJIJL() {
        InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.c.getValue(this, g[1]);
        if (interfaceC716750RxG != null) {
            interfaceC716750RxG.LJJIJL();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LyricStickerDependenciesDelegate.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LyricStickerDependenciesDelegate.class, "editMusicApi", "getEditMusicApi()Lcom/ss/android/ugc/gamora/editor/music/EditMusicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LyricStickerDependenciesDelegate.class, "ktvStickerApi", "getKtvStickerApi()Lcom/ss/android/ugc/aweme/tools/ktv/edit/sticker/KtvStickerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LyricStickerDependenciesDelegate.class, "editCutMusicApi", "getEditCutMusicApi()Lcom/ss/android/ugc/gamora/editor/cutmusic/EditCutMusicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJ(String str) {
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) this.f.getValue();
        if (interfaceC716890RxU != null) {
            interfaceC716890RxU.f6();
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void h4(boolean z) {
        ((InterfaceC720390S7m) this.e.getValue(this, g[3])).O2(true, z);
    }

    public LyricStickerDependenciesDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC716750RxG.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC678660Qcv.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC720390S7m.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1133));
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJI(C715170Rui param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJII().s00(param);
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJII().H51().observe(owner, new AObjectS155S0100000_17(observer, BuildConfig.VERSION_CODE));
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZJ(AVChooseMusicResult musicResult, String str) {
        Intrinsics.checkNotNullParameter(musicResult, "musicResult");
        InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) this.f.getValue();
        if (interfaceC716890RxU != null) {
            interfaceC716890RxU.a6(musicResult);
        }
    }

    @Override // X.InterfaceC738250Sqq
    public final void LIZLLL(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJII().ao().observe(owner, new AObjectS155S0100000_17(observer, 189));
    }

    @Override // X.InterfaceC738250Sqq
    public final void LJFF(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJII().hZ().observe(owner, new AObjectS155S0100000_17(observer, 191));
    }

    @Override // X.InterfaceC738250Sqq
    public final void kf(int i, String str) {
        ((InterfaceC678660Qcv) this.d.getValue(this, g[2])).j9(i);
    }
}
