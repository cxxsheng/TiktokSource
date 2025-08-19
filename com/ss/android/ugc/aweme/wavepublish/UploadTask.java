package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0GHI;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0T4S;
import X.C0T4Z;
import X.C0T50;
import X.C0T5N;
import X.C1G59;
import X.C21442218oz;
import X.C21448618q1;
import X.C2268221DjV;
import X.C343401Ev;
import X.C351801Ib;
import X.C745170T4u;
import X.C745930T7s;
import X.C748050TFw;
import X.InterfaceC753430TaE;
import X.InterfaceC753590TaU;
import X.InterfaceC754030TbC;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishResultState;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadWaitTimeCounter;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;
import com.ss.bduploader.BDExternalFileReader;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderAbstractListener;
import com.ss.bduploader.BDVideoUploaderListener;
import com.ss.bduploader.UploadEventManager;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UploadTask extends AbstractC753930Tb2 {
    public final String a;
    public C21448618q1 b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final long f;
    public final long g;
    public int h;
    public long i;
    public long j;
    public C0T50 k;
    public PublishConfigModel l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC753430TaE f13705m;

    public final UploadWaitTimeCounter LJ() {
        return (UploadWaitTimeCounter) this.d.getValue();
    }

    public final C0T4S LJI() {
        long length;
        Stopwatch stopwatchLIZ = ((WaitClickPublishTimeCounter) this.e.getValue()).LIZ();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jElapsed = stopwatchLIZ.elapsed(timeUnit);
        long jElapsed2 = LJ().LIZ().elapsed(timeUnit);
        long j = this.f;
        long j2 = this.g;
        C21448618q1 c21448618q1 = this.b;
        if (c21448618q1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
            c21448618q1 = null;
        }
        if (c21448618q1.LJII) {
            length = c21448618q1.LJIILIIL.length();
        } else {
            length = -1;
        }
        return new C0T4S(jElapsed, jElapsed2, j, j2, length, this.h, this.j - this.i, 0L, 0L, 896);
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZIZ(Object info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info instanceof C351801Ib) {
            this.j = ((C351801Ib) info).LIZ;
        }
    }

    public UploadTask(String useScene) {
        Intrinsics.checkNotNullParameter(useScene, "useScene");
        this.a = useScene;
        this.c = C2268221DjV.LIZ().LJIJJLI().getPreUploadEncryptionMode(0);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(706));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(707));
        this.f = -1L;
        this.g = -1L;
        this.i = -1L;
        this.j = -1L;
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21448618q1 c21448618q1 = null;
        if (cause instanceof C745170T4u) {
            C21448618q1 c21448618q12 = this.b;
            if (c21448618q12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
            } else {
                c21448618q1 = c21448618q12;
            }
            c21448618q1.LJ(false);
        } else {
            C21448618q1 c21448618q13 = this.b;
            if (c21448618q13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
            } else {
                c21448618q1 = c21448618q13;
            }
            c21448618q1.cancelUpload();
        }
        this.f13705m = callback;
        return true;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 c0r93) {
        Object next;
        Object next2;
        boolean z;
        Object next3;
        PublishConfigModel publishConfigModel;
        final C0R93 nodeCallback = c0r93;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            C21448618q1 c21448618q1 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next4 = it.next();
            if (next4 instanceof C0T41) {
                if (next4 != null) {
                    final VideoPublishEditModel videoPublishEditModel = ((C0T41) next4).LIZ;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next5 = it2.next();
                        if (next5 instanceof UploadAuthKeyConfig) {
                            if (next5 != null) {
                                UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next5;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        if (next instanceof C0T5N) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (!(next instanceof C0T5N)) {
                                    next = null;
                                }
                                C0T5N c0t5n = (C0T5N) next;
                                Iterator<T> it4 = args.LIZ.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next2 = it4.next();
                                        if (next2 instanceof CloudCompileManager) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                if (!(next2 instanceof CloudCompileManager)) {
                                    next2 = null;
                                }
                                final CloudCompileManager cloudCompileManager = (CloudCompileManager) next2;
                                Iterator<T> it5 = args.LIZ.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next6 = it5.next();
                                    if (next6 instanceof C21448618q1) {
                                        if (next6 != null) {
                                            this.b = (C21448618q1) next6;
                                            Iterator<T> it6 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it6.hasNext()) {
                                                    break;
                                                }
                                                Object next7 = it6.next();
                                                if (next7 instanceof C0T50) {
                                                    if (next7 != null) {
                                                        this.k = (C0T50) next7;
                                                        this.i = SystemClock.uptimeMillis();
                                                        C21448618q1 c21448618q12 = this.b;
                                                        if (c21448618q12 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
                                                            c21448618q12 = null;
                                                        }
                                                        c21448618q12.LJIJ();
                                                        Iterator<T> it7 = args.LIZ.iterator();
                                                        while (true) {
                                                            z = true;
                                                            if (it7.hasNext()) {
                                                                next3 = it7.next();
                                                                if (next3 == null || (next3 instanceof PublishConfigModel)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                next3 = null;
                                                                break;
                                                            }
                                                        }
                                                        this.l = (PublishConfigModel) next3;
                                                        if (VideoPublishEditModelExtKt.LJLIIIL(videoPublishEditModel) && VideoPublishEditModelExtKt.LJJZ(videoPublishEditModel) && (publishConfigModel = this.l) != null && publishConfigModel.LJJLIIIJLJLI()) {
                                                            C745930T7s.LIZ("use non-compile publish,skip CompileTask");
                                                            VideoCreation videoCreation = new VideoCreation();
                                                            videoCreation.LJJZZIII(videoPublishEditModel.getOriginVideoResourceId());
                                                            videoCreation.LJLI(Boolean.TRUE);
                                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T4Z(videoCreation, LJI()), true);
                                                            return;
                                                        }
                                                        PublishConfigModel publishConfigModel2 = this.l;
                                                        if (publishConfigModel2 != null) {
                                                            Intrinsics.checkNotNull(publishConfigModel2);
                                                            if (publishConfigModel2.LJJLIIIJLJLI() && VideoPublishEditModelExtKt.LLD(videoPublishEditModel)) {
                                                                C1G59.LJIILIIL(C0GHI.LIZIZ, "use vid publish,skip UploadTask");
                                                                VideoCreation videoCreation2 = new VideoCreation();
                                                                videoCreation2.LJJZZIII(videoPublishEditModel.getRemoteVideoResourceId());
                                                                videoCreation2.LJLI(Boolean.TRUE);
                                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T4Z(videoCreation2, LJI()), true);
                                                                return;
                                                            }
                                                        }
                                                        C0GHI c0ghi = C0GHI.LIZIZ;
                                                        C1G59.LJIILIIL(c0ghi, "use common upload");
                                                        C0T50 c0t50 = this.k;
                                                        if (c0t50 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                                                            c0t50 = null;
                                                        }
                                                        VideoCreation videoCreationLJIILIIL = C748050TFw.LJIILIIL(c0t50.LIZ.getCreationId());
                                                        if (videoCreationLJIILIIL != null && videoPublishEditModel.isRetryPublish) {
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("skip upload result: ");
                                                            sb.append(videoCreationLJIILIIL);
                                                            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T4Z(videoCreationLJIILIIL, LJI()), true);
                                                            return;
                                                        }
                                                        if (cloudCompileManager != null) {
                                                            if (cloudCompileManager.LIZLLL()) {
                                                                cloudCompileManager.LJFF();
                                                                VideoCreation videoCreation3 = new VideoCreation();
                                                                videoCreation3.LJJZZIII(videoPublishEditModel.getRemoteVideoResourceId());
                                                                videoCreation3.LJLI(Boolean.TRUE);
                                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T4Z(videoCreation3, LJI()), true);
                                                                return;
                                                            }
                                                            nodeCallback = cloudCompileManager.LIZJ((WaveNode.StartNodeCallback) nodeCallback);
                                                        }
                                                        final BDVideoUploader bDVideoUploaderLJFF = C21442218oz.LJFF(uploadAuthKeyConfig);
                                                        try {
                                                            bDVideoUploaderLJFF.setPoster(videoPublishEditModel.getVideoCoverStartTimeInternal());
                                                            bDVideoUploaderLJFF.setScenesTag(this.a);
                                                            bDVideoUploaderLJFF.setTraceId(videoPublishEditModel.getEditContextModel().getCreationId());
                                                            bDVideoUploaderLJFF.setDiskResumeUniqueKey(videoPublishEditModel.getEditContextModel().getCreationId());
                                                            JSONObject jSONObject = new JSONObject();
                                                            if (videoPublishEditModel.getEditContextModel().getOrigin() != 1) {
                                                                z = false;
                                                            }
                                                            jSONObject.put("is_from_shoot", z);
                                                            jSONObject.put("is_from_activity", C343401Ev.LIZ(videoPublishEditModel.getEditContextModel().getActivityVideoType()));
                                                            bDVideoUploaderLJFF.setStringValue(62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                                            LIZLLL(bDVideoUploaderLJFF, videoPublishEditModel);
                                                            C21448618q1 c21448618q13 = this.b;
                                                            if (c21448618q13 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
                                                                c21448618q13 = null;
                                                            }
                                                            LJFF(bDVideoUploaderLJFF, nodeCallback, videoPublishEditModel, c21448618q13, uploadAuthKeyConfig);
                                                            final C21448618q1 c21448618q14 = this.b;
                                                            if (c21448618q14 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
                                                                c21448618q14 = null;
                                                            }
                                                            bDVideoUploaderLJFF.setExternFileReader(new BDExternalFileReader() { // from class: X.0TaG
                                                                @Override // com.ss.bduploader.BDExternalFileReader
                                                                public final void cancel() {
                                                                }

                                                                public final int LIZ(int i) {
                                                                    InterfaceC753490TaK interfaceC753490TaK = c21448618q14;
                                                                    Intrinsics.checkNotNull(interfaceC753490TaK, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ConcurrentUploadByFile");
                                                                    if (((C21448618q1) interfaceC753490TaK).LJIILL == -1) {
                                                                        return -6666601;
                                                                    }
                                                                    return i;
                                                                }

                                                                @Override // com.ss.bduploader.BDExternalFileReader
                                                                public final long getValue(int i) {
                                                                    int headerSize;
                                                                    if (i == 0) {
                                                                        if (c21448618q14.LJFF()) {
                                                                            return new File(videoPublishEditModel.mParallelUploadOutputFile).length();
                                                                        }
                                                                        return -1L;
                                                                    }
                                                                    if (i == 2) {
                                                                        this.LIZ.LJ().LIZIZ();
                                                                        try {
                                                                            headerSize = c21448618q14.getHeaderSize();
                                                                        } catch (Exception e) {
                                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.UploadTask$initBDUploadVideoReadFileCallback$1", "gva", "java/lang/Exception", ProfileManager.VERSION);
                                                                            nodeCallback.LIZJ(LIZ(-23303), e);
                                                                            headerSize = -1;
                                                                        }
                                                                        this.LIZ.LJ().LIZJ();
                                                                        return headerSize;
                                                                    }
                                                                    return -1L;
                                                                }

                                                                @Override // com.ss.bduploader.BDExternalFileReader
                                                                public final long getCrc32ByOffset(long j, int i) {
                                                                    return c21448618q14.LIZJ(j, i);
                                                                }

                                                                @Override // com.ss.bduploader.BDExternalFileReader
                                                                public final int readSlice(int i, byte[] data, int i2) {
                                                                    int iLIZIZ;
                                                                    Intrinsics.checkNotNullParameter(data, "data");
                                                                    this.LIZ.LJ().LIZIZ();
                                                                    try {
                                                                        iLIZIZ = c21448618q14.LIZIZ(i, i2, data);
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.UploadTask$initBDUploadVideoReadFileCallback$1", "readSlice", "java/lang/Exception", ProfileManager.VERSION);
                                                                        nodeCallback.LIZJ(LIZ(-23302), e);
                                                                        iLIZIZ = -1;
                                                                    }
                                                                    C1G59.LJIILIIL(C0GHI.LIZIZ, "ConcurrentUploadByFile consumeStatus:" + iLIZIZ);
                                                                    this.LIZ.LJ().LIZJ();
                                                                    return iLIZIZ;
                                                                }

                                                                @Override // com.ss.bduploader.BDExternalFileReader
                                                                public final int readSliceByOffset(long j, byte[] data, int i, int i2) {
                                                                    int iLJIIJ;
                                                                    Intrinsics.checkNotNullParameter(data, "data");
                                                                    this.LIZ.LJ().LIZIZ();
                                                                    try {
                                                                        iLJIIJ = c21448618q14.LJIIJ(i, j, data, i2);
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.UploadTask$initBDUploadVideoReadFileCallback$1", "readSliceByOffset", "java/lang/Exception", ProfileManager.VERSION);
                                                                        nodeCallback.LIZJ(LIZ(-23301), e);
                                                                        iLJIIJ = -1;
                                                                    }
                                                                    C1G59.LJIILIIL(C0GHI.LIZIZ, "ConcurrentUploadByFile consumeStatus:" + iLJIIJ);
                                                                    this.LIZ.LJ().LIZJ();
                                                                    return iLJIIJ;
                                                                }
                                                            });
                                                            bDVideoUploaderLJFF.setAbstractListener(new BDVideoUploaderAbstractListener() { // from class: X.0TaA
                                                                @Override // com.ss.bduploader.BDVideoUploaderAbstractListener
                                                                public final void onEventLog() {
                                                                    JSONArray jSONArrayPopAllEvents = UploadEventManager.instance.popAllEvents();
                                                                    if (jSONArrayPopAllEvents != null) {
                                                                        int length = jSONArrayPopAllEvents.length();
                                                                        for (int i = 0; i < length; i++) {
                                                                            try {
                                                                                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                                                                                if (jSONObject2 != null) {
                                                                                    nodeCallback.LIZ(new C0T5I(jSONObject2), DispatchPath.OUTER);
                                                                                }
                                                                            } catch (JSONException e) {
                                                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.UploadTask$initBDUploadLogCallback$1", "oel", "org/json/JSONException", ProfileManager.VERSION);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            });
                                                            C21448618q1 c21448618q15 = this.b;
                                                            if (c21448618q15 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
                                                            } else {
                                                                c21448618q1 = c21448618q15;
                                                            }
                                                            int i = this.c;
                                                            if (i > 0) {
                                                                bDVideoUploaderLJFF.setPreUploadEncryptionMode(i);
                                                                c21448618q1.LJIIIZ = new InterfaceC753590TaU() { // from class: X.0TaS
                                                                    @Override // X.InterfaceC753590TaU
                                                                    public final void LIZ(PublishResultState resultState) {
                                                                        Intrinsics.checkNotNullParameter(resultState, "resultState");
                                                                        if (resultState == PublishResultState.CANCEL) {
                                                                            C1G59.LJIILJJIL(C0GHI.LIZIZ, "UploadTask", "uploader.cancelUpload");
                                                                            bDVideoUploaderLJFF.cancelUpload();
                                                                        }
                                                                    }
                                                                };
                                                                if (c0t5n != null) {
                                                                    c0t5n.LIZIZ(new ALambdaS543S0200000_18(this, bDVideoUploaderLJFF, 99));
                                                                }
                                                            }
                                                            bDVideoUploaderLJFF.start();
                                                            if (cloudCompileManager != null) {
                                                                cloudCompileManager.LJI(new InterfaceC754030TbC() { // from class: X.0Ta7
                                                                    @Override // X.InterfaceC754030TbC
                                                                    public final void onSuccess() {
                                                                        this.LIZ.getClass();
                                                                        C21448618q1 c21448618q16 = this.LIZ.b;
                                                                        if (c21448618q16 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("uploadStrategy");
                                                                            c21448618q16 = null;
                                                                        }
                                                                        c21448618q16.cancelUpload();
                                                                        cloudCompileManager.LJFF();
                                                                        C0R93 c0r932 = nodeCallback;
                                                                        VideoCreation videoCreation4 = new VideoCreation();
                                                                        videoCreation4.LJJZZIII(videoPublishEditModel.getRemoteVideoResourceId());
                                                                        videoCreation4.LJLI(Boolean.TRUE);
                                                                        c0r932.LIZIZ(new C0T4Z(videoCreation4, this.LIZ.LJI()), true);
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th) {
                                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.upl31", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                            nodeCallback.LIZJ(-23304, th);
                                                            bDVideoUploaderLJFF.close();
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ConcurrentUploadByFile");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.bduploader.BDVideoUploader r18, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r19) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.UploadTask.LIZLLL(com.ss.bduploader.BDVideoUploader, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    public final void LJFF(final BDVideoUploader bDVideoUploader, final C0R93 c0r93, final VideoPublishEditModel videoPublishEditModel, final C21448618q1 c21448618q1, final UploadAuthKeyConfig uploadAuthKeyConfig) {
        String probeContext = videoPublishEditModel.uploadSpeedInfo.getProbeContext();
        if (!TextUtils.isEmpty(probeContext)) {
            int intValue = SettingsManager.getInstance().getIntValue("upload_speed_test_threshold_config", 800);
            if (intValue > 0) {
                bDVideoUploader.setSpeedTestThresh(intValue);
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConcurrentUploadByFile probeContext:");
            sb.append(probeContext);
            sb.append(", speed: ");
            sb.append(videoPublishEditModel.uploadSpeedInfo.getSpeed());
            sb.append(", speedThreshold: ");
            sb.append(intValue);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            UploadSpeedProbe.LIZLLL("call invalid", true);
            if (UploadSpeedProbe.LIZIZ == 1) {
                UploadSpeedProbe.LIZLLL("client route mode not need invalid context", true);
            } else {
                UploadSpeedProbe.StateMachine stateMachine = UploadSpeedProbe.LIZ;
                synchronized (stateMachine) {
                    stateMachine.LIZ.LIZJ();
                }
                videoPublishEditModel.uploadSpeedInfo.setProbeContext("");
            }
        }
        bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Ta2
            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final String getStringFromExtern(int i) {
                return C0TRC.LIZIZ(null, new C0TEQ(videoPublishEditModel).LIZIZ(0));
            }

            public final void LIZ(BDVideoInfo bDVideoInfo) {
                BDVideoInfo bDVideoInfo2 = bDVideoInfo;
                if (bDVideoInfo2 == null) {
                    bDVideoInfo2 = new BDVideoInfo("", "", -23305L, "", "", "", "");
                }
                c0r93.LIZJ((int) bDVideoInfo2.mErrorCode, new UploadException(bDVideoInfo2));
                bDVideoUploader.close();
                videoPublishEditModel.uploadSpeedInfo.setProbeContext("");
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i, int i2) {
                return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "SynthetiseUploadTaskExtra");
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i, long j) {
                if (i == 1003) {
                    ((WaitClickPublishTimeCounter) this.LIZ.e.getValue()).LIZJ();
                }
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i, int i2, String info) {
                Intrinsics.checkNotNullParameter(info, "info");
                C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", info);
                c0r93.LIZ(new C03BV(i, i2, info), DispatchPath.OUTER);
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
            @Override // com.ss.bduploader.BDVideoUploaderListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNotify(int r19, long r20, com.ss.bduploader.BDVideoInfo r22) {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C753310Ta2.onNotify(int, long, com.ss.bduploader.BDVideoInfo):void");
            }
        });
    }
}
