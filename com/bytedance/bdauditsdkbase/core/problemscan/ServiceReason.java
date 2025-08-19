package com.bytedance.bdauditsdkbase.core.problemscan;

import X.C832730Weq;
import X.InterfaceC832530WeW;
import X.InterfaceC832770Weu;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS21S1001000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ServiceReason extends BroadcastReceiver implements InterfaceC832530WeW {
    public AsyncContext _async_context;
    public static final ServiceReason h = new ServiceReason();
    public static final String a = "TIMON_PROCESS_KILLER_SERVICE_REASON";
    public static final int b = 1;
    public static final int c = 2;
    public static final String d = "com.bytedance.bdauditsdkbase.core.problemscan.SERVICE_REASON_CLEAR";
    public static final Map<String, Integer> e = new LinkedHashMap();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(24));

    public static InterfaceC832770Weu LIZJ() {
        return (InterfaceC832770Weu) g.getValue();
    }

    public static void LIZ(final String str) {
        if (!f.get()) {
            return;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LJ(5000L, new Function0<Unit>() { // from class: com.bytedance.bdauditsdkbase.core.problemscan.ServiceReason$dump$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str2 = str;
                if (str2 != null) {
                    ServiceReason serviceReason = ServiceReason.h;
                    Integer num = (Integer) ((LinkedHashMap) ServiceReason.e).get(str2);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        serviceReason.getClass();
                        int i = iIntValue | ServiceReason.LIZJ().getInt(str, 0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Reason  dump name:");
                        sb.append(str);
                        sb.append(" newReason: ");
                        sb.append(i);
                        C832730Weq.LIZ(StringBuilderCache.release(sb));
                        ServiceReason.LIZJ().putInt(str, i);
                    }
                } else {
                    for (Map.Entry entry : ((LinkedHashMap) ServiceReason.e).entrySet()) {
                        ServiceReason.h.getClass();
                        int i2 = ServiceReason.LIZJ().getInt((String) entry.getKey(), 0) | ((Number) entry.getValue()).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Reason  dump name:");
                        sb2.append((String) entry.getKey());
                        sb2.append(", newReason: ");
                        sb2.append(i2);
                        C832730Weq.LIZ(StringBuilderCache.release(sb2));
                        ServiceReason.LIZJ().putInt((String) entry.getKey(), i2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reason name:");
        sb.append(str);
        sb.append(", newReason: ");
        sb.append(i);
        C832730Weq.LIZ(StringBuilderCache.release(sb));
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZLLL(new ALambdaS21S1001000_20(str, i, 1));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if (intent == null) {
                action = null;
            } else {
                action = intent.getAction();
            }
            if (Intrinsics.areEqual(action, d)) {
                LIZ(null);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC832530WeW
    public final Pair LIZIZ(Method method, Object[] objArr) {
        String className;
        String className2;
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -379822753:
                    if (name.equals("bindIsolatedService")) {
                    }
                    break;
                case 1342909549:
                    if (name.equals("bindServiceInstance")) {
                    }
                    break;
                case 1418030008:
                    if (name.equals("bindService")) {
                    }
                    break;
                case 1849706483:
                    if (name.equals("startService") && objArr.length >= 2) {
                        Object obj = objArr[1];
                        if (obj != null) {
                            ComponentName component = ((Intent) obj).getComponent();
                            if (component != null && (className2 = component.getClassName()) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Reason method:");
                                sb.append(method.getName());
                                sb.append("  name:");
                                sb.append(className2);
                                sb.append(" newReason:");
                                sb.append(b);
                                C832730Weq.LIZ(StringBuilderCache.release(sb));
                                LIZLLL(c, className2);
                                break;
                            } else {
                                return new Pair(Boolean.FALSE, null);
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.content.Intent");
                        }
                    }
                    break;
            }
            if (objArr.length >= 3) {
                Object obj2 = objArr[2];
                if (obj2 != null) {
                    ComponentName component2 = ((Intent) obj2).getComponent();
                    if (component2 != null && (className = component2.getClassName()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Reason method:");
                        sb2.append(method.getName());
                        sb2.append("  name:");
                        sb2.append(className);
                        sb2.append(" newReason:");
                        int i = b;
                        sb2.append(i);
                        C832730Weq.LIZ(StringBuilderCache.release(sb2));
                        LIZLLL(i, className);
                    } else {
                        return new Pair(Boolean.FALSE, null);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.content.Intent");
                }
            }
        }
        return new Pair(Boolean.FALSE, null);
    }
}
