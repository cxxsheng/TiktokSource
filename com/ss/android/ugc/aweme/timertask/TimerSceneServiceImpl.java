package com.ss.android.ugc.aweme.timertask;

import X.C782650UgG;
import X.C782660UgH;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TimerSceneServiceImpl implements ITimerSceneService {
    public ConcurrentHashMap<String, ITimerScene> timerSceneMap = new ConcurrentHashMap<>();

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public void init() {
        ALog.i("TimerSceneServiceImpl", "init");
        C782650UgG.LIZ.LIZJ();
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public void pauseCountingForScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITimerScene timerScene = getTimerScene(scene);
        if (timerScene != null) {
            timerScene.pause();
        }
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public void resetCountingForScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITimerScene timerScene = getTimerScene(scene);
        if (timerScene != null) {
            timerScene.reset();
        }
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public void startCountingForScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITimerScene timerScene = getTimerScene(scene);
        if (timerScene != null) {
            timerScene.start();
        }
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public void stopCountingForScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITimerScene timerScene = getTimerScene(scene);
        if (timerScene != null) {
            timerScene.stop();
        }
    }

    private final ITimerScene getTimerScene(String str) {
        if (this.timerSceneMap.containsKey(str)) {
            return this.timerSceneMap.get(str);
        }
        C782660UgH c782660UgH = new C782660UgH();
        this.timerSceneMap.put(str, c782660UgH);
        return c782660UgH;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService
    public long getCountingForScene(String scene) {
        Long countTime;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITimerScene timerScene = getTimerScene(scene);
        if (timerScene != null && (countTime = timerScene.getCountTime()) != null) {
            return countTime.longValue();
        }
        return 0L;
    }
}
