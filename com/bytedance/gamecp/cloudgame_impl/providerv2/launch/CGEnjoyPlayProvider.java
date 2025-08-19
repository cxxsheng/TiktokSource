package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.AbstractC197518129p;
import X.AnonymousClass1208;
import X.AnonymousClass1254;
import X.AnonymousClass1258;
import X.AnonymousClass1268;
import X.AnonymousClass1274;
import X.AnonymousClass1285;
import X.AnonymousClass1292;
import X.C0X5S;
import X.C122J;
import X.C122K;
import X.C123Y;
import X.C124M;
import X.C126B;
import X.C126C;
import X.C126Z;
import X.C127L;
import X.C127V;
import X.C129P;
import X.C12CK;
import X.C1758030vjy;
import X.C19713611xr;
import X.C197347123a;
import X.C197348123b;
import X.C197432126h;
import X.C197446126v;
import X.C197460127j;
import X.C19758012Bz;
import X.C2537209qB;
import X.C826900WPd;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import X.InterfaceC197516129n;
import X.InterfaceC197519129q;
import Y.AConsumerS125S0100000_38;
import Y.AObserverS269S0100000_39;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.network.exception.NetworkErrorException;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.api.CgUserTypeV2;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.api.ModifyUserFreeTimeTaskType;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGBootConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.ExciteVideoEvent;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.QueueEventType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.UnlimitedPlayType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CGLowMemoryProtector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS120S1200000_39;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGEnjoyPlayProvider extends C123Y implements C129P, InterfaceC197468127r, C0X5S, InterfaceC197519129q, C127V {
    public static final /* synthetic */ int q = 0;
    public boolean c;
    public boolean e;
    public C126C f;
    public boolean j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f7547m;
    public CompositeDisposable n;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(253));
    public volatile AdPageStatus d = AdPageStatus.CLOSE;
    public final MutableLiveData<PlayCardShowEvent> g = new MutableLiveData<>();
    public final AObserverS269S0100000_39 h = new AObserverS269S0100000_39(this, 0);
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(254));
    public volatile PlayCardShowStatus k = PlayCardShowStatus.HIDE;
    public final CompositeDisposable o = new CompositeDisposable();
    public final Function1<String, Unit> p = new ALambdaS923S0100000_39(this, 427);

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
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
    public final void LJJJJLL() {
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
        this.o.dispose();
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.f = null;
        this.g.postValue(PlayCardShowEvent.HIDE);
        this.k = PlayCardShowStatus.HIDE;
    }

    public final C126Z LJJJJZI() {
        CGBootConfigProvider cGBootConfigProvider;
        BootConfigResponse bootConfigResponse;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null && (bootConfigResponse = cGBootConfigProvider.b) != null) {
            return bootConfigResponse.z;
        }
        return null;
    }

    public final void LJJJLIIL() {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        AnonymousClass1268 anonymousClass1268LJJJLL;
        CGLynxProvider cGLynxProvider;
        C126C c126c = this.f;
        if ((c126c == null || c126c.getLoadStatus() == LynxLoadStatus.FAILED) && (c19758012Bz = this.a) != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            C19758012Bz c19758012Bz2 = this.a;
            C126C c126cLIZJ = null;
            if (c19758012Bz2 != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
                anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL();
            } else {
                anonymousClass1268LJJJLL = null;
            }
            String strLJ = ((AnonymousClass1274) this.b.getValue()).LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            C126B c126b = new C126B(strLJ, null, false, null, CGLynxContainerLevel.OVERLAY_VIEW_LAYER, null, null, true, null, false, true, false, null, 7022);
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "loadLynxView: createLynxCard");
            if (anonymousClass1268LJJJLL != null) {
                c126cLIZJ = anonymousClass1268LJJJLL.LIZJ(context, c126b, new InterfaceC197516129n() { // from class: X.1270
                    @Override // X.InterfaceC197516129n
                    public final String getTag() {
                        return null;
                    }

                    @Override // X.InterfaceC197516129n
                    public final void onLoadSuccess() {
                        C197347123a.LIZLLL("CGEnjoyPlayProvider", "enjoy card lynx onLoadSuccess");
                        CGEnjoyPlayProvider cGEnjoyPlayProvider = this.LIZ;
                        cGEnjoyPlayProvider.getClass();
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(cGEnjoyPlayProvider, 348));
                    }

                    @Override // X.InterfaceC197516129n
                    public final void LIZIZ(Integer num, String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enjoy card lynx onLoadFailed, errorCode=");
                        sb.append(num);
                        sb.append(", errorMsg=");
                        sb.append(str);
                        C197347123a.LIZ("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
                        CGEnjoyPlayProvider cGEnjoyPlayProvider = this.LIZ;
                        cGEnjoyPlayProvider.getClass();
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(cGEnjoyPlayProvider, 348));
                    }
                });
            }
            this.f = c126cLIZJ;
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C127V
    public final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C127V
    public final void LJJJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C123Y, X.C123Z
    public final void LIZIZ(C19758012Bz runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        super.LIZIZ(runtime);
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("cg.onPayEvent").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS922S0100000_38(this, 11)), this.o);
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        CGLynxProvider cGLynxProvider;
        AnonymousClass1268 anonymousClass1268LJJJLL;
        this.n = new CompositeDisposable();
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null && (anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL()) != null) {
            Function1<String, Unit> listener = this.p;
            Intrinsics.checkNotNullParameter(listener, "listener");
            anonymousClass1268LJJJLL.LJ.add(listener);
        }
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        CGLynxProvider cGLynxProvider;
        AnonymousClass1268 anonymousClass1268LJJJLL;
        Intrinsics.checkNotNullParameter(from, "from");
        this.e = false;
        LJJLI(PlayCardShowEvent.HIDE);
        C126C c126c = this.f;
        if (c126c != null) {
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null && (anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL()) != null) {
                anonymousClass1268LJJJLL.LJIILJJIL(c126c, true);
            }
            this.f = null;
        }
    }

    public final void LJJLI(PlayCardShowEvent event) {
        LynxLoadStatus loadStatus;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPlayCardShowEvent: event=");
        sb.append(event);
        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
        if (event == PlayCardShowEvent.HIDE) {
            this.g.postValue(event);
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "removeCardFromContainer");
            this.k = PlayCardShowStatus.HIDE;
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 346));
            return;
        }
        this.k = PlayCardShowStatus.WAIT_SHOW;
        C126C c126c = this.f;
        if (c126c == null || (loadStatus = c126c.getLoadStatus()) == null || ((i = C197446126v.LIZ[loadStatus.ordinal()]) != 1 && i != 2 && i != 3)) {
            this.g.postValue(event);
            LJJJLIIL();
        } else {
            this.g.postValue(event);
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (((AnonymousClass1274) this.b.getValue()).LIZJ() && this.j && (c19758012Bz = this.a) != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
            CGLowMemoryProtector cGLowMemoryProtector = (CGLowMemoryProtector) this.i.getValue();
            cGLowMemoryProtector.getClass();
            if (Build.VERSION.SDK_INT >= 30 && cGLowMemoryProtector.LIZ.getValue() != null) {
                try {
                    Map map = (Map) cGLowMemoryProtector.LIZ.getValue();
                    Intrinsics.checkNotNull(map);
                    for (Object obj : map.values()) {
                        if (JavaCalls.getField(obj, "activity") == activity) {
                            JavaCalls.setField(obj, "state", null);
                            C197347123a.LIZLLL("CGLowMemoryProtector", "do CloudGame lmm protect success");
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.ut.CGLowMemoryProtector", "pro14", "java/lang/Throwable", ProfileManager.VERSION);
                    C197347123a.LIZIZ("CGLowMemoryProtector", "do CloudGame lmm protect hook fail", th);
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // X.C127V
    public void onExciteVideoEvent(ExciteVideoEvent exciteVideoEvent, AbstractC197518129p abstractC197518129p) {
        C197460127j.onExciteVideoEvent(this, exciteVideoEvent, abstractC197518129p);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // X.C127V
    public void onQueueEvent(QueueEventType queueEventType, AnonymousClass1292 anonymousClass1292) {
        C197460127j.onQueueEvent(this, queueEventType, anonymousClass1292);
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

    @Override // X.InterfaceC197519129q
    public final void LJIIIZ(String lynxId, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxId, "lynxId");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
    }

    @Override // X.InterfaceC197519129q
    public final void LJJJJJ(String lynxId, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxId, "lynxId");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
    }

    @Override // X.InterfaceC197519129q
    public final void LJJIJIIJI(String lynxId, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxId, "lynxId");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        if (StringsKt__StringsKt.contains$default((CharSequence) lynxSchema, (CharSequence) "enjoy_card_benefit_page", false, 2, (Object) null)) {
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "enjoy_card_benefit_page attach");
            this.l = true;
            this.f7547m = false;
            AnonymousClass1254.LIZ(this, "is_benefit_page_show", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC197519129q
    public final void LJJIJLIJ(String lynxId, String lynxSchema) {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        C19758012Bz c19758012Bz;
        CGQueueProvider cGQueueProvider;
        CGQueueProvider cGQueueProvider2;
        Intrinsics.checkNotNullParameter(lynxId, "lynxId");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        AnonymousClass1285 anonymousClass1285 = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) lynxSchema, (CharSequence) "enjoy_card_benefit_page", false, 2, (Object) null)) {
            this.l = false;
            this.j = false;
            AnonymousClass1254.LIZ(this, "is_benefit_page_show", "0");
            if (!((AnonymousClass1274) this.b.getValue()).LIZLLL()) {
                C197347123a.LIZLLL("CGEnjoyPlayProvider", "fallback enjoy card query is disabled");
            } else if (this.f7547m) {
                this.f7547m = false;
                C19758012Bz c19758012Bz2 = this.a;
                if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
                    C197347123a.LIZLLL("CGEnjoyPlayProvider", "start fallback enjoy card query");
                    DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, "");
                    doubleBallLoadingDialog.shouldShowBackground(false);
                    doubleBallLoadingDialog.setCanBackCancel(false);
                    C122J.LIZJ(doubleBallLoadingDialog);
                    LJJJLZIJ(null, null, 3, new ALambdaS615S0200000_39(doubleBallLoadingDialog, this, 13));
                }
            }
            C19758012Bz c19758012Bz3 = this.a;
            if (c19758012Bz3 != null && (cGQueueProvider2 = (CGQueueProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                anonymousClass1285 = cGQueueProvider2.c;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enjoy_card_benefit_page detach, queueState=");
            sb.append(anonymousClass1285);
            C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
            if ((anonymousClass1285 instanceof C127L) && (c19758012Bz = this.a) != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                cGQueueProvider.LJJJLIIL();
            }
        }
    }

    public final void LJJJLL(String str, String str2) {
        Long lValueOf;
        CGBootConfigProvider cGBootConfigProvider;
        CgUserTypeV2 type;
        CGBootConfigProvider cGBootConfigProvider2;
        C126Z c126zLJJJJZI = LJJJJZI();
        Boolean boolValueOf = null;
        if (c126zLJJJJZI != null) {
            lValueOf = Long.valueOf(c126zLJJJJZI.LJI);
        } else {
            lValueOf = null;
        }
        if (lValueOf != null && lValueOf.longValue() > 0) {
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (cGBootConfigProvider2 = (CGBootConfigProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null) {
                CgUserTypeV2 type2 = CgUserTypeV2.VIP;
                Intrinsics.checkNotNullParameter(type2, "type");
                BootConfigResponse bootConfigResponse = cGBootConfigProvider2.b;
                if (bootConfigResponse != null) {
                    bootConfigResponse.s = type2.getValue();
                }
                AnonymousClass1254.LIZ(cGBootConfigProvider2, "cg_user_type", type2.getValue());
            }
        } else {
            C126Z c126zLJJJJZI2 = LJJJJZI();
            if (c126zLJJJJZI2 != null) {
                boolValueOf = Boolean.valueOf(c126zLJJJJZI2.LIZJ);
            }
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null) {
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    type = CgUserTypeV2.NEW;
                } else {
                    type = CgUserTypeV2.NORMAL;
                }
                Intrinsics.checkNotNullParameter(type, "type");
                BootConfigResponse bootConfigResponse2 = cGBootConfigProvider.b;
                if (bootConfigResponse2 != null) {
                    bootConfigResponse2.s = type.getValue();
                }
                AnonymousClass1254.LIZ(cGBootConfigProvider, "cg_user_type", type.getValue());
            }
        }
        C126Z c126zLJJJJZI3 = LJJJJZI();
        if (c126zLJJJJZI3 != null) {
            AnonymousClass1254.LIZ(this, "time_remain", String.valueOf(c126zLJJJJZI3.LIZLLL));
        }
        C126Z c126zLJJJJZI4 = LJJJJZI();
        if (c126zLJJJJZI4 != null) {
            AnonymousClass1254.LIZ(this, "vip_available_days", String.valueOf(c126zLJJJJZI4.LJI));
        }
        LJJLIIIIJ(str, LJJJJZI(), str2);
    }

    public final void LJJJZ(Long l, Long l2) throws IllegalAccessException, JSONException, NoSuchMethodException, Resources.NotFoundException, InstantiationException, SecurityException {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        boolean z;
        boolean z2;
        Long lValueOf4;
        boolean z3;
        boolean z4;
        C124M c124mLIZIZ;
        String strValueOf;
        CGRuntimeProvider cGRuntimeProvider;
        CloudGameToastController cloudGameToastController;
        C126Z c126zLJJJJZI = LJJJJZI();
        String str = null;
        if (c126zLJJJJZI != null) {
            lValueOf = Long.valueOf(c126zLJJJJZI.LIZLLL);
        } else {
            lValueOf = null;
        }
        C126Z c126zLJJJJZI2 = LJJJJZI();
        if (c126zLJJJJZI2 != null) {
            lValueOf2 = Long.valueOf(c126zLJJJJZI2.LJI);
        } else {
            lValueOf2 = null;
        }
        if (l != null) {
            long jLongValue = l.longValue();
            C126Z c126zLJJJJZI3 = LJJJJZI();
            if (c126zLJJJJZI3 != null) {
                c126zLJJJJZI3.LIZLLL = jLongValue;
            }
        }
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            C126Z c126zLJJJJZI4 = LJJJJZI();
            if (c126zLJJJJZI4 != null) {
                c126zLJJJJZI4.LJI = jLongValue2;
            }
        }
        C126Z c126zLJJJJZI5 = LJJJJZI();
        if (c126zLJJJJZI5 != null) {
            lValueOf3 = Long.valueOf(c126zLJJJJZI5.LJI);
        } else {
            lValueOf3 = null;
        }
        if (lValueOf2 != null && lValueOf3 != null && lValueOf2.longValue() > 0 && lValueOf3.longValue() <= 0) {
            z = true;
        } else {
            z = false;
        }
        C126Z c126zLJJJJZI6 = LJJJJZI();
        if (c126zLJJJJZI6 != null && Long.valueOf(c126zLJJJJZI6.LJI).longValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C126Z c126zLJJJJZI7 = LJJJJZI();
        if (c126zLJJJJZI7 != null) {
            lValueOf4 = Long.valueOf(c126zLJJJJZI7.LIZLLL);
        } else {
            lValueOf4 = null;
        }
        if (lValueOf != null && lValueOf4 != null && lValueOf.longValue() > 0 && lValueOf4.longValue() <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C126Z c126zLJJJJZI8 = LJJJJZI();
        if (c126zLJJJJZI8 != null && Long.valueOf(c126zLJJJJZI8.LIZLLL).longValue() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 345);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveHeartBeat: remainFreeTime=");
        sb.append(l);
        sb.append(", remainPlayCardDays=");
        sb.append(l2);
        sb.append(", playCardDayExpire=");
        sb.append(z);
        sb.append(", hasAvailableFreeTime=");
        sb.append(z4);
        sb.append(", freeTimeExpire=");
        sb.append(z3);
        sb.append(", hasAvailableCardDay=");
        sb.append(z2);
        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
        if (z) {
            if (z4) {
                if (l == null || (strValueOf = String.valueOf((long) Math.ceil(l.longValue() / 60.0d))) == null) {
                    strValueOf = "";
                }
                C19758012Bz c19758012Bz = this.a;
                if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cloudGameToastController = cGRuntimeProvider.LJJIJL().LJIJJLI) != null) {
                    String strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f1134df, strValueOf);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(...)");
                    cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJJI);
                }
            } else {
                aLambdaS870S0100000_39.invoke();
                str = "play_card_day_expire";
            }
        } else if (z3 && !z2) {
            aLambdaS870S0100000_39.invoke();
            str = "remain_time_expire";
        }
        LJJJLL("heart_beat", str);
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (c124mLIZIZ = C197348123b.LIZIZ(c19758012Bz2)) != null) {
            c124mLIZIZ.LJJIIJZLJL();
        }
    }

    public final void LJJLIIIIJ(String str, C126Z c126z, String str2) {
        CGLynxProvider cGLynxProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
            cGLynxProvider.onUnlimitedPlayEvent(UnlimitedPlayType.UPDATE_UNLIMITED_PLAY_INFO, new C197432126h(str, c126z, str2));
        }
    }

    public final void LJJL(final int i, final int i2, final String reqId) {
        Boolean boolValueOf;
        Long lValueOf;
        C124M c124mLIZIZ;
        C124M c124mLIZIZ2;
        C124M c124mLIZIZ3;
        CGCoreProvider cGCoreProvider;
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            boolValueOf = Boolean.valueOf(cGCoreProvider.LJJLI());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (c124mLIZIZ3 = C197348123b.LIZIZ(c19758012Bz2)) != null) {
                c124mLIZIZ3.LJJ(null, null, "isGameRunning != true", null);
            }
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "requestIncreaseFreeTime, isGameRunning != true");
            return;
        }
        C126Z c126zLJJJJZI = LJJJJZI();
        if (c126zLJJJJZI != null) {
            lValueOf = Long.valueOf(c126zLJJJJZI.LJIIJJI);
        } else {
            lValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestIncreaseFreeTime, adFreeTime=");
        sb.append(lValueOf);
        sb.append(", watchAdCompleteCount=");
        sb.append(i);
        sb.append(", reqId=");
        sb.append(reqId);
        sb.append(", failRetryTimes=");
        sb.append(i2);
        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
        if (lValueOf == null) {
            C19758012Bz c19758012Bz3 = this.a;
            if (c19758012Bz3 != null && (c124mLIZIZ2 = C197348123b.LIZIZ(c19758012Bz3)) != null) {
                c124mLIZIZ2.LJJ(null, null, "adFreeTime null", null);
            }
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "requestIncreaseFreeTime, adFreeTime null");
            return;
        }
        final String str = "网络异常，请切换网络后重试";
        int iLongValue = (int) lValueOf.longValue();
        C19758012Bz c19758012Bz4 = this.a;
        if (c19758012Bz4 != null && (c124mLIZIZ = C197348123b.LIZIZ(c19758012Bz4)) != null) {
            c124mLIZIZ.LJJIL(i, iLongValue, reqId);
        }
        Disposable disposableSubscribe = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).modifyUserFreeTime(ModifyUserFreeTimeTaskType.PLAY_AD.getValue(), i, iLongValue, reqId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS164S1100000_39(this, "网络异常，请切换网络后重试", 21), 7), new AConsumerS125S0100000_38((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider$requestIncreaseFreeTime$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                boolean z;
                C124M c124mLIZIZ4;
                Throwable th2 = th;
                Intrinsics.checkNotNull(th2);
                int iLIZ = C19713611xr.LIZ(th2);
                String message = th2.getMessage();
                C19758012Bz c19758012Bz5 = this.this$0.a;
                if (c19758012Bz5 != null && (c124mLIZIZ4 = C197348123b.LIZIZ(c19758012Bz5)) != null) {
                    c124mLIZIZ4.LJJ(Boolean.FALSE, Integer.valueOf(iLIZ), message, C19713611xr.LIZJ(th2));
                }
                if (i2 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fail to requestIncreaseFreeTime, code=");
                sb2.append(iLIZ);
                sb2.append(", errMsg=");
                sb2.append(message);
                sb2.append(", needRetry=");
                sb2.append(z);
                sb2.append(" , info=");
                sb2.append(th2);
                C197347123a.LIZ("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
                if (z) {
                    this.this$0.LJJL(i, i2 - 1, reqId);
                } else {
                    ToastUtil.LIZIZ(str, 0);
                }
                return Unit.INSTANCE;
            }
        }, 7));
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    public final void LJJJLZIJ(final String str, final EnjoyCardPayStatus enjoyCardPayStatus, final int i, final Function2<? super Boolean, ? super C2537209qB, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Disposable disposableSubscribe = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).getEnjoyCardInfo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS120S1200000_39(str, (String) onResult, (Function2<? super Boolean, ? super C2537209qB, Unit>) this, (CGEnjoyPlayProvider) 13), 7), new AConsumerS125S0100000_38((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider$queryEnjoyCardInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                C19758012Bz c19758012Bz;
                CGRuntimeProvider cGRuntimeProvider;
                AnonymousClass1258 anonymousClass1258LJJIJL;
                CloudGameDialogHelper cloudGameDialogHelper;
                Throwable th2 = th;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail to fetch enjoy card Info , error code: ");
                Intrinsics.checkNotNull(th2);
                sb.append(C19713611xr.LIZ(th2));
                C197347123a.LIZ("CGEnjoyPlayProvider", StringBuilderCache.release(sb));
                if ((C19713611xr.LIZ(th2) == 4014588 || (th2 instanceof NetworkErrorException)) && i > 0) {
                    C197347123a.LIZLLL("CGEnjoyPlayProvider", "retry to fetch enjoy card Info");
                    this.LJJJLZIJ(str, enjoyCardPayStatus, i - 1, onResult);
                } else {
                    onResult.invoke(Boolean.FALSE, null);
                    if (enjoyCardPayStatus == EnjoyCardPayStatus.SUCCESS && (c19758012Bz = this.a) != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ) != null) {
                        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11349d);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f11349f);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                        String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f11349b);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ3, "getString(...)");
                        String strLJIIJ4 = C826900WPd.LJIIJ(R.string.__res_0x7f11349c);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ4, "getString(...)");
                        cloudGameDialogHelper.LJIILL(strLJIIJ, strLJIIJ2, strLJIIJ3, "enjoy_card_info_query_fail", new C1758030vjy(strLJIIJ4, new ALambdaS870S0100000_39(anonymousClass1258LJJIJL, 344)));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 7));
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
