package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data;

import X.AbstractC1045160dCB;
import X.C08TW;
import X.C1045260dCL;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class CommentChangeEvent implements C08TW {
    public final String LIZ;

    public /* synthetic */ CommentChangeEvent() {
        this(null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataFetchType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataFetchType[] $VALUES;
        public static final DataFetchType LOAD_LATEST;
        public static final DataFetchType LOAD_MORE;
        public static final DataFetchType REFRESH;
        public static final DataFetchType REFRESH_REPLY;

        public static EnumEntries<DataFetchType> getEntries() {
            return $ENTRIES;
        }

        public static DataFetchType[] values() {
            return (DataFetchType[]) $VALUES.clone();
        }

        static {
            DataFetchType dataFetchType = new DataFetchType("REFRESH", 0);
            REFRESH = dataFetchType;
            DataFetchType dataFetchType2 = new DataFetchType("LOAD_MORE", 1);
            LOAD_MORE = dataFetchType2;
            DataFetchType dataFetchType3 = new DataFetchType("LOAD_LATEST", 2);
            LOAD_LATEST = dataFetchType3;
            DataFetchType dataFetchType4 = new DataFetchType("REFRESH_REPLY", 3);
            REFRESH_REPLY = dataFetchType4;
            DataFetchType[] dataFetchTypeArr = {dataFetchType, dataFetchType2, dataFetchType3, dataFetchType4};
            $VALUES = dataFetchTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataFetchTypeArr);
        }

        public static DataFetchType valueOf(String str) {
            return (DataFetchType) Enum.valueOf(DataFetchType.class, str);
        }

        public DataFetchType(String str, int i) {
        }
    }

    public final void LIZJ() {
        WeakReference<AbstractC1045160dCB> weakReference;
        AbstractC1045160dCB abstractC1045160dCB;
        Intrinsics.checkNotNullParameter(this, "event");
        String str = this.LIZ;
        if (str != null && (weakReference = C1045260dCL.LIZ.get(str)) != null && (abstractC1045160dCB = weakReference.get()) != null) {
            abstractC1045160dCB.v6(this);
        }
    }

    public final void LIZIZ() {
        AbstractC1045160dCB abstractC1045160dCB;
        Intrinsics.checkNotNullParameter(this, "event");
        for (Map.Entry<String, WeakReference<AbstractC1045160dCB>> entry : C1045260dCL.LIZ.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), this.LIZ) && (abstractC1045160dCB = entry.getValue().get()) != null) {
                abstractC1045160dCB.tY0(this);
            }
        }
    }

    public final void LIZ() {
        AbstractC1045160dCB abstractC1045160dCB;
        WeakReference<AbstractC1045160dCB> weakReference;
        AbstractC1045160dCB abstractC1045160dCB2;
        Intrinsics.checkNotNullParameter(this, "event");
        String str = this.LIZ;
        if (str != null && (weakReference = C1045260dCL.LIZ.get(str)) != null && (abstractC1045160dCB2 = weakReference.get()) != null) {
            abstractC1045160dCB2.v6(this);
        }
        for (Map.Entry<String, WeakReference<AbstractC1045160dCB>> entry : C1045260dCL.LIZ.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), this.LIZ) && (abstractC1045160dCB = entry.getValue().get()) != null) {
                abstractC1045160dCB.v6(this);
            }
        }
    }

    public CommentChangeEvent(String str) {
        this.LIZ = str;
    }
}
