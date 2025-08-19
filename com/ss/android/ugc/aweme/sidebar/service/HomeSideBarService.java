package com.ss.android.ugc.aweme.sidebar.service;

import X.C0XD4;
import X.C0XE7;
import X.C0XF5;
import X.C0XFF;
import X.C0XFM;
import X.C0XJ5;
import X.C0XJ6;
import X.C0XOZ;
import X.C0XPU;
import X.C0XT3;
import X.C0XTA;
import X.C0XUX;
import X.C0XUZ;
import X.C1BQX;
import X.C788130Up6;
import X.C829580WZl;
import X.C829610WZo;
import X.C829620WZp;
import X.C829630WZq;
import X.C829640WZr;
import X.C829650WZs;
import X.C829670WZu;
import X.C849860XFl;
import X.C849930XFs;
import X.C852210XOm;
import X.C852220XOn;
import X.C852290XOu;
import X.C852320XOx;
import X.C852470XPm;
import X.C858740Xfh;
import X.C858760Xfj;
import X.InterfaceC454260Hkr;
import X.InterfaceC788260UpJ;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC849650XEq;
import X.InterfaceC849980XFx;
import X.InterfaceC852100XOb;
import X.InterfaceC852160XOh;
import X.InterfaceC852170XOi;
import X.InterfaceC852270XOs;
import X.InterfaceC853680XUd;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.HomeSideBarEntranceBadgeBlackListExp;
import com.ss.android.ugc.aweme.experiment.SideBarPreFetchExp;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.tab.net.HomeTabDataApi;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.IHomeSideBarService;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.combine.HomeProfileSideBarCombineExp;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarFragmentV2New;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.data.SideBarDynamicDataManager;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarEnableSetting;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarLeftTabScrollAllScreen;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarPageWidthSetting;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarScrollHotAreaExper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.setting.NotificationSideBarScrollHotAreaExp;
import com.ss.android.ugc.aweme.sidebar.slo.SideBarDataVerifyResult;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.xtab.XTabProcessScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S1100000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class HomeSideBarService implements IHomeSideBarService {
    public static volatile HomeSideBarService LJII;
    public boolean LIZ;
    public Boolean LJFF;
    public final List<InterfaceC852160XOh<InterfaceC829820Wa9>> LIZIZ = new ArrayList();
    public boolean LIZJ = true;
    public String LIZLLL = "";
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 790));
    public int LJI = -1;

    public static HomeSideBarService LIZIZ() {
        if (LJII == null) {
            synchronized (HomeSideBarService.class) {
                if (LJII == null) {
                    LJII = new HomeSideBarService();
                }
            }
        }
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final int getSideBarCellPlaceHolderRes(boolean z) {
        return z ? R.drawable.__res_0x7f082728 : R.drawable.__res_0x7f0828d2;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final int getSideBarDefaultIconResIds(boolean z) {
        return z ? R.drawable.__res_0x7f0824a4 : R.drawable.__res_0x7f0824a5;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final String getSideBarPageName() {
        return "page_side_bar";
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final int getSideBarRoundPlaceHolderRes(boolean z) {
        return z ? R.drawable.__res_0x7f0830fa : R.drawable.__res_0x7f0830fb;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void onSideBarPageDestroy() {
        this.LJFF = null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final InterfaceC788260UpJ<JSONObject> apiResponseProcessor() {
        return new InterfaceC788260UpJ<JSONObject>() { // from class: X.0XOw
            public static List LJI(JSONArray jSONArray) throws JSONException {
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (jSONArray.get(i) instanceof String) {
                        Object obj = jSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0164  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x011a A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C0XP1 LIZIZ(org.json.JSONObject r15) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 459
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C852310XOw.LIZIZ(org.json.JSONObject):X.0XP1");
            }

            public static void LJFF(XTabProcessScene xTabProcessScene, boolean z) throws JSONException {
                if (xTabProcessScene != XTabProcessScene.COMBINE_REQUEST) {
                    C0XPA.LIZLLL.LJIIIIZZ(null, z);
                } else {
                    C0XP9.LIZLLL.LJIIIIZZ(null, z);
                }
            }

            public static void LIZLLL(C0XPC c0xpc, long j) {
                ArrayList arrayList = new ArrayList();
                C0XQ8 c0xq8LJ = c0xpc.LJ();
                if (c0xq8LJ != null) {
                    arrayList.add(c0xq8LJ);
                }
                List<C0XQ8> listLJFF = c0xpc.LJFF();
                if (listLJFF != null) {
                    arrayList.addAll(listLJFF);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0XQ8 c0xq8 = (C0XQ8) it.next();
                    InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
                    if (interfaceC852610XQaLIZLLL != null) {
                        String strLIZIZ = c0xq8.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        interfaceC852610XQaLIZLLL.LJFF(20001, j, strLIZIZ);
                    }
                }
            }

            public static void LIZJ(C0XPC c0xpc, long j) {
                InterfaceC852610XQa interfaceC852610XQaLIZLLL;
                List<C849850XFk> listLJI = c0xpc.LJI();
                if (listLJI != null) {
                    Iterator<T> it = listLJI.iterator();
                    while (it.hasNext()) {
                        List<C0XHP> listLIZJ = ((C849850XFk) it.next()).LIZJ();
                        if (listLIZJ != null) {
                            for (C0XHP c0xhp : listLIZJ) {
                                if (Intrinsics.areEqual(c0xhp.LIZJ(), "common_lynx") && (interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage")) != null) {
                                    String strLIZIZ = c0xhp.LIZIZ();
                                    if (strLIZIZ == null) {
                                        strLIZIZ = "";
                                    }
                                    interfaceC852610XQaLIZLLL.LJFF(20000, j, strLIZIZ);
                                }
                            }
                        }
                    }
                }
            }

            public static void LJII(C0XPC c0xpc, String str) {
                Object objCreateFailure;
                long jOptLong = 0;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jOptLong = new JSONObject(str).optLong("time", 0L);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.dat.sid1", "usymsd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSyncMsgData, server response time:");
                sb.append(jOptLong);
                c1bqx.LIZLLL("SideBarResponseProcessor", StringBuilderCache.release(sb));
                try {
                    LIZLLL(c0xpc, jOptLong);
                    LIZJ(c0xpc, jOptLong);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.si.dat.sid1", "usymsd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1BQX.LIZIZ.LIZIZ("SideBarResponseProcessor", "updateSyncMsgData failed", thM1869exceptionOrNullimpl);
                }
            }

            public static void LJIIIIZZ(String str, String str2) {
                boolean z;
                Object objCreateFailure;
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Object objFromJson = null;
                if (z) {
                    try {
                        objFromJson = GsonProvider.CC.get().getGson().fromJson(str, C0XPC.class);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.dat.sid1", "usymsd", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1BQX.LIZIZ.LIZIZ("SideBarResponseProcessor", "updateSyncMsgState, str error", thM1869exceptionOrNullimpl);
                    }
                }
                C0XPC c0xpc = (C0XPC) objFromJson;
                if (c0xpc != null) {
                    LJII(c0xpc, str2);
                }
            }

            public static void LJ(XTabProcessScene xTabProcessScene, int i, String str, boolean z) throws JSONException {
                if (xTabProcessScene != XTabProcessScene.COMBINE_REQUEST) {
                    C0XPA.LIZLLL.LJFF(i, str, null, z);
                } else {
                    C0XP9.LIZLLL.LJFF(i, str, null, z);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:52:0x015d A[Catch: Exception -> 0x036c, TryCatch #2 {Exception -> 0x036c, blocks: (B:7:0x003b, B:10:0x0052, B:12:0x0074, B:26:0x00cc, B:28:0x00fc, B:30:0x0102, B:121:0x0346, B:33:0x010a, B:35:0x0110, B:36:0x0121, B:38:0x0127, B:39:0x012a, B:40:0x0130, B:42:0x0136, B:44:0x0142, B:46:0x014a, B:48:0x0150, B:50:0x0157, B:52:0x015d, B:53:0x017e, B:22:0x00bc, B:24:0x00c2), top: B:140:0x003b }] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0188  */
            /* JADX WARN: Type inference failed for: r0v79, types: [T, java.lang.Boolean] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.InterfaceC788260UpJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.json.JSONObject r21, com.ss.android.ugc.aweme.xtab.XTabProcessScene r22, java.lang.String r23, boolean r24) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 957
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C852310XOw.LIZ(java.lang.Object, com.ss.android.ugc.aweme.xtab.XTabProcessScene, java.lang.String, boolean):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final InterfaceC849980XFx getLargeModeManager() {
        return C849930XFs.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final C0XOZ getSideBarBridge() {
        return new C0XOZ() { // from class: X.0XJ3
            @Override // X.C0XP5
            public final void LJII(boolean z) throws JSONException {
                C0XJ4.LIZLLL.LJIIIIZZ(null, z);
            }

            @Override // X.C0XOY
            public final void LIZ(String showPage) {
                Intrinsics.checkNotNullParameter(showPage, "showPage");
                C0XJ6 c0xj6 = C0XJ6.LIZ;
                C0XJ6.LJ(showPage);
            }

            @Override // X.C0XOY
            public final void LIZIZ(String showPage) {
                Intrinsics.checkNotNullParameter(showPage, "showPage");
                C0XJ6 c0xj6 = C0XJ6.LIZ;
                C0XJ6.LJII(showPage);
            }

            @Override // X.C0XOY
            public final void LIZJ(String showPage) {
                Intrinsics.checkNotNullParameter(showPage, "showPage");
                C0XJ6 c0xj6 = C0XJ6.LIZ;
                C0XJ6.LJI(showPage);
            }

            @Override // X.InterfaceC852150XOg
            public final Class<? extends BaseSideBarCellComponent> LJFF(String businessType) {
                Intrinsics.checkNotNullParameter(businessType, "businessType");
                return C852230XOo.LIZ(businessType);
            }

            @Override // X.C0XOY
            public final void LJI(Function1<? super Boolean, Unit> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                C0XJ6 c0xj6 = C0XJ6.LIZ;
                ((ArrayList) C0XJ6.LJ).remove(observer);
            }

            @Override // X.InterfaceC852150XOg
            public final boolean LJIIIIZZ(String businessType) {
                Intrinsics.checkNotNullParameter(businessType, "businessType");
                return C852230XOo.LIZIZ(businessType);
            }

            @Override // X.C0XP5
            public final void LIZLLL(boolean z) throws JSONException {
                C0XJ4 c0xj4 = C0XJ4.LIZLLL;
                SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.DATA_IS_NULL_AFTER_FILTER;
                c0xj4.LJFF(sideBarDataVerifyResult.getCode(), sideBarDataVerifyResult.getMessage(), null, z);
            }

            @Override // X.C0XP5
            public final void LJIIIZ(boolean z) throws JSONException {
                C0XJ4 c0xj4 = C0XJ4.LIZLLL;
                SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.NO_HASH;
                c0xj4.LJFF(sideBarDataVerifyResult.getCode(), sideBarDataVerifyResult.getMessage(), null, z);
            }

            @Override // X.C0XOY
            public final void LJIIJJI(Function1<? super Boolean, Unit> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                C0XJ6 c0xj6 = C0XJ6.LIZ;
                ((ArrayList) C0XJ6.LJ).add(observer);
                ThreadUtils.runOnUiThread(new RunnableC829220WYb(observer));
            }

            @Override // X.C0XP5
            public final void LJ(Throwable t2, boolean z) throws JSONException {
                Intrinsics.checkNotNullParameter(t2, "t");
                C0XJ4 c0xj4 = C0XJ4.LIZLLL;
                String message = t2.getMessage();
                if (message == null) {
                    message = "";
                }
                c0xj4.LJIIL(-11001, message, null, z);
            }

            @Override // X.InterfaceC831210WcO
            public final void LJIIJ(int i, String bizId, String routeType, String extraInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(bizId, "bizId");
                Intrinsics.checkNotNullParameter(routeType, "routeType");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                SideBarMonitorHelper.LJ(i, bizId, routeType, extraInfo);
            }

            @Override // X.InterfaceC849840XFj
            public final ViewGroup LJIIL(Context context, ViewGroup rootContainer, int i, boolean z, C849850XFk module, LiteComponentManager<BaseSideBarCellComponent> componentManager, C0XGF c0xgf) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(componentManager, "componentManager");
                return C849830XFi.LIZ.LJIIL(context, rootContainer, i, z, module, componentManager, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final InterfaceC454260Hkr getSideBarSettingManager() {
        return C0XJ6.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean isColdStart() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean isSideBarAbilityEnable() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final String getMiniAppEnterFrom() {
        return SideBarMobHelper.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void resetWidth() {
        this.LJI = LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean useNewStyle() {
        return HomeSideBarUiStyle.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean canSwipeInLeftTabFullScreen() {
        Lazy lazy = HomeSideBarLeftTabScrollAllScreen.LIZ;
        return ((Boolean) HomeSideBarLeftTabScrollAllScreen.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean enable() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final Class<? extends CommonPageFragment> getSideBarFragmentClazz() {
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            return HomeSideBarFragmentV2New.class;
        }
        return HomeSideBarFragmentV2.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void initSideBarRepo() {
        C852320XOx.LJ();
        C852320XOx.LJII();
        C1BQX.LIZIZ.LIZLLL("SideBarLocalDataManager", "init keva repo");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean isHomeProfileSideBarExpOpen() {
        return ((Boolean) HomeProfileSideBarCombineExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean isSideBarPreFetchExpOpen() {
        return ((Boolean) SideBarPreFetchExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final int pageWidth() {
        if (this.LJI < 0) {
            this.LJI = LIZJ();
        }
        return this.LJI;
    }

    public static IHomeSideBarService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeSideBarService.class, false);
        if (serviceFromMap != null) {
            return (IHomeSideBarService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean enableLeftSideBar() {
        if (enable() && C852470XPm.LIZIZ.enableLeftSideBar()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final C0XT3 getGlobalSideBarEntranceAbility() {
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (C0XT3) C788130Up6.LJFF(C0XT3.class, mainActivityLifecycleOwner);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final List<String> getLoadedBusinessIds() {
        FragmentActivity fragmentActivity;
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
            return ((HomeSideBarContainerViewModel) ViewModelProviders.of(fragmentActivity).get(HomeSideBarContainerViewModel.class)).fl1();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final long getServerTime() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            return SpecActUtilImpl.LIZIZ().getServerTime();
        }
        return serverTime;
    }

    public static int LIZJ() {
        Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iPx2dp = UnitUtils.px2dp(FeedDescExternalKt.LJFF(UIUtils.getScreenWidth(mainActivity) * 0.8f));
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeSideBarService, screenWidthDp = ");
        sb.append(iPx2dp);
        c1bqx.LIZLLL("PageWidth", StringBuilderCache.release(sb));
        if (iPx2dp > 0 && iPx2dp < ((Number) HomeSideBarPageWidthSetting.LIZ.getValue()).intValue()) {
            return iPx2dp;
        }
        return ((Number) HomeSideBarPageWidthSetting.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean isLeftSideBarPageInMain() {
        LifecycleOwner mainActivityLifecycleOwner;
        C858760Xfj adapter;
        List<C858740Xfh> list;
        if (this.LJFF == null && (mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner()) != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
            Boolean boolValueOf = null;
            if (iScrollSwitchAbility != null && (adapter = iScrollSwitchAbility.getAdapter()) != null && (list = adapter.c) != null && list.size() > 0) {
                if (adapter != null) {
                    boolValueOf = Boolean.valueOf(adapter.LJJIJIIJIL("page_side_bar"));
                }
                this.LJFF = boolValueOf;
            }
        }
        Boolean bool = this.LJFF;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean sideBarEnableByAppEnv() {
        Lazy lazy = HomeSideBarEnableSetting.LIZ;
        if (!((Boolean) HomeSideBarEnableSetting.LIZ.getValue()).booleanValue()) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarService", "sideBarEnableByAppEnv, by setting disable");
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarService", "sideBarEnableByAppEnv, by guest mode");
            return false;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarService", "sideBarEnableByAppEnv, by teen mode");
            return false;
        }
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() || C852220XOn.LIZIZ.LIZ()) {
            return true;
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarService", "sideBarEnableByAppEnv, by pad setting disable");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void setIsColdStart(boolean z) {
        this.LIZJ = z;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void addSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final <T> InterfaceC849650XEq<T> createCardModuleView(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        return C0XE7.LIZ(sContext);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean disableEntranceBadgeShow(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return HomeSideBarEntranceBadgeBlackListExp.LIZ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final C0XF5 getSideBarEntranceAbility(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        return EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void removeSideBarAbilityEnableListener(InterfaceC852160XOh<InterfaceC829820Wa9> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final C0XFM getSideBarInnerDotHandler(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        Object obj = ViewModelProviders.of(fragmentActivity).get((Class<Object>) HomeSideBarContainerViewModel.class);
        if (!(obj instanceof C0XFM)) {
            return null;
        }
        return (C0XFM) obj;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final InterfaceC853680XUd getSideBarOuterDotDataManager(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        Object obj = ViewModelProviders.of(fragmentActivity).get((Class<Object>) HomeSideBarContainerViewModel.class);
        if (!(obj instanceof InterfaceC853680XUd)) {
            return null;
        }
        return (InterfaceC853680XUd) obj;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean findBusinessIdsFromCacheData(List<String> businessIds) {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<String> listLIZIZ = C852320XOx.LIZ.LIZIZ();
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findBusinessIdsFromCacheData, query ids:");
        sb.append(businessIds);
        sb.append(", cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c1bqx.LIZLLL("HomeSideBarService", StringBuilderCache.release(sb));
        return listLIZIZ.containsAll(businessIds);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final C0XPU getSideBarLogic(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC852170XOi interfaceC852170XOi = (InterfaceC852170XOi) C788130Up6.LJFF(InterfaceC852170XOi.class, mainActivityLifecycleOwner);
            if (interfaceC852170XOi != null) {
                return interfaceC852170XOi.ul(from);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final String getDynamicDataByBizId(String businessId) {
        boolean z;
        String curUserId;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Lazy lazy = SideBarDynamicDataManager.LIZ;
        if (businessId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Keva keva = (Keva) SideBarDynamicDataManager.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            sb.append(curUserId);
            sb.append('_');
            sb.append(businessId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final Pair<Boolean, String> isSupportSideBarEntranceWithReason(String tabId) {
        FragmentActivity fragmentActivity;
        boolean zLl1;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!isLeftSideBarPageInMain() && !Intrinsics.areEqual(C852470XPm.LIZIZ.LIZ(), "homepage_profile")) {
            return new Pair<>(Boolean.FALSE, this.LIZLLL);
        }
        if (Intrinsics.areEqual(tabId, C852470XPm.LIZIZ.LIZ())) {
            return new Pair<>(Boolean.TRUE, "");
        }
        if (Intrinsics.areEqual(tabId, "homepage_familiar")) {
            return new Pair<>(Boolean.FALSE, "not support familiar");
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        C0XF5 homeSideBarEntranceAbility = ezHomePage.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null) {
            zLl1 = homeSideBarEntranceAbility.LJIIJ(tabId);
        } else {
            LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
            if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
                zLl1 = ((HomeSideBarContainerViewModel) ViewModelProviders.of(fragmentActivity).get(HomeSideBarContainerViewModel.class)).ll1(tabId);
            }
            return new Pair<>(Boolean.FALSE, "not_support_page");
        }
        if (zLl1) {
            return new Pair<>(Boolean.TRUE, "");
        }
        return new Pair<>(Boolean.FALSE, "not_support_page");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void businessInHomeSideBar(String businessId, Function1<? super Boolean, Unit> callback) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
            ((HomeSideBarContainerViewModel) ViewModelProviders.of(fragmentActivity).get(HomeSideBarContainerViewModel.class)).il1(businessId, new ALambdaS127S1100000_1(businessId, (String) callback, (Function1<? super Boolean, Unit>) 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void mobRecentlyAppsShow(int i, boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_navigation");
        eventMapBuilderNewBuilder.appendParam("open_service_num", i);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cache", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recent_open_service_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobRecentlyAppsShow", "(IZ)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void setDynamicDataByBizId(String businessId, String data) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = SideBarDynamicDataManager.LIZ;
        if (businessId.length() != 0) {
            Keva keva = (Keva) SideBarDynamicDataManager.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.get().userService().getCurUserId());
            sb.append('_');
            sb.append(businessId);
            keva.storeString(StringBuilderCache.release(sb), data);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void showEntranceAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (isLeftSideBarPageInMain() && homeSideBarEntranceAbility != null) {
            homeSideBarEntranceAbility.showEntryAnim(config, interfaceC852270XOs);
            return;
        }
        if (interfaceC852270XOs != null) {
            interfaceC852270XOs.LIZ(SideBarEntryAnimFailReason.NO_SIDE_BAR);
        }
        String str = config.LIZ;
        String str2 = config.LIZIZ;
        int code = SideBarEntryAnimFailReason.NO_SIDE_BAR.getCode();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = "NO_SIDE_BAR".toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        SideBarMonitorHelper.LIZJ(1, code, str, str2, lowerCase);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void notifySideBarAbilityEnable(boolean z, InterfaceC829820Wa9 interfaceC829820Wa9) {
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (!z && !Intrinsics.areEqual(homeSideBarAbility, interfaceC829820Wa9)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call notifySideBarAbilityEnable false, false=");
            sb.append(interfaceC829820Wa9);
            sb.append(", current=");
            sb.append(homeSideBarAbility);
            c1bqx.LJIIIIZZ("HomeSideBarService", StringBuilderCache.release(sb));
            return;
        }
        this.LIZ = z;
        if (z && interfaceC829820Wa9 != null) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC852160XOh) it.next()).LIZ(interfaceC829820Wa9);
            }
            ((ArrayList) this.LIZIZ).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final <T> InterfaceC828980WXd<T> createTemplateCellView(String moduleUiType, C849860XFl sContext) {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(moduleUiType, "moduleUiType");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.VERTICAL_LIST.getValue())) {
            return new C829610WZo(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.GRID_LIST.getValue())) {
            return new C829620WZp(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.TOP_AREA_HORIZONTAL.getValue())) {
            return new C829630WZq(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.TOP_AREA_HORIZONTAL_CAPSULE.getValue())) {
            if (Intrinsics.areEqual(sContext.LJ.get("cell_view_type"), "single_icon") || ((obj = sContext.LJ.get("ui_style")) != null && (num = NumberOperationKt.toInt(obj)) != null && num.intValue() == 1)) {
                return new C829670WZu(sContext);
            }
            return new C829640WZr(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.TOP_AREA_HORIZONTAL_IMPARTIAL.getValue())) {
            return new C829650WZs(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            return C852290XOu.LIZIZ.LIZLLL(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.PROFILE_GRID_LIST.getValue())) {
            return C852290XOu.LIZIZ.LJI(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.CUSTOM_VIEW_MODULE.getValue())) {
            return C0XE7.LIZ(sContext);
        }
        if (Intrinsics.areEqual(moduleUiType, SideBarConst$ModuleUiType.BOTTOM_BUTTON_CELL.getValue())) {
            return new C829580WZl(sContext);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final InterfaceC852100XOb createBaseListSideBarProxyCompo(LifecycleOwner lifeCycleOwner, C849860XFl sContext, C0XFF bridge) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return new BaseListCellComponentProxy(lifeCycleOwner, sContext, bridge);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void tryShowMiniGameEntranceBubble(String appid, String launchForm, IHomePageBubbleListener iHomePageBubbleListener) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(launchForm, "launchForm");
        RecommendGameEntranceComponent recommendGameEntranceComponent = RecommendGameEntranceComponent.o;
        if (recommendGameEntranceComponent != null) {
            recommendGameEntranceComponent.f12683m = iHomePageBubbleListener;
            recommendGameEntranceComponent.LJIJJ(new C852210XOm(appid, launchForm));
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final boolean touchInScrollHotArea(Context context, float f, String tabId) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (f <= 0.0f || context == null) {
            return false;
        }
        if (Intrinsics.areEqual(tabId, "homepage_home")) {
            fFloatValue = HomeSideBarScrollHotAreaExper.LIZ();
        } else {
            if (Intrinsics.areEqual(tabId, "homepage_notification")) {
                fFloatValue = ((Number) NotificationSideBarScrollHotAreaExp.LIZ.getValue()).floatValue();
            }
            return false;
        }
        if (fFloatValue <= 0.0f || f >= ScreenUtils.getScreenWidth(context) * (fFloatValue / 375.0f)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void tryShowEntranceCaption(final String componentId, final C0XUZ sideBarCaptionConfig, final C0XUX c0xux) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
        final C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (isLeftSideBarPageInMain() && homeSideBarEntranceAbility != null) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XFS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    homeSideBarEntranceAbility.showCaption(componentId, sideBarCaptionConfig, c0xux, null);
                }
            });
            return;
        }
        if (c0xux != null) {
            c0xux.LIZLLL(CaptionShowFailedReason.NO_SIDE_BAR, null);
        }
        String str = sideBarCaptionConfig.LIZ;
        int code = CaptionShowFailedReason.NO_SIDE_BAR.getCode();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = "NO_SIDE_BAR".toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        SideBarMonitorHelper.LIZ(1, code, str, componentId, lowerCase);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void mobSideBarCellClick(C0XD4 clickEvent, boolean z, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        SideBarMobHelper.LJIILLIIL(clickEvent, z, str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.sidebar.IHomeSideBarService
    public final void getSideBarDynamicData(final List<String> businessIds, Map<String, String> params, final Function1<? super JSONObject, Unit> onSuccess, final Function1<? super String, Unit> onFail) throws JSONException {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        int i = 0;
        for (Object obj : businessIds) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String strRelease = (String) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) objectRef.element);
            if (i != CollectionsKt__CollectionsKt.getLastIndex(businessIds)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(',');
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            objectRef.element = StringBuilderCache.release(sb);
            i = i2;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getSideBarDynamicData, bizIds:");
        sb3.append((String) objectRef.element);
        c1bqx.LIZLLL("HomeSideBarApiRepo", StringBuilderCache.release(sb3));
        C0XJ5.LIZLLL.LJIIIZ(0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", objectRef.element)), false);
        String businessIds2 = (String) objectRef.element;
        FutureCallback<String> futureCallback = new FutureCallback<String>() { // from class: X.0XOl
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) throws JSONException {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getSideBarDynamicData failed, e:");
                sb4.append(t2);
                String strRelease2 = StringBuilderCache.release(sb4);
                C1BQX.LIZIZ.LIZ("HomeSideBarApiRepo", strRelease2);
                C0XJ5.LIZLLL.LJII(t2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", objectRef.element)), false);
                onFail.invoke(strRelease2);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(String str) throws JSONException {
                boolean z;
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1BQX.LIZIZ.LIZ("HomeSideBarApiRepo", "empty result");
                    C0XJ5 c0xj5 = C0XJ5.LIZLLL;
                    SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.DATA_IS_NULL;
                    c0xj5.LJ(sideBarDataVerifyResult.getCode(), sideBarDataVerifyResult.getMessage(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", objectRef.element)), false);
                    onFail.invoke("empty result");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    int iOptInt = jSONObject.optInt("status_code", -1);
                    if (iOptInt != 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("statusCode:");
                        sb4.append(iOptInt);
                        String strRelease2 = StringBuilderCache.release(sb4);
                        C1BQX.LIZIZ.LIZ("HomeSideBarApiRepo", strRelease2);
                        C0XJ5 c0xj52 = C0XJ5.LIZLLL;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("serivce error. status code = ");
                        sb5.append(iOptInt);
                        c0xj52.LJ(iOptInt, StringBuilderCache.release(sb5), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", objectRef.element)), false);
                        onFail.invoke(strRelease2);
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data_map");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    onSuccess.invoke(jSONObjectOptJSONObject);
                    C0XJ5.LIZLLL.LJIIIIZZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", businessIds)), false);
                    C1BQX c1bqx2 = C1BQX.LIZIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("response:");
                    sb6.append(jSONObjectOptJSONObject.names());
                    c1bqx2.LIZLLL("HomeSideBarApiRepo", StringBuilderCache.release(sb6));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.api.HomeSideBarApiRepo$getSideBarDynamicData$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    C1BQX c1bqx3 = C1BQX.LIZIZ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("error:");
                    sb7.append(e);
                    c1bqx3.LIZ("HomeSideBarApiRepo", StringBuilderCache.release(sb7));
                    C0XJ5.LIZLLL.LJII(e, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", objectRef.element)), false);
                    Function1<String, Unit> function1 = onFail;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("error:");
                    sb8.append(e);
                    function1.invoke(StringBuilderCache.release(sb8));
                }
            }
        };
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.sidebar.api.HomeSideBarApiRepo$getSideBarDynamicData$3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        Intrinsics.checkNotNullParameter(businessIds2, "businessIds");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("aweme.snssdk.com");
        HomeTabDataApi.Api api = (HomeTabDataApi.Api) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb4)).build().create(HomeTabDataApi.Api.class);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[HomeTabDataApi]getSideBarDynamicData() businessIds:");
        sb5.append(businessIds2);
        sb5.append(" params:");
        sb5.append(params);
        c1bqx.LIZLLL("Remote", StringBuilderCache.release(sb5));
        Futures.addCallback(api.getSideBarDynamicData(HomeTabDataApi.LIZ(bDNetworkTagContextProviderAdapter), businessIds2, params), futureCallback, ThreadPoolHelper.getBackgroundExecutor());
    }
}
