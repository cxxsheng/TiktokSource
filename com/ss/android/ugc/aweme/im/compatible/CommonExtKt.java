package com.ss.android.ugc.aweme.im.compatible;

import X.C0FQE;
import X.C1723450uqC;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C1748700vUv;
import X.C1750310vXW;
import X.C1754270vdu;
import X.C20433614qh;
import X.C20456814uR;
import X.C579310Mh4;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.EditInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCameraSupportLivePhotoDisplayExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.setting.ImHidingMessageTypeLimitSettings;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class CommonExtKt {
    public static final boolean LIZ() {
        return PlatformAbility.LIZIZ.getContact().LIZ();
    }

    public static final boolean LJJIII(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        return sharePackage.getExtras().getBoolean("is_from_system_share");
    }

    public static final boolean LJJJIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        return sharePackage.getExtras().getBoolean("from_third_part");
    }

    public static final boolean LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 8400 || num.intValue() == 8401) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final int LJ(Message message) {
        String str;
        Integer intOrNull;
        if (message == null || (str = message.getLocalExt().get("coupon_status")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return 5;
        }
        return intOrNull.intValue();
    }

    public static final boolean LJI(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual("31", message.getExt().get("a:hint_type"));
    }

    public static final LifecycleOwner LJIIIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        C579310Mh4.LIZJ().getClass();
        return C1736950vBy.LIZLLL(fragmentActivity);
    }

    public static final String LJIIJJI(int i) {
        String string = C1740710vI2.LIZJ().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final boolean LJIILJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        EditInfo editInfo = message.getEditInfo();
        if (editInfo == null || !editInfo.LIZ()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:hint_type"));
    }

    public static final boolean LJIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        int msgType = message.getMsgType();
        if (msgType != 111 && msgType != 116) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 111) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 116) {
            return true;
        }
        return false;
    }

    public static final boolean LJJ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual("2", message.getExt().get("a:hint_type"));
    }

    public static final boolean LJJIIJ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual("4", message.getExt().get("a:hint_type"));
    }

    public static final boolean LJJIIZ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual("3", message.getExt().get("a:hint_type"));
    }

    public static final boolean LJJIIZI(Message message) {
        BaseContent baseContentLJLIL;
        if (message == null || (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) == null || !LJJJJJ(baseContentLJLIL)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJLIJ(Message message) {
        if (message == null) {
            return false;
        }
        if (message.getMsgType() != 74 && message.getMsgType() != 140 && message.getMsgType() != 139) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String uuid = message.getUuid();
        if (uuid == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) uuid, (CharSequence) "is_local_fake_msg", false, 2, (Object) null);
    }

    public static final boolean LJJJI(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("visible_code"));
    }

    public static final boolean LJJJJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 155) {
            return LJJIJIIJIL(message);
        }
        if (message.getMsgType() == 7) {
            return LJJJJJL(message);
        }
        return false;
    }

    public static final boolean LJJJJIZL(Message message) {
        if (message == null) {
            return false;
        }
        if ((message.getMsgId() <= 0 || message.getMsgStatus() != 2) && message.getMsgStatus() != 5) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJZ(ImBulletViewContent imBulletViewContent) {
        Integer numValueOf;
        if (imBulletViewContent != null) {
            numValueOf = Integer.valueOf(imBulletViewContent.getType());
        } else {
            numValueOf = null;
        }
        Boolean boolLJ = MessageConfManager.LJ(110, numValueOf);
        if (boolLJ != null) {
            return boolLJ.booleanValue();
        }
        return true;
    }

    public static final void LJJJJZI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("has_inner_push", ProfileManager.VERSION);
        C1745320vPT.LIZ().LJIIL(message, false);
    }

    public static final boolean LJJJLIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getLocalExt().get("has_inner_push") == null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_rip_media"));
    }

    public static final int LJIIIIZZ(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && (str = localExt.get("chapter_status_key")) != null && str.length() != 0) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.CommonExtKt", "getChapterStatus", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return ChapterStatus.VALID.getValue();
            }
        }
        return ChapterStatus.VALID.getValue();
    }

    public static final boolean LJIILLIIL(Message message) {
        if (message == null || message.getMsgType() != 1) {
            return false;
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (!(baseContentLJLIL instanceof SystemContent) || baseContentLJLIL == null || baseContentLJLIL.getType() != 145) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(Message message) {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        if (message == null || message.getMsgType() != 110) {
            return false;
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (!(baseContentLJLIL instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) baseContentLJLIL) == null || (itemId = imBulletViewContent.getItemId()) == null || itemId.length() == 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJJLI(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null) {
            str = localExt.get("chapter_status_key");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, String.valueOf(ChapterStatus.VALID.getValue())) && !Intrinsics.areEqual(str, String.valueOf(ChapterStatus.UPDATE_VALID.getValue())) && !TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIL(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null) {
            str = localExt.get("comment_valid_key");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !Intrinsics.areEqual(str, "true") && !TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJI(Message message) {
        if (message == null || message.getMsgType() != 5) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof EmojiContent)) {
            contentObj = null;
        }
        EmojiContent emojiContent = (EmojiContent) contentObj;
        if (emojiContent == null || emojiContent.getType() != 518 || !Emoji.isDanmuEmoji(emojiContent.stickerType)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIFFI(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            return false;
        }
        if (!sessionInfo.isEnterpriseChat() && !C1748700vUv.LJIILLIIL(C0FQE.LIZIZ())) {
            IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
            if (singleChatFromUser == null) {
                return false;
            }
            IMUser.Companion.getClass();
            return C1748700vUv.LJIILLIIL(IMUser.Companion.LIZLLL(singleChatFromUser));
        }
        return true;
    }

    public static final boolean LJJII(Message message) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 7) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof TextContent) || (baseContent = (BaseContent) contentObj) == null || baseContent.getType() != 715) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIJZLJL(Message message) {
        BaseContent baseContentLJLIL;
        if (message == null || message.getMsgType() != 5 || (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) == null) {
            return false;
        }
        if (baseContentLJLIL.getType() != 505 && baseContentLJLIL.getType() != 506) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Map<String, String> ext = message.getExt();
        if (ext != null && ext.containsKey("source_aid")) {
            return TextUtils.equals(ext.get("source_aid"), "1349");
        }
        return false;
    }

    public static final boolean LJJIJIIJI(Message message) {
        if (message == null || message.getMsgStatus() == 3) {
            return false;
        }
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && localExt.containsKey("s:send_response_check_code")) {
            return TextUtils.equals("0", localExt.get("s:send_response_check_code"));
        }
        return true;
    }

    public static final boolean LJJIL(Message message) {
        RefContent refContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 83) {
            return false;
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (!(baseContentLJLIL instanceof RefContent) || (refContent = (RefContent) baseContentLJLIL) == null) {
            return false;
        }
        return refContent.isMentionRefContent();
    }

    public static final boolean LJJJ(Message message) {
        SystemContent systemContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 1) {
            return false;
        }
        try {
            systemContent = (SystemContent) GsonUtil.LJ(SystemContent.class, message.getContent());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.CommonExtKt", "isScreenShotSystemNotice", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (systemContent == null || systemContent.getType() != 113) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJ(BaseContent baseContent) {
        EncryptedVideoContent livePhotoVideo;
        if (((Number) ImCameraSupportLivePhotoDisplayExperiment.LIZ.getValue()).intValue() != 0 && (baseContent instanceof StoryPictureContent)) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
            if (storyPictureContent.getType() == 2704) {
                if (storyPictureContent.prevId == null || ((livePhotoVideo = storyPictureContent.getLivePhotoVideo()) != null && livePhotoVideo.getSecretKey() != null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJJJL(Message message) {
        Conversation conversationLJII;
        Long lValueOf;
        if (message == null || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null || (lValueOf = Long.valueOf(conversationLJII.getReadIndex())) == null) {
            return false;
        }
        if ((!LJJIJLIJ(message) && message.getMsgType() != 139) || message.getOrderIndex() <= lValueOf.longValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJLI(Message message) {
        Long lValueOf;
        if (message == null) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        String str = null;
        if (conversationLJII == null || (lValueOf = Long.valueOf(conversationLJII.getReadIndex())) == null || message.getOrderIndex() <= lValueOf.longValue()) {
            return false;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("a:hint_type");
        }
        if (!Intrinsics.areEqual("25", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJLL(Message message) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 1) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof SystemContent) || (baseContent = (BaseContent) contentObj) == null || baseContent.getType() != 159) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIIJIL(Message message) {
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof AIPlogMsgContent)) {
            contentObj = null;
        }
        AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) contentObj;
        if (aIPlogMsgContent == null) {
            return false;
        }
        if (aIPlogMsgContent.getStreamStatus() == 4 || ((str = message.getLocalExt().get("stream_disturbed_plog_index")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() > 0)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r2.intValue() == r1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.util.Pair<java.lang.Boolean, java.lang.Integer> LJJIJIL(com.bytedance.im.core.model.Message r2) throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r1 = r2.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r1 != r0) goto L5d
            boolean r0 = r2.isRecalled()
            if (r0 == 0) goto L5d
            java.util.Map r0 = r2.getExt()
            if (r0 == 0) goto L5d
            java.util.Map r0 = r2.getExt()
            java.lang.String r1 = "s:recall_role"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L5d
            java.util.Map r0 = r2.getExt()
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r1 = r0.getValue()
            if (r2 == 0) goto L47
            int r0 = r2.intValue()
            if (r0 == r1) goto L55
        L47:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.MANAGER
            int r1 = r0.getValue()
            if (r2 == 0) goto L5d
            int r0 = r2.intValue()
            if (r0 != r1) goto L5d
        L55:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0, r2)
            return r1
        L5d:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJIJIL(com.bytedance.im.core.model.Message):android.util.Pair");
    }

    public static final boolean LJJIJL(Message message) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.isRecalled() && message.getExt() != null && message.getExt().containsKey("s:recall_role")) {
            try {
                Integer numValueOf = Integer.valueOf(message.getExt().get("s:recall_role"));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 4) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.CommonExtKt", "isRecallBySystem", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static final boolean LJJJJ(Message message) {
        Integer streamStatus;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object obj = null;
        if (message.getMsgType() == 155) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (contentObj instanceof AIPlogMsgContent) {
                obj = contentObj;
            }
            AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) obj;
            if (aIPlogMsgContent != null && aIPlogMsgContent.getType() != 15500 && aIPlogMsgContent.getStreamStatus() == 1 && message.getLocalExt().get("is_stream_finish") == null) {
                return false;
            }
            return true;
        }
        Object contentObj2 = message.getContentObj();
        if (contentObj2 == null) {
            contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (contentObj2 instanceof TextContent) {
            obj = contentObj2;
        }
        TextContent textContent = (TextContent) obj;
        if (textContent != null && (streamStatus = textContent.getStreamStatus()) != null && streamStatus.intValue() == 1 && message.getLocalExt().get("is_stream_finish") == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJL(Message message) {
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof TextContent)) {
            contentObj = null;
        }
        TextContent textContent = (TextContent) contentObj;
        if (textContent == null) {
            return false;
        }
        Integer streamStatus = textContent.getStreamStatus();
        if ((streamStatus != null && streamStatus.intValue() == 4) || ((str = message.getLocalExt().get("is_stream_disturbed")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() > 0)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIIIJ(int i) {
        if (!((Boolean) ImHidingMessageTypeLimitSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 152, 17, 26, 60, 70, 98, 136}).contains(Integer.valueOf(i));
    }

    public static final String LJIIJ(String str) {
        if (TextUtils.equals(str, "aweme")) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (TextUtils.equals(str, "pic")) {
            return "pic";
        }
        if (TextUtils.equals(str, "gif")) {
            return "gif";
        }
        if (TextUtils.equals(str, "text")) {
            return "text";
        }
        if (TextUtils.equals(str, "music")) {
            return "music_card";
        }
        if (TextUtils.equals(str, "poi")) {
            return "poi_card";
        }
        if (TextUtils.equals(str, "challenge")) {
            return "tag_card";
        }
        if (TextUtils.equals(str, "ranking")) {
            return "hot_search_card";
        }
        if (TextUtils.equals(str, "game")) {
            return "game";
        }
        if (TextUtils.equals(str, "user")) {
            return "profile";
        }
        if (TextUtils.equals(str, "live")) {
            return "live";
        }
        if (TextUtils.equals(str, "web")) {
            return "webview";
        }
        if (TextUtils.equals(str, "coupon")) {
            return "poi_coupon";
        }
        if (TextUtils.equals(str, "dsp_music")) {
            return "share_music";
        }
        if (TextUtils.equals(str, "group")) {
            return "group_card";
        }
        return "";
    }

    public static final boolean LJIILIIL(Message message) {
        boolean z;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (C20456814uR.LIZIZ(message)) {
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            return GroupPFPHelper.LJIIIIZZ(message);
        }
        String str = message.getExt().get("a:pic_for_pic");
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && listSplit$default.contains(C0FQE.LIZ())) {
            return true;
        }
        if (!C20456814uR.LIZJ(message) && C20456814uR.LIZIZ(message)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return Intrinsics.areEqual(message.getLocalExt().get("a:pic_for_pic"), ProfileManager.VERSION);
        }
        int msgType = message.getMsgType();
        if ((msgType == 111 || msgType == 116) && (message.getExt().get("s:pic_for_pic") != null || Intrinsics.areEqual(message.getExt().get("s:pic_for_pic_acked"), "true") || Intrinsics.areEqual(message.getLocalExt().get("a:pic_for_pic"), ProfileManager.VERSION))) {
            return true;
        }
        return false;
    }

    public static final void LJJLIIIJ(Message message, UpdateMessageParam updateMessageParam) {
        Intrinsics.checkNotNullParameter(updateMessageParam, "updateMessageParam");
        if (message != null) {
            C1745320vPT.LIZ().LJIILIIL(message, null, updateMessageParam);
        }
    }

    public static final void LIZIZ(IRequestListener iRequestListener, List list) {
        if (list.size() > 0) {
            C1745320vPT.LIZ().getClass();
            C20433614qh.LJIIZILJ().r2(iRequestListener, list, true);
        }
    }

    public static final String LJIIL(int i, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = C1740710vI2.LIZJ().getResources().getString(i, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void LJJL(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
        }
    }

    public static final void LJJLI(int i, Message message) {
        Map<String, String> localExt;
        if (message != null && (localExt = message.getLocalExt()) != null) {
            localExt.put("coupon_status", String.valueOf(i));
        }
    }

    public static final void addMessage(Message message, UpdateMessageParam updateMessageParam) {
        if (message != null && !LJJIZ(message)) {
            C1745320vPT.LIZ().LIZIZ(message, null, updateMessageParam);
        }
    }

    public static final Map<String, String> LJII(Map<String, String> map, boolean z) {
        Map<String, String> linkedHashMap;
        String str;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_batch", str);
        if (!z) {
            str2 = "0";
        }
        linkedHashMap.put("is_infinite", str2);
        return linkedHashMap;
    }

    public static final boolean LIZJ(SystemContent content, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (map != null && Intrinsics.areEqual(ProfileManager.VERSION, map.get("prefer_icon"))) {
            if (content.getType() == 137 || content.getType() == 189 || content.getType() == 116 || content.getType() == 139 || content.getType() == 140 || content.getType() == 158 || content.getType() == 154) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final <T> T LJJJLZIJ(Message chatMessage, Class<T> clazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String content = chatMessage.getContent();
        T tNewInstance = null;
        try {
            if (ImContentParseExp.LIZ()) {
                tNewInstance = (T) C1750310vXW.LIZ(chatMessage, clazz);
            }
            if (tNewInstance == null) {
                tNewInstance = (T) GsonUtil.LJ(clazz, content);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.CommonExtKt", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (tNewInstance == null) {
            try {
                tNewInstance = clazz.newInstance();
                return tNewInstance;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.CommonExtKt", "pa", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
                return tNewInstance;
            } catch (InstantiationException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.com8.CommonExtKt", "pa", "java/lang/InstantiationException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e3);
            }
        }
        return tNewInstance;
    }

    public static void LJFF(Message message, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if (message != null) {
            C1745320vPT.LIZ().getClass();
            C20433614qh.LJIIZILJ().v2(message, z, null);
        }
    }

    public static final <T> T LJJJZ(Message msg, Class<T> clazz, boolean z) {
        T t2;
        T t3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (z) {
            if (!ABContentParseOptExperiment.LIZ() && ((!LJIILJJIL(msg) || !ImAbMessageModifyCodeSettings.LIZ()) && !ImContentParseExp.LIZ())) {
                boolean z2 = !msg.isRecalled();
                if (!z2 || (t3 = (T) msg.getLocalCache(1)) == null) {
                    t3 = (T) LJJJLZIJ(msg, clazz);
                    if (z2) {
                        msg.putLocalCache(1, t3);
                        return t3;
                    }
                }
                return t3;
            }
            if ((!msg.isRecalled()) && (t2 = (T) msg.getContentObj()) != null) {
                return t2;
            }
            return (T) LJJJLZIJ(msg, clazz);
        }
        return (T) LJJJLZIJ(msg, clazz);
    }
}
