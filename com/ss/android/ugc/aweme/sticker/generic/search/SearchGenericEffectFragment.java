package com.ss.android.ugc.aweme.sticker.generic.search;

import X.AbstractC1825440xUh;
import Y.AConsumerS123S0100000_36;
import Y.AObjectS173S0100000_36;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchGenericEffectFragment extends AbstractC1825440xUh<CategoryGenericEffectAdapter> {
    public static final /* synthetic */ int v = 0;
    public SearchGenericEffectViewContainer p;
    public ISearchGenericEffectViewModel q;
    public LiveData<Unit> r;
    public Function0<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f12764t;
    public boolean u;

    @Override // X.AbstractC1825440xUh
    public final void AV() {
    }

    @Override // X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/generic/search/SearchGenericEffectFragment";
    }

    @Override // X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchGenericEffectFragment";
    }

    public final SearchGenericEffectViewContainer FV() {
        SearchGenericEffectViewContainer searchGenericEffectViewContainer = this.p;
        if (searchGenericEffectViewContainer != null) {
            return searchGenericEffectViewContainer;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Disposable disposable = this.f12764t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.p != null && this.q != null && this.r != null) {
            FV().LJJ();
            Observable<Pair<Integer, Integer>> observable = uV().LJI;
            if (observable != null) {
                this.f12764t = observable.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 477), 85));
            }
            LiveData<Unit> liveData = this.r;
            if (liveData != null) {
                liveData.observe(this, new AObjectS173S0100000_36(this, 78));
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
    }

    @Override // X.AbstractC1825440xUh
    public final GridLayoutManager BV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        FV();
        return super.BV(root);
    }

    @Override // X.AbstractC1825440xUh, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.p != null && this.q != null && this.r != null) {
            if (FV().c.getParent() != null) {
                ViewParent parent = FV().c.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, FV().c);
            }
            return FV().c;
        }
        return null;
    }
}
