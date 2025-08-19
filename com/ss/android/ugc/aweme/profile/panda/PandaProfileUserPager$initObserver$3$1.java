package com.ss.android.ugc.aweme.profile.panda;

import X.C1062803yx;
import X.C10S4;
import X.C554760LiZ;
import android.content.res.Resources;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final /* synthetic */ class PandaProfileUserPager$initObserver$3$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public PandaProfileUserPager$initObserver$3$1(Object obj) {
        super(1, obj, PandaProfileUserPager.class, "onSwitchToPublish", "onSwitchToPublish(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws Resources.NotFoundException {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) throws Resources.NotFoundException {
        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) this.receiver;
        if (z) {
            int iLJIIJJI = pandaProfileUserPager.LJLIIIL().LJIIJJI(0);
            if (iLJIIJJI < 0) {
                iLJIIJJI = 0;
            }
            C1062803yx c1062803yx = pandaProfileUserPager.g;
            if (c1062803yx == null || c1062803yx.getCurrentItem() != iLJIIJJI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeDefaultShowTab to ");
                sb.append(iLJIIJJI);
                sb.append(", current tab is ");
                C1062803yx c1062803yx2 = pandaProfileUserPager.g;
                Intrinsics.checkNotNull(c1062803yx2);
                sb.append(c1062803yx2.getCurrentItem());
                C10S4.LIZ(StringBuilderCache.release(sb));
                C1062803yx c1062803yx3 = pandaProfileUserPager.g;
                if (c1062803yx3 != null) {
                    c1062803yx3.setCurrentItem(iLJIIJJI, true);
                }
                pandaProfileUserPager.LJLLL(iLJIIJJI, false);
            }
            BasePandaFragment basePandaFragmentLJJJIL = pandaProfileUserPager.LJJJIL();
            if (basePandaFragmentLJJJIL != null && basePandaFragmentLJJJIL.isAdded()) {
                ((C554760LiZ) new ViewModelProvider(basePandaFragmentLJJJIL).get(C554760LiZ.class)).a.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        pandaProfileUserPager.getClass();
    }
}
