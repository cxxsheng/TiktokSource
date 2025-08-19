package com.ss.android.ugc.aweme.jsb.idl_xbridge;

import X.AbstractC1122710fDG;
import X.InterfaceC1122700fDF;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFPendantGroup;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class LuckycatUserHandPredictMethod extends AbstractC1122710fDG {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(344));

    public static String LIZJ(int i) {
        return i != 1 ? i != 2 ? "2" : ProfileManager.VERSION : "0";
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        DylitePendantOhrComponent dylitePendantOhrComponentLJ;
        int iLLII;
        int iLLIIIL;
        int i;
        MPFPendantGroup mPFPendantGroup;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        BaseComponentGroup<? extends ViewModel> mPFPendantGroup2 = ((IGoldBoosterService) this.d.getValue()).getMPFPendantGroup();
        if ((mPFPendantGroup2 instanceof MPFPendantGroup) && (mPFPendantGroup = (MPFPendantGroup) mPFPendantGroup2) != null) {
            dylitePendantOhrComponentLJ = mPFPendantGroup.LJ();
        } else {
            dylitePendantOhrComponentLJ = null;
        }
        int iLLIIII = -1;
        if (dylitePendantOhrComponentLJ != null) {
            iLLII = dylitePendantOhrComponentLJ.LLII();
            iLLIIIL = dylitePendantOhrComponentLJ.LLIIIL();
            i = dylitePendantOhrComponentLJ.LLI().getInt("recentlyUsedHand", 0);
            iLLIIII = dylitePendantOhrComponentLJ.LLIIII();
        } else {
            iLLII = -1;
            iLLIIIL = -1;
            i = -1;
        }
        InterfaceC1122700fDF interfaceC1122700fDF = (InterfaceC1122700fDF) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1122700fDF.class));
        interfaceC1122700fDF.setLastPredictHand(LIZJ(iLLII));
        interfaceC1122700fDF.setMostUsedHand(LIZJ(iLLIIIL));
        interfaceC1122700fDF.setRecentlyUsedHand(LIZJ(i));
        interfaceC1122700fDF.setLastSessionMostUseHand(LIZJ(iLLIIII));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckycatUserHandPredictMethod is called, lastPredictHand = ");
        sb.append(iLLII);
        sb.append(", mostUsedHand = ");
        sb.append(iLLIIIL);
        sb.append(", recentlyUsedHand = ");
        sb.append(i);
        ALog.i("LuckycatUserHandPredictMethod", StringBuilderCache.release(sb));
        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1122700fDF, null, 2, null);
    }
}
