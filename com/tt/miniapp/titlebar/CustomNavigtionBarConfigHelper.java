package com.tt.miniapp.titlebar;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class CustomNavigtionBarConfigHelper {
    public static final CustomNavigtionBarConfigHelper INSTANCE = new CustomNavigtionBarConfigHelper();
    public static final Lazy customNavigtionBarConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(623));
    public static final Lazy navigtionBarConfigPriority$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(432));
    public static final Lazy navigtionBarConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(431));
    public static final Lazy mpIdsConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(429));
    public static final Lazy mpSceneConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(430));
    public static final Lazy mpDefaultConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(428));

    public static final class RemoveViewType {
        public static final RemoveViewType INSTANCE = new RemoveViewType();
    }

    private final Integer getMpDefaultConfig() {
        return (Integer) mpDefaultConfig$delegate.getValue();
    }

    private final JSONObject getMpIdsConfig() {
        return (JSONObject) mpIdsConfig$delegate.getValue();
    }

    private final JSONObject getMpSceneConfig() {
        return (JSONObject) mpSceneConfig$delegate.getValue();
    }

    private final Integer getNavigtionBarConfigPriority() {
        return (Integer) navigtionBarConfigPriority$delegate.getValue();
    }

    public final JSONObject getCustomNavigtionBarConfig() {
        return (JSONObject) customNavigtionBarConfig$delegate.getValue();
    }

    public final JSONObject getNavigtionBarConfig() {
        return (JSONObject) navigtionBarConfig$delegate.getValue();
    }

    public final Integer getNavigtionBarConfigBySchema(SchemaInfo schemaInfo) {
        boolean z;
        Integer navigtionBarConfigPriority = getNavigtionBarConfigPriority();
        if (navigtionBarConfigPriority != null && navigtionBarConfigPriority.intValue() == 1) {
            if (schemaInfo != null) {
                JSONObject mpIdsConfig = getMpIdsConfig();
                if (mpIdsConfig != null && mpIdsConfig.has(schemaInfo.getAppId())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    JSONObject mpIdsConfig2 = getMpIdsConfig();
                    if (mpIdsConfig2 == null) {
                        return null;
                    }
                    return Integer.valueOf(mpIdsConfig2.optInt(schemaInfo.getAppId()));
                }
                JSONObject mpSceneConfig = getMpSceneConfig();
                if (mpSceneConfig != null && mpSceneConfig.has(schemaInfo.getScene())) {
                    JSONObject mpSceneConfig2 = getMpSceneConfig();
                    if (mpSceneConfig2 == null) {
                        return null;
                    }
                    return Integer.valueOf(mpSceneConfig2.optInt(schemaInfo.getScene()));
                }
            }
            return getMpDefaultConfig();
        }
        return -1;
    }
}
