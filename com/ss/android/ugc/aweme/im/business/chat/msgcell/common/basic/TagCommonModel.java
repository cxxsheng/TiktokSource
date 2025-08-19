package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C576380McL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TagCommonModel {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Function1<Unit, Unit> LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagCommonModel)) {
            return false;
        }
        TagCommonModel tagCommonModel = (TagCommonModel) obj;
        return Intrinsics.areEqual(this.LIZ, tagCommonModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, tagCommonModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, tagCommonModel.LIZJ) && this.LIZLLL == tagCommonModel.LIZLLL && this.LJ == tagCommonModel.LJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function1<Unit, Unit> function1 = this.LIZJ;
        return ((((iHashCode2 + (function1 != null ? function1.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagCommonModel(bgRes=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", click=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type EcomSubscribe;
        public static final Type HighFans;
        public static final Type LiveSubscribe;
        public static final Type NewClub;
        public static final Type PurseClub;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final LabelType convertLabelType() {
            int i = C576380McL.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return LabelType.Unknown;
                }
                return LabelType.PurchaseFans;
            }
            return LabelType.LiveFans;
        }

        static {
            Type type = new Type("HighFans", 0);
            HighFans = type;
            Type type2 = new Type("NewClub", 1);
            NewClub = type2;
            Type type3 = new Type("PurseClub", 2);
            PurseClub = type3;
            Type type4 = new Type("LiveSubscribe", 3);
            LiveSubscribe = type4;
            Type type5 = new Type("EcomSubscribe", 4);
            EcomSubscribe = type5;
            Type[] typeArr = {type, type2, type3, type4, type5};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public TagCommonModel() {
        this(null, null, null, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TagCommonModel(Integer num, String str, Function1<? super Unit, Unit> function1, int i, int i2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = function1;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
