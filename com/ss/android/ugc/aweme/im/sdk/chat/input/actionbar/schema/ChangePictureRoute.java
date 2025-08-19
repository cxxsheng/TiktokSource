package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0FQE;
import X.C1728280uxz;
import X.C1744080vNT;
import X.C20456814uR;
import X.C522410KUa;
import X.C581660Mkr;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ChangePictureRoute extends BaseActionbarRoute {
    public String actionBarTitle;
    public String conversationId;
    public String enterFrom;
    public String entrance;
    public Integer exchangeLocation = -1;
    public String fromClass;
    public long pfpGroupBatchId;
    public int pfpGroupJoinCount;
    public Long responseMsgId;
    public String responseUuid;
    public String source;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    private final boolean checkReplyValid() {
        boolean z;
        Boolean boolValueOf;
        if (IMExtensionsKt.isNonNullOrEmpty(getParam("exchanging_server_msg_id"))) {
            Message message = PictureSwitchManager.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkReplyValid error:");
            if (message == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", ");
            if (message != null) {
                boolValueOf = Boolean.valueOf(CommonExtKt.LJIILIIL(message));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            IMLog.i(StringBuilderCache.release(sb));
            if (message == null || CommonExtKt.LJIILIIL(message) || message.isSelf()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        String conversationId;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (Intrinsics.areEqual(getParam("exchange_location"), ProfileManager.VERSION)) {
            DefaultFlavorService.LIZIZ().LJJJ();
        }
        Lazy lazy = ImStoryChangeShowExperiment.LIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (!ImStoryChangeShowExperiment.LIZ(conversationId, 2) || sessionInfo == null || sessionInfo.isEnterpriseChat()) {
            return false;
        }
        if (((!sessionInfo.isSingleChat() || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2) && !C581660Mkr.LIZIZ(sessionInfo)) || C0FQE.LIZIZ().isUserEnterprise() || !checkReplyValid()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) throws Resources.NotFoundException {
        Long lValueOf;
        Integer intOrNull;
        Message message;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        this.conversationId = getParam("conversation_id");
        String str = this.conversationId;
        if (str != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            if (ShootTogetherHelper.LJIIL(str, true)) {
                IMLog2.LIZ(IMModuleTag.GROUP_PFP, "群聊已禁言 不支持换图", null);
                return Boolean.FALSE;
            }
        }
        String param = getParam("msg_id");
        if (param != null) {
            lValueOf = Long.valueOf(Long.parseLong(param));
        } else {
            lValueOf = null;
        }
        this.responseMsgId = lValueOf;
        this.responseUuid = getParam(UserBox.TYPE);
        this.enterFrom = getParam("enter_from");
        this.entrance = getParam("entrance");
        this.source = getParam("source");
        this.pfpGroupBatchId = C522410KUa.LIZLLL(0L, getParam("pfp_group_batch_id"));
        this.pfpGroupJoinCount = C522410KUa.LIZIZ(0, getParam("pfp_group_join_count"));
        boolean zAreEqual = Intrinsics.areEqual(getParam("goto_chat_room"), ProfileManager.VERSION);
        this.fromClass = getParam("from_class");
        String param2 = getParam("exchange_location");
        if (param2 != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param2);
        } else {
            intOrNull = null;
        }
        this.exchangeLocation = intOrNull;
        this.actionBarTitle = getParam("action_bar_title");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeMediaRoute from class ");
        sb.append(this.fromClass);
        sb.append(" conversationId ");
        sb.append(this.conversationId);
        sb.append(" responseMsgId ");
        sb.append(this.responseMsgId);
        sb.append(" enterFrom ");
        sb.append(this.enterFrom);
        sb.append(" entrance ");
        sb.append(this.entrance);
        sb.append(" exchangeLocation ");
        sb.append(this.exchangeLocation);
        sb.append(" responseUuid ");
        sb.append(this.responseUuid);
        IMLog.i(StringBuilderCache.release(sb));
        if (!C1728280uxz.LJII(this.conversationId)) {
            String string = context.getResources().getString(R.string.__res_0x7f113c50);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DmtToast.makeNeutralToast(context, string).show();
            return Boolean.FALSE;
        }
        if (!RtcChatCallHelper.LJII() && !RtcChatCallHelper.LJI()) {
            if (Intrinsics.areEqual(getParam("entrance"), "feature_panel")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("feature_panel_");
                sb2.append(this.actionBarTitle);
                this.entrance = StringBuilderCache.release(sb2);
            }
            Intent intent = new Intent(context, (Class<?>) ImPictureSwitchCameraActivity.class);
            String str2 = this.enterFrom;
            if (str2 == null) {
                str2 = "chat";
            }
            intent.putExtra("enter_from", str2);
            intent.putExtra("conversation_id", this.conversationId);
            intent.putExtra("msg_id", this.responseMsgId);
            intent.putExtra(UserBox.TYPE, this.responseUuid);
            String strRelease = this.entrance;
            if (strRelease == null) {
                if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("action_bar_");
                    sb3.append(this.actionBarTitle);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    strRelease = "action_bar";
                }
            }
            intent.putExtra("entrance", strRelease);
            intent.putExtra("goto_chat_room", zAreEqual);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ChangePictureRoute pfpGroupBatchId = ");
            sb4.append(this.pfpGroupBatchId);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb4), null);
            long j = this.pfpGroupBatchId;
            if (j != 0) {
                intent.putExtra("pfp_group_batch_id", j);
            }
            intent.putExtra("pfp_group_join_count", this.pfpGroupJoinCount);
            intent.putExtra("from_photo_exchange_type", getParam("from_photo_exchange_type"));
            appendMsgResponseMobParams(intent);
            intent.putExtra("is_reply_shoot_from_detail", getParam("is_reply_shoot_from_detail"));
            if (IMExtensionsKt.isNonNullOrEmpty(this.source)) {
                intent.putExtra("source", this.source);
            }
            boolean zIsNonNullOrEmpty = IMExtensionsKt.isNonNullOrEmpty(getParam("exchanging_server_msg_id"));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ChangePictureRoute isReply = ");
            sb5.append(zIsNonNullOrEmpty);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb5), null);
            if (zIsNonNullOrEmpty && (message = PictureSwitchManager.j) != null && !CommonExtKt.LJIILIIL(message)) {
                intent.putExtra("msg_id", message.getMsgId());
                if (C20456814uR.LIZIZ(message)) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    long jLIZLLL = GroupPFPHelper.LIZLLL(message);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" ChangePictureRoute acbBatchId = ");
                    sb6.append(jLIZLLL);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb6), null);
                    if (jLIZLLL > 0 && this.pfpGroupBatchId == 0) {
                        intent.putExtra("pfp_group_batch_id", jLIZLLL);
                        intent.putExtra("pfp_group_join_count", GroupPFPHelper.LJI(message));
                    }
                }
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("exchange_location", this.exchangeLocation);
            String str3 = this.conversationId;
            if (str3 != null) {
                long longExtra = intent.getLongExtra("msg_id", 0L);
                LinkScene linkScene = LinkScene.UPLOAD;
                C1744080vNT.LIZ(intent, str3, linkScene);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.conversationId);
                sb7.append(":switch:");
                sb7.append(longExtra);
                C1744080vNT.LJIIJ(intent, StringBuilderCache.release(sb7), linkScene);
            }
            ToolsServiceHelper.LIZJ(context, intent);
            return Boolean.TRUE;
        }
        UIUtils.displayToast(context, R.string.__res_0x7f11babb);
        return Boolean.FALSE;
    }
}
