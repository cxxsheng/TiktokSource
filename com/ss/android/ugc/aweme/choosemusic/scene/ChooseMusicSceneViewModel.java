package com.ss.android.ugc.aweme.choosemusic.scene;

import X.C084X;
import android.content.Intent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class ChooseMusicSceneViewModel extends ViewModel {
    public ChooseMusicDResult a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(178));

    public final void Yk1() {
        C084X c084x;
        LiveData liveData = (LiveData) this.b.getValue();
        if (this.a == null) {
            c084x = new C084X(0, new Intent());
        } else {
            Intent intent = new Intent();
            intent.putExtra(ChooseMusicDResult.class.getName(), this.a);
            c084x = new C084X(-1, intent);
        }
        liveData.postValue(c084x);
    }
}
