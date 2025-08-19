package com.bytedance.apm.agent.v2.instrumentation;

import X.C0CY5;
import X.C439480H5b;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.agent.v2.instrumentation.FragmentTimeAgent;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.thread.ApmHandlerThread;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class FragmentTimeAgent {
    public static long sCheckVisibilityStartTime = 0;
    public static String sFragmentName = null;
    public static long sMaxWaitTime = 60000;
    public static HashSet<String> sMethodSet = new HashSet<>(32);
    public static long sOnActivityCreatedEnd;
    public static long sOnActivityCreatedStart;
    public static long sOnCreateEnd;
    public static long sOnCreateStart;
    public static ViewTreeObserver.OnGlobalLayoutListener sOnGlobalLayoutListener;
    public static long sOnResumeEnd;
    public static long sOnResumeStart;
    public static long sOnViewCreatedEnd;
    public static long sOnViewCreatedStart;
    public static boolean sReported;
    public static WeakReference<View> sRootViewRef;
    public static Runnable sWaitViewTimeoutRunnable;

    public static boolean isValid(String str) {
        if (!sReported && TextUtils.equals(str, sFragmentName)) {
            return true;
        }
        return false;
    }

    public static void onHiddenChanged(Fragment fragment, boolean z) {
        if (z) {
            return;
        }
        try {
            String canonicalName = fragment.getClass().getCanonicalName();
            Integer numLIZ = C0CY5.LIZ(canonicalName);
            if (numLIZ != null && numLIZ.intValue() > 0) {
                registerOnGlobalLayoutListener(canonicalName, fragment.getView(), numLIZ, System.currentTimeMillis(), "fragmentOnHiddenChangedToViewShow");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent", "ohidcha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onResumeShow(Fragment fragment, String str) {
        if (fragment.getUserVisibleHint() && !fragment.isHidden()) {
            try {
                Integer numLIZ = C0CY5.LIZ(str);
                if (numLIZ != null && numLIZ.intValue() > 0) {
                    registerOnGlobalLayoutListener(str, fragment.getView(), numLIZ, sOnCreateStart, "fragmentOnCreateToViewShow");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent", "onResumeShow", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void setUserVisibleHint(Fragment fragment, boolean z) {
        if (z && fragment.isResumed() && !fragment.isHidden()) {
            try {
                String canonicalName = fragment.getClass().getCanonicalName();
                Integer numLIZ = C0CY5.LIZ(canonicalName);
                if (numLIZ != null && numLIZ.intValue() > 0) {
                    registerOnGlobalLayoutListener(canonicalName, fragment.getView(), numLIZ, System.currentTimeMillis(), "fragmentUserVisibleToViewShow");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent", "seusvishin", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void reportTraceTime(String str, final String str2, final long j, final long j2) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zContains = FragmentTimeAgent.sMethodSet.contains(FragmentTimeAgent.sFragmentName);
                FragmentTimeAgent.sMethodSet.add(FragmentTimeAgent.sFragmentName);
                FragmentTimeAgent.reportStats(zContains, str2, j, j2);
            }
        });
    }

    public static void onTrace(Fragment fragment, String str, String str2, boolean z) {
        if (TextUtils.equals("onCreate", str2)) {
            if (z) {
                sFragmentName = str;
                sOnCreateStart = System.currentTimeMillis();
                if (sMaxWaitTime == 0) {
                    sMaxWaitTime = ApmDelegate.getInstance().getApmInitConfig().LIZJ;
                }
                sReported = false;
                return;
            }
            if (!isValid(str)) {
                return;
            }
            sOnCreateEnd = System.currentTimeMillis();
            return;
        }
        if (TextUtils.equals("onViewCreated", str2) && isValid(str)) {
            if (z) {
                if (sOnCreateStart <= 0) {
                    return;
                }
                sOnViewCreatedStart = System.currentTimeMillis();
                return;
            } else {
                if (sOnCreateStart <= 0) {
                    return;
                }
                sOnViewCreatedEnd = System.currentTimeMillis();
                return;
            }
        }
        if (TextUtils.equals("onActivityCreated", str2) && isValid(str)) {
            if (z) {
                if (sOnCreateStart <= 0) {
                    return;
                }
                sOnActivityCreatedStart = System.currentTimeMillis();
                return;
            } else {
                if (sOnCreateStart <= 0) {
                    return;
                }
                sOnActivityCreatedEnd = System.currentTimeMillis();
                return;
            }
        }
        if (!TextUtils.equals("onResume", str2) || !isValid(str)) {
            return;
        }
        if (z) {
            if (sOnCreateStart <= 0) {
                return;
            }
            sOnResumeStart = System.currentTimeMillis();
            onResumeShow(fragment, str);
            return;
        }
        if (sOnCreateStart <= 0) {
            return;
        }
        sOnResumeEnd = System.currentTimeMillis();
        try {
            Integer numLIZ = C0CY5.LIZ(str);
            if (numLIZ == null || numLIZ.intValue() <= 0) {
                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        boolean zContains = FragmentTimeAgent.sMethodSet.contains(FragmentTimeAgent.sFragmentName);
                        FragmentTimeAgent.sMethodSet.add(FragmentTimeAgent.sFragmentName);
                        FragmentTimeAgent.reportStats(zContains, null, 0L, 0L);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent", "onTrace", "java/lang/Exception", ProfileManager.VERSION);
        }
        sReported = true;
        sFragmentName = null;
    }

    public static void reportStats(boolean z, String str, long j, long j2) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "onCreate");
            jSONObject.put("start", sOnCreateStart);
            jSONObject.put("end", sOnCreateEnd);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "onViewCreated");
            jSONObject2.put("start", sOnViewCreatedStart);
            jSONObject2.put("end", sOnViewCreatedEnd);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", "onActivityCreated");
            jSONObject3.put("start", sOnActivityCreatedStart);
            jSONObject3.put("end", sOnActivityCreatedEnd);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("name", "onResume");
            jSONObject4.put("start", sOnResumeStart);
            jSONObject4.put("end", sOnResumeEnd);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            jSONArray.put(jSONObject2);
            jSONArray.put(jSONObject3);
            jSONArray.put(jSONObject4);
            if (str != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("name", str);
                jSONObject5.put("start", j);
                jSONObject5.put("end", j2);
                jSONArray.put(jSONObject5);
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("name", "page_load_stats");
            jSONObject6.put("page_type", "fragment");
            jSONObject6.put("start", sOnCreateStart);
            jSONObject6.put("spans", jSONArray);
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            jSONObject6.put("launch_mode", i);
            jSONObject6.put("collect_from", 1);
            jSONObject6.put("page_name", sFragmentName);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("trace", jSONObject6);
            C439480H5b.LIZ("page_load_trace", null, null, jSONObject7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent", "reportStats", "java/lang/Exception", ProfileManager.VERSION);
            if (ApmContext.isDebugMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void registerOnGlobalLayoutListener(String str, View view, final Integer num, final long j, final String str2) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        if (num != null && num.intValue() > 0) {
            sFragmentName = str;
            WeakReference<View> weakReference = sRootViewRef;
            if (weakReference != null && weakReference.get() != view) {
                ViewTreeObserver viewTreeObserver = sRootViewRef.get().getViewTreeObserver();
                if (viewTreeObserver.isAlive() && (onGlobalLayoutListener = sOnGlobalLayoutListener) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                }
                if (sWaitViewTimeoutRunnable != null) {
                    QmiHandler.removeCallbacks2(ApmHandlerThread.getDefaultMainHandler(), sWaitViewTimeoutRunnable);
                }
            }
            sRootViewRef = new WeakReference<>(view);
            sCheckVisibilityStartTime = 0L;
            sOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0jVs
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        WeakReference<View> weakReference2 = FragmentTimeAgent.sRootViewRef;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(FragmentTimeAgent.sRootViewRef.get(), num.intValue());
                            if (FragmentTimeAgent.sCheckVisibilityStartTime == 0) {
                                FragmentTimeAgent.sCheckVisibilityStartTime = System.currentTimeMillis();
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() > 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (FragmentTimeAgent.sRootViewRef.get().getViewTreeObserver().isAlive() && FragmentTimeAgent.sOnGlobalLayoutListener != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(FragmentTimeAgent.sRootViewRef.get().getViewTreeObserver(), FragmentTimeAgent.sOnGlobalLayoutListener);
                                }
                                FragmentTimeAgent.sOnGlobalLayoutListener = null;
                                FragmentTimeAgent.sRootViewRef = null;
                                if (FragmentTimeAgent.sWaitViewTimeoutRunnable != null) {
                                    QmiHandler.removeCallbacks2(ApmHandlerThread.getDefaultMainHandler(), FragmentTimeAgent.sWaitViewTimeoutRunnable);
                                }
                                long j2 = j;
                                long j3 = jCurrentTimeMillis - j2;
                                if (jCurrentTimeMillis - FragmentTimeAgent.sCheckVisibilityStartTime > 1 && j3 < FragmentTimeAgent.sMaxWaitTime) {
                                    FragmentTimeAgent.reportTraceTime(FragmentTimeAgent.sFragmentName, str2, j2, jCurrentTimeMillis);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent$3", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), sOnGlobalLayoutListener);
            sWaitViewTimeoutRunnable = new Runnable() { // from class: X.08GC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WeakReference<View> weakReference2;
                    try {
                        if (FragmentTimeAgent.sOnGlobalLayoutListener != null && (weakReference2 = FragmentTimeAgent.sRootViewRef) != null && weakReference2.get() != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(FragmentTimeAgent.sRootViewRef.get().getViewTreeObserver(), FragmentTimeAgent.sOnGlobalLayoutListener);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.agent.v2.instrumentation.FragmentTimeAgent$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            ApmHandlerThread.getDefaultMainHandler().postDelayed(sWaitViewTimeoutRunnable, sMaxWaitTime);
        }
    }
}
