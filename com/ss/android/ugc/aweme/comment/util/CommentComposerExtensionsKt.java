package com.ss.android.ugc.aweme.comment.util;

import X.C1035290cwG;
import X.C1049780dJd;
import X.C1052020dNF;
import X.C1055130dSG;
import X.C10W6;
import X.C16EP;
import X.InterfaceC1054380dR3;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyChangeSetting;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.CameraSupportsCommentAndReply;
import com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes18.dex */
public final class CommentComposerExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(Activity activity, VideoModel videoModel) {
        CoroutineScope CoroutineScope;
        if (activity == 0) {
            return;
        }
        if (activity instanceof FragmentActivity) {
            CoroutineScope = LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) activity);
        } else {
            CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new CommentComposerExtensionsKt$publishVideoComment$1(activity, videoModel, null), 3, null);
    }

    public static final CommentVideoModel LIZ(String str, boolean z, boolean z2, C1055130dSG managerContext) {
        int i;
        User user;
        String text;
        Emoji emoji;
        String cid;
        String cid2;
        int i2;
        InputContent inputContent;
        boolean z3 = z;
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(managerContext.LJIIJJI());
        Comment commentLJIIJ = managerContext.LJIIJ();
        InterfaceC1054380dR3 interfaceC1054380dR3 = managerContext.E;
        if (interfaceC1054380dR3 != null) {
            interfaceC1054380dR3.V71(commentLJIIJ);
        }
        String str2 = "";
        UrlModel cover = null;
        int commentType = 0;
        if (commentLJIIJ == null) {
            if (CameraSupportsCommentAndReply.LIZ()) {
                i = 5;
            } else {
                i = 1;
            }
            if (awemeLIZIZ != null) {
                user = awemeLIZIZ.getAuthor();
            } else {
                user = null;
            }
            if (CameraSupportsCommentAndReply.LIZ()) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            if (!z3 && i2 <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            text = "";
            cid = "";
            cid2 = "";
            emoji = null;
        } else {
            if (commentLJIIJ.getAliasAweme() != null && CommentVideoCommentExperiment.LIZ()) {
                awemeLIZIZ = commentLJIIJ.getAliasAweme();
                i = 1;
            } else {
                if (z3 && !CommentVideoReplyChangeSetting.LIZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i = 0;
            }
            user = commentLJIIJ.getUser();
            String cid3 = commentLJIIJ.getCid();
            text = commentLJIIJ.getText();
            if (TextUtils.isEmpty(text) && commentLJIIJ.getAliasAweme() != null) {
                text = "[视频评论]";
            }
            emoji = commentLJIIJ.getEmoji();
            if (commentLJIIJ.getCommentType() == 2) {
                cid = commentLJIIJ.getReplyId();
                cid2 = commentLJIIJ.getCid();
            } else {
                cid = commentLJIIJ.getCid();
                cid2 = "";
            }
            i2 = 0;
            str2 = cid3;
        }
        if (C1049780dJd.LIZ() && (inputContent = managerContext.u) != null && inputContent.LJI != null && z2) {
            awemeLIZIZ = C1052020dNF.LIZIZ(managerContext.LJIIJJI());
            i = 9;
            i2 = 4;
        }
        if (user == null || awemeLIZIZ == null) {
            return null;
        }
        String uid = user.getUid();
        String nickname = user.getNickname();
        UrlModel avatarThumb = user.getAvatarThumb();
        String aid = awemeLIZIZ.getAid();
        int iLIZ = C16EP.LIZ(managerContext.getEventType());
        int i3 = Integer.parseInt(C1035290cwG.LIZ(awemeLIZIZ.getAuthor()));
        boolean zLJIL = C10W6.LJIL(awemeLIZIZ.getAuthor());
        int followStatus = user.getFollowStatus();
        int followerStatus = user.getFollowerStatus();
        String desc = awemeLIZIZ.getDesc();
        if (awemeLIZIZ.getAwemeType() == 2) {
            List<ImageInfo> imageInfos = awemeLIZIZ.getImageInfos();
            if (imageInfos != null && !imageInfos.isEmpty()) {
                cover = imageInfos.get(0).getLabelThumb();
            }
        } else if (awemeLIZIZ.isMeteor()) {
            Video video = awemeLIZIZ.getVideo();
            if (video != null) {
                cover = video.blurCover;
            }
        } else {
            Video video2 = awemeLIZIZ.getVideo();
            if (video2 != null) {
                cover = video2.getCover();
            }
        }
        CommentVideoModel commentVideoModel = new CommentVideoModel(uid, nickname, avatarThumb, text, str2, aid, cid, cid2, iLIZ, str, emoji, i3, zLJIL ? 1 : 0, 1, followStatus, followerStatus, i, desc, cover, Integer.valueOf(awemeLIZIZ.getAwemeType()), z3, awemeLIZIZ.getAid(), user.getSecUid(), i2, null, null, null, -1, 0, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(UUID.randomUUID());
        commentVideoModel.setFakeId(StringBuilderCache.release(sb));
        if (commentLJIIJ != null) {
            commentType = commentLJIIJ.getCommentType();
        }
        commentVideoModel.setReplyCommentType(commentType);
        return commentVideoModel;
    }
}
