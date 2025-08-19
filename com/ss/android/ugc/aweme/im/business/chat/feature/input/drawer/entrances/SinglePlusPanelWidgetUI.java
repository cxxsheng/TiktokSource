package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SinglePlusPanelWidgetUI extends PlusPanelWidgetUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty mStrangerServiceApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final StrangerServiceApi getMStrangerServiceApi() {
        return (StrangerServiceApi) this.mStrangerServiceApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SinglePlusPanelWidgetUI.class, "mStrangerServiceApi", "getMStrangerServiceApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/StrangerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        LiveData<Boolean> liveDataIsStrangerHideChannel;
        StrangerServiceApi mStrangerServiceApi = getMStrangerServiceApi();
        if (mStrangerServiceApi != null && (liveDataIsStrangerHideChannel = mStrangerServiceApi.isStrangerHideChannel()) != null && Intrinsics.areEqual(liveDataIsStrangerHideChannel.getValue(), Boolean.TRUE)) {
            return false;
        }
        return super.canSelfShow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePlusPanelWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.mStrangerServiceApi$delegate = getInjectionAware().LJI(this, SingleStrangerApiServiceLogic.class, null);
    }
}
