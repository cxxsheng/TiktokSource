package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1707880uR5;
import X.C1720520ulT;
import X.C1723670uqY;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperMaskCellUI extends AbsCellUI<WallpaperMaskState> {
    public View wallpaperMaskView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._48a_res_0x7f0aca15;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = this.wallpaperMaskView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
            view = null;
        }
        view.setBackground(AppCompatResources.getDrawable(getMHolderContext().getContext(), R.drawable.im_bg_msg_card_wallpaper_mask));
        View view3 = this.wallpaperMaskView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
            view3 = null;
        }
        view3.setVisibility(8);
        String str = C1720520ulT.LIZ;
        View view4 = this.wallpaperMaskView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
        } else {
            view2 = view4;
        }
        C1720520ulT.LIZJ(view2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View view = new View(context);
        this.wallpaperMaskView = view;
        return view;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((WallpaperMaskState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(WallpaperMaskState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        View view = null;
        if (state.getShow()) {
            View view2 = this.wallpaperMaskView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
                view2 = null;
            }
            C1707880uR5.LJFF(view2);
        } else {
            View view3 = this.wallpaperMaskView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
                view3 = null;
            }
            C1707880uR5.LIZLLL(view3);
        }
        C1723670uqY c1723670uqY = ABIMExperienceOptPart1.LIZ;
        View view4 = this.wallpaperMaskView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wallpaperMaskView");
        } else {
            view = view4;
        }
        ABIMExperienceOptPart1.LJIJ(view);
    }
}
