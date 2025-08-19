package com.ss.avframework.livestreamv2.filter.ve;

import X.C1767280vyt;
import X.InterfaceC629560Ofv;
import X.InterfaceC629670Og6;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.cameraalgorithm.TEOneKeyProcessParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import com.ss.avframework.utils.AVLog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class CameraAlgorithm {
    public static final Companion Companion = new Companion();
    public final int flag;
    public Observer observer;
    public final String tag;

    public static final class Companion {
    }

    public interface Observer {
        void onStarted(int i);

        void onStopped(int i);
    }

    public abstract boolean canProcess(LiveAlgorithmParam liveAlgorithmParam);

    public abstract JSONObject getStatus();

    public abstract void start(LiveAlgorithmParam liveAlgorithmParam);

    public abstract void stop();

    public static final class OneKeyProcess extends CameraAlgorithm {
        public final C1767280vyt capture;
        public final CountDownLatch countDownLatch;
        public final Handler handler;
        public final JSONObject status;

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public JSONObject getStatus() {
            return this.status;
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public void stop() {
            this.handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$OneKeyProcess$stop$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVLog.logKibana(4, this.this$0.getTag(), "stop LiveOneKeyProcess", null);
                    this.this$0.capture.getClass();
                    C1767280vyt.LJII(2);
                    this.this$0.capture.getClass();
                    C1767280vyt.LJII(256);
                    CameraAlgorithm.Observer observer = this.this$0.getObserver();
                    if (observer != null) {
                        observer.onStopped(this.this$0.getFlag());
                    }
                }
            });
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public boolean canProcess(LiveAlgorithmParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            return param instanceof LiveAlgorithmParam.OneKeyProcess;
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public void start(final LiveAlgorithmParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$OneKeyProcess$start$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    AVLog.logKibana(4, this.this$0.getTag(), "startLiveOneKeyProcess", null);
                    final int[] iArr = new int[1];
                    this.this$0.capture.LJ(new InterfaceC629670Og6() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$OneKeyProcess$start$1.1
                        @Override // X.InterfaceC629670Og6
                        public final void getCurrentISO(int i) {
                            iArr[0] = i;
                            String tag = CameraAlgorithm$OneKeyProcess$start$1.this.this$0.getTag();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get iso ");
                            sb.append(i);
                            AVLog.e(tag, StringBuilderCache.release(sb));
                            CameraAlgorithm$OneKeyProcess$start$1.this.this$0.countDownLatch.countDown();
                        }
                    });
                    final int[][] iArr2 = {new int[2]};
                    C1767280vyt c1767280vyt = this.this$0.capture;
                    InterfaceC629560Ofv interfaceC629560Ofv = new InterfaceC629560Ofv() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$OneKeyProcess$start$1.2
                        @Override // X.InterfaceC629560Ofv
                        public final void getISORange(int[] isoRange) {
                            Intrinsics.checkNotNullParameter(isoRange, "isoRange");
                            iArr2[0] = isoRange;
                            CameraAlgorithm$OneKeyProcess$start$1.this.this$0.countDownLatch.countDown();
                        }
                    };
                    c1767280vyt.getClass();
                    TECameraServer.INSTANCE.getISORange(c1767280vyt, interfaceC629560Ofv);
                    try {
                        this.this$0.countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.ve.CameraAlgorithm$OneKeyProcess$start$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    LiveAlgorithmParam liveAlgorithmParam = param;
                    if (liveAlgorithmParam != null) {
                        LiveAlgorithmParam.OneKeyProcess oneKeyProcess = (LiveAlgorithmParam.OneKeyProcess) liveAlgorithmParam;
                        oneKeyProcess.setIso(RangesKt___RangesKt.coerceAtLeast(Math.max(iArr[0], 0), 0));
                        int[] iArr3 = iArr2[0];
                        oneKeyProcess.setMaxIso(RangesKt___RangesKt.coerceAtLeast(Math.max(iArr3[0], iArr3[1]), 0));
                        int[] iArr4 = iArr2[0];
                        oneKeyProcess.setMinIso(RangesKt___RangesKt.coerceAtLeast(Math.min(iArr4[0], iArr4[1]), 0));
                        TEOneKeyProcessParams tEOneKeyProcessParamsMappingValue = oneKeyProcess.mappingValue();
                        this.this$0.setStatus(tEOneKeyProcessParamsMappingValue);
                        this.this$0.capture.getClass();
                        C1767280vyt.LIZ(tEOneKeyProcessParamsMappingValue);
                        this.this$0.capture.getClass();
                        TECameraServer.INSTANCE.updateCameraAlgorithmParam(tEOneKeyProcessParamsMappingValue);
                        CameraAlgorithm.Observer observer = this.this$0.getObserver();
                        if (observer != null) {
                            observer.onStarted(this.this$0.getFlag());
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam.OneKeyProcess");
                }
            });
        }

        public final void setStatus(TEOneKeyProcessParams oneKeyParam) throws JSONException {
            Intrinsics.checkNotNullParameter(oneKeyParam, "oneKeyParam");
            this.status.put("enableHDR", oneKeyParam.enableHDR);
            this.status.put("enableDenoise", oneKeyParam.enableDenoise);
            this.status.put("enableAfs", oneKeyParam.enableAfs);
            this.status.put("enableHdrV2", oneKeyParam.enableHdrV2);
            this.status.put("enableAsyncProcess", oneKeyParam.enableAsyncProcess);
            this.status.put("enableDayScene", oneKeyParam.enableDayScene);
            this.status.put("isFirstFrame", oneKeyParam.isFirstFrame);
            this.status.put("enableAlgoConfig", oneKeyParam.enableAlgoConfig);
            this.status.put("cvdetectFrames", oneKeyParam.cvdetectFrames);
            this.status.put("iso", oneKeyParam.iso);
            this.status.put("maxIso", oneKeyParam.maxIso);
            this.status.put("minIso", oneKeyParam.minIso);
            this.status.put("algParams", oneKeyParam.algParams);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneKeyProcess(C1767280vyt capture, Handler handler, Observer observer) {
            super(2, "LiveOneKeyProcess", observer);
            Intrinsics.checkNotNullParameter(capture, "capture");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.capture = capture;
            this.handler = handler;
            this.countDownLatch = new CountDownLatch(2);
            this.status = new JSONObject();
        }
    }

    public final int getFlag() {
        return this.flag;
    }

    public final Observer getObserver() {
        return this.observer;
    }

    public final String getTag() {
        return this.tag;
    }

    public static final class RhythmMotion extends CameraAlgorithm {
        public final C1767280vyt capture;
        public final Handler handle;

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public JSONObject getStatus() {
            return null;
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public void stop() {
            this.handle.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$RhythmMotion$stop$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVLog.logKibana(4, this.this$0.getTag(), "stop LiveRhythmMotion", null);
                    this.this$0.capture.getClass();
                    C1767280vyt.LJII(8);
                    this.this$0.capture.getClass();
                    C1767280vyt.LJII(2);
                    CameraAlgorithm.Observer observer = this.this$0.getObserver();
                    if (observer != null) {
                        observer.onStopped(this.this$0.getFlag());
                    }
                }
            });
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public boolean canProcess(LiveAlgorithmParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            return param instanceof LiveAlgorithmParam.RhythmicMotion;
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm
        public void start(final LiveAlgorithmParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.handle.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm$RhythmMotion$start$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AVLog.logKibana(4, this.this$0.getTag(), "startCameraRhythmAlgorithm", null);
                    TECameraAlgorithmParam tECameraAlgorithmParam = new TECameraAlgorithmParam();
                    tECameraAlgorithmParam.type = 2;
                    TECameraAlgorithmParam tECameraAlgorithmParam2 = new TECameraAlgorithmParam();
                    tECameraAlgorithmParam2.type = 8;
                    this.this$0.capture.getClass();
                    C1767280vyt.LIZ(tECameraAlgorithmParam);
                    this.this$0.capture.getClass();
                    C1767280vyt.LIZ(tECameraAlgorithmParam2);
                    C1767280vyt c1767280vyt = this.this$0.capture;
                    TECameraAlgorithmParam tECameraAlgorithmParamMappingValue = param.mappingValue();
                    c1767280vyt.getClass();
                    TECameraServer.INSTANCE.updateCameraAlgorithmParam(tECameraAlgorithmParamMappingValue);
                    CameraAlgorithm.Observer observer = this.this$0.getObserver();
                    if (observer != null) {
                        observer.onStarted(this.this$0.getFlag());
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RhythmMotion(C1767280vyt capture, Handler handle, Observer observer) {
            super(1, "LiveRhythmicMotion", observer);
            Intrinsics.checkNotNullParameter(capture, "capture");
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.capture = capture;
            this.handle = handle;
        }
    }

    public final void setObserver(Observer observer) {
        this.observer = observer;
    }

    public CameraAlgorithm(int i, String str, Observer observer) {
        this.flag = i;
        this.tag = str;
        this.observer = observer;
    }
}
