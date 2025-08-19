package com.bytedance.android.livesdk.livecommerce.playback.main;

import X.C0OF1;
import X.C0OFX;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C620210OEe;
import X.C620230OEg;
import X.C620530OFk;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.ss.android.ugc.aweme.R;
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
public final class ExplainPlaybackPresenter extends QFragmentPresenter {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 152));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String enterScene;
        LifecycleOwner lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        LogExtraData logExtraData;
        C620530OFk c620530OFk = ((ExplainPlaybackViewModel) this.a.getValue()).h;
        if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
            enterScene = logExtraData.getEnterScene();
        } else {
            enterScene = null;
        }
        if (!ExplainPlaybackUtils.LIZLLL() && !ExplainPlaybackUtils.LJ(enterScene)) {
            C620210OEe.LIZIZ("ExplainPlaybackPresenter", "initMultiCardsView");
            getQuery().find(R.id.iwb).view().setVisibility(8);
            ((ImageView) getQuery().find(R.id.ef7).view()).setVisibility(8);
            getQuery().find(R.id.egv).view().setVisibility(8);
            getQuery().find(R.id.i2d).view().setVisibility(0);
        }
        QStateViewModel qStateViewModel = (QStateViewModel) this.a.getValue();
        Fragment fragment = getQContext().getFragment();
        if (fragment == null || (lifecycleOwner = fragment.getViewLifecycleOwner()) == null) {
            lifecycleOwner = getQContext().lifecycleOwner();
        }
        C2308241FGp.LIZ(qStateViewModel, lifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0OF1) obj).LIZ);
            }
        }, new ALambdaS898S0100000_14(this, 99));
        QStateViewModel qStateViewModel2 = (QStateViewModel) this.a.getValue();
        Fragment fragment2 = getQContext().getFragment();
        if (fragment2 == null || (lifecycleOwner2 = fragment2.getViewLifecycleOwner()) == null) {
            lifecycleOwner2 = getQContext().lifecycleOwner();
        }
        C2308241FGp.LIZ(qStateViewModel2, lifecycleOwner2, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackPresenter.onBind.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJ;
            }
        }, new ALambdaS898S0100000_14(this, 100));
        C2330211G3c.LIZJ((QStateViewModel) this.a.getValue(), C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C0OFX.class), new ALambdaS898S0100000_14(this, 101));
    }
}
