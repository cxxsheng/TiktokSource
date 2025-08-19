package com.bytedance.android.xr.business.chat.view;

import X.C05RM;
import X.C0XNL;
import X.C1362030lRG;
import X.C1814720xDP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.effect.navigationview.view.common.XrLinearLayoutManager;
import com.bytedance.android.xr.fusion.ChatInterPanelContainer$initChatBottomView$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrEmojiRecyclerView extends RecyclerView {
    public final Lazy a;
    public int b;

    public final int getMDividerWidth() {
        return this.b;
    }

    private final XrLinearLayoutManager getLinearLayoutManager() {
        return (XrLinearLayoutManager) this.a.getValue();
    }

    public final void setMDividerWidth(int i) {
        this.b = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.v.XrEmojiRecyclerView", "com_bytedance_android_xr_business_chat_view_XrEmojiRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrEmojiRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(context, 847));
        new C05RM(0, this.b, 0);
    }

    public final void LJIJJLI(Context context, C1362030lRG adapter, ChatInterPanelContainer$initChatBottomView$1 xrEmojiShowListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(xrEmojiShowListener, "xrEmojiShowListener");
        new StaggeredGridLayoutManager(6, 1);
        setLayoutManager(getLinearLayoutManager());
        setAdapter(adapter);
        C1814720xDP.LIZ().LIZIZ(context, adapter, xrEmojiShowListener);
        C1814720xDP.LIZ().LIZLLL();
    }
}
