package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1754620veT;
import X.C1838840xqJ;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChatInvalidServiceLogic extends RipsServiceLogic implements InterfaceC1710110uUg {
    public ConversationModelImpl c;
    public boolean d;
    public final SessionInfo e;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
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
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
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

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.e.getConversationId());
        this.c = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatInvalidServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) throws Resources.NotFoundException {
        boolean z;
        String string;
        if (conversation != null) {
            if (!conversation.isMember()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "GroupChatInvalidServiceLogic checkShowDialog isMember: false", null);
            } else if (conversation == null || !conversation.isDissolved() || !(!C1838840xqJ.LIZIZ.LIZJ().LJ(conversation))) {
                return;
            }
            if (!this.d) {
                if (conversation != null && conversation.isDissolved()) {
                    if (ConversationExtKt.LLILZ(conversation)) {
                        string = ((ContextThemeWrapper) getInjectionAware().get(Activity.class, null)).getResources().getString(R.string.__res_0x7f1142d3);
                    } else {
                        string = ((ContextThemeWrapper) getInjectionAware().get(Activity.class, null)).getResources().getString(R.string.__res_0x7f1142d2);
                    }
                } else {
                    string = ((ContextThemeWrapper) getInjectionAware().get(Activity.class, null)).getResources().getString(R.string.__res_0x7f11424a);
                }
                Intrinsics.checkNotNull(string);
                C1838840xqJ.LIZIZ.quit().LIZLLL((Context) getInjectionAware().get(Activity.class, null), string, this.e.getConversationId(), new ALambdaS559S0200000_34(this, conversation, 55));
                this.d = true;
            }
        }
    }
}
