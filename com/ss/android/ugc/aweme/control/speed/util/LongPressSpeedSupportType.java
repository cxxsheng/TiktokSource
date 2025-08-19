package com.ss.android.ugc.aweme.control.speed.util;

import X.C1669500tRB;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public final class LongPressSpeedSupportType {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type NORMAL;
        public static final Type NOT_SUPPORT;
        public static final Type SLIDE;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("NORMAL", 0);
            NORMAL = type;
            Type type2 = new Type("SLIDE", 1);
            SLIDE = type2;
            Type type3 = new Type("NOT_SUPPORT", 2);
            NOT_SUPPORT = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public static Type LIZ(Aweme aweme, String str) {
        if (C1669500tRB.LIZJ(aweme, str)) {
            return Type.NORMAL;
        }
        if (PhotosService.LIZIZ.LJJIJIIJIL(aweme)) {
            return Type.SLIDE;
        }
        return Type.NOT_SUPPORT;
    }
}
