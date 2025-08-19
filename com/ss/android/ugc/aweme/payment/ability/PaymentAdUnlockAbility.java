package com.ss.android.ugc.aweme.payment.ability;

import X.C03OV;
import X.C099H;
import X.C1023260ccr;
import X.C1345490l0a;
import X.C1690090tyO;
import X.C1695330u6q;
import X.C1695410u6y;
import X.C1695420u6z;
import X.C1695480u75;
import X.C1695530u7A;
import X.C1697440uAF;
import X.C1697740uAj;
import X.C19761912Dm;
import X.C1CZK;
import X.C1CZZ;
import X.C2079107yU;
import X.C2237461Caz;
import X.C909680Zff;
import X.C964790b6Y;
import X.InterfaceC1655406Tl;
import X.InterfaceC1697030u9a;
import X.InterfaceC21456618rJ;
import X.InterfaceC2236631CZe;
import X.RunnableC2237371Caq;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.payment.IPaymentInnerService;
import com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility;
import com.ss.android.ugc.aweme.payment.adcharge.ADCenter;
import com.ss.android.ugc.aweme.payment.adcharge.AdChargeLogIdInterceptor;
import com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI;
import com.ss.android.ugc.aweme.payment.api.SendAwardResponse;
import com.ss.android.ugc.aweme.payment.experiment.AdChargeShowOptExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletGrowthIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectUserService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectUserService;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0401000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS70S0210000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class PaymentAdUnlockAbility implements C1CZK {
    public static final HashMap<String, Integer> LJJJ = new HashMap<>();
    public static final HashMap<String, Integer> LJJJI = new HashMap<>();
    public static final HashMap<String, Integer> LJJJIL = new HashMap<>();
    public C1695330u6q LIZ;
    public Context LIZIZ;
    public C909680Zff LIZJ;
    public IPaymentInnerService LIZLLL;
    public InterfaceC2236631CZe LJ;
    public String LJII;
    public String LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public DoubleBallLoadingDialog LJIILJJIL;
    public boolean LJIILL;
    public C1697740uAj LJIILLIIL;
    public C1697440uAF LJIIZILJ;
    public CampaignAdExtra LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public boolean LJJ;
    public int LJJI;
    public int LJJIII;
    public Boolean LJJIIJ;
    public Long LJJIIJZLJL;
    public String LJJIIZ;
    public final RunnableC2237371Caq LJJIJIIJIL;
    public final TransmitHandler LJJIJIL;
    public boolean LJJIJL;
    public long LJJIJLIJ;
    public long LJJIL;
    public final Lazy LJJIZ;
    public String LJFF = "";
    public final String LJI = "系统错误，请稍后再试";
    public String LJIILIIL = "";
    public String LJIJJLI = "";
    public final SparseArray<C1695530u7A> LJIL = new SparseArray<>();
    public int LJJIFFI = -1;
    public int LJJII = -1;
    public Map<String, String> LJJIIZI = new LinkedHashMap();
    public String LJJIJ = "";
    public int LJJIJIIJI = -1;

    @Override // X.C1CZL
    public final void LIZ() {
    }

    @Override // X.C1CZL
    public final void LJFF() {
    }

    @Override // X.C1CZL
    public final void LJII() {
    }

    @Override // X.C1CZL
    public final void LJIIL(float f, long j) {
    }

    public void LJIL(C1695530u7A c1695530u7A, C19761912Dm rewardInfo, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
    }

    public void LJJ(JSONObject jSONObject) {
        throw null;
    }

    public void LJJI(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
    }

    public void LJJIFFI(JSONObject jSONObject) {
        throw null;
    }

    public void LJJII(int i, Boolean bool, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
    }

    public void LJJIII(JSONObject jSONObject, AdChargeMonitor.SuccessType successType) {
        throw null;
    }

    public void LJJIIJ(JSONObject category) {
        Intrinsics.checkNotNullParameter(category, "category");
    }

    public void LJJIIJZLJL(JSONObject jSONObject) {
        throw null;
    }

    public void LJJIJ(int i) {
    }

    public String LJJIJIIJIL(C1695530u7A awardConfig) {
        Intrinsics.checkNotNullParameter(awardConfig, "awardConfig");
        return "领取成功";
    }

    public String LJJIJLIJ() {
        throw null;
    }

    public void LJJIL(int i, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
    }

    public String LJJJ() {
        return "{{countdown}}s后可领取奖励";
    }

    public boolean LJJJJ(int i) {
        throw null;
    }

    public void LJJJLL(int i) {
    }

    public void LJJJZ() {
    }

    public void LJJL() {
    }

    public void LJJLIIIIJ(int i, String str) {
    }

    public void LJJLIIIJJIZ() {
    }

    @Override // X.C1CZL
    public void onShow() {
    }

    public String LJJJI() {
        return this.LJI;
    }

    public final C1695420u6z LJJIIZ() {
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null) {
            return c1695330u6q.LJI;
        }
        return null;
    }

    @Override // X.C1CZL
    public final void onHide() {
        ALog.i(LJJIJLIJ(), "onHide");
        this.LJJIJL = false;
    }

    @Override // X.C1CZL
    public final void release() {
        ALog.i(LJJIJLIJ(), BuildConfig.BUILD_TYPE);
        this.LJJIJL = false;
        this.LJJIII = 0;
    }

    public final String LJJIZ() {
        String strRelease;
        if (Intrinsics.areEqual(this.LJII, "playlet")) {
            String str = this.LJIIIIZZ;
            if (str != null && str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJII);
                sb.append('_');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                if (strRelease == null) {
                }
                return strRelease;
            }
            strRelease = this.LJII;
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "";
    }

    public final void LJJJLZIJ() {
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdUnlockFail: context=");
        sb.append(this.LIZIZ);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        Context context = this.LIZIZ;
        if ((context instanceof Activity) && context != null) {
            DuxToast.showText(context, LJJJI());
        }
        this.LJJIJL = false;
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null) {
            String str = this.LJII;
            if (str == null) {
                str = "";
            }
            C03OV.LIZLLL(str, c1695330u6q, LJJIJIL());
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Caq] */
    public PaymentAdUnlockAbility() {
        Integer num;
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (num = c1695330u6q.LIZLLL) != null) {
            num.intValue();
        }
        this.LJJIJIIJIL = new Runnable() { // from class: X.1Caq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = this.a.LJJIIZ;
                if (str != null && str.length() > 0) {
                    PaymentAdUnlockAbility paymentAdUnlockAbility = this.a;
                    Context context = paymentAdUnlockAbility.LIZIZ;
                    if (context != null) {
                        DuxToast.showText(context, str);
                    }
                    paymentAdUnlockAbility.LJJLIIIJL("ce_iaa_status_success_show", paymentAdUnlockAbility.LJJIIZI);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PaymentAdUnlockAbility_<init>_handler");
        this.LJJIJIL = transmitHandler;
        new MutableLiveData(new C2079107yU());
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 385));
    }

    public final String LJJIJIIJI() {
        StringBuilder sb = new StringBuilder("[");
        int size = this.LJIL.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.LJIL.keyAt(i);
            String strLIZ = this.LJIL.valueAt(i).LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iKeyAt);
            sb2.append(':');
            sb2.append(strLIZ);
            sb2.append(", ");
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final long LJJIJL() {
        String str;
        Long longOrNull;
        String str2;
        Long longOrNull2;
        String str3;
        Long longOrNull3;
        C1695330u6q c1695330u6q = this.LIZ;
        boolean z = false;
        if (c1695330u6q != null) {
            Integer num = c1695330u6q.LIZLLL;
            int type = VideoType.SERIES.getType();
            if (num != null && num.intValue() == type) {
                z = true;
            }
        }
        if (z) {
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null && (str3 = c1695330u6q2.LJ) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                long jLongValue = longOrNull3.longValue();
                if (jLongValue != 0) {
                    return jLongValue;
                }
            }
            C1695330u6q c1695330u6q3 = this.LIZ;
            if (c1695330u6q3 == null || (str2 = c1695330u6q3.LJJ) == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) == null) {
                return 0L;
            }
            return longOrNull2.longValue();
        }
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 == null || (str = c1695330u6q4.LJJ) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    @Override // X.C1CZK
    public final void LJIIIIZZ() {
        int iIntValue;
        Integer numValueOf;
        String str;
        IEntertainApiMobService iEntertainApiMobService;
        Map mapLJJIJIIJIL;
        List<C1695530u7A> list;
        C1695420u6z c1695420u6z;
        Integer num;
        LJJJIL();
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (num = c1695420u6z.LJIIIZ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJJIII = iIntValue;
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAdInfo: awardConfigs size=");
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        String str2 = null;
        if (c1695420u6zLJJIIZ != null && (list = c1695420u6zLJJIIZ.LIZLLL) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", currentLoadAdIndex=");
        sb.append(this.LJJII);
        sb.append(", currentRemainedAdCnt=");
        sb.append(this.LJJIII);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        String str3 = this.LJII;
        C1695330u6q c1695330u6q2 = this.LIZ;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null && (mapLJJIJIIJIL = iEntertainApiMobService.LJJIJIIJIL(str3, "get_adId_for_iaa_preload", c1695330u6q2)) != null) {
            str = (String) mapLJJIJIIJIL.get("playlet_origin_ad_id");
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('_');
            C1695330u6q c1695330u6q3 = this.LIZ;
            if (c1695330u6q3 != null) {
                str2 = c1695330u6q3.LJ;
            }
            sb2.append(str2);
            this.LJIJJ = StringBuilderCache.release(sb2);
        }
    }

    public final JSONObject LJJIJIL() throws JSONException {
        long jLongValue;
        Object obj;
        Aweme aweme;
        boolean z;
        Object obj2;
        Aweme aweme2;
        int i;
        SeriesStructV2 seriesStructV2;
        List<Integer> list;
        boolean z2;
        Map<String, Object> mapEmptyMap;
        String str;
        Long longOrNull;
        String str2;
        Long longOrNull2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playlet_id", LJJIJL());
            C1695330u6q c1695330u6q = this.LIZ;
            long j = 0;
            if (c1695330u6q != null && (str2 = c1695330u6q.LIZIZ) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                jLongValue = longOrNull2.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue == 0) {
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null && (str = c1695330u6q2.LJJI) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
            }
            jSONObject.put("playlet_auth_ies_user_id", jLongValue);
            CampaignAdExtra campaignAdExtra = this.LJIJ;
            if (campaignAdExtra != null) {
                j = campaignAdExtra.adId;
            }
            jSONObject.put("playlet_origin_ad_id", j);
            C1695330u6q c1695330u6q3 = this.LIZ;
            Object obj3 = null;
            if (c1695330u6q3 != null) {
                obj = c1695330u6q3.LJIL;
            } else {
                obj = null;
            }
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            if (aweme != null && aweme.isCopyRightLongVideo()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 15;
            } else {
                C1695330u6q c1695330u6q4 = this.LIZ;
                if (c1695330u6q4 != null) {
                    obj2 = c1695330u6q4.LJIL;
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Aweme) {
                    aweme2 = (Aweme) obj2;
                } else {
                    aweme2 = null;
                }
                if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null && (list = seriesStructV2.seriesPaidTypeList) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Integer num = (Integer) next;
                        if (num != null && num.intValue() == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            obj3 = next;
                            break;
                        }
                    }
                }
                if (obj3 != null) {
                    i = 13;
                } else {
                    i = 14;
                }
            }
            jSONObject.put("creator_type", i);
            C1697440uAF c1697440uAF = this.LJIIZILJ;
            if (c1697440uAF == null || (mapEmptyMap = c1697440uAF.LIZIZ()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            try {
                Result.m1866constructorimpl(jSONObject.put("playlet_extra", Json.INSTANCE.toJson(mapEmptyMap)));
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay3", "giaadexjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jSONObject;
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.abi.pay3", "giaadexjsonob", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJJIL() {
        Long lValueOf;
        List<C1695530u7A> list;
        LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        C1695330u6q c1695330u6q = this.LIZ;
        Long lValueOf2 = null;
        if (c1695330u6q != null) {
            lValueOf = Long.valueOf(c1695330u6q.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("】initAwardConfig before: currentAwardConfigs: ");
        sb.append(LJJIJIIJI());
        StringBuilderCache.release(sb);
        this.LJJI = 0;
        this.LJIL.clear();
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ != null && (list = c1695420u6zLJJIIZ.LIZLLL) != null && (!list.isEmpty())) {
            Iterator<T> it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                this.LJIL.append(i, it.next());
                i++;
                this.LJJI++;
            }
            this.LJJII = 1;
        }
        LJJIJLIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((char) 12304);
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            lValueOf2 = Long.valueOf(c1695330u6q2.LJIIL);
        }
        sb2.append(lValueOf2);
        sb2.append("】initAwardConfig after: currentAwardConfigs: ");
        sb2.append(LJJIJIIJI());
        StringBuilderCache.release(sb2);
    }

    public final boolean LJJJJI(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (TextUtils.equals(logMap.get("from_entry"), "series_aweme_block_button") && TextUtils.equals(this.LJII, "playlet") && !C1690090tyO.LIZ) {
            return true;
        }
        return false;
    }

    public final boolean LJIJJLI(Function1<? super C964790b6Y, Unit> function1) {
        IPaymentInjectUserService iPaymentInjectUserServiceLIZIZ;
        IPaymentInjectUserService iPaymentInjectUserServiceLIZIZ2;
        Integer num;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentInjectUserService.class, false);
        if (serviceFromMap != null) {
            iPaymentInjectUserServiceLIZIZ = (IPaymentInjectUserService) serviceFromMap;
        } else {
            iPaymentInjectUserServiceLIZIZ = PaymentInjectUserService.LIZIZ();
        }
        if (iPaymentInjectUserServiceLIZIZ == null || iPaymentInjectUserServiceLIZIZ.isLogin()) {
            return true;
        }
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IPaymentInjectUserService.class, false);
        if (serviceFromMap2 != null) {
            iPaymentInjectUserServiceLIZIZ2 = (IPaymentInjectUserService) serviceFromMap2;
        } else {
            iPaymentInjectUserServiceLIZIZ2 = PaymentInjectUserService.LIZIZ();
        }
        if (iPaymentInjectUserServiceLIZIZ2 != null) {
            Context context = this.LIZIZ;
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null && (num = c1695330u6q.LIZLLL) != null) {
                num.intValue();
            }
            iPaymentInjectUserServiceLIZIZ2.LIZ(context, new ALambdaS573S0200000_48(this, (PaymentAdUnlockAbility) function1, (Function1<? super C964790b6Y, Unit>) 62));
        }
        ALog.i(LJJIJLIJ(), "loadAD: start login");
        return false;
    }

    @Override // X.C1CZL
    public void LJIIJ(C1CZZ paymentDataProvider) {
        String str;
        int iIntValue;
        String str2;
        long jLongValue;
        int iIntValue2;
        int iIntValue3;
        String str3;
        String str4;
        String str5;
        String str6;
        Long lValueOf;
        int iLIZ;
        String str7;
        String str8;
        Integer intOrNull;
        String str9;
        Integer intOrNull2;
        String str10;
        Long longOrNull;
        String str11;
        Long longOrNull2;
        Integer num;
        C1695420u6z c1695420u6z;
        Integer num2;
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        this.LIZ = paymentDataProvider.LIZ;
        this.LIZIZ = paymentDataProvider.LIZIZ.get();
        this.LIZJ = paymentDataProvider.LIZJ;
        this.LJ = paymentDataProvider.LJ;
        this.LIZLLL = paymentDataProvider.LIZLLL;
        C1695330u6q c1695330u6q = this.LIZ;
        String str12 = "";
        if (c1695330u6q == null || (str = c1695330u6q.LJ) == null) {
            str = "";
        }
        this.LJJIJ = str;
        if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (num2 = c1695420u6z.LIZJ) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        this.LJJIJIIJI = iIntValue;
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null && (num = c1695330u6q2.LIZLLL) != null) {
            num.intValue();
        }
        Map<String, String> map = paymentDataProvider.LJFF;
        Long lValueOf2 = null;
        if (map != null) {
            str2 = map.get("enter_from");
        } else {
            str2 = null;
        }
        this.LJII = str2;
        long jLongValue2 = 0;
        if (map != null && (str11 = map.get("pre_current_episode")) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str11)) != null) {
            jLongValue = longOrNull2.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJIIIZ = jLongValue;
        if (map != null && (str10 = map.get("enter_episode")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str10)) != null) {
            jLongValue2 = longOrNull.longValue();
        }
        this.LJIIJ = jLongValue2;
        int iLIZ2 = 0;
        if (map != null && (str9 = map.get("is_related_bar")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str9)) != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LJIIJJI = iIntValue2;
        if (map != null && (str8 = map.get("is_free_watch_btn")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
            iIntValue3 = intOrNull.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.LJIIL = iIntValue3;
        if (map != null) {
            str3 = map.get("previous_page");
        } else {
            str3 = null;
        }
        this.LJIIIIZZ = str3;
        if (map == null || (str4 = map.get("logid")) == null) {
            str4 = "";
        }
        this.LJIILIIL = str4;
        if (map != null) {
            str5 = map.get("ad_log_extra");
        } else {
            str5 = null;
        }
        this.LJIJ = FeedPaymentTrackUtil.Companion.LJIIL(str5);
        if (map != null && (str7 = map.get("ent_paid_ug_param")) != null) {
            str12 = str7;
        }
        this.LJIJJLI = str12;
        if (map != null) {
            str6 = map.get("advertise_param");
        } else {
            str6 = null;
        }
        this.LJIJI = str6;
        if (map != null) {
            map.remove("logid");
        }
        LJIIIIZZ();
        LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12304);
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null) {
            lValueOf = Long.valueOf(c1695330u6q3.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("】getAwardConfigs[getInitialAwardConfig][1]");
        StringBuilderCache.release(sb);
        if (PlayletGrowthIAAPreloadExp.LIZ().LIZLLL()) {
            LJJIJ(1);
        }
        LJJIJLIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((char) 12304);
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null) {
            lValueOf2 = Long.valueOf(c1695330u6q4.LJIIL);
        }
        sb2.append(lValueOf2);
        sb2.append("】getAdChargeConfig[getInitialAwardConfig][1], can retry times=");
        C2237461Caz c2237461CazLIZ = AdChargeShowOptExperiment.LIZ();
        if (c2237461CazLIZ != null) {
            iLIZ = c2237461CazLIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        sb2.append(iLIZ);
        StringBuilderCache.release(sb2);
        C2237461Caz c2237461CazLIZ2 = AdChargeShowOptExperiment.LIZ();
        if (c2237461CazLIZ2 != null) {
            iLIZ2 = c2237461CazLIZ2.LIZ();
        }
        LJJIIZI(1, null, iLIZ2, new LinkedHashMap(), null);
        this.LJIILLIIL = new C1697740uAj();
    }

    public void LJJLIIIJILLIZJL(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LJJII(0, Boolean.valueOf(z), logMap);
    }

    public void LJJJJZI(Map logMap, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LJJI(logMap, z);
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
            if (z) {
                str = "preload";
            } else {
                str = "open";
            }
            mutableMap.put(Scene.SCENE_SERVICE, str);
            mutableMap.put("current_load_ad_index", String.valueOf(this.LJJII));
            interfaceC2236631CZe.LJIIIIZZ("iaa_ad_load_start", null, mutableMap);
        }
    }

    public final void LJJLIIIJJI(String str, Map<String, String> map) {
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        mutableMap.put(Scene.SCENE_SERVICE, "open");
        mutableMap.put("current_load_ad_index", String.valueOf(this.LJJII));
        mutableMap.put("error_code", "-99");
        if (str == null) {
            str = "";
        }
        mutableMap.put("error_msg", str);
        LJJII(1, null, mutableMap);
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LJIIIIZZ("iaa_ad_show_start", null, mutableMap);
        }
    }

    public final void LJJLIIIJL(String eventName, Map<String, String> logParams) {
        C1695420u6z c1695420u6z;
        String str;
        int iIntValue;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(logParams);
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (str = c1695420u6z.LJI) != null) {
            Integer num = LJJJ.get(str);
            int iIntValue2 = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap.put("ce_ad_watch_cnt", String.valueOf(iIntValue));
            Integer num2 = LJJJI.get(str);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            linkedHashMap.put("again_cnt", String.valueOf(iIntValue2));
        }
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            interfaceC2236631CZe.LIZIZ(eventName, linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010c A[PHI: r8
      0x010c: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:68:0x0108, B:33:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI(final int r19, final boolean r20) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility.LJJLIIIJLJLI(int, boolean):void");
    }

    public final void LJJJJIZL(int i, String errorDesc, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 1);
            jSONObject.put("error_code", 101);
            C1695330u6q c1695330u6q = this.LIZ;
            String str4 = "";
            if (c1695330u6q == null || (str2 = c1695330u6q.LJ) == null) {
                str2 = "";
            }
            jSONObject.put("parent_content_id", str2);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null && (str3 = c1695330u6q2.LIZ) != null) {
                str4 = str3;
            }
            jSONObject.put("aweme_id", str4);
            jSONObject.put("error_desc", errorDesc);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, i);
            if (str == null) {
                str = this.LJIILIIL;
            }
            jSONObject.put("logid", str);
            LJJ(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay3", "moadawafa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void LJJJLIIL(String errorDesc, Map logMap, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        LJJJJJ(0, AdChargeMonitor.ErrorCode.SUCCESS, 0, errorDesc, z, logMap);
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null) {
            String str2 = this.LJII;
            if (str2 == null) {
                str2 = "";
            }
            C03OV.LIZLLL(str2, c1695330u6q, LJJIJIL());
        }
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
            if (z) {
                str = "preload";
            } else {
                str = "open";
            }
            mutableMap.put(Scene.SCENE_SERVICE, str);
            mutableMap.put("current_load_ad_index", String.valueOf(this.LJJII));
            interfaceC2236631CZe.LJIIIIZZ("iaa_ad_load_success", null, mutableMap);
        }
    }

    public void LJJJJZ(int i, String str, Map logMap, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        AdChargeMonitor.ErrorCode errorCode = AdChargeMonitor.ErrorCode.SDK_AD_LOAD_FAIL;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LJJJJJ(1, errorCode, i, str2, z, logMap);
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
            if (z) {
                str3 = "preload";
            } else {
                str3 = "open";
            }
            mutableMap.put(Scene.SCENE_SERVICE, str3);
            mutableMap.put("current_load_ad_index", String.valueOf(this.LJJII));
            mutableMap.put("error_code", String.valueOf(i));
            if (str == null) {
                str = "";
            }
            mutableMap.put("error_msg", str);
            interfaceC2236631CZe.LJIIIIZZ("iaa_ad_load_fail", null, mutableMap);
        }
    }

    @Override // X.C1CZK
    public final boolean LJIJI(Map logMap, Boolean bool, Function1 loginCallback, Function1 loadCallback) throws JSONException {
        Activity activity;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(loginCallback, "loginCallback");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAD: start currentLoadAdIndex=");
        sb.append(this.LJJII);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        LJJJJZI(logMap, true);
        if (this.LJJIJL) {
            ALog.i(LJJIJLIJ(), "loadAD: ad current showing, can not load ad again");
            LJJJJZ(-99, "ad_showing", logMap, true);
            InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
            if (interfaceC2236631CZe != null) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
                mutableMap.put(Scene.SCENE_SERVICE, "preload");
                mutableMap.put("current_load_ad_index", String.valueOf(this.LJJII));
                mutableMap.put("error_msg", "ad_showing");
                interfaceC2236631CZe.LJIIIIZZ("iaa_ad_load_fail", null, mutableMap);
            }
            return false;
        }
        if (!LJIJJLI(loginCallback)) {
            LJJJJZ(-99, "not_login", logMap, true);
            InterfaceC2236631CZe interfaceC2236631CZe2 = this.LJ;
            if (interfaceC2236631CZe2 != null) {
                Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(logMap);
                mutableMap2.put(Scene.SCENE_SERVICE, "preload");
                mutableMap2.put("current_load_ad_index", String.valueOf(this.LJJII));
                mutableMap2.put("error_msg", "not_login");
                interfaceC2236631CZe2.LJIIIIZZ("iaa_ad_load_fail", null, mutableMap2);
            }
            return false;
        }
        int i = this.LJJII;
        if (i > 0 && this.LJIL.get(i) != null) {
            Context context = this.LIZIZ;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                LJJLIIJ(activity, logMap, loadCallback, null, 0);
                if (!activity.isFinishing() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(activity) && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.1Cb1
                        @Override // X.InterfaceC1655406Tl
                        public final void LIZ() {
                        }
                    };
                    c1345490l0a.getClass();
                    DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(activity, cancelType, interfaceC1655406Tl);
                    doubleBallLoadingDialogLIZIZ.setNoMessage();
                    doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                    this.LJIILJJIL = doubleBallLoadingDialogLIZIZ;
                }
                return true;
            }
            String strLJJIJLIJ2 = LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadAD: return cuz context=");
            sb2.append(this.LIZIZ);
            ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
            LJJJJZ(-99, "no_activity", logMap, true);
            InterfaceC2236631CZe interfaceC2236631CZe3 = this.LJ;
            if (interfaceC2236631CZe3 != null) {
                Map<String, String> mutableMap3 = MapsKt__MapsKt.toMutableMap(logMap);
                mutableMap3.put(Scene.SCENE_SERVICE, "preload");
                mutableMap3.put("current_load_ad_index", String.valueOf(this.LJJII));
                mutableMap3.put("error_msg", "no_activity");
                interfaceC2236631CZe3.LJIIIIZZ("iaa_ad_load_fail", null, mutableMap3);
            }
            return false;
        }
        String strLJJIJLIJ3 = LJJIJLIJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadAD: return cuz currentLoadAdIndex=");
        sb3.append(this.LJJII);
        sb3.append(", ");
        sb3.append(this.LJIL.get(this.LJJII));
        ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("no_ad_at_");
        sb4.append(this.LJJII);
        LJJJJZ(-99, StringBuilderCache.release(sb4), logMap, true);
        InterfaceC2236631CZe interfaceC2236631CZe4 = this.LJ;
        if (interfaceC2236631CZe4 != null) {
            Map<String, String> mutableMap4 = MapsKt__MapsKt.toMutableMap(logMap);
            mutableMap4.put(Scene.SCENE_SERVICE, "preload");
            mutableMap4.put("current_load_ad_index", String.valueOf(this.LJJII));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("no_ad_at_");
            sb5.append(this.LJJII);
            mutableMap4.put("error_msg", StringBuilderCache.release(sb5));
            interfaceC2236631CZe4.LJIIIIZZ("iaa_ad_load_fail", null, mutableMap4);
        }
        return false;
    }

    public void LJJIIZI(int i, C1695410u6y c1695410u6y, int i2, Map<String, String> logMap, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final void LJJLIIJ(final Activity activity, final Map<String, String> map, final Function1<? super Boolean, Unit> function1, final Integer num, final int i) throws JSONException {
        boolean z;
        String str;
        int iIntValue;
        String str2;
        String str3;
        Integer num2;
        Object obj;
        LJJLIIIJLJLI(1, false);
        if (num == null) {
            z = true;
        } else {
            z = false;
        }
        String str4 = "";
        C1697440uAF c1697440uAF = null;
        Aweme aweme = null;
        if (this.LJIILLIIL != null) {
            String str5 = this.LJII;
            if (str5 == null) {
                str5 = "";
            }
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null) {
                obj = c1695330u6q.LJIL;
            } else {
                obj = null;
            }
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            }
            c1697440uAF = new C1697440uAF(str5, aweme);
        }
        this.LJIIZILJ = c1697440uAF;
        boolean z2 = ADCenter.LIZ;
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ == null || (str = c1695420u6zLJJIIZ.LJ) == null) {
            str = "PLAYLET_DEFAULT";
        }
        String strLIZJ = ADCenter.LIZJ(LJJIIZ());
        C1695420u6z c1695420u6zLJJIIZ2 = LJJIIZ();
        if (c1695420u6zLJJIIZ2 != null && (num2 = c1695420u6zLJJIIZ2.LJII) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        final boolean z3 = z;
        InterfaceC21456618rJ interfaceC21456618rJ = new InterfaceC21456618rJ() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility$sdkLoadAD$1
            @Override // X.InterfaceC21456618rJ
            public final void onSuccess() {
                Long lValueOf;
                String strLJJIJLIJ = this.LIZ.LJJIJLIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadAD: onSuccess currentLoadAdIndex=");
                sb.append(this.LIZ.LJJII);
                ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
                this.LIZ.LJJJLIIL("", map, z3);
                Integer num3 = num;
                if (num3 != null) {
                    PaymentAdUnlockAbility paymentAdUnlockAbility = this.LIZ;
                    Map<String, String> map2 = map;
                    Function1<Boolean, Unit> function12 = function1;
                    int i2 = i;
                    num3.intValue();
                    paymentAdUnlockAbility.LJJIJLIJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((char) 12304);
                    C1695330u6q c1695330u6q2 = paymentAdUnlockAbility.LIZ;
                    Long lValueOf2 = null;
                    if (c1695330u6q2 != null) {
                        lValueOf = Long.valueOf(c1695330u6q2.LJIIL);
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append("】getAwardConfigs[on load success][1]");
                    StringBuilderCache.release(sb2);
                    paymentAdUnlockAbility.LJJIJ(1);
                    paymentAdUnlockAbility.LJJIJLIJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((char) 12304);
                    C1695330u6q c1695330u6q3 = paymentAdUnlockAbility.LIZ;
                    if (c1695330u6q3 != null) {
                        lValueOf2 = Long.valueOf(c1695330u6q3.LJIIL);
                    }
                    sb3.append(lValueOf2);
                    sb3.append("】getAdChargeConfig[on load success][");
                    sb3.append(paymentAdUnlockAbility.LJJII);
                    sb3.append("], can retry times=3");
                    StringBuilderCache.release(sb3);
                    paymentAdUnlockAbility.LJJIIZI(1, null, 3, map2, new ALambdaS20S0401000_48(paymentAdUnlockAbility, (PaymentAdUnlockAbility) map2, (Map<String, String>) function12, (Function1<? super Boolean, Unit>) num3, (Integer) i2, 0));
                }
            }

            @Override // X.InterfaceC21456618rJ
            public final void onError(int i2, String str6, JSONObject jSONObject) {
                DoubleBallLoadingDialog doubleBallLoadingDialog;
                String strLJJIJLIJ = this.LIZ.LJJIJLIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadAD: OnError, code=");
                sb.append(i2);
                sb.append(", msg=");
                sb.append(str6);
                sb.append(", extra=");
                sb.append(jSONObject);
                ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
                this.LIZ.LJJJJZ(i2, str6, map, z3);
                function1.invoke(Boolean.FALSE);
                this.LIZ.LJJJLZIJ();
                DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.LIZ.LJIILJJIL;
                if (doubleBallLoadingDialog2 != null && doubleBallLoadingDialog2.isShowing()) {
                    Activity activity2 = activity;
                    PaymentAdUnlockAbility paymentAdUnlockAbility = this.LIZ;
                    try {
                        if (!activity2.isFinishing() && (doubleBallLoadingDialog = paymentAdUnlockAbility.LJIILJJIL) != null) {
                            doubleBallLoadingDialog.dismiss();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.PaymentAdUnlockAbility$sdkLoadAD$1", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        JSONObject jSONObjectLJJIJIL = LJJIJIL();
        ALambdaS70S0210000_48 aLambdaS70S0210000_48 = new ALambdaS70S0210000_48(this, (PaymentAdUnlockAbility) z3, (boolean) map, (Map<String, String>) 2);
        String str6 = this.LJIJJ;
        Pair[] pairArr = new Pair[2];
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 == null || (str2 = c1695330u6q2.LJ) == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("iaa_load_playlet_id", str2);
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null && (str3 = c1695330u6q3.LIZ) != null) {
            str4 = str3;
        }
        pairArr[1] = TuplesKt.to("iaa_load_aid", str4);
        ADCenter.LJ(activity, str, strLIZJ, iIntValue, interfaceC21456618rJ, jSONObjectLJJIJIL, z3, aLambdaS70S0210000_48, str6, MapsKt__MapsKt.mapOf(pairArr), 3);
    }

    public final void LJJLJ(Activity activity, boolean z, final Map<String, String> map, final Function1<? super Boolean, Unit> function1, final int i) throws JSONException {
        String str;
        Long lValueOf;
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ == null) {
            ALog.i(LJJIJLIJ(), "loadAD: return cuz adChargeConfig is null");
            LJJLIIIJJI("adChargeConfig is null", map);
            function1.invoke(Boolean.FALSE);
            return;
        }
        boolean z2 = ADCenter.LIZ;
        C1695420u6z c1695420u6zLJJIIZ2 = LJJIIZ();
        if (c1695420u6zLJJIIZ2 == null || (str = c1695420u6zLJJIIZ2.LJ) == null) {
            str = "PLAYLET_DEFAULT";
        }
        if (ADCenter.LIZ(str, ADCenter.LIZJ(c1695420u6zLJJIIZ), this.LJIJJ)) {
            LJJLIIIJILLIZJL(map, true);
            LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            C1695330u6q c1695330u6q = this.LIZ;
            Long lValueOf2 = null;
            if (c1695330u6q != null) {
                lValueOf = Long.valueOf(c1695330u6q.LJIIL);
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append("】getAwardConfigs[before show preload ad][1]");
            StringBuilderCache.release(sb);
            LJJIJ(1);
            LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12304);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 != null) {
                lValueOf2 = Long.valueOf(c1695330u6q2.LJIIL);
            }
            sb2.append(lValueOf2);
            sb2.append("】getAdChargeConfig[before show preload ad][1], can retry times=3");
            StringBuilderCache.release(sb2);
            final int i2 = z ? 1 : 0;
            LJJIIZI(1, null, 3, map, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility$showAD$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                    bool.booleanValue();
                    PaymentAdUnlockAbility paymentAdUnlockAbility = this.this$0;
                    paymentAdUnlockAbility.LJJLIL(paymentAdUnlockAbility.LJJII, map, function1, i2, true, i);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        LJJJJZI(map, false);
        LJJLIIIJILLIZJL(map, false);
        LJJLIIJ(activity, map, function1, Integer.valueOf(z ? 1 : 0), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1CZK
    public final boolean LJIIZILJ(Map<String, String> logMap, Boolean bool, boolean z, Function1<? super C964790b6Y, Unit> loginCallback, Function1<? super Boolean, Unit> loadCallback) {
        Activity activity;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(loginCallback, "loginCallback");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        String strLJJIJLIJ = LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAD: start currentLoadAdIndex=");
        sb.append(this.LJJII);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        if (this.LJJIJL) {
            ALog.i(LJJIJLIJ(), "loadAD: ad current showing, can not load ad again");
            LJJLIIIJJI("ad_showing", logMap);
            loadCallback.invoke(Boolean.FALSE);
            return false;
        }
        if (!LJIJJLI(loginCallback)) {
            LJJLIIIJJI("not_login", logMap);
            loadCallback.invoke(Boolean.FALSE);
            return false;
        }
        int i = this.LJJII;
        if (i > 0 && this.LJIL.get(i) != null) {
            Context context = this.LIZIZ;
            DoubleBallLoadingDialog doubleBallLoadingDialog = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != 0) {
                this.LJJIJL = true;
                if (!activity.isFinishing() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(activity) && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    if (PlayletPerfExp.LIZ().LIZ() && (activity instanceof InterfaceC1697030u9a)) {
                        DoubleBallLoadingDialog doubleBallLoadingDialogT3 = ((InterfaceC1697030u9a) activity).t3();
                        if (doubleBallLoadingDialogT3 instanceof DoubleBallLoadingDialog) {
                            doubleBallLoadingDialog = doubleBallLoadingDialogT3;
                        }
                        this.LJIILJJIL = doubleBallLoadingDialog;
                        if (doubleBallLoadingDialog != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                        }
                    } else {
                        C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                        InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.1Cb0
                            @Override // X.InterfaceC1655406Tl
                            public final void LIZ() {
                            }
                        };
                        c1345490l0a.getClass();
                        DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(activity, cancelType, interfaceC1655406Tl);
                        doubleBallLoadingDialogLIZIZ.setNoMessage();
                        doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                        this.LJIILJJIL = doubleBallLoadingDialogLIZIZ;
                    }
                }
                LJJLJ(activity, z, logMap, loadCallback, 0);
                return true;
            }
            String strLJJIJLIJ2 = LJJIJLIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadAD: return cuz context=");
            sb2.append(this.LIZIZ);
            ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb2));
            LJJLIIIJJI("no_activity", logMap);
            loadCallback.invoke(Boolean.FALSE);
            return false;
        }
        String strLJJIJLIJ3 = LJJIJLIJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadAD: return cuz currentLoadAdIndex=");
        sb3.append(this.LJJII);
        sb3.append(", ");
        sb3.append(this.LJIL.get(this.LJJII));
        ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("no_ad_at_");
        sb4.append(this.LJJII);
        LJJLIIIJJI(StringBuilderCache.release(sb4), logMap);
        loadCallback.invoke(Boolean.FALSE);
        return false;
    }

    public final void LJJLIIIJ(Map map, int i, int i2, int i3, boolean z, String str) {
        String str2;
        String str3;
        int iIntValue;
        String str4;
        String str5 = str;
        LJJLIIIIJ(i, str5);
        AdChargeMonitor.ErrorCode errorCode = AdChargeMonitor.ErrorCode.SDK_AD_SHOW_FAIL;
        if (str5 == null) {
            str2 = "";
        } else {
            str2 = str5;
        }
        HashMap<String, Integer> map2 = LJJJ;
        C1695420u6z c1695420u6zLJJIIZ = LJJIIZ();
        if (c1695420u6zLJJIIZ == null || (str3 = c1695420u6zLJJIIZ.LJI) == null) {
            str3 = "";
        }
        Integer num = map2.get(str3);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        LJJJJJL(1, null, errorCode, i, str2, iIntValue, i2, z, map);
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        if (interfaceC2236631CZe != null) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
            if (z) {
                str4 = "preload";
            } else {
                str4 = "open";
            }
            mutableMap.put(Scene.SCENE_SERVICE, str4);
            mutableMap.put("current_load_ad_index", String.valueOf(i3));
            if (str5 == null) {
                str5 = "";
            }
            mutableMap.put("error_msg", str5);
            mutableMap.put("error_code", String.valueOf(i));
            interfaceC2236631CZe.LJIIIIZZ("iaa_ad_show_fail", null, mutableMap);
        }
    }

    public final void LJJJJJ(int i, AdChargeMonitor.ErrorCode errorCode, int i2, String str, boolean z, Map<String, String> map) {
        String str2;
        String str3;
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            jSONObject.put("error_code", errorCode.getValue());
            jSONObject.put("error_code_str", errorCode.name());
            C1695330u6q c1695330u6q = this.LIZ;
            String str4 = "";
            if (c1695330u6q == null || (str2 = c1695330u6q.LJ) == null) {
                str2 = "";
            }
            jSONObject.put("parent_content_id", str2);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 == null || (str3 = c1695330u6q2.LIZ) == null) {
                str3 = "";
            }
            jSONObject.put("aweme_id", str3);
            jSONObject.put("error_desc", str);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, i2);
            String str5 = this.LJII;
            if (str5 != null) {
                str4 = str5;
            }
            jSONObject.put("enter_from", str4);
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("is_preload", i3);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (StringExtKt.isNotNullOrEmpty(entry.getValue())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            LJJIFFI(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay3", "moadlosta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJLIIIJLLLLLLLZ(final String params, final String creatorId, final int i, final int i2, final int i3, final Map logMap) {
        final List<C1695410u6y> listLIZIZ;
        String strRelease;
        int iIntValue;
        C1695420u6z c1695420u6zLJJIIZ;
        int iIntValue2;
        String strLIZJ;
        String str;
        String str2;
        int iIntValue3;
        int iIntValue4;
        Observable<SendAwardResponse> observableSubscribeOn;
        C1695480u75 c1695480u75;
        Integer num;
        int iIntValue5;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC2236631CZe interfaceC2236631CZe = this.LJ;
        Integer numValueOf = null;
        if (interfaceC2236631CZe != null) {
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
            mutableMap.put("current_load_ad_index", String.valueOf(i));
            mutableMap.put("watch_count", String.valueOf(i2));
            mutableMap.put("retry_times", String.valueOf(i3));
            interfaceC2236631CZe.LJIIIIZZ("iaa_start_send_award", null, mutableMap);
        }
        C1695530u7A c1695530u7A = this.LJIL.get(i);
        if (c1695530u7A != null && (listLIZIZ = c1695530u7A.LIZIZ()) != null) {
            String strLJJIJLIJ = LJJIJLIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求发放奖励开始 adIndex=");
            sb.append(i);
            ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
            Pair[] pairArr = new Pair[3];
            if (i2 > 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(creatorId);
                sb2.append("000");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = creatorId;
            }
            pairArr[0] = TuplesKt.to("creator_id", strRelease);
            pairArr[1] = TuplesKt.to("ce_watch_status", this.LJFF);
            Integer num2 = LJJJIL.get(creatorId);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            pairArr[2] = TuplesKt.to("ce_episode_ranks", String.valueOf(iIntValue));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(logMap);
            C1695420u6z c1695420u6zLJJIIZ2 = LJJIIZ();
            if ((c1695420u6zLJJIIZ2 != null && c1695420u6zLJJIIZ2.LJIJ == 3) || ((c1695420u6zLJJIIZ = LJJIIZ()) != null && c1695420u6zLJJIIZ.LJIJ == 1)) {
                for (C1695410u6y c1695410u6y : listLIZIZ) {
                    if (Intrinsics.areEqual(c1695410u6y.LJFF(), c1695410u6y.LIZ())) {
                        mapMutableMapOf.put("progress", "100");
                    } else {
                        Integer numLIZIZ = c1695410u6y.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue5 = numLIZIZ.intValue();
                        } else {
                            iIntValue5 = 0;
                        }
                        mapMutableMapOf.put("progress", String.valueOf(iIntValue5));
                    }
                    ALog.i(LJJIJLIJ(), "requestGetAward: " + c1695410u6y.LJFF() + ", " + c1695410u6y.LIZ() + ", " + c1695410u6y.LIZIZ() + ", progress=" + mapMutableMapOf.get("progress"));
                }
            }
            LJJLIIIJL("ce_iaa_pre_success", mapMutableMapOf);
            InterfaceC2236631CZe interfaceC2236631CZe2 = this.LJ;
            if (interfaceC2236631CZe2 != null) {
                interfaceC2236631CZe2.LJIIIIZZ("iaa_ad_pre_success", null, mapMutableMapOf);
            }
            try {
                String str3 = (String) logMap.get("page");
                if (str3 == null) {
                    str3 = "0";
                }
                Integer numLIZ = C099H.LIZ(str3);
                if (numLIZ != null) {
                    iIntValue2 = numLIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.abi.pay3", "requestGetAward", "java/lang/Exception", ProfileManager.VERSION);
                iIntValue2 = 0;
            }
            C1695530u7A c1695530u7A2 = this.LJIL.get(i);
            String str4 = "";
            if (c1695530u7A2 == null || (strLIZJ = c1695530u7A2.LIZJ()) == null) {
                strLIZJ = "";
            }
            Lazy lazy = PaymentADChargeAPI.LIZ;
            C1695420u6z c1695420u6zLJJIIZ3 = LJJIIZ();
            if (c1695420u6zLJJIIZ3 != null) {
                str = c1695420u6zLJJIIZ3.LJ;
            } else {
                str = null;
            }
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q == null || (str2 = c1695330u6q.LIZ) == null) {
                str2 = "";
            }
            int i4 = this.LJJIJIIJI;
            String parentContentId = this.LJJIJ;
            if (c1695330u6q != null && (c1695480u75 = c1695330u6q.LJIIIZ) != null && (num = c1695480u75.LIZ) != null) {
                iIntValue3 = num.intValue();
            } else {
                iIntValue3 = -1;
            }
            String str5 = (String) logMap.get("from_entry");
            if (str5 == null) {
                str5 = "";
            }
            C1695420u6z c1695420u6zLJJIIZ4 = LJJIIZ();
            if (c1695420u6zLJJIIZ4 != null) {
                numValueOf = Integer.valueOf(c1695420u6zLJJIIZ4.LJIJ);
            }
            CampaignAdExtra campaignAdExtra = this.LJIJ;
            String entPaidUgParam = this.LJIJJLI;
            String str6 = this.LJIJI;
            Intrinsics.checkNotNullParameter(parentContentId, "parentContentId");
            Intrinsics.checkNotNullParameter(entPaidUgParam, "entPaidUgParam");
            PaymentADChargeAPI.API apiLIZ = PaymentADChargeAPI.LIZ();
            String json = GsonProtectorUtils.toJson(new Gson(), listLIZIZ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            if (str != null) {
                str4 = str;
            }
            if (numValueOf != null) {
                iIntValue4 = numValueOf.intValue();
            } else {
                iIntValue4 = 0;
            }
            Observable<SendAwardResponse> observableObserveOn = apiLIZ.requestSendAward(json, creatorId, params, str4, str2, i2, i4, parentContentId, iIntValue3, str5, iIntValue4, campaignAdExtra, iIntValue2, strLIZJ, entPaidUgParam, str6).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS135S0100000_48((Function1) new Function1<SendAwardResponse, Unit>() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility$requestGetAward$disposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SendAwardResponse sendAwardResponse) {
                        String str7;
                        SendAwardResponse sendAwardResponse2 = sendAwardResponse;
                        PaymentAdUnlockAbility paymentAdUnlockAbility = this.this$0;
                        Intrinsics.checkNotNull(sendAwardResponse2);
                        List<C1695410u6y> list = listLIZIZ;
                        int i5 = i;
                        int i6 = i2;
                        C1695420u6z c1695420u6zLJJIIZ5 = this.this$0.LJJIIZ();
                        if (c1695420u6zLJJIIZ5 == null || (str7 = c1695420u6zLJJIIZ5.LJI) == null) {
                            str7 = "";
                        }
                        paymentAdUnlockAbility.LJJLI(sendAwardResponse2, list, i5, i6, str7, params, i3, logMap);
                        return Unit.INSTANCE;
                    }
                }, 65), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility$requestGetAward$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        String strLJJIJLIJ2 = this.this$0.LJJIJLIJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("requestSendAward: fail, errorMsg=");
                        sb3.append(th2.getMessage());
                        sb3.append(", retryTimes=");
                        sb3.append(i3);
                        ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb3));
                        int i5 = i3;
                        if (i5 == 0) {
                            String strLJJIJLIJ3 = this.this$0.LJJIJLIJ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("请求发放奖励失败3次，adIndex=");
                            sb4.append(i);
                            ALog.i(strLJJIJLIJ3, StringBuilderCache.release(sb4));
                            this.this$0.LJJJLZIJ();
                            PaymentAdUnlockAbility paymentAdUnlockAbility = this.this$0;
                            String message = th2.getMessage();
                            if (message == null) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("请求发放奖励失败3次; ");
                                sb5.append(th2);
                                message = StringBuilderCache.release(sb5);
                            }
                            paymentAdUnlockAbility.LJJJJIZL(-1, message, AdChargeLogIdInterceptor.b);
                        } else {
                            this.this$0.LJJLIIIJLLLLLLLZ(params, creatorId, i, i2, i5 - 1, logMap);
                        }
                        return Unit.INSTANCE;
                    }
                }, 65));
                return;
            }
            return;
        }
        String strLJJIJLIJ2 = LJJIJLIJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("requestGetAward: return cuz no award for index=");
        sb3.append(i);
        ALog.i(strLJJIJLIJ2, StringBuilderCache.release(sb3));
        InterfaceC2236631CZe interfaceC2236631CZe3 = this.LJ;
        if (interfaceC2236631CZe3 != null) {
            Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(logMap);
            mutableMap2.put("current_load_ad_index", String.valueOf(i));
            mutableMap2.put("watch_count", String.valueOf(i2));
            mutableMap2.put("retry_times", String.valueOf(i3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("no award fo ");
            sb4.append(i);
            mutableMap2.put("error_msg", StringBuilderCache.release(sb4));
            interfaceC2236631CZe3.LJIIIIZZ("iaa_send_award_fail", null, mutableMap2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c1 A[PHI: r26
      0x02c1: PHI (r26v2 java.lang.String) = (r26v1 java.lang.String), (r26v4 java.lang.String), (r26v4 java.lang.String), (r26v4 java.lang.String) binds: [B:161:0x02bd, B:71:0x015a, B:73:0x0160, B:75:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0404 A[PHI: r10
      0x0404: PHI (r10v4 boolean) = (r10v6 boolean), (r10v6 boolean), (r10v7 boolean) binds: [B:224:0x036d, B:225:0x036f, B:222:0x0369] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(final int r40, final java.util.Map<java.lang.String, java.lang.String> r41, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r42, final int r43, final boolean r44, final int r45) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility.LJJLIL(int, java.util.Map, kotlin.jvm.functions.Function1, int, boolean, int):void");
    }

    public void LJJLI(SendAwardResponse response, List<C1695410u6y> rewardConfig, int i, int i2, String creatorId, String params, int i3, Map<String, String> logMap) {
        Integer numLIZIZ;
        C1023260ccr c1023260ccrLJJLIIIJLJLI;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C1023260ccr c1023260ccrLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
        if (c1023260ccrLJJLIIIJLJLI2 != null && (numLIZIZ = c1023260ccrLJJLIIIJLJLI2.LIZIZ()) != null && numLIZIZ.intValue() == 0 && (c1023260ccrLJJLIIIJLJLI = response.LJJLIIIJLJLI()) != null && (numLIZJ = c1023260ccrLJJLIIIJLJLI.LIZJ()) != null && numLIZJ.intValue() == 1) {
            C1690090tyO.LIZ = true;
        }
    }

    public final void LJJJJLI(int i, String parentContentId, int i2, Map<String, String> logMap, int i3, int i4, String errorDesc, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(parentContentId, "parentContentId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            jSONObject.put("parent_content_id", parentContentId);
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null) {
                str2 = c1695330u6q.LIZ;
            } else {
                str2 = null;
            }
            jSONObject.put("aweme_id", str2);
            jSONObject.put("enter_from", this.LJII);
            jSONObject.put("ad_index", i2);
            jSONObject.put("retry_times", i3);
            jSONObject.put("error_code", i4);
            jSONObject.put("error_desc", errorDesc);
            jSONObject.put("logid", str);
            for (Map.Entry<String, String> entry : logMap.entrySet()) {
                if (StringExtKt.isNotNullOrEmpty(entry.getValue())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            LJJIIJ(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay3", "mogsenawacon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJJJJL(int i, AdChargeMonitor.SuccessType successType, AdChargeMonitor.ErrorCode errorCode, int i2, String errorDesc, int i3, int i4, boolean z, Map<String, String> logMap) {
        String str;
        String str2;
        int i5;
        String str3;
        int i6;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            String str4 = logMap.get("iaa_load_playlet_id");
            String str5 = logMap.get("iaa_load_aid");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            if (successType != null) {
                jSONObject.put("success_type", successType);
            }
            jSONObject.put("error_code", errorCode.getValue());
            jSONObject.put("error_code_str", errorCode.name());
            C1695330u6q c1695330u6q = this.LIZ;
            String str6 = "";
            if (c1695330u6q == null || (str = c1695330u6q.LJ) == null) {
                str = "";
            }
            jSONObject.put("parent_content_id", str);
            C1695330u6q c1695330u6q2 = this.LIZ;
            if (c1695330u6q2 == null || (str2 = c1695330u6q2.LIZ) == null) {
                str2 = "";
            }
            jSONObject.put("aweme_id", str2);
            jSONObject.put("error_desc", errorDesc);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, i2);
            String str7 = this.LJII;
            if (str7 != null) {
                str6 = str7;
            }
            jSONObject.put("enter_from", str6);
            jSONObject.put("ad_watch_count", i3);
            jSONObject.put("ad_watch_success_count", i4);
            int i7 = 1;
            if (z) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.put("with_preload", i5);
            C1695330u6q c1695330u6q3 = this.LIZ;
            String str8 = null;
            if (c1695330u6q3 != null) {
                str3 = c1695330u6q3.LJ;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, str4)) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.put("iaa_preload_is_same_playlet", i6);
            C1695330u6q c1695330u6q4 = this.LIZ;
            if (c1695330u6q4 != null) {
                str8 = c1695330u6q4.LIZ;
            }
            if (!Intrinsics.areEqual(str8, str5)) {
                i7 = 0;
            }
            jSONObject.put("iaa_preload_is_same_aweme", i7);
            for (Map.Entry<String, String> entry : logMap.entrySet()) {
                if (StringExtKt.isNotNullOrEmpty(entry.getValue())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            LJJIII(jSONObject, successType);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay3", "monitorAdShowStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
