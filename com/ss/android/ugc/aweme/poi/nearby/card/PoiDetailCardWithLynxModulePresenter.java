package com.ss.android.ugc.aweme.poi.nearby.card;

import X.AbstractC1489950ola;
import X.C03AM;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011450cJo;
import X.C1011460cJp;
import X.C1011470cJq;
import X.C1012160cKx;
import X.C2197008cP;
import X.C510850Jtw;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS638S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class PoiDetailCardWithLynxModulePresenter extends AbstractC1489950ola {
    public DCard f;

    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public void T() {
    }

    public abstract void e0();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public void observeVM(Fragment fragment) {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        super.observeVM(fragment);
        if (fragment != 0 && (fragment instanceof QViewModelOwner)) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            if (nearbyFeedCardVM != null && (mutableLiveData = nearbyFeedCardVM.h) != null) {
                mutableLiveData.observe(fragment, new C510850Jtw(new ALambdaS907S0100000_23(this, 452)));
            }
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cJm
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    DCard dCard = this.a.f;
                    if (dCard != null) {
                        dCard.LIZ();
                    }
                    this.a.f = null;
                }
            });
        }
    }

    public final void d0(String lynxUrl, View indexOfChildView, Float f) {
        ViewGroup viewGroup;
        DCardLynxLayer dCardLynxLayerLIZ;
        Activity activity;
        String str;
        String str2;
        C2197008cP c2197008cP;
        DCardLynxLayer dCardLynxLayerLIZ2;
        C1011190cJO c1011190cJO;
        DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig;
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(indexOfChildView, "indexOfChildView");
        View view = getView();
        C2197008cP c2197008cP2 = null;
        if (!(view instanceof ViewGroup)) {
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        Context context = getQContext().context();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (viewGroup != null) {
                C1011150cJK c1011150cJK = new C1011150cJK();
                C1011190cJO c1011190cJO2 = new C1011190cJO();
                DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig2 = new DCardLynxLayerLoaderConfig();
                dCardLynxLayerLoaderConfig2.LIZ = lynxUrl;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    C1011450cJo c1011450cJo = new C1011450cJo();
                    c1011450cJo.LIZ = Float.valueOf(fFloatValue);
                    dCardLynxLayerLoaderConfig2.LIZIZ = c1011450cJo;
                }
                c1011190cJO2.LIZJ = dCardLynxLayerLoaderConfig2;
                C1011460cJp c1011460cJp = new C1011460cJp();
                c1011460cJp.LIZIZ = new ALambdaS638S0200000_23(viewGroup, this, 2);
                c1011190cJO2.LIZLLL = c1011460cJp;
                List<? extends C1011200cJP> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1011190cJO2);
                Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                c1011150cJK.LIZIZ = listListOf;
                C1011470cJq c1011470cJq = new C1011470cJq();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SinglePoiCard-picImprove-exp");
                int iLIZ = C03AM.LIZ();
                if (iLIZ >= 4 && iLIZ <= 5) {
                    str = "B";
                } else {
                    str = "A";
                }
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                c1011470cJq.LIZ = strRelease;
                c1011150cJK.LIZ = c1011470cJq;
                DCard dCard = this.f;
                if (dCard != null && (dCardLynxLayerLIZ2 = C1012160cKx.LIZ(dCard)) != null && (c1011190cJO = dCardLynxLayerLIZ2.LIZJ) != null && (dCardLynxLayerLoaderConfig = c1011190cJO.LIZJ) != null) {
                    str2 = dCardLynxLayerLoaderConfig.LIZ;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, lynxUrl)) {
                    DCard dCard2 = this.f;
                    if (dCard2 != null) {
                        dCard2.LIZ();
                    }
                    this.f = null;
                }
                if (this.f == null) {
                    DCard dCardLIZ = DCardFactory.LIZ(activity, c1011150cJK);
                    this.f = dCardLIZ;
                    DCardLynxLayer dCardLynxLayerLIZ3 = C1012160cKx.LIZ(dCardLIZ);
                    if (dCardLynxLayerLIZ3 != null && (c2197008cP = dCardLynxLayerLIZ3.LJIIJJI) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP);
                        viewGroup.addView(c2197008cP, Math.max(0, viewGroup.indexOfChild(indexOfChildView)));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (viewGroup == null) {
            return;
        }
        DCard dCard3 = this.f;
        if (dCard3 != null && (dCardLynxLayerLIZ = C1012160cKx.LIZ(dCard3)) != null) {
            c2197008cP2 = dCardLynxLayerLIZ.LJIIJJI;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP2);
    }
}
