package com.ss.android.ugc.aweme.forward.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.external.api.forward.ShareFromType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommentStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ForwardCommentTrackExtension extends C032S {
    public static volatile ForwardCommentTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "like", "post_comment"});

    public static ForwardCommentTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (ForwardCommentTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ForwardCommentTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String str2;
        VideoShareInfoStruct videoShareInfoStruct;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        Long lValueOf = null;
        if (interactStickerStructs != null) {
            if ((interactStickerStructs instanceof Collection) && interactStickerStructs.isEmpty()) {
                return;
            }
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                if (interactStickerStruct != null && (videoShareInfoStruct = interactStickerStruct.postShareInfo) != null) {
                    str2 = videoShareInfoStruct.shareFromType;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, ShareFromType.SHARE_COMMENT.getType())) {
                    CommentStruct commentStruct = aweme.sharePostOriginComment;
                    String str3 = "0";
                    if (commentStruct != null) {
                        C1068800doJ.LIZ(params, "is_share_from_comment", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "comment_id", commentStruct.cid, InterfaceC1992507kW.LIZ);
                        ArrayList arrayList = new ArrayList();
                        int i = commentStruct.contentType;
                        if (i == 2 || i == 3) {
                            arrayList.add("pic");
                        }
                        String str4 = commentStruct.text;
                        if (StringExtKt.isNotNullOrEmpty(str4)) {
                            int iLIZJ = EmojiViewHelper.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), str4);
                            if (iLIZJ != 0) {
                                if (iLIZJ != 1) {
                                    if (iLIZJ == 2) {
                                        arrayList.add("text");
                                        arrayList.add("emoji");
                                    }
                                } else {
                                    arrayList.add("emoji");
                                }
                            } else {
                                arrayList.add("text");
                            }
                        }
                        C1068800doJ.LIZ(params, "share_comment_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "comment_like_cnt", String.valueOf(commentStruct.diggCount), InterfaceC1992507kW.LIZ);
                        C1068800doJ.LIZ(params, "share_comment_to_user_id", String.valueOf(commentStruct.userId), InterfaceC1992507kW.LIZ);
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        CommentStruct commentStruct2 = aweme.sharePostOriginComment;
                        if (commentStruct2 != null) {
                            lValueOf = Long.valueOf(commentStruct2.userId);
                        }
                        if (Intrinsics.areEqual(String.valueOf(lValueOf), curUserId)) {
                            str3 = ProfileManager.VERSION;
                        }
                        C1068800doJ.LIZ(params, "is_user_comment", str3, InterfaceC1992507kW.LIZ);
                        return;
                    }
                    C1068800doJ.LIZ(params, "is_share_from_comment", "0", InterfaceC1992507kW.LIZ);
                    return;
                }
            }
        }
    }
}
