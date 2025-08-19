package com.ss.android.ugc.aweme.discover.widget;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.ViewOnClickListenerC1258304pO;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.view.CommentTextView;
import defpackage.v2;

/* loaded from: classes13.dex */
public final class SearchCommentTextView extends CommentTextView {
    public ViewOnClickListenerC1258304pO v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.view.CommentTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ViewOnClickListenerC1258304pO viewOnClickListenerC1258304pO;
        this.w = false;
        if (!super.onTouchEvent(motionEvent) && !this.w) {
            z = false;
        } else {
            z = true;
        }
        if (motionEvent != null && motionEvent.getActionMasked() == 1 && (viewOnClickListenerC1258304pO = this.v) != null) {
            viewOnClickListenerC1258304pO.b = this.w;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchCommentTextView", "com_ss_android_ugc_aweme_discover_widget_SearchCommentTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0E4J] */
    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        ViewOnClickListenerC1258304pO viewOnClickListenerC1258304pO;
        if (onClickListener == null) {
            viewOnClickListenerC1258304pO = null;
        } else {
            viewOnClickListenerC1258304pO = new ViewOnClickListenerC1258304pO(this, onClickListener);
        }
        this.v = viewOnClickListenerC1258304pO;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC1258304pO = new C0E4J(this, viewOnClickListenerC1258304pO);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC1258304pO = new OnClickListenerDelegate(this, viewOnClickListenerC1258304pO);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(viewOnClickListenerC1258304pO);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public SearchCommentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
