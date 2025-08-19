package com.ss.android.ugc.aweme.refactor.douyin.live.share.model;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1085200eEl;
import X.C14NO;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Parcelable;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LiveShareToDailyModel extends ShareChannelModel {
    public final ChannelKey u;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return LiveShareToDailyItem.class;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a2, R.drawable.__res_0x7f0830a2);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Parcelable parcelableLIZIZ;
        String scene;
        C14NO c14no;
        ShareParams shareParamsLIZIZ;
        ShareSubScene shareSubScene;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            parcelableLIZIZ = abstractC1082920eB5.LIZIZ();
        } else {
            parcelableLIZIZ = null;
        }
        if (!(parcelableLIZIZ instanceof C14NO) || (c14no = (C14NO) parcelableLIZIZ) == null || (shareParamsLIZIZ = c14no.LIZIZ()) == null || (shareSubScene = shareParamsLIZIZ.getShareSubScene()) == null || (scene = shareSubScene.getScene()) == null) {
            scene = ShareSubScene.Unknown.getScene();
        }
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().abEnableSjbShareToStory(scene);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        String strShareToDailyText;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            strShareToDailyText = iExternalService.abTestService().shareToDailyText();
        } else {
            strShareToDailyText = "转发";
        }
        return new C1085200eEl(strShareToDailyText, "default");
    }

    public LiveShareToDailyModel(AbstractC1082920eB5 commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.u = ChannelKey.share_to_daily;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.p = commonModel;
    }
}
