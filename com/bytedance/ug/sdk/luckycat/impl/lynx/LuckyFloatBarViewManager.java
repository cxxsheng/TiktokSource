package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C1155410g40;
import X.C1157710g7i;
import X.C1160410gC4;
import X.InterfaceC1155450g44;
import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class LuckyFloatBarViewManager extends EmptyLifecycleCallback {
    public static final /* synthetic */ KProperty[] a;
    public static final Lazy b;
    public static final LuckyFloatBarViewManager c;

    public final Map<String, WeakReference<View>> LJIJJLI() {
        Lazy lazy = b;
        KProperty[] kPropertyArr = a;
        return (Map) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyFloatBarViewManager.class), "mViewMap", "getMViewMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        LuckyFloatBarViewManager luckyFloatBarViewManager = new LuckyFloatBarViewManager();
        c = luckyFloatBarViewManager;
        LifecycleSDK.registerAppLifecycleCallback(luckyFloatBarViewManager);
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(NitaOptAB.OPEN_ALL));
    }

    public static void LJIJJ(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", UIUtils.getScreenWidth(view.getContext()), 0.0f);
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(\n… 0f\n                    )");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat2, "ObjectAnimator.ofFloat(t…, targetView.alpha, 1.0f)");
            listMutableListOf.add(objectAnimatorOfFloat2);
            animatorSet.playTogether(listMutableListOf);
            animatorSet.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(android.net.Uri r5) {
        /*
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r0 = "left_margin"
            java.lang.String r0 = r5.getQueryParameter(r0)
            if (r0 != 0) goto L12
            java.lang.String r0 = "需设置left_margin\n"
            r2.append(r0)
        L12:
            java.lang.String r0 = "right_margin"
            java.lang.String r0 = r5.getQueryParameter(r0)
            if (r0 != 0) goto L1f
            java.lang.String r0 = "需设置right_margin\n"
            r2.append(r0)
        L1f:
            java.lang.String r0 = "gravity"
            java.lang.String r4 = r5.getQueryParameter(r0)
            java.lang.String r3 = "bottom_margin"
            if (r4 == 0) goto L8d
            int r1 = r4.hashCode()
            r0 = -1383228885(0xffffffffad8d9a2b, float:-1.6098308E-11)
            if (r1 == r0) goto L79
            r0 = 115029(0x1c155, float:1.6119E-40)
            if (r1 != r0) goto L8d
            java.lang.String r0 = "top"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L8d
            java.lang.String r0 = "top_margin"
            java.lang.String r0 = r5.getQueryParameter(r0)
            if (r0 != 0) goto L4c
            java.lang.String r0 = "gravity为top的时候，需设置top_margin\n"
            r2.append(r0)
        L4c:
            java.lang.String r4 = r2.toString()
            java.lang.String r0 = "msg.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            int r0 = r4.length()
            r1 = 0
            r3 = 1
            if (r0 <= 0) goto L78
            android.app.Activity r2 = com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK.getTopActivity()
            if (r2 == 0) goto L78
            int r0 = r4.length()
            int r0 = r0 - r3
            java.lang.String r1 = r4.substring(r1, r0)
            java.lang.String r0 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            android.widget.Toast r0 = android.widget.Toast.makeText(r2, r1, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L78:
            return
        L79:
            java.lang.String r0 = "bottom"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L8d
            java.lang.String r0 = r5.getQueryParameter(r3)
            if (r0 != 0) goto L4c
            java.lang.String r0 = "gravity为bottom的时候，需设置bottom_margin\n"
            r2.append(r0)
            goto L4c
        L8d:
            java.lang.String r0 = r5.getQueryParameter(r3)
            if (r0 != 0) goto L4c
            java.lang.String r0 = "gravity缺省的时候为bottom，需设置bottom_margin\n"
            r2.append(r0)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager.LJIJI(android.net.Uri):void");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
        Object objCreateFailure;
        Context context;
        super.onActivityDestroyed(activity);
        try {
            for (Map.Entry<String, WeakReference<View>> entry : c.LJIJJLI().entrySet()) {
                String key = entry.getKey();
                View view = entry.getValue().get();
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                if (Intrinsics.areEqual(context, activity)) {
                    c.LJIJJLI().remove(key);
                    C1160410gC4.LIZJ("LuckyBulletCardViewManager", "activity onDestroy, removeView url: " + key);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyFloatBarViewManager", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = new StringBuilder("onActivityDestroyed, ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            sb.append(Unit.INSTANCE);
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", sb.toString());
        }
    }

    @JvmStatic
    public static final void LJIL(Activity activity, String str) {
        String strReplace$default;
        Object objCreateFailure;
        View view = null;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "preload_popup", "show_on_success", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyFloatBarViewManager", "remv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (TextUtils.isEmpty(strReplace$default)) {
            return;
        }
        LuckyFloatBarViewManager luckyFloatBarViewManager = c;
        WeakReference<View> weakReference = luckyFloatBarViewManager.LJIJJLI().get(strReplace$default);
        if (weakReference != null) {
            view = weakReference.get();
        }
        if (activity == null) {
            activity = LifecycleSDK.getTopActivity();
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        if (view != null && frameLayout.indexOfChild(view) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        }
        Map<String, WeakReference<View>> mapLJIJJLI = luckyFloatBarViewManager.LJIJJLI();
        if (mapLJIJJLI != null) {
            TypeIntrinsics.asMutableMap(mapLJIJJLI).remove(strReplace$default);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeView url: ");
            sb.append(strReplace$default);
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                C1160410gC4.LIZJ("LuckyBulletCardViewManager", "removeView fail");
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    }

    @JvmStatic
    public static final boolean LJIJ(Context context, String str) {
        Activity topActivity;
        InterfaceC1155450g44 lynxView;
        final View realView;
        int i;
        int iDip2Px;
        int iDip2Px2;
        int iDip2Px3;
        int iDip2Px4;
        C1160410gC4.LIZJ("LuckyBulletCardViewManager", "addView");
        String strReplace$default = null;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "preload_popup", "show_on_success", false, 4, (Object) null);
        }
        if (strReplace$default == null) {
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", "schema is null");
            return false;
        }
        LuckyFloatBarViewManager luckyFloatBarViewManager = c;
        if (luckyFloatBarViewManager.LJIJJLI().containsKey(strReplace$default)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already exist, schema is ");
            sb.append(strReplace$default);
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb));
            return false;
        }
        if (context instanceof Activity) {
            topActivity = (Activity) context;
        } else {
            topActivity = LifecycleSDK.getTopActivity();
        }
        if (topActivity == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addView fail, null activity, schema is ");
            sb2.append(strReplace$default);
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb2));
            return false;
        }
        try {
            ILuckyCatBulletApi iLuckyCatBulletApiLIZ = C1155410g40.b.LIZ();
            if (iLuckyCatBulletApiLIZ != null && (lynxView = iLuckyCatBulletApiLIZ.getLynxView(topActivity, new C1157710g7i(""))) != null && (realView = lynxView.getRealView()) != null) {
                realView.setBackgroundColor(0);
                realView.setVisibility(4);
                Uri uri = Uri.parse(strReplace$default);
                if (!uri.getBooleanQueryParameter("show_on_success", false)) {
                    TimonTransmit.android_view_View_post(realView, new Runnable() { // from class: X.0fzs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view = realView;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            LuckyFloatBarViewManager luckyFloatBarViewManager2 = LuckyFloatBarViewManager.c;
                            View view2 = realView;
                            luckyFloatBarViewManager2.getClass();
                            LuckyFloatBarViewManager.LJIJJ(view2);
                        }
                    });
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                String queryParameter = uri.getQueryParameter("gravity");
                if (queryParameter != null) {
                    int iHashCode = queryParameter.hashCode();
                    if (iHashCode != -1383228885) {
                        if (iHashCode == 115029 && queryParameter.equals("top")) {
                            i = 48;
                        }
                    } else {
                        queryParameter.equals("bottom");
                    }
                    i = 80;
                } else {
                    i = 80;
                }
                layoutParams.gravity = i;
                String queryParameter2 = uri.getQueryParameter("left_margin");
                if (queryParameter2 != null) {
                    iDip2Px = Integer.parseInt(queryParameter2);
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(topActivity, 10.0f);
                }
                layoutParams.leftMargin = iDip2Px;
                String queryParameter3 = uri.getQueryParameter("right_margin");
                if (queryParameter3 != null) {
                    iDip2Px2 = Integer.parseInt(queryParameter3);
                } else {
                    iDip2Px2 = (int) UIUtils.dip2Px(topActivity, 10.0f);
                }
                layoutParams.rightMargin = iDip2Px2;
                if (layoutParams.gravity == 48) {
                    String queryParameter4 = uri.getQueryParameter("top_margin");
                    if (queryParameter4 != null) {
                        iDip2Px4 = Integer.parseInt(queryParameter4);
                    } else {
                        iDip2Px4 = (int) UIUtils.dip2Px(topActivity, 10.0f);
                    }
                    layoutParams.topMargin = iDip2Px4;
                } else {
                    String queryParameter5 = uri.getQueryParameter("bottom_margin");
                    if (queryParameter5 != null) {
                        iDip2Px3 = Integer.parseInt(queryParameter5);
                    } else {
                        iDip2Px3 = (int) UIUtils.dip2Px(topActivity, 60.0f);
                    }
                    layoutParams.bottomMargin = iDip2Px3;
                }
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager.isDebug()) {
                    LJIJI(uri);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView, layoutParams);
                lynxView.loadUrl(strReplace$default);
                FrameLayout frameLayout = (FrameLayout) topActivity.findViewById(R.id.content);
                luckyFloatBarViewManager.LJIJJLI().put(strReplace$default, new WeakReference<>(realView));
                frameLayout.addView(realView);
                return true;
            }
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", "real view is null");
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyFloatBarViewManager", "av", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("addView fail, ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                sb3.append(Unit.INSTANCE);
                C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb3));
            }
            return false;
        }
    }
}
