package com.ss.android.ugc.aweme.legou.biz.api.goldbooster;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public interface ILegouGoldBoosterBizService {
    public static final Companion Companion = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService$-CC, reason: invalid class name */
    /* loaded from: classes20.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILegouGoldBoosterBizService get() {
            return ILegouGoldBoosterBizService.Companion.get();
        }
    }

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    void LJ();

    void initGoldCoinSearchPendant(FragmentActivity fragmentActivity, ViewGroup viewGroup);

    void onPendentShow(FragmentActivity fragmentActivity, Function1<? super Pair<Boolean, Boolean>, Unit> function1);

    void setScrollState(FragmentActivity fragmentActivity, int i, boolean z);

    void setSearchResultPageShowState(FragmentActivity fragmentActivity, boolean z);

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        @JvmStatic
        public final ILegouGoldBoosterBizService get() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouGoldBoosterBizService.class, false);
            if (serviceFromMap != null) {
                return (ILegouGoldBoosterBizService) serviceFromMap;
            }
            return LegouGoldBoosterBizServiceDefault.LIZ();
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void setScrollState$default(ILegouGoldBoosterBizService iLegouGoldBoosterBizService, FragmentActivity fragmentActivity, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    z = true;
                }
                iLegouGoldBoosterBizService.setScrollState(fragmentActivity, i, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setScrollState");
        }
    }
}
