package com.ss.android.ugc.aweme.ad.service;

import X.C1087920eJ9;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.exp.LocalPromotionAnchorTypeListExp;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.locallife.ILocalPromotionService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.EnableForbidLocalAdSettings;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionPrivateMessageAnchorAB;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class LocalPromotionServiceImpl implements ILocalPromotionService {
    public static volatile LocalPromotionServiceImpl LIZIZ;
    public final int[] LIZ = {2, 13010, 13012};

    public static LocalPromotionServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (LocalPromotionServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LocalPromotionServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ILocalPromotionService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalPromotionService.class, false);
        if (serviceFromMap != null) {
            return (ILocalPromotionService) serviceFromMap;
        }
        return LIZJ();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.commercialize.locallife.ILocalPromotionService
    public final boolean LIZ(Aweme aweme) {
        int iIntValue;
        AnchorInfo anchorInfo;
        String uid;
        AnchorInfo anchorInfo2;
        Integer type;
        AnchorInfo anchorInfo3;
        Integer type2;
        int iIntValue2;
        AnchorInfo anchorInfo4;
        String extra;
        Object objCreateFailure;
        AnchorInfo anchorInfo5;
        Integer type3;
        int iIntValue3;
        AnchorInfo anchorInfo6;
        Integer type4;
        if (!AccountProxyService.userService().isLogin()) {
            int[] iArr = LocalPromotionAnchorTypeListExp.LIZ;
            if (aweme != null && (anchorInfo6 = aweme.getAnchorInfo()) != null && (type4 = anchorInfo6.getType()) != null) {
                iIntValue3 = type4.intValue();
            } else {
                iIntValue3 = 0;
            }
            if (ArraysKt___ArraysKt.contains((int[]) LocalPromotionAnchorTypeListExp.LIZIZ.getValue(), iIntValue3) || C1087920eJ9.LIZLLL(aweme)) {
                return true;
            }
        } else {
            if (((Boolean) EnableForbidLocalAdSettings.LIZ.getValue()).booleanValue()) {
                int[] iArr2 = this.LIZ;
                if (aweme != null && (anchorInfo5 = aweme.getAnchorInfo()) != null && (type3 = anchorInfo5.getType()) != null) {
                    iIntValue2 = type3.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (ArraysKt___ArraysKt.contains(iArr2, iIntValue2) && aweme != null && (anchorInfo4 = aweme.getAnchorInfo()) != null && (extra = anchorInfo4.getExtra()) != null) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.se.loc57", "canslocpro11baw", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (new JSONObject(extra).optBoolean("forbid_local_ad")) {
                        return false;
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            }
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && curUser.getLocalAdsUserEntry() == 1) {
                int[] iArr3 = LocalPromotionAnchorTypeListExp.LIZ;
                if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null && (type2 = anchorInfo3.getType()) != null) {
                    iIntValue = type2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (ArraysKt___ArraysKt.contains((int[]) LocalPromotionAnchorTypeListExp.LIZIZ.getValue(), iIntValue) || C1087920eJ9.LIZLLL(aweme)) {
                    return true;
                }
                if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null && (type = anchorInfo2.getType()) != null && type.intValue() == 2 && !C1087920eJ9.LIZIZ(aweme) && curUser.localAdsUserTag && curUser.localAdsUserIdentity == 1) {
                    return false;
                }
                if (C1087920eJ9.LIZJ(aweme) && curUser.localAdsUserTag) {
                    return true;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    Integer type5 = anchorInfo.getType();
                    int type6 = AnchorBusinessType.PRIVATE_MESSAGE_ANCHOR.getTYPE();
                    if (type5 != null && type5.intValue() == type6 && ((Boolean) LocalPromotionPrivateMessageAnchorAB.LIZ.getValue()).booleanValue()) {
                        User curUser2 = AccountProxyService.userService().getCurUser();
                        String authorUid = null;
                        if (curUser2 != null) {
                            uid = curUser2.getUid();
                        } else {
                            uid = null;
                        }
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        }
                        if (TextUtils.equals(uid, authorUid) && curUser2.canShowLocalRecLogo()) {
                            return true;
                        }
                    }
                }
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
            }
        }
        return false;
    }
}
