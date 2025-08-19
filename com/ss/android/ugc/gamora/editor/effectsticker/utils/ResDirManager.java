package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C428380GkD;
import java.io.File;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class ResDirManager {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResType[] $VALUES;
        public static final ResType ALG_MODEL;
        public static final ResType DAV_ARTIST;
        public static final ResType DAV_LOKI;
        public static final ResType DAV_MEDIA;
        public static final ResType DAV_MODEL;
        public final String dirName;

        public static EnumEntries<ResType> getEntries() {
            return $ENTRIES;
        }

        public final String getDirName() {
            return this.dirName;
        }

        public static ResType[] values() {
            return (ResType[]) $VALUES.clone();
        }

        static {
            ResType resType = new ResType("DAV_LOKI", 0, "dav_loki");
            DAV_LOKI = resType;
            ResType resType2 = new ResType("DAV_MODEL", 1, "dav_model");
            DAV_MODEL = resType2;
            ResType resType3 = new ResType("DAV_MEDIA", 2, "dav_media");
            DAV_MEDIA = resType3;
            ResType resType4 = new ResType("DAV_ARTIST", 3, "dav_artist");
            DAV_ARTIST = resType4;
            ResType resType5 = new ResType("ALG_MODEL", 4, "alg_model");
            ALG_MODEL = resType5;
            ResType[] resTypeArr = {resType, resType2, resType3, resType4, resType5};
            $VALUES = resTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resTypeArr);
        }

        public static ResType valueOf(String str) {
            return (ResType) Enum.valueOf(ResType.class, str);
        }

        public ResType(String str, int i, String str2) {
            this.dirName = str2;
        }
    }

    public static String LIZ() {
        String absolutePath = LJ(ResType.DAV_ARTIST).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static String LIZIZ() {
        String absolutePath = LJ(ResType.DAV_LOKI).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static String LIZJ() {
        String absolutePath = LJ(ResType.DAV_MEDIA).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static String LIZLLL() {
        String absolutePath = LJ(ResType.DAV_MODEL).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static void LJFF() {
        for (ResType resType : ResType.values()) {
            File fileLJ = LJ(resType);
            if (!fileLJ.exists()) {
                fileLJ.mkdirs();
            }
        }
    }

    public static File LJ(ResType resType) {
        return new File(C428380GkD.LIZIZ, resType.getDirName());
    }
}
