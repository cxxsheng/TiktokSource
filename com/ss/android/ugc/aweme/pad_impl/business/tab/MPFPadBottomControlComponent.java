package com.ss.android.ugc.aweme.pad_impl.business.tab;

import X.C039G;
import X.C0O4K;
import X.C1075330dyq;
import X.C1092300eQD;
import X.C1100704Cc;
import X.C1227850hwq;
import X.C1232430i4E;
import X.C1232790i4o;
import X.C1318940kJl;
import X.C1675600tb1;
import X.C1691500u0f;
import X.C1692490u2G;
import X.C1692800u2l;
import X.C1697760uAl;
import X.C1BN0;
import X.C20092213cj;
import X.C202392141b;
import X.C21600419Yp;
import X.C21629519e6;
import X.C2209751BTu;
import X.C2209761BTv;
import X.C2396821IlR;
import X.C510460JtJ;
import X.C782350Ufm;
import X.C854460XXd;
import X.InterfaceC1072640duV;
import X.InterfaceC1234520i7b;
import X.InterfaceC1297170jke;
import X.InterfaceC1318950kJm;
import X.InterfaceC1339640kr9;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.pad_impl.business.tab.MPFPadBottomControlComponent;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabPerOpt;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MPFPadBottomControlComponent extends ViewBaseComponent<C782350Ufm> implements InterfaceC1072640duV {
    public static final /* synthetic */ Collection s;
    public View d;
    public Aweme f;
    public C1318940kJl g;
    public boolean h;
    public boolean i;
    public boolean j;
    public PadMultiScreenState k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f11485m;
    public boolean o;
    public final List<InterfaceC1318950kJm> e = new ArrayList();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 938));
    public final C2209751BTu p = new InterfaceC1234520i7b() { // from class: X.1BTu
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (PadBottomTabPerOpt.LIZ() == 1) {
                this.a.j = true;
            }
            PadUIManager.LJ = tabId;
            this.a.LLIILII(null);
            this.a.LLIIIZ(1);
        }
    };
    public final C2209761BTv q = new InterfaceC1234520i7b() { // from class: X.1BTv
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (PadBottomTabPerOpt.LIZ() == 1) {
                this.a.j = true;
            }
            PadUIManager.LIZLLL = tabId;
            this.a.LLIILII(null);
            this.a.LLIIIZ(1);
        }
    };
    public final AObjectS182S0100000_46 r = new AObjectS182S0100000_46(this, 181);

    static {
        ArrayList arrayList = new ArrayList(3);
        s = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(203, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), s);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPadBottomControlComponent";
    }

    @Override // X.InterfaceC1072640duV
    public final Aweme getCurrentAweme() {
        return this.f;
    }

    @Override // X.InterfaceC1072640duV
    public final FragmentActivity getActivityP() {
        return getActivity();
    }

    @Override // X.InterfaceC1072640duV
    public final int LJLLILLLL() {
        Lazy lazy = PadUIManager.LIZ;
        FragmentActivity activity = getActivity();
        if (PadBottomTabMultiScreenOpt.LIZ()) {
            int iLIZLLL = PadUIManager.LIZLLL(activity);
            PadUIManager.LIZJ = iLIZLLL;
            return iLIZLLL;
        }
        return PadUIManager.LIZLLL(activity);
    }

    @Override // X.InterfaceC1072640duV
    public final String getEnterFrom() {
        InterfaceC1339640kr9 interfaceC1339640kr9;
        String enterFrom;
        ActivityResultCaller fragment = getFragment();
        if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public final void LLIIJLIL() {
        boolean z;
        int width;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2 = this.a;
        if (view2 != null && view2.getWidth() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (view = this.a) != null) {
            width = view.getWidth();
        } else {
            DuxWindowAdaptManager.INSTANCE.getClass();
            width = DuxWindowAdaptManager.LJI(null).LIZJ;
        }
        View view3 = this.a;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b_l_res_0x7f0a1304)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iLJLLILLLL = LJLLILLLL();
            if (iLJLLILLLL != 0) {
                if (iLJLLILLLL != 2 && iLJLLILLLL != 4) {
                    marginLayoutParams.width = width / 2;
                } else {
                    marginLayoutParams.width = (int) (width * 0.6d);
                }
            } else {
                marginLayoutParams.width = -1;
            }
            LLIILII(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            return;
        }
        this.o = true;
    }

    public final void LLIIIL(Aweme aweme) {
        this.f = aweme;
        LLIIIZ(5);
        List<InterfaceC1318950kJm> list = this.e;
        if (list != null) {
            Iterator<InterfaceC1318950kJm> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    }

    public final void LLIIIZ(int i) {
        List<InterfaceC1318950kJm> list;
        if (PadBottomTabPerOpt.LIZ() == 1 && !this.i) {
            return;
        }
        LLIIJI(this, false, i, 1);
        View view = this.d;
        if (view != null && view.getVisibility() == 0 && (list = this.e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC1318950kJm) it.next()).update(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LLIIJLIL();
        if (C2396821IlR.LIZIZ.LJIJJLI() != 0) {
            if (PadBottomTabMultiScreenOpt.LIZ()) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1227850hwq c1227850hwq = new C1227850hwq(getActivity());
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1BTt
                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 windowSizeUpdate) {
                        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                        Integer num = this.LIZ.l;
                        if (num != null) {
                            if (num.intValue() != windowSizeUpdate.LIZIZ.LIZJ) {
                                this.LIZ.LLIIJLIL();
                                this.LIZ.LLIIIZ(3);
                            }
                        }
                        this.LIZ.l = Integer.valueOf(windowSizeUpdate.LIZIZ.LIZJ);
                    }
                };
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
                return null;
            }
            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq2 = new C1227850hwq(this.a);
            InterfaceC1297170jke interfaceC1297170jke2 = new InterfaceC1297170jke() { // from class: X.1BTw
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.LLIIJLIL();
                    this.LIZ.LLIIIZ(3);
                }
            };
            duxWindowAdaptManager2.getClass();
            DuxWindowAdaptManager.LJ(c1227850hwq2, false, interfaceC1297170jke2);
            return null;
        }
        return null;
    }

    @Subscribe
    public final void onVideoPageChangeEvent(C1232430i4E event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (PadBottomTabPerOpt.LIZ() == 1) {
            if (!this.j) {
                Aweme aweme2 = this.f;
                String aid2 = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme3 = event.LIZ;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                }
                if (!Intrinsics.areEqual(aid, aid2) && (aweme = this.f) != null && aweme.getAid() != null) {
                    this.f = event.LIZ;
                    return;
                }
            }
            if (this.j) {
                this.j = false;
            }
            LLIIIL(event.LIZ);
            return;
        }
        LLIIIL(event.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIILII(java.lang.Boolean r6) {
        /*
            r5 = this;
            android.view.View r1 = r5.a
            if (r1 == 0) goto L52
            r0 = 2131366660(0x7f0a1304, float:1.835322E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r2 == 0) goto L52
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL
            r4 = 0
            r1 = 1
            if (r0 == 0) goto L94
            int r0 = r0.length()
            if (r0 == 0) goto L94
            r0 = 0
        L1c:
            r3 = 0
            if (r0 != r1) goto L2b
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.currentSelectTab(r4)
        L29:
            com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL = r0
        L2b:
            java.lang.String r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJ
            if (r0 == 0) goto L35
            int r0 = r0.length()
            if (r0 != 0) goto L41
        L35:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.currentShowTab()
        L3f:
            com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJ = r0
        L41:
            java.lang.String r1 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL
            java.lang.String r0 = "homepage_hot_container"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L53
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJI
            if (r0 != 0) goto L53
        L4f:
            r2.setBackground(r3)
        L52:
            return
        L53:
            java.lang.String r1 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL
            java.lang.String r0 = "homepage_nearby"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJII
            if (r0 != 0) goto L62
            goto L4f
        L62:
            java.lang.String r1 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJ
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L7e
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJIIIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LIZLLL
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L4f
            java.lang.String r0 = com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager.LJ
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L4f
        L7e:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L4f
            int r0 = r5.LJLLILLLL()
            if (r0 != 0) goto L96
            r2.setBackground(r3)
            return
        L90:
            r0 = r3
            goto L3f
        L92:
            r0 = r3
            goto L29
        L94:
            r0 = 1
            goto L1c
        L96:
            androidx.fragment.app.FragmentActivity r1 = r5.getActivity()
            r0 = 2131249960(0x7f084b28, float:1.8116524E38)
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            r2.setBackground(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.business.tab.MPFPadBottomControlComponent.LLIILII(java.lang.Boolean):void");
    }

    public static void LLIIJI(MPFPadBottomControlComponent mPFPadBottomControlComponent, boolean z, int i, int i2) {
        IFeedViewHolder curFeedViewHolder;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        View view;
        boolean z2 = false;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            i = 5;
        }
        mPFPadBottomControlComponent.getClass();
        if (C2396821IlR.LIZIZ.LJJIFFI() && !z) {
            if (!PadUIManager.LIZJ()) {
                View view2 = mPFPadBottomControlComponent.d;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            int iLJLLILLLL = mPFPadBottomControlComponent.LJLLILLLL();
            if (PadBottomTabMultiScreenOpt.LIZ() && (i == 3 || i == 2)) {
                if (iLJLLILLLL != 0 && iLJLLILLLL != 1 && iLJLLILLLL != 2) {
                    if (Intrinsics.areEqual(mPFPadBottomControlComponent.f11485m, Boolean.TRUE) || ((view = mPFPadBottomControlComponent.d) != null && view.getVisibility() == 0)) {
                        View view3 = mPFPadBottomControlComponent.d;
                        if (view3 == null) {
                            return;
                        }
                        view3.setVisibility(0);
                        return;
                    }
                } else {
                    View view4 = mPFPadBottomControlComponent.d;
                    if (view4 != null && view4.getVisibility() == 0) {
                        z2 = true;
                    }
                    mPFPadBottomControlComponent.f11485m = Boolean.valueOf(z2);
                    View view5 = mPFPadBottomControlComponent.d;
                    if (view5 == null) {
                        return;
                    }
                    view5.setVisibility(8);
                    return;
                }
            } else if (iLJLLILLLL == 0 || iLJLLILLLL == 1 || iLJLLILLLL == 2) {
                View view6 = mPFPadBottomControlComponent.d;
                if (view6 == null) {
                    return;
                }
                view6.setVisibility(8);
                return;
            }
            mPFPadBottomControlComponent.f11485m = null;
            C202392141b c202392141b = (C202392141b) ViewModelProviders.of(mPFPadBottomControlComponent.getActivity()).get(C202392141b.class);
            if (Intrinsics.areEqual(PadUIManager.LJ, "homepage_home")) {
                if (Intrinsics.areEqual(PadUIManager.LIZLLL, "homepage_follow") && c202392141b != null && (mutableLiveData3 = c202392141b.f) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
                    View view7 = mPFPadBottomControlComponent.d;
                    if (view7 == null) {
                        return;
                    }
                    view7.setVisibility(8);
                    return;
                }
                if (Intrinsics.areEqual(PadUIManager.LIZLLL, "homepage_pad_hot") && c202392141b != null && (mutableLiveData2 = c202392141b.h) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                    View view8 = mPFPadBottomControlComponent.d;
                    if (view8 == null) {
                        return;
                    }
                    view8.setVisibility(8);
                    return;
                }
                if (Intrinsics.areEqual(PadUIManager.LIZLLL, "homepage_nearby") && c202392141b != null && (mutableLiveData = c202392141b.g) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    View view9 = mPFPadBottomControlComponent.d;
                    if (view9 == null) {
                        return;
                    }
                    view9.setVisibility(8);
                    return;
                }
            }
            Aweme aweme = mPFPadBottomControlComponent.f;
            if (aweme != null && !aweme.isDelete()) {
                Set<String> set = C1675600tb1.LIZ;
                if (C1675600tb1.LIZJ(mPFPadBottomControlComponent.f)) {
                    View view10 = mPFPadBottomControlComponent.d;
                    if (view10 == null) {
                        return;
                    }
                    view10.setVisibility(8);
                    return;
                }
                if (aweme.isDisableLongPressDialog()) {
                    View view11 = mPFPadBottomControlComponent.d;
                    if (view11 == null) {
                        return;
                    }
                    view11.setVisibility(8);
                    return;
                }
                if (!C1697760uAl.LIZIZ.LJIILIIL(aweme) && C1692800u2l.LJ(aweme)) {
                    View view12 = mPFPadBottomControlComponent.d;
                    if (view12 == null) {
                        return;
                    }
                    view12.setVisibility(8);
                    return;
                }
                if (C1691500u0f.LIZIZ.LJIIIIZZ(aweme)) {
                    View view13 = mPFPadBottomControlComponent.d;
                    if (view13 == null) {
                        return;
                    }
                    view13.setVisibility(8);
                    return;
                }
                if (C1692490u2G.LIZIZ.LJII(aweme)) {
                    View view14 = mPFPadBottomControlComponent.d;
                    if (view14 == null) {
                        return;
                    }
                    view14.setVisibility(8);
                    return;
                }
                VideoControl videoControl = aweme.getVideoControl();
                if (videoControl != null && videoControl.timerStatus == 0) {
                    View view15 = mPFPadBottomControlComponent.d;
                    if (view15 == null) {
                        return;
                    }
                    view15.setVisibility(8);
                    return;
                }
                BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(mPFPadBottomControlComponent.getActivity());
                if (baseListFragmentPanelLIZJ != null && ((curFeedViewHolder = baseListFragmentPanelLIZJ.getCurFeedViewHolder()) == null || curFeedViewHolder.getVideoItemParams() == null)) {
                    View view16 = mPFPadBottomControlComponent.d;
                    if (view16 == null) {
                        return;
                    }
                    view16.setVisibility(8);
                    return;
                }
                if (aweme.getAwemeType() == 59 && aweme.isPaidLiveVideo()) {
                    View view17 = mPFPadBottomControlComponent.d;
                    if (view17 == null) {
                        return;
                    }
                    view17.setVisibility(8);
                    return;
                }
                if (aweme.getAwemeType() != 133 && aweme.getAwemeType() != 134) {
                    if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIILL(aweme) && !C21629519e6.LJJJJLL(aweme)) {
                        View view18 = mPFPadBottomControlComponent.d;
                        if (view18 == null) {
                            return;
                        }
                        view18.setVisibility(8);
                        return;
                    }
                    View view19 = mPFPadBottomControlComponent.d;
                    if (view19 == null) {
                        return;
                    }
                    view19.setVisibility(0);
                    return;
                }
                View view20 = mPFPadBottomControlComponent.d;
                if (view20 == null) {
                    return;
                }
                view20.setVisibility(8);
                return;
            }
            View view21 = mPFPadBottomControlComponent.d;
            if (view21 == null) {
                return;
            }
            view21.setVisibility(8);
            return;
        }
        View view22 = mPFPadBottomControlComponent.d;
        if (view22 == null) {
            return;
        }
        view22.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [X.0kJl, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FragmentActivity activity;
        C1232790i4o c1232790i4o;
        MutableLiveData<Aweme> mutableLiveData;
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(this.q, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(this.p, "root");
            }
            NearbyServiceImpl.LIZIZ().LJLLI(getActivity(), new AObjectS182S0100000_46(this, 182));
            C854460XXd.LIZIZ.LJII(getActivity(), new AObjectS182S0100000_46(this, 183));
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (c2396821IlR.LJJIFFI()) {
                EventBusWrapper.register(this);
                if (this.g == null) {
                    ArrayList arrayList = (ArrayList) this.e;
                    arrayList.add(new C1092300eQD(this));
                    arrayList.add(new PadBottomTabDanmakuHelper(this));
                    arrayList.add(new PadBottomTabSpeedHelper(this));
                    if (c2396821IlR.LJIILIIL()) {
                        arrayList.add(new C1075330dyq(this));
                    }
                    ?? r1 = new OnUIPlayListener() { // from class: X.0kJl
                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z2, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(boolean z2) {
                            OnUIPlayListener.CC.$default$onBuffering(this, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPause(String str) {
                            OnUIPlayListener.CC.$default$onPlayPause(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepare(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepared(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(float f) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayRelease(String str) {
                            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                            OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSpeedChanged(String str, float f) {
                            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                            Context context;
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                            this.a.i = true;
                            C20092213cj.b.LJI(this);
                            MPFPadBottomControlComponent mPFPadBottomControlComponent = this.a;
                            mPFPadBottomControlComponent.g = null;
                            View view = mPFPadBottomControlComponent.a;
                            if (view != null && (context = view.getContext()) != null) {
                                MPFPadBottomControlComponent mPFPadBottomControlComponent2 = this.a;
                                mPFPadBottomControlComponent2.d = C14L0.LIZ(context, R.layout.__res_0x7f0d2040);
                                View view2 = mPFPadBottomControlComponent2.a;
                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ((ViewGroup) view2).addView(mPFPadBottomControlComponent2.d);
                                View view3 = mPFPadBottomControlComponent2.d;
                                List<InterfaceC1318950kJm> list = mPFPadBottomControlComponent2.e;
                                if (list != null) {
                                    Iterator it = ((ArrayList) list).iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC1318950kJm) it.next()).LIZ(view3);
                                    }
                                }
                                mPFPadBottomControlComponent2.LLIIIZ(5);
                            }
                        }
                    };
                    this.g = r1;
                    C20092213cj.b.LJFF(r1);
                }
                LiveData liveData = (LiveData) this.n.getValue();
                if (liveData != null) {
                    liveData.observe(getActivity(), this.r);
                }
                C202392141b c202392141b = (C202392141b) ViewModelProviders.of(getActivity()).get(C202392141b.class);
                if (c202392141b != null) {
                    MutableLiveData<Boolean> mutableLiveData2 = c202392141b.f;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.observe(getActivity(), new C510460JtJ(new ALambdaS930S0100000_46(this, 691)));
                    }
                    MutableLiveData<Boolean> mutableLiveData3 = c202392141b.h;
                    if (mutableLiveData3 != null) {
                        mutableLiveData3.observe(getActivity(), new C510460JtJ(new ALambdaS930S0100000_46(this, 692)));
                    }
                    MutableLiveData<Boolean> mutableLiveData4 = c202392141b.g;
                    if (mutableLiveData4 != null) {
                        mutableLiveData4.observe(getActivity(), new C510460JtJ(new ALambdaS930S0100000_46(this, 693)));
                    }
                }
                if (PadBottomTabPerOpt.LIZ() == 1 && (activity = getActivity()) != null && (c1232790i4o = (C1232790i4o) ViewModelProviders.of(activity).get(C1232790i4o.class)) != null && (mutableLiveData = c1232790i4o.a) != null) {
                    mutableLiveData.observe(getActivity(), new C510460JtJ(new ALambdaS930S0100000_46(this, 694)));
                    return;
                }
                return;
            }
            return;
        }
        if (i == 202) {
            EventBusWrapper.unregister(this);
            C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility3 != null) {
                mPFTabChangeAbility3.zM0(this.q, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility4 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility4 != null) {
                mPFTabChangeAbility4.zM0(this.p, "root");
            }
            C1318940kJl c1318940kJl = this.g;
            if (c1318940kJl != null) {
                C20092213cj.b.LJI(c1318940kJl);
            }
            LiveData liveData2 = (LiveData) this.n.getValue();
            if (liveData2 != null) {
                liveData2.removeObserver(this.r);
                return;
            }
            return;
        }
        if (i == 203) {
            if (this.o) {
                LLIIJLIL();
                this.o = false;
            }
            if (PadBottomTabPerOpt.LIZ() == 1 && !this.h) {
                this.h = true;
            } else {
                LLIIIZ(5);
            }
        }
    }
}
