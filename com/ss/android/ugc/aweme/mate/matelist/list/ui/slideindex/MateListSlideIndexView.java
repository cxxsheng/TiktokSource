package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C0XNL;
import X.C370730EYq;
import X.C370820EYz;
import X.C379530Enc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class MateListSlideIndexView extends FrameLayout {
    public final C379530Enc a;

    public final MutableStateFlow<C370730EYq> getCurrentSlideIndexEntryFlow() {
        return this.a.LIZ.getCurrentIndexEntryFlow();
    }

    public final MutableStateFlow<List<C370820EYz>> getSlideIndexEntryFlow() {
        return this.a.LIZ.getSlideIndexEntryFlow();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.lis.ui.slideindex.MateListSlideIndexView", "com_ss_android_ugc_aweme_mate_matelist_list_ui_slideindex_MateListSlideIndexView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSlideIndexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C379530Enc(context, this);
    }

    public final void LIZ(MateListDataVM dataViewModel, MateListSimpleSortVM mateListSimpleSortVM, CoroutineScope mainScope) {
        Intrinsics.checkNotNullParameter(dataViewModel, "dataViewModel");
        Intrinsics.checkNotNullParameter(mateListSimpleSortVM, "mateListSimpleSortVM");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        mateListSimpleSortVM.cl1(new ALambdaS839S0100000_8(this, 377));
        BuildersKt__Builders_commonKt.launch$default(mainScope, null, null, new MateListSlideIndexView$bindData$2(this, mateListSimpleSortVM, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(mainScope, null, null, new MateListSlideIndexView$bindData$3(this, dataViewModel, null), 3, null);
    }
}
