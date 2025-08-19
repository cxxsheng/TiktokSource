package com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes36.dex */
public final class VideoBlockInfoCollector {
    public static final ThreadSafeLinkedHashMap<String, Long> LIZ = new ThreadSafeLinkedHashMap<>(20);
    public static final ThreadSafeLinkedHashMap<String, Boolean> LIZIZ = new ThreadSafeLinkedHashMap<>(20);
    public static final ThreadSafeLinkedHashMap<String, Long> LIZJ = new ThreadSafeLinkedHashMap<>(20);
    public static final ThreadSafeLinkedHashMap<String, ConcurrentLinkedDeque<Long>> LIZLLL = new ThreadSafeLinkedHashMap<>(20);
    public static final ThreadSafeLinkedHashMap<String, BlockType> LJ = new ThreadSafeLinkedHashMap<>(20);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BlockType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BlockType[] $VALUES;
        public static final BlockType COMMON_BLOCK;
        public static final BlockType INVALID;
        public static final BlockType PRE_BLOCK;

        public static EnumEntries<BlockType> getEntries() {
            return $ENTRIES;
        }

        public static BlockType[] values() {
            return (BlockType[]) $VALUES.clone();
        }

        static {
            BlockType blockType = new BlockType("INVALID", 0);
            INVALID = blockType;
            BlockType blockType2 = new BlockType("PRE_BLOCK", 1);
            PRE_BLOCK = blockType2;
            BlockType blockType3 = new BlockType("COMMON_BLOCK", 2);
            COMMON_BLOCK = blockType3;
            BlockType[] blockTypeArr = {blockType, blockType2, blockType3};
            $VALUES = blockTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
        }

        public static BlockType valueOf(String str) {
            return (BlockType) Enum.valueOf(BlockType.class, str);
        }

        public BlockType(String str, int i) {
        }
    }

    public static boolean LIZIZ(String str) {
        Boolean bool;
        if (str != null) {
            ThreadSafeLinkedHashMap<String, Boolean> threadSafeLinkedHashMap = LIZIZ;
            if (threadSafeLinkedHashMap.containsKey(str) && (bool = threadSafeLinkedHashMap.get(str)) != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    public static long LIZJ(String str) {
        Long l;
        if (str != null) {
            ThreadSafeLinkedHashMap<String, Long> threadSafeLinkedHashMap = LIZ;
            if (threadSafeLinkedHashMap.containsKey(str) && (l = threadSafeLinkedHashMap.get(str)) != null) {
                return l.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static void LIZLLL(String str, long j) {
        if (str != null && j >= 0) {
            LIZJ.put(str, Long.valueOf(j));
        }
    }

    public static BlockType LIZ(long j, long j2, String str) {
        BlockType blockType;
        if (j2 > 0 && j > 0 && j2 > j) {
            long jLIZJ = LIZJ(str);
            if (jLIZJ <= 0) {
                return BlockType.INVALID;
            }
            if (str != null) {
                ThreadSafeLinkedHashMap<String, BlockType> threadSafeLinkedHashMap = LJ;
                if (!threadSafeLinkedHashMap.containsKey(str) || (blockType = threadSafeLinkedHashMap.get(str)) == null) {
                    blockType = BlockType.INVALID;
                }
            } else {
                blockType = BlockType.INVALID;
            }
            BlockType blockType2 = BlockType.INVALID;
            if (blockType != blockType2) {
                return blockType;
            }
            if (1 + j <= jLIZJ && jLIZJ <= j2) {
                return BlockType.PRE_BLOCK;
            }
            if (jLIZJ < j) {
                return BlockType.COMMON_BLOCK;
            }
            return blockType2;
        }
        return BlockType.INVALID;
    }
}
