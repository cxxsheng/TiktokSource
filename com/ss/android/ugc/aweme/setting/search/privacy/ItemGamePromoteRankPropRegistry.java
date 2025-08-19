package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759302r6;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemGamePromoteRankPropRegistry extends AbstractC759302r6 {
    public static volatile ItemGamePromoteRankPropRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemGamePromoteRankPropRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemGamePromoteRankPropRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemGamePromoteRankPropRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemGamePromoteRankPropRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e19);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_game_promote_rank_prop";
        this.LIZLLL = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC759302r6, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
