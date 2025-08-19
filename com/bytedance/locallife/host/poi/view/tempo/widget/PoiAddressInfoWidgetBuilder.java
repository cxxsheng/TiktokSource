package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.AbstractC1870310yf4;
import X.C1872510yic;
import X.C1877770yr6;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870010yea;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870810yfs;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.host.poi.view.tempo.component.PoiEntryItem;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiAddressInfoWidgetBuilder extends C1872510yic {
    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, MiPushMessage.KEY_TITLE, new InterfaceC1870020yeb() { // from class: X.0ymF
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setTitle$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "title-color", new InterfaceC1870020yeb() { // from class: X.0ymG
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setTitleColor$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "title-font-size", new InterfaceC1870010yea() { // from class: X.0ym5
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setTitleFontSize$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "title-font-weight", new InterfaceC1870010yea() { // from class: X.0ym6
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setTitleFontWeight$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "has-arrow", new InterfaceC1869990yeY() { // from class: X.0ym8
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (bool2 != null) {
                    bool2.booleanValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setHasArrow$locallife_impl_release(bool2.booleanValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "is-hotel", new InterfaceC1869990yeY() { // from class: X.0ym9
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (bool2 != null) {
                    bool2.booleanValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setHotel$locallife_impl_release(bool2.booleanValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "subtitle", new InterfaceC1870020yeb() { // from class: X.0ymH
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setSubtitle$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "subtitle-color", new InterfaceC1870020yeb() { // from class: X.0ymI
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setSubtitleColor$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "subtitle-font-size", new InterfaceC1870010yea() { // from class: X.0ym7
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setSubtitleFontSize$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "subtitle-font-weight", new InterfaceC1870010yea() { // from class: X.0yly
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setSubtitleFontWeight$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-icon", new InterfaceC1870020yeb() { // from class: X.0ymA
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryIcon$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-icon-width", new InterfaceC1870010yea() { // from class: X.0ylz
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryIconWidth$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-icon-height", new InterfaceC1870010yea() { // from class: X.0ym0
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryIconHeight$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-prefix", new InterfaceC1870020yeb() { // from class: X.0ymB
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryPrefix$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-prefix-color", new InterfaceC1870020yeb() { // from class: X.0ymC
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryPrefixColor$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-prefix-font-size", new InterfaceC1870010yea() { // from class: X.0ym1
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryPrefixFontSize$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-prefix-font-weight", new InterfaceC1870010yea() { // from class: X.0ym2
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryPrefixFontWeight$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-title", new InterfaceC1870020yeb() { // from class: X.0ymD
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryTitle$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-title-color", new InterfaceC1870020yeb() { // from class: X.0ymE
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 != null) {
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryTitleColor$locallife_impl_release(str2);
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-title-font-size", new InterfaceC1870010yea() { // from class: X.0ym3
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryTitleFontSize$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-title-font-weight", new InterfaceC1870010yea() { // from class: X.0ym4
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (num2 != null) {
                    num2.intValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setEntryTitleFontWeight$locallife_impl_release(num2.intValue());
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "entry-list", new InterfaceC1870810yfs() { // from class: X.0yiI
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (obj != null && (obj instanceof ArrayList)) {
                    String json = GsonProtectorUtils.toJson(C1007840cDz.LIZIZ(), obj);
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        Object objLIZ = C1007840cDz.LIZ(json, PoiEntryItem[].class);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                        c1877770yr6.setEntryList$locallife_impl_release(ArraysKt___ArraysKt.toList((Object[]) objLIZ));
                    }
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "use-dark-icon", new InterfaceC1869990yeY() { // from class: X.0ylx
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                C1877770yr6 c1877770yr6;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (bool2 != null) {
                    bool2.booleanValue();
                    View viewLJIILL = holder.LJIILL();
                    if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                        c1877770yr6.setUseDarkIcon$locallife_impl_release(bool2.booleanValue());
                    }
                }
            }
        });
        LJIIIIZZ("onClickAddress", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$24
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1877770yr6 c1877770yr6;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                    c1877770yr6.setOnClickAddressListener(new Function0<Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$24.1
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
        LJIIIIZZ("onClickEntry", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$25
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1877770yr6 c1877770yr6;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                    c1877770yr6.setOnClickEntryListener(new Function0<Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$25.1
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
        LJIIIIZZ("onClickEntryListItem", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$26
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> function) {
                C1877770yr6 c1877770yr6;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                View viewLJIILL = holder.LJIILL();
                if ((viewLJIILL instanceof C1877770yr6) && (c1877770yr6 = (C1877770yr6) viewLJIILL) != null) {
                    c1877770yr6.setOnClickEntryListItemListener(new Function1<Integer, Unit>() { // from class: com.bytedance.locallife.host.poi.view.tempo.widget.PoiAddressInfoWidgetBuilder$initWidget$26.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            function.invoke(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("index", Integer.valueOf(num.intValue()))));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAddressInfoWidgetBuilder(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PoiAddressInfoNodeHolder(context, this);
    }
}
