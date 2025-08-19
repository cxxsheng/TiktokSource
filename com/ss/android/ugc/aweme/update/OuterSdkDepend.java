package com.ss.android.ugc.aweme.update;

import X.AbstractC19578111c0;
import X.C08HO;
import X.C08HS;
import X.C12HE;
import X.C12HK;
import X.C12HM;
import X.C12HN;
import X.C12HV;
import X.C12HW;
import X.C19580911cS;
import X.C197270120b;
import X.InterfaceC19768712Gc;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OuterSdkDepend implements InterfaceC19768712Gc, IAppDownloadEventListener {
    public static final OuterSdkDepend a = new OuterSdkDepend();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(867));

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final String getNotifyProcessName() {
        return "outer";
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final boolean installIntercept(boolean z) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12HK] */
    @Override // X.InterfaceC19768712Gc
    public final C12HK LIZJ() {
        return new C12HV() { // from class: X.12HK
            /* JADX WARN: Type inference failed for: r0v0, types: [X.01oV] */
            @Override // X.C12HV
            public final C488401oV LIZ() {
                return new IDataConverter() { // from class: X.01oV
                    public final Gson LIZ = GsonProvider.CC.get().getGson();

                    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                    public final <T> String toRawData(T t2) {
                        String json = GsonProtectorUtils.toJson(this.LIZ, t2);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        return json;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                    public final <T> T fromRawData(String data, Type type) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(type, "type");
                        T t2 = (T) GsonProtectorUtils.fromJson(this.LIZ, data, type);
                        Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                        return t2;
                    }
                };
            }

            @Override // X.C12HV
            public final void LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                FeedbackServiceProxy.INSTANCE.getFeedbackService().LJIIIIZZ();
            }

            @Override // X.C12HV
            public final void showToast(Context context, String msg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(msg, "msg");
                DmtToast.makeNeutralToast(context, msg).show();
            }

            @Override // X.C12HV
            public final boolean openScheme(Context context, String scheme) {
                Uri uri;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                String host = null;
                try {
                    uri = Uri.parse(scheme);
                    if (uri != null) {
                        host = uri.getHost();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.awe103", "opsch", "java/lang/Exception", ProfileManager.VERSION);
                    uri = null;
                }
                if (TextUtils.equals(host, "outertest_web")) {
                    return C19770412Gt.LIZ.LIZJ(context, uri);
                }
                return AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(context, scheme, context.getPackageName());
            }
        };
    }

    @Override // X.InterfaceC19768712Gc
    public final AwemeOuterTestRequestTagProvider LIZLLL() {
        return new AwemeOuterTestRequestTagProvider();
    }

    @Override // X.InterfaceC19768712Gc
    public final C12HE getAppInfo() {
        return new C12HE();
    }

    @Override // X.InterfaceC19768712Gc
    public final C08HO getLogger() {
        return new C08HO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0lMT] */
    @Override // X.InterfaceC19768712Gc
    public final C12HN getUIConfig() {
        C12HM c12hm = new C12HM();
        c12hm.LIZIZ(UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 2.0f));
        AhaUtil.Companion companion = AhaUtil.Companion;
        Activity activityLIZIZ = companion.activity().LIZIZ();
        Intrinsics.checkNotNull(activityLIZIZ);
        c12hm.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activityLIZIZ, R.color.transparent));
        c12hm.LJ();
        C12HM.LIZJ(c12hm);
        Activity activityLIZIZ2 = companion.activity().LIZIZ();
        Intrinsics.checkNotNull(activityLIZIZ2);
        c12hm.LJFF(ContextCompat.getDrawable(activityLIZIZ2, R.drawable.__res_0x7f0873d2));
        Activity activityLIZIZ3 = companion.activity().LIZIZ();
        Intrinsics.checkNotNull(activityLIZIZ3);
        c12hm.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activityLIZIZ3, R.color.__res_0x7f0600f2));
        c12hm.LJI(new C12HW() { // from class: X.0lMT
            @Override // X.C12HW
            public final void LIZ() {
            }

            @Override // X.C12HW
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4415, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        return c12hm.LIZ;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log(4, "OuterTestHelper", "onAppDownloadCancel");
    }

    @Override // X.InterfaceC19768712Gc
    public final void LIZIZ(C197270120b info) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(info, "info");
        String str = info.LIZ;
        String str2 = info.LIZIZ;
        String str3 = info.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        String appDownloadPath = AppDownloadUtils.getAppDownloadPath(AppContextManager.INSTANCE.getApplicationContext());
        if (appDownloadPath != null && appDownloadPath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_msg", "download fail because of savePath null");
            TerminalMonitor.monitorStatusRate("monitor_outer", 1, jSONObject);
            CrashlyticsWrapper.log(4, "OuterTestHelper", "download fail because of savePath null");
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appDownloadPath);
            sb.append("/install_dmt.apk");
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.out2", "dorea1dow", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        int downloadId = DownloadComponentManager.getDownloadId(str, appDownloadPath);
        CrashlyticsWrapper.log(4, "OuterTestHelper", "download start");
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceManager.INSTANCE.getAppDownloadService().with(str, (Object) TokenCert.Companion.with("bpea-outer_test_downloader"));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        abstractC19578111c0With.LIZJ = appContextManager.getStringAppName();
        abstractC19578111c0With.LJFF = appDownloadPath;
        abstractC19578111c0With.LJJJIL = "install_dmt.apk";
        abstractC19578111c0With.LJIJ = str3;
        abstractC19578111c0With.LJJIII = true;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("install_with_same_version_code", 1);
        abstractC19578111c0With.LJJJJ = jSONObject2;
        abstractC19578111c0With.LJIIZILJ = appContextManager.getApplicationContext().getPackageName();
        abstractC19578111c0With.LJJJJI = this;
        abstractC19578111c0With.LJJJJJ = new C19580911cS(downloadId, str2);
        abstractC19578111c0With.monitorScene("outer_test_helper");
        abstractC19578111c0With.LJJIIJ = true;
        abstractC19578111c0With.download();
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstalled(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppInstalled:");
        sb.append(str);
        CrashlyticsWrapper.log(4, "OuterTestHelper", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19768712Gc
    public final void LIZ(String url, Map body, C08HS networkCallback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(networkCallback, "networkCallback");
        try {
            ((IOuterTestNetworkApi) b.getValue()).postResponse(new LinkedHashMap(), url, body, UserPublishActiveness.INVALID_VALUE).subscribeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(networkCallback, 786), 134), new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(networkCallback, 787), 134));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.out2", "dopoas", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // X.InterfaceC19768712Gc
    public final void LJ(String url, Map<String, String> map, C08HS networkCallback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(networkCallback, "networkCallback");
        if (map == null) {
            try {
                map = new LinkedHashMap<>();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.out2", "dogas", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                return;
            }
        }
        ((IOuterTestNetworkApi) b.getValue()).getResponse(map, url, UserPublishActiveness.INVALID_VALUE).subscribeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(networkCallback, 784), 134), new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(networkCallback, 785), 134));
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstallError(int i, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppInstallError(event(");
        sb.append(i);
        sb.append("), oripkgName(");
        sb.append(str);
        sb.append("), file(p2), extra(");
        sb.append(str3);
        sb.append("))");
        CrashlyticsWrapper.log(4, "OuterTestHelper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public void onAppDownloadEvent(int i, String str, int i2, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppDownloadEvent(event(");
        sb.append(i);
        sb.append("), pkgName(");
        sb.append(str);
        sb.append(") status(");
        sb.append(i2);
        sb.append(") timeCost(");
        sb.append(j);
        sb.append("))");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_msg", strRelease);
        TerminalMonitor.monitorStatusRate("monitor_outer", 1, jSONObject);
        CrashlyticsWrapper.log(4, "OuterTestHelper", strRelease);
    }
}
