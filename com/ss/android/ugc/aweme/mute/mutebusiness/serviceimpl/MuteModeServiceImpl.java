package com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl;

import X.AbstractC2250051CvI;
import X.AbstractC814770Vqy;
import X.C02JK;
import X.C0HU0;
import X.C0L1Y;
import X.C0XXW;
import X.C1DV8;
import X.C20297314Nk;
import X.C2249941Cv7;
import X.C2249951Cv8;
import X.C2250011CvE;
import X.C2250091CvM;
import X.C2250101CvN;
import X.C411530Fy8;
import X.InterfaceC1277160jEN;
import X.InterfaceC2249851Cuy;
import X.InterfaceC2250071CvK;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.experiment.FeedRightAreaZoomInAB;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.IMuteRemindManager;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.legotask.MuteOpenDouyinLegoTask;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteExternalEventListenersManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteFunctionSwitchManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteGuidePopViewManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteModeSpecialSceneManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteModeKeepBackgroundMediaSetting;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinApplyOnAccessibilitySettings;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverPresenter;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.uimodule.FeedMuteCoverModule;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStatusReportUtils;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils;
import com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class MuteModeServiceImpl implements IMuteModeService {
    public static volatile MuteModeServiceImpl LIZIZ;
    public boolean LIZ;

    public static MuteModeServiceImpl LJJI() {
        if (LIZIZ == null) {
            synchronized (MuteModeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MuteModeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final InterfaceC1277160jEN LJI() {
        return MuteExternalEventListenersManager.a;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final C1DV8 LJIIIIZZ() {
        return new C1DV8() { // from class: X.1CYt
            @Override // X.C1DV8
            public final void LIZ() {
            }

            @Override // X.C1DV8
            public final boolean LIZIZ() {
                C2236511CYs.LIZ.getClass();
                return C2236511CYs.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final Class<?> LJIIL() {
        return C0XXW.class;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final IMuteRemindManager getMuteRemindManager() {
        return MuteRemindManager.a;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJII() {
        return MuteFunctionSwitchManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIIJ() {
        return MuteOpenDouyinApplyOnAccessibilitySettings.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final Object LJIILLIIL() {
        return new AbstractC814770Vqy() { // from class: X.0Vqf
            @Override // X.AbstractC814770Vqy
            public final void LJIIIZ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                MuteModeService.LIZIZ.LJIJI(1, root);
            }

            @Override // X.AbstractC814770Vqy
            public final void LJIIJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                MuteModeService.LIZIZ.LJIJI(2, root);
            }

            @Override // X.AbstractC814770Vqy
            public final void LIZLLL(PadUISizeChangeFrom from, final View root) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(root, "root");
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
                if (viewLJIIZILJ != null && from == PadUISizeChangeFrom.VIEW_CREATED) {
                    viewLJIIZILJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vqj
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            int i9;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            int width = view.getWidth() / 2;
                            Intrinsics.checkNotNull(view);
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                i9 = marginLayoutParams.rightMargin;
                            } else {
                                i9 = 0;
                            }
                            int i10 = width + i9;
                            int i11 = LargeScreenRightSizeHelper.LIZ;
                            int iRoundToInt = i10 - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LargeScreenRightSizeHelper.LIZJ(C814870Vr8.LIZIZ(root.getHeight()).getContent().LIZIZ, 6), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2);
                            UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.rvy, root), Integer.valueOf(iRoundToInt), null);
                            IMExtKt.LJIILJJIL(UiSizeChangeExtKt.LJIIZILJ(R.id.rvx, root), iRoundToInt);
                        }
                    });
                }
                UiSizeChangeExtKt.LJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rvr, root), null, null, null, Float.valueOf(0.0f));
                UiSizeChangeExtKt.LJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rvx, root), null, null, null, Float.valueOf(0.0f));
            }

            @Override // X.AbstractC814770Vqy
            public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
                float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 6);
                float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 7);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rvu);
                if (textView != null) {
                    UiSizeChangeExtKt.LJIIJJI(textView, null, Float.valueOf(fLIZJ), 1);
                    textView.setTextSize(1, 11.0f);
                }
                UiSizeChangeExtKt.LJIIJJI(UiSizeChangeExtKt.LJIIZILJ(R.id.rvx, root), null, Float.valueOf(fLIZJ), 1);
                UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rvr, root), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
                UiSizeChangeExtKt.LIZJ(root, R.id.rvp, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
                UiSizeChangeExtKt.LIZLLL(root, R.id.rvo, Float.valueOf(20.0f), Float.valueOf(20.0f), fLIZJ2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIJJ() {
        boolean z = C411530Fy8.LIZ;
        return C411530Fy8.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIL() {
        C2249941Cv7 c2249941Cv7 = C2249941Cv7.a;
        return C2249941Cv7.b;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIJJLI() {
        return ((Boolean) MuteModeKeepBackgroundMediaSetting.LIZ.getValue()).booleanValue();
    }

    public static IMuteModeService LJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMuteModeService.class, false);
        if (serviceFromMap != null) {
            return (IMuteModeService) serviceFromMap;
        }
        return LJJI();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LIZIZ() {
        if (isMuteExperimentOpen()) {
            MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
            if (MuteModeUtils.LJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LIZLLL() {
        if (isMuteExperimentOpen()) {
            MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
            if (MuteModeUtils.LJFF()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final List<LegoTask> createAppLaunchLegoTask() {
        ALog.i("mute_open_douyin", "create mute open douyin lego task");
        return CollectionsKt__CollectionsJVMKt.listOf(new MuteOpenDouyinLegoTask());
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LIZJ() {
        MuteGuidePopViewManager.d = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter home trigger finish time: ");
        sb.append(MuteGuidePopViewManager.d);
        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIILJJIL() {
        C2249941Cv7 c2249941Cv7 = C2249941Cv7.a;
        if (C2249941Cv7.b) {
            C2249941Cv7.LIZ();
            return;
        }
        C2249951Cv8.d = true;
        MuteRemindManager.a.getClass();
        MuteRemindManager.b = true;
        C2250011CvE.LIZ(true, null, 10, Boolean.FALSE);
        C2250101CvN.LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean isMuteExperimentOpen() {
        if (!this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mute experiment open status is ");
            boolean z = C0HU0.LIZ;
            sb.append(C0HU0.LIZ);
            sb.append(" in MuteModeServiceImpl");
            ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
            this.LIZ = true;
        }
        boolean z2 = C0HU0.LIZ;
        return C0HU0.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final QUIModule LJFF(boolean z) {
        return new FeedMuteCoverModule(z);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIILIIL(String[] channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CvM] */
    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIJ(boolean z) {
        C2250091CvM c2250091CvM = MuteModeSpecialSceneManager.LIZ;
        if (z) {
            if (MuteModeSpecialSceneManager.LIZ == null) {
                MuteModeSpecialSceneManager.LIZ = new InterfaceC2250071CvK() { // from class: X.1CvM
                    @Override // X.InterfaceC2250071CvK
                    public final int LIZ() {
                        return 20;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC2250081CvL
                    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final int LIZLLL() {
                        return 6;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final String getSceneId() {
                        return "DouyinMusicPlaying";
                    }
                };
            }
            VoiceSceneUtils.LIZ.LIZ(MuteModeSpecialSceneManager.LIZ);
            return;
        }
        VoiceSceneUtils.LIZ.LIZIZ(MuteModeSpecialSceneManager.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJ(int i) {
        if (i != 24 && i != 25) {
            return false;
        }
        Iterator it = ((Set) MuteExternalEventListenersManager.h.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2249851Cuy) it.next()).LIZ(i);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void addMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener) {
        synchronized (C20297314Nk.LIZ) {
            if (iMuteModeChangeListener != null) {
                CopyOnWriteArrayList<IMuteModeChangeListener> copyOnWriteArrayList = C20297314Nk.LIZIZ;
                if (!copyOnWriteArrayList.contains(iMuteModeChangeListener)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add a new callback ");
                    sb.append(iMuteModeChangeListener);
                    ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
                    copyOnWriteArrayList.add(iMuteModeChangeListener);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void removeMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener) {
        synchronized (C20297314Nk.LIZ) {
            if (iMuteModeChangeListener != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove a callback ");
                sb.append(iMuteModeChangeListener);
                ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
                C20297314Nk.LIZIZ.remove(iMuteModeChangeListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final QIPresenter LJIILL(boolean z, C0L1Y c0l1y) {
        return new FeedMuteCoverPresenter(z, c0l1y);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LIZ(String msg, String[] channel) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(channel, "channel");
        C02JK.LIZIZ(msg, channel);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIJI(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Float fValueOf = Float.valueOf(9.0f);
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mute zoom in error, type: ");
                sb.append(i);
                CrashlyticsWrapper.log(6, "FeedMuteZoomInHelper", StringBuilderCache.release(sb));
                return;
            }
            UiSizeChangeExtKt.LIZJ(view, R.id.rvy, fValueOf, null);
            return;
        }
        UiSizeChangeExtKt.LIZJ(view, R.id.rvy, fValueOf, null);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIZILJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mute zoom in error, type: ");
                sb.append(i);
                sb.append(", ab type :");
                sb.append(FeedRightAreaZoomInAB.LIZ());
                CrashlyticsWrapper.log(6, "FeedMuteZoomInHelper", StringBuilderCache.release(sb));
                return;
            }
            Float fValueOf = Float.valueOf(16.5f);
            UiSizeChangeExtKt.LIZJ(view, R.id.rvy, fValueOf, null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvu);
            Float fValueOf2 = Float.valueOf(34.0f);
            if (textView != null) {
                UiSizeChangeExtKt.LJIIJJI(textView, null, fValueOf2, 1);
                textView.setTextSize(1, 11.0f);
            }
            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.rvx, view);
            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, null, fValueOf2, 1);
            UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, null, fValueOf, null);
            UiSizeChangeExtKt.LIZJ(view, R.id.rvq, Float.valueOf(67.0f), null);
            UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rvr, view), fValueOf2, fValueOf2);
            UiSizeChangeExtKt.LIZJ(view, R.id.rvp, fValueOf2, fValueOf2);
            UiSizeChangeExtKt.LIZJ(view, R.id.rvo, Float.valueOf(18.0f), Float.valueOf(18.0f));
            return;
        }
        Float fValueOf3 = Float.valueOf(14.5f);
        UiSizeChangeExtKt.LIZJ(view, R.id.rvy, fValueOf3, null);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvu);
        Float fValueOf4 = Float.valueOf(36.0f);
        if (textView2 != null) {
            UiSizeChangeExtKt.LJIIJJI(textView2, null, fValueOf4, 1);
            textView2.setTextSize(1, 11.0f);
        }
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.rvx, view);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, null, fValueOf4, 1);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, null, null, fValueOf3, null);
        UiSizeChangeExtKt.LIZJ(view, R.id.rvq, Float.valueOf(65.0f), null);
        UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rvr, view), fValueOf4, fValueOf4);
        UiSizeChangeExtKt.LIZJ(view, R.id.rvp, fValueOf4, fValueOf4);
        UiSizeChangeExtKt.LIZJ(view, R.id.rvo, Float.valueOf(20.0f), Float.valueOf(20.0f));
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIIZ(int i, Boolean bool, final String enterMethod) {
        String curUserId;
        String curUserId2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Lazy lazy = MuteFunctionSwitchManager.LIZ;
        IAccountUserService iAccountUserService = (IAccountUserService) MuteFunctionSwitchManager.LIZ.getValue();
        if (iAccountUserService == null || (curUserId = iAccountUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Keva keva = MuteStoreUtils.LIZ;
                    MuteStoreUtils.LIZLLL(0, curUserId);
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        final String str = "off";
                        new AbstractC2250051CvI(str, enterMethod) { // from class: X.1CvG
                            public final String LIZIZ;
                            public final String LIZJ;
                            public final String LIZLLL;
                            public final boolean LJ;

                            @Override // X.AbstractC2250051CvI
                            public final String LIZIZ() {
                                return this.LIZLLL;
                            }

                            @Override // X.AbstractC2250051CvI
                            public final void LIZ() {
                                String str2;
                                this.LIZ.put("to_status", this.LIZIZ);
                                Map<String, String> map = this.LIZ;
                                if (this.LJ) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                map.put("is_accessibility_mode", str2);
                                this.LIZ.put("enter_method", this.LIZJ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(str, "mToStatus");
                                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                                this.LIZIZ = str;
                                this.LIZJ = enterMethod;
                                this.LIZLLL = "silence_mode_click";
                                this.LJ = C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                            }
                        }.LIZJ();
                        return;
                    }
                    return;
                }
                return;
            }
            Keva keva2 = MuteStoreUtils.LIZ;
            MuteStoreUtils.LIZLLL(1, curUserId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("have_set_mute");
            IAccountUserService iAccountUserService2 = (IAccountUserService) MuteStoreUtils.LIZIZ.getValue();
            if (iAccountUserService2 != null) {
                curUserId2 = iAccountUserService2.getCurUserId();
            } else {
                curUserId2 = null;
            }
            sb.append(curUserId2);
            MuteStoreUtils.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            }
            final String str2 = "on";
            new AbstractC2250051CvI(str2, enterMethod) { // from class: X.1CvG
                public final String LIZIZ;
                public final String LIZJ;
                public final String LIZLLL;
                public final boolean LJ;

                @Override // X.AbstractC2250051CvI
                public final String LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.AbstractC2250051CvI
                public final void LIZ() {
                    String str22;
                    this.LIZ.put("to_status", this.LIZIZ);
                    Map<String, String> map = this.LIZ;
                    if (this.LJ) {
                        str22 = ProfileManager.VERSION;
                    } else {
                        str22 = "0";
                    }
                    map.put("is_accessibility_mode", str22);
                    this.LIZ.put("enter_method", this.LIZJ);
                }

                {
                    Intrinsics.checkNotNullParameter(str2, "mToStatus");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    this.LIZIZ = str2;
                    this.LIZJ = enterMethod;
                    this.LIZLLL = "silence_mode_click";
                    this.LJ = C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                }
            }.LIZJ();
            return;
        }
        MuteStatusReportUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIJJI(boolean z, String str, Integer num, Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set mute status ");
        sb.append(z);
        sb.append(" from external");
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        C2250011CvE.LIZ(z, str, num, bool);
    }
}
