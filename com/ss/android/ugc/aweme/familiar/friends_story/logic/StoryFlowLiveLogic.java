package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.C03E2;
import X.C938800aQd;
import X.InterfaceC972203kL;
import X.InterfaceC986203mb;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryFlowLiveLogic extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public C938800aQd c;
    public final Map<Long, Long> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFlowLiveLogic(InterfaceC972203kL storyFlowContext) {
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
        this.d = new ConcurrentHashMap(20);
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        LiveData<Integer> liveDataZb;
        MutableLiveData mutableLiveDataQ30;
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = (C938800aQd) this.b.LIZJ(C938800aQd.class);
        LifecycleOwner lifecycleOwner = this.b.getLifecycleOwner();
        if (lifecycleOwner != null) {
            InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
            if (interfaceC986203mbLIZIZ != null && (mutableLiveDataQ30 = interfaceC986203mbLIZIZ.Q30()) != null) {
                mutableLiveDataQ30.observe(lifecycleOwner, new C03E2(new ALambdaS906S0100000_22(this, 354)));
            }
            InterfaceC986203mb interfaceC986203mbLIZIZ2 = this.b.LIZIZ();
            if (interfaceC986203mbLIZIZ2 != null && (liveDataZb = interfaceC986203mbLIZIZ2.zb()) != null) {
                liveDataZb.observe(lifecycleOwner, new C03E2(new ALambdaS885S0100000_1(this, 120)));
            }
        }
    }
}
