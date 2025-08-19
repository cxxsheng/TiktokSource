package com.bytedance.ug.sdk.luckycat.impl.route;

import O.O;
import X.C1155470g46;
import X.C1160410gC4;
import X.C2012107ng;
import X.C818870Vxa;
import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class H5PageLaunchModeInterceptor implements LuckyRouteInterceptor {
    public static final C2012107ng Companion = new C2012107ng();

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    private final Uri getTargetUriByRequest(LuckyRouteRequest luckyRouteRequest) {
        Object obj;
        boolean z;
        try {
            Uri uri = Uri.parse(luckyRouteRequest.getUrl());
            boolean zLJIIIZ = C1155470g46.LJIIIZ(uri.toString());
            Uri uri2 = uri;
            if (!zLJIIIZ) {
                String queryParameter = uri.getQueryParameter("url");
                if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || !C1155470g46.LJIIIZ(queryParameter)) {
                    queryParameter = uri.getQueryParameter("surl");
                }
                Uri uri3 = Uri.parse(queryParameter);
                Intrinsics.checkExpressionValueIsNotNull(uri3, "Uri.parse(url)");
                uri2 = uri3;
            }
            Result.m1866constructorimpl(uri2);
            obj = uri2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.h5p", "gtaruribre", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("H5PageLaunchMode", O.C("parse url error. url = ", luckyRouteRequest.getUrl(), Log.getStackTraceString(thM1869exceptionOrNullimpl)));
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Uri) obj2;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        int iIntValue;
        String path;
        String path2;
        if (luckyRouteRequest != null) {
            if (!C1155470g46.LJIIJ(luckyRouteRequest.getUrl())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not h5 or lynx page ");
                sb.append(luckyRouteRequest.getUrl());
                C1160410gC4.LIZJ("H5PageLaunchMode", StringBuilderCache.release(sb));
                return false;
            }
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "h5_launch_mode");
            if (objLJIIJ instanceof Integer) {
                iIntValue = ((Integer) objLJIIJ).intValue();
            } else {
                try {
                    if (objLJIIJ instanceof String) {
                        iIntValue = Integer.parseInt((String) objLJIIJ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getH5NestingDollsMethod", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                C1160410gC4.LIZJ("H5PageLaunchMode", "settings closed");
                return false;
            }
            if (iIntValue >= 0) {
                Uri targetUriByRequest = getTargetUriByRequest(luckyRouteRequest);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" >>>>> handle url = ");
                sb2.append(targetUriByRequest);
                sb2.append(" <<<<<");
                C1160410gC4.LIZJ("H5PageLaunchMode", StringBuilderCache.release(sb2));
                if (targetUriByRequest != null) {
                    int launchMode = parseLaunchMode(luckyRouteRequest, iIntValue);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("launch mode = ");
                    sb3.append(launchMode);
                    C1160410gC4.LIZJ("H5PageLaunchMode", StringBuilderCache.release(sb3));
                    Object obj = null;
                    if (launchMode != 1) {
                        if (launchMode == 2) {
                            Activity[] activityStack = LifecycleSDK.getActivityStack();
                            Intrinsics.checkExpressionValueIsNotNull(activityStack, "LifecycleSDK.getActivityStack()");
                            Iterator it = new LinkedList(ArraysKt___ArraysKt.reversed(activityStack)).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                Activity activity = (Activity) next;
                                if (activity instanceof LuckyCatBrowserActivity) {
                                    String path3 = targetUriByRequest.getPath();
                                    Uri uriX3 = ((LuckyCatBrowserActivity) activity).X3();
                                    if (uriX3 != null) {
                                        path2 = uriX3.getPath();
                                    } else {
                                        path2 = null;
                                    }
                                    if (Intrinsics.areEqual(path3, path2)) {
                                        if (next != null) {
                                            Companion.getClass();
                                            LinkedList linkedList = new LinkedList();
                                            Activity[] activityStack2 = LifecycleSDK.getActivityStack();
                                            Intrinsics.checkExpressionValueIsNotNull(activityStack2, "LifecycleSDK.getActivityStack()");
                                            LinkedList linkedList2 = new LinkedList(ArraysKt___ArraysKt.reversed(activityStack2));
                                            for (Object objPop = linkedList2.pop(); objPop != null; objPop = linkedList2.pop()) {
                                                linkedList.add(objPop);
                                                if (Intrinsics.areEqual(objPop, next)) {
                                                    break;
                                                }
                                            }
                                            Iterator it2 = linkedList.iterator();
                                            while (it2.hasNext()) {
                                                Activity activity2 = (Activity) it2.next();
                                                C2012107ng c2012107ng = Companion;
                                                ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(activity2, 230);
                                                c2012107ng.getClass();
                                                C2012107ng.LIZ(aLambdaS851S0100000_20);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Activity[] activityStack3 = LifecycleSDK.getActivityStack();
                        Intrinsics.checkExpressionValueIsNotNull(activityStack3, "LifecycleSDK.getActivityStack()");
                        Iterator it3 = new LinkedList(ArraysKt___ArraysKt.reversed(activityStack3)).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next2 = it3.next();
                            Activity activity3 = (Activity) next2;
                            if (activity3 instanceof LuckyCatBrowserActivity) {
                                String path4 = targetUriByRequest.getPath();
                                Uri uriX32 = ((LuckyCatBrowserActivity) activity3).X3();
                                if (uriX32 != null) {
                                    path = uriX32.getPath();
                                } else {
                                    path = null;
                                }
                                if (Intrinsics.areEqual(path4, path)) {
                                    obj = next2;
                                    break;
                                }
                            }
                        }
                        Activity activity4 = (Activity) obj;
                        if (activity4 != null) {
                            C2012107ng c2012107ng2 = Companion;
                            ALambdaS851S0100000_20 aLambdaS851S0100000_202 = new ALambdaS851S0100000_20(activity4, 231);
                            c2012107ng2.getClass();
                            C2012107ng.LIZ(aLambdaS851S0100000_202);
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" >>>>> handle url finished. ");
                    sb4.append(targetUriByRequest);
                    sb4.append(" <<<<<");
                    C1160410gC4.LIZJ("H5PageLaunchMode", StringBuilderCache.release(sb4));
                }
            }
            C1160410gC4.LIZJ("H5PageLaunchMode", "settings closed");
            return false;
        }
        return false;
    }

    private final int parseLaunchMode(LuckyRouteRequest luckyRouteRequest, int i) {
        Object objCreateFailure;
        int i2;
        try {
            String queryParameter = Uri.parse(luckyRouteRequest.getUrl()).getQueryParameter("launch_mode");
            if (queryParameter != null && queryParameter.length() != 0) {
                i2 = Integer.parseInt(queryParameter);
            } else {
                i2 = i;
            }
            objCreateFailure = Integer.valueOf(i2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.h5p", "palaumod1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        return ((Number) objCreateFailure).intValue();
    }
}
