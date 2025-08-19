package com.ss.android.ugc.aweme.setting.search.data;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.ALambdaS58S0001000_48;

/* loaded from: classes44.dex */
public final class SettingSearchViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final NextLiveData<SettingSearchState> a = new NextLiveData<>();

    public final void Yk1(int i) {
        SettingSearchState value = this.a.getValue();
        if (value != null && value.getSearchState() == i) {
            return;
        }
        ALambdaS58S0001000_48 aLambdaS58S0001000_48 = new ALambdaS58S0001000_48(i, 0);
        SettingSearchState value2 = this.a.getValue();
        if (value2 == null) {
            value2 = new SettingSearchState(0);
        }
        this.a.postValue(aLambdaS58S0001000_48.invoke(value2));
    }
}
