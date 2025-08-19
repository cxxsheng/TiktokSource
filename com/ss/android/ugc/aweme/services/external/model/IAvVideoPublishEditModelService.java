package com.ss.android.ugc.aweme.services.external.model;

import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IAvVideoPublishEditModelService {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
    }

    Integer activityVideoType(Object obj);

    boolean forbidSaveDraft(Object obj, boolean z);

    int getAwemeType(Object obj);

    CommentVideoModel getCommentVideoModel(Object obj);

    String getCoverPath(Object obj);

    String getDesc(PublishModel publishModel);

    Map<String, String> getNearbyPublishMocParams(Object obj);

    int[] getOutVideoSizeExceptZero(Object obj);

    int getPrivateType(Object obj);

    String getVideoCoverPath(Object obj);

    boolean hasFilter(Object obj);

    boolean hasSticker(Object obj);

    boolean hasText(Object obj);

    String hotSpotKeyword(Object obj);

    String hotSpotTag(Object obj);

    boolean is24Story(Object obj);

    boolean isCanvasPhoto(Object obj);

    boolean isEdited(Object obj);

    boolean isFromAppletPublish(Object obj);

    boolean isNeedHidePublishDialog(Object obj);

    boolean isNewComerVideo(Object obj);

    boolean isNoLandingMode(Object obj);

    boolean isNotes(Object obj);

    boolean isPublishNoLanding(Object obj);

    boolean isQuickShareToStory(Object obj);

    boolean isRedPacketVideo(Object obj);

    Boolean isRetry(Object obj);

    boolean isScheduledJumpToProfile(Object obj);

    boolean isVideoPublishEditModel(Object obj);

    boolean isVideoReply(Object obj);

    LiveModel livePublishModel(Object obj);

    void loadCoverThumb(Object obj, Object obj2, boolean z);

    String musicId(Object obj);

    Integer nearByPublishType(Object obj);

    String nearbyPublishChoseCircleId(Object obj);

    String nearbyPublishDefaultChoseCircleId(Object obj);

    boolean needBlockPublishToast(Object obj);

    void runWithValidWelfareId(Object obj, Function1<? super String, Unit> function1);

    void setCommentVideoModel(Object obj, CommentVideoModel commentVideoModel);

    String shootEnterFrom(Object obj);

    String stickerIds(Object obj);
}
