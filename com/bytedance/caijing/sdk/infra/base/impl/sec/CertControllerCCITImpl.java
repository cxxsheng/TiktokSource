package com.bytedance.caijing.sdk.infra.base.impl.sec;

import X.C1908020zdt;
import X.C1IQO;
import android.content.Context;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService;
import com.bytedance.caijing.sdk.infra.base.api.sec.CertInfo;
import com.bytedance.caijing.sdk.infra.base.api.sec.CertSignResult;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ccit.tiktok.CCITResultVo;
import com.ccit.tiktok.MKeyResultVo;
import com.ccit.tiktok.ResultCodeConstant;
import com.ccit.tiktok.SoCertinfoBean;
import com.ccit.tiktok.SoResultBean;
import com.ccit.tiktok.SoResultConstant;
import com.ccit.tiktok.SoServerBean;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class CertControllerCCITImpl implements CJSecService.CertController {
    public final C1IQO LIZ;

    public CertControllerCCITImpl(C1IQO safeBox) {
        Intrinsics.checkNotNullParameter(safeBox, "safeBox");
        this.LIZ = safeBox;
    }

    public static long LIZ(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.sec2.cer9", "datitts", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final String[] parseErrMsgForBusiness(String str, String str2) {
        CCITIniter.LIZ.getClass();
        return CCITIniter.LIZJ(str, str2);
    }

    public final void LIZIZ(Context context, String str) {
        CCITIniter cCITIniter = CCITIniter.LIZ;
        C1IQO c1iqo = this.LIZ;
        cCITIniter.getClass();
        CJResult cJResultLIZIZ = CCITIniter.LIZIZ(context, c1iqo, str);
        if (!cJResultLIZIZ.isSuccess()) {
            try {
                String[] errMsgForBusiness = parseErrMsgForBusiness(String.valueOf(cJResultLIZIZ.getCode()), cJResultLIZIZ.getMsg());
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "app_platform", "native");
                KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
                KtSafeMethodExtensionKt.safePut(jSONObject, "error_code", errMsgForBusiness[0]);
                KtSafeMethodExtensionKt.safePut(jSONObject, "error_msg", errMsgForBusiness[1]);
                if (str == null) {
                    str = "";
                }
                KtSafeMethodExtensionKt.safePut(jSONObject, "pin", str);
                KtSafeMethodExtensionKt.safePut(jSONObject, Scene.SCENE_SERVICE, "cert");
                ((AppLogService) CJServiceManager.INSTANCE.getServiceNonNull(AppLogService.class)).onEventV3("wallet_rd_ccit_initialize_error", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.sec2.cer9", "onInitErrorEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> checkCertInstall(Context context, String pin) {
        String hostAid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        LIZIZ(context, pin);
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService == null || (hostAid = cJHostService.getHostAid()) == null) {
            hostAid = "1128";
        }
        CCITResultVo cCITResultVoLIZ = this.LIZ.LIZ(context, hostAid, pin, pin);
        String str = "";
        if (Intrinsics.areEqual(cCITResultVoLIZ.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String resultMsg = cCITResultVoLIZ.getResultMsg();
            if (resultMsg != null) {
                str = resultMsg;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVoLIZ.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg2 = cCITResultVoLIZ.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg2, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("checkCertInstall fail", resultCode, resultMsg2), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> uninstallCert(Context context, String pin) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else {
            int iSOFDeleteCert = c1iqo.LIZ.SOFDeleteCert(c1iqo.LIZIZ, c1iqo.LIZJ, pin);
            if (iSOFDeleteCert != 0 && iSOFDeleteCert != 12060) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(iSOFDeleteCert);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb2.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
                cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo.getResultDesc());
            } else {
                cCITResultVo.setResultCode("0000");
                cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String resultMsg = cCITResultVo.getResultMsg();
            if (resultMsg != null) {
                str = resultMsg;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg2 = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg2, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("uninstallCert fail", resultCode, resultMsg2), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<CertInfo> getCertInfo(Context context, String pin) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str2 = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else {
            String strSOFGetCertInfo = c1iqo.LIZ.SOFGetCertInfo("", 0, c1iqo.LIZIZ, c1iqo.LIZJ, 1);
            if (C1908020zdt.LIZIZ(strSOFGetCertInfo)) {
                StringBuilder sb2 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.JSONRET_ERROR;
                sb2.append(resultCodeConstant2.getResultCode());
                sb2.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
                cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
            } else if (C1908020zdt.LIZJ(strSOFGetCertInfo)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFGetCertInfo));
                if (mKeyResultVoTransferSOFResultVo.getResultCode() != 13031 && mKeyResultVoTransferSOFResultVo.getResultCode() != 12136) {
                    if (mKeyResultVoTransferSOFResultVo.getResultCode() == 12060) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.USERIDFILE_ERROR;
                        sb3.append(resultCodeConstant3.getResultCode());
                        sb3.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
                        cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                        sb4.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                        sb5.append("绝对路径1：");
                        sb5.append(c1iqo.LIZLLL);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb5));
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.CERTFILE_ERROR;
                    sb6.append(resultCodeConstant4.getResultCode());
                    sb6.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                    cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
                }
            } else if (!strSOFGetCertInfo.matches("\\{.*\\}")) {
                StringBuilder sb7 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.JSONRET_ERROR;
                sb7.append(resultCodeConstant5.getResultCode());
                sb7.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(resultCodeConstant5.getResultDesc());
                sb8.append("json:");
                sb8.append(strSOFGetCertInfo);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb8));
            } else {
                SoCertinfoBean soCertinfoBean = (SoCertinfoBean) GsonProtectorUtils.fromJson(new Gson(), strSOFGetCertInfo, SoCertinfoBean.class);
                if (soCertinfoBean == null) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.JSONRET_ERROR;
                    sb9.append(resultCodeConstant6.getResultCode());
                    sb9.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb9));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(resultCodeConstant6.getResultDesc());
                    sb10.append("json:");
                    sb10.append(strSOFGetCertInfo);
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb10));
                } else {
                    String ret = soCertinfoBean.getRet();
                    if (!C1908020zdt.LIZIZ(ret) && C1908020zdt.LIZJ(ret)) {
                        if (ret.equals("0")) {
                            String certDN = soCertinfoBean.getCertDN();
                            String certIssureDN = soCertinfoBean.getCertIssureDN();
                            String certVersion = soCertinfoBean.getCertVersion();
                            String certSN = soCertinfoBean.getCertSN();
                            String certAlgo = soCertinfoBean.getCertAlgo();
                            String publicKey = soCertinfoBean.getPublicKey();
                            String certNotBefore = soCertinfoBean.getCertNotBefore();
                            String certNotAfter = soCertinfoBean.getCertNotAfter();
                            String strLIZIZ = C1IQO.LIZIZ(certDN);
                            String strLIZIZ2 = C1IQO.LIZIZ(certIssureDN);
                            if (certAlgo.equals("1.2.156.10197.1.501")) {
                                str = "SM2";
                            } else if (!certAlgo.equals("1.2.156.10197.1.504")) {
                                str = "";
                            } else {
                                str = "RSA";
                            }
                            if (certVersion.equals("2")) {
                                str2 = "V3";
                            }
                            cCITResultVo.setResultCode("0000");
                            cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
                            cCITResultVo.setCertDN(strLIZIZ);
                            cCITResultVo.setCertIssureDN(strLIZIZ2);
                            cCITResultVo.setCertVersion(str2);
                            cCITResultVo.setCertSN(certSN);
                            cCITResultVo.setCertNotBefore(certNotBefore);
                            cCITResultVo.setCertNotAfter(certNotAfter);
                            cCITResultVo.setCertAlg(str);
                            cCITResultVo.setPublicKey(publicKey);
                        } else {
                            MKeyResultVo mKeyResultVoTransferSOFResultVo2 = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(ret));
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append(mKeyResultVoTransferSOFResultVo2.getResultCode());
                            sb11.append("");
                            cCITResultVo.setResultCode(StringBuilderCache.release(sb11));
                            cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                            if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 13031 || mKeyResultVoTransferSOFResultVo2.getResultCode() == 12136) {
                                StringBuilder sb12 = StringBuilderCache.get();
                                ResultCodeConstant resultCodeConstant7 = ResultCodeConstant.CERTFILE_ERROR;
                                sb12.append(resultCodeConstant7.getResultCode());
                                sb12.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb12));
                                cCITResultVo.setResultMsg(resultCodeConstant7.getResultDesc());
                            }
                            if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 12060) {
                                StringBuilder sb13 = StringBuilderCache.get();
                                ResultCodeConstant resultCodeConstant8 = ResultCodeConstant.USERIDFILE_ERROR;
                                sb13.append(resultCodeConstant8.getResultCode());
                                sb13.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb13));
                                cCITResultVo.setResultMsg(resultCodeConstant8.getResultDesc());
                            } else {
                                StringBuilder sb14 = StringBuilderCache.get();
                                sb14.append(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                                sb14.append("绝对路径1：");
                                sb14.append(c1iqo.LIZLLL);
                                cCITResultVo.setResultMsg(StringBuilderCache.release(sb14));
                            }
                        }
                    } else {
                        StringBuilder sb15 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant9 = ResultCodeConstant.JSONRET_ERROR;
                        sb15.append(resultCodeConstant9.getResultCode());
                        sb15.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb15));
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append(resultCodeConstant9.getResultDesc());
                        sb16.append("json:");
                        sb16.append(strSOFGetCertInfo);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb16));
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000") && !Intrinsics.areEqual(cCITResultVo.getResultCode(), "1103")) {
            CJResult.Companion companion = CJResult.Companion;
            String resultCode = cCITResultVo.getResultCode();
            Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
            String resultMsg = cCITResultVo.getResultMsg();
            Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
            return companion.fail(-1, buildErrMsgForBusiness("getCertInfo fail", resultCode, resultMsg), new CertInfo("", "", "", 0L, 0L, "", ""));
        }
        String certNotBefore2 = cCITResultVo.getCertNotBefore();
        Intrinsics.checkNotNullExpressionValue(certNotBefore2, "getCertNotBefore(...)");
        long jLIZ = LIZ(certNotBefore2);
        String certNotAfter2 = cCITResultVo.getCertNotAfter();
        Intrinsics.checkNotNullExpressionValue(certNotAfter2, "getCertNotAfter(...)");
        return CJResult.Companion.success(new CertInfo(cCITResultVo.getCertDN(), cCITResultVo.getCertSN(), cCITResultVo.getCertVersion(), jLIZ, LIZ(certNotAfter2), cCITResultVo.getCertAlg(), cCITResultVo.getPublicKey()));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final String buildErrMsgForBusiness(String prefix, String errCode, String errMsg) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        CCITIniter.LIZ.getClass();
        return CCITIniter.LIZ(prefix, errCode, errMsg);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> genCompleteCsr(Context context, String pin, String clientPartPubKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(clientPartPubKey, "clientPartPubKey");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else if (C1908020zdt.LIZIZ(c1iqo.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.INIT_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
        } else if (C1908020zdt.LIZIZ(pin)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.PIN_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
        } else if (C1908020zdt.LIZIZ(clientPartPubKey)) {
            StringBuilder sb4 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.COMMUNICATION_STRUCTURE_ERROR;
            sb4.append(resultCodeConstant4.getResultCode());
            sb4.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
            cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
        } else {
            String strSOFGenCSR = c1iqo.LIZ.SOFGenCSR(c1iqo.LIZIZ, c1iqo.LIZJ, pin, clientPartPubKey, clientPartPubKey.length());
            if (C1908020zdt.LIZIZ(strSOFGenCSR)) {
                StringBuilder sb5 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.JSONRET_ERROR;
                sb5.append(resultCodeConstant5.getResultCode());
                sb5.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
                cCITResultVo.setResultMsg(resultCodeConstant5.getResultDesc());
            } else if (C1908020zdt.LIZJ(strSOFGenCSR)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFGenCSR));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb6.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                sb7.append("绝对路径1：");
                sb7.append(c1iqo.LIZLLL);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb7));
            } else {
                cCITResultVo.setResultCode("0000");
                cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
                cCITResultVo.setCsr(strSOFGenCSR);
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String csr = cCITResultVo.getCsr();
            if (csr != null) {
                str = csr;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("genCompleteCsr fail", resultCode, resultMsg), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> installCert(Context context, String pin, String cert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(cert, "cert");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else if (C1908020zdt.LIZIZ(c1iqo.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.INIT_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
        } else if (C1908020zdt.LIZIZ(pin)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.PIN_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
        } else if (C1908020zdt.LIZIZ(cert)) {
            StringBuilder sb4 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.CERT_ERROR;
            sb4.append(resultCodeConstant4.getResultCode());
            sb4.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
            cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
        } else {
            MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(c1iqo.LIZ.SOFImportCert(c1iqo.LIZIZ, c1iqo.LIZJ, pin, cert));
            if (mKeyResultVoTransferSOFResultVo.getResultCode() == 0) {
                cCITResultVo.setResultCode("0000");
                cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo.getResultDesc());
            } else if (mKeyResultVoTransferSOFResultVo.getResultCode() == 12060) {
                StringBuilder sb5 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.USERIDFILE_ERROR;
                sb5.append(resultCodeConstant5.getResultCode());
                sb5.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
                cCITResultVo.setResultMsg(resultCodeConstant5.getResultDesc());
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb6.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                sb7.append("绝对路径1：");
                sb7.append(c1iqo.LIZLLL);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb7));
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String resultMsg = cCITResultVo.getResultMsg();
            if (resultMsg != null) {
                str = resultMsg;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg2 = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg2, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("installCert fail", resultCode, resultMsg2), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> importQ1Id(Context context, String pin, String data, String q1Id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(q1Id, "q1Id");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else if (C1908020zdt.LIZIZ(c1iqo.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.INIT_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
        } else if (C1908020zdt.LIZIZ(pin)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.PIN_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
        } else if (C1908020zdt.LIZIZ(data)) {
            StringBuilder sb4 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.COMMUNICATION_STRUCTURE_ERROR;
            sb4.append(resultCodeConstant4.getResultCode());
            sb4.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
            cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
        } else if (C1908020zdt.LIZIZ(q1Id)) {
            StringBuilder sb5 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.Q1ID_ERROR;
            sb5.append(resultCodeConstant5.getResultCode());
            sb5.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
            cCITResultVo.setResultMsg(resultCodeConstant5.getResultDesc());
        } else {
            MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(c1iqo.LIZ.SOFImportQ1(c1iqo.LIZIZ, c1iqo.LIZJ, pin, data, data.length(), q1Id, q1Id.length()));
            if (mKeyResultVoTransferSOFResultVo.getResultCode() == 0) {
                cCITResultVo.setResultCode("0000");
                cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo.getResultDesc());
            } else if (mKeyResultVoTransferSOFResultVo.getResultCode() == 12060) {
                StringBuilder sb6 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.CERTFILE_ERROR;
                sb6.append(resultCodeConstant6.getResultCode());
                sb6.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                cCITResultVo.setResultMsg(resultCodeConstant6.getResultDesc());
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb7.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                sb8.append("绝对路径1：");
                sb8.append(c1iqo.LIZLLL);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb8));
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String encData = cCITResultVo.getEncData();
            if (encData != null) {
                str = encData;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("importQ1Id fail", resultCode, resultMsg), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<String> genClientPartPubKey(Context context, String pin, String data, String q1Id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(q1Id, "q1Id");
        LIZIZ(context, pin);
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        String str = "";
        if (C1908020zdt.LIZIZ(c1iqo.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.INIT_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else if (C1908020zdt.LIZIZ(c1iqo.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.INIT_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
        } else if (C1908020zdt.LIZIZ(pin)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.PIN_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
        } else if (C1908020zdt.LIZIZ(data)) {
            StringBuilder sb4 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.COMMUNICATION_STRUCTURE_ERROR;
            sb4.append(resultCodeConstant4.getResultCode());
            sb4.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
            cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
        } else if (C1908020zdt.LIZIZ(q1Id)) {
            StringBuilder sb5 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.Q1ID_ERROR;
            sb5.append(resultCodeConstant5.getResultCode());
            sb5.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
            cCITResultVo.setResultMsg(resultCodeConstant5.getResultDesc());
        } else {
            String strSOFGenPartPubkey = c1iqo.LIZ.SOFGenPartPubkey(c1iqo.LIZIZ, c1iqo.LIZJ, pin, data, data.length(), q1Id, q1Id.length());
            if (C1908020zdt.LIZIZ(strSOFGenPartPubkey)) {
                StringBuilder sb6 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.JSONRET_ERROR;
                sb6.append(resultCodeConstant6.getResultCode());
                sb6.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
                cCITResultVo.setResultMsg(resultCodeConstant6.getResultDesc());
            } else if (C1908020zdt.LIZJ(strSOFGenPartPubkey)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFGenPartPubkey));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                sb7.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                sb8.append("绝对路径1：");
                sb8.append(c1iqo.LIZLLL);
                cCITResultVo.setResultMsg(StringBuilderCache.release(sb8));
            } else {
                String str2 = new String(Base64.decode(strSOFGenPartPubkey, 2));
                if (!str2.matches("\\{.*\\}")) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant7 = ResultCodeConstant.JSONRET_ERROR;
                    sb9.append(resultCodeConstant7.getResultCode());
                    sb9.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb9));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(resultCodeConstant7.getResultDesc());
                    sb10.append("json:");
                    sb10.append(strSOFGenPartPubkey);
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb10));
                } else {
                    Gson gson = new Gson();
                    SoResultBean soResultBean = (SoResultBean) GsonProtectorUtils.fromJson(gson, str2, SoResultBean.class);
                    if (soResultBean == null) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant8 = ResultCodeConstant.JSONRET_ERROR;
                        sb11.append(resultCodeConstant8.getResultCode());
                        sb11.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb11));
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append(resultCodeConstant8.getResultDesc());
                        sb12.append("json:");
                        sb12.append(str2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb12));
                    } else {
                        String code = soResultBean.getCode();
                        if (!C1908020zdt.LIZIZ(code) && C1908020zdt.LIZJ(code)) {
                            MKeyResultVo mKeyResultVoTransferSOFResultVo2 = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(code));
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append(mKeyResultVoTransferSOFResultVo2.getResultCode());
                            sb13.append("");
                            cCITResultVo.setResultCode(StringBuilderCache.release(sb13));
                            cCITResultVo.setResultMsg(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                            if (soResultBean.getCode().equals("0")) {
                                cCITResultVo.setResultCode("0000");
                                cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
                                SoServerBean soServerBean = new SoServerBean();
                                soServerBean.setBaseEncInfo(soResultBean.getBaseEncInfo());
                                soServerBean.setBaseEncKey(soResultBean.getBaseEncKey());
                                soServerBean.setBasePath(soResultBean.getBasePath());
                                soServerBean.setBaseSignInfo(soResultBean.getBaseSignInfo());
                                cCITResultVo.setEncData(Base64.encodeToString(GsonProtectorUtils.toJson(gson, soServerBean).getBytes(), 2));
                            } else {
                                StringBuilder sb14 = StringBuilderCache.get();
                                sb14.append(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                                sb14.append("绝对路径1：");
                                sb14.append(c1iqo.LIZLLL);
                                cCITResultVo.setResultMsg(StringBuilderCache.release(sb14));
                            }
                        } else {
                            StringBuilder sb15 = StringBuilderCache.get();
                            ResultCodeConstant resultCodeConstant9 = ResultCodeConstant.JSONRET_ERROR;
                            sb15.append(resultCodeConstant9.getResultCode());
                            sb15.append("");
                            cCITResultVo.setResultCode(StringBuilderCache.release(sb15));
                            StringBuilder sb16 = StringBuilderCache.get();
                            sb16.append(resultCodeConstant9.getResultDesc());
                            sb16.append("json:");
                            sb16.append(str2);
                            cCITResultVo.setResultMsg(StringBuilderCache.release(sb16));
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String encData = cCITResultVo.getEncData();
            if (encData != null) {
                str = encData;
            }
            return companion.success(str);
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
        return companion2.fail(-1, buildErrMsgForBusiness("genClientPartPubKey fail", resultCode, resultMsg), "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService.CertController
    public final CJResult<CertSignResult> signDataWithCert(Context context, String pin, String inData, String appName, String userId, String data, String q1Id) {
        String strRelease;
        String strRelease2;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(inData, "inData");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(q1Id, "q1Id");
        C1IQO c1iqo = this.LIZ;
        c1iqo.getClass();
        CCITResultVo cCITResultVo = new CCITResultVo();
        CCITResultVo cCITResultVoLIZJ = C1IQO.LIZJ(context);
        String str = "";
        if (!cCITResultVoLIZJ.getResultCode().equals("0000")) {
            cCITResultVo = cCITResultVoLIZJ;
        } else if (C1908020zdt.LIZIZ(appName)) {
            StringBuilder sb = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant = ResultCodeConstant.APPNAME_ERROR;
            sb.append(resultCodeConstant.getResultCode());
            sb.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb));
            cCITResultVo.setResultMsg(resultCodeConstant.getResultDesc());
        } else if (C1908020zdt.LIZIZ(userId)) {
            StringBuilder sb2 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant2 = ResultCodeConstant.USERID_ERROR;
            sb2.append(resultCodeConstant2.getResultCode());
            sb2.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb2));
            cCITResultVo.setResultMsg(resultCodeConstant2.getResultDesc());
        } else if (C1908020zdt.LIZIZ(q1Id)) {
            StringBuilder sb3 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant3 = ResultCodeConstant.Q1ID_ERROR;
            sb3.append(resultCodeConstant3.getResultCode());
            sb3.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb3));
            cCITResultVo.setResultMsg(resultCodeConstant3.getResultDesc());
        } else if (C1908020zdt.LIZIZ(pin)) {
            StringBuilder sb4 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant4 = ResultCodeConstant.PIN_ERROR;
            sb4.append(resultCodeConstant4.getResultCode());
            sb4.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb4));
            cCITResultVo.setResultMsg(resultCodeConstant4.getResultDesc());
        } else if (C1908020zdt.LIZIZ(data)) {
            StringBuilder sb5 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant5 = ResultCodeConstant.Q1ID_ERROR;
            sb5.append(resultCodeConstant5.getResultCode());
            sb5.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb5));
            cCITResultVo.setResultMsg(resultCodeConstant5.getResultDesc());
        } else if (C1908020zdt.LIZIZ(inData)) {
            StringBuilder sb6 = StringBuilderCache.get();
            ResultCodeConstant resultCodeConstant6 = ResultCodeConstant.SIGNDATA_ERROR;
            sb6.append(resultCodeConstant6.getResultCode());
            sb6.append("");
            cCITResultVo.setResultCode(StringBuilderCache.release(sb6));
            cCITResultVo.setResultMsg(resultCodeConstant6.getResultDesc());
        } else {
            String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent();
            c1iqo.LIZLLL = parent;
            String strSOFPartSignNew = c1iqo.LIZ.SOFPartSignNew(parent, parent.getBytes().length, appName, userId, pin, "5097EF32EF3F433B851E6535E722EFF5", data, data.getBytes().length, inData, inData.getBytes().length);
            if (C1908020zdt.LIZIZ(strSOFPartSignNew)) {
                StringBuilder sb7 = StringBuilderCache.get();
                ResultCodeConstant resultCodeConstant7 = ResultCodeConstant.JSONRET_ERROR;
                sb7.append(resultCodeConstant7.getResultCode());
                sb7.append("");
                cCITResultVo.setResultCode(StringBuilderCache.release(sb7));
                cCITResultVo.setResultMsg(resultCodeConstant7.getResultDesc());
            } else if (C1908020zdt.LIZJ(strSOFPartSignNew)) {
                MKeyResultVo mKeyResultVoTransferSOFResultVo = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(strSOFPartSignNew));
                if (C1908020zdt.LIZIZ(c1iqo.LIZLLL)) {
                    strRelease2 = "";
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("");
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(c1iqo.LIZLLL);
                    sb9.append("/ccit.txt");
                    sb8.append(C1908020zdt.LIZ(StringBuilderCache.release(sb9)));
                    String strRelease3 = StringBuilderCache.release(sb8);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease3);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(c1iqo.LIZLLL);
                    sb11.append("/ccitlog.log");
                    sb10.append(C1908020zdt.LIZ(StringBuilderCache.release(sb11)));
                    strRelease2 = StringBuilderCache.release(sb10);
                }
                if (mKeyResultVoTransferSOFResultVo.getResultCode() == 12060) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant8 = ResultCodeConstant.USERIDFILE_ERROR;
                    sb12.append(resultCodeConstant8.getResultCode());
                    sb12.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb12));
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(resultCodeConstant8.getResultDesc());
                    sb13.append(strRelease2);
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb13));
                } else if (mKeyResultVoTransferSOFResultVo.getResultCode() != 13031 && mKeyResultVoTransferSOFResultVo.getResultCode() != 12136) {
                    if (mKeyResultVoTransferSOFResultVo.getResultCode() == 12613) {
                        StringBuilder sb14 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant9 = ResultCodeConstant.Q1IDFILE_ERROR;
                        sb14.append(resultCodeConstant9.getResultCode());
                        sb14.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb14));
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append(resultCodeConstant9.getResultDesc());
                        sb15.append(strRelease2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb15));
                    } else {
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append(mKeyResultVoTransferSOFResultVo.getResultCode());
                        sb16.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb16));
                        StringBuilder sb17 = StringBuilderCache.get();
                        sb17.append(mKeyResultVoTransferSOFResultVo.getResultDesc());
                        sb17.append(strRelease2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb17));
                    }
                } else {
                    StringBuilder sb18 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant10 = ResultCodeConstant.CERTFILE_ERROR;
                    sb18.append(resultCodeConstant10.getResultCode());
                    sb18.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb18));
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append(resultCodeConstant10.getResultDesc());
                    sb19.append(strRelease2);
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb19));
                }
            } else {
                String str2 = new String(Base64.decode(strSOFPartSignNew, 2));
                if (!str2.matches("\\{.*\\}")) {
                    StringBuilder sb20 = StringBuilderCache.get();
                    ResultCodeConstant resultCodeConstant11 = ResultCodeConstant.JSONRET_ERROR;
                    sb20.append(resultCodeConstant11.getResultCode());
                    sb20.append("");
                    cCITResultVo.setResultCode(StringBuilderCache.release(sb20));
                    StringBuilder sb21 = StringBuilderCache.get();
                    sb21.append(resultCodeConstant11.getResultDesc());
                    sb21.append("json:");
                    sb21.append(strSOFPartSignNew);
                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb21));
                } else {
                    Gson gson = new Gson();
                    SoResultBean soResultBean = (SoResultBean) GsonProtectorUtils.fromJson(gson, str2, SoResultBean.class);
                    if (soResultBean == null) {
                        StringBuilder sb22 = StringBuilderCache.get();
                        ResultCodeConstant resultCodeConstant12 = ResultCodeConstant.JSONRET_ERROR;
                        sb22.append(resultCodeConstant12.getResultCode());
                        sb22.append("");
                        cCITResultVo.setResultCode(StringBuilderCache.release(sb22));
                        StringBuilder sb23 = StringBuilderCache.get();
                        sb23.append(resultCodeConstant12.getResultDesc());
                        sb23.append("json:");
                        sb23.append(str2);
                        cCITResultVo.setResultMsg(StringBuilderCache.release(sb23));
                    } else {
                        String code = soResultBean.getCode();
                        if (!C1908020zdt.LIZIZ(code) && C1908020zdt.LIZJ(code)) {
                            MKeyResultVo mKeyResultVoTransferSOFResultVo2 = SoResultConstant.getInstance().transferSOFResultVo(Integer.parseInt(code));
                            if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 0) {
                                cCITResultVo.setResultCode("0000");
                                cCITResultVo.setResultMsg(ResultCodeConstant.SAR_OK.getResultDesc());
                                SoServerBean soServerBean = new SoServerBean();
                                soServerBean.setBaseEncInfo(soResultBean.getBaseEncInfo());
                                soServerBean.setBaseEncKey(soResultBean.getBaseEncKey());
                                soServerBean.setBasePath(soResultBean.getBasePath());
                                soServerBean.setBaseSignInfo(soResultBean.getBaseSignInfo());
                                cCITResultVo.setEncData(Base64.encodeToString(GsonProtectorUtils.toJson(gson, soServerBean).getBytes(), 2));
                                cCITResultVo.setQ1Id(q1Id);
                            } else if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 12060) {
                                StringBuilder sb24 = StringBuilderCache.get();
                                ResultCodeConstant resultCodeConstant13 = ResultCodeConstant.USERIDFILE_ERROR;
                                sb24.append(resultCodeConstant13.getResultCode());
                                sb24.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb24));
                                cCITResultVo.setResultMsg(resultCodeConstant13.getResultDesc());
                            } else if (mKeyResultVoTransferSOFResultVo2.getResultCode() != 13031 && mKeyResultVoTransferSOFResultVo2.getResultCode() != 12136) {
                                if (mKeyResultVoTransferSOFResultVo2.getResultCode() == 12613) {
                                    StringBuilder sb25 = StringBuilderCache.get();
                                    ResultCodeConstant resultCodeConstant14 = ResultCodeConstant.Q1IDFILE_ERROR;
                                    sb25.append(resultCodeConstant14.getResultCode());
                                    sb25.append("");
                                    cCITResultVo.setResultCode(StringBuilderCache.release(sb25));
                                    cCITResultVo.setResultMsg(resultCodeConstant14.getResultDesc());
                                } else {
                                    if (C1908020zdt.LIZIZ(c1iqo.LIZLLL)) {
                                        strRelease = "";
                                    } else {
                                        StringBuilder sb26 = StringBuilderCache.get();
                                        sb26.append("");
                                        StringBuilder sb27 = StringBuilderCache.get();
                                        sb27.append(c1iqo.LIZLLL);
                                        sb27.append("/ccit.txt");
                                        sb26.append(C1908020zdt.LIZ(StringBuilderCache.release(sb27)));
                                        String strRelease4 = StringBuilderCache.release(sb26);
                                        StringBuilder sb28 = StringBuilderCache.get();
                                        sb28.append(strRelease4);
                                        StringBuilder sb29 = StringBuilderCache.get();
                                        sb29.append(c1iqo.LIZLLL);
                                        sb29.append("/ccitlog.log");
                                        sb28.append(C1908020zdt.LIZ(StringBuilderCache.release(sb29)));
                                        strRelease = StringBuilderCache.release(sb28);
                                    }
                                    StringBuilder sb30 = StringBuilderCache.get();
                                    sb30.append(mKeyResultVoTransferSOFResultVo2.getResultCode());
                                    sb30.append("");
                                    cCITResultVo.setResultCode(StringBuilderCache.release(sb30));
                                    StringBuilder sb31 = StringBuilderCache.get();
                                    sb31.append(mKeyResultVoTransferSOFResultVo2.getResultDesc());
                                    sb31.append(strRelease);
                                    cCITResultVo.setResultMsg(StringBuilderCache.release(sb31));
                                }
                            } else {
                                StringBuilder sb32 = StringBuilderCache.get();
                                ResultCodeConstant resultCodeConstant15 = ResultCodeConstant.CERTFILE_ERROR;
                                sb32.append(resultCodeConstant15.getResultCode());
                                sb32.append("");
                                cCITResultVo.setResultCode(StringBuilderCache.release(sb32));
                                cCITResultVo.setResultMsg(resultCodeConstant15.getResultDesc());
                            }
                        } else {
                            StringBuilder sb33 = StringBuilderCache.get();
                            ResultCodeConstant resultCodeConstant16 = ResultCodeConstant.JSONRET_ERROR;
                            sb33.append(resultCodeConstant16.getResultCode());
                            sb33.append("");
                            cCITResultVo.setResultCode(StringBuilderCache.release(sb33));
                            StringBuilder sb34 = StringBuilderCache.get();
                            sb34.append(resultCodeConstant16.getResultDesc());
                            sb34.append("json:");
                            sb34.append(str2);
                            cCITResultVo.setResultMsg(StringBuilderCache.release(sb34));
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(cCITResultVo.getResultCode(), "0000")) {
            CJResult.Companion companion = CJResult.Companion;
            String encData = cCITResultVo.getEncData();
            if (encData == null) {
                encData = "";
            }
            String q1Id2 = cCITResultVo.getQ1Id();
            if (q1Id2 != null) {
                str = q1Id2;
            }
            return companion.success(new CertSignResult(encData, str));
        }
        CJResult.Companion companion2 = CJResult.Companion;
        String resultCode = cCITResultVo.getResultCode();
        if (!Intrinsics.areEqual(resultCode, "1103") && !Intrinsics.areEqual(resultCode, "1010")) {
            i = -1;
        } else {
            i = 1103;
        }
        String resultCode2 = cCITResultVo.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode2, "getResultCode(...)");
        String resultMsg = cCITResultVo.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
        return companion2.fail(i, buildErrMsgForBusiness("signDataWithCert fail", resultCode2, resultMsg), new CertSignResult("", ""));
    }
}
