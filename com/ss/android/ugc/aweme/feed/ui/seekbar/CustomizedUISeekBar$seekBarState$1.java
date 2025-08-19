package com.ss.android.ugc.aweme.feed.ui.seekbar;

import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final /* synthetic */ class CustomizedUISeekBar$seekBarState$1 extends FunctionReferenceImpl implements Function2<SeekBarState.State, SeekBarState.Action, Unit> {
    public CustomizedUISeekBar$seekBarState$1(Object obj) {
        super(2, obj, CustomizedUISeekBar.class, "newState", "newState(Lcom/ss/android/ugc/aweme/feed/ui/seekbar/SeekBarState$State;Lcom/ss/android/ugc/aweme/feed/ui/seekbar/SeekBarState$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(SeekBarState.State state, SeekBarState.Action action) {
        invoke2(state, action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SeekBarState.State p0, SeekBarState.Action p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((CustomizedUISeekBar) this.receiver).LJIIJ(p0, p1);
    }
}
