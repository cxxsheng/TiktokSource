package com.ss.android.ugc.aweme.port.in.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcInspirationStruct implements Serializable {

    @SerializedName("aigc_type")
    public final String aigcType;

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("effect_name")
    public final String effectName;

    @SerializedName("prompt")
    public final String prompt;

    @SerializedName("recommend_ids")
    public final List<String> recommendIds;

    @SerializedName("reference_resource_list")
    public final List<AigcResource> referenceResourceList;

    @SerializedName("resource_type")
    public final Integer resourceType;

    @SerializedName("ugc_tags")
    public final LoraUgcPrompt ugcTags;

    @SerializedName("ugc_version")
    public final String ugcVersion;

    public final AigcInspirationStruct copy(String str, String str2, UrlStruct urlStruct, String str3, List<AigcResource> referenceResourceList, Integer num, String str4, String str5, LoraUgcPrompt loraUgcPrompt, List<String> recommendIds) {
        Intrinsics.checkNotNullParameter(referenceResourceList, "referenceResourceList");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        return new AigcInspirationStruct(str, str2, urlStruct, str3, referenceResourceList, num, str4, str5, loraUgcPrompt, recommendIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcInspirationStruct)) {
            return false;
        }
        AigcInspirationStruct aigcInspirationStruct = (AigcInspirationStruct) obj;
        return Intrinsics.areEqual(this.effectId, aigcInspirationStruct.effectId) && Intrinsics.areEqual(this.effectName, aigcInspirationStruct.effectName) && Intrinsics.areEqual(this.cover, aigcInspirationStruct.cover) && Intrinsics.areEqual(this.prompt, aigcInspirationStruct.prompt) && Intrinsics.areEqual(this.referenceResourceList, aigcInspirationStruct.referenceResourceList) && Intrinsics.areEqual(this.resourceType, aigcInspirationStruct.resourceType) && Intrinsics.areEqual(this.aigcType, aigcInspirationStruct.aigcType) && Intrinsics.areEqual(this.ugcVersion, aigcInspirationStruct.ugcVersion) && Intrinsics.areEqual(this.ugcTags, aigcInspirationStruct.ugcTags) && Intrinsics.areEqual(this.recommendIds, aigcInspirationStruct.recommendIds);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct = this.cover;
        int iHashCode3 = (iHashCode2 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str3 = this.prompt;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.referenceResourceList.hashCode()) * 31;
        Integer num = this.resourceType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.aigcType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ugcVersion;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LoraUgcPrompt loraUgcPrompt = this.ugcTags;
        return ((iHashCode7 + (loraUgcPrompt != null ? loraUgcPrompt.hashCode() : 0)) * 31) + this.recommendIds.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcInspirationStruct(effectId=");
        sb.append(this.effectId);
        sb.append(", effectName=");
        sb.append(this.effectName);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", prompt=");
        sb.append(this.prompt);
        sb.append(", referenceResourceList=");
        sb.append(this.referenceResourceList);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", aigcType=");
        sb.append(this.aigcType);
        sb.append(", ugcVersion=");
        sb.append(this.ugcVersion);
        sb.append(", ugcTags=");
        sb.append(this.ugcTags);
        sb.append(", recommendIds=");
        sb.append(this.recommendIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAigcType() {
        return this.aigcType;
    }

    public final UrlStruct getCover() {
        return this.cover;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final List<String> getRecommendIds() {
        return this.recommendIds;
    }

    public final List<AigcResource> getReferenceResourceList() {
        return this.referenceResourceList;
    }

    /* renamed from: getResourceType, reason: collision with other method in class */
    public final Integer m947getResourceType() {
        return this.resourceType;
    }

    public final LoraUgcPrompt getUgcTags() {
        return this.ugcTags;
    }

    public final String getUgcVersion() {
        return this.ugcVersion;
    }

    public AigcInspirationStruct() {
        this(null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public final AigcMediaEnum getResourceType() {
        Integer num = this.resourceType;
        if (num != null) {
            if (num.intValue() == 1) {
                return AigcMediaEnum.Image;
            }
            if (num.intValue() == 2) {
                return AigcMediaEnum.Video;
            }
            if (num.intValue() == 3) {
                return AigcMediaEnum.LivePhoto;
            }
            return null;
        }
        return null;
    }

    public final String getKeywords() {
        List<AigcPromptStruct> ugcTextImpl;
        LoraUgcPrompt loraUgcPrompt = this.ugcTags;
        if (loraUgcPrompt != null && (ugcTextImpl = loraUgcPrompt.getUgcTextImpl()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ugcTextImpl, 10));
            Iterator<T> it = ugcTextImpl.iterator();
            while (it.hasNext()) {
                arrayList.add(((AigcPromptStruct) it.next()).m808getContentImpl());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            if (strJoinToString$default != null && strJoinToString$default.length() != 0) {
                return strJoinToString$default;
            }
        }
        return this.prompt;
    }

    public final LoraUgcPrompt getLoraUgcPrompt() {
        List<AigcPromptStruct> ugcTextImpl;
        List<AigcPromptStruct> ugcTextImpl2;
        LoraUgcPrompt loraUgcPrompt = this.ugcTags;
        if (loraUgcPrompt != null && (ugcTextImpl = loraUgcPrompt.getUgcTextImpl()) != null && !ugcTextImpl.isEmpty() && (ugcTextImpl2 = this.ugcTags.getUgcTextImpl()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ugcTextImpl2, 10));
            Iterator<T> it = ugcTextImpl2.iterator();
            while (it.hasNext()) {
                arrayList.add(((AigcPromptStruct) it.next()).m808getContentImpl());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
            if (strJoinToString$default != null && strJoinToString$default.length() != 0) {
                return this.ugcTags;
            }
        }
        return new LoraUgcPrompt(CollectionsKt__CollectionsJVMKt.listOf(new AigcPromptStruct(this.prompt, 1, null)), null);
    }

    public AigcInspirationStruct(String str, String str2, UrlStruct urlStruct, String str3, List<AigcResource> referenceResourceList, Integer num, String str4, String str5, LoraUgcPrompt loraUgcPrompt, List<String> recommendIds) {
        Intrinsics.checkNotNullParameter(referenceResourceList, "referenceResourceList");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        this.effectId = str;
        this.effectName = str2;
        this.cover = urlStruct;
        this.prompt = str3;
        this.referenceResourceList = referenceResourceList;
        this.resourceType = num;
        this.aigcType = str4;
        this.ugcVersion = str5;
        this.ugcTags = loraUgcPrompt;
        this.recommendIds = recommendIds;
    }
}
