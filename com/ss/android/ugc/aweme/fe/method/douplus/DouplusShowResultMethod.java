package com.ss.android.ugc.aweme.fe.method.douplus;

import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.live.hostbusiness.ILiveDouPlusApi;
import com.ss.android.ugc.aweme.live.model.DouPlusOrderStatusResponse;
import com.ss.android.ugc.aweme.live.model.DouPlusTorchOrderStatusResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3200100_39;
import kotlin.jvm.internal.ALambdaS0S3300100_39;
import kotlin.jvm.internal.ALambdaS25S0300100_39;
import kotlin.jvm.internal.ALambdaS46S0200100_39;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DouplusShowResultMethod extends BaseCommonJavaMethod {
    public ILiveDouPlusApi a;
    public DmtLoadingDialog b;
    public boolean c;
    public boolean g;
    public JSONObject j;
    public String d = "";
    public String e = "";
    public String f = "";
    public String h = "";
    public String i = "";

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJIIIIZZ() {
        DmtLoadingDialog dmtLoadingDialog = this.b;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
            DmtLoadingDialog dmtLoadingDialog2 = this.b;
            if (dmtLoadingDialog2 != null) {
                dmtLoadingDialog2.isShowing();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[Catch: Exception -> 0x008a, TryCatch #1 {Exception -> 0x008a, blocks: (B:13:0x003d, B:16:0x0049, B:19:0x0052, B:21:0x0056, B:24:0x005f, B:26:0x0063, B:29:0x006a, B:31:0x006e, B:33:0x0074, B:34:0x0077, B:36:0x007d, B:37:0x0080, B:39:0x0086), top: B:75:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0121 A[PHI: r19
      0x0121: PHI (r19v4 java.lang.String) = (r19v0 java.lang.String), (r19v5 java.lang.String) binds: [B:63:0x011f, B:61:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144 A[PHI: r19
      0x0144: PHI (r19v1 java.lang.String) = (r19v0 java.lang.String), (r19v4 java.lang.String) binds: [B:63:0x011f, B:65:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r24, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r25) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
    }

    public final void LJIIJ(int i, long j, JSONObject jSONObject) {
        long j2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        if (this.a == null) {
            this.a = (ILiveDouPlusApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveDouPlusApi.class);
        }
        ILiveDouPlusApi iLiveDouPlusApi = this.a;
        if (iLiveDouPlusApi != null) {
            Observable<DouPlusTorchOrderStatusResponse> observableObserveOn = iLiveDouPlusApi.queryTorchOrderStatus(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            if (intRef.element == 0) {
                j2 = 0;
            } else {
                j2 = 1500;
            }
            observableObserveOn.delaySubscription(j2, TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS46S0200100_39(this, j, jSONObject, 2), 128), new AConsumerS126S0100000_39((Function1) new ALambdaS25S0300100_39(intRef, this, j, jSONObject, 2), 128));
        }
    }

    public final void LJIIJJI(JSONObject jSONObject, long j, boolean z) {
        int i;
        try {
            jSONObject.put("item_id", j);
            if (this.c) {
                jSONObject.put("page_type", "newlive");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.dou1.dou7", "senordchl", "java/lang/Exception", ProfileManager.VERSION);
            if (z) {
            }
        }
        if (!z) {
            JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            jSONObject2.put("error_status", "30001");
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, this.d);
            }
            jSONObject.put("value", jSONObject2);
            i = 0;
            TerminalMonitor.monitorStatusRate("dou_order_pay_live", i, jSONObject);
        }
        i = 1;
        TerminalMonitor.monitorStatusRate("dou_order_pay_live", i, jSONObject);
    }

    public final void LJIIIZ(int i, long j, String str, String str2, String str3, JSONObject jSONObject) {
        long j2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        if (this.a == null) {
            this.a = (ILiveDouPlusApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveDouPlusApi.class);
        }
        ILiveDouPlusApi iLiveDouPlusApi = this.a;
        if (iLiveDouPlusApi != null) {
            Observable<DouPlusOrderStatusResponse> observableObserveOn = iLiveDouPlusApi.queryOrderStatus(j, str, str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            if (intRef.element == 0) {
                j2 = 0;
            } else {
                j2 = 1500;
            }
            observableObserveOn.delaySubscription(j2, TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS0S3200100_39(this, jSONObject, str, str2, str3, j, 1), 128), new AConsumerS126S0100000_39((Function1) new ALambdaS0S3300100_39(intRef, jSONObject, str, str2, str3, this, j, 1), 128));
        }
    }
}
