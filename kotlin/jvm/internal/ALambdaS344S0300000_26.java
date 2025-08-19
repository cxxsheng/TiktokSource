package kotlin.jvm.internal;

import X.C1182310glO;
import X.InterfaceC1220290hke;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget.KiwiCreateViewContext;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumView;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumAdapter;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ALambdaS344S0300000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS344S0300000_26 aLambdaS344S0300000_26, Object obj, Object obj2) {
        KiwiCreateViewContext onCreateView = (KiwiCreateViewContext) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(onCreateView, "$this$onCreateView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.addView(super/*com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment*/.onCreateView((LayoutInflater) aLambdaS344S0300000_26.l0, parent, (Bundle) aLambdaS344S0300000_26.l1));
        onCreateView.LIZ((LayoutInflater) aLambdaS344S0300000_26.l0, parent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS344S0300000_26 aLambdaS344S0300000_26, Object obj, Object obj2) {
        ViewGroup viewGroup;
        C1182310glO onCreateView = (C1182310glO) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(onCreateView, "$this$onCreateView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super/*com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment*/.onCreateView((LayoutInflater) aLambdaS344S0300000_26.l0, parent, (Bundle) aLambdaS344S0300000_26.l1);
        if (viewOnCreateView != null && viewOnCreateView.getParent() != null) {
            ViewParent parent2 = viewOnCreateView.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewOnCreateView);
            }
        }
        parent.addView(viewOnCreateView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS344S0300000_26 aLambdaS344S0300000_26, Object obj, Object obj2) {
        ViewGroup viewGroup;
        C1182310glO onCreateView = (C1182310glO) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(onCreateView, "$this$onCreateView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ECSearchResultFragment eCSearchResultFragment = (ECSearchResultFragment) aLambdaS344S0300000_26.l2;
        LayoutInflater layoutInflater = (LayoutInflater) aLambdaS344S0300000_26.l1;
        Intrinsics.checkNotNull(layoutInflater);
        View viewOnCreateView = super/*com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment*/.onCreateView(layoutInflater, parent, (Bundle) aLambdaS344S0300000_26.l0);
        if (viewOnCreateView != null && viewOnCreateView.getParent() != null) {
            ViewParent parent2 = viewOnCreateView.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewOnCreateView);
            }
        }
        parent.addView(viewOnCreateView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS344S0300000_26 aLambdaS344S0300000_26, Object obj, Object obj2) {
        List list = (List) obj2;
        if (((Boolean) obj).booleanValue() && list != null && list.size() > 0) {
            ((ExtendAlbumView) aLambdaS344S0300000_26.l2).l = list.size();
            if (list.size() <= 4) {
                ((ExtendAlbumView) aLambdaS344S0300000_26.l2).h = 1;
            }
            int screenWidth = (UIUtils.getScreenWidth(((ExtendAlbumView) aLambdaS344S0300000_26.l2).getContext()) - 6) / 4;
            ExtendAlbumView extendAlbumView = (ExtendAlbumView) aLambdaS344S0300000_26.l2;
            int i = extendAlbumView.d;
            int i2 = extendAlbumView.h;
            int i3 = (i2 * 2) + i + (screenWidth * i2);
            extendAlbumView.e = i3;
            if (i2 == 1) {
                extendAlbumView.f = i3;
            } else {
                extendAlbumView.f = i + 4 + ((screenWidth * 3) / 2);
            }
            ExtendAlbumAdapter extendAlbumAdapter = (ExtendAlbumAdapter) aLambdaS344S0300000_26.l1;
            final Function1 function1 = (Function1) aLambdaS344S0300000_26.l0;
            extendAlbumAdapter.e = new InterfaceC1220290hke() { // from class: X.0hkf
                @Override // X.InterfaceC1220290hke
                public final void LIZ(String imageId) {
                    Intrinsics.checkNotNullParameter(imageId, "imageId");
                    function1.invoke(imageId);
                }
            };
            extendAlbumAdapter.d = extendAlbumView.i;
            ((ArrayList) extendAlbumAdapter.c).clear();
            ((ArrayList) extendAlbumAdapter.c).addAll(list);
            extendAlbumAdapter.notifyDataSetChanged();
        } else {
            ((ExtendAlbumView) aLambdaS344S0300000_26.l2).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS344S0300000_26(ExtendAlbumView extendAlbumView, ExtendAlbumView extendAlbumView2, ExtendAlbumAdapter extendAlbumAdapter, Function1<? super String, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = extendAlbumView;
        this.l1 = extendAlbumView2;
        this.l0 = extendAlbumAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS344S0300000_26(SearchGridCommodityFragment searchGridCommodityFragment, LayoutInflater layoutInflater, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l2 = searchGridCommodityFragment;
        this.l0 = layoutInflater;
        this.l1 = bundle;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS344S0300000_26(com.ss.android.ugc.aweme.search.common.ECSearchResultFragment r3, android.view.LayoutInflater r4, android.os.Bundle r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 2 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 2
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS344S0300000_26.<init>(com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, android.view.LayoutInflater, android.os.Bundle, int):void");
    }
}
