package com.bytedance.apm.agent.instrumentation;

import X.C0CY5;
import X.C1287980jVp;
import X.C439480H5b;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.apm.agent.instrumentation.FragmentInstrumentation;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.thread.ApmHandlerThread;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class FragmentInstrumentation {
    public static long sCheckVisibilityStartTime;
    public static String sFragmentName;
    public static long sMaxWaitTime;
    public static HashSet<String> sMethodSet = new HashSet<>(32);
    public static long sOnActivityCreatedEnd;
    public static long sOnActivityCreatedStart;
    public static long sOnCreateEnd;
    public static String sOnCreateFragmentName;
    public static long sOnCreateStart;
    public static long sOnCreateTime;
    public static ViewTreeObserver.OnGlobalLayoutListener sOnGlobalLayoutListener;
    public static long sOnResumeEnd;
    public static long sOnResumeStart;
    public static long sOnViewCreatedEnd;
    public static long sOnViewCreatedStart;
    public static WeakReference<View> sRootViewRef;
    public static Runnable sWaitViewTimeoutRunnable;

    public static boolean isValid(String str) {
        if (!TextUtils.isEmpty(sFragmentName) && TextUtils.equals(str, sFragmentName)) {
            return true;
        }
        return false;
    }

    public static void onCreate(String str) {
        sOnCreateFragmentName = str;
        sOnCreateTime = System.currentTimeMillis();
        if (sMaxWaitTime == 0) {
            sMaxWaitTime = ApmDelegate.getInstance().getApmInitConfig().LIZJ;
        }
    }

    public static void onPause(Fragment fragment) throws JSONException {
        if (fragment.getUserVisibleHint() && !fragment.isHidden()) {
            C1287980jVp.LIZ(fragment, false);
        }
    }

    public static void onResume(Fragment fragment) {
        if (fragment.getUserVisibleHint() && !fragment.isHidden()) {
            String canonicalName = fragment.getClass().getCanonicalName();
            try {
                C1287980jVp.LIZ(fragment, true);
                if (!TextUtils.equals(canonicalName, sOnCreateFragmentName)) {
                    return;
                }
                registerOnGlobalLayoutListener(canonicalName, fragment.getView(), C0CY5.LIZ(canonicalName), sOnCreateTime, "fragmentOnCreateToViewShow");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void onHiddenChanged(Fragment fragment, boolean z) throws JSONException {
        C1287980jVp.LIZ(fragment, !z);
        if (!z) {
            try {
                String canonicalName = fragment.getClass().getCanonicalName();
                registerOnGlobalLayoutListener(canonicalName, fragment.getView(), C0CY5.LIZ(canonicalName), System.currentTimeMillis(), "fragmentOnHiddenChangedToViewShow");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation", "ohidcha1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void setUserVisibleHint(Fragment fragment, boolean z) throws JSONException {
        if (fragment.isResumed() && !fragment.isHidden()) {
            C1287980jVp.LIZ(fragment, z);
            if (z) {
                try {
                    String canonicalName = fragment.getClass().getCanonicalName();
                    registerOnGlobalLayoutListener(canonicalName, fragment.getView(), C0CY5.LIZ(canonicalName), System.currentTimeMillis(), "fragmentUserVisibleToViewShow");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation", "seusvishin", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void onTrace(Fragment fragment, String str, String str2, boolean z) throws JSONException {
        boolean z2;
        if (TextUtils.equals("onCreate", str2)) {
            if (z) {
                sFragmentName = str;
                sOnCreateStart = System.currentTimeMillis();
                return;
            } else {
                if (!isValid(str)) {
                    return;
                }
                sOnCreateEnd = System.currentTimeMillis();
                return;
            }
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
            return;
        }
        if (sOnCreateStart <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sOnResumeEnd = jCurrentTimeMillis;
        if (jCurrentTimeMillis - sOnCreateStart < 5000) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("begin_time", sOnCreateStart);
                jSONObject.put("end_time", sOnResumeEnd);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("onCreate", sOnCreateEnd - sOnCreateStart);
                jSONObject2.put("onViewCreated", sOnViewCreatedEnd - sOnViewCreatedStart);
                jSONObject2.put("onActivityCreated", sOnActivityCreatedEnd - sOnActivityCreatedStart);
                jSONObject2.put("onResume", sOnResumeEnd - sOnResumeStart);
                jSONObject2.put("fragment_create_to_resume", sOnResumeEnd - sOnCreateStart);
                if (fragment != null && fragment.getActivity() != null) {
                    jSONObject.put("attached_activity", fragment.getActivity().getClass().getName());
                }
                jSONObject.put("page_type", "fragment");
                JSONObject jSONObject3 = new JSONObject();
                HashSet<String> hashSet = sMethodSet;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sFragmentName);
                sb.append(str2);
                if (!hashSet.contains(StringBuilderCache.release(sb))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jSONObject3.put("is_first", z2);
                jSONObject3.put(Scene.SCENE_SERVICE, str);
                HashSet<String> hashSet2 = sMethodSet;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(sFragmentName);
                sb2.append(str2);
                hashSet2.add(StringBuilderCache.release(sb2));
                C439480H5b.LIZ("page_load", jSONObject2, jSONObject3, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation", "onTrace", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        sOnCreateStart = 0L;
        sFragmentName = null;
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
            sOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0jVr
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        WeakReference<View> weakReference2 = FragmentInstrumentation.sRootViewRef;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(FragmentInstrumentation.sRootViewRef.get(), num.intValue());
                            if (FragmentInstrumentation.sCheckVisibilityStartTime == 0) {
                                FragmentInstrumentation.sCheckVisibilityStartTime = System.currentTimeMillis();
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() > 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (FragmentInstrumentation.sRootViewRef.get().getViewTreeObserver().isAlive() && FragmentInstrumentation.sOnGlobalLayoutListener != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(FragmentInstrumentation.sRootViewRef.get().getViewTreeObserver(), FragmentInstrumentation.sOnGlobalLayoutListener);
                                }
                                FragmentInstrumentation.sOnGlobalLayoutListener = null;
                                FragmentInstrumentation.sRootViewRef = null;
                                if (FragmentInstrumentation.sWaitViewTimeoutRunnable != null) {
                                    QmiHandler.removeCallbacks2(ApmHandlerThread.getDefaultMainHandler(), FragmentInstrumentation.sWaitViewTimeoutRunnable);
                                }
                                long j2 = jCurrentTimeMillis - j;
                                if (jCurrentTimeMillis - FragmentInstrumentation.sCheckVisibilityStartTime > 1 && j2 < FragmentInstrumentation.sMaxWaitTime) {
                                    String str3 = FragmentInstrumentation.sFragmentName;
                                    AsyncEventManager.getInstance().post(new RunnableC439470H5a(str2, j2, str3));
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), sOnGlobalLayoutListener);
            sWaitViewTimeoutRunnable = new Runnable() { // from class: X.08G4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WeakReference<View> weakReference2;
                    try {
                        if (FragmentInstrumentation.sOnGlobalLayoutListener != null && (weakReference2 = FragmentInstrumentation.sRootViewRef) != null && weakReference2.get() != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(FragmentInstrumentation.sRootViewRef.get().getViewTreeObserver(), FragmentInstrumentation.sOnGlobalLayoutListener);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.FragmentInstrumentation$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            ApmHandlerThread.getDefaultMainHandler().postDelayed(sWaitViewTimeoutRunnable, sMaxWaitTime);
        }
    }
}
