package com.bytedance.android.ug.legacy.wallpaper;

import com.bytedance.android.ug.legacy.api.ILiveWallPaperService;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveWallPaperServiceImpl implements ILiveWallPaperService {
    public static volatile LiveWallPaperServiceImpl LIZ;

    public static LiveWallPaperServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (LiveWallPaperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveWallPaperServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.legacy.api.ILiveWallPaperService
    public final boolean LIZ() {
        Lazy lazy = LiveWallPaperOptimExperiment.LIZ;
        return ((Boolean) LiveWallPaperOptimExperiment.LIZ.getValue()).booleanValue();
    }

    public static ILiveWallPaperService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveWallPaperService.class, false);
        if (serviceFromMap != null) {
            return (ILiveWallPaperService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.bytedance.android.ug.legacy.api.ILiveWallPaperService
    public final void LIZIZ() {
        LiveWallPaperExposeExperiment.LIZIZ.storeString("vid", (String) LiveWallPaperExposeExperiment.LIZ.getValue());
    }

    @Override // com.bytedance.android.ug.legacy.api.ILiveWallPaperService
    public final void LIZJ() {
        Lazy lazy = LiveWallPaperExposeExperiment.LIZ;
        Class cls = Integer.TYPE;
        String[] strArr = {"expose_live_wall_paper_optim_vid"};
        ClientGroup[] clientGroupArr = new ClientGroup[1];
        Keva keva = LiveWallPaperExposeExperiment.LIZIZ;
        String str = "";
        String string = keva.getString("vid", "");
        Lazy lazy2 = LiveWallPaperExposeExperiment.LIZ;
        if (Intrinsics.areEqual(string, lazy2.getValue())) {
            Intrinsics.checkNotNull(string);
            str = string;
        } else if (Intrinsics.areEqual(lazy2.getValue(), "")) {
            keva.clear();
        }
        clientGroupArr[0] = new ClientGroup(str, 1.0d, 0);
        ExperimentManager.getExperimentValue("expose_live_wall_paper_optim_vid", cls, 0, false, true, new ClientDataSource("com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperExposeExperiment", 0.0d, "feed", strArr, clientGroupArr));
    }
}
