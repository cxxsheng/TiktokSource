package com.ss.android.ugc.aweme.bullet.lite;

import X.C1537680q0Z;
import X.C790200UsR;
import android.content.Context;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LuckyAnnieXContextProvider extends BaseBulletService implements IAnnieXContextProvider {
    public final String a = "LuckyAnnieXContextProvider";

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final JSONObject LJII(int i, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final C790200UsR LJJL() {
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final HashSet<String> LJIIJJI(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJJIII(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "sb");
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final boolean LJIIJ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual(bid, "BDUG_BID")) {
            C1537680q0Z.LIZ();
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            hybridLogger.i(this.a, "Flow init LuckyCatSDK & LuckyDogSDK ", null, null);
            hybridLogger.i(this.a, "initBulletService called", null, null);
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                iLuckyDogServiceProviderLJIILJJIL.LJIIJJI();
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJIIIIZZ(ContextProviderFactory contextProviderFactory, String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJJIL(IContainerInstance containerInstance, Context context, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(containerInstance, "containerInstance");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }
}
