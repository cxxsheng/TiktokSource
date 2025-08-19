package com.ss.android.ugc.dynamic.api;

import X.C0JX4;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C620802Nn;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.preload.ResourcePreloader;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS17S2200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DynamicRecordServiceImpl implements C0JX4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(537));

    @Override // X.C0JX4
    public final void preload(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ResourcePreloader.LIZIZ(schema);
    }

    @Override // X.C0JX4
    public final void fetchActivityInfo(String dynamicRecordSchema) {
        Intrinsics.checkNotNullParameter(dynamicRecordSchema, "dynamicRecordSchema");
        Uri uri = Uri.parse(dynamicRecordSchema);
        try {
            String queryParameter = uri.getQueryParameter("dynamic_activity_id");
            String queryParameter2 = uri.getQueryParameter("schema_mode_id");
            if (queryParameter != null && queryParameter2 != null) {
                fetchActivityInfo(queryParameter, queryParameter2, AFLambdaS365S0000000_12.get$arr$(920), AFLambdaS309S0000000_12.get$arr$(538));
            }
        } catch (UnsupportedOperationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.dy.api.dyn20", "fetaci", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JX4
    public final void startPublishEndActivity(Activity activity, Bundle bundle, String publishId, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(activity, (Class<?>) DynamicPublishActivity.class));
        intent.putExtras(bundle);
        intent.putExtra("dynamic_publish_id", publishId);
        intent.putExtra("dynamic_sticker_id", str);
        C2317371Fga.LIZJ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) MainActivity.class));
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // X.C0JX4
    public final void fetchActivityInfo(String activityID, String schemaModeID, Function1<? super Bundle, Unit> successCallback, Function0<Unit> failCallback) {
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        Intrinsics.checkNotNullParameter(schemaModeID, "schemaModeID");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Lazy lazy = ActivityInfoApi.LIZ;
        Intrinsics.checkNotNull(strLIZIZ);
        Application application = C2317371Fga.LIZ;
        ActivityInfoApi.LIZ(activityID, strLIZIZ, schemaModeID).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS17S2200000_12(activityID, (String) this, (DynamicRecordServiceImpl) successCallback, (Function1<? super Bundle, Unit>) schemaModeID, (String) 7), 111), new AConsumerS99S0100000_12((Function1) new ALambdaS137S1100000_12(activityID, (String) failCallback, (Function0<Unit>) 107), 111));
    }

    @Override // X.C0JX4
    public final boolean startPublishEndActivityIfNeed(final Activity activity, final String dynamicActivityInfo, final String publishId, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dynamicActivityInfo, "dynamicActivityInfo");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Uri uri = Uri.parse(dynamicActivityInfo);
        try {
            final String queryParameter = uri.getQueryParameter("dynamic_activity_id");
            final String queryParameter2 = uri.getQueryParameter("schema_mode_id");
            if (queryParameter == null || queryParameter2 == null) {
                return false;
            }
            C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.dynamic.api.DynamicRecordServiceImpl.startPublishEndActivityIfNeed.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Bundle bundle = new Bundle();
                    String str3 = queryParameter;
                    String str4 = queryParameter2;
                    String str5 = dynamicActivityInfo;
                    DynamicRecordServiceImpl dynamicRecordServiceImpl = DynamicRecordServiceImpl.this;
                    String str6 = str2;
                    bundle.putString("dynamic_record_activity_id", str3);
                    bundle.putString("dynamic_record_schema_mode_id", str4);
                    bundle.putString("dynamic_publish_end_activity_info", str5);
                    String str7 = null;
                    String string = ((Keva) dynamicRecordServiceImpl.LIZ.getValue()).getString(str3, null);
                    if (string != null) {
                        Keva keva = (Keva) dynamicRecordServiceImpl.LIZ.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str3);
                        sb.append("-time");
                        if (Math.abs(System.currentTimeMillis() - keva.getLong(StringBuilderCache.release(sb), 0L)) < 3600000) {
                            str7 = string;
                        }
                    }
                    bundle.putString("dynamic_record_activity_info", str7);
                    bundle.putString("dynamic_record_cover_path", str6);
                    DynamicRecordServiceImpl.this.startPublishEndActivity(activity, bundle, publishId, str);
                    return Unit.INSTANCE;
                }
            });
            return true;
        } catch (UnsupportedOperationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.dy.api.dyn20", "stpubendacifnee", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
            return false;
        }
    }
}
