package com.ss.android.ugc.aweme.im.feedguide.unreadshare.view;

import X.C0XNL;
import X.C1079590e5i;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEmojiBar extends FrameLayout {
    public final View a;
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> b;
    public final Lazy c;

    private final C1079590e5i getMAdapter() {
        return (C1079590e5i) this.c.getValue();
    }

    public final void setOnEmojiClickListener(Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> function3) {
        this.b = function3;
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1079590e5i mAdapter = getMAdapter();
        mAdapter.getClass();
        mAdapter.d = enterFrom;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.unr.v.CommentEmojiBar", "com_ss_android_ugc_aweme_im_feedguide_unreadshare_view_CommentEmojiBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<? extends CommentEmoji> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        getMAdapter().c = this.b;
        C1079590e5i mAdapter = getMAdapter();
        mAdapter.getClass();
        ((ArrayList) mAdapter.b).clear();
        ((ArrayList) mAdapter.b).addAll(list);
        mAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentEmojiBar(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d10d0, this);
        this.a = viewInflate;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hl4);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(486));
        recyclerView.setAdapter(getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiBar$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            Intrinsics.checkNotNull(recyclerView);
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            UnitExtensionKt.setMargins(recyclerView, 0, 0, eCDensityUtil.getDp(6), 0);
            IMExtKt.LJIIL(eCDensityUtil.getDp(6), recyclerView);
        }
    }
}
