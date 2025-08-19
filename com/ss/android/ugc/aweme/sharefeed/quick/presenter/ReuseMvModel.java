package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.C21629519e6;
import X.C399580Fer;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PublishPlusAlienation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class ReuseMvModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.forward, SceneType.others});
    public final ChannelKey u = ChannelKey.reuseMvTheme;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ReuseMvItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083372, R.drawable.__res_0x7f083372);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d9b, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d97, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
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
        return ShareActionImpl.LJJJLIIL().LJJJIL(C399580Fer.LIZ(C1081400e8d.LIZ(this)), str);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        if (AvOutsideServiceImpl.LIZ().abTestService().abCutsameNameText() == 1) {
            return new C1085200eEl(R.string.__res_0x7f117695, "new_theme");
        }
        return new C1085200eEl(R.string.__res_0x7f117694, "default");
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        IExternalService orNull;
        IConfigService iConfigServiceConfigService;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig;
        List<ImageUrlStruct> list;
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        Aweme awemeLIZ2 = C399580Fer.LIZ(awemeLIZ);
        SceneType sceneType = SceneType.isprivate;
        if (interfaceC1082590eAY == sceneType && awemeLIZ2.hasStickerID() && C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        if ((interfaceC1082590eAY != sceneType && awemeLIZ2.hasStickerID()) || (orNull = IExternalService.Companion.getOrNull()) == null || (iConfigServiceConfigService = orNull.configService()) == null || (iAVSettingsServiceAvsettingsConfig = iConfigServiceConfigService.avsettingsConfig()) == null || !iAVSettingsServiceAvsettingsConfig.showMvThemeRecordMode()) {
            return false;
        }
        if (!AVExternalServiceImpl.LIZ().abTestService().abImuseTemplateAB() && awemeLIZ2.getUploadMiscInfoStruct().mvType == 12) {
            return false;
        }
        if (awemeLIZ2.getAwemeType() == 61 && !LJJIIJZLJL(awemeLIZ2)) {
            return false;
        }
        if (awemeLIZ.publishWay == 1 && (list = awemeLIZ.images) != null) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String str = ((ImageUrlStruct) it.next()).imageTemplateId;
                    if (str == null || str.length() == 0) {
                    }
                }
            }
            return false;
        }
        if (!AwemeUtilKt.LJIILIIL(awemeLIZ2) && !LJJIIJZLJL(awemeLIZ2)) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLIZ2.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 1) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIJZLJL(Aweme aweme) {
        String lokiId;
        AVUploadMiscInfoStruct uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct();
        String str = null;
        if (uploadMiscInfoStruct != null) {
            str = uploadMiscInfoStruct.mvThemeId;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (aweme.getUploadMiscInfoStruct().mvType != 14) {
                MvModel mvModel = aweme.getUploadMiscInfoStruct().mvInfo;
                if (mvModel != null && (lokiId = mvModel.getLokiId()) != null && !StringsKt__StringsKt.isBlank(lokiId)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
