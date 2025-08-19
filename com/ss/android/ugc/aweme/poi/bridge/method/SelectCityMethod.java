package com.ss.android.ugc.aweme.poi.bridge.method;

import X.C14RO;
import X.InterfaceC1489010ok4;
import X.InterfaceC1489130okG;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class SelectCityMethod implements InterfaceC1489010ok4, ActivityResultListener {
    public InterfaceC1489130okG a;

    public static final class CustomStyle {

        @SerializedName("custom_hint")
        public final String customHint;

        @SerializedName("hide_history")
        public final Boolean hideHistory;

        @SerializedName("hide_hot_city")
        public final Boolean hideHotCity;

        @SerializedName("only_show_l2")
        public final Boolean onlyShowL2;

        public final CustomStyle copy(Boolean bool, Boolean bool2, String str, Boolean bool3) {
            return new CustomStyle(bool, bool2, str, bool3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomStyle)) {
                return false;
            }
            CustomStyle customStyle = (CustomStyle) obj;
            return Intrinsics.areEqual(this.hideHistory, customStyle.hideHistory) && Intrinsics.areEqual(this.hideHotCity, customStyle.hideHotCity) && Intrinsics.areEqual(this.customHint, customStyle.customHint) && Intrinsics.areEqual(this.onlyShowL2, customStyle.onlyShowL2);
        }

        public int hashCode() {
            Boolean bool = this.hideHistory;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.hideHotCity;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str = this.customHint;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool3 = this.onlyShowL2;
            return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CustomStyle(hideHistory=");
            sb.append(this.hideHistory);
            sb.append(", hideHotCity=");
            sb.append(this.hideHotCity);
            sb.append(", customHint=");
            sb.append(this.customHint);
            sb.append(", onlyShowL2=");
            sb.append(this.onlyShowL2);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getCustomHint() {
            return this.customHint;
        }

        public final Boolean getHideHistory() {
            return this.hideHistory;
        }

        public final Boolean getHideHotCity() {
            return this.hideHotCity;
        }

        public final Boolean getOnlyShowL2() {
            return this.onlyShowL2;
        }

        public CustomStyle() {
            this(Boolean.FALSE, Boolean.FALSE, "", Boolean.FALSE);
        }

        public CustomStyle(Boolean bool, Boolean bool2, String str, Boolean bool3) {
            this.hideHistory = bool;
            this.hideHotCity = bool2;
            this.customHint = str;
            this.onlyShowL2 = bool3;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        if (i == 1024) {
            String stringExtra2 = null;
            if (intent != null) {
                stringExtra2 = intent.getStringExtra("city_code");
            }
            String str = "";
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            if (intent != null && (stringExtra = intent.getStringExtra("city_name")) != null) {
                str = stringExtra;
            }
            JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("select_name", str), TuplesKt.to("select_code", stringExtra2), TuplesKt.to("code", 1)));
            InterfaceC1489130okG interfaceC1489130okG = this.a;
            if (interfaceC1489130okG != null) {
                interfaceC1489130okG.onRawSuccess(jSONObject);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        Activity activity;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        this.a = iBridgeCallback;
        CustomStyle customStyle = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != 0) {
            if (activity instanceof IActivityResult) {
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
                ((IActivityResult) activity).setActivityResultListener(this);
            } else if (activity instanceof C14RO) {
                Object baseContext = activity.getBaseContext();
                if (baseContext instanceof IActivityResult) {
                    ((IActivityResult) baseContext).setActivityResultListener(this);
                }
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("custom_style")) != null) {
                try {
                    customStyle = (CustomStyle) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), CustomStyle.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.met.sel31", "h", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (customStyle != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
                smartRouteBuildRoute.withParam("enter_from", "open_city_panel_bridge");
                smartRouteBuildRoute.withParam("custom_style", true);
                smartRouteBuildRoute.withParam("hide_history", customStyle.getHideHistory());
                smartRouteBuildRoute.withParam("hide_hot_city", customStyle.getHideHotCity());
                if (customStyle.getCustomHint() != null) {
                    smartRouteBuildRoute.withParam("custom_hint", customStyle.getCustomHint());
                }
                smartRouteBuildRoute.withParam("only_show_l2", customStyle.getOnlyShowL2());
                Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
                Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent, 1024);
                return;
            }
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
            smartRouteBuildRoute2.withParam("enter_from", "leaderboard");
            Intent intentBuildIntent2 = smartRouteBuildRoute2.buildIntent();
            Intrinsics.checkNotNullExpressionValue(intentBuildIntent2, "buildIntent(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent2, 1024);
        }
    }
}
