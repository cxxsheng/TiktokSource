package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC609590Noo;
import X.C607960NmB;
import X.C610750Nqg;
import X.C610850Nqq;
import X.C610890Nqu;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECWindowTabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowSubTabsPresenter extends AbstractC609590Noo implements ByteXGenericLifecycleObserver {
    public List<C610750Nqg> k;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 677));
    public final Map<String, String> i = new LinkedHashMap();
    public final Map<String, String> j = new LinkedHashMap();
    public final C607960NmB l = new C607960NmB();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    public final ECWindowTabLayout n0() {
        return (ECWindowTabLayout) this.h.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        a0().r = SystemClock.elapsedRealtime();
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(getView()), BcmParams.Companion.fromMap(MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_location", a0().i.getEntranceLocation()), TuplesKt.to("author_id", a0().i.getAuthorId()))), false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        ECWindowViewModel eCWindowViewModelA0 = a0();
        PageFinder pageFinderVia = PageFinder.via(getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCWindowViewModelA0.doAnyEventActionWithBtm("a1.b7635.c68164.d0", pageFinderVia, "stay_store_page_tab", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - a0().r)), TuplesKt.to("store_source_page", a0().i.getStoreSourcePage()), TuplesKt.to("store_source_method", a0().i.getStoreSourceMethod()), TuplesKt.to("store_group_type", a0().i.getStoreGroupType())), new Pair[0]);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Integer numValueOf;
        this.l.LIZIZ();
        if (a0().i.getTargetLayoutType() == null) {
            String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
            String secAuthorId = a0().i.getSecAuthorId();
            WindowLayoutType windowLayoutType = a0().g.LIZIZ;
            if (windowLayoutType != null) {
                numValueOf = Integer.valueOf(windowLayoutType.getType());
            } else {
                numValueOf = null;
            }
            C610850Nqq.LIZ(new C610890Nqu(currentUserId, secAuthorId, numValueOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(215), 91), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(216), 91));
        }
        super.onUnBind();
    }

    public final String m0(ECTabLayout.Tab tab) {
        if (tab == null) {
            return null;
        }
        return (String) ((LinkedHashMap) this.i).get(String.valueOf(tab.getText()));
    }

    public final Integer k0(String str) {
        List<C610750Nqg> list = this.k;
        if (list != null) {
            Iterator<C610750Nqg> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZIZ(), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().getLifecycle().addObserver(this);
        a0().g.LIZJ.LIZIZ(d0(), new AObjectS152S0100000_14(this, 307), false);
        a0().b.LIZIZ("current_category_id", new ALambdaS898S0100000_14(this, 442));
        a0().b.LIZIZ("follow_status", new ALambdaS898S0100000_14(this, 443));
    }
}
