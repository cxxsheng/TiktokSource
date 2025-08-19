package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.C0OUN;
import X.C0OV6;
import X.C0OXK;
import X.C1E81;
import X.C2271271DoQ;
import X.C2271281DoR;
import X.InterfaceC2346611Gme;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class ControllerCenter {
    public static C2271271DoQ LIZ;
    public static final Map<Integer, C2271281DoR> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(42));

    public static boolean LIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static C0OXK LIZIZ(C0OV6 c0ov6) {
        Context contextLJJIJL;
        C0OXK c0oxk;
        if (c0ov6 != null && c0ov6.LJIL()) {
            contextLJJIJL = c0ov6.LJJIJL();
        } else {
            contextLJJIJL = LIZLLL(null, null).LJJIJL();
        }
        if (contextLJJIJL != null) {
            C2271281DoR c2271281DoR = (C2271281DoR) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(contextLJJIJL.hashCode()));
            if (c2271281DoR == null || (c0oxk = c2271281DoR.LIZLLL) == null) {
                return new C0OXK();
            }
            return c0oxk;
        }
        return new C0OXK();
    }

    @JvmStatic
    public static final C0OV6 LIZLLL(String str, String str2) {
        return LIZJ(str, str2).LJJII();
    }

    @JvmStatic
    public static final EntryController LJ(String str, String str2) {
        return LIZJ(str, str2).LJJIIJZLJL();
    }

    @JvmStatic
    public static final C0OUN LJFF(String str, String str2) {
        return LIZJ(str, str2).LJJIIZ();
    }

    @JvmStatic
    public static final ExtraController LJI(String str, String str2) {
        return LIZJ(str, str2).LJJIIZI();
    }

    @JvmStatic
    public static final FlashController LJII(String str, String str2) {
        return LIZJ(str, str2).LJJIJ();
    }

    @JvmStatic
    public static final PromotionListController LJIIIIZZ(String str, String str2) {
        return LIZJ(str, str2).LJJIJL();
    }

    @JvmStatic
    public static final RealRoomController LIZJ(String str, String str2) {
        String str3;
        String str4;
        String str5;
        RealRoomController realRoomController;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            str3 = str;
        } else {
            str3 = LIZJ;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                str2 = null;
            }
        } else if (str2 == null) {
            str2 = LIZLLL;
        }
        LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        if (str2 == null) {
            str2 = "";
        }
        InterfaceC2346611Gme interfaceC2346611GmeTraceController = liveRoomProvider.traceController(str4, str2);
        if ((interfaceC2346611GmeTraceController instanceof RealRoomController) && (realRoomController = (RealRoomController) interfaceC2346611GmeTraceController) != null) {
            return realRoomController;
        }
        if (!LIZ()) {
            Intrinsics.checkNotNullExpressionValue(Log.getStackTraceString(new Throwable()), "getStackTraceString(...)");
            C1E81 c1e81 = new C1E81();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("controller of ");
            sb.append(str3);
            sb.append(" not in cache");
            c1e81.LJIIJ(StringBuilderCache.release(sb));
            if (str3 == null) {
                str5 = "null";
            } else {
                str5 = str3;
            }
            c1e81.LIZLLL("c_invoke_room_id", str5);
            c1e81.LJII();
        }
        if (str3 == null) {
            str3 = "";
        }
        return new RealRoomController(str3, "", LiveRoomProvider.ECProviderSource.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1DoQ, android.app.Application$ActivityLifecycleCallbacks] */
    public static void LJIIIZ(Context context, WeakReference weakReference, String str, String str2) {
        if (!(context.getApplicationContext() instanceof Application)) {
            return;
        }
        int iHashCode = context.hashCode();
        Integer numValueOf = Integer.valueOf(iHashCode);
        Map<Integer, C2271281DoR> map = LIZIZ;
        if (map.containsKey(numValueOf)) {
            C2271281DoR c2271281DoR = (C2271281DoR) ((LinkedHashMap) map).get(Integer.valueOf(iHashCode));
            if (c2271281DoR != null) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2271281DoR.LIZ = str;
                Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
                c2271281DoR.LIZJ = weakReference;
                return;
            }
            return;
        }
        map.put(Integer.valueOf(iHashCode), new C2271281DoR(str, str2, weakReference));
        if (LIZ == null) {
            ?? r2 = new Application.ActivityLifecycleCallbacks() { // from class: X.1DoQ
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    int iHashCode2 = activity.hashCode();
                    C2271281DoR c2271281DoR2 = (C2271281DoR) ((LinkedHashMap) ControllerCenter.LIZIZ).get(Integer.valueOf(iHashCode2));
                    if (c2271281DoR2 != null) {
                        LiveRoomProvider.INSTANCE.clearRoomControllerCacheForActivity(c2271281DoR2.LIZ, c2271281DoR2.LIZIZ, false);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Object obj;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C2271281DoR c2271281DoR2 = (C2271281DoR) ((LinkedHashMap) ControllerCenter.LIZIZ).get(Integer.valueOf(activity.hashCode()));
                    if (c2271281DoR2 != null && (obj = c2271281DoR2.LIZJ.get()) != null) {
                        if (obj instanceof ILiveRoomController) {
                            LiveRoomProvider.INSTANCE.saveRoomControllerCacheForActivity(c2271281DoR2.LIZ, c2271281DoR2.LIZIZ, (ILiveRoomController) obj);
                        } else {
                            if (obj instanceof IECLiveRoomController) {
                                LiveRoomProvider.INSTANCE.saveRoomControllerCacheForActivity(c2271281DoR2.LIZ, c2271281DoR2.LIZIZ, (IECLiveRoomController) obj);
                                return;
                            }
                            throw new IllegalStateException("unknown controller type");
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    String simpleName;
                    Application application;
                    Class<? super Object> superclass;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Class<? super Object> superclass2 = activity.getClass().getSuperclass();
                    if (superclass2 != null && (superclass = superclass2.getSuperclass()) != null) {
                        simpleName = superclass.getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    if (TextUtils.equals(simpleName, "GenerateProxyAppCompatActivity") || TextUtils.equals(simpleName, "GenerateProxyActivity")) {
                        try {
                            Object objLIZ = C623802Or.LIZ(activity);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type android.app.Activity");
                            activity = (Activity) objLIZ;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.ControllerCenter$watchInner$2", "onActivityDestroyed", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    int iHashCode2 = activity.hashCode();
                    Map<Integer, C2271281DoR> map2 = ControllerCenter.LIZIZ;
                    C2271281DoR c2271281DoR2 = (C2271281DoR) ((LinkedHashMap) map2).get(Integer.valueOf(iHashCode2));
                    if (c2271281DoR2 != null) {
                        if (!ControllerCenter.LIZ()) {
                            C1E81 c1e81 = new C1E81();
                            c1e81.LJIIJ("clear controller cache of " + activity);
                            c1e81.LJII();
                        }
                        LiveRoomProvider.INSTANCE.clearRoomControllerCacheForActivity(c2271281DoR2.LIZ, c2271281DoR2.LIZIZ, true);
                        map2.remove(Integer.valueOf(iHashCode2));
                    }
                    if (map2.isEmpty()) {
                        LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
                        liveRoomProvider.clearRoomControllerCache();
                        liveRoomProvider.clearRoomControllerCacheForActivity(null, null, true);
                        Context applicationContext = activity.getApplicationContext();
                        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                            application.unregisterActivityLifecycleCallbacks(ControllerCenter.LIZ);
                        }
                        ControllerCenter.LIZ = null;
                    }
                }
            };
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(r2);
            LIZ = r2;
        }
    }
}
