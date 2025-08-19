package com.ss.android.ugc.aweme.marketing.impl.iconwidget.action;

import X.AbstractC1113390eyE;
import X.C1112840exL;
import X.C1112860exN;
import X.C398180Fcb;
import X.C783920UiJ;
import X.C783990UiQ;
import X.InterfaceC464590I3q;
import X.RunnableC1112230ewM;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.reddot.ECWidgetAPI;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShoppingIconAction extends AbstractC1113390eyE {
    public static final ShoppingIconAction g = new ShoppingIconAction();
    public static C1112840exL h;
    public static final TransmitHandler i;
    public static RunnableC1112230ewM j;
    public static volatile boolean k;
    public static final Function0<String> l;

    /* renamed from: m, reason: collision with root package name */
    public static String f11177m;
    public static final C1112860exN n;

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return n;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_SHOPPING;
    }

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        long jLIZLLL;
        C783920UiJ.LIZ.getClass();
        C783990UiQ c783990UiQLIZIZ = C783920UiJ.LIZIZ().LIZIZ();
        if (c783990UiQLIZIZ != null) {
            jLIZLLL = c783990UiQLIZIZ.LIZLLL();
        } else {
            jLIZLLL = 5;
        }
        return jLIZLLL * 60 * 1000;
    }

    public final String LJJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        sb.append("://mall/xtab");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0exN] */
    static {
        SystemClock.elapsedRealtime();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShoppingIconAction_<clinit>_triggerRefreshHandler");
        i = transmitHandler;
        l = AFLambdaS314S0000000_16.get$arr$(243);
        n = new C398180Fcb() { // from class: X.0exN
            {
                ShoppingIconAction shoppingIconAction = ShoppingIconAction.g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v4, types: [X.0ewM, java.lang.Runnable] */
            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(final Context context, final Bundle bundle) {
                String queryParameter;
                String queryParameter2;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    if (bundle.containsKey("origin_schema")) {
                        String string = bundle.getString("origin_schema");
                        if (C1111710evW.LIZ(string)) {
                            Uri uriLIZ = C778990UaM.LIZ(string);
                            if (uriLIZ != null) {
                                queryParameter = uriLIZ.getQueryParameter("desktop_app_red_badge");
                                String queryParameter3 = uriLIZ.getQueryParameter("widget_id");
                                if (queryParameter3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                                    C1112890exQ.LIZ(intOrNull.intValue()).LIZIZ("icon");
                                }
                            } else {
                                queryParameter = null;
                            }
                            if (C1111710evW.LIZ(queryParameter)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("final_schema", string);
                                jSONObject.put("red_dot_text", queryParameter);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_icon_widget_click_event", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "postIconWidgetClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                            }
                            ShoppingIconAction shoppingIconAction = ShoppingIconAction.g;
                            if (uriLIZ != null) {
                                queryParameter2 = uriLIZ.getQueryParameter("popup_scene_id");
                            } else {
                                queryParameter2 = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(queryParameter2, "lite_coin_widget");
                            shoppingIconAction.getClass();
                            ShoppingIconAction.k = zAreEqual;
                            if (ShoppingIconAction.k) {
                                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler2, "ShoppingIconAction$appWidgetStatusListener$1_onClick_handler");
                                transmitHandler2.postDelayed(new Runnable() { // from class: X.0ew9
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Observable<C367201Nz> observableObserveOn = ((ShopWidgetInfoApi) ECWidgetAPI.LIZ.getValue()).applyCoin().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                                        final Context context2 = context;
                                        observableObserveOn.subscribe(new Observer<C367201Nz>() { // from class: X.0ew8
                                            @Override // io.reactivex.Observer
                                            public final void onComplete() {
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onError(Throwable e) {
                                                Intrinsics.checkNotNullParameter(e, "e");
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onSubscribe(Disposable d) {
                                                Intrinsics.checkNotNullParameter(d, "d");
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onNext(C367201Nz c367201Nz) {
                                                C367201Nz response = c367201Nz;
                                                Intrinsics.checkNotNullParameter(response, "response");
                                                Integer numLIZ = response.LIZ();
                                                if (numLIZ != null && numLIZ.intValue() == 2010) {
                                                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, response.LIZIZ(), null, null, 0, false, null, false, 252, null);
                                                }
                                                ShoppingAppWidgetKeva.LIZ.getClass();
                                                ShoppingAppWidgetKeva.LIZJ().erase("is_install_from_1x1_coin");
                                                ShoppingAppWidgetKeva.LIZJ().erase("1x1_widget_coin_task_show_time");
                                                ShoppingAppWidgetKeva.LIZJ().erase("1x1_widget_coin_task_token");
                                                ShoppingIconAction.g.getClass();
                                                ShoppingIconAction.k = false;
                                            }
                                        });
                                    }
                                }, 1000L);
                            }
                            if (queryParameter != null && queryParameter.length() != 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                ShoppingAppWidgetKeva.LIZ.getClass();
                                ShoppingAppWidgetKeva.LIZJ().storeLong("icon_red_badge_last_click_time", jCurrentTimeMillis);
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.iconwidget.act1.ShoppingIconAction$appWidgetStatusListener$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                shoppingAppWidgetKeva.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeLong("ecom_shopping_icon_last_click_time", jCurrentTimeMillis2);
                if (ABManager.getInstance().getIntValue(true, "ec_widget_refresh_click_bug_exp", 31744, 1) == 1) {
                    C464620I3t.LIZJ(context, bundle, AppWidgetKey.DESKTOP_ICON_SHOPPING);
                    return;
                }
                ShoppingIconAction.g.getClass();
                RunnableC1112230ewM runnableC1112230ewM = ShoppingIconAction.j;
                if (runnableC1112230ewM != null) {
                    QmiHandler.removeCallbacks2(ShoppingIconAction.i, runnableC1112230ewM);
                }
                ShoppingIconAction.j = null;
                ?? r3 = new Runnable() { // from class: X.0ewM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C464620I3t.LIZJ(context, bundle, AppWidgetKey.DESKTOP_ICON_SHOPPING);
                    }
                };
                ShoppingIconAction.j = r3;
                ShoppingIconAction.i.postDelayed(r3, 1000L);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZ(context, widgetIds);
                ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                shoppingAppWidgetKeva.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeLong("ecom_shopping_icon_install_time", jCurrentTimeMillis);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i2, bundle);
                ShoppingAppWidgetKeva.LIZ.getClass();
                if (ShoppingAppWidgetKeva.LIZJ().contains("icon_red_badge_last_click_time")) {
                    ShoppingAppWidgetKeva.LIZJ().erase("icon_red_badge_last_click_time");
                }
                ShoppingAppWidgetKeva.LIZJ().erase("is_install_from_1x1_coin");
                if (ShoppingAppWidgetKeva.LIZJ().contains("ecom_shopping_icon_last_click_time")) {
                    ShoppingAppWidgetKeva.LIZJ().erase("ecom_shopping_icon_last_click_time");
                }
                C1112890exQ.LIZ(i2).LJFF();
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                super.LJIIIIZZ(i2, context, bundle, addWidgetType);
                ShoppingAppWidgetKeva.LIZ.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeBoolean("is_install_from_1x1_coin", C1111710evW.LIZ(ShoppingAppWidgetKeva.LIZ()));
                C1112890exQ.LIZ(i2).LIZJ("ecom_shopping_icon", ShoppingIconAction.f11177m);
                ShoppingIconAction.f11177m = null;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJIL(com.example.ug.explore.api.widget.AppWidgetKey r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            X.0evr r0 = new X.0evr
            r0.<init>()
            java.util.List r0 = r5.LJJIIJZLJL(r6, r7, r0)
            r4.<init>(r0)
            r2 = 0
            if (r7 == 0) goto La6
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r7.getString(r0)
        L1c:
            java.lang.String r0 = "ecom_lucky_add_1x1_widget_task"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
            int r1 = r4.size()
            r0 = 1
            if (r1 != r0) goto L9d
            X.0etW r0 = r5.c
            if (r0 == 0) goto La4
            java.lang.String r1 = r0.LIZ
        L31:
            java.lang.String r0 = "add_pop"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L47
            X.0etW r0 = r5.c
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.LIZ
        L3f:
            java.lang.String r0 = "widget_quick_addition"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
        L47:
            if (r7 == 0) goto La0
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L9e
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L9e
            androidx.fragment.app.FragmentManager r0 = r1.getSupportFragmentManager()
            if (r0 == 0) goto L9e
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto L9e
            int r1 = r0.hashCode()
        L6d:
            java.lang.String r0 = "fragment_instance_hash"
            r7.putInt(r0, r1)
        L72:
            X.0evu r3 = new X.0evu
            X.0ew2 r2 = new X.0ew2
            r2.<init>()
            com.example.ug.explore.api.widget.AppWidgetKey r1 = com.example.ug.explore.api.widget.AppWidgetKey.DESKTOP_ICON_SHOPPING
            java.lang.String r0 = "appWidgetKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZ = r1
            if (r7 != 0) goto L89
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
        L89:
            r2.LIZJ = r7
            X.0exI r0 = new X.0exI
            r0.<init>()
            r2.LIZIZ = r0
            X.0ew1 r0 = new X.0ew1
            r0.<init>(r2)
            r3.<init>(r0)
            r4.add(r3)
        L9d:
            return r4
        L9e:
            r1 = 0
            goto L6d
        La0:
            r7 = r2
            goto L72
        La2:
            r1 = r2
            goto L3f
        La4:
            r1 = r2
            goto L31
        La6:
            r1 = r2
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction.LJIL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0197  */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJIJJ(android.content.Context r30, com.example.ug.explore.api.widget.AppWidgetKey r31, int r32, android.os.Bundle r33) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction.LJIJJ(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, int, android.os.Bundle):android.widget.RemoteViews");
    }
}
