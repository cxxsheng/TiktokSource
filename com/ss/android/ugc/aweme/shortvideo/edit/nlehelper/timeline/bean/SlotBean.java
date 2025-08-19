package com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SlotBean {
    public final JSONObject LIZ;
    public long LIZIZ;
    public long LIZJ;
    public Type LIZLLL;
    public final float LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AUDIO;
        public static final Type EFFECT;
        public static final Type FILTER;
        public static final Type IMAGE;
        public static final Type IMAGE_TEMPLATE;
        public static final Type NOTHING;
        public static final Type STICKER;
        public static final Type VIDEO;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("NOTHING", 0);
            NOTHING = type;
            Type type2 = new Type("AUDIO", 1);
            AUDIO = type2;
            Type type3 = new Type("VIDEO", 2);
            VIDEO = type3;
            Type type4 = new Type("IMAGE", 3);
            IMAGE = type4;
            Type type5 = new Type("STICKER", 4);
            STICKER = type5;
            Type type6 = new Type("FILTER", 5);
            FILTER = type6;
            Type type7 = new Type("EFFECT", 6);
            EFFECT = type7;
            Type type8 = new Type("IMAGE_TEMPLATE", 7);
            IMAGE_TEMPLATE = type8;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:23:0x00b4, B:25:0x00be, B:26:0x00f2), top: B:90:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d6  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SlotBean(org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean.<init>(org.json.JSONObject):void");
    }
}
