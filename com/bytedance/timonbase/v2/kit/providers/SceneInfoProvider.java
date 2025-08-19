package com.bytedance.timonbase.v2.kit.providers;

import X.C1242550iKY;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timon.scenecontext.api.ISceneContextService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timonbase.v2.kit.HookType;

/* loaded from: classes21.dex */
public final class SceneInfoProvider<T> implements IDataProvider<T> {
    public static volatile SceneInfoProvider LIZ;

    public static SceneInfoProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (SceneInfoProvider.class) {
                if (LIZ == null) {
                    LIZ = new SceneInfoProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "scene_info";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.ALL;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY_REPORT;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<T> c1242550iKY) {
        ISceneContextService iSceneContextServiceLJI = SceneContextServiceImpl.LJI();
        if (iSceneContextServiceLJI != null) {
            return iSceneContextServiceLJI.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        ISceneContextService iSceneContextServiceLJI = SceneContextServiceImpl.LJI();
        if (iSceneContextServiceLJI == null) {
            return null;
        }
        if (!(obj instanceof SceneInfoNode)) {
            obj = null;
        }
        return iSceneContextServiceLJI.LIZJ((SceneInfoNode) obj);
    }
}
