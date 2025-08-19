package com.ss.android.ugc.aweme.crossplatform;

import X.C1181120gjT;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService;
import com.ss.android.ugc.aweme.brickinter.ISearchMonitorService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImpl;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchMonitorServiceImpl implements ISearchMonitorService {
    public static HashMap<String, Long> componentDidMountMap;
    public static boolean sIsNativeTypeSet;
    public static String sNativeTypeCache;
    public static final SearchMonitorServiceImpl INSTANCE = new SearchMonitorServiceImpl();
    public static HashMap<String, Long> monitorStartMap = new HashMap<>();
    public static long startLoadIntermindateTimestamp = -1;
    public static long onSearchClickedTimestamp = -1;

    public void onSearchIntermindateComponentDidMount(Object webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
    }

    public void sendInitDataToFe(Object webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public HashMap<String, Long> getMonitorStartMap() {
        return monitorStartMap;
    }

    public final long getOnSearchClickedTimestamp() {
        return onSearchClickedTimestamp;
    }

    public final long getStartLoadIntermindateTimestamp() {
        return startLoadIntermindateTimestamp;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public void onSearchClicked() {
        onSearchClickedTimestamp = System.currentTimeMillis();
        Task.call(new Callable() { // from class: X.0gP6
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                SearchMonitorServiceImpl searchMonitorServiceImpl = SearchMonitorServiceImpl.INSTANCE;
                String experimentType = searchMonitorServiceImpl.getExperimentType(true);
                if (experimentType != null) {
                    ISearchCrossPlatformService iSearchCrossPlatformServiceLIZ = SearchCrossPlatformServiceImpl.LIZ();
                    new JSONObject().put("experiment_type", experimentType);
                    new JSONObject().put("duration", searchMonitorServiceImpl.getOnSearchClickedTimestamp() - searchMonitorServiceImpl.getStartLoadIntermindateTimestamp());
                    iSearchCrossPlatformServiceLIZ.LJII("search_transfer_rn_search_transfer", "search_clicked");
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public HashMap<String, Long> getComponentDidMountMap() {
        ToastUtils.showToast(GlobalContext.getContext().getApplicationContext(), "SearchMonitorServiceImpl-getComponentDidMountMap");
        if (componentDidMountMap == null) {
            componentDidMountMap = new HashMap<>();
        }
        HashMap<String, Long> map = componentDidMountMap;
        Intrinsics.checkNotNull(map);
        return map;
    }

    public final void setOnSearchClickedTimestamp(long j) {
        onSearchClickedTimestamp = j;
    }

    public final void setStartLoadIntermindateTimestamp(long j) {
        startLoadIntermindateTimestamp = j;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public void onStartLoadIntermediatePage(final boolean z) {
        startLoadIntermindateTimestamp = System.currentTimeMillis();
        Task.call(new Callable() { // from class: X.0gP5
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String experimentType = SearchMonitorServiceImpl.INSTANCE.getExperimentType(z);
                if (experimentType != null) {
                    ISearchCrossPlatformService iSearchCrossPlatformServiceLIZ = SearchCrossPlatformServiceImpl.LIZ();
                    new JSONObject().put("experiment_type", experimentType);
                    iSearchCrossPlatformServiceLIZ.LJII("search_transfer_rn_search_transfer", "open_search_square");
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    public final String getExperimentType(boolean z) {
        String str;
        boolean z2;
        boolean z3 = true;
        if (z) {
            if (ABManager.getInstance().getIntValue(true, "search_transfer_is_not_destroy", 31744, 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ABManager.getInstance().getIntValue(true, "search_transfer_is_prerender", 31744, 0) != 1) {
                z3 = false;
            }
            if (z2) {
                if (z3) {
                    return "rn_preload_not_destroy";
                }
                return "rn_not_destroy";
            }
            if (z3) {
                return "rn_preload_view";
            }
            return "rn_preload_data";
        }
        if (sIsNativeTypeSet) {
            return sNativeTypeCache;
        }
        if (RangesKt___RangesKt.random(new IntRange(1, 90), Random.Default) <= 5) {
            str = "native_common";
        } else {
            str = null;
        }
        sNativeTypeCache = str;
        sIsNativeTypeSet = true;
        return str;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public void monitorBridgeError(Exception e, String bridgeType) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(bridgeType, "bridgeType");
        ExceptionMonitor.ensureNotReachHere(e, bridgeType);
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        C1181120gjT.LIZJ("SearchMonitorServiceImpl", message, e);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception_message", e.getMessage());
            jSONObject.put("bridge_type", bridgeType);
            TerminalMonitor.monitorStatusRate("get_search_history_exception", 0, EventJsonBuilder.fromJSONObject(jSONObject).build());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.sea408", "mobrer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void onMonitorRNPage(final String pageName, long j, final String feFlag) {
        HashMap<String, Long> map;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(feFlag, "feFlag");
        HashMap<String, Long> map2 = componentDidMountMap;
        if (map2 != null) {
            Intrinsics.checkNotNull(map2);
            if (map2.containsKey(pageName) && (map = monitorStartMap) != null) {
                Intrinsics.checkNotNull(map);
                if (map.containsKey(pageName)) {
                    HashMap<String, Long> map3 = monitorStartMap;
                    Intrinsics.checkNotNull(map3);
                    Long lRemove = map3.remove(pageName);
                    Intrinsics.checkNotNull(lRemove);
                    long jLongValue = lRemove.longValue();
                    HashMap<String, Long> map4 = componentDidMountMap;
                    Intrinsics.checkNotNull(map4);
                    Long lRemove2 = map4.remove(pageName);
                    Intrinsics.checkNotNull(lRemove2);
                    long jLongValue2 = lRemove2.longValue();
                    if (jLongValue > 0 && jLongValue2 > 0 && j > 0) {
                        final long j2 = jLongValue2 - jLongValue;
                        final long j3 = j - jLongValue2;
                        final long j4 = j - jLongValue;
                        if (j2 > 0 && j3 > 0 && j4 > 0) {
                            Task.call(new Callable() { // from class: X.0L3N
                                @Override // java.util.concurrent.Callable
                                public final Object call() throws JSONException {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("pageLoadCostTime", j2);
                                        jSONObject.put("renderCostTime", j3);
                                        jSONObject.put("totalCostTime", j4);
                                        jSONObject.put("pageName", pageName);
                                        jSONObject.put("feFlag", feFlag);
                                        TerminalMonitor.monitorStatusRate("rn_page_load_time_mills", 0, EventJsonBuilder.fromJSONObject(jSONObject).build());
                                        return null;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.SearchMonitorServiceImpl$onMonitorRNPage$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return null;
                                    }
                                }
                            }, MobClickHelper.getExecutorService());
                        }
                    }
                }
            }
        }
    }
}
