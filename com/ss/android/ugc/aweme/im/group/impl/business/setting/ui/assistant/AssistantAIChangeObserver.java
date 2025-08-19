package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C397460FbR;
import X.InterfaceC1710080uUd;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AssistantAIChangeObserver implements InterfaceC1710080uUd {
    public final String a;
    public final List<String> b;
    public final Function3<Boolean, Map<String, Boolean>, List<Long>, Unit> c;
    public Boolean d;
    public List<Long> e;
    public Map<String, Boolean> f;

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
    public final void onUpdateConversation(Conversation conversation, int i) {
        String conversationId;
        ArrayList arrayList;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, this.a)) {
            List<ChatBot> chatBots = conversation.getChatBots();
            if (chatBots != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots, 10));
                Iterator<T> it = chatBots.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ChatBot) it.next()).getUid());
                }
            } else {
                arrayList = null;
            }
            boolean zLIZIZ = C397460FbR.LIZIZ(this.a);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.b) {
                linkedHashMap.put(str, Boolean.valueOf(C397460FbR.LIZJ(this.a, str)));
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("#AssistantAIChangeObserver change ");
            sb.append(zLIZIZ);
            sb.append(": ");
            sb.append(arrayList);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(this.d, Boolean.valueOf(zLIZIZ)) || !Intrinsics.areEqual(this.e, arrayList) || !Intrinsics.areEqual(this.f, linkedHashMap)) {
                this.d = Boolean.valueOf(zLIZIZ);
                this.e = arrayList;
                this.f = linkedHashMap;
                ThreadExtensionKt.LIZ(new ALambdaS865S0100000_34(this, 798));
            }
        }
    }

    public AssistantAIChangeObserver(String convId, Function3 onChange, List extraFuncKeys) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(extraFuncKeys, "extraFuncKeys");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.a = convId;
        this.b = extraFuncKeys;
        this.c = onChange;
        this.f = MapsKt__MapsKt.emptyMap();
    }
}
