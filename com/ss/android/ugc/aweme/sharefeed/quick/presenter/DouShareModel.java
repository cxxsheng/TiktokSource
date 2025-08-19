package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C01Z8;
import X.C0G0D;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1086210eGO;
import X.C1088300eJl;
import X.C1660490tCe;
import X.C1HEQ;
import X.C21629519e6;
import X.C818910Vxe;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.service.LocalPromotionServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.commercialize.locallife.ILocalPromotionService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.DouPlusEnableMusic;
import com.ss.android.ugc.aweme.feed.experiment.DouPlusEnableSlides;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouShareModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.douPlus;
    public final int v = 3;
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});
    public static final String x = "show_dou_plus_failed";
    public static final String y = "fail_reason";
    public static final int z = 1;
    public static final int A = 2;
    public static final int B = 4;
    public static final int C = 5;
    public static final int D = 7;
    public static final int E = 8;
    public static final int F = 9;
    public static final int G = 10;
    public static final int H = 12;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DouShareItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        return C1086210eGO.LIZ().LIZ(C1081400e8d.LIZ(this), this.u);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            return new C1HEQ("default", R.drawable.__res_0x7f082c22, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f082741, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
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
        FragmentActivity activity = getActivity();
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null) {
            return ShareActionImpl.LJJJLIIL().LJFF(activity, C1081400e8d.LIZ(this), sharePackageLJJ2, str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.1HEQ] */
    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (LiveAdSupportService.LJIJ().LJIIJJI()) {
                i = R.drawable.__res_0x7f0859c4;
            } else {
                i = R.drawable.__res_0x7f0859c3;
            }
            callResult.value = new C1HEQ("logo_b", i, i);
        }
        return (C1HEQ) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        Aweme awemeLIZIZ = C1081400e8d.LIZIZ(this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            if (C21629519e6.LJJJJLL(awemeLIZIZ)) {
                return new C1085200eEl(R.string.__res_0x7f11259c, "self_aweme");
            }
            return new C1085200eEl(R.string.__res_0x7f1138d8, "default");
        }
        if (ShareExperimentImpl.LJIILIIL().LIZIZ()) {
            return new C1085200eEl(R.string.__res_0x7f1125a8, "dou_new");
        }
        if (!C21629519e6.LJJJJLL(awemeLIZIZ)) {
            return new C1085200eEl(R.string.__res_0x7f1138d8, "default");
        }
        return new C1085200eEl(R.string.__res_0x7f11259c, "self_aweme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        InterfaceC1082590eAY type = this.k;
        boolean zLIZ = false;
        if (!C1085280eEt.LIZ(w, type)) {
            Intrinsics.checkNotNullParameter(type, "type");
            Aweme awemeLIZ2 = C1081400e8d.LIZ(this);
            if (type == SceneType.friendVisible) {
                LJJIIJZLJL(E, awemeLIZ2);
            } else {
                if (type == SceneType.forward) {
                    LJJIIJZLJL(D, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.longVideo) {
                    LJJIIJZLJL(z, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.privacyAwemeOrAuthor) {
                    LJJIIJZLJL(E, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.xiGua) {
                    LJJIIJZLJL(F, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.timerAweme) {
                    LJJIIJZLJL(G, awemeLIZ2);
                    return false;
                }
            }
            return false;
        }
        if (type == SceneType.isprivate) {
            if (CommonAdDataBaseUtils.LJLJJI(awemeLIZ) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !awemeLIZ.isLiveReplay()) {
                return true;
            }
            if (!CommonAdDataBaseUtils.LJLJJI(awemeLIZ)) {
                LJJIIJZLJL(B, awemeLIZ);
                return false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJJIIJZLJL(A, awemeLIZ);
                return false;
            }
            LJJIIJZLJL(0, awemeLIZ);
            return false;
        }
        if (awemeLIZ.isLiveReplay()) {
            LJJIIJZLJL(0, awemeLIZ);
            return false;
        }
        if (awemeLIZ.getAwemeType() == 108 && awemeLIZ.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!C0G0D.LIZLLL(videoControl.allowDouplus)) {
                LJJIIJZLJL(H, awemeLIZ);
                return false;
            }
        }
        if (C1660490tCe.LJIIJJI(awemeLIZ) && !((Boolean) DouPlusEnableSlides.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (MusicCardExtKt.LIZIZ(awemeLIZ) && !((Boolean) DouPlusEnableMusic.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            if (!C01Z8.LIZIZ.LIZ.getWithDouplusEntry().booleanValue()) {
                LJJIIJZLJL(C, awemeLIZ);
                return false;
            }
        } else if (!CommonAdDataBaseUtils.LJLJJI(awemeLIZ) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJJIIJZLJL(A, awemeLIZ);
                return false;
            }
            LJJIIJZLJL(B, awemeLIZ);
            return false;
        }
        if (awemeLIZ.getPromotion() != null && awemeLIZ.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue()) {
            AwemeStatus status = awemeLIZ.getStatus();
            Intrinsics.checkNotNull(status);
            if (status.isWithGoods() && awemeLIZ.getPromotion() != null) {
                SimplePromotion promotion = awemeLIZ.getPromotion();
                Intrinsics.checkNotNull(promotion);
                long promotionSource = promotion.getPromotionSource();
                if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                    return false;
                }
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return true;
        }
        ILocalPromotionService iLocalPromotionServiceLIZIZ = LocalPromotionServiceImpl.LIZIZ();
        if (iLocalPromotionServiceLIZIZ != null) {
            zLIZ = iLocalPromotionServiceLIZIZ.LIZ(awemeLIZ);
        }
        return !zLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static void LJJIIJZLJL(int i, Aweme aweme) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        String str = x;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam(y, i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShareModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DouShareModel", "sendFilterDouPlusEntryEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
    }
}
