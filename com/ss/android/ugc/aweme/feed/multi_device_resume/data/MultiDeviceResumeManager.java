package com.ss.android.ugc.aweme.feed.multi_device_resume.data;

import X.C1690690tzM;
import X.C1D7C;
import Y.AConsumerS120S0100000_33;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceNewEntranceExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static boolean LIZJ() {
        Keva keva = MultiDeviceResumeRepo.LIZ;
        return MultiDeviceResumeRepo.LIZ.getBoolean("enable_passive_switch", true);
    }

    public static boolean LJFF() {
        if (!LIZJ() || !((Boolean) MultiDeviceResumeExperiment.LJII.getValue()).booleanValue()) {
            return false;
        }
        Keva keva = MultiDeviceResumeRepo.LIZ;
        if (MultiDeviceResumeExperiment.LIZJ().LIZJ() != 1) {
            Keva keva2 = MultiDeviceResumeRepo.LIZ;
            if (!keva2.getBoolean("enable_passive_switch", true)) {
                return false;
            }
            Lazy lazy = MultiDeviceResumeUtils.LIZ;
            Date date = new Date(SpecActUtilImpl.LIZIZ().getServerTime() * 1000);
            if (Intrinsics.areEqual(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date), keva2.getString("passive_notice_show_data", "")) || MultiDeviceResumeRepo.LIZ(date) || keva2.getInt("passive_notice_deny_times", 0) >= 5) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZ(String str) {
        ArrayList<String> tabList;
        if (!Intrinsics.areEqual(str, "homepage_hot") && (tabList = MultiDeviceNewEntranceExperiment.INSTANCE.getTabList()) != null && !CollectionsKt___CollectionsKt.contains(tabList, str)) {
            return false;
        }
        if (MultiDeviceResumeExperiment.LIZJ().LIZIZ() == 1 || MultiDeviceResumeNewExperiment.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Aweme aweme, String str, boolean z) {
        if (!C1D7C.LIZJ() || !LIZ(str)) {
            return false;
        }
        if (!MultiDeviceResumeNewExperiment.LIZLLL()) {
            if (!((Boolean) MultiDeviceResumeExperiment.LJIIIIZZ.getValue()).booleanValue()) {
                return false;
            }
            if (z) {
                if (MultiDeviceResumeUtils.LIZIZ) {
                    if (MultiDeviceResumeExperiment.LIZJ().LJIIJ() != 1) {
                        return false;
                    }
                } else if (MultiDeviceResumeExperiment.LIZJ().LJIILL() != 1) {
                    return false;
                }
            }
        }
        if (!MultiDeviceResumeUtils.LIZ(aweme) || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Aweme aweme, int i, Integer num, String str) {
        if (aweme == null) {
            return;
        }
        MultiDeviceResumePostman.LIZ.LIZIZ(aweme, ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / 1000, 2, str, i, num);
    }

    public static void LIZIZ(Activity activity, final boolean z, final boolean z2, final Function1 onComplete) {
        final int i;
        Single<BaseResponse> singleSubscribeOn;
        Single<BaseResponse> singleObserveOn;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        boolean zLIZJ = LIZJ();
        if (zLIZJ == z) {
            return;
        }
        String str = "on";
        String str2 = "off";
        if (zLIZJ) {
            i = 1;
        } else {
            i = 2;
            str2 = "on";
            str = "off";
        }
        Single<BaseResponse> singleUpdateSettingItem = ProfileServiceImpl.LIZ().updateSettingItem("continuation_state", i);
        if (singleUpdateSettingItem != null && (singleSubscribeOn = singleUpdateSettingItem.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            singleObserveOn.subscribe(new AConsumerS120S0100000_33((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager$invokePassiveSettingSwitchRemote$dispose$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    boolean z3 = z;
                    Keva keva = MultiDeviceResumeRepo.LIZ;
                    keva.storeBoolean("enable_passive_switch", z3);
                    if (z3) {
                        keva.storeBoolean("user_enable_by_manual", true);
                    }
                    onComplete.invoke(Boolean.TRUE);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invokePassiveSettingSwitchRemote 2 ");
                    sb.append(i);
                    sb.append(", manual: ");
                    sb.append(z2);
                    ALog.e("MDRManager", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 41), new AConsumerS120S0100000_33((Function1) new ALambdaS110S0101000_4(onComplete, (Function1<? super Boolean, Unit>) i, 0), 41));
        }
        if (z2) {
            Bundle extras = activity.getIntent().getExtras();
            String str3 = "popup";
            if (extras == null || !extras.getBoolean("popup", false)) {
                str3 = "setting";
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_privacy_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", str3), TuplesKt.to("from_status", str), TuplesKt.to("to_status", str2)), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportSwitchClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
