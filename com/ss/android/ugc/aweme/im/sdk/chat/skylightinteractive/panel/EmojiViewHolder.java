package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.panel;

import X.C1377430lq6;
import X.C1377450lq8;
import X.C1377520lqF;
import X.C1377570lqK;
import X.C2318961Fj9;
import Y.AConsumerS116S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.experiment.SkylightInteractiveThrottleExperiment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EmojiViewHolder extends C1377520lqF {
    public Disposable d;

    @Override // X.C1377520lqF
    public final void unbind() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C1377520lqF
    public final void h2(C1377570lqK data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Fragment fragment = this.a;
        Intrinsics.checkNotNull(fragment);
        C1377430lq6 c1377430lq6LIZ = C1377450lq8.LIZ(fragment);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        int i = C2318961Fj9.LIZ;
        this.d = C2318961Fj9.LIZ(itemView, ((Number) SkylightInteractiveThrottleExperiment.LIZ.getValue()).longValue()).onErrorResumeNext(Observable.empty()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS252S0300000_29(c1377430lq6LIZ, this, data, 3), 85));
    }
}
