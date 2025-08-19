package com.ss.android.ugc.aweme.search.vision.share;

import X.C1027220cjF;
import X.C20656015lT;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Toast;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.mob.ShareMobEvent;
import com.ss.android.ugc.aweme.settings.ScreenshotCanShowOutsideChannel;
import com.ss.android.ugc.aweme.share.IScreenshotAction;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareItemAction implements IScreenshotAction {
    public final IScreenshotCommonModel LIZ;
    public final InterfaceC1081140e8D LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public final AbstractChannel LIZLLL;

    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean canShow() {
        C20656015lT c20656015lT;
        Activity activity;
        if (!ScreenshotCanShowOutsideChannel.getCanShow()) {
            return false;
        }
        IScreenshotCommonModel iScreenshotCommonModel = this.LIZ;
        if (!(iScreenshotCommonModel instanceof C20656015lT) || (c20656015lT = (C20656015lT) iScreenshotCommonModel) == null || (activity = c20656015lT.LIZIZ) == null || !this.LIZLLL.isInstalled(activity)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean execute() {
        C20656015lT c20656015lT;
        Activity activity;
        boolean z;
        String strLIZ;
        String strOptString;
        IScreenshotCommonModel iScreenshotCommonModel;
        SharePackage sharePackage;
        Bundle extras;
        String string;
        String string2;
        IECSaveQrCodeService iECSaveQrCodeService;
        SharePackage sharePackage2;
        Bundle extras2;
        SharePackage sharePackage3;
        Bundle extras3;
        String string3;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        SharePackage sharePackage4;
        Bundle extras4;
        SharePackage sharePackage5;
        Bundle extras5;
        String string4;
        String strOptString3;
        JSONObject jSONObjectOrNull3;
        IScreenshotCommonModel iScreenshotCommonModel2 = this.LIZ;
        if (iScreenshotCommonModel2 instanceof C20656015lT) {
            c20656015lT = (C20656015lT) iScreenshotCommonModel2;
        } else {
            c20656015lT = null;
        }
        String strKey = this.LIZLLL.key();
        IScreenshotCommonModel iScreenshotCommonModel3 = this.LIZ;
        if (iScreenshotCommonModel3 != null && (sharePackage5 = iScreenshotCommonModel3.getSharePackage()) != null && (extras5 = sharePackage5.getExtras()) != null && (string4 = extras5.getString("photo_search_share_mob_extra")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(string4);
                ShareMobEvent shareMobEvent = new ShareMobEvent();
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        shareMobEvent.LJJI(next, jSONObject.optString(next));
                    }
                }
                shareMobEvent.LJJI("platform", strKey);
                shareMobEvent.post();
                String strOptString4 = jSONObject.optString("client_params");
                if (strOptString4 != null && (jSONObjectOrNull3 = StringExt_androidKt.toJSONObjectOrNull(strOptString4)) != null) {
                    strOptString3 = jSONObjectOrNull3.optString("ecom_share_track_params");
                } else {
                    strOptString3 = null;
                }
                C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(strOptString3, "good", strKey, "qr_code", null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.sha155", "me", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (c20656015lT != null) {
            activity = c20656015lT.LIZIZ;
        } else {
            activity = null;
        }
        if (activity != null && !this.LIZLLL.isInstalled(activity)) {
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showToast(activity, ShareManager.inst().getShareItem(this.LIZLLL.key()).LIZ(activity), (Drawable) null);
            return true;
        }
        IScreenshotCommonModel iScreenshotCommonModel4 = this.LIZ;
        int i = 0;
        if (iScreenshotCommonModel4 != null && (sharePackage4 = iScreenshotCommonModel4.getSharePackage()) != null && (extras4 = sharePackage4.getExtras()) != null && extras4.getBoolean("screenshot_share_outside")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strKey2 = this.LIZLLL.key();
            new WechatChannel();
            if (!Intrinsics.areEqual(strKey2, "weixin") && !Intrinsics.areEqual(strKey2, new WechatMomentChannel().key())) {
                if (!Intrinsics.areEqual(strKey2, new QQChannel().key()) && !Intrinsics.areEqual(strKey2, new QzoneChannel().key())) {
                    strLIZ = LIZ(this.LIZLLL);
                } else {
                    strLIZ = "QQ";
                }
            } else {
                strLIZ = "微信";
            }
        } else {
            strLIZ = LIZ(this.LIZLLL);
        }
        IScreenshotCommonModel iScreenshotCommonModel5 = this.LIZ;
        if (iScreenshotCommonModel5 != null && (sharePackage3 = iScreenshotCommonModel5.getSharePackage()) != null && (extras3 = sharePackage3.getExtras()) != null && (string3 = extras3.getString("photo_search_share_mob_extra")) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(string3)) != null && (strOptString2 = jSONObjectOrNull.optString("client_params")) != null && (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString2)) != null) {
            strOptString = jSONObjectOrNull2.optString("screen_shot_with_qr", "0");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION) && (iScreenshotCommonModel = this.LIZ) != null && (sharePackage = iScreenshotCommonModel.getSharePackage()) != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("file_path")) != null && StringExtKt.isNotNullOrEmpty(string)) {
            Context context = UGFileUtilsKt.getContext();
            IScreenshotCommonModel iScreenshotCommonModel6 = this.LIZ;
            if (iScreenshotCommonModel6 == null || (sharePackage2 = iScreenshotCommonModel6.getSharePackage()) == null || (extras2 = sharePackage2.getExtras()) == null || (string2 = extras2.getString("file_path")) == null) {
                string2 = "";
            }
            String strKey3 = this.LIZLLL.key();
            switch (strKey3.hashCode()) {
                case -1134307907:
                    if (strKey3.equals("toutiao")) {
                        i = 5;
                        break;
                    }
                    break;
                case -929929834:
                    if (strKey3.equals("weixin_moments")) {
                        i = 3;
                        break;
                    }
                    break;
                case -791575966:
                    if (strKey3.equals("weixin")) {
                        i = 1;
                        break;
                    }
                    break;
                case 3616:
                    if (strKey3.equals("qq")) {
                        i = 4;
                        break;
                    }
                    break;
                case 108102557:
                    if (strKey3.equals("qzone")) {
                        i = 7;
                        break;
                    }
                    break;
                case 113011944:
                    if (strKey3.equals("weibo")) {
                        i = 6;
                        break;
                    }
                    break;
                case 1406022185:
                    if (strKey3.equals("save_local")) {
                        i = 2;
                        break;
                    }
                    break;
            }
            final ALambdaS123S1200000_42 aLambdaS123S1200000_42 = new ALambdaS123S1200000_42(this, activity, strLIZ, 11);
            Intrinsics.checkNotNullParameter(context, "context");
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && (iECSaveQrCodeService = iECHostService.getIECSaveQrCodeService()) != null) {
                iECSaveQrCodeService.saveQrCode(context, string2, i, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.search.vision.share.ShareItemAction$downLoadQr$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                        boolean zBooleanValue = bool.booleanValue();
                        String path = str;
                        Intrinsics.checkNotNullParameter(path, "path");
                        Function1<Boolean, Unit> function1 = aLambdaS123S1200000_42;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正在跳转至");
        sb.append(strLIZ);
        sb.append((char) 8230);
        DuxToast.showToast(activity, StringBuilderCache.release(sb), (Drawable) null);
        ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(this.LIZLLL.key()), activity);
        return true;
    }

    public final String LIZ(InterfaceC1094210eTI interfaceC1094210eTI) {
        Intrinsics.checkNotNullParameter(interfaceC1094210eTI, "<this>");
        String strKey = interfaceC1094210eTI.key();
        new WechatChannel();
        if (Intrinsics.areEqual(strKey, "weixin")) {
            return "微信";
        }
        if (Intrinsics.areEqual(strKey, new QQChannel().key())) {
            return "QQ";
        }
        if (Intrinsics.areEqual(strKey, new WechatMomentChannel().key())) {
            return "朋友圈";
        }
        if (Intrinsics.areEqual(strKey, new QzoneChannel().key())) {
            return "QQ空间";
        }
        if (Intrinsics.areEqual(strKey, new WeiboChannel(null, null, 3, null).key())) {
            return "微博";
        }
        if (Intrinsics.areEqual(strKey, new ToutiaoChannel().key())) {
            return "今日头条";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShareItemAction(IScreenshotCommonModel iScreenshotCommonModel, InterfaceC1081140e8D channelKey, Function1<? super Integer, Unit> cb) {
        AbstractChannel wechatChannel;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZ = iScreenshotCommonModel;
        this.LIZIZ = channelKey;
        this.LIZJ = cb;
        if (channelKey == ChannelKey.qq) {
            wechatChannel = new QQChannel();
        } else if (channelKey == ChannelKey.qzone) {
            wechatChannel = new QzoneChannel();
        } else if (channelKey == ChannelKey.weixin) {
            wechatChannel = new WechatChannel();
        } else if (channelKey == ChannelKey.weixin_moments) {
            wechatChannel = new WechatMomentChannel();
        } else if (channelKey == ChannelKey.weibo) {
            wechatChannel = new WeiboChannel(null, null, 3, null);
        } else if (channelKey == ChannelKey.toutiao) {
            wechatChannel = new ToutiaoChannel();
        } else if (channelKey == ChannelKey.saveLocal) {
            wechatChannel = new SaveLocalChannel();
        } else {
            wechatChannel = new WechatChannel();
        }
        this.LIZLLL = wechatChannel;
    }
}
