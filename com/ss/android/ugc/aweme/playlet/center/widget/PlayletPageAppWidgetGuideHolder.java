package com.ss.android.ugc.aweme.playlet.center.widget;

import X.C1114040ezH;
import X.C1114050ezI;
import X.C1114060ezJ;
import X.C1114070ezK;
import X.C1114080ezL;
import X.C781610Uea;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S0101000_25;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.ALambdaS86S1200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletPageAppWidgetGuideHolder {
    public final Function0<SeriesStructV2> LIZ = null;
    public Disposable LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_app_widget_v2_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final void LIZLLL() {
        int iLIZJ;
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
        int i = 1;
        if (!DateUtils.isToday(LIZIZ().getLong("store_date", 0L))) {
            LIZIZ().storeLong("store_date", System.currentTimeMillis());
        } else {
            i = 1 + LIZIZ().getInt("opened_playlet_page_times", 0);
        }
        LIZIZ().storeInt("opened_playlet_page_times", i);
        Lazy lazy = PlayletAppWidgetGuideV2Setting.LIZIZ;
        if (i < ((C1114060ezJ) lazy.getValue()).LIZ() || (iLIZJ = ((C1114060ezJ) lazy.getValue()).LIZJ()) <= 0) {
            return;
        }
        LIZ("playlet_series", new ALambdaS127S0101000_25(this, iLIZJ, 1));
    }

    public PlayletPageAppWidgetGuideHolder(int i) {
    }

    public final void LIZJ(C1114070ezK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CeSaleType ceSaleType = event.LIZJ;
        if (ceSaleType == CeSaleType.IAP) {
            this.LIZLLL = true;
        } else if (ceSaleType == CeSaleType.IAA) {
            this.LJ = true;
        }
        if (((C781610Uea) PlayletAppWidgetGuideStyleV3StrategyExp.LIZIZ.getValue()).LIZIZ() == 2 && !this.LJI) {
            this.LJI = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE.getValue());
            sb.append("_with_purchase_or_unlock_ads");
            String strRelease = StringBuilderCache.release(sb);
            LIZ(strRelease, new ALambdaS130S1100000_4(this, strRelease, 29));
        }
    }

    public final void LJFF(String str) {
        Function0<SeriesStructV2> function0;
        SeriesStructV2 seriesStructV2Invoke;
        SeriesInteractive seriesInteractive;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowGuideReal: ");
        sb.append(str);
        ALog.i("PlayletPageAppWidgetGuideHolder", StringBuilderCache.release(sb));
        Function0<SeriesStructV2> function02 = this.LIZ;
        if (function02 != null && function02.invoke() != null && (function0 = this.LIZ) != null && (seriesStructV2Invoke = function0.invoke()) != null && (seriesInteractive = seriesStructV2Invoke.seriesInteractive) != null && seriesInteractive.enableConfig) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryShowGuideReal: ");
            sb2.append(str);
            sb2.append(", new playlet Compilation, skip show");
            ALog.i("PlayletPageAppWidgetGuideHolder", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb3.append(strTryGetDeviceId);
        sb3.append('_');
        sb3.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb3), null);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }

    public final void LIZ(String str, Function1<? super Boolean, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowDesktopGuide: ");
        sb.append(str);
        ALog.i("PlayletPageAppWidgetGuideHolder", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb2.append(strTryGetDeviceId);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb2), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS582S0200000_4 aLambdaS582S0200000_4 = new ALambdaS582S0200000_4(this, (PlayletPageAppWidgetGuideHolder) function1, (Function1<? super Boolean, Unit>) 8);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS582S0200000_4);
    }

    public final void LJ(PlayletAppWidgetGuideSource source, Function0<Unit> function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!PlayletAppWidgetGuideStyleV3StrategyExp.LIZ()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Lazy lazy = PlayletAppWidgetGuideStyleV3StrategyExp.LIZIZ;
        if (((C781610Uea) lazy.getValue()).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z && C1114040ezH.LIZIZ().contains(source)) || (((C781610Uea) lazy.getValue()).LIZIZ() == 2 && C1114040ezH.LIZ().contains(source))) {
            int i = C1114050ezI.LIZ[source.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                if (!this.LIZLLL && !this.LJ) {
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE.getValue());
                sb.append("_with_purchase_or_unlock_ads");
                String strRelease = StringBuilderCache.release(sb);
                if (this.LJII) {
                    this.LJII = false;
                    LJFF(strRelease);
                    return;
                } else {
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            if (C1114080ezL.LIZ() - this.LIZJ <= 30000 || !this.LJFF) {
                return;
            }
            this.LJFF = false;
            String value = PlayletAppWidgetGuideSource.PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED.getValue();
            LIZ(value, new ALambdaS86S1200000_4((Function0) function0, (Function0<Unit>) this, (PlayletPageAppWidgetGuideHolder) value, (String) 6));
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
