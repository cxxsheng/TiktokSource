package com.bytedance.im.core.model;

import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IConversationObserver {

    /* renamed from: com.bytedance.im.core.model.IConversationObserver$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$getSortSeq(IConversationObserver iConversationObserver) {
            return 0;
        }

        public static void $default$onAddMembers(IConversationObserver iConversationObserver, List list) {
        }

        public static void $default$onCreateConversation(IConversationObserver iConversationObserver, Conversation conversation) {
        }

        public static void $default$onDeleteConversation(IConversationObserver iConversationObserver, Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        public static void $default$onDissolveConversation(IConversationObserver iConversationObserver, Conversation conversation) {
        }

        public static void $default$onLeaveConversation(IConversationObserver iConversationObserver, Conversation conversation) {
        }

        public static void $default$onLoadMember2(IConversationObserver iConversationObserver, String str, List list) {
        }

        public static void $default$onPreloadMember(IConversationObserver iConversationObserver, Map map) {
        }

        public static void $default$onRemoveMembers(IConversationObserver iConversationObserver, List list) {
        }

        public static void $default$onTopMessageUpdate(IConversationObserver iConversationObserver, Conversation conversation) {
        }

        public static void $default$onUpdateConversation(IConversationObserver iConversationObserver, Conversation conversation, int i) {
        }

        public static boolean $default$onUpdateConversation(IConversationObserver iConversationObserver, Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return false;
        }

        public static void $default$onUpdateConversationInternal(IConversationObserver iConversationObserver, Conversation conversation, int i) {
        }

        public static void $default$onUpdateMembers(IConversationObserver iConversationObserver, List list) {
        }

        public static void $default$onUpdateStrangerConversation(IConversationObserver iConversationObserver, Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        }
    }

    int getSortSeq();

    void onAddMembers(List<Member> list);

    void onCreateConversation(Conversation conversation);

    void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo);

    void onDissolveConversation(Conversation conversation);

    void onLeaveConversation(Conversation conversation);

    void onLoadMember2(String str, List<Member> list);

    void onPreloadMember(Map<String, Map<String, Member>> map);

    void onRemoveMembers(List<Member> list);

    void onTopMessageUpdate(Conversation conversation);

    void onUpdateConversation(Conversation conversation, int i);

    boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo);

    void onUpdateConversationInternal(Conversation conversation, int i);

    void onUpdateMembers(List<Member> list);

    void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo);
}
