package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C0ME3;
import X.C1229730hzs;
import X.C1682640tmN;
import X.C2206531BHk;
import X.ViewOnClickListenerC1231404l3;
import android.animation.Animator;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class FloatInteractionPresenter extends AbsFloatWindowPresenter {
    public final C0ME3 e;
    public Animator f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
        getQuery().find(R.id.iv_close).clickListener(new ViewOnClickListenerC1231404l3(500L, new ALambdaS832S0100000_1(this, 118)));
        getQuery().find(R.id.nh__res_0x7f0a5ac8).clickListener(new ViewOnClickListenerC1231404l3(500L, new ALambdaS877S0100000_46(this, 264)));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        super.W();
        C0ME3 c0me3 = this.e;
        c0me3.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS913S0100000_29(this, 110));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Animator animator = this.f;
        if (animator != null) {
            animator.cancel();
        }
        this.f = null;
        View viewRootView = getQContext().getUiManager().rootView();
        viewRootView.setAlpha(1.0f);
        viewRootView.setScaleX(1.0f);
        viewRootView.setScaleY(1.0f);
        getView().animate().cancel();
        getView().setAlpha(1.0f);
    }

    public FloatInteractionPresenter(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.e = archContext;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 262));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        String value;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        getView().setAlpha(0.0f);
        if (C2HomePageLongPressExp.LIZIZ()) {
            List<String> listLJII = C2RecFloatPlayerExp.LIZ().LJII();
            C2206531BHk c2206531BHk = (C2206531BHk) this.g.getValue();
            if (c2206531BHk != null && (mutableLiveData = c2206531BHk.b) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listLJII, value)) {
                getQuery().find(R.id.nh__res_0x7f0a5ac8).visible();
                return;
            }
        }
        getQuery().find(R.id.nh__res_0x7f0a5ac8).gone();
    }
}
