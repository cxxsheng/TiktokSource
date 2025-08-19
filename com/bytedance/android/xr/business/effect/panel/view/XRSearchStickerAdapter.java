package com.bytedance.android.xr.business.effect.panel.view;

import X.C1370200leR;
import X.C1825290xUS;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRSearchStickerAdapter extends SearchStickerAdapter {
    public static Function0<Boolean> w;
    public final LifecycleOwner s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC700130RRo f7361t;
    public final InterfaceC708930Rke u;
    public final Function0<String> v;

    static {
        AFLambdaS334S0000000_36.get$arr$(73);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        registry.LIZ(new ALambdaS920S0100000_36(this, 9), new ALambdaS920S0100000_36(this, 10));
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 11));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XRSearchStickerAdapter(AppCompatActivity activity, AppCompatActivity lifecycleOwner, InterfaceC700130RRo stickerDataManager, C1370200leR tagHandler, XRSearchStickerViewModel listViewModel, C1825290xUS listViewConfigure, MutableLiveData searchPropMobEvent, Function0 panelUnfold) {
        super(activity, lifecycleOwner, stickerDataManager, tagHandler, listViewModel, listViewConfigure, searchPropMobEvent, panelUnfold);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(searchPropMobEvent, "searchPropMobEvent");
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        this.s = lifecycleOwner;
        this.f7361t = stickerDataManager;
        this.u = tagHandler;
        this.v = panelUnfold;
    }
}
