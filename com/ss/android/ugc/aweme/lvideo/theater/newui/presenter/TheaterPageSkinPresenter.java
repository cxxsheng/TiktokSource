package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HI;
import X.C09HY;
import X.C955503he;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TheaterPageSkinPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    public final C09HI LLJJL() {
        return (C09HI) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterPageSkinPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 560));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 562));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 561));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        View viewViewNullable;
        View viewViewNullable2;
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        if (TheaterRecommendLayoutStyleExperiment.LIZIZ() && !TiktokSkinHelper.isNightMode() && (viewViewNullable2 = getQuery().viewNullable()) != null) {
            viewViewNullable2.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0844a6));
        }
        SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.yhf).viewNullable();
        if (smartImageView == null || (viewViewNullable = getQuery().find(R.id.yhb).viewNullable()) == null) {
            return;
        }
        ((C09HY) this.a.getValue()).h.observe(getQContext().lifecycleOwner(), new C955503he(new ALambdaS227S0300000_4(this, smartImageView, viewViewNullable, 29)));
        ((TheaterPageVM) this.c.getValue()).a.observe(getQContext().lifecycleOwner(), new C955503he(new ALambdaS227S0300000_4(smartImageView, viewViewNullable, this, 30)));
        ((TheaterPageVM) this.c.getValue()).d.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 90));
    }
}
