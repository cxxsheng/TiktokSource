package com.ss.android.ugc.aweme.profile.tab.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.interfaces.WeakItemDataType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class WeakItem {

    @SerializedName("item_id")
    public String LIZ;

    @SerializedName("data_type")
    public int LIZIZ;

    @SerializedName("post_type")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeakItem)) {
            return false;
        }
        WeakItem weakItem = (WeakItem) obj;
        return Intrinsics.areEqual(this.LIZ, weakItem.LIZ) && this.LIZIZ == weakItem.LIZIZ && this.LIZJ == weakItem.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeakItem(itemId=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(", postType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PostType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PostType[] $VALUES;
        public static final PostType MOMENT;
        public static final PostType NORMAL;
        public static final PostType STORY;
        public final int value;

        public static EnumEntries<PostType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PostType[] values() {
            return (PostType[]) $VALUES.clone();
        }

        static {
            PostType postType = new PostType("NORMAL", 0, 0);
            NORMAL = postType;
            PostType postType2 = new PostType("STORY", 1, 1);
            STORY = postType2;
            PostType postType3 = new PostType("MOMENT", 2, 2);
            MOMENT = postType3;
            PostType[] postTypeArr = {postType, postType2, postType3};
            $VALUES = postTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(postTypeArr);
        }

        public static PostType valueOf(String str) {
            return (PostType) Enum.valueOf(PostType.class, str);
        }

        public PostType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public WeakItem() {
        this("", WeakItemDataType.RECORD.getValue(), PostType.NORMAL.getValue());
    }

    public final boolean LIZJ(PostType postTypeEnum) {
        Intrinsics.checkNotNullParameter(postTypeEnum, "postTypeEnum");
        if (this.LIZJ == postTypeEnum.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL(WeakItemDataType dataTypeEnum) {
        Intrinsics.checkNotNullParameter(dataTypeEnum, "dataTypeEnum");
        if ((dataTypeEnum.getValue() & this.LIZIZ) != 0) {
            return true;
        }
        return false;
    }

    public WeakItem(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeakItem(String str, WeakItemDataType dataTypeEnum, PostType postTypeEnum) {
        this(str, dataTypeEnum.getValue(), postTypeEnum.getValue());
        Intrinsics.checkNotNullParameter(dataTypeEnum, "dataTypeEnum");
        Intrinsics.checkNotNullParameter(postTypeEnum, "postTypeEnum");
    }
}
