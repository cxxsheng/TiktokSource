package com.ss.android.ugc.aweme.video.experiment;

import X.C01GB;
import X.C02EF;
import X.C02ER;
import X.C02ES;
import X.C02F2;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.ABMockCacheOpt;
import com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LaunchABKevaOpt {
    public static final AtomicInteger LIZ;
    public static int LIZIZ;
    public static final ConcurrentHashMap<String, Integer> LIZJ;

    static {
        new Gson();
        LIZ = new AtomicInteger(2);
        LIZIZ = 2;
        LIZJ = new ConcurrentHashMap<>(2048);
    }

    public static void LIZ() {
        if (LIZ.get() != 0) {
            return;
        }
        LIZIZ = 0;
        PlayerJatoExpKt.LIZIZ((LaunchABKevaOpt$getAllCacheValue$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Enumeration<String> enumerationKeys = LaunchABKevaOpt.LIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
                final ArrayList list = Collections.list(enumerationKeys);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                C02ES c02es = new C02ER() { // from class: X.02ES

                    @Group(isDefault = true, value = "默认配置")
                    public static final long LIZIZ = 30000003;

                    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                    public final String kevaKey() {
                        return "player_launch_ab_from_keva_config";
                    }

                    @Override // X.C02ER
                    /* renamed from: LIZ */
                    public final Long getDefValue() {
                        return Long.valueOf(LIZIZ);
                    }

                    @Override // X.C02ER, com.ss.android.ugc.aweme.player.ab.LaunchOpt
                    public final /* bridge */ /* synthetic */ Long getDefValue() {
                        return getDefValue();
                    }

                    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
                    public final Long abValue() {
                        return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_launch_ab_from_keva_config", 31744, 30000003L));
                    }
                };
                long jLongValue = c02es.getValue().longValue() % ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Observable.interval(jLongValue, timeUnit).delay(c02es.getValue().longValue() / ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit).take(list.size()).map(new Function(new Function1<Long, String>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1$dispose$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(Long l) {
                        Long it = l;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return list.get((int) it.longValue());
                    }
                }) { // from class: X.02Kt
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function, "function");
                        this.a = function;
                    }

                    @Override // io.reactivex.functions.Function
                    public final /* synthetic */ Object apply(Object obj) {
                        return this.a.invoke(obj);
                    }
                }).doOnSubscribe(new Consumer(new Function1<Disposable, Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1$dispose$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Disposable disposable) {
                        return Unit.INSTANCE;
                    }
                }) { // from class: X.02Ks
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function, "function");
                        this.a = function;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                }).doOnComplete(new Action() { // from class: X.02K0
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        LaunchABKevaOpt.LIZJ.clear();
                    }
                }).subscribe(new Consumer((LaunchABKevaOpt$getAllCacheValue$1$dispose$4) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1$dispose$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        final String str2 = str;
                        PlayerJatoExpKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1$dispose$4.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C02EF c02ef = C02EF.LJIIIIZZ;
                                String str3 = str2;
                                Intrinsics.checkNotNull(str3);
                                c02ef.getClass();
                                C02EF.LJIIIZ(str3);
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }) { // from class: X.02Ks
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function, "function");
                        this.a = function;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                }, new Consumer((LaunchABKevaOpt$getAllCacheValue$1$dispose$5) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getAllCacheValue$1$dispose$5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        return Unit.INSTANCE;
                    }
                }) { // from class: X.02Ks
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function, "function");
                        this.a = function;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "player_launch_ab_from_keva") || LIZIZ == 0) {
            return false;
        }
        return C01GB.LIZ.getValue().booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2.INSTANCE, key, z);
    }

    @JvmStatic
    public static final double LIZJ(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2.INSTANCE, key, d);
    }

    @JvmStatic
    public static final float LIZLLL(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2.INSTANCE, key, f);
    }

    @JvmStatic
    public static final int LJ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2.INSTANCE, key, i);
    }

    @JvmStatic
    public static final long LJFF(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, key, j);
    }

    @JvmStatic
    public static final String LJI(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        LIZJ.put(key, 0);
        if (ABMockCacheOpt.LIZ()) {
            ConfigCacheManager.LIZ(key);
        }
        String strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, key, defValue);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue, "getStringValue(...)");
        return strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue;
    }

    @JvmStatic
    public static final Object LJII(final String key, final Class clazz, final Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LIZJ.put(key, 0);
        return PlayerJatoExpKt.LIZ(obj, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.video.experiment.LaunchABKevaOpt$getValue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                if (ABMockCacheOpt.LIZ()) {
                    Object obj2 = ConfigCacheManager.LIZ;
                    ConfigCacheManager.LIZ(key);
                }
                Object objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2.INSTANCE, key, clazz);
                if (objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue == null) {
                    return obj;
                }
                return objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue;
            }
        });
    }
}
