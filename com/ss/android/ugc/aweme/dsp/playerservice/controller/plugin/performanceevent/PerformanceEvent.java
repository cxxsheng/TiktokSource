package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent;

import X.C2195591Ape;
import X.C2195611Apg;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class PerformanceEvent {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class BlockReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BlockReason[] $VALUES;
        public static final BlockReason play_error;
        public static final BlockReason play_resume;
        public static final BlockReason play_shift;

        public static EnumEntries<BlockReason> getEntries() {
            return $ENTRIES;
        }

        public static BlockReason[] values() {
            return (BlockReason[]) $VALUES.clone();
        }

        static {
            BlockReason blockReason = new BlockReason("play_resume", 0);
            play_resume = blockReason;
            BlockReason blockReason2 = new BlockReason("play_shift", 1);
            play_shift = blockReason2;
            BlockReason blockReason3 = new BlockReason("play_error", 2);
            play_error = blockReason3;
            BlockReason[] blockReasonArr = {blockReason, blockReason2, blockReason3};
            $VALUES = blockReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(blockReasonArr);
        }

        public static BlockReason valueOf(String str) {
            return (BlockReason) Enum.valueOf(BlockReason.class, str);
        }

        public BlockReason(String str, int i) {
        }
    }

    public final C2195611Apg LIZIZ() {
        return (C2195611Apg) this.LIZIZ.getValue();
    }

    public final C2195591Ape LIZJ() {
        return (C2195591Ape) this.LIZ.getValue();
    }

    public final void LJ() {
        LIZIZ().LIZJ = SystemClock.uptimeMillis();
    }

    public final void LIZ() {
        MusicKVUtils.LJFF("", "background_info");
        LIZJ().LIZIZ = 0L;
        Disposable disposable = LIZJ().LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public PerformanceEvent() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(226));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(225));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(286));
    }

    public final void LIZLLL() {
        long jUptimeMillis = SystemClock.uptimeMillis() - LIZIZ().LIZJ;
        if (100 <= jUptimeMillis && jUptimeMillis < 86400000) {
            LIZIZ().LIZLLL += jUptimeMillis;
        }
        LJ();
    }
}
