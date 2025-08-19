package com.ss.android.ugc.aweme.music.model;

import X.AbstractC1338900kpx;
import X.C0G80;
import X.C1008460cEz;
import X.C1338880kpv;
import X.C1338970kq4;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.api.MusicDetailApiCacheHelper;
import com.ss.android.ugc.aweme.music.model.MusicDetailModel;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class MusicDetailModel extends C0G80<MusicDetail> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return objArr != null;
    }

    @Override // X.C0G80
    public final boolean sendRequest(final Object... objArr) throws JSONException {
        String str;
        if (!super.sendRequest(objArr)) {
            return false;
        }
        if (objArr.length > 0) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                str = (String) obj;
            } else if (obj instanceof C1338880kpv) {
                str = ((AbstractC1338900kpx) obj).LJFF;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    String stackTraceString = Log.getStackTraceString(new Throwable());
                    if (stackTraceString.length() > 1024) {
                        stackTraceString = stackTraceString.substring(0, 1024);
                    }
                    jSONObject.put("error_stack", stackTraceString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.mo.mus98", "momuidemp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                IMusicExternalServiceKt.LIZ().LJIIJ().monitorCommonLog("music_id_empty", "", jSONObject);
            }
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0km7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return MusicDetailModel.LJIIJJI(objArr);
            }
        }, 0);
        return true;
    }

    public static MusicDetail LJIIJJI(Object... objArr) throws ExecutionException, InterruptedException {
        String strTrim;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof C1338880kpv) {
                C1338880kpv c1338880kpv = (C1338880kpv) obj;
                String str = c1338880kpv.LJFF;
                MusicDetail musicDetail = MusicDetailApi.LIZ().queryMusicWithSceneAndPolicy(c1338880kpv.LJ(), MusicDetailApiCacheHelper.LIZIZ(str)).get();
                MusicDetailApiCacheHelper.LIZJ(str);
                MusicPageReqUtils.LIZLLL(musicDetail, c1338880kpv);
                return musicDetail;
            }
        }
        if (objArr.length > 2 && ((Integer) objArr[2]).intValue() == 1) {
            return MusicDetailApi.LIZ().queryPartnerMusicWithPolicy((String) objArr[0], (String) objArr[1], MusicDetailApiCacheHelper.LIZIZ.getValue(), MusicDetailApiCacheHelper.LIZ()).get();
        }
        if (objArr.length >= 4) {
            C1338880kpv c1338880kpv2 = new C1338880kpv();
            c1338880kpv2.LJFF((String) objArr[0]);
            Integer numValueOf = Integer.valueOf(((Integer) objArr[1]).intValue());
            C1338970kq4 c1338970kq4 = c1338880kpv2.LJIILIIL;
            KProperty<?>[] kPropertyArr = C1338880kpv.LJIL;
            c1338970kq4.LIZJ(c1338880kpv2, kPropertyArr[1], numValueOf);
            c1338880kpv2.LJIIL.LIZJ(c1338880kpv2, kPropertyArr[0], Integer.valueOf(((Integer) objArr[3]).intValue()));
            String str2 = c1338880kpv2.LJFF;
            MusicDetail musicDetail2 = MusicDetailApi.LIZ().queryMusicWithSceneAndPolicy(c1338880kpv2.LJ(), MusicDetailApiCacheHelper.LIZIZ(str2)).get();
            MusicDetailApiCacheHelper.LIZJ(str2);
            return musicDetail2;
        }
        String str3 = (String) objArr[0];
        int iIntValue = ((Integer) objArr[1]).intValue();
        MusicDetailApi.DetailApi detailApiLIZ = MusicDetailApi.LIZ();
        if (str3 == null) {
            strTrim = str3;
        } else {
            strTrim = str3.trim();
        }
        MusicDetail musicDetail3 = detailApiLIZ.queryMusicWithPolicy(strTrim, iIntValue, MusicDetailApiCacheHelper.LIZIZ(str3), MusicDetailApiCacheHelper.LIZ(), 1).get();
        MusicDetailApiCacheHelper.LIZJ(str3);
        return musicDetail3;
    }
}
