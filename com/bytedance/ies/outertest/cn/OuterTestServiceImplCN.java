package com.bytedance.ies.outertest.cn;

import X.C08HS;
import X.C12HD;
import X.C12HE;
import X.C12HT;
import X.C19769412Gj;
import X.C19770212Gr;
import X.InterfaceC19768712Gc;
import X.InterfaceC19770312Gs;
import X.InterfaceC19770612Gv;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.outertest.web.OuterTestWebActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.update.AwemeOuterTestRequestTagProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class OuterTestServiceImplCN {
    public InterfaceC19768712Gc LIZ;
    public final String LIZIZ = "OuterTestUpdateTime_";
    public final long LIZJ = 86400000;
    public boolean LIZLLL = true;
    public C12HD LJ;

    public final void LIZLLL(C12HD c12hd) {
        InterfaceC19768712Gc interfaceC19768712Gc = this.LIZ;
        if (interfaceC19768712Gc != null) {
            Context contextLJFF = interfaceC19768712Gc.getAppInfo().LJFF();
            Intent intent = new Intent(contextLJFF, (Class<?>) OuterTestGuideDialogActivity.class);
            C19770212Gr.LIZ(intent, new ALambdaS512S0200000_39(this, c12hd, 157));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLJFF, intent);
            this.LJ = null;
        }
    }

    public final boolean LIZJ(Context context, Uri uri) {
        final int i;
        if (uri == null || (!Intrinsics.areEqual(uri.getHost(), "outertest_web"))) {
            return false;
        }
        try {
            final String queryParameter = uri.getQueryParameter("web_url");
            final String queryParameter2 = uri.getQueryParameter(MiPushMessage.KEY_TITLE);
            String queryParameter3 = uri.getQueryParameter("hide_nav_bar");
            if (queryParameter3 != null) {
                i = Integer.parseInt(queryParameter3);
            } else {
                i = 0;
            }
            final String queryParameter4 = uri.getQueryParameter("title_color");
            if (queryParameter4 == null) {
                queryParameter4 = "0xffffffff";
            }
            final String queryParameter5 = uri.getQueryParameter("text_color");
            if (queryParameter5 == null) {
                queryParameter5 = "0xff000000";
            }
            final String queryParameter6 = uri.getQueryParameter("status_text_color");
            Intent intent = new Intent(context, (Class<?>) OuterTestWebActivity.class);
            C19770212Gr.LIZ(intent, new Function1<Intent, Unit>() { // from class: com.bytedance.ies.outertest.cn.OuterTestServiceImplCN$startWebActivity$intent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Intent intent2) {
                    Intent intent3 = intent2;
                    intent3.putExtra("web_url", queryParameter);
                    intent3.putExtra(MiPushMessage.KEY_TITLE, queryParameter2);
                    intent3.putExtra("hide_nav_bar", i);
                    intent3.putExtra("title_color", queryParameter4);
                    intent3.putExtra("text_color", queryParameter5);
                    intent3.putExtra("status_text_color", queryParameter6);
                    return Unit.INSTANCE;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.out.cn.out1", "hout1tessch", "java/lang/Exception", ProfileManager.VERSION);
            C12HT.LIZ(e);
            return false;
        }
    }

    public final void LIZ(boolean z, long j, final InterfaceC19770312Gs interfaceC19770312Gs, InterfaceC19770612Gv interfaceC19770612Gv) {
        String strLIZIZ;
        String strRelease;
        C12HE appInfo;
        AwemeOuterTestRequestTagProvider awemeOuterTestRequestTagProviderLIZLLL;
        boolean z2;
        Map<String, String> mapLIZ = null;
        if (z) {
            strRelease = "https://ies-beta.snssdk.com/api/v3/device/add/active/";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            InterfaceC19768712Gc interfaceC19768712Gc = this.LIZ;
            if (interfaceC19768712Gc != null && (appInfo = interfaceC19768712Gc.getAppInfo()) != null) {
                strLIZIZ = appInfo.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            sb.append("/appbeta/check_version/public/check_beta");
            strRelease = StringBuilderCache.release(sb);
        }
        C19769412Gj.LIZJ("Service checkVersions invoke", null);
        Uri.Builder builderBuildUpon = Uri.parse(strRelease).buildUpon();
        builderBuildUpon.appendQueryParameter("outertest_sdk_version", "0.2.43-alpha.1.1-bugfix");
        if (z && j > 0) {
            builderBuildUpon.appendQueryParameter("task_id", String.valueOf(j));
        }
        InterfaceC19768712Gc interfaceC19768712Gc2 = this.LIZ;
        if (interfaceC19768712Gc2 == null) {
            Intrinsics.throwNpe();
        }
        if (Intrinsics.areEqual(interfaceC19768712Gc2.getAppInfo().LIZJ(), "1128")) {
            InterfaceC19768712Gc interfaceC19768712Gc3 = this.LIZ;
            if (interfaceC19768712Gc3 == null) {
                Intrinsics.throwNpe();
            }
            builderBuildUpon.appendQueryParameter("cpu_abi", interfaceC19768712Gc3.getAppInfo().LJI());
        }
        C19769412Gj.LIZIZ("test_invitation_check", "request", null, null, null, 28);
        try {
            InterfaceC19768712Gc interfaceC19768712Gc4 = this.LIZ;
            if (interfaceC19768712Gc4 != null && (awemeOuterTestRequestTagProviderLIZLLL = interfaceC19768712Gc4.LIZLLL()) != null) {
                if (!interfaceC19770612Gv.LIZ()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mapLIZ = awemeOuterTestRequestTagProviderLIZLLL.LIZ(z2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.out.cn.out1", "chvefin3", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC19768712Gc interfaceC19768712Gc5 = this.LIZ;
        if (interfaceC19768712Gc5 != null) {
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
            interfaceC19768712Gc5.LJ(string, mapLIZ, new C08HS() { // from class: X.12Go
                @Override // X.C08HS
                public final void LIZ(Throwable th) {
                    C19769412Gj.LIZIZ("test_invitation_check", "response", "error", null, null, 24);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Service checkVersions fail : ");
                    sb2.append(th.toString());
                    C19769412Gj.LIZJ(StringBuilderCache.release(sb2), null);
                    InterfaceC19770312Gs interfaceC19770312Gs2 = interfaceC19770312Gs;
                    if (interfaceC19770312Gs2 != null) {
                        interfaceC19770312Gs2.LIZIZ(th);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0049 A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x000a, B:5:0x0032, B:7:0x0038, B:9:0x003e, B:10:0x0041, B:12:0x0049, B:14:0x0052, B:15:0x005a, B:18:0x006b, B:20:0x0073, B:22:0x0077, B:24:0x0084, B:27:0x0091, B:29:0x009a, B:30:0x00a2, B:25:0x0089, B:32:0x00b0, B:34:0x00ca, B:35:0x00cd, B:37:0x00f6, B:39:0x00fa), top: B:46:0x000a }] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x006b A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x000a, B:5:0x0032, B:7:0x0038, B:9:0x003e, B:10:0x0041, B:12:0x0049, B:14:0x0052, B:15:0x005a, B:18:0x006b, B:20:0x0073, B:22:0x0077, B:24:0x0084, B:27:0x0091, B:29:0x009a, B:30:0x00a2, B:25:0x0089, B:32:0x00b0, B:34:0x00ca, B:35:0x00cd, B:37:0x00f6, B:39:0x00fa), top: B:46:0x000a }] */
                @Override // X.C08HS
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.String r16) throws java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 289
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19769912Go.onSuccess(java.lang.String):void");
                }
            });
        }
    }

    public final void LIZIZ(boolean z, long j, final InterfaceC19770312Gs interfaceC19770312Gs, boolean z2, InterfaceC19770612Gv interfaceC19770612Gv) {
        InterfaceC19768712Gc interfaceC19768712Gc = this.LIZ;
        if (interfaceC19768712Gc == null) {
            Intrinsics.throwNpe();
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(interfaceC19768712Gc.getAppInfo().LJFF(), "outertest", 0);
        StringBuilder sb = StringBuilderCache.get();
        InterfaceC19768712Gc interfaceC19768712Gc2 = this.LIZ;
        if (interfaceC19768712Gc2 == null) {
            Intrinsics.throwNpe();
        }
        sb.append(interfaceC19768712Gc2.getAppInfo().LIZLLL());
        sb.append("_");
        final int i = sharedPreferences.getInt(StringBuilderCache.release(sb), 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        InterfaceC19768712Gc interfaceC19768712Gc3 = this.LIZ;
        if (interfaceC19768712Gc3 == null) {
            Intrinsics.throwNpe();
        }
        sb2.append(interfaceC19768712Gc3.getAppInfo().LIZLLL());
        sb2.append("_");
        long j2 = sharedPreferences.getLong(StringBuilderCache.release(sb2), 0L);
        final SharedPreferences.Editor editor = sharedPreferences.edit();
        if (this.LIZ != null) {
            if (z2) {
                LIZ(z, j, interfaceC19770312Gs, interfaceC19770612Gv);
            } else {
                if (i >= 3 || System.currentTimeMillis() - j2 <= this.LIZJ) {
                    return;
                }
                Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                LIZ(z, j, new InterfaceC19770312Gs() { // from class: X.12Gp
                    @Override // X.InterfaceC19770312Gs
                    public final void LIZ() {
                        InterfaceC19770312Gs interfaceC19770312Gs2 = interfaceC19770312Gs;
                        if (interfaceC19770312Gs2 != null) {
                            interfaceC19770312Gs2.LIZ();
                        }
                        SharedPreferences.Editor editor2 = editor;
                        StringBuilder sb3 = StringBuilderCache.get();
                        InterfaceC19768712Gc interfaceC19768712Gc4 = this.LIZ.LIZ;
                        if (interfaceC19768712Gc4 == null) {
                            Intrinsics.throwNpe();
                        }
                        sb3.append(interfaceC19768712Gc4.getAppInfo().LIZLLL());
                        sb3.append("_");
                        editor2.putInt(StringBuilderCache.release(sb3), i + 1);
                        SharedPreferences.Editor editor3 = editor;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.LIZ.LIZIZ);
                        InterfaceC19768712Gc interfaceC19768712Gc5 = this.LIZ.LIZ;
                        if (interfaceC19768712Gc5 == null) {
                            Intrinsics.throwNpe();
                        }
                        sb4.append(interfaceC19768712Gc5.getAppInfo().LIZLLL());
                        sb4.append("_");
                        editor3.putLong(StringBuilderCache.release(sb4), System.currentTimeMillis());
                        editor.apply();
                    }

                    @Override // X.InterfaceC19770312Gs
                    public final void LIZIZ(Throwable th) {
                        InterfaceC19770312Gs interfaceC19770312Gs2 = interfaceC19770312Gs;
                        if (interfaceC19770312Gs2 != null) {
                            interfaceC19770312Gs2.LIZIZ(th);
                        }
                    }
                }, interfaceC19770612Gv);
            }
        }
    }
}
