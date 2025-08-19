package com.ss.android.ugc.aweme.pad_impl.device_connect;

import X.C15XZ;
import X.C20520415Bf;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes38.dex */
public final class ContinuePlayToastServiceImpl implements ContinuePlayService {
    public static volatile ContinuePlayToastServiceImpl LIZIZ;
    public final MutableLiveData LIZ = DeviceScannerHelper.LJII;

    public static ContinuePlayToastServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (ContinuePlayToastServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ContinuePlayToastServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final LiveData<C20520415Bf> LIZJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean hasPadDevice() {
        boolean z = DeviceScannerHelper.LIZ;
        return DeviceScannerHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean LIZ() {
        int iLIZLLL;
        long j = ((Keva) DeviceScannerHelper.LIZIZ.getValue()).getLong("pad_continue_play_prompt_fake_time", 0L);
        if (j > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(j));
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
            if (calendar2.get(1) == calendar.get(1) && calendar2.get(3) == calendar.get(3)) {
                return false;
            }
        }
        int iRandom = (int) (Math.random() * 100);
        ContinuedBroadcastGuideExperiment.LIZ.getClass();
        C15XZ c15xzLIZ = ContinuedBroadcastGuideExperiment.LIZ();
        if (c15xzLIZ != null) {
            iLIZLLL = c15xzLIZ.LIZLLL();
        } else {
            iLIZLLL = 1;
        }
        if (iRandom < iLIZLLL) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final void LIZIZ() {
        boolean z = DeviceScannerHelper.LIZ;
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenMode=");
        sb.append(zIsTeenModeON);
        sb.append(", isGuestMode=");
        sb.append(zIsGuestMode);
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        if (!zIsTeenModeON && !zIsGuestMode && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Job job = DeviceScannerHelper.LIZJ;
            if (job != null && job.isActive()) {
                return;
            }
            DeviceScannerHelper.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DeviceScannerHelper$beginScan$1(null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final void LJ() {
        DeviceScannerHelper.LJIIIIZZ = true;
        Lazy lazy = DeviceScannerHelper.LIZIZ;
        ((Keva) lazy.getValue()).storeLong("pad_continue_play_prompt_fake_time", System.currentTimeMillis());
        List<Long> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(System.currentTimeMillis()));
        List<Long> list = DeviceScannerHelper.LJFF;
        if (list != null) {
            listMutableListOf.addAll(list);
        }
        DeviceScannerHelper.LJFF = listMutableListOf;
        ((Keva) lazy.getValue()).storeString("pad_continue_play_prompt_time_info", GsonUtil.toJson(listMutableListOf));
        Job job = DeviceScannerHelper.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        DeviceScannerHelper.LIZLLL = false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService
    public final boolean LIZLLL() {
        int i;
        if (!DeviceScannerHelper.LJIIIIZZ) {
            try {
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
                if (calendar.get(7) != 1 && calendar.get(7) != 7 && calendar.get(11) >= 10 && calendar.get(11) < 18) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DAY_OF_WEEK=");
                    sb.append(calendar.get(7));
                    sb.append(", HOUR_OF_DAY=");
                    sb.append(calendar.get(11));
                    ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
                } else {
                    List<Long> list = DeviceScannerHelper.LJFF;
                    if (list != null && !list.isEmpty()) {
                        List<Long> list2 = DeviceScannerHelper.LJFF;
                        int iLIZIZ = 3;
                        if (list2 != null) {
                            Iterator<T> it = list2.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                long jLongValue = ((Number) it.next()).longValue();
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.setTime(new Date(jLongValue));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("same day=");
                                sb2.append(calendar.get(1));
                                sb2.append(", ");
                                sb2.append(calendar2.get(1));
                                sb2.append(", ");
                                sb2.append(calendar.get(6));
                                sb2.append(", ");
                                sb2.append(calendar2.get(6));
                                ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb2));
                                if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("same day=");
                                    sb3.append(jLongValue);
                                    ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb3));
                                    break;
                                }
                                if (calendar.get(1) == calendar2.get(1) && calendar.get(3) == calendar2.get(3)) {
                                    ALog.i("PadContinuePlayToast", "sameWeekTime + 1");
                                    i++;
                                }
                            }
                        } else {
                            i = 0;
                        }
                        ContinuedBroadcastGuideExperiment.LIZ.getClass();
                        C15XZ c15xzLIZ = ContinuedBroadcastGuideExperiment.LIZ();
                        if (c15xzLIZ != null) {
                            iLIZIZ = c15xzLIZ.LIZIZ();
                        }
                        if (i < iLIZIZ) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.dev5.dev19", "satfre", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        Job job = DeviceScannerHelper.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        DeviceScannerHelper.LIZLLL = false;
        return false;
    }
}
