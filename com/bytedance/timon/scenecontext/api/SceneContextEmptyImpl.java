package com.bytedance.timon.scenecontext.api;

import X.C1254750ieE;
import android.app.Application;
import com.ss.android.ugc.aweme.legoImp.task.SceneContextTask;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes21.dex */
public final class SceneContextEmptyImpl implements ISceneContextService {
    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode LIZ() {
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final void LIZIZ(SceneContextTask.AnonymousClass1 anonymousClass1) {
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final String LIZJ(SceneInfoNode sceneInfoNode) {
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode LIZLLL() {
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final void LJ(Application application, C1254750ieE c1254750ieE) {
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    @Deprecated(message = "use getReportSceneInfo(sceneInfoNode: SceneInfoNode)", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    public final String LJFF() {
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final boolean enable() {
        return false;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode getCurrentActivity() {
        return null;
    }

    @Override // com.bytedance.timon.scenecontext.api.ISceneContextService
    public final SceneInfoNode getCurrentFragment() {
        return null;
    }
}
