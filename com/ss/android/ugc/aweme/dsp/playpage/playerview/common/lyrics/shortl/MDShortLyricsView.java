package com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.shortl;

import X.AbstractC1363220lTB;
import X.C0XNL;
import X.C1362500lS1;
import X.C1362540lS5;
import X.C1362600lSB;
import X.C1363190lT8;
import X.InterfaceC1362590lSA;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.InterceptorRecyclerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MDShortLyricsView extends AbstractC1363220lTB {
    public InterfaceC1362590lSA u;

    public final InterfaceC1362590lSA getMLyricsObserver() {
        return this.u;
    }

    @Override // X.AbstractC1363220lTB
    public Class<? extends C1363190lT8> getViewModelClass() {
        return C1362600lSB.class;
    }

    @Override // X.AbstractC1363220lTB
    public Integer getFadingEdgeLength() {
        return Integer.valueOf((int) UIUtils.dip2Px(getContext(), 10.0f));
    }

    public final void setMLyricsObserver(InterfaceC1362590lSA interfaceC1362590lSA) {
        this.u = interfaceC1362590lSA;
    }

    @Override // X.AbstractC1363220lTB, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.shortl.MDShortLyricsView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_shortl_MDShortLyricsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1363220lTB
    public final Integer LJ(int i) {
        ArrayList<C1362540lS5> arrayList;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        View viewFindViewByPosition;
        C1362500lS1 mAdapter = getMAdapter();
        if (mAdapter != null && (arrayList = mAdapter.c) != null) {
            InterceptorRecyclerView mLyricsRlv = getMLyricsRlv();
            if (mLyricsRlv != null) {
                layoutManager = mLyricsRlv.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) >= arrayList.size() || i >= arrayList.size() || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) == null) {
                return null;
            }
            int iAbs = Math.abs(viewFindViewByPosition.getTop());
            int i2 = 0;
            if (iFindFirstVisibleItemPosition > 0) {
                List<C1362540lS5> listSubList = arrayList.subList(0, iFindFirstVisibleItemPosition);
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                Iterator<T> it = listSubList.iterator();
                while (it.hasNext()) {
                    iAbs += ((C1362540lS5) it.next()).LIZJ;
                }
            }
            if (i > 0) {
                List<C1362540lS5> listSubList2 = arrayList.subList(0, i);
                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                Iterator<T> it2 = listSubList2.iterator();
                while (it2.hasNext()) {
                    i2 += ((C1362540lS5) it2.next()).LIZJ;
                }
            }
            return Integer.valueOf(i2 - iAbs);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDShortLyricsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
