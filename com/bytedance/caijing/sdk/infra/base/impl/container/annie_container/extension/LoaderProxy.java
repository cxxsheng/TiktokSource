package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import android.content.Context;
import android.net.Uri;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.api.plugin.settings.IPluginSettingsService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.SchemaRedirectConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LoaderProxy {
    public static final Companion LJI = new Companion(0);
    public final Uri LIZ;
    public final Context LIZIZ;
    public final Function0<Unit> LIZJ;
    public OneTimeRunnable LIZLLL;
    public final Lazy LJ;
    public final Function1<CJJs2NativeEvent, Unit> LJFF;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static boolean LIZ(Uri uri) {
            JSONObject jSONObject;
            String queryParameter;
            String queryParameter2;
            IPluginSettingsService iPluginSettingsService = (IPluginSettingsService) CJServiceManagerKt.getCJService(IPluginSettingsService.class);
            String queryParameter3 = null;
            if (iPluginSettingsService != null) {
                jSONObject = iPluginSettingsService.getRedirectJsWorkerConfig();
            } else {
                jSONObject = null;
            }
            SchemaRedirectConfig.Companion companion = SchemaRedirectConfig.LIZJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            companion.getClass();
            SchemaRedirectConfig schemaRedirectConfigLIZ = SchemaRedirectConfig.Companion.LIZ(jSONObject);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("is_cj_biz");
            } else {
                queryParameter = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
            if (uri != null) {
                queryParameter2 = uri.getQueryParameter("disable_open_popup");
            } else {
                queryParameter2 = null;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION);
            if (uri != null) {
                queryParameter3 = uri.getQueryParameter("js_worker_hook");
            }
            boolean zAreEqual3 = Intrinsics.areEqual(queryParameter3, "load_url");
            if (((!zAreEqual || !zAreEqual2) && !zAreEqual3) || !schemaRedirectConfigLIZ.LIZ) {
                return false;
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0151 A[EXC_TOP_SPLITTER, PHI: r0
      0x0151: PHI (r0v25 java.io.InputStream) = (r0v24 java.io.InputStream), (r0v46 java.io.InputStream) binds: [B:45:0x013c, B:50:0x014f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.caijing.sdk.infra.base.api.container.IHostJSWorker] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.LoaderProxy.LIZ():void");
    }

    public static String LIZIZ(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                sb.append(line);
                sb.append('\n');
            }
            bufferedReader.close();
            inputStream.close();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.LoaderProxy", "readJsFileFromInputStream", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public LoaderProxy(Uri uri, Context context, Function0<Unit> realLoadAction) {
        Intrinsics.checkNotNullParameter(realLoadAction, "realLoadAction");
        this.LIZ = uri;
        this.LIZIZ = context;
        this.LIZJ = realLoadAction;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(51));
        this.LJFF = new ALambdaS915S0100000_31(this, 53);
    }
}
