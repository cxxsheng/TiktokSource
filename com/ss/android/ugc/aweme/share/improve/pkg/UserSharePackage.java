package com.ss.android.ugc.aweme.share.improve.pkg;

import X.AbstractC20673315oG;
import X.C1027220cjF;
import X.C1081320e8V;
import X.C1087670eIk;
import X.C1094350eTW;
import X.C1094360eTX;
import X.C1094370eTY;
import X.C10W6;
import X.C1280360jJX;
import X.C1326150kVO;
import X.C20668215nR;
import X.C20668315nS;
import X.C20668515nU;
import X.C20673115oE;
import X.C207487161a;
import X.C785020Uk5;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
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
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class UserSharePackage extends LinkDefaultSharePackage {
    public static final boolean b = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLZ();
    public final User a;

    @Override // com.ss.android.ugc.aweme.share.LinkDefaultSharePackage, com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        String str;
        UrlModel avatarMedium;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (C207487161a.LIZIZ(channel, 4)) {
            C20673115oE c20673115oE = new C20673115oE(getUrl(), null, null, getTitle(), getDescription(), 6);
            User user = this.a;
            if (user == null || (avatarMedium = user.getAvatarMedium()) == null || (urlList = avatarMedium.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            c20673115oE.LIZLLL("thumb_url_for_share", str);
            return c20673115oE;
        }
        return super.selectContent(channel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSharePackage(User user, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = user;
    }

    public static final class Companion {
        public static void LIZ(MobClickHelperV3$TrickEvent event, SharePackage sharePackage, User user) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (user != null && sharePackage != null) {
                for (Map.Entry entry : C785020Uk5.LIZIZ(user).entrySet()) {
                    event.LJIJJLI((String) entry.getKey(), (String) entry.getValue());
                }
                event.LIZLLL("share_id", C20668315nS.LIZJ(sharePackage));
            }
        }

        public static InterfaceC1094210eTI LIZIZ(IntentChannel channel, User user, SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(user, "user");
            if (!C207487161a.LIZIZ(channel, 4)) {
                return C20668215nR.LIZ(5, channel, new ALambdaS265S0300000_42(channel, user, sharePackage, 14), new ALambdaS497S0200000_24(sharePackage, channel, 150));
            }
            return channel;
        }

        @JvmStatic
        public static UserSharePackage LIZJ(User user, Context context, List list, String str, HashMap map, Bundle bundle) {
            String shareTitle;
            String shareWeiboDesc;
            String strRelease;
            String shortId;
            String str2;
            String string;
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(context, "context");
            SharePackage.Builder builder = new SharePackage.Builder();
            String uid = user.getUid();
            String str3 = "";
            if (uid == null) {
                uid = "";
            }
            builder.LIZIZ = uid;
            String string2 = context.getString(R.string.app_name);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            builder.LIZJ("app_name", string2);
            ShareInfo shareInfo = user.getShareInfo();
            String string3 = null;
            if (shareInfo == null || (shareTitle = shareInfo.getShareTitle()) == null) {
                shareTitle = "";
            }
            builder.LIZJ = shareTitle;
            ShareInfo shareInfo2 = user.getShareInfo();
            if (shareInfo2 == null || (shareWeiboDesc = shareInfo2.getShareWeiboDesc()) == null) {
                shareWeiboDesc = "";
            }
            builder.LIZLLL = shareWeiboDesc;
            ShareInfo shareInfo3 = user.getShareInfo();
            if (shareInfo3 != null) {
                strRelease = shareInfo3.getShareUrl();
            } else {
                strRelease = null;
            }
            if (strRelease != null && !StringsKt__StringsJVMKt.startsWith$default(strRelease, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strRelease, "https://", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            String strLIZ = C1280360jJX.LIZ(strRelease);
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.LJ = strLIZ;
            builder.itemType("user");
            String uid2 = user.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            builder.LIZJ("uid", uid2);
            String secUid = user.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            builder.LIZJ("sec_user_id", secUid);
            String nickname = user.getNickname();
            if (nickname == null) {
                nickname = "";
            }
            builder.LIZJ("name", nickname);
            String uniqueId = user.getUniqueId();
            if (uniqueId == null || uniqueId.length() == 0 ? (shortId = user.getShortId()) == null : (shortId = user.getUniqueId()) == null) {
                shortId = "";
            }
            builder.LIZJ("desc", shortId);
            if (!C10W6.LJIL(user)) {
                str2 = "others_homepage";
            } else {
                str2 = "personal_homepage";
            }
            builder.LIZJ("enter_from", str2);
            if (str == null) {
                str = "";
            }
            builder.LIZJ("source", str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    builder.LIZJ((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (UserSharePackage.b) {
                if (bundle != null) {
                    string = bundle.getString("profile_share_enter_from");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "qr_code_detail")) {
                    builder.LIZJ("enter_from", string);
                }
            }
            if (!C10W6.LJIJJ(user) && list != null && list.size() >= 3) {
                C1326150kVO.LIZIZ(builder.LJIIJ, list, 3);
            }
            UserSharePackage userSharePackage = new UserSharePackage(user, builder);
            userSharePackage.getExtras().putSerializable("video_cover", user.getAvatarMedium());
            String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(user, "click", "others_homepage");
            if (strLIZLLL != null) {
                userSharePackage.getExtras().putString("ecom_share_track_params", strLIZLLL);
            }
            if (bundle != null) {
                userSharePackage.getExtras().putAll(bundle);
            }
            String uid3 = user.getUid();
            if (uid3 == null) {
                uid3 = "";
            }
            userSharePackage.addMobParam("unique_id", uid3);
            Bundle extras = userSharePackage.getExtras();
            IExternalShareService shareService = IMProxy.get().getShareService();
            String uid4 = user.getUid();
            if (uid4 != null) {
                str3 = uid4;
            }
            extras.putString("share_panel_id", shareService.LJLILLLLZI(str3));
            C20668515nU c20668515nU = SocialShareExt.Companion;
            if (bundle != null) {
                string3 = bundle.getString("profile_out_share_id");
            }
            c20668515nU.getClass();
            userSharePackage.getExtras().putSerializable("package_social_share_ext", C20668515nU.LIZ(user, string3));
            return userSharePackage;
        }

        public static void LIZLLL(Activity activity, final User user, List list, boolean z, final String previousPage, final String qrCodeStyle, String str, final HashMap map, Bundle bundle) {
            String str2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            Intrinsics.checkNotNullParameter(qrCodeStyle, "qrCodeStyle");
            if (user != null && user.getShareInfo() != null) {
                UserSharePackage userSharePackageLIZJ = LIZJ(user, activity, list, str, null, bundle);
                if (C10W6.LJIL(user)) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                CommonSharePanel.Builder builder = new CommonSharePanel.Builder(activity, userSharePackageLIZJ, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0y7w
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
                    public final void onChannelShare(String channelKey, boolean z2, SharePackage sharePackage, Context context) {
                        String str3;
                        String str4;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!ShareFeedImpl.LJJI().LJIJ(channelKey)) {
                            str3 = "normal_share";
                        } else {
                            str3 = "token";
                        }
                        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("share_person");
                        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                        mobClickHelperV3$TrickEvent.LJ("platform", channelKey, c8398039t);
                        mobClickHelperV3$TrickEvent.LJ("target_id", user.getUid(), c8398039t);
                        mobClickHelperV3$TrickEvent.LJ("share_mode", "normal_share", c8398039t);
                        String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
                        if (strLJFF != null) {
                            mobClickHelperV3$TrickEvent.LJIJJLI("life_share_ext", strLJFF);
                        }
                        if (!TextUtils.isEmpty(previousPage) && !TextUtils.isEmpty(qrCodeStyle)) {
                            mobClickHelperV3$TrickEvent.LJ("enter_from", "qr_code_detail", InterfaceC1992507kW.LIZIZ);
                            mobClickHelperV3$TrickEvent.LJ("previous_page", previousPage, c8398039t);
                            mobClickHelperV3$TrickEvent.LJ("qr_code_style", qrCodeStyle, c8398039t);
                            mobClickHelperV3$TrickEvent.LJIJJLI("share_mode", str3);
                        } else {
                            if (C10W6.LJIL(user)) {
                                str4 = "personal_homepage";
                            } else {
                                str4 = "others_homepage";
                            }
                            mobClickHelperV3$TrickEvent.LJIJJLI("enter_from", str4);
                        }
                        HashMap<String, String> map2 = map;
                        if (map2 != null) {
                            for (Map.Entry<String, String> entry : map2.entrySet()) {
                                mobClickHelperV3$TrickEvent.LJIJJLI(entry.getKey(), entry.getValue());
                            }
                        }
                        boolean z3 = UserSharePackage.b;
                        UserSharePackage.Companion.LIZ(mobClickHelperV3$TrickEvent, sharePackage, user);
                        mobClickHelperV3$TrickEvent.post();
                    }
                }, null, 4));
                builder.setSchemaType(4);
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(userSharePackageLIZJ, str2, -1, null);
                if (imChannelLJJJI != null) {
                    builder.LIZIZ(imChannelLJJJI);
                }
                boolean z2 = UserSharePackage.b;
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
                ArrayList arrayList = new ArrayList();
                Lazy<Map<String, String>> lazy2 = LinkSharePlatformAction.h;
                ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(i2);
                if (shareLinkParamsLIZ == null) {
                    shareLinkParamsLIZ = new ShareLinkParams();
                }
                arrayList.add(new LinkShareChannelModel(shareLinkParamsLIZ));
                if (!z) {
                    Lazy<Map<String, String>> lazy3 = QrCodeSharePlatformAction.f;
                    arrayList.add(new QrCodeShareChannelModel(C1094350eTW.LIZ(i2)));
                }
                builder.LJ(arrayList);
                new CommonSharePanel(builder).LIZ(AFLambdaS399S0000000_41.get$arr$(89));
            }
        }
    }
}
