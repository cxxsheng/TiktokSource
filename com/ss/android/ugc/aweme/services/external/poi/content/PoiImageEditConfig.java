package com.ss.android.ugc.aweme.services.external.poi.content;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class PoiImageEditConfig implements Serializable {
    public boolean autoPlay;
    public boolean autoPlayMusic;
    public String commentEnterFrom;
    public String commentEnterMethod;
    public String contentSource;
    public String creationId;
    public List<String> draftList;
    public String editPageToast;
    public String enterFrom;
    public String enterMethod;
    public boolean hideEditToolbar;
    public ArrayList<String> imageList;
    public int initialPosition;
    public boolean isIncrement;
    public Map<String, ? extends Object> logParams;
    public String musicId;
    public int musicPanelSource;
    public Function0<Unit> onIntentFailure;
    public Function0<Unit> onIntentReady;
    public String poiBackendType;
    public String poiId;
    public int requestCode;
    public String shootWay;
    public boolean showMusicController;
    public boolean showSetting;
    public boolean skipEditPage;
    public long startTime;
    public String transferEditEventName;
    public boolean needLoadMusic = true;
    public String businessScene = "";

    @Deprecated(message = "无用字段，编辑页已经没有在消费了")
    public static /* synthetic */ void getEnterMethod$annotations() {
    }

    public static final class Builder {
        public final PoiImageEditConfig poiImageEditConfig = new PoiImageEditConfig();

        public final PoiImageEditConfig build() {
            return this.poiImageEditConfig;
        }

        public final Builder autoPlayMusic(boolean z) {
            this.poiImageEditConfig.setAutoPlayMusic(z);
            return this;
        }

        public final Builder needLoadMusic(boolean z) {
            this.poiImageEditConfig.setNeedLoadMusic(z);
            return this;
        }

        public final Builder setAutoPlay(boolean z) {
            this.poiImageEditConfig.setAutoPlay(z);
            return this;
        }

        public final Builder setCommentEnterFrom(String str) {
            this.poiImageEditConfig.setCommentEnterFrom(str);
            return this;
        }

        public final Builder setCommentEnterMethod(String str) {
            this.poiImageEditConfig.setCommentEnterMethod(str);
            return this;
        }

        public final Builder setCreationId(String str) {
            this.poiImageEditConfig.setCreationId(str);
            return this;
        }

        public final Builder setDraftList(List<String> list) {
            this.poiImageEditConfig.setDraftList(list);
            return this;
        }

        public final Builder setEditPageToast(String str) {
            this.poiImageEditConfig.setEditPageToast(str);
            return this;
        }

        @Deprecated(message = "")
        public final Builder setEnterMethod(String str) {
            this.poiImageEditConfig.setEnterMethod(str);
            return this;
        }

        public final Builder setImageList(ArrayList<String> arrayList) {
            this.poiImageEditConfig.setImageList(arrayList);
            return this;
        }

        public final Builder setInitialPosition(int i) {
            this.poiImageEditConfig.setInitialPosition(i);
            return this;
        }

        public final Builder setIsIncrement(boolean z) {
            this.poiImageEditConfig.setIncrement(z);
            return this;
        }

        public final Builder setLogParams(Map<String, ? extends Object> map) {
            this.poiImageEditConfig.setLogParams(map);
            return this;
        }

        public final Builder setMusicId(String str) {
            this.poiImageEditConfig.setMusicId(str);
            return this;
        }

        public final Builder setMusicPanelSource(int i) {
            this.poiImageEditConfig.setMusicPanelSource(i);
            return this;
        }

        public final Builder setPoiBackendType(String str) {
            this.poiImageEditConfig.setPoiBackendType(str);
            return this;
        }

        public final Builder setPoiId(String str) {
            this.poiImageEditConfig.setPoiId(str);
            return this;
        }

        public final Builder setRequestCode(int i) {
            this.poiImageEditConfig.setRequestCode(i);
            return this;
        }

        public final Builder setShootWay(String str) {
            this.poiImageEditConfig.setShootWay(str);
            return this;
        }

        public final Builder setSkipEditPage(boolean z) {
            this.poiImageEditConfig.setSkipEditPage(z);
            return this;
        }

        public final Builder setStartTime(long j) {
            this.poiImageEditConfig.setStartTime(j);
            return this;
        }

        public final Builder showMusicController(boolean z) {
            this.poiImageEditConfig.setShowMusicController(z);
            return this;
        }

        public final Builder showSetting(boolean z) {
            this.poiImageEditConfig.setShowSetting(z);
            return this;
        }

        public final Builder setBusinessScene(String businessScene) {
            Intrinsics.checkNotNullParameter(businessScene, "businessScene");
            this.poiImageEditConfig.setBusinessScene(businessScene);
            return this;
        }

        public final Builder setContentSource(String contentSource) {
            Intrinsics.checkNotNullParameter(contentSource, "contentSource");
            this.poiImageEditConfig.setContentSource(contentSource);
            return this;
        }

        public final Builder setEnterFrom(String enterFrom) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.poiImageEditConfig.setEnterFrom(enterFrom);
            return this;
        }

        public final Builder setHideEditToolbar(Boolean bool) {
            boolean zBooleanValue;
            PoiImageEditConfig poiImageEditConfig = this.poiImageEditConfig;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            poiImageEditConfig.setHideEditToolbar(zBooleanValue);
            return this;
        }

        public final Builder setOnIntentFailure(Function0<Unit> onIntentFailure) {
            Intrinsics.checkNotNullParameter(onIntentFailure, "onIntentFailure");
            this.poiImageEditConfig.setOnIntentFailure(onIntentFailure);
            return this;
        }

        public final Builder setOnIntentReady(Function0<Unit> onIntentReady) {
            Intrinsics.checkNotNullParameter(onIntentReady, "onIntentReady");
            this.poiImageEditConfig.setOnIntentReady(onIntentReady);
            return this;
        }

        public final Builder setTransferEditEventName(String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.poiImageEditConfig.setTransferEditEventName(eventName);
            return this;
        }
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final boolean getAutoPlayMusic() {
        return this.autoPlayMusic;
    }

    public final String getBusinessScene() {
        return this.businessScene;
    }

    public final String getCommentEnterFrom() {
        return this.commentEnterFrom;
    }

    public final String getCommentEnterMethod() {
        return this.commentEnterMethod;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final List<String> getDraftList() {
        return this.draftList;
    }

    public final String getEditPageToast() {
        return this.editPageToast;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean getHideEditToolbar() {
        return this.hideEditToolbar;
    }

    public final ArrayList<String> getImageList() {
        return this.imageList;
    }

    public final int getInitialPosition() {
        return this.initialPosition;
    }

    public final Map<String, Object> getLogParams() {
        return this.logParams;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final int getMusicPanelSource() {
        return this.musicPanelSource;
    }

    public final boolean getNeedLoadMusic() {
        return this.needLoadMusic;
    }

    public final Function0<Unit> getOnIntentFailure() {
        return this.onIntentFailure;
    }

    public final Function0<Unit> getOnIntentReady() {
        return this.onIntentReady;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowMusicController() {
        return this.showMusicController;
    }

    public final boolean getShowSetting() {
        return this.showSetting;
    }

    public final boolean getSkipEditPage() {
        return this.skipEditPage;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTransferEditEventName() {
        return this.transferEditEventName;
    }

    public final boolean isIncrement() {
        return this.isIncrement;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setAutoPlayMusic(boolean z) {
        this.autoPlayMusic = z;
    }

    public final void setCommentEnterFrom(String str) {
        this.commentEnterFrom = str;
    }

    public final void setCommentEnterMethod(String str) {
        this.commentEnterMethod = str;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setDraftList(List<String> list) {
        this.draftList = list;
    }

    public final void setEditPageToast(String str) {
        this.editPageToast = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setHideEditToolbar(boolean z) {
        this.hideEditToolbar = z;
    }

    public final void setImageList(ArrayList<String> arrayList) {
        this.imageList = arrayList;
    }

    public final void setIncrement(boolean z) {
        this.isIncrement = z;
    }

    public final void setInitialPosition(int i) {
        this.initialPosition = i;
    }

    public final void setLogParams(Map<String, ? extends Object> map) {
        this.logParams = map;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicPanelSource(int i) {
        this.musicPanelSource = i;
    }

    public final void setNeedLoadMusic(boolean z) {
        this.needLoadMusic = z;
    }

    public final void setOnIntentFailure(Function0<Unit> function0) {
        this.onIntentFailure = function0;
    }

    public final void setOnIntentReady(Function0<Unit> function0) {
        this.onIntentReady = function0;
    }

    public final void setPoiBackendType(String str) {
        this.poiBackendType = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShowMusicController(boolean z) {
        this.showMusicController = z;
    }

    public final void setShowSetting(boolean z) {
        this.showSetting = z;
    }

    public final void setSkipEditPage(boolean z) {
        this.skipEditPage = z;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setTransferEditEventName(String str) {
        this.transferEditEventName = str;
    }

    public final void setBusinessScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.businessScene = str;
    }
}
