package com.ss.android.ugc.playerkit.cache;

import X.C13PK;
import X.C13QJ;
import X.C13QM;
import X.C13QU;
import X.InterfaceC20045313Om;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public interface ICacheManager {
    public static final C13QU LIZ = C13QU.LIZ;

    void LIZ(String str, long j, long j2, CacheFrom cacheFrom);

    C13QJ LIZIZ(String str);

    void LIZJ(SimVideoUrlModel simVideoUrlModel);

    C13QJ LIZLLL(SimVideoUrlModel simVideoUrlModel, CacheMode cacheMode);

    void LJ(InterfaceC20045313Om<String, C13QM> interfaceC20045313Om);

    C13QJ LJFF(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CacheFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheFrom[] $VALUES;
        public static final CacheFrom Disk;
        public static final CacheFrom Play;
        public static final CacheFrom Preload;
        public static final CacheFrom PreloadCallback;
        public final String from;

        public static EnumEntries<CacheFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getFrom() {
            return this.from;
        }

        public static CacheFrom[] values() {
            return (CacheFrom[]) $VALUES.clone();
        }

        static {
            CacheFrom cacheFrom = new CacheFrom("Disk", 0, "Disk");
            Disk = cacheFrom;
            CacheFrom cacheFrom2 = new CacheFrom("Play", 1, "Play");
            Play = cacheFrom2;
            CacheFrom cacheFrom3 = new CacheFrom("Preload", 2, "Preload");
            Preload = cacheFrom3;
            CacheFrom cacheFrom4 = new CacheFrom("PreloadCallback", 3, "PreloadCallback");
            PreloadCallback = cacheFrom4;
            CacheFrom[] cacheFromArr = {cacheFrom, cacheFrom2, cacheFrom3, cacheFrom4};
            $VALUES = cacheFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheFromArr);
        }

        public static CacheFrom valueOf(String str) {
            return (CacheFrom) Enum.valueOf(CacheFrom.class, str);
        }

        public CacheFrom(String str, int i, String str2) {
            this.from = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CacheMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheMode[] $VALUES;
        public static final C13PK Companion;
        public static final CacheMode FirstMemoryThenDisk;
        public static final CacheMode FromDisk;
        public static final CacheMode FromMemory;
        public final int value;

        public static EnumEntries<CacheMode> getEntries() {
            return $ENTRIES;
        }

        public static CacheMode[] values() {
            return (CacheMode[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.13PK] */
        static {
            CacheMode cacheMode = new CacheMode("FromMemory", 0, 0);
            FromMemory = cacheMode;
            CacheMode cacheMode2 = new CacheMode("FromDisk", 1, 1);
            FromDisk = cacheMode2;
            CacheMode cacheMode3 = new CacheMode("FirstMemoryThenDisk", 2, 2);
            FirstMemoryThenDisk = cacheMode3;
            CacheMode[] cacheModeArr = {cacheMode, cacheMode2, cacheMode3};
            $VALUES = cacheModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheModeArr);
            Companion = new Object() { // from class: X.13PK
            };
        }

        public static CacheMode valueOf(String str) {
            return (CacheMode) Enum.valueOf(CacheMode.class, str);
        }

        @JvmStatic
        public static final CacheMode valueOf(int i) {
            Companion.getClass();
            if (i != 1) {
                if (i != 2) {
                    return FromMemory;
                }
                return FirstMemoryThenDisk;
            }
            return FromDisk;
        }

        public CacheMode(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
