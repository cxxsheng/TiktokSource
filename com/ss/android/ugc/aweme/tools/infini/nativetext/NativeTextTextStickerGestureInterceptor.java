package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.AbstractC732600Shj;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732430ShS;
import X.InterfaceC732660Shp;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS3S0302000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class NativeTextTextStickerGestureInterceptor extends AbstractC732600Shj implements InterfaceC680210QfQ, InterfaceC732430ShS<BaseSticker> {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C694510R5y<Unit> b;
    public final C680150QfK c;
    public final C680150QfK d;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NativeTextTextStickerGestureInterceptor.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NativeTextTextStickerGestureInterceptor.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean LIZ(BaseSticker baseSticker) {
        String uuid;
        if (baseSticker instanceof TextStickerV2) {
            String stickerNleUuid = ((TextStickerV2) baseSticker).LLIILII().LIZIZ.getStickerNleUuid();
            InfiniNativeTextData nativeTextData = ((InfiniWindowsPreviewApi) this.d.getValue(this, e[1])).r5().getData().getNativeTextData();
            if (nativeTextData != null) {
                uuid = nativeTextData.getUuid();
            } else {
                uuid = null;
            }
            return Intrinsics.areEqual(stickerNleUuid, uuid);
        }
        return false;
    }

    public NativeTextTextStickerGestureInterceptor(ObjectContainer diContainer, C694510R5y<Unit> mNativeTextOnClickEvent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(mNativeTextOnClickEvent, "mNativeTextOnClickEvent");
        this.a = diContainer;
        this.b = mNativeTextOnClickEvent;
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIILL(BaseSticker baseSticker, float f, float f2) {
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object obj, float f, float f2) {
        BaseSticker target = (BaseSticker) obj;
        Intrinsics.checkNotNullParameter(target, "target");
        if (LIZ(target)) {
            this.b.LJI(Unit.INSTANCE);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ((InterfaceC730710Seg) this.c.getValue(this, e[0])).hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS3S0302000_17(this, (NativeTextTextStickerGestureInterceptor) i, i2, (int) objectRef, (Ref.ObjectRef<TextStickerV2>) booleanRef, (Ref.BooleanRef) 1));
        if (booleanRef.element) {
            return null;
        }
        return (BaseSticker) objectRef.element;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        return LIZ(target);
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        return LIZ(target);
    }
}
