package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1710510uVK;
import X.C1711280uWZ;
import X.C1719280ujT;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20433414qf;
import X.C20433614qh;
import X.C963090b3o;
import X.InterfaceC1710080uUd;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.abtest.IMEnterGroupSendUserActionEnable;
import com.ss.android.ugc.aweme.im.abtest.IMOnGetMsgAsyncExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.MarkReadComponent;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConversationInfoServiceLogic extends RipsServiceLogic implements InterfaceC1710110uUg {
    public ConversationModelImpl c;
    public final SessionInfo d;
    public long e;
    public long f;
    public final MutableLiveData<C1710510uVK> g;
    public final MutableLiveData<C1710510uVK> h;
    public final MutableLiveData<Conversation> i;
    public final MutableLiveData<Conversation> j;
    public final MutableLiveData<C963090b3o> k;
    public final SilentServiceManager l;

    /* renamed from: m, reason: collision with root package name */
    public final C1711280uWZ f10517m;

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
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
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
        if (this.d.isThreadChat()) {
            C1723450uqC.LIZ().LJJI(this.f10517m);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        long readIndex;
        super.onCreate();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.d.getConversationId());
        this.c = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
        SilentServiceManager silentServiceManager = this.l;
        if (silentServiceManager != null) {
            silentServiceManager.LIZ(this);
        }
        ConversationModelImpl conversationModelImpl = this.c;
        ConversationModelImpl conversationModelImpl2 = null;
        if (conversationModelImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
            conversationModelImpl = null;
        }
        Conversation conversationLIZIZ = conversationModelImpl.LIZIZ();
        long readIndexV2 = 0;
        if (conversationLIZIZ != null) {
            readIndex = conversationLIZIZ.getReadIndex();
        } else {
            readIndex = 0;
        }
        this.e = readIndex;
        ConversationModelImpl conversationModelImpl3 = this.c;
        if (conversationModelImpl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationModel");
        } else {
            conversationModelImpl2 = conversationModelImpl3;
        }
        Conversation conversationLIZIZ2 = conversationModelImpl2.LIZIZ();
        if (conversationLIZIZ2 != null) {
            readIndexV2 = conversationLIZIZ2.getReadIndexV2();
        }
        this.f = readIndexV2;
        if (this.d.isThreadChat()) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C1711280uWZ observer = this.f10517m;
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            C20433614qh.LJIL().addObserver(observer);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        this.i.setValue(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onTopMessageUpdate(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        this.k.postValue(new C963090b3o(conversation.getTopMessageModels()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0uWZ] */
    public ConversationInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = (SilentServiceManager) getInjectionAware().LIZ(SilentServiceManager.class, null);
        this.f10517m = new InterfaceC1710080uUd() { // from class: X.0uWZ
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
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

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onCreateConversation(Conversation conversation) {
                String conversationId;
                String conversationId2 = null;
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                SessionInfo sessionInfo = this.a.d;
                if (sessionInfo != null) {
                    conversationId2 = sessionInfo.getConversationId();
                }
                if (Intrinsics.areEqual(conversationId, conversationId2)) {
                    this.a.i.setValue(conversation);
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                String conversationId;
                String conversationId2 = null;
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                SessionInfo sessionInfo = this.a.d;
                if (sessionInfo != null) {
                    conversationId2 = sessionInfo.getConversationId();
                }
                if (Intrinsics.areEqual(conversationId, conversationId2)) {
                    MutableLiveData<C1710510uVK> mutableLiveData = this.a.h;
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.from("ConversationInfoServiceLogic_threadObserver_onUpdateConversation");
                    builder.withOldReason(i);
                    mutableLiveData.setValue(new C1710510uVK(conversation, builder.build()));
                }
            }
        };
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        this.j.setValue(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        if (((Boolean) IMEnterGroupSendUserActionEnable.LIZ.getValue()).booleanValue()) {
            this.g.setValue(new C1710510uVK(conversation, updateConversationInfo));
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        MarkReadComponent markReadComponent;
        this.h.setValue(new C1710510uVK(conversation, updateConversationInfo));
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
        MutableLiveData<C1710510uVK> mutableLiveData = this.h;
        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
        builder.from("ConversationInfoServiceLogic_onUpdateConversation");
        builder.withOldReason(i);
        mutableLiveData.setValue(new C1710510uVK(conversation, builder.build()));
        if (i == 3 && (markReadComponent = (MarkReadComponent) ((BaseImComponent) getInjectionAware().get(C1719280ujT.class, null)).LJIILJJIL(MarkReadComponent.class)) != null) {
            markReadComponent.LJIJ(conversation);
        }
    }
}
