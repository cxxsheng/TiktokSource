package com.bytedance.android.livesdk.livecommerce.playback.subtitle;

import X.C0OF1;
import X.C0OFY;
import X.C0OFZ;
import X.C2308241FGp;
import X.C2330211G3c;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ExplainPlaybackSubTitlePresenter extends QFragmentPresenter {
    public final Lazy a;

    public final ExplainPlaybackViewModel LLJJL() {
        return (ExplainPlaybackViewModel) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackSubTitlePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 154));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJJL().getClass();
        if (!ExplainPlaybackViewModel.al1()) {
            return;
        }
        C2308241FGp.LIZ(LLJJL(), getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.subtitle.ExplainPlaybackSubTitlePresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJIILIIL;
            }
        }, new ALambdaS898S0100000_14(this, 108));
        C2330211G3c.LIZJ(LLJJL(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OFY.class), new ALambdaS898S0100000_14(this, 109));
        C2330211G3c.LIZJ(LLJJL(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OFZ.class), new ALambdaS898S0100000_14(this, 110));
    }
}
