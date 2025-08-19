package com.ss.android.ugc.aweme.commercialize.service;

import X.AnonymousClass0844;
import X.C1544500qBZ;
import X.C19A7;
import Y.ACallableS17S1100000_27;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.track.IAdTrackUtilsService;
import com.ss.android.ugc.aweme.commercialize.track.RawURLGetter;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class AdTrackUtilsServiceImpl implements IAdTrackUtilsService {
    public static volatile AdTrackUtilsServiceImpl LIZ;

    public static AdTrackUtilsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdTrackUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdTrackUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackUtilsService
    public final void LIZ(C19A7 c19a7, UrlModel urlModel) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (urlModel != null && !CollectionUtils.isEmpty(urlModel.getUrlList())) {
            for (String strReplace : urlModel.getUrlList()) {
                if (!TextUtils.isEmpty(strReplace)) {
                    try {
                        String deviceId = C1544500qBZ.LIZLLL.getDeviceId();
                        if (!TextUtils.isEmpty(deviceId) && strReplace.contains("__IMEI__")) {
                            strReplace = strReplace.replace("__IMEI__", deviceId);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.adt", "repimeip", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                arrayList.add(strReplace);
            }
        }
        if (!CollectionUtils.isEmpty(arrayList)) {
            String strLIZ = RawURLGetter.LIZ();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strReplace2 = (String) it.next();
                if (!TextUtils.isEmpty(strReplace2)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strReplace2)) {
                        try {
                            if (strReplace2.contains("{TS}") || strReplace2.contains("__TS__")) {
                                strReplace2 = strReplace2.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
                            }
                            if (!TextUtils.isEmpty(C1544500qBZ.LIZLLL.getDeviceId()) && (strReplace2.contains("{UA}") || strReplace2.contains("__UA__"))) {
                                strReplace2 = strReplace2.replace("{UA}", strLIZ).replace("__UA__", strLIZ);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.tr.adt", "repcomp", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    String url = StringUtils.handleAdClickTrackUrl(strReplace2);
                    Uri uri = Uri.parse(url);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("track_url", url);
                        jSONObject.put("scheme", uri.getScheme());
                        jSONObject.put("host", uri.getHost());
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                        jSONObject.put("ref", "native");
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.tr.adt", "inv1sintraur", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    AnonymousClass0844 anonymousClass0844 = new AnonymousClass0844(c19a7, url, jCurrentTimeMillis, jSONObject);
                    Lazy lazy = RawURLGetter.LIZ;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Task.call(new ACallableS17S1100000_27(anonymousClass0844, url, 2), ThreadPoolHelper.getIOExecutor());
                }
            }
        }
    }
}
