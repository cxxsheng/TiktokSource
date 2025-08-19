package com.ss.android.ugc.aweme.profile.widget;

import X.AbstractC464630I3u;
import X.C1113600eyZ;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import com.ss.android.ugc.aweme.profile.widget.api.ProfileCollectWidgetApi;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MyCollectionWidgetAction extends BaseDesktopWidgetAction {
    public static final MyCollectionWidgetAction f = new MyCollectionWidgetAction();
    public static final AppWidgetKey g = AppWidgetKey.MY_COLLECTION_WIDGET;
    public static final Function0<String> h = AFLambdaS314S0000000_16.get$arr$(266);
    public static final C1113600eyZ i = new C398180Fcb() { // from class: X.0eyZ
        {
            MyCollectionWidgetAction myCollectionWidgetAction = MyCollectionWidgetAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            ProfileCollectWidgetManager.LIZ.LIZLLL(true);
            ProfileCollectWidgetRepo.LIZ();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZ(context, widgetIds);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                MyCollectionWidgetAction myCollectionWidgetAction = MyCollectionWidgetAction.f;
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                String strLIZ = ProfileCollectWidgetManager.LIZ();
                myCollectionWidgetAction.getClass();
                MyCollectionWidgetAction.LJJIJLIJ(strLIZ);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            if (widgetIds.length == 0) {
                return;
            }
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
                ProfileCollectWidgetRepo.LIZ();
                ProfileCollectWidgetManager.LIZIZ = null;
                ProfileCollectWidgetManager.LJ(1, null);
            } else if (!AccountProxyService.userService().isLogin()) {
                ProfileCollectWidgetRepo.LIZ();
                ProfileCollectWidgetManager.LIZIZ = null;
                ProfileCollectWidgetManager.LJ(3, null);
            } else {
                Keva keva = ProfileCollectWidgetRepo.LIZ;
                ProfileCollectWidgetApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(ProfileCollectWidgetApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                C0G0B.LIZ(((ProfileCollectWidgetApi) objCreate).getCollectWidgetData(1)).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(502), 99), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(503), 99));
            }
        }
    };

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return 1800000L;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return i;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return g;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Integer] */
    public static void LJJIJL(RemoteViews rv) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        callScope.getCallResult();
    }

    public static void LJJIJLIJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = g;
        installStatusUtilLIZIZ.getClass();
        for (int i2 : InstallStatusUtil.LJ(applicationContext, appWidgetKey)) {
            RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0055);
            remoteViews.setOnClickPendingIntent(R.id.container, f.LJIILLIIL(i2, applicationContext, g, schema, String.valueOf(R.id.container), "widget", h.invoke(), null));
            C464620I3t.LJ(i2, remoteViews, null);
        }
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJIJ(int r5, android.os.Bundle r6, android.net.Uri r7) {
        /*
            r4 = this;
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r1 = "size"
            java.lang.String r0 = "small"
            r3.putString(r1, r0)
            com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager r0 = com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LIZ
            com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo.LIZ
            java.lang.String r1 = "current_data_type"
            r0 = -1
            int r1 = r2.getInt(r1, r0)
            r2 = 1
            if (r1 == r2) goto L37
            r0 = 2
            if (r1 == r0) goto L34
            r0 = 14
            if (r1 != r0) goto L28
            java.lang.String r1 = "favourite_folder"
        L23:
            java.lang.String r0 = "click_target"
            r3.putString(r0, r1)
        L28:
            int r1 = com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager.LIZJ
            r0 = 3
            if (r1 != r0) goto L2e
            r2 = 0
        L2e:
            java.lang.String r0 = "is_login"
            r3.putInt(r0, r2)
            return r3
        L34:
            java.lang.String r1 = "favourite_video"
            goto L23
        L37:
            java.lang.String r1 = "favourite_music"
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction.LJIJ(int, android.os.Bundle, android.net.Uri):android.os.Bundle");
    }
}
