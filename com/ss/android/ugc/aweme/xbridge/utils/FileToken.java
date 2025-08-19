package com.ss.android.ugc.aweme.xbridge.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class FileToken {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FileToken[] $VALUES;
    public static final FileToken CACHE;
    public static final FileToken FILES;
    public final String token;

    public static EnumEntries<FileToken> getEntries() {
        return $ENTRIES;
    }

    public final String getToken() {
        return this.token;
    }

    public static FileToken[] values() {
        return (FileToken[]) $VALUES.clone();
    }

    static {
        FileToken fileToken = new FileToken("CACHE", 0, "y+2T0brqfIqkZDbYHfFiN/8XI5fyqrwX5cSWeGVK0ys=");
        CACHE = fileToken;
        FileToken fileToken2 = new FileToken("FILES", 1, "y+2T0brqfIqkZDbYHfFiN/8XI5L6pbEB5cSWeGVK0ys=");
        FILES = fileToken2;
        FileToken[] fileTokenArr = {fileToken, fileToken2};
        $VALUES = fileTokenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fileTokenArr);
    }

    public static FileToken valueOf(String str) {
        return (FileToken) Enum.valueOf(FileToken.class, str);
    }

    public FileToken(String str, int i, String str2) {
        this.token = str2;
    }
}
