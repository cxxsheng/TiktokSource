package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.MusicDislikeModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicDislikeItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicDislikeItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eHE
            public final ChannelKey d = ChannelKey.music_dislike;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.MusicDislikeModel");
                IMusicDislikeService iMusicDislikeService = (IMusicDislikeService) ((MusicDislikeModel) abstractC1069140dorZ).v.getValue();
                boolean z = C1086030eG6.LIZ(AbstractC1088120eJT.f0(Z())) instanceof Music;
                if (iMusicDislikeService != null) {
                    getQContext().context();
                    iMusicDislikeService.LIZ();
                    return false;
                }
                return false;
            }
        };
    }

    public MusicDislikeItem(int i) {
        super(i);
    }
}
