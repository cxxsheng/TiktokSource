package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.AbstractC892640YtH;
import X.C889660YoT;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC889750Yoc;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchLongPressViewOpt;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LongPressAbility extends AbstractC892640YtH {
    public SearchAggregateCommodity c;
    public boolean e;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 954));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 953));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "longPressPanel";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
    }

    public final InterfaceC889750Yoc LJIILL() {
        return (InterfaceC889750Yoc) this.d.getValue();
    }

    public final AbsSearchViewHolder LJIILLIIL() {
        InterfaceC889970Yoy interfaceC889970YoyLIZJ;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
        } else {
            interfaceC889970YoyLIZJ = null;
        }
        if (!(interfaceC889970YoyLIZJ instanceof AbsSearchViewHolder)) {
            return null;
        }
        return (AbsSearchViewHolder) interfaceC889970YoyLIZJ;
    }

    public final boolean LJIJI() {
        boolean zBooleanValue;
        Boolean bool;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (bool = (Boolean) dynamicCardContextLJIIJJI.LIZ("extra_layout_full_span")) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return !zBooleanValue;
    }

    public final void LJIJJLI() {
        InterfaceC889750Yoc interfaceC889750YocLJIILL;
        if (ECSearchLongPressViewOpt.LIZ()) {
            if (this.e && (interfaceC889750YocLJIILL = LJIILL()) != null) {
                interfaceC889750YocLJIILL.LJ();
                return;
            }
            return;
        }
        InterfaceC889750Yoc interfaceC889750YocLJIILL2 = LJIILL();
        if (interfaceC889750YocLJIILL2 == null) {
            return;
        }
        interfaceC889750YocLJIILL2.LJ();
    }

    public final void LJIJ() {
        View view;
        Object objLIZJ;
        AbsSearchViewHolder absSearchViewHolder;
        View view2;
        View view3 = (View) this.f.getValue();
        if (view3 != null) {
            ViewExtensionsKt.LJIIIZ(view3);
        }
        View view4 = (View) this.f.getValue();
        if (view4 != null) {
            view4.setVisibility(8);
        }
        if (LJIJI()) {
            AbsSearchViewHolder absSearchViewHolderLJIILLIIL = LJIILLIIL();
            if (absSearchViewHolderLJIILLIIL != null && (view2 = absSearchViewHolderLJIILLIIL.itemView) != null) {
                ((ViewGroup) view2).addView((View) this.f.getValue());
            }
        } else {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UnitUtils.dp2px(8.0d);
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(8.0d);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = UnitUtils.dp2px(5.0d);
            AbsSearchViewHolder absSearchViewHolderLJIILLIIL2 = LJIILLIIL();
            if (absSearchViewHolderLJIILLIIL2 != null && (view = absSearchViewHolderLJIILLIIL2.itemView) != null) {
                ((ViewGroup) view).addView((View) this.f.getValue(), layoutParams);
            }
        }
        InterfaceC889750Yoc interfaceC889750YocLJIILL = LJIILL();
        if (interfaceC889750YocLJIILL != null) {
            SearchAggregateCommodity searchAggregateCommodity = this.c;
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            ItemMobParam itemMobParamLJJJIL = null;
            if (interfaceC889820YojLJIIJ != null) {
                objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
            } else {
                objLIZJ = null;
            }
            if ((objLIZJ instanceof C893560Yul) && (absSearchViewHolder = (AbsSearchViewHolder) objLIZJ) != null) {
                itemMobParamLJJJIL = absSearchViewHolder.LJJJIL();
            }
            interfaceC889750YocLJIILL.LIZ(searchAggregateCommodity, itemMobParamLJJJIL, LJIJI());
        }
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        this.c = C889660YoT.LIZLLL(cardData);
        if (!ECSearchLongPressViewOpt.LIZ()) {
            LJIJ();
        }
    }

    public final void LJIL(Long l) {
        InterfaceC889750Yoc interfaceC889750YocLJIILL;
        if (ECSearchLongPressViewOpt.LIZ()) {
            if (this.e && (interfaceC889750YocLJIILL = LJIILL()) != null) {
                interfaceC889750YocLJIILL.LIZIZ(l);
                return;
            }
            return;
        }
        InterfaceC889750Yoc interfaceC889750YocLJIILL2 = LJIILL();
        if (interfaceC889750YocLJIILL2 == null) {
            return;
        }
        interfaceC889750YocLJIILL2.LIZIZ(l);
    }

    public final boolean LJIJJ(SearchAggregateCommodity searchAggregateCommodity) {
        SearchShopWindowControlInfo controlInfo;
        InterfaceC889750Yoc interfaceC889750YocLJIILL;
        SearchShopWindowControlInfo controlInfo2;
        InterfaceC889750Yoc interfaceC889750YocLJIILL2;
        if (ECSearchLongPressViewOpt.LIZ()) {
            if (searchAggregateCommodity == null || (controlInfo2 = searchAggregateCommodity.getControlInfo()) == null || !controlInfo2.getHasLynxLongPressAbility() || !this.e || (interfaceC889750YocLJIILL2 = LJIILL()) == null) {
                return false;
            }
            return interfaceC889750YocLJIILL2.LIZJ(searchAggregateCommodity);
        }
        if (searchAggregateCommodity == null || (controlInfo = searchAggregateCommodity.getControlInfo()) == null || !controlInfo.getHasLynxLongPressAbility() || (interfaceC889750YocLJIILL = LJIILL()) == null) {
            return false;
        }
        return interfaceC889750YocLJIILL.LIZJ(searchAggregateCommodity);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[Catch: Exception -> 0x00b2, TryCatch #0 {Exception -> 0x00b2, blocks: (B:3:0x0005, B:5:0x000c, B:7:0x0010, B:8:0x0016, B:10:0x001a, B:12:0x001e, B:19:0x002c, B:20:0x0032, B:22:0x0036, B:23:0x0038, B:25:0x0044, B:27:0x0048, B:28:0x0050, B:30:0x0056, B:32:0x005a, B:34:0x0060, B:36:0x0066, B:38:0x006a, B:41:0x0073, B:43:0x0079, B:44:0x007c, B:46:0x0086, B:47:0x0089, B:49:0x0092, B:54:0x009f, B:56:0x00a6, B:57:0x00ae), top: B:62:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[Catch: Exception -> 0x00b2, TryCatch #0 {Exception -> 0x00b2, blocks: (B:3:0x0005, B:5:0x000c, B:7:0x0010, B:8:0x0016, B:10:0x001a, B:12:0x001e, B:19:0x002c, B:20:0x0032, B:22:0x0036, B:23:0x0038, B:25:0x0044, B:27:0x0048, B:28:0x0050, B:30:0x0056, B:32:0x005a, B:34:0x0060, B:36:0x0066, B:38:0x006a, B:41:0x0073, B:43:0x0079, B:44:0x007c, B:46:0x0086, B:47:0x0089, B:49:0x0092, B:54:0x009f, B:56:0x00a6, B:57:0x00ae), top: B:62:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6 A[Catch: Exception -> 0x00b2, TryCatch #0 {Exception -> 0x00b2, blocks: (B:3:0x0005, B:5:0x000c, B:7:0x0010, B:8:0x0016, B:10:0x001a, B:12:0x001e, B:19:0x002c, B:20:0x0032, B:22:0x0036, B:23:0x0038, B:25:0x0044, B:27:0x0048, B:28:0x0050, B:30:0x0056, B:32:0x005a, B:34:0x0060, B:36:0x0066, B:38:0x006a, B:41:0x0073, B:43:0x0079, B:44:0x007c, B:46:0x0086, B:47:0x0089, B:49:0x0092, B:54:0x009f, B:56:0x00a6, B:57:0x00ae), top: B:62:0x0005 }] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openLongPressPanel(X.C528601uz r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r3 = r8.LIZ     // Catch: java.lang.Exception -> Lb2
            boolean r0 = r3 instanceof java.util.Map     // Catch: java.lang.Exception -> Lb2
            r6 = 0
            if (r0 == 0) goto L23
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Exception -> Lb2
            if (r3 == 0) goto L24
            java.lang.String r0 = "doc_id"
            java.lang.Object r1 = r3.get(r0)     // Catch: java.lang.Exception -> Lb2
        L16:
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L26
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            if (r1 == 0) goto L26
            java.lang.Long r2 = kotlin.text.StringsKt.toLongOrNull(r1)     // Catch: java.lang.Exception -> Lb2
            goto L27
        L23:
            r3 = r6
        L24:
            r1 = r6
            goto L16
        L26:
            r2 = r6
        L27:
            if (r3 == 0) goto L2a
            goto L2c
        L2a:
            r1 = r6
            goto L32
        L2c:
            java.lang.String r0 = "product_info"
            java.lang.Object r1 = r3.get(r0)     // Catch: java.lang.Exception -> Lb2
        L32:
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L6f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
        L38:
            java.lang.Class<com.ss.android.ugc.aweme.discover.model.Commodity> r0 = com.ss.android.ugc.aweme.discover.model.Commodity.class
            java.lang.Object r3 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb2
            com.ss.android.ugc.aweme.discover.model.Commodity r3 = (com.ss.android.ugc.aweme.discover.model.Commodity) r3     // Catch: java.lang.Exception -> Lb2
            r5 = 1
            r4 = 0
            if (r2 == 0) goto L9a
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r7.c     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L50
            long r0 = r0.getDocId()     // Catch: java.lang.Exception -> Lb2
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Lb2
        L50:
            boolean r0 = r2.equals(r6)     // Catch: java.lang.Exception -> Lb2
            if (r0 != r5) goto L9a
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r7.c     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo r0 = r0.getControlInfo()     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L9a
            boolean r0 = r0.getHasLynxLongPressAbility()     // Catch: java.lang.Exception -> Lb2
            if (r0 != r5) goto L9a
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r7.c     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct r0 = r0.getGoodsCardFrameStruct()     // Catch: java.lang.Exception -> Lb2
            goto L71
        L6f:
            r1 = r6
            goto L38
        L71:
            if (r0 == 0) goto L9a
            boolean r0 = com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchLongPressViewOpt.LIZ()     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L7c
            r7.LJIJ()     // Catch: java.lang.Exception -> Lb2
        L7c:
            kotlin.Lazy r0 = r7.f     // Catch: java.lang.Exception -> Lb2
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lb2
            android.view.View r0 = (android.view.View) r0     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L89
            r0.setVisibility(r4)     // Catch: java.lang.Exception -> Lb2
        L89:
            r7.LJIILL()     // Catch: java.lang.Exception -> Lb2
            X.0Yoc r1 = r7.LJIILL()     // Catch: java.lang.Exception -> Lb2
            if (r1 == 0) goto Lbe
            boolean r0 = r7.LJIJI()     // Catch: java.lang.Exception -> Lb2
            r1.LIZLLL(r0, r2, r3)     // Catch: java.lang.Exception -> Lb2
            return
        L9a:
            java.lang.String r1 = "null"
            if (r2 != 0) goto L9f
            r2 = r1
        L9f:
            r2.toString()     // Catch: java.lang.Exception -> Lb2
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r7.c     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto Lae
            long r0 = r0.getDocId()     // Catch: java.lang.Exception -> Lb2
            java.lang.Long r1 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Lb2
        Lae:
            java.util.Objects.toString(r1)     // Catch: java.lang.Exception -> Lb2
            return
        Lb2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.dy.abi.eco1.lon35"
            java.lang.String r2 = "oplonpre9pan"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce.LongPressAbility.openLongPressPanel(X.01uz):void");
    }
}
