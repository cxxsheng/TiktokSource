package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter;

import X.AbstractC20650415kZ;
import X.C022I;
import X.C1092190eQ2;
import X.C1280360jJX;
import X.C20650815kd;
import X.C20651215kh;
import X.InterfaceC20650615kb;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV1;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS188S0400000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class GoodsPosterHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ShareQrcodeConfig config, InterfaceC20650615kb listener) {
        QRCodeInfo qRCodeInfo;
        String shareScene;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ShareQrCodeManager shareQrCodeManager = ShareQrCodeManager.LIZ;
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ);
        if (qRCodeInfoLIZLLL != null) {
            listener.LIZ(qRCodeInfoLIZLLL);
            return;
        }
        if (!shareQrCodeManager.LIZ(config.LIZJ, listener)) {
            return;
        }
        QRCodeInfo qRCodeInfo2 = config.LJI;
        if (qRCodeInfo2 != null && qRCodeInfo2.LJJLJ() != null) {
            shareQrCodeManager.LJIIJ(config.LIZJ, qRCodeInfo2);
            return;
        }
        QrCodeMessage qrCodeMessage = config.LIZJ;
        try {
            if (qrCodeMessage instanceof QrCodeMessageV2) {
                int i = config.LIZIZ;
                String objectId = qrCodeMessage.getObjectId();
                String strLIZIZ = C022I.LIZIZ(((QrCodeMessageV2) qrCodeMessage).getMetaParams());
                int qrCodeType = ((QrCodeMessageV2) qrCodeMessage).getQrCodeType();
                HashMap<String, String> activityInfo = ((QrCodeMessageV2) qrCodeMessage).getActivityInfo();
                String shareScene2 = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                if (shareScene2 != null && shareScene2.length() != 0) {
                    shareScene = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                } else {
                    shareScene = null;
                }
                qRCodeInfo = QRCodeApi.LIZIZ(i, objectId, qrCodeType, strLIZIZ, shareScene, activityInfo);
            } else {
                int i2 = config.LIZIZ;
                String objectId2 = qrCodeMessage.getObjectId();
                Intrinsics.checkNotNull(qrCodeMessage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV1");
                qRCodeInfo = QRCodeApi.LIZ(i2, objectId2, ((QrCodeMessageV1) qrCodeMessage).getEditionId());
            }
            Intrinsics.checkNotNull(qRCodeInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.goo7.goo25", "gqrcodi", "java/lang/Exception", ProfileManager.VERSION);
            qRCodeInfo = new QRCodeInfo();
        }
        config.LJI = qRCodeInfo;
        ShareQrCodeManager.LIZ.LJIIJ(qrCodeMessage, qRCodeInfo);
    }

    public static Object LIZLLL(ShareQrcodeConfig shareQrcodeConfig, Continuation continuation) {
        QRCodeInfo qRCodeInfo;
        boolean z;
        String shareScene;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(shareQrcodeConfig.LIZJ);
        if (qRCodeInfoLIZLLL != null) {
            Result.m1866constructorimpl(qRCodeInfoLIZLLL);
            safeContinuation.resumeWith(qRCodeInfoLIZLLL);
        } else {
            QrCodeMessage qrCodeMessage = shareQrcodeConfig.LIZJ;
            try {
                if (qrCodeMessage instanceof QrCodeMessageV2) {
                    int i = shareQrcodeConfig.LIZIZ;
                    String objectId = qrCodeMessage.getObjectId();
                    String strLIZIZ = C022I.LIZIZ(((QrCodeMessageV2) qrCodeMessage).getMetaParams());
                    int qrCodeType = ((QrCodeMessageV2) qrCodeMessage).getQrCodeType();
                    HashMap<String, String> activityInfo = ((QrCodeMessageV2) qrCodeMessage).getActivityInfo();
                    String shareScene2 = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                    if (shareScene2 != null && shareScene2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        shareScene = null;
                    } else {
                        shareScene = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                    }
                    qRCodeInfo = QRCodeApi.LIZIZ(i, objectId, qrCodeType, strLIZIZ, shareScene, activityInfo);
                } else {
                    int i2 = shareQrcodeConfig.LIZIZ;
                    String objectId2 = qrCodeMessage.getObjectId();
                    Intrinsics.checkNotNull(qrCodeMessage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV1");
                    qRCodeInfo = QRCodeApi.LIZ(i2, objectId2, ((QrCodeMessageV1) qrCodeMessage).getEditionId());
                }
                Intrinsics.checkNotNull(qRCodeInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.goo7.goo25", "gqrias", "java/lang/Exception", ProfileManager.VERSION);
                qRCodeInfo = new QRCodeInfo();
            }
            shareQrcodeConfig.LJI = qRCodeInfo;
            ShareQrCodeManager.LIZ.LJIIJ(qrCodeMessage, qRCodeInfo);
            Result.m1866constructorimpl(qRCodeInfo);
            safeContinuation.resumeWith(qRCodeInfo);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static ShareQrcodeConfig LIZ(final ShareQrCodeParams params, final SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        QrShowInfo qrShowInfoLJIIL = params.LJIIL(C1280360jJX.LIZIZ(context), sharePackage);
        qrShowInfoLJIIL.getClass();
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.15kj
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILJJIL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startShare config ");
                sb.append(config);
                CrashlyticsWrapper.log("ShoppingPreviewHelper", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZLLL(ShareQrcodeConfig config, String viewType) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                return params.LJIILLIIL(config, sharePackage, viewType);
            }
        });
        Bundle bundle = new Bundle();
        c20651215kh.LJIIIIZZ = bundle;
        c20651215kh.LIZIZ = 20;
        Map<C20650815kd, Integer> mapLJIIIZ = params.LJIIIZ(sharePackage, bundle);
        Intrinsics.checkNotNullParameter(mapLJIIIZ, "<set-?>");
        c20651215kh.LJ = mapLJIIIZ;
        QrCodeMessage qrCodeMessageLJIIJJI = params.LJIIJJI(sharePackage, c20651215kh.LJIIIIZZ);
        Intrinsics.checkNotNullParameter(qrCodeMessageLJIIJJI, "<set-?>");
        c20651215kh.LIZJ = qrCodeMessageLJIIJJI;
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        c20651215kh.LIZLLL = qrShowInfoLJIIL;
        Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
        Intrinsics.checkNotNullParameter(activityLIZIZ, "<set-?>");
        c20651215kh.LJFF = activityLIZIZ;
        c20651215kh.LJI = Integer.valueOf(sharePackage.getExtras().getInt("SHARE_QR_TYPE", 1));
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"goods_qr", "default"});
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c20651215kh.LJII = listListOf;
        QrShowInfo qrShowInfo = c20651215kh.LIZLLL;
        if (qrShowInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrShowInfo");
            qrShowInfo = null;
        }
        qrShowInfo.b = true;
        ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        shareQrcodeConfig.LJII.put("channel", "save_local");
        return shareQrcodeConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.graphics.Bitmap] */
    public static void LIZIZ(Function0 function0, C1092190eQ2 stateMachine, ShareQrcodeConfig config, ViewGroup viewGroup, Function1 saveQrCallBack) {
        ViewGroup viewGroup2 = viewGroup;
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(saveQrCallBack, "saveQrCallBack");
        if (stateMachine.LIZ == 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qrIconClick status ");
            sb.append(stateMachine.LIZ);
            CrashlyticsWrapper.log("ShoppingPreviewHelper", StringBuilderCache.release(sb));
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showToast(config.getContext(), "图片正在保存中，请勿重复操作～", (Drawable) null);
            return;
        }
        stateMachine.LIZ = 4;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (viewGroup2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get save view time ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb2));
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewGroup2.getWidth(), viewGroup2.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            viewGroup2.draw(canvas);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create bitmap time ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb3));
        } else {
            viewGroup2 = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("get save bitmap time ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb4));
        config.getDymModel().LIZLLL = viewGroup2;
        Bitmap bitmap = (Bitmap) objectRef.element;
        if (bitmap == null) {
            return;
        }
        ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
        ALambdaS188S0400000_24 aLambdaS188S0400000_24 = new ALambdaS188S0400000_24(saveQrCallBack, (Function1<? super Boolean, Unit>) stateMachine, (C1092190eQ2) function0, (Function0<Unit>) config, (ShareQrcodeConfig) 0);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        shareQrCodeUtils.getClass();
        ShareQrCodeUtils.LJ(config, bitmap, null, true, compressFormat, aLambdaS188S0400000_24);
    }
}
