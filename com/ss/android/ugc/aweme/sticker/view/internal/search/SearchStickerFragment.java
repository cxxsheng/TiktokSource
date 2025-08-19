package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.C1825320xUV;
import X.InterfaceC1825450xUi;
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
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchStickerFragment extends AbstractStickerFragment<CategoryStickerAdapter> {
    public static final /* synthetic */ int v = 0;
    public C1825320xUV p;
    public InterfaceC1825450xUi q;
    public LiveData<Unit> r;
    public Function0<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f12866t;
    public boolean u;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/view/internal/search/SearchStickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchStickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final void xV() {
    }

    public final C1825320xUV CV() {
        C1825320xUV c1825320xUV = this.p;
        if (c1825320xUV != null) {
            return c1825320xUV;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Disposable disposable = this.f12866t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.p != null && this.q != null && this.r != null) {
            CV().LJJ();
            Observable<Pair<Integer, Integer>> observable = getOptionalDependency().LJFF;
            if (observable != null) {
                this.f12866t = observable.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 512), 88));
            }
            LiveData<Unit> liveData = this.r;
            if (liveData != null) {
                liveData.observe(this, new AObjectS173S0100000_36(this, 105));
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final GridLayoutManager zV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        CV();
        return super.zV(root);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.p != null && this.q != null && this.r != null) {
            if (CV().c.getParent() != null) {
                ViewParent parent = CV().c.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, CV().c);
            }
            return CV().c;
        }
        return null;
    }
}
