package com.ss.android.ugc.aweme.search.common.result.hint;

import X.C00CD;
import X.C0YJD;
import X.C0Z1B;
import X.C1164520gIh;
import X.C1166810gMO;
import X.C1166820gMP;
import X.C877770YOu;
import X.InterfaceC1164530gIi;
import Y.AObjectS164S0100000_26;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public final class ECSearchHintPresenter implements ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final InterfaceC1164530gIi b;
    public Word c;
    public boolean d;
    public final ECSearchHintViewModel e;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        LIZIZ(new C1166810gMO(LIZ(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 16777214));
    }

    public final String LIZ() {
        ECSearchViewModel eCSearchViewModelLIZ;
        ECSearchParam eCSearchParam;
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        Boolean boolValueOf = null;
        if (iCommodityBusinessServiceLIZ != null) {
            boolValueOf = Boolean.valueOf(iCommodityBusinessServiceLIZ.LJJJJLI());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return C00CD.LIZ;
        }
        if (this.a.getActivity() != null && (eCSearchViewModelLIZ = C0YJD.LIZ(this.a)) != null && (eCSearchParam = eCSearchViewModelLIZ.j) != null && !TextUtils.isEmpty(eCSearchParam.getDisplayHint())) {
            return eCSearchParam.getDisplayHint();
        }
        return C00CD.LIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(C1166820gMP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArray = event.LIZLLL;
        if (jSONArray != null) {
            C0Z1B.LIZ(jSONArray, new ALambdaS888S0100000_4(linkedHashSet, (Set<String>) 671));
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String str = event.LJ;
        if (str != null) {
            linkedHashSet2.add(str);
        }
        LIZIZ(new C1166810gMO(event.LIZ, event.LIZIZ, event.LIZJ, linkedHashSet, event.LJFF, linkedHashSet2, event.LJI, event.LJII, event.LJIIIIZZ, event.LJIIIZ, event.LJIIJ, event.LJIIJJI, event.LJIIL, null, event.LJIILJJIL, null, event.LJIILLIIL, false, null, null, null, null, 16687104));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1166810gMO r30) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.hint.ECSearchHintPresenter.LIZIZ(X.0gMO):void");
    }

    public ECSearchHintPresenter(Fragment fragment, C1164520gIh searchHintListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(searchHintListener, "searchHintListener");
        this.a = fragment;
        this.b = searchHintListener;
        this.d = true;
        ECSearchHintViewModel eCSearchHintViewModel = (ECSearchHintViewModel) ViewModelProviders.of(fragment).get(ECSearchHintViewModel.class);
        this.e = eCSearchHintViewModel;
        ((LiveData) eCSearchHintViewModel.a.getValue()).observe(fragment, new AObjectS164S0100000_26(this, 151));
        fragment.getLifecycle().addObserver(this);
    }
}
