package com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI;

import X.C878680YSh;
import X.C951600alH;
import X.InterfaceC951640alL;
import Y.ACallableS409S0100000_22;
import Y.ACallableS56S0300000_22;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class SmartWordsServiceImpl implements InterfaceC951640alL {
    public Long LIZ;

    @Override // X.InterfaceC951640alL
    public final void LIZ() {
        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).removeApplogRunEventCallback("search_ad_feed_search_bar");
    }

    @Override // X.InterfaceC951640alL
    public final void LIZJ(AwemeRawAd awemeRawAd) {
        this.LIZ = null;
        if (awemeRawAd == null) {
            return;
        }
        Task.callInBackground(new ACallableS409S0100000_22(awemeRawAd, 6));
    }

    @Override // X.InterfaceC951640alL
    public final void LIZLLL(final AwemeRawAd awemeRawAd) {
        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerApplogRunEventCallback("search_ad_feed_search_bar", new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI.SmartWordsServiceImpl$registRunEvent$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String summary;
                JSONObject params;
                String name;
                String version;
                String string;
                String summary2;
                JSONObject params2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on appLog run event, success: ");
                sb.append(z);
                sb.append(", error ");
                JSONObject jSONObject = null;
                if (pTYError != null) {
                    summary = pTYError.getSummary();
                } else {
                    summary = null;
                }
                sb.append(summary);
                sb.append(", output ");
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                sb.append(params);
                sb.append(", packageInfo: ");
                if (pTYPackageInfo != null) {
                    name = pTYPackageInfo.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append('-');
                if (pTYPackageInfo != null) {
                    version = pTYPackageInfo.getVersion();
                } else {
                    version = null;
                }
                sb.append(version);
                StringBuilderCache.release(sb);
                if (!z) {
                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                    if (pTYError != null) {
                        string = Integer.valueOf(pTYError.getCode()).toString();
                        summary2 = pTYError.getSummary();
                    } else {
                        string = null;
                        summary2 = null;
                    }
                    if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                        if (pTYPackageInfo != null) {
                            try {
                                params2.put("name", pTYPackageInfo.getName());
                                Result.m1866constructorimpl(params2.put("version", pTYPackageInfo.getVersion()));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.bo.cli6.SmartWordsServiceImpl$registRunEvent$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        jSONObject = params2;
                    }
                    C878680YSh.LIZ(awemeRawAd2, "run_package_fail", string, summary2, jSONObject);
                }
            }
        });
    }

    @Override // X.InterfaceC951640alL
    public final void LIZIZ(AwemeRawAd awemeRawAd, C951600alH callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (awemeRawAd == null) {
            return;
        }
        Task.callInBackground(new ACallableS56S0300000_22(this, awemeRawAd, callback, 1));
    }
}
