package com.ss.android.ugc.aweme.longvideo.vm;

import X.C2066407wR;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoTipsViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public boolean b;
    public final Map<String, Integer> a = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_change_resolution", 0), TuplesKt.to("from_change_resolution_success", 1));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(713));
    public int d = -1;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(714));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(712));

    public final void Yk1(boolean z) {
        if (this.b != z) {
            ((QLiveData) this.c.getValue()).postValue(Boolean.valueOf(z));
            this.b = z;
        }
    }

    public static void Zk1(LongVideoTipsViewModel longVideoTipsViewModel, String text, String tipsFrom) {
        longVideoTipsViewModel.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tipsFrom, "tipsFrom");
        ((QLiveData) longVideoTipsViewModel.e.getValue()).postValue(new C2066407wR(text, tipsFrom, PageSessionHandleDelay.DEFAULT));
    }
}
