package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081320e8V;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareDependService;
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
import com.ss.ugc.aweme.PublishPlusAlienation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class ShootSameModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.shootSame;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ShootSameItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f1181ad, "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830d3, R.drawable.__res_0x7f0830d3);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830d4, R.drawable.__res_0x7f0830d4);
    }

    public final boolean LJJIIZI() {
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(ReuseStickerModel.w, interfaceC1082590eAY)) {
            return false;
        }
        Aweme awemeLJJIIJZLJL = LJJIIJZLJL(awemeLIZ);
        if (!awemeLJJIIJZLJL.hasStickerID()) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.isprivate) {
            if (!awemeLIZ.hasStickerID() || !C21629519e6.LJJJJLL(awemeLIZ)) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLJJIIJZLJL.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras3 = sharePackageLJJ.getExtras()) != null && (string = extras3.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null && (extras2 = sharePackageLJJ2.getExtras()) != null) {
            extras2.putString("enter_method", "click_share_button");
        }
        SharePackage sharePackageLJJ3 = LJJ();
        if (sharePackageLJJ3 != null && (extras = sharePackageLJJ3.getExtras()) != null) {
            extras.putString("shoot_way", "similarly_shoot");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("similarly_shoot_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ShootSameModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ShootSameModel", "getAction", "()Lcom/ss/android/ugc/aweme/sharer/ui/SheetAction;", "0");
        if (LJJIIZ()) {
            return ShareActionImpl.LJJJLIIL().LJJJIL(LJJIIJZLJL(C1081400e8d.LIZ(this)), str);
        }
        if (LJJIIZI()) {
            return ShareActionImpl.LJJJLIIL().LJJIL(LJJIIJZLJL(C1081400e8d.LIZ(this)), str);
        }
        ShareDependService.LIZ.getClass();
        if (C1081320e8V.LIZ().LJIIZILJ(getActivity(), C1081400e8d.LIZ(this))) {
            return ShareActionImpl.LJJJLIIL().LJJJJJ(LJJIIJZLJL(C1081400e8d.LIZ(this)), str);
        }
        return null;
    }

    public final boolean LJJIIZ() {
        IExternalService orNull;
        IConfigService iConfigServiceConfigService;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig;
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(ReuseMvModel.w, interfaceC1082590eAY)) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        Aweme awemeLJJIIJZLJL = LJJIIJZLJL(awemeLIZ);
        SceneType sceneType = SceneType.isprivate;
        if (interfaceC1082590eAY == sceneType && awemeLJJIIJZLJL.hasStickerID() && C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        if ((interfaceC1082590eAY != sceneType && awemeLJJIIJZLJL.hasStickerID()) || (orNull = IExternalService.Companion.getOrNull()) == null || (iConfigServiceConfigService = orNull.configService()) == null || (iAVSettingsServiceAvsettingsConfig = iConfigServiceConfigService.avsettingsConfig()) == null || !iAVSettingsServiceAvsettingsConfig.showMvThemeRecordMode() || awemeLJJIIJZLJL.getUploadMiscInfoStruct() == null || TextUtils.isEmpty(awemeLJJIIJZLJL.getUploadMiscInfoStruct().mvThemeId)) {
            return false;
        }
        if (!AVExternalServiceImpl.LIZ().abTestService().abImuseTemplateAB() && awemeLJJIIJZLJL.getUploadMiscInfoStruct().mvType == 12) {
            return false;
        }
        if ((awemeLJJIIJZLJL.getAwemeType() == 61 && !LJJIJ(awemeLJJIIJZLJL)) || !LJJIJ(awemeLJJIIJZLJL)) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLJJIIJZLJL.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 1) {
            return false;
        }
        return true;
    }

    public final Aweme LJJIIJZLJL(Aweme aweme) {
        Aweme forwardItem;
        if (aweme.isForwardAweme() && aweme.isReversionForwardAweme() && aweme.getForwardItem() != null) {
            Aweme forwardItem2 = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            if (forwardItem2.isDelete() || (forwardItem = aweme.getForwardItem()) == null) {
                return aweme;
            }
            forwardItem.setInnerForwardAweme(true);
            forwardItem.setRepostUserId(aweme.getAuthorUid());
            forwardItem.setRepostGroupId(aweme.getAid());
            return forwardItem;
        }
        return aweme;
    }

    public final boolean LJJIJ(Aweme aweme) {
        AVUploadMiscInfoStruct uploadMiscInfoStruct;
        String str;
        String lokiId;
        if (!AwemeUtilKt.LJIILIIL(aweme) && (uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct()) != null && (str = uploadMiscInfoStruct.mvThemeId) != null && !StringsKt__StringsKt.isBlank(str)) {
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
