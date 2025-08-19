package com.ss.android.ugc.aweme.notice;

import X.InterfaceC1277160jEN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.utils.DecodeUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.notice.api.helper.WSHelper;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class WSHelperImpl implements WSHelper {
    public static volatile WSHelperImpl LIZ;

    public static WSHelperImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (WSHelperImpl.class) {
                if (LIZ == null) {
                    LIZ = new WSHelperImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.WSHelper
    public final boolean isAppBackground() {
        return PlatformAbility.LIZIZ.getApplication().isAppBackground();
    }

    public static WSHelper LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WSHelper.class, false);
        if (serviceFromMap != null) {
            return (WSHelper) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.WSHelper
    public final void LIZ(InterfaceC1277160jEN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        PlatformAbility.LIZIZ.getBusinessCommon().LIZJ(observer);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.WSHelper
    public final void LIZJ(ReceivedMsgEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PlatformAbility.LIZIZ.getInnerPush().LJIJJ(event.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.WSHelper
    public final void LIZIZ(ReceivedMsgEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(DecodeUtils.decodeData(event.LIZIZ)).optJSONObject("configs").optJSONArray("cloud_commands");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    CloudMessageManager.getInstance().handleCloudMessage(jSONArrayOptJSONArray.optString(i));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.clo41", "hwsclo2me", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
