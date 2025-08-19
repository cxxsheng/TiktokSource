package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20433414qf;
import X.C20433614qh;
import X.C395840FXf;
import X.InterfaceC1710110uUg;
import X.InterfaceC1854380yFN;
import Y.ACListenerS45S0100000_8;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatMemberListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.GroupMemberHorizontalListAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.IMAddMemberItem;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.IMRemoveMemberItem;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupChatMemberListBlock extends AbstractC1755130vfI<GroupChatMemberListBlock> {
    public final ArrayList<IMMember> A;
    public GroupMemberHorizontalListAdapter B;
    public final IMRemoveMemberItem C;
    public final IMAddMemberItem D;
    public ConversationModelImpl E;
    public final Lazy F;
    public int G;
    public int H;
    public final ArrayList<IMMember> I;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.AbstractC1755130vfI
    public final void LJJIIJZLJL() {
    }

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f2;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int LJJIJL() {
        return ((Number) this.F.getValue()).intValue();
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.E;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    public final void LJJIL() {
        Object obj = LJIILLIIL().LIZ.get("conversation_id");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            obj2 = obj;
        }
        String str = (String) obj2;
        if (str == null) {
            str = "";
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(str, new ALambdaS134S1100000_8(this, str, 6), false);
    }

    public final void LJJIJLIJ() {
        int memberCount;
        String strValueOf;
        Object obj = LJIILLIIL().LIZ.get("conversation_id");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            obj2 = obj;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII((String) obj2);
        if (conversationLJII != null) {
            memberCount = conversationLJII.getMemberCount();
        } else {
            memberCount = 0;
        }
        int iLJJJJIZL = ConversationExtKt.LJJJJIZL(conversationLJII);
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        TextView textView = (TextView) value;
        if (memberCount <= iLJJJJIZL) {
            StringBuilder sb = new StringBuilder();
            sb.append(memberCount);
            sb.append('/');
            sb.append(iLJJJJIZL);
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(memberCount);
        }
        textView.setText(strValueOf);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        String strLJJLIIIJLLLLLLLZ;
        String conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        }
        int screenWidth = (UIUtils.getScreenWidth(LJIILJJIL().getContext()) - UExKt.LIZIZ(32)) - LJJIJIL(32);
        int iLJJIJIL = LJJIJIL(66);
        int iLJJIJIL2 = LJJIJIL(48);
        int iLJJIJIL3 = 4;
        int iLJJIJIL4 = (screenWidth - (LJJIJIL(8) * 4)) / 5;
        if (iLJJIJIL4 > iLJJIJIL) {
            iLJJIJIL3 = ((LJJIJIL(8) + screenWidth) + (LJJIJIL(7) + iLJJIJIL)) / (iLJJIJIL + LJJIJIL(8));
        } else if (iLJJIJIL4 >= iLJJIJIL2) {
            iLJJIJIL3 = 5;
        }
        int iLJJIJIL5 = (screenWidth - (LJJIJIL(8) * (iLJJIJIL3 - 1))) / iLJJIJIL3;
        C395840FXf c395840FXf = new C395840FXf();
        c395840FXf.LIZ = iLJJIJIL5;
        this.G = iLJJIJIL3;
        this.H = iLJJIJIL3 * 2;
        String conversationId2 = null;
        if (conversationLJII != null) {
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        } else {
            strLJJLIIIJLLLLLLLZ = null;
        }
        GroupMemberHorizontalListAdapter groupMemberHorizontalListAdapter = new GroupMemberHorizontalListAdapter(c395840FXf, strLJJLIIIJLLLLLLLZ);
        this.B = groupMemberHorizontalListAdapter;
        if (this.u) {
            groupMemberHorizontalListAdapter.d = new ALambdaS839S0100000_8(this, 185);
        }
        Object value2 = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((RecyclerView) value2).setAdapter(this.B);
        Object value3 = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        Object value4 = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((RecyclerView) value3).setLayoutManager(new GridLayoutManager(((View) value4).getContext(), this.G));
        this.C.setCId(this.f3733t);
        this.D.setCId(this.f3733t);
        LJJIJLIJ();
        LJJIL();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
        this.E = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(new InterfaceC1710110uUg() { // from class: X.0uUn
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

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                if (i != 1 && i != 5 && i != 7 && i != 8) {
                    return;
                }
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateConversation reason: ");
                sb.append(i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                this.a.LJJIL();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 29));
        if (UserActiveStatusManager.LJIL()) {
            if (conversationLJII != null) {
                conversationId = conversationLJII.getConversationId();
            } else {
                conversationId = null;
            }
            UserActiveStatusManager.LIZLLL(conversationId, new InterfaceC1854380yFN() { // from class: X.0FXi
                @Override // X.InterfaceC1854380yFN
                public final void ML(Throwable th) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUserActiveStatusFetchError: ");
                    sb.append(th.getMessage());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1854380yFN
                public final void bF(C1733480v6N fetchedResult) {
                    Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                    GroupMemberManager.LJ.clear();
                    for (Map.Entry<String, Long> entry : fetchedResult.LIZ.entrySet()) {
                        if (UserActiveStatusManager.LJJIFFI(entry.getValue().longValue()).getFirst().booleanValue()) {
                            GroupMemberManager.LJ.add(entry.getKey());
                        }
                    }
                    GroupChatMemberListBlock groupChatMemberListBlock = this.a;
                    GroupMemberHorizontalListAdapter groupMemberHorizontalListAdapter2 = groupChatMemberListBlock.B;
                    if (groupMemberHorizontalListAdapter2 != null) {
                        ArrayList<IMMember> list = groupChatMemberListBlock.A;
                        Intrinsics.checkNotNullParameter(list, "list");
                        groupMemberHorizontalListAdapter2.c = list;
                        groupMemberHorizontalListAdapter2.notifyDataSetChanged();
                    }
                }
            }, true);
        }
        if (IMGroupMemberVersionExp.INSTANCE.isEnable(conversationLJII)) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (conversationLJII != null) {
                conversationId2 = conversationLJII.getConversationId();
            }
            c20433414qfLIZ.getClass();
            C20433614qh.LJ().U1(conversationId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatMemberListBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, BuildConfig.VERSION_CODE));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 189));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 186));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 188));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 187));
        this.A = new ArrayList<>();
        this.C = new IMRemoveMemberItem();
        this.D = new IMAddMemberItem();
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 184));
        this.G = 5;
        this.H = 10;
        this.I = new ArrayList<>();
    }
}
