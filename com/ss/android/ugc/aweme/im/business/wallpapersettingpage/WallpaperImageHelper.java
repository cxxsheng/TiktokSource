package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745420vPd;
import X.C525130Kbs;
import X.C527180KfB;
import X.C558610Lom;
import X.C558620Lon;
import X.InterfaceC558320LoJ;
import X.InterfaceC558330LoK;
import Y.AConsumerS100S0100000_13;
import android.net.Uri;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ResourceUrlValidTimeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.net.download.ResourceUrlApi;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperImageHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String uri, InterfaceC558320LoJ fetchCallback) {
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fetchCallback, "fetchCallback");
        if (PlatformAbility.LIZIZ.getLocalTest().enableBoe()) {
            str = "tplv-3kqv52n45a-get:.image";
        } else {
            str = "tplv-x-get:.image";
        }
        ResourceUrlApi.LIZ.getClass();
        ResourceUrlApi.Companion.LIZ().buildUrlListForOid(uri, str, ResourceUrlValidTimeSettings.LIZ()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(fetchCallback, 448), 65), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(fetchCallback, 449), 65));
    }

    public static void LIZJ(PhotoParam photoParam, InterfaceC558330LoK interfaceC558330LoK) {
        String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 16);
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(1, Boolean.FALSE, availableUploadPath);
        if (imResCacheModelLIZJ != null && imResCacheModelLIZJ.isValid()) {
            interfaceC558330LoK.LJIILL(imResCacheModelLIZJ.getUrlModel(), availableUploadPath, false);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C558610Lom c558610Lom = new C558610Lom(1);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "WallpaperImageHelper";
            interfaceC558330LoK.LIZJ(c558620Lon);
            return;
        }
        String strLJIIL = C1745420vPd.LJIIL(availableUploadPath, true);
        int iLIZIZ = IMWallpaperConfigSetting.LIZ().LIZIZ();
        if (1 > iLIZIZ || iLIZIZ >= 101) {
            iLIZIZ = 80;
        }
        int iLIZ = C527180KfB.LIZ(iLIZIZ, availableUploadPath, strLJIIL);
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                C558610Lom c558610Lom2 = new C558610Lom(2);
                c558610Lom2.LIZ(-4L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "realUpload";
                interfaceC558330LoK.LIZJ(c558620Lon2);
                return;
            }
        } else {
            C1745420vPd.LJIIIIZZ(availableUploadPath, strLJIIL);
        }
        UploadManager.LIZJ().LJIIIIZZ(strLJIIL, 0, 1, interfaceC558330LoK, availableUploadPath);
    }

    public static void LIZLLL(PhotoParam photoParam, InterfaceC558330LoK interfaceC558330LoK) {
        String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 16);
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(3, Boolean.FALSE, availableUploadPath);
        if (imResCacheModelLIZJ != null && imResCacheModelLIZJ.isValid()) {
            interfaceC558330LoK.LJIILL(imResCacheModelLIZJ.getEncryptUrlModel(), availableUploadPath, false);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C558610Lom c558610Lom = new C558610Lom(1);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "WallpaperImageHelper";
            interfaceC558330LoK.LIZJ(c558620Lon);
            return;
        }
        String strLJIIL = C1745420vPd.LJIIL(availableUploadPath, true);
        int iLIZIZ = IMWallpaperConfigSetting.LIZ().LIZIZ();
        if (1 > iLIZIZ || iLIZIZ >= 101) {
            iLIZIZ = 80;
        }
        int iLIZ = C527180KfB.LIZ(iLIZIZ, availableUploadPath, strLJIIL);
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                C558610Lom c558610Lom2 = new C558610Lom(2);
                c558610Lom2.LIZ(-4L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "realUploadV1";
                interfaceC558330LoK.LIZJ(c558620Lon2);
                return;
            }
        } else {
            C1745420vPd.LJIIIIZZ(availableUploadPath, strLJIIL);
        }
        UploadManager.LIZJ().LJIIIIZZ(strLJIIL, 1, 3, interfaceC558330LoK, availableUploadPath);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r6 = "wallpaper_uri"
            java.lang.String r0 = "wallpaperUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r9)
            r7 = 0
            if (r0 == 0) goto Lbb
            java.util.Map r1 = r0.getLocalExt()
            if (r1 == 0) goto Lbb
            java.lang.String r0 = "a:wallpaper_url_cache"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lbb
            android.net.Uri r5 = android.net.Uri.parse(r0)
            r8 = 0
            java.lang.String r0 = r5.getQueryParameter(r6)     // Catch: java.lang.Exception -> L4f
            boolean r0 = android.text.TextUtils.equals(r0, r10)     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L60
            java.lang.String r0 = "x-expires"
            java.lang.String r0 = r5.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L4d
            long r3 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L4f
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ     // Catch: java.lang.Exception -> L4f
            X.15AS r0 = r0.getNetwork()     // Catch: java.lang.Exception -> L4f
            int r0 = r0.getServerTime()     // Catch: java.lang.Exception -> L4f
            long r1 = (long) r0     // Catch: java.lang.Exception -> L4f
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L4d
            goto L5c
        L4d:
            r0 = 1
            goto L5d
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.wallpapersettingpage.wal6"
            java.lang.String r2 = "finurca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L60
        L5c:
            r0 = 0
        L5d:
            if (r0 != 0) goto L60
            r8 = 1
        L60:
            if (r8 == 0) goto Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            boolean r0 = r5.isHierarchical()
            if (r0 == 0) goto Lb3
            android.net.Uri$Builder r0 = r5.buildUpon()
            android.net.Uri$Builder r4 = r0.clearQuery()
            java.lang.String r0 = "clearQuery(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.util.Set r0 = r5.getQueryParameterNames()
            java.util.Iterator r3 = r0.iterator()
        L80:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r0 != 0) goto L80
            java.util.List r0 = r5.getQueryParameters(r2)
            java.util.Iterator r1 = r0.iterator()
        L9a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            r4.appendQueryParameter(r2, r0)
            goto L9a
        Laa:
            android.net.Uri r5 = r4.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
        Lb3:
            java.lang.String r0 = r5.toString()
            return r0
        Lb8:
            LJ(r9, r10, r7)
        Lbb:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper.LIZIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0LoL] */
    public static void LJ(String str, String uri, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if ((IMWallpaperConfigSetting.LIZ().LIZJ() & 4) == 4) {
            if (str2 != null && str2.length() != 0) {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("wallpaper_uri", uri).build().toString();
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (str2 == null) {
                str2 = "";
            }
            ConversationExtKt.LLLFZ(conversationLJII, "a:wallpaper_url_cache", str2, new Runnable() { // from class: X.0LoL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }
}
