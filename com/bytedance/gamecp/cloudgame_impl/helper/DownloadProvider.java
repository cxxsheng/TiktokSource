package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AnonymousClass1208;
import X.C0X5S;
import X.C11S4;
import X.C11V9;
import X.C122F;
import X.C122K;
import X.C123Y;
import X.C1277650jFA;
import X.C129P;
import X.C1920350zxm;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C197320121z;
import X.C197347123a;
import X.C19758012Bz;
import X.C1EWE;
import X.C646030PFm;
import X.C936210aMS;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import Y.AConsumerS126S0100000_39;
import Y.AObjectS176S0100000_39;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.api.response.GamePlatformInfo;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.common.collection.ObservableList;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.helper.ProgressDataSource;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class DownloadProvider extends C123Y implements C129P, C0X5S, InterfaceC197468127r {
    public static volatile boolean r;
    public boolean c;
    public volatile long g;
    public volatile Disposable h;
    public volatile boolean i;
    public View j;
    public final BehaviorSubject<C1920350zxm> l;

    /* renamed from: m, reason: collision with root package name */
    public C19545211Sd f7539m;
    public final C197320121z n;
    public final AObjectS176S0100000_39 o;
    public int p;
    public boolean q;
    public final CompositeDisposable b = new CompositeDisposable();
    public final Function2<? super ObservableList.DataChangeType, ? super C19545211Sd, Unit> d = new ALambdaS976S0100000_39(this, 41);
    public final long e = C122F.LIZ.getValue().LIZ();
    public volatile String[] f = new String[0];
    public final MutableLiveData<Integer> k = new MutableLiveData<>();

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // X.C0X5S
    public final void LJ() {
        LJJLIIIJJI();
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
        LJJJJZI();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        this.b.dispose();
        r = false;
        C197320121z c197320121z = this.n;
        c197320121z.LIZLLL.onComplete();
        c197320121z.LIZ();
        this.l.onComplete();
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        Context context;
        InterfaceC197466127p interfaceC197466127p;
        LJJJJZI();
        if (this.f7539m != null) {
            C19540711Qk c19540711Qk = C19540711Qk.LIZ;
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
                context = interfaceC197466127p.getContext();
            } else {
                context = null;
            }
            c19540711Qk.LJIIJ(context, this.f7539m);
        }
        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
        C1277650jFA<C19545211Sd> c1277650jFA = DownloadListManager.LIZIZ;
        Function2<? super ObservableList.DataChangeType, ? super C19545211Sd, Unit> listener = this.d;
        c1277650jFA.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c1277650jFA.b.remove(listener);
    }

    public final void LJJJJZI() {
        IDownloadOuterService iDownloadOuterServiceP;
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null) {
            Application application = C936210aMS.LIZ;
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iDownloadOuterServiceP.stopThrottle(application, this.f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelListRate host = ");
        sb.append(this.f);
        C1EWE.LIZIZ(4, "DownloadProvider", StringBuilderCache.release(sb));
    }

    public final Integer LJJJLIIL() {
        int i;
        C19545211Sd second;
        String str = this.n.LJI;
        if (str != null) {
            Triple<GamePlatformInfo, C19545211Sd, Throwable> triple = C11V9.LIZIZ.get(str);
            if (triple != null && (second = triple.getSecond()) != null) {
                i = second.LJJZZIII;
            } else {
                i = -1;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    public final void LJJL() {
        InterfaceC197466127p interfaceC197466127p;
        FragmentActivity activity;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
            this.n.LIZIZ.removeObserver(this.o);
            this.n.LIZIZ.observe(activity, this.o);
        }
    }

    public DownloadProvider() {
        BehaviorSubject<C1920350zxm> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.l = behaviorSubjectCreate;
        this.n = new C197320121z(this);
        this.o = new AObjectS176S0100000_39(this, 3);
        this.q = true;
    }

    public final void LJJLIIIJJI() {
        long jLIZIZ;
        C122F c122f = C122F.LIZ;
        if (!c122f.getValue().LJII()) {
            return;
        }
        Disposable disposable = this.h;
        if ((disposable != null && !disposable.isDisposed()) || this.i) {
            return;
        }
        if (this.g != 0) {
            jLIZIZ = this.g;
        } else if (TTNetInit.getEffectiveConnectionType() >= 7) {
            jLIZIZ = c122f.getValue().LIZJ();
        } else {
            jLIZIZ = c122f.getValue().LIZIZ();
        }
        LJJLIIIJ(jLIZIZ);
        this.h = Observable.timer(this.e, TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 409), 109), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(171), 109));
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            AnonymousClass1208.LIZ(disposable2, this.b);
        }
        C1EWE.LIZIZ(4, "DownloadProvider", "startSmartLimitRate");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        this.n.LIZJ();
        LJJL();
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.c = false;
        LJJLIIIJILLIZJL(new ALambdaS870S0100000_39(this, 245));
    }

    public final void LJJLI(int i) {
        boolean z = true;
        if (1 > i || i >= 100) {
            z = false;
        }
        LJJJLZIJ(z);
        this.k.postValue(Integer.valueOf(i));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCode() == 8) {
            LJJJLZIJ(false);
            LJJJLL(0L);
        }
    }

    public final void LJJJLL(long j) {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadRate ");
        sb.append(j);
        C1EWE.LIZIZ(4, "DownloadProvider", StringBuilderCache.release(sb));
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            iXPlayApiForLive.addMonitorCommonParams("download_rate", Long.valueOf(j / 100));
        }
    }

    public final void LJJLIIIJ(long j) {
        IDownloadOuterService iDownloadOuterServiceP;
        Application application = C936210aMS.LIZ;
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null) {
            Intrinsics.checkNotNull(application);
            iDownloadOuterServiceP.startThrottle(application, this.f, j);
        }
        this.g = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLimitRate rate = ");
        sb.append(j / 1000);
        sb.append(' ');
        C1EWE.LIZIZ(4, "DownloadProvider", StringBuilderCache.release(sb));
    }

    public final void LJJJLZIJ(boolean z) {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        CGCoreProvider cGCoreProvider2;
        IXPlayApiForLive iXPlayApiForLive2;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider2 = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive2 = cGCoreProvider2.c) != null) {
            iXPlayApiForLive2.addMonitorCommonParams("if_download_ing", Integer.valueOf(z ? 1 : 0));
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            iXPlayApiForLive.addMonitorCommonParams("smartLimitRateModel", Integer.valueOf(C122F.LIZ.getValue().LJ()));
        }
        if (!z) {
            LJJJLL(0L);
        }
    }

    public final void LJJJZ(C19545211Sd c19545211Sd) {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downLoadInfo ");
        sb.append(c19545211Sd.LJIIJ);
        sb.append(' ');
        sb.append(c19545211Sd.LJJZZIII);
        sb.append(" allChannelPkgList:");
        sb.append(c19545211Sd.LIZ);
        C1EWE.LIZIZ(4, "DownloadProvider", StringBuilderCache.release(sb));
        int i = c19545211Sd.LJJZZIII;
        if (i == 3) {
            return;
        }
        if ((i == 1 || i == 2 || i == 0 || i == 7 || i == -1) && (c19758012Bz = this.a) != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            C19545211Sd c19545211Sd2 = this.f7539m;
            if (c19545211Sd2 != null) {
                C19540711Qk.LIZ.LJIIJ(context, c19545211Sd2);
            }
            this.f7539m = c19545211Sd;
            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
            int iLJFF = DownloadInfoFactory.LJFF();
            C19545211Sd c19545211Sd3 = this.f7539m;
            if (c19545211Sd3 != null) {
                c19545211Sd3.LJIJI = Integer.valueOf(iLJFF);
            }
            C19540711Qk.LIZ.LJIIIZ(context, c19545211Sd, new IGameDownloadListener() { // from class: X.1229
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJIJJ(int i2) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LLJJ(int i2) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void R(int i2) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onCancel() {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onError(int i2) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onReady() {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onUpdate() {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onInstalled(InstalledFinishData installedFinishData) {
                    Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                    this.a.k.postValue(-1);
                    this.a.l.onNext(new C1920350zxm(-1, ProgressDataSource.INSTALLED));
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJI(String str) {
                    CGCoreProvider cGCoreProvider;
                    final DownloadProvider downloadProvider = this.a;
                    C19758012Bz c19758012Bz2 = downloadProvider.a;
                    if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && cGCoreProvider.LJJLI() && !downloadProvider.c) {
                        downloadProvider.c = true;
                        ThreadUtils.LIZJ(new Runnable() { // from class: X.122A
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CGRuntimeContainerProvider cGRuntimeContainerProvider;
                                C19758012Bz c19758012Bz3 = downloadProvider.a;
                                boolean z = false;
                                if (c19758012Bz3 != null && (cGRuntimeContainerProvider = (CGRuntimeContainerProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class))) != null && cGRuntimeContainerProvider.b) {
                                    z = true;
                                }
                                if (z) {
                                    downloadProvider.LJJLI(-1);
                                } else {
                                    downloadProvider.LJJLI(-1);
                                }
                            }
                        });
                    }
                    this.a.LJJJLL(0L);
                    this.a.l.onNext(new C1920350zxm(-1, ProgressDataSource.DOWNLOADED));
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJLIIIJJI(ProgressData progressData) {
                    Intrinsics.checkNotNullParameter(progressData, "progressData");
                    int iLJI = C11U6.LJI(progressData);
                    this.a.LJJLIIIJJI();
                    this.a.LJJLI(iLJI);
                    this.a.l.onNext(new C1920350zxm(iLJI, ProgressDataSource.DEFAULT));
                    this.a.LJJJLL((long) progressData.getLastRealSpeed());
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJLIIIIJ(ProgressData progressData) {
                    Intrinsics.checkNotNullParameter(progressData, "progressData");
                    int iLJI = C11U6.LJI(progressData);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPause progress ");
                    sb2.append(progressData.getProgress());
                    sb2.append(" showDownLoadProgress ");
                    sb2.append(iLJI);
                    C1EWE.LIZIZ(4, "DownloadProvider", StringBuilderCache.release(sb2));
                    this.a.l.onNext(new C1920350zxm(-1, ProgressDataSource.PAUSE));
                    final DownloadProvider downloadProvider = this.a;
                    ThreadUtils.LIZJ(new Runnable() { // from class: X.122E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            downloadProvider.LJJLI(-1);
                            downloadProvider.LJJJLZIJ(false);
                            downloadProvider.LJJJLL(0L);
                        }
                    });
                }
            }, false);
        }
    }

    public final void LJJLIIIJILLIZJL(Function0<Unit> function0) {
        String strLJJJJZI;
        int i;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        CGRuntimeContextProvider cGRuntimeContextProvider2;
        C197347123a.LIZLLL("DownloadProvider", "download startFlow");
        C197320121z c197320121z = this.n;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (strLJJJJZI = cGRuntimeContextProvider2.LJJJJZI()) == null) {
            strLJJJJZI = "";
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            i = cloudGameStartParam.LJIJ;
        } else {
            i = 4;
        }
        AnonymousClass1208.LIZ(c197320121z.LIZIZ(i, strLJJJJZI).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (DownloadProvider) function0, (Function0<Unit>) 143), 109), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(170), 109)), this.b);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    public static void LJJLIIIIJ(DownloadProvider downloadProvider, Context context, C19545211Sd c19545211Sd) throws JSONException, NumberFormatException {
        boolean z;
        if (context != null && c19545211Sd != null) {
            C11S4.LIZ(c19545211Sd.LJIJI).LIZIZ(context, c19545211Sd, null, new ALambdaS615S0200000_39(context, c19545211Sd, 12), false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to perform downloadAction, context is null: ");
        boolean z2 = true;
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", downloadInfo is null: ");
        if (c19545211Sd != null) {
            z2 = false;
        }
        sb.append(z2);
        C197347123a.LIZLLL("DownloadProvider", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
