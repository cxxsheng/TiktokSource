package com.ss.android.ugc.aweme.shortvideo.xbiz;

import X.C0R23;
import X.C0RHL;
import X.C2268221DjV;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C700060RRh;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685810QoS;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC694670R6o;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CreationXBizRecordComponent extends LogicComponent<InterfaceC694670R6o> implements InterfaceC694670R6o, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, f[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 756));
    }

    @Override // X.InterfaceC694670R6o
    public final void jN() {
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS847S0100000_16(this, 753));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS847S0100000_16(this, 754));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS847S0100000_16(this, 755));
    }

    public final String s0() {
        Effect effectLIZLLL;
        IStickerModule iStickerModule = (IStickerModule) this.c.getValue(this, f[2]);
        if (iStickerModule != null && (effectLIZLLL = C700060RRh.LIZLLL(iStickerModule)) != null) {
            return effectLIZLLL.getEffectId();
        }
        return null;
    }

    public final Boolean x0() {
        BeautifySegmentInfo beautifySegmentInfo;
        String mobShootBeautifyName;
        boolean z;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (beautifySegmentInfo = shortVideoContext.T2) != null && (mobShootBeautifyName = beautifySegmentInfo.getMobShootBeautifyName()) != null) {
            if (mobShootBeautifyName.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String t0() {
        C692300Qyv c692300QyvLu;
        FilterBean filterBean;
        C0R23 c0r23 = (C0R23) this.d.getValue(this, f[3]);
        if (c0r23 != null && (c692300QyvLu = c0r23.Lu()) != null && (filterBean = (FilterBean) c692300QyvLu.getValue()) != null) {
            return Integer.valueOf(filterBean.getId()).toString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String u0() {
        C692300Qyv c692300QyvGK;
        AVMusic aVMusic;
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.e.getValue(this, f[4]);
        if (interfaceC685810QoS != null && (c692300QyvGK = interfaceC685810QoS.gK()) != null && (aVMusic = (AVMusic) c692300QyvGK.getValue()) != null) {
            return aVMusic.getMusicId();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreationXBizRecordComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CreationXBizRecordComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CreationXBizRecordComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CreationXBizRecordComponent.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CreationXBizRecordComponent.class, "featureApiComponent", "getFeatureApiComponent()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public CreationXBizRecordComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.b = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
    }
}
