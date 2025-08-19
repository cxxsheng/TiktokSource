package com.ss.android.ugc.aweme.following.recent.unread;

import X.C1758230vkI;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.ALambdaS51S0001000_38;

/* loaded from: classes33.dex */
public final class SearchFollowingViewModel extends ViewModel {
    public final NextLiveData<C1758230vkI> a = new NextLiveData<>();

    public final void Yk1(int i) {
        C1758230vkI value = this.a.getValue();
        if (value != null && value.LIZ == i) {
            return;
        }
        ALambdaS51S0001000_38 aLambdaS51S0001000_38 = new ALambdaS51S0001000_38(i, 1);
        C1758230vkI value2 = this.a.getValue();
        if (value2 == null) {
            value2 = new C1758230vkI(0);
        }
        this.a.postValue(aLambdaS51S0001000_38.invoke(value2));
    }
}
