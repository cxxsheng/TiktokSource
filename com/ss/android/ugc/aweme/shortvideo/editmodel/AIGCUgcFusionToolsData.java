package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcUgcFusionPreloadPostFirstProcessEffect;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCUgcFusionToolsData> CREATOR = new Parcelable.Creator<AIGCUgcFusionToolsData>() { // from class: X.0GIB
        @Override // android.os.Parcelable.Creator
        public final AIGCUgcFusionToolsData[] newArray(int i) {
            return new AIGCUgcFusionToolsData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCUgcFusionToolsData createFromParcel(Parcel parcel) {
            boolean z;
            AIGCUgcFusionToolsData.Flow flowValueOf;
            boolean z2;
            Boolean boolValueOf;
            AIGCUgcFusionToolsData.ContentType contentTypeValueOf;
            ArrayList arrayList;
            boolean z3;
            Boolean boolValueOf2;
            boolean z4;
            Boolean boolValueOf3;
            ArrayList arrayList2;
            AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffectCreateFromParcel;
            UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabelCreateFromParcel;
            boolean z5;
            ArrayList arrayList3;
            SaveLocalMedias saveLocalMediasCreateFromParcel;
            boolean z6;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                flowValueOf = null;
            } else {
                flowValueOf = AIGCUgcFusionToolsData.Flow.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                contentTypeValueOf = null;
            } else {
                contentTypeValueOf = AIGCUgcFusionToolsData.ContentType.valueOf(parcel.readString());
            }
            LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) parcel.readParcelable(AIGCUgcFusionToolsData.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AigcRefImageResource.CREATOR.createFromParcel(parcel));
                }
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf2 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf3 = Boolean.valueOf(z4);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(UGCFusionPostProcessResource.CREATOR.createFromParcel(parcel));
                }
            }
            String string3 = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(AIGCUgcFusionToolsData.class.getClassLoader());
            if (parcel.readInt() == 0) {
                aigcUgcFusionPreloadPostFirstProcessEffectCreateFromParcel = null;
            } else {
                aigcUgcFusionPreloadPostFirstProcessEffectCreateFromParcel = AigcUgcFusionPreloadPostFirstProcessEffect.CREATOR.createFromParcel(parcel);
            }
            AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect = aigcUgcFusionPreloadPostFirstProcessEffectCreateFromParcel;
            if (parcel.readInt() == 0) {
                uGCFusionResultAlgorithmLabelCreateFromParcel = null;
            } else {
                uGCFusionResultAlgorithmLabelCreateFromParcel = UGCFusionResultAlgorithmLabel.CREATOR.createFromParcel(parcel);
            }
            UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = uGCFusionResultAlgorithmLabelCreateFromParcel;
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(parcel.readParcelable(AIGCUgcFusionToolsData.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                saveLocalMediasCreateFromParcel = null;
            } else {
                saveLocalMediasCreateFromParcel = SaveLocalMedias.CREATOR.createFromParcel(parcel);
            }
            SaveLocalMedias saveLocalMedias = saveLocalMediasCreateFromParcel;
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf4 = Boolean.valueOf(z6);
            }
            return new AIGCUgcFusionToolsData(z, flowValueOf, boolValueOf, contentTypeValueOf, loraUgcPrompt, arrayList, string, boolValueOf2, boolValueOf3, string2, arrayList2, string3, effect, aigcUgcFusionPreloadPostFirstProcessEffect, uGCFusionResultAlgorithmLabel, z5, arrayList3, saveLocalMedias, boolValueOf4);
        }
    };

    @SerializedName("ai_auto_extra")
    public final String aiAutoExtraInfo;

    @SerializedName("AigcUgcFusionPreloadPostFirstProcessEffect")
    public AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect;

    @SerializedName("aigc_ugc_prompts")
    public final LoraUgcPrompt aigcUgcPrompts;

    @SerializedName("ugc_fusion_content_type")
    public ContentType createObjectType;

    @SerializedName("from_fusion_tools_page")
    public final boolean fromFusionToolsPage;

    @SerializedName("fusion_flow")
    public final Flow fusionFlow;

    @SerializedName("aigc_highlight_prompts")
    public final List<AigcPromptStruct> highlightUgcPrompts;

    @SerializedName("intent_workflow")
    public final String intentWorkFlow;

    @SerializedName("is_ai_process_ugc_fusion")
    public boolean isAiProcessUgcFusion;

    @SerializedName("is_help_write")
    public final Boolean isHelperWrite;

    @SerializedName("need_generate_sticker")
    public final Boolean needGenerateSticker;

    @SerializedName("need_intent_detect")
    public final Boolean needIntentDetect;

    @SerializedName("need_multi_slot_template")
    public Boolean needRequestMultiSlotTemplate;

    @SerializedName("post_process_ids")
    public List<UGCFusionPostProcessResource> postProcessResources;

    @SerializedName("post_process_effect")
    public Effect preloadPostFirstProcessEffect;

    @SerializedName("ref_image_resources")
    public final List<AigcRefImageResource> refImageResources;

    @SerializedName("reference_effect_id")
    public final String referenceEffectId;

    @SerializedName("result_algorithm_label")
    public UGCFusionResultAlgorithmLabel resultAlgorithmLabel;

    @SerializedName("save_local_medias")
    public SaveLocalMedias saveLocalMedias;

    public final AIGCUgcFusionToolsData copy(boolean z, Flow flow, Boolean bool, ContentType contentType, LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list, String str, Boolean bool2, Boolean bool3, String str2, List<UGCFusionPostProcessResource> list2, String str3, Effect effect, AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect, UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel, boolean z2, List<AigcPromptStruct> list3, SaveLocalMedias saveLocalMedias, Boolean bool4) {
        return new AIGCUgcFusionToolsData(z, flow, bool, contentType, loraUgcPrompt, list, str, bool2, bool3, str2, list2, str3, effect, aigcUgcFusionPreloadPostFirstProcessEffect, uGCFusionResultAlgorithmLabel, z2, list3, saveLocalMedias, bool4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUgcFusionToolsData)) {
            return false;
        }
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = (AIGCUgcFusionToolsData) obj;
        return this.fromFusionToolsPage == aIGCUgcFusionToolsData.fromFusionToolsPage && this.fusionFlow == aIGCUgcFusionToolsData.fusionFlow && Intrinsics.areEqual(this.needGenerateSticker, aIGCUgcFusionToolsData.needGenerateSticker) && this.createObjectType == aIGCUgcFusionToolsData.createObjectType && Intrinsics.areEqual(this.aigcUgcPrompts, aIGCUgcFusionToolsData.aigcUgcPrompts) && Intrinsics.areEqual(this.refImageResources, aIGCUgcFusionToolsData.refImageResources) && Intrinsics.areEqual(this.referenceEffectId, aIGCUgcFusionToolsData.referenceEffectId) && Intrinsics.areEqual(this.needIntentDetect, aIGCUgcFusionToolsData.needIntentDetect) && Intrinsics.areEqual(this.isHelperWrite, aIGCUgcFusionToolsData.isHelperWrite) && Intrinsics.areEqual(this.intentWorkFlow, aIGCUgcFusionToolsData.intentWorkFlow) && Intrinsics.areEqual(this.postProcessResources, aIGCUgcFusionToolsData.postProcessResources) && Intrinsics.areEqual(this.aiAutoExtraInfo, aIGCUgcFusionToolsData.aiAutoExtraInfo) && Intrinsics.areEqual(this.preloadPostFirstProcessEffect, aIGCUgcFusionToolsData.preloadPostFirstProcessEffect) && Intrinsics.areEqual(this.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsData.aigcUgcFusionPreloadPostFirstProcessEffect) && Intrinsics.areEqual(this.resultAlgorithmLabel, aIGCUgcFusionToolsData.resultAlgorithmLabel) && this.isAiProcessUgcFusion == aIGCUgcFusionToolsData.isAiProcessUgcFusion && Intrinsics.areEqual(this.highlightUgcPrompts, aIGCUgcFusionToolsData.highlightUgcPrompts) && Intrinsics.areEqual(this.saveLocalMedias, aIGCUgcFusionToolsData.saveLocalMedias) && Intrinsics.areEqual(this.needRequestMultiSlotTemplate, aIGCUgcFusionToolsData.needRequestMultiSlotTemplate);
    }

    public int hashCode() {
        int i = (this.fromFusionToolsPage ? 1231 : 1237) * 31;
        Flow flow = this.fusionFlow;
        int iHashCode = (i + (flow == null ? 0 : flow.hashCode())) * 31;
        Boolean bool = this.needGenerateSticker;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ContentType contentType = this.createObjectType;
        int iHashCode3 = (iHashCode2 + (contentType == null ? 0 : contentType.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt = this.aigcUgcPrompts;
        int iHashCode4 = (iHashCode3 + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        List<AigcRefImageResource> list = this.refImageResources;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.referenceEffectId;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.needIntentDetect;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isHelperWrite;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.intentWorkFlow;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UGCFusionPostProcessResource> list2 = this.postProcessResources;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.aiAutoExtraInfo;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Effect effect = this.preloadPostFirstProcessEffect;
        int iHashCode12 = (iHashCode11 + (effect == null ? 0 : effect.hashCode())) * 31;
        AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect = this.aigcUgcFusionPreloadPostFirstProcessEffect;
        int iHashCode13 = (iHashCode12 + (aigcUgcFusionPreloadPostFirstProcessEffect == null ? 0 : aigcUgcFusionPreloadPostFirstProcessEffect.hashCode())) * 31;
        UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = this.resultAlgorithmLabel;
        int iHashCode14 = (((iHashCode13 + (uGCFusionResultAlgorithmLabel == null ? 0 : uGCFusionResultAlgorithmLabel.hashCode())) * 31) + (this.isAiProcessUgcFusion ? 1231 : 1237)) * 31;
        List<AigcPromptStruct> list3 = this.highlightUgcPrompts;
        int iHashCode15 = (iHashCode14 + (list3 == null ? 0 : list3.hashCode())) * 31;
        SaveLocalMedias saveLocalMedias = this.saveLocalMedias;
        int iHashCode16 = (iHashCode15 + (saveLocalMedias == null ? 0 : saveLocalMedias.hashCode())) * 31;
        Boolean bool4 = this.needRequestMultiSlotTemplate;
        return iHashCode16 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "AIGCUgcFusionToolsData(fromFusionToolsPage=" + this.fromFusionToolsPage + ", fusionFlow=" + this.fusionFlow + ", needGenerateSticker=" + this.needGenerateSticker + ", createObjectType=" + this.createObjectType + ", aigcUgcPrompts=" + this.aigcUgcPrompts + ", refImageResources=" + this.refImageResources + ", referenceEffectId=" + this.referenceEffectId + ", needIntentDetect=" + this.needIntentDetect + ", isHelperWrite=" + this.isHelperWrite + ", intentWorkFlow=" + this.intentWorkFlow + ", postProcessResources=" + this.postProcessResources + ", aiAutoExtraInfo=" + this.aiAutoExtraInfo + ", preloadPostFirstProcessEffect=" + this.preloadPostFirstProcessEffect + ", aigcUgcFusionPreloadPostFirstProcessEffect=" + this.aigcUgcFusionPreloadPostFirstProcessEffect + ", resultAlgorithmLabel=" + this.resultAlgorithmLabel + ", isAiProcessUgcFusion=" + this.isAiProcessUgcFusion + ", highlightUgcPrompts=" + this.highlightUgcPrompts + ", saveLocalMedias=" + this.saveLocalMedias + ", needRequestMultiSlotTemplate=" + this.needRequestMultiSlotTemplate + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.fromFusionToolsPage ? 1 : 0);
        Flow flow = this.fusionFlow;
        if (flow == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(flow.name());
        }
        Boolean bool = this.needGenerateSticker;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        ContentType contentType = this.createObjectType;
        if (contentType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(contentType.name());
        }
        dest.writeParcelable(this.aigcUgcPrompts, i);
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
        dest.writeString(this.referenceEffectId);
        Boolean bool2 = this.needIntentDetect;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isHelperWrite;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.intentWorkFlow);
        List<UGCFusionPostProcessResource> list2 = this.postProcessResources;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<UGCFusionPostProcessResource> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.aiAutoExtraInfo);
        dest.writeParcelable(this.preloadPostFirstProcessEffect, i);
        AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect = this.aigcUgcFusionPreloadPostFirstProcessEffect;
        if (aigcUgcFusionPreloadPostFirstProcessEffect == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcUgcFusionPreloadPostFirstProcessEffect.writeToParcel(dest, i);
        }
        UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = this.resultAlgorithmLabel;
        if (uGCFusionResultAlgorithmLabel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            uGCFusionResultAlgorithmLabel.writeToParcel(dest, i);
        }
        dest.writeInt(this.isAiProcessUgcFusion ? 1 : 0);
        List<AigcPromptStruct> list3 = this.highlightUgcPrompts;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<AigcPromptStruct> it3 = list3.iterator();
            while (it3.hasNext()) {
                dest.writeParcelable(it3.next(), i);
            }
        }
        SaveLocalMedias saveLocalMedias = this.saveLocalMedias;
        if (saveLocalMedias == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            saveLocalMedias.writeToParcel(dest, i);
        }
        Boolean bool4 = this.needRequestMultiSlotTemplate;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentType[] $VALUES;

        @SerializedName("Medias")
        public static final ContentType Medias;

        @SerializedName("Portrait")
        public static final ContentType Portrait;

        @SerializedName("value")
        public final int value;

        public static EnumEntries<ContentType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }

        static {
            ContentType contentType = new ContentType("Portrait", 0, 0);
            Portrait = contentType;
            ContentType contentType2 = new ContentType("Medias", 1, 1);
            Medias = contentType2;
            ContentType[] contentTypeArr = {contentType, contentType2};
            $VALUES = contentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public ContentType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getAiAutoExtraInfo() {
        return this.aiAutoExtraInfo;
    }

    public final AigcUgcFusionPreloadPostFirstProcessEffect getAigcUgcFusionPreloadPostFirstProcessEffect() {
        return this.aigcUgcFusionPreloadPostFirstProcessEffect;
    }

    public final LoraUgcPrompt getAigcUgcPrompts() {
        return this.aigcUgcPrompts;
    }

    public final ContentType getCreateObjectType() {
        return this.createObjectType;
    }

    public final boolean getFromFusionToolsPage() {
        return this.fromFusionToolsPage;
    }

    public final Flow getFusionFlow() {
        return this.fusionFlow;
    }

    public final List<AigcPromptStruct> getHighlightUgcPrompts() {
        return this.highlightUgcPrompts;
    }

    public final String getIntentWorkFlow() {
        return this.intentWorkFlow;
    }

    public final Boolean getNeedGenerateSticker() {
        return this.needGenerateSticker;
    }

    public final Boolean getNeedIntentDetect() {
        return this.needIntentDetect;
    }

    public final Boolean getNeedRequestMultiSlotTemplate() {
        return this.needRequestMultiSlotTemplate;
    }

    public final List<UGCFusionPostProcessResource> getPostProcessResources() {
        return this.postProcessResources;
    }

    public final Effect getPreloadPostFirstProcessEffect() {
        return this.preloadPostFirstProcessEffect;
    }

    public final List<AigcRefImageResource> getRefImageResources() {
        return this.refImageResources;
    }

    public final String getReferenceEffectId() {
        return this.referenceEffectId;
    }

    public final UGCFusionResultAlgorithmLabel getResultAlgorithmLabel() {
        return this.resultAlgorithmLabel;
    }

    public final SaveLocalMedias getSaveLocalMedias() {
        return this.saveLocalMedias;
    }

    public final boolean isAiProcessUgcFusion() {
        return this.isAiProcessUgcFusion;
    }

    public final Boolean isHelperWrite() {
        return this.isHelperWrite;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Flow {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Flow[] $VALUES;

        @SerializedName("TO_ALBUM")
        public static final Flow TO_ALBUM;

        @SerializedName("TO_ALBUM_THEN_LOADING")
        public static final Flow TO_ALBUM_THEN_LOADING;

        @SerializedName("TO_ALBUM_THEN_TOOLS")
        public static final Flow TO_ALBUM_THEN_TOOLS;

        @SerializedName("TO_REF_ALBUM")
        public static final Flow TO_REF_ALBUM;

        @SerializedName("TO_TOOLS")
        public static final Flow TO_TOOLS;

        public static EnumEntries<Flow> getEntries() {
            return $ENTRIES;
        }

        public static Flow[] values() {
            return (Flow[]) $VALUES.clone();
        }

        static {
            Flow flow = new Flow("TO_TOOLS", 0);
            TO_TOOLS = flow;
            Flow flow2 = new Flow("TO_ALBUM", 1);
            TO_ALBUM = flow2;
            Flow flow3 = new Flow("TO_REF_ALBUM", 2);
            TO_REF_ALBUM = flow3;
            Flow flow4 = new Flow("TO_ALBUM_THEN_TOOLS", 3);
            TO_ALBUM_THEN_TOOLS = flow4;
            Flow flow5 = new Flow("TO_ALBUM_THEN_LOADING", 4);
            TO_ALBUM_THEN_LOADING = flow5;
            Flow[] flowArr = {flow, flow2, flow3, flow4, flow5};
            $VALUES = flowArr;
            $ENTRIES = EnumEntriesKt.enumEntries(flowArr);
        }

        public static Flow valueOf(String str) {
            return (Flow) Enum.valueOf(Flow.class, str);
        }

        public Flow(String str, int i) {
        }
    }

    public AIGCUgcFusionToolsData() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null);
    }

    public final void setAiProcessUgcFusion(boolean z) {
        this.isAiProcessUgcFusion = z;
    }

    public final void setAigcUgcFusionPreloadPostFirstProcessEffect(AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect) {
        this.aigcUgcFusionPreloadPostFirstProcessEffect = aigcUgcFusionPreloadPostFirstProcessEffect;
    }

    public final void setCreateObjectType(ContentType contentType) {
        this.createObjectType = contentType;
    }

    public final void setNeedRequestMultiSlotTemplate(Boolean bool) {
        this.needRequestMultiSlotTemplate = bool;
    }

    public final void setPostProcessResources(List<UGCFusionPostProcessResource> list) {
        this.postProcessResources = list;
    }

    public final void setPreloadPostFirstProcessEffect(Effect effect) {
        this.preloadPostFirstProcessEffect = effect;
    }

    public final void setResultAlgorithmLabel(UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel) {
        this.resultAlgorithmLabel = uGCFusionResultAlgorithmLabel;
    }

    public final void setSaveLocalMedias(SaveLocalMedias saveLocalMedias) {
        this.saveLocalMedias = saveLocalMedias;
    }

    public AIGCUgcFusionToolsData(boolean z, Flow flow, Boolean bool, ContentType contentType, LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list, String str, Boolean bool2, Boolean bool3, String str2, List<UGCFusionPostProcessResource> list2, String str3, Effect effect, AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect, UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel, boolean z2, List<AigcPromptStruct> list3, SaveLocalMedias saveLocalMedias, Boolean bool4) {
        this.fromFusionToolsPage = z;
        this.fusionFlow = flow;
        this.needGenerateSticker = bool;
        this.createObjectType = contentType;
        this.aigcUgcPrompts = loraUgcPrompt;
        this.refImageResources = list;
        this.referenceEffectId = str;
        this.needIntentDetect = bool2;
        this.isHelperWrite = bool3;
        this.intentWorkFlow = str2;
        this.postProcessResources = list2;
        this.aiAutoExtraInfo = str3;
        this.preloadPostFirstProcessEffect = effect;
        this.aigcUgcFusionPreloadPostFirstProcessEffect = aigcUgcFusionPreloadPostFirstProcessEffect;
        this.resultAlgorithmLabel = uGCFusionResultAlgorithmLabel;
        this.isAiProcessUgcFusion = z2;
        this.highlightUgcPrompts = list3;
        this.saveLocalMedias = saveLocalMedias;
        this.needRequestMultiSlotTemplate = bool4;
    }
}
