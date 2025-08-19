package com.ss.android.ugc.aweme.sticker.slideslip;

import X.AbstractC2274651Dts;
import X.C0RE4;
import X.C0RHL;
import X.C675690QVo;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC675710QVq;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class StickerViewIndependentOfSlideSlipComponent extends LogicComponent<InterfaceC675710QVq> implements InterfaceC675710QVq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public C675690QVo d;
    public final C680150QfK e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerViewIndependentOfSlideSlipComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (!C0RE4.LJIJJLI((ShortVideoContext) this.e.getValue(this, f[0]))) {
            C675690QVo c675690QVo = new C675690QVo(this.c);
            this.d = c675690QVo;
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            int i = this.b;
            Intrinsics.checkNotNull(c675690QVo);
            abstractC2274651Dts.add(i, c675690QVo, "StickerViewIndependentOfSlideSlipScene");
            whenReady(this, C0RHL.class, new ALambdaS900S0100000_16(this, 865));
        }
    }

    public StickerViewIndependentOfSlideSlipComponent(ObjectContainer diContainer, AbstractC2274651Dts parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = R.id.voj;
        this.c = diContainer;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }
}
