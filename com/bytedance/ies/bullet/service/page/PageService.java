package com.bytedance.ies.bullet.service.page;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPageConfig;
import com.bytedance.ies.bullet.service.base.IPageService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes26.dex */
public final class PageService extends BaseBulletService implements IPageService {
    public final IPageConfig pageConfig;

    @Override // com.bytedance.ies.bullet.service.base.IPageService
    public IPageConfig getPageConfig() {
        return this.pageConfig;
    }

    public PageService(IPageConfig pageConfig) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.pageConfig = pageConfig;
    }

    private final Integer getFlag(Uri uri) {
        Object objCreateFailure;
        Uri uri2;
        try {
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null && (uri2 = Uri.parse(queryParameter)) != null) {
                objCreateFailure = uri2.getQueryParameter("ug_campaign_launch_mode");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pag.pag15", "gfla", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (Intrinsics.areEqual(str, "clear_top")) {
            return 67108864;
        }
        if (str == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean show(android.content.Context r7, android.net.Uri r8, com.bytedance.ies.bullet.service.base.api.UIShowConfig r9) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.ies.bullet.service.base.IPageConfig r0 = r6.getPageConfig()
            java.lang.Class r1 = r0.getActivityClazz()
            r0 = 0
            if (r1 != 0) goto L1b
            return r0
        L1b:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r7, r1)
            r3.setComponent(r0)
            r3.setData(r8)
            boolean r1 = r7 instanceof android.app.Activity
            if (r1 != 0) goto L34
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r3.addFlags(r0)
        L34:
            java.lang.Integer r0 = r9.getFlags()
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            r3.addFlags(r0)
        L41:
            java.lang.Integer r0 = r6.getFlag(r8)
            if (r0 == 0) goto L4e
            int r0 = r0.intValue()
            r3.addFlags(r0)
        L4e:
            android.os.Bundle r0 = r9.getBundle()
            r3.putExtras(r0)
            r5 = 1
            if (r1 == 0) goto La6
            java.lang.Integer r0 = r9.getRequestCode()
            if (r0 == 0) goto La6
            int r2 = r0.intValue()
            android.os.Bundle r1 = r9.getAnimationBundle()
            if (r1 == 0) goto L72
            r0 = r7
            android.app.Activity r0 = (android.app.Activity) r0
            r0.startActivityForResult(r3, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L77
        L72:
            android.app.Activity r7 = (android.app.Activity) r7
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r7, r3, r2)
        L77:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r4 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "url"
            java.lang.String r0 = r8.toString()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r2 = new com.bytedance.ies.bullet.base.utils.logger.LoggerContext
            r2.<init>()
            java.lang.String r1 = "session_id"
            java.lang.String r0 = r9.getSessionId()
            r2.pushStage(r1, r0)
            java.lang.String r1 = "callId"
            java.lang.String r0 = r9.getCallId()
            r2.pushStage(r1, r0)
            java.lang.String r1 = "XRouter"
            java.lang.String r0 = "create page container successfully"
            r4.i(r1, r0, r3, r2)
            return r5
        La6:
            android.os.Bundle r0 = r9.getAnimationBundle()
            if (r0 == 0) goto Lb3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r7, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L77
        Lb3:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r7, r3)
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.page.PageService.show(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.service.base.api.UIShowConfig):boolean");
    }
}
