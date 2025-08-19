package com.ss.android.ugc.aweme.o.c2feed.core.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class C2RequestMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2RequestMethod[] $VALUES;
    public static final C2RequestMethod LOAD_MORE;
    public static final C2RequestMethod LOCAL_CACHE;
    public static final C2RequestMethod REFRESH;
    public static final C2RequestMethod RESUME_PLAY;
    public final String value;

    public static EnumEntries<C2RequestMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static C2RequestMethod[] values() {
        return (C2RequestMethod[]) $VALUES.clone();
    }

    static {
        C2RequestMethod c2RequestMethod = new C2RequestMethod("REFRESH", 0, "refresh");
        REFRESH = c2RequestMethod;
        C2RequestMethod c2RequestMethod2 = new C2RequestMethod("LOAD_MORE", 1, "load_more");
        LOAD_MORE = c2RequestMethod2;
        C2RequestMethod c2RequestMethod3 = new C2RequestMethod("LOCAL_CACHE", 2, "local_cache");
        LOCAL_CACHE = c2RequestMethod3;
        C2RequestMethod c2RequestMethod4 = new C2RequestMethod("RESUME_PLAY", 3, "resume_play");
        RESUME_PLAY = c2RequestMethod4;
        C2RequestMethod[] c2RequestMethodArr = {c2RequestMethod, c2RequestMethod2, c2RequestMethod3, c2RequestMethod4};
        $VALUES = c2RequestMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2RequestMethodArr);
    }

    public static C2RequestMethod valueOf(String str) {
        return (C2RequestMethod) Enum.valueOf(C2RequestMethod.class, str);
    }

    public C2RequestMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
