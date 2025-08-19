package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1086030eG6;
import X.C14BS;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReportMusicModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.timerAweme, SceneType.others});
    public final ChannelKey u = ChannelKey.reportMusic;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ReportMusicItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f117619, "default");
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

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Music music;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && abstractC1082920eB5.LJI() == 1) {
            InterfaceC1082590eAY interfaceC1082590eAY = this.k;
            Aweme awemeLIZ = C1081400e8d.LIZ(this);
            if (!C1085280eEt.LIZ(w, interfaceC1082590eAY) || !C14BS.LIZIZ.LJII().LLLILZ(this.b) || awemeLIZ.getMusic() == null) {
                return false;
            }
        } else {
            AbstractC1082920eB5 abstractC1082920eB52 = this.p;
            if (abstractC1082920eB52 != null && abstractC1082920eB52.LJI() == 3) {
                AbstractC1082920eB5 abstractC1082920eB53 = this.p;
                Object objLIZ = null;
                if (abstractC1082920eB53 != null) {
                    objLIZ = C1086030eG6.LIZ(abstractC1082920eB53);
                }
                if (!(objLIZ instanceof Music) || (music = (Music) objLIZ) == null) {
                    return false;
                }
                return !Intrinsics.areEqual(music.getOwnerId(), AccountProxyService.userService().getCurUserId());
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Integer numValueOf;
        Object objLIZ;
        Music music;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && (numValueOf = Integer.valueOf(abstractC1082920eB5.LJI())) != null) {
            if (numValueOf.intValue() == 1) {
                ShareActionService shareActionServiceLJJJLIIL = ShareActionImpl.LJJJLIIL();
                Music music2 = C1081400e8d.LIZ(this).getMusic();
                if (music2 == null) {
                    return null;
                }
                return shareActionServiceLJJJLIIL.LJIJ(music2);
            }
            if (numValueOf.intValue() == 3) {
                AbstractC1082920eB5 abstractC1082920eB52 = this.p;
                if (abstractC1082920eB52 != null) {
                    objLIZ = C1086030eG6.LIZ(abstractC1082920eB52);
                } else {
                    objLIZ = null;
                }
                if (!(objLIZ instanceof Music) || (music = (Music) objLIZ) == null) {
                    return null;
                }
                return ShareActionImpl.LJJJLIIL().LJIJ(music);
            }
        }
        return null;
    }
}
