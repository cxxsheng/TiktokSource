package com.ss.android.ugc.aweme.recuser.core.item.view;

import X.C0XNL;
import X.C100K;
import X.C192285104i;
import X.InterfaceC192320105r;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsRecUserItemView<Item extends C100K> extends FrameLayout implements InterfaceC192320105r {
    public static final /* synthetic */ int d = 0;
    public final C192285104i a;
    public Function1<? super Pair<Integer, Integer>, Unit> b;
    public final Rect c;

    public abstract void LIZ(Item item);

    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public final C192285104i getRecUserContext() {
        return this.a;
    }

    public final Function1<Pair<Integer, Integer>, Unit> getRevertListener() {
        return this.b;
    }

    @Override // X.InterfaceC192320105r
    public final Rect getCacheItemOffsets() {
        return new Rect(this.c);
    }

    public final void setRevertListener(Function1<? super Pair<Integer, Integer>, Unit> function1) {
        this.b = function1;
    }

    @Override // X.InterfaceC192320105r
    public final void setCacheItemOffsets(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c.set(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRecUserItemView(C192285104i recUserContext) {
        super(recUserContext.a);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        this.a = recUserContext;
        this.c = new Rect(0, 0, 0, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.AbsRecUserItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_AbsRecUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
