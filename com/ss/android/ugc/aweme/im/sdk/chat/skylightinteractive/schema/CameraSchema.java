package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C0FF8;
import X.C1709030uSw;
import X.C1723450uqC;
import X.C1732860v5N;
import X.C1732870v5O;
import X.C1744080vNT;
import X.C1754620veT;
import X.C1754970vf2;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1848800y6N;
import X.C568800MCl;
import X.C579200Mgt;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class CameraSchema extends BaseSessionAction {
    public static final C1732870v5O Companion = new Object() { // from class: X.0v5O
    };

    private final C1732860v5N resolveCameraParams(Bundle bundle) {
        Integer intOrNull;
        Long longOrNull;
        String string = bundle.getString("stickerId");
        String string2 = bundle.getString("musicID");
        String string3 = bundle.getString("cameraFacing");
        String string4 = bundle.getString("shootWay");
        String string5 = bundle.getString("entrance_key", "");
        Aweme aweme = new Aweme();
        AnchorInfo anchorInfo = new AnchorInfo();
        anchorInfo.setId(string);
        aweme.setAnchorInfo(anchorInfo);
        if (string2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string2)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                Music music = new Music();
                music.setId(jLongValue);
                aweme.setMusic(music);
            }
        }
        if (string3 != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
        } else {
            intOrNull = null;
        }
        if (string4 == null) {
            string4 = "im_shoot";
        }
        Intrinsics.checkNotNull(string5);
        return new C1732860v5N(aweme, intOrNull, string4, string5);
    }

    private final boolean isDisableSendRecordMedia(SessionInfo sessionInfo) {
        boolean z;
        SingleSessionInfo singleSessionInfo;
        boolean z2 = false;
        if (sessionInfo.isConsultChat()) {
            return false;
        }
        if (!sessionInfo.isGroupChat() && !sessionInfo.isThreadChat()) {
            if (sessionInfo.isAuthorSupporterChat() && (C1709030uSw.LIZ & 16) == 16) {
                return false;
            }
            long jLJ = C1754620veT.LJ(sessionInfo.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLJ);
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(sessionInfo.getConversationId());
            c0ff8.LIZ.LJ = "isDisableSendRecordMedia";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            if (C1754970vf2.LIZIZ(iMUserLJJIFFI)) {
                return false;
            }
            if (iMUserLJJIFFI != null && iMUserLJJIFFI.getFollowStatus() == 2) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf = null;
            if (!z && (sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && singleSessionInfo.getStrangerCanSendPic()) {
                return false;
            }
            if (iMUserLJJIFFI == null || (iMUserLJJIFFI.getFollowStatus() != 2 && !C568800MCl.LJI(iMUserLJJIFFI))) {
                z2 = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disable open camera: followStatus=");
                if (iMUserLJJIFFI != null) {
                    numValueOf = Integer.valueOf(iMUserLJJIFFI.getFollowStatus());
                }
                sb.append(numValueOf);
                IMLog.e("CameraSchema", StringBuilderCache.release(sb));
            }
        }
        return z2;
    }

    private final void setGroupChatIntent(Intent intent, SessionInfo sessionInfo) {
        String name;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        intent.putExtra("conversation_show_name", name);
        C1838770xqC.LIZ.getClass();
        UrlModel urlModelLIZIZ = C1835430xko.LIZIZ(conversationLJII);
        if (urlModelLIZIZ != null) {
            intent.putExtra("send_to_user_head", (Serializable) urlModelLIZIZ);
        }
    }

    private final void setSingleChatIntent(Intent intent, SessionInfo sessionInfo) {
        String strLJII;
        UrlModel urlModel;
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser != null) {
            strLJII = C579200Mgt.LJII("title.content.record_video", singleChatFromUser, sessionInfo.getConversationId());
        } else {
            strLJII = null;
        }
        intent.putExtra("conversation_show_name", strLJII);
        if (singleChatFromUser == null || (urlModel = singleChatFromUser.getDisplayAvatar()) == null) {
            urlModel = new UrlModel();
        }
        intent.putExtra("send_to_user_head", (Serializable) urlModel);
        intent.putExtra("to_user_id", String.valueOf(C1754620veT.LJ(sessionInfo.getConversationId())));
    }

    private final void setThreadChatIntent(Intent intent, ThreadSessionInfo threadSessionInfo) {
        String name;
        ConversationCoreInfo coreInfo;
        if (threadSessionInfo == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(threadSessionInfo.getAttachedConversationId());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        intent.putExtra("conversation_show_name", name);
        C1838770xqC.LIZ.getClass();
        UrlModel urlModelLIZIZ = C1835430xko.LIZIZ(conversationLJII);
        if (urlModelLIZIZ != null) {
            intent.putExtra("send_to_user_head", (Serializable) urlModelLIZIZ);
        }
    }

    private final Intent makeBaseIntent(C1732860v5N c1732860v5N, SessionInfo sessionInfo) {
        String id;
        String id2;
        Aweme aweme = c1732860v5N.LIZ;
        Integer num = c1732860v5N.LIZIZ;
        String str = c1732860v5N.LIZJ;
        String str2 = c1732860v5N.LIZLLL;
        Intent intent = new Intent();
        intent.putExtra("shoot_way", str);
        intent.putExtra("enter_from", "from_chat");
        intent.putExtra("extra_launch_type", 1);
        intent.putExtra("conversation_id", sessionInfo.getConversationId());
        intent.putExtra("im_entrance", str2);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        Long lValueOf = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(id)) {
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                id2 = anchorInfo2.getId();
            } else {
                id2 = null;
            }
            intent.putExtra("extra_sticker_id", id2);
        }
        if (num != null) {
            intent.putExtra("extra_camera_facing", num.intValue());
        }
        Music music = aweme.getMusic();
        if (music != null && music.getId() > 0) {
            Music music2 = aweme.getMusic();
            if (music2 != null) {
                lValueOf = Long.valueOf(music2.getId());
            }
            intent.putExtra("extra_music_id", String.valueOf(lValueOf));
        }
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setConsultIntent(android.content.Intent r7, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r8) {
        /*
            r6 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r8.getConversationId()
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            if (r5 == 0) goto L84
            int r1 = r5.getRole()
            int r0 = X.C1858710yMM.LIZ
            r4 = 0
            if (r1 != r0) goto L89
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r5.getCoreInfo()
            if (r0 == 0) goto L87
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L87
            java.lang.String r0 = "a:s_service_provider_uid"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
        L2b:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r5.getCoreInfo()
            if (r0 == 0) goto L85
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L85
            java.lang.String r0 = "a:s_service_provider_sec_uid"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L3f:
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r3
            r0.LIZIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE
            r2.LIZIZ(r0)
            java.lang.String r1 = "chat-SPUser"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJ(r0)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getConsultAvatar()
        L5f:
            r2 = r4
            r4 = r0
        L61:
            int r0 = r5.getRole()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = X.C1725970uuG.LIZ(r0, r4)
            java.lang.String r0 = "conversation_show_name"
            r7.putExtra(r0, r1)
            if (r2 != 0) goto L79
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r2.<init>()
        L79:
            java.lang.String r0 = "send_to_user_head"
            r7.putExtra(r0, r2)
            java.lang.String r1 = "no_show_daily"
            r0 = 1
            r7.putExtra(r1, r0)
        L84:
            return
        L85:
            r1 = r4
            goto L3f
        L87:
            r3 = r4
            goto L2b
        L89:
            int r0 = X.C1858710yMM.LIZIZ
            if (r1 != r0) goto Lc2
            com.bytedance.im.core.model.ConversationCoreInfo r3 = r5.getCoreInfo()
            if (r3 == 0) goto Lc7
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            long r0 = r3.getOwner()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.String r1 = r3.getSecOwner()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE
            r2.LIZIZ(r0)
            java.lang.String r1 = "chat-ConsumerUser"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJ(r0)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getDisplayAvatar()
            goto L5f
        Lc2:
            java.lang.String r0 = "role invalid"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        Lc7:
            r2 = r4
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.CameraSchema.setConsultIntent(android.content.Intent, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    private final boolean performOpenCamera(Context context, C1732860v5N c1732860v5N, SessionInfo sessionInfo) throws Resources.NotFoundException {
        ThreadSessionInfo threadSessionInfo;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getXrtcAwemeService().LIZ() && !platformAbility.getXrtcAwemeService().LJIIJJI()) {
            if (isDisableSendRecordMedia(sessionInfo)) {
                String string = context.getResources().getString(R.string.__res_0x7f1145d7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DmtToast.makeNeutralToast(context, string).show();
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJJLIIIJL(sessionInfo.getConversationId(), sessionInfo.isGroupChat(), false, c1732860v5N.LIZJ, c1732860v5N.LIZLLL, null, null, null, null, -2, null, null, null, 7648);
                return false;
            }
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJJLIIIJL(sessionInfo.getConversationId(), sessionInfo.isGroupChat(), true, c1732860v5N.LIZJ, c1732860v5N.LIZLLL, null, null, null, null, 0, null, null, null, 8160);
            Intent intentMakeBaseIntent = makeBaseIntent(c1732860v5N, sessionInfo);
            if (sessionInfo.isGroupChat()) {
                setGroupChatIntent(intentMakeBaseIntent, sessionInfo);
            } else if (sessionInfo.isThreadChat()) {
                if (sessionInfo instanceof ThreadSessionInfo) {
                    threadSessionInfo = (ThreadSessionInfo) sessionInfo;
                } else {
                    threadSessionInfo = null;
                }
                setThreadChatIntent(intentMakeBaseIntent, threadSessionInfo);
            } else if (sessionInfo.isConsultChat()) {
                setConsultIntent(intentMakeBaseIntent, sessionInfo);
            } else if (sessionInfo.getSingleChatFromUser() != null) {
                setSingleChatIntent(intentMakeBaseIntent, sessionInfo);
            }
            String conversationId = sessionInfo.getConversationId();
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(intentMakeBaseIntent, conversationId, linkScene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sessionInfo.getConversationId());
            sb.append("_camera");
            C1744080vNT.LJIIJ(intentMakeBaseIntent, StringBuilderCache.release(sb), linkScene);
            ToolsServiceHelper.LJ(context, intentMakeBaseIntent);
            return true;
        }
        UIUtils.displayToast(context, R.string.__res_0x7f11babb);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction
    public Task<Object> doAction(Context context, String schema, SessionInfo sessionInfo, Bundle extra) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        performOpenCamera(context, resolveCameraParams(extra), sessionInfo);
        Task<Object> taskForResult = Task.forResult(null);
        Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
        return taskForResult;
    }
}
