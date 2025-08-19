package com.ss.android.ugc.aweme.im.abtest;

import X.C1866210yYS;
import X.C1866220yYT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_new_title_bar_refactor_exp")
/* loaded from: classes31.dex */
public final class IMNewTitleBarRefactorExp {

    @Group(isDefault = true, value = "线上")
    public static final C1866210yYS LIZ = new C1866210yYS(Boolean.FALSE, Boolean.FALSE);
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.TRUE;
        new C1866210yYS(bool, bool);
        new C1866210yYS(bool, Boolean.FALSE);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(289));
    }

    public static boolean LIZ() {
        IImUtilService utilService;
        if (!IMFullyReleaseSlideBarEntranceSetting.LIZ()) {
            Lazy lazy = IMFullyReleaseSlideBarEntranceSetting.LIZIZ;
            Boolean boolLIZ = ((C1866220yYT) lazy.getValue()).LIZ();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolLIZ, bool)) {
                return false;
            }
            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (utilService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getUtilService()) != null && !utilService.LJII()) {
                if (Intrinsics.areEqual(((C1866220yYT) lazy.getValue()).LIZIZ(), bool)) {
                    return IMNewTitleBarRefactorExp2.LIZIZ(true);
                }
                return true;
            }
            return IMNewTitleBarRefactorExp2.LIZIZ(false);
        }
        Boolean boolLIZIZ = ((C1866210yYS) LIZIZ.getValue()).LIZIZ();
        if (boolLIZIZ == null) {
            return false;
        }
        return boolLIZIZ.booleanValue();
    }

    public static boolean LIZIZ() {
        IImUtilService utilService;
        if (!IMFullyReleaseSlideBarEntranceSetting.LIZ()) {
            Lazy lazy = IMFullyReleaseSlideBarEntranceSetting.LIZIZ;
            Boolean boolLIZ = ((C1866220yYT) lazy.getValue()).LIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZ, bool)) {
                IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (utilService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getUtilService()) != null && !utilService.LJII()) {
                    if (!Intrinsics.areEqual(((C1866220yYT) lazy.getValue()).LIZIZ(), bool)) {
                        return true;
                    }
                    return IMNewTitleBarRefactorExp2.LIZ(true);
                }
                return IMNewTitleBarRefactorExp2.LIZ(false);
            }
            return false;
        }
        Boolean boolLIZ2 = ((C1866210yYS) LIZIZ.getValue()).LIZ();
        if (boolLIZ2 != null && boolLIZ2.booleanValue() && PlatformAbility.LIZIZ.getAwemeMain().Z0()) {
            return true;
        }
        return false;
    }
}
