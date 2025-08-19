package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C03HQ;
import X.C1008860cFd;
import X.C1016520cRz;
import X.C1B2O;
import X.C278010AoG;
import X.C547560LSt;
import X.C5797027s;
import X.C5798027t;
import X.C635702Tg;
import X.C847503Cs;
import X.C972830bJW;
import X.C975750bOE;
import X.C976230bP0;
import X.C976240bP1;
import X.C977960bRn;
import X.C980660bW9;
import X.C981170bWy;
import X.C982030bYM;
import X.C983220baH;
import X.C987810bhg;
import X.C988470bik;
import X.C988970bjY;
import X.C989900bl3;
import X.C990460blx;
import X.C993790brK;
import X.C994220bs1;
import X.C994350bsE;
import X.C994360bsF;
import X.C995440btz;
import X.C995480bu3;
import X.C998170byO;
import X.C998180byP;
import X.InterfaceC1016070cRG;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC983780bbB;
import X.InterfaceC987220bgj;
import X.InterfaceC987320bgt;
import X.InterfaceC987890bho;
import X.InterfaceC988490bim;
import X.RunnableC987840bhj;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCommonHalfPreRequestConfig;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIPreProcessOpt;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DialogHelper implements InterfaceC987220bgj {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C990460blx LIZ;
    public final NearbyHalfDialogManager LIZIZ;
    public final NearbyPageType LIZJ;
    public boolean LIZLLL;
    public RunnableC987840bhj LJ;
    public final Lazy LJFF;
    public final MutableLiveData<Boolean> LJI;
    public final MutableLiveData<Boolean> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LJIIIIZZ() {
        if (!this.LIZLLL) {
            this.LIZIZ.LJI();
        }
    }

    public final boolean LIZLLL() {
        Boolean value = this.LJII.getValue();
        MutableLiveData<Boolean> mutableLiveData = this.LJII;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        return Intrinsics.areEqual(value, bool);
    }

    @Override // X.InterfaceC987220bgj
    public final void LIZ(String viewId) {
        String id;
        C994360bsF c994360bsFLJ;
        NearbyBottomDialogStruct nearbyBottomDialogStructG40;
        NearbyHalfScreenStruct halfScreen;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.LJIIIZ = true;
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.LIZ);
        Boolean boolValueOf = null;
        if (interfaceC987890bhoLIZ != null && (nearbyBottomDialogStructG40 = interfaceC987890bhoLIZ.g40()) != null && (halfScreen = nearbyBottomDialogStructG40.getHalfScreen()) != null) {
            id = halfScreen.getId();
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        if (DitoExtUtilsKt.isNotNullOrEmpty(id)) {
            InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.LIZ);
            if (interfaceC987320bgtLIZ != null) {
                boolValueOf = Boolean.valueOf(interfaceC987320bgtLIZ.ab0(id));
            }
            if (C547560LSt.LIZLLL(boolValueOf, false) && (c994360bsFLJ = C994350bsE.LJ(false, id, this.LIZ)) != null) {
                C635702Tg.LIZ(C976240bP1.LIZ(this.LIZ.a).r, new Pair(1, c994360bsFLJ));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    @Override // X.InterfaceC987220bgj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(org.json.JSONObject r30) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper.LIZIZ(org.json.JSONObject):void");
    }

    public final void LIZJ(final InterfaceC973680bKt pageContext, final NearbyDiamondVM nearbyDiamondVM) {
        MutableLiveData<HalfScreenDialogOpenParams> mutableLiveData;
        DiamondPositionComponent diamondPositionComponentLj0;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        if (pageContext.getFragment().getActivity() != null) {
            nearbyDiamondVM.u.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS496S0200000_23(this, pageContext, 8)));
            nearbyDiamondVM.v.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS496S0200000_23(this, pageContext, 9)));
            nearbyDiamondVM.w.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS496S0200000_23(this, pageContext, 10)));
            nearbyDiamondVM.k.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, pageContext, nearbyDiamondVM, 1)));
            nearbyDiamondVM.r.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, pageContext, nearbyDiamondVM, 2)));
            nearbyDiamondVM.s.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, pageContext, nearbyDiamondVM, 3)));
            nearbyDiamondVM.f7930t.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, pageContext, nearbyDiamondVM, 4)));
            nearbyDiamondVM.x.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, nearbyDiamondVM, pageContext, 5)));
            nearbyDiamondVM.y.observe(pageContext.getLifecycleOwner(), new Observer() { // from class: X.0bW8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C980660bW9 c980660bW9 = new C980660bW9(C989900bl3.LJIIIZ(this.a.LIZJ), C989900bl3.LIZLLL(this.a.LIZJ), 0);
                    if (obj instanceof DiamondPropsCacheData) {
                        c980660bW9.LJ = (DiamondPropsCacheData) obj;
                    } else if (obj instanceof String) {
                        c980660bW9.LIZLLL = (String) obj;
                    }
                    this.a.LJII(c980660bW9, pageContext.getFragment(), nearbyDiamondVM);
                }
            });
            nearbyDiamondVM.z.observe(pageContext.getLifecycleOwner(), new C03HQ(new ALambdaS246S0300000_23(this, pageContext, nearbyDiamondVM, 0)));
            InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(pageContext);
            if (interfaceC988490bimLIZ != null && (diamondPositionComponentLj0 = interfaceC988490bimLIZ.lj0()) != null) {
                Intrinsics.checkNotNullParameter(this, "listener");
                diamondPositionComponentLj0.LIZJ.add(this);
            }
            C1B2O fragment = pageContext.getFragment();
            C977960bRn c977960bRnLIZ = C976230bP0.LIZ(fragment);
            if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.f) != null) {
                mutableLiveData.observe(fragment, new C03HQ(new ALambdaS246S0300000_23(this, nearbyDiamondVM, fragment, 6)));
            }
        }
    }

    public NearbyC2DialogHelper(C990460blx lifecycleOwner, NearbyHalfDialogManager halfDialogManager, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(halfDialogManager, "halfDialogManager");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = halfDialogManager;
        this.LIZJ = pageType;
        this.LJFF = LazyKt__LazyJVMKt.lazy((NearbyC2DialogHelper$mHandler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NearbyC2DialogHelper$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJI = new MutableLiveData<>(Boolean.FALSE);
        this.LJII = new MutableLiveData<>(Boolean.TRUE);
    }

    public final void LJII(C980660bW9 c980660bW9, final C1B2O c1b2o, NearbyDiamondVM nearbyDiamondVM) {
        final NearbyC2BaseFragment nearbyC2BaseFragment;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        Integer numId1;
        DiamondPropsCacheData diamondPropsCacheData = c980660bW9.LJ;
        Object obj = diamondPropsCacheData;
        if (diamondPropsCacheData == null) {
            obj = c980660bW9.LIZLLL;
        }
        Integer numId12 = null;
        id = null;
        String id = null;
        if ((c1b2o instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) c1b2o) != null) {
            if (obj instanceof DiamondPropsCacheData) {
                DiamondPropsCacheData diamondPropsCacheData2 = (DiamondPropsCacheData) obj;
                InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.LIZ);
                if (interfaceC987320bgtLIZ != null) {
                    numId1 = interfaceC987320bgtLIZ.id1();
                } else {
                    numId1 = null;
                }
                LJFF(nearbyDiamondVM, c1b2o, C994350bsE.LIZ(diamondPropsCacheData2, null, numId1, nearbyC2BaseFragment.getContext()), c980660bW9.LIZIZ, c980660bW9.LIZ, null, 0);
                return;
            }
            if (!(obj instanceof String)) {
                return;
            }
            String str = (String) obj;
            str.toString();
            if (Intrinsics.areEqual(str, "top_tab_area")) {
                NearbyPageType nearbyPageType = this.LIZJ;
                nearbyC2BaseFragment.getContext();
                Pair pairLIZLLL = C994350bsE.LIZLLL(nearbyPageType, true);
                C994360bsF c994360bsF = (C994360bsF) pairLIZLLL.getFirst();
                Object second = pairLIZLLL.getSecond();
                LJFF(nearbyDiamondVM, c1b2o, c994360bsF, C989900bl3.LIZLLL(this.LIZJ), C989900bl3.LJIIIZ(this.LIZJ), null, 0);
                if (!Intrinsics.areEqual(second, Boolean.TRUE)) {
                    return;
                }
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0bW4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyPageType nearbyPageType2 = this.a.LIZJ;
                        nearbyC2BaseFragment.getContext();
                        C994360bsF c994360bsF2 = (C994360bsF) C994350bsE.LIZLLL(nearbyPageType2, false).getFirst();
                        FragmentActivity activity = c1b2o.getActivity();
                        if (activity == null) {
                            return;
                        }
                        C1009660cGv.LIZ(new C980600bW3(activity, c994360bsF2, this.a.LIZJ));
                    }
                }, 500L);
                return;
            }
            if (Intrinsics.areEqual(str, "life_header_tool_entrance")) {
                boolean z = !this.LJIIIZ;
                NearbyBottomDialogStruct nearbyBottomDialogStruct = c980660bW9.LIZ;
                if (nearbyBottomDialogStruct != null && (halfScreen2 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
                    id = halfScreen2.getId();
                }
                C994360bsF c994360bsFLJ = C994350bsE.LJ(z, id, this.LIZ);
                if (c994360bsFLJ == null) {
                    return;
                }
                LJFF(nearbyDiamondVM, c1b2o, c994360bsFLJ, C989900bl3.LIZLLL(this.LIZJ), c980660bW9.LIZ, null, 0);
                return;
            }
            NearbyPageType nearbyPageType2 = this.LIZJ;
            Context context = nearbyC2BaseFragment.getContext();
            InterfaceC987320bgt interfaceC987320bgtLIZ2 = C982030bYM.LIZIZ.LIZ(this.LIZ);
            if (interfaceC987320bgtLIZ2 != null) {
                numId12 = interfaceC987320bgtLIZ2.id1();
            }
            C994360bsF c994360bsFLIZJ = C994350bsE.LIZJ(null, nearbyPageType2, context, str, null, numId12);
            if (c994360bsFLIZJ == null) {
                return;
            }
            NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZJ);
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null && (halfScreen.getDataFrom() == 0 || halfScreen.getDataFrom() == 1)) {
                halfScreen.setDataFrom(5);
            }
            LJFF(nearbyDiamondVM, c1b2o, c994360bsFLIZJ, C989900bl3.LIZLLL(this.LIZJ), C989900bl3.LJIIIZ(this.LIZJ), null, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1B2O r16, com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r17, kotlin.Pair r18, com.google.gson.JsonObject r19, kotlin.jvm.functions.Function1 r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper.LJ(X.1B2O, com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM, kotlin.Pair, com.google.gson.JsonObject, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(NearbyDiamondVM nearbyDiamondVM, final Fragment fragment, C994360bsF c994360bsF, String str, NearbyBottomDialogStruct nearbyBottomDialogStruct, Integer num, int i) {
        String id;
        Integer style;
        NearbyHalfScreenStruct halfScreen;
        String strLIZ;
        NearbyHalfScreenStruct halfScreen2;
        String strLIZIZ;
        String enterMethod;
        String enterFrom;
        String str2;
        Map<String, String> trackParams;
        Integer style2;
        NearbyHalfScreenStruct halfScreen3;
        String id2;
        C1B2O fragment2;
        String strLJ;
        String contentUrl;
        Object objCreateFailure;
        Uri uriLIZ;
        GrouponCommonHalfPreRequestConfig grouponCommonHalfPreRequestConfigLIZ;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        InterfaceC980900bWX interfaceC980900bWXQy;
        String enterFrom2;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = nearbyBottomDialogStruct;
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.LIZJ);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LIZ();
        }
        if (nearbyBottomDialogStructLJIIIZ == null && (nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZJ)) == null) {
            C995440btz c995440btzLIZ = C995480bu3.LIZ(i, new ALambdaS907S0100000_23(c994360bsF, 62));
            C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
            NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZJ);
            if (nearbyHalfDialogMobHelperLIZ != null) {
                NearbyHalfDialogMobHelper.LJI(nearbyHalfDialogMobHelperLIZ, c995440btzLIZ, "undertake_data_cleared", null, null, null, false, 124);
                return;
            }
            return;
        }
        Object enterMethod2 = null;
        if (i == 0 || i == 1 || i == 2) {
            C998180byP c998180byPLIZIZ = C998170byO.LIZIZ("nearby_half_screen");
            NearbyHalfScreenStruct halfScreen4 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if (halfScreen4 != null) {
                id = halfScreen4.getId();
            } else {
                id = null;
            }
            c998180byPLIZIZ.LIZ(C547560LSt.LJFF(id), "attach_view_id", false);
            NearbyHalfScreenStruct halfScreen5 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if (halfScreen5 != null) {
                style = halfScreen5.getStyle();
            } else {
                style = null;
            }
            c998180byPLIZIZ.LIZ(Integer.valueOf(C547560LSt.LIZIZ(0, style)), "style", false);
            NearbyHalfScreenStruct halfScreen6 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if (halfScreen6 != null && (trackParams = halfScreen6.getTrackParams()) != null) {
                for (Map.Entry<String, String> entry : trackParams.entrySet()) {
                    if (entry.getValue() != null && entry.getValue().length() > 0) {
                        c998180byPLIZIZ.LIZ(entry.getValue(), entry.getKey(), false);
                    }
                }
            }
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.LIZJ);
            if (c993790brKLJIIL != null && (str2 = c993790brKLJIIL.LJI) != null && DitoExtUtilsKt.isNotNullOrEmpty(str2)) {
                c998180byPLIZIZ.LIZ(str2, "notice_category", false);
            }
            NearbyHalfScreenStruct halfScreen7 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if ((halfScreen7 == null || (enterFrom = halfScreen7.getEnterFrom()) == null || enterFrom.length() == 0) && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                boolean z = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.LIZJ);
                if (nearbyEnterStatusHelperLIZ != null) {
                    strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
                } else {
                    strLIZ = null;
                }
                halfScreen.setEnterFrom(strLIZ);
            }
            NearbyHalfScreenStruct halfScreen8 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if ((halfScreen8 == null || (enterMethod = halfScreen8.getEnterMethod()) == null || enterMethod.length() == 0) && (halfScreen2 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(this.LIZJ);
                if (nearbyEnterStatusHelperLIZ2 != null) {
                    strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                halfScreen2.setEnterMethod(strLIZIZ);
            }
        }
        if (fragment.getActivity() == null) {
            C995440btz c995440btzLIZ2 = C995480bu3.LIZ(i, new ALambdaS907S0100000_23(nearbyBottomDialogStructLJIIIZ, 63));
            C972830bJW<NearbyHalfDialogMobHelper> c972830bJW3 = NearbyHalfDialogMobHelper.LIZJ;
            NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.LIZJ);
            if (nearbyHalfDialogMobHelperLIZ2 != null) {
                NearbyHalfScreenStruct halfScreen9 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
                if (halfScreen9 != null) {
                    enterFrom2 = halfScreen9.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                NearbyHalfScreenStruct halfScreen10 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
                if (halfScreen10 != null) {
                    enterMethod2 = halfScreen10.getEnterMethod();
                }
                NearbyHalfDialogMobHelper.LJI(nearbyHalfDialogMobHelperLIZ2, c995440btzLIZ2, "activity_is_null", null, enterFrom2, enterMethod2, false, 76);
                return;
            }
            return;
        }
        C1016520cRz.LJI = this.LIZIZ.p;
        C1016520cRz.LJII = "dual";
        if ((fragment instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment) != null && (interfaceC980900bWXQy = nearbyC2BaseFragment.Qy()) != null) {
            interfaceC980900bWXQy.j5(false);
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.LIZJ);
        if (interfaceC983780bbBLIZ != null && (fragment2 = interfaceC983780bbBLIZ.getFragment()) != null && (strLJ = C1008860cFd.LJ(fragment2, "c941399.d0", new LinkedHashMap(), null, false, 28)) != null) {
            NearbyHalfScreenStruct halfScreen11 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
            if (halfScreen11 != null) {
                contentUrl = halfScreen11.getContentUrl();
            } else {
                contentUrl = null;
            }
            try {
                objCreateFailure = Uri.parse(contentUrl);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.nea33", "opdi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                enterMethod2 = objCreateFailure;
            }
            Uri uri = (Uri) enterMethod2;
            if (uri != null) {
                try {
                    if (NearbyCommonHalfTTIPreProcessOpt.LIZ().getPreRequest() && (grouponCommonHalfPreRequestConfigLIZ = C278010AoG.LIZ(uri, NearbyCommonHalfTTIPreProcessOpt.LIZ().getPreRequestConfigs())) != null && grouponCommonHalfPreRequestConfigLIZ.getJumpKeepEmptyQuery()) {
                        uriLIZ = C5797027s.LIZ(uri, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", strLJ)));
                    } else {
                        uriLIZ = C5798027t.LIZ(uri, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source_btm_token", strLJ)));
                    }
                    NearbyHalfScreenStruct halfScreen12 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
                    if (halfScreen12 != null) {
                        halfScreen12.setContentUrl(uriLIZ.toString());
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.bi.hal.nea33", "opdi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        NearbyHalfDialogManager nearbyHalfDialogManager = this.LIZIZ;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DialogFragment dialogFragmentLIZIZ = nearbyHalfDialogManager.LIZIZ(new C994220bs1(fragmentActivityRequireActivity, true, i, c994360bsF, str, nearbyBottomDialogStructLJIIIZ, num, nearbyDiamondVM, R.drawable.__res_0x7f084989, false, new InterfaceC1016070cRG() { // from class: X.0bTD
            @Override // X.InterfaceC1016070cRG
            public final void LIZ() {
            }

            @Override // X.InterfaceC1016070cRG
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1016070cRG
            public final void onShow() {
                NearbyC2BaseFragment nearbyC2BaseFragment2;
                InterfaceC980900bWX interfaceC980900bWXQy2;
                Fragment fragment3 = fragment;
                if ((fragment3 instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment2 = (NearbyC2BaseFragment) fragment3) != null && (interfaceC980900bWXQy2 = nearbyC2BaseFragment2.Qy()) != null) {
                    interfaceC980900bWXQy2.j5(false);
                }
                NearbyC2DialogHelper nearbyC2DialogHelper = this;
                nearbyC2DialogHelper.LIZLLL = true;
                nearbyC2DialogHelper.LJI.setValue(Boolean.TRUE);
                C979490bUG.LIZ(new C978570bSm("half_dialog", "default", true), this.LIZJ);
                new C978820bTB(fragment, TriggerType.onHalfScreenDialogShow).LIZ(null);
            }

            @Override // X.InterfaceC1016070cRG
            public final void onDismiss(String str3) {
                if (Intrinsics.areEqual(str3, "back_float")) {
                    this.LJII.setValue(Boolean.FALSE);
                }
                NearbyC2DialogHelper nearbyC2DialogHelper = this;
                nearbyC2DialogHelper.LIZLLL = false;
                nearbyC2DialogHelper.LJI.setValue(Boolean.FALSE);
                C979490bUG.LIZ(new C978570bSm("half_dialog", "default", false), this.LIZJ);
                if (!C980830bWQ.LIZJ(this.LIZJ)) {
                    return;
                }
                new C978820bTB(fragment, TriggerType.onHalfScreenDialogClose).LIZ(null);
                new C978820bTB(fragment, TriggerType.onHalfScreenDialogCloseOrNotShow).LIZ(null);
            }
        }));
        if (dialogFragmentLIZIZ != null) {
            this.LJ = new RunnableC987840bhj(dialogFragmentLIZIZ);
            try {
                dialogFragmentLIZIZ.show(fragment.getChildFragmentManager().beginTransaction(), "NearbyDialogFragment");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.nea33", "opdi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openFail: ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "NearbyC2DialogHelper", StringBuilderCache.release(sb));
                return;
            }
        }
        NearbyHalfScreenStruct halfScreen13 = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
        if (halfScreen13 != null && (style2 = halfScreen13.getStyle()) != null && style2.intValue() == 1 && (halfScreen3 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null && (id2 = halfScreen3.getId()) != null) {
            nearbyDiamondVM.v.setValue(new C988470bik(id2, 1));
        }
    }
}
