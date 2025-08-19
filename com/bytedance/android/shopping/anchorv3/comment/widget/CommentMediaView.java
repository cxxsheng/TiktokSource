package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0DS6;
import X.C0XNL;
import X.InterfaceC20565515So;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentMediaView extends FrameLayout {
    public final RecyclerView a;
    public InterfaceC20565515So b;
    public CommentNodeVO c;
    public int d;
    public int e;
    public final HashSet<Integer> f;
    public long g;
    public final boolean h;

    public final int getItemHeight() {
        return this.e;
    }

    public final int getViewTopInScreen() {
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        return iArr[1];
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentMediaView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1;
        this.e = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702cd);
        this.f = new HashSet<>();
        this.h = C0DS6.LIZ();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cff, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ea4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r30, java.util.List r31, java.util.List r32, java.util.List r33, final X.InterfaceC20565515So r34, final com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO r35, final int r36, X.C20567415Th r37, final kotlin.jvm.functions.Function0 r38, final kotlin.jvm.functions.Function0 r39, final X.InterfaceC549920Lal r40, final boolean r41) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.comment.widget.CommentMediaView.LIZ(boolean, java.util.List, java.util.List, java.util.List, X.15So, com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO, int, X.15Th, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, X.0Lal, boolean):void");
    }
}
