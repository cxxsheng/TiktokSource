package com.ss.android.ugc.aweme.dsp.luna;

import X.AbstractC19578111c0;
import X.C12OD;
import X.C12OM;
import X.C12P0;
import X.C12P1;
import X.C12P2;
import X.C19790512Om;
import X.C19791112Os;
import X.InterfaceC19791812Oz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.socialbase.appdownloader.notification.NotificationIconCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaInstallSessionManager;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstallManager;
import com.ss.android.ugc.aweme.settings.LunaDownloadRetryConfigStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LunaAppTaskBuilder extends BaseTaskBuilder {
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final C12OD LJIIL;
    public final AbsDownloadTask LJIILIIL;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder
    public final int LIZ() {
        return this.LJIILIIL.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder
    public final IDownloadListener LIZIZ() {
        return (IDownloadListener) this.LJIIJJI.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaAppTaskBuilder(LunaApkInfo apkInfo, String fileName, Map<Object, InterfaceC19791812Oz> eventListeners, Map<Object, C12OM> progressListeners, String str, boolean z, Map<String, ? extends Object> map) throws JSONException {
        String strLJFF;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strLJIIL;
        String strLJFF2;
        super(apkInfo, fileName, eventListeners, progressListeners, map);
        Intrinsics.checkNotNullParameter(apkInfo, "apkInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(eventListeners, "eventListeners");
        Intrinsics.checkNotNullParameter(progressListeners, "progressListeners");
        this.LJIIIZ = str;
        this.LJIIJ = z;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(462));
        this.LJIIL = new C12OD(this, false, false, apkInfo);
        String str2 = "";
        if (C19790512Om.LIZ().LIZIZ()) {
            NotificationIconCache notificationIconCacheInst = NotificationIconCache.inst();
            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
            Downloader downloader = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext());
            String str3 = apkInfo.b;
            int downloadId = downloader.getDownloadId(str3 == null ? "" : str3, C12P2.LIZ);
            LunaComplianceInfo lunaComplianceInfo = apkInfo.a;
            if (lunaComplianceInfo != null) {
                strLJFF2 = lunaComplianceInfo.LJFF();
            } else {
                strLJFF2 = null;
            }
            notificationIconCacheInst.parseAndCacheIcon(downloadId, strLJFF2);
        }
        LunaApkInfo lunaApkInfo = this.LIZ;
        String str4 = lunaApkInfo.b;
        str4 = str4 == null ? "" : str4;
        List<String> list = lunaApkInfo.c;
        LunaComplianceInfo lunaComplianceInfo2 = lunaApkInfo.a;
        if (lunaComplianceInfo2 != null) {
            strLJFF = lunaComplianceInfo2.LJFF();
        } else {
            strLJFF = null;
        }
        LunaComplianceInfo lunaComplianceInfo3 = this.LIZ.a;
        String strLIZJ = lunaComplianceInfo3 != null ? lunaComplianceInfo3.LIZJ() : null;
        C19791112Os c19791112OsLIZ = C12P1.LIZ();
        String strLIZIZ = c19791112OsLIZ.LIZIZ();
        JsonObject jsonObject = new JsonObject();
        LunaComplianceInfo lunaComplianceInfo4 = this.LIZ.a;
        if (lunaComplianceInfo4 != null && (strLJIIL = lunaComplianceInfo4.LJIIL()) != null) {
            str2 = strLJIIL;
        }
        jsonObject.addProperty("version_code", str2);
        JsonObject jsonObject2 = new JsonObject();
        Map<String, Object> map2 = this.LJ;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"position_cert_id", "cert_id"}).contains(entry.getKey())) {
                    jsonObject2.addProperty(entry.getKey(), entry.getValue().toString());
                } else {
                    jsonObject.addProperty(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        jsonObject2.addProperty("log_extra", FormatExtensionKtKt.toJSONString(jsonObject));
        jsonObject2.addProperty("open_url", this.LJIIIZ);
        if (this.LJIIJ) {
            jsonObject2.addProperty("fake_start_progress", String.valueOf(((Number) FakeProgressHandler.LIZ.getValue()).floatValue()));
        }
        try {
            jSONObject = new JSONObject(strLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.lun7", "inlundowta", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        try {
            jSONObject2 = new JSONObject(c19791112OsLIZ.LJI());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.lun7", "inlundowta", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject2 = new JSONObject();
        }
        jSONObject.put("segment_config", jSONObject2);
        LunaDownloadRetryConfigStruct lunaDownloadRetryConfigStructLIZ = C12P0.LIZ();
        jSONObject.put("retry_strategy", lunaDownloadRetryConfigStructLIZ.LJI.getValue());
        jSONObject.put("retry_schedule", lunaDownloadRetryConfigStructLIZ.LIZLLL());
        jSONObject.put("retry_schedule_config", lunaDownloadRetryConfigStructLIZ.LJII.getValue());
        String str5 = this.LIZ.e;
        String strLIZJ2 = c19791112OsLIZ.LIZJ();
        boolean zLJ = c19791112OsLIZ.LJ();
        int iLJFF = c19791112OsLIZ.LJFF();
        int iLIZ = c19791112OsLIZ.LIZ();
        String str6 = C12P2.LIZ;
        int iLJII = c19791112OsLIZ.LJII();
        AbstractC19578111c0 abstractC19578111c0LIZLLL = AppDownloadServiceDelegate.LJIIL().LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), "bpea-luna_download", str4);
        abstractC19578111c0LIZLLL.LJJJIL = this.LIZIZ;
        abstractC19578111c0LIZLLL.LJFF = str6;
        abstractC19578111c0LIZLLL.LJIIZILJ = "com.luna.music";
        abstractC19578111c0LIZLLL.LJIILJJIL = false;
        abstractC19578111c0LIZLLL.LJJJJLL = this.LJFF;
        abstractC19578111c0LIZLLL.LJJJJ = jSONObject;
        abstractC19578111c0LIZLLL.LJII = FormatExtensionKtKt.toJSONString(jsonObject2);
        abstractC19578111c0LIZLLL.LJJJJI = AppDownloadServiceDelegate.LJIIL().LJII(str4, str6, this.LJI);
        abstractC19578111c0LIZLLL.LJIIJ = iLJFF;
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).lunaSessionInstallPreTimeOpt() && LunaSessionInstallManager.LIZ(false)) {
            abstractC19578111c0LIZLLL.LJJJJLI = true;
            LunaInstallSessionManager lunaInstallSessionManager = LunaInstallSessionManager.a;
            if (lunaInstallSessionManager != null) {
                abstractC19578111c0LIZLLL.LJJI = lunaInstallSessionManager;
            }
        }
        abstractC19578111c0LIZLLL.mainThreadListener(this.LJIIL);
        abstractC19578111c0LIZLLL.monitorScene(str5);
        abstractC19578111c0LIZLLL.mimeType(strLIZJ2);
        abstractC19578111c0LIZLLL.LJIJI = strLJFF;
        abstractC19578111c0LIZLLL.name(strLIZJ);
        abstractC19578111c0LIZLLL.LJIIL = 100;
        abstractC19578111c0LIZLLL.taskPriority(iLJII);
        abstractC19578111c0LIZLLL.LJIJJ = zLJ;
        abstractC19578111c0LIZLLL.LJIILLIIL = true;
        abstractC19578111c0LIZLLL.LIZJ(list);
        abstractC19578111c0LIZLLL.LJJIJIIJIL = iLIZ;
        this.LJIILIIL = abstractC19578111c0LIZLLL;
    }
}
