package com.ss.android.ugc.aweme.comment.statistics;

import X.C1052020dNF;
import X.C1053220dPB;
import X.C1053230dPC;
import X.C1054600dRP;
import X.C1054650dRU;
import X.C1054730dRc;
import X.C1056030dTi;
import X.C1093580eSH;
import X.InterfaceC1051350dMA;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "")
/* loaded from: classes18.dex */
public final class CommentStatisticsPart2 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:380:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0760  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C1054620dRR r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2.LJI(X.0dRR):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    public static String LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = DiggNotCheckLoginExperiment.LIZ();
        }
        return (String) callScope.getCallResult().value;
    }

    public static void LIZLLL(C1054600dRP params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C1093580eSH.LIZIZ.LJFF().LJIIJ(params.LJ, params.LIZ));
        eventMapBuilderNewBuilder.appendParam("comment_id", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", params.LIZIZ);
        Integer num = params.LJFF;
        if (num != null && num.intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_for_long_note", i);
        eventMapBuilderNewBuilder.appendParam("contain_audio", params.LJI);
        eventMapBuilderNewBuilder.appendParam("contain_live_image", params.LJII);
        eventMapBuilderNewBuilder.appendParam("sort_tags", params.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("parent_sort_tags", params.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("is_ai_comment", params.LJIIJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_reply_ai_comment", params.LJIIJJI ? 1 : 0);
        Map<String, String> map = params.LJIILIIL;
        if (map != null && !map.isEmpty()) {
            eventMapBuilderNewBuilder.appendParam(params.LJIILIIL);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1053220dPB.LIZJ(eventMapBuilderNewBuilder, params.LJIIL, SupportedCmtTrackChainEvents.COPY_COMMENT);
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(params.LJIIL);
        arrayListLJFF.add(new C1056030dTi(params.LIZ));
        arrayListLJFF.add(new C1054730dRc(params.LIZLLL, params.LJIILJJIL));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("copy_comment", mapBuilder, arrayListLJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C1054630dRS r11) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2.LJII(X.0dRS):void");
    }

    @JvmStatic
    public static final void LIZIZ(String str, C1054650dRU params) {
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("comment_id", params.LIZJ);
        if (params.LIZLLL) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("result", str2);
        Integer num = params.LJ;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_code", string);
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_msg", params.LJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_like_or_dislike_sli", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "mobDiggOrBurySli", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/statistics/DiggBurySliMobParams;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJ(int i, String str, String str2, String str3) {
        if (i == 2) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("group_id", str2);
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
            eventJsonBuilderNewBuilder.addValuePair("author_id", str3);
            eventJsonBuilderNewBuilder.addValuePair("enter_method", "comment_panel");
            MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "emoji_shortcut_click", str, str2, 0L, eventJsonBuilderNewBuilder.build());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            eventMapBuilderNewBuilder.appendParam("author_id", str3);
            eventMapBuilderNewBuilder.appendParam("enter_method", "comment_panel");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("emoji_shortcut_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "sendEmojiClickEvent", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJFF(String str, String str2, String str3, String str4) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("return_method", str);
        eventJsonBuilderNewBuilder.addValuePair("group_id", str3);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str2);
        eventJsonBuilderNewBuilder.addValuePair("author_id", str4);
        MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "emoji_to_keyboard", str2, str3, 0L, eventJsonBuilderNewBuilder.build());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("return_method", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("emoji_to_keyboard", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2", "sendEmojiToKeyboardEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(String str, CommentRoot commentRoot, Long l, FeedLiveShareParams feedLiveShareParams, CommentMobParameters commentMobParameters) {
        String region;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot)) {
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJIIJ(C1052020dNF.LIZIZ(commentRoot), str));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(C1052020dNF.LIZIZ(commentRoot), "list"));
        }
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("stay_time", l.longValue());
        }
        if (feedLiveShareParams != null) {
            if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
                eventMapBuilderNewBuilder.appendParam("watch_type", feedLiveShareParams.getWatchType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_room_id", feedLiveShareParams.getRoomId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getAnchorId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", feedLiveShareParams.getAnchorId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getPrivacyStatus())) {
                eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", feedLiveShareParams.getPrivacyStatus());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_user_type", feedLiveShareParams.getCoPlayUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayBelongUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", feedLiveShareParams.getCoPlayBelongUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayOperateUser())) {
                eventMapBuilderNewBuilder.appendParam("co_play_operate_user", feedLiveShareParams.getCoPlayOperateUser());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getTabName())) {
                eventMapBuilderNewBuilder.appendParam("tab_name", feedLiveShareParams.getTabName());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getEnterFrom())) {
                eventMapBuilderNewBuilder.appendParam("enter_from", feedLiveShareParams.getEnterFrom());
            }
        }
        InterfaceC1051350dMA commentTrackNode = null;
        if (Intrinsics.areEqual("homepage_country", str) && commentRoot != null && commentRoot.LIZIZ() != null) {
            User userLIZIZ = commentRoot.LIZIZ();
            if (userLIZIZ != null) {
                region = userLIZIZ.getRegion();
            } else {
                region = null;
            }
            eventMapBuilderNewBuilder.appendParam("country_name", region);
        }
        if (commentMobParameters != null) {
            if (!TextUtils.isEmpty(commentMobParameters.getClickType())) {
                eventMapBuilderNewBuilder.appendParam("enter_method", commentMobParameters.getClickType());
            }
            if (commentMobParameters.getCloseMethod() != null) {
                eventMapBuilderNewBuilder.appendParam("close_method", commentMobParameters.getCloseMethod());
            }
            if (commentMobParameters.getTypeContent() != null) {
                eventMapBuilderNewBuilder.appendParam("type_content", commentMobParameters.getTypeContent());
            }
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (commentMobParameters != null) {
            commentTrackNode = commentMobParameters.getCommentTrackNode();
        }
        C1053220dPB.LIZ(eventMapBuilderNewBuilder, commentTrackNode, SupportedCmtTrackChainEvents.CLOSE_TEXT);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("close_text", mapBuilder, CollectionsKt__CollectionsKt.listOf((Object[]) new ITrackContext[]{new C1056030dTi(str), new ITrackContext() { // from class: X.0dRl
        }}));
    }
}
