package com.ss.android.ugc.aweme.share;

import X.AbstractC1066610dkm;
import X.C1085200eEl;
import X.C1094230eTK;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StickerReportChannelModel extends ShareChannelModel {
    public final NewFaceStickerBean u;
    public final ChannelKey v;
    public final int w;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return StickerReportChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    public static final class StickerReportChannelItem extends ShareChannelItem {
        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "StickerReportChannelModel$StickerReportChannelItem";
        }

        @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
        public final AbstractC1066610dkm LJIJ() {
            return new C1094230eTK();
        }

        public StickerReportChannelItem(int i) {
            super(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJIJ(this.u);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("特效举报", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083371, R.drawable.__res_0x7f083370);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f083014, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f083011, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    public StickerReportChannelModel(NewFaceStickerBean stickerData) {
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        this.u = stickerData;
        this.v = ChannelKey.stickerReport;
        this.w = 3;
    }
}
