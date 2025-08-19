package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C039G;
import X.C098S;
import X.C0GB7;
import X.C0O4K;
import X.C10M6;
import X.C19275810Mn;
import X.C1DZD;
import X.C1DZX;
import X.InterfaceC19307810Yv;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262711Dac;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.PrivateMixListBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabDiskCacheSettings;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabRefreshFixSettings;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabRequestLeakSettings;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.social.utils.PrivateRequestManager;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PostTabCombineMixListMyComponent extends AbsTabComponent implements C1DZX {
    public static final /* synthetic */ Collection h;
    public final TransmitHandler e;
    public CombineMixListResponse f;
    public final Lazy g;

    static {
        ArrayList arrayList = new ArrayList(4);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_PAGE_SWIPE_START, false, "onPageSwipeStart"));
        arrayList.add(new C0O4K(102, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabCombineMixListMyComponent";
    }

    @Override // X.C1DZX
    public final void Ui1() {
        final View viewLLZLLIL;
        PostAwemeAdapter awemeAdapter = getAwemeAdapter();
        if (awemeAdapter != null && (viewLLZLLIL = awemeAdapter.LLZLLIL()) != null) {
            TimonTransmit.android_view_View_postDelayed(viewLLZLLIL, new Runnable() { // from class: X.10Mo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19290810Sh c19290810ShLIZIZ;
                    FragmentActivity fragmentActivityLIZLLL = this.a.LIZLLL();
                    if (fragmentActivityLIZLLL != null && !fragmentActivityLIZLLL.isFinishing() && viewLLZLLIL.getGlobalVisibleRect(new Rect()) && (c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.a.b)) != null) {
                        final View anchorView = viewLLZLLIL;
                        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                        ProfileBubbleManager profileBubbleManager = c19290810ShLIZIZ.a.q;
                        profileBubbleManager.getClass();
                        final C19276610Mv c19276610Mv = (C19276610Mv) profileBubbleManager.LJIJJLI.getValue();
                        c19276610Mv.getClass();
                        if (!c19276610Mv.LIZ.q.LIZIZ) {
                            if (anchorView.getWidth() != 0) {
                                c19276610Mv.LIZ(anchorView);
                            } else {
                                TimonTransmit.android_view_View_post(anchorView, new Runnable() { // from class: X.10Mp
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c19276610Mv.LIZ(anchorView);
                                    }
                                });
                            }
                        }
                    }
                }
            }, 200L);
        }
    }

    @Override // X.C1DZX
    public final void Vj1() {
        final View viewLLZLLIL;
        PostAwemeAdapter awemeAdapter = getAwemeAdapter();
        if (awemeAdapter != null && (viewLLZLLIL = awemeAdapter.LLZLLIL()) != null) {
            TimonTransmit.android_view_View_postDelayed(viewLLZLLIL, new Runnable() { // from class: X.10Mq
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean c = false;

                @Override // java.lang.Runnable
                public final void run() {
                    C19290810Sh c19290810ShLIZIZ;
                    FragmentActivity fragmentActivityLIZLLL = this.a.LIZLLL();
                    if (fragmentActivityLIZLLL != null && !fragmentActivityLIZLLL.isFinishing() && viewLLZLLIL.getGlobalVisibleRect(new Rect()) && (c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.a.b)) != null) {
                        final View anchorView = viewLLZLLIL;
                        final boolean z = this.c;
                        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                        ProfileBubbleManager profileBubbleManager = c19290810ShLIZIZ.a.q;
                        profileBubbleManager.getClass();
                        final PrivateMixListBubbleManager privateMixListBubbleManager = (PrivateMixListBubbleManager) profileBubbleManager.LJIJJ.getValue();
                        privateMixListBubbleManager.getClass();
                        if (!privateMixListBubbleManager.LIZ.q.LIZIZ) {
                            if (anchorView.getWidth() != 0) {
                                privateMixListBubbleManager.LIZ(anchorView, z);
                            } else {
                                TimonTransmit.android_view_View_post(anchorView, new Runnable() { // from class: X.10Mr
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        privateMixListBubbleManager.LIZ(anchorView, z);
                                    }
                                });
                            }
                        }
                    }
                }
            }, 200L);
        }
    }

    public final PostAwemeAdapter getAwemeAdapter() {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            return c1dzdPy.getAwemeAdapter();
        }
        return null;
    }

    public PostTabCombineMixListMyComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PostTabCombineMixListMyComponent_<init>_handler");
        this.e = transmitHandler;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 617));
    }

    public final void LJIIIZ() {
        C1DZD c1dzdPy;
        final InterfaceC2262711Dac interfaceC2262711DacIM0;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (interfaceC2262711DacIM0 = c1dzdPy.IM0()) != null) {
            this.e.post(new Runnable() { // from class: X.10VB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C10UV c10uvLLLI = interfaceC2262711DacIM0.LLLI();
                    if (c10uvLLLI != null) {
                        InterfaceC2262711Dac interfaceC2262711Dac = interfaceC2262711DacIM0;
                        if (c10uvLLLI.getCurScrollY() < c10uvLLLI.getMaxY() && !interfaceC2262711Dac.Yh()) {
                            interfaceC2262711Dac.LLIFFJFJJ();
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // X.C1DZX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ME0() {
        /*
            r12 = this;
            java.lang.String r1 = "PostTabFragment2TAG"
            java.lang.String r0 = "refreshCombineMixList()"
            com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZLLL(r1, r0)
            java.lang.Class<X.10Yv> r0 = X.InterfaceC19307810Yv.class
            r6 = r12
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r6.LIZJ(r0)
            X.10Yv r0 = (X.InterfaceC19307810Yv) r0
            r11 = 0
            if (r0 == 0) goto Led
            X.1DZD r10 = r0.py()
        L17:
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            if (r10 == 0) goto Lea
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r10.getStatusView()
        L1f:
            r8.<init>(r0)
            r3 = 0
            if (r10 == 0) goto Le4
            java.lang.Boolean r0 = r10.isMyProfile()
            if (r0 == 0) goto Le4
            boolean r9 = r0.booleanValue()
        L2f:
            java.lang.Integer r7 = r10.tA()
            X.10Rh r11 = r10.iZ0()
        L37:
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r2 = r6.getAwemeAdapter()
            if (r2 == 0) goto L45
            boolean r1 = X.C198800it.LIZ
            if (r1 == 0) goto La5
            boolean r0 = r2.C
            if (r0 != 0) goto La5
        L45:
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager.LJII
            if (r0 == 0) goto La1
            kotlin.Lazy r0 = r6.g
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel r1 = (com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel) r1
            if (r1 == 0) goto L58
            com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel$EntranceStatus r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel.EntranceStatus.REQUESTING
            r1.Zk1(r0)
        L58:
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateRequestManager.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r4 = r0.getCurUserId()
            java.lang.String r0 = "getCurUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            int r0 = r6.hashCode()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabCombineMixListMyComponent$refreshCombineMixList$1 r5 = new com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabCombineMixListMyComponent$refreshCombineMixList$1
            r5.<init>()
            java.lang.String r0 = "reqKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = com.ss.android.ugc.aweme.social.utils.PrivateRequestManager.LIZJ
            X.0GB7 r2 = com.ss.android.ugc.aweme.social.utils.PrivateRequestManager.LIZLLL
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r3, r2)
            r2.getClass()
            r2.a = r4
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.experiment.PrivateRequestCallbackFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La2
            java.util.HashMap<java.lang.String, kotlin.jvm.functions.Function3<com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse, java.lang.Integer, java.lang.Boolean, kotlin.Unit>> r0 = r2.c
            r0.put(r1, r5)
        L98:
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateRequestManager.LIZ
            if (r0 != 0) goto La1
            r0 = 50
            r3.postDelayed(r2, r0)
        La1:
            return
        La2:
            r2.b = r5
            goto L98
        La5:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp.LIZIZ
            if (r0 == 0) goto Lca
            if (r1 == 0) goto Lb0
            boolean r0 = r2.C
            if (r0 != 0) goto Lb0
            goto L45
        Lb0:
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r0 = r2.W
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r1 = r0.copy()
            if (r1 == 0) goto L45
            r2.W = r1
            int r0 = com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager.LIZJ()
            r1.setTotalCount(r0)
            r2.o(r1)
            com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager.LJIIIIZZ = r3
            goto L45
        Lca:
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r0 = r2.W
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r1 = r0.copy()
            if (r1 == 0) goto L45
            r2.W = r1
            int r0 = com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager.LIZJ()
            r1.setTotalCount(r0)
            r2.l(r1)
            com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager.LJIIIIZZ = r3
            goto L45
        Le4:
            r9 = 0
            if (r10 != 0) goto L2f
            r7 = r11
            goto L37
        Lea:
            r0 = r11
            goto L1f
        Led:
            r10 = r11
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabCombineMixListMyComponent.ME0():void");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (ProfileDraftAndPrivateEntranceExp.LIZIZ && ((Boolean) PrivateTabDiskCacheSettings.LIZ.getValue()).booleanValue()) {
            ConcurrentHashMap<String, C10M6> concurrentHashMap = PrivateTabManager.LIZ;
            PrivateTabManager.LIZIZ(new ALambdaS869S0100000_38(this, 616));
        }
        PrivateTabViewModel privateTabViewModel = (PrivateTabViewModel) this.g.getValue();
        if (privateTabViewModel != null) {
            privateTabViewModel.Yk1(new ALambdaS922S0100000_38(this, 747));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        CombineMixListResponse combineMixListResponse;
        CombineMixListResponse combineMixListResponse2;
        InterfaceC19307810Yv interfaceC19307810Yv;
        C1DZD c1dzdPy;
        CombineMixListResponse combineMixListResponseCopy = null;
        if (i == 101) {
            if (PrivateTabManager.LIZJ() && ((Boolean) PrivateTabRefreshFixSettings.LIZ.getValue()).booleanValue() && (interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class)) != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && Intrinsics.areEqual(c1dzdPy.isMyProfile(), Boolean.TRUE)) {
                PostAwemeAdapter awemeAdapter = getAwemeAdapter();
                if (awemeAdapter != null) {
                    awemeAdapter.notifyDataSetChanged();
                }
                LJIIIZ();
                return;
            }
            return;
        }
        if (i == 102) {
            if (PrivateTabManager.LIZJ() && (c039g instanceof C19275810Mn) && c039g != null && C098S.LIZIZ(((C19275810Mn) c039g).LIZ)) {
                if (PrivateAwemeCountManager.LJII || PrivateAwemeCountManager.LJIIIIZZ) {
                    ME0();
                }
                LJIIIZ();
                return;
            }
            return;
        }
        if (i == 103) {
            if (PrivateTabManager.LIZJ()) {
                if (((Boolean) PrivateTabDiskCacheSettings.LIZ.getValue()).booleanValue()) {
                    PrivateTabManager.LIZIZ(new ALambdaS869S0100000_38(this, 616));
                }
                if (!PrivateAwemeCountManager.LJII && !PrivateAwemeCountManager.LJIIIIZZ) {
                    CombineMixListResponse combineMixListResponse3 = this.f;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId == null) {
                        combineMixListResponse = null;
                    } else {
                        combineMixListResponse = PrivateTabManager.LIZLLL.get(curUserId);
                    }
                    if (!Intrinsics.areEqual(combineMixListResponse3, combineMixListResponse) && (combineMixListResponse == null || combineMixListResponse3 == null || (!combineMixListResponse3.isEquals(combineMixListResponse)))) {
                        String curUserId2 = AccountProxyService.userService().getCurUserId();
                        if (curUserId2 != null && (combineMixListResponse2 = PrivateTabManager.LIZLLL.get(curUserId2)) != null) {
                            combineMixListResponseCopy = combineMixListResponse2.copy();
                        }
                        this.f = combineMixListResponseCopy;
                        PostAwemeAdapter awemeAdapter2 = getAwemeAdapter();
                        if (awemeAdapter2 != null) {
                            awemeAdapter2.l(this.f);
                        }
                    }
                } else {
                    ME0();
                }
                LJIIIZ();
                return;
            }
            return;
        }
        if (i == 104 && ((Boolean) PrivateTabRequestLeakSettings.LIZ.getValue()).booleanValue()) {
            C0GB7 c0gb7 = PrivateRequestManager.LIZLLL;
            c0gb7.getClass();
            c0gb7.a = "";
            c0gb7.c.clear();
            c0gb7.b = null;
            QmiHandler.removeCallbacks2(PrivateRequestManager.LIZJ, c0gb7);
        }
    }
}
