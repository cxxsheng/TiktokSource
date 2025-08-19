package com.ss.android.ugc.aweme.im.slardar;

import X.AbstractC1279750jIY;
import X.C1279800jId;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes21.dex */
public interface IMCrashReporter {
    public static final C1279800jId LIZ = C1279800jId.LIZ;

    void LIZ(AbstractC1279750jIY... abstractC1279750jIYArr);

    void removeAll();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Page {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Page[] $VALUES;
        public static final Page Message;
        public final String value = "message";

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        static {
            Page page = new Page();
            Message = page;
            Page[] pageArr = {page};
            $VALUES = pageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageArr);
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CustomTag;
        public static final Type UserData;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("CustomTag", 0);
            CustomTag = type;
            Type type2 = new Type("UserData", 1);
            UserData = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
