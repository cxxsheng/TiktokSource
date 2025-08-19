package com.bytedance.bdp.app.miniapp.business.net.contextservice;

import X.C1C55;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestDebugger;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapphost.process.HostProcessBridge;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class CpDownloadServiceImpl extends CpDownloadService {
    public static final C1C55 Companion = new Object() { // from class: X.1C55
    };
    public static final AtomicInteger d = new AtomicInteger(1);
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    public final FileService getFileService() {
        return (FileService) this.c.getValue();
    }

    public final RemoteDebugManager getMRemoteDebugManager() {
        return (RemoteDebugManager) this.a.getValue();
    }

    public final BdpRequestType buildRequestType() {
        int netLib = CpRequestDebugger.INSTANCE.getNetLib();
        if (netLib != 0) {
            if (netLib != 1) {
                if (netLib != 2) {
                    BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
                    Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ntext.appInfo.getAppId())");
                    return tTRequestType;
                }
                return BdpRequestType.OK;
            }
            return BdpRequestType.PURETTNET;
        }
        return BdpRequestType.HOST;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpDownloadServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 27));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 86));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 26));
    }

    public final boolean LIZ(CpDownloadService.DownloadTask downloadTask) {
        AppConfig appConfigCache;
        if (!downloadTask.isDeveloperRequest() || (appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021d  */
    @Override // com.bytedance.bdp.appbase.request.contextservice.CpDownloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int asyncDownload(final com.bytedance.bdp.appbase.request.contextservice.CpDownloadService.DownloadTask r27) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.net.contextservice.CpDownloadServiceImpl.asyncDownload(com.bytedance.bdp.appbase.request.contextservice.CpDownloadService$DownloadTask):int");
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpDownloadService
    public void operateTask(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "abort")) {
            BdpNetworkManager.Companion.with(getAppContext().getApplicationContext()).cancelDownload(i);
        }
    }

    public final File buildDestFile(BdpDownloadRequest bdpDownloadRequest, BdpDownloadResponse bdpDownloadResponse) {
        String strSubstring;
        String strRelease;
        int i;
        boolean z;
        String path = Uri.parse(bdpDownloadRequest.getUrl()).getPath();
        if (path != null && StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null) > 0) {
            strSubstring = path.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        if (TextUtils.isEmpty(strSubstring)) {
            for (Object obj : new Regex(";").split(bdpDownloadResponse.getHeaders().getHeaderString("Content-Type"), 0).toArray(new String[0])) {
                String str = (String) obj;
                if (str.length() > 0) {
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int length = str.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 <= length) {
                        if (!z2) {
                            i = i2;
                        } else {
                            i = length;
                        }
                        if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z2) {
                            if (!z) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else {
                            if (!z) {
                                break;
                            }
                            length--;
                        }
                    }
                    String extensionFromMimeType = singleton.getExtensionFromMimeType(str.subSequence(i2, length + 1).toString());
                    if (extensionFromMimeType != null && extensionFromMimeType.length() > 0) {
                        strSubstring = extensionFromMimeType;
                    }
                }
            }
        }
        if (strSubstring != null && strSubstring.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(d.incrementAndGet());
            strRelease = String.format("%s.%s", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb), strSubstring}, 2));
            Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append(d.incrementAndGet());
            strRelease = StringBuilderCache.release(sb2);
        }
        File file = new File((String) this.b.getValue(), strRelease);
        if (file.exists()) {
            IOUtils.delete(file);
        }
        return file;
    }

    public final void updateDomainCookies(CpDownloadService.DownloadTask downloadTask, BdpDownloadRequest bdpDownloadRequest, BdpDownloadResponse bdpDownloadResponse) {
        MiniAppCookieJar miniAppCookieJarWith;
        BdpRequestType libType = bdpDownloadResponse.getLibType();
        String url = bdpDownloadRequest.getUrl();
        if (CpRequestDebugger.INSTANCE.isGlobalAddHostDomainCookie() || (libType == BdpRequestType.HOST && NetBus.isWhiteUrl(url))) {
            HostProcessBridge.updateDomainCookie(bdpDownloadRequest.getUrl(), bdpDownloadResponse.getHeaders().getSetCookies());
        }
        bdpDownloadResponse.getLibType();
        bdpDownloadRequest.getUrl();
        if (LIZ(downloadTask) && (miniAppCookieJarWith = MiniAppCookieJar.Companion.with(getAppContext())) != null) {
            miniAppCookieJarWith.LIZLLL(null, bdpDownloadRequest.getUrl(), bdpDownloadResponse.getHeaders().getSetCookies());
        }
    }
}
