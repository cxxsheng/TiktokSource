package com.ss.android.ugc.aweme.closefriends.moment3.feed.view;

import X.C05KO;
import X.C083V;
import X.C0G80;
import X.C0WG9;
import X.C1012910cMA;
import X.C1402540mUb;
import X.C1402880mV9;
import X.C1404260mXN;
import X.C1404580mXt;
import X.C1404600mXv;
import X.C1404690mY4;
import X.C1405340mZ7;
import X.C140Z;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C551480LdH;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1403340mVt;
import X.InterfaceC1403770mWa;
import X.InterfaceC1403840mWh;
import X.InterfaceC1403940mWr;
import X.InterfaceC21013084y;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.MomentFeedContext;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MomentFeedListFragment extends C140Z<C1404690mY4> implements InterfaceC1403340mVt, InterfaceC21013084y<Aweme> {
    public View v;
    public MomentFeedListFragmentPanel w;
    public C1404600mXv x;
    public InterfaceC1403840mWh y;
    public long z = -1;

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/moment3/feed/view/MomentFeedListFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MomentFeedListFragment";
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.InterfaceC1403320mVr
    public final InterfaceC1403940mWr AH() {
        return this.w;
    }

    @Override // X.C140Z
    public final void MV() {
        super.MV();
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return new C1404690mY4(this);
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        MomentFeedListFragmentPanel momentFeedListFragmentPanel = this.w;
        if (momentFeedListFragmentPanel != null) {
            return momentFeedListFragmentPanel.getCurFeedViewHolder();
        }
        return null;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        MomentFeedListFragmentPanel momentFeedListFragmentPanel = this.w;
        if (momentFeedListFragmentPanel != null) {
            momentFeedListFragmentPanel.onDestroyView();
        }
    }

    @Override // X.C140Z
    public final boolean NV() {
        if (NetworkUtils.isNetworkAvailable(getActivity())) {
            SV();
        }
        T t2 = this.r;
        if (t2 != 0) {
            return t2.isLoading();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, this.w);
        return sparseArrayRegisterComponents;
    }

    public final void SV() {
        int iIntValue;
        String str;
        Integer numLJIILL;
        InterfaceC1403840mWh interfaceC1403840mWh = this.y;
        if (interfaceC1403840mWh != null && (numLJIILL = interfaceC1403840mWh.LJIILL()) != null) {
            iIntValue = numLJIILL.intValue();
        } else {
            iIntValue = 0;
        }
        C0WG9 c0wg9 = new C0WG9(iIntValue);
        Pair pairLIZ = C1404260mXN.LIZ(this.y);
        String str2 = null;
        if (pairLIZ != null) {
            str = (String) pairLIZ.getFirst();
        } else {
            str = null;
        }
        c0wg9.LJ = str;
        if (pairLIZ != null) {
            str2 = (String) pairLIZ.getSecond();
        }
        c0wg9.LIZLLL = str2;
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(4, c0wg9);
        }
    }

    public final void TV() {
        int iIntValue;
        String str;
        Integer numLJIILL;
        InterfaceC1403840mWh interfaceC1403840mWh = this.y;
        if (interfaceC1403840mWh != null && (numLJIILL = interfaceC1403840mWh.LJIILL()) != null) {
            iIntValue = numLJIILL.intValue();
        } else {
            iIntValue = 0;
        }
        C0WG9 c0wg9 = new C0WG9(iIntValue);
        Pair pairLIZ = C1404260mXN.LIZ(this.y);
        String str2 = null;
        if (pairLIZ != null) {
            str = (String) pairLIZ.getFirst();
        } else {
            str = null;
        }
        c0wg9.LJ = str;
        if (pairLIZ != null) {
            str2 = (String) pairLIZ.getSecond();
        }
        c0wg9.LIZLLL = str2;
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c0wg9);
        }
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        MomentFeedContext momentFeedContext;
        C1402880mV9 c1402880mV9LJJLI;
        InterfaceC1400690mRc value;
        C1404600mXv c1404600mXv = this.x;
        if (c1404600mXv != null && (momentFeedContext = c1404600mXv.LIZJ) != null && (c1402880mV9LJJLI = momentFeedContext.LJJLI()) != null) {
            if (!NetworkUtils.isNetworkAvailable(getActivity())) {
                ToastOpt.LIZJ(R.string.network_unavailable, AFLambdaS414S0000000_1.get$arr$(33), getActivity());
                return;
            }
            List<InterfaceC1400690mRc> value2 = c1402880mV9LJJLI.k.getValue();
            if (value2 != null && value2.size() == 1 && (value = c1402880mV9LJJLI.Ek0().getValue()) != null && C1402540mUb.LIZJ(value)) {
                TV();
            } else {
                SV();
            }
        }
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        return super.nf(z);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(final String str) {
        String str2;
        final C083V c083v = new C083V();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        RV(CollectionsKt__CollectionsJVMKt.listOf(str2));
        View view = this.v;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mY6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    C083V c083v2 = c083v;
                    if (this.r.LJJJJLL(str)) {
                        i = 0;
                    } else {
                        i = -1;
                    }
                    c083v2.LIZ(i);
                }
            });
        }
        return c083v;
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        if (context == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1582);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.1CmQ] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.140Z, com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragment] */
    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V N6(final String str) {
        ?? EmptyList;
        if (str != null && !TextUtils.isEmpty(str)) {
            List<Aweme> list = ((C1404580mXt) this.r.getModel()).f;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.areEqual(((Aweme) obj).getAuthorUid(), str)) {
                        arrayList.add(obj);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String aid = ((Aweme) it.next()).getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    EmptyList.add(aid);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            RV(EmptyList);
            View view = this.v;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mY5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1404580mXt c1404580mXt = (C1404580mXt) this.a.r.getModel();
                        List<String> uids = CollectionsKt__CollectionsJVMKt.listOf(str);
                        c1404580mXt.getClass();
                        Intrinsics.checkNotNullParameter(uids, "uids");
                        if (!uids.isEmpty()) {
                            c1404580mXt.b.LJIL(uids);
                        }
                    }
                });
            }
            return new C083V();
        }
        return new C083V();
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V Q7(DeleteParams deleteParams) {
        final C083V c083v = null;
        if (deleteParams == null) {
            return null;
        }
        if (deleteParams.LIZIZ != 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported DeleteParams.DeleteLimit: ");
            sb.append(deleteParams.LIZIZ);
            sb.append(" detected in MomentFeed");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        } else {
            if (deleteParams.LIZ != 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unsupported DeleteParams.DeleteType: ");
                sb2.append(deleteParams.LIZ);
                sb2.append(" detected in MomentFeed");
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                return null;
            }
            final Collection<String> collectionEmptySet = deleteParams.LJFF;
            if (collectionEmptySet == null) {
                collectionEmptySet = SetsKt__SetsKt.emptySet();
            }
            if (collectionEmptySet.isEmpty()) {
                C083V c083v2 = new C083V();
                c083v2.LIZ(-1);
                return c083v2;
            }
            c083v = new C083V();
            RV(collectionEmptySet);
            View view = this.v;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mY3
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r8 = this;
                            X.083V r5 = r1
                            com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragment r0 = r2
                            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r1 = r0.r
                            java.util.Collection<java.lang.String> r3 = r3
                            r1.getClass()
                            java.lang.String r0 = "aids"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            X.0G80 r6 = r1.getModel()
                            X.0mXt r6 = (X.C1404580mXt) r6
                            r4 = 0
                            if (r6 == 0) goto L6d
                            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r6.f
                            if (r0 == 0) goto L6d
                            java.util.ArrayList r7 = new java.util.ArrayList
                            r7.<init>()
                            java.util.Iterator r2 = r0.iterator()
                        L26:
                            boolean r0 = r2.hasNext()
                            if (r0 == 0) goto L41
                            java.lang.Object r1 = r2.next()
                            r0 = r1
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                            java.lang.String r0 = r0.getAid()
                            boolean r0 = kotlin.collections.CollectionsKt.contains(r3, r0)
                            if (r0 == 0) goto L26
                            r7.add(r1)
                            goto L26
                        L41:
                            java.util.ArrayList r3 = new java.util.ArrayList
                            r3.<init>()
                            java.util.Iterator r2 = r7.iterator()
                        L4a:
                            boolean r0 = r2.hasNext()
                            if (r0 == 0) goto L64
                            java.lang.Object r1 = r2.next()
                            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                            X.0mV9 r0 = r6.d
                            if (r0 == 0) goto L4a
                            X.0mUQ r0 = r0.Zk1(r1)
                            if (r0 == 0) goto L4a
                            r3.add(r0)
                            goto L4a
                        L64:
                            X.0mWh r0 = r6.b
                            boolean r0 = r0.LJIIIIZZ(r3)
                            if (r0 == 0) goto L6d
                            goto L6e
                        L6d:
                            r4 = -1
                        L6e:
                            r5.LIZ(r4)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1404680mY3.run():void");
                    }
                });
                return c083v;
            }
        }
        return c083v;
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        FragmentActivity fragmentActivity;
        C1405340mZ7 c1405340mZ7;
        MomentFeedContext momentFeedContext;
        IMomentPageFloorViewModel iMomentPageFloorViewModel;
        C983003m5 c983003m5D41;
        MomentFeedListFragmentPanel momentFeedListFragmentPanel;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = System.currentTimeMillis();
        boolean z = context instanceof FragmentActivity;
        if (z && (fragmentActivity = (FragmentActivity) context) != null && (c1405340mZ7 = (C1405340mZ7) C551480LdH.LIZJ(fragmentActivity, "MomentActivityExtHelper")) != null) {
            MomentFeedPageParam momentFeedPageParamLJIIJ = c1405340mZ7.LIZJ.LJIIJ();
            InterfaceC1403840mWh interfaceC1403840mWh = c1405340mZ7.LIZJ.a;
            this.y = interfaceC1403840mWh;
            this.d = momentFeedPageParamLJIIJ.getEventType();
            MomentFeedListFragmentPanel momentFeedListFragmentPanel2 = new MomentFeedListFragmentPanel(momentFeedPageParamLJIIJ, new ALambdaS860S0100000_29(this, 173));
            this.w = momentFeedListFragmentPanel2;
            C1404600mXv c1404600mXv = new C1404600mXv(c1405340mZ7, this, momentFeedListFragmentPanel2, interfaceC1403840mWh);
            this.x = c1404600mXv;
            if (z && (activity = (Activity) context) != null) {
                C551480LdH.LJ(activity, "MomentFeedExtHelper", c1404600mXv);
            }
            super.onAttach(context);
            if (SettingsManager.getInstance().getBooleanValue("moment_feed_list_attach_compensate", false) && (momentFeedListFragmentPanel = this.w) != null) {
                momentFeedListFragmentPanel.onAttach(getActivity(), this);
            }
            C1404600mXv c1404600mXv2 = this.x;
            if (c1404600mXv2 != null && (momentFeedContext = c1404600mXv2.LIZJ) != null && (iMomentPageFloorViewModel = momentFeedContext.h) != null && (c983003m5D41 = iMomentPageFloorViewModel.d41()) != null) {
                c983003m5D41.observe(this, new C05KO(new ALambdaS913S0100000_29(this, 161)), true);
            }
        }
    }

    public final void RV(Collection<String> collection) {
        List listEmptyList;
        int currentItem;
        Aweme aweme;
        String aid;
        int iNextIndex;
        Integer numValueOf;
        VerticalViewPager viewPager;
        VerticalViewPager viewPager2;
        List<Aweme> list;
        MomentFeedContext momentFeedContext;
        C1402880mV9 c1402880mV9LJJLI;
        C983003m5<List<InterfaceC1400690mRc>> c983003m5;
        List<InterfaceC1400690mRc> value;
        InterfaceC1400690mRc interfaceC1400690mRc;
        String strLJIIJJI;
        C1404580mXt c1404580mXt = (C1404580mXt) this.r.getModel();
        String aid2 = null;
        if (c1404580mXt != null && (list = c1404580mXt.f) != null && (listEmptyList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            C1404600mXv c1404600mXv = this.x;
            if (c1404600mXv != null && (momentFeedContext = c1404600mXv.LIZJ) != null && (c1402880mV9LJJLI = momentFeedContext.LJJLI()) != null && (c983003m5 = c1402880mV9LJJLI.k) != null && (value = c983003m5.getValue()) != null && (interfaceC1400690mRc = (InterfaceC1400690mRc) CollectionsKt___CollectionsKt.lastOrNull((List) value)) != null && C1402540mUb.LIZJ(interfaceC1400690mRc) && (strLJIIJJI = interfaceC1400690mRc.LJIIJJI()) != null) {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.lastOrNull(listEmptyList);
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (Intrinsics.areEqual(strLJIIJJI, aid2)) {
                    CollectionsKt__MutableCollectionsKt.removeLastOrNull(listEmptyList);
                }
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MomentFeedListFragmentPanel momentFeedListFragmentPanel = this.w;
        if (momentFeedListFragmentPanel != null && (viewPager2 = momentFeedListFragmentPanel.getViewPager()) != null) {
            currentItem = viewPager2.getCurrentItem();
            if (currentItem < 0) {
                return;
            }
        } else {
            currentItem = 0;
        }
        if (currentItem < listEmptyList.size() && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, currentItem)) != null && (aid = aweme.getAid()) != null && collection.contains(aid)) {
            Iterator it = CollectionsKt___CollectionsKt.takeLast(listEmptyList, Math.max((listEmptyList.size() - currentItem) - 1, 0)).iterator();
            int i = 0;
            while (true) {
                iNextIndex = -1;
                if (it.hasNext()) {
                    if (!CollectionsKt___CollectionsKt.contains(collection, ((Aweme) it.next()).getAid())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i);
            if (numValueOf2.intValue() >= 0) {
                numValueOf = Integer.valueOf(currentItem + 1 + numValueOf2.intValue());
            } else {
                List listTake = CollectionsKt___CollectionsKt.take(listEmptyList, Math.max(currentItem - 1, 0));
                ListIterator listIterator = listTake.listIterator(listTake.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    } else if (!CollectionsKt___CollectionsKt.contains(collection, ((Aweme) listIterator.previous()).getAid())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                Integer numValueOf3 = Integer.valueOf(iNextIndex);
                if (numValueOf3.intValue() >= 0) {
                    numValueOf = Integer.valueOf(numValueOf3.intValue());
                } else {
                    return;
                }
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                MomentFeedListFragmentPanel momentFeedListFragmentPanel2 = this.w;
                if (momentFeedListFragmentPanel2 != null && (viewPager = momentFeedListFragmentPanel2.getViewPager()) != null) {
                    viewPager.LJJIL(iIntValue, false);
                }
            }
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MomentFeedContext momentFeedContext;
        String userId;
        MomentFeedListFragmentPanel momentFeedListFragmentPanel;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraMobService nowCameraMobService;
        MomentFeedContext momentFeedContext2;
        MomentFeedContext momentFeedContext3;
        C1402880mV9 c1402880mV9LJJLI;
        MomentFeedPageParam momentFeedPageParam;
        MomentFeedPageParam momentFeedPageParam2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.v = view;
        C1404600mXv c1404600mXv = this.x;
        C0G80 model = null;
        if (c1404600mXv != null) {
            momentFeedContext = c1404600mXv.LIZJ;
        } else {
            momentFeedContext = null;
        }
        if (momentFeedContext == null || (momentFeedPageParam = momentFeedContext.k) == null || !Intrinsics.areEqual(momentFeedPageParam.isFromMomentTab(), Boolean.TRUE) || momentFeedContext.k.getUserId() == null || (momentFeedPageParam2 = momentFeedContext.k) == null || (userId = momentFeedPageParam2.getUserId()) == null) {
            userId = "";
        }
        C1404600mXv c1404600mXv2 = this.x;
        if (c1404600mXv2 != null && (momentFeedContext3 = c1404600mXv2.LIZJ) != null && (c1402880mV9LJJLI = momentFeedContext3.LJJLI()) != null) {
            c1402880mV9LJJLI.i.setValue(userId);
        }
        InterfaceC1403840mWh interfaceC1403840mWh = this.y;
        if (interfaceC1403840mWh == null || (momentFeedListFragmentPanel = this.w) == null) {
            return;
        }
        C1404690mY4 c1404690mY4 = (C1404690mY4) this.r;
        if (c1404690mY4 != null) {
            C1404600mXv c1404600mXv3 = this.x;
            if (c1404600mXv3 != null) {
                momentFeedContext2 = c1404600mXv3.LIZJ;
            } else {
                momentFeedContext2 = null;
            }
            c1404690mY4.LJJJJZI(new C1404580mXt(this, interfaceC1403840mWh, momentFeedContext2));
        }
        T t2 = this.r;
        if (t2 != 0) {
            t2.LJJ(this.w);
        }
        T t3 = this.r;
        if (t3 != 0) {
            t3.LJJJJL(this.w);
        }
        momentFeedListFragmentPanel.onViewCreated(view, bundle);
        T t4 = this.r;
        if (t4 != 0) {
            model = t4.getModel();
        }
        momentFeedListFragmentPanel.setViewModel(model);
        momentFeedListFragmentPanel.LLLLLLZ(this);
        momentFeedListFragmentPanel.setCheckLoadMoreListener(this);
        momentFeedListFragmentPanel.setDeleteItemListener(this);
        momentFeedListFragmentPanel.setInsertItemListener(this);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        TV();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
            c2209381BSj.LIZ("page_root");
            c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (nowCameraMobService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowCameraMobService()) != null) {
            nowCameraMobService.mobSocialFeedListFragment(this.z, System.currentTimeMillis());
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1001, viewGroup, false);
    }
}
