package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.C1825290xUS;
import X.C702950Rb0;
import X.C703310Rba;
import X.InterfaceC1825450xUi;
import X.InterfaceC1826760xWp;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import Y.AObjectS166S0100000_29;
import Y.AObjectS173S0100000_36;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SearchStickerAdapter extends StickerAdapter<Effect> {
    public final FragmentActivity g;
    public final LifecycleOwner h;
    public final InterfaceC700130RRo i;
    public final InterfaceC708930Rke j;
    public final C1825290xUS k;
    public final MutableLiveData<SearchPropMobEvent> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<String> f12865m;
    public String n;
    public String o;
    public String p;
    public final HashSet<String> q;
    public InterfaceC1826760xWp r;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLIL(BaseStickerViewHolder<Effect> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseStickerViewHolder.enableItemTouchScale$default(holder, this.k.LJII.LJIILL, 0.0f, 2, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        registry.LIZ(new ALambdaS920S0100000_36(this, 509), new ALambdaS920S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((BaseStickerViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLIL */
    public final void onBindViewHolder(BaseStickerViewHolder<Effect> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i);
        Effect item = getItem(i);
        if (item != null && i > 0 && !this.q.contains(item.getEffectId())) {
            if (Intrinsics.areEqual(this.f12865m.invoke(), ProfileManager.VERSION) && i > 5) {
                return;
            }
            this.q.add(item.getEffectId());
            this.l.setValue(new C703310Rba(i, item, this.n, this.o, this.f12865m.invoke()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStickerAdapter(FragmentActivity activity, LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825450xUi listViewModel, C1825290xUS listViewConfigure, MutableLiveData searchPropMobEvent, Function0 panelUnfold) {
        super(listViewModel, listViewConfigure);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(searchPropMobEvent, "searchPropMobEvent");
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        this.g = activity;
        this.h = lifecycleOwner;
        this.i = stickerDataManager;
        this.j = tagHandler;
        this.k = listViewConfigure;
        this.l = searchPropMobEvent;
        this.f12865m = panelUnfold;
        this.n = "search";
        this.o = "0";
        this.p = "";
        this.q = new HashSet<>();
        this.e = -1;
        stickerDataManager.stickerChanges().LIZ().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 108));
        LiveData<C702950Rb0<Effect>> liveDataFK = listViewModel.fK();
        if (liveDataFK != null) {
            liveDataFK.observe(lifecycleOwner, new AObjectS173S0100000_36(this, 109));
        }
        listViewModel.ax().observe(lifecycleOwner, new AObjectS166S0100000_29(this, 211));
    }
}
