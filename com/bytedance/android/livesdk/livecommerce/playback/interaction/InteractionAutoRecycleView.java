package com.bytedance.android.livesdk.livecommerce.playback.interaction;

import X.C0XNL;
import X.C292080BQd;
import X.C292110BQg;
import X.C337470D4s;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.livesdk.livecommerce.playback.interaction.InteractionAutoRecycleView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractionAutoRecycleView extends RecyclerView {
    public final List<C292110BQg> a;
    public final Lazy b;
    public final C292080BQd c;

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return super.getTopFadingEdgeStrength();
    }

    public final Handler getMHandler() {
        return (Handler) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.int1.InteractionAutoRecycleView", "com_bytedance_android_livesdk_livecommerce_playback_interaction_InteractionAutoRecycleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDataWithAutoScroll(List<C292110BQg> list) {
        if (list != null) {
            ((ArrayList) this.a).clear();
            ((ArrayList) this.a).addAll(list);
            RecyclerView.Adapter adapter = getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            C337470D4s.LJ(this);
            QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
            getMHandler().postDelayed(new Runnable() { // from class: X.0BQZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int itemCount;
                    RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    setTargetPosition(linearLayoutManager.findLastVisibleItemPosition() + 1);
                    int targetPosition = getTargetPosition();
                    RecyclerView.Adapter adapter2 = this.a.getAdapter();
                    if (adapter2 != null) {
                        itemCount = adapter2.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (targetPosition < itemCount) {
                        linearLayoutManager.startSmoothScroll(this.a.c);
                        this.a.getMHandler().postDelayed(this, 1500L);
                    }
                }
            }, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0BQd] */
    public InteractionAutoRecycleView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = LazyKt__LazyJVMKt.lazy((InteractionAutoRecycleView$mHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.playback.interaction.InteractionAutoRecycleView$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "InteractionAutoRecycleView$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        setLayoutManager(new LinearLayoutManager(context));
        this.c = new LinearSmoothScroller(context) { // from class: X.0BQd
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return 1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                if (displayMetrics == null) {
                    return super.calculateSpeedPerPixel(displayMetrics);
                }
                return 300.0f / displayMetrics.densityDpi;
            }
        };
        setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(this, arrayList) { // from class: X.0BQe
            public final List<C292110BQg> a;
            public final int b;
            public final /* synthetic */ InteractionAutoRecycleView c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                if (((ArrayList) this.c.a).size() >= 4) {
                    return UserPublishActiveness.INVALID_VALUE;
                }
                return this.a.size() + 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i == 0) {
                    return 0;
                }
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "itemList");
                this.c = this;
                this.a = arrayList;
                this.b = 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == 0) {
                    View view = new View(this.c.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                    return new RecyclerView.ViewHolder(view) { // from class: X.0BQa
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(view);
                            Intrinsics.checkNotNullParameter(view, "itemView");
                        }
                    };
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0db1, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0BQf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof C292100BQf) {
                    boolean z = true;
                    if ((!this.a.isEmpty()) && i > 0) {
                        C292110BQg item = this.a.get((i - 1) % this.a.size());
                        holder.getClass();
                        Intrinsics.checkNotNullParameter(item, "item");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.pc9);
                        List<String> list = item.LIZJ;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.mll);
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.mlm);
                                Intrinsics.checkNotNull(genericDraweeView);
                                ImageHelper.LJ(genericDraweeView, list.get(0), null, null, null, 120);
                                if (list.size() > 1) {
                                    imageView.setVisibility(0);
                                    genericDraweeView.setTranslationZ(1.0f);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.mlm);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                    ImageHelper.LJ((GenericDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, list.get(1), null, null, null, 120);
                                } else {
                                    imageView.setVisibility(8);
                                }
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._2ij_res_0x7f0ab963);
                        textView.setText(item.LIZIZ);
                        int i2 = item.LIZ;
                        if (i2 == 2 || i2 == 1) {
                            z = false;
                        }
                        textView.setSingleLine(z);
                    }
                }
            }
        });
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(UtilityKotlinExtentionsKt.LIZJ(26));
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BNt
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.bottom = UtilityKotlinExtentionsKt.LIZJ(4);
            }
        });
    }
}
