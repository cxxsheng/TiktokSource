package com.bytedance.android.livesdk.livecommerce.playback.interaction;

import X.C0OF1;
import X.C0OFZ;
import X.C2308241FGp;
import X.C2330211G3c;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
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
public final class ExplainPlaybackInteractionPresenter extends QFragmentPresenter {
    public final Lazy a;
    public InteractionAutoRecycleView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackInteractionPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 143));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup;
        if (!ECLiveABUtils.INSTANCE.getECOM_ENABLE_REPLAY_INTERACTION()) {
            return;
        }
        getQuery().visible();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LIZJ(80));
        layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(12);
        layoutParams.rightMargin = UtilityKotlinExtentionsKt.LIZJ(80);
        layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LIZJ(8);
        this.b = new InteractionAutoRecycleView(getQContext().context());
        View view = getView();
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(this.b, layoutParams);
        }
        C2308241FGp.LIZ((QStateViewModel) this.a.getValue(), getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.interaction.ExplainPlaybackInteractionPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJIILJJIL;
            }
        }, new ALambdaS898S0100000_14(this, 91));
        C2330211G3c.LIZJ((QStateViewModel) this.a.getValue(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OFZ.class), new ALambdaS898S0100000_14(this, 92));
    }
}
