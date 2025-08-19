package com.ss.android.ugc.aweme.shortvideo.audio;

import X.C0RT2;
import X.C0RT4;
import X.C0RT7;
import X.C0RTB;
import X.C0RTE;
import X.C0RTF;
import X.C1339120kqJ;
import X.C1785210wRo;
import X.C1G59;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C700720RTv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688790QtG;
import X.InterfaceC691380QxR;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.property.DuetAEC;
import com.ss.android.ugc.aweme.property.MicWithMusicLoudnessBalance;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.audio.RecordAudioAlgorithmComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.net.URI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordAudioAlgorithmComponent extends LogicComponent<InterfaceC691380QxR> implements InterfaceC691380QxR, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public String g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Function3<Integer, Integer, String, Unit> f12367m;
    public final C0RT4 n;
    public final RecordAudioAlgorithmComponent o;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, p[0]);
    }

    public final ICaptureSessionProtoService l0() {
        return (ICaptureSessionProtoService) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordAudioAlgorithmComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordAudioAlgorithmComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordAudioAlgorithmComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void s0() {
        if (this.h != -1) {
            l0().getRecordCallbackRegistry().unRegisterExternalOnInfoCallback(this.f12367m);
            int iRemoveTrackAlgorithm = l0().getAudioController().removeTrackAlgorithm(this.h);
            this.h = -1;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syz audio remove DA ret=");
            sb.append(iRemoveTrackAlgorithm);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        s0();
        if (this.i != -1) {
            l0().getRecordCallbackRegistry().LJII(this.n);
            int iRemoveTrackAlgorithm = l0().getAudioController().removeTrackAlgorithm(this.i);
            this.i = -1;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syz audio remove new LE ret=");
            sb.append(iRemoveTrackAlgorithm);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        }
        if (this.j != -1) {
            int iRemoveTrackFilter = l0().getAudioController().removeTrackFilter(this.j);
            this.j = -1;
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("syz audio remove old LE ret=");
            sb2.append(iRemoveTrackFilter);
            C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0RT6] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!FileHelper.LIZ(this.g)) {
            final ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 413);
            final AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(336);
            DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{"AudioTimeAlignModel"}, MapsKt__MapsKt.mutableMapOf(new Pair("AudioTimeAlignModel", CollectionsKt__CollectionsKt.mutableListOf("time_align_44k.model"))), new IFetchResourceListener() { // from class: X.0RTD
                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onFailure(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    aFLambdaS362S0000000_9.invoke(exception);
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onSuccess(long j) {
                    String strRealFindResourceUri = AlgorithmResourceManager.Companion.getInstance().getResourceFinder().realFindResourceUri(0, null, "time_align_44k.model");
                    if (TextUtils.isEmpty(strRealFindResourceUri)) {
                        aLambdaS900S0100000_16.invoke("");
                        return;
                    }
                    String path = URI.create(strRealFindResourceUri).getPath();
                    Function1<String, Unit> function1 = aLambdaS900S0100000_16;
                    Intrinsics.checkNotNull(path);
                    function1.invoke(path);
                }
            });
        }
        Activity activity = C2274291DtI.LJ(this);
        C0RTF c0rtf = new C0RTF() { // from class: X.0RT5
            @Override // X.C0RTF
            public final void LIZIZ(boolean z) {
                RecordAudioAlgorithmComponent recordAudioAlgorithmComponent = this.LIZ;
                recordAudioAlgorithmComponent.uw(recordAudioAlgorithmComponent.getShortVideoContext().LJJJ(), !this.LIZ.getShortVideoContext().isMuted());
            }

            @Override // X.C0RTF
            public final void LIZ(boolean z) {
                RecordAudioAlgorithmComponent recordAudioAlgorithmComponent = this.LIZ;
                String str = recordAudioAlgorithmComponent.l;
                if (str != null && FileUtils.LIZJ(str)) {
                    recordAudioAlgorithmComponent.uw(recordAudioAlgorithmComponent.getShortVideoContext().LJJJ(), !recordAudioAlgorithmComponent.getShortVideoContext().isMuted());
                }
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        C700720RTv.LIZ(new C0RTE(c0rtf));
        C700720RTv.LIZIZ(activity);
        final ?? r1 = new C0RT2() { // from class: X.0RT6
            @Override // X.C0RT2
            public final void onResult(boolean z) {
            }

            @Override // X.C0RT2
            public final void LIZ(final int i, final boolean z, final Exception exc, String str) {
                final RecordAudioAlgorithmComponent recordAudioAlgorithmComponent = this.LIZ;
                recordAudioAlgorithmComponent.l = str;
                recordAudioAlgorithmComponent.getClass();
                CreativeMonitorExperiment.LJII("download_aec_model", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.audio.RecordAudioAlgorithmComponent$downloadAecMob$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        String strLIZ;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("error_code", String.valueOf(i));
                        creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                        Exception exc2 = exc;
                        String str2 = "";
                        if (exc2 == null) {
                            strLIZ = "";
                        } else {
                            strLIZ = C1785210wRo.LIZ(exc2);
                        }
                        creativeMobEvent.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
                        String str3 = recordAudioAlgorithmComponent.l;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        creativeMobEvent.appendParam("model_path", str2);
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        C0RT7.LIZ(new C0RTB() { // from class: X.0RT3
            @Override // X.C0RTB
            public final void onFail(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Enable Mic Control AB: aec model download fail:");
                sb.append(Log.getStackTraceString(exception));
                C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
                C0RT2 c0rt2 = r1;
                if (c0rt2 != null) {
                    c0rt2.LIZ(-1, false, exception, null);
                }
                C0RT2 c0rt22 = r1;
                if (c0rt22 != null) {
                    c0rt22.onResult(false);
                }
            }

            @Override // X.C0RTB
            public final void onSuccess(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                C1G59.LIZJ(c1339120kqJ, "Enable Mic Control AB: aec model download success");
                if (FileUtils.LIZJ(path)) {
                    C0RT2 c0rt2 = r1;
                    if (c0rt2 != null) {
                        c0rt2.LIZ(0, true, null, path);
                    }
                } else {
                    C0RT2 c0rt22 = r1;
                    if (c0rt22 != null) {
                        c0rt22.LIZ(-1, false, null, null);
                    }
                }
                C1G59.LIZJ(c1339120kqJ, "Enable Mic Control AB: aec model download success status: true");
                C0RT2 c0rt23 = r1;
                if (c0rt23 != null) {
                    c0rt23.onResult(true);
                }
            }
        });
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = p;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[1])).Y81().observe(this, new AObjectS286S0100000_16(this, BalanceExecutionNormalLow.ID));
        ((InterfaceC692890Qzs) this.c.getValue(this, kPropertyArr[1])).m31().observe(this, new AObjectS286S0100000_16(this, 161));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0RT4] */
    public RecordAudioAlgorithmComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 437));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 438));
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.f12367m = new ALambdaS1003S0100000_16(this, 1);
        this.n = new InterfaceC688790QtG() { // from class: X.0RT4
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i == VEInfo.TE_RECORD_INFO_MIC_AUDIO_LOUDNESS) {
                    this.LIZ.getClass();
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("syz audio new LE source_lufs=");
                    sb.append(f);
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    return;
                }
                if (i != VEInfo.TE_RECORD_INFO_MIC_AUDIO_LOUDNESS_PEAK) {
                    return;
                }
                this.LIZ.getClass();
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syz audio new LE peak=");
                sb2.append(f);
                C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
            }
        };
        this.o = this;
    }

    @Override // X.InterfaceC691380QxR
    public final void uw(boolean z, boolean z2) {
        String str;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5 = true;
        if (getShortVideoContext().LJLLLL()) {
            if (DuetAEC.LIZ() && (str2 = this.l) != null) {
                IMediaController mediaController = l0().getMediaController();
                if (z2 && !C700720RTv.LJFF) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mediaController.LJJIJIL(str2, z4);
            }
        } else if (((Boolean) MicWithMusicAEC.LIZ.getValue()).booleanValue() && (str = this.l) != null) {
            IMediaController mediaController2 = l0().getMediaController();
            if (z2 && !C700720RTv.LJFF && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            mediaController2.LJJIJIL(str, z3);
        }
        if (!MicWithMusicLoudnessBalance.LIZ()) {
            IMediaController mediaController3 = l0().getMediaController();
            if (!z2 || !z) {
                z5 = false;
            }
            mediaController3.LJJIL(z5);
        }
    }
}
