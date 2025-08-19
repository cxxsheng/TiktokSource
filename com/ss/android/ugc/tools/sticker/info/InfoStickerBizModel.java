package com.ss.android.ugc.tools.sticker.info;

import X.C0SZB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class InfoStickerBizModel {

    @SerializedName("has_text_sticker")
    public boolean hasTextSticker;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("in_duration")
    public int inDuration;

    @SerializedName("in_path")
    public String inPath;

    @SerializedName("in_pixel_template")
    public boolean inPixelTemplate;

    @SerializedName("is_aigc_slot")
    public boolean isAigcSlot;

    @SerializedName("is_buffer_sticker")
    public boolean isBufferSticker;

    @SerializedName("is_dynamic")
    public boolean isDynamicSticker;

    @SerializedName("is_pin")
    public boolean isPin;
    public C0SZB itemInfo;

    @SerializedName("lyric_fontId")
    public String mLyricFontId;

    @SerializedName("lyric_fontPath")
    public String mLyricFontPath;

    @SerializedName("lyric_in_point")
    public int mLyricInPoint;

    @SerializedName("lyric_info")
    public String mLyricInfo;

    @SerializedName("lyric_out_point")
    public int mLyricOutPoint;

    @SerializedName("lyric_start_time")
    public int mLyricStartTime;

    @SerializedName("mob_params")
    public StickerMobParams mobParams;

    @SerializedName("out_duration")
    public int outDuration;

    @SerializedName("out_path")
    @DraftTransMark
    public String outPath;

    @SerializedName("pin_algorithm_file")
    public String pinAlgorithmFile;

    @SerializedName("provider_effect")
    public String providerEffect;
    public transient boolean restoreFromDraft;
    public transient boolean restoreFromPublishPreview;

    @SerializedName("subLayer")
    public int subLayer;

    @SerializedName("support_canvas")
    public boolean supportCanvas;

    @SerializedName("index")
    public int index = -1;
    public String stickerUuid = "";

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path = "";

    @SerializedName("info_sticker_type")
    public int infoStickerType = -1;

    @SerializedName("sticker_id")
    public String stickerId = "";

    @SerializedName("extras")
    public String[] extras = new String[0];

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    @SerializedName("extra2")
    public String extra2 = "";

    @SerializedName("extra3")
    public String extra3 = "";

    @SerializedName("extra4")
    public String extra4 = "";

    @SerializedName("extra5")
    public String extra5 = "";

    @SerializedName("lyric_color")
    public int mLyricColor = -1;

    @SerializedName("lyric_music_loop")
    public boolean mLyricMusicLoop = true;

    public final String getExtra() {
        return this.extra;
    }

    public final String getExtra2() {
        return this.extra2;
    }

    public final String getExtra3() {
        return this.extra3;
    }

    public final String getExtra4() {
        return this.extra4;
    }

    public final String getExtra5() {
        return this.extra5;
    }

    public final String[] getExtras() {
        return this.extras;
    }

    public final boolean getHasTextSticker() {
        return this.hasTextSticker;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getInDuration() {
        return this.inDuration;
    }

    public final String getInPath() {
        return this.inPath;
    }

    public final boolean getInPixelTemplate() {
        return this.inPixelTemplate;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getInfoStickerType() {
        return this.infoStickerType;
    }

    public final C0SZB getItemInfo() {
        return this.itemInfo;
    }

    public final int getMLyricColor() {
        return this.mLyricColor;
    }

    public final String getMLyricFontId() {
        return this.mLyricFontId;
    }

    public final String getMLyricFontPath() {
        return this.mLyricFontPath;
    }

    public final int getMLyricInPoint() {
        return this.mLyricInPoint;
    }

    public final String getMLyricInfo() {
        return this.mLyricInfo;
    }

    public final boolean getMLyricMusicLoop() {
        return this.mLyricMusicLoop;
    }

    public final int getMLyricOutPoint() {
        return this.mLyricOutPoint;
    }

    public final int getMLyricStartTime() {
        return this.mLyricStartTime;
    }

    public final StickerMobParams getMobParams() {
        return this.mobParams;
    }

    public final int getOutDuration() {
        return this.outDuration;
    }

    public final String getOutPath() {
        return this.outPath;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPinAlgorithmFile() {
        return this.pinAlgorithmFile;
    }

    public final String getProviderEffect() {
        return this.providerEffect;
    }

    public final boolean getRestoreFromDraft() {
        return this.restoreFromDraft;
    }

    public final boolean getRestoreFromPublishPreview() {
        return this.restoreFromPublishPreview;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerUuid() {
        return this.stickerUuid;
    }

    public final int getSubLayer() {
        return this.subLayer;
    }

    public final boolean getSupportCanvas() {
        return this.supportCanvas;
    }

    public final boolean isAigcSlot() {
        return this.isAigcSlot;
    }

    public final boolean isBufferSticker() {
        return this.isBufferSticker;
    }

    public final boolean isDynamicSticker() {
        return this.isDynamicSticker;
    }

    public final boolean isPin() {
        return this.isPin;
    }

    public final void setAigcSlot(boolean z) {
        this.isAigcSlot = z;
    }

    public final void setBufferSticker(boolean z) {
        this.isBufferSticker = z;
    }

    public final void setDynamicSticker(boolean z) {
        this.isDynamicSticker = z;
    }

    public final void setExtras(String[] strArr) {
        this.extras = strArr;
    }

    public final void setHasTextSticker(boolean z) {
        this.hasTextSticker = z;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setInDuration(int i) {
        this.inDuration = i;
    }

    public final void setInPath(String str) {
        this.inPath = str;
    }

    public final void setInPixelTemplate(boolean z) {
        this.inPixelTemplate = z;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setInfoStickerType(int i) {
        this.infoStickerType = i;
    }

    public final void setItemInfo(C0SZB c0szb) {
        this.itemInfo = c0szb;
    }

    public final void setMLyricColor(int i) {
        this.mLyricColor = i;
    }

    public final void setMLyricFontId(String str) {
        this.mLyricFontId = str;
    }

    public final void setMLyricFontPath(String str) {
        this.mLyricFontPath = str;
    }

    public final void setMLyricInPoint(int i) {
        this.mLyricInPoint = i;
    }

    public final void setMLyricInfo(String str) {
        this.mLyricInfo = str;
    }

    public final void setMLyricMusicLoop(boolean z) {
        this.mLyricMusicLoop = z;
    }

    public final void setMLyricOutPoint(int i) {
        this.mLyricOutPoint = i;
    }

    public final void setMLyricStartTime(int i) {
        this.mLyricStartTime = i;
    }

    public final void setMobParams(StickerMobParams stickerMobParams) {
        this.mobParams = stickerMobParams;
    }

    public final void setOutDuration(int i) {
        this.outDuration = i;
    }

    public final void setOutPath(String str) {
        this.outPath = str;
    }

    public final void setPin(boolean z) {
        this.isPin = z;
    }

    public final void setPinAlgorithmFile(String str) {
        this.pinAlgorithmFile = str;
    }

    public final void setProviderEffect(String str) {
        this.providerEffect = str;
    }

    public final void setRestoreFromDraft(boolean z) {
        this.restoreFromDraft = z;
    }

    public final void setRestoreFromPublishPreview(boolean z) {
        this.restoreFromPublishPreview = z;
    }

    public final void setSubLayer(int i) {
        this.subLayer = i;
    }

    public final void setSupportCanvas(boolean z) {
        this.supportCanvas = z;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setExtra2(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra2 = str;
    }

    public final void setExtra3(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra3 = str;
    }

    public final void setExtra4(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra4 = str;
    }

    public final void setExtra5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra5 = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setStickerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerId = str;
    }

    public final void setStickerUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerUuid = str;
    }
}
