package com.ss.android.ugc.aweme.xigua;

import X.C092D;
import X.C1384405Nf;
import X.C1456005gB;
import X.C2381509Es;
import X.C440190H7u;
import X.InterfaceC1376305Kc;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS127S0100000_40;
import Y.ADListenerS724S0100000_44;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.diversion.model.VideoCutComplianceInfoResponse;
import com.ss.android.ugc.aweme.feed.experiment.AppMarketDownloadXiguaSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DownloadXiGuaHelper {
    public final Context LIZ;
    public final String LIZIZ;
    public Aweme LIZJ;
    public final Keva LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C1456005gB LJII;
    public Integer LJIIIIZZ;

    public interface IXiGuaDownloadSixElements {
        @GET("/safe")
        Observable<VideoCutComplianceInfoResponse> getSixElements(@Query("Token") String str);
    }

    /* loaded from: classes52.dex */
    public interface IXiGuaLaxinApi {
        @GET
        Observable<Void> sendAcq(@Url String str);
    }

    public final void LJ(String str) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, "//webview/");
        if (!(this.LIZ instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", str);
        smartRouteBuildRoute.withParam("bundle_webview_background", -1);
        smartRouteBuildRoute.open();
    }

    public static void LJI(String str) {
        ((IXiGuaLaxinApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://z.ixigua.com").build().create(IXiGuaLaxinApi.class)).sendAcq(str).subscribeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS403S0000000_44.get$arr$(184), 80), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(592), 80));
    }

    public final void LIZ(Uri.Builder builder) {
        builder.appendQueryParameter("event_type", this.LIZIZ);
        Aweme aweme = this.LIZJ;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        builder.appendQueryParameter("gid", aid);
        Aweme aweme3 = this.LIZJ;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme3;
        }
        String xiguaAuthorUid = aweme2.getXiguaAuthorUid();
        if (xiguaAuthorUid != null) {
            str = xiguaAuthorUid;
        }
        builder.appendQueryParameter("author_id", str);
        builder.appendQueryParameter("did", TeaAgent.getServerDeviceId());
        builder.appendQueryParameter("is_landscape_status", ProfileManager.VERSION);
    }

    public final String LIZIZ(String str) throws JSONException {
        Uri.Builder builderBuildUpon = Uri.parse("snssdk32://detail").buildUpon();
        Aweme aweme = this.LIZJ;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        builderBuildUpon.appendQueryParameter("groupid", aweme.getAid());
        builderBuildUpon.appendQueryParameter("skip_from", "aweme");
        builderBuildUpon.appendQueryParameter("skip_ad", "0");
        builderBuildUpon.appendQueryParameter("land_type", "cold_launch");
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("open_url", builderBuildUpon);
            jSONObject.put("type", "dialog");
            Aweme aweme3 = this.LIZJ;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme2 = aweme3;
            }
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            jSONObject.put("group_id", aid);
            jSONArray.put(jSONObject);
            Uri.Builder builderBuildUpon2 = Uri.parse("snssdk32://cold_launch").buildUpon();
            builderBuildUpon2.encodedQuery(Uri.parse(str).getQuery());
            builderBuildUpon2.appendQueryParameter("tasks", jSONArray.toString());
            builderBuildUpon2.appendQueryParameter("zlink", str);
            builderBuildUpon2.appendQueryParameter("new_user_landing", ProfileManager.VERSION);
            String string = builderBuildUpon2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xi.dow9", "gxiguacol3lausc", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LIZLLL(int i) {
        String str;
        try {
            if (!ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.video")) {
                if (i == 2 || (AppMarketDownloadXiguaSettings.LIZ() && i == 3)) {
                    String strLIZJ = LIZJ(this.LJ, false);
                    String string = Uri.parse(strLIZJ).buildUpon().appendQueryParameter("scheme", LIZIZ(strLIZJ)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    LJI(string);
                }
            } else {
                String string2 = Uri.parse(LIZJ(this.LJ, true)).buildUpon().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                LJI(string2);
                String query = Uri.parse(string2).getQuery();
                if (true ^ C2381509Es.LIZ(null, C092D.LIZ(this.LIZ))) {
                    str = "https://ugapk.com/JMhC7";
                } else {
                    str = "https://ugapk.com/J6QbC";
                }
                Uri.Builder builderEncodedQuery = Uri.parse(str).buildUpon().encodedQuery(query);
                builderEncodedQuery.appendQueryParameter("zlink_as_api", ProfileManager.VERSION);
                String string3 = builderEncodedQuery.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                LJI(string3);
            }
            LJII(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xi.dow9", "gotxigua", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJII(int i) {
        Aweme aweme = this.LIZJ;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (TextUtils.isEmpty(aweme.getAid())) {
            return;
        }
        if (!AppMarketDownloadXiguaSettings.LIZ() || i != 3) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-related_video_download_xigua");
                    String strLIZJ = LIZJ(this.LJ, false);
                    String string = Uri.parse(strLIZJ).buildUpon().appendQueryParameter("scheme", LIZIZ(strLIZJ)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.LJFF = true;
                    AppTaskBuilder appTaskBuilder = new AppTaskBuilder(this.LIZ, string, tokenCertWith);
                    appTaskBuilder.showNotification(true);
                    appTaskBuilder.mainThreadListener(new AbsDownloadListener() { // from class: X.05gC
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                            DownloadXiGuaHelper downloadXiGuaHelper = this.a;
                            downloadXiGuaHelper.LJFF = false;
                            downloadXiGuaHelper.LJII.LIZIZ();
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            DownloadXiGuaHelper downloadXiGuaHelper = this.a;
                            downloadXiGuaHelper.LJFF = false;
                            C1456005gB c1456005gB = downloadXiGuaHelper.LJII;
                            DuxToast.showText(c1456005gB.LIZ, "已取消下载");
                            c1456005gB.LIZIZ();
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onProgress(DownloadInfo downloadInfo) {
                            Integer numValueOf;
                            super.onProgress(downloadInfo);
                            C1456005gB c1456005gB = this.a.LJII;
                            if (downloadInfo != null) {
                                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                            } else {
                                numValueOf = null;
                            }
                            c1456005gB.LIZJ(numValueOf);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onPause(DownloadInfo downloadInfo) {
                            Integer numValueOf;
                            super.onPause(downloadInfo);
                            C1456005gB c1456005gB = this.a.LJII;
                            if (downloadInfo != null && (numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess())) != null) {
                                TextView textView = c1456005gB.LJ;
                                if (textView != null) {
                                    textView.setText("继续");
                                }
                                UIUtils.updateLayout(c1456005gB.LIZLLL, (int) ((UIUtils.dip2Px(c1456005gB.LIZ, 80.0f) * numValueOf.intValue()) / 100), -3);
                                C1456005gB.LIZ("download_pause_click");
                                return;
                            }
                            c1456005gB.getClass();
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) throws Throwable {
                            Integer numValueOf;
                            int iIntValue;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            TextView textView;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            super.onStart(downloadInfo);
                            C1456005gB c1456005gB = this.a.LJII;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                            if (downloadInfo != null) {
                                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                c1456005gB.getClass();
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (c1456005gB.LIZJ == null) {
                                Context context = c1456005gB.LIZ;
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
                                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
                                View view = c1456005gB.LIZJ;
                                if (view != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1456005gB.LIZ), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d09f7, viewGroup, false);
                                c1456005gB.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setElevation(UIUtils.dip2Px(c1456005gB.LIZ, 8.0f));
                                }
                                viewGroup.addView(c1456005gB.LIZJ);
                                View view2 = c1456005gB.LIZJ;
                                if (view2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, com.ss.android.ugc.aweme.R.id._39x_res_0x7f0ac404);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                }
                                c1456005gB.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View view3 = c1456005gB.LIZJ;
                                if (view3 != null) {
                                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, com.ss.android.ugc.aweme.R.id._165_res_0x7f0ab6f4);
                                } else {
                                    textView = null;
                                }
                                c1456005gB.LJ = textView;
                                View view4 = c1456005gB.LIZJ;
                                if (view4 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, com.ss.android.ugc.aweme.R.id.esb);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                                }
                                View view5 = c1456005gB.LIZJ;
                                if (view5 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, com.ss.android.ugc.aweme.R.id.iv_close);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(c1456005gB, 3189));
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(c1456005gB, 3190));
                                }
                                C1456005gB.LIZ("download_bar_show");
                            }
                            c1456005gB.LIZJ(Integer.valueOf(iIntValue));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            DownloadXiGuaHelper downloadXiGuaHelper = this.a;
                            downloadXiGuaHelper.LJFF = false;
                            downloadXiGuaHelper.LJII.LIZIZ();
                        }
                    });
                    appTaskBuilder.packageName("com.ss.android.article.video");
                    appTaskBuilder.mimeType(DownloadConstants.MIME_APK);
                    C1456005gB c1456005gB = this.LJII;
                    InterfaceC1376305Kc interfaceC1376305Kc = new InterfaceC1376305Kc() { // from class: X.19Nb
                        @Override // X.InterfaceC1376305Kc
                        public final void LIZ() {
                            DownloadXiGuaHelper downloadXiGuaHelper = this.LIZ;
                            Integer num = downloadXiGuaHelper.LJIIIIZZ;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                Downloader downloader = Downloader.getInstance(downloadXiGuaHelper.LIZ);
                                if (downloader.isDownloading(iIntValue)) {
                                    downloader.pause(iIntValue);
                                } else {
                                    downloader.resume(iIntValue);
                                }
                            }
                        }

                        @Override // X.InterfaceC1376305Kc
                        public final void cancel() {
                            DownloadXiGuaHelper downloadXiGuaHelper = this.LIZ;
                            Integer num = downloadXiGuaHelper.LJIIIIZZ;
                            if (num != null) {
                                Downloader.getInstance(downloadXiGuaHelper.LIZ).cancel(num.intValue());
                            }
                        }
                    };
                    c1456005gB.getClass();
                    c1456005gB.LIZIZ = interfaceC1376305Kc;
                    this.LJIIIIZZ = Integer.valueOf(AppDownloader.getInstance().addDownloadTask(appTaskBuilder));
                    return;
                }
            } else {
                AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-related_video_download_xigua_app"), null, new ALambdaS928S0100000_44(this, 206));
                return;
            }
        }
        AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-related_video_download_xigua_jump_app_store"), null, new ALambdaS928S0100000_44(this, 207));
    }

    public DownloadXiGuaHelper(FragmentActivity context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = enterFrom;
        this.LIZLLL = Keva.getRepo("xigua_feed_repo");
        this.LJ = -1;
        this.LJII = new C1456005gB(context);
    }

    public final String LIZJ(int i, boolean z) {
        String string;
        Uri.Builder element = null;
        try {
            String str = this.LIZIZ;
            String str2 = "https://ugapk.com/XnaH";
            if (z) {
                if (Intrinsics.areEqual(str, "general_search")) {
                    str2 = "https://z.ixigua.com/e8ha";
                } else if (!Intrinsics.areEqual(str, "from_related_video_list")) {
                    str2 = "https://z.ixigua.com/84r9";
                }
            } else if (Intrinsics.areEqual(str, "general_search")) {
                str2 = "https://z.ixigua.com/ML3r";
            } else if (!Intrinsics.areEqual(str, "from_related_video_list")) {
                str2 = "https://z.ixigua.com/Mu9W";
            }
            element = Uri.parse(str2).buildUpon();
            Intrinsics.checkNotNullExpressionValue(element, "element");
            LIZ(element);
            element.appendQueryParameter("source", String.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xi.dow9", "gxiguazlinur", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (element == null || (string = element.toString()) == null) {
            return "";
        }
        return string;
    }

    public final void LJFF(int i, Aweme aweme) {
        String str;
        if (!this.LJI) {
            if (this.LJFF) {
                DuxToast.showText(this.LIZ, "正在下载西瓜视频");
                return;
            }
            this.LIZJ = aweme;
            this.LJ = i;
            if (ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.video")) {
                boolean z = this.LIZLLL.getBoolean("xigua_not_notice", false);
                if (z) {
                    LIZLLL(1);
                    return;
                }
                C1384405Nf c1384405Nf = new C1384405Nf(this.LIZ);
                c1384405Nf.LIZ.setChecked(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1384405Nf.LIZJ, new ACListenerS40S0100000_2(c1384405Nf, 4408));
                c1384405Nf.LIZ.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.19Nd
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        this.LIZ.LIZLLL.storeBoolean("xigua_not_notice", z2);
                    }
                });
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1384405Nf.LIZJ, com.ss.android.ugc.aweme.R.id.dh__res_0x7f0a1b1f)).setTextSize(1, 13.0f);
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
                duxAlertDialogBuilder.title("即将打开“西瓜视频”");
                duxAlertDialogBuilder.body(c1384405Nf);
                duxAlertDialogBuilder.negativeButton("取消", AFLambdaS417S0000000_4.get$arr$(116));
                duxAlertDialogBuilder.positiveButton("打开", new ALambdaS977S0100000_40(this, 23));
                DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.19Ne
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        this.a.LJI = true;
                    }
                };
                duxAlertDialogBuilder.getClass();
                duxAlertDialogBuilder.LIZIZ = onShowListener;
                duxAlertDialogBuilder.onDismiss(new ADListenerS724S0100000_44(this, 5));
                DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
                duxAlertDialogLIZ.setCancelable(true);
                duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
                return;
            }
            String str2 = this.LIZIZ;
            if (Intrinsics.areEqual("general_search", str2)) {
                str = "ML3r";
            } else {
                Intrinsics.areEqual("from_related_video_list", str2);
                str = "Mu9W";
            }
            Observable<VideoCutComplianceInfoResponse> observableObserveOn = ((IXiGuaDownloadSixElements) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://safe.usergrowth.com.cn").build().create(IXiGuaDownloadSixElements.class)).getSixElements(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS890S0100000_6(this, 722), 80), new AConsumerS127S0100000_40((Function1) new ALambdaS928S0100000_44(this, 205), 80));
        }
    }
}
