package com.ss.android.ugc.aweme.shortvideo.cocreate.ui;

import X.C05Q5;
import X.C05Q6;
import X.C0XNL;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cocreate.ui.CoCreatorRoleSelectRecyclerView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CoCreatorRoleSelectRecyclerView extends RecyclerView {
    public final LayoutInflater a;
    public final List<C05Q6> b;
    public Function1<? super Integer, Unit> c;
    public boolean d;

    public final void setDrawLastItemDivLine(boolean z) {
        this.d = z;
    }

    public final void setOnItemClickListener(Function1<? super Integer, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.c = function;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.ui.CoCreatorRoleSelectRecyclerView", "com_ss_android_ugc_aweme_shortvideo_cocreate_ui_CoCreatorRoleSelectRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoCreatorRoleSelectRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorRoleSelectRecyclerView(final Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LayoutInflater.from(context);
        this.b = new ArrayList();
        setAdapter(new RecyclerView.Adapter<C05Q5>() { // from class: X.05Q4
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a.b).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.a, R.layout.__res_0x7f0d1f17, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C05Q5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                C05Q5 holder = (C05Q5) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C05Q6 c05q6 = (C05Q6) ((ArrayList) this.a.b).get(i2);
                if (StringExtKt.isNotNullOrEmpty(c05q6.LIZ)) {
                    holder.a.setText(c05q6.LIZ);
                    C1373670lk2.LJI(holder.a);
                } else {
                    DuxTextView duxTextView = holder.a;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(8);
                    }
                }
                if (StringExtKt.isNotNullOrEmpty(c05q6.LIZIZ)) {
                    holder.b.setText(c05q6.LIZIZ);
                    C1373670lk2.LJI(holder.b);
                } else {
                    DuxTextView duxTextView2 = holder.b;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(8);
                    }
                }
                if (StringExtKt.isNotNullOrEmpty(c05q6.LIZJ)) {
                    holder.c.setText(c05q6.LIZJ);
                    C1373670lk2.LJI(holder.c);
                } else {
                    DuxTextView duxTextView3 = holder.c;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                }
                if (c05q6.LIZLLL) {
                    C1373670lk2.LJI(holder.d);
                } else {
                    DuxRadio duxRadio = holder.d;
                    if (duxRadio != null) {
                        duxRadio.setVisibility(8);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i2, this.a, 48));
            }
        });
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06072c);
        addItemDecoration(new RecyclerView.ItemDecoration(this, context, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor) { // from class: X.05RK
            public final Paint a;
            public final int b;
            public final int c;
            public final int d;
            public final /* synthetic */ CoCreatorRoleSelectRecyclerView e;

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.e = this;
                Paint paint = new Paint();
                this.a = paint;
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                paint.setStyle(Paint.Style.FILL);
                float f = context.getResources().getDisplayMetrics().density;
                this.b = (int) (0.5f * f);
                int i2 = (int) (16 * f);
                this.c = i2;
                this.d = i2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childCount = this.e.d ? parent.getChildCount() : parent.getChildCount() - 1;
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    c.drawRect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() - this.d, r3 + this.b, this.a);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                Intrinsics.checkNotNull(parent.getAdapter());
                if (childAdapterPosition < r0.getItemCount() - 1) {
                    outRect.bottom = this.b;
                }
            }
        });
    }
}
