package com.ss.android.ugc.aweme.sticker.view.internal.pager.pages;

import X.C703340Rbd;
import X.InterfaceC1825220xUL;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class FavoriteFragment extends StickerCategoryFragment {
    public static final /* synthetic */ int z = 0;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/view/internal/pager/pages/FavoriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FavoriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public InterfaceC1825220xUL<Effect> HV() {
        return new FavoriteStickerListViewModel(this, getStickerDataManager(), getClickController(), getTagHandler());
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final C703340Rbd BV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C703340Rbd c703340RbdBV = super.BV(root);
        c703340RbdBV.LIZ(CommonUiState.EMPTY, new ALambdaS920S0100000_36(this, 505));
        return c703340RbdBV;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final void JV(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ADAPTER adapter = this.f;
        if (adapter == 0 || getActivity() == null) {
            return;
        }
        adapter.e = getPosition();
        adapter.setData(list);
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Effect) it.next()).getId());
        }
        stickerIconLoadListener.setEffectIconLoadCount(arrayList, getStickerDataManager());
    }
}
