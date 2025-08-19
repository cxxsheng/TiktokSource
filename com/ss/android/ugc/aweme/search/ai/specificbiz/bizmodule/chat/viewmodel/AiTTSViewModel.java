package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import X.InterfaceC1204520hLD;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceSearchPlayEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes20.dex */
public final class AiTTSViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public InterfaceC1204520hLD a;
    public String b;
    public SearchAiVoiceSearchPlayEvent c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(867));

    public final NextLiveData<Boolean> Yk1() {
        return (NextLiveData) this.d.getValue();
    }
}
