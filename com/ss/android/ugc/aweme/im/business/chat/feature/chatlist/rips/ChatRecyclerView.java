package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips;

import X.C0XNL;
import X.C1737750vDG;
import X.C1740710vI2;
import X.InterfaceC619640OBz;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.widget.MonitorScrollListener;
import defpackage.v2;

/* loaded from: classes7.dex */
public class ChatRecyclerView extends RecyclerView {
    public LinearLayoutManager a;
    public InterfaceC619640OBz b;
    public boolean c;

    public ChatRecyclerView() {
        throw null;
    }

    public void setForbiddenTouch(boolean z) {
        this.c = z;
    }

    public void setHandle(InterfaceC619640OBz interfaceC619640OBz) {
        this.b = interfaceC619640OBz;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        super.addOnScrollListener(new MonitorScrollListener(onScrollListener));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ri.ChatRecyclerView", "com_ss_android_ugc_aweme_im_business_chat_feature_chatlist_rips_ChatRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ChatRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void scrollBy(int i, int i2) {
        if (i2 == Integer.MAX_VALUE) {
            this.b.scrollToBottom("ChatRecyclerView scrollBy y==Integer.MAX_VALUE");
        } else {
            super.scrollBy(i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void scrollTo(int i, int i2) {
        if (i2 == Integer.MAX_VALUE) {
            this.b.scrollToBottom("ChatRecyclerView scrollTo y==Integer.MAX_VALUE");
        } else {
            super.scrollTo(i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iFindFirstVisibleItemPosition;
        View viewFindViewByPosition;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        super.onLayout(z, i, i2, i3, i4);
        C1737750vDG.LJII = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (this.a == null) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                this.a = (LinearLayoutManager) layoutManager;
            }
        }
        LinearLayoutManager linearLayoutManager = this.a;
        if (linearLayoutManager != null && linearLayoutManager.getStackFromEnd() && (iFindFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition()) >= 0 && (viewFindViewByPosition = this.a.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
            int i5 = ((ViewGroup.MarginLayoutParams) viewFindViewByPosition.getLayoutParams()).topMargin;
            int top = viewFindViewByPosition.getTop();
            UIUtils.getScreenHeight(C1740710vI2.LIZJ());
            if (top > i5) {
                this.a.offsetChildrenVertical(i5 - top);
                this.a.setStackFromEnd(false);
            }
        }
    }
}
