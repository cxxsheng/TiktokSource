package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class AddWeChatFriendsModel extends ShareChannelModel {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(611));
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return ChannelKey.addWeChatFriends;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CreateAddWeChatFriendsItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        return RelationService.INSTANCE.sharePanelEntryService().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJJJIZL(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f117ff8, ChannelKey.addWeChatFriends.getValue());
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        RelationService relationService = RelationService.INSTANCE;
        relationService.sharePanelEntryService().LJFF();
        relationService.sharePanelEntryService().LIZLLL();
        return new C1HEQ("default", R.drawable.__res_0x7f0852a3, R.drawable.__res_0x7f0852a2);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        if (RelationService.INSTANCE.abService().LJJIIJ()) {
            return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(((Number) this.u.getValue()).intValue(), 16000, null), "android_sort_add_wechat_friends");
        }
        return super.LJJIIJ();
    }
}
