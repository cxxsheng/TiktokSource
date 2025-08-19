package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import X.C04AS;
import X.C0Z8X;
import X.C1167730gNs;
import X.C1191550h0I;
import X.C1191700h0X;
import X.C178100fY;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchAiBottomEntrancePresenter extends QPresenter {
    public static final int e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 616));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 618));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 615));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 617));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Resources.NotFoundException {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        TextView textView;
        if (!(qModel instanceof C1191700h0X)) {
            return;
        }
        C1191700h0X c1191700h0X = (C1191700h0X) qModel;
        RemoteImageView remoteImageView = (RemoteImageView) this.a.getValue();
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
            if (C0Z8X.LIZ(getQContext().context())) {
                String strLIZ = c1191700h0X.LIZ();
                if (strLIZ != null && strLIZ.length() > 0) {
                    FrescoHelper.bindImage(remoteImageView, c1191700h0X.LIZ());
                }
            } else {
                String strLJ = c1191700h0X.LJ();
                if (strLJ != null && strLJ.length() > 0) {
                    FrescoHelper.bindImage(remoteImageView, c1191700h0X.LJ());
                }
            }
        }
        String strLJIIJJI = c1191700h0X.LJIIJJI();
        if (strLJIIJJI != null && strLJIIJJI.length() > 0 && (textView = (TextView) this.b.getValue()) != null) {
            textView.setText(strLJIIJJI);
        }
        if (C178100fY.LIZ) {
            int dimensionPixelOffset = getQContext().context().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070a0c);
            int dimensionPixelOffset2 = getQContext().context().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070a0a);
            ViewGroup.LayoutParams layoutParams3 = getView().getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.height = (dimensionPixelOffset2 * 2) + dimensionPixelOffset;
                layoutParams2.width = -2;
                layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - dimensionPixelOffset2;
                int i = f - dimensionPixelOffset2;
                layoutParams2.rightMargin = i;
                layoutParams2.leftMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams2);
            }
            View view = getView();
            int i2 = e;
            view.setPadding(dimensionPixelOffset2, i2, dimensionPixelOffset2, i2);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{T(c1191700h0X, dimensionPixelOffset, dimensionPixelOffset2), ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f085699)});
            getView().setLayerType(1, null);
            ViewCompat.setBackground(getView(), layerDrawable);
            View view2 = (View) this.c.getValue();
            if (view2 != null) {
                float f2 = 11;
                view2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
            View view3 = (View) this.a.getValue();
            if (view3 != null) {
                ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
                if (layoutParams4 != null) {
                    float f3 = 26;
                    layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams4);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            DuxTextView duxTextView = (DuxTextView) this.b.getValue();
            if (duxTextView != null) {
                duxTextView.setTextSize(15.0f);
            }
        } else {
            int dimensionPixelOffset3 = getQContext().context().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070a0b);
            int dimensionPixelOffset4 = getQContext().context().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070a0a);
            ViewGroup.LayoutParams layoutParams5 = getView().getLayoutParams();
            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.height = (dimensionPixelOffset4 * 2) + dimensionPixelOffset3;
                layoutParams.width = -2;
                layoutParams.bottomMargin = g - dimensionPixelOffset4;
                int i3 = f - dimensionPixelOffset4;
                layoutParams.rightMargin = i3;
                layoutParams.leftMargin = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams);
            }
            View view4 = getView();
            int i4 = e;
            view4.setPadding(dimensionPixelOffset4, i4, dimensionPixelOffset4, i4);
            LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{T(c1191700h0X, dimensionPixelOffset3, dimensionPixelOffset4), ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f085698)});
            getView().setLayerType(1, null);
            ViewCompat.setBackground(getView(), layerDrawable2);
        }
        SearchAiBottomVM searchAiBottomVM = (SearchAiBottomVM) this.d.getValue();
        if (searchAiBottomVM != null && searchAiBottomVM.f != null) {
            C1191550h0I.LIZJ(getQContext(), "click_close", null, c1191700h0X.l);
        }
    }

    public final C04AS T(C1191700h0X c1191700h0X, int i, int i2) {
        C1167730gNs c1167730gNs = new C1167730gNs();
        c1167730gNs.LJFF[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.BGPrimary);
        if (C0Z8X.LIZ(getQContext().context())) {
            List<String> listLIZLLL = c1191700h0X.LIZLLL();
            if (listLIZLLL != null && listLIZLLL.size() >= 2) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(ColorUtils.rgbaStrToArgbInt((String) it.next(), -65536)));
                }
                int[] bgColor = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                Intrinsics.checkNotNullParameter(bgColor, "bgColor");
                c1167730gNs.LJFF = bgColor;
                c1167730gNs.LJIIIIZZ = new RectF(1.0f, 1.0f, 0.0f, 0.0f);
            }
        } else {
            List<String> listLIZJ = c1191700h0X.LIZJ();
            if (listLIZJ != null && listLIZJ.size() >= 2) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                Iterator<T> it2 = listLIZJ.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(ColorUtils.rgbaStrToArgbInt((String) it2.next(), -65536)));
                }
                int[] bgColor2 = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                Intrinsics.checkNotNullParameter(bgColor2, "bgColor");
                c1167730gNs.LJFF = bgColor2;
                c1167730gNs.LJIIIIZZ = new RectF(1.0f, 1.0f, 0.0f, 0.0f);
            }
        }
        c1167730gNs.LIZ = i;
        c1167730gNs.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f061811);
        c1167730gNs.LIZJ = i2;
        c1167730gNs.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return c1167730gNs.LIZ();
    }
}
