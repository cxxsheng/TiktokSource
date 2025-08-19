package com.ss.android.ugc.aweme.im.format.rips.title;

import X.InterfaceC1728110uxi;
import Y.AObjectS141S0100000_1;
import Y.AObjectS75S0200000_19;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatHalfChooseCancelUI extends ChooseCancelUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty formatHalfTitleLogical$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatHalfTitleLogical getFormatHalfTitleLogical() {
        return (FormatHalfTitleLogical) this.formatHalfTitleLogical$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatHalfChooseCancelUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatHalfChooseCancelUI.class, "formatHalfTitleLogical", "getFormatHalfTitleLogical()Lcom/ss/android/ugc/aweme/im/format/rips/title/FormatHalfTitleLogical;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatHalfChooseCancelUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatHalfChooseCancelUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ChatRoomStateServiceLogic.class, null);
        this.formatHalfTitleLogical$delegate = getInjectionAware().LJIIIZ(this, FormatHalfTitleLogical.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setVisibility(8);
        getChatRoomStateServiceLogic().LJIILLIIL(new AObjectS75S0200000_19(this, myView, 4));
        getFormatPlayServiceLogic().LJIILLIIL(new AObjectS141S0100000_1(myView, 52));
    }
}
