package com.ss.android.ugc.aweme.gold.newgold;

import X.C0ZJ8;
import X.C1166480gLr;
import X.C1166570gM0;
import X.C1166610gM4;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1181120gjT;
import X.C1894850zIe;
import X.InterfaceC1166590gM2;
import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchTaskDataResult;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.network.CoinTaskApi;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchRefactorGoldHelper {
    public static C1894850zIe LIZ;
    public static String LIZJ;
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final SimpleDateFormat LIZLLL = new SimpleDateFormat("yyyyMMdd");
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(373));

    public static int LJ(C1166570gM0 c1166570gM0) {
        View view;
        InterfaceC1166590gM2 interfaceC1166590gM2;
        View rootView;
        View view2;
        if (c1166570gM0 == null || (view = c1166570gM0.LIZ) == null || view.getVisibility() != 0 || (interfaceC1166590gM2 = c1166570gM0.LJIIIIZZ) == null || (rootView = interfaceC1166590gM2.getRootView()) == null || rootView.getVisibility() != 0 || (view2 = c1166570gM0.LIZ) == null) {
            return 0;
        }
        return view2.getHeight();
    }

    public static boolean LIZ(String str) {
        String str2;
        String str3;
        if (CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
            return true;
        }
        byte[] bytes = ((Keva) LJ.getValue()).getBytes("coin_history", null);
        if (bytes != null) {
            try {
                CoinHistoryData coinHistoryData = (CoinHistoryData) AutoParcelManager.getInstance().unparcel(bytes, CoinHistoryData.class);
                if (coinHistoryData != null) {
                    try {
                        List<Pair<String, String>> list = coinHistoryData.a;
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                if (pair != null) {
                                    str2 = (String) pair.getFirst();
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(str2, str)) {
                                    if (pair == null) {
                                        str3 = null;
                                    } else {
                                        str3 = (String) pair.getSecond();
                                    }
                                    if (Intrinsics.areEqual(str3, LIZLLL.format(new Date()))) {
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        return false;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gol3.new19.sea49", "chgolhiske", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th);
                        return false;
                    }
                }
                return false;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.gol3.new19.sea49", "chgolhiske", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static void LJI(C0ZJ8 c0zj8, SearchResultParam searchResultParam) {
        if (c0zj8 != null && c0zj8.LIZ.b) {
            C1166610gM4 c1166610gM4 = C1166480gLr.LIZ;
            if (c1166610gM4.LIZ() != 1) {
                if (c1166610gM4.LIZJ() == 1) {
                    if (c0zj8.LIZ.Zk1(searchResultParam)) {
                        c0zj8.LIZ.el1();
                    }
                } else {
                    if (!c0zj8.LIZ.Zk1(searchResultParam)) {
                        return;
                    }
                    c0zj8.LIZ.el1();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
    public static void LIZLLL(SearchIntermediateViewModel intermediateViewModel, SearchNewGoldTaskViewModel searchNewGoldTaskViewModel) {
        Intrinsics.checkNotNullParameter(intermediateViewModel, "intermediateViewModel");
        if (!(!AccountProxyService.userService().isLogin()) && searchNewGoldTaskViewModel != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (!C1166650gM8.e) {
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
                try {
                    Observable<SearchTaskDataResult> searchTask = CoinTaskApi.INSTANCE.getSearchTask();
                    if (searchTask != null) {
                        searchTask.subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(intermediateViewModel, searchNewGoldTaskViewModel, 39), 26), new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(360), 26));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol3.new19.sea432", "recoid", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRequest error: ");
                    sb.append(e.getMessage());
                    C1181120gjT.LIZ("SearchNewGoldTaskViewModel", StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Integer] */
    public static CharSequence LIZIZ(int i, Context context, String str) {
        String strValueOf = String.valueOf(i);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f1179af);
        }
        SpannableString spannableString = new SpannableString(context.getString(((Number) callScope.getCallResult().value).intValue(), str, strValueOf));
        LJFF(context, spannableString, 3, str.length() + 3);
        LJFF(context, spannableString, str.length() + 8, str.length() + 8 + strValueOf.length());
        return spannableString;
    }

    public static void LJII(boolean z, C1166570gM0 c1166570gM0, SearchResultParam searchResultParam) {
        boolean z2;
        SearchNewGoldTaskViewModel.Companion.TaskState taskState;
        if (c1166570gM0 != null && c1166570gM0.LIZJ.b) {
            int i = 0;
            if (C1166480gLr.LIZ.LIZJ() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (c1166570gM0.LIZJ.Zk1(searchResultParam)) {
                    c1166570gM0.LIZIZ();
                }
                if (z && ((taskState = c1166570gM0.LIZJ.p) == SearchNewGoldTaskViewModel.Companion.TaskState.RUNNING || taskState == SearchNewGoldTaskViewModel.Companion.TaskState.RUNNING_WAIT_NEXT)) {
                    View view = c1166570gM0.LIZ;
                    if (view != null) {
                        if (c1166570gM0.LJII) {
                            i = 8;
                        }
                        view.setVisibility(i);
                        return;
                    }
                    return;
                }
                View view2 = c1166570gM0.LIZ;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
                return;
            }
            if (z && c1166570gM0.LIZJ.Zk1(searchResultParam)) {
                c1166570gM0.LIZIZ();
                View view3 = c1166570gM0.LIZ;
                if (view3 == null) {
                    return;
                }
                if (c1166570gM0.LJII) {
                    i = 8;
                }
                view3.setVisibility(i);
                return;
            }
            View view4 = c1166570gM0.LIZ;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
        }
    }

    public static void LJFF(Context context, SpannableString spannableString, int i, int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f7)), i, i2, 0);
    }

    public static JSONObject LIZJ(JSONObject result, C1166630gM6 model, String str, int i) {
        if ((i & 1) != 0) {
            result = new JSONObject();
        }
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            result.put("searchStatus", model.LJIIJJI());
            result.put("totalTime", model.LJIIZILJ());
            result.put("remainTime", model.LJIIIIZZ());
            result.put("secondLimit", model.LJIILIIL());
            result.put("everyTimeWithCoin", model.LJ());
            result.put(MiPushMessage.KEY_TITLE, model.LJIILL());
            result.put("innerText", model.LIZLLL());
            result.put("awardInfo", model.LIZ());
            result.put("remainTimeNormalTask", model.LJIIIZ());
            result.put("totalTimeNormalTask", model.LJIJ());
            result.put("finishLinkInfo", FormatExtensionKtKt.toJSONString(model.LJFF()));
            if (str != null) {
                result.put("finish_query", str);
                return result;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol3.new19.sea49", "glygoljsonob", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return result;
    }
}
