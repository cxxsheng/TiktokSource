package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.C01ZB;
import X.C039G;
import X.C047S;
import X.C086X;
import X.C0N68;
import X.C0N6B;
import X.C0N6K;
import X.C0N6Q;
import X.C0N89;
import X.C0N8N;
import X.C0N94;
import X.C0ND0;
import X.C0NFR;
import X.C0NGB;
import X.C0NVX;
import X.C0O4K;
import X.C2372081Hmd;
import X.C508790Jqc;
import X.C583870MoQ;
import X.C585360Mqp;
import X.C589380MxJ;
import X.C594420NCz;
import X.C594480NDf;
import X.InterfaceC585340Mqn;
import X.InterfaceC588280MvX;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategorySettingCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class MHContentFragmentComponent extends MallBaseViewComponent<ViewModel, MHFMiddleware> {
    public static final /* synthetic */ Collection n;
    public C0N68 d;
    public C0N6B e;
    public FrameLayout f;
    public InterfaceC588280MvX g;
    public ViewGroup h;
    public ViewGroup i;
    public ViewGroup j;
    public boolean k;
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public Fragment f9096m;

    static {
        ArrayList arrayList = new ArrayList(10);
        n = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(205, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
        arrayList.add(new C0O4K(206, 0, MallPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(207, 0, MallPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(208, 0, MallPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(209, 0, MallPageState.ON_ATTACH_CONTENT, false, "onAttachContent"));
        arrayList.add(new C0O4K(210, 0, MallPageState.ON_DETACH_CONTENT, false, "onDetachContent"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return n;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MHContentFragmentComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        String str;
        if (!((MHFMiddleware) LIZLLL()).LJI()) {
            return;
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LIZ();
        }
        MHFMiddleware mHFMiddleware = (MHFMiddleware) LIZLLL();
        Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandlerLIZ = C0NGB.LIZ(LIZJ());
        if (mallPopupPageStraightOutHandlerLIZ != null) {
            Object obj = ((MHFMiddleware) LIZLLL()).LJIILL.get("enter_from");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            mallPopupPageStraightOutHandlerLIZ.LIZLLL = str;
            mallPopupPageStraightOutHandlerLIZ.LJ = "xtab_homepage";
            mallPopupPageStraightOutHandlerLIZ.LJIIIIZZ = "bottom";
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            mallPopupPageStraightOutHandlerLIZ.LJFF = strValueOf;
        } else {
            mallPopupPageStraightOutHandlerLIZ = null;
        }
        mHFMiddleware.LJIIZILJ = mallPopupPageStraightOutHandlerLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        InterfaceC588280MvX interfaceC588280MvX;
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        LIZLLL().getClass();
        Fragment fragmentLJFF = LJFF(((MHFMiddleware) LIZLLL()).LJIILLIIL);
        this.f9096m = fragmentLJFF;
        ((MHFMiddleware) LIZLLL()).LJIIIZ = fragmentLJFF;
        InterfaceC588280MvX interfaceC588280MvX2 = this.g;
        if (interfaceC588280MvX2 != null) {
            MCTFMiddleware mCTFMiddleware = ((MHFMiddleware) LIZLLL()).LJIIIIZZ;
            if (mCTFMiddleware != null && (mutableLiveData = mCTFMiddleware.LJIILIIL) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            interfaceC588280MvX2.LIZLLL(zAreEqual);
        }
        Map<String, String> mapLJ = ((MHFMiddleware) LIZLLL()).LJ(false);
        if (mapLJ != null && (interfaceC588280MvX = this.g) != null) {
            interfaceC588280MvX.LIZJ(mapLJ);
        }
        Fragment fragment = this.f9096m;
        if (fragment != null) {
            LJIIIIZZ();
            if (LIZJ().isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = LIZJ().getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    public final void LJIIIIZZ() {
        C0ND0.LIZ.getClass();
        C594420NCz c594420NCzLIZ = C0ND0.LIZ();
        Long lLIZIZ = c594420NCzLIZ.LIZIZ();
        if (lLIZIZ != null) {
            long jLongValue = lLIZIZ.longValue();
            if (jLongValue > 0) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" open gc restrain , time is ");
                sb.append(jLongValue);
                ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
                C2372081Hmd.LIZ(jLongValue, null);
            }
        }
        Long lLIZ = c594420NCzLIZ.LIZ();
        if (lLIZ != null) {
            long jLongValue2 = lLIZ.longValue();
            if (jLongValue2 > 0) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" open cpu turbo  , time is ");
                sb2.append(jLongValue2);
                ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb2));
                C2372081Hmd.LIZLLL(jLongValue2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ() throws JSONException {
        String tabId;
        IECNativeDataEngine iECNativeDataEngine = ((MHFMiddleware) LIZLLL()).LJIIJ;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIJI();
            iECNativeDataEngine.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(252));
        }
        if (C01ZB.LIZ) {
            EntranceLynxEnvHelper.LIZ.getClass();
            try {
                System.currentTimeMillis();
                ServiceManagerExt.loadPluginIfInstalled("m.l.lynx.svs.impl");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "trlolyplu", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NFR c0nfr = C0NFR.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try load lynx plugin failed: ");
                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                ECMallLogUtil.LIZIZ(c0nfr, StringBuilderCache.release(sb));
                String message = th.getMessage();
                if (message == null) {
                    message = "none";
                }
                Logger.d("puffone-LynxEnvHelper.tryLoadLynxPlugin()", message);
            }
        }
        if (C01ZB.LIZJ) {
            EntranceLynxEnvHelper.LIZ.LIZ();
        } else {
            EntranceLynxEnvHelper.LIZ.getClass();
            EntranceLynxEnvHelper.LIZIZ();
        }
        if (C01ZB.LIZ) {
            EntranceLynxEnvHelper.LIZ.getClass();
            EntranceLynxEnvHelper.LIZJ();
        }
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(253));
        }
        if (this.f9096m == null) {
            Fragment fragmentLJFF = LJFF(((MHFMiddleware) LIZLLL()).LJIILLIIL);
            this.f9096m = fragmentLJFF;
            ((MHFMiddleware) LIZLLL()).LJIIIZ = fragmentLJFF;
            if (this.e == null) {
                this.e = C585360Mqp.LJ();
            }
            C0N6B c0n6b = this.e;
            if (c0n6b != null) {
                MallCategoryTab value = ((MHFMiddleware) LIZLLL()).LJII.getValue();
                if (value != null) {
                    tabId = value.getTabId();
                } else {
                    tabId = null;
                }
                c0n6b.qI(LIZJ(), tabId);
            }
        }
        Fragment fragment = this.f9096m;
        if (fragment != null && LIZJ().isAdded()) {
            LJIIIIZZ();
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = LIZJ().getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.hom.mh", "trlomal", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.emv);
        this.f = frameLayout;
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022e  */
    /* JADX WARN: Type inference failed for: r1v110, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r53v0 */
    /* JADX WARN: Type inference failed for: r53v1, types: [int] */
    /* JADX WARN: Type inference failed for: r53v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment LJFF(java.util.Map<java.lang.String, java.lang.String> r71) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHContentFragmentComponent.LJFF(java.util.Map):androidx.fragment.app.Fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) throws JSONException {
        Fragment fragment;
        IECNativeHomeContainer iECNativeHomeContainer;
        IECNativeHomeContainer iECNativeHomeContainer2;
        IECNativeHomeContainer iECNativeHomeContainer3;
        C0N6K c0n6k;
        IECNativeHomeContainer iECNativeHomeContainer4;
        Map<String, String> mapLJ;
        InterfaceC588280MvX interfaceC588280MvX;
        IECNativeHomeContainer iECNativeHomeContainer5;
        FrameLayout.LayoutParams layoutParams;
        InterfaceC585340Mqn interfaceC585340MqnLIZIZ;
        MutableLiveData<C583870MoQ> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<C086X> mutableLiveData5;
        IECNativeHomeContainer iECNativeHomeContainer6;
        String tabId = null;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (i == 201) {
            if (((MHFMiddleware) LIZLLL()).LJII()) {
                Fragment fragment2 = this.f9096m;
                if ((fragment2 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer6 = (IECNativeHomeContainer) fragment2) != null) {
                    iECNativeHomeContainer6.Au();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 202) {
            if (((MHFMiddleware) LIZLLL()).LJI()) {
                MCTFMiddleware mCTFMiddleware = ((MHFMiddleware) LIZLLL()).LJIIIIZZ;
                if (mCTFMiddleware != null && (mutableLiveData5 = mCTFMiddleware.LJIJI) != null) {
                    mutableLiveData5.observe(LIZJ(), new C508790Jqc(new ALambdaS898S0100000_14(this, 537)));
                }
            } else {
                C0N6Q c0n6q = ((MHFMiddleware) LIZLLL()).LJI;
                if (c0n6q != null && (mutableLiveData = c0n6q.LJFF) != null) {
                    mutableLiveData.observe(LIZJ(), new C508790Jqc(new ALambdaS898S0100000_14(this, 538)));
                }
            }
            MCTFMiddleware mCTFMiddleware2 = ((MHFMiddleware) LIZLLL()).LJIIIIZZ;
            if (mCTFMiddleware2 != null && (mutableLiveData4 = mCTFMiddleware2.LJIILIIL) != null) {
                mutableLiveData4.observe(LIZJ(), new C508790Jqc(new ALambdaS898S0100000_14(this, 539)));
            }
            MCTFMiddleware mCTFMiddleware3 = ((MHFMiddleware) LIZLLL()).LJIIIIZZ;
            if (mCTFMiddleware3 != null && (mutableLiveData3 = mCTFMiddleware3.LJIILLIIL) != null) {
                mutableLiveData3.observe(LIZJ(), new C508790Jqc(new ALambdaS898S0100000_14(this, 540)));
            }
            C0N6Q c0n6q2 = ((MHFMiddleware) LIZLLL()).LJI;
            if (c0n6q2 != null && (mutableLiveData2 = c0n6q2.LIZIZ) != null) {
                mutableLiveData2.observe(LIZJ(), new C508790Jqc(new ALambdaS898S0100000_14(this, 541)));
                return;
            }
            return;
        }
        if (i == 203) {
            C0N6Q c0n6q3 = ((MHFMiddleware) LIZLLL()).LJI;
            if (c0n6q3 != null && c0n6q3.LIZ && (interfaceC585340MqnLIZIZ = C585360Mqp.LIZIZ()) != null) {
                this.h = interfaceC585340MqnLIZIZ.X6();
                this.i = interfaceC585340MqnLIZIZ.k8();
                this.j = interfaceC585340MqnLIZIZ.c6();
                return;
            }
            return;
        }
        if (i == 204) {
            int iLIZIZ = C594480NDf.LIZIZ(LIZJ().getActivity());
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = C047S.LIZ(Integer.valueOf(iLIZIZ));
            }
            LJI();
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
            if (mallPopupPageStraightOutHandler != null && mallPopupPageStraightOutHandler.LIZJ()) {
                MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler2 = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
                if (mallPopupPageStraightOutHandler2 != null) {
                    mallPopupPageStraightOutHandler2.LJI = new ALambdaS845S0100000_14(this, 869);
                }
                MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler3 = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
                if (mallPopupPageStraightOutHandler3 != null) {
                    mallPopupPageStraightOutHandler3.LJIIJJI();
                    return;
                }
                return;
            }
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler4 = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
            if (mallPopupPageStraightOutHandler4 != null && mallPopupPageStraightOutHandler4.LIZIZ()) {
                MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler5 = ((MHFMiddleware) LIZLLL()).LJIIZILJ;
                if (mallPopupPageStraightOutHandler5 != null) {
                    mallPopupPageStraightOutHandler5.LJIIJJI();
                }
                LJIIIZ();
                return;
            }
            LJIIIZ();
            return;
        }
        if (i == 205) {
            if (CategorySettingCenter.LIZ() && (c039g instanceof C0N6K) && (c0n6k = (C0N6K) c039g) != null) {
                C0N94 c0n94 = c0n6k.LIZIZ;
                if (c0n94 instanceof C0N8N) {
                    Fragment fragment3 = this.f9096m;
                    if ((fragment3 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer5 = (IECNativeHomeContainer) fragment3) != null) {
                        iECNativeHomeContainer5.topTabChange(c0n6k.LIZ);
                        return;
                    }
                    return;
                }
                if (!(c0n94 instanceof C0N89)) {
                    return;
                }
                InterfaceC588280MvX interfaceC588280MvX2 = this.g;
                if (interfaceC588280MvX2 != null) {
                    interfaceC588280MvX2.LIZLLL(c0n6k.LIZ);
                }
                if (c0n6k.LIZ && (mapLJ = ((MHFMiddleware) LIZLLL()).LJ(false)) != null && (interfaceC588280MvX = this.g) != null) {
                    interfaceC588280MvX.LIZJ(mapLJ);
                }
                Fragment fragment4 = this.f9096m;
                if (!(fragment4 instanceof IECNativeHomeContainer) || (iECNativeHomeContainer4 = (IECNativeHomeContainer) fragment4) == null) {
                    return;
                }
                iECNativeHomeContainer4.bottomTabChange(c0n6k.LIZ);
                return;
            }
            return;
        }
        if (i == 206) {
            if (((MHFMiddleware) LIZLLL()).LJII()) {
                Fragment fragment5 = this.f9096m;
                if ((fragment5 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer3 = (IECNativeHomeContainer) fragment5) != null) {
                    iECNativeHomeContainer3.parentResume();
                }
                C0NVX c0nvx = C0NVX.LIZ;
                String str = this.l;
                c0nvx.getClass();
                C0NVX.LIZJ(str);
                return;
            }
            return;
        }
        if (i == 207) {
            if (((MHFMiddleware) LIZLLL()).LJII()) {
                Fragment fragment6 = this.f9096m;
                if ((fragment6 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer2 = (IECNativeHomeContainer) fragment6) != null) {
                    iECNativeHomeContainer2.parentPause();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 208) {
            Fragment fragment7 = this.f9096m;
            if ((fragment7 instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) fragment7) != null) {
                iECNativeHomeContainer.F8();
                return;
            }
            return;
        }
        if (i == 209) {
            if (this.f9096m == null) {
                Fragment fragmentLJFF = LJFF(((MHFMiddleware) LIZLLL()).LJIILLIIL);
                this.f9096m = fragmentLJFF;
                ((MHFMiddleware) LIZLLL()).LJIIIZ = fragmentLJFF;
                if (this.e == null) {
                    this.e = C585360Mqp.LJ();
                }
                C0N6B c0n6b = this.e;
                if (c0n6b != null) {
                    MallCategoryTab value = ((MHFMiddleware) LIZLLL()).LJII.getValue();
                    if (value != null) {
                        tabId = value.getTabId();
                    }
                    c0n6b.qI(LIZJ(), tabId);
                }
            }
            Fragment fragment8 = this.f9096m;
            if (fragment8 != null && LIZJ().isAdded()) {
                try {
                    FragmentTransaction fragmentTransactionBeginTransaction = LIZJ().getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.emv, fragment8);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.hom.mh", "oattcon2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    Result.m1866constructorimpl(ResultKt.createFailure(e));
                    return;
                }
            }
            return;
        }
        if (i == 210 && (fragment = this.f9096m) != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction2 = LIZJ().getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.remove(fragment);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                this.f9096m = null;
                ((MHFMiddleware) LIZLLL()).LJIIIZ = null;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.hom.mh", "odet4con2", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
                Result.m1866constructorimpl(ResultKt.createFailure(e2));
            }
        }
    }
}
