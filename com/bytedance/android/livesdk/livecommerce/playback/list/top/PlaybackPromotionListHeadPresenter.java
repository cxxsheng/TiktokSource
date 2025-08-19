package com.bytedance.android.livesdk.livecommerce.playback.list.top;

import X.C0OG7;
import X.C2308241FGp;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListHeadPresenter extends QFragmentPresenter {
    public final Lazy a;
    public PlayBackListEntryListView b;
    public PlaybackListAvatarView c;
    public TextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackPromotionListHeadPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 151));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C2308241FGp.LIZ((QStateViewModel) this.a.getValue(), getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.list.top.PlaybackPromotionListHeadPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OG7) obj).LIZIZ;
            }
        }, new ALambdaS898S0100000_14(this, 98));
        this.b = (PlayBackListEntryListView) getQuery().find(R.id.tj5).view();
        this.c = (PlaybackListAvatarView) getQuery().find(R.id.tj7).view();
        this.d = (TextView) getQuery().find(R.id.tj8).view();
    }
}
