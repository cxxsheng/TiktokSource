package com.ss.android.ugc.aweme.simreporterdt;

import X.C13Z5;
import X.C13ZX;
import X.C19897212mN;
import X.C20074313Zq;
import X.C20074413Zr;
import X.C20074913Zw;
import X.C20075513a2;
import X.C20082213b7;
import X.C20082313b8;
import X.C20098213dh;
import X.C20098513dk;
import X.C20099813dx;
import X.C20117713gq;
import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.InitInfo;
import com.ss.android.ugc.aweme.simreporter.api.DefaultSimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.aweme.simreporterdt.SimDtReportServiceV2;
import com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimDtReportServiceV2 implements IPlayerEventReportService {
    public static final Companion Companion = new Companion();
    public final LimitSizeLinkedHashMap<String, List<Long>> decodingBlockDurations;
    public final LimitSizeLinkedHashMap<String, Long> decodingBufferingStartTimePoints;
    public final LimitSizeLinkedHashMap<String, Boolean> decodingBufferingStatus;
    public final Lazy executorService$delegate;
    public final LimitSizeLinkedHashMap<String, Companion.BlockType> fragmentNetworkBlockTypes;
    public final LimitSizeLinkedHashMap<String, List<Long>> networkBlockDurations;
    public final LimitSizeLinkedHashMap<String, Long> networkBufferingStartTimePoints;
    public final LimitSizeLinkedHashMap<String, Boolean> networkBufferingStatus;
    public final LimitSizeLinkedHashMap<String, List<Long>> pauseSpanRecords;
    public final LimitSizeLinkedHashMap<String, Long> pauseTimePoints;
    public C20098213dh pm;
    public final LimitSizeLinkedHashMap<String, Long> prepareTimePoints;
    public final LimitSizeLinkedHashMap<String, Long> renderFirstFrameTimePoints;
    public IPlayerEventReporter reporter;
    public ISimReporterConfig reporterConfig;
    public final LimitSizeLinkedHashMap<String, Long> seekStartTimePoints;
    public int videoResponseHasReportedCount;

    public SimDtReportServiceV2() {
        this(null, 1, null);
    }

    private final boolean checkBufferingTimeValidity(long j, long j2) {
        return j2 > 0 && j > 0 && j2 > j;
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class BlockType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ BlockType[] $VALUES;
            public static final BlockType COMMON_BLOCK;
            public static final BlockType INVALID;
            public static final BlockType PRE_BLOCK;
            public static final BlockType SEEK_BLOCK;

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
                BlockType blockType3 = new BlockType("SEEK_BLOCK", 2);
                SEEK_BLOCK = blockType3;
                BlockType blockType4 = new BlockType("COMMON_BLOCK", 3);
                COMMON_BLOCK = blockType4;
                BlockType[] blockTypeArr = {blockType, blockType2, blockType3, blockType4};
                $VALUES = blockTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
            }

            public static BlockType valueOf(String str) {
                return (BlockType) Enum.valueOf(BlockType.class, str);
            }

            public BlockType(String str, int i) {
            }
        }
    }

    private final C19897212mN getExecutorService() {
        return (C19897212mN) this.executorService$delegate.getValue();
    }

    public final boolean checkIfNeed2CallResponseFunc() {
        if (!PlayerSettingCenter.INSTANCE.getDisableUnlimitedRequestResponse() || this.videoResponseHasReportedCount < this.reporterConfig.getReportVideoResponseCount()) {
            return true;
        }
        return false;
    }

    public void release() {
        C20098213dh c20098213dh = this.pm;
        c20098213dh.LIZ.clear();
        c20098213dh.LIZIZ = null;
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.release();
        }
        this.reporter = null;
    }

    private final void resetNetworkBufferingStatus(String str) {
        setNetworkBufferingStatus(str, false);
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void initConfig(ISimReporterConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.reporterConfig = config;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportSeekEnd(String str) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJIIJJI();
        }
    }

    public void setUpdateCallback(UpdateCallback updateCallback) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZIZ(updateCallback);
        }
    }

    private final boolean checkIfHasRenderedFirstFrame(String str) {
        if (getRenderFirstFrameTimePoint(str) > 0) {
            return true;
        }
        return false;
    }

    private final void clearFragmentNetworkBlockType(String str) {
        if (str == null) {
            return;
        }
        this.fragmentNetworkBlockTypes.remove(str);
    }

    private final void clearSeekStartTimePoint(String str) {
        if (str == null) {
            return;
        }
        this.seekStartTimePoints.remove(str);
    }

    private final int calculateBlockTypeNum(Companion.BlockType blockType) {
        if (blockType == Companion.BlockType.COMMON_BLOCK) {
            return 0;
        }
        if (blockType == Companion.BlockType.PRE_BLOCK) {
            return 1;
        }
        if (blockType == Companion.BlockType.SEEK_BLOCK) {
            return 2;
        }
        return -1;
    }

    private final long getDecodingBufferingStartTimePoint(String str) {
        Long l;
        if (str == null || !this.decodingBufferingStartTimePoints.containsKey(str) || (l = this.decodingBufferingStartTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final boolean getDecodingBufferingStatus(String str) {
        Boolean bool;
        if (str == null || !this.decodingBufferingStatus.containsKey(str) || (bool = this.decodingBufferingStatus.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final Companion.BlockType getFragmentNetworkBlockType(String str) {
        if (str != null && this.fragmentNetworkBlockTypes.containsKey(str)) {
            Companion.BlockType blockType = this.fragmentNetworkBlockTypes.get(str);
            if (blockType == null) {
                return Companion.BlockType.INVALID;
            }
            return blockType;
        }
        return Companion.BlockType.INVALID;
    }

    private final int getNetworkBlockCount(String str) {
        List<Long> list;
        if (str == null || !this.networkBlockDurations.containsKey(str) || (list = this.networkBlockDurations.get(str)) == null) {
            return 0;
        }
        return list.size();
    }

    private final long getNetworkBufferingStartTimePoint(String str) {
        Long l;
        if (str == null || !this.networkBufferingStartTimePoints.containsKey(str) || (l = this.networkBufferingStartTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final boolean getNetworkBufferingStatus(String str) {
        Boolean bool;
        if (str == null || !this.networkBufferingStatus.containsKey(str) || (bool = this.networkBufferingStatus.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final long getPauseTimePoint(String str) {
        Long l;
        if (str == null || !this.pauseTimePoints.containsKey(str) || (l = this.pauseTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final long getPrepareTimePoint(String str) {
        Long l;
        if (str == null || !this.prepareTimePoints.containsKey(str) || (l = this.prepareTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final long getRenderFirstFrameTimePoint(String str) {
        Long l;
        if (str == null || !this.renderFirstFrameTimePoints.containsKey(str) || (l = this.renderFirstFrameTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final long getSeekStartTimePoint(String str) {
        Long l;
        if (str == null || !this.seekStartTimePoints.containsKey(str) || (l = this.seekStartTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final long sumOfAllDecodingBlockDurations(String str) {
        List<Long> list;
        long jLongValue = 0;
        if (str != null && this.decodingBlockDurations.containsKey(str) && (list = this.decodingBlockDurations.get(str)) != null) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
        }
        return jLongValue;
    }

    private final long sumOfAllNetworkBlockDurations(String str) {
        List<Long> list;
        long jLongValue = 0;
        if (str != null && this.networkBlockDurations.containsKey(str) && (list = this.networkBlockDurations.get(str)) != null) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
        }
        return jLongValue;
    }

    private final long sumOfAllPauseSpans(String str) {
        List<Long> list;
        long jLongValue = 0;
        if (str != null && this.pauseSpanRecords.containsKey(str) && (list = this.pauseSpanRecords.get(str)) != null) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
        }
        return jLongValue;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPlaying(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long pauseTimePoint = getPauseTimePoint(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (pauseTimePoint <= 0) {
            return;
        }
        recordPauseSpan(str, pauseTimePoint, jElapsedRealtime);
        this.pm.LJI(str);
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZLLL();
        }
    }

    public SimDtReportServiceV2(IPlayerEventReporter iPlayerEventReporter) {
        this.reporter = iPlayerEventReporter;
        this.pm = new C20098213dh();
        this.reporterConfig = new DefaultSimReporterConfig();
        this.executorService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(844));
        this.prepareTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.renderFirstFrameTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.networkBufferingStatus = new LimitSizeLinkedHashMap<>(20);
        this.networkBufferingStartTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.pauseTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.pauseSpanRecords = new LimitSizeLinkedHashMap<>(20);
        this.networkBlockDurations = new LimitSizeLinkedHashMap<>(20);
        this.fragmentNetworkBlockTypes = new LimitSizeLinkedHashMap<>(20);
        this.seekStartTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.decodingBufferingStatus = new LimitSizeLinkedHashMap<>(20);
        this.decodingBufferingStartTimePoints = new LimitSizeLinkedHashMap<>(20);
        this.decodingBlockDurations = new LimitSizeLinkedHashMap<>(20);
    }

    private final void updateNetworkBufferingStartTimePoint(String str, long j) {
        setNetworkBufferingStartTimePoint(str, j);
    }

    public void reportBufferLength(String str, long j) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJII();
        }
    }

    public void reportCdnIP(String str, String str2) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZ();
        }
    }

    private final void setDecodingBufferingStatus(String str, boolean z) {
        if (str == null) {
            return;
        }
        this.decodingBufferingStatus.put(str, Boolean.valueOf(z));
    }

    private final void setNetworkBufferingStatus(String str, boolean z) {
        if (str == null) {
            return;
        }
        this.networkBufferingStatus.put(str, Boolean.valueOf(z));
    }

    private final void stashFragmentNetworkBlockType(String str, Companion.BlockType blockType) {
        if (str != null && !this.fragmentNetworkBlockTypes.containsKey(str)) {
            this.fragmentNetworkBlockTypes.put(str, blockType);
        }
    }

    public void init(Application application, InitInfo initInfo) {
        this.pm.getClass();
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportEngineOnePlay(final String str, final JSONObject jSONObject) {
        getExecutorService().LIZ(new Runnable() { // from class: X.13c6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C20075413a1 c20075413a1LIZIZ = C20075413a1.LIZIZ();
                String str2 = str;
                JSONObject jSONObject2 = jSONObject;
                c20075413a1LIZIZ.getClass();
                C20075413a1.LIZJ(str2, jSONObject2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportSeekStart(String str, double d) {
        setSeekStartTimePoint(str, SystemClock.elapsedRealtime());
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJFF();
        }
    }

    private final void setDecodingBufferingStartTimePoint(String str, long j) {
        if (str != null && j >= 0) {
            this.decodingBufferingStartTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setNetworkBufferingStartTimePoint(String str, long j) {
        if (str != null && j >= 0) {
            this.networkBufferingStartTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setPauseTimePoint(String str, long j) {
        if (str != null && j > 0) {
            this.pauseTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setPrepareTimePoint(String str, long j) {
        if (str != null && j > 0) {
            this.prepareTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setRenderFirstFrameTimePoint(String str, long j) {
        if (str != null && j > 0) {
            this.renderFirstFrameTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setSeekStartTimePoint(String str, long j) {
        if (str != null && j >= 0) {
            this.seekStartTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final boolean checkIfBufferingComesFromSeek(String str, long j) {
        if (str != null && j > 0) {
            long seekStartTimePoint = getSeekStartTimePoint(str);
            if (seekStartTimePoint <= 0) {
                return false;
            }
            if (j >= seekStartTimePoint && j - seekStartTimePoint <= 300) {
                return true;
            }
            if (seekStartTimePoint >= j && seekStartTimePoint - j <= 300) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoOnResume(String str, VideoInfo videoInfo) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean networkBufferingStatus = getNetworkBufferingStatus(str);
        if (this.reporterConfig.getBlockReportStrategy() == ISimReporterConfig.BlockReportStrategy.STRATEGY_1) {
            updateNetworkBufferingStartTimePoint(str, 0L);
        }
        this.reporterConfig.getBlockReportStrategy();
        if (this.reporterConfig.getBlockReportStrategy() == ISimReporterConfig.BlockReportStrategy.STRATEGY_3) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (networkBufferingStatus && this.networkBufferingStartTimePoints.containsKey(str)) {
                updateNetworkBufferingStartTimePoint(str, jElapsedRealtime);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPause(String str, C20117713gq c20117713gq) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.pm.LJFF(str);
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZJ();
        }
        boolean zCheckIfHasRenderedFirstFrame = checkIfHasRenderedFirstFrame(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!zCheckIfHasRenderedFirstFrame) {
            return;
        }
        setPauseTimePoint(str, jElapsedRealtime);
        boolean networkBufferingStatus = getNetworkBufferingStatus(str);
        boolean decodingBufferingStatus = getDecodingBufferingStatus(str);
        if (networkBufferingStatus) {
            reportNetworkBlockWhenPause(str, null, jElapsedRealtime);
        }
        if (decodingBufferingStatus) {
            reportDecodingBlockWhenPause(str, null, jElapsedRealtime);
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPlayStart(final String str, final Callable<C20075513a2> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getExecutorService().LIZ(new Runnable(this) { // from class: X.13j4
            public CallbackRunnable _d_p;
            public final /* synthetic */ SimDtReportServiceV2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                C20075513a2 c20075513a2Call = callable.call();
                C20098213dh c20098213dh = this.b.pm;
                String str2 = str;
                Intrinsics.checkNotNull(c20075513a2Call);
                c20098213dh.LJIIIIZZ(str2, c20075513a2Call);
                IPlayerEventReporter iPlayerEventReporter = this.b.reporter;
                if (iPlayerEventReporter != null) {
                    iPlayerEventReporter.LJIILJJIL(c20075513a2Call);
                }
            }
        });
        setPrepareTimePoint(str, SystemClock.elapsedRealtime());
        this.pauseSpanRecords.remove(str);
        this.pauseTimePoints.remove(str);
        this.networkBlockDurations.remove(str);
        this.networkBufferingStatus.remove(str);
        this.renderFirstFrameTimePoints.remove(str);
        this.networkBufferingStartTimePoints.remove(str);
        this.decodingBlockDurations.remove(str);
        this.decodingBufferingStatus.remove(str);
        this.decodingBufferingStartTimePoints.remove(str);
        clearSeekStartTimePoint(str);
        resetNetworkBufferingStatus(str);
        clearFragmentNetworkBlockType(str);
    }

    public void reportVideoResolution(String str, int i, int i2) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJIILIIL();
        }
    }

    public SimDtReportServiceV2(IPlayerEventReporter iPlayerEventReporter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Companion.getClass();
            iPlayerEventReporter = new C20074913Zw();
        }
        this(iPlayerEventReporter);
    }

    public void reportVideoPlayFirstFinish(final String str, final Callable<C20082213b7> callable, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        getExecutorService().LIZ(new Runnable() { // from class: X.13j0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                C20082213b7 c20082213b7Call = callable.call();
                IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                if (iPlayerEventReporter != null) {
                    Intrinsics.checkNotNull(c20082213b7Call);
                    iPlayerEventReporter.LJIIL(c20082213b7Call, videoInfoLIZJ);
                }
            }
        });
    }

    public void reportVideoPlayTime(final String str, final Callable<C20082313b8> callable, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        getExecutorService().LIZ(new Runnable() { // from class: X.13j1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                C20082313b8 c20082313b8Call = callable.call();
                IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                if (iPlayerEventReporter != null) {
                    Intrinsics.checkNotNull(c20082313b8Call);
                    iPlayerEventReporter.LJ(c20082313b8Call, videoInfoLIZJ);
                }
            }
        });
    }

    private final Companion.BlockType calculateBlockType(String str, long j, long j2) {
        if (!checkBufferingTimeValidity(j, j2)) {
            return Companion.BlockType.INVALID;
        }
        long renderFirstFrameTimePoint = getRenderFirstFrameTimePoint(str);
        if (renderFirstFrameTimePoint <= 0) {
            return Companion.BlockType.INVALID;
        }
        Companion.BlockType fragmentNetworkBlockType = getFragmentNetworkBlockType(str);
        Companion.BlockType blockType = Companion.BlockType.INVALID;
        if (fragmentNetworkBlockType != blockType) {
            return fragmentNetworkBlockType;
        }
        if (checkIfBufferingComesFromSeek(str, j)) {
            return Companion.BlockType.SEEK_BLOCK;
        }
        if (1 + j <= renderFirstFrameTimePoint && renderFirstFrameTimePoint <= j2) {
            return Companion.BlockType.PRE_BLOCK;
        }
        if (renderFirstFrameTimePoint < j) {
            return Companion.BlockType.COMMON_BLOCK;
        }
        return blockType;
    }

    private final void recordDecodingBlockDuration(String str, long j, long j2) {
        List<Long> arrayList;
        if (str != null && j > 0 && j2 > 0 && j2 > j) {
            if (!this.decodingBlockDurations.containsKey(str) || (arrayList = this.decodingBlockDurations.get(str)) == null) {
                arrayList = new ArrayList<>();
                this.decodingBlockDurations.put(str, arrayList);
            }
            arrayList.add(Long.valueOf(j2 - j));
        }
    }

    private final void recordNetworkBlockDuration(String str, long j, long j2) {
        List<Long> arrayList;
        if (str != null && j > 0 && j2 > 0 && j2 > j) {
            if (!this.networkBlockDurations.containsKey(str) || (arrayList = this.networkBlockDurations.get(str)) == null) {
                arrayList = new ArrayList<>();
                this.networkBlockDurations.put(str, arrayList);
            }
            arrayList.add(Long.valueOf(j2 - j));
        }
    }

    private final void recordPauseSpan(String str, long j, long j2) {
        List<Long> arrayList;
        if (str != null && j2 > 0 && j > 0 && j2 > j) {
            if (!this.pauseSpanRecords.containsKey(str) || (arrayList = this.pauseSpanRecords.get(str)) == null) {
                arrayList = new ArrayList<>();
                this.pauseSpanRecords.put(str, arrayList);
            }
            arrayList.add(Long.valueOf(j2 - j));
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPause(String str, Callable<C20074313Zq> callable, C20117713gq c20117713gq) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.pm.LJFF(str);
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZJ();
        }
        boolean zCheckIfHasRenderedFirstFrame = checkIfHasRenderedFirstFrame(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!zCheckIfHasRenderedFirstFrame) {
            return;
        }
        setPauseTimePoint(str, jElapsedRealtime);
        boolean networkBufferingStatus = getNetworkBufferingStatus(str);
        boolean decodingBufferingStatus = getDecodingBufferingStatus(str);
        if (networkBufferingStatus) {
            reportNetworkBlockWhenPause(str, callable, jElapsedRealtime);
        }
        if (decodingBufferingStatus) {
            reportDecodingBlockWhenPause(str, callable, jElapsedRealtime);
        }
    }

    public final void reportVideoResponse(String str, int i, C20099813dx c20099813dx) {
        String str2;
        if (this.videoResponseHasReportedCount >= this.reporterConfig.getReportVideoResponseCount()) {
            return;
        }
        C20098513dk c20098513dkLIZ = this.pm.LIZ(str);
        VideoInfo videoInfoLIZJ = this.pm.LIZJ(str);
        if (!TextUtils.isEmpty(str) && videoInfoLIZJ != null) {
            if (c20098513dkLIZ != null) {
                str2 = c20098513dkLIZ.LIZ;
            } else {
                str2 = null;
            }
            c20099813dx.LIZJ = str2;
            IPlayerEventReporter iPlayerEventReporter = this.reporter;
            if (iPlayerEventReporter != null) {
                iPlayerEventReporter.LJIIIZ(i, videoInfoLIZJ, c20099813dx);
            }
            this.videoResponseHasReportedCount++;
        }
    }

    private final void reportDecodingBlockWhenPause(String str, Callable<C20074313Zq> callable, long j) {
        long decodingBufferingStartTimePoint = getDecodingBufferingStartTimePoint(str);
        Companion.BlockType blockTypeCalculateBlockType = calculateBlockType(str, decodingBufferingStartTimePoint, j);
        if (Companion.BlockType.INVALID == blockTypeCalculateBlockType) {
            return;
        }
        int iCalculateBlockTypeNum = calculateBlockTypeNum(blockTypeCalculateBlockType);
        if (decodingBufferingStartTimePoint <= 0) {
            return;
        }
        if (this.reporterConfig.isReportTotalBlock().booleanValue()) {
            reportBlock(str, callable, sumOfAllDecodingBlockDurations(str) + (j - decodingBufferingStartTimePoint), "leave", false, iCalculateBlockTypeNum);
        } else {
            reportBlock(str, callable, j - decodingBufferingStartTimePoint, "leave", false, iCalculateBlockTypeNum);
        }
    }

    private final void reportNetworkBlockWhenPause(String str, Callable<C20074313Zq> callable, long j) {
        long networkBufferingStartTimePoint = getNetworkBufferingStartTimePoint(str);
        Companion.BlockType blockTypeCalculateBlockType = calculateBlockType(str, networkBufferingStartTimePoint, j);
        if (Companion.BlockType.INVALID == blockTypeCalculateBlockType) {
            return;
        }
        stashFragmentNetworkBlockType(str, blockTypeCalculateBlockType);
        int iCalculateBlockTypeNum = calculateBlockTypeNum(blockTypeCalculateBlockType);
        if (blockTypeCalculateBlockType == Companion.BlockType.PRE_BLOCK && this.reporterConfig.isReportBlockV2().booleanValue()) {
            networkBufferingStartTimePoint = getRenderFirstFrameTimePoint(str);
        }
        if (networkBufferingStartTimePoint <= 0) {
            return;
        }
        if (this.reporterConfig.getBlockReportStrategy() == ISimReporterConfig.BlockReportStrategy.STRATEGY_1) {
            updateNetworkBufferingStartTimePoint(str, 0L);
        }
        if (this.reporterConfig.getBlockReportStrategy() == ISimReporterConfig.BlockReportStrategy.STRATEGY_2) {
            updateNetworkBufferingStartTimePoint(str, j);
        }
        if (this.reporterConfig.getBlockReportStrategy() == ISimReporterConfig.BlockReportStrategy.STRATEGY_3) {
            updateNetworkBufferingStartTimePoint(str, 0L);
        }
        if (this.reporterConfig.isReportTotalBlock().booleanValue()) {
            reportBlock(str, callable, sumOfAllNetworkBlockDurations(str) + (j - networkBufferingStartTimePoint), "leave", true, iCalculateBlockTypeNum);
        } else {
            reportBlock(str, callable, j - networkBufferingStartTimePoint, "leave", true, iCalculateBlockTypeNum);
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoBuffering(String str, boolean z, boolean z2, Callable<C20074313Zq> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            if (z2) {
                clearFragmentNetworkBlockType(str);
                setNetworkBufferingStatus(str, z2);
                setNetworkBufferingStartTimePoint(str, jElapsedRealtime);
                return;
            }
        } else if (z2) {
            setDecodingBufferingStatus(str, z2);
            setDecodingBufferingStartTimePoint(str, jElapsedRealtime);
            return;
        }
        if (z) {
            if (z2 || !getNetworkBufferingStatus(str)) {
                return;
            }
            setNetworkBufferingStatus(str, z2);
            long networkBufferingStartTimePoint = getNetworkBufferingStartTimePoint(str);
            Companion.BlockType blockTypeCalculateBlockType = calculateBlockType(str, networkBufferingStartTimePoint, jElapsedRealtime);
            if (Companion.BlockType.INVALID == blockTypeCalculateBlockType) {
                return;
            }
            int iCalculateBlockTypeNum = calculateBlockTypeNum(blockTypeCalculateBlockType);
            if (blockTypeCalculateBlockType == Companion.BlockType.PRE_BLOCK && this.reporterConfig.isReportBlockV2().booleanValue()) {
                networkBufferingStartTimePoint = getRenderFirstFrameTimePoint(str);
            }
            if (networkBufferingStartTimePoint <= 0) {
                return;
            }
            clearSeekStartTimePoint(str);
            clearFragmentNetworkBlockType(str);
            recordNetworkBlockDuration(str, networkBufferingStartTimePoint, jElapsedRealtime);
            reportBlock(str, callable, jElapsedRealtime - networkBufferingStartTimePoint, "resume", true, iCalculateBlockTypeNum);
            return;
        }
        if (z2 || !getDecodingBufferingStatus(str)) {
            return;
        }
        setDecodingBufferingStatus(str, z2);
        long decodingBufferingStartTimePoint = getDecodingBufferingStartTimePoint(str);
        Companion.BlockType blockTypeCalculateBlockType2 = calculateBlockType(str, decodingBufferingStartTimePoint, jElapsedRealtime);
        if (Companion.BlockType.INVALID == blockTypeCalculateBlockType2) {
            return;
        }
        int iCalculateBlockTypeNum2 = calculateBlockTypeNum(blockTypeCalculateBlockType2);
        if (decodingBufferingStartTimePoint <= 0) {
            return;
        }
        recordDecodingBlockDuration(str, decodingBufferingStartTimePoint, jElapsedRealtime);
        reportBlock(str, callable, jElapsedRealtime - decodingBufferingStartTimePoint, "resume", false, iCalculateBlockTypeNum2);
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportPlayFailed(final String str, final Callable<C20074413Zr> callable, final HashMap<String, Object> map, final Callable<HashMap<String, Object>> resCallable, final boolean z) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(resCallable, "resCallable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final boolean zCheckIfHasRenderedFirstFrame = checkIfHasRenderedFirstFrame(str);
        final long prepareTimePoint = getPrepareTimePoint(str);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        getExecutorService().LIZ(new Runnable() { // from class: X.13iv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                IPlayerEventReporter iPlayerEventReporter;
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                if (prepareTimePoint > 0 && !zCheckIfHasRenderedFirstFrame && z && this.a.checkIfNeed2CallResponseFunc()) {
                    HashMap<String, Object> mapCall = resCallable.call();
                    C20099813dx c20099813dx = new C20131713j6(0).LIZ;
                    c20099813dx.LIZIZ = 0;
                    c20099813dx.LIZ = 0;
                    c20099813dx.LIZ(map);
                    c20099813dx.LIZ(mapCall);
                    this.a.reportVideoResponse(str, (int) (jElapsedRealtime - prepareTimePoint), c20099813dx);
                }
                C20074413Zr c20074413ZrCall = callable.call();
                if (videoInfoLIZJ != null && c20074413ZrCall != null && (iPlayerEventReporter = this.a.reporter) != null) {
                    iPlayerEventReporter.LJI(c20074413ZrCall, videoInfoLIZJ);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportRenderFirstFrame(final String str, final Callable<C13Z5> callable, final HashMap<String, Object> map, final Callable<HashMap<String, Object>> resCallable, final boolean z) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(resCallable, "resCallable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final long prepareTimePoint = getPrepareTimePoint(str);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        setRenderFirstFrameTimePoint(str, jElapsedRealtime);
        if (prepareTimePoint <= 0) {
            return;
        }
        getExecutorService().LIZ(new Runnable() { // from class: X.13it
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                C13Z5 c13z5Call = callable.call();
                C20098213dh c20098213dh = this.a.pm;
                String str2 = str;
                Intrinsics.checkNotNull(c13z5Call);
                c20098213dh.LIZLLL(str2, c13z5Call);
                int i = (int) (jElapsedRealtime - prepareTimePoint);
                c13z5Call.LJ = i;
                IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                if (iPlayerEventReporter != null) {
                    iPlayerEventReporter.LJIIIIZZ(c13z5Call, videoInfoLIZJ);
                }
                if (z && this.a.checkIfNeed2CallResponseFunc()) {
                    HashMap<String, Object> mapCall = resCallable.call();
                    C20099813dx c20099813dx = new C20131713j6(0).LIZ;
                    c20099813dx.LIZIZ = 1;
                    c20099813dx.LIZ = 1;
                    c20099813dx.LIZ(map);
                    c20099813dx.LIZ(mapCall);
                    this.a.reportVideoResponse(str, i, c20099813dx);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoStop(final String str, final Callable<C13ZX> callable, final HashMap<String, Object> map, final Callable<HashMap<String, Object>> resCallable, final boolean z) {
        final long j;
        final long j2;
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(resCallable, "resCallable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long prepareTimePoint = getPrepareTimePoint(str);
        final boolean networkBufferingStatus = getNetworkBufferingStatus(str);
        if (prepareTimePoint <= 0) {
            return;
        }
        final boolean zCheckIfHasRenderedFirstFrame = checkIfHasRenderedFirstFrame(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long renderFirstFrameTimePoint = getRenderFirstFrameTimePoint(str);
        final long jSumOfAllPauseSpans = sumOfAllPauseSpans(str);
        final int networkBlockCount = getNetworkBlockCount(str);
        final long jSumOfAllNetworkBlockDurations = sumOfAllNetworkBlockDurations(str);
        if (zCheckIfHasRenderedFirstFrame) {
            j = jElapsedRealtime - renderFirstFrameTimePoint;
            j2 = renderFirstFrameTimePoint - prepareTimePoint;
        } else {
            j = jElapsedRealtime - prepareTimePoint;
            j2 = jElapsedRealtime - prepareTimePoint;
        }
        getExecutorService().LIZ(new Runnable() { // from class: X.13ir
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                if (!zCheckIfHasRenderedFirstFrame && z && this.a.checkIfNeed2CallResponseFunc()) {
                    HashMap<String, Object> mapCall = resCallable.call();
                    C20099813dx c20099813dx = new C20131713j6(0).LIZ;
                    c20099813dx.LIZIZ = 0;
                    c20099813dx.LIZ(mapCall);
                    c20099813dx.LIZ(map);
                    this.a.reportVideoResponse(str, (int) j2, c20099813dx);
                }
                C13ZX c13zxCall = callable.call();
                c13zxCall.LJIIJ = networkBufferingStatus;
                c13zxCall.LIZ(Long.valueOf(jSumOfAllNetworkBlockDurations), "total_net_buffer_time");
                c13zxCall.LIZ(Integer.valueOf(networkBlockCount), "total_net_buffer_count");
                if (videoInfoLIZJ != null) {
                    c13zxCall.LJ = j2;
                    long j3 = j;
                    long j4 = jSumOfAllNetworkBlockDurations;
                    long j5 = jSumOfAllPauseSpans;
                    if (j4 <= j5) {
                        j4 = j5;
                    }
                    long j6 = j3 - j4;
                    c13zxCall.LIZJ = j6;
                    if (j6 <= 0) {
                        j6 = 0;
                    }
                    c13zxCall.LIZJ = j6;
                    IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                    if (iPlayerEventReporter != null) {
                        String str2 = str;
                        Intrinsics.checkNotNull(c13zxCall);
                        iPlayerEventReporter.LJIIJ(str2, videoInfoLIZJ, c13zxCall);
                    }
                    this.a.pm.LJII(str);
                }
            }
        });
    }

    private final void reportBlock(final String str, final Callable<C20074313Zq> callable, final long j, final String str2, final boolean z, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            if (j < this.reporterConfig.getNetBufferingThreshold()) {
                return;
            }
        } else if (j <= this.reporterConfig.getCodecBufferingThreshold()) {
            return;
        }
        getExecutorService().LIZ(new Runnable() { // from class: X.13ix
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                C20074313Zq c20074313ZqLIZIZ;
                Callable<C20074313Zq> callable2 = callable;
                if (callable2 != null) {
                    c20074313ZqLIZIZ = callable2.call();
                } else {
                    c20074313ZqLIZIZ = this.pm.LIZIZ(str);
                }
                VideoInfo videoInfoLIZJ = this.pm.LIZJ(str);
                this.pm.LJ(str, c20074313ZqLIZIZ);
                if (videoInfoLIZJ != null && c20074313ZqLIZIZ != null) {
                    c20074313ZqLIZIZ.LIZLLL = i;
                    IPlayerEventReporter iPlayerEventReporter = this.reporter;
                    if (iPlayerEventReporter != null) {
                        iPlayerEventReporter.LJIILL(videoInfoLIZJ, c20074313ZqLIZIZ, j, str2, z);
                    }
                }
            }
        });
    }
}
