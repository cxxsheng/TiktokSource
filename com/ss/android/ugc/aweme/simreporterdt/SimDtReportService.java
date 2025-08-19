package com.ss.android.ugc.aweme.simreporterdt;

import X.C13Z5;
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
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.InitInfo;
import com.ss.android.ugc.aweme.simreporter.api.DefaultSimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.aweme.simreporterdt.SimDtReportService;
import com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimDtReportService implements IPlayerEventReportService {
    public final Lazy executorService$delegate;
    public boolean isDecodeBuffering;
    public final LinkedHashMap<String, List<Long>> mBufferingTimeRecords;
    public final LinkedHashMap<String, List<Long>> mPausedTimeRecords;
    public final LinkedHashMap<String, Long> mSeekStartTimePoints;
    public final LinkedHashMap<String, Long> mVideoBufferingStartTimeMap;
    public final LinkedHashMap<String, Boolean> mVideoFirstBufferingCrossFirstFrame;
    public final LinkedHashMap<String, Long> mVideoFirstFrameTimeMap;
    public final LinkedHashMap<String, Boolean> mVideoHasRendered;
    public final LinkedHashMap<String, Boolean> mVideoIsNetworkBuffering;
    public final LinkedHashMap<String, Long> mVideoPausedTimeMap;
    public final LinkedHashMap<String, String> mVideoPendingRenderMap;
    public final LinkedHashMap<String, Long> mVideoPrepareTimeMap;
    public C20098213dh pm;
    public IPlayerEventReporter reporter;
    public ISimReporterConfig reporterConfig;
    public int totalDecodeBufferCount;
    public long totalDecodeBufferTime;
    public int totalNetBufferCount;
    public final int triggerBufferingThreshold;
    public long videoDecodeBufferingStartTime;
    public int videoResponseHasReportedCount;

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportEngineOnePlay(String str, JSONObject jSONObject) {
    }

    public final int getVideoResponseHasReportedCount() {
        return this.videoResponseHasReportedCount;
    }

    public SimDtReportService() {
        this(new C20074913Zw());
    }

    private final C19897212mN getExecutorService() {
        return (C19897212mN) this.executorService$delegate.getValue();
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

    public final void setVideoResponseHasReportedCount(int i) {
        this.videoResponseHasReportedCount = i;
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

    private final void clearSeekStartTimePoint(String str) {
        if (str == null) {
            return;
        }
        this.mSeekStartTimePoints.remove(str);
    }

    private final long getSeekStartTimePoint(String str) {
        Long l;
        if (str == null || !this.mSeekStartTimePoints.containsKey(str) || (l = this.mSeekStartTimePoints.get(str)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    private final long getVideoBufferingStartTime(String str) {
        Long l;
        if (TextUtils.isEmpty(str) || !this.mVideoBufferingStartTimeMap.containsKey(str) || (l = this.mVideoBufferingStartTimeMap.get(str)) == null) {
            return -1L;
        }
        return l.longValue();
    }

    private final boolean getVideoFirstBufferingCrossFirstFrame(String str) {
        Boolean bool;
        if (TextUtils.isEmpty(str) || !this.mVideoFirstBufferingCrossFirstFrame.containsKey(str) || (bool = this.mVideoFirstBufferingCrossFirstFrame.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final long getVideoFirstFrameTime(String str) {
        Long l;
        if (TextUtils.isEmpty(str) || !this.mVideoFirstFrameTimeMap.containsKey(str) || (l = this.mVideoFirstFrameTimeMap.get(str)) == null) {
            return -1L;
        }
        return l.longValue();
    }

    private final boolean getVideoRenderedStatus(String str) {
        Boolean bool;
        if (TextUtils.isEmpty(str) || !this.mVideoHasRendered.containsKey(str) || (bool = this.mVideoHasRendered.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final boolean isNetworkBuffering(String str) {
        Boolean bool;
        if (TextUtils.isEmpty(str) || !this.mVideoIsNetworkBuffering.containsKey(str) || (bool = this.mVideoIsNetworkBuffering.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public SimDtReportService(IPlayerEventReporter iPlayerEventReporter) {
        this.reporter = iPlayerEventReporter;
        this.pm = new C20098213dh();
        this.executorService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(843));
        this.reporterConfig = new DefaultSimReporterConfig();
        this.triggerBufferingThreshold = 300;
        this.mVideoFirstBufferingCrossFirstFrame = new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoFirstBufferingCrossFirstFrame$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Boolean>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Boolean>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Boolean> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Boolean> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Boolean bool) {
                return super.containsValue((Object) bool);
            }

            public /* bridge */ Boolean get(String str) {
                return (Boolean) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                return containsValue((Boolean) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Boolean remove(String str) {
                return (Boolean) super.remove((Object) str);
            }

            public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
                return (Boolean) super.getOrDefault((Object) str, (String) bool);
            }

            public /* bridge */ boolean remove(String str, Boolean bool) {
                return super.remove((Object) str, (Object) bool);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Boolean) obj2);
            }

            public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
                if (!(obj instanceof String)) {
                    return bool;
                }
                return getOrDefault((String) obj, bool);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
                    return false;
                }
                return remove((String) obj, (Boolean) obj2);
            }
        };
        this.mVideoHasRendered = new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoHasRendered$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Boolean>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Boolean>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Boolean> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Boolean> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Boolean bool) {
                return super.containsValue((Object) bool);
            }

            public /* bridge */ Boolean get(String str) {
                return (Boolean) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                return containsValue((Boolean) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Boolean remove(String str) {
                return (Boolean) super.remove((Object) str);
            }

            public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
                return (Boolean) super.getOrDefault((Object) str, (String) bool);
            }

            public /* bridge */ boolean remove(String str, Boolean bool) {
                return super.remove((Object) str, (Object) bool);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Boolean) obj2);
            }

            public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
                if (!(obj instanceof String)) {
                    return bool;
                }
                return getOrDefault((String) obj, bool);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
                    return false;
                }
                return remove((String) obj, (Boolean) obj2);
            }
        };
        this.mVideoIsNetworkBuffering = new LinkedHashMap<String, Boolean>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoIsNetworkBuffering$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Boolean>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Boolean>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Boolean> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Boolean> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Boolean bool) {
                return super.containsValue((Object) bool);
            }

            public /* bridge */ Boolean get(String str) {
                return (Boolean) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                return containsValue((Boolean) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Boolean remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Boolean remove(String str) {
                return (Boolean) super.remove((Object) str);
            }

            public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
                return (Boolean) super.getOrDefault((Object) str, (String) bool);
            }

            public /* bridge */ boolean remove(String str, Boolean bool) {
                return super.remove((Object) str, (Object) bool);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Boolean) obj2);
            }

            public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
                if (!(obj instanceof String)) {
                    return bool;
                }
                return getOrDefault((String) obj, bool);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
                    return false;
                }
                return remove((String) obj, (Boolean) obj2);
            }
        };
        this.mVideoPendingRenderMap = new LinkedHashMap<String, String>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoPendingRenderMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<String> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            public /* bridge */ String get(String str) {
                return (String) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsValue((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ String remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ String remove(String str) {
                return (String) super.remove((Object) str);
            }

            public /* bridge */ String getOrDefault(String str, String str2) {
                return (String) super.getOrDefault((Object) str, str2);
            }

            public /* bridge */ boolean remove(String str, String str2) {
                return super.remove((Object) str, (Object) str2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (String) obj2);
            }

            public final /* bridge */ String getOrDefault(Object obj, String str) {
                if (!(obj instanceof String)) {
                    return str;
                }
                return getOrDefault((String) obj, str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    return false;
                }
                return remove((String) obj, (String) obj2);
            }
        };
        this.mVideoPrepareTimeMap = new LinkedHashMap<String, Long>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoPrepareTimeMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Long> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Long)) {
                    return false;
                }
                return containsValue((Long) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 10) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Long) obj2);
            }

            public final /* bridge */ Long getOrDefault(Object obj, Long l) {
                if (!(obj instanceof String)) {
                    return l;
                }
                return getOrDefault((String) obj, l);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Long)) {
                    return false;
                }
                return remove((String) obj, (Long) obj2);
            }
        };
        this.mVideoFirstFrameTimeMap = new LinkedHashMap<String, Long>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoFirstFrameTimeMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Long> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Long)) {
                    return false;
                }
                return containsValue((Long) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 10) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Long) obj2);
            }

            public final /* bridge */ Long getOrDefault(Object obj, Long l) {
                if (!(obj instanceof String)) {
                    return l;
                }
                return getOrDefault((String) obj, l);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Long)) {
                    return false;
                }
                return remove((String) obj, (Long) obj2);
            }
        };
        this.mVideoPausedTimeMap = new LinkedHashMap<String, Long>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoPausedTimeMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Long> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Long)) {
                    return false;
                }
                return containsValue((Long) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 10) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Long) obj2);
            }

            public final /* bridge */ Long getOrDefault(Object obj, Long l) {
                if (!(obj instanceof String)) {
                    return l;
                }
                return getOrDefault((String) obj, l);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Long)) {
                    return false;
                }
                return remove((String) obj, (Long) obj2);
            }
        };
        this.mVideoBufferingStartTimeMap = new LinkedHashMap<String, Long>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mVideoBufferingStartTimeMap$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Long> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Long)) {
                    return false;
                }
                return containsValue((Long) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 10) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Long) obj2);
            }

            public final /* bridge */ Long getOrDefault(Object obj, Long l) {
                if (!(obj instanceof String)) {
                    return l;
                }
                return getOrDefault((String) obj, l);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Long)) {
                    return false;
                }
                return remove((String) obj, (Long) obj2);
            }
        };
        this.mPausedTimeRecords = new LinkedHashMap<String, List<Long>>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mPausedTimeRecords$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, List<Long>>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, List<Long>>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<List<Long>> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<List<Long>> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(List<Long> list) {
                return super.containsValue((Object) list);
            }

            public /* bridge */ List<Long> get(String str) {
                return (List) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!TypeIntrinsics.isMutableList(obj)) {
                    return false;
                }
                return containsValue((List<Long>) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<Long> remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, List<Long>> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<Long> get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ List<Long> remove(String str) {
                return (List) super.remove((Object) str);
            }

            public /* bridge */ List<Long> getOrDefault(String str, List<Long> list) {
                return (List) super.getOrDefault((Object) str, (String) list);
            }

            public /* bridge */ boolean remove(String str, List<Long> list) {
                return super.remove((Object) str, (Object) list);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (List<Long>) obj2);
            }

            public final /* bridge */ List getOrDefault(Object obj, List list) {
                if (!(obj instanceof String)) {
                    return list;
                }
                return getOrDefault((String) obj, (List<Long>) list);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !TypeIntrinsics.isMutableList(obj2)) {
                    return false;
                }
                return remove((String) obj, (List<Long>) obj2);
            }
        };
        this.mBufferingTimeRecords = new LinkedHashMap<String, List<Long>>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mBufferingTimeRecords$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, List<Long>>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, List<Long>>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<List<Long>> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<List<Long>> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(List<Long> list) {
                return super.containsValue((Object) list);
            }

            public /* bridge */ List<Long> get(String str) {
                return (List) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!TypeIntrinsics.isMutableList(obj)) {
                    return false;
                }
                return containsValue((List<Long>) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<Long> remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, List<Long>> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 5) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<Long> get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ List<Long> remove(String str) {
                return (List) super.remove((Object) str);
            }

            public /* bridge */ List<Long> getOrDefault(String str, List<Long> list) {
                return (List) super.getOrDefault((Object) str, (String) list);
            }

            public /* bridge */ boolean remove(String str, List<Long> list) {
                return super.remove((Object) str, (Object) list);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (List<Long>) obj2);
            }

            public final /* bridge */ List getOrDefault(Object obj, List list) {
                if (!(obj instanceof String)) {
                    return list;
                }
                return getOrDefault((String) obj, (List<Long>) list);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !TypeIntrinsics.isMutableList(obj2)) {
                    return false;
                }
                return remove((String) obj, (List<Long>) obj2);
            }
        };
        this.mSeekStartTimePoints = new LinkedHashMap<String, Long>() { // from class: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService$mSeekStartTimePoints$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Long> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Long> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Long l) {
                return super.containsValue((Object) l);
            }

            public /* bridge */ Long get(String str) {
                return (Long) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Long)) {
                    return false;
                }
                return containsValue((Long) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Long remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > 10) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Long remove(String str) {
                return (Long) super.remove((Object) str);
            }

            public /* bridge */ Long getOrDefault(String str, Long l) {
                return (Long) super.getOrDefault((Object) str, (String) l);
            }

            public /* bridge */ boolean remove(String str, Long l) {
                return super.remove((Object) str, (Object) l);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Long) obj2);
            }

            public final /* bridge */ Long getOrDefault(Object obj, Long l) {
                if (!(obj instanceof String)) {
                    return l;
                }
                return getOrDefault((String) obj, l);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Long)) {
                    return false;
                }
                return remove((String) obj, (Long) obj2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPlaying(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap<String, Long> linkedHashMap = this.mVideoPausedTimeMap;
        Intrinsics.checkNotNull(str);
        Long l = linkedHashMap.get(str);
        if (l != null && l.longValue() >= 0) {
            if (jElapsedRealtime > l.longValue()) {
                long jLongValue = jElapsedRealtime - l.longValue();
                if (!TextUtils.isEmpty(str)) {
                    List<Long> arrayList = this.mPausedTimeRecords.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(Long.valueOf(jLongValue));
                    this.mPausedTimeRecords.put(str, arrayList);
                }
            }
            this.pm.LJI(str);
            IPlayerEventReporter iPlayerEventReporter = this.reporter;
            if (iPlayerEventReporter != null) {
                iPlayerEventReporter.LIZLLL();
            }
        }
    }

    private final void updateVideoBufferingStartTime(String str, long j) {
        setVideoBufferingStartTime(str, Long.valueOf(j));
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

    public void init(Application application, InitInfo initInfo) {
        this.pm.getClass();
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportSeekStart(String str, double d) {
        setSeekStartTimePoint(str, SystemClock.elapsedRealtime());
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJFF();
        }
    }

    private final void setNetworkBufferingState(String str, Boolean bool) {
        if (!TextUtils.isEmpty(str) && bool != null) {
            LinkedHashMap<String, Boolean> linkedHashMap = this.mVideoIsNetworkBuffering;
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(str, bool);
        }
    }

    private final void setSeekStartTimePoint(String str, long j) {
        if (str != null && j >= 0) {
            this.mSeekStartTimePoints.put(str, Long.valueOf(j));
        }
    }

    private final void setVideoBufferingStartTime(String str, Long l) {
        if (!TextUtils.isEmpty(str) && l != null && l.longValue() >= 0) {
            LinkedHashMap<String, Long> linkedHashMap = this.mVideoBufferingStartTimeMap;
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(str, l);
        }
    }

    private final boolean checkIfBufferingComesFromSeek(String str, long j) {
        if (str != null && j > 0) {
            long seekStartTimePoint = getSeekStartTimePoint(str);
            if (seekStartTimePoint <= 0) {
                return false;
            }
            if (j >= seekStartTimePoint && j - seekStartTimePoint <= this.triggerBufferingThreshold) {
                return true;
            }
            if (seekStartTimePoint >= j && seekStartTimePoint - j <= this.triggerBufferingThreshold) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoOnResume(String str, VideoInfo videoInfo) {
        Boolean bool;
        if (!TextUtils.isEmpty(str) && (bool = this.mVideoIsNetworkBuffering.get(str)) != null && bool.booleanValue() && this.mVideoBufferingStartTimeMap.containsKey(str)) {
            LinkedHashMap<String, Long> linkedHashMap = this.mVideoBufferingStartTimeMap;
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPlayStart(final String str, final Callable<C20075513a2> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getExecutorService().LIZ(new Runnable(this) { // from class: X.13j3
            public CallbackRunnable _d_p;
            public final /* synthetic */ SimDtReportService b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                C20075513a2 c20075513a2Call = callable.call();
                Intrinsics.checkNotNullExpressionValue(c20075513a2Call, "call(...)");
                C20075513a2 c20075513a2 = c20075513a2Call;
                this.b.pm.LJIIIIZZ(str, c20075513a2);
                IPlayerEventReporter iPlayerEventReporter = this.b.reporter;
                if (iPlayerEventReporter != null) {
                    iPlayerEventReporter.LJIILJJIL(c20075513a2);
                }
            }
        });
        LinkedHashMap<String, Long> linkedHashMap = this.mVideoPrepareTimeMap;
        Intrinsics.checkNotNull(str);
        linkedHashMap.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        this.mVideoPendingRenderMap.put(str, str);
        this.mVideoBufferingStartTimeMap.remove(str);
        this.mVideoIsNetworkBuffering.remove(str);
        this.mVideoFirstBufferingCrossFirstFrame.remove(str);
        this.mBufferingTimeRecords.remove(str);
        this.mVideoPausedTimeMap.remove(str);
        this.mVideoHasRendered.remove(str);
        this.mVideoFirstFrameTimeMap.remove(str);
        this.mPausedTimeRecords.remove(str);
        clearSeekStartTimePoint(str);
        this.isDecodeBuffering = false;
        this.videoDecodeBufferingStartTime = 0L;
        this.totalNetBufferCount = 0;
        this.totalDecodeBufferCount++;
        this.totalDecodeBufferTime = 0L;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPause(String str, C20117713gq c20117713gq) {
        long jLongValue;
        Boolean bool;
        int i;
        List<Long> list;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SimDtReportService simDtReportService = this;
        simDtReportService.pm.LJFF(str2);
        IPlayerEventReporter iPlayerEventReporter = simDtReportService.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZJ();
        }
        Long l = simDtReportService.mVideoFirstFrameTimeMap.get(str2);
        if (l != null && l.longValue() > 0 && jElapsedRealtime > l.longValue()) {
            Long lValueOf = Long.valueOf(jElapsedRealtime);
            LinkedHashMap<String, Long> linkedHashMap = simDtReportService.mVideoPausedTimeMap;
            Intrinsics.checkNotNull(str2);
            linkedHashMap.put(str2, lValueOf);
        }
        if (simDtReportService.mBufferingTimeRecords.containsKey(str2) && (list = simDtReportService.mBufferingTimeRecords.get(str2)) != null) {
            Iterator<Long> it = list.iterator();
            jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
        } else {
            jLongValue = 0;
        }
        Long l2 = simDtReportService.mVideoBufferingStartTimeMap.get(str2);
        if ((l2 == null || l2.longValue() <= 0) && (bool = simDtReportService.mVideoFirstBufferingCrossFirstFrame.get(str2)) != null && bool.booleanValue() && simDtReportService.reporterConfig.isReportBlockV2().booleanValue() && simDtReportService.mVideoFirstFrameTimeMap.get(str2) != null) {
            Long l3 = simDtReportService.mVideoFirstFrameTimeMap.get(str2);
            Intrinsics.checkNotNull(l3);
            l2 = l3;
            i = 1;
        } else {
            i = 0;
        }
        LinkedHashMap<String, Boolean> linkedHashMap2 = simDtReportService.mVideoIsNetworkBuffering;
        Intrinsics.checkNotNull(str2);
        Boolean bool2 = linkedHashMap2.get(str2);
        if ((bool2 != null && bool2.booleanValue()) || simDtReportService.isDecodeBuffering) {
            if (l2 != null && l2.longValue() > 0) {
                jLongValue = jElapsedRealtime - l2.longValue();
            }
            long j = simDtReportService.videoDecodeBufferingStartTime;
            if (j != 0) {
                simDtReportService.totalDecodeBufferTime = jElapsedRealtime - j;
            }
        }
        Boolean boolIsReportTotalBlock = simDtReportService.reporterConfig.isReportTotalBlock();
        if (simDtReportService.totalNetBufferCount > 0 && jLongValue > 0 && boolIsReportTotalBlock.booleanValue()) {
            simDtReportService.reportBlock(str2, jLongValue, "leave", true, i);
        }
        if (simDtReportService.totalDecodeBufferCount > 0 && simDtReportService.totalDecodeBufferTime > 0 && boolIsReportTotalBlock.booleanValue()) {
            long j2 = simDtReportService.totalDecodeBufferTime;
            simDtReportService = simDtReportService;
            str2 = str2;
            i = i;
            simDtReportService.reportBlock(str2, j2, "leave", false, i);
        }
        if (!boolIsReportTotalBlock.booleanValue()) {
            if (bool2 != null && bool2.booleanValue() && l2 != null && l2.longValue() >= 0) {
                if (simDtReportService.checkIfBufferingComesFromSeek(str2, l2.longValue())) {
                    i = 2;
                }
                simDtReportService.clearSeekStartTimePoint(str2);
                simDtReportService.reportBlock(str2, jElapsedRealtime - l2.longValue(), "leave", true, i);
                simDtReportService.mVideoBufferingStartTimeMap.put(str2, Long.valueOf(jElapsedRealtime));
            }
            if (simDtReportService.isDecodeBuffering) {
                long j3 = simDtReportService.videoDecodeBufferingStartTime;
                if (j3 > 0) {
                    simDtReportService.reportBlock(str2, jElapsedRealtime - j3, "leave", false, i);
                }
            }
        }
        simDtReportService.videoDecodeBufferingStartTime = 0L;
        simDtReportService.totalNetBufferCount = 0;
        simDtReportService.totalDecodeBufferCount = 0;
        simDtReportService.totalDecodeBufferTime = 0L;
    }

    public void reportVideoResolution(String str, int i, int i2) {
        IPlayerEventReporter iPlayerEventReporter = this.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LJIILIIL();
        }
    }

    public void reportVideoPlayFirstFinish(final String str, final Callable<C20082213b7> callable, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        getExecutorService().LIZ(new Runnable() { // from class: X.13iy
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
        getExecutorService().LIZ(new Runnable() { // from class: X.13iz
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

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoPause(String str, Callable<C20074313Zq> callable, C20117713gq c20117713gq) {
        List<Long> list;
        long jLongValue;
        int i;
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SimDtReportService simDtReportService = this;
        simDtReportService.pm.LJFF(str);
        IPlayerEventReporter iPlayerEventReporter = simDtReportService.reporter;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZJ();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long videoFirstFrameTime = simDtReportService.getVideoFirstFrameTime(str);
        int i2 = 0;
        if (1 <= videoFirstFrameTime && videoFirstFrameTime < jElapsedRealtime) {
            Long lValueOf = Long.valueOf(jElapsedRealtime);
            LinkedHashMap<String, Long> linkedHashMap = simDtReportService.mVideoPausedTimeMap;
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(str, lValueOf);
        }
        if (simDtReportService.mBufferingTimeRecords.containsKey(str)) {
            list = simDtReportService.mBufferingTimeRecords.get(str);
        } else {
            list = null;
        }
        if (list != null) {
            Iterator<Long> it = list.iterator();
            jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
        } else {
            jLongValue = 0;
        }
        long videoBufferingStartTime = simDtReportService.getVideoBufferingStartTime(str);
        if (videoBufferingStartTime <= 0 && simDtReportService.getVideoFirstBufferingCrossFirstFrame(str) && simDtReportService.reporterConfig.isReportBlockV2().booleanValue() && videoFirstFrameTime > 0) {
            i = 1;
        } else {
            videoFirstFrameTime = videoBufferingStartTime;
            i = 0;
        }
        boolean zIsNetworkBuffering = simDtReportService.isNetworkBuffering(str);
        if (zIsNetworkBuffering || simDtReportService.isDecodeBuffering) {
            if (videoFirstFrameTime > 0) {
                jLongValue = jElapsedRealtime - videoFirstFrameTime;
            }
            long j = simDtReportService.videoDecodeBufferingStartTime;
            if (j != 0) {
                simDtReportService.totalDecodeBufferTime = jElapsedRealtime - j;
            }
        }
        if (simDtReportService.reporterConfig.isReportTotalBlock().booleanValue()) {
            if (simDtReportService.totalNetBufferCount > 0 && jLongValue > 0) {
                simDtReportService.reportBlock(str, callable, jLongValue, "leave", true, i);
            }
            if (simDtReportService.totalDecodeBufferCount > 0) {
                long j2 = simDtReportService.totalDecodeBufferTime;
                if (j2 > 0) {
                    i2 = 0;
                    simDtReportService.reportBlock(str, callable, j2, "leave", false, i);
                }
            }
        } else {
            if (zIsNetworkBuffering && videoFirstFrameTime >= 0) {
                if (simDtReportService.checkIfBufferingComesFromSeek(str, videoFirstFrameTime)) {
                    i = 2;
                }
                simDtReportService.clearSeekStartTimePoint(str);
                simDtReportService.reportBlock(str, callable, jElapsedRealtime - videoFirstFrameTime, "leave", true, i);
                simDtReportService.setNetworkBufferingState(str, Boolean.FALSE);
                simDtReportService.updateVideoBufferingStartTime(str, jElapsedRealtime);
                simDtReportService.updateVideoBufferingStartTime(str, 0L);
            }
            if (simDtReportService.isDecodeBuffering) {
                long j3 = simDtReportService.videoDecodeBufferingStartTime;
                if (j3 > 0) {
                    simDtReportService = simDtReportService;
                    simDtReportService.reportBlock(str, callable, jElapsedRealtime - j3, "leave", false, i);
                }
            }
        }
        simDtReportService.videoDecodeBufferingStartTime = 0L;
        simDtReportService.totalNetBufferCount = i2;
        simDtReportService.totalDecodeBufferCount = i2;
        simDtReportService.totalDecodeBufferTime = 0L;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportVideoBuffering(String str, boolean z, boolean z2, Callable<C20074313Zq> callable) {
        boolean z3;
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap<String, Boolean> linkedHashMap = this.mVideoHasRendered;
        Intrinsics.checkNotNull(str);
        Boolean bool = linkedHashMap.get(str);
        int i = 0;
        if (z && z2) {
            LinkedHashMap<String, Boolean> linkedHashMap2 = this.mVideoFirstBufferingCrossFirstFrame;
            if (bool != null && bool.booleanValue()) {
                z3 = false;
            } else {
                z3 = true;
            }
            linkedHashMap2.put(str, Boolean.valueOf(z3));
        }
        if (bool != null && bool.booleanValue()) {
            if (z) {
                if (z2) {
                    Boolean bool2 = this.mVideoIsNetworkBuffering.get(str);
                    if (bool2 == null || !bool2.booleanValue()) {
                        this.mVideoBufferingStartTimeMap.put(str, Long.valueOf(jElapsedRealtime));
                        this.mVideoIsNetworkBuffering.put(str, Boolean.TRUE);
                        this.totalNetBufferCount++;
                    }
                    reportBlock(str, true, callable, -1L, "", true, 0);
                    return;
                }
                Long l = this.mVideoBufferingStartTimeMap.get(str);
                if (l == null || l.longValue() <= 0) {
                    Boolean bool3 = this.mVideoFirstBufferingCrossFirstFrame.get(str);
                    if (bool3 != null && bool3.booleanValue() && this.reporterConfig.isReportBlockV2().booleanValue() && this.mVideoFirstFrameTimeMap.get(str) != null) {
                        Long l2 = this.mVideoFirstFrameTimeMap.get(str);
                        Intrinsics.checkNotNull(l2);
                        l = l2;
                        i = 1;
                    }
                    if (l == null) {
                        return;
                    }
                }
                if (l.longValue() > 0) {
                    this.mVideoIsNetworkBuffering.put(str, Boolean.FALSE);
                    if (jElapsedRealtime <= l.longValue()) {
                        return;
                    }
                    long jLongValue = jElapsedRealtime - l.longValue();
                    List<Long> arrayList = this.mBufferingTimeRecords.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(Long.valueOf(jLongValue));
                    this.mBufferingTimeRecords.put(str, arrayList);
                    if (checkIfBufferingComesFromSeek(str, l.longValue())) {
                        i = 2;
                    }
                    clearSeekStartTimePoint(str);
                    reportBlock(str, false, callable, jLongValue, "resume", true, i);
                    return;
                }
                return;
            }
            this.isDecodeBuffering = z2;
            if (z2) {
                this.videoDecodeBufferingStartTime = jElapsedRealtime;
                this.totalDecodeBufferCount++;
                reportBlock(str, true, callable, -1L, "", false, 0);
                return;
            }
            long j = this.videoDecodeBufferingStartTime;
            if (j == 0) {
                return;
            }
            long j2 = jElapsedRealtime - j;
            this.totalDecodeBufferTime += j2;
            this.videoDecodeBufferingStartTime = 0L;
            reportBlock(str, false, callable, j2, "resume", false, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    public void reportPlayFailed(final String str, final Callable<C20074413Zr> callable, final HashMap<String, Object> map, final Callable<HashMap<String, Object>> resCallable, final boolean z) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(resCallable, "resCallable");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Long l = this.mVideoPrepareTimeMap.get(str);
        final boolean zContainsKey = this.mVideoPendingRenderMap.containsKey(str);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        getExecutorService().LIZ(new Runnable() { // from class: X.13iu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                IPlayerEventReporter iPlayerEventReporter;
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                Long l2 = l;
                if (l2 != null && l2.longValue() > 0 && zContainsKey && z) {
                    long jLongValue = jElapsedRealtime - l.longValue();
                    HashMap<String, Object> mapCall = resCallable.call();
                    C20099813dx c20099813dx = new C20131713j6(0).LIZ;
                    c20099813dx.LIZIZ = 0;
                    c20099813dx.LIZ(map);
                    c20099813dx.LIZ(mapCall);
                    c20099813dx.LIZ = 0;
                    this.a.reportVideoResponse(str, (int) jLongValue, c20099813dx);
                }
                C20074413Zr c20074413ZrCall = callable.call();
                if (videoInfoLIZJ != null && c20074413ZrCall != null && (iPlayerEventReporter = this.a.reporter) != null) {
                    iPlayerEventReporter.LJI(c20074413ZrCall, videoInfoLIZJ);
                }
            }
        });
    }

    private final void reportBlock(final String str, final long j, final String str2, final boolean z, final int i) {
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
        getExecutorService().LIZ(new Runnable() { // from class: X.13j5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20074313Zq c20074313ZqLIZIZ = this.a.pm.LIZIZ(str);
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                if (videoInfoLIZJ != null && c20074313ZqLIZIZ != null) {
                    c20074313ZqLIZIZ.LIZLLL = i;
                    IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                    if (iPlayerEventReporter != null) {
                        iPlayerEventReporter.LJIILL(videoInfoLIZJ, c20074313ZqLIZIZ, j, str2, z);
                    }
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
        TypeIntrinsics.asMutableMap(this.mVideoPendingRenderMap).remove(str);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        LinkedHashMap<String, Long> linkedHashMap = this.mVideoFirstFrameTimeMap;
        Intrinsics.checkNotNull(str);
        linkedHashMap.put(str, lValueOf);
        this.mVideoHasRendered.put(str, Boolean.TRUE);
        final Long l = this.mVideoPrepareTimeMap.get(str);
        if (l != null && l.longValue() > 0) {
            getExecutorService().LIZ(new Runnable() { // from class: X.13is
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                    C13Z5 c13z5Call = callable.call();
                    Intrinsics.checkNotNullExpressionValue(c13z5Call, "call(...)");
                    C13Z5 c13z5 = c13z5Call;
                    this.a.pm.LIZLLL(str, c13z5);
                    c13z5.LJ = (int) (jElapsedRealtime - l.longValue());
                    IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                    if (iPlayerEventReporter != null) {
                        iPlayerEventReporter.LJIIIIZZ(c13z5, videoInfoLIZJ);
                    }
                    if (z) {
                        long jLongValue = jElapsedRealtime - l.longValue();
                        HashMap<String, Object> mapCall = resCallable.call();
                        C20099813dx c20099813dx = new C20131713j6(0).LIZ;
                        c20099813dx.LIZIZ = 1;
                        c20099813dx.LIZ(map);
                        c20099813dx.LIZ(mapCall);
                        c20099813dx.LIZ = 1;
                        this.a.reportVideoResponse(str, (int) jLongValue, c20099813dx);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0151  */
    @Override // com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void reportVideoStop(final java.lang.String r28, final java.util.concurrent.Callable<X.C13ZX> r29, final java.util.HashMap<java.lang.String, java.lang.Object> r30, final java.util.concurrent.Callable<java.util.HashMap<java.lang.String, java.lang.Object>> r31, final boolean r32) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.simreporterdt.SimDtReportService.reportVideoStop(java.lang.String, java.util.concurrent.Callable, java.util.HashMap, java.util.concurrent.Callable, boolean):void");
    }

    private final void reportBlock(final String str, final Callable<C20074313Zq> callable, final long j, final String str2, final boolean z, final int i) {
        if (!TextUtils.isEmpty(str) && callable != null) {
            if (z) {
                if (j < this.reporterConfig.getNetBufferingThreshold()) {
                    return;
                }
            } else if (j <= this.reporterConfig.getCodecBufferingThreshold()) {
                return;
            }
            getExecutorService().LIZ(new Runnable() { // from class: X.13j2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    C20074313Zq c20074313ZqCall = callable.call();
                    VideoInfo videoInfoLIZJ = this.pm.LIZJ(str);
                    if (videoInfoLIZJ != null && c20074313ZqCall != null) {
                        c20074313ZqCall.LIZLLL = i;
                        IPlayerEventReporter iPlayerEventReporter = this.reporter;
                        if (iPlayerEventReporter != null) {
                            iPlayerEventReporter.LJIILL(videoInfoLIZJ, c20074313ZqCall, j, str2, z);
                        }
                    }
                }
            });
        }
    }

    private final void reportBlock(final String str, final boolean z, final Callable<C20074313Zq> callable, final long j, final String str2, final boolean z2, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z2) {
            if (j < this.reporterConfig.getNetBufferingThreshold()) {
                return;
            }
        } else if (j <= this.reporterConfig.getCodecBufferingThreshold()) {
            return;
        }
        getExecutorService().LIZ(new Runnable() { // from class: X.13iw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                VideoInfo videoInfoLIZJ = this.a.pm.LIZJ(str);
                C20074313Zq c20074313ZqCall = callable.call();
                this.a.pm.LJ(str, c20074313ZqCall);
                if (!z && videoInfoLIZJ != null) {
                    if (c20074313ZqCall != null) {
                        c20074313ZqCall.LIZLLL = i;
                    }
                    IPlayerEventReporter iPlayerEventReporter = this.a.reporter;
                    if (iPlayerEventReporter != null) {
                        Intrinsics.checkNotNull(c20074313ZqCall);
                        iPlayerEventReporter.LJIILL(videoInfoLIZJ, c20074313ZqCall, j, str2, z2);
                    }
                }
            }
        });
    }
}
