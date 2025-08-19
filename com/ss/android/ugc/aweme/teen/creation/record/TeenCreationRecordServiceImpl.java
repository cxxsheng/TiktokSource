package com.ss.android.ugc.aweme.teen.creation.record;

import X.C1305620jyH;
import X.C1311830k8I;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService;
import com.ss.android.ugc.aweme.teen.creation.api.FuncTab;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenCreationRecordServiceImpl implements ITeenCreationRecordService {
    public static volatile TeenCreationRecordServiceImpl LIZ;

    public static TeenCreationRecordServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenCreationRecordServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenCreationRecordServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final IInterceptor getVideoRecordInterceptor() {
        return new IInterceptor() { // from class: X.0k8i
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "VideoRecordInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                if (routeIntent == null) {
                    return false;
                }
                String originUrl = routeIntent.getOriginUrl();
                if (TextUtils.isEmpty(originUrl)) {
                    return false;
                }
                return originUrl.contains("//teen_mode_only/creation/record");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, final RouteIntent routeIntent) {
                Context topActivity = context;
                if (!TeenCreationSettings.INSTANCE.isCreationEnable()) {
                    return true;
                }
                if (!(topActivity instanceof FragmentActivity)) {
                    topActivity = ActivityStack.getTopActivity();
                    if (!(topActivity instanceof FragmentActivity)) {
                        return true;
                    }
                }
                final FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                if (!c1305620jyH.hasLogin()) {
                    c1305620jyH.showLogin(fragmentActivity, "", "schema_record", null, null);
                } else if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                    IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
                    if (iExternalService == null) {
                        DmtToast.makeNeutralToast(fragmentActivity, "加载中，请稍后再试").show();
                        return true;
                    }
                    iExternalService.initService().init(6, null);
                    iExternalService.asyncService("teen_record", new SimpleServiceLoadCallback() { // from class: X.0kcj
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService asyncAVService, long j) {
                            Bundle extras;
                            Intent extra;
                            RouteIntent routeIntent2 = routeIntent;
                            if (routeIntent2 != null && (extra = routeIntent2.getExtra()) != null) {
                                extras = extra.getExtras();
                                if (extras != null) {
                                    if (FuncTab.ScanTab.name().equals(extras.getString("init_tab", FuncTab.RecordTab.name()))) {
                                        extras.putInt("record_default_tab", 13);
                                    }
                                    String string = extras.getString("sticker_id");
                                    String string2 = extras.getString("music_id");
                                    if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
                                        extras.putParcelable("record_preset_resource", new RecordPresetResource(string, null, string2, null, null, null, null, null, null, null, null, null));
                                    }
                                }
                            } else {
                                extras = null;
                            }
                            asyncAVService.uiService().recordService().startTeenRecord(fragmentActivity, extras);
                        }
                    });
                    return true;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final boolean worksBeenPublished() {
        String curUserId;
        Keva keva = C1311830k8I.LIZ;
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            curUserId = c1305620jyH.getCurUserId();
        } else {
            curUserId = "";
        }
        Keva keva2 = C1311830k8I.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("works_been_published");
        sb.append(curUserId);
        return keva2.getBoolean(StringBuilderCache.release(sb), false);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final void checkAndJumpToRecord(Context context, String funcTabName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(funcTabName, "funcTabName");
        if (!TeenCreationSettings.INSTANCE.isCreationEnable()) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_mode_only/creation/record");
        smartRouteBuildRoute.withParam("init_tab", funcTabName);
        smartRouteBuildRoute.withParam("go_home_after_publish_success", str);
        smartRouteBuildRoute.withParam("enter_from", str2);
        smartRouteBuildRoute.withParam("shoot_entrance", str3);
        smartRouteBuildRoute.withParam("from_group_id", str4);
        smartRouteBuildRoute.withParam("from_author_id", str5);
        smartRouteBuildRoute.withParam("from_pedia_id", str6);
        smartRouteBuildRoute.withParam("sticker_id", str7);
        smartRouteBuildRoute.withParam("music_id", str8);
        smartRouteBuildRoute.open();
    }
}
