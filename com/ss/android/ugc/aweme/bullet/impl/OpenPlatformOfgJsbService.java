package com.ss.android.ugc.aweme.bullet.impl;

import X.C1520520pYt;
import X.C1520960pZb;
import X.C1522790pcY;
import X.C1522830pcc;
import X.InterfaceC1520660pZ7;
import android.net.Uri;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IOpenPlatformOfgJsbService;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service.OpenForGoodJsbServiceImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenPlatformOfgJsbService implements IOpenPlatformOfgJsbService {
    public static volatile OpenPlatformOfgJsbService singletonServiceImplInstanceOfSPI;

    public static OpenPlatformOfgJsbService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (OpenPlatformOfgJsbService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new OpenPlatformOfgJsbService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IOpenPlatformOfgJsbService createIOpenPlatformOfgJsbServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenPlatformOfgJsbService.class, z);
        if (serviceFromMap != null) {
            return (IOpenPlatformOfgJsbService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IOpenPlatformOfgJsbService
    public InterfaceC1520660pZ7 provideOpenJsbPermissionValidator(final String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return new InterfaceC1520660pZ7() { // from class: com.ss.android.ugc.aweme.bullet.impl.OpenPlatformOfgJsbService.provideOpenJsbPermissionValidator.1
            @Override // X.InterfaceC1520660pZ7
            public boolean shouldValidateUrl(String str) {
                if (str == null) {
                    return false;
                }
                return C1520520pYt.LIZ.LIZ.containsKey(Uri.parse(str).getHost());
            }

            @Override // X.InterfaceC1520660pZ7
            public boolean shouldIntercept(String str, String str2) throws JSONException {
                boolean z = false;
                if (str == null || str2 == null) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                HashMap<String, String> map = C1520520pYt.LIZ.LIZ.get(uri.getHost());
                if (map != null) {
                    Set<String> setKeySet = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Iterator<T> it = setKeySet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        String strSubstring = (String) next;
                        Intrinsics.checkNotNull(strSubstring);
                        if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "ofg.", false, 2, null)) {
                            strSubstring = strSubstring.substring(4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (Intrinsics.areEqual(str2, strSubstring)) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                    z = true;
                    booleanRef.element = z;
                }
                IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
                if (iMonitorReportService != null) {
                    ReportInfo reportInfo = new ReportInfo("open_jsb_monitor", null, null, null, null, Boolean.FALSE, null, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("trigger", "open_jsb_auth");
                    jSONObject.put("type", "jsb");
                    jSONObject.put("bridge_name", str2);
                    jSONObject.put("bridge_access", String.valueOf(!booleanRef.element));
                    jSONObject.put("bridge_list", String.valueOf(C1520520pYt.LIZ.LIZ.get(uri.getHost())));
                    jSONObject.put("stage", "open_jsb_auth");
                    reportInfo.setCategory(jSONObject);
                    iMonitorReportService.report(reportInfo);
                }
                return booleanRef.element;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IOpenPlatformOfgJsbService
    public Authenticator provideXbridgeAuthenticator(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new Authenticator() { // from class: com.ss.android.ugc.aweme.bullet.impl.OpenPlatformOfgJsbService.provideXbridgeAuthenticator.1
            @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator
            public C1520960pZb doAuth(BaseBridgeCall<?> call, IDLXBridgeMethod method) {
                String bid;
                BulletContext bulletContext;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(method, "method");
                if (call.LIZJ() == PlatformType.WEB && (call instanceof WebBridgeCall)) {
                    C1522790pcY c1522790pcYLIZ = OpenForGoodJsbServiceImpl.LJII().LIZ();
                    if (c1522790pcYLIZ == null) {
                        return new C1520960pZb(true, false, null, null, null, 62);
                    }
                    WebBridgeCall webBridgeCall = (WebBridgeCall) call;
                    C1522830pcc c1522830pccLIZ = c1522790pcYLIZ.LIZ(webBridgeCall.LJJIJLIJ, webBridgeCall.getMethodName(), webBridgeCall.LJJIJL);
                    webBridgeCall.LJJIJIL.put("ofg_auth_result", c1522830pccLIZ);
                    Integer num = c1522830pccLIZ.LIZLLL;
                    if (num != null) {
                        webBridgeCall.LJIIIZ = num.intValue();
                    }
                    String str = c1522830pccLIZ.LJ;
                    if (str != null) {
                        webBridgeCall.LJIIJ = str;
                    }
                    IBulletContainer iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
                    if (iBulletContainer == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (bid = bulletContext.getBid()) == null) {
                        bid = "default_bid";
                    }
                    InterfaceC1520660pZ7 interfaceC1520660pZ7ProvideOpenJsbPermissionValidator = this.provideOpenJsbPermissionValidator(bid);
                    if (!c1522830pccLIZ.LIZJ && interfaceC1520660pZ7ProvideOpenJsbPermissionValidator.shouldValidateUrl(webBridgeCall.LJJIJLIJ) && !interfaceC1520660pZ7ProvideOpenJsbPermissionValidator.shouldIntercept(webBridgeCall.LJJIJLIJ, webBridgeCall.getMethodName())) {
                        return new C1520960pZb(true, true, null, null, null, 60);
                    }
                    return new C1520960pZb(c1522830pccLIZ.LIZ, c1522830pccLIZ.LIZJ, null, null, null, 60);
                }
                return new C1520960pZb(true, false, null, null, null, 62);
            }
        };
    }
}
