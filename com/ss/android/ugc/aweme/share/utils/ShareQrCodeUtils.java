package com.ss.android.ugc.aweme.share.utils;

import X.C08LK;
import X.C1090390eN8;
import X.C2027907qE;
import X.C20648215kD;
import X.C20696915s4;
import X.C431550GpK;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.LinearLayout;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.android.ug.UgPrivacySecurityOptSettings;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareQrCodeUtils {
    public static final ShareQrCodeUtils LIZ = new ShareQrCodeUtils();
    public static long LIZIZ;

    public static List LIZJ(List channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        ArrayList arrayList = new ArrayList();
        Iterator it = channels.iterator();
        while (it.hasNext()) {
            AbstractChannel abstractChannel = (AbstractChannel) it.next();
            if (abstractChannel.isInstalled(UGFileUtilsKt.getContext())) {
                arrayList.add(abstractChannel);
            }
        }
        return arrayList;
    }

    @Deprecated(message = "请勿再使用该方法，不需要业务方存路径已经封装好了路径", replaceWith = @ReplaceWith(expression = "ShareCommandImageUtil.saveImgFileName(context, convertToAbsPath(destUri, false))", imports = {"com.ss.android.ugc.aweme.share.command.ShareCommandImageUtil", "com.bytedance.android.ug.context", "com.bytedance.android.ug.convertToAbsPath"}))
    public static void LIZLLL(String destUri, TokenCert cert) {
        Intrinsics.checkNotNullParameter(destUri, "destUri");
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (!UgPrivacySecurityOptSettings.LIZ()) {
            CommandServiceImpl.LIZJ().saveImgFileName(UGFileUtilsKt.getContext(), UGFileUtilsKt.convertToAbsPath(destUri, false, cert));
        }
    }

    public static String LIZ(String str, TokenCert tokenCert) throws IOException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        C20648215kD c20648215kD = new C20648215kD(-1);
        c20648215kD.LIZJ("share_qr_code_copy_img_to_gallery", str);
        String name = new File(str).getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true));
        sb.append('/');
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        boolean zCopyFile = UGFileUtilsKt.copyFile(str, strRelease, false, new Uri[]{Uri.EMPTY}, tokenCert);
        if (strRelease == null) {
            C2027907qE.LIZ(UGFileUtilsKt.getContext(), false);
            return null;
        }
        if (UgPrivacySecurityOptSettings.LIZ()) {
            CommandServiceImpl.LIZJ().saveImgFileName(UGFileUtilsKt.getContext(), name);
        } else {
            CommandServiceImpl.LIZJ().saveImgFileName(UGFileUtilsKt.getContext(), UGFileUtilsKt.convertToAbsPath(strRelease, false, tokenCert));
        }
        if (zCopyFile) {
            C20648215kD.LJ(c20648215kD, "share_qr_code_copy_img_to_gallery", str, 4);
            return strRelease;
        }
        C20648215kD.LIZIZ(c20648215kD, "share_qr_code_copy_img_to_gallery", str, 4);
        return null;
    }

    public static LinearLayout LIZIZ(Context context, ShareQrcodeConfig config, C1090390eN8 c1090390eN8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LinearLayout linearLayout = new LinearLayout(context);
        List listLIZJ = LIZJ(config.getQrShowInfo().c);
        linearLayout.setOrientation(0);
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            DecorateQrChannel decorateQrChannel = (DecorateQrChannel) it.next();
            linearLayout.addView(C08LK.LIZ(context, decorateQrChannel.label(), decorateQrChannel.LJIIJ(), new ShareQrCodeUtils$getSaveListener$1(context, c1090390eN8, decorateQrChannel, config)));
        }
        return linearLayout;
    }

    public static String LJI(Bitmap bitmap, String fileName, Bitmap.CompressFormat compressFormat, TokenCert cert) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        C20648215kD c20648215kD = new C20648215kD(-1);
        try {
            c20648215kD.LIZJ("share_qr_code_save_img_to_sandbox", fileName);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UGFileUtilsKt.getStorageDir("/share", true));
            sb.append("/share_card_");
            sb.append(DigestUtils.md5Hex(fileName));
            if (C431550GpK.LIZ[compressFormat.ordinal()] == 1) {
                str = ".png";
            } else {
                str = ".jpg";
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            boolean zSaveBitmap = UGFileUtilsKt.saveBitmap(bitmap, strRelease, compressFormat, cert);
            C20648215kD.LJ(c20648215kD, "share_qr_code_save_img_to_sandbox", fileName, 4);
            if (zSaveBitmap) {
                return strRelease;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.sha108", "saimtsan2box", "java/lang/Exception", ProfileManager.VERSION);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Klk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f9, 1).show();
                }
            });
            C20648215kD.LIZIZ(c20648215kD, "share_qr_code_save_img_to_sandbox", fileName, 4);
            return "";
        }
    }

    public static void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, String str, boolean z, Bitmap.CompressFormat compressFormat, Function3 callBack) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZIZ = System.currentTimeMillis();
        if (shareQrcodeConfig != null) {
            i = shareQrcodeConfig.LIZIZ;
        } else {
            i = -1;
        }
        Map<Integer, TokenCert> map = C20696915s4.LIZ;
        TokenCert tokenCertLIZ = C20696915s4.LIZ(Integer.valueOf(i));
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        TokenCert tokenCert = C20696915s4.LIZ.get(Integer.valueOf(i));
        if (tokenCert == null) {
            UGPermissionsCert.LIZ.getClass();
            tokenCert = UGPermissionsCert.LJ;
        }
        UGFileUtilsKt.doWithStoragePermission(validTopActivity, tokenCert, new ShareQrCodeUtils$saveBitmap$1(str, bitmap, tokenCertLIZ, compressFormat, i, callBack, shareQrcodeConfig, z));
    }
}
