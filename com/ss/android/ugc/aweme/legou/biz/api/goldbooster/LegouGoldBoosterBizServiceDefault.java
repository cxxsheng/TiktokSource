package com.ss.android.ugc.aweme.legou.biz.api.goldbooster;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LegouGoldBoosterBizServiceDefault implements ILegouGoldBoosterBizService {
    public static volatile LegouGoldBoosterBizServiceDefault LIZ;

    public static LegouGoldBoosterBizServiceDefault LIZ() {
        if (LIZ == null) {
            synchronized (LegouGoldBoosterBizServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new LegouGoldBoosterBizServiceDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void initGoldCoinSearchPendant(FragmentActivity fragmentActivity, ViewGroup viewGroup) {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void onPendentShow(FragmentActivity fragmentActivity, Function1<? super Pair<Boolean, Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void setScrollState(FragmentActivity fragmentActivity, int i, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService
    public final void setSearchResultPageShowState(FragmentActivity fragmentActivity, boolean z) {
    }
}
