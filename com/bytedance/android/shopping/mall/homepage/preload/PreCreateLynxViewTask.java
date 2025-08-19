package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAP;
import X.C0NAV;
import X.C0NAW;
import X.C0NB9;
import X.C588900MwX;
import android.content.Context;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.IKitViewCreator;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PreCreateLynxViewTask extends C0NAW<String> {
    public final C0NAP LIZLLL;
    public final List<C0NAV> LJ;
    public final boolean LJFF;
    public final Lazy LJI;

    @Override // X.C0NAF
    public final /* bridge */ /* synthetic */ Object LIZIZ(Map map) {
        return null;
    }

    public final void LJ(ECKitViewCacheParams eCKitViewCacheParams, KitViewCacheService kitViewCacheService) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start save lynx view cache, itemType=");
        sb.append(eCKitViewCacheParams.LJIIL);
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        C0NAP c0nap = this.LIZLLL;
        Context context = c0nap.LJ;
        if (context != null) {
            kitViewCacheService.saveKitView(context, c0nap.LIZIZ, eCKitViewCacheParams.getLoadSchema(), eCKitViewCacheParams);
        }
    }

    public final ECKitViewCacheParams LIZLLL(int i, String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start create lynx view cache, itemType=");
        sb.append(i);
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        Context context = this.LIZLLL.LJ;
        if (context != null) {
            IKitViewCreator iKitViewCreator = (IKitViewCreator) this.LJI.getValue();
            Lazy lazy2 = MallBehaviorUtil.LIZ;
            List listLIZ = MallBehaviorUtil.LIZ(new C588900MwX(this.LIZLLL.LIZIZ, str));
            C0NAP c0nap = this.LIZLLL;
            return iKitViewCreator.createView(new CreateKitViewCacheParams(context, str, null, listLIZ, false, null, i, false, c0nap.LIZIZ, c0nap.LJIIJ, 176, null));
        }
        return null;
    }

    public PreCreateLynxViewTask(C0NAP taskContext, List<C0NAV> cardList, boolean z) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZLLL = taskContext;
        this.LJ = cardList;
        this.LJFF = z;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(319));
    }
}
