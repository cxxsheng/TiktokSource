package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleCameraWidgetUI extends CameraWidgetUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputMenuWidgetApi$delegate;
    public final ReadOnlyProperty mStrangerServiceApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final InputMenuWidgetApi getInputMenuWidgetApi() {
        return (InputMenuWidgetApi) this.inputMenuWidgetApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final StrangerServiceApi getMStrangerServiceApi() {
        return (StrangerServiceApi) this.mStrangerServiceApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleCameraWidgetUI.class, "inputMenuWidgetApi", "getInputMenuWidgetApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/InputMenuWidgetApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleCameraWidgetUI.class, "mStrangerServiceApi", "getMStrangerServiceApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/StrangerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        LiveData<Boolean> liveDataIsStrangerHideChannel;
        Lazy lazy = ABFeaturePanelExp.LIZ;
        if (ABFeaturePanelExp.LIZIZ(getInputPanelParams().LIZ)) {
            IMLog2.LJIIJ(IMModuleTag.FeturePanel, "SingleCameraWidgetUI canSelfShow() is false by featurePanelIcon", null);
            return false;
        }
        StrangerServiceApi mStrangerServiceApi = getMStrangerServiceApi();
        if ((mStrangerServiceApi != null && (liveDataIsStrangerHideChannel = mStrangerServiceApi.isStrangerHideChannel()) != null && Intrinsics.areEqual(liveDataIsStrangerHideChannel.getValue(), Boolean.TRUE)) || getInputMenuWidgetApi().isShowing()) {
            return false;
        }
        return super.canSelfShow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCameraWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.inputMenuWidgetApi$delegate = getInjectionAware().LJIIIZ(this, InputMenuWidgetApi.class, null);
        this.mStrangerServiceApi$delegate = getInjectionAware().LJI(this, SingleStrangerApiServiceLogic.class, null);
    }
}
