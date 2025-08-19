package com.tt.miniapp.tmatest;

import X.C477680IhX;
import X.C477710Iha;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.basebundle.UnisusBaseBundleManagerImpl;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.PluginUpdateTest;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.meta.MetaConstantKt;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.plugin.PluginManager;
import com.tt.miniapp.debug.push.LynxDebugServer;
import com.tt.miniapp.debug.push.PushRoomDebugServer;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.tmatest.TmaTestActivity;
import com.tt.miniapp.util.ChannelUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.function.BiConsumer;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS19S3100000_11;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class TmaTestManager {
    public static final TmaTestManager INSTANCE = new TmaTestManager();

    private final boolean permissionCheck() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return true;
    }

    private final byte[] rsaPublicKeyDecrypt(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBALxfXDN10r45BygokzUQtUf9tmc71uUCpeKIyMJVIZkPoJWRIH5U9/0imB5ByxEQICta+OfPGgrv3ujaDazwQfsCAwEAAQ==", 0)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKeyGeneratePublic);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(encryptedData)");
        return bArrDoFinal;
    }

    private final String calculateMD5FromString(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] md5Hash = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(md5Hash, "md5Hash");
        for (byte b : md5Hash) {
            sb.append("0123456789abcdef".charAt((b >> 4) & 15));
            sb.append("0123456789abcdef".charAt(b & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "md5.toString()");
        return string;
    }

    private final boolean verifyValidBaseBundleSchema(Uri uri) {
        String encodedQuery = uri.getEncodedQuery();
        String strSubstringBefore$default = null;
        if (encodedQuery != null) {
            strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(encodedQuery, "&sign", (String) null, 2, (Object) null);
        }
        boolean zQuerySignVerify = false;
        zQuerySignVerify = false;
        zQuerySignVerify = false;
        zQuerySignVerify = false;
        if (strSubstringBefore$default == null || strSubstringBefore$default.length() == 0) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("sign");
        if (strSubstringBefore$default.length() != 0 && queryParameter != null && queryParameter.length() != 0) {
            try {
                zQuerySignVerify = querySignVerify(strSubstringBefore$default, queryParameter);
                return zQuerySignVerify;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tma.tma11", "vervalbasbunsc", "java/lang/Exception", ProfileManager.VERSION);
                Object[] objArr = new Object[2];
                objArr[zQuerySignVerify ? 1 : 0] = "verifyValidBaseBundleSchema catch error";
                objArr[1] = e;
                BdpLogger.e("TmaTestManager", objArr);
            }
        }
        return zQuerySignVerify;
    }

    private final void lynxDebugServer(Context context, Uri uri) {
        LynxDebugServer.INSTANCE.handleTmaTest(context, uri);
    }

    private final void pushRoomDebugServer(Context context, Uri uri) {
        PushRoomDebugServer.INSTANCE.handleTmaTest(context, uri);
    }

    private final void pluginUpdate(Context context, Uri uri) {
        if (!permissionCheck()) {
            return;
        }
        PluginUpdateTest.INSTANCE.updatePluginWithUri(uri);
    }

    private final void hideDebugView(Context context, Uri uri) {
        if (!permissionCheck()) {
            return;
        }
        String str = "hide";
        boolean z = !Intrinsics.areEqual(uri.getQueryParameter("hide"), "false");
        KVUtil.getSharedPreferences(context, "hide_debug_view").edit().putBoolean("hide", z).apply();
        TmaTestActivity.Companion companion = TmaTestActivity.Companion;
        StringBuilder sb = StringBuilderCache.get();
        if (!z) {
            str = "show";
        }
        sb.append(str);
        sb.append(" debug view");
        companion.showToast(context, StringBuilderCache.release(sb));
    }

    private final void sdkHotUpdate(Context context, Uri uri) {
        if (!permissionCheck()) {
            TmaTestActivity.Companion.showToast(context, "not in debug mode");
        } else if (!verifyValidBaseBundleSchema(uri)) {
            TmaTestActivity.Companion.showToast(context, "schema invalid");
        } else {
            BaseBundleHotUpdateHelper.INSTANCE.updateBaseBundle(context, uri);
        }
    }

    private final void updateIndustrySdk(Context context, Uri uri) {
        if (!permissionCheck()) {
            TmaTestActivity.Companion.showToast(context, "非调试模式，请扫码下载 debug.flag");
        } else {
            MiniAppIndustrySdkManager.LJFF(context, uri).map(new ALambdaS948S0100000_11(context, 621)).start();
        }
    }

    private final void downloadDebugFlag(final Context context, Uri uri) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState(), "mounted")) {
            TmaTestActivity.Companion.showToast(context, "External storage not writable");
            BdpLogger.i("TmaTestManager", "External storage not writable");
            return;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "debug.flag");
        BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.test);
        builder.url("https://tosv.byted.org/obj/eden-internal/lzpyubzeh7nulozpybd/debug.flag.txt");
        builder.targetFile(file);
        BdpNetworkManager.Companion.with(context).queueDownload(builder.build(), new BdpDownloadCallback() { // from class: com.tt.miniapp.tmatest.TmaTestManager.downloadDebugFlag.1
            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onCancel(int i, BdpDownloadRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onProgress(int i, long j, long j2) {
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onStart(int i) {
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                File targetFile = response.getTargetFile();
                if (response.isSuccessful() && targetFile != null && targetFile.exists()) {
                    boolean zCheckDebugSign = DebugUtil.checkDebugSign(targetFile.getAbsolutePath());
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check sign result is ");
                        sb.append(zCheckDebugSign);
                        BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb));
                    }
                    if (!zCheckDebugSign) {
                        IOUtils.delete(targetFile);
                        TmaTestActivity.Companion.showToast(context, "check sign fail");
                        return;
                    } else {
                        TmaTestActivity.Companion.showToast(context, "download debug.flag success");
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("debug.flag download fail, message: ");
                sb2.append(response.getMessage());
                BdpLogger.e("TmaTestManager", StringBuilderCache.release(sb2), response.getThrowable());
                TmaTestActivity.Companion.showToast(context, "download failed");
            }
        });
    }

    private final void useDebugPlugin(Context context, Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3 = uri.getQueryParameter("id");
        if (queryParameter3 == null || (queryParameter = uri.getQueryParameter("url")) == null || (queryParameter2 = uri.getQueryParameter("version")) == null) {
            return;
        }
        Chain.Companion.create().join(new ALambdaS36S1110000_11(Intrinsics.areEqual(uri.getQueryParameter("checkPermission"), "true"), queryParameter3, context, 8)).join(new ALambdaS19S3100000_11(context, queryParameter3, queryParameter2, queryParameter, 6)).start();
    }

    private final void clean(Context context, Uri uri) {
        if (!permissionCheck()) {
            return;
        }
        String queryParameter = uri.getQueryParameter(MiPushMessage.KEY_CONTENT);
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != -985174221) {
                if (iHashCode != 49) {
                    if (iHashCode == 1787798387 && queryParameter.equals("strategy")) {
                        RegulusManager.LIZ.LIZIZ.clear();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_preview_rules", 1).clear();
                        RegulusManager.LIZJ.forEach(new BiConsumer() { // from class: X.0Ihe
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object id, Object obj) {
                                C477710Iha rule = (C477710Iha) obj;
                                Intrinsics.checkNotNullParameter(id, "id");
                                Intrinsics.checkNotNullParameter(rule, "rule");
                                if (Intrinsics.areEqual(rule.LIZJ, "preview")) {
                                    RegulusManager.LIZJ.remove(id);
                                }
                            }
                        });
                        File[] fileArrListFiles = ((File) RegulusManager.LJIIIIZZ.getValue()).listFiles();
                        if (fileArrListFiles != null) {
                            for (File file : fileArrListFiles) {
                                String name = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "it.name");
                                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "preview", false, 2, (Object) null)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                            }
                        }
                        TmaTestActivity.Companion.showToast(context, "clean regulus rules success");
                        return;
                    }
                } else if (queryParameter.equals(ProfileManager.VERSION)) {
                    MiniAppBaseBundleManager.INSTANCE.clearAllBaseBundle(context);
                    TmaTestActivity.Companion.showToast(context, "clean baseBundle success");
                    return;
                }
            } else if (queryParameter.equals("plugin")) {
                FilesKt__UtilsKt.deleteRecursively(PluginManager.INSTANCE.getDir(context));
                TmaTestActivity.Companion.showToast(context, "clean plugins success");
                return;
            }
        }
        TmaTestActivity.Companion.showToast(context, "clean failed");
    }

    private final void mockMeta(Context context, Uri uri) {
        if (!permissionCheck()) {
            return;
        }
        if (uri.getQueryParameterNames().contains("clear")) {
            BdpAppKVUtil.getInstance().getSharedPreferences(context, "meta_request_host_sp").edit().clear().apply();
            TmaTestActivity.Companion.showToast(context, "clear success, please restart");
            return;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url is ");
            sb.append(queryParameter);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(queryParameter)) {
            TmaTestActivity.Companion.showToast(context, "mock meta failed");
            return;
        }
        SharedPreferences.Editor editorEdit = BdpAppKVUtil.getInstance().getSharedPreferences(context, "meta_request_host_sp").edit();
        editorEdit.putInt("meta_request_host_type", 1);
        editorEdit.putString("meta_request_host_url", queryParameter);
        String host = Uri.parse(queryParameter).getHost();
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url host is ");
            sb2.append(host);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb2));
        }
        if (host != null) {
            String queryParameter2 = uri.getQueryParameter("boeEnv");
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("boeEnv is ");
                sb3.append(queryParameter2);
                BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb3));
            }
            if (MetaConstantKt.getBOE_HOST_LIST().contains(host) && !TextUtils.isEmpty(queryParameter2)) {
                editorEdit.putString("meta_request_boe_env", queryParameter2);
            }
        }
        editorEdit.apply();
        TmaTestActivity.Companion.showToast(context, "mock success, please restart");
    }

    private final boolean querySignVerify(String str, String str2) throws NoSuchAlgorithmException {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, ' ', '+', false, 4, (Object) null);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query: ");
            sb.append(str);
            sb.append(", sign: ");
            sb.append(strReplace$default);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb));
        }
        byte[] signBase64Decode = Base64.decode(strReplace$default, 0);
        Intrinsics.checkNotNullExpressionValue(signBase64Decode, "signBase64Decode");
        String str3 = new String(rsaPublicKeyDecrypt(signBase64Decode), Charsets.UTF_8);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("decryptMD5=");
            sb2.append(str3);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb2));
        }
        String strCalculateMD5FromString = calculateMD5FromString(str);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("calculate=");
            sb3.append(strCalculateMD5FromString);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb3));
        }
        return Intrinsics.areEqual(strCalculateMD5FromString, str3);
    }

    private final void usePreviewRule(Context context, Uri uri) throws JSONException {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5 = uri.getQueryParameter("id");
        if (queryParameter5 == null || (queryParameter = uri.getQueryParameter("name")) == null || (queryParameter2 = uri.getQueryParameter("url")) == null || (queryParameter3 = uri.getQueryParameter("md5")) == null || (queryParameter4 = uri.getQueryParameter("load_time")) == null) {
            return;
        }
        C477710Iha c477710Iha = new C477710Iha(queryParameter5, queryParameter, "preview", CollectionsKt__CollectionsJVMKt.listOf(queryParameter2), StringsKt__StringsKt.split$default((CharSequence) queryParameter4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), queryParameter3);
        C477680IhX c477680IhX = RegulusManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadPreviewRule: ");
        sb.append(c477710Iha);
        BdpLogger.i("RegulusManager", StringBuilderCache.release(sb));
        RegulusManager.LIZ.LIZ(c477710Iha, true);
        RegulusManager.LIZIZ.compareAndSet(2, 0);
        File fileLIZJ = RegulusManager.LIZJ(c477710Iha);
        if (fileLIZJ != null && fileLIZJ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
        }
        RegulusManager.LIZJ.remove(c477710Iha.LIZ);
        RegulusManager.LIZ(null, c477710Iha, JsRuntimeCache.takeJsWorker("", null)).certain(new ALambdaS632S0200000_11(context, c477710Iha, 12)).start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final boolean handleTmaTest(Context context, Uri uri) throws JSONException {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication != null && uri != null) {
            String queryParameter = uri.getQueryParameter("action");
            if (queryParameter != null) {
                switch (queryParameter.hashCode()) {
                    case -1569429642:
                        if (queryParameter.equals("debugServer")) {
                            lynxDebugServer(hostApplication, uri);
                            break;
                        }
                        break;
                    case -643043665:
                        if (queryParameter.equals("mockMeta")) {
                            mockMeta(hostApplication, uri);
                            break;
                        }
                        break;
                    case -497857117:
                        if (queryParameter.equals("sdkUpdate")) {
                            updateJssdk(hostApplication, uri);
                            break;
                        }
                        break;
                    case -197708737:
                        if (queryParameter.equals("debugflag")) {
                            downloadDebugFlag(hostApplication, uri);
                            break;
                        }
                        break;
                    case -170187236:
                        if (queryParameter.equals("strategyUpdate")) {
                            usePreviewRule(hostApplication, uri);
                            break;
                        }
                        break;
                    case 50917494:
                        if (queryParameter.equals("hideDebugView")) {
                            hideDebugView(hostApplication, uri);
                            break;
                        }
                        break;
                    case 94746185:
                        if (queryParameter.equals("clean")) {
                            clean(hostApplication, uri);
                            break;
                        }
                        break;
                    case 107941980:
                        if (queryParameter.equals("sdkHotUpdate")) {
                            sdkHotUpdate(hostApplication, uri);
                            break;
                        }
                        break;
                    case 370828645:
                        if (queryParameter.equals("industrySdkUpdate")) {
                            updateIndustrySdk(hostApplication, uri);
                            break;
                        }
                        break;
                    case 386688944:
                        if (queryParameter.equals("pluginSdkUpdate")) {
                            useDebugPlugin(hostApplication, uri);
                            break;
                        }
                        break;
                    case 1761288668:
                        if (queryParameter.equals("pluginUpdate")) {
                            pluginUpdate(hostApplication, uri);
                            break;
                        }
                        break;
                    case 1910718136:
                        if (queryParameter.equals("pushRoomServer")) {
                            pushRoomDebugServer(hostApplication, uri);
                            break;
                        }
                        break;
                }
            }
            TmaTestActivity.Companion.showToast(hostApplication, "not support action");
        }
        return false;
    }

    public final void updateJssdk(final Context context, Uri testUri) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(testUri, "testUri");
        if (!permissionCheck()) {
            TmaTestActivity.Companion.showToast(context, "非调试模式，请扫码下载 debug.flag");
            return;
        }
        String queryParameter = testUri.getQueryParameter("sdkUpdateVersion");
        String queryParameter2 = testUri.getQueryParameter("latestSDKUrl");
        if (queryParameter2 == null) {
            return;
        }
        String queryParameter3 = testUri.getQueryParameter("type");
        if (queryParameter3 == null) {
            queryParameter3 = "base";
        }
        if (UnisusBaseBundleManagerImpl.LIZIZ == 1) {
            if (Intrinsics.areEqual(queryParameter3, "base")) {
                TmaTestActivity.Companion.showToast(context, "V2模式不能下载V1基础库,请联系徐航xuhang.ataris切换实验");
                return;
            }
        } else if (!Intrinsics.areEqual(queryParameter3, "base")) {
            TmaTestActivity.Companion.showToast(context, "V1模式不能下载V2基础库,请联系徐航xuhang.ataris切换实验");
            return;
        }
        if (!verifyValidBaseBundleSchema(testUri)) {
            TmaTestActivity.Companion.showToast(context, "签名校验失败");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sdkUpdateVersion ");
            sb.append(queryParameter);
            sb.append(" latestSDKUrl ");
            sb.append(queryParameter2);
            BdpLogger.d("TmaTestManager", StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual(queryParameter3, "base")) {
            MiniAppBaseBundleManager.INSTANCE.getClass();
            file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "basebundle/bundle.zip");
        } else {
            MiniAppBaseBundleManager.INSTANCE.getClass();
            File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "basebundle");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(queryParameter3);
            sb2.append(".zip");
            file = new File(file2, StringBuilderCache.release(sb2));
        }
        BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.test);
        builder.url(queryParameter2);
        builder.targetFile(file);
        BdpNetworkManager.Companion.with(context).queueDownload(builder.build(), new BdpDownloadCallback() { // from class: com.tt.miniapp.tmatest.TmaTestManager.updateJssdk.1
            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onCancel(int i, BdpDownloadRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onProgress(int i, long j, long j2) {
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onStart(int i) {
            }

            @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
            public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    UnisusIniter.init(context);
                    MiniAppBaseBundleManager.INSTANCE.init(context, true);
                    MiniAppBaseBundleManager.LJFF().prepareDebugBaseBundle(context);
                    TmaTestActivity.Companion.showToast(context, "更新基础库成功，重启生效");
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("download base bundle failed, message: ");
                sb3.append(response.getMessage());
                BdpLogger.e("TmaTestManager", StringBuilderCache.release(sb3), response.getThrowable());
                TmaTestActivity.Companion companion = TmaTestActivity.Companion;
                Context context2 = context;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("更新基础库失败, msg: ");
                sb4.append(response.getMessage());
                companion.showToast(context2, StringBuilderCache.release(sb4));
            }
        });
    }
}
