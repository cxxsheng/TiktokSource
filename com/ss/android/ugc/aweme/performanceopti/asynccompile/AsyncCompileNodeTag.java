package com.ss.android.ugc.aweme.performanceopti.asynccompile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class AsyncCompileNodeTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AsyncCompileNodeTag[] $VALUES;
    public static final AsyncCompileNodeTag DATA_CLEAN;
    public static final AsyncCompileNodeTag EXAMINE;
    public static final AsyncCompileNodeTag PUBLISH;
    public static final AsyncCompileNodeTag SAVE_LOCAL;
    public static final AsyncCompileNodeTag SAVE_LOCAL_COMPILE;

    public static EnumEntries<AsyncCompileNodeTag> getEntries() {
        return $ENTRIES;
    }

    public static AsyncCompileNodeTag[] values() {
        return (AsyncCompileNodeTag[]) $VALUES.clone();
    }

    static {
        AsyncCompileNodeTag asyncCompileNodeTag = new AsyncCompileNodeTag("SAVE_LOCAL_COMPILE", 0);
        SAVE_LOCAL_COMPILE = asyncCompileNodeTag;
        AsyncCompileNodeTag asyncCompileNodeTag2 = new AsyncCompileNodeTag("PUBLISH", 1);
        PUBLISH = asyncCompileNodeTag2;
        AsyncCompileNodeTag asyncCompileNodeTag3 = new AsyncCompileNodeTag("SAVE_LOCAL", 2);
        SAVE_LOCAL = asyncCompileNodeTag3;
        AsyncCompileNodeTag asyncCompileNodeTag4 = new AsyncCompileNodeTag("EXAMINE", 3);
        EXAMINE = asyncCompileNodeTag4;
        AsyncCompileNodeTag asyncCompileNodeTag5 = new AsyncCompileNodeTag("DATA_CLEAN", 4);
        DATA_CLEAN = asyncCompileNodeTag5;
        AsyncCompileNodeTag[] asyncCompileNodeTagArr = {asyncCompileNodeTag, asyncCompileNodeTag2, asyncCompileNodeTag3, asyncCompileNodeTag4, asyncCompileNodeTag5};
        $VALUES = asyncCompileNodeTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(asyncCompileNodeTagArr);
    }

    public static AsyncCompileNodeTag valueOf(String str) {
        return (AsyncCompileNodeTag) Enum.valueOf(AsyncCompileNodeTag.class, str);
    }

    public AsyncCompileNodeTag(String str, int i) {
    }
}
