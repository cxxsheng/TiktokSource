package com.ss.android.ugc.aweme.commerce.service.mallmessage.model;

import X.C2306671FAo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.RegisterParam;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallMessageInfo {

    @SerializedName("bubble_msg")
    public final MallBubbleMessage bubbleMsg;

    @SerializedName("red_tag")
    public final MallRedTag redTag;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final MallMessageInfo copy(MallBubbleMessage mallBubbleMessage, MallRedTag mallRedTag, Integer num, String str) {
        return new MallMessageInfo(mallBubbleMessage, mallRedTag, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallMessageInfo)) {
            return false;
        }
        MallMessageInfo mallMessageInfo = (MallMessageInfo) obj;
        return Intrinsics.areEqual(this.bubbleMsg, mallMessageInfo.bubbleMsg) && Intrinsics.areEqual(this.redTag, mallMessageInfo.redTag) && Intrinsics.areEqual(this.statusCode, mallMessageInfo.statusCode) && Intrinsics.areEqual(this.statusMsg, mallMessageInfo.statusMsg);
    }

    public int hashCode() {
        MallBubbleMessage mallBubbleMessage = this.bubbleMsg;
        int iHashCode = (mallBubbleMessage == null ? 0 : mallBubbleMessage.hashCode()) * 31;
        MallRedTag mallRedTag = this.redTag;
        int iHashCode2 = (iHashCode + (mallRedTag == null ? 0 : mallRedTag.hashCode())) * 31;
        Integer num = this.statusCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.statusMsg;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallMessageInfo(bubbleMsg=");
        sb.append(this.bubbleMsg);
        sb.append(", redTag=");
        sb.append(this.redTag);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class MallRedTag {
        public static final C2306671FAo Companion = new Object() { // from class: X.1FAo
        };

        @SerializedName("register_params")
        public final List<RegisterParam> registerParams;

        @SerializedName("skip_url")
        public final String skipUrl;

        @SerializedName("tag_type")
        public final Integer tagType;

        @SerializedName("text")
        public final String text;

        public final MallRedTag copy(Integer num, String str, String str2, List<RegisterParam> list) {
            return new MallRedTag(num, str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MallRedTag)) {
                return false;
            }
            MallRedTag mallRedTag = (MallRedTag) obj;
            return Intrinsics.areEqual(this.tagType, mallRedTag.tagType) && Intrinsics.areEqual(this.text, mallRedTag.text) && Intrinsics.areEqual(this.skipUrl, mallRedTag.skipUrl) && Intrinsics.areEqual(this.registerParams, mallRedTag.registerParams);
        }

        public int hashCode() {
            Integer num = this.tagType;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.text;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.skipUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<RegisterParam> list = this.registerParams;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallRedTag(tagType=");
            sb.append(this.tagType);
            sb.append(", text=");
            sb.append(this.text);
            sb.append(", skipUrl=");
            sb.append(this.skipUrl);
            sb.append(", registerParams=");
            sb.append(this.registerParams);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<RegisterParam> getRegisterParams() {
            return this.registerParams;
        }

        public final String getSkipUrl() {
            return this.skipUrl;
        }

        public final Integer getTagType() {
            return this.tagType;
        }

        public final String getText() {
            return this.text;
        }

        public MallRedTag() {
            this(0, null, null, null);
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

        public MallRedTag(Integer num, String str, String str2, List<RegisterParam> list) {
            this.tagType = num;
            this.text = str;
            this.skipUrl = str2;
            this.registerParams = list;
        }
    }

    public final MallBubbleMessage getBubbleMsg() {
        return this.bubbleMsg;
    }

    public final MallRedTag getRedTag() {
        return this.redTag;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public MallMessageInfo() {
        this(null, null, null, null);
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public MallMessageInfo(MallBubbleMessage mallBubbleMessage, MallRedTag mallRedTag, Integer num, String str) {
        this.bubbleMsg = mallBubbleMessage;
        this.redTag = mallRedTag;
        this.statusCode = num;
        this.statusMsg = str;
    }
}
