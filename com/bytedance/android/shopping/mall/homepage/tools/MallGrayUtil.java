package com.bytedance.android.shopping.mall.homepage.tools;

import X.C583820MoL;
import X.C589380MxJ;
import X.C591350N1e;
import android.view.View;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.BGFilterUtil;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.BackgroundWrapper;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.HomepageExtra;
import com.bytedance.android.shopping.api.mall.model.PendantWrapper;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallGrayUtil {
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MallGrayUtil$refreshGray$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.MallGrayUtil$refreshGray$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            IHybridHostABService hostAB;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null) {
                return Boolean.valueOf(hostAB.LIZ());
            }
            return null;
        }
    });
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    static {
        new Object() { // from class: X.0MoM
        };
    }

    public static boolean LIZLLL(Boolean bool) {
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    public final void LJ(C583820MoL c583820MoL) {
        if (this.LJFF) {
            View view = c583820MoL.LJFF;
            if (view != null) {
                BGFilterUtil.INSTANCE.getClass();
                BGFilterUtil.LIZ(view);
            }
            View view2 = c583820MoL.LJ;
            if (view2 != null) {
                BGFilterUtil.INSTANCE.getClass();
                BGFilterUtil.LIZ(view2);
            }
            this.LJFF = false;
        }
    }

    public final void LJFF(C583820MoL c583820MoL) {
        View view;
        if (this.LIZLLL && (view = c583820MoL.LIZLLL) != null) {
            BGFilterUtil.INSTANCE.getClass();
            BGFilterUtil.LIZ(view);
            this.LIZLLL = false;
        }
    }

    public final void LJI(C583820MoL c583820MoL) {
        View view;
        if (this.LIZJ && (view = c583820MoL.LIZIZ) != null) {
            BGFilterUtil.INSTANCE.getClass();
            BGFilterUtil.LIZ(view);
            this.LIZJ = false;
        }
    }

    public final void LJII(C583820MoL c583820MoL) {
        View view;
        if (this.LJ && (view = c583820MoL.LIZJ) != null) {
            BGFilterUtil.INSTANCE.getClass();
            BGFilterUtil.LIZ(view);
            this.LJ = false;
        }
    }

    public final boolean LIZIZ(HomePageDTO homePageDTO, C583820MoL c583820MoL) {
        Boolean grayEnable;
        HomePageBffDTO bff;
        HomepageExtra extra;
        HomepageExtra extra2;
        HomePageBffDTO bff2 = homePageDTO.getBff();
        if (bff2 != null && (extra2 = bff2.getExtra()) != null) {
            grayEnable = extra2.getGrayEnable();
        } else {
            grayEnable = null;
        }
        if (LIZLLL(grayEnable) && this.LIZ) {
            BGFilterUtil bGFilterUtil = BGFilterUtil.INSTANCE;
            View view = c583820MoL.LIZ;
            bGFilterUtil.getClass();
            BGFilterUtil.LIZ(view);
            this.LIZ = false;
            return false;
        }
        if (this.LIZ || (bff = homePageDTO.getBff()) == null || (extra = bff.getExtra()) == null || !Intrinsics.areEqual(extra.getGrayEnable(), Boolean.TRUE)) {
            return false;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "mall gray, use global gray");
        BGFilterUtil.INSTANCE.setupOneKeyGrey(c583820MoL.LIZ);
        this.LIZ = true;
        return true;
    }

    public final void LIZ(HomePageDTO homePageDTO, C583820MoL c583820MoL) {
        String extra;
        SingleCardData topBar;
        String extra2;
        ECNAMallCardExtra eCNAMallCardExtra;
        SingleCardData topBar2;
        String extra3;
        BackgroundWrapper background;
        String extra4;
        ECNAMallCardExtra eCNAMallCardExtra2;
        BackgroundWrapper background2;
        String extra5;
        PendantWrapper pendantWrapper;
        String extra6;
        ECNAMallCardExtra eCNAMallCardExtra3;
        PendantWrapper pendantWrapper2;
        String extra7;
        SingleCardData popup;
        String extra8;
        SingleCardData popup2;
        HomePageBffDTO bff = homePageDTO.getBff();
        Object objCreateFailure = null;
        if (bff != null && (popup2 = bff.getPopup()) != null) {
            extra = popup2.getExtra();
        } else {
            extra = null;
        }
        if ((extra == null || extra.length() == 0) && this.LIZJ) {
            LJI(c583820MoL);
        } else {
            HomePageBffDTO bff2 = homePageDTO.getBff();
            if (bff2 != null && (popup = bff2.getPopup()) != null && (extra8 = popup.getExtra()) != null) {
                try {
                    ECNAMallCardExtra eCNAMallCardExtra4 = (ECNAMallCardExtra) C591350N1e.LIZIZ(extra8, ECNAMallCardExtra.class);
                    if (eCNAMallCardExtra4 != null) {
                        if (Intrinsics.areEqual(eCNAMallCardExtra4.getGrayEnable(), Boolean.TRUE)) {
                            View view = c583820MoL.LIZIZ;
                            if (view != null) {
                                BGFilterUtil.INSTANCE.setupOneKeyGrey(view);
                                this.LIZJ = true;
                                objCreateFailure = Unit.INSTANCE;
                            }
                        } else {
                            LJI(c583820MoL);
                            objCreateFailure = Unit.INSTANCE;
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.mal59", "gra2pop", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        HomePageBffDTO bff3 = homePageDTO.getBff();
        if ((bff3 == null || (pendantWrapper2 = bff3.getPendantWrapper()) == null || (extra7 = pendantWrapper2.getExtra()) == null || extra7.length() == 0) && this.LIZLLL) {
            LJFF(c583820MoL);
        } else {
            HomePageBffDTO bff4 = homePageDTO.getBff();
            if (bff4 != null && (pendantWrapper = bff4.getPendantWrapper()) != null && (extra6 = pendantWrapper.getExtra()) != null && (eCNAMallCardExtra3 = (ECNAMallCardExtra) C591350N1e.LIZIZ(extra6, ECNAMallCardExtra.class)) != null) {
                if (Intrinsics.areEqual(eCNAMallCardExtra3.getGrayEnable(), Boolean.TRUE)) {
                    View view2 = c583820MoL.LIZLLL;
                    if (view2 != null) {
                        BGFilterUtil.INSTANCE.setupOneKeyGrey(view2);
                        this.LIZLLL = true;
                    }
                } else {
                    LJFF(c583820MoL);
                }
            }
        }
        HomePageBffDTO bff5 = homePageDTO.getBff();
        if ((bff5 == null || (background2 = bff5.getBackground()) == null || (extra5 = background2.getExtra()) == null || extra5.length() == 0) && this.LJFF) {
            LJ(c583820MoL);
        } else {
            HomePageBffDTO bff6 = homePageDTO.getBff();
            if (bff6 != null && (background = bff6.getBackground()) != null && (extra4 = background.getExtra()) != null && (eCNAMallCardExtra2 = (ECNAMallCardExtra) C591350N1e.LIZIZ(extra4, ECNAMallCardExtra.class)) != null) {
                if (Intrinsics.areEqual(eCNAMallCardExtra2.getGrayEnable(), Boolean.TRUE)) {
                    View view3 = c583820MoL.LJFF;
                    if (view3 != null) {
                        BGFilterUtil.INSTANCE.setupOneKeyGrey(view3);
                    }
                    View view4 = c583820MoL.LJ;
                    if (view4 != null) {
                        BGFilterUtil.INSTANCE.setupOneKeyGrey(view4);
                    }
                    this.LJFF = true;
                } else {
                    LJ(c583820MoL);
                }
            }
        }
        HomePageBffDTO bff7 = homePageDTO.getBff();
        if ((bff7 == null || (topBar2 = bff7.getTopBar()) == null || (extra3 = topBar2.getExtra()) == null || extra3.length() == 0) && this.LJ) {
            LJII(c583820MoL);
            return;
        }
        HomePageBffDTO bff8 = homePageDTO.getBff();
        if (bff8 == null || (topBar = bff8.getTopBar()) == null || (extra2 = topBar.getExtra()) == null || (eCNAMallCardExtra = (ECNAMallCardExtra) C591350N1e.LIZIZ(extra2, ECNAMallCardExtra.class)) == null) {
            return;
        }
        if (Intrinsics.areEqual(eCNAMallCardExtra.getGrayEnable(), Boolean.TRUE)) {
            View view5 = c583820MoL.LIZJ;
            if (view5 == null) {
                return;
            }
            BGFilterUtil.INSTANCE.setupOneKeyGrey(view5);
            this.LJ = true;
            return;
        }
        LJII(c583820MoL);
    }

    public final void LIZJ(HomePageDTO homePage, boolean z, C583820MoL grayView) {
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(grayView, "grayView");
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start mall gray, is refresh: ");
        sb.append(z);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        if (!z) {
            if (LIZIZ(homePage, grayView)) {
                return;
            }
            LIZ(homePage, grayView);
            return;
        }
        if (LIZLLL((Boolean) this.LIZIZ.getValue())) {
            if (this.LIZ && LIZLLL((Boolean) this.LIZIZ.getValue())) {
                ECMallLogUtil.LIZLLL(c589380MxJ, "mall gray recover, use global gray");
                BGFilterUtil bGFilterUtil = BGFilterUtil.INSTANCE;
                View view = grayView.LIZ;
                bGFilterUtil.getClass();
                BGFilterUtil.LIZ(view);
                this.LIZ = false;
                return;
            }
            LJ(grayView);
            LJI(grayView);
            LJFF(grayView);
            LJII(grayView);
            return;
        }
        if (LIZIZ(homePage, grayView)) {
            return;
        }
        LIZ(homePage, grayView);
    }
}
