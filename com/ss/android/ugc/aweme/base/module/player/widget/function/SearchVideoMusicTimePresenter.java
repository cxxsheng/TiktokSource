package com.ss.android.ugc.aweme.base.module.player.widget.function;

import X.C1181120gjT;
import X.C860980XjJ;
import X.C864970Xpk;
import X.C865370XqO;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMusicTimePresenter extends SearchBasePresenter {
    public MusicTimeView i;
    public final int j = MusicSettings.LIZIZ().LIZ();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 119));

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C860980XjJ> qLiveData;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.g) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), (Observer) this.k.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C860980XjJ> qLiveData;
        super.onUnBind();
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUnBind] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        MusicTimeView musicTimeView = this.i;
        if (musicTimeView != null) {
            C864970Xpk.LIZIZ(8, musicTimeView);
        }
        MusicTimeView musicTimeView2 = this.i;
        if (musicTimeView2 != null) {
            musicTimeView2.setText("");
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.g) != null) {
            qLiveData.removeObserver((Observer) this.k.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0100  */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.base.SearchCardParams r15) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoMusicTimePresenter.Y(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }
}
