package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.bd.im.model.group.collect.CollectState;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPIMSharedAlbumModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_SHARED_ALBUM;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPIMSharedAlbumModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (IMProxy.get().getGroupService().LJJIJ(LJIL().getAweme())) {
            if (IMProxy.get().getGroupService().LJJIJL(params.getAweme()) != CollectState.NO_PERMISSION) {
                return 0;
            }
            return 8;
        }
        if (IMProxy.get().getGroupService().LJJIIJ(params.getAweme()) != AlbumState.NO_PERMISSION) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        String str;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (IMProxy.get().getGroupService().LJJIJ(LJIL().getAweme())) {
            CollectState collectStateLJJIJL = IMProxy.get().getGroupService().LJJIJL(getAweme());
            Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
            LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
            Resources resources = context.getResources();
            CollectState collectState = CollectState.HAS_COLLECTED;
            if (collectStateLJJIJL == collectState) {
                i2 = R.string.__res_0x7f114884;
            } else {
                i2 = R.string.__res_0x7f113b0c;
            }
            String string = resources.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            longPressPanelCommonItemViewLIZ.e2(string);
            if (collectStateLJJIJL == collectState) {
                i3 = R.drawable.im_ic_remove_collecte_light;
            } else {
                i3 = R.drawable.im_ic_collect_light;
            }
            longPressPanelCommonItemViewLIZ.T1(i3, false);
            longPressPanelCommonItemViewLIZ.f2();
            LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS497S0200000_24(collectStateLJJIJL, this, 83));
            return longPressPanelCommonItemViewLIZ;
        }
        AlbumState albumStateLJJIIJ = IMProxy.get().getGroupService().LJJIIJ(getAweme());
        IMProxy.get().getGroupService().LJJIFFI(LJIL().getAweme());
        Lazy<Integer> lazy2 = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ2 = C841600Wt9.LIZ(context, LJIL());
        AlbumState albumState = AlbumState.IN_ALBUM;
        if (albumStateLJJIIJ == albumState) {
            str = "移出群相册";
        } else {
            str = "添加到群相册";
        }
        longPressPanelCommonItemViewLIZ2.e2(str);
        if (albumStateLJJIIJ == albumState) {
            i = R.drawable.__res_0x7f08159d;
        } else {
            i = R.drawable.__res_0x7f08159c;
        }
        longPressPanelCommonItemViewLIZ2.T1(i, false);
        longPressPanelCommonItemViewLIZ2.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ2, new ALambdaS497S0200000_24(albumStateLJJIIJ, this, 84));
        return longPressPanelCommonItemViewLIZ2;
    }
}
