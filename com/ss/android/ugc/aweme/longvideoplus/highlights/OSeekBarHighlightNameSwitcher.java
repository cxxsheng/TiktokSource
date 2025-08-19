package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.C03JJ;
import X.C1362770lSS;
import X.C2337208z1;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OSeekBarHighlightNameSwitcher extends HighlightNameSwitcher {
    public final C2337208z1 LJFF;

    @Override // com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightNameSwitcher
    public final void LIZLLL(int i) {
        NextLiveData<Integer> nextLiveData;
        C2337208z1 c2337208z1 = this.LJFF;
        if (c2337208z1 != null && (nextLiveData = c2337208z1.c) != null) {
            nextLiveData.setValue(Integer.valueOf(i));
        }
    }

    public final void LJFF(LifecycleOwner lifeCycleOwner, AObserverS259S0100000_29 observer) {
        NextLiveData<Integer> nextLiveData;
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C2337208z1 c2337208z1 = this.LJFF;
        if (c2337208z1 != null && (nextLiveData = c2337208z1.c) != null) {
            nextLiveData.observe(lifeCycleOwner, observer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSeekBarHighlightNameSwitcher(RecyclerView recyclerView, C2337208z1 c2337208z1) {
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        super(recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new View.OnTouchListener() { // from class: X.0lPT
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new HighlightLinearLayoutManager(context));
        recyclerView.setAdapter(new C1362770lSS(this));
        this.LJFF = c2337208z1;
        if (c2337208z1 != null && (mutableLiveData = c2337208z1.n) != null) {
            mutableLiveData.observeForever(new C03JJ(new ALambdaS913S0100000_29(this, 383)));
        }
    }
}
