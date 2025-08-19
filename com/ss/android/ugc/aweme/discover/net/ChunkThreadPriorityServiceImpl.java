package com.ss.android.ugc.aweme.discover.net;

import android.os.Process;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.ss.android.ugc.aweme.discover.net.SearchThreadPriorityExperiment;

/* loaded from: classes19.dex */
public final class ChunkThreadPriorityServiceImpl implements IChunkThreadPriorityService {
    public static volatile ChunkThreadPriorityServiceImpl LIZIZ;

    public static ChunkThreadPriorityServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (ChunkThreadPriorityServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ChunkThreadPriorityServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.net.IChunkThreadPriorityService
    public final IThreadPriority getChunkThreadPriority() {
        return new IThreadPriority() { // from class: X.0gOB
            @Override // com.bytedance.android.chunkstreamprediction.network.IThreadPriority
            public final void boostThreadPriority() {
                String str = C1170830gSs.LIZ;
                if (((Boolean) SearchThreadPriorityExperiment.LJFF.getValue()).booleanValue()) {
                    C1170830gSs.LIZJ(((Number) SearchThreadPriorityExperiment.LJI.getValue()).intValue());
                }
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.IThreadPriority
            public final void resetThreadPriority() {
                String str = C1170830gSs.LIZ;
                if (((Boolean) SearchThreadPriorityExperiment.LJFF.getValue()).booleanValue()) {
                    C1170830gSs.LJFF(Process.myTid());
                }
            }
        };
    }
}
