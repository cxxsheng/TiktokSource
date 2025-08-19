package com.bytedance.ies.ugc.aweme.cube.api.i;

import X.C1GF2;
import X.C2333131GEi;
import X.C2333291GEy;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface IPoiLynxKitDelegate {
    void addCubeListener(ICubeListener iCubeListener);

    @Deprecated(message = "use addCubeListener instead")
    void addLynxViewClient(IPoiLynxViewClient iPoiLynxViewClient);

    @Deprecated(message = "use addCubeListener instead")
    void addResourceLoaderCallback(IPoiResourceLoaderCallback iPoiResourceLoaderCallback);

    void addTagView();

    @Deprecated(message = "to be deleted. use updateGlobalProps, addCubeListener, load instead")
    IPoiLynxKitDelegate config(Function1<? super C1GF2, Unit> function1);

    ContextProviderFactory contextProviderFactory();

    void destroy();

    LynxBaseUI findLynxUIById(String str);

    View findViewByIdSelector(String str);

    @Deprecated(message = "temp function for GoodsDetail, to be deleted")
    int getAsyncLayoutThreadStrategy();

    C2333291GEy getConfig();

    @Deprecated(message = "please get ContainerID from CubeContext")
    String getContainerID();

    CubeConfig getCubeConfig();

    CubeContext getCubeContext();

    C2333131GEi getCubeTiming();

    @Deprecated(message = "please get DelegateStatus from CubeContext")
    DelegateStatus getDelegateStatus();

    @Deprecated(message = "please get ResourceInfo from CubeContext")
    ResourceInfo getResourceInfo();

    void hitTest(String str, MotionEvent motionEvent);

    void hitTestV2(String str, MotionEvent motionEvent);

    boolean isJsRuntimeReady();

    boolean isPreloadSuccess();

    @Deprecated(message = "no longer needed, to be deleted")
    boolean isSyncFlushEnabled();

    void layoutLynxUI(String str);

    @Deprecated(message = "replace with load(url: String, initData: Map<String, Any>?, dynamicInitConfig: LynxDynamicInitConfig?)")
    void load();

    void load(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1);

    void measureLynxUI(String str);

    void onConfigurationChanged(Configuration configuration);

    void onHide();

    void onShow();

    void preload(CubeInternalSchemaModel cubeInternalSchemaModel, LoadType loadType, Function1<? super LynxLoadConfig, Unit> function1);

    View realView();

    @Deprecated(message = "no longer need")
    void reload();

    @Deprecated(message = "to be deleted")
    void reloadTemplate(Map<String, ? extends Object> map);

    void removeCubeListener(ICubeListener iCubeListener);

    void resetData(Map<String, ? extends Object> map);

    void sendEvent(String str, JSONObject jSONObject);

    void setConfig(C2333291GEy c2333291GEy);

    void setOnSizeChangedListener(Function0<Unit> function0);

    void syncFlush();

    void updateData(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map, String str);

    void updateDataWithGlobalProps(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map, String str, Map<String, Object> map2);

    void updateGlobalProps(Map<String, ? extends Object> map, CubeInternalSchemaModel cubeInternalSchemaModel);

    void updateScreenMetrics(int i, int i2);

    public static final class DefaultImpls {
        @Deprecated(message = "no longer need")
        public static /* synthetic */ void getConfig$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void load$default(IPoiLynxKitDelegate iPoiLynxKitDelegate, CubeInternalSchemaModel cubeInternalSchemaModel, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                iPoiLynxKitDelegate.load(cubeInternalSchemaModel, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }

        public static /* synthetic */ void updateGlobalProps$default(IPoiLynxKitDelegate iPoiLynxKitDelegate, Map map, CubeInternalSchemaModel cubeInternalSchemaModel, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    cubeInternalSchemaModel = null;
                }
                iPoiLynxKitDelegate.updateGlobalProps(map, cubeInternalSchemaModel);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateGlobalProps");
        }

        public static /* synthetic */ void updateData$default(IPoiLynxKitDelegate iPoiLynxKitDelegate, CubeInternalSchemaModel cubeInternalSchemaModel, Map map, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str = null;
                }
                iPoiLynxKitDelegate.updateData(cubeInternalSchemaModel, map, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateData");
        }

        public static /* synthetic */ void updateDataWithGlobalProps$default(IPoiLynxKitDelegate iPoiLynxKitDelegate, CubeInternalSchemaModel cubeInternalSchemaModel, Map map, String str, Map map2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str = null;
                }
                iPoiLynxKitDelegate.updateDataWithGlobalProps(cubeInternalSchemaModel, map, str, map2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDataWithGlobalProps");
        }
    }
}
