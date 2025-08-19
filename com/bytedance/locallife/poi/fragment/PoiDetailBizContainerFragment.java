package com.bytedance.locallife.poi.fragment;

import X.AbstractC1908870zfG;
import X.C028N;
import X.C1015820cQr;
import X.C1290520jZv;
import X.C16PW;
import X.C16UC;
import X.C1903320zWJ;
import X.C1906630zbe;
import X.C1907050zcK;
import X.C1907340zcn;
import X.C1908180ze9;
import X.C1908380zeT;
import X.C1908440zeZ;
import X.C1908920zfL;
import X.C1909660zgX;
import X.C1913900znN;
import X.C1913970znU;
import X.C1913980znV;
import X.C1914190znq;
import X.C1915940zqf;
import X.C1916550zre;
import X.C1917970ztw;
import X.C1918000ztz;
import X.C207611165u;
import X.C207647167e;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1493080oqd;
import X.InterfaceC1908820zfB;
import X.InterfaceC1913150zmA;
import X.InterfaceC1913920znP;
import X.InterfaceC1913990znW;
import X.InterfaceC1914010znY;
import X.InterfaceC1914180znp;
import X.InterfaceC1914350zo6;
import X.InterfaceC1916990zsM;
import Y.AObserverS261S0100000_31;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.experiment.LifeLynxOptExperiment;
import com.bytedance.locallife.biz.plugin.LynxTemplateDecodePlugin;
import com.bytedance.locallife.dito.common.DefaultDitoFragment;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.DialogWithWindowVisibility;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiExtJsonStruct;
import com.bytedance.locallife.model.poi.resp.PoiExtension;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.poi.experiment.PoiHomedLiveWindowExperiment;
import com.bytedance.locallife.poi.newdetail.btmsetting.RemoveBtmSettings;
import com.bytedance.locallife.poi.newdetail.chunk.ChunkUIDispatcher;
import com.bytedance.locallife.poi.poidetail.comment.plugin.PoiBusinessUgcSameUserRequestErrorHandlerPlugin;
import com.bytedance.locallife.poi.poidetail.comment.plugin.PoiBusinessUgcSearchOptionPlugin;
import com.bytedance.locallife.poi.poidetail.container.dito.PoiDetailBizContainerActionProvider;
import com.bytedance.locallife.poi.poidetail.container.dito.PoiDetailBizContainerViewProvider;
import com.bytedance.locallife.poi.poidetail.container.helper.PoiChunkLoadStrategyHelper;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessAutoModalViewPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessAutoScrollPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCoiMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCoiPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCollectEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCommonMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessDitoParamsPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessFooterPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHeadCollectPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHomedLiveFloatPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessInteractPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessLifecycleEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessLifecyclePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessListItemDecorationPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessLiveFloatViewPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessMapPreloadPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessMobScreenshotPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessPauseNearbyVideoPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessPopupPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessQuickPageFeedPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessRequestIdPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessSchemeParamsPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessScreenshotSharePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessStatisticsPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessVideoEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiLightFullPagePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.delivery.PoiDeliveryMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxLifecycleEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxTabDitoPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitor0vvPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorChunkMonitorPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorContainerErrorPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorNpthPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorQuitMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorSmallImagePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfAsyncInflaterPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfGoodsDetailPredecodePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfGsonOptPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfJatoPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfLynxPrefetchPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.ui.PoiUIFontPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.ui.PoiUISkinPlugin;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiOverseasStruct;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class PoiDetailBizContainerFragment extends DefaultDitoFragment implements InterfaceC1913150zmA {
    public int C1;
    public int H0;
    public final Set<String> H1;
    public int L0;
    public String L1;
    public final C1914190znq P1;
    public boolean T1;
    public InterfaceC1913920znP Z;
    public boolean b1;
    public long g1;
    public String p1;
    public PoiChunkLoadStrategyHelper u1;
    public boolean v1;
    public int x1;
    public int y1;

    /* renamed from: X, reason: collision with root package name */
    public final List<String> f8039X = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"dito_argument", "PoiDetailNewPageParams", "poi_bundle", "PoiDetailNewMobEnter", "PoiDetailNewMobExtraParams", "default_load_more_bottom_padding_offset", "poi_detail_status_view_bg_color", "schema_url"});

    /* renamed from: Y, reason: collision with root package name */
    public final List<String> f8040Y = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_id", "enter_from"});
    public final Map<Integer, Integer> P0 = new LinkedHashMap();
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(201));

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/poi/fragment/PoiDetailBizContainerFragment";
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiDetailBizContainerFragment";
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean IV() {
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null && c1913900znNLW.LJI == 1) {
            return true;
        }
        return false;
    }

    private final PoiDetail MW() {
        Object obj = eW().A.get("poi_detail");
        if (obj instanceof PoiDetail) {
            return (PoiDetail) obj;
        }
        return null;
    }

    public final C1913900znN LW() {
        Object obj = eW().A.get("PoiDetailNewPageParams");
        if (obj instanceof C1913900znN) {
            return (C1913900znN) obj;
        }
        return null;
    }

    public final void OW() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-bpea-request_real_location_poi_quick_detail", "");
        try {
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0znR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostServiceUtilsKt.LJJIIZI().LJIIJJI(TokenCert.Companion.with("bpea-bpea-request_real_location_poi_quick_detail"), null);
                }
            });
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public final int getPeekHeight() {
        float f;
        if (this.L0 == 0) {
            C1913900znN c1913900znNLW = LW();
            if (c1913900znNLW != null) {
                f = c1913900znNLW.LIZJ;
            } else {
                f = 0.75f;
            }
            this.L0 = (int) (NW(false) * f);
        }
        return this.L0;
    }

    public final PoiBundle getPoiBundle() {
        Object obj = eW().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    public final void TW() {
        if (this.T1) {
            for (InterfaceC1908820zfB interfaceC1908820zfB : (List) eW().h.LIZIZ.LIZJ.getValue()) {
                if (interfaceC1908820zfB instanceof AbstractC1908870zfG) {
                    ((AbstractC1908870zfG) interfaceC1908820zfB).LIZ = true;
                }
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void yW() {
        FragmentActivity activity = getActivity();
        if (!((Boolean) this.V0.getValue()).booleanValue() && activity != null) {
            PW("");
        } else {
            OW();
            PW("");
        }
    }

    public PoiDetailBizContainerFragment() {
        Boolean boolLJIL;
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        ((poiSettingLIZ == null || (boolLJIL = poiSettingLIZ.LJIL()) == null) ? Boolean.TRUE : boolLJIL).booleanValue();
        this.H1 = new LinkedHashSet();
        this.L1 = "";
        this.P1 = new C1914190znq(700L, new ALambdaS868S0100000_37(this, 201));
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        C1913900znN c1913900znNLW;
        InterfaceC1914010znY interfaceC1914010znY;
        if (!this.U && ((!this.W || this.V) && (c1913900znNLW = LW()) != null && (interfaceC1914010znY = c1913900znNLW.LJ) != null)) {
            interfaceC1914010znY.onShowHeightChange(0.0f, getPeekHeight());
        }
        super.onDestroy();
        C207611165u.LIZJ(this);
        PoiBundle poiBundle = getPoiBundle();
        String str2 = null;
        if ((poiBundle == null || (str = poiBundle.sessionId) == null) && (str = this.p1) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
        } else {
            str2 = str;
        }
        C16UC.LIZIZ(str2, false);
        if (!HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true)) {
            HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "poi_head_video_play_mute_status", true);
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void sW() {
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif;
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null && c1913900znNLW.LJIIIIZZ) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                HostServiceUtilsKt.LJIJ().LIZJ(activity, true, "click_return", null);
                return;
            }
            return;
        }
        C1913900znN c1913900znNLW2 = LW();
        if (c1913900znNLW2 != null && c1913900znNLW2.LIZ()) {
            C1913900znN c1913900znNLW3 = LW();
            if (c1913900znNLW3 != null && c1913900znNLW3.LIZIZ) {
                Fragment fragmentRequireParentFragment = requireParentFragment();
                if ((fragmentRequireParentFragment instanceof DialogInterfaceOnCancelListenerC1334380kif) && (dialogInterfaceOnCancelListenerC1334380kif = (DialogInterfaceOnCancelListenerC1334380kif) fragmentRequireParentFragment) != null) {
                    dialogInterfaceOnCancelListenerC1334380kif.dismiss();
                    return;
                }
                return;
            }
            super.sW();
            return;
        }
        eW().A.put("quitMobStatus", "click_icon");
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
        if (abstractInteractBehaviorGW == null) {
            return;
        }
        abstractInteractBehaviorGW.setState(5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    @Override // com.bytedance.locallife.dito.core.DitoFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1909880zgt wV() {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment.wV():X.0zgt");
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final List<AbsDitoPlugin> jW() throws JSONException {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        String str2;
        boolean z5;
        boolean z6;
        Object objValueOf = "";
        eW().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 117));
        PoiBundle poiBundle = getPoiBundle();
        Integer numValueOf = null;
        if (poiBundle != null) {
            str = poiBundle.bizCode;
        } else {
            str = null;
        }
        InterfaceC1913920znP interfaceC1913920znPLIZ = C1908180ze9.LIZ(str);
        eW().A.put("ability_provider", interfaceC1913920znPLIZ);
        this.Z = interfaceC1913920znPLIZ;
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PoiBusinessLifecyclePlugin(), new PoiBusinessStatisticsPlugin(), new PoiBusinessMobScreenshotPlugin("poi_detail_new"), new PoiBusinessScreenshotSharePlugin(), new PoiBusinessCollectEventPlugin(), new PoiBusinessPopupPlugin(), new PoiBusinessCoiMobPlugin(), new PoiBusinessHeadCollectPlugin(), new PoiBusinessNoActionPlugin(), new PoiBusinessDitoParamsPlugin(), new PoiBusinessSchemeParamsPlugin(), new PoiBusinessVideoEventPlugin(), new PoiBusinessMapPreloadPlugin(), new PoiBusinessRequestIdPlugin(), new PoiBusinessListItemDecorationPlugin(), new PoiBusinessCoiPlugin(), new PoiBusinessAutoScrollPlugin(), new PoiBusinessFooterPlugin(), new PoiBusinessLifecycleEventPlugin(), new PoiBusinessUgcSameUserRequestErrorHandlerPlugin(), new PoiBusinessUgcSearchOptionPlugin(), new PoiLynxLifecycleEventPlugin(), new PoiLynxTabDitoPlugin(), new PoiUISkinPlugin(), new PoiUIFontPlugin(), new PoiBusinessInteractPlugin(), new PoiPerfAsyncInflaterPlugin(), new PoiPerfGsonOptPlugin(), new PoiMonitor0vvPlugin(), new PoiMonitorNpthPlugin(), new PoiMonitorSmallImagePlugin(), new PoiBusinessCommonMobPlugin(), new PoiDeliveryMobPlugin(), new PoiBusinessPauseNearbyVideoPlugin());
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null && c1913900znNLW.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C1913900znN c1913900znNLW2 = LW();
            if (c1913900znNLW2 != null && c1913900znNLW2.LIZIZ) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                listMutableListOf.add(new PoiPerfLynxPrefetchPlugin());
            }
        }
        InterfaceC1913920znP interfaceC1913920znP = this.Z;
        if (interfaceC1913920znP != null && interfaceC1913920znP.LIZ() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            listMutableListOf.add(new PoiPerfJatoPlugin());
        }
        InterfaceC1913920znP interfaceC1913920znP2 = this.Z;
        if (interfaceC1913920znP2 != null) {
            interfaceC1913920znP2.LIZ();
        }
        if (LifeLynxOptExperiment.LIZ().LIZLLL()) {
            listMutableListOf.add(new PoiPerfGoodsDetailPredecodePlugin());
        }
        listMutableListOf.add(new PoiMonitorChunkMonitorPlugin());
        C1913900znN c1913900znNLW3 = LW();
        if (c1913900znNLW3 != null && c1913900znNLW3.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            listMutableListOf.add(new PoiBusinessAutoModalViewPlugin());
            listMutableListOf.add(new PoiBusinessLiveFloatViewPlugin());
            C1913900znN c1913900znNLW4 = LW();
            if (c1913900znNLW4 != null && c1913900znNLW4.LIZIZ) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                listMutableListOf.add(new PoiLightFullPagePlugin());
            }
        } else {
            listMutableListOf.add(new PoiBusinessQuickPageFeedPlugin());
            listMutableListOf.add(new PoiMonitorQuitMobPlugin());
        }
        listMutableListOf.add(new PoiMonitorContainerErrorPlugin());
        HostServiceUtilsKt.LJIIZILJ().LIZJ();
        if (((Number) PoiHomedLiveWindowExperiment.LIZ.getValue()).intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            listMutableListOf.add(new PoiBusinessHomedLiveFloatPlugin(getPoiBundle()));
        }
        arrayList.addAll(listMutableListOf);
        InterfaceC1913920znP interfaceC1913920znP3 = this.Z;
        if (interfaceC1913920znP3 != null && interfaceC1913920znP3.LJ() != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            arrayList.addAll(arrayList2);
        }
        MutableLiveData mutableLiveDataLJJJJZI = PV().LJJJJZI(1, "dito_fmp_biz_code");
        JSONObject jSONObject = new JSONObject();
        try {
            PoiBundle poiBundle2 = getPoiBundle();
            if (poiBundle2 != null) {
                str2 = poiBundle2.bizCode;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("biz_code", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.fra.poi20", "gplu5", "org/json/JSONException", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(e);
        }
        mutableLiveDataLJJJJZI.setValue(jSONObject);
        MutableLiveData mutableLiveDataLJJJJZI2 = PV().LJJJJZI(1, "dito_fmp_router_mode");
        JSONObject jSONObject2 = new JSONObject();
        try {
            PoiBundle poiBundle3 = getPoiBundle();
            if (poiBundle3 != null) {
                objValueOf = Integer.valueOf(poiBundle3.routerMode);
            }
            jSONObject2.put("router_mode", objValueOf);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.fra.poi20", "gplu5", "org/json/JSONException", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(e2);
        }
        mutableLiveDataLJJJJZI2.setValue(jSONObject2);
        arrayList.add(new PoiPerfFmpPlugin());
        arrayList.add(new LynxTemplateDecodePlugin(false));
        InterfaceC1916990zsM interfaceC1916990zsMLJJJJ = HostServiceUtilsKt.LJJJJ();
        C1913900znN c1913900znNLW5 = LW();
        if (c1913900znNLW5 != null) {
            boolValueOf = Boolean.valueOf(c1913900znNLW5.LIZIZ);
        } else {
            boolValueOf = null;
        }
        C1913900znN c1913900znNLW6 = LW();
        if (c1913900znNLW6 != null) {
            numValueOf = Integer.valueOf(c1913900znNLW6.LJI);
        }
        List<AbsDitoPlugin> listLJIILLIIL = interfaceC1916990zsMLJJJJ.LJIILLIIL(boolValueOf, numValueOf);
        if (listLJIILLIIL != null) {
            arrayList.addAll(listLJIILLIIL);
        }
        List<AbsDitoPlugin> listLJIILIIL = HostServiceUtilsKt.LJJJLL().LJIILIIL();
        if (listLJIILIIL != null) {
            arrayList.addAll(listLJIILIIL);
        }
        return arrayList;
    }

    public final void KW(C1909660zgX c1909660zgX) {
        super.EV(c1909660zgX);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean FV(String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        PW(apiPath);
        return true;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void tW(Bundle bundle) {
        ThreadLocal<String> threadLocal = C1903320zWJ.LIZLLL;
        String string = threadLocal.get();
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        }
        this.p1 = string;
        threadLocal.remove();
    }

    public static boolean RW(DitoPageInfo ditoPageInfo) {
        Object obj;
        Map<String, Object> data;
        Map map = null;
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null) {
            obj = data.get("ab_map");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        }
        if (map != null) {
            if (!Intrinsics.areEqual(map.get("poi_preload_card_enable"), Boolean.TRUE) && C1913980znV.LIZ != 1) {
                return false;
            }
            return true;
        }
        if (C1913980znV.LIZ != 1) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void goodsDetailPagEvent(C1916550zre event) {
        String str;
        InterfaceC1914180znp interfaceC1914180znp;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str2, str)) {
            return;
        }
        this.v1 = true;
        PoiChunkLoadStrategyHelper poiChunkLoadStrategyHelper = this.u1;
        if (poiChunkLoadStrategyHelper != null) {
            ChunkUIDispatcher chunkUIDispatcher = (ChunkUIDispatcher) poiChunkLoadStrategyHelper.LJFF.getValue();
            while (!chunkUIDispatcher.LIZJ.isEmpty() && (interfaceC1914180znp = (InterfaceC1914180znp) ((LinkedList) chunkUIDispatcher.LIZJ).poll()) != null) {
                interfaceC1914180znp.update();
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void EV(C1909660zgX requestBean) {
        Object obj;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        HostServiceUtilsKt.LIZIZ().LJJJJIZL(eW());
        if (!this.T1) {
            DitoPageInfo ditoPageInfo = requestBean.LIZIZ;
            Object obj2 = null;
            if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null) {
                obj = data.get("end_chunk_for_FMP");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                obj2 = obj;
            }
            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                this.T1 = true;
            }
        }
        TW();
        PoiChunkLoadStrategyHelper poiChunkLoadStrategyHelper = this.u1;
        if (poiChunkLoadStrategyHelper != null) {
            ((InterfaceC1913990znW) poiChunkLoadStrategyHelper.LJI.getValue()).LIZ(poiChunkLoadStrategyHelper.LIZ, requestBean, this.v1, new ALambdaS921S0100000_37(this, 266));
        }
    }

    public final int NW(boolean z) {
        WindowManager windowManager;
        if (this.H0 == 0 || z) {
            Context context = getContext();
            if (context == null) {
                context = ApplicationUtil.LIZ();
            }
            Intrinsics.checkNotNullExpressionValue(context, "context ?: ApplicationUtil.application");
            int i = 0;
            try {
                Object systemService = context.getSystemService("window");
                if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    if (defaultDisplay == null) {
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        if (displayMetrics == null) {
                            return 0;
                        }
                        return displayMetrics.heightPixels;
                    }
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    this.H0 = point.y;
                } else {
                    this.H0 = context.getResources().getDisplayMetrics().heightPixels;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.fra.poi20", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (displayMetrics2 != null) {
                    i = displayMetrics2.heightPixels;
                }
                this.H0 = i;
            }
        }
        return this.H0;
    }

    public final void PW(String str) {
        int i;
        Map<? extends String, ? extends Object> map;
        Map<String, Object> map2;
        C1908440zeZ c1908440zeZLJFF;
        int i2;
        int i3;
        Map<String, ? extends Object> map3;
        C1908380zeT c1908380zeT = (C1908380zeT) HostServiceUtilsKt.LJJIJLIJ().LIZLLL(getArguments());
        if (c1908380zeT == null) {
            InterfaceC1913920znP interfaceC1913920znP = this.Z;
            if (interfaceC1913920znP != null && (c1908440zeZLJFF = interfaceC1913920znP.LJFF()) != null) {
                PoiBundle poiBundle = getPoiBundle();
                C1913900znN c1913900znNLW = LW();
                if (c1913900znNLW != null) {
                    i2 = c1913900znNLW.LIZ;
                } else {
                    i2 = 1;
                }
                String strValueOf = String.valueOf(i2);
                C1913900znN c1913900znNLW2 = LW();
                if (c1913900znNLW2 != null) {
                    i3 = c1913900znNLW2.LJI;
                } else {
                    i3 = 0;
                }
                String strValueOf2 = String.valueOf(i3);
                Object obj = eW().A.get("request_params");
                if (obj instanceof Map) {
                    map3 = (Map) obj;
                } else {
                    map3 = null;
                }
                c1908380zeT = c1908440zeZLJFF.LIZIZ(poiBundle, strValueOf, strValueOf2, map3);
            } else {
                c1908380zeT = null;
            }
        }
        if ((!StringsKt__StringsKt.isBlank(str)) && c1908380zeT != null && (map2 = c1908380zeT.LIZLLL) != null) {
            map2.put("downgrade_url", str);
        }
        DitoViewModel ditoViewModelEW = eW();
        if (c1908380zeT == null) {
            c1908380zeT = new C1908380zeT(null, 31);
            c1908380zeT.LIZIZ.putAll(C207647167e.LIZ(getPoiBundle()));
            Object obj2 = eW().A.get("request_params");
            if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                c1908380zeT.LIZIZ.putAll(map);
            }
            Map<String, Object> map4 = c1908380zeT.LIZIZ;
            C1913900znN c1913900znNLW3 = LW();
            if (c1913900znNLW3 != null) {
                i = c1913900znNLW3.LIZ;
            } else {
                i = 1;
            }
            map4.put("poi_modal_view_style", String.valueOf(i));
            c1908380zeT.LIZ = "poi_detail";
        }
        DitoViewModel.LJIJJ(ditoViewModelEW, null, c1908380zeT, null, null, 29);
        PV().LJJJJZI(1, "send_request").setValue(new JSONObject());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) throws JSONException {
        CustomBottomBehavior customBottomBehavior;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if ((poiSettingLIZ == null || !Intrinsics.areEqual(poiSettingLIZ.LJII(), Boolean.FALSE)) && NW(false) != NW(true)) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
            if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
                this.P0.put(Integer.valueOf(getPeekHeight()), Integer.valueOf(customBottomBehavior.o));
                this.L0 = 0;
                int peekHeight = getPeekHeight();
                customBottomBehavior.LJIJ(peekHeight, false);
                Integer num = (Integer) ((LinkedHashMap) this.P0).get(Integer.valueOf(peekHeight));
                if (num != null && num.intValue() >= 0) {
                    customBottomBehavior.LJIIZILJ(num.intValue());
                }
                MutableLiveData mutableLiveDataLJJJJZI = PV().LJJJJZI(1, "event_change_configuration");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("peek_height", peekHeight);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.fra.poi20", "ocon22cha1", "org/json/JSONException", ProfileManager.VERSION);
                    HostServiceUtilsKt.LIZ().LIZ(e);
                }
                mutableLiveDataLJJJJZI.setValue(jSONObject);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        boolean zShouldOpenGoodsDetailAuto;
        String str2;
        Integer numValueOf;
        String string;
        C1907340zcn c1907340zcnLIZIZ;
        C1907340zcn c1907340zcnLIZIZ2;
        C1913970znU c1913970znULJ;
        PoiBundle poiBundle;
        Integer num;
        Boolean bool;
        Integer numValueOf2 = null;
        if (bundle != null) {
            for (String str3 : this.f8039X) {
                Object obj = bundle.get(str3);
                if (obj != null) {
                    eW().A.putIfAbsent(str3, obj);
                }
            }
            for (String str4 : this.f8040Y) {
                Object obj2 = bundle.get(str4);
                if (obj2 != null) {
                    eW().C.putIfAbsent(str4, obj2.toString());
                }
            }
            Object obj3 = bundle.get("isFullPageFragment");
            if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
                boolean zBooleanValue = bool.booleanValue();
                C1913900znN c1913900znNLW = LW();
                if (c1913900znNLW != null) {
                    c1913900znNLW.LIZIZ = zBooleanValue;
                }
            }
            Object obj4 = bundle.get("poiPageStyle");
            if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                int iIntValue = num.intValue();
                C1913900znN c1913900znNLW2 = LW();
                if (c1913900znNLW2 != null) {
                    c1913900znNLW2.LIZ = iIntValue;
                }
            }
        }
        super.onCreate(bundle);
        C207611165u.LIZIZ(this);
        InterfaceC1914350zo6 interfaceC1914350zo6LJJJIL = HostServiceUtilsKt.LJJJIL();
        Object obj5 = eW().B.get("biz_code");
        if (obj5 instanceof String) {
            str = (String) obj5;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null && ((poiBundle = getPoiBundle()) == null || (str = poiBundle.bizCode) == null)) {
            str = "";
        }
        interfaceC1914350zo6LJJJIL.LIZIZ(str, new ALambdaS921S0100000_37(this, 267));
        PoiBundle poiBundle2 = getPoiBundle();
        if (poiBundle2 != null) {
            zShouldOpenGoodsDetailAuto = poiBundle2.shouldOpenGoodsDetailAuto();
        } else {
            zShouldOpenGoodsDetailAuto = false;
        }
        this.u1 = new PoiChunkLoadStrategyHelper(this, zShouldOpenGoodsDetailAuto);
        if (!((Boolean) RemoveBtmSettings.LIZ.getValue()).booleanValue()) {
            C1015820cQr.LIZLLL(this, "a2552.b8562");
        }
        PoiBundle poiBundle3 = getPoiBundle();
        if (poiBundle3 == null || (str2 = poiBundle3.bizCode) == null) {
            str2 = "unknown";
        }
        C1015820cQr.LJ(this, str2);
        InterfaceC1913920znP interfaceC1913920znP = this.Z;
        if (interfaceC1913920znP != null && interfaceC1913920znP.LJ() != null) {
            eW().h.LIZIZ(new C1908920zfL());
        }
        eW().h.LIZIZ(new PoiDetailBizContainerViewProvider());
        InterfaceC1913920znP interfaceC1913920znP2 = this.Z;
        if (interfaceC1913920znP2 != null && (c1913970znULJ = interfaceC1913920znP2.LJ()) != null) {
            eW().i.LIZIZ(c1913970znULJ.LIZ(eW()));
        }
        eW().i.LIZIZ(new PoiDetailBizContainerActionProvider(eW()));
        InterfaceC1913920znP interfaceC1913920znP3 = this.Z;
        if (interfaceC1913920znP3 != null && (c1907340zcnLIZIZ2 = interfaceC1913920znP3.LIZIZ()) != null) {
            c1907340zcnLIZIZ2.LIZ(getContext());
        }
        InterfaceC1913920znP interfaceC1913920znP4 = this.Z;
        if (interfaceC1913920znP4 != null && (c1907340zcnLIZIZ = interfaceC1913920znP4.LIZIZ()) != null) {
            c1907340zcnLIZIZ.LIZLLL(getPoiBundle());
        }
        ConcurrentHashMap<String, String> concurrentHashMap = eW().C;
        StringBuilder sb = StringBuilderCache.get();
        if (bundle != null && (string = bundle.getString("from_save_instance_state")) != null) {
            str5 = string;
        }
        sb.append(str5);
        sb.append(", current:savedInstanceStateSize: ");
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", argumentsSize: ");
        Bundle arguments = getArguments();
        if (arguments != null) {
            numValueOf2 = Integer.valueOf(arguments.size());
        }
        sb.append(numValueOf2);
        sb.append(", ditoVMParamsMapSize: ");
        sb.append(eW().A.size());
        sb.append(", ditoVMExceptionExtDataSize: ");
        sb.append(eW().C.size());
        concurrentHashMap.put("from_save_instance_state", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Integer numValueOf;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("argumentsSize: ");
        Bundle arguments = getArguments();
        if (arguments != null) {
            numValueOf = Integer.valueOf(arguments.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ditoVMParamsMapSize: ");
        sb.append(eW().A.size());
        sb.append(", ditoVMExceptionExtDataSize: ");
        sb.append(eW().C.size());
        outState.putString("from_save_instance_state", StringBuilderCache.release(sb));
        for (String str : this.f8039X) {
            if (!outState.containsKey(str) && eW().A.containsKey(str)) {
                try {
                    C1290520jZv.LIZ(outState, str, eW().A.get(str));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.p.fra.poi20", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        for (String str2 : this.f8040Y) {
            if (!outState.containsKey(str2) && eW().C.containsKey(str2)) {
                try {
                    C1290520jZv.LIZ(outState, str2, eW().C.get(str2));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.p.fra.poi20", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null) {
            z = c1913900znNLW.LIZIZ;
        } else {
            z = false;
        }
        C1290520jZv.LIZ(outState, "isFullPageFragment", Boolean.valueOf(z));
        C1913900znN c1913900znNLW2 = LW();
        if (c1913900znNLW2 != null) {
            i = c1913900znNLW2.LIZ;
        } else {
            i = 1;
        }
        C1290520jZv.LIZ(outState, "poiPageStyle", Integer.valueOf(i));
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void CV(C1909660zgX requestBean) throws JSONException {
        String str;
        String bizCode;
        Object obj;
        String str2;
        String pageKey;
        Map<String, Object> data;
        C1907340zcn c1907340zcnLIZIZ;
        PoiStruct poiStruct;
        PoiExtension poiExtension;
        List<PoiPhoto> list;
        int size;
        int i;
        PoiExtension poiExtension2;
        PoiImageUrlModel poiImageUrlModel;
        PoiExtension poiExtension3;
        List<PoiPhoto> list2;
        PoiPhoto poiPhoto;
        C1917970ztw c1917970ztw;
        PoiDetail poiDetailMW;
        C1918000ztz c1918000ztz;
        PoiBundle poiBundle;
        String str3;
        String serviceType;
        String productType;
        String productBizline;
        String str4;
        String productBizline2;
        String str5;
        String productType2;
        String str6;
        String serviceType2;
        String bizCode2;
        PoiDetail poiDetail;
        PoiExtension poiExtension4;
        PoiOverseasStruct poiOverseasStruct;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        String str7 = null;
        if (!((Boolean) this.V0.getValue()).booleanValue() && !this.b1) {
            Object obj2 = eW().A.get("poi_detail");
            if (!(obj2 instanceof PoiDetail) || (poiDetail = (PoiDetail) obj2) == null || (poiExtension4 = poiDetail.poiExtension) == null || (poiOverseasStruct = poiExtension4.overseasStruct) == null || !Intrinsics.areEqual(poiOverseasStruct.isOverseasUser(), Boolean.TRUE)) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    HostServiceUtilsKt.LJJIIZI().LJII(activity, new ALambdaS868S0100000_37(this, 202), AFLambdaS335S0000000_37.get$arr$(265));
                }
                this.b1 = true;
            }
        }
        PoiBundle poiBundle2 = getPoiBundle();
        if (poiBundle2 != null) {
            str = poiBundle2.bizCode;
        } else {
            str = null;
        }
        DitoPageInfo ditoPageInfo = requestBean.LIZIZ;
        String str8 = "";
        if (ditoPageInfo == null || (bizCode = ditoPageInfo.getBizCode()) == null) {
            bizCode = "";
        }
        if (TextUtils.isEmpty(bizCode)) {
            C1907050zcK.LIZIZ(this, "post_biz_code_empty", MapsKt__MapsKt.emptyMap());
        } else if (TextUtils.isEmpty(str)) {
            C1907050zcK.LIZIZ(this, "pre_biz_code_empty", MapsKt__MapsKt.emptyMap());
            C1913970znU c1913970znULJ = C1908180ze9.LIZ(bizCode).LJ();
            c1913970znULJ.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            eW().l.LIZIZ(arrayList);
            eW().h.LIZIZ(new C1908920zfL());
            eW().i.LIZIZ(c1913970znULJ.LIZ(eW()));
        } else if (!Intrinsics.areEqual(bizCode, str)) {
            C1907050zcK.LIZIZ(this, "post_biz_code_not_same", MapsKt__MapsKt.emptyMap());
            C1913970znU c1913970znULJ2 = C1908180ze9.LIZ(bizCode).LJ();
            c1913970znULJ2.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
            eW().l.LIZIZ(arrayList2);
            eW().h.LIZIZ(new C1908920zfL());
            eW().i.LIZIZ(c1913970znULJ2.LIZ(eW()));
        }
        DitoPageInfo ditoPageInfo2 = requestBean.LIZIZ;
        if (ditoPageInfo2 != null && (bizCode2 = ditoPageInfo2.getBizCode()) != null) {
            str8 = bizCode2;
        }
        Object obj3 = eW().A.get("poi_enter_method_model");
        if ((obj3 instanceof C1917970ztw) && (c1917970ztw = (C1917970ztw) obj3) != null && (poiDetailMW = MW()) != null && (c1918000ztz = c1917970ztw.LIZ) != null && (poiBundle = c1918000ztz.LIZJ) != null) {
            poiBundle.poiName = poiDetailMW.getPoiName();
            PoiBundle poiBundle3 = c1918000ztz.LIZJ;
            poiBundle3.poiDeviceDistance = poiDetailMW.poiDistanceBury;
            poiBundle3.isIntentionPage = String.valueOf(poiDetailMW.isIntentionPage);
            PoiBundle poiBundle4 = c1918000ztz.LIZJ;
            poiBundle4.hasMpSpu = poiDetailMW.hasMpSpu;
            String str9 = c1918000ztz.LIZJ.lifeExtraInfo;
            if (str9 == null) {
                str9 = "{}";
            }
            JSONObject jSONObject = new JSONObject(str9);
            if (poiDetailMW.isCollected()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.put("is_favorite_poi", str3);
            String str10 = c1918000ztz.LIZJ.previousPagePoiBackendType;
            if (str10 == null || str10.length() <= 0) {
                str10 = null;
            }
            jSONObject.put("previous_page_poi_backend_type", str10);
            String str11 = c1918000ztz.LIZJ.fromGroupId;
            if (!TextUtils.isEmpty(str11)) {
                jSONObject.put("from_group_id", str11);
            }
            poiBundle4.lifeExtraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            InterfaceC1493080oqd interfaceC1493080oqdLJJJJL = HostServiceUtilsKt.LJJJJL();
            String str12 = c1918000ztz.LIZJ.sessionId;
            Intrinsics.checkNotNullExpressionValue(str12, "poiBundle.sessionId");
            interfaceC1493080oqdLJJJJL.LJI(str12, MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_extra_info", c1918000ztz.LIZJ.lifeExtraInfo), TuplesKt.to("city_info", poiDetailMW.getCityCode())), null);
            c1918000ztz.LIZJ.isCollected = Boolean.valueOf(poiDetailMW.isCollected());
            PoiStruct poiStruct2 = poiDetailMW.poiStruct;
            c1918000ztz.LJ = poiStruct2;
            if (poiStruct2 != null) {
                PoiBundle poiBundle5 = c1918000ztz.LIZJ;
                poiBundle5.poiType = poiStruct2.typeCode;
                poiBundle5.backendType = poiStruct2.getBackendTypeCode();
                poiBundle5.cityCode = poiStruct2.getCityCode();
                PoiExtJsonStruct poiExtJsonStruct = poiStruct2.poiJsonStruct;
                if (poiExtJsonStruct != null) {
                    serviceType = poiExtJsonStruct.getServiceType();
                } else {
                    serviceType = null;
                }
                if (C028N.LIZ(serviceType) && ((str6 = poiBundle5.serviceType) == null || str6.length() == 0)) {
                    PoiExtJsonStruct poiExtJsonStruct2 = poiStruct2.poiJsonStruct;
                    if (poiExtJsonStruct2 != null) {
                        serviceType2 = poiExtJsonStruct2.getServiceType();
                    } else {
                        serviceType2 = null;
                    }
                    poiBundle5.serviceType = serviceType2;
                }
                poiBundle5.isCollected = Boolean.valueOf(poiDetailMW.isCollected());
                PoiExtJsonStruct poiExtJsonStruct3 = poiStruct2.poiJsonStruct;
                if (poiExtJsonStruct3 != null) {
                    productType = poiExtJsonStruct3.getProductType();
                } else {
                    productType = null;
                }
                if (C028N.LIZ(productType) && ((str5 = poiBundle5.productTypeString) == null || str5.length() == 0)) {
                    PoiExtJsonStruct poiExtJsonStruct4 = poiStruct2.poiJsonStruct;
                    if (poiExtJsonStruct4 != null) {
                        productType2 = poiExtJsonStruct4.getProductType();
                    } else {
                        productType2 = null;
                    }
                    poiBundle5.productTypeString = productType2;
                }
                PoiExtJsonStruct poiExtJsonStruct5 = poiStruct2.poiJsonStruct;
                if (poiExtJsonStruct5 != null) {
                    productBizline = poiExtJsonStruct5.getProductBizline();
                } else {
                    productBizline = null;
                }
                if (C028N.LIZ(productBizline) && ((str4 = poiBundle5.productBizline) == null || str4.length() == 0)) {
                    PoiExtJsonStruct poiExtJsonStruct6 = poiStruct2.poiJsonStruct;
                    if (poiExtJsonStruct6 != null) {
                        productBizline2 = poiExtJsonStruct6.getProductBizline();
                    } else {
                        productBizline2 = null;
                    }
                    poiBundle5.productBizline = productBizline2;
                }
            }
        }
        PoiBundle poiBundle6 = getPoiBundle();
        if (poiBundle6 != null) {
            PoiDetail poiDetailMW2 = MW();
            if (poiDetailMW2 != null && (poiExtension3 = poiDetailMW2.poiExtension) != null && (list2 = poiExtension3.photos) != null && (poiPhoto = (PoiPhoto) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                poiImageUrlModel = poiPhoto.picMedium;
            } else {
                poiImageUrlModel = null;
            }
            poiBundle6.firstHeadImg = poiImageUrlModel;
        }
        PoiBundle poiBundle7 = getPoiBundle();
        if (poiBundle7 != null) {
            PoiDetail poiDetailMW3 = MW();
            if (poiDetailMW3 != null && (poiExtension2 = poiDetailMW3.poiExtension) != null) {
                size = poiExtension2.picTotalCount;
            } else {
                PoiDetail poiDetailMW4 = MW();
                if (poiDetailMW4 != null && (poiExtension = poiDetailMW4.poiExtension) != null && (list = poiExtension.photos) != null) {
                    size = list.size();
                }
                i = 0;
                poiBundle7.poiPicStatus = i;
            }
            if (size > 0) {
                i = 1;
            } else {
                i = 0;
            }
            poiBundle7.poiPicStatus = i;
        }
        PoiBundle poiBundle8 = getPoiBundle();
        if (poiBundle8 != null) {
            PoiDetail poiDetailMW5 = MW();
            if (poiDetailMW5 != null) {
                poiStruct = poiDetailMW5.poiStruct;
            } else {
                poiStruct = null;
            }
            poiBundle8.poiStruct = poiStruct;
        }
        PoiBundle poiBundle9 = getPoiBundle();
        if (poiBundle9 != null) {
            poiBundle9.bizCode = str8;
        }
        InterfaceC1913920znP interfaceC1913920znP = this.Z;
        if (interfaceC1913920znP != null && (c1907340zcnLIZIZ = interfaceC1913920znP.LIZIZ()) != null) {
            c1907340zcnLIZIZ.LIZLLL(getPoiBundle());
        }
        DitoPageInfo ditoPageInfo3 = requestBean.LIZIZ;
        if (ditoPageInfo3 != null && (data = ditoPageInfo3.getData()) != null) {
            obj = data.get("end_chunk_for_FMP");
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            this.T1 = true;
        }
        TW();
        DitoPageInfo ditoPageInfo4 = eW().f;
        if (ditoPageInfo4 != null && (pageKey = ditoPageInfo4.getPageKey()) != null && !TextUtils.isEmpty(pageKey)) {
            MutableLiveData mutableLiveDataLJJJJZI = PV().LJJJJZI(1, "dito_fps_update_property");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "sub_page");
            jSONObject2.put("value", pageKey);
            mutableLiveDataLJJJJZI.setValue(jSONObject2);
        }
        DitoDataCenter ditoDataCenterPV = PV();
        PoiBundle poiBundle10 = getPoiBundle();
        if (poiBundle10 != null) {
            str2 = poiBundle10.backendType;
        } else {
            str2 = null;
        }
        C1907050zcK.LIZJ(ditoDataCenterPV, "poi_backend_type", str2);
        DitoDataCenter ditoDataCenterPV2 = PV();
        PoiBundle poiBundle11 = getPoiBundle();
        if (poiBundle11 != null) {
            str7 = poiBundle11.bizCode;
        }
        C1907050zcK.LIZJ(ditoDataCenterPV2, "biz_code", str7);
        PoiBundle poiBundle12 = getPoiBundle();
        if (poiBundle12 != null && poiBundle12.shouldOpenGoodsDetailAuto() && !this.v1 && C1906630zbe.LIZ() >= 5) {
            PoiChunkLoadStrategyHelper poiChunkLoadStrategyHelper = this.u1;
            if (poiChunkLoadStrategyHelper != null) {
                ((InterfaceC1913990znW) poiChunkLoadStrategyHelper.LJI.getValue()).LIZ(poiChunkLoadStrategyHelper.LIZ, requestBean, false, new ALambdaS510S0200000_37(this, requestBean, 44));
                return;
            }
            return;
        }
        super.CV(requestBean);
    }

    @Override // X.InterfaceC1913150zmA
    public final void M2(Map traceDataMap, DitoViewModel ditoViewModel) {
        String poiId;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle == null || (poiId = poiBundle.poiId) == null) {
            PoiDetail poiDetailMW = MW();
            if (poiDetailMW != null) {
                poiId = poiDetailMW.getPoiId();
            } else {
                poiId = null;
            }
        }
        traceDataMap.put("poi_id", poiId);
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, X.InterfaceC1917770ztc
    public final void q1(Uri.Builder schema, Bundle args) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(args, "args");
        super.q1(schema, args);
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null) {
            schema.appendQueryParameter("modal_view_style", String.valueOf(c1913900znNLW.LIZ));
            schema.appendQueryParameter("modal_view_ratio", String.valueOf(c1913900znNLW.LIZJ));
            if (c1913900znNLW.LJ == null) {
                schema.appendQueryParameter("disable_video_scale", ProfileManager.VERSION);
            }
            schema.appendQueryParameter("key_user_manual_pause", String.valueOf(eW().A.get("key_user_manual_pause")));
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String str;
        String str2;
        String str3;
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif;
        DialogWithWindowVisibility dialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null && c1913900znNLW.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        String str4 = null;
        if (!z && (dialogInterfaceOnCancelListenerC1334380kif = this.M) != null && (dialog = dialogInterfaceOnCancelListenerC1334380kif.getDialog()) != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0znL
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent != null && keyEvent.getAction() == 0) {
                        this.a.eW().A.put("quitMobStatus", "click_return_button");
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.a.gW();
                        if (abstractInteractBehaviorGW != null && this.a.isVisible()) {
                            abstractInteractBehaviorGW.setState(5);
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
        if (abstractInteractBehaviorGW != null) {
            abstractInteractBehaviorGW.d = 2;
        }
        C1915940zqf<Pair<Integer, Integer>> c1915940zqfLJJLL = PV().LJJLL();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "viewLifecycleOwner");
        c1915940zqfLJJLL.observe(viewLifecycleOwner, new AObserverS267S0100000_37(this, 118));
        C1913900znN c1913900znNLW2 = LW();
        if (c1913900znNLW2 == null || !c1913900znNLW2.LIZ()) {
            PV().LJJJJI().observe(this, new AObserverS261S0100000_31(this, 17));
        }
        PV().LJJJJZI(1, "status_bar_font_dark").observe(getViewLifecycleOwner(), new AObserverS267S0100000_37(this, 119));
        PV().LJLJJL().observe(this, new AObserverS267S0100000_37(this, 120));
        PV().LJJJJZI(1, "event_change_half_expand_offset").observe(getViewLifecycleOwner(), new AObserverS267S0100000_37(this, BuildConfig.VERSION_CODE));
        PV().LJJJJZI(1, "lynx_fmp_live_data").observe(getViewLifecycleOwner(), new AObserverS267S0100000_37(this, 122));
        DitoDataCenter ditoDataCenterPV = PV();
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            str = poiBundle.backendType;
        } else {
            str = null;
        }
        C1907050zcK.LIZJ(ditoDataCenterPV, "poi_backend_type", str);
        DitoDataCenter ditoDataCenterPV2 = PV();
        PoiBundle poiBundle2 = getPoiBundle();
        if (poiBundle2 != null) {
            str2 = poiBundle2.bizCode;
        } else {
            str2 = null;
        }
        C1907050zcK.LIZJ(ditoDataCenterPV2, "biz_code", str2);
        PoiBundle poiBundle3 = getPoiBundle();
        if ((poiBundle3 == null || (str3 = poiBundle3.sessionId) == null) && (str3 = this.p1) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
        } else {
            str4 = str3;
        }
        C16UC.LIZIZ(str4, true);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C16PW c16pwLJI;
        boolean z;
        boolean z2;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        ViewGroup viewGroup2 = null;
        if (this.A == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f93);
            } else {
                frameLayout = null;
            }
            this.A = frameLayout;
        }
        FrameLayout frameLayout2 = this.A;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        InterfaceC1913920znP interfaceC1913920znP = this.Z;
        if (interfaceC1913920znP != null && (c16pwLJI = interfaceC1913920znP.LJI()) != null) {
            DitoDataCenter ditoDataCenterPV = PV();
            if (viewOnCreateView instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewOnCreateView;
            }
            C1913900znN c1913900znNLW = LW();
            if (c1913900znNLW != null && c1913900znNLW.LJIIIIZZ) {
                z = true;
            } else {
                z = false;
            }
            C1913900znN c1913900znNLW2 = LW();
            if (c1913900znNLW2 != null && c1913900znNLW2.LIZ == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c16pwLJI.LIZJ(ditoDataCenterPV, viewGroup2, this, z, z2);
        }
        return viewOnCreateView;
    }
}
