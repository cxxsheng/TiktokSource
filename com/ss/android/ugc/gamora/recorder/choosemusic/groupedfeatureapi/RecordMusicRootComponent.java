package com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi;

import X.C0RGR;
import X.C680160QfL;
import X.C680170QfM;
import X.C690470Qvy;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC683460Qkf;
import X.InterfaceC685810QoS;
import X.InterfaceC686520Qpb;
import X.InterfaceC688810QtI;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryRecordChooseMusicScene;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordMusicRootComponent extends LogicComponent<InterfaceC685810QoS> implements InterfaceC685810QoS, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C692300Qyv d;
    public final Lazy e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC685810QoS
    public final C692300Qyv gK() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC685810QoS
    public final InterfaceC688810QtI IH0() {
        return (InterfaceC688810QtI) this.e.getValue();
    }

    @Override // X.InterfaceC685810QoS
    public final boolean LJJII() {
        InterfaceC683460Qkf interfaceC683460QkfS0 = s0();
        if (interfaceC683460QkfS0 != null) {
            return interfaceC683460QkfS0.LJJII();
        }
        return false;
    }

    @Override // X.InterfaceC685810QoS
    public final void LJJIJL() {
        InterfaceC683460Qkf interfaceC683460QkfS0 = s0();
        if (interfaceC683460QkfS0 != null) {
            interfaceC683460QkfS0.LJJIJL();
        }
    }

    public final InterfaceC683460Qkf s0() {
        return (InterfaceC683460Qkf) this.c.getValue(this, f[1]);
    }

    @Override // X.InterfaceC685810QoS
    public final void show() {
        InterfaceC683460Qkf interfaceC683460QkfS0 = s0();
        if (interfaceC683460QkfS0 != null) {
            interfaceC683460QkfS0.show();
        }
    }

    @Override // X.InterfaceC685810QoS
    public final Map<String, AVMusic> H6() {
        InterfaceC686520Qpb interfaceC686520Qpb = (InterfaceC686520Qpb) this.b.getValue(this, f[0]);
        if (interfaceC686520Qpb != null) {
            return interfaceC686520Qpb.H6();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordMusicRootComponent.class, "musicRecommendApi", "getMusicRecommendApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/recommend/RecommendMusicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordMusicRootComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/gamora/recorder/musicpanel/RecordMusicPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordMusicRootComponent.class, "chooseMusicApi", "getChooseMusicApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/ChooseMusicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public RecordMusicRootComponent(ObjectContainer diContainer) {
        C692300Qyv<AVMusic> c692300Qyv;
        C690470Qvy c690470QvyU1;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC686520Qpb.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC683460Qkf.class);
        C0RGR c0rgr = (C0RGR) C680170QfM.LIZIZ(diContainer, C0RGR.class).getValue(this, f[2]);
        if (c0rgr != null && (c690470QvyU1 = c0rgr.u1()) != null) {
            c692300Qyv = c690470QvyU1.LJI;
        } else {
            c692300Qyv = null;
        }
        this.d = c692300Qyv;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1208));
    }

    @Override // X.InterfaceC685810QoS
    public final void um0(float f2, float f3) {
        View view;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMusic music;
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent = (StoryBaseRecordChooseMusicComponent) this.a.LJIILIIL(null, StoryBaseRecordChooseMusicComponent.class);
        if (storyBaseRecordChooseMusicComponent != null) {
            StoryRecordChooseMusicScene storyRecordChooseMusicSceneE0 = storyBaseRecordChooseMusicComponent.E0();
            Creation creation = storyRecordChooseMusicSceneE0.getShortVideoContext().U6;
            if ((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (music = feature.getMusic()) == null || !Intrinsics.areEqual(music.getDisableStartPreplay(), Boolean.TRUE)) && (view = storyRecordChooseMusicSceneE0.l) != null && ViewExtensionsKt.isVisibile(view)) {
                if (StoryRecordChooseMusicScene.LLJLLL(f2, f3, storyRecordChooseMusicSceneE0.u)) {
                    storyRecordChooseMusicSceneE0.getShortVideoContext().f7 = true;
                    storyRecordChooseMusicSceneE0.LLJJJ();
                } else {
                    if (!StoryRecordChooseMusicScene.LLJLLL(f2, f3, storyRecordChooseMusicSceneE0.LLJJIJIL())) {
                        return;
                    }
                    storyRecordChooseMusicSceneE0.getShortVideoContext().e7 = true;
                    storyRecordChooseMusicSceneE0.LLJZIJLIL(storyRecordChooseMusicSceneE0.LLJJIJIL(), "click_music_panel");
                }
            }
        }
    }
}
