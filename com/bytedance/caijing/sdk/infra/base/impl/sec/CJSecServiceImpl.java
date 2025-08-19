package com.bytedance.caijing.sdk.infra.base.impl.sec;

import X.C1908020zdt;
import X.C1IQO;
import android.content.Context;
import android.util.Base64;
import cn.com.infosec.mobile.isec.IsecCipher;
import cn.com.infosec.mobile.isec.IsecCipherConfig;
import cn.com.infosec.mobile.isec.IsecHMAC;
import cn.com.infosec.mobile.isec.IsecHash;
import cn.com.infosec.mobile.isec.IsecKeyPair;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService;
import com.bytedance.caijing.sdk.infra.base.api.sec.EncryptVendor;
import com.bytedance.caijing.sdk.infra.base.api.sec.SecHashEnum;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ccit.tiktok.CCITResultVo;
import com.ccit.tiktok.MKeyResultVo;
import com.ccit.tiktok.ResultCodeConstant;
import com.ccit.tiktok.SoEncBean;
import com.ccit.tiktok.SoResultConstant;
import com.google.gson.Gson;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class CJSecServiceImpl implements CJSecService {
    public final C1IQO a;

    /* loaded from: classes35.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[SecHashEnum.values().length];
            try {
                iArr[SecHashEnum.HASH_ALG_SM3.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.sec2.CJSecServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SecHashEnum.HASH_ALG_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.sec2.CJSecServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public CJSecServiceImpl() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("isecgm");
        this.a = new C1IQO();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final CJSecService.CertController getCertController(EncryptVendor cjEncryptVendor) {
        Intrinsics.checkNotNullParameter(cjEncryptVendor, "cjEncryptVendor");
        return new CertControllerCCITImpl(this.a);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final CJResult<String> messageDecrypt(byte[] encryptData) {
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        IsecEncryptUtils.LIZ.getClass();
        try {
            IsecCipherConfig isecCipherConfig = new IsecCipherConfig();
            isecCipherConfig.mode = IsecCipher.CipherModeEnum.CIPHER_MODE_ECB;
            isecCipherConfig.padding = IsecCipher.CipherPaddingEnum.PKCS7_PADDING;
            isecCipherConfig.key = IsecEncryptUtils.LIZIZ;
            isecCipherConfig.iv = null;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int iDecrypt = IsecCipher.decrypt(isecCipherConfig, encryptData, encryptData.length, byteArrayOutputStream);
            if (iDecrypt != 0) {
                return new CJResult<>(-1, "解密失败", String.valueOf(iDecrypt));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return new CJResult<>(1, "", new String(byteArray, Charsets.UTF_8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.sec2.ise", "medec1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("解密失败:");
            sb.append(e.getMessage());
            return new CJResult<>(-99, StringBuilderCache.release(sb), "");
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final String[] parseErrMsgForBusiness(String str, String str2) {
        CCITIniter.LIZ.getClass();
        return CCITIniter.LIZJ(str, str2);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final CJResult<String> initEnv(Context context, String pin) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        CCITIniter cCITIniter = CCITIniter.LIZ;
        C1IQO c1iqo = this.a;
        cCITIniter.getClass();
        return CCITIniter.LIZIZ(context, c1iqo, pin);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final byte[] sign(byte[] privateKey, byte[] input) {
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Intrinsics.checkNotNullParameter(input, "input");
        IsecKeyPair isecKeyPair = new IsecKeyPair();
        if (isecKeyPair.importKey(privateKey, null) != 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (isecKeyPair.sign(false, input, byteArrayOutputStream) != 0) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final int hash(SecHashEnum hashType, byte[] plain, ByteArrayOutputStream out) {
        IsecHash.HashAlgEnum hashAlgEnum;
        Intrinsics.checkNotNullParameter(hashType, "hashType");
        Intrinsics.checkNotNullParameter(plain, "plain");
        Intrinsics.checkNotNullParameter(out, "out");
        int i = WhenMappings.LIZ[hashType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                hashAlgEnum = IsecHash.HashAlgEnum.HASH_ALG_NONE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            hashAlgEnum = IsecHash.HashAlgEnum.HASH_ALG_SM3;
        }
        return IsecHash.Hash(hashAlgEnum, plain, out);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final boolean verifySign(byte[] publicKey, byte[] input, byte[] sign) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(sign, "sign");
        IsecKeyPair isecKeyPair = new IsecKeyPair();
        if (isecKeyPair.importKey(null, publicKey) != 0 || isecKeyPair.verify(false, input, sign) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService
    public final CJResult<String> messageEncrypt(byte[] bArr, byte[] msg, EncryptVendor cjEncryptVendor) throws JSONException {
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(cjEncryptVendor, "cjEncryptVendor");
        if (bArr == null) {
            CJResult.Companion companion = CJResult.Companion;
            CCITIniter cCITIniter = CCITIniter.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pubkey is null:");
            sb.append(cjEncryptVendor.name());
            String strRelease3 = StringBuilderCache.release(sb);
            cCITIniter.getClass();
            return companion.fail(-1, CCITIniter.LIZ("messageEncrypt fail", GeckoXAdapter.INVALID_BUCKET_ID, strRelease3), "");
        }
        if (cjEncryptVendor == EncryptVendor.ISEC) {
            IsecEncryptUtils.LIZ.getClass();
            try {
                if (IsecEncryptUtils.LIZIZ == null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    IsecCipher.genKey(byteArrayOutputStream);
                    IsecEncryptUtils.LIZIZ = byteArrayOutputStream.toByteArray();
                }
                IsecCipherConfig isecCipherConfig = new IsecCipherConfig();
                isecCipherConfig.mode = IsecCipher.CipherModeEnum.CIPHER_MODE_ECB;
                isecCipherConfig.padding = IsecCipher.CipherPaddingEnum.PKCS7_PADDING;
                isecCipherConfig.key = IsecEncryptUtils.LIZIZ;
                isecCipherConfig.iv = null;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                int iEncrypt = IsecCipher.encrypt(isecCipherConfig, msg, msg.length, byteArrayOutputStream2);
                if (iEncrypt != 0) {
                    return new CJResult<>(-1, "sm4加密失败", String.valueOf(iEncrypt));
                }
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int iHMAC = IsecHMAC.HMAC(IsecHash.HashAlgEnum.HASH_ALG_SM3, IsecEncryptUtils.LIZIZ, msg, byteArrayOutputStream3);
                if (iHMAC != 0) {
                    return new CJResult<>(-2, "HMAC值生成失败", String.valueOf(iHMAC));
                }
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                IsecKeyPair isecKeyPair = new IsecKeyPair();
                int iImportKey = isecKeyPair.importKey(null, bArr);
                if (iImportKey != 0) {
                    return new CJResult<>(-3, "sm2 importKey失败", String.valueOf(iImportKey));
                }
                int iEncrypt2 = isecKeyPair.encrypt(false, IsecEncryptUtils.LIZIZ, byteArrayOutputStream4);
                if (iEncrypt2 != 0) {
                    return new CJResult<>(-4, "sm2加密失败", String.valueOf(iEncrypt2));
                }
                int size = byteArrayOutputStream3.size();
                int size2 = byteArrayOutputStream4.size();
                int size3 = byteArrayOutputStream2.size();
                int i = size + 12;
                int i2 = i + size2 + size3;
                byte[] bArr2 = new byte[i2 + 4];
                bArr2[0] = (byte) ((i2 >> 24) & 255);
                bArr2[1] = (byte) ((i2 >> 16) & 255);
                bArr2[2] = (byte) ((i2 >> 8) & 255);
                bArr2[3] = (byte) (i2 & 255);
                bArr2[4] = (byte) ((size >> 24) & 255);
                bArr2[5] = (byte) ((size >> 16) & 255);
                bArr2[6] = (byte) ((size >> 8) & 255);
                bArr2[7] = (byte) (size & 255);
                bArr2[size + 8] = (byte) ((size2 >> 24) & 255);
                bArr2[size + 9] = (byte) ((size2 >> 16) & 255);
                bArr2[size + 10] = (byte) ((size2 >> 8) & 255);
                bArr2[size + 11] = (byte) (size2 & 255);
                int i3 = size + size2;
                bArr2[i3 + 12] = (byte) ((size3 >> 24) & 255);
                bArr2[i3 + 13] = (byte) ((size3 >> 16) & 255);
                bArr2[i3 + 14] = (byte) ((size3 >> 8) & 255);
                bArr2[i3 + 15] = (byte) (size3 & 255);
                System.arraycopy(byteArrayOutputStream3.toByteArray(), 0, bArr2, 8, size);
                System.arraycopy(byteArrayOutputStream4.toByteArray(), 0, bArr2, i, size2);
                System.arraycopy(byteArrayOutputStream2.toByteArray(), 0, bArr2, i3 + 16, size3);
                return new CJResult<>(1, "", Base64.encodeToString(bArr2, 2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.sec2.ise", "meenc1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("加密抛异常:");
                sb2.append(e.getMessage());
                String strRelease4 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("加密抛异常:");
                sb3.append(e.getMessage());
                return new CJResult<>(-99, strRelease4, StringBuilderCache.release(sb3));
            }
        }
        if (cjEncryptVendor == EncryptVendor.CCIT) {
            Charset charset = Charsets.UTF_8;
            String str = new String(bArr, charset);
            C1IQO c1iqo = this.a;
            String str2 = new String(msg, charset);
            c1iqo.getClass();
            CCITResultVo cCITResultVo = new CCITResultVo();
            if (C1908020zdt.LIZIZ(str)) {
                StringBuilder sb4 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant = ResultCodeConstant.CERTSERVICE_ERROR;
                sb4.append(resultCodeConstant.getResultCode());
                sb4.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
                cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
            } else if (C1908020zdt.LIZIZ(str2)) {
                StringBuilder sb5 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.ENCDATA_ERROR;
                sb5.append(resultCodeConstant2.getResultCode());
                sb5.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
                cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
            } else {
                String strSOFEncrypt = c1iqo.LIZ.SOFEncrypt("", 0, str2, str2.getBytes().length, str, str.getBytes().length);
                if (C1908020zdt.LIZIZ(strSOFEncrypt)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.JSONRET_ERROR;
                    sb6.append(resultCodeConstant3.getResultCode());
                    sb6.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                    cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
                } else if (C1908020zdt.LIZJ(strSOFEncrypt)) {
                    MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFEncrypt));
                    if (C1908020zdt.LIZIZ(c1iqo.LIZLLL)) {
                        strRelease2 = "";
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("");
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(c1iqo.LIZLLL);
                        sb8.append("/ccitlog.log");
                        sb7.append(C1908020zdt.LIZ(StringBuilderCache.release(sb8)));
                        strRelease2 = StringBuilderCache.release(sb7);
                    }
                    if (mKeyResultVoTransferSOFResultVo.getResultCode() == 13028) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.SERVERCERT_ERROR;
                        sb9.append(resultCodeConstant4.getResultCode());
                        sb9.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb9));
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append(resultCodeConstant4.getResultDesc());
                        sb10.append(strRelease2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb10));
                    } else {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                        sb11.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb11));
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                        sb12.append(strRelease2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb12));
                    }
                } else {
                    String str3 = new String(Base64.decode(strSOFEncrypt, 2));
                    if (!str3.matches("\\{.*\\}")) {
                        StringBuilder sb13 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.JSONRET_ERROR;
                        sb13.append(resultCodeConstant5.getResultCode());
                        sb13.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb13));
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append(resultCodeConstant5.getResultDesc());
                        sb14.append("json:");
                        sb14.append(strSOFEncrypt);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb14));
                    } else {
                        SoEncBean soEncBean = (SoEncBean) GsonProtectorUtils.fromJson(new Gson(), str3, SoEncBean.class);
                        if (soEncBean == null) {
                            StringBuilder sb15 = StringBuilderCache.get();
                            ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.JSONRET_ERROR;
                            sb15.append(resultCodeConstant6.getResultCode());
                            sb15.append("");
                            cCITResultVo.setResultCode(StringBuilderCache.release(sb15));
                            StringBuilder sb16 = StringBuilderCache.get();
                            sb16.append(resultCodeConstant6.getResultDesc());
                            sb16.append("json:");
                            sb16.append(str3);
                            cCITResultVo.setResultMsg(StringBuilderCache.release(sb16));
                        } else {
                            String ret = soEncBean.getRet();
                            if (!C1908020zdt.LIZIZ(ret) && C1908020zdt.LIZJ(ret)) {
                                MKeyResultVo mKeyResultVoTransferSOFResultVo2 = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(ret));
                                StringBuilder sb17 = StringBuilderCache.get();
                                sb17.append(mKeyResultVoTransferSOFResultVo2.getResultCode());
                                sb17.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb17));
                                cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                                if (soEncBean.getRet().equals("0")) {
                                    cCITResultVo.setResultCode("0000");
                                    cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
                                    cCITResultVo.setHMAC(soEncBean.getSignInfo());
                                    cCITResultVo.setEncKey(soEncBean.getKInfo());
                                    cCITResultVo.setEncData(soEncBean.getEntcyInfo());
                                } else if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 13028) {
                                    StringBuilder sb18 = StringBuilderCache.get();
                                    ResultCodeConstant resultCodeConstant7 = ResultCodeConstant.SERVERCERT_ERROR;
                                    sb18.append(resultCodeConstant7.getResultCode());
                                    sb18.append("");
                                    cCITResultVo.setResultCode(StringBuilderCache.release(sb18));
                                    cCITResultVo.setResultMsg(resultCodeConstant7.getResultDesc());
                                } else {
                                    if (C1908020zdt.LIZIZ(c1iqo.LIZLLL)) {
                                        strRelease = "";
                                    } else {
                                        StringBuilder sb19 = StringBuilderCache.get();
                                        sb19.append("");
                                        StringBuilder sb20 = StringBuilderCache.get();
                                        sb20.append(c1iqo.LIZLLL);
                                        sb20.append("/ccitlog.log");
                                        sb19.append(C1908020zdt.LIZ(StringBuilderCache.release(sb20)));
                                        strRelease = StringBuilderCache.release(sb19);
                                    }
                                    StringBuilder sb21 = StringBuilderCache.get();
                                    sb21.append(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                                    sb21.append(strRelease);
                                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb21));
                                }
                            } else {
                                StringBuilder sb22 = StringBuilderCache.get();
                                ResultCodeConstant resultCodeConstant8 = ResultCodeConstant.JSONRET_ERROR;
                                sb22.append(resultCodeConstant8.getResultCode());
                                sb22.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb22));
                                StringBuilder sb23 = StringBuilderCache.get();
                                sb23.append(resultCodeConstant8.getResultDesc());
                                sb23.append("json:");
                                sb23.append(str3);
                                cCITResultVo.setResultMsg(StringBuilderCache.release(sb23));
                            }
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enc_key", cCITResultVo.getEncKey());
                jSONObject.put("enc_data", cCITResultVo.getEncData());
                jSONObject.put("hmac", cCITResultVo.getHMAC());
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return CJResult.Companion.success(Base64.encodeToString(bytes, 3));
            }
            CJResult.Companion companion2 = CJResult.Companion;
            CCITIniter cCITIniter2 = CCITIniter.LIZ;
            String resultCode = cCITResultVo.getResultCode();
            Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
            String resultMsg = cCITResultVo.getResultMsg();
            Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
            cCITIniter2.getClass();
            return companion2.fail(-1, CCITIniter.LIZ("CCIT_Encrypt fail", resultCode, resultMsg), "");
        }
        CJResult.Companion companion3 = CJResult.Companion;
        CCITIniter cCITIniter3 = CCITIniter.LIZ;
        StringBuilder sb24 = StringBuilderCache.get();
        sb24.append("unknown fail:");
        sb24.append(cjEncryptVendor.name());
        String strRelease5 = StringBuilderCache.release(sb24);
        cCITIniter3.getClass();
        return companion3.fail(-1, CCITIniter.LIZ("messageEncrypt fail", GeckoXAdapter.INVALID_BUCKET_ID, strRelease5), "");
    }
}
