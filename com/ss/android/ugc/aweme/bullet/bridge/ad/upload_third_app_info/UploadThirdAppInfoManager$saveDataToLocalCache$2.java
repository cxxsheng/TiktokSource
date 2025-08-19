package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import X.C468370IIe;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$saveDataToLocalCache$2", f = "UploadThirdAppInfoManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager$saveDataToLocalCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C468370IIe $dbHelper;
    public final /* synthetic */ int $localRetryTimes;
    public final /* synthetic */ UploadThirdAppInfoRequestBody $requestBody;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$saveDataToLocalCache$2(C468370IIe c468370IIe, int i, UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody, Continuation<? super UploadThirdAppInfoManager$saveDataToLocalCache$2> continuation) {
        super(2, continuation);
        this.$dbHelper = c468370IIe;
        this.$localRetryTimes = i;
        this.$requestBody = uploadThirdAppInfoRequestBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadThirdAppInfoManager$saveDataToLocalCache$2(this.$dbHelper, this.$localRetryTimes, this.$requestBody, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SQLiteDatabase writableDatabase;
        byte[] bArrLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C468370IIe c468370IIe = this.$dbHelper;
            AppInfoDto appInfoDto = new AppInfoDto(this.$localRetryTimes, this.$requestBody);
            c468370IIe.getClass();
            try {
                try {
                    try {
                        bArrLIZJ = C468370IIe.LIZJ(appInfoDto.getData());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.upl1.upl4", "insd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.ad.upl1.upl4", "insd", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    writableDatabase = c468370IIe.getWritableDatabase();
                    if (writableDatabase != null) {
                    }
                }
                if (bArrLIZJ == null) {
                    writableDatabase = c468370IIe.getWritableDatabase();
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", bArrLIZJ);
                    contentValues.put("retry_times", Integer.valueOf(appInfoDto.getLocalRetryTimes()));
                    c468370IIe.getWritableDatabase().insertWithOnConflict("app_info_list", null, contentValues, 0);
                    writableDatabase = c468370IIe.getWritableDatabase();
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    SQLiteDatabase writableDatabase2 = c468370IIe.getWritableDatabase();
                    if (writableDatabase2 != null) {
                        writableDatabase2.close();
                        throw th;
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.ad.upl1.upl4", "insd", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                throw th;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
