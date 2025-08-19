package com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel;

import X.C390130FBg;
import X.C394910FTq;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(189));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(191));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(BuildConfig.VERSION_CODE));

    public final MutableLiveData<C390130FBg> Yk1() {
        return (MutableLiveData) this.c.getValue();
    }

    public final C394910FTq<String> Zk1() {
        return (C394910FTq) this.b.getValue();
    }
}
