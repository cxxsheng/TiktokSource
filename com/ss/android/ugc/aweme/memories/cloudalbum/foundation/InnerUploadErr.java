package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class InnerUploadErr {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerUploadErr[] $VALUES;
    public static final InnerUploadErr ADD_FAIL;
    public static final InnerUploadErr CREATE_FAIL;
    public static final InnerUploadErr DURING_UPLOAD_FAIL;
    public static final InnerUploadErr IMPORT_FAIL;
    public static final InnerUploadErr INIT_FAIL;
    public static final InnerUploadErr OBSERVE_FAIL;

    public static EnumEntries<InnerUploadErr> getEntries() {
        return $ENTRIES;
    }

    public static InnerUploadErr[] values() {
        return (InnerUploadErr[]) $VALUES.clone();
    }

    static {
        InnerUploadErr innerUploadErr = new InnerUploadErr("INIT_FAIL", 0);
        INIT_FAIL = innerUploadErr;
        InnerUploadErr innerUploadErr2 = new InnerUploadErr("CREATE_FAIL", 1);
        CREATE_FAIL = innerUploadErr2;
        InnerUploadErr innerUploadErr3 = new InnerUploadErr("IMPORT_FAIL", 2);
        IMPORT_FAIL = innerUploadErr3;
        InnerUploadErr innerUploadErr4 = new InnerUploadErr("ADD_FAIL", 3);
        ADD_FAIL = innerUploadErr4;
        InnerUploadErr innerUploadErr5 = new InnerUploadErr("DURING_UPLOAD_FAIL", 4);
        DURING_UPLOAD_FAIL = innerUploadErr5;
        InnerUploadErr innerUploadErr6 = new InnerUploadErr("OBSERVE_FAIL", 5);
        OBSERVE_FAIL = innerUploadErr6;
        InnerUploadErr[] innerUploadErrArr = {innerUploadErr, innerUploadErr2, innerUploadErr3, innerUploadErr4, innerUploadErr5, innerUploadErr6};
        $VALUES = innerUploadErrArr;
        $ENTRIES = EnumEntriesKt.enumEntries(innerUploadErrArr);
    }

    public static InnerUploadErr valueOf(String str) {
        return (InnerUploadErr) Enum.valueOf(InnerUploadErr.class, str);
    }

    public InnerUploadErr(String str, int i) {
    }
}
