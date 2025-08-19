package com.ss.android.ugc.aweme.im.format.rips.title;

import X.InterfaceC1728110uxi;
import Y.AObjectS141S0100000_1;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatHalfTitleToFullUI extends FormatTitleUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatHalfTitleToFullUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatHalfTitleToFullUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setVisibility(8);
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null) {
            formatPlayServiceLogic.LJIILLIIL(new AObjectS141S0100000_1(myView, 53));
        }
    }
}
