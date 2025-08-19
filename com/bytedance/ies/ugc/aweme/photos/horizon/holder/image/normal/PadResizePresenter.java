package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.C1662890tGW;
import X.C506850JnU;
import X.C506870JnW;
import X.C831880WdT;
import X.RunnableC831810WdM;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.ContainerSizeCalculator;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class PadResizePresenter extends AdjustSizeLocPresenter {
    public final HolderAbilityVM D;
    public final Lazy E;
    public final Lazy F;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return "PadResizePresenter";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadResizePresenter(C1662890tGW vhContext, ExtendImageHolderAbility extendImageHolderAbility) {
        super(vhContext, extendImageHolderAbility);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        new ContainerSizeCalculator();
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) HolderAbilityVM.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.D = (HolderAbilityVM) viewModel;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, BuildConfig.VERSION_CODE));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 120));
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        ImageUrlStruct urlStruct = struct.getUrlStruct();
        int i3 = 0;
        if (urlStruct != null) {
            i2 = urlStruct.width;
        } else {
            i2 = 0;
        }
        this.r = i2;
        ImageUrlStruct urlStruct2 = struct.getUrlStruct();
        if (urlStruct2 != null) {
            i3 = urlStruct2.height;
        }
        this.q = i3;
        if (this.y == null) {
            AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 33);
            this.y = aObjectS170S0100000_33;
            if (ViewLeakFixV3.LIZ()) {
                Context context = this.g;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                Fragment feedItemFragment = this.k.getFeedItemFragment();
                FragmentActivity fragmentActivityLIZLLL = C831880WdT.LIZLLL(context);
                if (fragmentActivityLIZLLL != null && feedItemFragment != null) {
                    if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        C831880WdT.LIZJ(fragmentActivityLIZLLL).observe(feedItemFragment, aObjectS170S0100000_33);
                    } else {
                        MainThreadExecutor.INSTANCE.execute(new RunnableC831810WdM(fragmentActivityLIZLLL, feedItemFragment, aObjectS170S0100000_33));
                    }
                }
            } else {
                Context context2 = this.g;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                LifecycleOwner lifecycleOwnerLJ = C831880WdT.LJ(context2);
                FragmentActivity fragmentActivityLIZLLL2 = C831880WdT.LIZLLL(context2);
                if (fragmentActivityLIZLLL2 != null && lifecycleOwnerLJ != null) {
                    if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        C831880WdT.LIZJ(fragmentActivityLIZLLL2).observe(lifecycleOwnerLJ, aObjectS170S0100000_33);
                    } else {
                        MainThreadExecutor.INSTANCE.execute(new RunnableC831810WdM(fragmentActivityLIZLLL2, lifecycleOwnerLJ, aObjectS170S0100000_33));
                    }
                }
            }
        }
        LJIIIZ(this.r, this.q);
        this.A.f.LIZJ(this.d, new C506850JnU(new ALambdaS917S0100000_33((AdjustSizeLocPresenter) this, 105)));
        this.D.f.LIZJ(this.d, new C506870JnW(new ALambdaS506S0200000_33(this, struct, 4)));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdjustSizeLocPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(int r23, int r24, android.view.View r25) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.PadResizePresenter.LJIIJJI(int, int, android.view.View):boolean");
    }
}
