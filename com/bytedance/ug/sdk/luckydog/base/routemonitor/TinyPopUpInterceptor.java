package com.bytedance.ug.sdk.luckydog.base.routemonitor;

import X.AnonymousClass1515;
import X.C1146870fqE;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.google.gson.Gson;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class TinyPopUpInterceptor implements LuckyRouteInterceptor {
    public static final TinyPopUpInterceptor INSTANCE = new TinyPopUpInterceptor();

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 1;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return false;
    }

    private final IDialogRequest createDialogRequestBySchema(String str) throws JSONException {
        IDialogRequest iDialogRequestCreateDialogRequest = AnonymousClass1515.LIZJ().createDialogRequest(createPopupModelBySchema(str));
        Intrinsics.checkExpressionValueIsNotNull(iDialogRequestCreateDialogRequest, "DependManager.getLuckyDo…DialogRequest(popupModel)");
        return iDialogRequestCreateDialogRequest;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) throws JSONException {
        String url;
        if (luckyRouteRequest == null || (url = luckyRouteRequest.getUrl()) == null) {
            url = "";
        }
        boolean zIsTinyPopUpSchema = isTinyPopUpSchema(url);
        if (zIsTinyPopUpSchema) {
            if (!dialogEnQueue(url)) {
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                IDialogRequest iDialogRequestCreateDialogRequestBySchema = createDialogRequestBySchema(url);
                ILuckyDogDialogConfig iLuckyDogDialogConfig = luckyDogSDKConfigManager.LIZ;
                if (iLuckyDogDialogConfig != null) {
                    iLuckyDogDialogConfig.showDialog(iDialogRequestCreateDialogRequestBySchema);
                }
            } else {
                ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ();
                if (iLuckyDogWindowConfigLIZJ != null) {
                    iLuckyDogWindowConfigLIZJ.dialogEnqueueShow(createPopupModelBySchema(url));
                    return zIsTinyPopUpSchema;
                }
            }
        }
        return zIsTinyPopUpSchema;
    }

    private final boolean dialogEnQueue(String str) {
        Object objCreateFailure;
        String queryParameter;
        Object obj = null;
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("use_queue_args");
            } else {
                queryParameter = null;
            }
            objCreateFailure = new JSONObject(queryParameter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.rou1.tin", "dienqu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null || jSONObject.optInt("dialog_enqueue", 0) != 1) {
            return false;
        }
        return true;
    }

    private final boolean isTinyPopUpSchema(String str) {
        Object objCreateFailure;
        Uri uri = Uri.parse(str);
        if (uri != null && !uri.isHierarchical()) {
            return false;
        }
        String queryParameter = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("use_queue_args");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            objCreateFailure = new JSONObject(queryParameter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.rou1.tin", "istin2pop1upsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
            return false;
        }
        return true;
    }

    private final PopupModel createPopupModelBySchema(String str) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        Uri uriBuild;
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strOptString;
        String queryParameter;
        Uri uri = Uri.parse(str);
        Object obj = null;
        try {
            if (uri != null) {
                queryParameter = uri.getQueryParameter("use_queue_args");
            } else {
                queryParameter = null;
            }
            objCreateFailure = new JSONObject(queryParameter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.rou1.tin", "cpopmodbsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if ((jSONObject == null || !jSONObject.has("ts_show_ms")) && (jSONObject == null || !jSONObject.has("ts_expire_ms"))) {
            TimeManager timeManagerInst = TimeManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
            long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
            LuckyDogALog.i("TinyPopUpInterceptor", "currentTime: " + currentTimeStamp);
            if (currentTimeStamp > 0) {
                LuckyDogALog.i("TinyPopUpInterceptor", "过期时间+10秒");
                if (jSONObject != null) {
                    jSONObject.put("ts_expire_ms", currentTimeStamp + 10000);
                }
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        Uri.Builder builderBuildUpon = removeQueryParameterSafely(uri, "use_queue_args").buildUpon();
        String str2 = "";
        if (jSONObject != null && (strOptString = jSONObject.optString("first_frame_data", "")) != null && strOptString.length() != 0 && builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("first_frame_data", strOptString);
        }
        try {
            Gson gson = new Gson();
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            objCreateFailure2 = (PopupModel) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, PopupModel.class);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ba.rou1.tin", "cpopmodbsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        PopupModel popupModel = (PopupModel) obj;
        if (popupModel == null) {
            popupModel = new PopupModel();
        }
        if (builderBuildUpon != null && (uriBuild = builderBuildUpon.build()) != null && (string = uriBuild.toString()) != null) {
            str2 = string;
        }
        popupModel.setLynxSchema(str2);
        popupModel.setPopupType(3);
        popupModel.setTinyEnqueue(dialogEnQueue(str));
        popupModel.setIsTiny(isTinyPopUpSchema(str));
        return popupModel;
    }

    private final Uri removeQueryParameterSafely(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkExpressionValueIsNotNull(builderClearQuery, "this.buildUpon().clearQuery()");
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, str)) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str2, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "builder.build()");
        return uriBuild;
    }
}
