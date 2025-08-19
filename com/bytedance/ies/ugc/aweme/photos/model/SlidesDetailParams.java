package com.bytedance.ies.ugc.aweme.photos.model;

import X.C0UPX;
import X.C1673310tXK;
import X.InterfaceC1067450dm8;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bytedance.android.page_params.base.BasePageData;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;

/* loaded from: classes28.dex */
public final class SlidesDetailParams extends BasePageData {
    public static final C1673310tXK Companion = new Object() { // from class: X.0tXK
    };
    public String awemeId;
    public Bitmap bitmap;
    public Bitmap coverBitmap;
    public String enterLocate;
    public String enterMethod;
    public String eventType;
    public Bundle extraBundle;
    public int followFrom;
    public int followFromPre;
    public String hashTagFromGroupId;
    public int imageHeight;
    public int[] imageLocationInWindow;
    public int imageWidth;
    public boolean isPullDownCloseable;
    public boolean keepPause;
    public Bundle mobExtras;
    public int musicPosition;
    public Boolean muteBGM;
    public int pageType;
    public C0UPX photosStateDetailConfig;
    public String playerKey;
    public int position;
    public String previousPage;
    public InterfaceC1067450dm8 referrerTrackNode;
    public String searchParams;
    public boolean stopByDrag;
    public VideoCommentPageParam videoCommentPageParam;
    public int videoInitialStartTimeMs;
    public boolean enablePhotoAutoPlay = true;
    public boolean needMobVideoPlay = true;
    public boolean needMobVideoPlayFinish = true;
    public int transitionAnimationType = 1;
    public Boolean disableScaleInEnterAnim = Boolean.FALSE;
    public boolean changeMuteBGMWithAutoPlay = true;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean getChangeMuteBGMWithAutoPlay() {
        return this.changeMuteBGMWithAutoPlay;
    }

    public final Bitmap getCoverBitmap() {
        return this.coverBitmap;
    }

    public final Boolean getDisableScaleInEnterAnim() {
        return this.disableScaleInEnterAnim;
    }

    public final boolean getEnablePhotoAutoPlay() {
        return this.enablePhotoAutoPlay;
    }

    public final String getEnterLocate() {
        return this.enterLocate;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final Bundle getExtraBundle() {
        return this.extraBundle;
    }

    public final int getFollowFrom() {
        return this.followFrom;
    }

    public final int getFollowFromPre() {
        return this.followFromPre;
    }

    public final String getHashTagFromGroupId() {
        return this.hashTagFromGroupId;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final int[] getImageLocationInWindow() {
        return this.imageLocationInWindow;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final boolean getKeepPause() {
        return this.keepPause;
    }

    public final Bundle getMobExtras() {
        return this.mobExtras;
    }

    public final int getMusicPosition() {
        return this.musicPosition;
    }

    public final Boolean getMuteBGM() {
        return this.muteBGM;
    }

    public final boolean getNeedMobVideoPlay() {
        return this.needMobVideoPlay;
    }

    public final boolean getNeedMobVideoPlayFinish() {
        return this.needMobVideoPlayFinish;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final C0UPX getPhotosStateDetailConfig() {
        return this.photosStateDetailConfig;
    }

    public final String getPlayerKey() {
        return this.playerKey;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final InterfaceC1067450dm8 getReferrerTrackNode() {
        return this.referrerTrackNode;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final boolean getStopByDrag() {
        return this.stopByDrag;
    }

    public final int getTransitionAnimationType() {
        return this.transitionAnimationType;
    }

    public final VideoCommentPageParam getVideoCommentPageParam() {
        return this.videoCommentPageParam;
    }

    public final int getVideoInitialStartTimeMs() {
        return this.videoInitialStartTimeMs;
    }

    public final boolean isPullDownCloseable() {
        return this.isPullDownCloseable;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setChangeMuteBGMWithAutoPlay(boolean z) {
        this.changeMuteBGMWithAutoPlay = z;
    }

    public final void setCoverBitmap(Bitmap bitmap) {
        this.coverBitmap = bitmap;
    }

    public final void setDisableScaleInEnterAnim(Boolean bool) {
        this.disableScaleInEnterAnim = bool;
    }

    public final void setEnablePhotoAutoPlay(boolean z) {
        this.enablePhotoAutoPlay = z;
    }

    public final void setEnterLocate(String str) {
        this.enterLocate = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setExtraBundle(Bundle bundle) {
        this.extraBundle = bundle;
    }

    public final void setFollowFrom(int i) {
        this.followFrom = i;
    }

    public final void setFollowFromPre(int i) {
        this.followFromPre = i;
    }

    public final void setHashTagFromGroupId(String str) {
        this.hashTagFromGroupId = str;
    }

    public final void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public final void setImageLocationInWindow(int[] iArr) {
        this.imageLocationInWindow = iArr;
    }

    public final void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public final void setKeepPause(boolean z) {
        this.keepPause = z;
    }

    public final void setMobExtras(Bundle bundle) {
        this.mobExtras = bundle;
    }

    public final void setMusicPosition(int i) {
        this.musicPosition = i;
    }

    public final void setMuteBGM(Boolean bool) {
        this.muteBGM = bool;
    }

    public final void setNeedMobVideoPlay(boolean z) {
        this.needMobVideoPlay = z;
    }

    public final void setNeedMobVideoPlayFinish(boolean z) {
        this.needMobVideoPlayFinish = z;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    public final void setPhotosStateDetailConfig(C0UPX c0upx) {
        this.photosStateDetailConfig = c0upx;
    }

    public final void setPlayerKey(String str) {
        this.playerKey = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setPullDownCloseable(boolean z) {
        this.isPullDownCloseable = z;
    }

    public final void setReferrerTrackNode(InterfaceC1067450dm8 interfaceC1067450dm8) {
        this.referrerTrackNode = interfaceC1067450dm8;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setStopByDrag(boolean z) {
        this.stopByDrag = z;
    }

    public final void setTransitionAnimationType(int i) {
        this.transitionAnimationType = i;
    }

    public final void setVideoCommentPageParam(VideoCommentPageParam videoCommentPageParam) {
        this.videoCommentPageParam = videoCommentPageParam;
    }

    public final void setVideoInitialStartTimeMs(int i) {
        this.videoInitialStartTimeMs = i;
    }
}
