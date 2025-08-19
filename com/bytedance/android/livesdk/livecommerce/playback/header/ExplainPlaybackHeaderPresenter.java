package com.bytedance.android.livesdk.livecommerce.playback.header;

import X.C0OF1;
import X.C2308241FGp;
import X.C620230OEg;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ExplainPlaybackHeaderPresenter extends QFragmentPresenter {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackHeaderPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 142));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C2308241FGp.LIZ((QStateViewModel) this.a.getValue(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.header.ExplainPlaybackHeaderPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0OF1) obj).LIZIZ);
            }
        }, new ALambdaS898S0100000_14(this, 89));
        C2308241FGp.LIZ((QStateViewModel) this.a.getValue(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.header.ExplainPlaybackHeaderPresenter.onBind.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJFF;
            }
        }, new ALambdaS898S0100000_14(this, 90));
        C2308241FGp.LIZ((QStateViewModel) this.a.getValue(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.header.ExplainPlaybackHeaderPresenter$observeTopRight$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJII;
            }
        }, new ALambdaS898S0100000_14(this, 88));
    }
}
