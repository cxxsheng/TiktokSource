package com.ss.android.ugc.aweme.im.group.impl.business.setting.manager.ui;

import X.AbstractC397400FbL;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1755170vfM;
import X.C1831510xeU;
import X.C1832340xfp;
import X.C1832350xfq;
import X.C1832920xgl;
import X.C1833720xi3;
import X.C1846890y3I;
import X.C20432514qW;
import X.C20433114qc;
import X.C20433414qf;
import X.C20433614qh;
import X.C398280Fcl;
import X.C398730FdU;
import X.C398880Fdj;
import X.C399500Fej;
import X.C399510Fek;
import X.InterfaceC1847080y3b;
import X.InterfaceC398910Fdm;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditSwitchResult;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupApplyEnterBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAutoRemoveExpiredBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAutoSyncHotSellingBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupControlMutualFanDiggBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupEnterReviewBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupLimitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupSetManagerBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.GroupDetailApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsWordsResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupManagerSettingFragment2 extends AbstractC397400FbL {
    public GroupChatBlockWrapper h;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Conversation f10610m;
    public boolean n;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 208));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 207));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 209));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 206));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(555));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_manager_setting";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/manager/ui/GroupManagerSettingFragment2";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupManagerSettingFragment2";
    }

    @Override // X.AbstractC397400FbL, androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public final void onBackStackChanged() throws NumberFormatException {
        super.onBackStackChanged();
        loadData();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NumberFormatException {
        super.onResume();
        loadData();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        GroupChatBlockWrapper groupChatBlockWrapper = this.h;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0Fe6] */
    public final void loadData() throws NumberFormatException {
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.l);
        ((List) this.q.getValue()).clear();
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.l);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJLLLL(conversationLJII2)) {
            ((List) this.q.getValue()).add(9);
        }
        if (GroupConfigsManager.LJLZ(conversationLJII2)) {
            ((List) this.q.getValue()).add(6);
        }
        if (GroupConfigsManager.LJLILLLLZI(conversationLJII2)) {
            ((List) this.q.getValue()).add(10);
        }
        C398730FdU c398730FdU = (C398730FdU) this.p.getValue();
        String str = this.l;
        if (str == null) {
            str = "";
        }
        List<Integer> requestList = (List) this.q.getValue();
        c398730FdU.getClass();
        Intrinsics.checkNotNullParameter(requestList, "requestList");
        c398730FdU.a = str;
        c398730FdU.e = requestList;
        final C398730FdU c398730FdU2 = (C398730FdU) this.p.getValue();
        c398730FdU2.getClass();
        Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(c398730FdU2.a);
        GroupDetailApi.LIZ.getClass();
        GroupDetailApi value = GroupDetailApi.Companion.LIZIZ.getValue();
        long conversationShortId2 = 0;
        if (conversationLJII3 != null) {
            conversationShortId = conversationLJII3.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        C1831510xeU.LIZJ(value.getGroupSettingsWordsResponse(conversationShortId), new ApiObserver<GroupSettingsWordsResponse>() { // from class: X.0FdX
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IMLog2.LIZLLL(IMModuleTag.GROUP_SETTING, "getGroupSettings error", e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupSettingsWordsResponse groupSettingsWordsResponse) {
                c398730FdU2.b.setValue(groupSettingsWordsResponse);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupSettings ");
                sb.append(c398730FdU2.b);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        }, null);
        final C398730FdU c398730FdU3 = (C398730FdU) this.p.getValue();
        c398730FdU3.getClass();
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        long j = Long.parseLong(c398730FdU3.a);
        List<Integer> type = c398730FdU3.e;
        IRequestListener<GroupManageSettingsInfo> iRequestListener = new IRequestListener<GroupManageSettingsInfo>() { // from class: X.0FdW
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupManageInfo Fail the error is ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(GroupManageSettingsInfo groupManageSettingsInfo) {
                if (groupManageSettingsInfo != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result is ");
                    sb.append(groupManageSettingsInfo);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
                c398730FdU3.c.setValue(groupManageSettingsInfo);
            }
        };
        c399500FejLIZ.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C20433614qh.LJIIL().getGroupManageSettingInfo(j, type, iRequestListener, true);
        final C398730FdU c398730FdU4 = (C398730FdU) this.p.getValue();
        c398730FdU4.getClass();
        final Conversation conversationLJII4 = C1723450uqC.LIZ().LJII(c398730FdU4.a);
        if (conversationLJII4 != null) {
            C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
            long conversationShortId3 = conversationLJII4.getConversationShortId();
            int conversationType = conversationLJII4.getConversationType();
            ?? r3 = new IRequestListener<ConversationAuditSwitchResult>() { // from class: X.0Fe6
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ConversationAuditSwitchResult conversationAuditSwitchResult) {
                    Boolean bool;
                    String str2;
                    ConversationAuditSwitchResult conversationAuditSwitchResult2 = conversationAuditSwitchResult;
                    if (conversationAuditSwitchResult2 != null) {
                        bool = conversationAuditSwitchResult2.LIZ;
                    } else {
                        bool = null;
                    }
                    MutableLiveData<Boolean> mutableLiveData = c398730FdU4.d;
                    Boolean bool2 = Boolean.TRUE;
                    mutableLiveData.setValue(Boolean.valueOf(Intrinsics.areEqual(bool, bool2)));
                    Conversation conversation = conversationLJII4;
                    if (conversation != null) {
                        if (Intrinsics.areEqual(bool, bool2)) {
                            str2 = "true";
                        } else {
                            str2 = "false";
                        }
                        ConversationExtKt.LLLFZ(conversation, "audit_switch", str2, null);
                    }
                }
            };
            c20432514qWLIZ.getClass();
            C20433614qh.LIZLLL().v(conversationType, conversationShortId3, r3);
        }
        C1832920xgl c1832920xgl = (C1832920xgl) this.o.getValue();
        if (conversationLJII != null) {
            conversationShortId2 = conversationLJII.getConversationShortId();
        }
        c1832920xgl.Yk1(Integer.parseInt(ConversationExtKt.LJJJJ(conversationLJII)), conversationShortId2, null);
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
        FragmentManager childFragmentManager;
        InterfaceC398910Fdm<C1755170vfM> c1832340xfp;
        String string2;
        String conversationId;
        String conversationId2;
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        final Map groupConfigMap = null;
        if (arguments != null && arguments.getSerializable("conversation") != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                serializable = arguments2.getSerializable("conversation");
            } else {
                serializable = null;
            }
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.bytedance.im.core.model.Conversation");
            this.f10610m = (Conversation) serializable;
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null && arguments3.getString("conversation_id") != null) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                Bundle arguments4 = getArguments();
                if (arguments4 != null) {
                    string = arguments4.getString("conversation_id");
                } else {
                    string = null;
                }
                this.f10610m = c20433414qfLIZ.LJII(string);
            }
        }
        Bundle arguments5 = getArguments();
        int i = 0;
        if (arguments5 != null) {
            this.n = arguments5.getBoolean("live_half_screen");
            arguments5.getInt("fragment_container");
            arguments5.getInt("parent_height", 0);
        }
        Conversation conversation = this.f10610m;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            Conversation conversation2 = this.f10610m;
            if (conversation2 != null) {
                conversationId2 = conversation2.getConversationId();
            } else {
                conversationId2 = null;
            }
            this.l = conversationId2;
            Conversation conversation3 = this.f10610m;
            Intrinsics.checkNotNull(conversation3);
            String conversationId3 = conversation3.getConversationId();
            Intrinsics.checkNotNull(conversationId3);
            C1754620veT.LIZ(conversationId3);
        } else {
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
                childFragmentManager.popBackStack();
            }
        }
        final String str = this.l;
        if (str != null) {
            C398880Fdj c398880Fdj = new C398880Fdj();
            c398880Fdj.LIZIZ = this;
            c398880Fdj.LIZJ = str;
            c398880Fdj.LJ = new C1755170vfM();
            if (C1832350xfq.LIZIZ(str)) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "create processor Dynamic - Setting", null);
                IMGroupChatConf iMGroupChatConfLIZIZ = C1833720xi3.LIZIZ();
                if (iMGroupChatConfLIZIZ != null) {
                    groupConfigMap = iMGroupChatConfLIZIZ.getManagePageLayout();
                }
                c1832340xfp = new C1832340xfp(str, "setting", groupConfigMap);
            } else {
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "create processor Old - Setting", null);
                GroupConfig groupConfigLIZIZ = MessageConfManager.LIZIZ();
                if (groupConfigLIZIZ != null) {
                    groupConfigMap = groupConfigLIZIZ.getGroupConfigMap();
                }
                c1832340xfp = new InterfaceC398910Fdm<C1755170vfM>(str, groupConfigMap) { // from class: X.0xkP
                    public final String LIZ;
                    public final Map<String, GroupSettingConfig> LIZIZ;

                    @Override // X.InterfaceC398910Fdm
                    public final void LIZ(C1755170vfM rootBlock) {
                        GroupSettingConfig groupSettingConfig;
                        Map<String, GroupSettingItem> configItemMap;
                        Conversation conversationLJII;
                        Member member;
                        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                        String strLJJJJ = ConversationExtKt.LJJJJ(C1723450uqC.LIZ().LJII(this.LIZ));
                        Map<String, GroupSettingConfig> map = this.LIZIZ;
                        if (map != null && (groupSettingConfig = map.get(strLJJJJ)) != null && (configItemMap = groupSettingConfig.getConfigItemMap()) != null && (conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ)) != null) {
                            C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
                            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                            if (GroupConfigsManager.LLF(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI, new GroupLimitBlock(C1835160xkN.LIZ("18", configItemMap)));
                            }
                            if (GroupConfigsManager.LJZ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI, new GroupEnterReviewBlock(new C0FQ7("进群审批", null, 0, 62)));
                            }
                            Member member2 = conversationLJII.getMember();
                            if ((member2 != null && member2.getRole() == GroupRole.OWNER.getValue()) || ((member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.MANAGER.getValue())) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI, new GroupApplyEnterBlock(new C0FQ7("进群申请", null, ConversationExtKt.LLILL(conversationLJII) ? 1 : 0, 46)));
                            }
                            if (GroupConfigsManager.LLII(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI, new C394680FSt(C1835160xkN.LIZ("19", configItemMap)));
                            }
                            C1755220vfR.LIZ(c1755200vfPLJJJI, "进群管理", false);
                            C1755200vfP c1755200vfPLJJJI2 = rootBlock.LJJJI();
                            if (GroupConfigsManager.LLFII(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI2, new C399490Fei(new C0FQ7("仅群主和管理员可修改群名/群头像", null, 0, 62)));
                            }
                            C1755220vfR.LIZ(c1755200vfPLJJJI2, "权限管理", false);
                            C1755200vfP c1755200vfPLJJJI3 = rootBlock.LJJJI();
                            if (GroupConfigsManager.LJLLJ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI3, new C399460Fef(new C0FQ7("新成员可查看历史消息", null, 0, 62)));
                            }
                            if (GroupConfigsManager.LJIILL(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI3, new C395730FWu(C1835160xkN.LIZ("23", configItemMap)));
                            }
                            if (GroupConfigsManager.LJLZ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI3, new GroupControlMutualFanDiggBlock(C1835160xkN.LIZ("28", configItemMap)));
                            }
                            C1755220vfR.LIZ(c1755200vfPLJJJI3, "消息管理", false);
                            C1755200vfP c1755200vfPLJJJI4 = rootBlock.LJJJI();
                            if (GroupConfigsManager.LLIIIJ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI4, new GroupSetManagerBlock(new C0FQ7("设置管理员", null, 0, 62)));
                            }
                            if (ConversationExtKt.LLILLIZIL(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI4, new C0FPF(new C0FQ7("移除群成员", null, 0, 62)));
                            }
                            if (GroupConfigsManager.LJIIIIZZ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI4, new C561950LuA(new C0FQ7("管理营销群成员", null, 0, 62)));
                            }
                            if (GroupConfigsManager.LJIIL(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI4, new C0FXX(C1835160xkN.LIZ("35", configItemMap)));
                            }
                            if (GroupConfigsManager.LJLLLL(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI4, new GroupAutoRemoveExpiredBlock(C1835160xkN.LIZ("32", configItemMap)));
                            }
                            C1755220vfR.LIZ(c1755200vfPLJJJI4, "成员管理", false);
                            if (GroupConfigsManager.LJIILLIIL(conversationLJII)) {
                                rootBlock.LJJJI().LJJIIZ(new C395880FXj(new C0FQ7("人数升级", null, 0, 62)), true);
                            }
                            if (ConversationExtKt.LLILL(conversationLJII) && ConversationExtKt.LLILZ(conversationLJII)) {
                                rootBlock.LJJJI().LJJIIZ(new C0FEU(new C0FQ7("转让群主", null, 0, 62)), true);
                            }
                            C1755200vfP c1755200vfPLJJJI5 = rootBlock.LJJJI();
                            if (GroupConfigsManager.LJJIIJ(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI5, new C394670FSs(C1835160xkN.LIZ("22", configItemMap)));
                            }
                            if (GroupConfigsManager.LJIJJLI(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI5, new C394660FSr(C1835160xkN.LIZ("21", configItemMap)));
                            }
                            if (GroupConfigsManager.LJLILLLLZI(conversationLJII)) {
                                C1755200vfP.LJJJI(c1755200vfPLJJJI5, new GroupAutoSyncHotSellingBlock(C1835160xkN.LIZ("36", configItemMap)));
                            }
                            C1755220vfR.LIZ(c1755200vfPLJJJI5, "动态同步管理", false);
                            Member member3 = conversationLJII.getMember();
                            if (member3 != null) {
                                member3.getRole();
                            }
                            if (GroupConfigsManager.LJFF(conversationLJII)) {
                                C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupDissolveBlock(C1835160xkN.LIZ("43", configItemMap)));
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "conversationId");
                        this.LIZ = str;
                        this.LIZIZ = groupConfigMap;
                    }
                };
            }
            c398880Fdj.LIZLLL = c1832340xfp;
            c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.MANAGER);
            Bundle arguments6 = getArguments();
            if (arguments6 == null || (string2 = arguments6.getString("enter_from")) == null) {
                string2 = "chat_setting";
            }
            c398880Fdj.LIZIZ("enter_from", string2);
            GroupChatBlockWrapper groupChatBlockWrapperLIZ = c398880Fdj.LIZ();
            this.h = groupChatBlockWrapperLIZ;
            Bundle arguments7 = getArguments();
            if (arguments7 != null) {
                i = arguments7.getInt("fragment_container");
            }
            Integer value = Integer.valueOf(i);
            Intrinsics.checkNotNullParameter(value, "value");
            groupChatBlockWrapperLIZ.LJ.LJIILLIIL().LJI("fragment_container", value);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewLIZIZ;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = ((ImTextTitleBar) this.j.getValue()).N;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ((ImTextTitleBar) this.j.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0Fe4
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        if (this.n) {
            ((ImTextTitleBar) this.j.getValue()).LIZ();
        }
        ViewGroup viewGroup = (ViewGroup) this.k.getValue();
        GroupChatBlockWrapper groupChatBlockWrapper = this.h;
        if (groupChatBlockWrapper != null) {
            viewLIZIZ = groupChatBlockWrapper.LIZIZ((ViewGroup) this.k.getValue());
        } else {
            viewLIZIZ = null;
        }
        viewGroup.addView(viewLIZIZ);
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f06011b;
        } else {
            i = R.color.__res_0x7f060123;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.root_view)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
        }
        IV();
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ((ImTextTitleBar) this.j.getValue());
            ((View) this.k.getValue()).setPadding(0, UExKt.LIZIZ(8), 0, UExKt.LIZIZ(18));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846890y3I.LIZ)), R.layout.__res_0x7f0d181c, viewGroup, false);
    }
}
