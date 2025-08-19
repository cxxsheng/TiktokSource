package com.ss.android.ugc.aweme.im.sdk.chatprofile.block;

import X.C1754620veT;
import X.C1755170vfM;
import X.C1832220xfd;
import X.C396080FYd;
import X.C398880Fdj;
import X.C398900Fdl;
import X.InterfaceC1710110uUg;
import X.InterfaceC398910Fdm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupChatBlockWrapper {
    public final String LIZ;
    public final InterfaceC398910Fdm<C1755170vfM> LIZIZ;
    public ViewGroup LIZJ;
    public ConversationModelImpl LIZLLL;
    public final C1755170vfM LJ;
    public final String LJFF;
    public C398900Fdl LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class FROM {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FROM[] $VALUES;
        public static final FROM HALF_PROFILE;
        public static final FROM MANAGER;
        public static final FROM MSG_PUBLISH_CHECK;
        public static final FROM PROFILE;
        public final String value;

        public static EnumEntries<FROM> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static FROM[] values() {
            return (FROM[]) $VALUES.clone();
        }

        static {
            FROM from = new FROM("HALF_PROFILE", 0, "half_profile");
            HALF_PROFILE = from;
            FROM from2 = new FROM("PROFILE", 1, "profile");
            PROFILE = from2;
            FROM from3 = new FROM("MANAGER", 2, "manager");
            MANAGER = from3;
            FROM from4 = new FROM("MSG_PUBLISH_CHECK", 3, "msg_publish");
            MSG_PUBLISH_CHECK = from4;
            FROM[] fromArr = {from, from2, from3, from4};
            $VALUES = fromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fromArr);
        }

        public static FROM valueOf(String str) {
            return (FROM) Enum.valueOf(FROM.class, str);
        }

        public FROM(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final void LIZJ() {
        this.LJ.LJIILLIIL().LIZ.clear();
        ConversationModelImpl conversationModelImpl = this.LIZLLL;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    public final void LIZLLL() {
        InterfaceC398910Fdm<C1755170vfM> interfaceC398910Fdm;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupChatBlockWrapper=> from: ");
        sb.append(this.LJFF);
        sb.append(' ');
        sb.append("rebuildBlock");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJ.LJJIL();
        if (this.LIZ != null && (interfaceC398910Fdm = this.LIZIZ) != null) {
            interfaceC398910Fdm.LIZ(this.LJ);
        }
    }

    public final View LIZIZ(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZJ = parentView;
        return this.LJ.LJJIJIIJIL();
    }

    public final boolean LIZ(Conversation conversation) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C398900Fdl c398900Fdl = new C398900Fdl(conversation, this.LJFF);
        C398900Fdl c398900Fdl2 = this.LJI;
        if (c398900Fdl2 != null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BlockRebuildCondition ==> from: ");
            sb.append(c398900Fdl2.LIZ);
            sb.append(" needRebuild old: ");
            sb.append(c398900Fdl2);
            sb.append(", new: ");
            sb.append(c398900Fdl);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            int i = c398900Fdl2.LIZIZ;
            if (i != -1 && i != c398900Fdl.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !Intrinsics.areEqual(c398900Fdl2.LIZJ, c398900Fdl.LIZJ);
            if (z || z2) {
                this.LJI = c398900Fdl;
                return true;
            }
        }
        return false;
    }

    public GroupChatBlockWrapper(C398880Fdj c398880Fdj) {
        Set<Object> setKeySet;
        Context context;
        FragmentActivity fragmentActivity = c398880Fdj.LIZ;
        Fragment fragment = c398880Fdj.LIZIZ;
        String str = c398880Fdj.LIZJ;
        str = str == null ? "" : str;
        this.LIZ = str;
        C1755170vfM c1755170vfM = c398880Fdj.LJ;
        c1755170vfM = c1755170vfM == null ? new C1755170vfM() : c1755170vfM;
        this.LJ = c1755170vfM;
        InterfaceC398910Fdm<C1755170vfM> interfaceC398910Fdm = c398880Fdj.LIZLLL;
        this.LIZIZ = interfaceC398910Fdm;
        this.LJFF = c398880Fdj.LJFF;
        if (fragment != null && (context = fragment.getContext()) != null) {
            C396080FYd c396080FYd = new C396080FYd(c1755170vfM, context);
            c396080FYd.LIZLLL = fragment;
            c396080FYd.LIZIZ();
        }
        if (fragmentActivity != null) {
            C396080FYd c396080FYd2 = new C396080FYd(c1755170vfM, fragmentActivity);
            c396080FYd2.LIZJ = fragmentActivity;
            c396080FYd2.LIZIZ();
        }
        if (interfaceC398910Fdm != null) {
            interfaceC398910Fdm.LIZ(c1755170vfM);
        }
        c1755170vfM.LJIILLIIL().LJI("conversation_id", str);
        HashMap<Object, Object> map = c398880Fdj.LJI;
        if (map != null && (setKeySet = map.keySet()) != null) {
            for (Object obj : setKeySet) {
                HashMap<Object, Object> map2 = c398880Fdj.LJI;
                if (map2 != null && map2.get(obj) != null) {
                    C1832220xfd c1832220xfdLJIILLIIL = this.LJ.LJIILLIIL();
                    Intrinsics.checkNotNull(obj);
                    HashMap<Object, Object> map3 = c398880Fdj.LJI;
                    c1832220xfdLJIILLIIL.LJI(obj, map3 != null ? map3.get(obj) : null);
                }
            }
        }
        String str2 = this.LIZ;
        if (str2 != null) {
            ConversationModelImpl conversationModelImpl = this.LIZLLL;
            if (conversationModelImpl != null) {
                conversationModelImpl.LJIIL();
            }
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str2);
            this.LIZLLL = conversationModelImplLIZ;
            Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
            if (conversationLIZIZ != null) {
                this.LJI = new C398900Fdl(conversationLIZIZ, this.LJFF);
            }
            ConversationModelImpl conversationModelImpl2 = this.LIZLLL;
            if (conversationModelImpl2 != null) {
                conversationModelImpl2.LJFF(new InterfaceC1710110uUg() { // from class: X.0vfN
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
                    public final /* synthetic */ void onLoadMember2(String str3, List list) {
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final /* synthetic */ void onPreloadMember(Map map4) {
                        IConversationObserver.CC.$default$onPreloadMember(this, map4);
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

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                        if (conversation != null) {
                            if (this.a.LIZ(conversation)) {
                                this.a.LIZLLL();
                                return false;
                            }
                            this.a.LJ.LIZLLL(conversation, updateConversationInfo);
                        }
                        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
                    }

                    @Override // com.bytedance.im.core.model.IConversationObserver
                    public final void onUpdateConversation(Conversation conversation, int i) {
                        if (conversation != null) {
                            if (this.a.LIZ(conversation)) {
                                this.a.LIZLLL();
                            } else {
                                this.a.LJ.onUpdateConversation(conversation, i);
                            }
                        }
                    }
                });
            }
        }
    }
}
