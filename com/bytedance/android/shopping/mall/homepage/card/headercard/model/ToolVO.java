package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ToolVO {

    @SerializedName("badge")
    public final String badge;

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("corner")
    public Corner corner;

    @SerializedName("corner_extra")
    public final Map<String, String> cornerExtra;

    @SerializedName("dark_icon")
    public final String darkIcon;

    @SerializedName("link")
    public final String link;

    @SerializedName("module_id")
    public final String moduleId;

    @SerializedName("name")
    public final String name;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ToolVO copy(String str, String str2, String str3, String str4, String str5, Corner corner, String str6, String str7, String str8, Map<String, String> map) {
        return new ToolVO(str, str2, str3, str4, str5, corner, str6, str7, str8, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolVO)) {
            return false;
        }
        ToolVO toolVO = (ToolVO) obj;
        return Intrinsics.areEqual(this.title, toolVO.title) && Intrinsics.areEqual(this.name, toolVO.name) && Intrinsics.areEqual(this.darkIcon, toolVO.darkIcon) && Intrinsics.areEqual(this.link, toolVO.link) && Intrinsics.areEqual(this.badge, toolVO.badge) && Intrinsics.areEqual(this.corner, toolVO.corner) && Intrinsics.areEqual(this.moduleId, toolVO.moduleId) && Intrinsics.areEqual(this.componentId, toolVO.componentId) && Intrinsics.areEqual(this.resourceId, toolVO.resourceId) && Intrinsics.areEqual(this.cornerExtra, toolVO.cornerExtra);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.darkIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.link;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.badge;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Corner corner = this.corner;
        int iHashCode6 = (iHashCode5 + (corner == null ? 0 : corner.hashCode())) * 31;
        String str6 = this.moduleId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.componentId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.resourceId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.cornerExtra;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolVO(title=");
        sb.append(this.title);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", darkIcon=");
        sb.append(this.darkIcon);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(", badge=");
        sb.append(this.badge);
        sb.append(", corner=");
        sb.append(this.corner);
        sb.append(", moduleId=");
        sb.append(this.moduleId);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", cornerExtra=");
        sb.append(this.cornerExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Corner {
        public boolean canShow;

        @SerializedName("freq")
        public String freq;

        @SerializedName("skip_cart_id")
        public final String skipCartId;

        @SerializedName("skip_url")
        public final String skipUrl;

        @SerializedName("text")
        public final String text;

        @SerializedName("type")
        public final String type;

        public final Corner copy(String str, String str2, String str3, String str4, String str5, boolean z) {
            return new Corner(str, str2, str3, str4, str5, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Corner)) {
                return false;
            }
            Corner corner = (Corner) obj;
            return Intrinsics.areEqual(this.type, corner.type) && Intrinsics.areEqual(this.text, corner.text) && Intrinsics.areEqual(this.skipUrl, corner.skipUrl) && Intrinsics.areEqual(this.skipCartId, corner.skipCartId) && Intrinsics.areEqual(this.freq, corner.freq) && this.canShow == corner.canShow;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.skipUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.skipCartId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.freq;
            return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.canShow ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Corner(type=");
            sb.append(this.type);
            sb.append(", text=");
            sb.append(this.text);
            sb.append(", skipUrl=");
            sb.append(this.skipUrl);
            sb.append(", skipCartId=");
            sb.append(this.skipCartId);
            sb.append(", freq=");
            sb.append(this.freq);
            sb.append(", canShow=");
            sb.append(this.canShow);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getCanShow() {
            return this.canShow;
        }

        public final String getFreq() {
            return this.freq;
        }

        public final String getSkipCartId() {
            return this.skipCartId;
        }

        public final String getSkipUrl() {
            return this.skipUrl;
        }

        public final String getText() {
            return this.text;
        }

        public final String getType() {
            return this.type;
        }

        public Corner() {
            this(null, null, null, null, null, true);
        }

        public final void setCanShow(boolean z) {
            this.canShow = z;
        }

        public final void setFreq(String str) {
            this.freq = str;
        }

        public Corner(String str, String str2, String str3, String str4, String str5, boolean z) {
            this.type = str;
            this.text = str2;
            this.skipUrl = str3;
            this.skipCartId = str4;
            this.freq = str5;
            this.canShow = z;
        }
    }

    public final String getBadge() {
        return this.badge;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final Corner getCorner() {
        return this.corner;
    }

    public final Map<String, String> getCornerExtra() {
        return this.cornerExtra;
    }

    public final String getDarkIcon() {
        return this.darkIcon;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getTitle() {
        return this.title;
    }

    public ToolVO() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCorner(Corner corner) {
        this.corner = corner;
    }

    public ToolVO(String str, String str2, String str3, String str4, String str5, Corner corner, String str6, String str7, String str8, Map<String, String> map) {
        this.title = str;
        this.name = str2;
        this.darkIcon = str3;
        this.link = str4;
        this.badge = str5;
        this.corner = corner;
        this.moduleId = str6;
        this.componentId = str7;
        this.resourceId = str8;
        this.cornerExtra = map;
    }
}
