package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUGCLORAData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCUGCLORAData> CREATOR = new Parcelable.Creator<AIGCUGCLORAData>() { // from class: X.0GJ1
        @Override // android.os.Parcelable.Creator
        public final AIGCUGCLORAData[] newArray(int i) {
            return new AIGCUGCLORAData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCUGCLORAData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            boolean z5;
            Boolean boolValueOf5;
            boolean z6;
            Boolean boolValueOf6;
            ArrayList arrayList;
            AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParamsCreateFromParcel;
            boolean z7;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf7 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) parcel.readParcelable(AIGCUGCLORAData.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i = parcel.readInt();
            Effect effect = (Effect) parcel.readParcelable(AIGCUGCLORAData.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            LoraUgcPrompt loraUgcPrompt2 = (LoraUgcPrompt) parcel.readParcelable(AIGCUGCLORAData.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf6 = Boolean.valueOf(z6);
            }
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(AigcRefImageResource.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                aICreationLoraCustomBusinessReEnterOriginalParamsCreateFromParcel = null;
            } else {
                aICreationLoraCustomBusinessReEnterOriginalParamsCreateFromParcel = AICreationLoraCustomBusinessReEnterOriginalParams.CREATOR.createFromParcel(parcel);
            }
            AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = aICreationLoraCustomBusinessReEnterOriginalParamsCreateFromParcel;
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolValueOf7 = Boolean.valueOf(z7);
            }
            return new AIGCUGCLORAData(boolValueOf, boolValueOf2, loraUgcPrompt, string, string2, boolValueOf3, numValueOf, numValueOf2, numValueOf3, string3, string4, string5, string6, string7, i, effect, boolValueOf4, boolValueOf5, loraUgcPrompt2, boolValueOf6, string8, string9, arrayList, aICreationLoraCustomBusinessReEnterOriginalParams, string10, string11, string12, boolValueOf7);
        }
    };

    @SerializedName("ai_tab_name")
    public String aiTabName;

    @SerializedName("aigc_generated_mode")
    public String aigcGeneratedMode;

    @SerializedName("draft_cover")
    public String draftCover;

    @SerializedName("from_custom_keywords")
    public Boolean fromCustomKeywords;

    @SerializedName("has_applied_post_process_effect")
    public Boolean hasAppliedPostProcessEffect;

    @SerializedName("has_role")
    public Boolean hasRole;

    @SerializedName("has_triggered_auto_music")
    public Boolean hasTriggeredAutoMusic;

    @SerializedName("input_word_cnt")
    public Integer inputWordCount;

    @SerializedName("is_create_role")
    public Integer isCreateRole;

    @SerializedName("is_lora_ugc")
    public Boolean isLoraUGC;

    @SerializedName("is_post_process")
    public Boolean isPostProcessEffectExtraValid;

    @SerializedName("key_word_cnt")
    public Integer keywordCount;

    @SerializedName("loki_param_str")
    public String lokiParamStr;

    @SerializedName("model_user_type")
    public int modelUserType;

    @SerializedName("need_generated_sticker")
    public Boolean needGenerateSticker;

    @SerializedName("original_image_path")
    public String originalImagePath;

    @SerializedName("original_params")
    public AICreationLoraCustomBusinessReEnterOriginalParams originalParams;

    @SerializedName("original_prop_id")
    public String originalPropId;

    @SerializedName("original_ugc_prompts")
    public LoraUgcPrompt originalUgcPrompts;

    @SerializedName("post_first_frame_path")
    public String postFirstFramePath;

    @SerializedName("post_process_effect")
    public Effect postProcessEffect;

    @SerializedName("post_process_effect_render_cache_string")
    public String postProcessEffectRenderCacheString;

    @SerializedName("post_process_effect_uuid")
    public String postProcessEffectUuid;

    @SerializedName("post_result_path")
    public String postResultPath;

    @SerializedName("post_watermark_result_path")
    public String postWatermarkResultPath;

    @SerializedName("queue_background")
    public String queueBackground;

    @SerializedName("ref_image_resources")
    public List<AigcRefImageResource> refImageResources;

    @SerializedName("aigc_prompts")
    public LoraUgcPrompt ugcPrompts;

    public final AIGCUGCLORAData copy(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str10, String str11, String str12, Boolean bool7) {
        return new AIGCUGCLORAData(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, aICreationLoraCustomBusinessReEnterOriginalParams, str10, str11, str12, bool7);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUGCLORAData)) {
            return false;
        }
        AIGCUGCLORAData aIGCUGCLORAData = (AIGCUGCLORAData) obj;
        return Intrinsics.areEqual(this.isLoraUGC, aIGCUGCLORAData.isLoraUGC) && Intrinsics.areEqual(this.needGenerateSticker, aIGCUGCLORAData.needGenerateSticker) && Intrinsics.areEqual(this.ugcPrompts, aIGCUGCLORAData.ugcPrompts) && Intrinsics.areEqual(this.queueBackground, aIGCUGCLORAData.queueBackground) && Intrinsics.areEqual(this.draftCover, aIGCUGCLORAData.draftCover) && Intrinsics.areEqual(this.hasTriggeredAutoMusic, aIGCUGCLORAData.hasTriggeredAutoMusic) && Intrinsics.areEqual(this.isCreateRole, aIGCUGCLORAData.isCreateRole) && Intrinsics.areEqual(this.inputWordCount, aIGCUGCLORAData.inputWordCount) && Intrinsics.areEqual(this.keywordCount, aIGCUGCLORAData.keywordCount) && Intrinsics.areEqual(this.aigcGeneratedMode, aIGCUGCLORAData.aigcGeneratedMode) && Intrinsics.areEqual(this.aiTabName, aIGCUGCLORAData.aiTabName) && Intrinsics.areEqual(this.originalPropId, aIGCUGCLORAData.originalPropId) && Intrinsics.areEqual(this.lokiParamStr, aIGCUGCLORAData.lokiParamStr) && Intrinsics.areEqual(this.originalImagePath, aIGCUGCLORAData.originalImagePath) && this.modelUserType == aIGCUGCLORAData.modelUserType && Intrinsics.areEqual(this.postProcessEffect, aIGCUGCLORAData.postProcessEffect) && Intrinsics.areEqual(this.hasAppliedPostProcessEffect, aIGCUGCLORAData.hasAppliedPostProcessEffect) && Intrinsics.areEqual(this.fromCustomKeywords, aIGCUGCLORAData.fromCustomKeywords) && Intrinsics.areEqual(this.originalUgcPrompts, aIGCUGCLORAData.originalUgcPrompts) && Intrinsics.areEqual(this.hasRole, aIGCUGCLORAData.hasRole) && Intrinsics.areEqual(this.postResultPath, aIGCUGCLORAData.postResultPath) && Intrinsics.areEqual(this.postWatermarkResultPath, aIGCUGCLORAData.postWatermarkResultPath) && Intrinsics.areEqual(this.refImageResources, aIGCUGCLORAData.refImageResources) && Intrinsics.areEqual(this.originalParams, aIGCUGCLORAData.originalParams) && Intrinsics.areEqual(this.postFirstFramePath, aIGCUGCLORAData.postFirstFramePath) && Intrinsics.areEqual(this.postProcessEffectUuid, aIGCUGCLORAData.postProcessEffectUuid) && Intrinsics.areEqual(this.postProcessEffectRenderCacheString, aIGCUGCLORAData.postProcessEffectRenderCacheString) && Intrinsics.areEqual(this.isPostProcessEffectExtraValid, aIGCUGCLORAData.isPostProcessEffectExtraValid);
    }

    public int hashCode() {
        Boolean bool = this.isLoraUGC;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.needGenerateSticker;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt = this.ugcPrompts;
        int iHashCode3 = (iHashCode2 + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        String str = this.queueBackground;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.draftCover;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool3 = this.hasTriggeredAutoMusic;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.isCreateRole;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.inputWordCount;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.keywordCount;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.aigcGeneratedMode;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aiTabName;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.originalPropId;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lokiParamStr;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.originalImagePath;
        int iHashCode14 = (((iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.modelUserType) * 31;
        Effect effect = this.postProcessEffect;
        int iHashCode15 = (iHashCode14 + (effect == null ? 0 : effect.hashCode())) * 31;
        Boolean bool4 = this.hasAppliedPostProcessEffect;
        int iHashCode16 = (iHashCode15 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.fromCustomKeywords;
        int iHashCode17 = (iHashCode16 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt2 = this.originalUgcPrompts;
        int iHashCode18 = (iHashCode17 + (loraUgcPrompt2 == null ? 0 : loraUgcPrompt2.hashCode())) * 31;
        Boolean bool6 = this.hasRole;
        int iHashCode19 = (iHashCode18 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str8 = this.postResultPath;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.postWatermarkResultPath;
        int iHashCode21 = (iHashCode20 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<AigcRefImageResource> list = this.refImageResources;
        int iHashCode22 = (iHashCode21 + (list == null ? 0 : list.hashCode())) * 31;
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = this.originalParams;
        int iHashCode23 = (iHashCode22 + (aICreationLoraCustomBusinessReEnterOriginalParams == null ? 0 : aICreationLoraCustomBusinessReEnterOriginalParams.hashCode())) * 31;
        String str10 = this.postFirstFramePath;
        int iHashCode24 = (iHashCode23 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.postProcessEffectUuid;
        int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.postProcessEffectRenderCacheString;
        int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool7 = this.isPostProcessEffectExtraValid;
        return iHashCode26 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public String toString() {
        return "AIGCUGCLORAData(isLoraUGC=" + this.isLoraUGC + ", needGenerateSticker=" + this.needGenerateSticker + ", ugcPrompts=" + this.ugcPrompts + ", queueBackground=" + this.queueBackground + ", draftCover=" + this.draftCover + ", hasTriggeredAutoMusic=" + this.hasTriggeredAutoMusic + ", isCreateRole=" + this.isCreateRole + ", inputWordCount=" + this.inputWordCount + ", keywordCount=" + this.keywordCount + ", aigcGeneratedMode=" + this.aigcGeneratedMode + ", aiTabName=" + this.aiTabName + ", originalPropId=" + this.originalPropId + ", lokiParamStr=" + this.lokiParamStr + ", originalImagePath=" + this.originalImagePath + ", modelUserType=" + this.modelUserType + ", postProcessEffect=" + this.postProcessEffect + ", hasAppliedPostProcessEffect=" + this.hasAppliedPostProcessEffect + ", fromCustomKeywords=" + this.fromCustomKeywords + ", originalUgcPrompts=" + this.originalUgcPrompts + ", hasRole=" + this.hasRole + ", postResultPath=" + this.postResultPath + ", postWatermarkResultPath=" + this.postWatermarkResultPath + ", refImageResources=" + this.refImageResources + ", originalParams=" + this.originalParams + ", postFirstFramePath=" + this.postFirstFramePath + ", postProcessEffectUuid=" + this.postProcessEffectUuid + ", postProcessEffectRenderCacheString=" + this.postProcessEffectRenderCacheString + ", isPostProcessEffectExtraValid=" + this.isPostProcessEffectExtraValid + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isLoraUGC;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.needGenerateSticker;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.ugcPrompts, i);
        dest.writeString(this.queueBackground);
        dest.writeString(this.draftCover);
        Boolean bool3 = this.hasTriggeredAutoMusic;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.isCreateRole;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.inputWordCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.keywordCount;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.aigcGeneratedMode);
        dest.writeString(this.aiTabName);
        dest.writeString(this.originalPropId);
        dest.writeString(this.lokiParamStr);
        dest.writeString(this.originalImagePath);
        dest.writeInt(this.modelUserType);
        dest.writeParcelable(this.postProcessEffect, i);
        Boolean bool4 = this.hasAppliedPostProcessEffect;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.fromCustomKeywords;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.originalUgcPrompts, i);
        Boolean bool6 = this.hasRole;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.postResultPath);
        dest.writeString(this.postWatermarkResultPath);
        List<AigcRefImageResource> list = this.refImageResources;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcRefImageResource> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = this.originalParams;
        if (aICreationLoraCustomBusinessReEnterOriginalParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationLoraCustomBusinessReEnterOriginalParams.writeToParcel(dest, i);
        }
        dest.writeString(this.postFirstFramePath);
        dest.writeString(this.postProcessEffectUuid);
        dest.writeString(this.postProcessEffectRenderCacheString);
        Boolean bool7 = this.isPostProcessEffectExtraValid;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
    }

    public final String getAiTabName() {
        return this.aiTabName;
    }

    public final String getAigcGeneratedMode() {
        return this.aigcGeneratedMode;
    }

    public final String getDraftCover() {
        return this.draftCover;
    }

    public final Boolean getFromCustomKeywords() {
        return this.fromCustomKeywords;
    }

    public final Boolean getHasAppliedPostProcessEffect() {
        return this.hasAppliedPostProcessEffect;
    }

    public final Boolean getHasRole() {
        return this.hasRole;
    }

    public final Boolean getHasTriggeredAutoMusic() {
        return this.hasTriggeredAutoMusic;
    }

    public final Integer getInputWordCount() {
        return this.inputWordCount;
    }

    public final Integer getKeywordCount() {
        return this.keywordCount;
    }

    public final String getLokiParamStr() {
        return this.lokiParamStr;
    }

    public final int getModelUserType() {
        return this.modelUserType;
    }

    public final Boolean getNeedGenerateSticker() {
        return this.needGenerateSticker;
    }

    public final String getOriginalImagePath() {
        return this.originalImagePath;
    }

    public final AICreationLoraCustomBusinessReEnterOriginalParams getOriginalParams() {
        return this.originalParams;
    }

    public final String getOriginalPropId() {
        return this.originalPropId;
    }

    public final LoraUgcPrompt getOriginalUgcPrompts() {
        return this.originalUgcPrompts;
    }

    public final String getPostFirstFramePath() {
        return this.postFirstFramePath;
    }

    public final Effect getPostProcessEffect() {
        return this.postProcessEffect;
    }

    public final String getPostProcessEffectRenderCacheString() {
        return this.postProcessEffectRenderCacheString;
    }

    public final String getPostProcessEffectUuid() {
        return this.postProcessEffectUuid;
    }

    public final String getPostResultPath() {
        return this.postResultPath;
    }

    public final String getPostWatermarkResultPath() {
        return this.postWatermarkResultPath;
    }

    public final String getQueueBackground() {
        return this.queueBackground;
    }

    public final List<AigcRefImageResource> getRefImageResources() {
        return this.refImageResources;
    }

    public final LoraUgcPrompt getUgcPrompts() {
        return this.ugcPrompts;
    }

    public final Integer isCreateRole() {
        return this.isCreateRole;
    }

    public final Boolean isLoraUGC() {
        return this.isLoraUGC;
    }

    public final Boolean isPostProcessEffectExtraValid() {
        return this.isPostProcessEffectExtraValid;
    }

    public AIGCUGCLORAData(Boolean bool) {
        this(bool, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2) {
        this(bool, bool2, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt) {
        this(bool, bool2, loraUgcPrompt, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2) {
        this(bool, bool2, loraUgcPrompt, str, str2, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, aICreationLoraCustomBusinessReEnterOriginalParams, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str10) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, aICreationLoraCustomBusinessReEnterOriginalParams, str10, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str10, String str11) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, aICreationLoraCustomBusinessReEnterOriginalParams, str10, str11, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str10, String str11, String str12) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, str5, str6, str7, i, effect, bool4, bool5, loraUgcPrompt2, bool6, str8, str9, list, aICreationLoraCustomBusinessReEnterOriginalParams, str10, str11, str12, null);
    }

    public AIGCUGCLORAData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAiTabName(String str) {
        this.aiTabName = str;
    }

    public final void setAigcGeneratedMode(String str) {
        this.aigcGeneratedMode = str;
    }

    public final void setCreateRole(Integer num) {
        this.isCreateRole = num;
    }

    public final void setDraftCover(String str) {
        this.draftCover = str;
    }

    public final void setFromCustomKeywords(Boolean bool) {
        this.fromCustomKeywords = bool;
    }

    public final void setHasAppliedPostProcessEffect(Boolean bool) {
        this.hasAppliedPostProcessEffect = bool;
    }

    public final void setHasRole(Boolean bool) {
        this.hasRole = bool;
    }

    public final void setHasTriggeredAutoMusic(Boolean bool) {
        this.hasTriggeredAutoMusic = bool;
    }

    public final void setInputWordCount(Integer num) {
        this.inputWordCount = num;
    }

    public final void setKeywordCount(Integer num) {
        this.keywordCount = num;
    }

    public final void setLokiParamStr(String str) {
        this.lokiParamStr = str;
    }

    public final void setLoraUGC(Boolean bool) {
        this.isLoraUGC = bool;
    }

    public final void setModelUserType(int i) {
        this.modelUserType = i;
    }

    public final void setNeedGenerateSticker(Boolean bool) {
        this.needGenerateSticker = bool;
    }

    public final void setOriginalImagePath(String str) {
        this.originalImagePath = str;
    }

    public final void setOriginalParams(AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams) {
        this.originalParams = aICreationLoraCustomBusinessReEnterOriginalParams;
    }

    public final void setOriginalPropId(String str) {
        this.originalPropId = str;
    }

    public final void setOriginalUgcPrompts(LoraUgcPrompt loraUgcPrompt) {
        this.originalUgcPrompts = loraUgcPrompt;
    }

    public final void setPostFirstFramePath(String str) {
        this.postFirstFramePath = str;
    }

    public final void setPostProcessEffect(Effect effect) {
        this.postProcessEffect = effect;
    }

    public final void setPostProcessEffectExtraValid(Boolean bool) {
        this.isPostProcessEffectExtraValid = bool;
    }

    public final void setPostProcessEffectRenderCacheString(String str) {
        this.postProcessEffectRenderCacheString = str;
    }

    public final void setPostProcessEffectUuid(String str) {
        this.postProcessEffectUuid = str;
    }

    public final void setPostResultPath(String str) {
        this.postResultPath = str;
    }

    public final void setPostWatermarkResultPath(String str) {
        this.postWatermarkResultPath = str;
    }

    public final void setQueueBackground(String str) {
        this.queueBackground = str;
    }

    public final void setRefImageResources(List<AigcRefImageResource> list) {
        this.refImageResources = list;
    }

    public final void setUgcPrompts(LoraUgcPrompt loraUgcPrompt) {
        this.ugcPrompts = loraUgcPrompt;
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str) {
        this(bool, bool2, loraUgcPrompt, str, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4) {
        this(bool, bool2, loraUgcPrompt, str, str2, bool3, num, num2, num3, str3, str4, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public AIGCUGCLORAData(Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str, String str2, Boolean bool3, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Effect effect, Boolean bool4, Boolean bool5, LoraUgcPrompt loraUgcPrompt2, Boolean bool6, String str8, String str9, List<AigcRefImageResource> list, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str10, String str11, String str12, Boolean bool7) {
        this.isLoraUGC = bool;
        this.needGenerateSticker = bool2;
        this.ugcPrompts = loraUgcPrompt;
        this.queueBackground = str;
        this.draftCover = str2;
        this.hasTriggeredAutoMusic = bool3;
        this.isCreateRole = num;
        this.inputWordCount = num2;
        this.keywordCount = num3;
        this.aigcGeneratedMode = str3;
        this.aiTabName = str4;
        this.originalPropId = str5;
        this.lokiParamStr = str6;
        this.originalImagePath = str7;
        this.modelUserType = i;
        this.postProcessEffect = effect;
        this.hasAppliedPostProcessEffect = bool4;
        this.fromCustomKeywords = bool5;
        this.originalUgcPrompts = loraUgcPrompt2;
        this.hasRole = bool6;
        this.postResultPath = str8;
        this.postWatermarkResultPath = str9;
        this.refImageResources = list;
        this.originalParams = aICreationLoraCustomBusinessReEnterOriginalParams;
        this.postFirstFramePath = str10;
        this.postProcessEffectUuid = str11;
        this.postProcessEffectRenderCacheString = str12;
        this.isPostProcessEffectExtraValid = bool7;
    }
}
