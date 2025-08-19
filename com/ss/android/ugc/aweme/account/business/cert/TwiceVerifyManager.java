package com.ss.android.ugc.aweme.account.business.cert;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.ITwiceVerifyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class TwiceVerifyManager implements ITwiceVerifyService {
    public static volatile TwiceVerifyManager LIZ;

    public static TwiceVerifyManager LIZJ() {
        if (LIZ == null) {
            synchronized (TwiceVerifyManager.class) {
                if (LIZ == null) {
                    LIZ = new TwiceVerifyManager();
                }
            }
        }
        return LIZ;
    }

    public static ITwiceVerifyService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITwiceVerifyService.class, false);
        if (serviceFromMap != null) {
            return (ITwiceVerifyService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.ITwiceVerifyService
    public final boolean LIZ(Activity activity, Exception exc, final SingleObserver<String> singleObserver) throws Throwable {
        ApiServerException apiServerException;
        if (activity != null && exc != null) {
            if (exc instanceof ApiServerException) {
                apiServerException = (ApiServerException) exc;
            } else if (exc.getCause() instanceof ApiServerException) {
                apiServerException = (ApiServerException) exc.getCause();
            } else {
                return false;
            }
            if (apiServerException != null && apiServerException.getErrorCode() == 3299) {
                try {
                    String strOptString = new JSONObject(apiServerException.convertResponseToString()).optString("second_verify_type");
                    if (!TextUtils.isEmpty(strOptString)) {
                        AwemeTwiceVerifyManager.LIZ.LIZIZ(activity, strOptString, "social").subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<String>() { // from class: X.0VpM
                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable th) {
                                SingleObserver singleObserver2 = singleObserver;
                                if (singleObserver2 != null) {
                                    singleObserver2.onError(th);
                                }
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable disposable) {
                                SingleObserver singleObserver2 = singleObserver;
                                if (singleObserver2 != null) {
                                    singleObserver2.onSubscribe(disposable);
                                }
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(String str) {
                                String str2 = str;
                                if (singleObserver != null) {
                                    if (TextUtils.equals(str2, "success")) {
                                        singleObserver.onSuccess(str2);
                                    } else {
                                        singleObserver.onError(new Throwable());
                                    }
                                }
                            }
                        });
                        return true;
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.cer.twi3", "trhtwi1ver", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
