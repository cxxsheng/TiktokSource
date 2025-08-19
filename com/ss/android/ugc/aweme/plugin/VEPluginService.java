package com.ss.android.ugc.aweme.plugin;

import O.O;
import X.C1618420s6n;
import X.C1787420wVN;
import X.C1825880xVP;
import X.C1G0Q;
import X.InterfaceC1778310wGg;
import X.InterfaceC937260aO9;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bef.effectsdk.ResourceFinder;
import com.benchmark.port.BTCFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.ss.android.ml.MLMonitor;
import com.ss.android.ml.MLMonitorFactory;
import com.ss.android.ml.Utils;
import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNAITrainer;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEUtils;
import com.ss.bytenn.API;
import com.ss.bytenn.ByteNNConfig;
import com.ss.bytenn.Tensor;
import com.ss.ugc.clientai.common.UtilsKt;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VEPluginService implements IVEPluginService {
    public C1825880xVP resourceFinder = new InterfaceC937260aO9<ResourceFinder>() { // from class: X.0xVP
        @Override // X.InterfaceC937260aO9
        public final ResourceFinder LIZ() {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService == null) {
                return null;
            }
            iExternalService.abilityService().effectService().provideResourceFinder(new IAVEffectService.IAVEffectReadyCallback<IAVEffectService.ResourceFinder>() { // from class: X.0xVR
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(IAVEffectService.ResourceFinder resourceFinder) {
                    final IAVEffectService.ResourceFinder resourceFinder2 = resourceFinder;
                    ResourceFinder resourceFinder3 = new ResourceFinder() { // from class: X.0xVQ
                        @Override // com.bef.effectsdk.ResourceFinder
                        public final void release(long j) {
                            IAVEffectService.ResourceFinder resourceFinder4 = resourceFinder2;
                            if (resourceFinder4 != null) {
                                resourceFinder4.release(j);
                            }
                        }

                        @Override // com.bef.effectsdk.ResourceFinder
                        public final long createNativeResourceFinder(long j) {
                            IAVEffectService.ResourceFinder resourceFinder4 = resourceFinder2;
                            if (resourceFinder4 != null) {
                                return resourceFinder4.createNativeResourceFinder(j);
                            }
                            return 0L;
                        }
                    };
                    if (resourceFinder2 != null) {
                        taskCompletionSource.trySetResult(resourceFinder3);
                    } else {
                        taskCompletionSource.LIZLLL(new RuntimeException("Decompress failed"));
                    }
                }
            });
            Task task = taskCompletionSource.getTask();
            try {
                task.waitForCompletion();
                if (task.isFaulted()) {
                    ToolsLogUtil.LIZIZ(O.C("So decompress: LiveAppContext, get resource finder wrong,  task error: ", Log.getStackTraceString(task.getError())));
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.VEPluginService$resourceFinder$1", "getLazyObject", "java/lang/InterruptedException", ProfileManager.VERSION);
                ToolsLogUtil.LIZIZ("task interrupted Exception: ");
            }
            return (ResourceFinder) task.getResult();
        }
    };

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IVEExternalLibraryLoader IVEExternalLibraryLoader() {
        return new IVEExternalLibraryLoader() { // from class: X.0vwo
            @Override // com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader
            public final Object externalLibraryLoader(final Context application) {
                Intrinsics.checkNotNullParameter(application, "application");
                C1765960vwl c1765960vwl = new C1765960vwl();
                new Object(application) { // from class: X.0vwp
                    {
                        Intrinsics.checkNotNullParameter(application, "context");
                    }
                };
                return new InterfaceC1765970vwm(c1765960vwl) { // from class: X.0vwn
                    public final InterfaceC1765970vwm LIZ;

                    {
                        this.LIZ = c1765960vwl;
                    }

                    @Override // X.InterfaceC1765970vwm
                    public final boolean LIZ(List<String> list) {
                        return this.LIZ.LIZ(list);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void initAREffect() {
        VEUtils.initAREffect();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void shutDownWSConnectPool() {
        SAMICore.ShutDownWSConnectPool();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNAITrainer getToolsByteNNAITrainer() {
        return new ToolsByteNNAITrainer();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNHolder getToolsByteNNHolder() {
        return new IToolsByteNNHolder() { // from class: X.13AL
            public API LIZ;
            public String LIZIZ = "ml#bytenn";
            public String LIZJ = "";

            public final String LIZ() {
                MLMonitor mLMonitor = MLMonitorFactory.get(this.LIZJ);
                if (mLMonitor != null) {
                    return mLMonitor.getFinalModelName();
                }
                return "unknow";
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder
            public final void closeEngine() {
                API api = this.LIZ;
                if (api != null) {
                    api.DestroyEngine();
                    this.LIZ = null;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder
            public final void setLogTag(String str) {
                this.LIZIZ = str;
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder
            public final void setScene(String str) {
                this.LIZJ = str;
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder
            public final boolean createEngine(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel) {
                String[] strArr;
                API api = new API();
                this.LIZ = api;
                API.NNErrorCode nNErrorCodeCreateEngine = api.CreateEngine();
                if (nNErrorCodeCreateEngine != API.NNErrorCode.NO_ERROR) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("logTag: ");
                    sb.append(this.LIZIZ);
                    sb.append(" model: ");
                    sb.append(LIZ());
                    sb.append(", byteNN create engine failed with code ");
                    sb.append(nNErrorCodeCreateEngine);
                    Utils.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb)));
                    return false;
                }
                ByteNNConfig byteNNConfig = new ByteNNConfig();
                try {
                    ByteNNConfig.ForwardType forwardType = ByteNNConfig.ForwardType.CPU;
                    String str = mLConfigModel.bytenn_forward_type;
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str.toLowerCase(Locale.getDefault()), "auto")) {
                        forwardType = ByteNNConfig.ForwardType.Auto;
                    }
                    List<String> list = mLConfigModel.input_names;
                    String[] strArr2 = null;
                    if (list != null) {
                        strArr = new String[list.size()];
                        mLConfigModel.input_names.toArray(strArr);
                    } else {
                        strArr = null;
                    }
                    List<String> list2 = mLConfigModel.output_names;
                    if (list2 != null) {
                        strArr2 = new String[list2.size()];
                        mLConfigModel.output_names.toArray(strArr2);
                    }
                    byteNNConfig.init(forwardType, mappedByteBuffer, strArr, strArr2, "", "");
                    int i = mLConfigModel.num_threads;
                    if (i == 2) {
                        byteNNConfig.setThreadNum(i);
                    } else {
                        byteNNConfig.setThreadNum(1);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.too13", "ceng", "java/lang/Exception", ProfileManager.VERSION);
                }
                API.NNErrorCode nNErrorCodeInitEngine = this.LIZ.InitEngine(byteNNConfig);
                API.NNErrorCode nNErrorCode = API.NNErrorCode.NO_ERROR;
                if (nNErrorCodeInitEngine != nNErrorCode) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("logTag: ");
                    sb2.append(this.LIZIZ);
                    sb2.append(" model: ");
                    sb2.append(LIZ());
                    sb2.append(", byteNN init engine failed with code ");
                    sb2.append(nNErrorCodeInitEngine);
                    Utils.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb2)));
                }
                if (nNErrorCodeInitEngine != nNErrorCode) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder
            public final void inference(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel) {
                C13AW c13aw;
                if (this.LIZ == null) {
                    return;
                }
                ArrayList<Tensor> arrayList = new ArrayList<>();
                API.NNErrorCode nNErrorCodeGetEngineInputConfig = this.LIZ.GetEngineInputConfig(arrayList);
                API.NNErrorCode nNErrorCode = API.NNErrorCode.NO_ERROR;
                if (nNErrorCodeGetEngineInputConfig != nNErrorCode) {
                    Utils.ensureNotReachHere(new RuntimeException("logTag: " + this.LIZIZ + " model: " + LIZ() + ", byteNN get engine input failed with code " + nNErrorCodeGetEngineInputConfig));
                    return;
                }
                try {
                    arrayList.get(0).setData(byteBuffer);
                    this.LIZ.SetEngineInputs(arrayList);
                    this.LIZ.Inference();
                    ArrayList<Tensor> arrayList2 = new ArrayList<>();
                    API.NNErrorCode nNErrorCodeGetEngineOutputs = this.LIZ.GetEngineOutputs(arrayList2);
                    if (nNErrorCodeGetEngineOutputs != nNErrorCode) {
                        Utils.ensureNotReachHere(new RuntimeException("logTag: " + this.LIZIZ + " model: " + LIZ() + ", byteNN inference get output failed with code " + nNErrorCodeGetEngineOutputs));
                        return;
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        ByteBuffer data = arrayList2.get(i).getData();
                        data.order(ByteOrder.nativeOrder());
                        int i2 = 0;
                        while (data.hasRemaining()) {
                            float f = data.getFloat();
                            if (Float.isNaN(f) || Float.isInfinite(f)) {
                                f = 0.0f;
                            }
                            float[] fArr2 = fArr[i];
                            if (i2 < fArr2.length) {
                                fArr2[i2] = f;
                            }
                            i2++;
                        }
                        boolean z = MLConstants.debug;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.too13", "inf9", "java/lang/Throwable", ProfileManager.VERSION);
                    String str = "logTag: " + this.LIZIZ + " model: " + LIZ();
                    C20010713Be c20010713Be = C13A3.LIZ().LIZ;
                    if (c20010713Be != null && (c13aw = c20010713Be.LJFF) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ml-evaluator, msg: ");
                        sb.append(str);
                        c13aw.ensureNotReachHere(th, StringBuilderCache.release(sb));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsECDowngradeStrategyDouyin getToolsECDowngradeStrategyDouyin() {
        return new ToolsECDowngradeStrategyDouyin();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void registerResourceFinder() {
        ILiveOuterService iLiveOuterService = (ILiveOuterService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(ILiveOuterService.class);
        if (iLiveOuterService != null) {
            iLiveOuterService.LJJIJIIJI(ResourceFinder.class, this.resourceFinder);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNVerifier getToolsByteNNVerifier(final File modelFile) {
        Intrinsics.checkNotNullParameter(modelFile, "modelFile");
        return new IToolsByteNNVerifier(modelFile) { // from class: X.13AM
            public final File LIZ;
            public final API LIZIZ;

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier
            public final void destroyEngine() {
                this.LIZIZ.DestroyEngine();
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier
            public final boolean createEngine() throws IOException {
                ByteNNConfig byteNNConfig = new ByteNNConfig();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) this.LIZ.length());
                File file = this.LIZ;
                Intrinsics.checkNotNull(byteBufferAllocateDirect);
                UtilsKt.readFileToBuffer(file, byteBufferAllocateDirect);
                try {
                    byteNNConfig.init(ByteNNConfig.ForwardType.CPU, byteBufferAllocateDirect, null, "", "");
                    API.NNErrorCode nNErrorCodeCreateEngine = this.LIZIZ.CreateEngine();
                    API.NNErrorCode nNErrorCode = API.NNErrorCode.NO_ERROR;
                    if (nNErrorCodeCreateEngine != nNErrorCode || this.LIZIZ.InitEngine(byteNNConfig) != nNErrorCode) {
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.too27", "ceng", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            {
                Intrinsics.checkNotNullParameter(modelFile, "modelFile");
                this.LIZ = modelFile;
                this.LIZIZ = new API();
            }

            @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier
            public final float doVerification(float[] features) {
                Intrinsics.checkNotNullParameter(features, "features");
                ArrayList<Tensor> arrayList = new ArrayList<>();
                if (this.LIZIZ.GetEngineInputConfig(arrayList) != API.NNErrorCode.NO_ERROR) {
                    return -1.0f;
                }
                Iterator<Tensor> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        Tensor next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Tensor tensor = next;
                        tensor.getData().order(ByteOrder.nativeOrder());
                        int batch = tensor.getBatch() * tensor.getHeight() * tensor.getWidth() * tensor.getChannel();
                        for (int i = 0; i < batch; i++) {
                            if (i >= features.length) {
                                return -1.0f;
                            }
                            tensor.getData().putFloat(features[i]);
                        }
                    } else {
                        API.NNErrorCode nNErrorCodeSetEngineInputs = this.LIZIZ.SetEngineInputs(arrayList);
                        API.NNErrorCode nNErrorCode = API.NNErrorCode.NO_ERROR;
                        if (nNErrorCodeSetEngineInputs != nNErrorCode || this.LIZIZ.Inference() != nNErrorCode) {
                            return -1.0f;
                        }
                        ArrayList<Tensor> arrayList2 = new ArrayList<>();
                        if (this.LIZIZ.GetEngineOutputs(arrayList2) != nNErrorCode) {
                            return -1.0f;
                        }
                        ByteBuffer data = arrayList2.get(0).getData();
                        data.order(ByteOrder.nativeOrder());
                        if (data.limit() != 4) {
                            return -1.0f;
                        }
                        return data.getFloat();
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsFeedAudioMetricsDouyinHelper getToolsFeedAudioMetricsDouyinHelper(Function9<? super Aweme, ? super String, ? super Integer, ? super Integer, ? super Long, ? super Integer, ? super Integer, ? super Float, ? super String, Unit> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new C1G0Q(reporter);
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void setByteBenchScoreParams(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        InterfaceC1778310wGg interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ();
        BTCFeature[] bTCFeatureArr = {BTCFeature.LIZLLL, BTCFeature.LJ, BTCFeature.LIZJ, BTCFeature.LJFF, BTCFeature.LJIIJ, BTCFeature.LJII, BTCFeature.LJI, BTCFeature.LJIIIIZZ, BTCFeature.LJIIIZ};
        if (interfaceC1778310wGgLIZ != null) {
            interfaceC1778310wGgLIZ.LJIIZILJ(bTCFeatureArr, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsSearchAsrCoreImpl getToolsSearchAsrCoreImpl(Function1<? super Integer, Unit> consumerOnSocketStateChange, Function2<? super String, ? super String, Unit> consumerOnRecognizing, Function0<Unit> consumerOnFinished, Function0<Unit> consumerOnFail, Function1<? super byte[], Unit> consumerOnProcess, Function0<String> providerGetToken, Function0<String> providerGetAppkey, Function0<String> providerGetExtra, Function0<IToolsSearchAsrCoreImpl.SearchAsrCoreParams> paramsProvider) {
        Intrinsics.checkNotNullParameter(consumerOnSocketStateChange, "consumerOnSocketStateChange");
        Intrinsics.checkNotNullParameter(consumerOnRecognizing, "consumerOnRecognizing");
        Intrinsics.checkNotNullParameter(consumerOnFinished, "consumerOnFinished");
        Intrinsics.checkNotNullParameter(consumerOnFail, "consumerOnFail");
        Intrinsics.checkNotNullParameter(consumerOnProcess, "consumerOnProcess");
        Intrinsics.checkNotNullParameter(providerGetToken, "providerGetToken");
        Intrinsics.checkNotNullParameter(providerGetAppkey, "providerGetAppkey");
        Intrinsics.checkNotNullParameter(providerGetExtra, "providerGetExtra");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        return new C1618420s6n(consumerOnSocketStateChange, consumerOnRecognizing, consumerOnFinished, consumerOnFail, consumerOnProcess, providerGetToken, providerGetAppkey, providerGetExtra, paramsProvider);
    }
}
