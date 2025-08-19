package com.ss.android.ugc.campaign.host.net;

import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.model.NeedleUpdateEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class CampaignVersionHandler implements InterfaceC1115790f26 {
    public static final CampaignVersionHandler LIZ = new CampaignVersionHandler();
    public static volatile boolean LIZIZ;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        int iIntValue;
        int iIntValue2;
        IKproPopupRequestService iKproPopupRequestServiceLIZ;
        Integer intOrNull;
        Integer intOrNull2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            String strLIZJ = response.LIZLLL.LIZJ("tt_activity_settings_version");
            if (strLIZJ == null) {
                return;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            HashMap map = new HashMap();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() == 2 && ((CharSequence) listSplit$default2.get(0)).length() > 0 && ((CharSequence) listSplit$default2.get(1)).length() > 0) {
                    map.put(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(0)).toString(), StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString());
                }
            }
            String str = (String) map.get("aweme_ug_settings_v");
            if (str != null) {
                Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull3 != null) {
                    iIntValue3 = intOrNull3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                if (iIntValue3 > KproPopupRequestManager.LIZ().getSettingVersion()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get new version : ");
                    sb.append(iIntValue3);
                    CrashlyticsWrapper.log("CampaignVersionHandler", StringBuilderCache.release(sb));
                    LIZIZ = true;
                }
            }
            String str2 = (String) map.get("activity_settings_s_version");
            if (str2 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) str2).toString())) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = -1;
            }
            String str3 = (String) map.get("activity_settings_d_version");
            if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) str3).toString())) != null) {
                iIntValue2 = intOrNull.intValue();
            } else {
                iIntValue2 = -1;
            }
            if (iIntValue != -1 || iIntValue2 != -1) {
                EventBusWrapper.post(new NeedleUpdateEvent(iIntValue, iIntValue2));
            }
            if (LIZIZ && (iKproPopupRequestServiceLIZ = KproPopupRequestManager.LIZ()) != null) {
                CrashlyticsWrapper.log("CampaignVersionHandler", "get new version, request");
                iKproPopupRequestServiceLIZ.request(false);
                LIZIZ = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.ne.cam51", "hres1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
