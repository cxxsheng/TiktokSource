package com.ss.android.ugc.aweme.live.hostbusiness;

import X.InterfaceC1094210eTI;
import Y.ACallableS15S1100000_24;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.live.hostbusiness.QrImChannel;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class QrImChannel extends DecorateQrChannel {
    public final SharePackage b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrImChannel(SharePackage sharePackage, InterfaceC1094210eTI baseImChannel) {
        super(baseImChannel);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(baseImChannel, "baseImChannel");
        this.b = sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
    public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, final Context context, Bitmap.CompressFormat compressFormat, final Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            listener.invoke(Boolean.FALSE);
        } else {
            Task.call(new ACallableS15S1100000_24(bitmap, 2), Task.BACKGROUND_EXECUTOR).continueWith(new Continuation() { // from class: X.0eTs
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    IExternalContactSelectPanelService contactSelectPanelService;
                    HashMap<String, String> logExtraParams;
                    QrImChannel qrImChannel = this.a;
                    Context context2 = context;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    String str = (String) result;
                    Function1<Boolean, Unit> function1 = listener;
                    qrImChannel.getClass();
                    if (str != null && str.length() != 0) {
                        String string = qrImChannel.b.getExtras().getString("enter_from");
                        if (string == null) {
                            string = "";
                        }
                        if (!AccountProxyService.userService().isLogin()) {
                            AccountProxyService.showLogin(C1280360jJX.LIZIZ(context2), string, "click_shareim_button");
                        } else {
                            function1.invoke(Boolean.TRUE);
                            ImageSharePackage imageSharePackageLIZ = ImageSharePackage.a.LIZ(str, string, "click_shareim_button");
                            Bundle extras = imageSharePackageLIZ.getExtras();
                            extras.putString("push_guide_share_scene", qrImChannel.b.getExtras().getString("push_guide_share_scene"));
                            extras.putBoolean("key_enable_share_panel_push_guide", qrImChannel.b.getExtras().getBoolean("key_enable_share_panel_push_guide"));
                            extras.putBoolean("key_no_read_external_storage", true);
                            Parcelable parcelable = qrImChannel.b;
                            if ((parcelable instanceof C14NO) && (logExtraParams = ((C14NO) parcelable).LIZIZ().getLogExtraParams()) != null && !logExtraParams.isEmpty()) {
                                extras.putString("expect_mob_event_name", "share_live");
                                HashMap map = new HashMap();
                                map.putAll(((C14NO) qrImChannel.b).LIZIZ().getLogExtraParams());
                                map.put("share_type", "pic");
                                extras.putSerializable("expect_mob_extra_data", map);
                            }
                            IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                            if (iIMServiceLJIILLIIL != null && (contactSelectPanelService = iIMServiceLJIILLIIL.getContactSelectPanelService()) != null) {
                                contactSelectPanelService.enterChooseContactForFeedMore(context2, imageSharePackageLIZ, null, null, null, null, null, null, new ChooseMode.Button("分享"), false, false, null, null, null, false, false, null, false, null, false, false);
                            }
                        }
                    } else {
                        function1.invoke(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
