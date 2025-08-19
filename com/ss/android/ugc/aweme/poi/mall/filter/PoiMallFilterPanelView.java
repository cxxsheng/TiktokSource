package com.ss.android.ugc.aweme.poi.mall.filter;

import X.C2151508Og;
import X.InterfaceC2151608Oh;
import X.InterfaceC2249108ko;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.mall.filter.PoiMallFilterPanelView;
import com.ss.android.ugc.aweme.poi.mall.model.FilterLevel;
import com.ss.android.ugc.aweme.poi.mall.model.MallFilterStruct;
import com.ss.android.ugc.aweme.poi.mall.model.SelectorType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PoiMallFilterPanelView extends PopupWindow {
    public final Context LIZ;
    public final RecyclerView LIZIZ;
    public final RecyclerView LIZJ;
    public final LinearLayout LIZLLL;
    public C2151508Og LJ;
    public C2151508Og LJFF;
    public InterfaceC2249108ko LJI;
    public int LJII;
    public SelectorType LJIIIIZZ;
    public int LJIIIZ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LIZIZ(false);
    }

    public static final class SelectorLayoutManager extends LinearLayoutManager {
        public SelectorLayoutManager(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void setMeasuredDimension(Rect rect, int i, int i2) {
            super.setMeasuredDimension(rect, i, View.MeasureSpec.makeMeasureSpec(DimensUtilKt.LIZ(384), Integer.MIN_VALUE));
        }
    }

    public static void LIZ(PoiMallFilterPanelView poiMallFilterPanelView) {
        super.dismiss();
    }

    public final void LIZLLL(final List<MallFilterStruct> list) {
        C2151508Og c2151508Og = this.LJ;
        if (c2151508Og == null) {
            final C2151508Og c2151508Og2 = new C2151508Og();
            c2151508Og2.LLLLIL(list, list, FilterLevel.FIRST_LEVEL);
            c2151508Og2.c = new InterfaceC2151608Oh() { // from class: X.08kh
                @Override // X.InterfaceC2151608Oh
                public final void LIZ(View target, MallFilterStruct item) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    boolean z = true;
                    if (this.LIZ.LJII != 1) {
                        z = false;
                    }
                    if (z && item.getChildOptions() != null) {
                        c2151508Og2.notifyDataSetChanged();
                        this.LIZ.LJ(item.getChildOptions(), list);
                        InterfaceC2249108ko interfaceC2249108ko = this.LIZ.LJI;
                        if (interfaceC2249108ko != null) {
                            interfaceC2249108ko.LIZ(item, null);
                            return;
                        }
                        return;
                    }
                    InterfaceC2249108ko interfaceC2249108ko2 = this.LIZ.LJI;
                    if (interfaceC2249108ko2 == null) {
                        return;
                    }
                    interfaceC2249108ko2.LIZ(item, null);
                }
            };
            this.LJ = c2151508Og2;
            this.LIZIZ.setAdapter(c2151508Og2);
            this.LIZIZ.setLayoutManager(new SelectorLayoutManager(this.LIZ));
            return;
        }
        c2151508Og.LLLLIL(list, list, FilterLevel.FIRST_LEVEL);
        c2151508Og.notifyDataSetChanged();
        this.LIZIZ.scrollToPosition(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallFilterPanelView(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2968, (ViewGroup) null));
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.t6j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.t6k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.t6l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIIZZ = SelectorType.NONE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getContentView(), new ACListenerS40S0100000_2(this, 3384));
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R.style.__res_0x7f120a0e);
        setFocusable(false);
        setOutsideTouchable(false);
    }

    public final void LIZIZ(final boolean z) {
        int height;
        int i;
        float f;
        if (z) {
            height = this.LJIIIZ;
        } else {
            height = this.LIZLLL.getHeight();
        }
        int[] iArr = new int[2];
        if (z) {
            i = 0;
        } else {
            i = height;
        }
        iArr[0] = i;
        if (!z) {
            height = 0;
        }
        iArr[1] = height;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 144));
        View contentView = getContentView();
        float[] fArr = new float[2];
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(contentView, "alpha", fArr);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.08kn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.getContentView().setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z2) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZLLL, layoutParams);
                    return;
                }
                PoiMallFilterPanelView poiMallFilterPanelView = this;
                poiMallFilterPanelView.getClass();
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    PoiMallFilterPanelView.LIZ(poiMallFilterPanelView);
                    return;
                }
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(poiMallFilterPanelView);
                }
                PoiMallFilterPanelView.LIZ(poiMallFilterPanelView);
            }
        });
        animatorSet.start();
    }

    public final void LJ(List<MallFilterStruct> list, List<MallFilterStruct> list2) {
        C2151508Og c2151508Og = this.LJFF;
        if (c2151508Og == null) {
            C2151508Og c2151508Og2 = new C2151508Og();
            c2151508Og2.LLLLIL(list, list2, FilterLevel.SECOND_LEVEL);
            c2151508Og2.c = new InterfaceC2151608Oh() { // from class: X.08kk
                @Override // X.InterfaceC2151608Oh
                public final void LIZ(View target, MallFilterStruct item) {
                    MallFilterStruct mallFilterStruct;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    PoiMallFilterPanelView poiMallFilterPanelView = this.LIZ;
                    InterfaceC2249108ko interfaceC2249108ko = poiMallFilterPanelView.LJI;
                    if (interfaceC2249108ko != null) {
                        C2151508Og c2151508Og3 = poiMallFilterPanelView.LJ;
                        if (c2151508Og3 != null) {
                            mallFilterStruct = c2151508Og3.d;
                        } else {
                            mallFilterStruct = null;
                        }
                        interfaceC2249108ko.LIZ(mallFilterStruct, item);
                    }
                }
            };
            this.LJFF = c2151508Og2;
            this.LIZJ.setAdapter(c2151508Og2);
            this.LIZJ.setLayoutManager(new SelectorLayoutManager(this.LIZ));
            return;
        }
        c2151508Og.LLLLIL(list, list2, FilterLevel.SECOND_LEVEL);
        c2151508Og.notifyDataSetChanged();
        this.LIZJ.scrollToPosition(0);
    }

    public final void LIZJ(SelectorType type, MallFilterStruct data, int i) {
        List<MallFilterStruct> arrayList;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJII = i;
        this.LJIIIIZZ = type;
        int iLIZ = 0;
        if (i == 1) {
            this.LIZIZ.getLayoutParams().width = UIUtils.getScreenWidth(this.LIZ) / 3;
            this.LIZJ.getLayoutParams().width = (UIUtils.getScreenWidth(this.LIZ) / 3) * 2;
            this.LIZJ.setVisibility(0);
            LIZLLL(data.getChildOptions());
            List<MallFilterStruct> childOptions = data.getChildOptions();
            if (childOptions != null) {
                for (MallFilterStruct mallFilterStruct : childOptions) {
                    if (mallFilterStruct.isSelected()) {
                        arrayList = mallFilterStruct.getChildOptions();
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        LJ(arrayList, data.getChildOptions());
                    }
                }
                arrayList = new ArrayList<>();
                LJ(arrayList, data.getChildOptions());
            } else {
                arrayList = new ArrayList<>();
                LJ(arrayList, data.getChildOptions());
            }
        } else {
            this.LIZIZ.getLayoutParams().width = -1;
            this.LIZJ.getLayoutParams().width = 0;
            this.LIZJ.setVisibility(4);
            LIZLLL(data.getChildOptions());
            LJ(new ArrayList(), null);
        }
        List<MallFilterStruct> childOptions2 = data.getChildOptions();
        if (childOptions2 != null) {
            int size = childOptions2.size() * 48;
            Iterator<MallFilterStruct> it = childOptions2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MallFilterStruct next = it.next();
                if (next.isSelected()) {
                    List<MallFilterStruct> childOptions3 = next.getChildOptions();
                    if (childOptions3 != null) {
                        iLIZ = childOptions3.size();
                    }
                    iLIZ *= 48;
                }
            }
            iLIZ = DimensUtilKt.LIZ(Integer.valueOf(RangesKt___RangesKt.coerceAtMost(Math.max(size, iLIZ), 384)));
        }
        this.LJIIIZ = iLIZ;
    }
}
