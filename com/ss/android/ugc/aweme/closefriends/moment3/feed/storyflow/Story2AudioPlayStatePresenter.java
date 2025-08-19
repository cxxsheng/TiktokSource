package com.ss.android.ugc.aweme.closefriends.moment3.feed.storyflow;

import X.AbstractC1078480e3v;
import X.C1398540mO9;
import X.C1406640mbD;
import X.C862403Il;
import X.InterfaceC1406630mbC;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.familiar.service.StoryFlowService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Story2AudioPlayStatePresenter extends AbstractC1078480e3v {
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(75));
    public C1406640mbD o;

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataCu0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1398540mO9.LIZ(fragment);
        InterfaceC1406630mbC storyFlowVideoItemViewModel = StoryFlowService.INSTANCE.getStoryFlowVideoItemViewModel(fragment);
        if (storyFlowVideoItemViewModel != null && (mutableLiveDataCu0 = storyFlowVideoItemViewModel.cu0()) != null) {
            mutableLiveDataCu0.observe(fragment, new C862403Il(new ALambdaS913S0100000_29(this, 157)));
        }
    }
}
