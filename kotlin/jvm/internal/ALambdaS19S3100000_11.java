package kotlin.jvm.internal;

import X.C19819012Zl;
import X.C478370Iie;
import X.C480980Imr;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public class ALambdaS19S3100000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data == 0 && param.origin == null) {
            String str = aLambdaS19S3100000_11.s1;
            if (str == null) {
                str = "";
            }
            C478370Iie c478370Iie = new C478370Iie(str);
            String str2 = aLambdaS19S3100000_11.s2;
            String str3 = aLambdaS19S3100000_11.s0;
            c478370Iie.LIZIZ = "https://microapp.bytedance.com";
            c478370Iie.LIZJ = str2;
            c478370Iie.LIZLLL = str3;
            return ((UserInfoRequester) aLambdaS19S3100000_11.l3).LJFF(c478370Iie);
        }
        return Chain.Companion.simple(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Activity activity = (Activity) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (activity != null) {
            return Chain.Companion.create().map(new ALambdaS12S3200000_11(aLambdaS19S3100000_11.s2, aLambdaS19S3100000_11.s0, aLambdaS19S3100000_11.s1, (FavoriteServiceImpl) aLambdaS19S3100000_11.l3, activity, 1)).map(AFLambdaS424S0000000_11.get$arr$(72));
        }
        return Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(73));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        ErrorCodeEvent msg = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppContextLogger log = ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadPageTasks (catch error) routeId=");
        sb.append(aLambdaS19S3100000_11.s1);
        sb.append(" event=");
        sb.append(msg);
        log.e("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).showPageFailedView(aLambdaS19S3100000_11.s0, msg);
        flow.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 3);
        String str = aLambdaS19S3100000_11.s2;
        if (str != null) {
            AppbrandViewWindowBase appbrandViewWindowBase = (AppbrandViewWindowBase) aLambdaS19S3100000_11.l3;
            String str2 = aLambdaS19S3100000_11.s0;
            String str3 = aLambdaS19S3100000_11.s1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(msg.errorCode.getCode());
            sb2.append(':');
            sb2.append(msg.detailMsg);
            appbrandViewWindowBase.reportSubPagePluginLoadFail(str2, str, str3, -1, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        CancelEvent tr = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpAppContextLogger log = ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadPageTasks (catch cancel) routeId=");
        sb.append(aLambdaS19S3100000_11.s1);
        log.e("AppbrandViewWindowBase", StringBuilderCache.release(sb), tr);
        flow.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 4);
        String str = aLambdaS19S3100000_11.s2;
        if (str != null) {
            ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).reportSubPagePluginLoadFail(aLambdaS19S3100000_11.s0, str, aLambdaS19S3100000_11.s1, -2, "user cancel");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        String stackTraceString = Log.getStackTraceString(tr);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(tr)");
        BdpAppContextLogger log = ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadPageTasks (catch error) routeId=");
        sb.append(aLambdaS19S3100000_11.s1);
        sb.append(" trace=");
        sb.append(stackTraceString);
        log.e("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).showPageFailedView(aLambdaS19S3100000_11.s0, new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, stackTraceString, null, null));
        flow.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 3);
        String str = aLambdaS19S3100000_11.s2;
        if (str != null) {
            ((AppbrandViewWindowBase) aLambdaS19S3100000_11.l3).reportSubPagePluginLoadFail(aLambdaS19S3100000_11.s0, str, aLambdaS19S3100000_11.s1, 0, stackTraceString);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        UnisusIniter.init((Context) aLambdaS19S3100000_11.l3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(PluginManager.getXPluginPkgFile(aLambdaS19S3100000_11.s0, aLambdaS19S3100000_11.s2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(PluginManager.getXPluginPkgFile(aLambdaS19S3100000_11.s0, "0.0.0"));
        return PluginManager.saveDebugXPlugin(aLambdaS19S3100000_11.s0, aLambdaS19S3100000_11.s1, aLambdaS19S3100000_11.s2, 86400).certain(new ALambdaS998S0100000_11((Context) aLambdaS19S3100000_11.l3, 84));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S3100000_11 aLambdaS19S3100000_11, Object obj, Object obj2) throws IOException {
        boolean zAreEqual;
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        StarkWebGLPackage webGLPackage = ((UnityGameWebGLPrePackageLoadLauncher) aLambdaS19S3100000_11.l3).getWebGLModel().getWebGLPackage();
        if (webGLPackage != null) {
            zAreEqual = Intrinsics.areEqual(webGLPackage.getUsingPackageUrl(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            BdpLogger.e("UnityGameWebGLPrePackageLoadLauncher", "preload unity webgl bundle failed, usingPackageUrl == true");
            Chain.Companion.simple(null);
        }
        String strLIZIZ = C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getPackageDir(aLambdaS19S3100000_11.s0, aLambdaS19S3100000_11.s2, aLambdaS19S3100000_11.s1), "scwebgl-bundles.js");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load webgl bundles file from ");
        sb.append(strLIZIZ);
        sb.append("...");
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", StringBuilderCache.release(sb));
        final File file = new File(strLIZIZ);
        if (!file.isFile() || !file.exists()) {
            BdpLogger.e("UnityGameWebGLPrePackageLoadLauncher", "unity webgl bundle is not a file or not exists");
            Chain.Companion.simple(null);
        }
        String strLJII = C19819012Zl.LJII(file.getAbsolutePath(), Charsets.UTF_8.name());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("\n                    (function() {\n                        ");
        sb2.append(strLJII);
        sb2.append("\n                    })();\n                ");
        final String strRelease = StringBuilderCache.release(sb2);
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", "eval scwebgl-bundles.js...");
        final UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher = (UnityGameWebGLPrePackageLoadLauncher) aLambdaS19S3100000_11.l3;
        return unityGameWebGLPrePackageLoadLauncher.jsRuntime.exeInJsc("inject unity webgl bundle js", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher$launchWebGL$3$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                String str = strRelease;
                File file2 = file;
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(unityGameWebGLPrePackageLoadLauncher.context);
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
                jsScopedContext.eval(str, FilesKt__UtilsKt.relativeToOrSelf(file2, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir).toURL().toString());
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S3100000_11(String str, String str2, String str3, FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = favoriteServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S3100000_11(String str, UserInfoRequester userInfoRequester, String str2, String str3, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.l3 = userInfoRequester;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S3100000_11(UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher, String str, String str2, String str3, int i) {
        super(2);
        this.$t = i;
        this.l3 = unityGameWebGLPrePackageLoadLauncher;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S3100000_11(Context context, String str, String str2, String str3, int i) {
        super(2);
        this.$t = i;
        this.l3 = context;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS19S3100000_11(com.tt.miniapp.page.AppbrandViewWindowBase r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 3: goto L13;
                case 4: goto L5;
                case 5: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l3 = r3
            r1.s1 = r4
            r1.s2 = r5
            r1.s0 = r6
            r0 = 2
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.l3 = r3
            r1.s1 = r4
            r1.s0 = r5
            r1.s2 = r6
            r0 = 2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S3100000_11.<init>(com.tt.miniapp.page.AppbrandViewWindowBase, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
