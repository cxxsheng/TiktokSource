package com.bytedance.gamecenter.base.order;

import X.C0HJ7;
import X.C11NB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.cache.TriggerDownloadRecordCacheImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GlobalDownloadCompleteListener implements DownloadCompletedListener {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(222));

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadMode, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        Intrinsics.checkNotNullParameter(downloadMode, "downloadMode");
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        LIZ(downloadInfo);
    }

    public final void LIZ(DownloadInfo downloadInfo) {
        try {
            ((TriggerDownloadRecordCacheImpl) this.LIZ.getValue()).LIZIZ(LIZIZ(downloadInfo));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.ord.glo21", "clegaid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LIZIZ(DownloadInfo downloadInfo) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = new JSONObject(KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0).getString(C0HJ7.LIZ(downloadInfo.getUrl()), "")).optJSONObject("raw_data");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
            strOptString = jSONObjectOptJSONObject.optString("product_type");
            strOptString2 = jSONObjectOptJSONObject.optString("unified_game_id");
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        if (!Intrinsics.areEqual("live_union", strOptString)) {
            return null;
        }
        return strOptString2;
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        LIZ(downloadInfo);
    }
}
