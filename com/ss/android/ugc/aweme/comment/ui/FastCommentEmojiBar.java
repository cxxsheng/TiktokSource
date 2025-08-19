package com.ss.android.ugc.aweme.comment.ui;

import X.C0XNL;
import X.C1079600e5j;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FastCommentEmojiBar extends FrameLayout {
    public final View a;
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> b;
    public Integer c;
    public final Lazy d;

    public final void setHideAnimationRunning(boolean z) {
    }

    public final void setShouldHide(boolean z) {
    }

    private final C1079600e5j getMAdapter() {
        return (C1079600e5j) this.d.getValue();
    }

    public final void setOnEmojiClickListener(Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> function3) {
        this.b = function3;
    }

    public final void setItemResource(int i) {
        this.c = Integer.valueOf(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.FastCommentEmojiBar", "com_ss_android_ugc_aweme_comment_ui_FastCommentEmojiBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastCommentEmojiBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d042a, this);
        this.a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hl4);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(321));
        recyclerView.setAdapter(getMAdapter());
        final Context context2 = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.comment.ui.FastCommentEmojiBar$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
    }

    public static void LIZ(FastCommentEmojiBar fastCommentEmojiBar, List list) {
        fastCommentEmojiBar.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            fastCommentEmojiBar.a.setVisibility(8);
            return;
        }
        fastCommentEmojiBar.a.setVisibility(0);
        fastCommentEmojiBar.getMAdapter().d = fastCommentEmojiBar.b;
        C1079600e5j mAdapter = fastCommentEmojiBar.getMAdapter();
        mAdapter.getClass();
        ((ArrayList) mAdapter.b).clear();
        ((ArrayList) mAdapter.b).addAll(list);
        mAdapter.notifyDataSetChanged();
        fastCommentEmojiBar.getMAdapter().c = fastCommentEmojiBar.c;
    }
}
