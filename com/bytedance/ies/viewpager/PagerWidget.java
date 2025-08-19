package com.bytedance.ies.viewpager;

import X.C19660011pD;
import X.InterfaceC19663211pj;
import X.InterfaceC19672311rC;
import X.InterfaceC673990QPa;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class PagerWidget<P extends InterfaceC673990QPa, VP extends ViewPager> extends PureWidget<P> {
    public C19660011pD c;
    public final List<InterfaceC19663211pj> d;
    public final Function1<String, PagerItemWidget<?>> e;
    public final Function1<VP, Object> f;

    @Override // X.InterfaceC19672311rC
    public final void J4(P p) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d35c2;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final List<InterfaceC19672311rC<?>> og() {
        C19660011pD c19660011pD = this.c;
        if (c19660011pD != null) {
            return CollectionsKt___CollectionsKt.filterNotNull(c19660011pD.a);
        }
        return null;
    }

    public VP uh() {
        return (VP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zlh);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() throws Resources.NotFoundException {
        super.onMount();
        this.c = new C19660011pD(this.d, this, this.e);
        ViewPager viewPagerUh = uh();
        if (viewPagerUh != null) {
            viewPagerUh.setAdapter(this.c);
            Function1<VP, Object> function1 = this.f;
            if (function1 != null) {
                function1.invoke(viewPagerUh);
            }
        }
    }

    public final void vh(String str) {
        int i = 0;
        for (Object obj : this.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((InterfaceC19663211pj) obj).getTabId(), str)) {
                ViewPager viewPagerUh = uh();
                if (viewPagerUh != null) {
                    viewPagerUh.setCurrentItem(i);
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PagerWidget(List<? extends InterfaceC19663211pj> list, Function1<? super String, ? extends PagerItemWidget<?>> function1, Function1<? super VP, ? extends Object> function12) {
        super(null);
        this.d = list;
        this.e = function1;
        this.f = function12;
    }
}
