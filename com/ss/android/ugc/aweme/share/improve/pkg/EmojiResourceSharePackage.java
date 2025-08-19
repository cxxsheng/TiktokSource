package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1087030eHi;
import X.C1087670eIk;
import X.C1091770ePM;
import X.C1094630eTy;
import X.C20662215mT;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.channel.EmojiSharePswAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.channel.EmojiShareQrCodeAdapterChannelModel;
import com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.EmojiResourcesShareQrCodeParams;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.service.SharePanelChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.SharePwsChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EmojiResourceSharePackage extends SharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiResourceSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public static final class Companion {
        public static void LIZ(SharePackage sharePackage, String platform) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Bundle extras = sharePackage.getExtras();
            String string = extras.getString("author_id");
            long j = extras.getLong("emoji_resource_id");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "store_emoji_detail");
            eventMapBuilderNewBuilder.appendParam("emoji_set_id", j);
            eventMapBuilderNewBuilder.appendParam("emoji_author_id", string);
            eventMapBuilderNewBuilder.appendParam("platform", platform);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_emoji", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage$Companion", "mobShareClick", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;)V", "0");
        }

        public static void LIZIZ(final Activity activity, long j, String displayName, String showIconUrl, String enterFrom, String authorId, String scene, String chatType, String str) {
            String desc = str;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(showIconUrl, "showIconUrl");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(authorId, "authorId");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(chatType, "chatType");
            Intrinsics.checkNotNullParameter(desc, "desc");
            if (!IMExtensionsKt.isNonNullOrEmpty(desc)) {
                desc = "表情包";
            }
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("emoji_resource");
            builder.getClass();
            builder.LIZJ = displayName;
            builder.LIZ(desc);
            builder.LJ = showIconUrl;
            final EmojiResourceSharePackage emojiResourceSharePackage = new EmojiResourceSharePackage(builder);
            Bundle extras = emojiResourceSharePackage.getExtras();
            extras.putLong("emoji_resource_id", j);
            extras.putString("enter_from", enterFrom);
            extras.putString("author_id", authorId);
            extras.putString(Scene.SCENE_SERVICE, scene);
            extras.putString("platform", "chat_merge");
            extras.putString("enter_method", "click_share_button");
            extras.putString("chat_type", chatType);
            extras.putString("schema_type", "50");
            extras.putString("panel_name", "share_2row_panel");
            emojiResourceSharePackage.getExtras().putBoolean("without_dialog", true);
            IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
            C1087030eHi c1087030eHiLIZ = C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0eT2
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
                    if (!TextUtils.isEmpty(channelKey)) {
                        if (Intrinsics.areEqual(channelKey, "share_password")) {
                            EmojiResourceSharePackage.Companion.LIZ(sharePackage, "share_password");
                        } else {
                            if (!Intrinsics.areEqual(channelKey, "qr_code")) {
                                return;
                            }
                            EmojiResourceSharePackage.Companion.LIZ(sharePackage, "qr_code");
                        }
                    }
                }
            }, null, -1);
            c1087030eHiLIZ.LJIILIIL = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage$Companion$newEmojiShare$commonConfigBuilder$2$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact contact) {
                    Intrinsics.checkNotNullParameter(contact, "contact");
                    IImShareCallback.DefaultImpls.onContactSelect(this, contact);
                    EmojiResourceSharePackage.Companion.LIZ(emojiResourceSharePackage, "chat_head");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str2, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str2, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z, IMContact iMContact, String str2) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, str2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str2, boolean z, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str2, z, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
                }
            };
            C20662215mT c20662215mT = new C20662215mT() { // from class: X.0eT5
            };
            c20662215mT.LIZIZ = new C1094630eTy() { // from class: X.0eT3
                @Override // X.C1094630eTy
                public final void LIZJ(String desc2) {
                    Intrinsics.checkNotNullParameter(desc2, "desc");
                    IMProxy.get().getGroupService().LJJJJI(activity, desc2, emojiResourceSharePackage);
                }
            };
            C1091770ePM c1091770ePM = new C1091770ePM(activity, emojiResourceSharePackage, c1087030eHiLIZ);
            c1091770ePM.LJII = R.style.__res_0x7f120718;
            ShareChannelModel shareChannelModelLIZJ = iShareFeedServiceLJJI.LIZJ(SharePanelChannelKey.ChatMerge.getValue());
            if (shareChannelModelLIZJ != null) {
                c1091770ePM.LIZ(shareChannelModelLIZJ);
            }
            final EmojiResourcesShareQrCodeParams emojiResourcesShareQrCodeParams = EmojiResourcesShareQrCodeParams.INSTANCE;
            c1091770ePM.LIZ(new EmojiShareQrCodeAdapterChannelModel(new QrCodeSharePlatformAction(emojiResourceSharePackage, emojiResourcesShareQrCodeParams) { // from class: X.0eT4
                @Override // com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction, X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int iconId() {
                    return R.drawable.__res_0x7f085303;
                }

                @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int labelId() {
                    return R.string.__res_0x7f1172ea;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(50, emojiResourceSharePackage, null, emojiResourcesShareQrCodeParams);
                    Intrinsics.checkNotNullParameter(emojiResourceSharePackage, "sharePackage");
                }
            }));
            c1091770ePM.LIZ(new EmojiSharePswAdapterChannelModel(new CommandSharePlatformChannel(50, emojiResourceSharePackage, new SharePwsChannel(), c20662215mT, 16)));
            new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS382S0000000_24.get$arr$(128));
        }
    }
}
