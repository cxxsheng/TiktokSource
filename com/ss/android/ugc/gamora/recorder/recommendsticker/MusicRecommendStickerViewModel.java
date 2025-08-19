package com.ss.android.ugc.gamora.recorder.recommendsticker;

import X.C693740R2z;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class MusicRecommendStickerViewModel extends JediViewModel<MusicRecommendStickerState> implements InterfaceC383470Ety, InterfaceC680210QfQ, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return null;
    }

    public final void Yk1() {
        KProperty<Object>[] kPropertyArr = a;
        throw null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        throw null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        throw null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MusicRecommendStickerState(new C693740R2z(), null, null, null, null, null, null, null, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "toolbarRootApi", "getToolbarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "smartScanApiViewModel2", "getSmartScanApiViewModel2()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MusicRecommendStickerViewModel.class, "quickUploadApi", "getQuickUploadApi()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        a = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }
}
