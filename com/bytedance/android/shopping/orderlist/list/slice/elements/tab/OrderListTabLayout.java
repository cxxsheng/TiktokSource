package com.bytedance.android.shopping.orderlist.list.slice.elements.tab;

import X.C0E26;
import X.C0E27;
import X.C0E29;
import X.C0E2C;
import X.C0XNL;
import X.C321390Cc2;
import X.C337620D5h;
import X.C344860DXd;
import X.C357840Dtj;
import X.HandlerC361130Dz2;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundLinearlayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.ui.base.widget.round.RoundView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListTabLayout extends SlcRoundLinearlayout {
    public final FrameLayout a;
    public final LinearLayout b;
    public final RoundView c;
    public C0E29 d;
    public C0E29 e;
    public final LinkedHashMap<Integer, C0E2C> f;
    public final C0E27 g;

    public final int getTabSize() {
        return this.f.size();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BindType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BindType[] $VALUES;
        public static final BindType DIFF_UPDATE;
        public static final BindType FULL_INIT;

        public static EnumEntries<BindType> getEntries() {
            return $ENTRIES;
        }

        public static BindType[] values() {
            return (BindType[]) $VALUES.clone();
        }

        static {
            BindType bindType = new BindType("FULL_INIT", 0);
            FULL_INIT = bindType;
            BindType bindType2 = new BindType("DIFF_UPDATE", 1);
            DIFF_UPDATE = bindType2;
            BindType[] bindTypeArr = {bindType, bindType2};
            $VALUES = bindTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bindTypeArr);
        }

        public static BindType valueOf(String str) {
            return (BindType) Enum.valueOf(BindType.class, str);
        }

        public BindType(String str, int i) {
        }
    }

    public final C0E2C getFirstViewInfo() {
        for (Map.Entry<Integer, C0E2C> entry : this.f.entrySet()) {
            if (entry.getValue().LIZ.LJI) {
                return entry.getValue();
            }
        }
        return null;
    }

    public final C0E2C getLastViewInfo() {
        for (Map.Entry<Integer, C0E2C> entry : this.f.entrySet()) {
            if (entry.getValue().LIZ.LJII) {
                return entry.getValue();
            }
        }
        return null;
    }

    public final C0E2C getSelectedLeftViewInfo() {
        List list = MapsKt___MapsKt.toList(this.f);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C0E2C) ((Pair) obj).getSecond()).LIZ.LJFF) {
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
                if (pair == null) {
                    return null;
                }
                return (C0E2C) pair.getSecond();
            }
            i = i2;
        }
        return null;
    }

    public final C0E2C getSelectedRightViewInfo() {
        List list = MapsKt___MapsKt.toList(this.f);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C0E2C) ((Pair) obj).getSecond()).LIZ.LJFF) {
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                if (pair == null) {
                    return null;
                }
                return (C0E2C) pair.getSecond();
            }
            i = i2;
        }
        return null;
    }

    public final C0E2C getSelectedViewInfo() {
        for (Map.Entry<Integer, C0E2C> entry : this.f.entrySet()) {
            if (entry.getValue().LIZ.LJFF) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final boolean LJ(int i) {
        C0E26 c0e26;
        C0E2C selectedViewInfo = getSelectedViewInfo();
        if (selectedViewInfo == null || (c0e26 = selectedViewInfo.LIZ) == null || c0e26.LIZLLL != i) {
            return false;
        }
        return true;
    }

    public final C0E2C LIZJ(int i) {
        for (Map.Entry<Integer, C0E2C> entry : this.f.entrySet()) {
            if (entry.getKey().intValue() == i) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundLinearlayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.sl.ele.tab.ord15", "com_bytedance_android_shopping_orderlist_list_slice_elements_tab_OrderListTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setStartTabAccessible(C0E26 c0e26) throws Resources.NotFoundException {
        Integer numValueOf;
        String string;
        Integer numValueOf2 = null;
        if (c0e26 != null) {
            numValueOf = Integer.valueOf(c0e26.LIZLLL);
        } else {
            numValueOf = null;
        }
        C0E2C c0e2cLIZJ = LIZJ(C337620D5h.LJI(numValueOf));
        if (c0e2cLIZJ != null) {
            C344860DXd c344860DXd = c0e2cLIZJ.LIZIZ;
            if (c0e26 != null) {
                numValueOf2 = Integer.valueOf(c0e26.LIZLLL);
            }
            if (LJ(C337620D5h.LJI(numValueOf2))) {
                string = getResources().getString(R.string.__res_0x7f1165ab, c0e2cLIZJ.LIZ.LIZ);
            } else {
                string = getResources().getString(R.string.__res_0x7f1165ac, c0e2cLIZJ.LIZ.LIZ);
            }
            c344860DXd.setContentDescription(string);
        }
    }

    private final void setTabAccessible(List<C0E26> list) throws Resources.NotFoundException {
        Object objCreateFailure;
        setStartTabAccessible((C0E26) CollectionsKt___CollectionsKt.firstOrNull((List) list));
        try {
            objCreateFailure = list.subList(1, list.size());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.sl.ele.tab.ord15", "setabacc4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List list2 = (List) objCreateFailure;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                setOtherTabsAccessible((C0E26) it.next());
            }
        }
    }

    private final void setOtherTabsAccessible(C0E26 c0e26) throws Resources.NotFoundException {
        C344860DXd c344860DXd;
        String str;
        String string;
        String str2;
        String str3;
        C0E2C c0e2cLIZJ = LIZJ(c0e26.LIZLLL);
        if (c0e2cLIZJ != null && (c344860DXd = c0e2cLIZJ.LIZIZ) != null) {
            C0E26 c0e262 = c0e2cLIZJ.LIZ;
            String str4 = null;
            if (c0e262 != null) {
                str = c0e262.LIZIZ;
            } else {
                str = null;
            }
            if (str != null) {
                if (LJ(c0e26.LIZLLL)) {
                    Resources resources = getResources();
                    Object[] objArr = new Object[2];
                    C0E26 c0e263 = c0e2cLIZJ.LIZ;
                    if (c0e263 != null) {
                        str3 = c0e263.LIZ;
                    } else {
                        str3 = null;
                    }
                    objArr[0] = str3;
                    if (c0e263 != null) {
                        str4 = c0e263.LIZIZ;
                    }
                    objArr[1] = str4;
                    string = resources.getString(R.string.__res_0x7f1165ad, objArr);
                } else {
                    Resources resources2 = getResources();
                    Object[] objArr2 = new Object[2];
                    C0E26 c0e264 = c0e2cLIZJ.LIZ;
                    if (c0e264 != null) {
                        str2 = c0e264.LIZ;
                    } else {
                        str2 = null;
                    }
                    objArr2[0] = str2;
                    if (c0e264 != null) {
                        str4 = c0e264.LIZIZ;
                    }
                    objArr2[1] = str4;
                    string = resources2.getString(R.string.__res_0x7f1165ae, objArr2);
                }
            } else if (LJ(c0e26.LIZLLL)) {
                Resources resources3 = getResources();
                Object[] objArr3 = new Object[1];
                C0E26 c0e265 = c0e2cLIZJ.LIZ;
                if (c0e265 != null) {
                    str4 = c0e265.LIZ;
                }
                objArr3[0] = str4;
                string = resources3.getString(R.string.__res_0x7f1165ab, objArr3);
            } else {
                Resources resources4 = getResources();
                Object[] objArr4 = new Object[1];
                C0E26 c0e266 = c0e2cLIZJ.LIZ;
                if (c0e266 != null) {
                    str4 = c0e266.LIZ;
                }
                objArr4[0] = str4;
                string = resources4.getString(R.string.__res_0x7f1165ac, objArr4);
            }
            c344860DXd.setContentDescription(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new LinkedHashMap<>();
        setOrientation(1);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d2765, this, true);
        setPadding(C357840Dtj.LIZIZ(8), 0, 0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i7p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pqv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zun);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RoundView roundView = (RoundView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = roundView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tj__res_0x7f0a80b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = new C0E27(this, frameLayout, (CustomHorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, roundView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
    }

    public final void LIZLLL(Function0<OrderListFragment> function0, C0E29 c0e29, BindType bindType) throws Resources.NotFoundException {
        Object objCreateFailure;
        C344860DXd c344860DXd;
        C344860DXd c344860DXd2;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListTabLayout", new ALambdaS532S0200000_7(bindType, c0e29, 167));
        List<C0E26> list = c0e29.LJ;
        setTabAccessible(list);
        if (bindType == BindType.FULL_INIT) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
            this.f.clear();
            for (C0E26 c0e26 : list) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C344860DXd c344860DXd3 = new C344860DXd(context, null, 0);
                C321390Cc2.LIZIZ(c344860DXd3, null, null, new ALambdaS230S0300000_7((Function0) function0, (Function0<OrderListFragment>) this, (OrderListTabLayout) c0e26, (C0E26) 26));
                this.f.put(Integer.valueOf(c0e26.LIZLLL), new C0E2C(c0e26, c344860DXd3));
            }
            C0E26 c0e262 = (C0E26) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (c0e262 != null) {
                C0E2C c0e2cLIZJ = LIZJ(c0e262.LIZLLL);
                FrameLayout frameLayout = this.a;
                if (c0e2cLIZJ != null) {
                    c344860DXd2 = c0e2cLIZJ.LIZIZ;
                } else {
                    c344860DXd2 = null;
                }
                frameLayout.addView(c344860DXd2, new LinearLayout.LayoutParams(-2, -1));
            }
            try {
                objCreateFailure = list.subList(1, list.size());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.sl.ele.tab.ord15", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list2 = (List) objCreateFailure;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    C0E2C c0e2cLIZJ2 = LIZJ(((C0E26) it.next()).LIZLLL);
                    LinearLayout linearLayout = this.b;
                    if (c0e2cLIZJ2 != null) {
                        c344860DXd = c0e2cLIZJ2.LIZIZ;
                    } else {
                        c344860DXd = null;
                    }
                    linearLayout.addView(c344860DXd, new LinearLayout.LayoutParams(-2, -1));
                }
                return;
            }
            return;
        }
        if (bindType == BindType.DIFF_UPDATE) {
            for (C0E26 c0e263 : c0e29.LJ) {
                C0E2C c0e2c = this.f.get(Integer.valueOf(c0e263.LIZLLL));
                if (c0e2c != null) {
                    c0e2c.LIZ = c0e263;
                }
            }
        }
    }

    public final void LIZIZ(final SlcDisplayMetrics slcDisplayMetrics, final Function0<OrderListFragment> fragmentProvider, final C0E29 tabInfo, final BindType type) {
        Intrinsics.checkNotNullParameter(slcDisplayMetrics, "slcDisplayMetrics");
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(type, "type");
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout$bindView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:224:0x0492  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x04b0  */
            /* JADX WARN: Removed duplicated region for block: B:234:0x04b4  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 1263
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout$bindView$1.invoke():java.lang.Object");
            }
        });
    }
}
