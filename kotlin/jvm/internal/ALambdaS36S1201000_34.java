package kotlin.jvm.internal;

import X.C1721670unK;
import X.C1721850unc;
import X.C1723450uqC;
import X.C1729980v0j;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20553215Nv;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS36S1201000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S1201000_34 aLambdaS36S1201000_34) {
        GroupSession.Companion.LIZ((Context) aLambdaS36S1201000_34.l1, aLambdaS36S1201000_34.s0, aLambdaS36S1201000_34.i3, "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S1201000_34 aLambdaS36S1201000_34) {
        String strLIZJ;
        String strLIZLLL;
        String conversationId;
        IMUser singleChatFromUser;
        List<StraExitConfig> listLJFF;
        String singleChatFromUserId;
        String str;
        String enterFromForMob;
        Integer num;
        boolean z;
        String str2;
        String enterFromForMob2;
        String enterMethodForMob;
        List<Long> singleChatFromRoleIds;
        IMUser singleChatFromUser2;
        String str3;
        Long lValueOf;
        String str4;
        Map<String, String> logExtras;
        String value;
        Triple<Integer, Integer, String> tripleLJIIJ;
        SessionInfo sessionInfo;
        Long lValueOf2;
        String str5;
        SessionInfo sessionInfo2;
        SessionInfo sessionInfo3;
        SessionInfo sessionInfo4;
        List<Long> roleIds;
        SessionInfo sessionInfo5;
        SessionInfo sessionInfo6;
        ActionbarButtonConf actionbarButtonConf;
        SessionInfo sessionInfo7;
        SessionInfo sessionInfo8;
        C1721670unK data = (C1721670unK) aLambdaS36S1201000_34.l1;
        String showType = aLambdaS36S1201000_34.s0;
        int i = aLambdaS36S1201000_34.i3;
        SessionInfo sessionInfo9 = ((BaseActionbarViewHolder) aLambdaS36S1201000_34.l2).e;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(showType, "showType");
        String strLJFF = ActionbarMobHelper.LJFF(data, showType);
        InputPanelParams inputPanelParams = data.LJIIIZ;
        String strLJ = "";
        if (inputPanelParams == null) {
            strLIZJ = "";
        } else {
            strLIZJ = inputPanelParams.LIZJ();
        }
        InputPanelParams inputPanelParams2 = data.LJIIIZ;
        if (inputPanelParams2 == null || (strLIZLLL = inputPanelParams2.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        InputPanelParams inputPanelParams3 = data.LJIIIZ;
        if (inputPanelParams3 != null) {
            strLJ = inputPanelParams3.LJ();
        }
        InputPanelParams inputPanelParams4 = data.LJIIIZ;
        if (inputPanelParams4 != null && (sessionInfo8 = inputPanelParams4.LIZ) != null) {
            conversationId = sessionInfo8.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        InputPanelParams inputPanelParams5 = data.LJIIIZ;
        if (inputPanelParams5 != null && (sessionInfo7 = inputPanelParams5.LIZ) != null) {
            singleChatFromUser = sessionInfo7.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        if (sessionInfo9 != null && sessionInfo9.isFormatChat()) {
            ActionbarMobHelper.LJI(data, i, sessionInfo9, true);
        }
        C1721850unc c1721850unc = data.LJJII;
        if (c1721850unc != null && (actionbarButtonConf = c1721850unc.LJJI) != null) {
            listLJFF = actionbarButtonConf.LJFF();
        } else {
            listLJFF = null;
        }
        C1729980v0j.LIZ(conversationId, listLJFF);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        InputPanelParams inputPanelParams6 = data.LJIIIZ;
        if (inputPanelParams6 != null && (sessionInfo6 = inputPanelParams6.LIZ) != null) {
            singleChatFromUserId = sessionInfo6.getSingleChatFromUserId();
        } else {
            singleChatFromUserId = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        c1849320y7D.LJJIFFI("from_user_id", platformAbility.getAccount().getCurUserId());
        c1849320y7D.LJJIFFI("chat_type", strLIZJ);
        c1849320y7D.LJIL(i + 1, "button_index");
        c1849320y7D.LJJIFFI("page_name", "chat");
        c1849320y7D.LJJIFFI("style", "fill");
        c1849320y7D.LJJIFFI("show_type", strLJFF);
        c1849320y7D.LJJIFFI("click_type", data.LJIILL);
        c1849320y7D.LJJIFFI("emoji_id", data.LJIILLIIL);
        c1849320y7D.LJIL(ActionbarMobHelper.LJ(data), "clue_tool");
        if (IMExtensionsKt.isNonNullOrEmpty(data.LJI)) {
            str = data.LJI;
        } else {
            str = data.LJIJ;
        }
        c1849320y7D.LJJIFFI("button_name", str);
        InputPanelParams inputPanelParams7 = data.LJIIIZ;
        if (inputPanelParams7 != null && (sessionInfo5 = inputPanelParams7.LIZ) != null) {
            enterFromForMob = sessionInfo5.getEnterFromForMob();
        } else {
            enterFromForMob = null;
        }
        c1849320y7D.LJJIFFI("enter_from", enterFromForMob);
        C1721850unc c1721850unc2 = data.LJJII;
        if (c1721850unc2 != null) {
            num = c1721850unc2.LIZ;
        } else {
            num = null;
        }
        c1849320y7D.LJI(num, "button_action_type");
        if (singleChatFromUser != null && (roleIds = singleChatFromUser.getRoleIds()) != null && roleIds.contains(5L)) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "0";
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_life_account_chat", str2);
        InputPanelParams inputPanelParams8 = data.LJIIIZ;
        if (inputPanelParams8 != null && (sessionInfo4 = inputPanelParams8.LIZ) != null) {
            enterFromForMob2 = sessionInfo4.getEnterFromForMob();
        } else {
            enterFromForMob2 = null;
        }
        c1849320y7D.LJJIFFI("chat_enter_page", enterFromForMob2);
        InputPanelParams inputPanelParams9 = data.LJIIIZ;
        if (inputPanelParams9 != null && (sessionInfo3 = inputPanelParams9.LIZ) != null) {
            enterMethodForMob = sessionInfo3.getEnterMethodForMob();
        } else {
            enterMethodForMob = null;
        }
        c1849320y7D.LJJIFFI("chat_enter_method", enterMethodForMob);
        InputPanelParams inputPanelParams10 = data.LJIIIZ;
        if (inputPanelParams10 != null && (sessionInfo2 = inputPanelParams10.LIZ) != null) {
            singleChatFromRoleIds = sessionInfo2.getSingleChatFromRoleIds();
        } else {
            singleChatFromRoleIds = null;
        }
        c1849320y7D.LJI(singleChatFromRoleIds, "peer_role_ids");
        if (IMExtensionsKt.isNonNullOrEmpty(strLIZLLL)) {
            c1849320y7D.LJJIFFI("group_type", strLIZLLL);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(strLJ)) {
            c1849320y7D.LJJIFFI("is_host", strLJ);
        }
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            if (!ConversationExtKt.LLILL(conversationLJII)) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_group_owner", str5);
        }
        ActionbarMobHelper.LIZ(c1849320y7D, data);
        User curUser = platformAbility.getAccount().getCurUser();
        if (platformAbility.getEnterprise().isEnterpriseVerified(curUser)) {
            str6 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_enterprise", str6);
        if (Intrinsics.areEqual(ProfileManager.VERSION, str6)) {
            c1849320y7D.LJJIFFI("role_id", platformAbility.getEnterprise().LIZJ(curUser));
            c1849320y7D.LJJIFFI("page_name", "chat");
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII2 != null) {
                lValueOf2 = Long.valueOf(conversationLJII2.getConversationShortId());
            } else {
                lValueOf2 = null;
            }
            c1849320y7D.LJI(lValueOf2, "conv_short_id");
        }
        InputPanelParams inputPanelParams11 = data.LJIIIZ;
        if (inputPanelParams11 != null && (sessionInfo = inputPanelParams11.LIZ) != null) {
            singleChatFromUser2 = sessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser2 = null;
        }
        IImUtilService utilService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService();
        if (utilService != null && (tripleLJIIJ = utilService.LJIIJ(singleChatFromUser2)) != null) {
            c1849320y7D.LJIL(tripleLJIIJ.getSecond().intValue(), "relation_tag");
            c1849320y7D.LJJIFFI("im_role_id", tripleLJIIJ.getThird());
        }
        if (data.LIZ == 38) {
            platformAbility.getMiniApp().LJI(data.LJIIIIZZ, c1849320y7D);
        }
        if (Intrinsics.areEqual(data.LIZJ, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113acb)) || Intrinsics.areEqual(data.LJI, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113acb))) {
            Pair<Integer, Integer> pairLJIJI = C20553215Nv.LIZIZ.LJIJI(conversationId);
            c1849320y7D.LJIL(pairLJIJI.getFirst().intValue(), "streak_status");
            c1849320y7D.LJIL(pairLJIJI.getSecond().intValue(), "streak_monster_status");
        }
        Map<String, String> map = data.LJIL;
        if (map != null && !map.isEmpty()) {
            Map<String, String> map2 = data.LJIL;
            Intrinsics.checkNotNull(map2);
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (entry.getKey().length() > 0 && (value = entry.getValue()) != null && value.length() != 0) {
                    c1849320y7D.LJJIFFI(entry.getKey(), entry.getValue());
                }
            }
        }
        if (sessionInfo9 != null && (logExtras = sessionInfo9.getLogExtras()) != null) {
            str3 = logExtras.get(MiPushMessage.KEY_EXTRA);
        } else {
            str3 = null;
        }
        c1849320y7D.LJJIFFI("extra_data", str3);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
            c1849320y7D.LJJIFFI("group_id", conversationLJII.getConversationId());
        }
        Map<String, String> map3 = data.LJIJJLI;
        if (map3 != null && (str4 = map3.get("emoji_source")) != null) {
            c1849320y7D.LJJIFFI("emoji_source", str4);
        }
        c1849320y7D.LJJIFFI("params_for_special", "hamlet");
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        c1849320y7D.LJI(lValueOf, "conv_short_id");
        ActionbarMobHelper.LIZIZ(c1849320y7D, data);
        C1866710yZG.LJFF("chat_action_bar_click", c1849320y7D.builder());
        ActionbarMobHelper.LJIIIIZZ(ActionbarMobHelper.MobEventType.BUTTON_CLICK.getType(), conversationId, data.LJIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1201000_34(String str, Context context, int i, Conversation conversation, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = context;
        this.i3 = i;
        this.l2 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1201000_34(C1721670unK c1721670unK, String str, int i, BaseActionbarViewHolder baseActionbarViewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1721670unK;
        this.s0 = str;
        this.i3 = i;
        this.l2 = baseActionbarViewHolder;
    }
}
