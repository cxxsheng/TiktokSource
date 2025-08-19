package com.ss.android.ugc.gamora.editor.v2.sticker.compile;

import X.C0S8M;
import X.C0U8H;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC730710Seg;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class StickerCompileComponent extends LogicComponent<C0S8M> implements C0S8M, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final StickerCompileComponent b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final C680160QfL f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel s0() {
        return (VideoPublishEditModel) this.g.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerCompileComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    public StickerCompileComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC730710Seg.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC716520Rwt.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, EditSlideSlipBottomStickerApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1061));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 381));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
    @Override // X.C0S8M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tk(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.compile.StickerCompileComponent.tk(int, int):void");
    }
}
