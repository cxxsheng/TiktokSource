package com.ss.android.ugc.aweme.search.component.ui.presenter;

import X.C0K2R;
import X.C1203170hJ2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiInputHandleScrollHideKeyboardPresenter extends QPresenter {
    public DispatchTouchEventFrameLayout a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 866));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout = this.a;
        if (dispatchTouchEventFrameLayout != null) {
            dispatchTouchEventFrameLayout.b.remove((Object) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout = (DispatchTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dp9);
        this.a = dispatchTouchEventFrameLayout;
        if (dispatchTouchEventFrameLayout != null) {
            dispatchTouchEventFrameLayout.b.add(null);
        }
        C1203170hJ2 c1203170hJ2 = (C1203170hJ2) this.b.getValue();
        if (c1203170hJ2 != null && (nextLiveData2 = c1203170hJ2.b) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2R(new ALambdaS910S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        }
        C1203170hJ2 c1203170hJ22 = (C1203170hJ2) this.b.getValue();
        if (c1203170hJ22 != null && (nextLiveData = c1203170hJ22.c) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2R(new ALambdaS910S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        }
    }
}
