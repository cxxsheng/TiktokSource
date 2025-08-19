package com.ss.android.ugc.aweme.bullet.bridge.douplus;

import X.AbstractC1506330pC0;
import X.C1033090csi;
import X.InterfaceC1549190qJ8;
import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.hostbusiness.ILiveDouPlusApi;
import com.ss.android.ugc.aweme.live.model.DouPlusOrderStatusResponse;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DouplusShowResultMethod extends AbstractC1506330pC0 {
    public ILiveDouPlusApi a;
    public DmtLoadingDialog b;
    public boolean c;
    public String d;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "dpShowResult";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LIZIZ() {
        DmtLoadingDialog dmtLoadingDialog = this.b;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
            DmtLoadingDialog dmtLoadingDialog2 = this.b;
            if (dmtLoadingDialog2 != null) {
                dmtLoadingDialog2.isShowing();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouplusShowResultMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.d = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r21, X.InterfaceC537170KvI r22) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r20 = this;
            java.lang.String r10 = "entrance_type"
            java.lang.String r8 = "coupon_id"
            java.lang.String r7 = "room_id"
            java.lang.String r6 = "channel_id"
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "h"
            java.lang.String r2 = "c.s.a.u.aw.bul.br.dou1.dou7"
            java.lang.String r18 = "0"
            java.lang.String r0 = "params"
            r9 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "iReturn"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "item_id"
            java.lang.String r0 = r9.optString(r0)     // Catch: java.lang.Exception -> L2f
            if (r0 != 0) goto L2a
            r0 = r18
        L2a:
            long r14 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L2f
            goto L35
        L2f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            r14 = 0
        L35:
            java.lang.String r0 = "task_id"
            java.lang.String r16 = r9.optString(r0)
            if (r16 != 0) goto L3f
            r16 = r18
        L3f:
            java.lang.String r0 = "order_id"
            java.lang.String r17 = r9.optString(r0)
            if (r17 != 0) goto L49
            r17 = r18
        L49:
            java.lang.String r0 = "seq_id"
            java.lang.String r0 = r9.optString(r0)
            if (r0 == 0) goto L53
            r18 = r0
        L53:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r12 = r20
            java.lang.String r0 = "page_type"
            java.lang.String r11 = r9.optString(r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = "newlive"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)     // Catch: java.lang.Exception -> L9b
            r12.c = r0     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "error_message"
            java.lang.String r0 = r9.optString(r0)     // Catch: java.lang.Exception -> L9b
            if (r0 != 0) goto L72
            java.lang.String r0 = ""
        L72:
            r12.d = r0     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = r9.optString(r6)     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L7d
            r1.put(r6, r0)     // Catch: java.lang.Exception -> L9b
        L7d:
            java.lang.String r0 = r9.optString(r7)     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L86
            r1.put(r7, r0)     // Catch: java.lang.Exception -> L9b
        L86:
            java.lang.String r0 = r9.optString(r8)     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L8f
            r1.put(r8, r0)     // Catch: java.lang.Exception -> L9b
        L8f:
            java.lang.String r0 = r9.optString(r10)     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L9f
            r1.put(r10, r0)     // Catch: java.lang.Exception -> L9b
            goto L9f
        L99:
            r0 = move-exception
            goto L9c
        L9b:
            r0 = move-exception
        L9c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        L9f:
            android.content.Context r3 = r12.getContext()
            if (r3 == 0) goto Lbb
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r2.<init>(r0)
            java.lang.String r0 = "DouplusShowResultMethod_showLoadingDialog"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r0)
            X.12gZ r0 = new X.12gZ
            r0.<init>()
            r2.post(r0)
        Lbb:
            r13 = 0
            r19 = r1
            r12.LIZJ(r13, r14, r16, r17, r18, r19)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r3.<init>(r0)
            java.lang.String r0 = "DouplusShowResultMethod_handle"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r0)
            X.12ga r2 = new X.12ga
            r2.<init>()
            r0 = 6000(0x1770, double:2.9644E-320)
            r3.postDelayed(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.douplus.DouplusShowResultMethod.handle(org.json.JSONObject, X.0KvI):void");
    }

    public final void LIZLLL(boolean z, long j, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            jSONObject.put("item_id", j);
            jSONObject.put("task_id", str);
            jSONObject.put("order_id", str2);
            jSONObject.put("seq_id", str3);
            if (this.c) {
                jSONObject.put("page_type", "newlive");
            }
            if (!z) {
                JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("error_status", "30001");
                if (!TextUtils.isEmpty(this.d)) {
                    jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, this.d);
                }
                jSONObject.put("value", jSONObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.dou1.dou7", "senordchl", "java/lang/Exception", ProfileManager.VERSION);
        }
        TerminalMonitor.monitorStatusRate("dou_order_pay_live", z ? 1 : 0, jSONObject);
    }

    public final void LIZJ(int i, long j, String str, String str2, String str3, JSONObject jSONObject) {
        long j2;
        String strLJJIL;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        if (this.a == null) {
            IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
            if (interfaceC1549190qJ8LIZ != null) {
                strLJJIL = interfaceC1549190qJ8LIZ.LJJIL();
            } else {
                strLJJIL = null;
            }
            this.a = (ILiveDouPlusApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(strLJJIL).create(ILiveDouPlusApi.class);
        }
        ILiveDouPlusApi iLiveDouPlusApi = this.a;
        if (iLiveDouPlusApi != null) {
            Observable<DouPlusOrderStatusResponse> observableObserveOn = iLiveDouPlusApi.queryOrderStatus(j, str, str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            if (intRef.element == 0) {
                j2 = 0;
            } else {
                j2 = 1500;
            }
            observableObserveOn.delaySubscription(j2, TimeUnit.MILLISECONDS).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS0S3200100_39(this, j, str, str2, str3, jSONObject, 0), 123), new AConsumerS126S0100000_39((Function1) new ALambdaS0S3300100_39(intRef, this, j, str, str2, str3, jSONObject, 0), 123));
        }
    }
}
