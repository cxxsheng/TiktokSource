package com.ss.android.ugc.aweme.video.qos;

import X.C20058113Tk;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
public final class QOSSpeedUpApi {
    public static final IRetrofit LIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://netarch.bytedance.com").needCommonParams(false).build();
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
    public static final List<String> LIZJ;

    public interface RealApi {
        @GET("/api/v1/account/mna/temporary_credential?secret=qjqlJXnSirFGZMloFRmrRaSZeAPVtCxK")
        ListenableFuture<BaseResponse<QOSCredential>> obtainToken(@Header("X-Use-BOE") String str);

        @POST("/api/v1/mna/assurance")
        ListenableFuture<BaseResponse<String>> speedUp(@HeaderMap Map<String, String> map, @Body RequestBody requestBody);
    }

    static {
        ArrayList arrayList = new ArrayList();
        LIZJ = arrayList;
        arrayList.add("Content-Type");
        arrayList.add("Content-Md5");
        arrayList.add("Host");
    }

    public static QOSCredential LIZJ() throws ExecutionException, InterruptedException {
        String str;
        try {
            RealApi realApi = (RealApi) LIZ.create(RealApi.class);
            PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
            if (SharePrefCache.inst().getUseQOSBOEEnv().getCache().booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "";
            }
            BaseResponse<QOSCredential> baseResponse = realApi.obtainToken(str).get();
            if ("OK".equals(baseResponse.getStatus())) {
                return baseResponse.getData();
            }
            return null;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.qo.qos", "obttok", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.qo.qos", "obttok", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static String LIZ(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static String LIZIZ(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes("UTF-8"));
            return LIZ(messageDigest.digest());
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.qo.qos", "gsha2str2", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        } catch (NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.qo.qos", "gsha2str2", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v58, types: [F, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [S, com.ss.android.ugc.aweme.video.qos.QOSCredential] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.apm.util.Pair<java.lang.Boolean, com.ss.android.ugc.aweme.video.qos.QOSCredential> LIZLLL(com.ss.android.ugc.aweme.video.qos.QOSCredential r18, java.util.Map<java.lang.String, java.lang.Object> r19) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.qos.QOSSpeedUpApi.LIZLLL(com.ss.android.ugc.aweme.video.qos.QOSCredential, java.util.Map):com.bytedance.apm.util.Pair");
    }
}
