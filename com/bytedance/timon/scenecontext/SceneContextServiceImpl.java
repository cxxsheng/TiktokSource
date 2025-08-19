package com.bytedance.timon.scenecontext;

import X.C1254720ieB;
import X.C1254730ieC;
import X.C1254750ieE;
import X.C1254830ieM;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.api.ISceneContextService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.bytedance.timon.scenecontext.proxy.FactInstrumentation;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legoImp.task.SceneContextTask;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes21.dex */
public final class SceneContextServiceImpl implements ISceneContextService {
    public static volatile SceneContextServiceImpl LIZ;

    public static SceneContextServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (SceneContextServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SceneContextServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final boolean enable() {
        return C1254720ieB.LIZIZ;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode LIZ() {
        return C1254720ieB.LIZ();
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode LIZLLL() {
        if (!C1254720ieB.LIZIZ) {
            return null;
        }
        return C1254720ieB.LIZIZ(SceneInfoType.dialog);
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    @Deprecated(message = "use getReportSceneInfo(sceneInfo: SceneInfoNode?)", replaceWith = @ReplaceWith(expression = "getSceneInfoNode()", imports = {}))
    public final String LJFF() {
        SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
        if (sceneInfoNodeLIZ != null) {
            return LIZJ(sceneInfoNodeLIZ);
        }
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode getCurrentActivity() {
        if (!C1254720ieB.LIZIZ) {
            return null;
        }
        return C1254720ieB.LIZIZ(SceneInfoType.activity);
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode getCurrentFragment() {
        if (!C1254720ieB.LIZIZ) {
            return null;
        }
        return C1254720ieB.LIZIZ(SceneInfoType.fragment);
    }

    public static ISceneContextService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISceneContextService.class, false);
        if (serviceFromMap != null) {
            return (ISceneContextService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final void LIZIZ(SceneContextTask.AnonymousClass1 anonymousClass1) {
        C1254730ieC.LIZ = anonymousClass1;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final String LIZJ(SceneInfoNode sceneInfoNode) {
        if (sceneInfoNode == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(sceneInfoNode.toJson(C1254720ieB.LIZ, true));
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final void LJ(Application application, C1254750ieE c1254750ieE) {
        C1254720ieB.LIZIZ = c1254750ieE.LIZ;
        if (!c1254750ieE.LIZ) {
            return;
        }
        C1254720ieB.LIZJ = c1254750ieE.LIZIZ;
        C1254720ieB.LIZLLL = c1254750ieE.LIZJ;
        C1254720ieB.LIZ = application;
        C1254830ieM c1254830ieM = SceneInfoNode.Companion;
        boolean z = c1254750ieE.LIZLLL;
        c1254830ieM.getClass();
        SceneInfoNode.isEnableInvokePath = z;
        C1254720ieB.LJ = c1254750ieE.LJ;
        new FactInstrumentation().hook$scene_context_release();
    }
}
