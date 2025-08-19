package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorTransData {
    public boolean addFromPoiExtension;
    public boolean addFromPoiTaskExtension;
    public String anchorContent;
    public final UrlModel anchorIcon;
    public final String anchorTag;
    public final int businessType;
    public Boolean canModifyAnchor;
    public boolean dontCheckPermission;
    public Map<String, String> eventParams;
    public Map<String, String> finishEventParams;
    public String from;
    public final String id;
    public boolean isPassiveAnchor;
    public Boolean isSilentAdd;
    public Boolean isStarAtlasCustomAnchor;
    public HashMap<String, Object> lynxCacheMap;
    public final Map<String, String> publishParams;
    public final Integer source;
    public String title;

    public final AnchorTransData copy(String from, int i, String anchorContent, String str, String str2, Integer num, String str3, UrlModel urlModel, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
        return new AnchorTransData(from, i, anchorContent, str, str2, num, str3, urlModel, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorTransData)) {
            return false;
        }
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        return Intrinsics.areEqual(this.from, anchorTransData.from) && this.businessType == anchorTransData.businessType && Intrinsics.areEqual(this.anchorContent, anchorTransData.anchorContent) && Intrinsics.areEqual(this.title, anchorTransData.title) && Intrinsics.areEqual(this.anchorTag, anchorTransData.anchorTag) && Intrinsics.areEqual(this.source, anchorTransData.source) && Intrinsics.areEqual(this.id, anchorTransData.id) && Intrinsics.areEqual(this.anchorIcon, anchorTransData.anchorIcon) && Intrinsics.areEqual(this.publishParams, anchorTransData.publishParams);
    }

    public int hashCode() {
        int iHashCode = ((((this.from.hashCode() * 31) + this.businessType) * 31) + this.anchorContent.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.anchorTag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.source;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.anchorIcon;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Map<String, String> map = this.publishParams;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorTransData(from=");
        sb.append(this.from);
        sb.append(", businessType=");
        sb.append(this.businessType);
        sb.append(", anchorContent=");
        sb.append(this.anchorContent);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", anchorTag=");
        sb.append(this.anchorTag);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", anchorIcon=");
        sb.append(this.anchorIcon);
        sb.append(", publishParams=");
        sb.append(this.publishParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAddFromPoiExtension() {
        return this.addFromPoiExtension;
    }

    public final boolean getAddFromPoiTaskExtension() {
        return this.addFromPoiTaskExtension;
    }

    public final String getAnchorContent() {
        return this.anchorContent;
    }

    public final UrlModel getAnchorIcon() {
        return this.anchorIcon;
    }

    public final String getAnchorTag() {
        return this.anchorTag;
    }

    public final int getBusinessType() {
        return this.businessType;
    }

    public final Boolean getCanModifyAnchor() {
        return this.canModifyAnchor;
    }

    public final boolean getDontCheckPermission() {
        return this.dontCheckPermission;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final Map<String, String> getFinishEventParams() {
        return this.finishEventParams;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getId() {
        return this.id;
    }

    public final HashMap<String, Object> getLynxCacheMap() {
        return this.lynxCacheMap;
    }

    public final Map<String, String> getPublishParams() {
        return this.publishParams;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isPassiveAnchor() {
        return this.isPassiveAnchor;
    }

    public final Boolean isSilentAdd() {
        return this.isSilentAdd;
    }

    public final Boolean isStarAtlasCustomAnchor() {
        return this.isStarAtlasCustomAnchor;
    }

    public final void setAddFromPoiExtension(boolean z) {
        this.addFromPoiExtension = z;
    }

    public final void setAddFromPoiTaskExtension(boolean z) {
        this.addFromPoiTaskExtension = z;
    }

    public final void setCanModifyAnchor(Boolean bool) {
        this.canModifyAnchor = bool;
    }

    public final void setDontCheckPermission(boolean z) {
        this.dontCheckPermission = z;
    }

    public final void setEventParams(Map<String, String> map) {
        this.eventParams = map;
    }

    public final void setFinishEventParams(Map<String, String> map) {
        this.finishEventParams = map;
    }

    public final void setLynxCacheMap(HashMap<String, Object> map) {
        this.lynxCacheMap = map;
    }

    public final void setPassiveAnchor(boolean z) {
        this.isPassiveAnchor = z;
    }

    public final void setSilentAdd(Boolean bool) {
        this.isSilentAdd = bool;
    }

    public final void setStarAtlasCustomAnchor(Boolean bool) {
        this.isStarAtlasCustomAnchor = bool;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setAnchorContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorContent = str;
    }

    public final void setFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent) {
        this(from, i, anchorContent, "", "", 0, "", null, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent, String str) {
        this(from, i, anchorContent, str, "", 0, "", null, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent, String str, String str2) {
        this(from, i, anchorContent, str, str2, 0, "", null, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent, String str, String str2, Integer num) {
        this(from, i, anchorContent, str, str2, num, "", null, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent, String str, String str2, Integer num, String str3) {
        this(from, i, anchorContent, str, str2, num, str3, null, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorTransData(String from, int i, String anchorContent, String str, String str2, Integer num, String str3, UrlModel urlModel) {
        this(from, i, anchorContent, str, str2, num, str3, urlModel, null);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
    }

    public AnchorTransData(String from, int i, String anchorContent, String str, String str2, Integer num, String str3, UrlModel urlModel, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
        this.from = from;
        this.businessType = i;
        this.anchorContent = anchorContent;
        this.title = str;
        this.anchorTag = str2;
        this.source = num;
        this.id = str3;
        this.anchorIcon = urlModel;
        this.publishParams = map;
    }
}
