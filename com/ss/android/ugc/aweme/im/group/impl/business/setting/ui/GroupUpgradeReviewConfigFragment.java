package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC397400FbL;
import X.C0FDY;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1755170vfM;
import X.C1832920xgl;
import X.InterfaceC1710110uUg;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupUpgradeReviewConfigFragment extends AbstractC397400FbL implements InterfaceC1710110uUg {
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 368));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 369));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 370));
    public ConversationModelImpl l;

    /* renamed from: m, reason: collision with root package name */
    public C0FDY f10627m;
    public C1755170vfM n;
    public String o;
    public GroupUpgradeInfoResponse p;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_upgrade_review";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupUpgradeReviewConfigFragment";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupUpgradeReviewConfigFragment";
    }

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

    @Override // X.AbstractC397400FbL, androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public final void onBackStackChanged() {
        super.onBackStackChanged();
        loadData();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        loadData();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.l;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final void loadData() {
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.o);
        C1832920xgl c1832920xgl = (C1832920xgl) this.k.getValue();
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        c1832920xgl.Yk1(Integer.parseInt(ConversationExtKt.LJJJJ(conversationLJII)), conversationShortId, null);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        GroupUpgradeInfoResponse groupUpgradeInfoResponse;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        this.o = string;
        if (string != null && string.length() != 0) {
            String str = this.o;
            Intrinsics.checkNotNull(str);
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
            this.l = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this);
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                serializable = arguments2.getSerializable("group_upgrade_info_response");
            }
            if (!(serializable instanceof GroupUpgradeInfoResponse) || (groupUpgradeInfoResponse = (GroupUpgradeInfoResponse) serializable) == null) {
                groupUpgradeInfoResponse = new GroupUpgradeInfoResponse();
            }
            this.p = groupUpgradeInfoResponse;
            return;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "conversationId Is NullOrEmpty");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        C1755170vfM c1755170vfM;
        if (conversation != null && (c1755170vfM = this.n) != null) {
            c1755170vfM.onUpdateConversation(conversation, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0233 A[PHI: r7
      0x0233: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:56:0x016e, B:58:0x0174] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0170 A[PHI: r7
      0x0170: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:56:0x016e, B:54:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r16, android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeReviewConfigFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1825, viewGroup, false);
    }
}
