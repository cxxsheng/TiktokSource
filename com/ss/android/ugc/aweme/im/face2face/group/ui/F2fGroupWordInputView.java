package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.AbstractC1376060lnt;
import X.C0XNL;
import X.C1278604sf;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupWordInputView extends AbstractC1376060lnt implements ViewTreeObserver.OnGlobalLayoutListener {
    public C1278604sf l;

    @Override // X.AbstractC1376060lnt
    public int getLayout() {
        return R.layout.__res_0x7f0d1315;
    }

    public final C1278604sf getAdapter() {
        return this.l;
    }

    @Override // X.AbstractC1376060lnt
    public final void LIZIZ() {
        ViewTreeObserver viewTreeObserver;
        getRcvPwdInput().setLayoutManager(new GridLayoutManager(getContext(), 2));
        RecyclerView rcvPwdInput = getRcvPwdInput();
        if (rcvPwdInput != null && (viewTreeObserver = rcvPwdInput.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
        C1278604sf c1278604sf = new C1278604sf();
        this.l = c1278604sf;
        c1278604sf.d = new ALambdaS966S0100000_29(this, 17);
        getRcvPwdInput().setAdapter(this.l);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        List<String> arrayList;
        ViewTreeObserver viewTreeObserver;
        RecyclerView rcvPwdInput = getRcvPwdInput();
        if (rcvPwdInput != null && (viewTreeObserver = rcvPwdInput.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
        int measuredHeight = getRcvPwdInput().getMeasuredHeight() / 4;
        int i = (measuredHeight * 92) / 104;
        int i2 = measuredHeight - i;
        C1278604sf c1278604sf = this.l;
        if (c1278604sf != null) {
            c1278604sf.a = i;
        }
        getRcvPwdInput().addItemDecoration(new GridSpacingItemDecoration(2, i2, false));
        C1278604sf c1278604sf2 = this.l;
        if (c1278604sf2 != null) {
            EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = getParams().getHlgParamsFor2023();
            if (hlgParamsFor2023 == null || (arrayList = hlgParamsFor2023.getWorkList()) == null) {
                arrayList = new ArrayList<>();
            }
            ((ArrayList) c1278604sf2.c).clear();
            ((ArrayList) c1278604sf2.c).addAll(arrayList);
            c1278604sf2.notifyDataSetChanged();
        }
    }

    public final void setAdapter(C1278604sf c1278604sf) {
        this.l = c1278604sf;
    }

    @Override // X.AbstractC1376060lnt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupWordInputView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupWordInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGroupWordInputView(Context context, EnterF2fParams params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
