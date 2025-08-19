package com.ss.android.ugc.aweme.simreporter.service;

import X.C13UH;
import X.C13Z5;
import X.C13ZX;
import X.C20074313Zq;
import X.C20074413Zr;
import X.C20075513a2;
import X.C20117713gq;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IPlayerEventReportService {
    public static final C13UH LIZ = C13UH.LIZ;

    void initConfig(ISimReporterConfig iSimReporterConfig);

    void reportEngineOnePlay(String str, JSONObject jSONObject);

    void reportPlayFailed(String str, Callable<C20074413Zr> callable, HashMap<String, Object> map, Callable<HashMap<String, Object>> callable2, boolean z);

    void reportRenderFirstFrame(String str, Callable<C13Z5> callable, HashMap<String, Object> map, Callable<HashMap<String, Object>> callable2, boolean z);

    void reportSeekEnd(String str);

    void reportSeekStart(String str, double d);

    void reportVideoBuffering(String str, boolean z, boolean z2, Callable<C20074313Zq> callable);

    void reportVideoOnResume(String str, VideoInfo videoInfo);

    void reportVideoPause(String str, C20117713gq c20117713gq);

    void reportVideoPause(String str, Callable<C20074313Zq> callable, C20117713gq c20117713gq);

    void reportVideoPlayStart(String str, Callable<C20075513a2> callable);

    void reportVideoPlaying(String str);

    void reportVideoStop(String str, Callable<C13ZX> callable, HashMap<String, Object> map, Callable<HashMap<String, Object>> callable2, boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ReporterType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReporterType[] $VALUES;
        public static final ReporterType DT;
        public static final ReporterType DT_AND_CONVIA;

        public static EnumEntries<ReporterType> getEntries() {
            return $ENTRIES;
        }

        public static ReporterType[] values() {
            return (ReporterType[]) $VALUES.clone();
        }

        static {
            ReporterType reporterType = new ReporterType("DT", 0);
            DT = reporterType;
            ReporterType reporterType2 = new ReporterType("DT_AND_CONVIA", 1);
            DT_AND_CONVIA = reporterType2;
            ReporterType[] reporterTypeArr = {reporterType, reporterType2};
            $VALUES = reporterTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reporterTypeArr);
        }

        public static ReporterType valueOf(String str) {
            return (ReporterType) Enum.valueOf(ReporterType.class, str);
        }

        public ReporterType(String str, int i) {
        }
    }
}
