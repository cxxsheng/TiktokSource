package com.ss.android.ugc.aweme.feed.share.command;

import O.O;
import X.C1044620dBJ;
import X.C1056030dTi;
import X.C1064410dhE;
import X.C10W6;
import X.C20662215mT;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentCommandParams extends ShareCommandParams {
    public static final CommentCommandParams INSTANCE = new CommentCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        int awemeType;
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.CommentSharePackage");
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(commentSharePackage);
        Comment comment = commentSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://aweme/detail/");
        String aid2 = null;
        if (awemeLIZIZ != null) {
            aid2 = awemeLIZIZ.getAid();
        }
        sb.append(aid2);
        sb.append("?aweme_type=");
        if (awemeLIZIZ != null) {
            awemeType = awemeLIZIZ.getAwemeType();
        } else {
            awemeType = 0;
        }
        sb.append(awemeType);
        sb.append("&cid=");
        sb.append(comment.getCid());
        sb.append("&enter_from=comment_long_press");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.CommentSharePackage");
        Aweme awemeLIZIZ2 = C1064410dhE.LIZIZ(commentSharePackage);
        if (awemeLIZIZ2 == null || (aid = awemeLIZIZ2.getAid()) == null) {
            aid = "";
        }
        return new CommandMessageV1(aid, new HashMap(), strRelease);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        HashMap map;
        HashMap<? extends String, ? extends String> map2;
        String uid;
        String aid;
        User author;
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "token");
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        String sortTags = commentSharePackage.a.getSortTags();
        String parentSortTags = commentSharePackage.a.getParentSortTags();
        Serializable serializable = sharePackage.getExtras().getSerializable(MiPushMessage.KEY_EXTRA);
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        } else {
            map = null;
        }
        Serializable serializable2 = sharePackage.getExtras().getSerializable("share_log_extra");
        if (serializable2 instanceof HashMap) {
            map2 = (HashMap) serializable2;
        } else {
            map2 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("comment_id", commentSharePackage.a.getCid());
        User user = commentSharePackage.a.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(commentSharePackage.a));
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "tap_comment");
        eventMapBuilderNewBuilder.appendParam("sort_tags", sortTags);
        eventMapBuilderNewBuilder.appendParam("is_ai_comment", commentSharePackage.a.getAiCloneComment());
        eventMapBuilderNewBuilder.appendParam("is_reply_ai_comment", commentSharePackage.a.getReplyAiCloneComment());
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_sort_tags", parentSortTags);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), String.valueOf(entry.getValue()));
                } else {
                    String str2 = (String) entry.getKey();
                    if (str2 == null) {
                        str2 = null;
                    }
                    Log.e("CommentCommandParams", O.C("extra value is null ", str2));
                }
            }
        }
        Aweme awemeLIZIZ2 = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ2 != null && (author = awemeLIZIZ2.getAuthor()) != null) {
            if (C10W6.LJIL(author)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_author", str);
        }
        eventMapBuilderNewBuilder.appendParam(map2);
        TrackerAttributionWrapper.LJFF("share_comment", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C1056030dTi(string2)), "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V");
    }

    @Override // X.C1094460eTh
    public final void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(commentSharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", commentSharePackage.getExtras().getString("enter_from"));
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("target", "cancel");
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("object_id", commentSharePackage.a.getCid());
        eventMapBuilderNewBuilder.appendParam("token_form", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "onCancelMob", "(ILcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(commentSharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", commentSharePackage.getExtras().getString("enter_from"));
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("target", "share");
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("object_id", commentSharePackage.a.getCid());
        eventMapBuilderNewBuilder.appendParam("token_form", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "onSuccessMob", "(ILcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        String aid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(commentSharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", commentSharePackage.getExtras().getString("enter_from"));
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("object_id", commentSharePackage.a.getCid());
        eventMapBuilderNewBuilder.appendParam("token_form", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "com.ss.android.ugc.aweme.feed.share.command.CommentCommandParams", "onShowDialogMob", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }
}
