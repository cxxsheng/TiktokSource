package com.ss.android.ugc.aweme.im.format.rips.title;

import X.InterfaceC1728110uxi;
import Y.AObjectS157S0100000_19;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatChooseCancelUI extends ChooseCancelUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1222;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatChooseCancelUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatChooseCancelUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ChatRoomStateServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getChatRoomStateServiceLogic().LJIILLIIL(new AObjectS157S0100000_19(myView, 70));
    }
}
