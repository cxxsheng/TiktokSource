package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send;

import X.AbstractC1859050yMu;
import X.C1723450uqC;
import X.C1724900usX;
import X.C1835520xkx;
import X.C514930K1g;
import X.InterfaceC1710080uUd;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BatchSendComponent extends BaseImComponent implements InterfaceC1710080uUd {
    public final C1724900usX g = C1724900usX.a;
    public final HashSet<String> h = new HashSet<>();
    public final MutableLiveData<List<AbstractC1859050yMu>> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>(Boolean.FALSE);

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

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

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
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

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        C1723450uqC.LIZ().LJJI(this);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        IMLog.i("CardView: onCreateConversation");
        LJIJ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILLIIL(BaseImComponent parent) {
        LiveDataComponent liveDataComponent;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.LJIILLIIL(parent);
        C1723450uqC.LIZ().LIZ(this);
        if ((parent instanceof LiveDataComponent) && (liveDataComponent = (LiveDataComponent) parent) != null && (c1835520xkx = (C1835520xkx) liveDataComponent.LJIJ()) != null && (mutableLiveData = c1835520xkx.LIZ) != null) {
            mutableLiveData.observe(this, new C514930K1g(new ALambdaS896S0100000_12(this, 433)));
        }
    }

    public final void LJIJ(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        Member member = conversation.getMember();
        boolean z = false;
        if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
            z = true;
        }
        if (conversation.isGroupChat() && ConversationExtKt.LLD(conversation) && z) {
            this.h.add(conversation.getConversationId());
        } else {
            this.h.remove(conversation.getConversationId());
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        IMLog.i("CardView: onDeleteConversation");
        LJIJ(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        IMLog.i("CardView: onUpdateConversation");
        LJIJ(conversation);
    }
}
