package com.huawei.hms.kit.awareness.b;

import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.kit.awareness.BarrierClient;
import com.huawei.hms.kit.awareness.CaptureClient;
import com.huawei.hms.kit.awareness.DonateClient;
import com.huawei.hms.kit.awareness.a.a.r;
import com.huawei.hms.kit.awareness.a.a.s;
import com.huawei.hms.kit.awareness.a.a.t;
import com.huawei.hms.kit.awareness.a.a.u;
import com.huawei.hms.kit.awareness.b.c;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryRequest;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryResponse;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.barrier.internal.f;
import com.huawei.hms.kit.awareness.capture.AmbientLightResponse;
import com.huawei.hms.kit.awareness.capture.ApplicationStatusResponse;
import com.huawei.hms.kit.awareness.capture.BeaconStatusResponse;
import com.huawei.hms.kit.awareness.capture.BehaviorResponse;
import com.huawei.hms.kit.awareness.capture.BluetoothStatusResponse;
import com.huawei.hms.kit.awareness.capture.CapabilityResponse;
import com.huawei.hms.kit.awareness.capture.DarkModeStatusResponse;
import com.huawei.hms.kit.awareness.capture.HeadsetStatusResponse;
import com.huawei.hms.kit.awareness.capture.LocationResponse;
import com.huawei.hms.kit.awareness.capture.ScreenStatusResponse;
import com.huawei.hms.kit.awareness.capture.TimeCategoriesResponse;
import com.huawei.hms.kit.awareness.capture.WeatherPosition;
import com.huawei.hms.kit.awareness.capture.WeatherStatusResponse;
import com.huawei.hms.kit.awareness.capture.WifiStatusResponse;
import com.huawei.hms.kit.awareness.capture.internal.SidInternalResult;
import com.huawei.hms.kit.awareness.donate.DonateRequest;
import com.huawei.hms.kit.awareness.donate.DonateResponse;
import com.huawei.hms.kit.awareness.donate.ServiceOpenIdResponse;
import com.huawei.hms.kit.awareness.donate.message.Content;
import com.huawei.hms.kit.awareness.donate.message.ContentData;
import com.huawei.hms.kit.awareness.donate.message.InsightIntent;
import com.huawei.hms.kit.awareness.donate.message.Message;
import com.huawei.hms.kit.awareness.donate.message.Session;
import com.huawei.hms.kit.awareness.quickapp.SubAppInfo;
import com.huawei.hms.kit.awareness.status.BeaconStatus;
import com.huawei.hms.kit.awareness.status.ServiceOpenIdStatus;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class HHE implements BarrierClient, CaptureClient, DonateClient {
    public static volatile HHE x;
    public boolean A;
    public final HHF y;
    public final Context z;

    public HHE(Context context) {
        this.y = HHF.a(context);
        this.z = context;
    }

    private com.huawei.hms.kit.awareness.a.a.f a(int i, Parcelable parcelable, HHK hhk) {
        com.huawei.hms.kit.awareness.a.a.f fVarA = a(i, hhk);
        return fVarA != null ? fVarA : b(i, parcelable, hhk);
    }

    private com.huawei.hms.kit.awareness.a.a.f a(int i, HHK hhk) {
        switch (i) {
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return a().f(hhk);
            case 201:
                return a().c(hhk);
            case 202:
                return a().b(hhk);
            case 203:
                return a().d(hhk);
            case 204:
                return a().e(hhk);
            case 205:
            case 206:
            case 208:
            case 209:
            case 210:
            default:
                return null;
            case 207:
                return a().a(hhk);
            case 211:
                return a().g(hhk);
            case 212:
                return a().i(hhk);
            case 213:
                return a().j(hhk);
            case 214:
                return a().k(hhk);
        }
    }

    private <T extends com.huawei.hms.kit.awareness.a.a.f> T a(int i, String str, int i2, Class<T> cls, int i3) {
        return (T) a(i, str, i2, cls, null, i3);
    }

    private <T extends com.huawei.hms.kit.awareness.a.a.f> T a(int i, String str, int i2, Class<T> cls, Parcelable parcelable, int i3) {
        a(str, i2);
        this.y.a(i3);
        HHK hhk = new HHK();
        try {
            com.huawei.hms.kit.awareness.a.a.f fVarA = a(i, parcelable, hhk);
            if (fVarA == null) {
                throw new HHG(10009, str);
            }
            int iC = fVarA.c();
            if (iC != 0) {
                if (iC != 10011) {
                    if (iC != 10155) {
                        throw new HHG(fVarA.c(), str);
                    }
                    int iC2 = fVarA.c();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" failed, reason: ");
                    sb.append(b(fVarA));
                    throw new HHG(iC2, StringBuilderCache.release(sb));
                }
                if (!hhk.b()) {
                    com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "Waiting callback result timeout", new Object[0]);
                    throw new HHG(10003, str);
                }
                fVarA = hhk.c();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Waiting callback result: ");
                sb2.append(fVarA != null);
                com.huawei.hms.kit.awareness.b.a.c.b("AwarenessClientImpl", StringBuilderCache.release(sb2), new Object[0]);
            }
            a(fVarA);
            T t2 = (T) com.huawei.hms.kit.awareness.a.a.f.a(fVarA, cls);
            if (t2 != null) {
                return t2;
            }
            throw new HHG(10009, str);
        } catch (RemoteException unused) {
            throw new HHG(10010, String.format(Locale.ROOT, "call %s method occurred remoteException.", str));
        }
    }

    private com.huawei.hms.kit.awareness.a a() {
        if (this.y.a() != null) {
            return this.y.a();
        }
        com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "AwarenessBinder is null, bind service failed.", new Object[0]);
        throw new HHG(10001, "AwarenessBinder is null, bind service failed.");
    }

    public static HHE a(Context context) {
        if (x == null) {
            synchronized (HHE.class) {
                if (x == null) {
                    x = new HHE(context);
                    HHA.a().a(context);
                }
            }
        }
        return x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BarrierQueryResponse a(BarrierQueryRequest barrierQueryRequest) {
        if (!(barrierQueryRequest instanceof com.huawei.hms.kit.awareness.barrier.internal.c)) {
            throw new HHG(" request illegal parameter");
        }
        this.y.a(5);
        com.huawei.hms.kit.awareness.barrier.internal.b bVarA = a().a(barrierQueryRequest);
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", " Query Barriers finish", new Object[0]);
        return HHL.a(bVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BeaconStatusResponse a(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            BeaconStatus.Filter filter = (BeaconStatus.Filter) it.next();
            if (!(filter instanceof com.huawei.hms.kit.awareness.a.a.b)) {
                throw new HHG(10007, "typeFilters are invalid");
            }
            com.huawei.hms.kit.awareness.a.a.b bVar = (com.huawei.hms.kit.awareness.a.a.b) filter;
            if (!bVar.d()) {
                throw new HHG(10007, "typeFilters are invalid");
            }
            arrayList.add(bVar);
        }
        e eVarB = b(this.z);
        c.a aVar = new c.a();
        aVar.a(arrayList);
        aVar.a(eVarB);
        return HHL.a((com.huawei.hms.kit.awareness.a.a.c) a(206, "getBeaconStatus", 24, com.huawei.hms.kit.awareness.a.a.c.class, aVar.a(), 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BluetoothStatusResponse a(int i) {
        if (com.huawei.hms.kit.awareness.barrier.internal.d.h.b(i)) {
            return HHL.a((com.huawei.hms.kit.awareness.a.a.l) a(209, "getBluetoothStatus", 24, com.huawei.hms.kit.awareness.a.a.l.class, new i(i), 6));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimeCategoriesResponse a(double d, double d2) {
        com.huawei.hms.kit.awareness.a.a.m mVar = new com.huawei.hms.kit.awareness.a.a.m(0, d, d2);
        if (mVar.f()) {
            return HHL.a((com.huawei.hms.kit.awareness.a.a.i) a(208, "getTimeCategoriesByUser", 24, com.huawei.hms.kit.awareness.a.a.i.class, mVar, 10));
        }
        throw new HHG(10007, "time request latitude or longitude is invalid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimeCategoriesResponse a(long j) {
        com.huawei.hms.kit.awareness.a.a.m mVar = new com.huawei.hms.kit.awareness.a.a.m(3, j);
        if (mVar.f()) {
            return HHL.a((com.huawei.hms.kit.awareness.a.a.i) a(208, "getTimeCategoriesForFuture", 24, com.huawei.hms.kit.awareness.a.a.i.class, mVar, 10));
        }
        throw new HHG(10007, "time request future timestamp is invalid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WeatherStatusResponse a(WeatherPosition weatherPosition) {
        com.huawei.hms.kit.awareness.a.a.k kVar = new com.huawei.hms.kit.awareness.a.a.k(weatherPosition, 3);
        a(kVar);
        return HHL.a((com.huawei.hms.kit.awareness.a.a.j) a(205, "getWeatherByPosition", 24, com.huawei.hms.kit.awareness.a.a.j.class, kVar, 10));
    }

    private DonateRequest a(String str, String[] strArr) {
        Session sessionA = a("deleteIntent");
        Content content = new Content();
        content.setContentData(Collections.singletonList(a(str, Collections.singletonMap("identifiers", strArr))));
        return new DonateRequest(sessionA.toJsonString(), content.toJsonString());
    }

    private ContentData a(String str, Map<String, Object> map) {
        ContentData contentData = new ContentData();
        contentData.setHeader("namespace", "intent");
        contentData.setHeader("name", str);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof String) {
                contentData.setPayload(entry.getKey(), (String) entry.getValue());
            } else if (entry.getValue() instanceof Boolean) {
                contentData.setPayload(entry.getKey(), (Boolean) entry.getValue());
            } else if (entry.getValue() instanceof String[]) {
                contentData.setPayload(entry.getKey(), (String[]) entry.getValue());
            } else if (entry.getValue() instanceof JSONObject) {
                contentData.setPayload(entry.getKey(), (JSONObject) entry.getValue());
            } else {
                com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "unsupported payload value type", new Object[0]);
            }
        }
        return contentData;
    }

    private Session a(String str) {
        Session session = new Session();
        session.setMessageName(str);
        session.setMessageVersion("3.1");
        session.setPackageName(this.z.getPackageName());
        session.setAgreePrivacy(this.A);
        return session;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void a(BarrierUpdateRequest barrierUpdateRequest, boolean z) {
        if (!(barrierUpdateRequest instanceof com.huawei.hms.kit.awareness.barrier.internal.f)) {
            throw new HHG(10007);
        }
        com.huawei.hms.kit.awareness.barrier.internal.f fVar = (com.huawei.hms.kit.awareness.barrier.internal.f) barrierUpdateRequest;
        if (!fVar.b()) {
            throw new HHG(10007);
        }
        int iK = fVar.k();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("barrier miniApi level: ");
        sb.append(iK);
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        f.a aVar = new f.a() { // from class: com.huawei.hms.kit.awareness.b.HHE.1
            @Override // com.huawei.hms.kit.awareness.barrier.internal.f.a
            public boolean a(com.huawei.hms.kit.awareness.barrier.internal.a aVar2) {
                int i;
                if (aVar2.c() != 1 && aVar2.c() != 0 && aVar2.c() != 3) {
                    i = 10007;
                } else {
                    if (aVar2.c() != 1 || ((com.huawei.hms.kit.awareness.barrier.internal.a.c) aVar2.b()).c()) {
                        return false;
                    }
                    i = 10100;
                }
                a(i);
                return true;
            }
        };
        aVar.a(0);
        if (!fVar.a(aVar) && aVar.a() != 0) {
            throw new HHG(aVar.a());
        }
        fVar.a(b(this.z));
        if (!z) {
            com.huawei.hms.kit.awareness.a.a.f fVarA = a(101, "updateBarriers", 0, com.huawei.hms.kit.awareness.a.a.h.class, fVar, iK);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Update Barriers status code: ");
            sb2.append(fVarA.c());
            com.huawei.hms.kit.awareness.b.a.c.b("AwarenessClientImpl", StringBuilderCache.release(sb2), new Object[0]);
            return null;
        }
        if (iK <= 8) {
            iK = 8;
        }
        com.huawei.hms.kit.awareness.a.a.f fVarA2 = a(105, "updateBarriersAllowRemove", 0, com.huawei.hms.kit.awareness.a.a.h.class, fVar, iK);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Update Barriers Auto Remove status code: ");
        sb3.append(fVarA2.c());
        com.huawei.hms.kit.awareness.b.a.c.b("AwarenessClientImpl", StringBuilderCache.release(sb3), new Object[0]);
        return null;
    }

    private void a(com.huawei.hms.kit.awareness.a.a.f fVar) {
        if (fVar == null) {
            throw new HHG(10009);
        }
        if (fVar.c() != 0) {
            throw new HHG(fVar.c());
        }
    }

    private void a(com.huawei.hms.kit.awareness.a.a.k kVar) {
        if (!kVar.e()) {
            throw new HHG(10007, "weather request is invalid");
        }
    }

    private void a(Message message) {
        if (message.getSession() == null || message.getContent() == null) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "invalid message", new Object[0]);
            throw new HHG(10007, "sendMessage message is invalid");
        }
        if (message.getContent().getContentKeySize() > 100) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "content is too big", new Object[0]);
            throw new HHG(10007, "sendMessage content is too big");
        }
        Session session = message.getSession();
        if (TextUtils.isEmpty(session.getPackageName())) {
            session.setPackageName(this.z.getPackageName());
        }
        session.setMessageVersion(HTTP.VERSION);
    }

    private void a(String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the current sdk-version is ");
        sb.append(i2);
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        if (i2 >= i) {
            return;
        }
        String str2 = String.format(Locale.ENGLISH, "%s failed, the minVersion is %d, but now is %d", str, Integer.valueOf(i), Integer.valueOf(i2));
        com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", str2, new Object[0]);
        throw new HHG(10100, str2);
    }

    private void a(List<InsightIntent> list) {
        if (list == null || list.size() == 0) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "intents empty", new Object[0]);
            throw new HHG(10153, "intents empty");
        }
        Iterator<InsightIntent> it = list.iterator();
        while (it.hasNext()) {
            if (a(it.next())) {
                com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "InsightIntent invalid", new Object[0]);
                throw new HHG(10153, "InsightIntent invalid");
            }
        }
    }

    private boolean a(int i, Parcelable parcelable) {
        if (i == 101 || i == 105) {
            return parcelable instanceof BarrierUpdateRequest;
        }
        if (i == 107) {
            return parcelable instanceof DonateRequest;
        }
        if (i == 215) {
            return parcelable instanceof com.huawei.hms.kit.awareness.a.a.p;
        }
        if (i == 205) {
            return parcelable instanceof com.huawei.hms.kit.awareness.a.a.k;
        }
        if (i == 206) {
            return parcelable instanceof c;
        }
        if (i == 208) {
            return parcelable instanceof com.huawei.hms.kit.awareness.a.a.m;
        }
        if (i != 209) {
            return false;
        }
        return parcelable instanceof i;
    }

    private boolean a(InsightIntent insightIntent) {
        return insightIntent == null || insightIntent.getIdentifier() == null || insightIntent.getIntentName() == null || insightIntent.getIntentVersion() == null || insightIntent.getIntentActionInfo() == null || insightIntent.getIntentEntityInfo() == null;
    }

    private com.huawei.hms.kit.awareness.a.a.f b(int i, Parcelable parcelable, HHK hhk) {
        if (!a(i, parcelable)) {
            return null;
        }
        if (i == 101) {
            return a().a((BarrierUpdateRequest) parcelable, hhk);
        }
        if (i == 105) {
            return a().b((BarrierUpdateRequest) parcelable, hhk);
        }
        if (i == 107) {
            return a().a((DonateRequest) parcelable);
        }
        if (i == 215) {
            return a().a((com.huawei.hms.kit.awareness.a.a.p) parcelable, hhk);
        }
        if (i == 205) {
            return a().a((com.huawei.hms.kit.awareness.a.a.k) parcelable, hhk);
        }
        if (i == 206) {
            return a().a((c) parcelable, hhk);
        }
        if (i == 208) {
            return a().a((com.huawei.hms.kit.awareness.a.a.m) parcelable, hhk);
        }
        if (i != 209) {
            return null;
        }
        return a().a((i) parcelable, hhk);
    }

    private e b(Context context) {
        JSONObject jSONObjectB = HHA.a().b();
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(jSONObjectB)) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "Configured json is null", new Object[0]);
            throw new HHG(10, "Configured json is null");
        }
        try {
            return new e(JSONObjectProtectorUtils.getString(jSONObjectB, "appId"), JSONObjectProtectorUtils.getString(jSONObjectB, "apiKey"), Process.myUid(), JSONObjectProtectorUtils.getString(jSONObjectB, "region"));
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read agconnect-services.json failed: ");
            sb.append(e.getMessage());
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
            throw new HHG(10, "read agconnect-services.json failed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ApplicationStatusResponse b(String str) {
        com.huawei.hms.kit.awareness.a.a.p pVar = new com.huawei.hms.kit.awareness.a.a.p(str);
        if (pVar.b()) {
            return HHL.a((com.huawei.hms.kit.awareness.a.a.q) a(215, "getApplicationStatus", 24, com.huawei.hms.kit.awareness.a.a.q.class, pVar, 10));
        }
        throw new HHG(10007, "package name is invalid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DarkModeStatusResponse b() {
        return HHL.a((r) a(214, "getDarkModeStatus", 29, r.class, 10));
    }

    private DonateRequest b(String str, String[] strArr) {
        Session sessionA = a("deleteEntity");
        Content content = new Content();
        content.setContentData(Collections.singletonList(a(str, Collections.singletonMap("entityIds", strArr))));
        return new DonateRequest(sessionA.toJsonString(), content.toJsonString());
    }

    private DonateRequest b(List<InsightIntent> list) {
        Session sessionA = a("shareIntent");
        Content content = new Content();
        content.setContentData((List) list.stream().map(new Function() { // from class: X.1ITo
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.LIZ.b((InsightIntent) obj);
            }
        }).collect(Collectors.toList()));
        return new DonateRequest(sessionA.toJsonString(), content.toJsonString());
    }

    private DonateRequest b(boolean z) {
        Session sessionA = a("getServiceOpenId");
        Content content = new Content();
        content.setContentData(Collections.singletonList(a("getServiceOpenId", Collections.singletonMap("renew", Boolean.valueOf(z)))));
        return new DonateRequest(sessionA.toJsonString(), content.toJsonString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DonateResponse b(Message message) {
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", " sendMessage start", new Object[0]);
        a(message);
        u uVar = (u) a(107, "sendMessage", 24, u.class, new DonateRequest(message.getSession().toJsonString(), message.getContent().toJsonString()), 11);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" sendMessage result=");
        sb.append(uVar.a().getStatus());
        com.huawei.hms.kit.awareness.b.a.c.c("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        return HHL.a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ContentData b(InsightIntent insightIntent) {
        ContentData contentData = new ContentData();
        contentData.setHeader("namespace", "intent");
        if (insightIntent != null) {
            contentData.setHeader("name", insightIntent.getIntentName());
            contentData.setPayload("identifier", insightIntent.getIdentifier());
            contentData.setPayload("intentVersion", insightIntent.getIntentVersion());
            contentData.setPayload("intentActionInfo", insightIntent.getIntentActionInfo());
            contentData.setPayload("intentEntityInfo", insightIntent.getIntentEntityInfo());
            contentData.setPayload("customFormInfo", insightIntent.getCustomFormInfo());
            contentData.setPayload("intentTargetInfo", insightIntent.getIntentTargetInfo());
        }
        return contentData;
    }

    private String b(com.huawei.hms.kit.awareness.a.a.f fVar) {
        final Class<SidInternalResult> cls = SidInternalResult.class;
        Optional optionalFilter = Optional.ofNullable(fVar).filter(new Predicate() { // from class: X.1IUC
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance(obj);
            }
        });
        final Class<SidInternalResult> cls2 = SidInternalResult.class;
        return (String) optionalFilter.map(new Function() { // from class: X.1IUD
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return cls2.cast(obj);
            }
        }).map(new Function() { // from class: X.1ITl
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SidInternalResult) obj).getSidStatus();
            }
        }).map(new Function() { // from class: X.1IU0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ServiceOpenIdStatus) obj).getReason();
            }
        }).orElse("reason loss");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WeatherStatusResponse c(String str) {
        com.huawei.hms.kit.awareness.a.a.k kVar = new com.huawei.hms.kit.awareness.a.a.k(str, 0);
        a(kVar);
        return HHL.a((com.huawei.hms.kit.awareness.a.a.j) a(205, "getWeatherByDevice", 24, com.huawei.hms.kit.awareness.a.a.j.class, kVar, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WifiStatusResponse c() {
        return HHL.a((t) a(213, "getWifiStatus", 24, t.class, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DonateResponse c(String str, String[] strArr) {
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", "deleteEntity start", new Object[0]);
        if (TextUtils.isEmpty(str)) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "entityName empty", new Object[0]);
            throw new HHG(10153, "entityName empty");
        }
        u uVar = (u) a(107, "deleteEntity", 24, u.class, b(str, strArr), 12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" deleteIntent result=");
        sb.append(uVar.a().getStatus());
        com.huawei.hms.kit.awareness.b.a.c.c("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        return HHL.a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DonateResponse c(List list) {
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", "shareIntent start", new Object[0]);
        a((List<InsightIntent>) list);
        u uVar = (u) a(107, "shareIntent", 24, u.class, b((List<InsightIntent>) list), 12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" shareIntent result=");
        sb.append(uVar.a().getStatus());
        com.huawei.hms.kit.awareness.b.a.c.c("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        return HHL.a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ServiceOpenIdResponse c(boolean z) {
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", "getServiceOpenId start", new Object[0]);
        SidInternalResult sidInternalResult = (SidInternalResult) a(107, "getServiceOpenId", 24, SidInternalResult.class, b(z), 13);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getServiceOpenId result=");
        sb.append(sidInternalResult.getSidStatus().getResult());
        sb.append(" reason= ");
        sb.append(sidInternalResult.getSidStatus().getReason());
        com.huawei.hms.kit.awareness.b.a.c.c("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        return HHL.a(sidInternalResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ScreenStatusResponse d() {
        return HHL.a((s) a(212, "getScreenStatus", 24, s.class, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimeCategoriesResponse d(String str) {
        com.huawei.hms.kit.awareness.a.a.m mVar = new com.huawei.hms.kit.awareness.a.a.m(1, str);
        if (mVar.f()) {
            return HHL.a((com.huawei.hms.kit.awareness.a.a.i) a(208, "getTimeCategoriesInChina", 24, com.huawei.hms.kit.awareness.a.a.i.class, mVar, 10));
        }
        throw new HHG(10007, "time request countryCode is invalid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DonateResponse d(String str, String[] strArr) {
        com.huawei.hms.kit.awareness.b.a.c.a("AwarenessClientImpl", "deleteIntent start", new Object[0]);
        if (TextUtils.isEmpty(str)) {
            com.huawei.hms.kit.awareness.b.a.c.d("AwarenessClientImpl", "intentName empty", new Object[0]);
            throw new HHG(10153, "intentName empty");
        }
        u uVar = (u) a(107, "deleteIntent", 24, u.class, a(str, strArr), 12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" deleteIntent result=");
        sb.append(uVar.a().getStatus());
        com.huawei.hms.kit.awareness.b.a.c.c("AwarenessClientImpl", StringBuilderCache.release(sb), new Object[0]);
        return HHL.a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CapabilityResponse e() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.n) a(211, "querySupportingCapabilities", 24, com.huawei.hms.kit.awareness.a.a.n.class, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WeatherStatusResponse f() {
        com.huawei.hms.kit.awareness.a.a.k kVar = new com.huawei.hms.kit.awareness.a.a.k(2);
        a(kVar);
        return HHL.a((com.huawei.hms.kit.awareness.a.a.j) a(205, "getWeatherByIP", 24, com.huawei.hms.kit.awareness.a.a.j.class, kVar, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AmbientLightResponse g() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.a) a(204, "getLightIntensity", 24, com.huawei.hms.kit.awareness.a.a.a.class, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LocationResponse h() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.g) a(203, "getCurrentLocation", 24, com.huawei.hms.kit.awareness.a.a.g.class, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LocationResponse i() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.g) a(201, "getLocation", 24, com.huawei.hms.kit.awareness.a.a.g.class, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimeCategoriesResponse j() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.i) a(208, "getTimeCategoriesByIP", 24, com.huawei.hms.kit.awareness.a.a.i.class, new com.huawei.hms.kit.awareness.a.a.m(2, (String) null), 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TimeCategoriesResponse k() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.i) a(CameraPositionSearchWaitTime.DEFAULT, "getTimeCategories", 24, com.huawei.hms.kit.awareness.a.a.i.class, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BehaviorResponse l() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.d) a(202, "queryBehaviorResult", 28, com.huawei.hms.kit.awareness.a.a.d.class, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ HeadsetStatusResponse m() {
        return HHL.a((com.huawei.hms.kit.awareness.a.a.e) a(207, "getHeadsetStatus", 24, com.huawei.hms.kit.awareness.a.a.e.class, 5));
    }

    public HHE a(boolean z) {
        this.A = z;
        return this;
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<DonateResponse> deleteEntity(final String str, final String[] strArr) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(str, strArr);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<DonateResponse> deleteIntent(String str) {
        return deleteIntent(str, new String[0]);
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<DonateResponse> deleteIntent(final String str, final String[] strArr) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d(str, strArr);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.Client
    public void enableUpdateWindow(boolean z) {
        this.y.a(z);
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<ApplicationStatusResponse> getApplicationStatus(final String str) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(str);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<BeaconStatusResponse> getBeaconStatus(final Collection<BeaconStatus.Filter> collection) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(collection);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<BeaconStatusResponse> getBeaconStatus(BeaconStatus.Filter... filterArr) {
        return getBeaconStatus(Arrays.asList(filterArr));
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<BehaviorResponse> getBehavior() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IUA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.l();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<BluetoothStatusResponse> getBluetoothStatus(final int i) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITu
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(i);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<LocationResponse> getCurrentLocation() {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.h();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<DarkModeStatusResponse> getDarkModeStatus() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<HeadsetStatusResponse> getHeadsetStatus() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.m();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<AmbientLightResponse> getLightIntensity() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.g();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<LocationResponse> getLocation() {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.i();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<ScreenStatusResponse> getScreenStatus() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<ServiceOpenIdResponse> getServiceOpenId(final boolean z) {
        return Tasks.callInBackground(new Callable() { // from class: X.1IUB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(z);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<TimeCategoriesResponse> getTimeCategories() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<TimeCategoriesResponse> getTimeCategoriesByCountryCode(final String str) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d(str);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<TimeCategoriesResponse> getTimeCategoriesByIP() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.j();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<TimeCategoriesResponse> getTimeCategoriesByUser(final double d, final double d2) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(d, d2);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<TimeCategoriesResponse> getTimeCategoriesForFuture(final long j) {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(j);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<WeatherStatusResponse> getWeatherByDevice() {
        return getWeatherByDevice(null);
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<WeatherStatusResponse> getWeatherByDevice(final String str) {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(str);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<WeatherStatusResponse> getWeatherByIP() {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.f();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<WeatherStatusResponse> getWeatherByPosition(final WeatherPosition weatherPosition) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(weatherPosition);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<WifiStatusResponse> getWifiStatus() {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.BarrierClient
    public Task<BarrierQueryResponse> queryBarriers(final BarrierQueryRequest barrierQueryRequest) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(barrierQueryRequest);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.CaptureClient
    public Task<CapabilityResponse> querySupportingCapabilities() {
        return Tasks.callInBackground(new Callable() { // from class: X.1IU1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.e();
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<DonateResponse> sendMessage(final Message message) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(message);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public /* synthetic */ DonateClient setAgreePrivacy(boolean z) {
        a(z);
        return this;
    }

    @Override // com.huawei.hms.kit.awareness.Client
    public void setSubAppInfo(SubAppInfo subAppInfo) throws JSONException {
        this.y.a(subAppInfo);
    }

    @Override // com.huawei.hms.kit.awareness.DonateClient
    public Task<DonateResponse> shareIntent(final List<InsightIntent> list) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(list);
            }
        });
    }

    @Override // com.huawei.hms.kit.awareness.BarrierClient
    public Task<Void> updateBarriers(BarrierUpdateRequest barrierUpdateRequest) {
        return updateBarriers(barrierUpdateRequest, false);
    }

    @Override // com.huawei.hms.kit.awareness.BarrierClient
    public Task<Void> updateBarriers(final BarrierUpdateRequest barrierUpdateRequest, final boolean z) {
        return Tasks.callInBackground(new Callable() { // from class: X.1ITr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(barrierUpdateRequest, z);
            }
        });
    }
}
