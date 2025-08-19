package com.ss.android.ugc.aweme.editSticker.text.template;

import X.C733960Sjv;
import X.C734000Sjz;
import X.C734400Skd;
import X.C740540SuX;
import X.C741020SvJ;
import X.InterfaceC735680Smh;
import androidx.collection.RenamedArrayMap;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.sticker.model.BaseStickerModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public final class TextTemplateStickerModel extends BaseStickerModel {
    public static final C734000Sjz Companion = new Object() { // from class: X.0Sjz
    };

    @SerializedName("ai_generated_text_cnt")
    public int aiGeneratedTextCnt;

    @SerializedName("align")
    public Integer alignMode;

    @SerializedName("alpha")
    public float alpha;

    @SerializedName("audio_path_list")
    public List<String> audioPathList;

    @SerializedName("old_text")
    public String audioText;

    @SerializedName("audio_track_duration")
    public int audioTrackDuration;

    @SerializedName("audio_track_file_path")
    public String audioTrackFilePath;

    @SerializedName("audio_track_index")
    public int audioTrackIndex;
    public transient List<? extends InterfaceC735680Smh> bubbleItems;

    @SerializedName("create_time_stamp")
    public long createTimeStamp;
    public final Map<Integer, String> defaultText;

    @SerializedName("depend_res_id_list")
    public List<String> dependResIDList;

    @SerializedName("depend_res_path_list")
    public List<String> dependResPathList;

    @SerializedName("editable")
    public boolean editable;

    @SerializedName("effect_id")
    public String effectID;

    @SerializedName("font_type")
    public String fontType;

    @SerializedName("has_edit_time")
    public boolean hasEditTime;

    @SerializedName("has_read_text_audio")
    public boolean hasReadTextAudio;

    @SerializedName("height")
    public float height;

    @SerializedName("highlight_list")
    public List<Pair<Integer, Integer>> highlightList;

    @SerializedName("in_pixel_template")
    public boolean inPixelTemplate;

    @SerializedName("index")
    public int index;

    @SerializedName("is_ai_generated_text")
    public int isAIGeneratedText;

    @SerializedName("is_dynamic")
    public boolean isDynamicSticker;

    @SerializedName("is_from_text_panel")
    public boolean isFromTextPanel;

    @SerializedName("is_normal_text_sticker")
    public boolean isNormalTextSticker;

    @SerializedName("is_recent_used")
    public boolean isRecentUsed;

    @SerializedName("is_self_tone")
    public boolean isSelfTone;
    public boolean isTextSticker;

    @SerializedName("is_use_new_text_template")
    public boolean isUseNewTextTemplate;
    public int layer;

    @SerializedName("need_extra_bounding_box_padding")
    public Boolean needExtraBoundingBoxPadding;

    @SerializedName("nle_uuid")
    public String nleAudioTrackUuid;

    @SerializedName("offset_x")
    public float offsetX;

    @SerializedName("offset_y")
    public float offsetY;
    public C740540SuX originTextSticker;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("preset_uuids")
    public String presetUUIDs;

    @SerializedName("resource_id")
    public String resourceId;
    public transient boolean restoreFromDraft;
    public transient boolean restoreFromPublishPreview;
    public NLETrackSlot segment;

    @SerializedName("selected_tab_name")
    public String selectTabName;

    @SerializedName("speaker_id")
    public String speakerID;
    public List<? extends NLEStyText> style;

    @SerializedName("subtitles_id")
    public String subtitlesId;

    @SerializedName("subtitles_template_id")
    public String subtitlesTemplateId;

    @SerializedName("tab_id")
    public String tabId;
    public final Map<Integer, Integer> templateAlignModes;
    public final Map<Integer, String> templateFontTypes;

    @SerializedName("template_original_slot_id")
    public String templateOriginalSlotId;

    @SerializedName("template_tts_bind_id")
    public String templateTTSBindId;

    @SerializedName("template_text")
    public String templateText;
    public final Map<Integer, Integer> templateTextColors;
    public final Map<Integer, Integer> templateTextModes;

    @SerializedName("color")
    public Integer textColor;
    public List<? extends TextExtraStruct> textExtraList;

    @SerializedName("text_content_list")
    public List<TextContent> textList;

    @SerializedName("textMode")
    public Integer textMode;

    @SerializedName("text_str_ary")
    public String[] textStrAry;

    @SerializedName("time_range_type")
    public int timeRangeType;

    @SerializedName("tts_challenges")
    public List<String> ttsChallenges;

    @SerializedName(UserBox.TYPE)
    public String uuid;

    @SerializedName("voice_effect_id")
    public String voiceEffectId;

    @SerializedName("width")
    public float width;

    public static /* synthetic */ void getBubbleItems$annotations() {
    }

    public final int getAiGeneratedTextCnt() {
        return this.aiGeneratedTextCnt;
    }

    public final Integer getAlignMode() {
        return this.alignMode;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final List<String> getAudioPathList() {
        return this.audioPathList;
    }

    public final String getAudioText() {
        return this.audioText;
    }

    public final int getAudioTrackDuration() {
        return this.audioTrackDuration;
    }

    public final String getAudioTrackFilePath() {
        return this.audioTrackFilePath;
    }

    public final int getAudioTrackIndex() {
        return this.audioTrackIndex;
    }

    public final List<InterfaceC735680Smh> getBubbleItems() {
        return this.bubbleItems;
    }

    public final long getCreateTimeStamp() {
        return this.createTimeStamp;
    }

    public final Map<Integer, String> getDefaultText() {
        return this.defaultText;
    }

    public final List<String> getDependResIDList() {
        return this.dependResIDList;
    }

    public final List<String> getDependResPathList() {
        return this.dependResPathList;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final String getEffectID() {
        return this.effectID;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final boolean getHasEditTime() {
        return this.hasEditTime;
    }

    public final boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final float getHeight() {
        return this.height;
    }

    public final List<Pair<Integer, Integer>> getHighlightList() {
        return this.highlightList;
    }

    public final boolean getInPixelTemplate() {
        return this.inPixelTemplate;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final Boolean getNeedExtraBoundingBoxPadding() {
        return this.needExtraBoundingBoxPadding;
    }

    public final String getNleAudioTrackUuid() {
        return this.nleAudioTrackUuid;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final C740540SuX getOriginTextSticker() {
        return this.originTextSticker;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPresetUUIDs() {
        return this.presetUUIDs;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final boolean getRestoreFromDraft() {
        return this.restoreFromDraft;
    }

    public final boolean getRestoreFromPublishPreview() {
        return this.restoreFromPublishPreview;
    }

    public final NLETrackSlot getSegment() {
        return this.segment;
    }

    public final String getSelectTabName() {
        return this.selectTabName;
    }

    public final String getSpeakerID() {
        return this.speakerID;
    }

    public final List<NLEStyText> getStyle() {
        return this.style;
    }

    public final String getSubtitlesId() {
        return this.subtitlesId;
    }

    public final String getSubtitlesTemplateId() {
        return this.subtitlesTemplateId;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final Map<Integer, Integer> getTemplateAlignModes() {
        return this.templateAlignModes;
    }

    public final Map<Integer, String> getTemplateFontTypes() {
        return this.templateFontTypes;
    }

    public final String getTemplateOriginalSlotId() {
        return this.templateOriginalSlotId;
    }

    public final String getTemplateTTSBindId() {
        return this.templateTTSBindId;
    }

    public final String getTemplateText() {
        return this.templateText;
    }

    public final Map<Integer, Integer> getTemplateTextColors() {
        return this.templateTextColors;
    }

    public final Map<Integer, Integer> getTemplateTextModes() {
        return this.templateTextModes;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final List<TextContent> getTextList() {
        return this.textList;
    }

    public final Integer getTextMode() {
        return this.textMode;
    }

    public final String[] getTextStrAry() {
        return this.textStrAry;
    }

    public final int getTimeRangeType() {
        return this.timeRangeType;
    }

    public final List<String> getTtsChallenges() {
        return this.ttsChallenges;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getVoiceEffectId() {
        return this.voiceEffectId;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int isAIGeneratedText() {
        return this.isAIGeneratedText;
    }

    public final boolean isDynamicSticker() {
        return this.isDynamicSticker;
    }

    public final boolean isFromTextPanel() {
        return this.isFromTextPanel;
    }

    public final boolean isNormalTextSticker() {
        return this.isNormalTextSticker;
    }

    public final boolean isRecentUsed() {
        return this.isRecentUsed;
    }

    public final boolean isSelfTone() {
        return this.isSelfTone;
    }

    public final boolean isTextSticker() {
        return this.isTextSticker;
    }

    public final boolean isUseNewTextTemplate() {
        return this.isUseNewTextTemplate;
    }

    public final Map<Integer, String> getTextMap() {
        List<TextContent> list = this.textList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (TextContent textContent : list) {
            linkedHashMap.put(Integer.valueOf(textContent.getIndex()), textContent.getValue());
        }
        return linkedHashMap;
    }

    public TextTemplateStickerModel() {
        this(-1, UUID.randomUUID().toString(), 0.0f, 0.0f, 0.0f, 0.0f, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
    }

    public final String getDependResJsonString() {
        JsonArray jsonArray = new JsonArray();
        List<String> list = this.dependResIDList;
        List<String> list2 = this.dependResPathList;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("resource_id", (String) obj);
            jsonObject.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, list2.get(i));
            jsonArray.add(jsonObject);
            i = i2;
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("depend_resource_list", jsonArray);
        String string = jsonObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getReadText() {
        List<TextContent> list = this.textList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TextContent textContent = (TextContent) obj;
            if (textContent.isMainTitle() && textContent.getValue().length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return C741020SvJ.LIZ(arrayList);
        }
        List<TextContent> list2 = this.textList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            TextContent textContent2 = (TextContent) obj2;
            if (textContent2.getValue().length() > 0 && !Intrinsics.areEqual(textContent2.getValue(), "点击输入文字")) {
                arrayList2.add(obj2);
            }
        }
        return C741020SvJ.LIZ(arrayList2);
    }

    public final List<String> getReadTextList() {
        ArrayList arrayList;
        List<TextContent> list = this.textList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            TextContent textContent = (TextContent) obj;
            if (textContent.isMainTitle() && textContent.getValue().length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextContent) it.next()).getValue());
            }
        } else {
            List<TextContent> list2 = this.textList;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((TextContent) it2.next()).getValue());
            }
        }
        return arrayList;
    }

    public final TextTemplateParam toTextTemplateParam() {
        float rotation = getRotation();
        List<TextContent> list = this.textList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(getScale()), Float.valueOf(getScale()));
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(this.offsetX), Float.valueOf(this.offsetY));
        Float fValueOf = Float.valueOf(0.0f);
        TextTemplateParam textTemplateParam = new TextTemplateParam(listMutableListOf2, rotation, listMutableListOf, 0, getStartTime() / 1000.0f, (getEndTime() - getStartTime()) / 1000.0f, CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf, fValueOf, fValueOf), list);
        textTemplateParam.setLayer(getLayer());
        return textTemplateParam;
    }

    public final void setAIGeneratedText(int i) {
        this.isAIGeneratedText = i;
    }

    public final void setAiGeneratedTextCnt(int i) {
        this.aiGeneratedTextCnt = i;
    }

    public final void setAlignMode(Integer num) {
        this.alignMode = num;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAudioText(String str) {
        this.audioText = str;
    }

    public final void setAudioTrackDuration(int i) {
        this.audioTrackDuration = i;
    }

    public final void setAudioTrackFilePath(String str) {
        this.audioTrackFilePath = str;
    }

    public final void setAudioTrackIndex(int i) {
        this.audioTrackIndex = i;
    }

    public final void setCreateTimeStamp(long j) {
        this.createTimeStamp = j;
    }

    public final void setDynamicSticker(boolean z) {
        this.isDynamicSticker = z;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setFromTextPanel(boolean z) {
        this.isFromTextPanel = z;
    }

    public final void setHasEditTime(boolean z) {
        this.hasEditTime = z;
    }

    public final void setHasReadTextAudio(boolean z) {
        this.hasReadTextAudio = z;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setHighlightList(List<Pair<Integer, Integer>> list) {
        this.highlightList = list;
    }

    public final void setInPixelTemplate(boolean z) {
        this.inPixelTemplate = z;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLayer(int i) {
        this.layer = i;
    }

    public final void setNeedExtraBoundingBoxPadding(Boolean bool) {
        this.needExtraBoundingBoxPadding = bool;
    }

    public final void setNormalTextSticker(boolean z) {
        this.isNormalTextSticker = z;
    }

    public final void setOffsetX(float f) {
        this.offsetX = f;
    }

    public final void setOffsetY(float f) {
        this.offsetY = f;
    }

    public final void setOriginTextSticker(C740540SuX c740540SuX) {
        this.originTextSticker = c740540SuX;
    }

    public final void setPresetUUIDs(String str) {
        this.presetUUIDs = str;
    }

    public final void setRecentUsed(boolean z) {
        this.isRecentUsed = z;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setRestoreFromDraft(boolean z) {
        this.restoreFromDraft = z;
    }

    public final void setRestoreFromPublishPreview(boolean z) {
        this.restoreFromPublishPreview = z;
    }

    public final void setSegment(NLETrackSlot nLETrackSlot) {
        this.segment = nLETrackSlot;
    }

    public final void setSelfTone(boolean z) {
        this.isSelfTone = z;
    }

    public final void setSpeakerID(String str) {
        this.speakerID = str;
    }

    public final void setSubtitlesId(String str) {
        this.subtitlesId = str;
    }

    public final void setSubtitlesTemplateId(String str) {
        this.subtitlesTemplateId = str;
    }

    public final void setTemplateOriginalSlotId(String str) {
        this.templateOriginalSlotId = str;
    }

    public final void setTemplateTTSBindId(String str) {
        this.templateTTSBindId = str;
    }

    public final void setTemplateText(String str) {
        this.templateText = str;
    }

    public final void setTextColor(Integer num) {
        this.textColor = num;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        this.textExtraList = list;
    }

    public final void setTextMode(Integer num) {
        this.textMode = num;
    }

    public final void setTextSticker(boolean z) {
        this.isTextSticker = z;
    }

    public final void setTimeRangeType(int i) {
        this.timeRangeType = i;
    }

    public final void setTtsChallenges(List<String> list) {
        this.ttsChallenges = list;
    }

    public final void setUseNewTextTemplate(boolean z) {
        this.isUseNewTextTemplate = z;
    }

    public final void setVoiceEffectId(String str) {
        this.voiceEffectId = str;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final void setAudioPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPathList = list;
    }

    public final void setBubbleItems(List<? extends InterfaceC735680Smh> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bubbleItems = list;
    }

    public final void setDependResIDList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dependResIDList = list;
    }

    public final void setDependResPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dependResPathList = list;
    }

    public final void setEffectID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectID = str;
    }

    public final void setNleAudioTrackUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nleAudioTrackUuid = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setSelectTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTabName = str;
    }

    public final void setStyle(List<? extends NLEStyText> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.style = list;
    }

    public final void setTabId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabId = str;
    }

    public final void setTextList(List<TextContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textList = list;
    }

    public final void setTextStrAry(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.textStrAry = strArr;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public final TextTemplateParam toTextTemplateParam(int i, int i2, boolean z) {
        float rotation = getRotation();
        List<TextContent> list = this.textList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(getScale()), Float.valueOf(getScale()));
        Float fValueOf = Float.valueOf(0.0f);
        TextTemplateParam textTemplateParam = new TextTemplateParam(CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf), rotation, listMutableListOf, 0, getStartTime() / 1000.0f, (getEndTime() - getStartTime()) / 1000.0f, CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf, fValueOf, fValueOf), list);
        float fLJ = C733960Sjv.LJ(getCenterX(), i, z);
        float fLJI = C733960Sjv.LJI(getCenterY(), i2, z);
        textTemplateParam.getPosition().set(0, Float.valueOf(fLJ));
        textTemplateParam.getPosition().set(1, Float.valueOf(fLJI));
        this.offsetX = fLJ;
        this.offsetY = fLJI;
        textTemplateParam.setLayer(getLayer());
        return textTemplateParam;
    }

    public final TextTemplateParam toTextTemplateParamInPixel(int i, int i2, int i3, int i4) {
        float rotation = getRotation();
        List<TextContent> list = this.textList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(getScale()), Float.valueOf(getScale()));
        Float fValueOf = Float.valueOf(0.0f);
        TextTemplateParam textTemplateParam = new TextTemplateParam(CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf), rotation, listMutableListOf, 0, getStartTime() / 1000.0f, (getEndTime() - getStartTime()) / 1000.0f, CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf, fValueOf, fValueOf), list);
        float centerX = (((getCenterX() - ((i - i3) / 2.0f)) * 2.0f) / i3) - 1;
        float fLJII = C733960Sjv.LJII(getCenterY(), i2, i4);
        textTemplateParam.getPosition().set(0, Float.valueOf(centerX));
        textTemplateParam.getPosition().set(1, Float.valueOf(fLJII));
        this.offsetX = centerX;
        this.offsetY = fLJII;
        textTemplateParam.setLayer(getLayer());
        return textTemplateParam;
    }

    public final void updateFromJson(int i, int i2, TextTemplateParam textTemplateParam, boolean z) {
        TextContent textContent;
        C734400Skd textParams;
        if (textTemplateParam != null) {
            setCenterX(C733960Sjv.LIZJ(textTemplateParam.getPosition().get(0).floatValue(), i, z));
            setCenterY(C733960Sjv.LIZLLL(textTemplateParam.getPosition().get(1).floatValue(), i2, z));
            this.width = (((textTemplateParam.getBoundingBox().get(2).floatValue() - textTemplateParam.getBoundingBox().get(0).floatValue()) * i) * 0.5f) / textTemplateParam.getScale().get(0).floatValue();
            this.height = (((textTemplateParam.getBoundingBox().get(3).floatValue() - textTemplateParam.getBoundingBox().get(1).floatValue()) * i2) * 0.5f) / textTemplateParam.getScale().get(1).floatValue();
            this.offsetX = textTemplateParam.getPosition().get(0).floatValue();
            this.offsetY = textTemplateParam.getPosition().get(1).floatValue();
            float f = 1000;
            setStartTime((int) (textTemplateParam.getStartTime() * f));
            setUiStartTime(getStartTime());
            setEndTime((int) ((textTemplateParam.getStartTime() + textTemplateParam.getDuration()) * f));
            setUiEndTime(getEndTime());
            this.textList = textTemplateParam.getTextList();
            setLayer(textTemplateParam.getLayer());
            setRotation(textTemplateParam.getRotation());
            setScale(textTemplateParam.getScale().get(0).floatValue());
            for (TextContent textContent2 : textTemplateParam.getTextList()) {
                if (this.templateTextModes.get(Integer.valueOf(textContent2.getIndex())) == null && (textContent = (TextContent) CollectionsKt___CollectionsKt.getOrNull(textTemplateParam.getTextList(), textContent2.getIndex())) != null && (textParams = textContent.getTextParams()) != null) {
                    Integer numLIZ = textParams.LIZ();
                    if (numLIZ != null) {
                        this.templateAlignModes.put(Integer.valueOf(textContent2.getIndex()), Integer.valueOf(numLIZ.intValue()));
                    }
                    ArrayList<Float> arrayListLJFF = textParams.LJFF();
                    if (arrayListLJFF != null) {
                        this.templateTextColors.put(Integer.valueOf(textContent2.getIndex()), Integer.valueOf((int) NLEEditorJniJNI.NLEStyText_RGBA2ARGB(arrayListLJFF)));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTemplateStickerModel(int i, String uuid, float f, float f2, float f3, float f4, String tabId, String effectID, String path, List<String> dependResIDList, List<String> dependResPathList, int i2, List<TextContent> textList, boolean z, int i3, String nleAudioTrackUuid, String str, int i4, String str2, String str3, List<String> audioPathList, String str4, String[] textStrAry, String str5, boolean z2, Integer num, Integer num2, Integer num3, String str6, String str7, String str8, boolean z3, boolean z4, int i5, int i6, List<String> list, String selectTabName, float f5, long j, int i7, boolean z5, boolean z6, String str9, String str10, boolean z7, String str11, String str12, List<Pair<Integer, Integer>> list2, boolean z8, Boolean bool, boolean z9, boolean z10) {
        super(0.0f, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0);
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dependResIDList, "dependResIDList");
        Intrinsics.checkNotNullParameter(dependResPathList, "dependResPathList");
        Intrinsics.checkNotNullParameter(textList, "textList");
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
        this.index = i;
        this.uuid = uuid;
        this.offsetX = f;
        this.offsetY = f2;
        this.width = f3;
        this.height = f4;
        this.tabId = tabId;
        this.effectID = effectID;
        this.path = path;
        this.dependResIDList = dependResIDList;
        this.dependResPathList = dependResPathList;
        this.layer = i2;
        this.textList = textList;
        this.hasReadTextAudio = z;
        this.audioTrackIndex = i3;
        this.nleAudioTrackUuid = nleAudioTrackUuid;
        this.templateOriginalSlotId = str;
        this.audioTrackDuration = i4;
        this.audioTrackFilePath = str2;
        this.audioText = str3;
        this.audioPathList = audioPathList;
        this.speakerID = str4;
        this.textStrAry = textStrAry;
        this.templateText = str5;
        this.isRecentUsed = z2;
        this.textMode = num;
        this.textColor = num2;
        this.alignMode = num3;
        this.fontType = str6;
        this.voiceEffectId = str7;
        this.templateTTSBindId = str8;
        this.isSelfTone = z3;
        this.isDynamicSticker = z4;
        this.isAIGeneratedText = i5;
        this.aiGeneratedTextCnt = i6;
        this.ttsChallenges = list;
        this.selectTabName = selectTabName;
        this.alpha = f5;
        this.createTimeStamp = j;
        this.timeRangeType = i7;
        this.hasEditTime = z5;
        this.inPixelTemplate = z6;
        this.resourceId = str9;
        this.presetUUIDs = str10;
        this.isFromTextPanel = z7;
        this.subtitlesId = str11;
        this.subtitlesTemplateId = str12;
        this.highlightList = list2;
        this.isUseNewTextTemplate = z8;
        this.needExtraBoundingBoxPadding = bool;
        this.isNormalTextSticker = z9;
        this.editable = z10;
        this.bubbleItems = CollectionsKt__CollectionsKt.emptyList();
        this.defaultText = new RenamedArrayMap();
        this.templateTextModes = new RenamedArrayMap();
        this.templateTextColors = new RenamedArrayMap();
        this.templateAlignModes = new RenamedArrayMap();
        this.templateFontTypes = new RenamedArrayMap();
        this.style = CollectionsKt__CollectionsKt.emptyList();
        this.originTextSticker = new C740540SuX(1, -1, 2, null, Float.valueOf(1.0f), CollectionsKt__CollectionsKt.emptyList(), null, false, null, null);
    }
}
