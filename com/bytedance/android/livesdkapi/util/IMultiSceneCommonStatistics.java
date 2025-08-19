package com.bytedance.android.livesdkapi.util;

import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public interface IMultiSceneCommonStatistics {
    long checkDurationValid(long j);

    void clearUploadUIData();

    void handleDynamicViewLoadDuration(Object obj);

    void recordSubElementShow(String str, long j);

    void startObserveBaseElementLoadEnd(String str);

    void startObserveKtvElementLoadEnd(String str);

    void startObservePlayModeElementLoadEnd(String str);

    void startObserveUIElementLoadEnd(String str, List<BehaviorSubject<Long>> list, Function0<? extends Map<String, String>> function0);

    void uploadUILoadEnd(String str, Function0<? extends Map<String, String>> function0, Function0<Long> function02);

    public static final class DefaultImpls {
        public static long checkDurationValid(IMultiSceneCommonStatistics iMultiSceneCommonStatistics, long j) {
            if (j < 0) {
                return -1L;
            }
            return j;
        }

        public static /* synthetic */ void recordSubElementShow$default(IMultiSceneCommonStatistics iMultiSceneCommonStatistics, String str, long j, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = System.currentTimeMillis();
                }
                iMultiSceneCommonStatistics.recordSubElementShow(str, j);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordSubElementShow");
        }
    }
}
