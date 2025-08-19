package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1087670eIk;
import X.C1091770ePM;
import X.C1094350eTW;
import X.C1094360eTX;
import X.C1280360jJX;
import X.C1326150kVO;
import X.C424370Gdk;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.share.StickerReportChannelModel;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.service.SharePanelChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StickerSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final NewFaceStickerBean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSharePackage(SharePackage.Builder builder, NewFaceStickerBean sticker) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.a = sticker;
    }

    public static final class Companion {
        /* JADX WARN: Type inference failed for: r0v50, types: [T, kotlin.Unit] */
        @JvmStatic
        public static void LIZ(Activity activity, final NewFaceStickerBean sticker, final String str, List list, String str2, final String str3) {
            String shareTitle;
            String shareWeiboDesc;
            String shareUrl;
            String str4;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (sticker != null && sticker.shareInfo != null) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("sticker");
                String str5 = sticker.id;
                if (str5 == null) {
                    str5 = "";
                }
                builder.LIZIZ = str5;
                ShareInfo shareInfo = sticker.shareInfo;
                if (shareInfo == null || (shareTitle = shareInfo.getShareTitle()) == null) {
                    shareTitle = "";
                }
                builder.LIZJ = shareTitle;
                ShareInfo shareInfo2 = sticker.shareInfo;
                if (shareInfo2 == null || (shareWeiboDesc = shareInfo2.getShareWeiboDesc()) == null) {
                    shareWeiboDesc = "";
                }
                builder.LIZLLL = shareWeiboDesc;
                ShareInfo shareInfo3 = sticker.shareInfo;
                if (shareInfo3 != null) {
                    shareUrl = shareInfo3.getShareUrl();
                } else {
                    shareUrl = null;
                }
                String strLIZ = C1280360jJX.LIZ(shareUrl);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                builder.LJ = strLIZ;
                StickerSharePackage stickerSharePackage = new StickerSharePackage(builder, sticker);
                Bundle extras = stickerSharePackage.getExtras();
                extras.putString("app_name", activity.getString(R.string.app_name));
                extras.putSerializable("video_cover", sticker.iconUrl);
                extras.putString("sticker_id", sticker.id);
                extras.putString("sticker_name", sticker.name);
                extras.putInt("user_count", sticker.userCount);
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                extras.putString("group_id", str4);
                extras.putString("user_id", sticker.ownerId);
                if (str2 == null) {
                    str2 = "";
                }
                extras.putString("log_pb", str2);
                extras.putString("enter_from", "prop_page");
                extras.putString("panel_name", "share_2row_panel");
                extras.putString("schema_type", "17");
                extras.putBoolean("is_image_template_sticker", C424370Gdk.LIZLLL(sticker));
                C1326150kVO.LIZJ(extras, "aweme_cover_list", list);
                C1091770ePM c1091770ePM = new C1091770ePM(activity, stickerSharePackage, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0ePQ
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
                        IExternalService orNull;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (Intrinsics.areEqual(str3, "inspiration_card") && ((Intrinsics.areEqual(channelKey, "create_group_share") || Intrinsics.areEqual(channelKey, "chat_merge") || Intrinsics.areEqual(channelKey, "im_friend")) && (orNull = IExternalService.Companion.getOrNull()) != null)) {
                            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: X.0GbH
                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onDismiss() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onFailed() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onOK() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onLoad(AsyncAVService service, long j) {
                                    Intrinsics.checkNotNullParameter(service, "service");
                                    service.uiService().recordService().setAllowCameraReopen(true);
                                }
                            });
                        }
                        if (!Intrinsics.areEqual(channelKey, "create_group_share") && !Intrinsics.areEqual(channelKey, "chat_merge")) {
                            if (Intrinsics.areEqual(channelKey, "share_to_daily")) {
                                channelKey = "share_to_story";
                            } else if (Intrinsics.areEqual(channelKey, "im_friend")) {
                                channelKey = "chat";
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("prop_id", sticker.id);
                            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
                            eventMapBuilderNewBuilder.appendParam("group_id", str);
                            eventMapBuilderNewBuilder.appendParam("from_group_id", str);
                            eventMapBuilderNewBuilder.appendParam("enter_method", "normal_share");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_prop", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage$Companion$shareNewFaceStickerBeanSimpleStyle$sharePanelListener$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                        }
                    }
                }, null, 17));
                c1091770ePM.LJ = 17;
                IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
                ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(c1091770ePM.LJ);
                if (shareLinkParamsLIZ == null) {
                    shareLinkParamsLIZ = new ShareLinkParams();
                }
                c1091770ePM.LIZ(new LinkShareChannelModel(shareLinkParamsLIZ));
                ShareChannelModel shareChannelModelLIZJ = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.ChatMerge.getValue());
                if (shareChannelModelLIZJ != null) {
                    c1091770ePM.LIZ(shareChannelModelLIZJ);
                }
                ShareChannelModel shareChannelModelLIZJ2 = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.CreateGroupShare.getValue());
                if (shareChannelModelLIZJ2 != null) {
                    c1091770ePM.LIZ(shareChannelModelLIZJ2);
                }
                Lazy<Map<String, String>> lazy2 = QrCodeSharePlatformAction.f;
                c1091770ePM.LIZ(new QrCodeShareChannelModel(C1094350eTW.LIZ(c1091770ePM.LJ)));
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    c1091770ePM.LIZ(new StickerReportChannelModel(sticker));
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS382S0000000_24.get$arr$(132));
            }
        }
    }
}
