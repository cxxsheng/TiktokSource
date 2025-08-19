package com.bytedance.android.ug.expore.widget.action;

import X.AbstractC464630I3u;
import X.C0M4O;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1115810f28;
import X.C1115830f2A;
import X.C1117000f43;
import X.C2226908hE;
import X.C398180Fcb;
import X.C428801et;
import X.InterfaceC1117050f48;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes19.dex */
public final class PublishGuideWidgetAction extends BaseDesktopWidgetAction {
    public static final PublishGuideWidgetAction f = new PublishGuideWidgetAction();
    public static final AppWidgetKey g = AppWidgetKey.PUBLISH_GUIDE_WIDGET;
    public static final C1115830f2A h = new C398180Fcb() { // from class: X.0f2A
        {
            PublishGuideWidgetAction publishGuideWidgetAction = PublishGuideWidgetAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            if (widgetIds.length == 0) {
                return;
            }
            ALog.d("PublishGuideWidget", "onUpdate");
            PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
            ALog.d("PublishGuideWidget", "onWidgetUpdate");
            if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
                PublishGuideWidgetManager.LJIIIIZZ(1);
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                PublishGuideWidgetManager.LJIIIIZZ(2);
            } else if (!AccountProxyService.userService().isLogin()) {
                PublishGuideWidgetManager.LJIIIIZZ(4);
            } else {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchCategoryEffectFromCache("default", "hot", 0, 0, 0, "", new IFetchCategoryEffectListener() { // from class: X.0f2B
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        PublishGuideWidgetManager publishGuideWidgetManager2 = PublishGuideWidgetManager.LIZ;
                        PublishGuideWidgetManager.LJI(true);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(CategoryPageModel categoryPageModel) {
                        CategoryPageModel categoryPageModel2 = categoryPageModel;
                        if (categoryPageModel2 != null && categoryPageModel2.getCategoryEffects() != null) {
                            Intrinsics.checkNotNull(categoryPageModel2.getCategoryEffects());
                            if (!r0.getEffects().isEmpty()) {
                                CategoryEffectModel categoryEffects = categoryPageModel2.getCategoryEffects();
                                Intrinsics.checkNotNull(categoryEffects);
                                List<Effect> effects = categoryEffects.getEffects();
                                int iNextInt = Random.Default.nextInt(effects.size());
                                if (iNextInt < 0 || iNextInt >= effects.size()) {
                                    iNextInt = 0;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("requestEffectInfo index: ");
                                sb.append(iNextInt);
                                ALog.d("PublishGuideWidget", StringBuilderCache.release(sb));
                                PublishGuideWidgetManager publishGuideWidgetManager2 = PublishGuideWidgetManager.LIZ;
                                PublishGuideWidgetManager.LIZIZ(3, effects.get(iNextInt));
                                Keva keva = C428801et.LIZ;
                                Object objLIZIZ = C428801et.LIZIZ(0L, "widget_request_update_time", false);
                                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Long");
                                if (((Long) objLIZIZ).longValue() <= 0) {
                                    C428801et.LIZJ(Long.valueOf(System.currentTimeMillis()), "widget_request_update_time", false);
                                }
                                Object objLIZIZ2 = C428801et.LIZIZ(0L, "widget_request_update_time", false);
                                Intrinsics.checkNotNull(objLIZIZ2, "null cannot be cast to non-null type kotlin.Long");
                                long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) objLIZIZ2).longValue();
                                C1115810f28.LIZ.getClass();
                                long j = 60;
                                if (jCurrentTimeMillis >= C1115810f28.LIZIZ.LIZJ() * j * j * 1000) {
                                    PublishGuideWidgetManager.LJI(false);
                                    return;
                                }
                                return;
                            }
                        }
                        PublishGuideWidgetManager publishGuideWidgetManager3 = PublishGuideWidgetManager.LIZ;
                        PublishGuideWidgetManager.LJI(true);
                    }
                });
            }
        }
    };
    public static final Function0<String> i;

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return h;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.PUBLISH_GUIDE_WIDGET;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x001b, B:5:0x0029, B:7:0x0038, B:9:0x0047, B:10:0x0055, B:11:0x005b, B:13:0x0067, B:14:0x0076), top: B:19:0x001b }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f2A] */
    static {
        /*
            com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction r0 = new com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction
            r0.<init>()
            com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction.f = r0
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.PUBLISH_GUIDE_WIDGET
            com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction.g = r0
            X.0f2A r0 = new X.0f2A
            r0.<init>()
            com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction.h = r0
            java.lang.String r5 = "PublishGuideWidget"
            java.lang.String r0 = "init"
            com.ss.android.agilelogger.ALog.d(r5, r0)
            com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager r1 = com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager.LIZ
            X.0f28 r0 = X.C1115810f28.LIZ     // Catch: java.lang.Exception -> L7c
            r0.getClass()     // Catch: java.lang.Exception -> L7c
            X.0f29 r0 = X.C1115810f28.LIZIZ     // Catch: java.lang.Exception -> L7c
            int r0 = r0.LIZ()     // Catch: java.lang.Exception -> L7c
            r4 = 1
            if (r0 <= 0) goto L5b
            com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ     // Catch: java.lang.Exception -> L7c
            com.example.ug.explore.api.widget.utils.RomStatusUtil r0 = r0.getRomStatus()     // Catch: java.lang.Exception -> L7c
            r0.getClass()     // Catch: java.lang.Exception -> L7c
            boolean r0 = com.example.ug.explore.api.widget.utils.RomStatusUtil.LJI()     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L5b
            r1.LIZLLL()     // Catch: java.lang.Exception -> L7c
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L7c
            android.content.Context r0 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L7c
            android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch: java.lang.Exception -> L7c
            if (r3 == 0) goto L55
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Exception -> L7c
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L7c
            java.lang.Class<com.bytedance.android.ug.expore.widget.provider.PublishGuideWidgetProvider> r0 = com.bytedance.android.ug.expore.widget.provider.PublishGuideWidgetProvider.class
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L7c
            r3.setComponentEnabledSetting(r2, r4, r4)     // Catch: java.lang.Exception -> L7c
        L55:
            java.lang.String r0 = "PublishGuideWidgetExperiment is open"
            com.ss.android.agilelogger.ALog.d(r5, r0)     // Catch: java.lang.Exception -> L7c
            goto L9b
        L5b:
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L7c
            android.content.Context r0 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L7c
            android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch: java.lang.Exception -> L7c
            if (r3 == 0) goto L76
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Exception -> L7c
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L7c
            java.lang.Class<com.bytedance.android.ug.expore.widget.provider.PublishGuideWidgetProvider> r0 = com.bytedance.android.ug.expore.widget.provider.PublishGuideWidgetProvider.class
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L7c
            r0 = 2
            r3.setComponentEnabledSetting(r2, r0, r4)     // Catch: java.lang.Exception -> L7c
        L76:
            java.lang.String r0 = "PublishGuideWidgetExperiment is close"
            com.ss.android.agilelogger.ALog.d(r5, r0)     // Catch: java.lang.Exception -> L7c
            goto L9b
        L7c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.exp.w.pub15"
            java.lang.String r0 = "inpubguwid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initPublishGuideWidget error"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r5, r0)
        L9b:
            r0 = 18
            kotlin.jvm.internal.AFLambdaS314S0000000_16 r0 = kotlin.jvm.internal.AFLambdaS314S0000000_16.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS314S0000000_16 r0 = (kotlin.jvm.internal.AFLambdaS314S0000000_16) r0
            com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction.i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction.<clinit>():void");
    }

    public static void LJJIJL(Effect effect, String schema) {
        String uri;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(applicationContext.getResources(), R.drawable.__res_0x7f08519f);
        UrlModel icon_url = effect.getIcon_url();
        List<String> url_list = null;
        if (icon_url != null) {
            uri = icon_url.getUri();
        } else {
            uri = null;
        }
        UrlModel icon_url2 = effect.getIcon_url();
        if (icon_url2 != null) {
            url_list = icon_url2.getUrl_list();
        }
        C2226908hE c2226908hE = new C2226908hE(uri, url_list);
        float fDp2px = UnitUtils.dp2px(70.0d);
        float fDp2px2 = UnitUtils.dp2px(70.0d);
        float fDp2px3 = UnitUtils.dp2px(8.0d);
        Intrinsics.checkNotNull(bitmapDecodeResource);
        C0M4O.LIZIZ(fDp2px, fDp2px2, fDp2px3, applicationContext, Bitmap.Config.RGB_565, bitmapDecodeResource, null, c2226908hE, null).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS107S1200000_25(applicationContext, effect, schema, 0), 9), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(192), 9));
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1115810f28.LIZ.getClass();
        if (C1115810f28.LIZIZ.LIZ() > 0) {
            AppWidgetUtils.LIZ.getRomStatus().getClass();
            if (RomStatusUtil.LJI()) {
                C1112940exV c1112940exV = new C1112940exV();
                c1112940exV.LIZ(key);
                c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f4V
                    @Override // X.InterfaceC1117050f48
                    public final void LIZ(Bundle bundle2) {
                        ALog.d("PublishGuideWidget", "system guide install failed");
                        C11BY c11by = C11BY.LIZ;
                        C11BY.LIZIZ.getClass();
                        C856600XcF c856600XcF = C1117350f4c.a;
                        if (c856600XcF != null) {
                            c856600XcF.LIZIZ();
                        }
                        C11BX c11bx = C11BX.LIZ;
                        C11BX.LIZIZ.getClass();
                        C856600XcF c856600XcF2 = C1117380f4f.a;
                        if (c856600XcF2 != null) {
                            c856600XcF2.LIZIZ();
                        }
                        C11BW c11bw = C11BW.LIZ;
                        C11BW.LIZIZ.getClass();
                        C856600XcF c856600XcF3 = C1117330f4a.a;
                        if (c856600XcF3 != null) {
                            c856600XcF3.LIZIZ();
                        }
                        PublishGuideWidgetAction.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                    }

                    @Override // X.InterfaceC1117050f48
                    public final void LIZIZ(Bundle bundle2) {
                        ALog.d("PublishGuideWidget", "system guide dialog show");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                        Keva keva = C428801et.LIZ;
                        C428801et.LIZJ(Long.valueOf(jCurrentTimeMillis), "publish_guide_widget_show_last_time", true);
                        Object objLIZIZ = C428801et.LIZIZ(0, "publish_guide_widget_show_count", true);
                        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
                        C428801et.LIZJ(Integer.valueOf(((Integer) objLIZIZ).intValue() + 1), "publish_guide_widget_show_count", true);
                        PublishGuideWidgetAction.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
                    }

                    @Override // X.InterfaceC1117050f48
                    public final void LIZJ(Bundle bundle2) {
                        ALog.d("PublishGuideWidget", "system guide install success");
                        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), "添加成功，可以去桌面查看", 0);
                        C11BY c11by = C11BY.LIZ;
                        C11BY.LIZIZ.getClass();
                        C856600XcF c856600XcF = C1117350f4c.a;
                        if (c856600XcF != null) {
                            c856600XcF.LIZIZ();
                        }
                        C11BX c11bx = C11BX.LIZ;
                        C11BX.LIZIZ.getClass();
                        C856600XcF c856600XcF2 = C1117380f4f.a;
                        if (c856600XcF2 != null) {
                            c856600XcF2.LIZIZ();
                        }
                        C11BW c11bw = C11BW.LIZ;
                        C11BW.LIZIZ.getClass();
                        C856600XcF c856600XcF3 = C1117330f4a.a;
                        if (c856600XcF3 != null) {
                            c856600XcF3.LIZIZ();
                        }
                        PublishGuideWidgetAction.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
                    }
                };
                return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        String string;
        Bundle bundle2 = new Bundle();
        if (bundle == null || (string = bundle.getString("show_from", "")) == null) {
            string = "";
        }
        bundle2.putString("show_from", string);
        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
        Object objLIZIZ = C428801et.LIZIZ("", "widget_prop_id", false);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objLIZIZ;
        if (str != null && str.length() != 0) {
            bundle2.putString("prop_id", str);
        }
        return bundle2;
    }
}
