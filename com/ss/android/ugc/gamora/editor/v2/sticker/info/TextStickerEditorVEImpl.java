package com.ss.android.ugc.gamora.editor.v2.sticker.info;

import X.C680160QfL;
import X.C680170QfM;
import X.C734570Sku;
import X.C737920SqJ;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC733770Sjc;
import X.InterfaceC737140Sp3;
import X.InterfaceC738050SqW;
import android.os.SystemClock;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class TextStickerEditorVEImpl implements InterfaceC733770Sjc, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public final C680160QfL d;
    public final Function3<TextStickerV2, String, String, Unit> e;
    public final Function1<TextStickerV2, Unit> f;

    @Override // X.InterfaceC733770Sjc
    public final Function3<TextStickerV2, String, String, Unit> LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC733770Sjc
    public final Function1<TextStickerV2, Unit> LIZIZ() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextStickerEditorVEImpl.class, "delegate", "getDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextStickerEditorVEImpl.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public TextStickerEditorVEImpl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1167));
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = new ALambdaS1004S0100000_17(this, 19);
        this.f = new ALambdaS901S0100000_17(this, 915);
    }

    @Override // X.InterfaceC733770Sjc
    public final void LIZJ(InterfaceC738050SqW interfaceC738050SqW) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = g;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.hc1();
        }
        InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.d.getValue(this, kPropertyArr[1]);
        if (interfaceC730710Seg2 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null) {
            textStickerEditApi.cw0(interfaceC738050SqW, new C737920SqJ(SystemClock.elapsedRealtime(), C734570Sku.LIZIZ), null);
        }
    }
}
