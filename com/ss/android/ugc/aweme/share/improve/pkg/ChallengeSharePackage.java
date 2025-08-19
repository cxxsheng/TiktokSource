package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1081320e8V;
import X.C1087670eIk;
import X.C1094350eTW;
import X.C1094360eTX;
import X.C1094370eTY;
import X.C1280360jJX;
import X.C1289540jYL;
import X.C1326150kVO;
import X.C20668215nR;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ChallengeSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final Challenge a;

    public static final class Companion {
        public static int LIZLLL(Challenge challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            if (CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge)) {
                return 23;
            }
            return 2;
        }

        public static InterfaceC1094210eTI LIZ(IntentChannel intentChannel, Challenge challenge, String str, ChallengeSharePackage challengeSharePackage) {
            return C20668215nR.LIZ(3, intentChannel, new ALambdaS54S1300000_24(intentChannel, challenge, str, challengeSharePackage, 5), new ALambdaS247S0300000_24(challenge, challengeSharePackage, intentChannel, 56));
        }

        @JvmStatic
        public static ChallengeSharePackage LIZJ(Context context, Challenge challenge, String str, List list) {
            String shareTitle;
            String shareWeiboDesc;
            String shareUrl;
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            Intrinsics.checkNotNullParameter(context, "context");
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("challenge");
            String cid = challenge.getCid();
            String str2 = "";
            if (cid == null) {
                cid = "";
            }
            builder.LIZIZ = cid;
            ShareInfo shareInfo = challenge.getShareInfo();
            String uid = null;
            if (shareInfo == null || (shareTitle = shareInfo.getShareTitle()) == null) {
                shareTitle = "";
            }
            builder.LIZJ = shareTitle;
            ShareInfo shareInfo2 = challenge.getShareInfo();
            if (shareInfo2 == null || (shareWeiboDesc = shareInfo2.getShareWeiboDesc()) == null) {
                shareWeiboDesc = "";
            }
            builder.LIZLLL = shareWeiboDesc;
            ShareInfo shareInfo3 = challenge.getShareInfo();
            if (shareInfo3 != null) {
                shareUrl = shareInfo3.getShareUrl();
            } else {
                shareUrl = null;
            }
            String strLIZ = C1280360jJX.LIZ(shareUrl);
            if (strLIZ != null) {
                str2 = strLIZ;
            }
            builder.LJ = str2;
            ChallengeSharePackage challengeSharePackage = new ChallengeSharePackage(builder, challenge);
            Bundle extras = challengeSharePackage.getExtras();
            extras.putString("app_name", context.getString(R.string.app_name));
            User author = challenge.getAuthor();
            if (author != null) {
                uid = author.getUid();
            }
            extras.putString("uid_for_share", uid);
            extras.putString("challenge_id", challenge.getCid());
            extras.putString("challenge_name", challenge.getChallengeName());
            extras.putBoolean("is_commerce", challenge.isCommerce());
            extras.putLong("view_count", challenge.getDisplayCount());
            extras.putString("from_group_id", str);
            extras.putString("enter_from", "challenge");
            extras.putString("panel_name", "share_2row_panel");
            extras.putString("schema_type", "2");
            C1326150kVO.LIZJ(extras, "cover_thumb", list);
            return challengeSharePackage;
        }

        public static void LIZIZ(Challenge challenge, String channel, boolean z, Context context, String requestId) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Boolean boolValueOf = Boolean.valueOf(z);
            String cid = null;
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                MobClick mobClick = new MobClick();
                mobClick.setEventName("share_challenge");
                mobClick.setLabelName(channel);
                if (challenge != null) {
                    cid = challenge.getCid();
                }
                mobClick.setExtValueString(cid);
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("request_id", requestId);
                mobClick.setJsonObject(c1289540jYL.LIZJ());
                MobClickHelper.onEvent(mobClick);
            }
        }

        public static void LJ(Activity activity, final Challenge challenge, List list, final String requestId, String fromGroupId) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
            if (challenge != null && challenge.getShareInfo() != null) {
                ChallengeSharePackage challengeSharePackageLIZJ = LIZJ(activity, challenge, fromGroupId, list);
                CommonSharePanel.Builder builder = new CommonSharePanel.Builder(activity, challengeSharePackageLIZJ, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0eTZ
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
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onChannelShare channelKey ");
                        sb.append(channelKey);
                        sb.append(" success ");
                        sb.append(z);
                        CrashlyticsWrapper.log("ChallengeSharePackage", StringBuilderCache.release(sb));
                        ChallengeSharePackage.Companion.LIZIZ(challenge, channelKey, z, context, requestId);
                    }
                }, null, Integer.valueOf(LIZLLL(challenge))));
                builder.setSchemaType(LIZLLL(challenge));
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(challengeSharePackageLIZJ, "", -1, null);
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
                new CommonSharePanel(builder).LIZ(AFLambdaS382S0000000_24.get$arr$(NitaOptAB.OPEN_ALL));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeSharePackage(SharePackage.Builder builder, Challenge challenge) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        this.a = challenge;
    }
}
