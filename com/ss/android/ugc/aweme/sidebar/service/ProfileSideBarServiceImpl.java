package com.ss.android.ugc.aweme.sidebar.service;

import X.C0WZY;
import X.C0WZZ;
import X.C0XOZ;
import X.C0XPT;
import X.C0XSJ;
import X.C849860XFl;
import X.InterfaceC828980WXd;
import X.InterfaceC853020XRp;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ProfileSideBarServiceImpl implements IProfileSideBarService {
    public static volatile ProfileSideBarServiceImpl LIZJ;
    public LifecycleOwner LIZ;
    public int LIZIZ = -1;

    public static ProfileSideBarServiceImpl LJII() {
        if (LIZJ == null) {
            synchronized (ProfileSideBarServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ProfileSideBarServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final InterfaceC853020XRp<JSONObject> LIZJ() {
        return new InterfaceC853020XRp<JSONObject>() { // from class: X.0XOy
            /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LIZIZ(java.lang.String r11, org.json.JSONObject r12) {
                /*
                    Method dump skipped, instructions count: 273
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C852330XOy.LIZIZ(java.lang.String, org.json.JSONObject):boolean");
            }

            @Override // X.InterfaceC853020XRp
            public final void LIZ(JSONObject jSONObject, boolean z) {
                Object objCreateFailure;
                String strOptString;
                C0XP7 c0xp7;
                C852340XOz c852340XOz;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                JSONObject data = jSONObject;
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    strOptString = data.optString("data_hash");
                    c0xp7 = C0XP7.LIZIZ;
                    StringBuilder sb = new StringBuilder("newHash: ");
                    sb.append(strOptString);
                    sb.append(", current use hash: ");
                    c852340XOz = C852340XOz.LIZ;
                    sb.append(C852340XOz.LJFF());
                    c0xp7.LIZJ("ProfileSideBarResponseProcessor", sb.toString());
                    Intrinsics.checkNotNull(strOptString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.ne.pro233", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (strOptString.length() > 0 && !Intrinsics.areEqual(strOptString, "0") && !Intrinsics.areEqual(strOptString, C852340XOz.LJFF())) {
                    boolean zLIZIZ = LIZIZ("modules", data);
                    if (!LIZIZ("bottom_modules", data)) {
                        data.remove("bottom_modules");
                    }
                    if (zLIZIZ && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data)) != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
                        C852340XOz.LJII(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        C852340XOz.LIZLLL().storeString(C852340XOz.LIZJ(C852340XOz.LJI()), strOptString);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("saveSideBarHash, ");
                        sb2.append(C852340XOz.LIZJ(C852340XOz.LJI()));
                        sb2.append(", hash:");
                        sb2.append(strOptString);
                        c0xp7.LIZJ("ProfileSideBarLocalDataManager", StringBuilderCache.release(sb2));
                        c0xp7.LIZJ("ProfileSideBarLocalDataManager", "sideBarDataHotSwitch");
                        C852340XOz.LJ = false;
                        C852340XOz.LIZLLL = null;
                        C852340XOz.LIZJ = null;
                        Pair<C0XP2, C0XP2> pairLIZIZ = c852340XOz.LIZIZ();
                        if (pairLIZIZ != null) {
                            EventBusWrapper.postSticky(new C778210UXw(pairLIZIZ));
                        }
                        HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJII(z);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C0XP7.LIZIZ.LIZIZ("ProfileSideBarResponseProcessor", "process failed", thM1869exceptionOrNullimpl);
                            HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJ(thM1869exceptionOrNullimpl, z);
                            return;
                        }
                        return;
                    }
                    c0xp7.LIZJ("ProfileSideBarResponseProcessor", "no sidebar data after filter");
                    HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LIZLLL(z);
                    return;
                }
                c0xp7.LIZJ("ProfileSideBarResponseProcessor", "data_hash is empty/is 0/not change, do nothing");
                if (strOptString.length() == 0) {
                    HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJIIIZ(z);
                } else {
                    HomeSideBarServiceProxy.INSTANCE.getSideBarBridge().LJII(z);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final Map<String, Class<? extends BaseSideBarCellComponent>> LIZ() {
        RenamedArrayMap<String, Class<? extends BaseSideBarCellComponent>> renamedArrayMap = C0XSJ.LIZ;
        return C0XSJ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final C0XOZ getSideBarBridge() {
        return HomeSideBarServiceProxy.INSTANCE.getSideBarBridge();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void resetWidth() {
        this.LIZIZ = LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final int LJ() {
        if (this.LIZIZ < 0) {
            this.LIZIZ = LJIIIIZZ();
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final Class<? extends CommonPageFragment> getSideBarFragmentClazz() {
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            return C0XPT.class;
        }
        return ProfileSideBarFragment.class;
    }

    public static int LJIIIIZZ() {
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            return ((Number) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS318S0000000_20.get$arr$(636), AFLambdaS318S0000000_20.get$arr$(637))).intValue();
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int screenWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
        int screenHeight = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        int iMin = Math.min(screenHeight, screenWidth);
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            iMin = Math.min(Math.max(screenHeight, screenWidth) / 2, iMin);
        }
        if (iMin <= 0) {
            return 250;
        }
        float f = iMin;
        if (UIUtils.dip2Px(appContextManager.getApplicationContext(), 250) / f >= 0.5f) {
            return 250;
        }
        return UIUtils.px2dip(appContextManager.getApplicationContext(), f * 0.666f);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final <T> InterfaceC828980WXd<T> LIZLLL(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return new C0WZY(sContext, null, 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final <T> InterfaceC828980WXd<T> LJI(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return new C0WZZ(sContext);
    }

    @Override // com.ss.android.ugc.aweme.profile.sidebar.service.IProfileSideBarService
    public final void LJFF(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(lifecycleOwner, this.LIZ)) {
            this.LIZ = null;
        }
    }
}
