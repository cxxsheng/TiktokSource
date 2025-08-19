package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C098S;
import X.C1289590jYQ;
import X.C1289670jYY;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19893212lj;
import X.C1BGH;
import X.C1DZN;
import X.C215400lZ;
import X.C2261691DXo;
import X.C2263011Db6;
import X.C712250Rq0;
import X.C879430YVe;
import X.InterfaceC1477705jg;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2263071DbC;
import X.InterfaceC2263211DbQ;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailMobExtension;
import com.ss.android.ugc.aweme.profile.tab3.core.FirefoxProfileDetailParam;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FireFoxAwemeClickComponent extends AbsTabComponent implements InterfaceC1477705jg {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 479));

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxAwemeClickComponent";
    }

    @Override // X.InterfaceC1477705jg
    public final void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public final InterfaceC2263071DbC LJIIJ() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY instanceof InterfaceC2263071DbC) {
            return (InterfaceC2263071DbC) interfaceC2262671DaY;
        }
        return null;
    }

    public final String LJIIIZ() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            return interfaceC2262731DaeLJJJJ.LIZJ();
        }
        return null;
    }

    public final boolean LJIIL() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            return interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        return false;
    }

    public final C2263011Db6 xj() {
        C1DZN c1dznJq;
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
            return c1dznJq.xj();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.QV(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v74, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String aid;
        List<Aweme> listKK;
        C19290610Sf c19290610SfLIZ;
        String str2;
        int iLJJJ;
        String strLJIIJ;
        String str3;
        String strLJ;
        String str4;
        String str5;
        String str6;
        Boolean bool;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        String str7 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick label = ");
        sb.append(str7);
        sb.append(", aweme = ");
        String str8 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        PandaLog.LIZLLL("FireFoxAwemeListFrag", StringBuilderCache.release(sb));
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            PandaLog.LIZLLL("FireFoxAwemeListFrag", "onClick isDoubleClick.");
            return;
        }
        Fragment fragment = this.b;
        if (fragment != null && aweme != null) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNeutralToast(fragment.requireContext(), R.string.network_unavailable).show();
                return;
            }
            Hive.INSTANCE.getClass();
            ISearchService iSearchService = (ISearchService) Hive.LIZIZ(ISearchService.class);
            if (iSearchService != null && iSearchService.LJLZ(LIZLLL(), view, aweme, LJIIIZ(), ISearchService.HandleProfileCardClick4aiTab.FIRE_FOX)) {
                ALog.i("click", "PostTabFragment2 searchService.handleProfileCardClick4ai return");
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
            if (interfaceC2262541DaL != null) {
                listKK = interfaceC2262541DaL.kK();
            } else {
                listKK = null;
            }
            int iLJJJ2 = 0;
            if (listKK != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listKK) {
                    if (!TextUtils.isEmpty(((Aweme) obj).getAid())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb2.append(((Aweme) next).getAid());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    i = i2;
                }
            }
            if (LJIIL()) {
                c19290610SfLIZ = C19287610Rb.LIZJ(this.b);
            } else {
                c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            }
            if (LJIIL()) {
                str2 = "personal_homepage";
            } else {
                str2 = "others_homepage";
            }
            FirefoxProfileDetailParam firefoxProfileDetailParam = new FirefoxProfileDetailParam();
            firefoxProfileDetailParam.setAid(aweme.getAid());
            firefoxProfileDetailParam.setIds(sb2.toString());
            firefoxProfileDetailParam.setEventType(str2);
            firefoxProfileDetailParam.setHomePageUserId(LJIIIZ());
            if (C712250Rq0.LIZJ(LIZLLL()) && C215400lZ.LIZ) {
                C2263011Db6 c2263011Db6Xj = xj();
                if (c2263011Db6Xj != null) {
                    strLJIIJ = c2263011Db6Xj.LIZ;
                } else {
                    strLJIIJ = null;
                }
            } else {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                InterfaceC2262671DaY interfaceC2262671DaY = this.d;
                if (interfaceC2262671DaY != null) {
                    iLJJJ = interfaceC2262671DaY.LJJJ();
                } else {
                    iLJJJ = 0;
                }
                c2261691DXo.getClass();
                strLJIIJ = C2261691DXo.LJIIJ(iLJJJ);
            }
            firefoxProfileDetailParam.setTabName(strLJIIJ);
            firefoxProfileDetailParam.setMyProfile(LJIIL());
            if (LJIIL()) {
                str3 = "from_profile_self";
            } else {
                str3 = "from_profile_other";
            }
            firefoxProfileDetailParam.setFrom(str3);
            InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
            if (interfaceC2262671DaY2 != null) {
                iLJJJ2 = interfaceC2262671DaY2.LJJJ();
            }
            firefoxProfileDetailParam.setVideoType(iLJJJ2);
            firefoxProfileDetailParam.setUid(LJIIIZ());
            InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
            if (interfaceC2262671DaY3 != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY3.LJJJJ()) != null) {
                strLJ = interfaceC2262731DaeLJJJJ.LJ();
            } else {
                strLJ = null;
            }
            firefoxProfileDetailParam.setSecUid(strLJ);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                firefoxProfileDetailParam.setEventRefer(str7);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C2263011Db6 c2263011Db6Xj2 = xj();
            if (c2263011Db6Xj2 != null) {
                str4 = c2263011Db6Xj2.LIZIZ;
            } else {
                str4 = null;
            }
            firefoxProfileDetailParam.setPreviousPage(str4);
            firefoxProfileDetailParam.setToUserId(LJIIIZ());
            firefoxProfileDetailParam.setImToUserId(LJIIIZ());
            if (c19290610SfLIZ != null) {
                str5 = c19290610SfLIZ.LJIILIIL;
            } else {
                str5 = null;
            }
            firefoxProfileDetailParam.setFeedsAwemeId(str5);
            if (c19290610SfLIZ != null) {
                str6 = c19290610SfLIZ.LJIL;
            } else {
                str6 = null;
            }
            firefoxProfileDetailParam.setProfileEventMapJson(str6);
            InterfaceC2263071DbC interfaceC2263071DbCLJIIJ = LJIIJ();
            if (interfaceC2263071DbCLJIIJ != null) {
                interfaceC2263071DbCLJIIJ.LIZJ(aweme, firefoxProfileDetailParam);
            }
            InterfaceC2263071DbC interfaceC2263071DbCLJIIJ2 = LJIIJ();
            if (interfaceC2263071DbCLJIIJ2 != null) {
                interfaceC2263071DbCLJIIJ2.LJIILIIL(aweme, firefoxProfileDetailParam);
            }
            Bundle bundle = new Bundle();
            InterfaceC2263071DbC interfaceC2263071DbCLJIIJ3 = LJIIJ();
            if (interfaceC2263071DbCLJIIJ3 != null) {
                interfaceC2263071DbCLJIIJ3.LJ(bundle, aweme);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC2263071DbC interfaceC2263071DbCLJIIJ4 = LJIIJ();
            if (interfaceC2263071DbCLJIIJ4 != null) {
                interfaceC2263071DbCLJIIJ4.LJIIIIZZ(aweme, linkedHashMap);
            }
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DetailFeedManager.LIZJ(fragmentActivityRequireActivity);
            InterfaceC2263071DbC interfaceC2263071DbCLJIIJ5 = LJIIJ();
            if (interfaceC2263071DbCLJIIJ5 != null) {
                interfaceC2263071DbCLJIIJ5.LJIIIZ();
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            if (C098S.LIZIZ(bool)) {
                InterfaceC2263071DbC interfaceC2263071DbCLJIIJ6 = LJIIJ();
                if (interfaceC2263071DbCLJIIJ6 != null) {
                    interfaceC2263071DbCLJIIJ6.LIZLLL(firefoxProfileDetailParam, bundle, linkedHashMap, aweme);
                }
            } else {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context contextRequireContext = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(contextRequireContext);
                detailFeedRouterBuildRoute.feedParam(firefoxProfileDetailParam);
                detailFeedRouterBuildRoute.addDetailPageReporter(str7, firefoxProfileDetailParam.getFrom(), linkedHashMap);
                detailFeedRouterBuildRoute.mobExtension(FireFoxDetailMobExtension.class);
                detailFeedRouterBuildRoute.dataExtension(FireFoxDetailDataExtension.class, this.d);
                detailFeedRouterBuildRoute.listener((IDetailFeedListener) this.e.getValue(), fragment.getViewLifecycleOwner());
                C1BGH.LIZ(detailFeedRouterBuildRoute, aweme, view, new ALambdaS573S0200000_48(this, aweme, 82));
                C1BGH.LIZIZ(detailFeedRouterBuildRoute, aweme, new ALambdaS573S0200000_48(this, aweme, 83));
                detailFeedRouterBuildRoute.withParam(bundle);
                detailFeedRouterBuildRoute.open();
                C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.LIKE_VIDEO.getType());
            }
            C2263011Db6 c2263011Db6Xj3 = xj();
            if (c2263011Db6Xj3 != null) {
                str8 = c2263011Db6Xj3.LIZ;
            }
            C879430YVe.LIZ(aweme, str7, str8);
            if (str7 == null) {
                str7 = "";
            }
            C19893212lj.LJI(str7);
            C1289590jYQ.LJIIIIZZ();
            PandaLog.LIZLLL("FireFoxAwemeListFrag", "onClick jump detail act SUCCESS");
        }
    }
}
