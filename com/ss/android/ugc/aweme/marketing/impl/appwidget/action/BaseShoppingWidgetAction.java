package com.ss.android.ugc.aweme.marketing.impl.appwidget.action;

import X.AbstractC464630I3u;
import X.C1110470etW;
import X.C1111930evs;
import X.C1111950evu;
import X.C1111970evw;
import X.C1111990evy;
import X.C1112020ew1;
import X.C1112030ew2;
import X.C1112820exJ;
import X.C1112850exM;
import X.C1112870exO;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1117000f43;
import X.C398180Fcb;
import X.C783920UiJ;
import X.C784010UiS;
import X.InterfaceC1116160f2h;
import X.InterfaceC1117050f48;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public abstract class BaseShoppingWidgetAction extends BaseDesktopWidgetAction {
    public final C1112850exM f;
    public String h;
    public long i;
    public final C1112870exO l;

    /* renamed from: m, reason: collision with root package name */
    public final C1111970evw f11176m;
    public final C1111990evy n;
    public final AppWidgetKey g = AppWidgetKey.SHOPPING_APP_WIDGET;
    public final Lazy j = LazyKt__LazyJVMKt.lazy((BaseShoppingWidgetAction$isLite$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction$isLite$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public final Function0<String> k = AFLambdaS297S0000000_1.get$arr$(691);

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final boolean LJJ() {
        return true;
    }

    public abstract void LJJJI(Context context, Bundle bundle);

    public abstract void LJJJIL(Context context, Bundle bundle, int[] iArr);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return this.l;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.SHOPPING_APP_WIDGET;
    }

    public final String LJJIJL() {
        if (LJJIZ()) {
            return "snssdk2329://mall/xtab";
        }
        return "snssdk1128://mall/xtab";
    }

    public final String LJJIJLIJ() {
        if (LJJIZ()) {
            return "snssdk2329://login";
        }
        return "snssdk1128://login";
    }

    public final boolean LJJIZ() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public static boolean LJJJ() {
        if (DeviceUtils.isVivo() && AppWidgetUtils.LIZ.getRomStatus().isSupportPinWidget(AppWidgetKey.SHOPPING_APP_WIDGET)) {
            return true;
        }
        return false;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        C783920UiJ.LIZ.getClass();
        C784010UiS c784010UiSLIZ = C783920UiJ.LIZ();
        long jLIZ = -1;
        if (c784010UiSLIZ != null && c784010UiSLIZ.LIZ() > 0) {
            C784010UiS c784010UiSLIZ2 = C783920UiJ.LIZ();
            if (c784010UiSLIZ2 != null) {
                jLIZ = c784010UiSLIZ2.LIZ();
            }
            return jLIZ * 60 * 1000;
        }
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0exO] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0exM, com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener] */
    public BaseShoppingWidgetAction() {
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0ewQ
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    AppWidgetKey appWidgetKey = this.a.g;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isFromLoginSucessPage", true);
                    C464620I3t.LIZJ(applicationContext, bundle, appWidgetKey);
                }
            }, true);
            ?? r1 = new IAccountService.ILoginOrLogoutListener() { // from class: X.0exM
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "BaseShoppingWidgetAction";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    AppWidgetKey appWidgetKey = this.a.g;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isFromLoginSucessPage", true);
                    C464620I3t.LIZJ(applicationContext, bundle, appWidgetKey);
                }
            };
            this.f = r1;
            AccountProxyService.get().addLoginOrLogoutListener(r1);
        }
        this.l = new C398180Fcb() { // from class: X.0exO
            {
                super(this.b);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.b.LJJJI(context, bundle);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJJI(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1112850exM c1112850exM = this.b.f;
                if (c1112850exM != null) {
                    AccountProxyService.get().removeLoginOrLogoutListener(c1112850exM);
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZ(context, widgetIds);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ShoppingAppWidgetKeva.LIZ.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeLong("last_enter_install_time", jCurrentTimeMillis);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i, bundle);
                ShoppingAppWidgetKeva.LIZ.getClass();
                Keva kevaLIZJ = ShoppingAppWidgetKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append("showFrom");
                kevaLIZJ.erase(StringBuilderCache.release(sb));
                ShoppingAppWidgetKeva.LIZJ().erase("interest_card_type");
                ShoppingAppWidgetKeva.LIZJ().erase("card_position");
                C1112890exQ.LIZ(i).LJFF();
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                long jCurrentTimeMillis = System.currentTimeMillis();
                BaseShoppingWidgetAction baseShoppingWidgetAction = this.b;
                if (jCurrentTimeMillis - baseShoppingWidgetAction.i <= PageSessionHandleDelay.DEFAULT) {
                    return;
                }
                baseShoppingWidgetAction.i = jCurrentTimeMillis;
                baseShoppingWidgetAction.LJJJIL(context, bundle, widgetIds);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                super.LJIIIIZZ(i, context, bundle, addWidgetType);
                C1112890exQ.LIZ(i).LIZJ("ug_ecom_widget", this.b.h);
                this.b.h = null;
            }
        };
        this.f11176m = new C1111970evw(this);
        this.n = new C1111990evy();
    }

    public static C1111950evu LJJIL(BaseShoppingWidgetAction baseShoppingWidgetAction) {
        baseShoppingWidgetAction.getClass();
        C1112030ew2 c1112030ew2 = new C1112030ew2();
        AppWidgetKey appWidgetKey = AppWidgetKey.SHOPPING_APP_WIDGET;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        c1112030ew2.LIZ = appWidgetKey;
        c1112030ew2.LIZIZ = new C1112820exJ(baseShoppingWidgetAction, "ecom_long_pic");
        return new C1111950evu(new C1112020ew1(c1112030ew2));
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetKey appWidgetKey = AppWidgetKey.SHOPPING_APP_WIDGET;
        String str = null;
        List<AbstractC464630I3u> listLJJIIJZLJL = LJJIIJZLJL(appWidgetKey, null, new InterfaceC1116160f2h() { // from class: X.0ew0
            @Override // X.InterfaceC1116160f2h
            public final void onCancel() {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onClickClose() {
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (RomStatusUtil.LJI()) {
                    this.LIZ.f11176m.getClass();
                }
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZJ(Bundle bundle2) {
                String string;
                BaseShoppingWidgetAction baseShoppingWidgetAction = this.LIZ;
                if (bundle2 != null) {
                    string = bundle2.getString("enter_from");
                } else {
                    string = null;
                }
                baseShoppingWidgetAction.h = string;
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZ(Bundle bundle2) {
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (RomStatusUtil.LJI()) {
                    this.LIZ.f11176m.LIZIZ(bundle2);
                } else {
                    this.LIZ.n.LIZ(bundle2);
                }
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZIZ(Bundle bundle2) {
                String string;
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (RomStatusUtil.LJI()) {
                    this.LIZ.f11176m.LIZJ(bundle2);
                }
                BaseShoppingWidgetAction baseShoppingWidgetAction = this.LIZ;
                if (bundle2 != null) {
                    string = bundle2.getString("enter_from");
                } else {
                    string = null;
                }
                baseShoppingWidgetAction.h = string;
            }
        });
        if (DeviceUtils.isVivo()) {
            int intValue = ABManager.getInstance().getIntValue(true, "vivo_ec_widget_install_exp", 31744, 0);
            if (intValue != 1) {
                if (intValue != 2) {
                    return CollectionsKt__CollectionsJVMKt.listOf(LJJIL(this));
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt___CollectionsKt.plus((Collection<? extends C1111950evu>) listLJJIIJZLJL, LJJIL(this));
        }
        if (!listLJJIIJZLJL.isEmpty()) {
            return listLJJIIJZLJL;
        }
        AppWidgetUtils.LIZ.getRomStatus().getClass();
        if (RomStatusUtil.LJI()) {
            C1110470etW c1110470etW = this.c;
            if (c1110470etW != null) {
                str = c1110470etW.LIZ;
            }
            if (Intrinsics.areEqual(str, "add_pop_with_other")) {
                C1112940exV c1112940exV = new C1112940exV();
                c1112940exV.LIZ(appWidgetKey);
                c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0exK
                    @Override // X.InterfaceC1117050f48
                    public final void LIZ(Bundle bundle2) {
                        InterfaceC1112950exW interfaceC1112950exW;
                        C1110470etW c1110470etW2 = this.a.c;
                        if (c1110470etW2 != null && (interfaceC1112950exW = c1110470etW2.LIZJ) != null) {
                            interfaceC1112950exW.LIZLLL(BaseDesktopWidgetAction.LJJIII(bundle2, null, false));
                        }
                        this.a.f11176m.getClass();
                    }

                    @Override // X.InterfaceC1117050f48
                    public final void LIZIZ(Bundle bundle2) {
                        InterfaceC1112950exW interfaceC1112950exW;
                        C1110470etW c1110470etW2 = this.a.c;
                        if (c1110470etW2 != null && (interfaceC1112950exW = c1110470etW2.LIZJ) != null) {
                            interfaceC1112950exW.LIZ(BaseDesktopWidgetAction.LJJIII(bundle2, null, false));
                        }
                        this.a.f11176m.LIZIZ(bundle2);
                    }

                    @Override // X.InterfaceC1117050f48
                    public final void LIZJ(Bundle bundle2) {
                        InterfaceC1112950exW interfaceC1112950exW;
                        C1110470etW c1110470etW2 = this.a.c;
                        if (c1110470etW2 != null && (interfaceC1112950exW = c1110470etW2.LIZJ) != null) {
                            interfaceC1112950exW.LIZIZ(BaseDesktopWidgetAction.LJJIII(bundle2, null, false));
                        }
                        this.a.f11176m.LIZJ(bundle2);
                    }
                };
                C1112030ew2 c1112030ew2 = new C1112030ew2();
                Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
                c1112030ew2.LIZ = appWidgetKey;
                c1112030ew2.LIZIZ = new C1112820exJ(this, "add_pop_with_other_2");
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC464630I3u[]{new C1117000f43(new C1113350eyA(c1112940exV)), new C1111950evu(new C1112020ew1(c1112030ew2))});
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf(LJJIL(this));
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        String strLIZ;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        if (i >= 0) {
            ShoppingAppWidgetKeva.LIZ.getClass();
            Keva kevaLIZJ = ShoppingAppWidgetKeva.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("showFrom");
            strLIZ = kevaLIZJ.getString(StringBuilderCache.release(sb), "");
        } else {
            C1111930evs.LIZ.getClass();
            strLIZ = C1111930evs.LIZ(bundle);
        }
        bundle2.putString("show_from", strLIZ);
        bundle2.putString("user_id", AccountProxyService.userService().getCurUserId());
        bundle2.putString("device_id", DeviceRegisterManager.getDeviceId());
        bundle2.putString("EVENT_ORIGIN_FEATURE", "TEMAI");
        return bundle2;
    }
}
