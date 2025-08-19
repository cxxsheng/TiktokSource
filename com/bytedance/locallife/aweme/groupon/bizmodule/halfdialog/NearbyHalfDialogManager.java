package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C1000480c27;
import X.C1000590c2I;
import X.C1007020cCf;
import X.C1007040cCh;
import X.C1009520cGh;
import X.C1009660cGv;
import X.C547560LSt;
import X.C635702Tg;
import X.C972480bIx;
import X.C972830bJW;
import X.C980630bW6;
import X.C980750bWI;
import X.C980830bWQ;
import X.C981170bWy;
import X.C982030bYM;
import X.C983790bbC;
import X.C987810bhg;
import X.C989900bl3;
import X.C990460blx;
import X.C994260bs5;
import X.C998170byO;
import X.C998180byP;
import X.C998260byX;
import X.InterfaceC983780bbB;
import X.InterfaceC987320bgt;
import X.RunnableC980680bWB;
import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.window.LiveDataNearbyGuide;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.locallife.aweme.groupon.struct.HalfCloseAction;
import com.bytedance.locallife.aweme.groupon.struct.HalfClosedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIOpt;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV4;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpThreadOpt;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.PoiProxyImpl;
import com.ss.android.ugc.aweme.poi.utils.IPoiProxy;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NearbyHalfDialogManager implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int q = 0;
    public final NearbyFeedStyle a;
    public final C1007020cCf b;
    public final NearbyPageType c;
    public DialogFragment d;
    public boolean e;
    public final Set<String> f;
    public C1000480c27 g;
    public final HashSet<Integer> h;
    public NearbyDiamondVM i;
    public NearbyBottomDialogStruct j;
    public FragmentActivity k;
    public Fragment l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7933m;
    public boolean n;
    public C980750bWI o;
    public Integer p;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.g = null;
        this.i = null;
        this.k = null;
    }

    public final NearbyBottomDialogStruct LIZLLL() {
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.c);
        if (nearbyBottomDialogStructLJIIIZ == null) {
            return this.j;
        }
        return nearbyBottomDialogStructLJIIIZ;
    }

    public final boolean LJFF() {
        Set<String> showDialog = this.f;
        Intrinsics.checkNotNullExpressionValue(showDialog, "showDialog");
        return !showDialog.isEmpty();
    }

    public final void LJIIJ() {
        Lazy lazy = NearbyHalfFmpOptV4.LIZ;
        if (((Boolean) NearbyHalfFmpOptV4.LIZ.getValue()).booleanValue()) {
            LJIIIZ();
        }
    }

    public final void LJIIJJI() {
        C1009660cGv.LIZ(new C994260bs5(this.c));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NearbyHalfDialogManager$onSettingFail$1(this, null), 2, null);
    }

    public final void LJIILIIL() {
        IPoiProxy iPoiProxyLJIIL;
        C1000480c27 c1000480c27 = this.g;
        if (c1000480c27 != null && c1000480c27.LJIILJJIL) {
            c1000480c27.LJIILJJIL = false;
            if (StringUtilsKt.isNonNullOrEmpty(c1000480c27.LJIILL) && (iPoiProxyLJIIL = PoiProxyImpl.LJIIL()) != null) {
                iPoiProxyLJIIL.LIZIZ(c1000480c27.LJIILL);
            }
        }
    }

    public final void LJI() {
        C998260byX c998260byX;
        C1000480c27 c1000480c27;
        boolean z;
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.c);
        Boolean boolValueOf = null;
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            c998260byX = nearbyOpenSubPageHandlerLJIIJ.LJIIIIZZ;
        } else {
            c998260byX = null;
        }
        if (!LJFF()) {
            if (c998260byX != null) {
                int i = c998260byX.LIZ;
                if (i > 0 && i < 3) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false) && (c1000480c27 = this.g) != null) {
                c1000480c27.LIZ();
            }
        }
    }

    public final void LJIILL() {
        Integer inactiveDisplay;
        if (C989900bl3.LJIIIZ(this.c) == null && C989900bl3.LJIIIIZZ(this.c) != null) {
            NearbyFloatBackContextStruct nearbyFloatBackContextStructLJIIIIZZ = C989900bl3.LJIIIIZZ(this.c);
            if (nearbyFloatBackContextStructLJIIIIZZ == null || (inactiveDisplay = nearbyFloatBackContextStructLJIIIIZZ.getInactiveDisplay()) == null || inactiveDisplay.intValue() < 1) {
                Activity currentActivity = this.k;
                if (currentActivity == null) {
                    currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                }
                LJIILJJIL(currentActivity);
            }
        }
    }

    public final String LJ() {
        CloseAnimationConfig closeAnimation;
        HalfCloseAction halfClosedAction;
        NearbyHalfScreenStruct halfScreen;
        Integer style;
        NearbyHalfScreenStruct halfScreen2;
        String id;
        NearbyHalfScreenStruct halfScreen3;
        HalfClosedAction halfClosedAction2;
        NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL = LIZLLL();
        if (nearbyBottomDialogStructLIZLLL == null || (halfScreen3 = nearbyBottomDialogStructLIZLLL.getHalfScreen()) == null || (halfClosedAction2 = halfScreen3.getHalfClosedAction()) == null || (closeAnimation = halfClosedAction2.getCloseAnimation()) == null) {
            NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.c);
            if (nearbyOpenSubPageHandlerLJIIJ != null && (halfClosedAction = nearbyOpenSubPageHandlerLJIIJ.LIZ.getHalfClosedAction()) != null) {
                closeAnimation = halfClosedAction.getCloseAnimation();
            } else {
                closeAnimation = null;
            }
        }
        if (closeAnimation != null) {
            String targetId = closeAnimation.getTargetId();
            if ((C547560LSt.LIZLLL(closeAnimation.getAnimControlInfo().getFirst(), false) || ((Boolean) C983790bbC.LIZ(C547560LSt.LJFF(closeAnimation.getModule()), C981170bWy.LIZ(this.c)).getFirst()).booleanValue()) && C1009520cGh.LIZ(targetId)) {
                if (targetId == null) {
                    return "";
                }
                return targetId;
            }
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL2 = LIZLLL();
        if (nearbyBottomDialogStructLIZLLL2 == null || (halfScreen = nearbyBottomDialogStructLIZLLL2.getHalfScreen()) == null || (style = halfScreen.getStyle()) == null || style.intValue() != 1 || (halfScreen2 = nearbyBottomDialogStructLIZLLL2.getHalfScreen()) == null || (id = halfScreen2.getId()) == null) {
            return "";
        }
        return id;
    }

    public final void LIZJ() {
        NearbyHalfScreenStruct halfScreen;
        MutableLiveData<Object> mutableLiveData;
        Integer warmEnterQuery;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.c);
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
            Integer style = halfScreen.getStyle();
            if (style != null && style.intValue() == 0) {
                if (halfScreen.getDataFrom() == 0) {
                    halfScreen.setDataFrom(4);
                }
                if (NearbyCommonHalfTTIOpt.LIZIZ().getEnableGrouponTabId()) {
                    NearbyDiamondVM nearbyDiamondVM = this.i;
                    if (nearbyDiamondVM != null && (mutableLiveData3 = nearbyDiamondVM.x) != null) {
                        C635702Tg.LIZ(mutableLiveData3, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                NearbyDiamondVM nearbyDiamondVM2 = this.i;
                if (nearbyDiamondVM2 == null || (mutableLiveData2 = nearbyDiamondVM2.x) == null) {
                    return;
                }
                mutableLiveData2.postValue(Boolean.TRUE);
                return;
            }
            Integer style2 = halfScreen.getStyle();
            if (style2 == null || style2.intValue() != 1) {
                return;
            }
            String groupId = halfScreen.getGroupId();
            if (groupId == null) {
                groupId = NearbyHalfOptSetting.LIZ().getGroup(halfScreen.getId(), this.c);
            }
            if (!Intrinsics.areEqual(groupId, "top_tab_area") && !Intrinsics.areEqual(groupId, "life_header_tool_entrance")) {
                if (!Intrinsics.areEqual(groupId, "top_tab_area") && (((warmEnterQuery = NearbyHalfOptSetting.LIZ().getWarmEnterQuery()) == null || warmEnterQuery.intValue() != 0) && (!this.f7933m || this.n))) {
                    return;
                }
                this.n = true;
                String id = halfScreen.getId();
                if (((Boolean) NearbyHalfFmpThreadOpt.LIZIZ.getValue()).booleanValue()) {
                    C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
                    DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(this.c);
                    if (diamondPropsCacheManagerLIZ != null) {
                        boolValueOf = Boolean.valueOf(diamondPropsCacheManagerLIZ.LJ);
                    }
                    if (C547560LSt.LIZLLL(boolValueOf, false)) {
                        new RunnableC980680bWB(this, id, groupId, halfScreen).run();
                        return;
                    }
                } else if (((Boolean) NearbyHalfFmpThreadOpt.LIZJ.getValue()).booleanValue()) {
                    new RunnableC980680bWB(this, id, groupId, halfScreen).run();
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyHalfDialogManager$triggerShowHalf$1(this, groupId, id, halfScreen, null), 2, null);
                return;
            }
            NearbyDiamondVM nearbyDiamondVM3 = this.i;
            if (nearbyDiamondVM3 == null || (mutableLiveData = nearbyDiamondVM3.y) == null) {
                return;
            }
            C635702Tg.LIZ(mutableLiveData, groupId);
        }
    }

    public final void LJIIIZ() {
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ;
        NearbyHalfScreenStruct halfScreen;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<String> mutableLiveData;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        String id = null;
        LIZ(null);
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.c);
        if (nearbyHalfDialogMobHelperLIZ != null && C980830bWQ.LIZJ(nearbyHalfDialogMobHelperLIZ.LIZ)) {
            nearbyHalfDialogMobHelperLIZ.LIZIZ = System.currentTimeMillis();
        }
        NearbyPreTipToast nearbyPreTipToastLIZ = NearbyPreTipToast.LIZIZ.LIZ(this.c, true);
        if (nearbyPreTipToastLIZ != null) {
            nearbyPreTipToastLIZ.LIZ();
        }
        Integer warmEnterQuery = NearbyHalfOptSetting.LIZ().getWarmEnterQuery();
        if ((warmEnterQuery == null || warmEnterQuery.intValue() != 0) && (nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.c)) != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null && !this.h.contains(Integer.valueOf(halfScreen.hashCode())) && (nearbyDiamondVM = this.i) != null && (mutableLiveData = nearbyDiamondVM.w) != null) {
            NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ2 = C989900bl3.LJIIIZ(this.c);
            if (nearbyBottomDialogStructLJIIIZ2 != null && (halfScreen2 = nearbyBottomDialogStructLJIIIZ2.getHalfScreen()) != null) {
                id = halfScreen2.getId();
            }
            if (id == null) {
                id = "";
            }
            mutableLiveData.setValue(id);
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ3 = C989900bl3.LJIIIZ(this.c);
        if (nearbyBottomDialogStructLJIIIZ3 != null && (halfScreen3 = nearbyBottomDialogStructLJIIIZ3.getHalfScreen()) != null) {
            C972830bJW<HalfNotifyScrollManager> c972830bJW2 = HalfNotifyScrollManager.LIZIZ;
            NearbyPageType pageType = this.c;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            HalfNotifyScrollManager halfNotifyScrollManagerLIZ = HalfNotifyScrollManager.LIZIZ.LIZ(pageType, true);
            if (halfNotifyScrollManagerLIZ != null) {
                C1009660cGv.LIZIZ(halfNotifyScrollManagerLIZ);
            }
            Map<String, String> trackParams = halfScreen3.getTrackParams();
            C998180byP c998180byPLIZJ = C998170byO.LIZJ("nearby_half_screen");
            c998180byPLIZJ.LIZ(C547560LSt.LJFF(halfScreen3.getEnterFrom()), "enter_from", false);
            c998180byPLIZJ.LIZ(C547560LSt.LJFF(halfScreen3.getEnterMethod()), "enter_method", false);
            c998180byPLIZJ.LIZ(C547560LSt.LJFF(halfScreen3.getId()), "attach_view_id", false);
            c998180byPLIZJ.LIZ(Integer.valueOf(C547560LSt.LIZIZ(0, halfScreen3.getStyle())), "style", false);
            if (trackParams != null) {
                for (Map.Entry<String, String> entry : trackParams.entrySet()) {
                    c998180byPLIZJ.LIZ(entry.getValue(), entry.getKey(), false);
                }
            }
            LIZJ();
        }
    }

    public final void LJIIL(Pair<Integer, FrequencyInfo> pair) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NearbyHalfDialogManager$onSettingSuccess$1(this, null), 2, null);
        LJIIZILJ(pair);
    }

    public final void LJIIZILJ(Pair<Integer, FrequencyInfo> pair) {
        NearbyHalfScreenStruct halfScreen;
        HalfClosedAction halfClosedAction;
        CloseAnimationConfig closeAnimation;
        FrequencyInfo second;
        Integer first;
        NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL = LIZLLL();
        if (nearbyBottomDialogStructLIZLLL != null && (halfScreen = nearbyBottomDialogStructLIZLLL.getHalfScreen()) != null && (halfClosedAction = halfScreen.getHalfClosedAction()) != null && (closeAnimation = halfClosedAction.getCloseAnimation()) != null) {
            boolean z = false;
            if (pair != null && (first = pair.getFirst()) != null && first.intValue() == 0) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (pair != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            closeAnimation.setAnimControlInfo(new Pair<>(boolValueOf, second));
        }
    }

    public final void LIZ(NearbyBottomDialogStruct nearbyBottomDialogStruct) {
        C980750bWI c980750bWI = this.o;
        C980750bWI c980750bWI2 = null;
        if (c980750bWI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
            c980750bWI = null;
        }
        if (Intrinsics.areEqual(c980750bWI.b.getValue(), Boolean.TRUE)) {
            return;
        }
        if (nearbyBottomDialogStruct != null || C989900bl3.LJIIIZ(this.c) != null) {
            C1007020cCf c1007020cCf = this.b;
            C980750bWI c980750bWI3 = this.o;
            if (c980750bWI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
                c980750bWI3 = null;
            }
            MutableLiveData mutableLiveData = c980750bWI3.b;
            C1007040cCh c1007040cCh = new C1007040cCh("half_dialog", 1000, 0, false, true, 88);
            LifecycleOwner lifecycleOwner = this.b.a;
            C980750bWI c980750bWI4 = this.o;
            if (c980750bWI4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
                c980750bWI4 = null;
            }
            NearbyHalfDialogManager$adapterGuideManager$1 nearbyHalfDialogManager$adapterGuideManager$1 = new NearbyHalfDialogManager$adapterGuideManager$1(c980750bWI4);
            C980750bWI c980750bWI5 = this.o;
            if (c980750bWI5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
                c980750bWI5 = null;
            }
            NearbyHalfDialogManager$adapterGuideManager$2 nearbyHalfDialogManager$adapterGuideManager$2 = new NearbyHalfDialogManager$adapterGuideManager$2(c980750bWI5);
            C980750bWI c980750bWI6 = this.o;
            if (c980750bWI6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
            } else {
                c980750bWI2 = c980750bWI6;
            }
            c1007020cCf.LIZJ(new LiveDataNearbyGuide(mutableLiveData, c1007040cCh, new C1000590c2I(lifecycleOwner, nearbyHalfDialogManager$adapterGuideManager$1, nearbyHalfDialogManager$adapterGuideManager$2, new NearbyHalfDialogManager$adapterGuideManager$3(c980750bWI2))), null);
        }
    }

    public final void LJIILJJIL(Context context) {
        NearbyFloatBackContextStruct nearbyFloatBackContextStructLJIIIIZZ;
        int i;
        if (context == null || (nearbyFloatBackContextStructLJIIIIZZ = C989900bl3.LJIIIIZZ(this.c)) == null) {
            return;
        }
        if (this.a.isFull()) {
            i = R.drawable.__res_0x7f08498a;
        } else if (this.a.isDual()) {
            i = R.drawable.__res_0x7f084989;
        } else {
            i = 0;
        }
        C1000480c27 c1000480c27 = this.g;
        if (c1000480c27 != null) {
            c1000480c27.LJIIIIZZ(context, nearbyFloatBackContextStructLJIIIIZZ);
            if (i > 0) {
                LinearLayout linearLayout = c1000480c27.LJ;
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(i);
                }
                LinearLayout linearLayout2 = c1000480c27.LJFF;
                if (linearLayout2 != null) {
                    linearLayout2.setBackgroundResource(i);
                }
            }
            c1000480c27.LJIIJJI = System.currentTimeMillis();
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType nearbyPageType = this.c;
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
            if (newNearbyUndertakeManagerLIZ != null) {
                newNearbyUndertakeManagerLIZ.clearFloatBack();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ee A[PHI: r13
      0x03ee: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:209:0x03eb, B:203:0x03d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v46, types: [com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager$buildDialog$dialogCreator$1$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.DialogFragment LIZIZ(final X.C994220bs1 r59) {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager.LIZIZ(X.0bs1):androidx.fragment.app.DialogFragment");
    }

    public final void LJIILLIIL(String viewId, boolean z) {
        C990460blx lifecycleOwner;
        InterfaceC987320bgt interfaceC987320bgtLIZ;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.c);
        if (interfaceC983780bbBLIZ != null && (lifecycleOwner = interfaceC983780bbBLIZ.getLifecycleOwner()) != null && (interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(lifecycleOwner)) != null) {
            interfaceC987320bgtLIZ.Aj1(viewId, z);
        }
    }

    public final void LJIIIIZZ(int i, int i2) {
        Boolean boolValueOf;
        C1000480c27 c1000480c27;
        this.p = Integer.valueOf(i2);
        if (i > 0) {
            C1000480c27 c1000480c272 = this.g;
            if (c1000480c272 != null) {
                boolValueOf = Boolean.valueOf(c1000480c272.LJI());
            } else {
                boolValueOf = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf, false) && (c1000480c27 = this.g) != null) {
                c1000480c27.LJ(i2 / i);
            }
        }
    }

    public final void LJII(Class vmClazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.o = (C980750bWI) ViewModelProviders.of(fragment).get(C980750bWI.class);
        NearbyPageType nearbyPageType = this.c;
        NearbyFeedStyle nearbyFeedStyle = this.a;
        C980750bWI c980750bWI = this.o;
        if (c980750bWI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfDialogVM");
            c980750bWI = null;
        }
        this.g = new C1000480c27(nearbyPageType, nearbyFeedStyle, c980750bWI);
        C1009660cGv.LIZIZ(this);
        this.i = (NearbyDiamondVM) ViewModelProviders.of(fragment).get(vmClazz);
        try {
            this.k = fragment.requireActivity();
            this.l = fragment;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.nea116", "in", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        fragment.getLifecycle().addObserver(this);
    }

    public NearbyHalfDialogManager(NearbyFeedStyle feedStyle, C1007020cCf guideManager, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(guideManager, "guideManager");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        this.a = feedStyle;
        this.b = guideManager;
        this.c = nearbyPageType;
        this.f = Collections.synchronizedSet(new HashSet());
        this.h = new HashSet<>();
        this.f7933m = true;
    }
}
