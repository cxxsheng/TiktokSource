package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import X.C0IO5;
import X.C1001530c3o;
import X.C1001540c3p;
import X.C1008860cFd;
import X.C1009660cGv;
import X.C1022420cbV;
import X.C1B2O;
import X.C547560LSt;
import X.C5798027t;
import X.C972480bIx;
import X.C972830bJW;
import X.C980010bV6;
import X.C981170bWy;
import X.C998240byV;
import X.C998260byX;
import X.C998380byj;
import X.InterfaceC981070bWo;
import X.InterfaceC983780bbB;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbySubPageMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.locallife.aweme.groupon.struct.HalfCloseAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.NearbySubPageSetting;
import com.ss.android.ugc.aweme.basic.experiment.SubPageConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoPlayState;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyOpenSubPageHandler {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final NearbyOpenSubPageStruct LIZ;
    public final NearbyPageType LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public volatile boolean LJ;
    public final String LJFF;
    public Function0<Unit> LJI;
    public NearbyHighlightStyleDialog LJII;
    public final C998260byX LJIIIIZZ = new C998260byX();

    public final synchronized String LIZLLL() {
        return this.LIZ.getSubPageURL();
    }

    public final void LIZ() {
        NearbyHighlightStyleDialog nearbyHighlightStyleDialog = this.LJII;
        if (nearbyHighlightStyleDialog != null && nearbyHighlightStyleDialog.isShowing()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS854S0100000_23(this, 89));
        }
    }

    public final List<ISubPagePreProcess> LIZIZ() {
        ServiceManager.get();
        Set setCom_bytedance_locallife_aweme_groupon_api_ISubPagePreProcess = MonsterSingleTon.com_bytedance_locallife_aweme_groupon_api_ISubPagePreProcess(false);
        if (setCom_bytedance_locallife_aweme_groupon_api_ISubPagePreProcess != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_bytedance_locallife_aweme_groupon_api_ISubPagePreProcess) {
                if (((ISubPagePreProcess) obj).isMatch(this.LIZIZ, this.LIZ.getSubPageURL())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final boolean LJFF() {
        List<ISubPagePreProcess> listLIZIZ;
        if (this.LIZ.getUiStyle() != 1 || ActivityStack.getMainActivity() == null || (listLIZIZ = LIZIZ()) == null || listLIZIZ.isEmpty()) {
            return false;
        }
        Iterator<ISubPagePreProcess> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZIZ(this.LIZ)) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(String str) {
        FragmentActivity fragmentActivity;
        NearbyHighlightStyleDialog nearbyHighlightStyleDialog;
        if (str == null) {
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null || (nearbyHighlightStyleDialog = this.LJII) == null) {
            return;
        }
        C998240byV c998240byV = (C998240byV) ViewModelProviders.of(fragmentActivity).get(C998240byV.class);
        c998240byV.getClass();
        HashMap<String, NearbyHighlightStyleDialog> value = c998240byV.a.getValue();
        if (value != null) {
            value.put(str, nearbyHighlightStyleDialog);
            c998240byV.a.setValue(value);
        }
    }

    public final void LJIIIZ(Pair<Integer, FrequencyInfo> info) {
        CloseAnimationConfig closeAnimation;
        boolean z;
        Intrinsics.checkNotNullParameter(info, "info");
        HalfCloseAction halfClosedAction = this.LIZ.getHalfClosedAction();
        if (halfClosedAction != null && (closeAnimation = halfClosedAction.getCloseAnimation()) != null) {
            Integer first = info.getFirst();
            if (first != null && first.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            closeAnimation.setAnimControlInfo(new Pair<>(Boolean.valueOf(z), info.getSecond()));
        }
    }

    public final String LJI(List<? extends ISubPagePreProcess> list) {
        if (list != null) {
            Iterator<? extends ISubPagePreProcess> it = list.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().LIZJ(this.LIZIZ, C547560LSt.LJFF(this.LIZ.getSubPageURL()), this.LJFF, this.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.ha.sub1.nea94", "opr", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildFail: ");
                    sb.append(e.getMessage());
                    CrashlyticsWrapper.log(4, "NearbyOpenSubPageH", StringBuilderCache.release(sb));
                }
            }
        }
        String subPageURL = this.LIZ.getSubPageURL();
        if (subPageURL == null) {
            return "";
        }
        return subPageURL;
    }

    public NearbyOpenSubPageHandler(NearbyOpenSubPageStruct nearbyOpenSubPageStruct, NearbyPageType nearbyPageType) {
        this.LIZ = nearbyOpenSubPageStruct;
        this.LIZIZ = nearbyPageType;
        nearbyOpenSubPageStruct.setNearbyPageType(nearbyPageType);
        this.LJFF = C0IO5.LIZ(nearbyOpenSubPageStruct);
        C972830bJW<NearbySubPageMobHelper> c972830bJW = NearbySubPageMobHelper.LIZLLL;
        final NearbySubPageMobHelper nearbySubPageMobHelperLIZ = C998380byj.LIZ(nearbyPageType);
        if (nearbySubPageMobHelperLIZ != null) {
            final String subPageURL = nearbyOpenSubPageStruct.getSubPageURL();
            subPageURL = subPageURL == null ? "" : subPageURL;
            nearbySubPageMobHelperLIZ.LIZIZ = 1;
            nearbySubPageMobHelperLIZ.LIZJ = subPageURL;
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bye
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NearbySubPageMobHelper nearbySubPageMobHelper = nearbySubPageMobHelperLIZ;
                    Map<? extends String, ? extends String> mapLIZ = NearbySubPageMobHelper.LIZ(nearbySubPageMobHelper.LIZ, subPageURL);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(mapLIZ);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNull(mapBuilder);
                    C1002310c54.LIZJ("nearby_sub_page_trigger_monitor", mapBuilder);
                }
            });
        }
    }

    public final synchronized void LJII(final FragmentActivity fragmentActivity, final NearbyPageType nearbyPageType) {
        NearbyHighlightStyleDialog nearbyHighlightStyleDialog;
        C1B2O fragment;
        String strLJ;
        InterfaceC981070bWo interfaceC981070bWo;
        C972830bJW<CommonResourceAbility> c972830bJW = CommonResourceAbility.LJIILL;
        String queryParameter = null;
        CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(nearbyPageType, false, null);
        if (commonResourceAbilityLIZ != null && (interfaceC981070bWo = commonResourceAbilityLIZ.LJIILJJIL) != null) {
            interfaceC981070bWo.LIZ("open_sub_page");
        }
        this.LJII = new NearbyHighlightStyleDialog(fragmentActivity, this.LIZ, null);
        this.LIZ.setSubPageURL(LJI(LIZIZ()));
        final boolean zLJFF = LJFF();
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType);
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null && (strLJ = C1008860cFd.LJ(fragment, "c941399.d0", new LinkedHashMap(), null, false, 28)) != null) {
            Uri uri = Uri.parse(this.LIZ.getSubPageURL());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            this.LIZ.setSubPageURL(C5798027t.LIZ(uri, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", strLJ))).toString());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source_btm_token: ");
        Uri uri2 = Uri.parse(this.LIZ.getSubPageURL());
        if (uri2 != null) {
            queryParameter = uri2.getQueryParameter("source_btm_token");
        }
        sb.append(queryParameter);
        StringBuilderCache.release(sb);
        LJIIIIZZ(this.LJFF);
        if (this.LIZ.getUiStyle() == 1 && (nearbyHighlightStyleDialog = this.LJII) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nearbyHighlightStyleDialog);
        }
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        RSState rSState = RSState.PRE_OPEN_SUBPAGE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pageType_");
        sb2.append(nearbyPageType.getEnterFrom());
        sb2.append("_needPreOpen_");
        sb2.append(LJFF());
        C1022420cbV.LIZ.LIZ(rSState, StringBuilderCache.release(sb2), MapsKt__MapsKt.emptyMap());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, this.LIZ.getSubPageURL());
        Bundle extraParam = this.LIZ.getExtraParam();
        if (extraParam == null) {
            extraParam = new Bundle();
        }
        smartRouteBuildRoute.withParam(extraParam);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0bya
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                if (zLJFF) {
                    C1009660cGv.LIZ(new C0UTJ(BulletVideoPlayState.PAUSE, new C1690660tzJ(0, 3, 0)));
                }
                if (this.LIZ.getArrowStyleConfig() != null && this.LIZ.getUiStyle() == 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
                    final NearbyOpenSubPageHandler nearbyOpenSubPageHandler = this;
                    TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0byi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NearbyHighlightStyleDialog nearbyHighlightStyleDialog2 = nearbyOpenSubPageHandler.LJII;
                            if (nearbyHighlightStyleDialog2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nearbyHighlightStyleDialog2);
                            }
                        }
                    });
                }
                if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                    this.LJ = true;
                }
                C972830bJW<NearbyHalfScreenFmpManager> c972830bJW2 = NearbyHalfScreenFmpManager.LJIIJ;
                NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(nearbyPageType);
                if (nearbyHalfScreenFmpManagerLIZ != null) {
                    nearbyHalfScreenFmpManagerLIZ.LIZ();
                }
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
                C972830bJW<NearbySubPageMobHelper> c972830bJW2 = NearbySubPageMobHelper.LIZLLL;
                NearbySubPageMobHelper nearbySubPageMobHelperLIZ = C998380byj.LIZ(nearbyPageType);
                if (nearbySubPageMobHelperLIZ != null) {
                    String subPageURL = this.LIZ.getSubPageURL();
                    if (subPageURL == null) {
                        subPageURL = "";
                    }
                    nearbySubPageMobHelperLIZ.LIZIZ(subPageURL, "dis_match", false);
                }
                C1022420cbV c1022420cbV2 = C1022420cbV.LIZ;
                RSState rSState2 = RSState.SUBPAGE_OPEN_ERROR;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pageType_");
                sb3.append(nearbyPageType.getEnterFrom());
                sb3.append("_error_dis_match");
                C1022420cbV.LIZ.LIZ(rSState2, StringBuilderCache.release(sb3), MapsKt__MapsKt.emptyMap());
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                this.LIZ();
                C972830bJW<NearbySubPageMobHelper> c972830bJW2 = NearbySubPageMobHelper.LIZLLL;
                NearbySubPageMobHelper nearbySubPageMobHelperLIZ = C998380byj.LIZ(nearbyPageType);
                if (nearbySubPageMobHelperLIZ != null) {
                    String subPageURL = this.LIZ.getSubPageURL();
                    if (subPageURL == null) {
                        subPageURL = "";
                    }
                    nearbySubPageMobHelperLIZ.LIZIZ(subPageURL, str2, false);
                }
                C1022420cbV c1022420cbV2 = C1022420cbV.LIZ;
                RSState rSState2 = RSState.SUBPAGE_OPEN_ERROR;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pageType_");
                sb3.append(nearbyPageType.getEnterFrom());
                sb3.append("_error_");
                sb3.append(str2);
                C1022420cbV.LIZ.LIZ(rSState2, StringBuilderCache.release(sb3), MapsKt__MapsKt.emptyMap());
            }
        });
        smartRouteBuildRoute.open();
    }

    public static long LIZJ(NearbyPageType nearbyPageType, String str, String str2) {
        C1001530c3o c1001530c3oLIZ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
        Boolean boolValueOf2 = null;
        if (newNearbyUndertakeManagerLIZ == null || (c1001530c3oLIZ = newNearbyUndertakeManagerLIZ.getNearbyHalfScreenPerfConfig()) == null) {
            C1001540c3p.LIZ.getClass();
            c1001530c3oLIZ = C1001540c3p.LIZ(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDelayTime: ");
        if (c1001530c3oLIZ != null) {
            boolValueOf = Boolean.valueOf(c1001530c3oLIZ.LJIIIZ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append("  ");
        sb.append(c1001530c3oLIZ);
        StringBuilderCache.release(sb);
        if (c1001530c3oLIZ != null) {
            boolValueOf2 = Boolean.valueOf(c1001530c3oLIZ.LJIIIZ());
        }
        if (C547560LSt.LIZLLL(boolValueOf2, false)) {
            return 0L;
        }
        return ((SubPageConfig) NearbySubPageSetting.LIZIZ.getValue()).getDelayTime(str2);
    }

    public final synchronized void LJ(final NearbyPageType pageType, boolean z, boolean z2) {
        final FragmentActivity fragmentActivity;
        List<ISubPagePreProcess> listLIZIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Activity mainActivity = ActivityStack.getMainActivity();
        ISubPagePreProcess iSubPagePreProcess = null;
        if (mainActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivity;
        } else {
            fragmentActivity = null;
        }
        if (!this.LIZJ && fragmentActivity != null) {
            this.LIZJ = true;
            String subPageURL = this.LIZ.getSubPageURL();
            if (subPageURL == null) {
                subPageURL = "";
            }
            String subPageType = this.LIZ.getSubPageType();
            if (subPageType == null) {
                subPageType = "";
            }
            long jLIZJ = LIZJ(pageType, subPageURL, subPageType);
            if (jLIZJ > 0 && !z2) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0byl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJII(fragmentActivity, pageType);
                    }
                }, jLIZJ);
            } else {
                LJII(fragmentActivity, pageType);
            }
        }
        if (z && !this.LIZLLL && this.LIZ.getUiStyle() == 1 && (listLIZIZ = LIZIZ()) != null) {
            Iterator<ISubPagePreProcess> it = listLIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ISubPagePreProcess next = it.next();
                if (next.nearbyHalfType() == NearbyHalfType.POI_HALF) {
                    iSubPagePreProcess = next;
                    break;
                }
            }
            if (iSubPagePreProcess != null) {
                this.LIZLLL = true;
                C1009660cGv.LIZ(new Object() { // from class: X.0byy
                });
            }
        }
    }
}
