package com.ss.android.ugc.aweme.forward.entrance;

import X.AbstractC1082920eB5;
import X.C03CW;
import X.C1081400e8d;
import X.C1084410eDU;
import X.C1085200eEl;
import X.C1093580eSH;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class DailyModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.share_to_daily;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DailyItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a5, R.drawable.__res_0x7f0830a5);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a3, R.drawable.__res_0x7f0830a3);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a6, R.drawable.__res_0x7f0830a6);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a5, R.drawable.__res_0x7f0830a5);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830a5, R.drawable.__res_0x7f0830a5);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            return AllSceneShareChannelImpl.LJIILLIIL().LIZJ(abstractC1082920eB5, str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        IExternalService iExternalService;
        String strLJIJJ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJ();
        if (strLJIJJ.length() == 0 && ((iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class))) == null || (strLJIJJ = iExternalService.abTestService().shareToDailyText()) == null)) {
            strLJIJJ = BrandService.INSTANCE.getString("分享到{social_brand}");
        }
        return new C1085200eEl(strLJIJJ, "default");
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        c1093580eSH.getCommonService().LJI();
        C1084410eDU c1084410eDU = C1084410eDU.LIZ;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        Boolean value = null;
        if (abstractC1082920eB5 != null) {
            numValueOf = Integer.valueOf(abstractC1082920eB5.LJI());
        } else {
            numValueOf = null;
        }
        boolean zLIZIZ = c1084410eDU.LIZIZ(awemeLIZ, numValueOf);
        if (zLIZIZ) {
            String str2 = "";
            String string = C1081400e8d.LIZLLL(this).getExtras().getString("enter_from", "");
            c1093580eSH.getCommonService().LJI();
            Aweme awemeLIZ2 = C1081400e8d.LIZ(this);
            AbstractC1082920eB5 abstractC1082920eB52 = this.p;
            if (abstractC1082920eB52 != null) {
                numValueOf2 = Integer.valueOf(abstractC1082920eB52.LJI());
            } else {
                numValueOf2 = null;
            }
            AbstractC1082920eB5 abstractC1082920eB53 = this.p;
            if (abstractC1082920eB53 != null && (socialIMViewModel = (SocialIMViewModel) abstractC1082920eB53.LIZJ(SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.a) != null) {
                value = mutableLiveData.getValue();
            }
            boolean z = c1084410eDU.LIZ(awemeLIZ2, numValueOf2, value).LIZ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(C1081400e8d.LIZ(this), string));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = C1081400e8d.LIZIZ(this).getAid();
            if (aid != null) {
                str2 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", str2);
            eventMapBuilderNewBuilder.appendParam("from_aweme_type", C1081400e8d.LIZIZ(this).getAwemeType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
            eventMapBuilderNewBuilder.appendParam("enter_from", string);
            eventMapBuilderNewBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("is_enable", str);
            if (!Intrinsics.areEqual(C1081400e8d.LIZIZ(this).getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_own_video", str3);
            eventMapBuilderNewBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(C1081400e8d.LIZIZ(this)));
            TrackerAttributionWrapper.LJFF("show_share_to_diary", eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.forward.entrance.DailyModel", "com.ss.android.ugc.aweme.forward.entrance.DailyModel", "mobShowForwardEntrance", "()V");
        }
        return zLIZIZ;
    }
}
