package com.ss.android.ugc.aweme.im.group.impl.open.schema.framework;

import X.InterfaceC1833390xhW;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FollowEachOtherRepository;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupApplyTrackFix2Setting;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.GroupContentAndCollectActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.ActivePublicGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.CommandEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.CreatePublicGroupSchemaHandler;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.CreatePublicGroupSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.EntryLimitSettingSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.GroupContentAndCollectSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.GroupManagementSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.GroupMemberTagPageSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.InvitePublicGroupMemberSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.JoinGroupSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.OtherPublicGroupListSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.ShowPublicGroupActiveDialogParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OpenGroupSchemaFactoryManager {
    public static final List<InterfaceC1833390xhW> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1833390xhW[]{new InterfaceC1833390xhW() { // from class: X.0xhR
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "group_management";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0xhP
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    GroupManagementSchemaParams groupManagementSchemaParams;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if ((schemaParams instanceof GroupManagementSchemaParams) && (groupManagementSchemaParams = (GroupManagementSchemaParams) schemaParams) != null) {
                        String str = groupManagementSchemaParams.conversationId;
                        String str2 = groupManagementSchemaParams.enterFrom;
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                        if (conversationLJII == null) {
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get conversation returns null, conversation id is ");
                            sb.append(str);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get conversation returns null, conversation id is ");
                            sb2.append(str);
                            callback.onError(StringBuilderCache.release(sb2));
                            return;
                        }
                        if (!GroupConfigsManager.LJIIIZ(conversationLJII)) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "operator is neither the group owner nor an administrator");
                            C1745020vOz.LJIIIIZZ(context, C817760Vvn.LJFF(R.string.__res_0x7f11413b), 0, 12);
                            callback.onError("operator is neither the group owner nor an administrator");
                            return;
                        } else {
                            C395710FWs.LIZ(conversationLJII, context, str2);
                            callback.onSuccess();
                            return;
                        }
                    }
                    callback.onError("schemaParams is not a GroupManagementSchemaParams");
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new GroupManagementSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0xhY
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "join_group";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0xjj
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, final C1834780xjl callback) {
                    boolean z;
                    boolean z2;
                    FragmentManager supportFragmentManager;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (schemaParams instanceof JoinGroupSchemaParams) {
                        String str = schemaParams.enterFrom;
                        String str2 = schemaParams.enterMethod;
                        JoinGroupSchemaParams joinGroupSchemaParams = (JoinGroupSchemaParams) schemaParams;
                        int i = joinGroupSchemaParams.secretType;
                        String str3 = joinGroupSchemaParams.conversationId;
                        String str4 = joinGroupSchemaParams.ticket;
                        int i2 = joinGroupSchemaParams.sourceType;
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && i != -1) {
                            Map<String, String> mapLIZIZ = C1833230xhG.LIZIZ(joinGroupSchemaParams.mobExt);
                            Map<String, String> mapLIZIZ2 = C1833230xhG.LIZIZ(joinGroupSchemaParams.verifyExt);
                            Map<String, String> mapLIZIZ3 = C1833230xhG.LIZIZ(joinGroupSchemaParams.addParticipantsExt);
                            if (joinGroupSchemaParams.openChatInFloatMode == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (joinGroupSchemaParams.useActivity == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            C1837060xnR c1837060xnR = new C1837060xnR();
                            C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
                            c1837050xnQ.LJIIIZ = mapLIZIZ;
                            c1837050xnQ.LJIIJJI = mapLIZIZ2;
                            c1837050xnQ.LIZLLL = str4;
                            Integer numValueOf = Integer.valueOf(i);
                            C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
                            c1837050xnQ2.LIZJ = numValueOf;
                            c1837050xnQ2.LJJI = i2;
                            c1837050xnQ2.LIZ = str3;
                            c1837050xnQ2.LJIIZILJ = str;
                            c1837050xnQ2.LJJIL = str2;
                            c1837050xnQ2.LJIJ = mapLIZIZ3;
                            c1837050xnQ2.LJJIII = z;
                            c1837050xnQ2.LJJJ = joinGroupSchemaParams.groupApplyEnterFrom;
                            c1837050xnQ2.LJJIZ = joinGroupSchemaParams.groupApplyEnterMethod;
                            c1837050xnQ2.LJIL = joinGroupSchemaParams.sendXBridgeJoinGroupResultEvent;
                            c1837050xnQ2.LJIJJ = AFLambdaS334S0000000_36.get$arr$(370);
                            if (IMGroupApplyTrackFix2Setting.LIZ()) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                                    if (C1071140ds5.LIZ.contains(entry.getKey())) {
                                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                linkedHashMap.putAll(linkedHashMap2);
                                c1837060xnR.LIZ.LJIIJ = linkedHashMap;
                            }
                            final C1837050xnQ c1837050xnQ3 = c1837060xnR.LIZ;
                            CommandEnterGroupDialog.Companion.getClass();
                            FragmentActivity fragmentActivity = null;
                            final CommandEnterGroupDialog commandEnterGroupDialog = new CommandEnterGroupDialog();
                            if (z2) {
                                if (C337810D6a.LIZ(context, new InterfaceC337820D6b() { // from class: X.0xjk
                                    @Override // X.InterfaceC337820D6b
                                    public final void LIZ(FragmentActivity activity) {
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        CommandEnterGroupDialog commandEnterGroupDialog2 = commandEnterGroupDialog;
                                        FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
                                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                                        commandEnterGroupDialog2.showDialog(supportFragmentManager2, "CommandEnterGroupDialog", c1837050xnQ3);
                                        callback.onSuccess();
                                    }
                                })) {
                                    return;
                                } else {
                                    callback.onError("useActivity is failed");
                                }
                            }
                            if (context instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context;
                            }
                            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                commandEnterGroupDialog.showDialog(supportFragmentManager, "CommandEnterGroupDialog", c1837050xnQ3);
                                callback.onSuccess();
                                return;
                            }
                            IMModuleTag iMModuleTag = IMModuleTag.JOIN_GROUP;
                            IMLog2.LIZJ(iMModuleTag, "the context is not fragmentActivity");
                            Activity validTopActivity = ActivityStack.getValidTopActivity();
                            if (validTopActivity instanceof FragmentActivity) {
                                FragmentManager supportFragmentManager2 = ((FragmentActivity) validTopActivity).getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                                commandEnterGroupDialog.showDialog(supportFragmentManager2, "CommandEnterGroupDialog", c1837050xnQ3);
                                callback.onSuccess();
                                return;
                            }
                            IMLog2.LIZJ(iMModuleTag, "the topActivity is not fragmentActivity");
                            callback.onError("the topActivity is not fragmentActivity");
                            return;
                        }
                        IMLog2.LIZJ(IMModuleTag.JOIN_GROUP, "enterFrom or conversationId or secretType is null");
                        callback.onError("enterFrom or conversationId or secretType is null");
                        return;
                    }
                    callback.onError("schemaParams is not a JoinGroupSchemaParams");
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new JoinGroupSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0xhS
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "create_public_group";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new CreatePublicGroupSchemaHandler();
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new CreatePublicGroupSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0vbd
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "entry_limit_setting";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0vbc
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (!(schemaParams instanceof EntryLimitSettingSchemaParams)) {
                        callback.onError("model is not a EntryLimitSettingSchemaParams");
                        return;
                    }
                    if (context instanceof FragmentActivity) {
                        IMModuleTag iMModuleTag = IMModuleTag.COMMON_SCHEMA;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EntryLimitSettingSchemaHandler Fragment conversation_id : ");
                        EntryLimitSettingSchemaParams entryLimitSettingSchemaParams = (EntryLimitSettingSchemaParams) schemaParams;
                        sb.append(entryLimitSettingSchemaParams.getConversationId());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        GroupEnterLimitFragment groupEnterLimitFragment = new GroupEnterLimitFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("conversation_id", entryLimitSettingSchemaParams.getConversationId());
                        groupEnterLimitFragment.setArguments(bundle);
                        FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, 0, 0, R.anim.__res_0x7f0101b8);
                        fragmentTransactionBeginTransaction.add(groupEnterLimitFragment, "group_enter_limit_fragment");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        callback.onSuccess();
                        return;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.COMMON_SCHEMA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("EntryLimitSettingSchemaHandler Activity conversation_id : ");
                    EntryLimitSettingSchemaParams entryLimitSettingSchemaParams2 = (EntryLimitSettingSchemaParams) schemaParams;
                    sb2.append(entryLimitSettingSchemaParams2.getConversationId());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    String conversationId = entryLimitSettingSchemaParams2.getConversationId();
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    Intent intent = new Intent(context, (Class<?>) GroupEnterLimitActivity.class);
                    intent.putExtra("conversation_id", conversationId);
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    callback.onSuccess();
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new EntryLimitSettingSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0Fdf
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "group_member_tag_page";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0vWd
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    GroupMemberTagPageSchemaParams groupMemberTagPageSchemaParams;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if ((schemaParams instanceof GroupMemberTagPageSchemaParams) && (groupMemberTagPageSchemaParams = (GroupMemberTagPageSchemaParams) schemaParams) != null) {
                        String conversationId = groupMemberTagPageSchemaParams.conversationId;
                        String enterFrom = groupMemberTagPageSchemaParams.enterFrom;
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                        if (conversationLJII == null) {
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get conversation returns null, conversation id is ");
                            sb.append(conversationId);
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get conversation returns null, conversation id is ");
                            sb2.append(conversationId);
                            callback.onError(StringBuilderCache.release(sb2));
                            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11452a), 0, 12);
                            return;
                        }
                        if (!ConversationExtKt.LLIIII(conversationLJII)) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "not isGroupStatusValid");
                            callback.onError("not isGroupStatusValid");
                            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114188), 0, 12);
                            return;
                        }
                        if (!ConversationExtKt.LLJLLIL(conversationLJII)) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "not supportGroupMemberTag");
                            callback.onError("not supportGroupMemberTag");
                            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114188), 0, 12);
                            return;
                        } else {
                            if (!ConversationExtKt.LLILL(conversationLJII) && !ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen()) {
                                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "not isTagSwitchOpen");
                                callback.onError("not isTagSwitchOpen");
                                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114188), 0, 12);
                                return;
                            }
                            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            Bundle bundle = new Bundle();
                            bundle.putString("conversation_id", conversationId);
                            bundle.putString("enter_from", enterFrom);
                            C0FXW.LIZ(context, GroupMemberTagFragment.class, bundle);
                            callback.onSuccess();
                            return;
                        }
                    }
                    callback.onError("schemaParams is not a GroupMemberTagPageSchemaParams");
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new GroupMemberTagPageSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0FEh
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "invite_public_group_member";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0FEI
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if ((context instanceof FragmentActivity) && (schemaParams instanceof InvitePublicGroupMemberSchemaParams)) {
                        String str = ((InvitePublicGroupMemberSchemaParams) schemaParams).conversationId;
                        if (str != null && str.length() != 0) {
                            PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender = new PublicGroupInviteMemberCellRender(str);
                            publicGroupInviteMemberCellRender.LJI = "click_create_group_invite_panel";
                            C390700FDl c390700FDl = C390700FDl.LIZ;
                            C375970Ehs c375970Ehs = new C375970Ehs(c390700FDl, publicGroupInviteMemberCellRender, null, publicGroupInviteMemberCellRender, 12);
                            C0FEK c0fek = new C0FEK();
                            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114699);
                            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                            FollowEachOtherRepository followEachOtherRepository = new FollowEachOtherRepository();
                            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113d8a);
                            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                            String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f11469a);
                            Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                            String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f11469b);
                            Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
                            FansRepository fansRepository = new FansRepository(5);
                            String strLJFF5 = C817760Vvn.LJFF(R.string.__res_0x7f113d8a);
                            Intrinsics.checkNotNullExpressionValue(strLJFF5, "getString(...)");
                            String strLJFF6 = C817760Vvn.LJFF(R.string.__res_0x7f11469d);
                            Intrinsics.checkNotNullExpressionValue(strLJFF6, "getString(...)");
                            FansRepository fansRepository2 = new FansRepository(7);
                            String strLJFF7 = C817760Vvn.LJFF(R.string.__res_0x7f113d89);
                            Intrinsics.checkNotNullExpressionValue(strLJFF7, "getString(...)");
                            String strLJFF8 = C817760Vvn.LJFF(R.string.__res_0x7f11469c);
                            Intrinsics.checkNotNullExpressionValue(strLJFF8, "getString(...)");
                            FansRepository fansRepository3 = new FansRepository(6);
                            String strLJFF9 = C817760Vvn.LJFF(R.string.__res_0x7f113d88);
                            Intrinsics.checkNotNullExpressionValue(strLJFF9, "getString(...)");
                            c0fek.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC390660FDh[]{new C383870Euc(strLJFF, c375970Ehs, followEachOtherRepository, strLJFF2), new C0FDP(strLJFF3, CollectionsKt__CollectionsKt.listOf((Object[]) new C383870Euc[]{new C383870Euc(strLJFF4, c375970Ehs, fansRepository, strLJFF5), new C383870Euc(strLJFF6, c375970Ehs, fansRepository2, strLJFF7), new C383870Euc(strLJFF8, c375970Ehs, fansRepository3, strLJFF9)}))}));
                            String strLJFF10 = C817760Vvn.LJFF(R.string.__res_0x7f114259);
                            Intrinsics.checkNotNullExpressionValue(strLJFF10, "getString(...)");
                            c0fek.LIZIZ = new C390640FDf(strLJFF10, null, Integer.valueOf(R.drawable.im_ic_titlebar_close), 2);
                            String strLJFF11 = C817760Vvn.LJFF(R.string.__res_0x7f11469e);
                            Intrinsics.checkNotNullExpressionValue(strLJFF11, "getString(...)");
                            c0fek.LIZJ = new C375960Ehr(strLJFF11, new C375970Ehs(c390700FDl, publicGroupInviteMemberCellRender, null, null, 24), false, 28);
                            c0fek.LIZLLL = new C375930Eho(null, 3);
                            C0FYY.LIZ((FragmentActivity) context, new C0FEJ(c0fek), true);
                            callback.onSuccess();
                            return;
                        }
                        callback.onError("conversationId is empty");
                        return;
                    }
                    callback.onError("schemaParams is not a InvitePublicGroupMemberSchemaParams");
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new InvitePublicGroupMemberSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0xhU
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "public_group_active_dialog";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0xhV
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (!(schemaParams instanceof ShowPublicGroupActiveDialogParams)) {
                        callback.onError("schemaParams is not a SeePublicGroupActiveStatusParams");
                        return;
                    }
                    C05GM c05gm = ActivePublicGroupDialog.Companion;
                    int i = ((ShowPublicGroupActiveDialogParams) schemaParams).floatMode;
                    String str = schemaParams.enterMethod;
                    c05gm.getClass();
                    C05GM.LIZ(i, context, str);
                    callback.onSuccess();
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new ShowPublicGroupActiveDialogParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0xhX
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "other_public_group_list";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0xhb
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    float fFloatValue;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (schemaParams instanceof OtherPublicGroupListSchemaParams) {
                        String str = schemaParams.enterFrom;
                        OtherPublicGroupListSchemaParams otherPublicGroupListSchemaParams = (OtherPublicGroupListSchemaParams) schemaParams;
                        String str2 = otherPublicGroupListSchemaParams.userId;
                        String str3 = otherPublicGroupListSchemaParams.secUid;
                        if (str3 == null) {
                            str3 = "";
                        }
                        int i = otherPublicGroupListSchemaParams.followStatus;
                        int i2 = otherPublicGroupListSchemaParams.needFloatMode;
                        Float f = otherPublicGroupListSchemaParams.panelHeightBias;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            IMLog2.LIZJ(IMModuleTag.PUBLIC_GROUP_LIST, "open other public group list uid or enterFrom is null");
                            callback.onError("enterFrom or uid is null");
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtra("need_float_mode", i2);
                        intent.putExtra("panel_height_bias", fFloatValue);
                        intent.putExtra("from_user_id", str2);
                        intent.putExtra("from_user_sec_uid", str3);
                        intent.putExtra("follow_status", i);
                        intent.putExtra("enter_from", str);
                        intent.putExtra("enter_method", schemaParams.enterMethod);
                        intent.putExtra("dark_mode", otherPublicGroupListSchemaParams.colorMode);
                        intent.putExtra("enter_position", otherPublicGroupListSchemaParams.enterPosition);
                        intent.putExtra("previous_page", otherPublicGroupListSchemaParams.previousPage);
                        intent.putExtra("group_apply_enter_from", otherPublicGroupListSchemaParams.groupApplyEnterFrom);
                        intent.putExtra("group_apply_enter_method", otherPublicGroupListSchemaParams.groupApplyEnterMethod);
                        intent.putExtra("group_apply_previous_page", otherPublicGroupListSchemaParams.groupApplyPreviousPage);
                        intent.putExtra("last_group_id", otherPublicGroupListSchemaParams.lastGroupId);
                        intent.putExtra("room_id", otherPublicGroupListSchemaParams.groupApplyRoomId);
                        intent.putExtra("search_params", otherPublicGroupListSchemaParams.searchParams);
                        C1839270xr0.LIZIZ.LJIJI(context, intent);
                        callback.onSuccess();
                        return;
                    }
                    callback.onError("schemaParams is not a OtherPublicGroupListSchemaParams");
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new OtherPublicGroupListSchemaParams();
        }
    }, new InterfaceC1833390xhW() { // from class: X.0xhT
        @Override // X.InterfaceC1833390xhW
        public final String LIZJ() {
            return "group_content_and_collect";
        }

        @Override // X.InterfaceC1833390xhW
        public final InterfaceC1833420xhZ LIZ() {
            return new InterfaceC1833420xhZ() { // from class: X.0xhQ
                @Override // X.InterfaceC1833420xhZ
                public final void LIZ(Context context, SchemaParams schemaParams, C1834780xjl callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (!(schemaParams instanceof GroupContentAndCollectSchemaParams)) {
                        callback.onError("model is not a GroupContentAndCollectSchemaParams");
                        return;
                    }
                    GroupContentAndCollectSchemaParams groupContentAndCollectSchemaParams = (GroupContentAndCollectSchemaParams) schemaParams;
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupContentAndCollectSchemaParams.conversationId);
                    if (conversationLJII != null && conversationLJII.isDissolved()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("conversation");
                        sb.append(groupContentAndCollectSchemaParams.conversationId);
                        sb.append(" is dissolved");
                        callback.onError(StringBuilderCache.release(sb));
                        C1745020vOz.LJIIIIZZ(context, C817760Vvn.LJFF(R.string.__res_0x7f1140fa), 0, 12);
                        return;
                    }
                    Intent intent = new Intent(context, (Class<?>) GroupContentAndCollectActivity.class);
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    intent.putExtras(C943590aYM.LIZ(schemaParams));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    callback.onSuccess();
                }
            };
        }

        @Override // X.InterfaceC1833390xhW
        public final SchemaParams LIZIZ() {
            return new GroupContentAndCollectSchemaParams();
        }
    }});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(371));
}
