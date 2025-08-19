package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1710500uVJ;
import X.C1710510uVK;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C383350Etm;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.RetryConvInfoSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupConversationQueryServiceLogic extends RipsServiceLogic implements IRequestListener<Conversation> {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final MutableLiveData<Conversation> c;
    public final MutableLiveData<C1710500uVJ> d;
    public final GroupSessionInfo e;
    public final ReadOnlyProperty f;
    public boolean g;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupConversationQueryServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public final void LJIILLIIL() throws NumberFormatException {
        try {
            C1723450uqC.LIZ().LJIIJJI(Long.parseLong(this.e.getConversationId()), this, this.e.getConversationId());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.gr.gro64", "calcon3asfu", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("GroupChatRoomRootLogic", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = (ConversationInfoServiceLogic) this.f.getValue(this, h[0]);
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C383350Etm(new ALambdaS918S0100000_34(this, 680)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupConversationQueryServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.e = (GroupSessionInfo) sessionInfo;
        this.f = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) throws NumberFormatException {
        String str;
        IMLog.i("getConversationAsyncFull fail");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (this.g) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("has_retry", str);
        C1866710yZG.LJFF("pull_conversation_info_fail", c1849320y7D.builder());
        if (((Boolean) RetryConvInfoSetting.LIZ.getValue()).booleanValue() && !this.g) {
            LJIILLIIL();
            this.g = true;
        }
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Conversation conversation) {
        int i;
        Conversation conversation2 = conversation;
        this.c.setValue(conversation2);
        C1710500uVJ value = this.d.getValue();
        if (value != null) {
            i = value.LIZJ;
        } else {
            i = 0;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJIIZ(conversation2)) {
            i++;
        }
        this.d.setValue(new C1710500uVJ(i, conversation2));
    }

    public final void LJIIZILJ(LifecycleOwner owner, Observer<Conversation> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.observe(owner, observer);
    }
}
