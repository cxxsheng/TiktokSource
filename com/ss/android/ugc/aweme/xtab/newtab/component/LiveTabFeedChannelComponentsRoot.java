package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C1690660tzJ;
import X.C2378109Dk;
import X.C933260aHh;
import X.InterfaceC202449143g;
import X.InterfaceC931920aFX;
import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory;
import com.ss.android.ugc.aweme.xtab.newtab.component.factory.LiveTabFeedChannelComponentScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS32S0010000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabFeedChannelComponentsRoot extends AbstractC933230aHe implements LifecycleEventObserver {
    public final InterfaceC931920aFX c;
    public final List<AbstractC933230aHe> d;

    @Override // X.AbstractC933230aHe
    public final void LJIIL() {
        LJIJ(AFLambdaS380S0000000_22.get$arr$(247));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILIIL() {
        LJIJ(AFLambdaS380S0000000_22.get$arr$(248));
    }

    @Override // X.AbstractC933230aHe
    public final void LJFF(boolean z) {
        LJIJ(new ALambdaS32S0010000_22(z, 4));
    }

    @Override // X.AbstractC933230aHe
    public final void LJI(boolean z) {
        LJIJ(new ALambdaS32S0010000_22(z, 5));
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        LJIJ(new ALambdaS906S0100000_22(c1690660tzJ, 711));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        LJIJ(new ALambdaS906S0100000_22(c1690660tzJ, 712));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIJ(new ALambdaS906S0100000_22(activity, 713));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LJIJ(new ALambdaS906S0100000_22(newConfig, 714));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILL(InterfaceC202449143g interfaceC202449143g) {
        LJIJ(new ALambdaS906S0100000_22(interfaceC202449143g, 715));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILLIIL(boolean z) {
        LJIJ(new ALambdaS32S0010000_22(z, 6));
    }

    public final void LJIJ(Function1<? super AbstractC933230aHe, Unit> function1) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelComponentsRoot(C933260aHh liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        ArrayList arrayList = new ArrayList();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_xtab_newtab_component_factory_ILiveTabFeedChannelComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_xtab_newtab_component_factory_ILiveTabFeedChannelComponentFactory(false);
        if (setCom_ss_android_ugc_aweme_xtab_newtab_component_factory_ILiveTabFeedChannelComponentFactory != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_xtab_newtab_component_factory_ILiveTabFeedChannelComponentFactory) {
                ILiveTabFeedChannelComponentFactory iLiveTabFeedChannelComponentFactory = (ILiveTabFeedChannelComponentFactory) obj;
                if (ArraysKt___ArraysKt.contains(iLiveTabFeedChannelComponentFactory.scope(), LiveTabFeedChannelComponentScope.DEFAULT) && iLiveTabFeedChannelComponentFactory.LIZ()) {
                    arrayList2.add(obj);
                }
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS55S0000000_1(41));
            if (listSortedWith != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((ILiveTabFeedChannelComponentFactory) it.next()).LIZIZ(this.c));
                }
                arrayList.addAll(arrayList3);
            }
        }
        this.d = arrayList;
    }

    @Override // X.AbstractC933230aHe
    public final boolean LIZ(boolean z) {
        Object next;
        List<AbstractC933230aHe> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<AbstractC933230aHe> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(it.next().LIZ(z)));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((Boolean) next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Boolean bool = (Boolean) next;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC933230aHe
    public final boolean LJIIZILJ(boolean z) {
        Object next;
        List<AbstractC933230aHe> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<AbstractC933230aHe> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(it.next().LJIIZILJ(z)));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((Boolean) next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Boolean bool = (Boolean) next;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIJ(new ALambdaS495S0200000_22(view, bundle, 128));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C2378109Dk.LIZ[event.ordinal()]) {
            case 1:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(249));
                return;
            case 2:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(250));
                return;
            case 3:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(251));
                return;
            case 4:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(252));
                return;
            case 5:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(253));
                return;
            case 6:
                LJIJ(AFLambdaS380S0000000_22.get$arr$(254));
                return;
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIJJI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LJIJ(new ALambdaS245S0300000_22(layoutInflater, viewGroup, bundle, 41));
    }
}
