package com.ss.android.ugc.aweme.compliance.common.monitor;

import O.O;
import X.C020P;
import X.C0UX6;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ComplianceSettingsHandler implements InterfaceC1291470jbS {
    public static final ComplianceSettingsHandler LIZ = new ComplianceSettingsHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = request.LIZIZ.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(str, "getOriginUrl(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/compliance/settings/", false, 2, (Object) null)) {
            C020P.LIZ(O.C("ComplianceSettingsHandler handleRequest originUrl=", request.LIZIZ.LJIIIIZZ));
            String strLIZJ = request.LIZIZ.LJI.LIZJ("called_token_extra_info_flag");
            String str2 = "";
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZJ2 = request.LIZIZ.LJI.LIZJ("called_token");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String strRemove = C0UX6.LIZ.remove(strLIZJ);
            if (strRemove != null) {
                str2 = strRemove;
            }
            eventMapBuilderNewBuilder.appendParam("called_token_extra_info", str2);
            eventMapBuilderNewBuilder.appendParam("track_path", "/aweme/v1/compliance/settings/");
            eventMapBuilderNewBuilder.appendParam("called_token", strLIZJ2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("track_compliance_protection_path", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.common.monitor.ComplianceSettingsHandler", "com.ss.android.ugc.aweme.compliance.common.monitor.ComplianceSettingsHandler", "handleRequest", "(Lcom/bytedance/frameworks/baselib/netx/partner/mutable/MutableRequest;Lcom/bytedance/frameworks/baselib/netx/partner/NetworkChain;)V", "0");
        }
    }
}
