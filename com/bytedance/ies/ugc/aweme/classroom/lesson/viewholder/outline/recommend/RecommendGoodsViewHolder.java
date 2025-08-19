package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.recommend;

import X.AbstractC845430WzK;
import X.C842850WvA;
import X.C842870WvC;
import X.C843710WwY;
import X.C843810Wwi;
import X.C843850Wwm;
import X.C845170Wyu;
import X.C845180Wyv;
import X.InterfaceC842860WvB;
import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.classroom.bean.Goods;
import com.bytedance.ies.ugc.aweme.classroom.bean.GoodsPurchaseInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.Label;
import com.bytedance.ies.ugc.aweme.classroom.bean.LabelType;
import com.bytedance.ies.ugc.aweme.classroom.bean.Price;
import com.bytedance.ies.ugc.aweme.classroom.bean.PriceType;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.ClassroomPriceView;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class RecommendGoodsViewHolder extends AbstractC845430WzK<C845170Wyu> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 72));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 73));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 155));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 156));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 74));
    public final ViewModelLazy f;
    public final ViewModelLazy g;
    public C845170Wyu h;

    @Override // X.AbstractC845430WzK
    public final void onCellShow() {
        super.onCellShow();
        h2(false);
    }

    public RecommendGoodsViewHolder() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        int i = 0;
        this.f = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.g = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    public final void h2(boolean z) {
        Goods goods;
        int iIntValue;
        String str;
        long showPrice;
        int iIntValue2;
        String str2;
        Price price;
        C845170Wyu c845170Wyu = this.h;
        if (c845170Wyu != null && (goods = c845170Wyu.LIZ) != null) {
            Integer num = c845170Wyu.LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            C845170Wyu c845170Wyu2 = this.h;
            if (c845170Wyu2 != null) {
                str = c845170Wyu2.LIZIZ;
            } else {
                str = null;
            }
            Map commonParams = ((C843710WwY) this.f.getValue()).Zk1();
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            C842870WvC c842870WvC = new C842870WvC();
            c842870WvC.LJ(commonParams);
            String goodsIdStr = goods.getGoodsIdStr();
            Object arrayList = "";
            if (goodsIdStr == null) {
                goodsIdStr = "";
            }
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("goods_id", goodsIdStr, C842850WvA.LIZIZ);
            String defaultSkuIdStr = goods.getDefaultSkuIdStr();
            if (defaultSkuIdStr == null) {
                defaultSkuIdStr = "";
            }
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("sku_id", defaultSkuIdStr, C842850WvA.LIZIZ);
            String title = goods.getTitle();
            if (title == null) {
                title = "";
            }
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("course_name", title, C842850WvA.LIZIZ);
            c842870WvC.LIZ(iIntValue, "rank_index");
            GoodsPurchaseInfo purchaseInfo = goods.getPurchaseInfo();
            if (purchaseInfo != null && (price = purchaseInfo.getPrice()) != null) {
                showPrice = price.getShowPrice();
            } else {
                showPrice = -1;
            }
            c842870WvC.LIZIZ(showPrice, "price");
            c842870WvC.LIZIZ(goods.getStudentNumber(), "learning_students");
            Integer bizType = goods.getBizType();
            if (bizType != null) {
                iIntValue2 = bizType.intValue();
            } else {
                iIntValue2 = 0;
            }
            c842870WvC.LIZ(iIntValue2, "card_type");
            List<Label> labels = goods.getLabels();
            if (labels != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(labels, 10));
                Iterator<T> it = labels.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Label) it.next()).getText());
                }
            }
            c842870WvC.LIZJ(arrayList, "card_tag");
            if (z) {
                str2 = "click";
            } else {
                str2 = "show";
            }
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("event_type", str2, C842850WvA.LIZIZ);
            if (str != null) {
                InterfaceC842860WvB.LIZ.getClass();
                c842870WvC.LIZLLL("impr_id", str, C842850WvA.LIZIZ);
            }
            C843850Wwm.LIZ("ep_course_card", c842870WvC.LIZ);
        }
    }

    @Override // X.AbstractC845430WzK
    public final void onVisiblePercentageChanged(float f, float f2) {
        if (((ClassroomPageState) ((BaseStateViewModel) this.g.getValue()).hl1()).getCurrentLesson() != null) {
            super.onVisiblePercentageChanged(f, f2);
        } else {
            super.onVisiblePercentageChanged(0.0f, 0.0f);
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d06ae, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        String strValueOf;
        Price price;
        List<Label> listTake;
        int i2;
        C845170Wyu item = (C845170Wyu) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.h = item;
        super.onBind(item, i, list);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS29S0200000_16(item, this, 19));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C843810Wwi.LIZ(item.LIZ.getSquareCover()));
        lightenImageRequestBuilderLoad.into((SmartImageView) this.a.getValue());
        lightenImageRequestBuilderLoad.display();
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) this.a.getValue()).getHierarchy();
        RoundingParams roundingParams = genericDraweeHierarchy.getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        genericDraweeHierarchy.setRoundingParams(roundingParams);
        ((TextView) this.b.getValue()).setText(item.LIZ.getTitle());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.c.getValue());
        List<Label> labels = item.LIZ.getLabels();
        if (labels != null && (listTake = CollectionsKt___CollectionsKt.take(labels, 2)) != null) {
            for (Label label : listTake) {
                if (label.getLabelType() == LabelType.CourseTrial.getValue()) {
                    i2 = R.layout.__res_0x7f0d06a0;
                } else {
                    i2 = R.layout.__res_0x7f0d069f;
                }
                View viewInflate = LayoutInflater.from(getContext()).inflate(i2, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.dux.tag.DuxTagNew");
                TextView textView = (TextView) viewInflate;
                String text = label.getText();
                if (text != null && text.length() > 0) {
                    ViewExtensionsKt.LJIIIIZZ(textView);
                    textView.setText(text);
                    ViewGroup viewGroup = (ViewGroup) this.c.getValue();
                    LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-2, -2);
                    layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    viewGroup.addView(textView, layoutParams);
                }
            }
        }
        GoodsPurchaseInfo purchaseInfo = item.LIZ.getPurchaseInfo();
        if (purchaseInfo != null && (price = purchaseInfo.getPrice()) != null) {
            int priceType = price.getPriceType();
            if (priceType == PriceType.Coupon.getValue()) {
                ((ClassroomPriceView) this.d.getValue()).LJ(price.getShowPrice(), Long.valueOf(price.getShowPrice()), "券后");
            } else if (priceType == PriceType.SecKill.getValue()) {
                ((ClassroomPriceView) this.d.getValue()).LJ(price.getShowPrice(), Long.valueOf(price.getShowPrice()), "秒杀");
            } else {
                ((ClassroomPriceView) this.d.getValue()).LJ(price.getShowPrice(), null, "券后");
            }
        }
        TextView textView2 = (TextView) this.e.getValue();
        Context context = this.itemView.getContext();
        Object[] objArr = new Object[1];
        long studentNumber = item.LIZ.getStudentNumber();
        if (studentNumber >= 100000) {
            strValueOf = "10万+";
        } else if (studentNumber >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#");
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
            String str = decimalFormat.format(studentNumber / 10000.0d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((char) 19975);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(studentNumber);
        }
        objArr[0] = strValueOf;
        textView2.setText(context.getString(R.string.__res_0x7f111451, objArr));
    }
}
