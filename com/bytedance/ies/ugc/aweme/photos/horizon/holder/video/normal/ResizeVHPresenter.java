package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C1657820t8L;
import X.C1662890tGW;
import X.C1663080tGp;
import X.C1664480tJ5;
import X.C20279914Gs;
import X.C506890JnY;
import android.widget.FrameLayout;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailCropExperiment;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class ResizeVHPresenter extends CommonVHPresenter {
    public final ExtendVideoHolderAbility p;
    public final Lazy q;
    public final Lazy r;
    public final C20279914Gs s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7805t;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
    }

    public final FrameLayout LJIIIZ() {
        return (FrameLayout) this.r.getValue();
    }

    public final boolean LJIIJ() {
        if (this.k.LIZIZ().LJJJ == HorizonEnterFrom.FLOW_DETAIL && !Intrinsics.areEqual(((C1663080tGp) this.f7805t.getValue()).e.getValue(), Boolean.TRUE)) {
            C1664480tJ5 c1664480tJ5 = PhotoDetailCropExperiment.LIZ;
            if ((PhotoDetailCropExperiment.LIZ(this.k.getAweme()) && this.h != 0) || PhotoDetailCropExperiment.LIZIZ(this.k.getAweme())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02b4 A[Catch: ClassCastException -> 0x02cd, TRY_LEAVE, TryCatch #5 {ClassCastException -> 0x02cd, blocks: (B:104:0x02a8, B:106:0x02b4, B:103:0x029d), top: B:143:0x029d }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0211 A[Catch: ClassCastException -> 0x02cf, TryCatch #7 {ClassCastException -> 0x02cf, blocks: (B:74:0x01f7, B:75:0x0211, B:77:0x0217, B:79:0x021d, B:81:0x0223, B:82:0x0225, B:87:0x0238, B:91:0x0242, B:92:0x0263, B:94:0x0271, B:96:0x0277, B:97:0x0279, B:99:0x028d, B:100:0x0291), top: B:147:0x019b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ResizeVHPresenter.LJIIJJI():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeVHPresenter(C1662890tGW vhContext, ExtendVideoHolderAbility ability) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = ability;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 128));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 130));
        this.s = new C20279914Gs();
        this.f7805t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 129));
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (struct.getUrlStruct().video != null) {
            this.n.a = r1.getWidth() / RangesKt___RangesKt.coerceAtLeast(r1.getHeight(), 1);
        }
        LJIIJJI();
        C1657820t8L<Unit> c1657820t8L = this.o.f;
        if (c1657820t8L != null) {
            c1657820t8L.LIZJ(this.d, new C506890JnY(new ALambdaS133S0101000_33(i, this, 1)));
        }
    }
}
