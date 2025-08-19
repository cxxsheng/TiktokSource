package com.ss.android.ugc.aweme.share;

import X.C1089300eLN;
import X.C12ZW;
import X.C14NC;
import X.C14ND;
import X.C14NE;
import X.C14NO;
import X.C14NT;
import X.C1750850vYO;
import X.C1865690yXc;
import X.C20676915oq;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.BaseImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareDailyChannel;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveShareService implements ILiveShareService {
    public static volatile LiveShareService singletonServiceImplInstanceOfSPI;

    public static LiveShareService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (LiveShareService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new LiveShareService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public C14NT getShareCallback() {
        return LiveSharePackage.g;
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public Object getThisCompanionObject() {
        return LiveSharePackage.f;
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public InterfaceC1094210eTI createBaseImChannel() {
        return new BaseImChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public InterfaceC1094210eTI createShareDailyChannel() {
        return new ShareDailyChannel();
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void unRegister() {
        LiveSharePackage.f.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void setLiveShareCallback(C14NT c14nt) {
        LiveSharePackage.g = c14nt;
    }

    public static ILiveShareService createILiveShareServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveShareService.class, z);
        if (serviceFromMap != null) {
            return (ILiveShareService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public Drawable getPromotionDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C12ZW.LIZLLL(context, R.drawable.__res_0x7f0859ac);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public String getChannelKey(C14ND channelProxy) {
        Intrinsics.checkNotNullParameter(channelProxy, "channelProxy");
        if (Intrinsics.areEqual(channelProxy, C14NC.LIZ)) {
            String str = ImChannel.k;
            return ImChannel.k;
        }
        if (Intrinsics.areEqual(channelProxy, C14NE.LIZ)) {
            return "share_to_story";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public C14NO parseLive(ShareParams params, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        return LiveSharePackage.Companion.LJII(params, context);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public InterfaceC1094210eTI keyToChannel(String key, Activity activity) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C1089300eLN.LIZ(key, activity);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void setImChannelCallback(InterfaceC1094210eTI channel, Callback<RelationPanelData> callback) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (channel instanceof ImChannel) {
            ((ImChannel) channel).LIZ(callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void getQrCodeUrl(int i, String id, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (iShareUtilServiceLJJJLIIL != null) {
            iShareUtilServiceLJJJLIIL.LJJIFFI(i, id, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void shareLive(Activity activity, ShareParams live, C14NT callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveSharePackage.Companion.LJIIIIZZ(activity, live, callback);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void shareLiveNew(Activity activity, ShareParams live, C14NT callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveSharePackage.Companion.LJIIIZ(activity, live, callback);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void shareWeb(Activity activity, LiveWebShareParams params, C14NT callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20676915oq.LIZJ(activity, params, callback);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public EnterRelationParams convertToEnterRelationParams(Context context, C14NO liveSharePackage, ShareParams param) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveSharePackage, "liveSharePackage");
        Intrinsics.checkNotNullParameter(param, "param");
        String enterFrom = param.getEnterFrom();
        String screenshotImageUrl = param.getScreenshotImageUrl();
        if (param.isHalfScreen()) {
            i = 24;
        } else {
            i = 1;
        }
        SharePackage sharePackage = null;
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i, null);
        if (i == 24) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        builderLIZ.LIZ.f10894Y = i2;
        builderLIZ.setEnterMethod(enterFrom);
        builderLIZ.LIZ.z = 3;
        if (screenshotImageUrl != null && screenshotImageUrl.length() != 0) {
            C1750850vYO c1750850vYO = ImageSharePackage.a;
            Intrinsics.checkNotNull(enterFrom);
            ImageSharePackage imageSharePackageLIZ = c1750850vYO.LIZ(screenshotImageUrl, enterFrom, "");
            Bundle extras = imageSharePackageLIZ.getExtras();
            if (extras != null) {
                extras.putBoolean("is_landscape_opt_enable", liveSharePackage.LIZ().getBoolean("is_landscape_opt_enable"));
            }
            List<? extends SharePackage> listListOf = CollectionsKt__CollectionsKt.listOf(imageSharePackageLIZ, liveSharePackage);
            Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.sharer.ui.SharePackage>");
            builderLIZ.LIZ.h = listListOf;
            AhaUtil.Companion.getClass();
            builderLIZ.LIZJ(Integer.valueOf(C1865690yXc.LIZ(30.0f)), "key_config_share_panel_cover_height");
            builderLIZ.LIZJ(context.getString(R.string.__res_0x7f11810f), "key_config_share_panel_check_tips");
            builderLIZ.LIZJ(context.getString(R.string.__res_0x7f118110), "key_config_share_panel_uncheck_tips");
        } else {
            if (liveSharePackage instanceof LiveSharePackage) {
                sharePackage = (SharePackage) liveSharePackage;
            }
            builderLIZ.LIZ.b = sharePackage;
        }
        return builderLIZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public InterfaceC1094210eTI keyToChannel(String key, Activity activity, EnterRelationParams enterRelationParams, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C1089300eLN.LIZIZ(key, activity, enterRelationParams, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ILiveShareService
    public void getQrCodeUrlFromUrl(int i, String id, String editionUid, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(editionUid, "editionUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (iShareUtilServiceLJJJLIIL != null) {
            iShareUtilServiceLJJJLIIL.LJIJJLI(i, id, editionUid, callback);
        }
    }
}
