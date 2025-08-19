package com.ss.android.ugc.aweme.dylite_homepage_setting.dialog;

import X.AbstractC1022380cbR;
import X.AbstractC21647719h2;
import X.C0M1D;
import X.C112J;
import X.C1144030fle;
import X.C1421580mzJ;
import X.C18F2;
import X.C18F3;
import X.C549160LYx;
import X.C565630M0g;
import X.C856600XcF;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_homepage_setting.DyliteHomePageSettingServiceDowngradeImpl;
import com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService;
import com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DyLiteHomePageLuckyBagDialogTask extends AbstractC1022380cbR {
    public static final /* synthetic */ int d = 0;
    public Disposable a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(248));
    public C18F3 c;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final FrequencyControl LJI() {
        return (FrequencyControl) this.b.getValue();
    }

    public final void LJII() {
        boolean z = LJI().LIZIZ().getBoolean("setting_is_edited", false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_set", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("arrangement_set_his", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "mobArrangementSetHisEvent", "(Z)V", "0");
    }

    public static boolean LJFF(C18F3 c18f3) {
        if (c18f3 != null) {
            String strLIZJ = c18f3.LIZJ();
            C1421580mzJ c1421580mzJLIZIZ = c18f3.LIZIZ();
            C18F2 c18f2LIZ = c18f3.LIZ();
            if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(strLIZJ) && c1421580mzJLIZIZ != null && c18f2LIZ != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        boolean zOnFeedPage = false;
        if (fragmentActivityLIZJ != null) {
            zAreEqual2 = Intrinsics.areEqual(C0M1D.LIZ(fragmentActivityLIZJ).sc(), "HOME");
            AbstractC21647719h2.w.getClass();
            zAreEqual = Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivityLIZJ).getPagerNameByIndex(C565630M0g.LIZ(fragmentActivityLIZJ).Zk1()), "page_feed");
            Boolean value = GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else {
            zAreEqual = false;
            zAreEqual2 = false;
            zBooleanValue = false;
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            zOnFeedPage = iMFPageAbility.onFeedPage();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInBottomMainTab = ");
        sb.append(zAreEqual2);
        sb.append(", isInFeedPage = ");
        sb.append(zAreEqual);
        sb.append(", isLuckyBagVisible = ");
        sb.append(zBooleanValue);
        sb.append(", isInRecommend = ");
        sb.append(zOnFeedPage);
        ALog.i("DyliteHomePageLuckyBagDialogTask", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        FrequencyControl frequencyControlLJI = LJI();
        frequencyControlLJI.getClass();
        ALog.i("FrequencyControl", ">>> shouldRequest is called >>>");
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis >= frequencyControlLJI.LIZIZ().getLong("next_request_timestamp", 0L)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentTimeStamp = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", nextRequestTimestamp = ");
        sb.append(frequencyControlLJI.LIZIZ().getLong("next_request_timestamp", 0L));
        sb.append(", result = ");
        sb.append(z);
        sb.append('.');
        ALog.i("FrequencyControl", StringBuilderCache.release(sb));
        ALog.i("FrequencyControl", ">>> shouldRequest is called >>>");
        if (!z) {
            LJII();
            C549160LYx.LIZ(this, false);
            return;
        }
        IDyliteHomePageSettingService iDyliteHomePageSettingServiceLIZ = DyliteHomePageSettingServiceDowngradeImpl.LIZ();
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            str = "top_right";
        } else if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            str = "bottom";
        } else {
            str = "";
        }
        this.a = iDyliteHomePageSettingServiceLIZ.requestLuckyBagPopup(str, new ALambdaS928S0100000_44(this, 95), new ALambdaS928S0100000_44(this, 96));
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            wrapper.LIZIZ();
            ALog.i("DyliteHomePageLuckyBagDialogTask", "showPopView is called, activity is null.");
            return;
        }
        if (!LJFF(this.c)) {
            ALog.i("DyliteHomePageLuckyBagDialogTask", "showPopView is called, checkDialogDataValid is false.");
            wrapper.LIZIZ();
            return;
        }
        FrequencyControl frequencyControlLJI = LJI();
        frequencyControlLJI.getClass();
        ALog.i("FrequencyControl", ">>> isNotInShowDialogLimit is called >>>");
        if (frequencyControlLJI.LIZ() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = 60;
            long jLIZ = (((jCurrentTimeMillis - frequencyControlLJI.LIZ()) / 24) / j) / j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTime = ");
            sb.append(jCurrentTimeMillis);
            sb.append(", firstShowTime = ");
            sb.append(frequencyControlLJI.LIZ());
            ALog.i("FrequencyControl", StringBuilderCache.release(sb));
            if (jLIZ < frequencyControlLJI.LIZIZ().getInt("dialog_show_time", 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dayCondition = ");
            sb2.append(z2);
            sb2.append(", currentShowTime = ");
            sb2.append(jLIZ);
            sb2.append(", dialogShowTime = ");
            sb2.append(frequencyControlLJI.LIZIZ().getInt("dialog_show_time", 0));
            ALog.i("FrequencyControl", StringBuilderCache.release(sb2));
            if (!z2) {
                frequencyControlLJI.LIZIZ().storeInt("current_show_count", 0);
                frequencyControlLJI.LIZIZ().storeLong("first_show_time", 0L);
            }
        }
        if (frequencyControlLJI.LIZIZ().getInt("current_show_count", 0) < frequencyControlLJI.LIZIZ().getInt("dialog_show_count", 0)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("countCondition = ");
        sb3.append(z);
        sb3.append(", currentShowCount = ");
        sb3.append(frequencyControlLJI.LIZIZ().getInt("current_show_count", 0));
        sb3.append(", dialogShowCount = ");
        sb3.append(frequencyControlLJI.LIZIZ().getInt("dialog_show_count", 0));
        ALog.i("FrequencyControl", StringBuilderCache.release(sb3));
        ALog.i("FrequencyControl", ">>> isNotInShowDialogLimit is called >>>");
        if (!z) {
            ALog.i("DyliteHomePageLuckyBagDialogTask", "showPopView is called, isInShowDialogLimit is true.");
            wrapper.LIZIZ();
        } else {
            FragmentManager supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            new DyLiteHomePageSettingDialog().LIZIZ(new ALambdaS569S0200000_44(wrapper, this, 34), new ALambdaS569S0200000_44(wrapper, this, 35), context.LIZ, supportFragmentManager, this.c);
        }
    }
}
