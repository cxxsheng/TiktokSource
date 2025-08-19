package com.ss.android.ugc.aweme.sidebar.templateui;

import X.C837950WnG;
import X.InterfaceC21628319du;
import X.InterfaceC829820Wa9;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.templateui.SideBarRouteManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class SideBarRouteManager {
    public final Context LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public Disposable LIZLLL;
    public final C837950WnG LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WnG] */
    public SideBarRouteManager(Context context, String businessId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = context;
        this.LIZIZ = businessId;
        this.LJ = new AbsOpenResultCallback() { // from class: X.0WnG
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() throws JSONException {
                super.onSuccess();
                SideBarRouteManager sideBarRouteManager = this.LIZ;
                sideBarRouteManager.LIZJ = true;
                SideBarMonitorHelper.LJ(0, sideBarRouteManager.LIZIZ, LiveAudienceAvatarConfig.DEFAULT, "");
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) throws JSONException {
                super.onFail(str, str2);
                String str3 = this.LIZ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url:");
                sb.append(str);
                sb.append(", error:");
                sb.append(str2);
                sb.append('}');
                SideBarMonitorHelper.LJ(1, str3, LiveAudienceAvatarConfig.DEFAULT, StringBuilderCache.release(sb));
            }
        };
        this.LIZLLL = AppMonitor.INSTANCE.getActivityCreatedOb().subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 331), 77));
    }

    public static Uri LIZ(Uri uri, String str, String str2) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.areEqual(str3, str)) {
                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        builderClearQuery.appendQueryParameter(str, str2);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0WaI] */
    public final void LIZIZ(String str, final FragmentActivity activity, final Bundle params) {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        JSONObject jSONObject;
        Aweme selectedAwemeInCurTab;
        Uri uri;
        String queryParameter;
        String strCurrentShowTab;
        String str2;
        String enterFrom2;
        String enterMethod2;
        String strLJJIIJZLJL2;
        String aid2;
        String strLJI2;
        String strLJIIL;
        Aweme selectedAwemeInCurTab2;
        String schema = str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        String str3 = this.LIZIZ;
        int iHashCode = str3.hashCode();
        String str4 = "";
        if (iHashCode != -1823888960) {
            if (iHashCode != 516718366) {
                if (iHashCode == 1229618218 && str3.equals("small_game")) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
                        builder.bdpLogField("entrance_form", "solid_entrance");
                        builder.bdpLogField("enter_from_merge", SideBarMobHelper.LIZLLL());
                        builder.bdpLogField("enter_position", "sidebar");
                        EzHomePage ezHomePage = EzHomePage.INSTANCE;
                        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
                        if (homeSideBarAbility == null || (enterFrom2 = homeSideBarAbility.getEnterFrom()) == null) {
                            enterFrom2 = "";
                        }
                        builder.bdpLogField("homepage_enter_from", enterFrom2);
                        InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
                        if (homeSideBarAbility2 == null || (enterMethod2 = homeSideBarAbility2.getEnterMethod()) == null) {
                            enterMethod2 = "";
                        }
                        builder.bdpLogField("homepage_enter_method", enterMethod2);
                        InterfaceC829820Wa9 homeSideBarAbility3 = ezHomePage.getHomeSideBarAbility();
                        if (homeSideBarAbility3 == null || (strLJJIIJZLJL2 = homeSideBarAbility3.LJJIIJZLJL()) == null) {
                            strLJJIIJZLJL2 = "";
                        }
                        builder.bdpLogField("homepage_entrance_status", strLJJIIJZLJL2);
                        InterfaceC21628319du mainPageAbility = ezHomePage.getMainPageAbility();
                        if (mainPageAbility == null || (selectedAwemeInCurTab2 = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid2 = selectedAwemeInCurTab2.getAid()) == null) {
                            aid2 = "";
                        }
                        builder.bdpLogField("homepage_group_id", aid2);
                        InterfaceC829820Wa9 homeSideBarAbility4 = ezHomePage.getHomeSideBarAbility();
                        if (homeSideBarAbility4 == null || (strLJI2 = homeSideBarAbility4.LJI()) == null) {
                            strLJI2 = "";
                        }
                        builder.bdpLogField("homepage_biz_id", strLJI2);
                        InterfaceC829820Wa9 homeSideBarAbility5 = ezHomePage.getHomeSideBarAbility();
                        if (homeSideBarAbility5 == null || (strLJIIL = homeSideBarAbility5.LJIIL()) == null) {
                            strLJIIL = "";
                        }
                        builder.bdpLogField("homepage_component_id", strLJIIL);
                        SchemaInfo schemaInfoBuild = builder.build();
                        T t2 = str4;
                        if (schemaInfoBuild != null) {
                            String schema2 = schemaInfoBuild.toSchema();
                            t2 = str4;
                            if (schema2 != null) {
                                t2 = schema2;
                            }
                        }
                        callResult.value = t2;
                    }
                    schema = (String) callScope.getCallResult().value;
                }
            } else if (str3.equals("setting_page") && ((queryParameter = (uri = Uri.parse(schema)).getQueryParameter("previous_page")) == null || queryParameter.length() == 0)) {
                Intrinsics.checkNotNull(uri);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                    strCurrentShowTab = "";
                }
                int iHashCode2 = strCurrentShowTab.hashCode();
                if (iHashCode2 != -376425896) {
                    if (iHashCode2 != 910467728) {
                        str2 = str4;
                        if (iHashCode2 == 1491203484) {
                            str2 = str4;
                            if (strCurrentShowTab.equals("homepage_notification")) {
                                str2 = "navigation_notification";
                            }
                        }
                    } else {
                        str2 = str4;
                        if (strCurrentShowTab.equals("homepage_home")) {
                            str2 = "navigation_home";
                        }
                    }
                } else {
                    str2 = str4;
                    if (strCurrentShowTab.equals("homepage_profile")) {
                        str2 = "navigation_personal";
                    }
                }
                schema = LIZ(uri, "previous_page", str2).toString();
                Intrinsics.checkNotNull(schema);
            }
        } else if (str3.equals("open_service")) {
            Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
            EzHomePage ezHomePage2 = EzHomePage.INSTANCE;
            InterfaceC829820Wa9 homeSideBarAbility6 = ezHomePage2.getHomeSideBarAbility();
            if (homeSideBarAbility6 == null || (enterFrom = homeSideBarAbility6.getEnterFrom()) == null) {
                enterFrom = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("homepage_enter_from", enterFrom);
            InterfaceC829820Wa9 homeSideBarAbility7 = ezHomePage2.getHomeSideBarAbility();
            if (homeSideBarAbility7 == null || (enterMethod = homeSideBarAbility7.getEnterMethod()) == null) {
                enterMethod = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("homepage_enter_method", enterMethod);
            InterfaceC829820Wa9 homeSideBarAbility8 = ezHomePage2.getHomeSideBarAbility();
            if (homeSideBarAbility8 == null || (strLJJIIJZLJL = homeSideBarAbility8.LJJIIJZLJL()) == null) {
                strLJJIIJZLJL = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("homepage_entrance_status", strLJJIIJZLJL);
            InterfaceC21628319du mainPageAbility2 = ezHomePage2.getMainPageAbility();
            if (mainPageAbility2 == null || (selectedAwemeInCurTab = mainPageAbility2.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
                aid = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("homepage_group_id", aid);
            InterfaceC829820Wa9 homeSideBarAbility9 = ezHomePage2.getHomeSideBarAbility();
            if (homeSideBarAbility9 == null || (strLJI = homeSideBarAbility9.LJI()) == null) {
                strLJI = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("homepage_biz_id", strLJI);
            InterfaceC829820Wa9 homeSideBarAbility10 = ezHomePage2.getHomeSideBarAbility();
            String str5 = str4;
            if (homeSideBarAbility10 != null) {
                String strLJIIL2 = homeSideBarAbility10.LJIIL();
                str5 = str4;
                if (strLJIIL2 != null) {
                    str5 = strLJIIL2;
                }
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("homepage_component_id", str5);
            if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "lynx_mp_landing_page_douyin", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "initial_data", false, 2, (Object) null)) {
                Object objLIZ = NativeProviderFactory.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("lynx_mp_landing_page", "landing_page_cache_data", "native", null);
                if (objLIZ == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ)) == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    builderAppendQueryParameter6.appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("miniapp_user_cache_id", AccountProxyService.get().userService().getCurUserId());
                }
            }
            Uri uriBuild = builderAppendQueryParameter6.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            schema = LIZ(uriBuild, "enter_from", SideBarMobHelper.LIZJ()).toString();
            Intrinsics.checkNotNull(schema);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String str6 = schema;
        ?? r13 = new Object() { // from class: X.0WaI
            public final void LIZ() {
                String strCurrentShowTab2;
                if (Intrinsics.areEqual(this.LIZ.LIZIZ, "wallet_page") && booleanRef.element) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 == null || (strCurrentShowTab2 = bottomTabAbility2.currentShowTab()) == null) {
                        strCurrentShowTab2 = "";
                    }
                    SideBarMobHelper.LJJI(strCurrentShowTab2, ProfileManager.VERSION, null, jCurrentTimeMillis2, 4);
                }
                C1EAQ c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(R.anim.slide_in_right, R.anim.slide_out_left, activity);
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZIZ, "makeCustomAnimation(...)");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.LIZ, str6);
                smartRouteBuildRoute.withBundleAnimation(c1eaqLIZIZ.toBundle());
                smartRouteBuildRoute.withParam(params);
                smartRouteBuildRoute.withCallback(this.LIZ.LJ);
                smartRouteBuildRoute.open();
            }
        };
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            r13.LIZ();
            callResult2.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
    }
}
