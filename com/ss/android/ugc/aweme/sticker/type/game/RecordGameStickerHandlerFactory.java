package com.ss.android.ugc.aweme.sticker.type.game;

import X.C0R66;
import X.C0RF4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693860R3l;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC692390Qz4;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordGameStickerHandlerFactory implements InterfaceC692390Qz4, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final int b;
    public final AppCompatActivity c;
    public final InterfaceC687550QrG d;
    public final C680150QfK e;
    public final C680160QfL f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordGameStickerHandlerFactory.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordGameStickerHandlerFactory.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public RecordGameStickerHandlerFactory(int i, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = i;
        this.c = (AppCompatActivity) diContainer.LJII(null, AppCompatActivity.class);
        this.d = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
    }

    @Override // X.InterfaceC692390Qz4
    public final C693860R3l LIZ(Function0<? extends InterfaceC697230RGk> stickerApiComponent, C0RF4 listener) {
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C693860R3l(C0R66.LJ(this.a, this.c, false), LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, (RecordGameStickerHandlerFactory) stickerApiComponent, (Function0<? extends InterfaceC697230RGk>) listener, (C0RF4) 32)));
    }
}
