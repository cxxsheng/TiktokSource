package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC1418470muI;
import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.AnonymousClass1268;
import X.C028H;
import X.C129D;
import X.C197347123a;
import X.C19758012Bz;
import X.C786300Um9;
import X.InterfaceC197421125w;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGGameContainerLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGXplayLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.jsb.utils.JsbRegisterRecordType;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "已废弃，请使用CGLynxProvider，待遗留lynx页面迁移到通用容器后删除")
/* loaded from: classes35.dex */
public final class CloudGameHybridHelper extends AbstractC197420125v {
    public static final /* synthetic */ int f = 0;
    public final ConcurrentHashMap<String, WeakReference<HybridCard>> c;
    public final AnonymousClass1268 d;
    public final BehaviorSubject<Boolean> e;

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        AnonymousClass1268 anonymousClass1268 = this.d;
        int value = CGXplayLifeCycle.FIRST_FRAME.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("success", true));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo16", "oplfirfra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, false);
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        C197347123a.LIZLLL("CloudGameHybridHelper", "On Cloud Game Restart");
        this.d.LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.DESTROY.getValue(), null, false);
        this.d.LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.CREATE.getValue(), null, false);
        LJIIJ();
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        int iHashCode;
        C197347123a.LIZLLL("CloudGameHybridHelper", "On Cloud Game Clear");
        this.d.LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.DESTROY.getValue(), null, false);
        this.d.LIZ(null);
        LJIIJ();
        if (!C129D.LIZ.getValue().LJ()) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null) {
                iHashCode = interfaceC197421125w.hashCode();
            } else {
                iHashCode = 0;
            }
            C786300Um9.LIZLLL(String.valueOf(iHashCode), JsbRegisterRecordType.ACTIVITY);
        }
        this.e.onComplete();
    }

    public final void LJIIJ() {
        HybridCard hybridCard;
        Enumeration<String> enumerationKeys = this.c.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys);
        while (it.hasNext()) {
            String str = (String) it.next();
            WeakReference<HybridCard> weakReference = this.c.get(str);
            if (weakReference != null && (hybridCard = weakReference.get()) != null) {
                hybridCard.release();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release Lynx resource， resource key： ");
            sb.append(str);
            C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb));
        }
        this.c.clear();
    }

    @Override // X.AbstractC197420125v
    public final void LJI(boolean z) {
        if (z) {
            this.d.LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_DID_APPEAR.getValue(), null, false);
        } else {
            this.d.LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_DID_DISAPPEAR.getValue(), null, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameHybridHelper(AnonymousClass1258 middleWire) {
        C19758012Bz c19758012BzLJJJJLI;
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new ConcurrentHashMap<>();
        InterfaceC197421125w interfaceC197421125w = middleWire.LIZ;
        if (interfaceC197421125w != null) {
            c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI();
        } else {
            c19758012BzLJJJJLI = null;
        }
        this.d = new AnonymousClass1268(c19758012BzLJJJJLI);
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.e = behaviorSubjectCreateDefault;
    }

    public final HybridCard LJIIL(String str) {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        HybridCard hybridCard = null;
        if (z) {
            return null;
        }
        String strLIZ = C028H.LIZ(str, true);
        WeakReference<HybridCard> weakReference = this.c.get(strLIZ);
        if (weakReference != null) {
            hybridCard = weakReference.get();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get lynx cache, resource key： ");
        sb.append(strLIZ);
        sb.append("， hasCache： ");
        if (hybridCard != null) {
            z2 = true;
        }
        sb.append(z2);
        C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb));
        return hybridCard;
    }

    public final void LJIILIIL(String gameId) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        if (C129D.LIZ.getValue().LJ()) {
            C197347123a.LIZLLL("CloudGameHybridHelper", "cloud game jsb is register in runtime provider");
            return;
        }
        C197347123a.LIZLLL("CloudGameHybridHelper", "Cloud Game Common JSB Registered");
        JsbRegisterRecordType jsbRegisterRecordType = JsbRegisterRecordType.ACTIVITY;
        C786300Um9.LIZJ(jsbRegisterRecordType);
        AbstractC1418470muI abstractC1418470muI = new AbstractC1418470muI() { // from class: X.128E
            @Override // X.AbstractC1418470muI
            public final Map LIZ(C1418110mti manager) {
                C19758012Bz c19758012BzLJJJJLI;
                Intrinsics.checkNotNullParameter(manager, "manager");
                InterfaceC197421125w interfaceC197421125w = this.LIZ.a.LIZ;
                if (interfaceC197421125w != null) {
                    c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI();
                } else {
                    c19758012BzLJJJJLI = null;
                }
                final WeakReference weakReference = new WeakReference(c19758012BzLJJJJLI);
                return MapsKt__MapsKt.mapOf(TuplesKt.to("jumpFullXPlay", new BaseStatefulMethod.Provider() { // from class: X.124J
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C124G(weakReference);
                    }
                }), TuplesKt.to("getXplayRunningParam", new BaseStatefulMethod.Provider() { // from class: X.128W
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C197495128s(weakReference);
                    }
                }), TuplesKt.to("xplayPanelEvent", new BaseStatefulMethod.Provider() { // from class: X.128C
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C125X(weakReference);
                    }
                }), TuplesKt.to("xplaySecondaryPanelEvent", new BaseStatefulMethod.Provider() { // from class: X.128D
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C197409125k(weakReference);
                    }
                }), TuplesKt.to("getXplayPanelVisibility", new BaseStatefulMethod.Provider() { // from class: X.0PHt
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C646540PHl(weakReference);
                    }
                }), TuplesKt.to("exitXPlay", new BaseStatefulMethod.Provider() { // from class: X.0mmD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413440mmB();
                    }
                }), TuplesKt.to("getXplayCollectState", new BaseStatefulMethod.Provider() { // from class: X.128G
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C127N(weakReference);
                    }
                }), TuplesKt.to("getXplayResolutionInfo", new BaseStatefulMethod.Provider() { // from class: X.128Y
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C128Z(weakReference);
                    }
                }), TuplesKt.to("xplayExitGuideHandleResult", new BaseStatefulMethod.Provider() { // from class: X.0PKG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PKE(weakReference);
                    }
                }), TuplesKt.to("cg.getDebugResidentShowList", new BaseStatefulMethod.Provider() { // from class: X.0PHp
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C646530PHk(weakReference);
                    }
                }), TuplesKt.to("cg.updateDebugResidentShowState", new BaseStatefulMethod.Provider() { // from class: X.0PKW
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PKT(weakReference);
                    }
                }), TuplesKt.to("xplayCloseExitGuidePage", new BaseStatefulMethod.Provider() { // from class: X.0PKC
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PKA(weakReference);
                    }
                }), TuplesKt.to("xplayExitGuideAddShortcut", new BaseStatefulMethod.Provider() { // from class: X.0PHz
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C646660PHx(weakReference);
                    }
                }), TuplesKt.to("game.getXplayGamePackageScript", new BaseStatefulMethod.Provider() { // from class: X.128R
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C129Z(weakReference);
                    }
                }), TuplesKt.to("cg.xplayFloatViewEvent", new BaseStatefulMethod.Provider() { // from class: X.128B
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C126V(weakReference);
                    }
                }), TuplesKt.to("xplayRotateEvent", new BaseStatefulMethod.Provider() { // from class: X.128T
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C128U(weakReference);
                    }
                }));
            }
        };
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        AnonymousClass1208.LIZ(HostProxy.getHostService().getBrowserService().LJLJL(abstractC1418470muI).subscribe(), compositeDisposable);
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("cloudPanelInstallClick").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn, AFLambdaS397S0000000_39.get$arr$(165)), compositeDisposable);
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("exitGuideInstallClick").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn2, AFLambdaS397S0000000_39.get$arr$(166)), compositeDisposable);
        Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("showXplayToast").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 398)), compositeDisposable);
        Observable<GamecpSubscriberJsEvent> observableObserveOn4 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("receiveDebugMenuMsg").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn4, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn4, new ALambdaS923S0100000_39(this, 399)), compositeDisposable);
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null) {
            iHashCode = interfaceC197421125w.hashCode();
        } else {
            iHashCode = 0;
        }
        C786300Um9.LIZ(String.valueOf(iHashCode), compositeDisposable, jsbRegisterRecordType);
        this.e.onNext(Boolean.TRUE);
    }

    public final void LJIILL(String str, HybridCard hybridCard) {
        if (str != null && str.length() != 0 && hybridCard != null) {
            String strLIZ = C028H.LIZ(str, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set lynx cache, resource key： ");
            sb.append(strLIZ);
            C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb));
            this.c.put(strLIZ, new WeakReference<>(hybridCard));
        }
    }

    public final HybridCard LJIIJJI(final String str, final CommonLifecycle commonLifecycle) {
        Context context;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        if (str == null || str.length() == 0 || context == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create lynx card, schema： ");
        sb.append(str);
        C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb));
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return browserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.126Y
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onJsbRegistered() {
                C197347123a.LIZLLL("CloudGameHybridHelper", "onJsbRegistered");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onJsbRegistered();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadSuccess url: ");
                sb2.append(str);
                C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb2));
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLoadSuccess(view);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFallBack, errorCode: ");
                sb2.append(i);
                sb2.append(", errorMessage: ");
                sb2.append(errorMessage);
                C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb2));
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    return commonLifecycle2.onFallback(i, errorMessage);
                }
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str2, String str3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadFail url: ");
                sb2.append(str2);
                sb2.append(" reason: ");
                sb2.append(str3);
                C197347123a.LIZ("CloudGameHybridHelper", StringBuilderCache.release(sb2));
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLoadFail(view, str2, str3);
                }
            }
        });
    }

    public final void LJIILJJIL(String str, boolean z) {
        WeakReference<HybridCard> weakReference;
        HybridCard hybridCard;
        if (str != null && str.length() != 0) {
            String strLIZ = C028H.LIZ(str, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove lynx cache, resource key： ");
            sb.append(strLIZ);
            sb.append(", needRelease: ");
            sb.append(z);
            C197347123a.LIZLLL("CloudGameHybridHelper", StringBuilderCache.release(sb));
            if (z && (weakReference = this.c.get(strLIZ)) != null && (hybridCard = weakReference.get()) != null) {
                hybridCard.release();
            }
            this.c.remove(strLIZ);
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) {
        String businessExtra;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.CloudGameState cloudGameState;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w == null || (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) == null || (cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState()) == null || (businessExtra = cloudGameState.getBusinessExtra()) == null) {
            businessExtra = "";
        }
        AnonymousClass1268 anonymousClass1268 = this.d;
        int value = CGXplayLifeCycle.INIT.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("initResult", z);
            jSONObject.put("businessExtra", businessExtra);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errorCode", num);
            jSONObject2.put("errorMsg", str);
            Result.m1866constructorimpl(jSONObject.put("errorInfo", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo16", "oinres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, false);
    }
}
