package kotlin.jvm.internal;

import X.C1133830fVC;
import X.C21032085r;
import X.C779860Ubl;
import X.InterfaceC1129700fOX;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.luckycat.LuckyCatProxy;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS5S1300100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1300100_25 aLambdaS5S1300100_25, Object obj) {
        ILynxService execute = (ILynxService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (iLynxServiceLIZLLL != null) {
            final String str = aLambdaS5S1300100_25.s0;
            final long j = aLambdaS5S1300100_25.j4;
            final Context context = (Context) aLambdaS5S1300100_25.l2;
            final JSONObject jSONObject = (JSONObject) aLambdaS5S1300100_25.l3;
            final Function1 function1 = (Function1) aLambdaS5S1300100_25.l1;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            iLynxServiceLIZLLL.LIZIZ((Application) applicationContext, new ILynxService.OnLynxInitialized() { // from class: X.0flx
                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObjectPut;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    iLynxServiceLIZLLL.warmClass();
                    ALog.d("LynxSchemaUtils", "openSchemaByBulletContainer(), LuckyCatPluginCheckUtils.checkReady onSuccess(),执行open()");
                    LuckyCatProxy.LIZJ("lynxSchema_bullet", str);
                    UGAllLinksManager.INSTANCE.injectMetrics(str, "plugin_load_duration", System.currentTimeMillis() - j);
                    Context context2 = context;
                    String str2 = str;
                    JSONObject jSONObject2 = jSONObject;
                    Bundle bundle = null;
                    if (jSONObject2 != null) {
                        jSONObjectPut = new JSONObject().put("fe_data", jSONObject2);
                    } else {
                        jSONObjectPut = null;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Uri uri = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    if (jSONObjectPut != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter == null) {
                        queryParameter = uri.getQueryParameter("surl");
                    }
                    if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
                        if (StringsKt__StringsJVMKt.startsWith$default(queryParameter, "http:", false, 2, null)) {
                            queryParameter = StringsKt__StringsJVMKt.replaceFirst$default(queryParameter, "http:", "https:", false, 4, (Object) null);
                        }
                    } else {
                        queryParameter = "";
                    }
                    for (String str3 : queryParameterNames) {
                        if (!Intrinsics.areEqual(str3, "url") && !Intrinsics.areEqual(str3, "surl")) {
                            builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                        } else {
                            builderClearQuery.appendQueryParameter("surl", queryParameter);
                        }
                    }
                    if (TextUtils.equals(uri.getAuthority(), "lynx_popup")) {
                        builderClearQuery.authority("lynxview_popup");
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                        builderClearQuery.appendQueryParameter("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    Uri uriBuild = builderClearQuery.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    UGAllLinksManager.INSTANCE.injectMetrics(str2, "router_parse_duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    if (jSONObjectPut != null) {
                        bundle = new Bundle();
                        bundle.putString("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                    }
                    String string = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    BulletService.createIBulletServicebyMonsterPlugin(false).open(context2, string, bundle);
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }

                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onFailed(Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynxService initLynxEnv failed: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    String strRelease = StringBuilderCache.release(sb);
                    ALog.d("LynxSchemaUtils", strRelease);
                    UGAllLinksManager.INSTANCE.reportError(str, strRelease);
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }
            });
            return iLynxServiceLIZLLL;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1300100_25 aLambdaS5S1300100_25, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C1133830fVC.LIZIZ(false);
        String str = aLambdaS5S1300100_25.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS5S1300100_25.j4, str, StringBuilderCache.release(sb));
        VideoAwardPipeline videoAwardPipeline = (VideoAwardPipeline) aLambdaS5S1300100_25.l3;
        Intrinsics.checkNotNull(th);
        videoAwardPipeline.LJJII(th, (InterfaceC1129700fOX) aLambdaS5S1300100_25.l2, (DoneReadAwardType) aLambdaS5S1300100_25.l1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request luckycat/aweme/v1/task/done/read error: ");
        sb2.append(th.getMessage());
        C779860Ubl.LIZJ("VideoAwardPipeline", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1300100_25(String str, long j, VideoAwardPipeline videoAwardPipeline, InterfaceC1129700fOX interfaceC1129700fOX, DoneReadAwardType doneReadAwardType, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j4 = j;
        this.l3 = videoAwardPipeline;
        this.l2 = interfaceC1129700fOX;
        this.l1 = doneReadAwardType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S1300100_25) (LINE:100925447) kotlin.jvm.internal.ALambdaS5S1300100_25.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S1300100_25(String str, String str2, long j, Context context, JSONObject jSONObject, Function1<? super Boolean, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.j4 = str2;
        this.l2 = obj;
        this.l3 = context;
        this.l1 = jSONObject;
    }
}
