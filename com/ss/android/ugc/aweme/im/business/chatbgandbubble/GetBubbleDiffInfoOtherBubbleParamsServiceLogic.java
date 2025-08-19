package com.ss.android.ugc.aweme.im.business.chatbgandbubble;

import X.C859203Hf;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GetBubbleDiffInfoOtherBubbleParamsServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ReadOnlyProperty c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GetBubbleDiffInfoOtherBubbleParamsServiceLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        super.onCreate();
        ChatBusinessServiceLogic chatBusinessServiceLogic = (ChatBusinessServiceLogic) this.c.getValue(this, d[0]);
        if (chatBusinessServiceLogic != null && (mutableLiveData = chatBusinessServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C859203Hf(AFLambdaS392S0000000_34.get$arr$(201)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        super.onDestroy();
        ChatBusinessServiceLogic chatBusinessServiceLogic = (ChatBusinessServiceLogic) this.c.getValue(this, d[0]);
        if (chatBusinessServiceLogic != null && (mutableLiveData = chatBusinessServiceLogic.c) != null) {
            mutableLiveData.removeObservers((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetBubbleDiffInfoOtherBubbleParamsServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
    }
}
