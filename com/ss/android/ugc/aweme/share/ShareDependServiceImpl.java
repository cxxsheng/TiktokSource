package com.ss.android.ugc.aweme.share;

import X.C1027510cji;
import X.C1081600e8x;
import X.C1081650e92;
import X.C1088560eKB;
import X.C1089850eMG;
import X.C1089860eMH;
import X.C1271630j5S;
import X.C1838710xq6;
import X.C20684815q7;
import X.C20688615qj;
import X.C20704015tD;
import X.C20704115tE;
import X.C20715015uz;
import X.InterfaceC1087550eIY;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import X.InterfaceC20704415tH;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.IMusicCoverService;
import com.ss.android.ugc.aweme.feed.service.MusicCoverService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroGameScreenshotSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MiniAppCopyLinkChannel;
import com.ss.android.ugc.aweme.refactor.main.share.improve.DynamicShareDialog;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.improve.action.GoldLikeShareAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ext.LarkChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareDependServiceImpl extends ShareDependServiceDMTImpl {
    public static volatile ShareDependServiceImpl LIZIZ;

    public static ShareDependServiceImpl LJJLIIIIJ() {
        if (LIZIZ == null) {
            synchronized (ShareDependServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareDependServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ShareDependService LJJLIIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareDependService.class, false);
        if (serviceFromMap != null) {
            return (ShareDependService) serviceFromMap;
        }
        return LJJLIIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final GoldLikeShareAction LJJ(Aweme aweme) {
        return new GoldLikeShareAction(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C1081600e8x LJIIJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1081600e8x(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final MicroAppSharePackage LJIILJJIL(GlobalMicroAppParams.MicroShareInfo shareContent) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        return C20688615qj.LIZ(shareContent, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependServiceDMTImpl, com.ss.android.ugc.aweme.share.ShareDependService
    public final SheetAction LJJJJJL(final Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new SheetAction(aweme) { // from class: X.0e8W
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f110278;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.adIntra.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return R.drawable.__res_0x7f0859b4;
                }
                return R.drawable.__res_0x7f08323a;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String string;
                String str;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                String cache = SharePrefCache.inst().getAdIntroUrlItem().getCache();
                if (TextUtils.isEmpty(cache)) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "https://www.oceanengine.com/mobile/resource/douyin?source=douapp-adshare&main_source=port";
                    }
                    string = (String) callScope.getCallResult().value;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(cache);
                    sb.append('&');
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = "source=douapp-adshare";
                    }
                    sb.append((String) callScope2.getCallResult().value);
                    string = sb.toString();
                }
                ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
                String string2 = context.getString(R.string.__res_0x7f110277);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                shareDependServiceLJJLIIIJ.openAdWebUrl(context, string, string2);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_share_panel");
                if (AccountProxyService.userService().isLogin()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_login", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_self_ad_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.AdIntraAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.AdIntraAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJJLZIJ(Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C20715015uz.LJFF() && !C20715015uz.LJ(aweme)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependServiceDMTImpl, com.ss.android.ugc.aweme.share.ShareDependService
    public final Aweme LJJLI(Aweme aweme) {
        Aweme forwardItem;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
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

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final MicroGameScreenshotSharePackage LJI(Bundle bundle, OnMicroShareEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C20704015tD.LIZIZ(bundle, listener);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C1088560eKB LJIIIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new C1088560eKB(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final MicroAppSharePackage LJJJJLI(GlobalMicroAppParams.MicroShareInfo shareContent, Context context) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C20688615qj.LIZ(shareContent, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJIIZILJ(FragmentActivity fragmentActivity, Aweme aweme) {
        IMusicCoverService iMusicCoverServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicCoverService.class, false);
        if (serviceFromMap != null) {
            iMusicCoverServiceLIZIZ = (IMusicCoverService) serviceFromMap;
        } else {
            iMusicCoverServiceLIZIZ = MusicCoverService.LIZIZ();
        }
        return iMusicCoverServiceLIZIZ.LIZ(fragmentActivity, aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJII(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!C20715015uz.LJFF() && !C20715015uz.LJ(aweme)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("request_id", aweme.getRequestId());
            eventJsonBuilderNewBuilder.addValuePair("enter_from", eventType);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("share_video_tab");
            mobClickObtain.setLabelName("wall_paper_show");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type ");
        sb.append(aweme.getAwemeType());
        String strRelease = StringBuilderCache.release(sb);
        Video video = aweme.getVideo();
        if (video != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" width ");
            sb2.append(video.getWidth());
            sb2.append(" height ");
            sb2.append(video.getHeight());
            strRelease = StringBuilderCache.release(sb2);
        }
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder2.addValuePair("setting", SharePrefCache.inst().getUseLiveWallpaper().getCache());
        eventJsonBuilderNewBuilder2.addValuePair("isInValidValueAweme", Boolean.valueOf(C20715015uz.LJ(aweme)));
        eventJsonBuilderNewBuilder2.addValuePair("message", strRelease);
        C1271630j5S.monitorCommonLog("livewall_not_show", "", eventJsonBuilderNewBuilder2.build());
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LIZ(InterfaceC20704415tH shareDialog, GlobalMicroAppParams.MicroShareInfo shareContent, OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(shareDialog, "shareDialog");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        SharePackage sharePackageStealSharePackage = shareDialog.stealSharePackage();
        if (sharePackageStealSharePackage instanceof MicroAppSharePackage) {
            MicroAppSharePackage readySharePackage = C20688615qj.LIZ(shareContent, (MicroAppSharePackage) sharePackageStealSharePackage);
            shareDialog.updateSharePackage(readySharePackage, onMicroShareEventListener);
            Intrinsics.checkNotNullParameter(readySharePackage, "readySharePackage");
            ALog.i("MiniAppIImFetchBulletDataCallback", "onDataReady");
            synchronized (C20684815q7.class) {
                Function1<? super SharePackage, Unit> function1 = C20684815q7.LIZ;
                if (function1 != null) {
                    function1.invoke(readySharePackage);
                    C20684815q7.LIZ = null;
                    C20684815q7.LIZIZ = null;
                } else {
                    C20684815q7.LIZIZ = readySharePackage;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final InterfaceC20704415tH LJIILL(Activity activity, JSONObject jSONObject, OnMicroShareEventListener listener) {
        boolean zOptBoolean;
        String strOptString;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("is_landScape", false);
        } else {
            zOptBoolean = false;
        }
        Bundle bundle = new Bundle();
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("origin_conversation_id", "");
        } else {
            strOptString = null;
        }
        boolean z = true;
        if (C1027510cji.LIZ(strOptString)) {
            bundle.putString("key_pin_top_group_id", strOptString);
            bundle.putBoolean("hide_recent_share_item", true);
        }
        if (jSONObject != null) {
            if (!jSONObject.optBoolean("useTeamInvitationStyle", false)) {
                strOptString2 = jSONObject.optString("shareImagePath");
                if (C1027510cji.LIZ(strOptString2)) {
                }
            }
            z = false;
        } else if (C1027510cji.LIZ(strOptString2)) {
            z = false;
        }
        bundle.putBoolean("is_landscape", zOptBoolean);
        return C20688615qj.LIZIZ(activity, listener, false, z, bundle, null, 32);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final DynamicShareDialog LJJJJ(Activity activity, String[] strArr, final OnMicroShareEventListener listener) {
        InterfaceC1094210eTI larkChannel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("game");
        MicroAppSharePackage microAppSharePackage = new MicroAppSharePackage(builder);
        microAppSharePackage.a = listener;
        SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
        Bundle extras = microAppSharePackage.getExtras();
        extras.putBoolean("isShieldSelf", true);
        extras.putString("position", "incentive");
        int i = 4;
        String str = "";
        int i2 = 0;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (Intrinsics.areEqual(str2, "copy")) {
                    larkChannel = new MiniAppCopyLinkChannel(microAppSharePackage);
                } else if (Intrinsics.areEqual(str2, ImChannel.k)) {
                    larkChannel = new ImChannel(i, microAppSharePackage, str, i2);
                } else if (Intrinsics.areEqual(str2, "weixin_moments")) {
                    larkChannel = new WechatMomentChannel();
                } else if (Intrinsics.areEqual(str2, "weixin")) {
                    larkChannel = new WechatChannel();
                } else if (Intrinsics.areEqual(str2, "qq")) {
                    larkChannel = new QQChannel();
                } else if (Intrinsics.areEqual(str2, "qzone")) {
                    larkChannel = new QzoneChannel();
                } else if (Intrinsics.areEqual(str2, "weibo")) {
                    larkChannel = new WeiboChannel(activity, null, 2, null);
                } else if (Intrinsics.areEqual(str2, "toutiao")) {
                    larkChannel = new ToutiaoChannel();
                } else if (Intrinsics.areEqual(str2, "lark")) {
                    larkChannel = new LarkChannel();
                }
                builder2.addChannel(larkChannel);
            }
        }
        if (builder2.getChannels().isEmpty()) {
            builder2.addChannel(new MiniAppCopyLinkChannel(microAppSharePackage));
            builder2.addChannel(new ImChannel(i, microAppSharePackage, str, i2));
        }
        ShareProxyService.shareService().injectUniversalConfig(builder2, activity, true);
        builder2.sharePackage(microAppSharePackage);
        builder2.setSchemeType(34);
        builder2.imHooker(new InterfaceC1087550eIY() { // from class: X.15ps
            @Override // X.InterfaceC1087550eIY
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC1087550eIY
            public final boolean onPreShare(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                return true;
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZ(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onSuccess("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onCancel("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onFail("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
                C1087630eIg.LIZJ(this, sharePackage, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                C1087630eIg.LIZIZ(sharePackage, function1);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list) {
                C1087630eIg.LIZLLL(this, sharePackage, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onChannelShare(String channel, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onItemClick(channel, true);
            }
        });
        builder2.listener(new InterfaceC1093650eSO() { // from class: X.15qm
            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                listener.onCancel("");
            }

            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI interfaceC1094210eTI, boolean z, SharePackage sharePackage, Context context) {
                C1553570qQC.LIZ(interfaceC1094210eTI, context);
            }
        });
        DynamicShareDialog dynamicShareDialog = new DynamicShareDialog(activity, builder2.build(), R.style.__res_0x7f120703);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dynamicShareDialog, new DialogInterface.OnCancelListener() { // from class: X.15tG
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                listener.onCancel("");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dynamicShareDialog);
        return dynamicShareDialog;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final InterfaceC20704415tH LJJIIZ(Activity activity, OnMicroShareEventListener listener, boolean z, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C20688615qj.LIZIZ(activity, listener, z, false, null, arrayList, 24);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJIJI(Activity activity, Bundle bundle, OnMicroShareEventListener listener, boolean z) {
        boolean z2;
        boolean z3;
        IExternalExperimentService experimentService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bundle != null && bundle.getInt("is_landScape") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        MicroGameScreenshotSharePackage microGameScreenshotSharePackageLIZIZ = C20704015tD.LIZIZ(bundle, listener);
        if (activity instanceof FragmentActivity) {
            final C20704115tE c20704115tE = new C20704115tE(activity, microGameScreenshotSharePackageLIZIZ, z2, listener, z);
            C1089850eMG c1089850eMG = new C1089850eMG();
            c1089850eMG.LIZIZ(SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene());
            c1089850eMG.LIZJ = true;
            c1089850eMG.LIZIZ = microGameScreenshotSharePackageLIZIZ;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());
            arrayList.add(ShareFunctionKey.COPY_LINK.getFunctionKey());
            c1089850eMG.LJFF = arrayList;
            c1089850eMG.LJ = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.config.producer.GameScreenshotShareConfigProducer$getShareCallback$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z4) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z4);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20704115tE.d.onCancel("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20704115tE.d.onFail("");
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
                public void onShareSuccess(SharePackage sharePackage, boolean z4) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20704115tE.d.onSuccess("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                    Intrinsics.checkNotNullParameter(contractList, "contractList");
                    c20704115tE.d.onSuccess(null, contractList);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String channel, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    onChannelShare(channel, false, sharePackage, c20704115tE.a);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z4, IMContact iMContact, String str) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z4, iMContact, str);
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
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle2);
                    c20704115tE.d.onCancel("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String channelKey, boolean z4, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!Intrinsics.areEqual(channelKey, IMShareContactType.CONTACT.getKey()) && !Intrinsics.areEqual(channelKey, IMShareContactType.RECENT.getKey())) {
                        if (C1081650e92.LIZIZ(channelKey)) {
                            c20704115tE.d.onItemClick("chat_merge", true);
                            return;
                        }
                        return;
                    }
                    c20704115tE.d.onItemClick("chat_mergeIM", true);
                }
            };
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) != null && experimentService.LJJJJLI()) {
                z3 = c20704115tE.e;
            } else {
                z3 = true;
            }
            c1089850eMG.LIZLLL = !z3;
            c1089850eMG.LJIIIZ = new C1838710xq6(0);
            c1089850eMG.LJIIJ = 68;
            boolean z4 = c20704115tE.c;
            c1089850eMG.LJIIIIZZ = z4;
            c1089850eMG.LJJIFFI = true;
            c1089850eMG.LJII = z4;
            C1089860eMH config = c1089850eMG.LIZ();
            Intrinsics.checkNotNullParameter(config, "config");
            c20704115tE.f = config;
            IExternalShareService shareService = IMProxy.get().getShareService();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareService.openSharePanel((FragmentActivity) activity, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJL(Context context, Aweme aweme, int i, String eventType, String enterMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LJIJJ(aweme, eventType, context, enterMethod, i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03f9 A[PHI: r1
      0x03f9: PHI (r1v10 java.lang.String) = (r1v5 java.lang.String), (r1v11 java.lang.String) binds: [B:180:0x03f7, B:178:0x03f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ff A[PHI: r1
      0x03ff: PHI (r1v9 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:180:0x03f7, B:182:0x03fd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme r32, java.lang.String r33, android.content.Context r34, java.lang.String r35, int r36, java.util.HashMap<java.lang.String, java.lang.String> r37) {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, android.content.Context, java.lang.String, int, java.util.HashMap):void");
    }
}
