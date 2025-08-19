package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1081320e8V;
import X.C1087670eIk;
import X.C1094350eTW;
import X.C1094360eTX;
import X.C1094370eTY;
import X.C1326150kVO;
import X.C20668215nR;
import X.C20678015p1;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.playlet.service.IPlayletMonitorUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletMonitorUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PlayLetSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final SeriesStructV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayLetSharePackage(SharePackage.Builder builder, SeriesStructV2 playlet) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(playlet, "playlet");
        this.a = playlet;
    }

    public static final class Companion {
        public static InterfaceC1094210eTI LIZ(IntentChannel intentChannel, SeriesStructV2 seriesStructV2, PlayLetSharePackage playLetSharePackage) {
            return C20668215nR.LIZ(2, intentChannel, new ALambdaS265S0300000_42(intentChannel, seriesStructV2, playLetSharePackage, 13), new ALambdaS497S0200000_24(playLetSharePackage, intentChannel, 149));
        }

        public static PlayLetSharePackage LIZIZ(Context context, SeriesStructV2 seriesStructV2, List list, String str, String str2) {
            String shareDesc;
            String shareUrl;
            SharePackage.Builder builder = new SharePackage.Builder();
            ShareInfo shareInfo = seriesStructV2.shareInfo;
            String shareTitle = null;
            if (shareInfo != null) {
                shareTitle = shareInfo.getShareTitle();
            }
            String str3 = "";
            if (shareTitle == null) {
                shareTitle = "";
            }
            builder.LIZJ = shareTitle;
            ShareInfo shareInfo2 = seriesStructV2.shareInfo;
            if (shareInfo2 == null || (shareDesc = shareInfo2.getShareDesc()) == null) {
                shareDesc = "";
            }
            builder.LIZLLL = shareDesc;
            ShareInfo shareInfo3 = seriesStructV2.shareInfo;
            if (shareInfo3 != null && (shareUrl = shareInfo3.getShareUrl()) != null) {
                str3 = shareUrl;
            }
            builder.LJ = str3;
            builder.itemType("playlet");
            PlayLetSharePackage playLetSharePackage = new PlayLetSharePackage(builder, seriesStructV2);
            Bundle extras = playLetSharePackage.getExtras();
            extras.putString("panel_name", "share_2row_panel");
            extras.putString("schema_type", "43");
            extras.putString("app_name", context.getString(R.string.app_name));
            extras.putString("user_id", seriesStructV2.author.getUid());
            extras.putSerializable("video_cover", seriesStructV2.coverUrl);
            extras.putString("series_id", seriesStructV2.seriesId);
            extras.putString("series_name", seriesStructV2.seriesName);
            extras.putString("playlet_id", seriesStructV2.seriesId);
            extras.putString("enter_from", str);
            extras.putString("previous_page", str2);
            extras.putLong("view_count", seriesStructV2.stats.playVv);
            C1326150kVO.LIZIZ(extras, list, 3);
            return playLetSharePackage;
        }

        public static void LIZJ(Activity activity, final SeriesStructV2 seriesStructV2, List list, final String enterFrom, final String previousPage) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            if (activity != null && seriesStructV2 != null) {
                PlayLetSharePackage playLetSharePackageLIZIZ = LIZIZ(activity, seriesStructV2, list, enterFrom, previousPage);
                String uid = null;
                CommonSharePanel.Builder builder = new CommonSharePanel.Builder(activity, playLetSharePackageLIZIZ, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.15p9
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZJ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                        C1091790ePO.LIZIZ(this, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                        IPlayletMonitorUtilService iPlayletMonitorUtilServiceLIZLLL;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        PlayletServiceProvider.INSTANCE.getClass();
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletMonitorUtilService.class, false);
                        if (serviceFromMap != null) {
                            iPlayletMonitorUtilServiceLIZLLL = (IPlayletMonitorUtilService) serviceFromMap;
                        } else {
                            iPlayletMonitorUtilServiceLIZLLL = PlayletMonitorUtilService.LIZLLL();
                        }
                        Intrinsics.checkNotNullExpressionValue(iPlayletMonitorUtilServiceLIZLLL, "getService(...)");
                        SeriesStructV2 seriesStructV22 = seriesStructV2;
                        iPlayletMonitorUtilServiceLIZLLL.LIZJ(seriesStructV22.seriesId, seriesStructV22.author.getUid(), previousPage, enterFrom, channelKey);
                    }
                }, null, 43));
                builder.setSchemaType(43);
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(playLetSharePackageLIZIZ, enterFrom, -1, null);
                if (imChannelLJJJI != null) {
                    builder.LIZIZ(imChannelLJJJI);
                }
                int i = builder.LJI;
                OutsideShareChannelModel outsideShareChannelModel = new OutsideShareChannelModel(new WechatMomentChannel());
                Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
                outsideShareChannelModel.LJJIIJZLJL(C1094370eTY.LIZ(i));
                OutsideShareChannelModel outsideShareChannelModel2 = new OutsideShareChannelModel(new WechatChannel());
                outsideShareChannelModel2.LJJIIJZLJL(C1094370eTY.LIZ(i));
                OutsideShareChannelModel outsideShareChannelModel3 = new OutsideShareChannelModel(new QzoneChannel());
                outsideShareChannelModel3.LJJIIJZLJL(C1094370eTY.LIZ(i));
                OutsideShareChannelModel outsideShareChannelModel4 = new OutsideShareChannelModel(new QQChannel());
                outsideShareChannelModel4.LJJIIJZLJL(C1094370eTY.LIZ(i));
                OutsideShareChannelModel outsideShareChannelModel5 = new OutsideShareChannelModel(new WeiboChannel(null, null, 3, null));
                outsideShareChannelModel5.LJJIIJZLJL(C1094370eTY.LIZ(i));
                builder.LIZJ(CollectionsKt__CollectionsKt.arrayListOf(outsideShareChannelModel, outsideShareChannelModel2, outsideShareChannelModel3, outsideShareChannelModel4, outsideShareChannelModel5));
                int i2 = builder.LJI;
                ShareChannelModel[] shareChannelModelArr = new ShareChannelModel[2];
                Lazy<Map<String, String>> lazy2 = LinkSharePlatformAction.h;
                ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(i2);
                if (shareLinkParamsLIZ == null) {
                    shareLinkParamsLIZ = new ShareLinkParams();
                }
                shareChannelModelArr[0] = new LinkShareChannelModel(shareLinkParamsLIZ);
                Lazy<Map<String, String>> lazy3 = QrCodeSharePlatformAction.f;
                shareChannelModelArr[1] = new QrCodeShareChannelModel(C1094350eTW.LIZ(i2));
                builder.LJ(CollectionsKt__CollectionsKt.arrayListOf(shareChannelModelArr));
                User user = seriesStructV2.author;
                if (user != null) {
                    uid = user.getUid();
                }
                if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                    builder.LIZLLL(new C20678015p1(seriesStructV2));
                }
                new CommonSharePanel(builder).LIZ(AFLambdaS399S0000000_41.get$arr$(87));
            }
        }
    }
}
