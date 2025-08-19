package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1084640eDr;
import X.C1085200eEl;
import X.C1086030eG6;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicDislikeModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.music_dislike;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1374));

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return MusicDislikeItem.class;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08335a, R.drawable.__res_0x7f083358);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (this.v.getValue() != null) {
            IMusicDislikeService iMusicDislikeService = (IMusicDislikeService) this.v.getValue();
            Intrinsics.checkNotNull(iMusicDislikeService);
            iMusicDislikeService.isOpen();
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        Music music;
        IMusicDislikeService iMusicDislikeService = (IMusicDislikeService) this.v.getValue();
        AbstractC1082920eB5 c1084640eDr = this.p;
        if (c1084640eDr == null) {
            c1084640eDr = new C1084640eDr();
        }
        Object objLIZ = C1086030eG6.LIZ(c1084640eDr);
        if (objLIZ instanceof Music) {
            music = (Music) objLIZ;
        } else {
            music = null;
        }
        if (music != null && music.getMid() != null && iMusicDislikeService != null) {
            String mid = music.getMid();
            Intrinsics.checkNotNull(mid);
            iMusicDislikeService.LJ(mid);
            return new C1085200eEl(R.string.__res_0x7f116314, "default");
        }
        return new C1085200eEl(R.string.__res_0x7f11543b, "default");
    }
}
