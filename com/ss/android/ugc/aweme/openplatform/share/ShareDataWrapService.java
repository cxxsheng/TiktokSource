package com.ss.android.ugc.aweme.openplatform.share;

import X.C0LDP;
import X.C0LEE;
import X.C0LFF;
import X.C535890KtE;
import X.C535900KtF;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class ShareDataWrapService {
    public final IExternalService LIZ;
    public final C0LFF LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareDataWrapService) {
            return CheckNpe.checkEqual(((ShareDataWrapService) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareDataWrapService:%s,%s", LJ());
    }

    public final Map<Uri, String> LJFF() {
        return (Map) this.LJFF.getValue();
    }

    public final boolean LJI() {
        if ((this.LIZIZ.LJFF & 255) == 1 && C0LEE.LIZJ().getSupportLivePhoto() == 1 && RomUtils.isVivoRom()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (C0LEE.LIZ().LIZJ() != 1) {
            C535900KtF.LJ("ShareDataWrapService", "checkConvertUriToRealPath true because OpenPlatformShareSetting.supportNotConvertUriToRealPathOpen()=false");
            return true;
        }
        C0LFF c0lff = this.LIZIZ;
        if ((c0lff.LJIJJLI & 15) == 1 || c0lff.LJIIIZ() == ShareSDKFrom.OPEN_SYSTEM_IM) {
            return true;
        }
        List<String> list = Utils.LIZ;
        C0LFF c0lff2 = this.LIZIZ;
        FragmentActivity activity = c0lff2.LIZ;
        int i = c0lff2.LJFF & 255;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((!Utils.LJIIJ(activity) || ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) && (!Utils.LJIIIZ(activity) ? ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0 : i == 1 ? ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") != 0 : i == 2 ? ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VIDEO") != 0 : ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VIDEO") != 0) && this.LIZIZ.LIZIZ() == 4096) {
            if (C0LEE.LIZ().LIZ() == 1) {
                C535900KtF.LJ("ShareDataWrapService", "无权限 系统分享需要转为真实路径");
                return true;
            }
            C535900KtF.LJ("ShareDataWrapService", "无权限 系统分享不需要转为真实路径");
        }
        if (C0LEE.LIZ().LIZIZ() != 1 || !((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            return true;
        }
        C535900KtF.LIZ("ShareDataWrapService", "isTarotSupportFileProvider");
        return false;
    }

    public final String LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
            if (Intrinsics.areEqual("file", uri.getScheme())) {
                return uri.getPath();
            }
            return uri.toString();
        }
        if (LJFF().containsKey(uri)) {
            return LJFF().get(uri);
        }
        String strLJI = C535890KtE.LJI(this.LIZIZ.LIZ, uri, (String) this.LJ.getValue());
        if (strLJI != null && new File(strLJI).exists()) {
            LJFF().put(uri, strLJI);
            return strLJI;
        }
        return null;
    }

    public final boolean LIZIZ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if (wrap.LIZIZ.LJIIIZ() == ShareSDKFrom.OPEN_SYSTEM_IM) {
            C535900KtF.LJ("ShareDataWrapService", "checkContentUriNeedPermission=true, shareSdkFrom system to im");
            return true;
        }
        Iterator it = ((ArrayList) wrap.LIZIZ.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            List<String> list = Utils.LIZ;
            if (Utils.LJIIIIZZ(uri) && !Utils.LIZJ(wrap.LIZIZ.LIZ, uri)) {
                if (wrap.LIZIZ.LIZIZ() == 8192) {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "content://media", false, 2, null)) {
                        C535900KtF.LJ("ShareDataWrapService", "checkContentUriNeedPermission=true, uri start with content://media");
                        return true;
                    }
                    String string2 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(string2, "content://download", false, 2, null)) {
                        C535900KtF.LJ("ShareDataWrapService", "checkContentUriNeedPermission=true, uri start with content://download");
                        return true;
                    }
                }
                if (LJI()) {
                    return true;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need StoragePermission; uri=");
                sb.append(uri);
                C535900KtF.LJ("ShareDataWrapService", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    public final C0LDP LIZLLL(Uri uri) {
        C0LDP c0ldp;
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (LJFF().containsKey(uri)) {
            return new C0LDP(LJFF().get(uri), "cache", false);
        }
        FragmentActivity context = this.LIZIZ.LIZ;
        String localPath = (String) this.LJ.getValue();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        if (!StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, uri.getScheme(), true)) {
            c0ldp = new C0LDP(C535890KtE.LJII(uri), "getRealFilePath", false);
        } else {
            try {
                String strConvertUriToPath = BdFileUtils.convertUriToPath(context, uri);
                if (strConvertUriToPath != null && FileHelper.LIZ(strConvertUriToPath)) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(strConvertUriToPath);
                        try {
                            fileInputStream.close();
                            CloseableKt.closeFinally(fileInputStream, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("BdFileUtils convertUriToPath=");
                            sb.append(strConvertUriToPath);
                            C535900KtF.LJ("RealPathFromUriUtils", StringBuilderCache.release(sb));
                            c0ldp = new C0LDP(strConvertUriToPath, "convertUriToPath", false);
                        } finally {
                            th = th;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.rea2", "grea1pat", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZJ("RealPathFromUriUtils", "file exist but can't access", e);
                    }
                } else {
                    String strLIZLLL = C535890KtE.LIZLLL(context, uri);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getDataColumn path=");
                    sb2.append(strLIZLLL);
                    C535900KtF.LIZ("RealPathFromUriUtils", StringBuilderCache.release(sb2));
                    c0ldp = new C0LDP(strLIZLLL, "getDataColumn", false);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.rea2", "grea1pat", "java/lang/Exception", ProfileManager.VERSION);
                String strLJFF = C535890KtE.LJFF(context, uri, localPath);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getFilePathFromURI path=");
                sb3.append(strLJFF);
                C535900KtF.LJ("RealPathFromUriUtils", StringBuilderCache.release(sb3));
                c0ldp = new C0LDP(strLJFF, "getFilePathFromURI", true);
            }
        }
        String str2 = c0ldp.LIZ;
        if (str2 == null || str2.length() <= 0 || !new File(c0ldp.LIZ).exists() || (str = c0ldp.LIZ) == null) {
            return null;
        }
        LJFF().put(uri, str);
        return c0ldp;
    }

    public ShareDataWrapService(IExternalService service, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ = service;
        this.LIZIZ = shareData;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 251));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 250));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 252));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(782));
    }
}
