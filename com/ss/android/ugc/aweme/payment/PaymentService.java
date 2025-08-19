package com.ss.android.ugc.aweme.payment;

import X.C1692680u2Z;
import X.C1692790u2k;
import X.C1692860u2r;
import X.C1693290u3Y;
import X.C1695330u6q;
import X.C1A9D;
import X.C1CZ5;
import X.C1CZH;
import X.C1CZZ;
import X.C2236991CaE;
import X.InterfaceC1685090tqK;
import X.InterfaceC2236631CZe;
import X.InterfaceC2236701CZl;
import X.InterfaceC2237001CaF;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.payment.ability.IPaymentCommonAbilityProvider;
import com.ss.android.ugc.aweme.payment.ability.PaymentGrowthAdUnlockAbility;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.trace.TraceEventSenderImpl;
import com.ss.android.ugc.aweme.payment.trace.TraceMonitor;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentService implements IPaymentService, IPaymentInnerService {
    public static volatile PaymentService LIZJ;
    public final Map<String, InterfaceC1685090tqK> LIZ = new LinkedHashMap();
    public final HashMap<Class<? extends C1A9D>, C1A9D> LIZIZ = new HashMap<>();

    public static PaymentService LJIILL() {
        if (LIZJ == null) {
            synchronized (PaymentService.class) {
                if (LIZJ == null) {
                    LIZJ = new PaymentService();
                }
            }
        }
        return LIZJ;
    }

    public static IPaymentService LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentService.class, false);
        if (serviceFromMap != null) {
            return (IPaymentService) serviceFromMap;
        }
        return LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LJ() {
        InterfaceC2237001CaF interfaceC2237001CaF = new InterfaceC2237001CaF() { // from class: X.1CaC
            public final C2237011CaG LIZ;
            public final TraceEventSenderImpl LIZIZ;

            @Override // X.InterfaceC2237001CaF
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2237001CaF
            public final C2237011CaG LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2237001CaF
            public final TraceEventSenderImpl LIZIZ() {
                return this.LIZIZ;
            }

            {
                TraceEventSenderImpl traceEventSenderImpl = new TraceEventSenderImpl();
                this.LIZ = new C2237011CaG();
                this.LIZIZ = traceEventSenderImpl;
            }

            @Override // X.InterfaceC2237001CaF
            public final C2237021CaH getConfig() {
                C2237021CaH c2237021CaHLIZIZ;
                IPaymentInjectSettingService iPaymentInjectSettingServiceLIZLLL = PaymentInjectSettingService.LIZLLL();
                if (iPaymentInjectSettingServiceLIZLLL != null && (c2237021CaHLIZIZ = iPaymentInjectSettingServiceLIZLLL.LIZIZ()) != null) {
                    return c2237021CaHLIZIZ;
                }
                return new C2237021CaH(true, new C2237031CaI(0, 0), new C2237041CaJ(3, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true, true);
            }
        };
        boolean z = TraceMonitor.LIZ;
        synchronized (TraceMonitor.LIZLLL) {
            if (!TraceMonitor.LIZ) {
                TraceMonitor.LIZIZ = interfaceC2237001CaF;
                TraceMonitor.LIZJ = new C2236991CaE();
                TraceMonitor.LJIIJ = false;
                TraceMonitor.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TraceMonitor_init_handler");
                TraceMonitor.LJII = transmitHandler;
                TraceMonitor.LIZ = true;
            }
        }
    }

    public PaymentService() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_payment_ability_IPaymentCommonAbilityProvider = MonsterSingleTon.com_ss_android_ugc_aweme_payment_ability_IPaymentCommonAbilityProvider(false);
        if (setCom_ss_android_ugc_aweme_payment_ability_IPaymentCommonAbilityProvider != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_payment_ability_IPaymentCommonAbilityProvider, 10));
            Iterator it = setCom_ss_android_ugc_aweme_payment_ability_IPaymentCommonAbilityProvider.iterator();
            while (it.hasNext()) {
                Pair<Class<? extends C1A9D>, C1A9D> pairLIZ = ((IPaymentCommonAbilityProvider) it.next()).LIZ();
                pairLIZ.getSecond().LIZLLL(this.LIZ);
                arrayList.add(this.LIZIZ.put(pairLIZ.getFirst(), pairLIZ.getSecond()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LJFF(C1692790u2k c1692790u2k) {
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            interfaceC2236701CZl.LJFF(c1692790u2k);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final boolean LJII(Object obj) {
        VideoItemParams videoItemParams;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        return C1692680u2Z.LIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LJIIJ(C1692790u2k c1692790u2k) {
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            interfaceC2236701CZl.LJ(c1692790u2k);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            interfaceC2236701CZl.LIZ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LIZIZ(C1692860u2r refreshParam) {
        Intrinsics.checkNotNullParameter(refreshParam, "refreshParam");
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            interfaceC2236701CZl.LIZIZ(refreshParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            interfaceC2236701CZl.LIZJ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.IPaymentInnerService
    public final <T extends C1A9D> T LJIIIIZZ(Class<? extends C1A9D> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            if (!this.LIZIZ.containsKey(clazz) || this.LIZIZ.get(clazz) == null) {
                return null;
            }
            T t2 = (T) this.LIZIZ.get(clazz);
            if (t2 != null) {
                return t2;
            }
            throw new RuntimeException("getCommonAbility: 是不是传错东西进来了？ clazz=".concat(clazz.getName()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.pay19", "gcomabi1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final InterfaceC1685090tqK LJIILIIL(C1693290u3Y paymentParams) {
        Intrinsics.checkNotNullParameter(paymentParams, "paymentParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(paymentParams.LIZ.LIZ);
        sb.append('_');
        sb.append(paymentParams.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1685090tqK interfaceC1685090tqK = (InterfaceC1685090tqK) ((LinkedHashMap) this.LIZ).get(strRelease);
        if (interfaceC1685090tqK != null) {
            C1CZH c1czh = paymentParams.LIZLLL;
            if (c1czh != null) {
                interfaceC1685090tqK.LJJIFFI(c1czh);
            }
            return interfaceC1685090tqK;
        }
        PaymentBusinessManager paymentBusinessManager = new PaymentBusinessManager(paymentParams.LIZ, paymentParams.LIZIZ, new WeakReference(paymentParams.LIZJ), paymentParams.LJ, paymentParams.LIZLLL, this);
        this.LIZ.put(strRelease, paymentBusinessManager);
        return paymentBusinessManager;
    }

    @Override // com.ss.android.ugc.aweme.payment.IPaymentInnerService
    public final void LIZLLL(String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC1685090tqK> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(key);
        map.remove(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final InterfaceC1685090tqK LJI(String str, String entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Map<String, InterfaceC1685090tqK> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(entry);
        return (InterfaceC1685090tqK) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final boolean LJIIJJI(Aweme aweme, String str, Function2 requestCallback) {
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        InterfaceC2236701CZl interfaceC2236701CZl = (InterfaceC2236701CZl) LJIIIIZZ(InterfaceC2236701CZl.class);
        if (interfaceC2236701CZl != null) {
            return interfaceC2236701CZl.LJI(aweme, requestCallback);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final PaymentStatusMonitorHelper LJIIL(Activity activity, C1695330u6q c1695330u6q, String entranceKey, Map extraParams) {
        Intrinsics.checkNotNullParameter(entranceKey, "entranceKey");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        return new PaymentStatusMonitorHelper(activity, c1695330u6q, entranceKey, extraParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentService
    public final void LJIIIZ(C1693290u3Y paymentParams, final C1CZ5 paymentStatusListener, Map logMap, final Function1 loadCallback) {
        Intrinsics.checkNotNullParameter(paymentParams, "paymentParams");
        Intrinsics.checkNotNullParameter(paymentStatusListener, "paymentStatusListener");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        C1CZZ c1czz = new C1CZZ(paymentParams.LIZ, new WeakReference(paymentParams.LIZJ), null, null, new InterfaceC2236631CZe() { // from class: X.1CZC
            @Override // X.InterfaceC19517511Hm
            public final void LIZIZ(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJI(Long l) {
            }

            @Override // X.C1BZY
            public final void LJIIIIZZ(String eventType, Map<String, ? extends Object> map, Map<String, String> map2) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
            }

            @Override // X.InterfaceC2236631CZe
            public final void LJIILL() {
            }

            @Override // X.InterfaceC2236631CZe
            public final View LJIILLIIL() {
                return null;
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJIJI() {
            }

            @Override // X.C1BZY
            public final void LJIJJLI(String eventName, JSONObject category) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(category, "category");
            }

            @Override // X.InterfaceC2236631CZe
            public final void LJJIIZ() {
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC2236631CZe
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                paymentStatusListener.LJFF(params);
            }

            @Override // X.InterfaceC2236621CZd
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                paymentStatusListener.LJJ(params);
            }
        }, paymentParams.LJ);
        PaymentGrowthAdUnlockAbility paymentGrowthAdUnlockAbility = new PaymentGrowthAdUnlockAbility();
        paymentGrowthAdUnlockAbility.LJIIJ(c1czz);
        paymentGrowthAdUnlockAbility.onShow();
        paymentGrowthAdUnlockAbility.LJIIZILJ(logMap, Boolean.FALSE, false, new ALambdaS932S0100000_48(paymentStatusListener, 293), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.payment.PaymentService$directLoadAd$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                loadCallback.invoke(Boolean.valueOf(bool.booleanValue()));
                return Unit.INSTANCE;
            }
        });
    }
}
