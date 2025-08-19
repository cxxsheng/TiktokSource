package com.ss.android.ugc.aweme.bullet.transcode.video.player.module;

import X.C872460Y4j;
import X.InterfaceC1684230tow;
import com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public abstract class BaseVideoPlayerPresenter extends QPresenter {
    public InterfaceC1684230tow a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 146));

    public final VideoStatusViewModel T() {
        return (VideoStatusViewModel) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        this.a = C872460Y4j.LIZ(getQContext());
    }
}
