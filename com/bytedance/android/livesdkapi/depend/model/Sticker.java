package com.bytedance.android.livesdkapi.depend.model;

import X.C1433190nI2;
import X.C1433490nIW;
import X.C1434770nKa;
import X.C1434790nKc;
import X.C1434840nKh;
import X.C1484910odS;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class Sticker {
    public static final C1434770nKa Companion = new C1434770nKa();
    public int currentValue;

    /* renamed from: default, reason: not valid java name */
    public boolean f4default;
    public String designerEncryptedId;
    public String designerId;
    public boolean disableEffectLink;
    public int disableEffectPreview;
    public Effect effect;
    public EffectTipsInfo effectExtraTipsInfo;
    public EffectTipsInfo effectTipsInfo;
    public boolean enableRhythm;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public boolean game;
    public boolean hasCustomizeDurationConfigFromLoki;
    public String hint;

    @SerializedName("icon_url")
    public C1484910odS icon;

    @SerializedName("id")
    public long id;
    public boolean isBlessing;
    public boolean isDoubleHandGesture;
    public boolean isDownloaded;
    public boolean isDownloading;
    public boolean isHighCost;
    public boolean isNew;
    public boolean isVideoUsedSticker;
    public Boolean isWithoutFace;
    public C1433190nI2 mvBindStickerInfo;

    @SerializedName("name")
    public String name;
    public String parentResId;
    public String replaceBeauty;
    public boolean reviewOriginalFrame;
    public JSONObject rhythmParam;
    public String sdkExtra;
    public C1433490nIW sdkExtraModel;
    public String searchId;
    public int stickerFeature;
    public String stickerPanel;
    public int styleType;
    public List<Sticker> subStickers;

    @SerializedName("tags")
    public List<String> tags;
    public String tagsUpdatedAt;

    @SerializedName("types")
    public List<String> types;
    public String realId = "";
    public String resourceId = "";
    public String effectId = "";
    public String unzipPath = "";
    public List<C1434790nKc> composerConfigList = new ArrayList();
    public ArrayList<String> updateKeys = new ArrayList<>();
    public ArrayList<Integer> coexistGroup = new ArrayList<>();
    public String videoTag = "";
    public String abGroup = "";
    public C1434840nKh gameInfo = new C1434840nKh();
    public int searchResultType = -1;
    public String topTips = "";
    public AigcEffectInfo aigcEffectInfo = new AigcEffectInfo();
    public String interactRules = "";
    public boolean enableCustomizeDurationFromExtra = true;
    public boolean enableCustomizeDurationFromLoki = true;
    public long defaultDuration = 6000;

    @JvmStatic
    public static final boolean equals(Sticker sticker, Sticker sticker2) {
        Companion.getClass();
        return C1434770nKa.LIZ(sticker, sticker2);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "composerConfigList.firstOrNull()", imports = {}))
    public static /* synthetic */ void getSmallItemConfig$annotations() {
    }

    /* loaded from: classes22.dex */
    public static final class AigcEffectInfo {

        @SerializedName("aigc_keyword_position")
        public int LIZJ;

        @SerializedName("aigc_model_req_key")
        public String LIZ = "";

        @SerializedName("aigc_prompt_list")
        public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

        @SerializedName("aigc_keyword_info_list")
        public final List<AigcKeywordInfo> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
        public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 11));

        public final List<AigcKeywordInfo> LIZ() {
            return this.LIZLLL;
        }

        public final String getModelReqKey() {
            return this.LIZ;
        }

        public final Map<String, AigcKeywordInfo> getKeywordInfoMap() {
            return (Map) this.LJ.getValue();
        }

        public final String getModelPrompt(String showKeyword) {
            int i;
            String strLIZ;
            Intrinsics.checkNotNullParameter(showKeyword, "showKeyword");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZIZ);
            int i2 = 0;
            if (this.LIZJ >= arrayList.size() || (i = this.LIZJ) < 0) {
                i = 0;
            }
            this.LIZJ = i;
            AigcKeywordInfo aigcKeywordInfo = getKeywordInfoMap().get(showKeyword);
            if (aigcKeywordInfo != null && (strLIZ = aigcKeywordInfo.LIZ()) != null) {
                showKeyword = strLIZ;
            }
            arrayList.add(i, showKeyword);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i3 = i2 + 1;
                String str = (String) it.next();
                if (i2 > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(',');
                    sb2.append(str);
                    sb.append(StringBuilderCache.release(sb2));
                } else {
                    sb.append(str);
                }
                i2 = i3;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    /* loaded from: classes22.dex */
    public static final class AigcKeywordInfo {

        @SerializedName("show_keyword")
        public String LIZ = "";

        @SerializedName("real_keyword")
        public String LIZIZ = "";

        @SerializedName("default_image_url_list")
        public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

        public final String LIZ() {
            return this.LIZIZ;
        }

        public final String LIZIZ() {
            return this.LIZ;
        }

        public final List<String> getDefaultUrlList() {
            return this.LIZJ;
        }
    }

    /* loaded from: classes16.dex */
    public static final class EffectSubTipInfo {

        @SerializedName("sub_tip")
        public String LIZ;

        @SerializedName("sub_tip_image_url")
        public String LIZIZ;

        public final String getTip() {
            return this.LIZ;
        }

        public final String getTipImageUrl() {
            return this.LIZIZ;
        }

        public EffectSubTipInfo() {
            this("", "");
        }

        public EffectSubTipInfo(String tip, String tipImageUrl) {
            Intrinsics.checkNotNullParameter(tip, "tip");
            Intrinsics.checkNotNullParameter(tipImageUrl, "tipImageUrl");
            this.LIZ = tip;
            this.LIZIZ = tipImageUrl;
        }
    }

    public static final class EffectTipsInfo {

        @SerializedName("tip_text")
        public String LIZ;

        @SerializedName("tip_icon_url")
        public String LIZIZ;

        @SerializedName("tip_title")
        public String LIZJ;

        @SerializedName("jump_url")
        public String LIZLLL;

        @SerializedName("sub_tip_list")
        public final List<EffectSubTipInfo> LJ;

        public final String LIZ() {
            return this.LIZLLL;
        }

        public final List<EffectSubTipInfo> getSubTipList() {
            return this.LJ;
        }

        public final String getTipText() {
            return this.LIZ;
        }

        public final String getTipTitle() {
            return this.LIZJ;
        }

        public EffectTipsInfo() {
            this("", "", "", "", CollectionsKt__CollectionsKt.emptyList());
        }

        public final void LIZIZ(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZLLL = str;
        }

        public final void LIZJ(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZ = str;
        }

        public EffectTipsInfo(String tipText, String tipIcon, String tipTitle, String jumpUrl, List<EffectSubTipInfo> subTipList) {
            Intrinsics.checkNotNullParameter(tipText, "tipText");
            Intrinsics.checkNotNullParameter(tipIcon, "tipIcon");
            Intrinsics.checkNotNullParameter(tipTitle, "tipTitle");
            Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
            Intrinsics.checkNotNullParameter(subTipList, "subTipList");
            this.LIZ = tipText;
            this.LIZIZ = tipIcon;
            this.LIZJ = tipTitle;
            this.LIZLLL = jumpUrl;
            this.LJ = subTipList;
        }
    }

    public final AigcEffectInfo getAigcEffectInfo() {
        return this.aigcEffectInfo;
    }

    public final ArrayList<Integer> getCoexistGroup() {
        return this.coexistGroup;
    }

    public final List<C1434790nKc> getComposerConfigList() {
        return this.composerConfigList;
    }

    public final int getCurrentValue() {
        return this.currentValue;
    }

    public final long getDefaultDuration() {
        return this.defaultDuration;
    }

    public final String getDesignerEncryptedId() {
        return this.designerEncryptedId;
    }

    public final String getDesignerId() {
        return this.designerId;
    }

    public final boolean getDisableEffectLink() {
        return this.disableEffectLink;
    }

    public final int getDisableEffectPreview() {
        return this.disableEffectPreview;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final boolean getEnableCustomizeDurationFromExtra() {
        return this.enableCustomizeDurationFromExtra;
    }

    public final boolean getEnableCustomizeDurationFromLoki() {
        return this.enableCustomizeDurationFromLoki;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final boolean getGame() {
        return this.game;
    }

    public final C1434840nKh getGameInfo() {
        return this.gameInfo;
    }

    public final boolean getHasCustomizeDurationConfigFromLoki() {
        return this.hasCustomizeDurationConfigFromLoki;
    }

    public final String getHint() {
        return this.hint;
    }

    public final C1484910odS getIcon() {
        return this.icon;
    }

    public final long getId() {
        return this.id;
    }

    public final String getInteractRules() {
        return this.interactRules;
    }

    public final C1433190nI2 getMvBindStickerInfo() {
        return this.mvBindStickerInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParentResId() {
        return this.parentResId;
    }

    public final String getRealId() {
        return this.realId;
    }

    public final String getReplaceBeauty() {
        return this.replaceBeauty;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final boolean getReviewOriginalFrame() {
        return this.reviewOriginalFrame;
    }

    public final String getSdkExtra() {
        return this.sdkExtra;
    }

    public final C1433490nIW getSdkExtraModel() {
        return this.sdkExtraModel;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final int getSearchResultType() {
        return this.searchResultType;
    }

    public final int getStickerFeature() {
        return this.stickerFeature;
    }

    public final String getStickerPanel() {
        return this.stickerPanel;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final List<Sticker> getSubStickers() {
        return this.subStickers;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTagsUpdatedAt() {
        return this.tagsUpdatedAt;
    }

    public final String getTopTips() {
        return this.topTips;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public final String getUnzipPath() {
        return this.unzipPath;
    }

    public final ArrayList<String> getUpdateKeys() {
        return this.updateKeys;
    }

    public final boolean isBlessing() {
        return this.isBlessing;
    }

    public final boolean isDoubleHandGesture() {
        return this.isDoubleHandGesture;
    }

    public final boolean isDownloaded() {
        return this.isDownloaded;
    }

    public final boolean isDownloading() {
        return this.isDownloading;
    }

    public final boolean isHighCost() {
        return this.isHighCost;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final boolean isVideoUsedSticker() {
        return this.isVideoUsedSticker;
    }

    public final Boolean isWithoutFace() {
        return this.isWithoutFace;
    }

    public final EffectTipsInfo getEffectTipsInfo() {
        EffectTipsInfo effectTipsInfo = this.effectExtraTipsInfo;
        if (effectTipsInfo == null) {
            return this.effectTipsInfo;
        }
        return effectTipsInfo;
    }

    public final boolean isSubItem() {
        if (this.parentResId != null) {
            return true;
        }
        return false;
    }

    public final boolean enableCustomizeDuration() {
        if (this.hasCustomizeDurationConfigFromLoki) {
            return this.enableCustomizeDurationFromLoki;
        }
        return this.enableCustomizeDurationFromExtra;
    }

    public final String getEffectId() {
        if (StringUtils.isEmpty(this.effectId)) {
            return this.unzipPath;
        }
        return this.effectId;
    }

    public final C1434790nKc getSmallItemConfig() {
        return (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) this.composerConfigList);
    }

    public int hashCode() {
        long j = this.id;
        return (int) (j ^ (j >>> 32));
    }

    public final boolean isAigcSticker() {
        return !this.aigcEffectInfo.LIZ().isEmpty();
    }

    public final boolean isInteractSticker() {
        if (this.interactRules.length() > 0) {
            return true;
        }
        return false;
    }

    public final StickerType getStickerType() {
        if (isAigcSticker()) {
            return StickerType.Aigc;
        }
        if (isInteractSticker()) {
            return StickerType.Interact;
        }
        return StickerType.Normal;
    }

    public final boolean isMVSticker() {
        boolean z;
        String strLIZ;
        C1433190nI2 c1433190nI2 = this.mvBindStickerInfo;
        if (c1433190nI2 != null && (strLIZ = c1433190nI2.LIZ()) != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final String getAbGroup() {
        JsonElement jsonElement;
        try {
            String str = this.extra;
            if (str != null && (jsonElement = new JsonParser().parse(str).getAsJsonObject().get("ab_group")) != null) {
                String asString = jsonElement.getAsString();
                if (asString != null) {
                    return asString;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.Sticker", "getAbGroup", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "";
    }

    public final boolean getDefault() {
        boolean asBoolean = false;
        try {
            if (this.extra != null) {
                JsonElement jsonElement = new JsonParser().parse(this.extra).getAsJsonObject().get("default");
                if (jsonElement == null) {
                    return false;
                }
                asBoolean = jsonElement.getAsBoolean();
                return asBoolean;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.Sticker", "gdef", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return asBoolean;
    }

    public final boolean getEnableRhythm() {
        String str = this.sdkExtra;
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("lensRequirement");
                if (jSONObjectOptJSONObject == null) {
                    return false;
                }
                return jSONObjectOptJSONObject.optBoolean("rhythmicMotion");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.Sticker", "getEnableRhythm", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public final JSONObject getRhythmParam() {
        String str = this.sdkExtra;
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("lensRequirement");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                return jSONObjectOptJSONObject.optJSONObject("rhythmicMotionParam");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.Sticker", "getRhythmParam", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sticker(effectId=");
        sb.append(getEffectId());
        sb.append(", abGroup=");
        sb.append(getAbGroup());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getVideoTag() {
        /*
            r7 = this;
            java.lang.String r6 = ""
            java.lang.String r0 = r7.videoTag
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L53
            java.lang.String r5 = r7.videoTag
            java.lang.String r0 = r7.extra     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L3e
            com.google.gson.JsonParser r1 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L2f
            r1.<init>()     // Catch: java.lang.Exception -> L2f
            java.lang.String r0 = r7.extra     // Catch: java.lang.Exception -> L2f
            com.google.gson.JsonElement r0 = r1.parse(r0)     // Catch: java.lang.Exception -> L2f
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L2f
            java.lang.String r0 = "video_tag"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2d
            java.lang.String r5 = r0.getAsString()     // Catch: java.lang.Exception -> L2f
            if (r5 != 0) goto L3e
        L2d:
            r5 = r6
            goto L3e
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.liv4.dep.mo.Sticker"
            java.lang.String r0 = "getVideoTag"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3e:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L52
            X.0nKc r0 = r7.getSmallItemConfig()
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.LJFF()
            if (r0 == 0) goto L51
            return r0
        L51:
            return r6
        L52:
            return r5
        L53:
            java.lang.String r5 = r7.videoTag
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.depend.model.Sticker.getVideoTag():java.lang.String");
    }

    public final void setBlessing(boolean z) {
        this.isBlessing = z;
    }

    public final void setCurrentValue(int i) {
        this.currentValue = i;
    }

    public final void setDefault(boolean z) {
        this.f4default = z;
    }

    public final void setDefaultDuration(long j) {
        this.defaultDuration = j;
    }

    public final void setDesignerEncryptedId(String str) {
        this.designerEncryptedId = str;
    }

    public final void setDesignerId(String str) {
        this.designerId = str;
    }

    public final void setDisableEffectLink(boolean z) {
        this.disableEffectLink = z;
    }

    public final void setDisableEffectPreview(int i) {
        this.disableEffectPreview = i;
    }

    public final void setDoubleHandGesture(boolean z) {
        this.isDoubleHandGesture = z;
    }

    public final void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    public final void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEffectExtraTipsInfo(EffectTipsInfo effectTipsInfo) {
        this.effectExtraTipsInfo = effectTipsInfo;
    }

    public final void setEffectTipsInfo(EffectTipsInfo effectTipsInfo) {
        this.effectTipsInfo = effectTipsInfo;
    }

    public final void setEnableCustomizeDurationFromExtra(boolean z) {
        this.enableCustomizeDurationFromExtra = z;
    }

    public final void setEnableCustomizeDurationFromLoki(boolean z) {
        this.enableCustomizeDurationFromLoki = z;
    }

    public final void setEnableRhythm(boolean z) {
        this.enableRhythm = z;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setGame(boolean z) {
        this.game = z;
    }

    public final void setHasCustomizeDurationConfigFromLoki(boolean z) {
        this.hasCustomizeDurationConfigFromLoki = z;
    }

    public final void setHighCost(boolean z) {
        this.isHighCost = z;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setIcon(C1484910odS c1484910odS) {
        this.icon = c1484910odS;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setMvBindStickerInfo(C1433190nI2 c1433190nI2) {
        this.mvBindStickerInfo = c1433190nI2;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNew(boolean z) {
        this.isNew = z;
    }

    public final void setParentResId(String str) {
        this.parentResId = str;
    }

    public final void setReplaceBeauty(String str) {
        this.replaceBeauty = str;
    }

    public final void setReviewOriginalFrame(boolean z) {
        this.reviewOriginalFrame = z;
    }

    public final void setRhythmParam(JSONObject jSONObject) {
        this.rhythmParam = jSONObject;
    }

    public final void setSdkExtra(String str) {
        this.sdkExtra = str;
    }

    public final void setSdkExtraModel(C1433490nIW c1433490nIW) {
        this.sdkExtraModel = c1433490nIW;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchResultType(int i) {
        this.searchResultType = i;
    }

    public final void setStickerFeature(int i) {
        this.stickerFeature = i;
    }

    public final void setStickerPanel(String str) {
        this.stickerPanel = str;
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public final void setSubStickers(List<Sticker> list) {
        this.subStickers = list;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTagsUpdatedAt(String str) {
        this.tagsUpdatedAt = str;
    }

    public final void setTypes(List<String> list) {
        this.types = list;
    }

    public final void setVideoUsedSticker(boolean z) {
        this.isVideoUsedSticker = z;
    }

    public final void setWithoutFace(Boolean bool) {
        this.isWithoutFace = bool;
    }

    public final void setAbGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.abGroup = str;
    }

    public final void setAigcEffectInfo(AigcEffectInfo aigcEffectInfo) {
        Intrinsics.checkNotNullParameter(aigcEffectInfo, "<set-?>");
        this.aigcEffectInfo = aigcEffectInfo;
    }

    public final void setCoexistGroup(ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.coexistGroup = arrayList;
    }

    public final void setComposerConfigList(List<C1434790nKc> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.composerConfigList = list;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setGameInfo(C1434840nKh c1434840nKh) {
        Intrinsics.checkNotNullParameter(c1434840nKh, "<set-?>");
        this.gameInfo = c1434840nKh;
    }

    public final void setInteractRules(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.interactRules = str;
    }

    public final void setRealId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.realId = str;
    }

    public final void setResourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceId = str;
    }

    public final void setTopTips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topTips = str;
    }

    public final void setUnzipPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unzipPath = str;
    }

    public final void setUpdateKeys(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.updateKeys = arrayList;
    }

    public final void setVideoTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoTag = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(Sticker.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.Sticker");
        if (this.id == ((Sticker) obj).id) {
            return true;
        }
        return false;
    }
}
