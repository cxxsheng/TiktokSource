package com.bytedance.caijing.sdk.infra.base.api.sec;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import java.io.ByteArrayOutputStream;

/* loaded from: classes35.dex */
public interface CJSecService extends ICJService {

    public interface CertController {
        String buildErrMsgForBusiness(String str, String str2, String str3);

        CJResult<String> checkCertInstall(Context context, String str);

        CJResult<String> genClientPartPubKey(Context context, String str, String str2, String str3);

        CJResult<String> genCompleteCsr(Context context, String str, String str2);

        CJResult<CertInfo> getCertInfo(Context context, String str);

        CJResult<String> importQ1Id(Context context, String str, String str2, String str3);

        CJResult<String> installCert(Context context, String str, String str2);

        String[] parseErrMsgForBusiness(String str, String str2);

        CJResult<CertSignResult> signDataWithCert(Context context, String str, String str2, String str3, String str4, String str5, String str6);

        CJResult<String> uninstallCert(Context context, String str);
    }

    CertController getCertController(EncryptVendor encryptVendor);

    int hash(SecHashEnum secHashEnum, byte[] bArr, ByteArrayOutputStream byteArrayOutputStream);

    CJResult<String> initEnv(Context context, String str);

    CJResult<String> messageDecrypt(byte[] bArr);

    CJResult<String> messageEncrypt(byte[] bArr, byte[] bArr2, EncryptVendor encryptVendor);

    String[] parseErrMsgForBusiness(String str, String str2);

    byte[] sign(byte[] bArr, byte[] bArr2);

    boolean verifySign(byte[] bArr, byte[] bArr2, byte[] bArr3);
}
