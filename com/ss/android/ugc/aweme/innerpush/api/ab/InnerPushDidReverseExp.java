package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("inner_push_did_reverse_exp")
/* loaded from: classes31.dex */
public final class InnerPushDidReverseExp {

    @Group(isDefault = true, value = "对照组")
    public static final DidReverseConfig DEFAULT;
    public static final InnerPushDidReverseExp INSTANCE;
    public static final boolean isOpen;
    public static final Lazy value$delegate;

    public static final class DidReverseConfig {

        @SerializedName("group_list")
        public List<String> groupList;

        @SerializedName("reverse_special")
        public Integer reverseSpecial;

        @SerializedName("white_list")
        public List<WhiteListItem> whiteList;

        public final List<String> getGroupList() {
            return this.groupList;
        }

        public final Integer getReverseSpecial() {
            return this.reverseSpecial;
        }

        public final List<WhiteListItem> getWhiteList() {
            return this.whiteList;
        }

        public final void setGroupList(List<String> list) {
            this.groupList = list;
        }

        public final void setReverseSpecial(Integer num) {
            this.reverseSpecial = num;
        }

        public final void setWhiteList(List<WhiteListItem> list) {
            this.whiteList = list;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReverseSpecialType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReverseSpecialType[] $VALUES;
        public final int value;
        public static final ReverseSpecialType WHITE_LIST = new ReverseSpecialType("WHITE_LIST", 0, 0);
        public static final ReverseSpecialType PSTREAM = new ReverseSpecialType("PSTREAM", 1, 1);

        public static final /* synthetic */ ReverseSpecialType[] $values() {
            return new ReverseSpecialType[]{WHITE_LIST, PSTREAM};
        }

        public static EnumEntries<ReverseSpecialType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ReverseSpecialType[] values() {
            return (ReverseSpecialType[]) $VALUES.clone();
        }

        static {
            ReverseSpecialType[] reverseSpecialTypeArr$values = $values();
            $VALUES = reverseSpecialTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(reverseSpecialTypeArr$values);
        }

        public static ReverseSpecialType valueOf(String str) {
            return (ReverseSpecialType) Enum.valueOf(ReverseSpecialType.class, str);
        }

        public ReverseSpecialType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* loaded from: classes17.dex */
    public static final class WhiteListItem {

        @SerializedName("group")
        public String group;

        @SerializedName("type")
        public String type;

        public final WhiteListItem copy(String str, String str2) {
            return new WhiteListItem(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WhiteListItem)) {
                return false;
            }
            WhiteListItem whiteListItem = (WhiteListItem) obj;
            return Intrinsics.areEqual(this.group, whiteListItem.group) && Intrinsics.areEqual(this.type, whiteListItem.type);
        }

        public int hashCode() {
            String str = this.group;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WhiteListItem(group=");
            sb.append(this.group);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getType() {
            return this.type;
        }

        public WhiteListItem() {
            this(null, null);
        }

        public final void setGroup(String str) {
            this.group = str;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public WhiteListItem(String str, String str2) {
            this.group = str;
            this.type = str2;
        }
    }

    public final DidReverseConfig getDEFAULT() {
        return DEFAULT;
    }

    public final boolean isOpen() {
        return isOpen;
    }

    public final DidReverseConfig getValue() {
        return (DidReverseConfig) value$delegate.getValue();
    }

    static {
        boolean z;
        InnerPushDidReverseExp innerPushDidReverseExp = new InnerPushDidReverseExp();
        INSTANCE = innerPushDidReverseExp;
        DEFAULT = new DidReverseConfig();
        value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(782));
        if (innerPushDidReverseExp.getValue().getGroupList() == null && innerPushDidReverseExp.getValue().getReverseSpecial() == null && innerPushDidReverseExp.getValue().getWhiteList() == null) {
            z = false;
        } else {
            z = true;
        }
        isOpen = z;
    }
}
