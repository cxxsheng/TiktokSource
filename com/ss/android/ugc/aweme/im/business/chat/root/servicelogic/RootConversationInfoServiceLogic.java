package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1710510uVK;
import X.C1719280ujT;
import X.C1754620veT;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.im.abtest.IMOnGetMsgAsyncExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent.ThreadSilentServiceManager;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.MarkReadComponent;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RootConversationInfoServiceLogic extends RipsServiceLogic implements InterfaceC1710110uUg {
    public ConversationModelImpl c;
    public final SessionInfo d;
    public final MutableLiveData<C1710510uVK> e;
    public final MutableLiveData<Conversation> f;
    public final MutableLiveData<Conversation> g;
    public final ThreadSilentServiceManager h;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.c;
        if (conversationModelImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
            conversationModelImpl = null;
        }
        conversationModelImpl.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        if (this.d instanceof ThreadSessionInfo) {
            ThreadSilentServiceManager threadSilentServiceManager = this.h;
            if (threadSilentServiceManager != null) {
                threadSilentServiceManager.LJII(this);
            }
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(((ThreadSessionInfo) this.d).getAttachedConversationId());
            this.c = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this);
            ConversationModelImpl conversationModelImpl = this.c;
            ConversationModelImpl conversationModelImpl2 = null;
            if (conversationModelImpl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
                conversationModelImpl = null;
            }
            Conversation conversationLIZIZ = conversationModelImpl.LIZIZ();
            if (conversationLIZIZ != null) {
                conversationLIZIZ.getReadIndex();
            }
            ConversationModelImpl conversationModelImpl3 = this.c;
            if (conversationModelImpl3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
            } else {
                conversationModelImpl2 = conversationModelImpl3;
            }
            Conversation conversationLIZIZ2 = conversationModelImpl2.LIZIZ();
            if (conversationLIZIZ2 != null) {
                conversationLIZIZ2.getReadIndexV2();
            }
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        this.f.setValue(conversation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootConversationInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = (ThreadSilentServiceManager) getInjectionAware().LIZ(ThreadSilentServiceManager.class, null);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        this.g.setValue(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        MarkReadComponent markReadComponent;
        this.e.setValue(new C1710510uVK(conversation, updateConversationInfo));
        if (((Boolean) IMOnGetMsgAsyncExp.LIZJ.getValue()).booleanValue()) {
            if (updateConversationInfo != null && updateConversationInfo.LJ == 3 && (markReadComponent = (MarkReadComponent) ((BaseImComponent) getInjectionAware().get(C1719280ujT.class, null)).LJIILJJIL(MarkReadComponent.class)) != null) {
                markReadComponent.LJIJ(conversation);
            }
            return true;
        }
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        MarkReadComponent markReadComponent;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        MutableLiveData<C1710510uVK> mutableLiveData = this.e;
        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
        builder.withOldReason(i);
        builder.from("RootConversationInfoServiceLogic_onUpdateConversation");
        mutableLiveData.setValue(new C1710510uVK(conversation, builder.build()));
        if (i == 3 && (markReadComponent = (MarkReadComponent) ((BaseImComponent) getInjectionAware().get(C1719280ujT.class, null)).LJIILJJIL(MarkReadComponent.class)) != null) {
            markReadComponent.LJIJ(conversation);
        }
    }
}
