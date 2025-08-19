package com.huawei.updatesdk.service.c;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.c.c;
import com.huawei.updatesdk.support.pm.PackageInstallerActivity;
import java.io.File;

/* loaded from: classes3.dex */
public class a {
    public static void a() {
        g.a(4, -10002);
    }

    public static void a(Context context, b bVar) {
        b(context, bVar);
    }

    public static void b(Context context, b bVar) {
        if (bVar == null) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("InstallProcess", "system install failed,task is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("systemInstall begin!!!task:");
        sb.append(bVar.toString());
        com.huawei.updatesdk.a.a.b.a.a.a.a("InstallProcess", StringBuilderCache.release(sb));
        bVar.a(c.a.NOT_HANDLER);
        g.a(3, 1);
        File file = new File(bVar.d());
        if (!file.exists() || !file.isFile() || file.length() <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("system install failed,file not existed filePath:");
            sb2.append(bVar.d());
            com.huawei.updatesdk.a.a.b.a.a.a.d("InstallProcess", StringBuilderCache.release(sb2));
            g.a(4, -10003);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PackageInstallerActivity.class);
        intent.putExtra("install_path", bVar.d());
        intent.putExtra("install_packagename", bVar.c());
        intent.putExtra("install_change_path_times", bVar.f());
        if (!(context instanceof Activity)) {
            intent.setFlags(402653184);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (ActivityNotFoundException e) {
            a();
            com.huawei.updatesdk.a.a.b.a.a.a.a("InstallProcess", " can not start install !", e);
        }
    }
}
