package com.bytedance.ies.argus.strategy;

import X.AbstractC1522550pcA;
import X.C1523910peM;
import X.InterfaceC1523750pe6;
import android.util.Base64;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.api.params.LynxSignVerifyCallerParams;
import com.bytedance.ies.argus.api.params.SignBlockVersion;
import com.bytedance.ies.argus.api.params.TimestampStatus;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusFeId;
import com.bytedance.ies.argus.bean.ArgusLynxSignVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.bean.DigestAlgorithm;
import com.bytedance.ies.argus.bean.EncryptAlgorithm;
import com.bytedance.ies.argus.bean.TASMVerifyType;
import com.bytedance.ies.argus.strategy.provider.client.FallbackWebMainFrameInterceptStrategyProvider;
import com.bytedance.ies.argus.strategy.provider.client.HttpsDomainStrategyProvider;
import com.bytedance.ies.argus.strategy.provider.client.JSBCallStrategyProvider;
import com.bytedance.ies.argus.strategy.provider.client.MotionStrategyProvider;
import com.bytedance.ies.argus.strategy.provider.client.WebLoadStrategyProvider;
import com.bytedance.ies.argus.strategy.provider.client.WebMainFrameScriptInjectStrategyProvider;
import com.bytedance.lynx.service.security.LynxSecurityErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.PermissionConfigV2Parser;
import com.lynx.tasm.service.security.ILynxSecurityService;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes26.dex */
public final class ContainerStrategyEngine {
    public final StrategyCalculateHandler LIZ;
    public final ConcurrentHashMap<String, StrategyCalculateHandler> LIZIZ;
    public final Lazy LIZJ;

    public static StrategyCalculateHandler LIZ() {
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1522550pcA[]{new WebLoadStrategyProvider(), new JSBCallStrategyProvider(), new AbstractC1522550pcA() { // from class: X.0pfW
            @Override // X.AbstractC1522550pcA
            public final ArgusStrategyProviderType LIZIZ() {
                return ArgusStrategyProviderType.LynxSignVerify;
            }

            public static void LIZLLL(LynxSignVerifyCallerParams lynxSignVerifyCallerParams, C1524030peY c1524030peY, C1524650pfY c1524650pfY) {
                Long lLIZ;
                List<String> listLIZLLL;
                List<String> listLJ;
                Long l;
                boolean z;
                boolean z2;
                TimestampStatus timestampStatus;
                if (c1524650pfY != null) {
                    lLIZ = c1524650pfY.LIZ();
                    listLIZLLL = c1524650pfY.LIZLLL();
                    listLJ = c1524650pfY.LJ();
                } else {
                    lLIZ = null;
                    listLIZLLL = null;
                    listLJ = null;
                }
                C1524890pfw c1524890pfw = lynxSignVerifyCallerParams.LJI;
                if (c1524890pfw != null) {
                    l = c1524890pfw.LJIIL;
                } else {
                    l = null;
                }
                boolean z3 = true;
                lynxSignVerifyCallerParams.LJIIJ = true;
                if (lLIZ != null && listLJ != null && listLIZLLL != null) {
                    String str = lynxSignVerifyCallerParams.LJIILJJIL;
                    if (listLIZLLL.contains("*") || (str != null && listLIZLLL.contains(str))) {
                        lynxSignVerifyCallerParams.LJIILL = true;
                    }
                    if (l != null) {
                        if (l.longValue() <= lLIZ.longValue()) {
                            timestampStatus = TimestampStatus.LessOrEqual;
                        } else {
                            lynxSignVerifyCallerParams.LJIILIIL = TimestampStatus.Greater;
                            if (lynxSignVerifyCallerParams.LJIILL) {
                                if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
                                    for (String str2 : listLJ) {
                                        LruCache<String, Pattern> lruCache = C446010HUe.LIZ;
                                        if (C446010HUe.LIZ(lynxSignVerifyCallerParams.LJII(), str2)) {
                                            C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.URL_DEGRADE_SUCCESS, "high risk url degrade success", 4);
                                            return;
                                        }
                                    }
                                }
                                C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.URL_DEGRADE_FAILED, "high risk url degrade failed. verify url: " + lynxSignVerifyCallerParams.LJII(), null, 4);
                                return;
                            }
                            LJ(lynxSignVerifyCallerParams, c1524030peY, c1524650pfY);
                            return;
                        }
                    } else {
                        timestampStatus = TimestampStatus.UNKNOWN;
                    }
                    lynxSignVerifyCallerParams.LJIILIIL = timestampStatus;
                    LJ(lynxSignVerifyCallerParams, c1524030peY, c1524650pfY);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("blockTimestamp is null: ");
                if (lLIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", highRiskUrlDegradeList is null: ");
                if (listLJ == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(", highRiskSceneList is null: ");
                if (listLIZLLL != null) {
                    z3 = false;
                }
                sb.append(z3);
                C1524030peY.LJ(c1524030peY, ArgusLynxSignVerifyReason.TS_VERIFY_PARAMS_IS_NULL, StringBuilderCache.release(sb), 4);
            }

            public static void LJ(LynxSignVerifyCallerParams lynxSignVerifyCallerParams, C1524030peY c1524030peY, C1524650pfY c1524650pfY) {
                List<String> listLJFF;
                boolean z = true;
                lynxSignVerifyCallerParams.LJIIJ = true;
                if (c1524650pfY != null && (listLJFF = c1524650pfY.LJFF()) != null) {
                    boolean z2 = !lynxSignVerifyCallerParams.LJIIL;
                    String strLJII = lynxSignVerifyCallerParams.LJII();
                    if ((listLJFF instanceof Collection) && listLJFF.isEmpty()) {
                        z = false;
                    } else {
                        Iterator<T> it = listLJFF.iterator();
                        while (it.hasNext()) {
                            if (C446010HUe.LIZ(strLJII, (String) it.next())) {
                                break;
                            }
                        }
                        z = false;
                    }
                    if (z) {
                        if (z2) {
                            C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.URL_DEGRADE_SUCCESS, "unsigned file url degrade success", 4);
                            return;
                        }
                        C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.FORCE_USE_URL_VERIFY_SUCCESS, "origin verify code is " + c1524030peY.LJ + ", url degrade success", 4);
                        return;
                    }
                    if (z2) {
                        C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.URL_DEGRADE_FAILED, "unsigned file url degrade failed, verify url is " + strLJII, null, 4);
                        return;
                    }
                    C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.FORCE_USE_URL_VERIFY_FAILED, "origin verify code is " + c1524030peY.LJ + ", url degrade failed, verify url is " + strLJII, null, 4);
                    return;
                }
                C1524950pg2.LIZIZ("LynxSignVerifyStrategyProvider", "abnormal pass, url degraded list is null, unsigned file url degrade success", null, 12);
                C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.USE_DEGRAED_BUT_WHITE_LIST_IS_NULL, null, 6);
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
            @Override // X.AbstractC1522550pcA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1524080ped r17, X.C1523700pe1 r18, com.bytedance.ies.argus.bean.AspectContext<?, ?>.a r19) {
                /*
                    Method dump skipped, instructions count: 691
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1524630pfW.LIZ(X.0ped, X.0pe1, com.bytedance.ies.argus.bean.AspectContext$a):void");
            }

            public static void LIZJ(C1524640pfX c1524640pfX, LynxSignVerifyCallerParams lynxSignVerifyCallerParams, C1524030peY c1524030peY, C1524650pfY c1524650pfY, C1522440pbz c1522440pbz) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
                boolean zBooleanValue;
                C1524890pfw c1524890pfw;
                String str;
                int i;
                C0UV0 c0uv0;
                long longValue;
                long longValue2;
                Long longOrNull;
                Long longOrNull2;
                TASMVerifyType tASMVerifyType;
                EncryptAlgorithm encryptAlgorithm;
                DigestAlgorithm digestAlgorithm;
                C1523680pdz c1523680pdzLJIIJ;
                C1523680pdz c1523680pdzLJIIJ2;
                Boolean boolLIZIZ;
                if (c1524650pfY != null && (boolLIZIZ = c1524650pfY.LIZIZ()) != null) {
                    zBooleanValue = boolLIZIZ.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ILynxSecurityService.LynxTasmType lynxTasmType = c1524640pfX.LJIIIIZZ;
                long j = c1524640pfX.LJI;
                if (c1522440pbz != null && (c1523680pdzLJIIJ2 = c1522440pbz.LJIIJ(lynxTasmType)) != null) {
                    c1524890pfw = c1523680pdzLJIIJ2.LIZIZ;
                } else {
                    c1524890pfw = null;
                }
                lynxSignVerifyCallerParams.LJI = c1524890pfw;
                if (c1522440pbz != null && (c1523680pdzLJIIJ = c1522440pbz.LJIIJ(lynxTasmType)) != null) {
                    str = c1523680pdzLJIIJ.LIZJ;
                } else {
                    str = null;
                }
                lynxSignVerifyCallerParams.LJIIIZ = str;
                lynxSignVerifyCallerParams.LJ = j;
                lynxSignVerifyCallerParams.LJFF = j;
                if (c1524640pfX.LIZLLL) {
                    lynxSignVerifyCallerParams.LJIIJJI = SignBlockVersion.NEW;
                    if (j == 0) {
                        if (!zBooleanValue) {
                            C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.SIGN_SUCCESS, "global pk sign verify success", 4);
                            return;
                        } else {
                            C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.DISABLE_GLOBAL_SIGN, "global sign success but disable", null, 4);
                            return;
                        }
                    }
                    ArgusLynxSignVerifyReason argusLynxSignVerifyReason = ArgusLynxSignVerifyReason.SIGN_SUCCESS;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("biz ");
                    sb.append(j);
                    sb.append(" sign success");
                    C1524030peY.LJFF(c1524030peY, argusLynxSignVerifyReason, StringBuilderCache.release(sb), 4);
                    return;
                }
                LynxSecurityErrorCode lynxSecurityErrorCode = c1524640pfX.LJFF;
                if (lynxSecurityErrorCode == null) {
                    i = -1;
                } else {
                    i = C1524680pfb.LIZ[lynxSecurityErrorCode.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            ArgusLynxSignVerifyReason argusLynxSignVerifyReason2 = ArgusLynxSignVerifyReason.UN_KNOWN;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("unknown error code: ");
                            sb2.append(c1524640pfX.LJFF);
                            C1524030peY.LJ(c1524030peY, argusLynxSignVerifyReason2, StringBuilderCache.release(sb2), 4);
                            return;
                        }
                        byte[] byteArray = c1524640pfX.LIZJ;
                        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                        try {
                            int iLIZ = (int) C0UV2.LIZ(-4, -1, byteArray);
                            TASMVerifyType.Companion.getClass();
                            if (iLIZ == 978000000 && (tASMVerifyType = TASMVerifyType.SIGN) != null && C0UV1.LIZ[tASMVerifyType.ordinal()] == 1) {
                                int iLIZ2 = (int) C0UV2.LIZ(-17, 1, byteArray);
                                ArrayList arrayList = new ArrayList();
                                int length = 0;
                                for (int i2 = 0; i2 < iLIZ2; i2++) {
                                    int iLIZ3 = (int) C0UV2.LIZ(-22, 4, byteArray);
                                    int length2 = (-22) - iLIZ3;
                                    if (length2 < 0) {
                                        length2 += byteArray.length;
                                    }
                                    byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(byteArray, length2, iLIZ3 + length2);
                                    byte bLIZ = (byte) C0UV2.LIZ((-18) - length, 1, byteArray);
                                    byte b = (byte) (bLIZ & (-16));
                                    EncryptAlgorithm.Companion.getClass();
                                    if (b != 16) {
                                        encryptAlgorithm = null;
                                    } else {
                                        encryptAlgorithm = EncryptAlgorithm.RSA;
                                    }
                                    byte b2 = (byte) (bLIZ & 15);
                                    DigestAlgorithm.Companion.getClass();
                                    if (b2 != 1) {
                                        digestAlgorithm = null;
                                    } else {
                                        digestAlgorithm = DigestAlgorithm.SHA256;
                                    }
                                    arrayList.add(new C1524660pfZ(new C1524670pfa(encryptAlgorithm, digestAlgorithm), bArrCopyOfRange));
                                    length += bArrCopyOfRange.length + 5;
                                }
                                c0uv0 = new C0UV0(tASMVerifyType, (int) C0UV2.LIZ(-8, 4, byteArray), String.valueOf(C0UV2.LIZ(-16, 8, byteArray)), Integer.valueOf((int) C0UV2.LIZ(-17, 1, byteArray)), arrayList);
                            } else {
                                c0uv0 = new C0UV0(null, (int) C0UV2.LIZ(-8, 4, byteArray), null, null, null);
                            }
                            String str2 = c0uv0.LIZJ;
                            if (str2 != null && Integer.parseInt(str2) > 0) {
                                lynxSignVerifyCallerParams.LJIIJJI = SignBlockVersion.OLD;
                                String str3 = c0uv0.LIZJ;
                                if (str3 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                                    longValue = longOrNull2.longValue();
                                } else {
                                    longValue = ArgusFeId.NOT_MATCH.getLongValue();
                                }
                                lynxSignVerifyCallerParams.LJFF = longValue;
                                String str4 = c0uv0.LIZJ;
                                if (str4 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) != null) {
                                    longValue2 = longOrNull.longValue();
                                } else {
                                    longValue2 = ArgusFeId.NOT_MATCH.getLongValue();
                                }
                                lynxSignVerifyCallerParams.LJ = longValue2;
                                C1522300pbl c1522300pblLIZ = PermissionConfigV2Parser.LIZ(String.valueOf(lynxSignVerifyCallerParams.LJFF), "");
                                if (c1522300pblLIZ == null) {
                                    lynxSignVerifyCallerParams.LJ = ArgusFeId.NO_AUTH_CONFIG.getLongValue();
                                    ArgusLynxSignVerifyReason argusLynxSignVerifyReason3 = ArgusLynxSignVerifyReason.NO_CONFIG;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(lynxSignVerifyCallerParams.LJFF);
                                    sb3.append(" pk not found");
                                    C1524030peY.LIZLLL(c1524030peY, argusLynxSignVerifyReason3, StringBuilderCache.release(sb3), null, 4);
                                    return;
                                }
                                if (c0uv0.LIZ == TASMVerifyType.SIGN) {
                                    String publicKey = c1522300pblLIZ.LIZJ.LIZ;
                                    Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                                    List<C1524660pfZ> list = c0uv0.LJ;
                                    if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                                        for (C1524660pfZ c1524660pfZ : list) {
                                            DigestAlgorithm digestAlgorithm2 = DigestAlgorithm.SHA256;
                                            C1524670pfa c1524670pfa = c1524660pfZ.LIZ;
                                            if (digestAlgorithm2 == c1524670pfa.LIZIZ && EncryptAlgorithm.RSA == c1524670pfa.LIZ) {
                                                Signature signature = Signature.getInstance("SHA256withRSA");
                                                signature.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(publicKey, 0))));
                                                signature.update(byteArray, 4, (byteArray.length - c0uv0.LIZIZ) - 4);
                                                if (signature.verify(c1524660pfZ.LIZIZ)) {
                                                    ArgusLynxSignVerifyReason argusLynxSignVerifyReason4 = ArgusLynxSignVerifyReason.SIGN_SUCCESS;
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append(lynxSignVerifyCallerParams.LJFF);
                                                    sb4.append(" legacy sign success");
                                                    C1524030peY.LJFF(c1524030peY, argusLynxSignVerifyReason4, StringBuilderCache.release(sb4), 4);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    lynxSignVerifyCallerParams.LJ = ArgusFeId.SIGN_BUT_VERIFY_ERROR.getLongValue();
                                    ArgusLynxSignVerifyReason argusLynxSignVerifyReason5 = ArgusLynxSignVerifyReason.TASM_SIGN_FAIL;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(lynxSignVerifyCallerParams.LJFF);
                                    sb5.append(" legacy sign failed");
                                    C1524030peY.LIZLLL(c1524030peY, argusLynxSignVerifyReason5, StringBuilderCache.release(sb5), null, 4);
                                    return;
                                }
                                C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.UN_KNOWN, "legacy unknown sign verify type", null, 4);
                                return;
                            }
                            lynxSignVerifyCallerParams.LJIIL = false;
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.ar.aspect.h.tas54", "pa", "java/lang/Exception", ProfileManager.VERSION);
                            C1524030peY.LIZLLL(c1524030peY, ArgusLynxSignVerifyReason.TASM_PARSE_FAILED, "parse tasm failed", null, 4);
                            return;
                        }
                    }
                    lynxSignVerifyCallerParams.LJIIJJI = SignBlockVersion.NEW;
                    lynxSignVerifyCallerParams.LJ = ArgusFeId.NO_AUTH_CONFIG.getLongValue();
                    ArgusLynxSignVerifyReason argusLynxSignVerifyReason6 = ArgusLynxSignVerifyReason.NO_CONFIG;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("feId: ");
                    sb6.append(j);
                    sb6.append(" pk not found");
                    C1524030peY.LIZLLL(c1524030peY, argusLynxSignVerifyReason6, StringBuilderCache.release(sb6), null, 4);
                    return;
                }
                lynxSignVerifyCallerParams.LJIIJJI = SignBlockVersion.NEW;
                lynxSignVerifyCallerParams.LJ = ArgusFeId.SIGN_BUT_VERIFY_ERROR.getLongValue();
                ArgusLynxSignVerifyReason argusLynxSignVerifyReason7 = ArgusLynxSignVerifyReason.TASM_SIGN_FAIL;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("sign id ");
                sb7.append(j);
                sb7.append(", new block sign failed");
                C1524030peY.LIZLLL(c1524030peY, argusLynxSignVerifyReason7, StringBuilderCache.release(sb7), null, 4);
            }
        }, new AbstractC1522550pcA() { // from class: X.0pe4
            @Override // X.AbstractC1522550pcA
            public final ArgusStrategyProviderType LIZIZ() {
                return ArgusStrategyProviderType.LynxLoadWhiteList;
            }

            @Override // X.AbstractC1522550pcA
            public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) {
                C1523710pe2 c1523710pe2LIZLLL;
                Map<String, C1523740pe5> mapLIZ;
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(context, "context");
                PARAMS params = context.LIZJ.LIZIZ;
                C1524030peY<REWRITE_PAYLOAD> c1524030peY = context.LIZIZ;
                if (!(params instanceof LynxSignVerifyCallerParams)) {
                    C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.MISMATCH_PARAMS_TYPE, null, 6);
                    return;
                }
                if (c1523700pe1 != null && (c1523710pe2LIZLLL = c1523700pe1.LIZLLL()) != null && (mapLIZ = c1523710pe2LIZLLL.LIZ()) != null) {
                    LynxSignVerifyCallerParams lynxSignVerifyCallerParams = (LynxSignVerifyCallerParams) params;
                    C1523740pe5 c1523740pe5 = mapLIZ.get(String.valueOf(lynxSignVerifyCallerParams.LJ));
                    if (c1523740pe5 != null) {
                        if (c1523740pe5.LIZIZ() && lynxSignVerifyCallerParams.LJIIIIZZ != ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE) {
                            C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.FE_PAGE_LOAD_LIMIT_SOURCE_PASS_NOT_MAIN_TEMPLATE, null, 6);
                            return;
                        }
                        List<String> listLIZ = c1523740pe5.LIZ();
                        if (listLIZ == null) {
                            return;
                        }
                        AbstractC1522570pcC<?> abstractC1522570pcC = context.LIZJ.LJI;
                        if (abstractC1522570pcC != null && abstractC1522570pcC.LJIIIZ() != null) {
                            if (listLIZ.contains(context.LIZJ.LIZ())) {
                                C1524030peY.LJFF(c1524030peY, ArgusLynxSignVerifyReason.FE_PAGE_LOAD_LIMIT_SOURCE_PASS, null, 6);
                                return;
                            }
                            ArgusLynxSignVerifyReason argusLynxSignVerifyReason = ArgusLynxSignVerifyReason.FORBID_FE_PAGE_LOAD_SOURCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("expect argusCId in ");
                            sb.append(listLIZ);
                            sb.append(", but get ");
                            sb.append(context.LIZJ.LIZ());
                            C1524030peY.LIZLLL(c1524030peY, argusLynxSignVerifyReason, StringBuilderCache.release(sb), null, 4);
                            return;
                        }
                        C1524030peY.LJ(c1524030peY, ArgusLynxSignVerifyReason.FE_PAGE_LOAD_LIMIT_SOURCE_ABNORMAL_PASS_NO_VIEW, null, 6);
                    }
                }
            }
        }, new MotionStrategyProvider(), new HttpsDomainStrategyProvider(), new AbstractC1522550pcA() { // from class: X.0pdq
            @Override // X.AbstractC1522550pcA
            public final ArgusStrategyProviderType LIZIZ() {
                return ArgusStrategyProviderType.LynxSSRUrlVerify;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[PHI: r0 r2
              0x0030: PHI (r0v33 X.0b6m) = (r0v5 X.0b6m), (r0v34 X.0b6m) binds: [B:12:0x002e, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE]
              0x0030: PHI (r2v6 java.util.List<java.lang.String>) = (r2v0 java.util.List<java.lang.String>), (r2v7 java.util.List<java.lang.String>) binds: [B:12:0x002e, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[PHI: r2
              0x0036: PHI (r2v5 java.util.List<java.lang.String>) = (r2v0 java.util.List<java.lang.String>), (r2v6 java.util.List<java.lang.String>) binds: [B:12:0x002e, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
            @Override // X.AbstractC1522550pcA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1524080ped r12, X.C1523700pe1 r13, com.bytedance.ies.argus.bean.AspectContext<? extends com.bytedance.ies.argus.api.params.BaseAspectParams<?>, ? extends X.AbstractC1523690pe0>.a r14) {
                /*
                    r11 = this;
                    java.lang.String r0 = "rule"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    com.bytedance.ies.argus.bean.AspectContext<PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> r0 = r14.LIZJ
                    PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD> r3 = r0.LIZIZ
                    X.0peY<REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> r6 = r14.LIZIZ
                    boolean r0 = r3 instanceof X.C1523660pdx
                    r5 = 6
                    r4 = 0
                    if (r0 != 0) goto L1c
                    com.bytedance.ies.argus.bean.ArgusCommonVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusCommonVerifyReason.MISMATCH_PARAMS_TYPE
                    X.C1524030peY.LJ(r6, r0, r4, r5)
                    return
                L1c:
                    if (r13 == 0) goto L4c
                    X.0b6m r0 = r13.LJ()
                    if (r0 == 0) goto L2a
                    java.util.List r2 = r0.LIZ()
                    if (r2 != 0) goto L30
                L2a:
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                    if (r0 == 0) goto L36
                L30:
                    java.util.List r8 = r0.LIZIZ()
                    if (r8 != 0) goto L3a
                L36:
                    java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
                L3a:
                    boolean r0 = r2.isEmpty()
                    if (r0 == 0) goto L4e
                    boolean r0 = r8.isEmpty()
                    if (r0 == 0) goto L4e
                    com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason.CONFIG_IS_EMPTY
                    X.C1524030peY.LJFF(r6, r0, r4, r5)
                    return
                L4c:
                    r0 = r4
                    goto L2a
                L4e:
                    X.0pdx r3 = (X.C1523660pdx) r3
                    java.lang.String r1 = r3.LIZIZ
                    com.bytedance.ies.argus.util.CommonUtils r0 = com.bytedance.ies.argus.util.CommonUtils.LIZ
                    r0.getClass()
                    java.lang.String r7 = com.bytedance.ies.argus.util.CommonUtils.LJFF(r1)
                    android.net.Uri r0 = android.net.Uri.parse(r7)
                    java.lang.String r10 = r0.getHost()
                    if (r10 != 0) goto L67
                    java.lang.String r10 = ""
                L67:
                    r3.LIZJ = r10
                    boolean r0 = r2 instanceof java.util.Collection
                    r9 = 0
                    if (r0 == 0) goto La4
                    r0 = r2
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto La4
                L77:
                    boolean r0 = r8 instanceof java.util.Collection
                    if (r0 == 0) goto Ld2
                    r0 = r8
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto Ld2
                L84:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "ssr url "
                    r1.<init>(r0)
                    r1.append(r7)
                    java.lang.String r0 = " not in allow list"
                    r1.append(r0)
                    java.lang.String r2 = r1.toString()
                    r1 = 12
                    java.lang.String r0 = "LynxSSRUrlVerifyStrategyProvider"
                    X.C1524950pg2.LIZIZ(r0, r2, r4, r1)
                    com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason.NOT_MATCH
                    X.C1524030peY.LIZLLL(r6, r0, r4, r4, r5)
                    return
                La4:
                    java.util.Iterator r3 = r2.iterator()
                La8:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L77
                    java.lang.Object r2 = r3.next()
                    java.lang.String r2 = (java.lang.String) r2
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 46
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 2
                    boolean r0 = kotlin.text.StringsKt.endsWith$default(r10, r1, r9, r0, r4)
                    if (r0 != 0) goto Le8
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
                    if (r0 == 0) goto La8
                    goto Le8
                Ld2:
                    java.util.Iterator r1 = r8.iterator()
                Ld6:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L84
                    java.lang.Object r0 = r1.next()
                    java.lang.String r0 = (java.lang.String) r0
                    boolean r0 = X.C446010HUe.LIZ(r7, r0)
                    if (r0 == 0) goto Ld6
                Le8:
                    com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusLynxSSRUrlVerifyReason.MATCH
                    X.C1524030peY.LJFF(r6, r0, r4, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1523590pdq.LIZ(X.0ped, X.0pe1, com.bytedance.ies.argus.bean.AspectContext$a):void");
            }
        }, new FallbackWebMainFrameInterceptStrategyProvider(), new WebMainFrameScriptInjectStrategyProvider()});
        return new StrategyCalculateHandler(new InterfaceC1523750pe6() { // from class: X.0pe8
            @Override // X.InterfaceC1523750pe6
            public final List<AbstractC1522550pcA> LIZ() {
                return listListOf;
            }
        });
    }

    public ContainerStrategyEngine(C1523910peM contextProvider) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.LIZ = LIZ();
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 173));
    }
}
