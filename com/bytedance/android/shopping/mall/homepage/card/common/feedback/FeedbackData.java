package com.bytedance.android.shopping.mall.homepage.card.common.feedback;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FeedbackData {

    @SerializedName("neg_feedback_styles")
    public final NegFeedbackStyles negFeedbackStyles;

    @SerializedName("success_msg")
    public final String successMsg;

    public final FeedbackData copy(NegFeedbackStyles negFeedbackStyles, String str) {
        return new FeedbackData(negFeedbackStyles, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackData)) {
            return false;
        }
        FeedbackData feedbackData = (FeedbackData) obj;
        return Intrinsics.areEqual(this.negFeedbackStyles, feedbackData.negFeedbackStyles) && Intrinsics.areEqual(this.successMsg, feedbackData.successMsg);
    }

    public int hashCode() {
        NegFeedbackStyles negFeedbackStyles = this.negFeedbackStyles;
        int iHashCode = (negFeedbackStyles == null ? 0 : negFeedbackStyles.hashCode()) * 31;
        String str = this.successMsg;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackData(negFeedbackStyles=");
        sb.append(this.negFeedbackStyles);
        sb.append(", successMsg=");
        sb.append(this.successMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Item {

        @SerializedName("abbr")
        public final String abbr;

        @SerializedName("icon")
        public final String icon;

        @SerializedName("text")
        public final String text;

        @SerializedName("type")
        public final Integer type;

        public final Item copy(String str, String str2, Integer num, String str3) {
            return new Item(str, str2, num, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            return Intrinsics.areEqual(this.text, item.text) && Intrinsics.areEqual(this.icon, item.icon) && Intrinsics.areEqual(this.type, item.type) && Intrinsics.areEqual(this.abbr, item.abbr);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.icon;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.type;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.abbr;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Item(text=");
            sb.append(this.text);
            sb.append(", icon=");
            sb.append(this.icon);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", abbr=");
            sb.append(this.abbr);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAbbr() {
            return this.abbr;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getText() {
            return this.text;
        }

        public final Integer getType() {
            return this.type;
        }

        public Item() {
            this(null, null, null, null);
        }

        public Item(String str, String str2, Integer num, String str3) {
            this.text = str;
            this.icon = str2;
            this.type = num;
            this.abbr = str3;
        }
    }

    public static final class NegFeedbackElement {

        @SerializedName("first_page_limit")
        public final Integer firstPageLimit;

        @SerializedName("items")
        public final List<Item> items;

        public final NegFeedbackElement copy(List<Item> list, Integer num) {
            return new NegFeedbackElement(list, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NegFeedbackElement)) {
                return false;
            }
            NegFeedbackElement negFeedbackElement = (NegFeedbackElement) obj;
            return Intrinsics.areEqual(this.items, negFeedbackElement.items) && Intrinsics.areEqual(this.firstPageLimit, negFeedbackElement.firstPageLimit);
        }

        public int hashCode() {
            List<Item> list = this.items;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Integer num = this.firstPageLimit;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NegFeedbackElement(items=");
            sb.append(this.items);
            sb.append(", firstPageLimit=");
            sb.append(this.firstPageLimit);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getFirstPageLimit() {
            return this.firstPageLimit;
        }

        public final List<Item> getItems() {
            return this.items;
        }

        public NegFeedbackElement() {
            this(null, null);
        }

        public NegFeedbackElement(List<Item> list, Integer num) {
            this.items = list;
            this.firstPageLimit = num;
        }
    }

    public static final class NegFeedbackStyles {

        @SerializedName(ProfileManager.VERSION)
        public final NegFeedbackElement type1;

        @SerializedName("2")
        public final NegFeedbackElement type2;

        @SerializedName("4")
        public final NegFeedbackElement type4;

        @SerializedName("7")
        public final NegFeedbackElement type7;

        public final NegFeedbackStyles copy(NegFeedbackElement negFeedbackElement, NegFeedbackElement negFeedbackElement2, NegFeedbackElement negFeedbackElement3, NegFeedbackElement negFeedbackElement4) {
            return new NegFeedbackStyles(negFeedbackElement, negFeedbackElement2, negFeedbackElement3, negFeedbackElement4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NegFeedbackStyles)) {
                return false;
            }
            NegFeedbackStyles negFeedbackStyles = (NegFeedbackStyles) obj;
            return Intrinsics.areEqual(this.type1, negFeedbackStyles.type1) && Intrinsics.areEqual(this.type2, negFeedbackStyles.type2) && Intrinsics.areEqual(this.type4, negFeedbackStyles.type4) && Intrinsics.areEqual(this.type7, negFeedbackStyles.type7);
        }

        public int hashCode() {
            NegFeedbackElement negFeedbackElement = this.type1;
            int iHashCode = (negFeedbackElement == null ? 0 : negFeedbackElement.hashCode()) * 31;
            NegFeedbackElement negFeedbackElement2 = this.type2;
            int iHashCode2 = (iHashCode + (negFeedbackElement2 == null ? 0 : negFeedbackElement2.hashCode())) * 31;
            NegFeedbackElement negFeedbackElement3 = this.type4;
            int iHashCode3 = (iHashCode2 + (negFeedbackElement3 == null ? 0 : negFeedbackElement3.hashCode())) * 31;
            NegFeedbackElement negFeedbackElement4 = this.type7;
            return iHashCode3 + (negFeedbackElement4 != null ? negFeedbackElement4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NegFeedbackStyles(type1=");
            sb.append(this.type1);
            sb.append(", type2=");
            sb.append(this.type2);
            sb.append(", type4=");
            sb.append(this.type4);
            sb.append(", type7=");
            sb.append(this.type7);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final NegFeedbackElement getType1() {
            return this.type1;
        }

        public final NegFeedbackElement getType2() {
            return this.type2;
        }

        public final NegFeedbackElement getType4() {
            return this.type4;
        }

        public final NegFeedbackElement getType7() {
            return this.type7;
        }

        public NegFeedbackStyles() {
            this(null, null, null, null);
        }

        public NegFeedbackStyles(NegFeedbackElement negFeedbackElement, NegFeedbackElement negFeedbackElement2, NegFeedbackElement negFeedbackElement3, NegFeedbackElement negFeedbackElement4) {
            this.type1 = negFeedbackElement;
            this.type2 = negFeedbackElement2;
            this.type4 = negFeedbackElement3;
            this.type7 = negFeedbackElement4;
        }
    }

    public final NegFeedbackStyles getNegFeedbackStyles() {
        return this.negFeedbackStyles;
    }

    public final String getSuccessMsg() {
        return this.successMsg;
    }

    public FeedbackData() {
        this(null, null);
    }

    public FeedbackData(NegFeedbackStyles negFeedbackStyles, String str) {
        this.negFeedbackStyles = negFeedbackStyles;
        this.successMsg = str;
    }
}
