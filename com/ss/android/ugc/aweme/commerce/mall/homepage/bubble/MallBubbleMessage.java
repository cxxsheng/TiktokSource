package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallBubbleMessage {

    @SerializedName("every_day_show_times")
    public final int everyDayShowTimes;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("icon")
    public final Icon icon;

    @SerializedName("launch_act_id")
    public final String launchCctId;

    @SerializedName("logExtra")
    public final Map<String, String> logExtra;

    @SerializedName("max_show_times")
    public final int maxShowTimes;

    @SerializedName("msg_show_end_time")
    public final int msgShowEndTime;

    @SerializedName("msg_show_start_time")
    public final int msgShowStartTime;

    @SerializedName("msg_show_type")
    public final Integer msgShowType;

    @SerializedName("msg_sub_type")
    public final int msgSubType;

    @SerializedName("msg_type")
    public final int msgType;

    @SerializedName("msg_uniq_id")
    public final String msgUniqueId;

    @SerializedName("register_params")
    public final List<RegisterParam> registerParams;

    @SerializedName("show_seconds")
    public final int showSeconds;

    @SerializedName("skip_url")
    public final String skipUrl;

    @SerializedName("strong_effect_skip_url")
    public final String strongEffectSkipUrl;

    @SerializedName("text")
    public final String text;

    public final MallBubbleMessage copy(int i, Icon icon, int i2, int i3, int i4, int i5, int i6, Integer num, String msgUniqueId, String str, int i7, String skipUrl, String text, Map<String, String> map, String str2, Map<String, String> map2, List<RegisterParam> list) {
        Intrinsics.checkNotNullParameter(msgUniqueId, "msgUniqueId");
        Intrinsics.checkNotNullParameter(skipUrl, "skipUrl");
        Intrinsics.checkNotNullParameter(text, "text");
        return new MallBubbleMessage(i, icon, i2, i3, i4, i5, i6, num, msgUniqueId, str, i7, skipUrl, text, map, str2, map2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallBubbleMessage)) {
            return false;
        }
        MallBubbleMessage mallBubbleMessage = (MallBubbleMessage) obj;
        return this.everyDayShowTimes == mallBubbleMessage.everyDayShowTimes && Intrinsics.areEqual(this.icon, mallBubbleMessage.icon) && this.maxShowTimes == mallBubbleMessage.maxShowTimes && this.msgShowEndTime == mallBubbleMessage.msgShowEndTime && this.msgShowStartTime == mallBubbleMessage.msgShowStartTime && this.msgSubType == mallBubbleMessage.msgSubType && this.msgType == mallBubbleMessage.msgType && Intrinsics.areEqual(this.msgShowType, mallBubbleMessage.msgShowType) && Intrinsics.areEqual(this.msgUniqueId, mallBubbleMessage.msgUniqueId) && Intrinsics.areEqual(this.launchCctId, mallBubbleMessage.launchCctId) && this.showSeconds == mallBubbleMessage.showSeconds && Intrinsics.areEqual(this.skipUrl, mallBubbleMessage.skipUrl) && Intrinsics.areEqual(this.text, mallBubbleMessage.text) && Intrinsics.areEqual(this.extra, mallBubbleMessage.extra) && Intrinsics.areEqual(this.strongEffectSkipUrl, mallBubbleMessage.strongEffectSkipUrl) && Intrinsics.areEqual(this.logExtra, mallBubbleMessage.logExtra) && Intrinsics.areEqual(this.registerParams, mallBubbleMessage.registerParams);
    }

    public int hashCode() {
        int i = this.everyDayShowTimes * 31;
        Icon icon = this.icon;
        int iHashCode = (((((((((((i + (icon == null ? 0 : icon.hashCode())) * 31) + this.maxShowTimes) * 31) + this.msgShowEndTime) * 31) + this.msgShowStartTime) * 31) + this.msgSubType) * 31) + this.msgType) * 31;
        Integer num = this.msgShowType;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.msgUniqueId.hashCode()) * 31;
        String str = this.launchCctId;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.showSeconds) * 31) + this.skipUrl.hashCode()) * 31) + this.text.hashCode()) * 31;
        Map<String, String> map = this.extra;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.strongEffectSkipUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map2 = this.logExtra;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<RegisterParam> list = this.registerParams;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MallBubbleMessage(everyDayShowTimes=" + this.everyDayShowTimes + ", icon=" + this.icon + ", maxShowTimes=" + this.maxShowTimes + ", msgShowEndTime=" + this.msgShowEndTime + ", msgShowStartTime=" + this.msgShowStartTime + ", msgSubType=" + this.msgSubType + ", msgType=" + this.msgType + ", msgShowType=" + this.msgShowType + ", msgUniqueId=" + this.msgUniqueId + ", launchCctId=" + this.launchCctId + ", showSeconds=" + this.showSeconds + ", skipUrl=" + this.skipUrl + ", text=" + this.text + ", extra=" + this.extra + ", strongEffectSkipUrl=" + this.strongEffectSkipUrl + ", logExtra=" + this.logExtra + ", registerParams=" + this.registerParams + ')';
    }

    /* loaded from: classes2.dex */
    public static final class Icon {

        @SerializedName("uri")
        public final String uri;

        @SerializedName("url_list")
        public final List<String> urlList;

        public final Icon copy(String uri, List<String> list) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Icon(uri, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.areEqual(this.uri, icon.uri) && Intrinsics.areEqual(this.urlList, icon.urlList);
        }

        public int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            List<String> list = this.urlList;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Icon(uri=");
            sb.append(this.uri);
            sb.append(", urlList=");
            sb.append(this.urlList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getUri() {
            return this.uri;
        }

        public final List<String> getUrlList() {
            return this.urlList;
        }

        public Icon(String uri, List<String> list) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.urlList = list;
        }
    }

    public final int getEveryDayShowTimes() {
        return this.everyDayShowTimes;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getLaunchCctId() {
        return this.launchCctId;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final int getMaxShowTimes() {
        return this.maxShowTimes;
    }

    public final int getMsgShowEndTime() {
        return this.msgShowEndTime;
    }

    public final int getMsgShowStartTime() {
        return this.msgShowStartTime;
    }

    public final Integer getMsgShowType() {
        return this.msgShowType;
    }

    public final int getMsgSubType() {
        return this.msgSubType;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final String getMsgUniqueId() {
        return this.msgUniqueId;
    }

    public final List<RegisterParam> getRegisterParams() {
        return this.registerParams;
    }

    public final int getShowSeconds() {
        return this.showSeconds;
    }

    public final String getSkipUrl() {
        return this.skipUrl;
    }

    public final String getStrongEffectSkipUrl() {
        return this.strongEffectSkipUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean shoRedTextBadge() {
        Integer num = this.msgShowType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final String getBubbleComponentId() {
        Object next;
        String registerId;
        List<RegisterParam> list = this.registerParams;
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((RegisterParam) next).isBubble()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        RegisterParam registerParam = (RegisterParam) next;
        if (registerParam == null || (registerId = registerParam.getRegisterId()) == null) {
            return "";
        }
        return registerId;
    }

    public final String getRedDotComponentId() {
        Object next;
        String registerId;
        List<RegisterParam> list = this.registerParams;
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((RegisterParam) next).isRedDot()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        RegisterParam registerParam = (RegisterParam) next;
        if (registerParam == null || (registerId = registerParam.getRegisterId()) == null) {
            return "";
        }
        return registerId;
    }

    public final String getRedTextComponentId() {
        Object next;
        String registerId;
        List<RegisterParam> list = this.registerParams;
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((RegisterParam) next).isRedText()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        RegisterParam registerParam = (RegisterParam) next;
        if (registerParam == null || (registerId = registerParam.getRegisterId()) == null) {
            return "";
        }
        return registerId;
    }

    public final String getLogMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[msg_type:");
        sb.append(this.msgType);
        sb.append(", msg_sub_type:");
        sb.append(this.msgSubType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", msg_uniq_id:");
        sb.append(this.msgUniqueId);
        sb.append(", bubbleId:");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public MallBubbleMessage(int i, Icon icon, int i2, int i3, int i4, int i5, int i6, Integer num, String msgUniqueId, String str, int i7, String skipUrl, String text, Map<String, String> map, String str2, Map<String, String> map2, List<RegisterParam> list) {
        Intrinsics.checkNotNullParameter(msgUniqueId, "msgUniqueId");
        Intrinsics.checkNotNullParameter(skipUrl, "skipUrl");
        Intrinsics.checkNotNullParameter(text, "text");
        this.everyDayShowTimes = i;
        this.icon = icon;
        this.maxShowTimes = i2;
        this.msgShowEndTime = i3;
        this.msgShowStartTime = i4;
        this.msgSubType = i5;
        this.msgType = i6;
        this.msgShowType = num;
        this.msgUniqueId = msgUniqueId;
        this.launchCctId = str;
        this.showSeconds = i7;
        this.skipUrl = skipUrl;
        this.text = text;
        this.extra = map;
        this.strongEffectSkipUrl = str2;
        this.logExtra = map2;
        this.registerParams = list;
    }
}
