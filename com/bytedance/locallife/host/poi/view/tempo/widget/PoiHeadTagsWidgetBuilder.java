package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.AbstractC1870310yf4;
import X.C1872510yic;
import X.C1878330ys0;
import X.InterfaceC1870010yea;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870810yfs;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.host.poi.view.tempo.widget.PoiHonorTag;
import com.bytedance.locallife.host.poi.view.tempo.widget.PoiRank;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiHeadTagsWidgetBuilder extends C1872510yic {
    public PoiHeadTagsWidgetBuilder() {
        super("poi-head-tags");
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, "honor-tags", new InterfaceC1870810yfs() { // from class: X.0yiG
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (obj != null && (obj instanceof ArrayList)) {
                    String json = GsonProtectorUtils.toJson(C1007840cDz.LIZIZ(), obj);
                    if ((viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                        Object objLIZ = C1007840cDz.LIZ(json, PoiHonorTag[].class);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                        c1878330ys0.setHonorTags$locallife_impl_release(ArraysKt___ArraysKt.toList((Object[]) objLIZ));
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "poi-ranks", new InterfaceC1870810yfs() { // from class: X.0yiH
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (obj != null && (obj instanceof ArrayList)) {
                    String json = GsonProtectorUtils.toJson(C1007840cDz.LIZIZ(), obj);
                    if ((viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                        Object objLIZ = C1007840cDz.LIZ(json, PoiRank[].class);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                        c1878330ys0.setPoiRanks$locallife_impl_release(ArraysKt___ArraysKt.toList((Object[]) objLIZ));
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "item-margin", new InterfaceC1870010yea() { // from class: X.0yiA
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (num2 != null && (viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setItemMargin$locallife_impl_release(num2.intValue());
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "rows-margin", new InterfaceC1870010yea() { // from class: X.0yiB
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (num2 != null && (viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setRowsMargin$locallife_impl_release(num2.intValue());
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "max-lines", new InterfaceC1870010yea() { // from class: X.0yiC
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (num2 != null && (viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setMaxLines$locallife_impl_release(num2.intValue());
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "tag-row-height", new InterfaceC1870010yea() { // from class: X.0yiD
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1878330ys0 c1878330ys0;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (num2 != null && (viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setTagRowHeight$locallife_impl_release(num2.intValue());
                }
            }
        });
        LJIIIIZZ("onTagExposure", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$7
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1878330ys0 c1878330ys0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setOnTagExposureListener(new Function2<String, Integer, Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$7.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                            String scene = str;
                            int iIntValue = num.intValue();
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            function.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("tagIndex", Integer.valueOf(iIntValue))));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        LJIIIIZZ("onTagClick", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$8
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1878330ys0 c1878330ys0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setOnTagClickListener(new Function2<String, Integer, Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$8.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                            String scene = str;
                            int iIntValue = num.intValue();
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            function.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("tagIndex", Integer.valueOf(iIntValue))));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        LJIIIIZZ("onTagViewScroll", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$9
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1878330ys0 c1878330ys0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1878330ys0) && (c1878330ys0 = (C1878330ys0) viewLJIILL) != null) {
                    c1878330ys0.setOnTagViewScrollListener(new Function0<Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiHeadTagsWidgetBuilder$initWidget$9.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            function.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PoiHeadTagsNodeHolder(context, this);
    }
}
