package com.ss.android.ugc.aweme.pad_impl.landing_task;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadLandingTabBlackList;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public final class PadLandingReportHelper {
    public static final PadLandingApi LIZ;
    public static final Map<String, Boolean> LIZIZ;

    public interface PadLandingApi {
        @POST("/aweme/v1/pad/task/report/")
        Object getPadLandingTask(@Query(Scene.SCENE_SERVICE) String str, Continuation<? super PadTaskReportResponse> continuation);
    }

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(PadLandingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (PadLandingApi) objCreate;
        LIZIZ = new LinkedHashMap();
    }

    public static void LIZ(String scene, boolean z) {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility;
        String strCurrentSelectTab;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentSelectTab = topTabAbility.currentSelectTab(false)) == null || !strCurrentSelectTab.equals(scene)) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLandingTask isLogin=");
        sb.append(AccountProxyService.userService().isLogin());
        ALog.i("PadLandingReportHelper", StringBuilderCache.release(sb));
        Lazy lazy = PadLandingTabBlackList.LIZ;
        String str = (String) PadLandingTabBlackList.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) scene, false, 2, (Object) null) && AccountProxyService.userService().isLogin()) {
            Map<String, Boolean> map = LIZIZ;
            Object obj = ((LinkedHashMap) map).get(scene);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                map.put(scene, bool);
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PadLandingReportHelper$checkLandingTask$1(scene, null), 3, null);
            }
        }
    }

    public static void LIZIZ(Integer num, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            num = 0;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam("task_id", str2);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        eventMapBuilderNewBuilder.appendParam("scheme_error_msg", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_landing_task_show_dialog", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper", "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper", "mobLandingTaskReport", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
