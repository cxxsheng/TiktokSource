package com.bytedance.android.livesdkapi.util;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;

/* loaded from: classes16.dex */
public interface IMultiScenePreviewStatistics extends IMultiSceneCommonStatistics {
    void LIZ();

    void LIZIZ(int i, int i2, int i3);

    void LIZJ(IRoom iRoom, String str, String str2, int i, long j);

    void onViewHolderUnSelected();

    void recordAudiencePreviewStayDuration(String str, IRoom iRoom, boolean z, int i, int i2, String str2, String str3);

    /* loaded from: classes8.dex */
    public static final class DefaultImpls {
        public static long checkDurationValid(IMultiScenePreviewStatistics iMultiScenePreviewStatistics, long j) {
            return IMultiSceneCommonStatistics.DefaultImpls.checkDurationValid(iMultiScenePreviewStatistics, j);
        }
    }
}
