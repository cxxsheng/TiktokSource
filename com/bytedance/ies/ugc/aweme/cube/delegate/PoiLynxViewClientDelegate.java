package com.bytedance.ies.ugc.aweme.cube.delegate;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeErrorIgnoreConfig;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class PoiLynxViewClientDelegate extends LynxViewClient implements ILoadUriListener {
    public CubeContext context;
    public final CopyOnWriteArrayList<IPoiLynxViewClient> delegates;
    public final CopyOnWriteArrayList<ICubeListener> listeners;

    @Deprecated(message = "user ICubeListener instead")
    public static /* synthetic */ void getDelegates$annotations() {
    }

    public final CopyOnWriteArrayList<IPoiLynxViewClient> getDelegates() {
        return this.delegates;
    }

    public final CopyOnWriteArrayList<ICubeListener> getListeners() {
        return this.listeners;
    }

    public final void release() {
        this.delegates.clear();
        this.listeners.clear();
    }

    public PoiLynxViewClientDelegate() {
        this.delegates = new CopyOnWriteArrayList<>();
        this.listeners = new CopyOnWriteArrayList<>();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onDataUpdated() {
        super.onDataUpdated();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onDataUpdated(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "odupd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onDestroy() {
        super.onDestroy();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLynxViewClientDestroy();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstScreen() {
        super.onFirstScreen();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onFirstScreen(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "ofirscr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLoadSuccess() {
        super.onLoadSuccess();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onLoadSuccess(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxViewAndJSRuntimeDestroy() {
        super.onLynxViewAndJSRuntimeDestroy();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLynxViewAndJSRuntimeDestroy();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "olyvandjsrundes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageUpdate() {
        super.onPageUpdate();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onPageUpdate(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "opagu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onRuntimeReady() {
        super.onRuntimeReady();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onRuntimeReady(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "orunrea2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onUpdateDataWithoutChange() {
        super.onUpdateDataWithoutChange();
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onUpdateDataWithoutChange(cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "oudwitcha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiLynxViewClientDelegate(CubeContext context) {
        this();
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLoadFailed(String str) {
        super.onLoadFailed(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed message = ");
        sb.append(str);
        ALog.e("Cube", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onReceivedError(String str) {
        super.onReceivedError(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError info = ");
        sb.append(str);
        ALog.e("Cube", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onPageStart(String str) {
        super.onPageStart(str);
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onPageStart(str, cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "opagst", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingSetup(Map<String, Object> map) {
        super.onTimingSetup(map);
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onTimingSetup(cubeContext, map);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "otimset3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        JSONObject jSONObject;
        super.onFirstLoadPerfReady(lynxPerfMetric);
        if (lynxPerfMetric != null) {
            jSONObject = lynxPerfMetric.toJSONObject();
        } else {
            jSONObject = null;
        }
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onFirstLoadPerfReady(cubeContext, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "ofirloper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final boolean needIgnoreLynxError(LynxError lynxError) {
        String lynxChannel;
        String lynxBundle;
        String summaryMessage;
        List<String> bundleList;
        List<String> channelList;
        if (lynxError == null) {
            return false;
        }
        CubeContext cubeContext = this.context;
        if (cubeContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            cubeContext = null;
        }
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            lynxChannel = cubeInternalSchemaModelLIZJ.getLynxChannel();
        } else {
            lynxChannel = null;
        }
        CubeContext cubeContext2 = this.context;
        if (cubeContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            cubeContext2 = null;
        }
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ2 = cubeContext2.LIZJ();
        if (cubeInternalSchemaModelLIZJ2 != null) {
            lynxBundle = cubeInternalSchemaModelLIZJ2.getLynxBundle();
        } else {
            lynxBundle = null;
        }
        List<CubeErrorIgnoreConfig> cubeErrorIgnoreConfigList = CubeSettings.LIZIZ().getCubeErrorIgnoreConfigList();
        if (cubeErrorIgnoreConfigList == null) {
            cubeErrorIgnoreConfigList = CollectionsKt__CollectionsJVMKt.listOf(CubeSettings.LIZIZ);
        }
        for (CubeErrorIgnoreConfig cubeErrorIgnoreConfig : cubeErrorIgnoreConfigList) {
            String containErrorMsg = cubeErrorIgnoreConfig.getContainErrorMsg();
            if (cubeErrorIgnoreConfig.getChannelList() != null || cubeErrorIgnoreConfig.getBundleList() != null || cubeErrorIgnoreConfig.getErrorCode() != null || containErrorMsg != null) {
                if (cubeErrorIgnoreConfig.getChannelList() == null || (channelList = cubeErrorIgnoreConfig.getChannelList()) == null || CollectionsKt___CollectionsKt.contains(channelList, lynxChannel)) {
                    if (cubeErrorIgnoreConfig.getBundleList() == null || (bundleList = cubeErrorIgnoreConfig.getBundleList()) == null || CollectionsKt___CollectionsKt.contains(bundleList, lynxBundle)) {
                        if (cubeErrorIgnoreConfig.getErrorCode() != null) {
                            Integer errorCode = cubeErrorIgnoreConfig.getErrorCode();
                            int errorCode2 = lynxError.getErrorCode();
                            if (errorCode == null || errorCode.intValue() != errorCode2) {
                            }
                        }
                        if (containErrorMsg == null || (summaryMessage = lynxError.getSummaryMessage()) == null || StringsKt__StringsKt.contains$default((CharSequence) summaryMessage, (CharSequence) containErrorMsg, false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onReceivedError(LynxError lynxError) {
        int errorCode;
        String msg;
        boolean zNeedIgnoreLynxError;
        super.onReceivedError(lynxError);
        try {
            zNeedIgnoreLynxError = needIgnoreLynxError(lynxError);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxViewClientDelegate onReceivedError: ");
            sb.append(lynxError);
            sb.append(" needIgnoreLynxError:");
            sb.append(zNeedIgnoreLynxError);
            ALog.e("Cube", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (zNeedIgnoreLynxError) {
            return;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                JSONObject errorObj = null;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                if (lynxError != null) {
                    errorCode = lynxError.getErrorCode();
                    msg = lynxError.getMsg();
                    errorObj = lynxError.getErrorObj();
                } else {
                    errorCode = 0;
                    msg = null;
                }
                next.onReceivedError(cubeContext, new CubeLynxError(errorCode, msg, errorObj));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cu.del.poi3", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadUriListener
    public void onLoadSuccess(String uri, IKitViewService kitView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onLoadUriSucceed(uri, cubeContext);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        super.onTimingUpdate(map, map2, str);
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onTimingUpdate(cubeContext, map, map2, str);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "otimu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadUriListener
    public void onLoadFailed(String uri, IKitViewService kitView, Throwable reason) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ALog.e("Cube", "onLoadFailed uri = " + uri + ", kitView = " + kitView, reason);
        Iterator<ICubeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            ICubeListener next = it.next();
            try {
                CubeContext cubeContext = this.context;
                if (cubeContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    cubeContext = null;
                }
                next.onLoadUriFailed(uri, cubeContext, reason);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.del.poi3", "olofai", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
