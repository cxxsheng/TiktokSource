package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.C0YD0;
import X.C0YDN;
import X.C1166420gLl;
import X.C2291071EfG;
import X.C874530YCi;
import X.C876030YIc;
import X.C892520Yt5;
import X.C943150aXe;
import X.InterfaceC537170KvI;
import X.InterfaceC874540YCj;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS905S0100000_21;

/* loaded from: classes15.dex */
public final class OpenLiveReplayRoomMethod implements InterfaceC874540YCj {
    public final XContextProviderFactory LIZ;

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return null;
    }

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    public OpenLiveReplayRoomMethod(XContextProviderFactory xContextProviderFactory) {
        this.LIZ = xContextProviderFactory;
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        C874530YCi.LJ(str, interfaceC537170KvI, completionBlock);
    }

    @Override // X.InterfaceC874540YCj
    public final void LJ(OpenDetailData openDetailData, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        Integer sessionId;
        View view;
        WeakReference<View> weakReference;
        if (openDetailData != null && (sessionId = openDetailData.getSessionId()) != null) {
            try {
                C0YD0 c0yd0LIZJ = C876030YIc.LIZ.LIZJ(sessionId.intValue(), Integer.valueOf(openDetailData.getCardRank()));
                if (c0yd0LIZJ != null && (weakReference = c0yd0LIZJ.LJ) != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                if (view instanceof C943150aXe) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> extraParams = openDetailData.getExtraParams();
                    if (extraParams != null) {
                        linkedHashMap.putAll(extraParams);
                    }
                    linkedHashMap.put("page_type", 9);
                    ((C943150aXe) view).getLiveReplayCore().LJII(openDetailData.getLogExtra(), linkedHashMap);
                    LIZIZ(null, completionBlock);
                    return;
                }
                LIZJ("view isn't SearchLiveReplayForLynx", null, completionBlock);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.de.ope78", "h", "java/lang/Exception", ProfileManager.VERSION);
                C1166420gLl.LIZ(e, "OpenLiveReplayRoomMethod");
                C2291071EfG.LJ(C874530YCi.LIZIZ(openDetailData), e, C2291071EfG.LIZ(new ALambdaS905S0100000_21(openDetailData, 120)));
                String message = e.getMessage();
                if (message == null) {
                    message = "OpenVSRoomMethod";
                }
                LIZJ(message, null, completionBlock);
            }
        }
    }
}
