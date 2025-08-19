package com.bytedance.ies.bullet.redirect.interceptors;

import X.C0M5C;
import X.C1F5P;
import X.C2301611EwG;
import X.C2305251F5c;
import X.C2305261F5d;
import X.C2305271F5e;
import X.C2305341F5l;
import Y.AConsumerS137S0100000_50;
import Y.AOSubscribeS763S0100000_12;
import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.redirect.data.GeckoCDNSource;
import com.bytedance.ies.bullet.redirect.data.RedirectSettingsData;
import com.bytedance.ies.bullet.redirect.interceptors.GeckoCDNInterceptor;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class GeckoCDNInterceptor implements C0M5C {
    public final C2305341F5l LIZ;
    public volatile RedirectSettingsData LIZIZ;
    public final Lazy LIZJ;
    public Disposable LIZLLL;
    public final GeckoCDNSource LJ;
    public final Object LJFF;

    public final void LIZLLL() {
        HybridLogger.INSTANCE.i("AnnieXRedirectTag", "start refresh", null, null);
        GeckoCDNSource geckoCDNSource = this.LJ;
        geckoCDNSource.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(geckoCDNSource, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "fun provide(): Observabl…omplete()\n        }\n    }");
        observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50(this, 22), new Consumer() { // from class: X.04Yl
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public final void LIZIZ() {
        Long lLIZIZ;
        C2305251F5c annieXRedirectConfig = ((IBulletSettings) this.LIZJ.getValue()).getAnnieXRedirectConfig();
        if (annieXRedirectConfig != null && (lLIZIZ = annieXRedirectConfig.LIZIZ()) != null && lLIZIZ.longValue() > 0) {
            Disposable disposable = this.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            long jLongValue = lLIZIZ.longValue();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            ObjectHelper.requireNonNull(timeUnit, "unit is null");
            ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
            ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, 10L), Math.max(0L, jLongValue), timeUnit, schedulerComputation);
            RxJavaPlugins.onAssembly(observableInterval);
            this.LIZLLL = observableInterval.subscribe(new AConsumerS137S0100000_50(this, 21));
            return;
        }
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 == null) {
            return;
        }
        disposable2.dispose();
    }

    public final RedirectSettingsData LIZJ() {
        SharedPreferences sharedPreferences;
        String jsonString;
        getClass();
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "annie_redirect", 0);
        } else {
            sharedPreferences = null;
        }
        if (sharedPreferences != null && (jsonString = sharedPreferences.getString("redirect_rules", "")) != null && jsonString.length() != 0) {
            RedirectSettingsData.Companion.getClass();
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                RedirectSettingsData redirectSettingsData = new RedirectSettingsData(jSONObject.optJSONObject("redirectRules"), jSONObject.optJSONObject("commonConfig"), jSONObject.optString("geckoCDNVersion"), jSONObject.optLong("settingsDataInitTime"));
                HybridLogger.INSTANCE.i("AnnieXRedirectTag", "settings use disk cache", null, null);
                this.LIZIZ = redirectSettingsData;
                LIZLLL();
                return redirectSettingsData;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.red8.dat.red39", "fj", "java/lang/Exception", ProfileManager.VERSION);
                sharedPreferences.edit().remove("redirect_rules").apply();
            }
        }
        return null;
    }

    public GeckoCDNInterceptor(C2305341F5l diskStorage, String str) {
        Intrinsics.checkNotNullParameter(diskStorage, "diskStorage");
        this.LIZ = diskStorage;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(159));
        GeckoCDNSource geckoCDNSource = new GeckoCDNSource();
        geckoCDNSource.LIZ = str;
        this.LJ = geckoCDNSource;
        this.LJFF = new Object();
        IndividualManager.obtainManager("Bullet").registerListener(new SettingsUpdateListener() { // from class: X.1F5b
            @Override // com.bytedance.news.common.settings.SettingsUpdateListener
            public final void onSettingsUpdate(SettingsData settingsData) {
                this.LIZ.LIZIZ();
            }
        }, false);
    }

    @Override // X.C0M5C
    public final void LIZ(final C1F5P info, final Function1<? super C2301611EwG, Unit> success, final Function2<? super Integer, ? super String, Unit> fail) {
        RedirectSettingsData redirectSettingsDataLIZJ;
        C2305271F5e c2305271F5e;
        C2305261F5d c2305261F5d;
        C2305261F5d c2305261F5d2;
        int iIntValue;
        C2305261F5d c2305261F5d3;
        C2305261F5d c2305261F5d4;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        synchronized (this.LJFF) {
            redirectSettingsDataLIZJ = this.LIZIZ;
            if (redirectSettingsDataLIZJ != null) {
                HybridLogger.INSTANCE.i("AnnieXRedirectTag", "settings use memory cache", null, null);
                if (redirectSettingsDataLIZJ.isExpired()) {
                    LIZLLL();
                }
                C2305271F5e c2305271F5e2 = info.LJFF;
                if (c2305271F5e2 != null && (c2305261F5d4 = c2305271F5e2.LIZ) != null) {
                    c2305261F5d4.LIZLLL("memory");
                }
            } else {
                redirectSettingsDataLIZJ = LIZJ();
                if (redirectSettingsDataLIZJ != null && (c2305271F5e = info.LJFF) != null && (c2305261F5d = c2305271F5e.LIZ) != null) {
                    c2305261F5d.LIZLLL("disk");
                }
            }
        }
        if (redirectSettingsDataLIZJ != null) {
            C2305271F5e c2305271F5e3 = info.LJFF;
            if (c2305271F5e3 != null && (c2305261F5d3 = c2305271F5e3.LIZ) != null) {
                String geckoCDNVersion = redirectSettingsDataLIZJ.getGeckoCDNVersion();
                if (geckoCDNVersion == null) {
                    geckoCDNVersion = "";
                }
                c2305261F5d3.LJ(geckoCDNVersion);
            }
            C2301611EwG targetInfoWithEntryKey = redirectSettingsDataLIZJ.getTargetInfoWithEntryKey(info);
            Integer num = targetInfoWithEntryKey.LIZIZ;
            if (num != null && num.intValue() == 0) {
                success.invoke(targetInfoWithEntryKey);
                return;
            }
            Integer num2 = targetInfoWithEntryKey.LIZIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = -1;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            String str = targetInfoWithEntryKey.LIZJ;
            if (str == null) {
                str = "";
            }
            fail.invoke(numValueOf, str);
            return;
        }
        C2305271F5e c2305271F5e4 = info.LJFF;
        if (c2305271F5e4 != null && (c2305261F5d2 = c2305271F5e4.LIZ) != null) {
            c2305261F5d2.LIZLLL("remote");
        }
        GeckoCDNSource geckoCDNSource = this.LJ;
        geckoCDNSource.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(geckoCDNSource, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "fun provide(): Observabl…omplete()\n        }\n    }");
        observableCreate.subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.1F5Z
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int iIntValue2;
                C2305261F5d c2305261F5d5;
                RedirectSettingsData it = (RedirectSettingsData) obj;
                GeckoCDNInterceptor geckoCDNInterceptor = this.a;
                synchronized (geckoCDNInterceptor.LJFF) {
                    C2305341F5l c2305341F5l = geckoCDNInterceptor.LIZ;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    c2305341F5l.getClass();
                    Schedulers.io().scheduleDirect(new RunnableC2305231F5a(it));
                    geckoCDNInterceptor.LIZIZ = it;
                }
                C2301611EwG targetInfoWithEntryKey2 = it.getTargetInfoWithEntryKey(info);
                C2305271F5e c2305271F5e5 = info.LJFF;
                if (c2305271F5e5 != null && (c2305261F5d5 = c2305271F5e5.LIZ) != null) {
                    String geckoCDNVersion2 = it.getGeckoCDNVersion();
                    if (geckoCDNVersion2 == null) {
                        geckoCDNVersion2 = "";
                    }
                    c2305261F5d5.LJ(geckoCDNVersion2);
                }
                Integer num3 = targetInfoWithEntryKey2.LIZIZ;
                if (num3 != null && num3.intValue() == 0) {
                    success.invoke(targetInfoWithEntryKey2);
                    return;
                }
                Function2<Integer, String, Unit> function2 = fail;
                Integer num4 = targetInfoWithEntryKey2.LIZIZ;
                if (num4 != null) {
                    iIntValue2 = num4.intValue();
                } else {
                    iIntValue2 = -1;
                }
                Integer numValueOf2 = Integer.valueOf(iIntValue2);
                String str2 = targetInfoWithEntryKey2.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                function2.invoke(numValueOf2, str2);
            }
        }, new Consumer() { // from class: X.01bv
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Function2<Integer, String, Unit> function2 = fail;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Gecko CDN request fail, ");
                sb.append(((Throwable) obj).getMessage());
                function2.invoke(2, StringBuilderCache.release(sb));
            }
        });
    }
}
