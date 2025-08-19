package com.ss.android.ugc.aweme.im.internal;

import X.C0FEA;
import X.C0FQE;
import X.C1451405fR;
import X.C1723450uqC;
import X.C1748480vUZ;
import X.C1753440vcZ;
import X.C1753970vdQ;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1754320vdz;
import X.C1835430xko;
import X.C1836160xlz;
import X.C1838230xpK;
import X.C1838770xqC;
import X.C1839330xr6;
import X.C1845010y0G;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C397310FbC;
import X.C557210LmW;
import X.InterfaceC559030LpS;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.F2fCreateGroupClosePanelSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.ChatMediaFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.HistoryMediaActivity;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.picker.PublicGroupPageDataSource;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupMemberSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.GroupOwnerMsgActivity;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupService implements IGroupService {
    public static volatile GroupService LIZIZ;
    public final int LIZ = 2;

    public static GroupService LIZ() {
        if (LIZIZ == null) {
            synchronized (GroupService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GroupService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final int LJIL() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final PublicGroupPageDataSource LJIILIIL() {
        return new PublicGroupPageDataSource();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final boolean LJIIJJI() {
        return ((Boolean) F2fCreateGroupClosePanelSettings.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final List<C1836160xlz> LJJIIJZLJL() {
        List<C1836160xlz> list;
        C1754320vdz c1754320vdzLIZIZ = C1845010y0G.LIZIZ();
        if (c1754320vdzLIZIZ == null || (list = c1754320vdzLIZIZ.LIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final Conversation LJIJ(String str) {
        return C1838770xqC.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIJIIJI(Conversation conversation) {
        ChatProfileLogger.LJII(conversation, "msg_setting_card");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final boolean LJJIJIIJIL(IMContact iMContact) {
        return C1838770xqC.LJIIIIZZ(iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final int LJII(Set<IMContact> set) {
        CreateGroupShareUtil.LIZ.getClass();
        return CreateGroupShareUtil.LJFF(set);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIJI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1838770xqC.LIZIZ.getClass();
        C1753440vcZ.LIZIZ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIJJLI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1748480vUZ.LIZIZ(conversation, 100700);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIFFI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1748480vUZ.LIZIZ(conversation, 100131);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final UrlModel LJJII(Conversation conversation) {
        C1838770xqC.LIZ.getClass();
        return C1835430xko.LIZIZ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIII(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof GroupMemberSelectViewHolder) {
            ((GroupMemberSelectViewHolder) holder).onViewAttachedToWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final String LJJIIJ(Conversation conversation) {
        C1838770xqC.LIZ.getClass();
        return C1835430xko.LIZ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIIIZ(CreateGroupParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.getCallFrom(), "unknown")) {
            params.setFrom("GroupService");
        }
        CreateGroupHelper.LIZ.getClass();
        CreateGroupHelper.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIIZILJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1753970vdQ.LIZIZ.getClass();
        C1748480vUZ.LIZIZ(conversation, 100122);
        C1748480vUZ.LIZIZ(conversation, 100123);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Keva repo = Keva.getRepo("GroupMuteGuide");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZIZ().getUid());
        sb.append('_');
        sb.append(conversation.getConversationId());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FQE.LIZIZ().getUid());
        sb2.append('_');
        sb2.append(conversation.getConversationId());
        sb2.append("_reminder");
        String strRelease2 = StringBuilderCache.release(sb2);
        boolean z = repo.getBoolean(strRelease, false);
        boolean z2 = repo.getBoolean(strRelease2, false);
        if (z) {
            if (!z2 && conversation.isMute()) {
                if (ConversationExtKt.LLILLJJLI(conversation)) {
                    C1753970vdQ.LIZIZ.getClass();
                    C1748480vUZ.LIZ(conversation, 3);
                } else {
                    C1753970vdQ.LIZIZ.getClass();
                    C1748480vUZ.LIZ(conversation, 2);
                }
                repo.storeBoolean(strRelease2, true);
                return;
            }
            return;
        }
        C1753970vdQ.LIZIZ.getClass();
        C1748480vUZ.LIZ(conversation, 3);
        repo.storeBoolean(strRelease, true);
        repo.storeBoolean(strRelease2, true);
        IMLog.i("addGroupMuteCard Successful");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJI(String str, String str2) {
        C1838230xpK.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final List LJJIIZ(String str, List list) {
        return C397310FbC.LIZ(str, list, true);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final SelfFansGroupResponse LJIILLIIL(Long l, Integer num) {
        CreatorFansGroupApi.LIZ.getClass();
        return CreatorFansGroupApi.Companion.LIZ().getSelfFansGroup(l, "SelfPublicGroupDataSource", null, null, null, num).get();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIJJ(Context context, String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intent intent = new Intent(context, (Class<?>) GroupOwnerMsgActivity.class);
        intent.putExtra("conversation_id", conversationId);
        intent.putExtra("enter_from", "GroupSpecificMsgView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIILJJIL(SystemContent systemContent, String str) {
        SystemContent.Key key;
        SystemContent.Key key2;
        String str2;
        String strLIZ;
        SystemContent.Key key3;
        SystemContent.Key key4;
        Map<String, String> extra;
        SystemContent.Key key5;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (systemContent != null && systemContent.getType() == 9994) {
            if (conversationLJII != null && conversationLJII.isMute()) {
                if (ConversationExtKt.LLILLJJLI(conversationLJII)) {
                    systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f114731));
                    SystemContent.Key[] template = systemContent.getTemplate();
                    if (template != null && (key5 = template[0]) != null) {
                        key5.setName(C0FEA.LIZ(R.string.__res_0x7f114733));
                    }
                } else {
                    SystemContent.Key[] template2 = systemContent.getTemplate();
                    if (template2 != null && (key4 = template2[0]) != null && (extra = key4.getExtra()) != null) {
                        str2 = extra.get("_reminder");
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f114730);
                    } else {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f1144da);
                    }
                    systemContent.setTips(strLIZ);
                    SystemContent.Key[] template3 = systemContent.getTemplate();
                    if (template3 != null && (key3 = template3[0]) != null) {
                        key3.setName(C0FEA.LIZ(R.string.__res_0x7f114732));
                    }
                }
            } else {
                systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f1144d9));
                SystemContent.Key[] template4 = systemContent.getTemplate();
                if (template4 != null && (key = template4[0]) != null) {
                    key.setName(C0FEA.LIZ(R.string.__res_0x7f114604));
                }
            }
            SystemContent.Key[] template5 = systemContent.getTemplate();
            if (template5 != null && (key2 = template5[0]) != null) {
                key2.setLink("GroupMsgReminderSettingDialog");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIJIL(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C557210LmW.LIZ(activity, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final ImShareGroupDialog LJJ(FragmentActivity fragmentActivity, String str, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        ImShareGroupDialog imShareGroupDialog = new ImShareGroupDialog(fragmentActivity);
        C1451405fR.LIZ(imShareGroupDialog, 17, C1754270vdu.LIZIZ().LJJJIL(fragmentActivity, true, false));
        imShareGroupDialog.initData(str, mobParams, "chat");
        return imShareGroupDialog;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJIIZI(CheckMsgInfo checkMsgInfo, FragmentActivity context, String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1754310vdy.LIZ.getClass();
        CreateGroupHelper.LJ(checkMsgInfo, context, conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final GroupInviteAiPanelDialog LJIIL(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        GroupInviteAiPanelDialog groupInviteAiPanelDialog = new GroupInviteAiPanelDialog(fragmentActivity);
        C1451405fR.LIZ(groupInviteAiPanelDialog, 17, C1754270vdu.LIZIZ().LJJJIL(fragmentActivity, true, false));
        groupInviteAiPanelDialog.initData(str, str2, str3);
        return groupInviteAiPanelDialog;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIIJ(Context context, String conversationId, String title, int i, String enterMethod) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (conversationId.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("chat_type", str);
            C1866710yZG.LJFF("chat_detai_video_pic_click", c1849320y7D.builder());
            Intent intent = new Intent(context, (Class<?>) HistoryMediaActivity.class);
            intent.putExtra("conversionId", conversationId);
            int i2 = ChatMediaFragment.k;
            intent.putExtra("allow_msg_type", i);
            intent.putExtra(MiPushMessage.KEY_TITLE, title);
            intent.putExtra("enter_method", enterMethod);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJIILL(String str, boolean z, String str2, String str3, String str4, String str5, Map map) {
        String str6;
        if (z) {
            str6 = "success";
        } else {
            str6 = "failure";
        }
        C1848800y6N.LJJIJ(str, str6, str2, str3, str4, null, str5, null, null, null, null, null, map, 63488);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IGroupService
    public final void LJJI(Activity activity, String cid, String clickFrom, boolean z, int i, StartIMSingleCallParams.ApplyEffectParams applyEffectParams, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(27, null);
        builderLIZ.LIZ.A = cid;
        builderLIZ.LIZIZ(clickFrom, "click_from");
        builderLIZ.LIZIZ(Boolean.valueOf(z), "is_game_call");
        String enterFrom = xrMobParams.getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        builderLIZ.LIZIZ(enterFrom, "xr_mob_enter_from");
        String enterMethod = xrMobParams.getEnterMethod();
        if (enterMethod != null) {
            str = enterMethod;
        }
        builderLIZ.LIZIZ(str, "xr_mob_enter_method");
        builderLIZ.LIZIZ(Integer.valueOf(i), "voip_type");
        builderLIZ.LIZIZ(Boolean.TRUE, "auto_select_online_member");
        PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIJIL();
        builderLIZ.LIZIZ(3, "voip_invite_panel_type");
        if (applyEffectParams != null) {
            builderLIZ.LIZIZ(applyEffectParams.getSelfApplyEffect(), "selfApplyEffect");
        }
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.D = 231;
        C1839330xr6.LIZ(activity, enterRelationParams);
    }
}
