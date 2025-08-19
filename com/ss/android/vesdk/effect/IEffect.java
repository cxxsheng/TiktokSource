package com.ss.android.vesdk.effect;

import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEBachAlgorithmCallback;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import java.util.List;

/* loaded from: classes30.dex */
public interface IEffect {
    int addTrackAlgorithm(int i, int i2, VEBaseAlgorithmParam vEBaseAlgorithmParam, int i3, int i4);

    int addTrackFilter(int i, int i2, VEBaseFilterParam vEBaseFilterParam, int i3, int i4);

    int cancelPreloadNodes(List<VEPreloadNodeParam> list);

    void enableEffectWithCameraFacing(boolean z, int i);

    VEEffectFilterTime getEffectFilterTime(long j);

    VEPreloadNodesResult getPreloadNodesResult();

    void regBachAlgorithmCallback(List<VEBachAlgorithmCallback> list);

    int removeTrackAlgorithm(int i);

    int removeTrackFilter(int i);

    void sendEffectMsg(int i, long j, long j2, byte[] bArr);

    void setARCoreParam(VEARCoreParam vEARCoreParam);

    <T> int setFilterParam(int i, String str, T t2);

    void unregBachAlgorithmCallback();

    int updatePreloadNodes(List<VEPreloadNodeParam> list, VEPreloadContext vEPreloadContext);

    int updateTrackAlgorithmParam(int i, VEBaseAlgorithmParam vEBaseAlgorithmParam);

    int updateTrackFilterParam(int i, VEBaseFilterParam vEBaseFilterParam);

    int updateTrackFilterTime(int i, int i2, int i3);
}
