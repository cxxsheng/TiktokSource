package com.ss.android.ugc.tools.repository.internal.fetcher;

import X.AbstractC413490G3c;
import X.C0GDR;
import X.C1354760lFX;
import X.C1368740lc5;
import X.InterfaceC413580G3l;
import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectPlatformNewPanelFetcher implements InterfaceC413580G3l<EffectCategoryModel> {
    public final Function0<C0GDR> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public EffectPlatformNewPanelFetcher(Function0<? extends C0GDR> effectPlatform) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = effectPlatform;
    }

    @Override // X.InterfaceC413580G3l
    public final Observable<C1368740lc5<EffectCategoryModel, InfoStickerEffect>> LIZ(C1354760lFX listMeta) {
        Intrinsics.checkNotNullParameter(listMeta, "listMeta");
        final Function0<C0GDR> function0 = this.LIZ;
        final ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(listMeta, 619);
        Observable map = new AbstractC413490G3c<QueryInfoStickerResponse, QueryInfoStickerResponse>(function0, aLambdaS840S0100000_9) { // from class: X.0G3f
        }.request().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(633), 21));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
