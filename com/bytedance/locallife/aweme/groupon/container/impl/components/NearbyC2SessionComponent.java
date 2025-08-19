package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1690660tzJ;
import X.C1B2O;
import X.C2209211BRs;
import X.C507250Jo8;
import X.C847503Cs;
import X.C973600bKl;
import X.C976240bP1;
import X.C979280bTv;
import X.C979490bUG;
import X.C979750bUg;
import X.C984700bcf;
import X.C987790bhe;
import X.C988100bi9;
import X.C988110biA;
import X.C988260biP;
import X.C988560bit;
import X.C988640bj1;
import X.C988890bjQ;
import X.C990450blw;
import X.C997300bwz;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC973680bKt;
import X.InterfaceC978700bSz;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC981130bWu;
import X.InterfaceC981650bXk;
import X.InterfaceC987890bho;
import Y.AConsumerS110S0100000_23;
import Y.ASListenerS14S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.C2FeedVisibleStateManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2Const$NearbyC2FragmentEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponSearchRefreshInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2SessionComponent;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchRefreshTypeV1;
import com.vivo.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SessionComponent extends AbstractC981210bX2 {
    public static final /* synthetic */ int n = 0;
    public C988110biA i;
    public C988560bit j;
    public NearbyDiamondVM k;
    public C988890bjQ l;

    /* renamed from: m, reason: collision with root package name */
    public final Disposable f7953m;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        C988560bit c988560bitLIZ = C987790bhe.LIZ(this.c);
        if (c988560bitLIZ != null) {
            c988560bitLIZ.el1(this.e);
        } else {
            c988560bitLIZ = null;
        }
        this.j = c988560bitLIZ;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        if (!this.f7953m.isDisposed()) {
            this.f7953m.dispose();
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJJJZ(this.l);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        Object objZk1;
        String str;
        super.onResume();
        C988560bit c988560bit = this.j;
        if (c988560bit != null) {
            objZk1 = c988560bit.Zk1(C979750bUg.LJIIJ(this.a.getPageType()), "nearby_lifecycle_event");
            if (objZk1 != null && !(objZk1 instanceof C988640bj1)) {
                return;
            }
        } else {
            objZk1 = null;
        }
        C988640bj1 c988640bj1 = (C988640bj1) objZk1;
        if (c988640bj1 != null) {
            str = c988640bj1.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "show")) {
            if (this.a.getPageType() == NearbyPageType.PAGE_GROUP_BUY || (objZk1 != null && this.f)) {
                LJIIZILJ(null, "show", LiveAudienceAvatarConfig.DEFAULT);
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageResume(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        this.f = true;
        C988110biA c988110biA = this.i;
        if (c988110biA != null && (mutableLiveData = c988110biA.a) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePageStop(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        this.f = false;
        C988110biA c988110biA = this.i;
        if (c988110biA != null && (mutableLiveData = c988110biA.a) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5) {
                LJIIZILJ(Boolean.FALSE, "hide", C988260biP.LIZ(c1690660tzJ));
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5) {
                LJIIZILJ(null, "show", C988260biP.LIZ(c1690660tzJ));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2SessionComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.f7953m = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 153), 14));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0bjQ] */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Pair<String, String>> onEnter;
        InterfaceC981130bWu interfaceC981130bWuLJ;
        NearbyC2DialogHelper nearbyC2DialogHelperOY;
        MutableLiveData<Boolean> mutableLiveData;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.i = C988100bi9.LIZ(this.c);
        this.k = C976240bP1.LIZ(this.c);
        final C988560bit c988560bitLIZ = C987790bhe.LIZ(this.c);
        if (c988560bitLIZ != null) {
            c988560bitLIZ.el1(this.a.getPageType());
            HashMap<String, Object> map = new HashMap<>();
            final String strLJIIJ = C979750bUg.LJIIJ(this.a.getPageType());
            map.put("page_type", strLJIIJ);
            map.put("is_cold_launch", ProfileManager.VERSION);
            map.put("is_visible", ProfileManager.VERSION);
            map.put("dialog_show", "none");
            map.put("scroll_state", "idle");
            c988560bitLIZ.gl1(strLJIIJ, map, SessionParamsType.COMMON_PARAMS);
            C1B2O c1b2o = this.c;
            if (c1b2o != null && (activity = c1b2o.getActivity()) != null) {
                C2209211BRs.LIZ(activity).c.LIZIZ(activity, new Observer() { // from class: X.0bjR
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C1016980cSj it = (C1016980cSj) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (TextUtils.equals(it.LIZ, "page_feed") && !TextUtils.equals(it.LIZIZ, "page_feed")) {
                            NearbyC2SessionComponent nearbyC2SessionComponent = this.a;
                            if (nearbyC2SessionComponent.f) {
                                C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
                                C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(nearbyC2SessionComponent.a.getPageType());
                                if (c2FeedVisibleStateManagerLIZ != null) {
                                    c2FeedVisibleStateManagerLIZ.LIZ = true;
                                }
                                c988560bitLIZ.fl1(strLJIIJ, "is_visible", "0", SessionParamsType.COMMON_PARAMS);
                                this.a.LJIIZILJ(null, "hide", "side_bar");
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.equals(it.LIZIZ, "page_feed") || TextUtils.equals(it.LIZ, "page_feed")) {
                            return;
                        }
                        NearbyC2SessionComponent nearbyC2SessionComponent2 = this.a;
                        if (!nearbyC2SessionComponent2.f) {
                            return;
                        }
                        C972830bJW<C2FeedVisibleStateManager> c972830bJW2 = C2FeedVisibleStateManager.LIZJ;
                        C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ2 = C989060bjh.LIZ(nearbyC2SessionComponent2.a.getPageType());
                        if (c2FeedVisibleStateManagerLIZ2 != null) {
                            c2FeedVisibleStateManagerLIZ2.LIZ = false;
                        }
                        c988560bitLIZ.fl1(strLJIIJ, "is_visible", ProfileManager.VERSION, SessionParamsType.COMMON_PARAMS);
                        this.a.LJIIZILJ(null, "show", "side_bar");
                    }
                });
            }
        } else {
            c988560bitLIZ = null;
        }
        this.j = c988560bitLIZ;
        this.d.c.addObserver(new C990450blw(this));
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d);
        if (interfaceC987890bhoLIZ != null && (nearbyC2DialogHelperOY = interfaceC987890bhoLIZ.OY()) != null && (mutableLiveData = nearbyC2DialogHelperOY.LJI) != null) {
            mutableLiveData.observe(this.d, new C507250Jo8(new ALambdaS907S0100000_23(this, 154)));
        }
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.a);
        if (interfaceC980900bWXLIZ != null) {
            interfaceC980900bWXLIZ.LJLZ(new ASListenerS14S0100000_23(this, 7));
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
            interfaceC981130bWuLJ.LJII(new ALambdaS854S0100000_23(this, 125));
        }
        this.l = new InterfaceC565180LzN() { // from class: X.0bjQ
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
                C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
                C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(this.a.a.getPageType());
                if (c2FeedVisibleStateManagerLIZ != null) {
                    c2FeedVisibleStateManagerLIZ.LIZ = false;
                }
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(this.a.a);
                if (interfaceC988490bimLIZ != null) {
                    interfaceC988490bimLIZ.onNearbyFragmentEvent(NearbyC2Const$NearbyC2FragmentEvent.TOUCH_EVENT);
                }
                C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
                C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(this.a.a.getPageType());
                if (c2FeedVisibleStateManagerLIZ != null) {
                    c2FeedVisibleStateManagerLIZ.LIZ = true;
                }
            }
        };
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJIJJLI(this.d, this.l);
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (onEnter = nearbyContainerViewModelLJII.getOnEnter()) != null) {
            onEnter.observe(this.c, new C507250Jo8(new ALambdaS907S0100000_23(this, 155)));
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0bTy] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0bT2] */
    public final void LJIIZILJ(Boolean bool, String str, final String str2) {
        String str3;
        MutableLiveData<C988640bj1> mutableLiveData;
        final TriggerType triggerType;
        if (Intrinsics.areEqual(str2, "background")) {
            final C1B2O c1b2o = this.c;
            if (Intrinsics.areEqual(str, "hide")) {
                triggerType = TriggerType.OnAppBackground;
            } else {
                triggerType = TriggerType.onAppForeground;
            }
            new InterfaceC978700bSz<C979280bTv>(c1b2o, triggerType) { // from class: X.0bT2
                public final Fragment LIZ;
                public final TriggerType LIZIZ;

                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return this.LIZIZ;
                }

                public final void LIZ(C979280bTv c979280bTv) {
                    C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.LIZ);
                    if (c979050bTYLIZ != null) {
                        c979050bTYLIZ.cl1(this, c979280bTv);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                    this.LIZ = c1b2o;
                    this.LIZIZ = triggerType;
                }
            }.LIZ(null);
            if (!Intrinsics.areEqual(str, "hide")) {
                C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.TRIGGER_SEARCH_V1, new GrouponSearchRefreshInfo(SearchRefreshTypeV1.GROUPON_ENTER_FRONTGROUND.getValue(), null), null, null, null, false, null, 0, BuildConfig.VERSION_CODE), this.a.getPageType());
            }
        } else if (Intrinsics.areEqual(str, "show")) {
            final C1B2O c1b2o2 = this.c;
            final TriggerType triggerType2 = TriggerType.OnResume;
            new InterfaceC978700bSz<C979280bTv>(c1b2o2, triggerType2, str2) { // from class: X.0bTy
                public final Fragment LIZ;
                public final String LIZIZ;

                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.OnResume;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
                /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C979280bTv r4) {
                    /*
                        r3 = this;
                        java.lang.String r2 = r3.LIZIZ
                        int r0 = r2.hashCode()
                        switch(r0) {
                            case -1682211967: goto L1e;
                            case -1139540565: goto L27;
                            case -1039745817: goto L30;
                            case 217449771: goto L39;
                            default: goto L9;
                        }
                    L9:
                        java.lang.String r1 = "default"
                    Lb:
                        androidx.fragment.app.Fragment r0 = r3.LIZ
                        X.0bTY r0 = X.C976360bPD.LIZ(r0)
                        if (r0 == 0) goto L1d
                        if (r4 != 0) goto L1a
                        X.0bTv r4 = new X.0bTv
                        r4.<init>(r1)
                    L1a:
                        r0.cl1(r3, r4)
                    L1d:
                        return
                    L1e:
                        java.lang.String r1 = "bottom_tab"
                        boolean r0 = r2.equals(r1)
                        if (r0 != 0) goto Lb
                        goto L9
                    L27:
                        java.lang.String r1 = "top_tab"
                        boolean r0 = r2.equals(r1)
                        if (r0 != 0) goto Lb
                        goto L9
                    L30:
                        java.lang.String r0 = "normal"
                        boolean r0 = r2.equals(r0)
                        if (r0 != 0) goto L42
                        goto L9
                    L39:
                        java.lang.String r0 = "side_bar"
                        boolean r0 = r2.equals(r0)
                        if (r0 != 0) goto L42
                        goto L9
                    L42:
                        java.lang.String r1 = "other"
                        goto Lb
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C979310bTy.LIZ(X.0bTv):void");
                }

                {
                    Intrinsics.checkNotNullParameter(c1b2o2, "fragment");
                    Intrinsics.checkNotNullParameter(triggerType2, "triggerType");
                    Intrinsics.checkNotNullParameter(str2, "sourceType");
                    this.LIZ = c1b2o2;
                    this.LIZIZ = str2;
                }
            }.LIZ(null);
        }
        C1B2O c1b2o3 = this.c;
        if (c1b2o3 != null && c1b2o3.getActivity() != null) {
            HashMap<String, Object> map = new HashMap<>();
            C988640bj1 c988640bj1 = new C988640bj1(str, C997300bwz.LIZIZ(this.a.getPageType()), String.valueOf(System.currentTimeMillis()), C979750bUg.LJIIJ(this.a.getPageType()), str2);
            map.put("nearby_lifecycle_event", c988640bj1);
            if (bool != null) {
                map.put("is_cold_launch", Boolean.valueOf(bool.booleanValue()));
            }
            if (TextUtils.equals(str, "show")) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("is_visible", str3);
            C988560bit c988560bit = this.j;
            if (c988560bit != null) {
                c988560bit.gl1(C979750bUg.LJIIJ(this.a.getPageType()), map, SessionParamsType.COMMON_PARAMS);
            }
            NearbyDiamondVM nearbyDiamondVM = this.k;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.B) != null) {
                mutableLiveData.setValue(c988640bj1);
            }
        }
    }
}
