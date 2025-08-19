package com.bytedance.timon.scenecontext.api;

import X.C1254750ieE;
import android.app.Application;
import com.ss.android.ugc.aweme.legoImp.task.SceneContextTask;
import kotlin.Deprecated;

/* loaded from: classes21.dex */
public interface ISceneContextService {
    SceneInfoNode LIZ();

    void LIZIZ(SceneContextTask.AnonymousClass1 anonymousClass1);

    String LIZJ(SceneInfoNode sceneInfoNode);

    SceneInfoNode LIZLLL();

    void LJ(Application application, C1254750ieE c1254750ieE);

    @Deprecated(message = "use getReportSceneInfo(sceneInfoNode: SceneInfoNode)")
    String LJFF();

    boolean enable();

    SceneInfoNode getCurrentActivity();

    SceneInfoNode getCurrentFragment();
}
