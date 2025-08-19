package com.bytedance.android.xferrari.network;

import X.C1816460xGD;
import X.C1818000xIh;
import X.C1822620xQ9;
import X.C1824690xTU;
import X.C1827040xXH;
import X.C1827050xXI;
import X.C1827060xXJ;
import X.C2387191IQg;
import X.InterfaceC1827100xXN;
import Y.AConsumerS123S0100000_36;
import Y.AOSubscribeS4S2300000_36;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.retry.IRetryService;
import com.bytedance.android.xr.impl.network.XQHostNetworkManagerImpl;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS0S2420000_36;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS33S0310000_36;
import kotlin.jvm.internal.ALambdaS60S0210000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes31.dex */
public final class XQNetworkUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(24));

    public static XQHostNetwork LJII(String str) {
        IXQHostNetworkManager iXQHostNetworkManagerLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQHostNetworkManager.class, false);
        if (serviceFromMap != null) {
            iXQHostNetworkManagerLIZLLL = (IXQHostNetworkManager) serviceFromMap;
        } else {
            iXQHostNetworkManagerLIZLLL = XQHostNetworkManagerImpl.LIZLLL();
        }
        if (iXQHostNetworkManagerLIZLLL != null) {
            iXQHostNetworkManagerLIZLLL.LIZIZ(str);
            return iXQHostNetworkManagerLIZLLL.LIZ(str);
        }
        return null;
    }

    public static void LJIIIIZZ(int i, String str) {
        if (i != 8400 && i != 8401) {
            if (SmartRouter.canOpen(str)) {
                SmartRouter.buildRoute(XQContext.INSTANCE.getContextSecurity(), str).open();
                return;
            }
            return;
        }
        XrtcHostServiceImpl.LJIJJLI().LIZJ(i);
    }

    public static Object LJI(C1827040xXH c1827040xXH, INetworkCallBack iNetworkCallBack, Type type) {
        Class cls;
        if (type != null) {
            Gson gson = (Gson) LIZ.getValue();
            byte[] bArr = c1827040xXH.LIZJ;
            Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
            return GsonProtectorUtils.fromJson(gson, new String(bArr, Charsets.UTF_8), type);
        }
        try {
            Type type2 = iNetworkCallBack.getClass().getGenericInterfaces()[0];
            Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
            Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) type3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.xf.n.xqn", "grea1ty", "java/lang/Throwable", ProfileManager.VERSION);
            cls = null;
        }
        Gson gson2 = (Gson) LIZ.getValue();
        byte[] bArr2 = c1827040xXH.LIZJ;
        Intrinsics.checkNotNullExpressionValue(bArr2, "getBody(...)");
        return GsonProtectorUtils.fromJson(gson2, new String(bArr2, Charsets.UTF_8), cls);
    }

    public static void LIZ(INetworkCallBack iNetworkCallBack, C1824690xTU c1824690xTU, List list, boolean z) {
        if (z) {
            C1822620xQ9.LIZLLL(new ALambdaS310S0300000_36(iNetworkCallBack, (INetworkCallBack<Object>) c1824690xTU, (C1824690xTU) list, (List<? extends XQNameValuePair>) 1));
        } else {
            iNetworkCallBack.onError(c1824690xTU, list);
        }
    }

    public static void LIZIZ(final String domain, final List headers, final C1816460xGD callback, final Type type) {
        final String str = "/aweme/janus/im/voip/cold_pull/v1/";
        final Object obj = null;
        final boolean z = true;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1822620xQ9.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.xferrari.network.XQNetworkUtils$executGetWithJson$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Object obj2 = obj;
                if (obj2 == null || !(obj2 instanceof Map)) {
                    Lazy lazy = XQNetworkUtils.LIZ;
                    XQNetworkUtils.LIZJ(domain, str, headers, callback, type, z);
                } else {
                    Lazy lazy2 = XQNetworkUtils.LIZ;
                    XQNetworkUtils.LIZJ(domain, str, headers, callback, type, z);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(String domain, List headers, Object obj, C1818000xIh callback, Type type) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1822620xQ9.LIZJ(new ALambdaS0S2420000_36(obj, domain, "/aweme/v3/toast/config/", headers, callback, type, false, true, 0));
    }

    public static void LIZJ(String domain, final String path, final List list, INetworkCallBack callback, Type type, boolean z) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final XQHostNetwork xQHostNetworkLJII = LJII(domain);
        if (xQHostNetworkLJII == null) {
            LIZ(callback, new C1824690xTU(-1, "no network impl", "当前网络不可用", 0, null, null, 48), null, z);
        } else {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0xzj
                public final /* synthetic */ List<XQNameValuePair> LIZLLL = null;

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C1827040xXH> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onNext(xQHostNetworkLJII.get(path, list, this.LIZLLL).execute());
                    it.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS60S0210000_36(callback, (INetworkCallBack<Object>) z, (boolean) type, (Type) 0), 1), new AConsumerS123S0100000_36((Function1) new ALambdaS104S0110000_36(callback, (INetworkCallBack<Object>) z, false), 1));
        }
    }

    public static void LJFF(String domain, String path, List headers, Object obj, INetworkCallBack callback, Type type, boolean z, int i) {
        boolean z2 = z;
        Type type2 = type;
        if ((i & 32) != 0) {
            type2 = null;
        }
        if ((i & 128) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1822620xQ9.LIZJ(new ALambdaS0S2420000_36(obj, domain, path, headers, callback, type2, false, z2, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0xXG] */
    public static void LIZLLL(String domain, final String path, final List headers, final String mediaType, final byte[] body, final INetworkCallBack callback, final Type type, boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final XQHostNetwork xQHostNetworkLJII = LJII(domain);
        if (xQHostNetworkLJII == null) {
            LIZ(callback, new C1824690xTU(-1, "no network impl", "当前网络不可用", 0, null, null, 48), null, z2);
            return;
        }
        if (!z) {
            Observable.create(new AOSubscribeS4S2300000_36(xQHostNetworkLJII, path, headers, mediaType, body, 0)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS60S0210000_36(callback, (INetworkCallBack<Object>) z2, (boolean) type, (Type) 1), 1), new AConsumerS123S0100000_36((Function1) new ALambdaS104S0110000_36(callback, (INetworkCallBack<Object>) z2, true), 1));
            return;
        }
        C2387191IQg c2387191IQg = C1827050xXI.LIZ;
        IRetryService iRetryService = (IRetryService) ((HashMap) C1827060xXJ.LIZ.LIZ).get("av_video_api");
        ?? r3 = new InterfaceC1827100xXN() { // from class: X.0xXG
            @Override // X.InterfaceC1827100xXN
            public final Flowable LIZ() {
                BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                Observable.create(new AOSubscribeS4S2300000_36(xQHostNetworkLJII, path, headers, mediaType, body, 1)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS33S0310000_36((INetworkCallBack) callback, (INetworkCallBack<Object>) z2, (boolean) behaviorSubjectCreate, (BehaviorSubject<Boolean>) type, (Type) 0), 1), new AConsumerS123S0100000_36((Function1) new ALambdaS60S0210000_36((INetworkCallBack) callback, (INetworkCallBack<Object>) z2, (boolean) behaviorSubjectCreate, (BehaviorSubject<Boolean>) 2), 1));
                return behaviorSubjectCreate.toFlowable(BackpressureStrategy.DROP);
            }
        };
        synchronized (c2387191IQg) {
            c2387191IQg.LIZ(iRetryService, r3);
        }
    }
}
