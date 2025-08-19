package com.ss.android.ugc.aweme.notification.general.view;

import X.C1034140cuP;
import X.C1291504uk;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NoticeTypeFilterListPopupWindow extends PopupWindow {
    public final Function2<C1034140cuP, Boolean, Unit> LIZ;
    public RecyclerView LIZIZ;
    public View LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Lazy LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NoticeTypeFilterListPopupWindow(Context context, Function2<? super C1034140cuP, ? super Boolean, Unit> select) throws Throwable {
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Drawable drawableMutate2;
        GradientDrawable gradientDrawable2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(select, "select");
        this.LIZ = select;
        this.LIZLLL = 21;
        this.LJ = C1291504uk.LIZ(352);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 666));
        this.LJFF = lazy;
        GradientDrawable gradientDrawable3 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0554, null, false);
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.io5);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b0w);
        setWidth(-1);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent)));
        setOutsideTouchable(true);
        setTouchable(true);
        setFocusable(false);
        setAnimationStyle(R.style.__res_0x7f120b1a);
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3273));
        }
        RecyclerView recyclerView = this.LIZIZ;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) lazy.getValue());
        }
        RecyclerView recyclerView3 = this.LIZIZ;
        if (recyclerView3 != null) {
            final int dp = DimensUtilKt.getDp(Float.valueOf(12.0f));
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(dp) { // from class: X.05RI
                public final int a = 3;
                public final int b;

                {
                    this.b = dp;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2) % this.a;
                    outRect.top = this.b;
                    if (childAdapterPosition != 0) {
                        if (childAdapterPosition != 1) {
                            if (childAdapterPosition == 2) {
                                outRect.left = C1291504uk.LIZ(0);
                                outRect.right = C1291504uk.LIZ(16);
                                return;
                            }
                            return;
                        }
                        outRect.left = C1291504uk.LIZ(8);
                        outRect.right = C1291504uk.LIZ(0);
                        return;
                    }
                    outRect.left = C1291504uk.LIZ(16);
                    outRect.right = C1291504uk.LIZ(0);
                }
            });
        }
        if (GeneralNoticeCompactStyleExperiment.LIZ(null)) {
            RecyclerView recyclerView4 = this.LIZIZ;
            if (recyclerView4 != null) {
                Drawable background = recyclerView4.getBackground();
                if (background != null) {
                    drawableMutate2 = background.mutate();
                } else {
                    drawableMutate2 = null;
                }
                if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate2) != null) {
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004));
                    } else {
                        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060123));
                    }
                    gradientDrawable3 = gradientDrawable2;
                }
                recyclerView4.setBackground(gradientDrawable3);
                return;
            }
            return;
        }
        if (!IMInternalProxy.get().getExperimentService().LLIIII()) {
            return;
        }
        int iLLFZ = IMInternalProxy.get().getExperimentService().LLFZ();
        RecyclerView recyclerView5 = this.LIZIZ;
        if (recyclerView5 == null) {
            return;
        }
        Drawable background2 = recyclerView5.getBackground();
        if (background2 != null) {
            drawableMutate = background2.mutate();
        } else {
            drawableMutate = null;
        }
        if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
            gradientDrawable.setColor(iLLFZ);
            gradientDrawable3 = gradientDrawable;
        }
        recyclerView5.setBackground(gradientDrawable3);
    }
}
