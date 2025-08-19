package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1348450l5M;
import X.C1HEQ;
import X.C21629519e6;
import X.C399570Feq;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReactModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.isprivate, SceneType.others});
    public final ChannelKey u = ChannelKey.react;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ReactItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f11734e, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830d1, R.drawable.__res_0x7f0830d1);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c69, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c67, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return ShareActionImpl.LJJJLIIL().LJJJJI(C399570Feq.LIZ(C1081400e8d.LIZ(this)), str);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.isprivate) {
            if (!C1348450l5M.LIZ(awemeLIZ) || !C21629519e6.LJJJJLL(awemeLIZ)) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        Aweme awemeLIZ2 = C399570Feq.LIZ(awemeLIZ);
        if (awemeLIZ2.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ2.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!videoControl.isAllowReact) {
                return false;
            }
        }
        if (awemeLIZ2.getStatus() == null || !C1348450l5M.LIZ(awemeLIZ2)) {
            return false;
        }
        AwemeStatus status = awemeLIZ2.getStatus();
        Intrinsics.checkNotNull(status);
        if (status.isDelete()) {
            return false;
        }
        return true;
    }
}
