package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.C0YD0;
import X.C0YDN;
import X.C1166420gLl;
import X.C2291071EfG;
import X.C874530YCi;
import X.C876030YIc;
import X.C892520Yt5;
import X.C943160aXf;
import X.InterfaceC537170KvI;
import X.InterfaceC874540YCj;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS905S0100000_21;

/* loaded from: classes15.dex */
public final class OpenVSRoomMethod implements InterfaceC874540YCj {
    public final ContextProviderFactory LIZ;
    public final XContextProviderFactory LIZIZ;

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return this.LIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    public OpenVSRoomMethod(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        this.LIZ = contextProviderFactory;
        this.LIZIZ = xContextProviderFactory;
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
                C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(sessionId.intValue());
                if (c0yd0LIZIZ != null && (weakReference = c0yd0LIZIZ.LJ) != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                if (view instanceof C943160aXf) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> extraParams = openDetailData.getExtraParams();
                    if (extraParams != null) {
                        linkedHashMap.putAll(extraParams);
                    }
                    linkedHashMap.put("page_type", 9);
                    openDetailData.getLogExtra();
                    ToastUtils.showToast(((C943160aXf) view).getVSCore().getContext(), "该节目暂时无法播放");
                    LIZIZ(null, completionBlock);
                    return;
                }
                LIZJ("view isn't SearchVSForLynx", null, completionBlock);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.de.ope108", "h", "java/lang/Exception", ProfileManager.VERSION);
                C1166420gLl.LIZ(e, "openVSVideoRoomMethod");
                C2291071EfG.LJ(C874530YCi.LIZIZ(openDetailData), e, C2291071EfG.LIZ(new ALambdaS905S0100000_21(openDetailData, 122)));
                String message = e.getMessage();
                if (message == null) {
                    message = "OpenVSRoomMethod";
                }
                LIZJ(message, null, completionBlock);
            }
        }
    }
}
