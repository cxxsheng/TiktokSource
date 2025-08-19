package com.ss.android.ugc.aweme.services.social;

import X.C500380Jd3;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.familiar.IPageCallback;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContext;
import com.ss.android.ugc.aweme.familiar.canvas.UploadContext;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StoryPublishInfo {
    public static final Companion Companion = new Companion();
    public String activityExtraJson;
    public int activityVideoType;
    public String authorName;
    public boolean autoScale;
    public String awemeTitle;
    public BlackAreaDetectResultWrapper blackAreaDetectResult;
    public boolean canExceedMaxCutTime;
    public int canvasBgColorType;
    public int canvasBorderWidth;
    public CanvasGesture canvasGesture;
    public CanvasInteractContext canvasInteractContext;
    public Pair<Integer, Integer> canvasMove;
    public CanvasNewStyleConfig canvasNewStyleConfig;
    public float canvasScale;
    public Pair<Float, Float> canvasScaleRange;
    public Pair<Integer, Integer> canvasSize;
    public String canvasUri;
    public String creationId;
    public String ecParams;
    public boolean enableInteract;
    public List<String> extraUploadFrames;
    public List<VideoImageExtractBean> extraUploadMedia;
    public Map<Integer, ? extends List<String>> extraUploadText;
    public String groupType;
    public String musicPublishFrom;
    public String noticeId;
    public Bitmap originImg;
    public String originImgUri;
    public Pair<Integer, Integer> screenSize;
    public IPageCallback storyPublishHooker;
    public float subtitleOffsetY = 0.85f;
    public boolean supportCut;
    public int supportMaxCutTimeMs;
    public boolean supportRecognizeSubtitle;
    public UploadContext uploadContext;
    public int videoDuration;

    @JvmStatic
    public static final StoryPublishInfo create(Bitmap bitmap, String str, String str2) {
        return Companion.create(bitmap, str, str2);
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final int getActivityVideoType() {
        return this.activityVideoType;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final boolean getAutoScale() {
        return this.autoScale;
    }

    public final String getAwemeTitle() {
        return this.awemeTitle;
    }

    public final BlackAreaDetectResultWrapper getBlackAreaDetectResult() {
        return this.blackAreaDetectResult;
    }

    public final boolean getCanExceedMaxCutTime() {
        return this.canExceedMaxCutTime;
    }

    public final int getCanvasBgColorType() {
        return this.canvasBgColorType;
    }

    public final int getCanvasBorderWidth() {
        return this.canvasBorderWidth;
    }

    public final CanvasGesture getCanvasGesture() {
        return this.canvasGesture;
    }

    public final CanvasInteractContext getCanvasInteractContext() {
        return this.canvasInteractContext;
    }

    public final Pair<Integer, Integer> getCanvasMove() {
        return this.canvasMove;
    }

    public final CanvasNewStyleConfig getCanvasNewStyleConfig() {
        return this.canvasNewStyleConfig;
    }

    public final float getCanvasScale() {
        return this.canvasScale;
    }

    public final Pair<Float, Float> getCanvasScaleRange() {
        return this.canvasScaleRange;
    }

    public final Pair<Integer, Integer> getCanvasSize() {
        return this.canvasSize;
    }

    public final String getCanvasUri() {
        return this.canvasUri;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEcParams() {
        return this.ecParams;
    }

    public final boolean getEnableInteract() {
        return this.enableInteract;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final List<VideoImageExtractBean> getExtraUploadMedia() {
        return this.extraUploadMedia;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final Bitmap getOriginImg() {
        return this.originImg;
    }

    public final String getOriginImgUri() {
        return this.originImgUri;
    }

    public final Pair<Integer, Integer> getScreenSize() {
        return this.screenSize;
    }

    public final IPageCallback getStoryPublishHooker() {
        return this.storyPublishHooker;
    }

    public final float getSubtitleOffsetY() {
        return this.subtitleOffsetY;
    }

    public final boolean getSupportCut() {
        return this.supportCut;
    }

    public final int getSupportMaxCutTimeMs() {
        return this.supportMaxCutTimeMs;
    }

    public final boolean getSupportRecognizeSubtitle() {
        return this.supportRecognizeSubtitle;
    }

    public final UploadContext getUploadContext() {
        return this.uploadContext;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public StoryPublishInfo() {
        String strLIZ = C500380Jd3.LIZ();
        strLIZ.toString();
        this.creationId = strLIZ;
        this.screenSize = new Pair<>(1080, 1920);
        this.canvasSize = new Pair<>(1080, 1920);
        this.canvasMove = new Pair<>(0, 0);
        this.canvasScale = 1.0f;
        this.videoDuration = 10000;
        this.canvasScaleRange = TuplesKt.to(Float.valueOf(0.25f), Float.valueOf(20.0f));
        this.extraUploadFrames = CollectionsKt__CollectionsKt.emptyList();
        this.extraUploadMedia = CollectionsKt__CollectionsKt.emptyList();
        this.extraUploadText = MapsKt__MapsKt.emptyMap();
        this.supportMaxCutTimeMs = -1;
        this.canExceedMaxCutTime = true;
        this.musicPublishFrom = "";
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityVideoType(int i) {
        this.activityVideoType = i;
    }

    public final void setAuthorName(String str) {
        this.authorName = str;
    }

    public final void setAutoScale(boolean z) {
        this.autoScale = z;
    }

    public final void setAwemeTitle(String str) {
        this.awemeTitle = str;
    }

    public final void setBlackAreaDetectResult(BlackAreaDetectResultWrapper blackAreaDetectResultWrapper) {
        this.blackAreaDetectResult = blackAreaDetectResultWrapper;
    }

    public final void setCanExceedMaxCutTime(boolean z) {
        this.canExceedMaxCutTime = z;
    }

    public final void setCanvasBgColorType(int i) {
        this.canvasBgColorType = i;
    }

    public final void setCanvasBorderWidth(int i) {
        this.canvasBorderWidth = i;
    }

    public final void setCanvasGesture(CanvasGesture canvasGesture) {
        this.canvasGesture = canvasGesture;
    }

    public final void setCanvasInteractContext(CanvasInteractContext canvasInteractContext) {
        this.canvasInteractContext = canvasInteractContext;
    }

    public final void setCanvasNewStyleConfig(CanvasNewStyleConfig canvasNewStyleConfig) {
        this.canvasNewStyleConfig = canvasNewStyleConfig;
    }

    public final void setCanvasScale(float f) {
        this.canvasScale = f;
    }

    public final void setCanvasUri(String str) {
        this.canvasUri = str;
    }

    public final void setEcParams(String str) {
        this.ecParams = str;
    }

    public final void setEnableInteract(boolean z) {
        this.enableInteract = z;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setNoticeId(String str) {
        this.noticeId = str;
    }

    public final void setOriginImg(Bitmap bitmap) {
        this.originImg = bitmap;
    }

    public final void setOriginImgUri(String str) {
        this.originImgUri = str;
    }

    public final void setStoryPublishHooker(IPageCallback iPageCallback) {
        this.storyPublishHooker = iPageCallback;
    }

    public final void setSubtitleOffsetY(float f) {
        this.subtitleOffsetY = f;
    }

    public final void setSupportCut(boolean z) {
        this.supportCut = z;
    }

    public final void setSupportMaxCutTimeMs(int i) {
        this.supportMaxCutTimeMs = i;
    }

    public final void setSupportRecognizeSubtitle(boolean z) {
        this.supportRecognizeSubtitle = z;
    }

    public final void setUploadContext(UploadContext uploadContext) {
        this.uploadContext = uploadContext;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public final void setCanvasMove(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.canvasMove = pair;
    }

    public final void setCanvasScaleRange(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.canvasScaleRange = pair;
    }

    public final void setCanvasSize(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.canvasSize = pair;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setExtraUploadFrames(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extraUploadFrames = list;
    }

    public final void setExtraUploadMedia(List<VideoImageExtractBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extraUploadMedia = list;
    }

    public final void setExtraUploadText(Map<Integer, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraUploadText = map;
    }

    public final void setMusicPublishFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicPublishFrom = str;
    }

    public final StoryPublishInfo setPageCallback(IPageCallback storyPublishHooker) {
        Intrinsics.checkNotNullParameter(storyPublishHooker, "storyPublishHooker");
        this.storyPublishHooker = storyPublishHooker;
        return this;
    }

    public final void setScreenSize(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.screenSize = pair;
    }

    public static final class Companion {
        @JvmStatic
        public final StoryPublishInfo create(Bitmap bitmap, String str, String str2) {
            StoryPublishInfo storyPublishInfo = new StoryPublishInfo();
            storyPublishInfo.setOriginImgUri(str);
            storyPublishInfo.setOriginImg(bitmap);
            storyPublishInfo.setCanvasUri(str2);
            return storyPublishInfo;
        }
    }
}
