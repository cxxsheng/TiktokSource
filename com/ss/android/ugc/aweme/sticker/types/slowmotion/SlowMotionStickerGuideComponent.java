package com.ss.android.ugc.aweme.sticker.types.slowmotion;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680170QfM;
import X.C680380Qfh;
import X.C689000Qtb;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686410QpQ;
import X.InterfaceC692890Qzs;
import X.InterfaceC700170RRs;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.handler.SlowMotionStickerHandler;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SlowMotionStickerGuideComponent extends LogicComponent<InterfaceC686410QpQ> implements InterfaceC680210QfQ, InterfaceC686410QpQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680380Qfh d;
    public final C680150QfK e;
    public final C680150QfK f;
    public C689000Qtb g;
    public final C692300Qyv<Float> h;
    public final SlowMotionStickerGuideComponent i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlowMotionStickerGuideComponent.class, "stickerApiComponent", "getStickerApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlowMotionStickerGuideComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlowMotionStickerGuideComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300Qyv;
        super.onCreate();
        IStickerModule iStickerModule = (IStickerModule) this.d.getValue(this, j[0]);
        if (iStickerModule != null) {
            InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = iStickerModule.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(390));
            if (!(interfaceC700170RRsFindStickerHandler instanceof SlowMotionStickerHandler)) {
                interfaceC700170RRsFindStickerHandler = null;
            }
            SlowMotionStickerHandler slowMotionStickerHandler = (SlowMotionStickerHandler) interfaceC700170RRsFindStickerHandler;
            if (slowMotionStickerHandler != null && (c692300Qyv = slowMotionStickerHandler.f) != null) {
                c692300Qyv.observe(this, new AObjectS286S0100000_16(this, 456));
            }
        }
    }

    public SlowMotionStickerGuideComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = new C680380Qfh(diContainer);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = new C692300Qyv<>(Float.valueOf(-1.0f));
        this.i = this;
    }
}
