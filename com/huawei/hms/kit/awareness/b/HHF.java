package com.huawei.hms.kit.awareness.b;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.kit.awareness.a;
import com.huawei.hms.kit.awareness.b.HHF;
import com.huawei.hms.kit.awareness.b.a.b;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessOutBean;
import com.huawei.hms.kit.awareness.quickapp.SubAppInfo;
import com.huawei.hms.support.common.ActivityMgr;
import com.huawei.hms.utils.UIUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HHF implements AvailableAdapter.AvailableCallBack {
    public static volatile HHF c;
    public HHC d;
    public final Context e;
    public volatile Intent g;
    public volatile com.huawei.hms.kit.awareness.a h;
    public b.a i = b.a.a();
    public b.a j = b.a.a();
    public volatile int k = 0;
    public volatile boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public int f8186m = 0;
    public final ServiceConnection f = new ServiceConnection() { // from class: com.huawei.hms.kit.awareness.b.HHF.1
        public AsyncContext _async_context;

        public void com_huawei_hms_kit_awareness_b_HHF$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HHF.this.h = a.AbstractBinderC0153a.a(iBinder);
            HHF.this.i.b();
            com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", "AwarenessService Connect Success.", new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_huawei_hms_kit_awareness_b_HHF$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            HHF.this.b();
            HHF.this.c();
            com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", "AwarenessService Connect Failed.", new Object[0]);
        }
    };

    public HHF(Context context) {
        this.d = new HHC(context);
        this.e = context.getApplicationContext();
    }

    public static HHF a(Context context) {
        if (c == null) {
            synchronized (HHF.class) {
                if (c == null) {
                    c = new HHF(context);
                }
            }
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AwarenessOutBean awarenessOutBean) throws IntentSender.SendIntentException {
        b.a aVar;
        this.k = awarenessOutBean.getCode();
        int code = awarenessOutBean.getCode();
        if (code == 0) {
            this.d.a();
            Intent intent = awarenessOutBean.getIntent();
            if (intent == null || !a(intent)) {
                return;
            } else {
                aVar = this.j;
            }
        } else {
            if (code == 1212) {
                this.j.b();
                this.i.b();
                b();
                boolean zA = a(awarenessOutBean.getParcelable());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showDialog: ");
                sb.append(zA);
                com.huawei.hms.kit.awareness.b.a.c.a("AwarenessConnection", StringBuilderCache.release(sb), new Object[0]);
                return;
            }
            if (code == 907135003) {
                this.j.b();
                this.i.b();
                PendingIntent pendingIntent = awarenessOutBean.getPendingIntent();
                if (pendingIntent != null) {
                    a(pendingIntent);
                    return;
                } else {
                    b(this.e);
                    return;
                }
            }
            this.j.b();
            aVar = this.i;
        }
        aVar.b();
    }

    public static /* synthetic */ void a(Exception exc) {
        com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "Connect to Core Error.", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2 */
    private boolean a(PendingIntent pendingIntent) throws IntentSender.SendIntentException {
        int i = 0;
        if (!this.l) {
            return false;
        }
        if (UIUtil.isBackground(this.e)) {
            com.huawei.hms.kit.awareness.b.a.c.a("AwarenessConnection", "is background, do not show Dialog", new Object[0]);
            return false;
        }
        Activity activityA = HHB.a();
        if (activityA == null) {
            return false;
        }
        try {
            activityA.startIntentSenderForResult(pendingIntent.getIntentSender(), 0, null, 0, 0, 0);
            i = 1;
            return true;
        } catch (IntentSender.SendIntentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwarenessKit apk showDialog error: ");
            sb.append(e.getMessage());
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", StringBuilderCache.release(sb), new Object[i]);
            return i;
        }
    }

    private boolean a(Intent intent) throws JSONException {
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", "bindService: get intent from core successfully", new Object[0]);
        String strE = e();
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(strE)) {
            return false;
        }
        this.g = intent;
        this.g.putExtra("com.huawei.hms.kit.awareness.cfgStatus", strE);
        Intent intent2 = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.e.getPackageName());
        sb.append(Binder.getCallingUid());
        intent2.setType(StringBuilderCache.release(sb));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.e, this.g, this.f, 1);
            return true;
        } catch (SecurityException unused) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "bind AwarenessService failed!", new Object[0]);
            this.f8186m++;
            return false;
        }
    }

    private boolean a(Parcelable parcelable) {
        if (!this.l) {
            return false;
        }
        if (parcelable instanceof Intent) {
            return b((Intent) parcelable);
        }
        if (parcelable instanceof PendingIntent) {
            return a((PendingIntent) parcelable);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.g = null;
        this.h = null;
    }

    private void b(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set current api level : ");
        sb.append(i);
        sb.append(" last success api level: ");
        sb.append(this.d.b());
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", StringBuilderCache.release(sb), new Object[0]);
        if (i > this.d.b()) {
            if (this.h != null) {
                try {
                    this.e.unbindService(this.f);
                    com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", "setApiLevel, Unbind service success", new Object[0]);
                } catch (IllegalArgumentException unused) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "setApiLevel, unbindService IllegalArgumentException!", new Object[0]);
                }
            }
            c();
            b();
        }
        this.d.a(i);
    }

    private void b(Context context) {
        AvailableAdapter availableAdapter;
        int iIsHuaweiMobileServicesAvailable;
        if (this.l && (iIsHuaweiMobileServicesAvailable = (availableAdapter = new AvailableAdapter(context.getResources().getInteger(R.integer.__res_0x7f0b0009))).isHuaweiMobileServicesAvailable(context)) != 0 && availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
            Activity currentActivity = ActivityMgr.INST.getCurrentActivity();
            if (currentActivity != null) {
                availableAdapter.startResolution(currentActivity, this);
                return;
            }
            Activity activityA = HHB.a();
            if (activityA == null || activityA.isDestroyed()) {
                return;
            }
            availableAdapter.startResolution(activityA, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    private boolean b(Intent intent) {
        Activity activityA = HHB.a();
        int i = 0;
        if (activityA == null) {
            return false;
        }
        try {
            AppJumpProxy.startActivityForResult(activityA, intent, 0, TokenCert.with("bpea-auto_create_com_huawei_hms_kit_awareness_b_HHF_b_android_app_Activity_startActivityForResult"));
            i = 1;
            return true;
        } catch (ActivityNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwarenessKit apk showDialog error: ");
            sb.append(e.getMessage());
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", StringBuilderCache.release(sb), new Object[i]);
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.i = b.a.a();
        this.j = b.a.a();
    }

    private void d() {
        Task<AwarenessOutBean> taskC = this.d.c();
        taskC.addOnSuccessListener(new OnSuccessListener() { // from class: X.0Hlz
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) throws IntentSender.SendIntentException {
                this.LIZ.a((AwarenessOutBean) obj);
            }
        });
        taskC.addOnFailureListener(new OnFailureListener() { // from class: X.0Hm0
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HHF.a(exc);
            }
        });
    }

    private String e() throws JSONException {
        JSONObject jSONObjectB = HHA.a().b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            int callingUid = Binder.getCallingUid();
            String nameForUid = this.e.getPackageManager().getNameForUid(callingUid);
            String string = JSONObjectProtectorUtils.getString(jSONObjectB, "packageName");
            if (!com.huawei.hms.kit.awareness.barrier.internal.f.c.a(nameForUid) && nameForUid.equals(string)) {
                jSONObjectB.put("uid", callingUid);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectB);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pkg name from agcFile is not equals pkg name from PackageManager: ");
            sb.append(string);
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", StringBuilderCache.release(sb), new Object[0]);
            return null;
        } catch (JSONException unused) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "set uid failed ", new Object[0]);
            return null;
        }
    }

    public com.huawei.hms.kit.awareness.a a() {
        return this.h;
    }

    public final void a(int i) {
        synchronized (this) {
            b(i);
            if (this.g == null || this.h == null) {
                if (this.f8186m >= 3) {
                    throw new HHG(10001, "failed time of binding service is more than three.");
                }
                d();
                if (!this.j.a(5000L)) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "Waiting intent timeout!", new Object[0]);
                    throw new HHG(10003, "Wait Intent.");
                }
                if (!this.i.a(5000L)) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "Binding service timeout!", new Object[0]);
                    throw new HHG(10003, "Bind Service.");
                }
                if (this.k == 0) {
                    return;
                }
                c();
                throw new HHJ(this.k);
            }
        }
    }

    public void a(SubAppInfo subAppInfo) throws JSONException {
        try {
            HHC hhc = new HHC(this.e);
            this.d = hhc;
            hhc.setSubAppId(subAppInfo.getSubAppId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sub appId : ");
            sb.append(subAppInfo.getSubAppId());
            sb.append("sub URL: ");
            sb.append(subAppInfo.getUrls());
            sb.append("sub pkg : ");
            sb.append(subAppInfo.getSubAppId());
            com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", StringBuilderCache.release(sb), new Object[0]);
            AwarenessInBean awarenessInBean = new AwarenessInBean();
            awarenessInBean.setInBeanJsonString(subAppInfo);
            this.d.a(awarenessInBean);
        } catch (ApiException unused) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessConnection", "set Awareness API failed", new Object[0]);
        }
    }

    public void a(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableUpdateWindow: ");
        sb.append(z);
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", StringBuilderCache.release(sb), new Object[0]);
        this.l = z;
    }

    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
    public void onComplete(int i) {
        b();
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessConnection", "Update HWID Complete", new Object[0]);
    }
}
