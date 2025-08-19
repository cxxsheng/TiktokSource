package com.ss.android.ugc.aweme.share.utils;

import X.C0XNL;
import X.C1090390eN8;
import X.C1428205bh;
import X.InterfaceC1094340eTV;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Toast;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public final class ShareQrCodeUtils$getSaveListener$1 implements View.OnClickListener {
    public final /* synthetic */ ShareQrcodeConfig a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ C1090390eN8 c;
    public final /* synthetic */ DecorateQrChannel d;

    public ShareQrCodeUtils$getSaveListener$1(Context context, C1090390eN8 c1090390eN8, DecorateQrChannel decorateQrChannel, ShareQrcodeConfig shareQrcodeConfig) {
        this.a = shareQrcodeConfig;
        this.b = context;
        this.c = c1090390eN8;
        this.d = decorateQrChannel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ShareQrCodeUtils$getSaveListener$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ShareQrCodeUtils$getSaveListener$1 shareQrCodeUtils$getSaveListener$1, View view) {
        shareQrCodeUtils$getSaveListener$1.getClass();
        String simpleName = null;
        if (!C1428205bh.LIZ(view, 1200L)) {
            if (!shareQrCodeUtils$getSaveListener$1.a.getQrShowInfo().j) {
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(shareQrCodeUtils$getSaveListener$1.b, "图片正加载中，请耐心等待", (Drawable) null);
            } else {
                C1090390eN8 c1090390eN8 = shareQrCodeUtils$getSaveListener$1.c;
                if (c1090390eN8 != null) {
                    c1090390eN8.LIZIZ(shareQrCodeUtils$getSaveListener$1.d.key());
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                shareQrCodeUtils$getSaveListener$1.a.LJII.put("channel", shareQrCodeUtils$getSaveListener$1.d.key());
                final ShareQrcodeConfig shareQrcodeConfig = shareQrCodeUtils$getSaveListener$1.a;
                final DecorateQrChannel decorateQrChannel = shareQrCodeUtils$getSaveListener$1.d;
                final Context context = shareQrCodeUtils$getSaveListener$1.b;
                final C1090390eN8 c1090390eN82 = shareQrCodeUtils$getSaveListener$1.c;
                ShareQrCodeManager.LJFF(new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$getSaveListener$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createShareItemViews get bitmap time ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb));
                        final DecorateQrChannel decorateQrChannel2 = decorateQrChannel;
                        final ShareQrcodeConfig shareQrcodeConfig2 = shareQrcodeConfig;
                        Context context2 = context;
                        Bitmap.CompressFormat compressFormat = shareQrcodeConfig2.LJIILIIL;
                        final long j = jCurrentTimeMillis;
                        final C1090390eN8 c1090390eN83 = c1090390eN82;
                        decorateQrChannel2.LJ(shareQrcodeConfig2, bitmap, context2, compressFormat, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils.getSaveListener.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                QrCodeMessageV2 qrCodeMessageV2;
                                HashMap<String, String> metaParams;
                                String str;
                                boolean zBooleanValue = bool.booleanValue();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("createShareItemViews share bitmap time ");
                                sb2.append(System.currentTimeMillis() - j);
                                CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb2));
                                if (!zBooleanValue) {
                                    if (shareQrcodeConfig2.LIZIZ == 42) {
                                        IExternalGroupService groupService = IMProxy.get().getGroupService();
                                        String objectId = shareQrcodeConfig2.LIZJ.getObjectId();
                                        String str2 = "";
                                        if (objectId == null) {
                                            objectId = "";
                                        }
                                        QrCodeMessage qrCodeMessage = shareQrcodeConfig2.LIZJ;
                                        if ((qrCodeMessage instanceof QrCodeMessageV2) && (qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage) != null && (metaParams = qrCodeMessageV2.getMetaParams()) != null && (str = metaParams.get("enter_from")) != null) {
                                            str2 = str;
                                        }
                                        groupService.LJJI(objectId, str2);
                                    }
                                } else {
                                    C1090390eN8 c1090390eN84 = c1090390eN83;
                                    if (c1090390eN84 != null) {
                                        c1090390eN84.LJ(decorateQrChannel2.key());
                                    }
                                    InterfaceC1094340eTV dialog = shareQrcodeConfig2.getDymModel().getDialog();
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }, shareQrcodeConfig);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(shareQrCodeUtils$getSaveListener$1.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ShareQrCodeUtils$getSaveListener$1", "com_ss_android_ugc_aweme_share_utils_ShareQrCodeUtils$getSaveListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
