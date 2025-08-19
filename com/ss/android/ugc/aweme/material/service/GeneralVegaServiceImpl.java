package com.ss.android.ugc.aweme.material.service;

import X.C1325500kUL;
import X.C1325520kUN;
import X.C1325550kUQ;
import X.C1325660kUb;
import X.C554260Lhl;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.IGeneralVegaService;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.ui.vega.VegaCancelDownloadDialog;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS73S2100000_28;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class GeneralVegaServiceImpl implements IGeneralVegaService {
    public static volatile GeneralVegaServiceImpl LIZ;

    public static GeneralVegaServiceImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (GeneralVegaServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GeneralVegaServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final boolean LJIIJ() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        return VideoCutDetailUtils.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LIZIZ() {
        try {
            VegaCancelDownloadDialog vegaCancelDownloadDialog = C1325500kUL.LIZ;
            if (vegaCancelDownloadDialog != null) {
                vegaCancelDownloadDialog.dismiss();
            }
            C1325500kUL.LIZ = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.se.GeneralVegaServiceImpl", "discan1dowdi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final String LJIIIZ(String str) {
        Set<String> set = C554260Lhl.LIZ;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -361530592) {
                if (iHashCode != 318655049) {
                    if (iHashCode == 1801616412 && str.equals("dreamina_anchor_new")) {
                        return "dreamina";
                    }
                    return null;
                }
                if (str.equals("retouch_anchor_new")) {
                    return "xt";
                }
                return null;
            }
            if (str.equals("jianying_anchor_new")) {
                return "video_cut";
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final boolean LJIIL(Context context, String str) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || StringsKt__StringsKt.isBlank(str) || (strLIZ = C554260Lhl.LIZ(str)) == null) {
            return true;
        }
        return ToolUtils.isInstalledApp(context, strLIZ);
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LJI(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-awe_jump_to_videocut_template_detail"), null, new ALambdaS76S1000000_25(str, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LJIIIIZZ(FragmentActivity activity, String str) {
        String pkgName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (pkgName = C554260Lhl.LIZ(str)) != null && !StringsKt__StringsKt.isBlank(pkgName)) {
            ALambdaS73S2100000_28 aLambdaS73S2100000_28 = new ALambdaS73S2100000_28(activity, str, pkgName, 2);
            Intrinsics.checkNotNullParameter(pkgName, "pkgName");
            C1325550kUQ.LIZ = pkgName;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pauseDownload: ");
            sb.append(pkgName);
            CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
            Integer numLIZJ = C1325660kUb.LIZJ(activity, pkgName);
            if (numLIZJ != null) {
                int iIntValue = numLIZJ.intValue();
                if (Downloader.getInstance(activity).isDownloading(iIntValue)) {
                    Downloader.getInstance(activity).pause(iIntValue);
                    C1325550kUQ.LJFF.put(pkgName, aLambdaS73S2100000_28);
                } else {
                    aLambdaS73S2100000_28.invoke();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LJIIJJI(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C554260Lhl.LIZ(str);
        if (strLIZ == null) {
            return;
        }
        C1325550kUQ.LIZ = strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initVegaDownload: ");
        sb.append(strLIZ);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        if (ToolUtils.isInstalledApp(context, strLIZ)) {
            C1325550kUQ.LJIIIIZZ.onAppInstalled(context, strLIZ);
            return;
        }
        DownloadInfo downloadInfoLIZLLL = C1325660kUb.LIZLLL(context, strLIZ);
        if (downloadInfoLIZLLL == null) {
            C1325550kUQ.LJIIIIZZ.LIZ();
            return;
        }
        int id = downloadInfoLIZLLL.getId();
        if (downloadInfoLIZLLL.getUrl() == null) {
            return;
        }
        Downloader downloader = Downloader.getInstance(context);
        C1325520kUN c1325520kUN = C1325550kUQ.LJIIIIZZ;
        downloader.removeMainThreadListener(id, c1325520kUN);
        Downloader.getInstance(context).addMainThreadListener(id, c1325520kUN);
        AppDownloader.getInstance().setAppDownloadEventListener(id, c1325520kUN);
        if (Downloader.getInstance(context).isDownloading(id)) {
            c1325520kUN.onProgress(downloadInfoLIZLLL);
            return;
        }
        if (downloadInfoLIZLLL.getDownloadProcess() == 100) {
            c1325520kUN.onSuccessed(downloadInfoLIZLLL);
        } else if (Downloader.getInstance(context).canResume(id)) {
            c1325520kUN.onPause(downloadInfoLIZLLL);
        } else {
            c1325520kUN.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LJ(String str, String str2, String str3) {
        String strLIZ = C554260Lhl.LIZ(str3);
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            final TokenCert tokenCertWith = TokenCert.Companion.with("bpea-videocut_template_new_user");
            ZlinkApi.INSTANCE.tryOpenMarket(AppContextManager.INSTANCE.getApplicationContext(), strLIZ, new OpenMarketCallback() { // from class: com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl$onJumpToMarketAndDownloadVega$1
                @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
                public final void openMarketFail(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
                public final void startActivity(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    AppJumpEntry.checkStartActivityAuth(tokenCertWith, null, new ALambdaS493S0200000_20(context, intent, 63));
                }
            });
            LIZJ(str, str2, str3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            if (r5 == 0) goto L65
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L65
            java.util.Set<java.lang.String> r0 = X.C554260Lhl.LIZ
            if (r6 == 0) goto L63
            int r1 = r6.hashCode()
            r0 = -731943687(0xffffffffd45f6cf9, float:-3.83842386E12)
            if (r1 == r0) goto L58
            r0 = 3836(0xefc, float:5.375E-42)
            if (r1 == r0) goto L4d
            r0 = 1333268606(0x4f78107e, float:4.1618304E9)
            if (r1 != r0) goto L63
            java.lang.String r0 = "video_cut"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = "1775"
        L28:
            com.ss.android.ugc.aweme.feed.detail_page_panel.utils.ZlinkUtils$Companion r1 = com.ss.android.ugc.aweme.feed.detail_page_panel.utils.ZlinkUtils.LIZ
            java.lang.String r0 = ""
            if (r4 != 0) goto L2f
            r4 = r0
        L2f:
            if (r2 != 0) goto L32
            r2 = r0
        L32:
            r1.getClass()
            io.reactivex.Observable r1 = com.ss.android.ugc.aweme.feed.detail_page_panel.utils.ZlinkUtils.Companion.LIZ(r5, r4, r2)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r0 = r1.observeOn(r0)
            r0.subscribe()
            return
        L4d:
            java.lang.String r0 = "xt"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = "2515"
            goto L28
        L58:
            java.lang.String r0 = "dreamina"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L63
            java.lang.String r2 = "581595"
            goto L28
        L63:
            r2 = 0
            goto L28
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl.LIZJ(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e8  */
    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super X.C19815712Ye> r14) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl.LJFF(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(androidx.fragment.app.FragmentActivity r7, java.lang.String r8, java.lang.String r9, java.util.HashMap r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl.LJII(androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String, java.util.HashMap):void");
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final SpannableString LIZ(Context context, String plainText, String privilegeListName, String privilegeListURL, String privacyPolicyName, String privacyPolicyURL, String featureDescName, String featureDescUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(privilegeListName, "privilegeListName");
        Intrinsics.checkNotNullParameter(privilegeListURL, "privilegeListURL");
        Intrinsics.checkNotNullParameter(privacyPolicyName, "privacyPolicyName");
        Intrinsics.checkNotNullParameter(privacyPolicyURL, "privacyPolicyURL");
        Intrinsics.checkNotNullParameter(featureDescName, "featureDescName");
        Intrinsics.checkNotNullParameter(featureDescUrl, "featureDescUrl");
        return VideoCutDetailUtils.LJIILLIIL(context, plainText, privilegeListName, privilegeListURL, privacyPolicyName, privacyPolicyURL, featureDescName, featureDescUrl, null);
    }

    @Override // com.ss.android.ugc.aweme.material.IGeneralVegaService
    public final void LIZLLL(String name, String str, String str2, String str3, String str4, String enterFromReal, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        Object objCreateFailure;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(enterFromReal, "enterFromReal");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", str);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
        }
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("inflow_group_id", str3);
        }
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("inflow_author_id", str4);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_real", enterFromReal);
        if (str5 != null) {
            eventMapBuilderNewBuilder.appendParam("template_id", str5);
        }
        if (str6 != null) {
            eventMapBuilderNewBuilder.appendParam("app_name", str6);
        }
        if (str7 != null) {
            eventMapBuilderNewBuilder.appendParam("pick_app_id", str7);
        }
        if (str8 != null) {
            eventMapBuilderNewBuilder.appendParam("image_anchor_type", str8);
        }
        if (str9 != null) {
            eventMapBuilderNewBuilder.appendParam("image_anchor_extra", str9);
        }
        if (str10 != null) {
            eventMapBuilderNewBuilder.appendParam("image_material_id", str10);
        }
        if (str12 != null) {
            eventMapBuilderNewBuilder.appendParam("is_install", str12);
        }
        if (str13 != null) {
            eventMapBuilderNewBuilder.appendParam("click_area", str13);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (str11 != null && !StringsKt__StringsKt.isBlank(str11)) {
            try {
                objCreateFailure = new JSONObject(str11);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.se.GeneralVegaServiceImpl", "aplex", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!eventMapBuilderNewBuilder.containsKey(next)) {
                            eventMapBuilderNewBuilder.appendParam(next, jSONObject.optString(next, ""));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.se.GeneralVegaServiceImpl", "aplex", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(name, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl", "com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl", "reportAnchorInflowGuideBtnEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
