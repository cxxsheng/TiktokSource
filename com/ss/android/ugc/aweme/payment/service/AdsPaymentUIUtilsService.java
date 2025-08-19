package com.ss.android.ugc.aweme.payment.service;

import X.C1345490l0a;
import X.C1670160tSF;
import X.C1681230tk6;
import X.C1684710tpi;
import X.C1691100u01;
import X.C1692950u30;
import X.C1693280u3X;
import X.C1693290u3Y;
import X.C1693640u47;
import X.C1693930u4a;
import X.C1693940u4b;
import X.C1694090u4q;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694240u55;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C1CZ5;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1655406Tl;
import X.InterfaceC1693040u39;
import X.InterfaceC1693070u3C;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.UnlockType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class AdsPaymentUIUtilsService implements IAdsPaymentUIUtilsService {
    public static volatile AdsPaymentUIUtilsService LIZ;

    public static AdsPaymentUIUtilsService LIZLLL() {
        if (LIZ == null) {
            synchronized (AdsPaymentUIUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new AdsPaymentUIUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZIZ(Function1 result, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(result, "result");
        AdsPaymentUIUtils.LIZ(result, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZ(Context context, Bitmap bitmap, int i, int i2, Function1<? super BitmapDrawable, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AdsPaymentUIUtils.LIZJ(context, bitmap, i, i2, callback);
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog] */
    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZJ(Aweme aweme, final FragmentActivity activity, C1681230tk6 adChargeVM, String eventType, String previousPage, String str, InterfaceC1693040u39 interfaceC1693040u39, Map<String, String> mobParam, Object obj, CampaignAdExtra campaignAdExtra, Function1<? super Boolean, Unit> loadCallback) {
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Integer numValueOf2;
        C1693290u3Y c1693290u3YLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adChargeVM, "adChargeVM");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        C1695330u6q c1695330u6qLIZIZ = C1695390u6w.LIZIZ(aweme);
        int i = 0;
        Map<String, String> mapLIZ = C1691100u01.LIZ(aweme, eventType, previousPage, null, null, false);
        InterfaceC1693070u3C interfaceC1693070u3CLIZJ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LIZJ(activity);
        if (interfaceC1693070u3CLIZJ != null) {
            lValueOf = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZJ(aweme.getSeriesId()));
        } else {
            lValueOf = null;
        }
        mapLIZ.put("pre_current_episode", String.valueOf(lValueOf));
        if (interfaceC1693070u3CLIZJ != null) {
            lValueOf2 = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZIZ(aweme.getSeriesId()));
        } else {
            lValueOf2 = null;
        }
        mapLIZ.put("enter_episode", String.valueOf(lValueOf2));
        if (interfaceC1693070u3CLIZJ != null) {
            SeriesViewModel seriesViewModel = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ;
            if (seriesViewModel != null) {
                i = seriesViewModel.K;
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        mapLIZ.put("is_related_bar", String.valueOf(numValueOf));
        if (interfaceC1693070u3CLIZJ != null) {
            numValueOf2 = Integer.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZLLL(aweme.getSeriesId()));
        } else {
            numValueOf2 = null;
        }
        mapLIZ.put("is_free_watch_btn", String.valueOf(numValueOf2));
        if (interfaceC1693070u3CLIZJ != null) {
            String strLIZ = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ(aweme.getSeriesId());
            if (strLIZ != null) {
                mapLIZ.put("advertise_param", strLIZ);
            }
        }
        String str2 = "";
        if (c1695330u6qLIZIZ != null) {
            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZIZ, "");
            c1693280u3X.LIZJ = activity;
            c1693280u3X.LJ = mapLIZ;
            c1693290u3YLIZ = c1693280u3X.LIZ();
        } else {
            c1693290u3YLIZ = null;
        }
        final HashMap map = new HashMap();
        map.putAll(C1692950u30.LIZ(aweme, null));
        map.put("enter_from", eventType);
        map.put("previous_page", previousPage);
        String playSlideMethod = aweme.getPlaySlideMethod();
        if (playSlideMethod != null) {
            str2 = playSlideMethod;
        }
        map.put("play_video_method", str2);
        map.put("ce_paid_entrance", CePaidEntrance.AD_ENTRANCE.getValue());
        map.put("is_landscape_status", "0");
        final Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS209S1100000_33(eventType, activity, 29));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (c1693290u3YLIZ != null) {
            if (!activity.isFinishing()) {
                C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0u37
                    @Override // X.InterfaceC1655406Tl
                    public final void LIZ() {
                    }
                };
                c1345490l0a.getClass();
                ?? LIZIZ = C1345490l0a.LIZIZ(activity, cancelType, interfaceC1655406Tl);
                LIZIZ.setNoMessage();
                LIZIZ.setBackgroundEmpty();
                objectRef.element = LIZIZ;
            }
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                iPaymentServiceLJIILJJIL.LJIIIZ(c1693290u3YLIZ, new C1CZ5() { // from class: com.ss.android.ugc.aweme.payment.service.AdsPaymentUIUtilsService$loadAdChargeAd$3
                    @Override // X.C1CZ5
                    public final void LJI(Long l) {
                    }

                    @Override // X.C1CZ5
                    public final void LJIJI() {
                    }

                    @Override // X.C1CZ5
                    public final void LJLJJI(C1670160tSF params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJII(C960790b06 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIIJ(C960800b07 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIILIIL(C1684710tpi params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIILJJIL(C1695330u6q paymentData) {
                        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                    }

                    @Override // X.C1CZ5
                    public final void LJJI(C1694220u53 params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJJJLZIJ(C964790b6Y params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJJ(C1694230u54 params) {
                        Integer numValueOf3;
                        NextLiveData<C1694240u55> nextLiveData;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1694240u55 c1694240u55 = new C1694240u55();
                        FragmentActivity fragmentActivity = activity;
                        c1694240u55.LIZ = UnlockType.UNLOCK_PROGRESS.getType();
                        c1694240u55.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(params.LIZIZ, Integer.valueOf(params.LIZ)));
                        if (fragmentActivity != null) {
                            numValueOf3 = Integer.valueOf(fragmentActivity.hashCode());
                        } else {
                            numValueOf3 = null;
                        }
                        c1694240u55.LJFF = String.valueOf(numValueOf3);
                        c1694240u55.LIZJ = params.LIZJ;
                        c1694240u55.LIZLLL = params.LIZLLL;
                        c1694240u55.LJ = params.LJ;
                        C1681230tk6 value = lazy.getValue();
                        if (value != null && (nextLiveData = value.c) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("更新解锁进度，");
                            sb.append(params);
                            sb.append(' ');
                            ALog.i("loadAdChargeAd", StringBuilderCache.release(sb));
                            nextLiveData.postValue(c1694240u55);
                        }
                    }

                    @Override // X.C1CZ5
                    public final void LJFF(C1694220u53 params) {
                        List<Integer> list;
                        C1693640u47 c1693640u47;
                        int type;
                        OrderType orderType;
                        Integer numValueOf3;
                        LifecycleCoroutineScope lifecycleScope;
                        LifecycleCoroutineScope lifecycleScope2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        String str3 = params.LIZLLL;
                        if (str3 == null || str3.length() == 0 || (list = params.LIZIZ) == null || list.isEmpty() || params.LIZ == 2) {
                            return;
                        }
                        AdsPaymentUIUtilsService adsPaymentUIUtilsService = this.a;
                        Integer num = params.LJFF;
                        String str4 = params.LJ;
                        adsPaymentUIUtilsService.getClass();
                        int type2 = VideoType.SERIES.getType();
                        if (num != null && num.intValue() == type2) {
                            C1693940u4b c1693940u4b = new C1693940u4b();
                            c1693940u4b.LJIIZILJ = str4;
                            c1693640u47 = c1693940u4b;
                        } else {
                            int type3 = VideoType.MIX.getType();
                            if (num != null && num.intValue() == type3) {
                                C1693930u4a c1693930u4a = new C1693930u4a();
                                c1693930u4a.LJIIZILJ = str4;
                                c1693640u47 = c1693930u4a;
                            } else {
                                c1693640u47 = new C1693640u47();
                            }
                        }
                        FragmentActivity fragmentActivity = activity;
                        c1693640u47.LIZ = PayStatus.SUCCESS.getType();
                        c1693640u47.LIZIZ = params.LIZLLL;
                        Integer num2 = params.LJFF;
                        if (num2 != null) {
                            type = num2.intValue();
                        } else {
                            type = VideoType.AWEME.getType();
                        }
                        c1693640u47.LIZJ = type;
                        List<Integer> arrayList = params.LIZIZ;
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        c1693640u47.LJFF = arrayList;
                        List<Integer> list2 = params.LIZIZ;
                        if (list2 != null && list2.size() > 1) {
                            orderType = OrderType.MULTIPLE_CONTENT;
                        } else {
                            orderType = OrderType.SINGLE_CONTENT;
                        }
                        c1693640u47.LIZLLL = orderType.getType();
                        if (fragmentActivity != null) {
                            numValueOf3 = Integer.valueOf(fragmentActivity.hashCode());
                        } else {
                            numValueOf3 = null;
                        }
                        c1693640u47.LJ = String.valueOf(numValueOf3);
                        c1693640u47.LJI = Boolean.TRUE;
                        c1693640u47.LJIIJJI = "iaa";
                        PaymentMonitor.LJIILIIL(c1693640u47, "iaa");
                        FragmentActivity fragmentActivity2 = activity;
                        if (fragmentActivity2 != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragmentActivity2)) != null) {
                            BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1(c1693640u47, lazy, params, null), 3, null);
                        }
                        FragmentActivity fragmentActivity3 = activity;
                        if (fragmentActivity3 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivity3)) != null) {
                            lifecycleScope.launchWhenResumed(new AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$2(activity, params, map, null));
                        }
                    }
                }, map, new ALambdaS476S0200000_3(activity, (FragmentActivity) objectRef, (Ref.ObjectRef<DoubleBallLoadingDialog>) 152));
            }
        }
    }
}
