package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AnonymousClass1463;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1301950jsM;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes18.dex */
public final class FansManagerModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsJVMKt.listOf(SceneType.others);
    public final ChannelKey u = ChannelKey.fansTools;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return FansManagerItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJIJJ(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082fd8, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082fd5, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY) || !(AppMonitor.INSTANCE.getCurrentActivity() instanceof AnonymousClass1463) || !C21629519e6.LJJJJLL(awemeLIZ) || !C1301950jsM.LIZ.LJIIJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getIsFansToolBasicMode() != 0) {
            return new C1085200eEl(R.string.__res_0x7f111a7f, "fans_tool_basic_mode");
        }
        return new C1085200eEl(R.string.__res_0x7f111a7e, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getIsFansToolBasicMode() != 0) {
            str = "fans_tool_basic_mode";
        } else {
            str = "default";
        }
        C1301950jsM.LIZ.LJIIJJI();
        return new C1HEQ(str, R.drawable.__res_0x7f085015, R.drawable.__res_0x7f085015);
    }
}
