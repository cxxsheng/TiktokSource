package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1AZ3;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class RedPacketModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsJVMKt.listOf(SceneType.others);
    public final ChannelKey u = ChannelKey.redPacket;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return RedPacketItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f08336d, R.drawable.__res_0x7f08336c);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f1181db, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08336e, R.drawable.__res_0x7f08336b);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)) && RedPacketUtilServiceImpl.INSTANCE.canShowVideoRedPacket()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        if (ShareExperimentImpl.LJIILIIL().LJ()) {
            return new C1088300eJl(new Bundle(), "default");
        }
        return new C1088300eJl(C1088140eJV.LIZIZ.LJ(1, 15000, CollectionsKt__CollectionsKt.arrayListOf("dou_plus", "duet", "local_promotion"), false), "android_sort_red_packet");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        String string;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("selfvideo_page_more_redpacket_click", C1AZ3.LIZ(C1081400e8d.LIZ(this), LJJ()).builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketModel", "getAction", "()Lcom/ss/android/ugc/aweme/sharer/ui/SheetAction;", "0");
        FragmentActivity activity = getActivity();
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return ShareActionImpl.LJJJLIIL().LJJIIJZLJL(activity, C1081400e8d.LIZ(this), str);
    }
}
