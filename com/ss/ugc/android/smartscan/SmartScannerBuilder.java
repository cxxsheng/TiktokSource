package com.ss.ugc.android.smartscan;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.android.smartscan.jni.ClearImageRecCallback;
import com.ss.ugc.android.smartscan.jni.ClearImageRecParams;
import com.ss.ugc.android.smartscan.jni.FetchModelsCallback;
import com.ss.ugc.android.smartscan.jni.IRecommendRequest;
import com.ss.ugc.android.smartscan.jni.ImageBufferProducer;
import com.ss.ugc.android.smartscan.jni.ImageGradingResult;
import com.ss.ugc.android.smartscan.jni.ImageRecognitionResult;
import com.ss.ugc.android.smartscan.jni.ObjectRecCallback;
import com.ss.ugc.android.smartscan.jni.ObjectRecParams;
import com.ss.ugc.android.smartscan.jni.RecommendCallback;
import com.ss.ugc.android.smartscan.jni.RecommendParams;
import com.ss.ugc.android.smartscan.jni.RecommendResult;
import com.ss.ugc.android.smartscan.jni.ScanCallback;
import com.ss.ugc.android.smartscan.jni.ScanParams;
import com.ss.ugc.android.smartscan.jni.ScanResult;
import com.ss.ugc.android.smartscan.jni.SmartScanConfig;
import com.ss.ugc.android.smartscan.jni.SmartScanner;
import com.ss.ugc.android.smartscan.jni.VecAlgorithmType;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SmartScannerBuilder {
    public final Context context;
    public ImageBufferProducer imageBufferProducer;
    public IRecommendRequest recommendReq;
    public String appID = "";
    public String accessKey = "";
    public String channel = "online";
    public String effectSdkVersion = "";
    public String appVersion = "";
    public String deviceId = "";
    public String modelCacheDir = "smartscan";
    public String modelApiHost = "https://effect.snssdk.com";
    public String modelEnv = ProfileManager.VERSION;

    public static final class SmartScannerWrapper extends SmartScanner {
        public final CopyOnWriteArrayList<ClearImageRecCallback> clearImageRecCallbackList;
        public final CopyOnWriteArrayList<FetchModelsCallback> fetchModelsCallbackList;
        public ImageBufferProducer imageBufferProducer;
        public final CopyOnWriteArrayList<ObjectRecCallback> objectRecCallbackList;
        public final CopyOnWriteArrayList<RecommendCallback> recommendCallbackList;
        public IRecommendRequest recommendReq;
        public final ConcurrentHashMap<Integer, ScanCallback> scanCallbackMap;

        public final CopyOnWriteArrayList<ClearImageRecCallback> getClearImageRecCallbackList() {
            return this.clearImageRecCallbackList;
        }

        public final CopyOnWriteArrayList<FetchModelsCallback> getFetchModelsCallbackList() {
            return this.fetchModelsCallbackList;
        }

        public final ImageBufferProducer getImageBufferProducer() {
            return this.imageBufferProducer;
        }

        public final CopyOnWriteArrayList<ObjectRecCallback> getObjectRecCallbackList() {
            return this.objectRecCallbackList;
        }

        public final CopyOnWriteArrayList<RecommendCallback> getRecommendCallbackList() {
            return this.recommendCallbackList;
        }

        public final IRecommendRequest getRecommendReq() {
            return this.recommendReq;
        }

        public final ConcurrentHashMap<Integer, ScanCallback> getScanCallbackMap() {
            return this.scanCallbackMap;
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void delete() {
            this.imageBufferProducer = null;
            this.recommendReq = null;
            super.delete();
        }

        public final void setImageBufferProducer(ImageBufferProducer imageBufferProducer) {
            this.imageBufferProducer = imageBufferProducer;
        }

        public final void setRecommendReq(IRecommendRequest iRecommendRequest) {
            this.recommendReq = iRecommendRequest;
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void stopAutoScan(int i) {
            super.stopAutoScan(i);
            this.scanCallbackMap.remove(Integer.valueOf(i));
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void clearImageRecognize(ClearImageRecParams clearImageRecParams, final ClearImageRecCallback clearImageRecCallback) {
            ClearImageRecCallback clearImageRecCallback2 = new ClearImageRecCallback() { // from class: com.ss.ugc.android.smartscan.SmartScannerBuilder$SmartScannerWrapper$clearImageRecognize$callbackWrapper$1
                @Override // com.ss.ugc.android.smartscan.jni.ClearImageRecCallback
                public void onSuccess(ImageGradingResult imageGradingResult) {
                    ClearImageRecCallback clearImageRecCallback3 = clearImageRecCallback;
                    if (clearImageRecCallback3 != null) {
                        clearImageRecCallback3.onSuccess(imageGradingResult);
                    }
                    this.this$0.getClearImageRecCallbackList().remove(this);
                }

                @Override // com.ss.ugc.android.smartscan.jni.ClearImageRecCallback
                public void onFail(float f, String str) {
                    ClearImageRecCallback clearImageRecCallback3 = clearImageRecCallback;
                    if (clearImageRecCallback3 != null) {
                        clearImageRecCallback3.onFail(f, str);
                    }
                    this.this$0.getClearImageRecCallbackList().remove(this);
                }
            };
            this.clearImageRecCallbackList.add(clearImageRecCallback2);
            super.clearImageRecognize(clearImageRecParams, clearImageRecCallback2);
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void objectRecognize(ObjectRecParams objectRecParams, final ObjectRecCallback objectRecCallback) {
            ObjectRecCallback objectRecCallback2 = new ObjectRecCallback() { // from class: com.ss.ugc.android.smartscan.SmartScannerBuilder$SmartScannerWrapper$objectRecognize$callbackWrapper$1
                @Override // com.ss.ugc.android.smartscan.jni.ObjectRecCallback
                public void onFail(String str) {
                    ObjectRecCallback objectRecCallback3 = objectRecCallback;
                    if (objectRecCallback3 != null) {
                        objectRecCallback3.onFail(str);
                    }
                    this.this$0.getObjectRecCallbackList().remove(this);
                }

                @Override // com.ss.ugc.android.smartscan.jni.ObjectRecCallback
                public void onSuccess(ImageRecognitionResult imageRecognitionResult) {
                    ObjectRecCallback objectRecCallback3 = objectRecCallback;
                    if (objectRecCallback3 != null) {
                        objectRecCallback3.onSuccess(imageRecognitionResult);
                    }
                    this.this$0.getObjectRecCallbackList().remove(this);
                }
            };
            this.objectRecCallbackList.add(objectRecCallback2);
            super.objectRecognize(objectRecParams, objectRecCallback2);
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void preFetchModels(VecAlgorithmType vecAlgorithmType, final FetchModelsCallback fetchModelsCallback) {
            FetchModelsCallback fetchModelsCallback2 = new FetchModelsCallback() { // from class: com.ss.ugc.android.smartscan.SmartScannerBuilder$SmartScannerWrapper$preFetchModels$callbackWrapper$1
                @Override // com.ss.ugc.android.smartscan.jni.FetchModelsCallback
                public void onFail() {
                    FetchModelsCallback fetchModelsCallback3 = fetchModelsCallback;
                    if (fetchModelsCallback3 != null) {
                        fetchModelsCallback3.onFail();
                    }
                    this.this$0.getFetchModelsCallbackList().remove(this);
                }

                @Override // com.ss.ugc.android.smartscan.jni.FetchModelsCallback
                public void onSuccess() {
                    FetchModelsCallback fetchModelsCallback3 = fetchModelsCallback;
                    if (fetchModelsCallback3 != null) {
                        fetchModelsCallback3.onSuccess();
                    }
                    this.this$0.getFetchModelsCallbackList().remove(this);
                }
            };
            this.fetchModelsCallbackList.add(fetchModelsCallback2);
            super.preFetchModels(vecAlgorithmType, fetchModelsCallback2);
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public void scanFroRecommend(RecommendParams recommendParams, final RecommendCallback recommendCallback) {
            RecommendCallback recommendCallback2 = new RecommendCallback() { // from class: com.ss.ugc.android.smartscan.SmartScannerBuilder$SmartScannerWrapper$scanFroRecommend$callbackWrapper$1
                @Override // com.ss.ugc.android.smartscan.jni.RecommendCallback
                public void onSuccess(RecommendResult recommendResult) {
                    RecommendCallback recommendCallback3 = recommendCallback;
                    if (recommendCallback3 != null) {
                        recommendCallback3.onSuccess(recommendResult);
                    }
                    this.this$0.getRecommendCallbackList().remove(this);
                }

                @Override // com.ss.ugc.android.smartscan.jni.RecommendCallback
                public void onFail(int i, String str) {
                    RecommendCallback recommendCallback3 = recommendCallback;
                    if (recommendCallback3 != null) {
                        recommendCallback3.onFail(i, str);
                    }
                    this.this$0.getRecommendCallbackList().remove(this);
                }
            };
            this.recommendCallbackList.add(recommendCallback2);
            super.scanFroRecommend(recommendParams, recommendCallback2);
        }

        @Override // com.ss.ugc.android.smartscan.jni.SmartScanner
        public int startAutoScan(ScanParams scanParams, final ScanCallback scanCallback) {
            ScanCallback scanCallback2 = new ScanCallback() { // from class: com.ss.ugc.android.smartscan.SmartScannerBuilder$SmartScannerWrapper$startAutoScan$callbackWrapper$1
                @Override // com.ss.ugc.android.smartscan.jni.ScanCallback
                public void onFailed(int i, String str) {
                    ScanCallback scanCallback3 = scanCallback;
                    if (scanCallback3 != null) {
                        scanCallback3.onFailed(i, str);
                    }
                }

                @Override // com.ss.ugc.android.smartscan.jni.ScanCallback
                public void onSuccess(int i, ScanResult scanResult) {
                    ScanCallback scanCallback3 = scanCallback;
                    if (scanCallback3 != null) {
                        scanCallback3.onSuccess(i, scanResult);
                    }
                }
            };
            int iStartAutoScan = super.startAutoScan(scanParams, scanCallback2);
            this.scanCallbackMap.put(Integer.valueOf(iStartAutoScan), scanCallback2);
            return iStartAutoScan;
        }

        public SmartScannerWrapper(ImageBufferProducer imageBufferProducer, IRecommendRequest iRecommendRequest, SmartScanConfig smartScanConfig) {
            super(smartScanConfig);
            this.imageBufferProducer = imageBufferProducer;
            this.recommendReq = iRecommendRequest;
            this.clearImageRecCallbackList = new CopyOnWriteArrayList<>();
            this.objectRecCallbackList = new CopyOnWriteArrayList<>();
            this.fetchModelsCallbackList = new CopyOnWriteArrayList<>();
            this.recommendCallbackList = new CopyOnWriteArrayList<>();
            this.scanCallbackMap = new ConcurrentHashMap<>();
        }
    }

    public final IRecommendRequest getRecommendRequest() {
        IRecommendRequest iRecommendRequest = this.recommendReq;
        if (iRecommendRequest == null) {
            return null;
        }
        return iRecommendRequest;
    }

    public final SmartScanner build() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.context), this.modelCacheDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        SmartScanConfig smartScanConfig = new SmartScanConfig();
        smartScanConfig.setAppID(this.appID);
        smartScanConfig.setAccessKey(this.accessKey);
        smartScanConfig.setChannel(this.channel);
        smartScanConfig.setEffectSdkVersion(this.effectSdkVersion);
        smartScanConfig.setAppVersion(this.appVersion);
        smartScanConfig.setDeviceType(Build.MODEL);
        smartScanConfig.setDeviceId(this.deviceId);
        smartScanConfig.setModelEnv(this.modelEnv);
        smartScanConfig.setModelCacheDir(file.getAbsolutePath());
        smartScanConfig.setPlatform("android");
        smartScanConfig.setModelApiHost(this.modelApiHost);
        ImageBufferProducer imageBufferProducer = this.imageBufferProducer;
        if (imageBufferProducer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageBufferProducer");
        }
        smartScanConfig.setImageBufferProducer(imageBufferProducer);
        IRecommendRequest iRecommendRequest = this.recommendReq;
        if (iRecommendRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendReq");
        }
        smartScanConfig.set_recommendReq(iRecommendRequest);
        ImageBufferProducer imageBufferProducer2 = this.imageBufferProducer;
        if (imageBufferProducer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageBufferProducer");
        }
        IRecommendRequest iRecommendRequest2 = this.recommendReq;
        if (iRecommendRequest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendReq");
        }
        return new SmartScannerWrapper(imageBufferProducer2, iRecommendRequest2, smartScanConfig);
    }

    public final SmartScannerBuilder accessKey(String str) {
        this.accessKey = str;
        return this;
    }

    public final SmartScannerBuilder appID(String str) {
        this.appID = str;
        return this;
    }

    public final SmartScannerBuilder appVersion(String str) {
        this.appVersion = str;
        return this;
    }

    public final SmartScannerBuilder channel(String str) {
        this.channel = str;
        return this;
    }

    public final SmartScannerBuilder deviceId(String str) {
        this.deviceId = str;
        return this;
    }

    public final SmartScannerBuilder effectSdkVersion(String str) {
        this.effectSdkVersion = str;
        return this;
    }

    public final SmartScannerBuilder imageBufferProducer(ImageBufferProducer imageBufferProducer) {
        this.imageBufferProducer = imageBufferProducer;
        return this;
    }

    public final SmartScannerBuilder modelApiHost(String str) {
        this.modelApiHost = str;
        return this;
    }

    public final SmartScannerBuilder modelCacheDir(String str) {
        this.modelCacheDir = str;
        return this;
    }

    public final SmartScannerBuilder modelEnv(String str) {
        this.modelEnv = str;
        return this;
    }

    public final SmartScannerBuilder recommendRequest(IRecommendRequest iRecommendRequest) {
        this.recommendReq = iRecommendRequest;
        return this;
    }

    public static final /* synthetic */ IRecommendRequest access$getRecommendReq$p(SmartScannerBuilder smartScannerBuilder) {
        IRecommendRequest iRecommendRequest = smartScannerBuilder.recommendReq;
        if (iRecommendRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendReq");
        }
        return iRecommendRequest;
    }

    public SmartScannerBuilder(Context context) {
        this.context = context;
    }
}
