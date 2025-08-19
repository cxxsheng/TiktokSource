package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.C0YEI;
import X.C0YEK;
import X.C0YEM;
import X.C1166420gLl;
import X.C1181120gjT;
import X.C524630Kb4;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class XOpenMixVideoSelectChaptersMethod extends C0YEI implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 750));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        XContextProviderFactory contextProviderFactory;
        C0YEK params = (C0YEK) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast((Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class), R.string.network_unavailable).show();
            return;
        }
        if (!h.LIZ()) {
            return;
        }
        String sessionid = params.getSessionid();
        Number awemeIndex = params.getAwemeIndex();
        Map<String, Object> logExtra = params.getParams().getLogExtra();
        String mixId = params.getParams().getMixId();
        Number cardRank = params.getParams().getCardRank();
        boolean videodetailWatchedMonitor = params.getParams().getExtraParams().getVideodetailWatchedMonitor();
        if (sessionid.length() != 0 && mixId.length() != 0) {
            Context context = (Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class);
            if (context == null && ((contextProviderFactory = getContextProviderFactory()) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null)) {
                return;
            }
            if (context instanceof FragmentActivity) {
                try {
                    LIZJ((FragmentActivity) context, Integer.parseInt(sessionid), awemeIndex.intValue(), logExtra, mixId, cardRank.intValue(), Boolean.valueOf(videodetailWatchedMonitor));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xo", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XOpenMixVideoSelectChaptersMethod");
                    C1181120gjT.LIZJ("XOpenEpisodeSheetMethod", "XOpenMixVideoSelectChaptersMethod", e);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0YEM.class), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "providerContext isn't FragmentActivity.", null, 4, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid input params. sessionId = ");
        sb.append(sessionid);
        sb.append(", mixId = ");
        sb.append(mixId);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e A[PHI: r16
      0x014e: PHI (r16v4 java.lang.String) = (r16v0 java.lang.String), (r16v5 java.lang.String) binds: [B:83:0x014c, B:81:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015c A[PHI: r16
      0x015c: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String), (r16v4 java.lang.String) binds: [B:83:0x014c, B:85:0x0154, B:87:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0174  */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0YCO] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0YCM] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0YCN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final androidx.fragment.app.FragmentActivity r35, int r36, int r37, final java.util.Map<java.lang.String, ? extends java.lang.Object> r38, java.lang.String r39, int r40, final java.lang.Boolean r41) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XOpenMixVideoSelectChaptersMethod.LIZJ(androidx.fragment.app.FragmentActivity, int, int, java.util.Map, java.lang.String, int, java.lang.Boolean):void");
    }
}
