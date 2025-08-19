package com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service;

import X.C1520080pYB;
import X.C1520560pYx;
import X.C1522790pcY;
import X.C1522800pcZ;
import X.C1522810pca;
import X.C1522820pcb;
import X.C1522830pcc;
import X.C1522860pcf;
import X.C1522940pcn;
import X.C703402i5;
import X.InterfaceC1522840pcd;
import X.InterfaceC1522870pcg;
import X.InterfaceC1522900pcj;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenForGoodJsbServiceImpl implements IOpenForGoodJsbService, InterfaceC1522900pcj, InterfaceC1522870pcg {
    public static volatile OpenForGoodJsbServiceImpl LJFF;
    public final ArrayList<InterfaceC1522840pcd> LIZ;
    public final C1522820pcb LIZIZ;
    public final C1522810pca LIZJ;
    public final C1522790pcY LIZLLL;
    public final boolean LJ;

    public static OpenForGoodJsbServiceImpl LJIIIIZZ() {
        if (LJFF == null) {
            synchronized (OpenForGoodJsbServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new OpenForGoodJsbServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final void LIZJ(String url, String methodName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final C1522790pcY LIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final boolean isEnable() {
        return this.LJ;
    }

    public static IOpenForGoodJsbService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenForGoodJsbService.class, false);
        if (serviceFromMap != null) {
            return (IOpenForGoodJsbService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    public OpenForGoodJsbServiceImpl() {
        ArrayList<InterfaceC1522840pcd> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        Keva repo = Keva.getRepo("openplatform_ofg_storage");
        C1522820pcb c1522820pcb = new C1522820pcb();
        this.LIZIZ = c1522820pcb;
        C1522810pca c1522810pca = new C1522810pca(c1522820pcb);
        this.LIZJ = c1522810pca;
        this.LIZLLL = new C1522790pcY(c1522810pca, this);
        arrayList.add(new C1522800pcZ());
        this.LJ = repo.getBoolean("jsb_switch", true);
    }

    public final InterfaceC1522840pcd LJIIIZ(String str) {
        InterfaceC1522840pcd next;
        Iterator<InterfaceC1522840pcd> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                next.getMethodName();
                if (Intrinsics.areEqual("openConfig", str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final boolean LIZIZ(View view, String str, String str2) {
        if (str == null || str2 == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || !(view instanceof WebView)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZIZ = this.LIZJ.LIZIZ(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldInterceptJsbCall time consume: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C703402i5.LIZJ("OpenForGoodJsbServiceImpl", StringBuilderCache.release(sb));
        return zLIZIZ;
    }

    @Override // X.InterfaceC1522870pcg
    public final void LIZLLL(String url, String methodName, C1522830pcc authResult) {
        InvokeStatus invokeStatus;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(authResult, "authResult");
        if (LJIIIZ(methodName) != null || (invokeStatus = authResult.LJFF) == null) {
            return;
        }
        String strLIZ = this.LIZIZ.LIZ(url);
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1522940pcn.LIZIZ(methodName, url, strLIZ, invokeStatus, this.LIZIZ.LIZJ(url));
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final void LJ(String url, String methodName, String str, C1520080pYB bridge) throws JSONException {
        JSONObject jSONObject;
        String host;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        try {
            if (str == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.se.ope37", "intjsbcal", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        C1522860pcf c1522860pcfLIZ = this.LIZJ.LIZ(url, methodName, jSONObject);
        if (c1522860pcfLIZ.LIZ != InvokeStatus.CAN_NOT_INVOKE) {
            InterfaceC1522840pcd interfaceC1522840pcdLJIIIZ = LJIIIZ(methodName);
            if (interfaceC1522840pcdLJIIIZ != null) {
                interfaceC1522840pcdLJIIIZ.LIZ(jSONObject, bridge, null);
            } else {
                bridge.LIZIZ();
            }
        } else {
            bridge.LIZ();
        }
        C1522940pcn.LIZIZ(methodName, url, this.LIZIZ.LIZ(url), c1522860pcfLIZ.LIZ, this.LIZIZ.LIZJ(url));
        try {
            host = Uri.parse(url).getHost();
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope5.j.se.ope37", "intjsbcal", "java/lang/NullPointerException", ProfileManager.VERSION);
            host = "";
        }
        InvokeStatus invokeStatus = c1522860pcfLIZ.LIZ;
        if (invokeStatus == InvokeStatus.CAN_NOT_INVOKE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jsb2:");
            sb.append(methodName);
            String str2 = String.format("JSB 调用被抖音开放平台拦截，如有疑问请联系@开放平台-反馈OnCall。JSB：%s，Host：%s，Code：%s（本 Toast 仅在内测环境弹出）", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb), host, Integer.valueOf(c1522860pcfLIZ.LIZIZ)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            C703402i5.LIZ("OpenForGoodJsbServiceImpl", str2);
            return;
        }
        if (invokeStatus != InvokeStatus.CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jsb2:");
        sb2.append(methodName);
        String str3 = String.format("JSB 未在抖音开放平台登记，请联系@开放平台-反馈OnCall 申请。JSB：%s，Host：%s，Code：%s（本 Toast 仅在内测环境弹出）", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb2), host, Integer.valueOf(c1522860pcfLIZ.LIZIZ)}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        C703402i5.LIZ("OpenForGoodJsbServiceImpl", str3);
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final boolean LJFF(String url, String methodName, String str, C1522830pcc c1522830pcc, C1520560pYx bridge) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        if (c1522830pcc == null || !c1522830pcc.LIZIZ) {
            return false;
        }
        try {
            if (str == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.se.ope37", "intjsbinv1", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        InterfaceC1522840pcd interfaceC1522840pcdLJIIIZ = LJIIIZ(methodName);
        if (interfaceC1522840pcdLJIIIZ == null) {
            return false;
        }
        interfaceC1522840pcdLJIIIZ.LIZ(jSONObject, bridge, c1522830pcc);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService
    public final boolean LJI(String url, String methodName, JSONObject jSONObject, C1522830pcc c1522830pcc, C1520560pYx bridge) {
        InterfaceC1522840pcd interfaceC1522840pcdLJIIIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        if (c1522830pcc == null || !c1522830pcc.LIZIZ || (interfaceC1522840pcdLJIIIZ = LJIIIZ(methodName)) == null) {
            return false;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        interfaceC1522840pcdLJIIIZ.LIZ(jSONObject, bridge, c1522830pcc);
        return true;
    }
}
