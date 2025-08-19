package com.ss.android.ugc.gamora.editor.streamedit;

import O.O;
import X.C0R1K;
import X.C0S1H;
import X.C1381250lwG;
import X.C1381260lwH;
import X.C1776250wDM;
import X.C1FJO;
import X.C2182511ANa;
import X.C542480L9f;
import X.C542500L9h;
import X.C542510L9i;
import X.C620802Nn;
import X.C693630R2o;
import X.C715310Ruw;
import X.InterfaceC2200091Awu;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS10S0300100_12;
import kotlin.jvm.internal.ALambdaS141S0110000_29;
import kotlin.jvm.internal.ALambdaS1S2002000_18;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class StreamEditScene extends Scene implements BaseJediView, InterfaceC680210QfQ, InterfaceC2200091Awu {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public String e;
    public VEFileDownloadListenerWrapper f;
    public C0S1H g;
    public DoubleColorBallAnimationView h;
    public View i;
    public View j;
    public volatile boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13880m;
    public int n;
    public final int o;
    public final int p;
    public final int q;
    public int r;
    public final C1381260lwH s;

    /* renamed from: t, reason: collision with root package name */
    public final C542510L9i f13881t;
    public boolean u;
    public C2182511ANa v;
    public volatile boolean w;
    public Boolean x;
    public final StreamEditScene$veFileDownloadListener$1 y;

    @Override // X.InterfaceC2200091Awu
    public final boolean LJJZZI() {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final VideoPublishEditModel LLJJIJIL() {
        return (VideoPublishEditModel) this.d.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        LLJLIL("scene onDestroyView");
        super.onDestroyView();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        LLJLIL("onPause");
        this.x = Boolean.FALSE;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJLIL("onResume");
        this.x = Boolean.TRUE;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        LLJLIL("createFileDownloader scene onDestroy");
        final String str = this.e;
        if (str != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Runnable() { // from class: X.0KIa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C542480L9f.LIZIZ(str);
                }
            });
        }
    }

    @Override // X.InterfaceC2200091Awu
    public final boolean LJIILLIIL() {
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = this.f;
        if (vEFileDownloadListenerWrapper != null && vEFileDownloadListenerWrapper.LJ) {
            LLJLIL("player-status interceptPause() download complete return false");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player-status interceptPause() ");
        sb.append(false);
        LLJLIL(StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC2200091Awu
    public final boolean LJLZ() {
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = this.f;
        boolean z = true;
        if (vEFileDownloadListenerWrapper != null && vEFileDownloadListenerWrapper.LJ) {
            LLJLIL("player-status interceptStart() download complete return false");
            return false;
        }
        int i = this.n;
        if (i != 2 && i != 0) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player-status interceptStart() ");
        sb.append(z);
        LLJLIL(StringBuilderCache.release(sb));
        return z;
    }

    public final void LLJJIJIIJIL() {
        LLJJJIL(false);
        ((StreamEditViewModel) this.b.getValue()).c.postValue(new Pair<>(Boolean.FALSE, Integer.valueOf(this.r)));
        C620802Nn.LIZ(new ALambdaS860S0100000_29(this, 1232));
    }

    public final void LLJLIL(String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream-edit ");
        sb.append(str);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene$veFileDownloadListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0lwH] */
    public StreamEditScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StreamEditViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 42));
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1233));
        this.l = 1;
        this.f13880m = -1;
        new Pair(1080, 1920);
        this.o = 1;
        this.p = 2;
        this.q = 3;
        this.r = 1;
        final VideoPublishEditModel videoPublishEditModelLLJJIJIL = LLJJIJIL();
        this.s = new Object(videoPublishEditModelLLJJIJIL) { // from class: X.0lwH
            {
                Intrinsics.checkNotNullParameter(videoPublishEditModelLLJJIJIL, "publishEditModel");
            }
        };
        this.f13881t = new C542510L9i(300);
        this.y = new VEFileDownloadListener() { // from class: com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene$veFileDownloadListener$1
            public long LIZ;
            public boolean LIZIZ;

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onOpenResult(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onConnected(String str) {
                StreamEditScene streamEditScene = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnected: ");
                sb.append(str);
                streamEditScene.LLJLIL(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onFinished(String str) {
                try {
                    TerminalMonitor.monitorStatusRate("stream_edit_success_rate", 0, new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.str61.StreamEditScene$veFileDownloadListener$1", "ofin2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.LIZJ.LLJLIL(O.C("onFinished() called with: url = ", str));
                StreamEditScene streamEditScene = this.LIZJ;
                C0S1H c0s1h = streamEditScene.g;
                if (c0s1h != null) {
                    streamEditScene.LLJJL(c0s1h, "download finish");
                    streamEditScene.LLJJIJIIJIL();
                }
                CreativeMonitorExperiment.LJII("infini_share_download_finish", new ALambdaS913S0100000_29(this.LIZJ, 1173));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onProgress(String str, float f) {
                int iLIZIZ;
                boolean zLIZ;
                C2182511ANa c2182511ANa;
                C542500L9h c542500L9h;
                StreamEditScene streamEditScene = this.LIZJ;
                C0S1H c0s1h = streamEditScene.g;
                if (c0s1h != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = Boolean.FALSE;
                    C715310Ruw.LIZLLL("isDynamicSticker", c0s1h, new ALambdaS901S0100000_17(objectRef, (Ref.ObjectRef<String[]>) 857));
                    if (((Boolean) objectRef.element).booleanValue()) {
                        return;
                    }
                    int iLJLILLLLZI = c0s1h.LJLILLLLZI();
                    VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = streamEditScene.f;
                    if (vEFileDownloadListenerWrapper != null) {
                        iLIZIZ = vEFileDownloadListenerWrapper.LIZIZ(iLJLILLLLZI);
                    } else {
                        iLIZIZ = -1;
                    }
                    VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = streamEditScene.f;
                    if (vEFileDownloadListenerWrapper2 != null && (c542500L9h = vEFileDownloadListenerWrapper2.LIZJ) != null) {
                        zLIZ = c542500L9h.LIZ(iLJLILLLLZI, iLIZIZ, streamEditScene.f13880m, streamEditScene.l);
                    } else {
                        zLIZ = false;
                    }
                    int i = streamEditScene.r;
                    if (i == streamEditScene.o) {
                        if (zLIZ) {
                            if (streamEditScene.LLJJJ(c0s1h, "from progress")) {
                                streamEditScene.l++;
                            }
                        } else if (streamEditScene.LLJJL(c0s1h, "from progress")) {
                            streamEditScene.f13880m = iLJLILLLLZI + iLIZIZ;
                        }
                        if (zLIZ != streamEditScene.k) {
                            streamEditScene.LLJJJIL(zLIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("change loading visibility ");
                            sb.append(zLIZ);
                            sb.append(",currentUIState=");
                            sb.append(streamEditScene.r);
                            streamEditScene.LLJLIL(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (i == streamEditScene.p || i != streamEditScene.q || (c2182511ANa = streamEditScene.v) == null) {
                        return;
                    }
                    if (!zLIZ) {
                        if (streamEditScene.w) {
                            C620802Nn.LIZ(new ALambdaS860S0100000_29(c2182511ANa, 1234));
                            streamEditScene.w = false;
                        }
                        if (!c2182511ANa.LJIIIIZZ() || !streamEditScene.LLJJL(c0s1h, "from progress3 ")) {
                            return;
                        }
                        streamEditScene.f13880m = iLJLILLLLZI + iLIZIZ;
                        return;
                    }
                    if (!c2182511ANa.LJIIIIZZ() || streamEditScene.w) {
                        return;
                    }
                    C620802Nn.LIZ(new ALambdaS860S0100000_29(c2182511ANa, 1235));
                    streamEditScene.w = true;
                    if (!streamEditScene.LLJJJ(c0s1h, "from progress3")) {
                        return;
                    }
                    streamEditScene.l++;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
            public final void onError(String str, int i, int i2, String str2) {
                String str3;
                final Activity activity;
                String str4;
                if (!this.LIZIZ) {
                    this.LIZIZ = true;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String str5 = "null";
                        if (str == null) {
                            str4 = "null";
                        } else {
                            str4 = str;
                        }
                        jSONObject.put("url", str4);
                        jSONObject.put("error", i);
                        jSONObject.put("ext", i2);
                        if (str2 != null) {
                            str5 = str2;
                        }
                        jSONObject.put("msg", str5);
                        jSONObject.put("status", 1);
                        TerminalMonitor.monitorDuration("stream_edit_success_rate", new JSONObject().put("duration", 0), jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.str61.StreamEditScene$veFileDownloadListener$1", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                StreamEditScene streamEditScene = this.LIZJ;
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                streamEditScene.getClass();
                CreativeMonitorExperiment.LJII("infini_share_download_error", new ALambdaS1S2002000_18(str3, i, i2, str2, 1));
                StreamEditScene streamEditScene2 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError() called with: url = ");
                sb.append(str);
                sb.append(", errorCode = ");
                sb.append(i);
                sb.append(", ext = ");
                sb.append(i2);
                sb.append(", msg = ");
                sb.append(str2);
                streamEditScene2.LLJLIL(StringBuilderCache.release(sb));
                if (i == 0 && (activity = this.LIZJ.getActivity()) != null) {
                    StreamEditScene streamEditScene3 = this.LIZJ;
                    if (System.currentTimeMillis() - this.LIZ > 2000) {
                        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0JeQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity2 = activity;
                                CreativeStyleToastFactory.LIZJ(activity2, activity2.getString(R.string.__res_0x7f1186b6));
                            }
                        });
                        this.LIZ = System.currentTimeMillis();
                    }
                    streamEditScene3.LLJJIJIIJIL();
                }
            }
        };
    }

    public final void LLJJJIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoadingView show=");
        sb.append(z);
        sb.append(",currentUIState=");
        sb.append(this.r);
        LLJLIL(StringBuilderCache.release(sb));
        ((StreamEditViewModel) this.b.getValue()).c.postValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(this.r)));
        this.k = z;
        C620802Nn.LIZ(new ALambdaS141S0110000_29(z, this, 2));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        CanvasVideoData canvasVideoData;
        CanvasExtra extra;
        CanvasVideoData canvasVideoData2;
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        C0S1H c0s1h;
        super.onActivityCreated(bundle);
        LLJLIL("onActivityCreated");
        Activity activity = getActivity();
        if (activity != null && (canvasVideoData = LLJJIJIL().canvasVideoData) != null && (extra = canvasVideoData.getExtra()) != null && (canvasVideoData2 = LLJJIJIL().canvasVideoData) != null && (transformInfo = canvasVideoData2.getTransformInfo()) != null && (canvasFilterParam = transformInfo.get(0)) != null) {
            String json = null;
            IStoryService iStoryServiceStoryService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
            iStoryServiceStoryService.calculateScreenSize(activity);
            String canvasNewStyleNick = extra.getCanvasNewStyleNick();
            String str = "";
            if (canvasNewStyleNick == null) {
                canvasNewStyleNick = "";
            }
            String canvasNewStyleTitle = extra.getCanvasNewStyleTitle();
            if (canvasNewStyleTitle != null) {
                str = canvasNewStyleTitle;
            }
            CanvasNewStyleInputParam canvasNewStyleInputParam = new CanvasNewStyleInputParam(canvasNewStyleNick, str);
            if (extra.getCanvasNewStyleCurrentIndex() > 0) {
                try {
                    json = GsonUtil.toJson(((StyleItem[]) GsonUtil.fromJson(extra.getCanvasNewStyleArray(), StyleItem[].class))[extra.getCanvasNewStyleCurrentIndex()]);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.str61.str62", "gcustyind", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            canvasNewStyleInputParam.setEffectStyleIndex(json);
            canvasNewStyleInputParam.setEffectId(extra.getCanvasNewStyleEffectId());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            IStoryService.DefaultImpls.getNewStyleEffectPath$default(iStoryServiceStoryService, applicationContext, canvasNewStyleInputParam, 0, 4, null).subscribeOn(Schedulers.newThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS10S0300100_12(this, jCurrentTimeMillis, extra, canvasFilterParam, 3), 153));
            if (this.u && (c0s1h = this.g) != null) {
                LLJJL(c0s1h, "non blocking start");
                this.u = true;
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        C542500L9h c542500L9h;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        String sourcePath;
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper;
        super.onCreate(bundle);
        CanvasVideoData canvasVideoData = LLJJIJIL().canvasVideoData;
        boolean zLIZ = false;
        if (canvasVideoData != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null && (canvasSegment = sourceInfo.get(0)) != null && (sourcePath = canvasSegment.getSourcePath()) != null && (vEFileDownloadListenerWrapper = C542480L9f.LIZ.get(sourcePath)) != null) {
            this.e = sourcePath;
            this.f = vEFileDownloadListenerWrapper;
        }
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper2 = this.f;
        if (vEFileDownloadListenerWrapper2 != null) {
            int iLIZIZ = vEFileDownloadListenerWrapper2.LIZIZ(0);
            if (!vEFileDownloadListenerWrapper2.LJ && (c542500L9h = vEFileDownloadListenerWrapper2.LIZJ) != null) {
                zLIZ = c542500L9h.LIZ(0, iLIZIZ, this.f13880m, this.l);
            }
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
            this.k = zLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init loadingViewVisibility=");
            sb.append(this.k);
            sb.append(",notDownloadEnoughFile=");
            sb.append(zLIZ);
            sb.append(",shouldLoading=");
            sb.append(true);
            LLJLIL(StringBuilderCache.release(sb));
        }
        ((InterfaceC716520Rwt) this.c.getValue()).gt().observe(this, new C1381250lwG(new ALambdaS901S0100000_17(this, 856)));
        ((InterfaceC716520Rwt) this.c.getValue()).Ll().observe(this, new C1381250lwG(new ALambdaS913S0100000_29(this, 1174)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createFileDownloader mVeFileDownloadListenerWrapper=");
        sb2.append(this.f);
        LLJLIL(StringBuilderCache.release(sb2));
    }

    public final boolean LLJJJ(C0S1H c0s1h, String str) {
        boolean z;
        if (this.n != 2) {
            this.n = 2;
            c0s1h.pause();
            z = true;
        } else {
            z = false;
            if (this.f13881t.LIZ()) {
            }
            return z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player-status pause from ");
        sb.append(str);
        sb.append(", result=");
        sb.append(z);
        LLJLIL(StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final boolean LLJJL(C0S1H c0s1h, String str) {
        boolean z = false;
        if (Intrinsics.areEqual(this.x, Boolean.FALSE)) {
            LLJLIL("startPlayer failed, cause activity not visible");
            return false;
        }
        if (this.n != 1) {
            this.n = 1;
            c0s1h.play();
            z = true;
        } else {
            if (this.f13881t.LIZ()) {
            }
            return z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player-status play from ");
        sb.append(str);
        sb.append(", result=");
        sb.append(z);
        LLJLIL(StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5393B44"));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(12.0f));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(gradientDrawable);
        LLJJJIL(this.k);
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = this.f;
        if (vEFileDownloadListenerWrapper != null) {
            vEFileDownloadListenerWrapper.LIZ(this.y);
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StreamEditState) obj).getEffectHelper();
            }
        }, null, new ALambdaS966S0100000_29(this, 80), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StreamEditState) obj).getStickerTimeEditVisibility();
            }
        }, null, new ALambdaS966S0100000_29(this, 81), 2, null);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, R.layout.__res_0x7f0d2de1, container);
            if (viewLIZ == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de1, container, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            return viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de1, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
