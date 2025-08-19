package kotlin.jvm.internal;

import X.C1022420cbV;
import X.C819820Vz7;
import X.C980830bWQ;
import X.InterfaceC1146810fq8;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS14S2400000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S2400000_23 aLambdaS14S2400000_23) throws NumberFormatException {
        int i;
        boolean z;
        Bundle extras;
        String string;
        Intent extra = ((RouteIntent) aLambdaS14S2400000_23.l4).getExtra();
        boolean z2 = false;
        if (extra != null && (extras = extra.getExtras()) != null && (string = extras.getString("change_tab_by_api", "0")) != null) {
            i = Integer.parseInt(string);
        } else {
            i = 0;
        }
        NearbyEnterWithUndertakeInterceptor nearbyEnterWithUndertakeInterceptor = (NearbyEnterWithUndertakeInterceptor) aLambdaS14S2400000_23.l5;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        String str = aLambdaS14S2400000_23.s0;
        String str2 = aLambdaS14S2400000_23.s1;
        NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS14S2400000_23.l3;
        Context context = (Context) aLambdaS14S2400000_23.l2;
        nearbyEnterWithUndertakeInterceptor.getClass();
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        RSState rSState = RSState.SUBPAGE_CALLBACK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGroupon_");
        sb.append(C980830bWQ.LIZ());
        sb.append("_changeTabByApi_");
        sb.append(z);
        C1022420cbV.LIZ.LIZ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
        if (!C980830bWQ.LIZ()) {
            if (z) {
                InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
                Bundle bundle = new Bundle();
                bundle.putString("tabid", "homepage_groupon");
                bundle.putString("enter_from", str);
                bundle.putString("enter_method", str2);
                bundle.putString("route_cid", "NearbyEnterWithUndertakeInterceptor_handleSubPagePreOpenFinish_api");
                if (ActivityStack.getMainActivity() instanceof LifecycleOwner) {
                    ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
                    Intrinsics.checkNotNull(mainActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) mainActivity;
                    RSState rSState2 = RSState.SUBPAGE_CALLBACK_OPEN;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("homeRouteAbility_");
                    if (homeRouteAbility != null) {
                        z2 = true;
                    }
                    sb2.append(z2);
                    C1022420cbV.LIZ.LIZ(rSState2, StringBuilderCache.release(sb2), MapsKt__MapsKt.emptyMap());
                    if (homeRouteAbility != null) {
                        homeRouteAbility.PR(bundle, lifecycleOwner, new ALambdaS907S0100000_23(nearbyEnterWithUndertakeInterceptor, 186));
                    }
                }
            } else {
                String strLIZIZ = NearbyEnterWithUndertakeInterceptor.LIZIZ(nearbyPageType, str, str2);
                RSState rSState3 = RSState.SUBPAGE_CALLBACK_OPEN;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("jumpSchema_");
                sb3.append(strLIZIZ);
                C1022420cbV.LIZ.LIZ(rSState3, StringBuilderCache.release(sb3), MapsKt__MapsKt.emptyMap());
                SmartRouter.buildRoute(context, strLIZIZ).open();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S2400000_23 aLambdaS14S2400000_23) {
        BulletCardView bulletCardView;
        String str;
        String backendTypeCode;
        View view = (View) aLambdaS14S2400000_23.l4;
        if ((view instanceof BulletContainerView) && (bulletCardView = (BulletCardView) view) != null) {
            Uri uriOldToNew = BulletUriBuilder.oldToNew(aLambdaS14S2400000_23.s1);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            C819820Vz7 c819820Vz7 = (C819820Vz7) aLambdaS14S2400000_23.l5;
            Aweme aweme = (Aweme) aLambdaS14S2400000_23.l2;
            PoiAwemeTagRateStruct poiAwemeTagRateStruct = (PoiAwemeTagRateStruct) aLambdaS14S2400000_23.l3;
            String str2 = aLambdaS14S2400000_23.s0;
            c819820Vz7.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", str2);
            PoiStruct poiStruct = aweme.getPoiStruct();
            String str3 = "";
            if (poiStruct == null || (str = poiStruct.poiId) == null) {
                str = "";
            }
            linkedHashMap.put("poi_id", str);
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 == null || (backendTypeCode = poiStruct2.getBackendTypeCode()) == null) {
                backendTypeCode = "";
            }
            linkedHashMap.put("poi_backend_type", backendTypeCode);
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            lynxInitDataWrapper.put("raw_data", SerializeUtilKt.stringify(poiAwemeTagRateStruct));
            lynxInitDataWrapper.put("card_status", 0);
            lynxInitDataWrapper.put("cur_login_uid", AccountProxyService.userService().getCurUserId());
            String aid = aweme.getAid();
            if (aid != null) {
                str3 = aid;
            }
            lynxInitDataWrapper.put("aweme_id", str3);
            lynxInitDataWrapper.put("tracker_data", linkedHashMap);
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
            bulletCardView.loadUri(uriOldToNew, null, contextProviderFactory, new IBulletLifeCycle.Base());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S2400000_23(View view, String str, C819820Vz7 c819820Vz7, Aweme aweme, PoiAwemeTagRateStruct poiAwemeTagRateStruct, String str2, int i) {
        super(0);
        this.$t = i;
        this.l4 = view;
        this.s1 = str;
        this.l5 = c819820Vz7;
        this.l2 = aweme;
        this.l3 = poiAwemeTagRateStruct;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S2400000_23(RouteIntent routeIntent, NearbyEnterWithUndertakeInterceptor nearbyEnterWithUndertakeInterceptor, String str, String str2, NearbyPageType nearbyPageType, Context context, int i) {
        super(0);
        this.$t = i;
        this.l4 = routeIntent;
        this.l5 = nearbyEnterWithUndertakeInterceptor;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = nearbyPageType;
        this.l2 = context;
    }
}
