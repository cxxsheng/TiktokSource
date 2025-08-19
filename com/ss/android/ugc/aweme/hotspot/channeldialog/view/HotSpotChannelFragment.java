package com.ss.android.ugc.aweme.hotspot.channeldialog.view;

import X.C094F;
import X.C1319460kKb;
import X.C1319580kKn;
import X.C1319610kKq;
import X.C1319940kLN;
import X.C1EHU;
import X.C2264931DeC;
import X.C509510Jrm;
import Y.AObserverS258S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelFragment;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class HotSpotChannelFragment extends AmeBaseFragment {
    public static final /* synthetic */ int l = 0;
    public RecyclerView e;
    public C1319940kLN f;
    public LinearLayoutManager g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 309));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 310));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 307));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 308));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(356));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/channeldialog/view/HotSpotChannelFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSpotChannelFragment";
    }

    public final HotSpotMainViewModel uV() {
        return (HotSpotMainViewModel) this.d.getValue();
    }

    public final void wV() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0kKj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HotSpotChannelFragment hotSpotChannelFragment;
                    HotSpotMainViewModel hotSpotMainViewModelUV;
                    C1319580kKn c1319580kKnEl1;
                    LinearLayoutManager linearLayoutManager;
                    HotSpotBoardTabStruct hotSpotBoardTabStruct = (HotSpotBoardTabStruct) this.a.c.getValue();
                    if (hotSpotBoardTabStruct != null && (hotSpotMainViewModelUV = (hotSpotChannelFragment = this.a).uV()) != null && (c1319580kKnEl1 = hotSpotMainViewModelUV.el1(C1319460kKb.LIZIZ(hotSpotBoardTabStruct.getMBoardType(), hotSpotBoardTabStruct.getMBoardSubType()))) != null && (linearLayoutManager = hotSpotChannelFragment.g) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(c1319580kKnEl1.f, c1319580kKnEl1.g);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        C1319580kKn c1319580kKn;
        int iFindFirstVisibleItemPosition;
        HotSpotMainViewModel hotSpotMainViewModelUV;
        C1319580kKn c1319580kKnEl1;
        View viewFindViewByPosition;
        super.onDetach();
        FragmentActivity activity = getActivity();
        int top = 0;
        if (activity != null && !activity.isDestroyed() && (c1319580kKn = (C1319580kKn) this.h.getValue()) != null && c1319580kKn.h) {
            LinearLayoutManager linearLayoutManager = this.g;
            if (linearLayoutManager != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = 0;
            }
            LinearLayoutManager linearLayoutManager2 = this.g;
            if (linearLayoutManager2 != null && (viewFindViewByPosition = linearLayoutManager2.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
                top = viewFindViewByPosition.getTop();
            }
            HotSpotBoardTabStruct hotSpotBoardTabStruct = (HotSpotBoardTabStruct) this.c.getValue();
            if (hotSpotBoardTabStruct != null && (hotSpotMainViewModelUV = uV()) != null && (c1319580kKnEl1 = hotSpotMainViewModelUV.el1(C1319460kKb.LIZIZ(hotSpotBoardTabStruct.getMBoardType(), hotSpotBoardTabStruct.getMBoardSubType()))) != null) {
                c1319580kKnEl1.f = iFindFirstVisibleItemPosition;
                c1319580kKnEl1.g = top;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        wV();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(final boolean z) {
        super.setUserVisibleHint(z);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HotSpotChannelFragment_setUserVisibleHint");
        transmitHandler.post(new Runnable() { // from class: X.0kKk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    HotSpotChannelFragment hotSpotChannelFragment = this;
                    C1319940kLN c1319940kLN = hotSpotChannelFragment.f;
                    if (c1319940kLN != null) {
                        c1319940kLN.LLLLIL((List) hotSpotChannelFragment.k.getValue(), null, true);
                    }
                    HotSpotChannelFragment hotSpotChannelFragment2 = this;
                    HotSpotBoardTabStruct hotSpotBoardTabStruct = (HotSpotBoardTabStruct) hotSpotChannelFragment2.c.getValue();
                    if (hotSpotBoardTabStruct != null && hotSpotChannelFragment2.uV() != null) {
                        C1320120kLf c1320120kLf = new C1320120kLf(null, null, null, null, hotSpotBoardTabStruct, false, null, 0, 0, 1007);
                        HotSpotMainViewModel hotSpotMainViewModelUV = this.uV();
                        if (hotSpotMainViewModelUV != null) {
                            hotSpotMainViewModelUV.Yk1(c1320120kLf, false, false, AFLambdaS326S0000000_28.get$arr$(358));
                        }
                    }
                }
            }
        });
    }

    public final void xV(HotSearchItem item) {
        String aid;
        C094F viewModel;
        C2264931DeC c2264931DeCLJIJJ;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isPlaceHolder) {
            return;
        }
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        C1319610kKq c1319610kKq = (C1319610kKq) this.j.getValue();
        if (c1319610kKq != null && (mutableLiveData = c1319610kKq.l) != null && (value = mutableLiveData.getValue()) != null) {
            aid = value.getAid();
        } else {
            aid = null;
        }
        if (companion2.LJIIL(aid) && (viewModel = companion.getInstance().getViewModel()) != null && (c2264931DeCLJIJJ = viewModel.LJIJJ()) != null) {
            c2264931DeCLJIJJ.setValue(Boolean.TRUE);
        }
        CleanModeService.INSTANCE.toggleCleanMode(getActivity(), "trending_page", new CleanModeCommand(false, "feed_player_mode"));
        HotSpotMainViewModel hotSpotMainViewModelUV = uV();
        if (hotSpotMainViewModelUV != null) {
            String word = item.getWord();
            Intrinsics.checkNotNullExpressionValue(word, "getWord(...)");
            HotSpotMainViewModel.ml1(hotSpotMainViewModelUV, word, item, "", false, false, 24);
        }
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0jug
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Boolean> mutableLiveData2;
                HotSpotMainViewModel hotSpotMainViewModelUV2 = this.a.uV();
                if (hotSpotMainViewModelUV2 != null && (mutableLiveData2 = hotSpotMainViewModelUV2.k) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(com.ss.android.ugc.aweme.discover.model.HotSearchItem r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            X.0kLN r0 = r8.f
            r5 = 0
            if (r0 == 0) goto Le5
            java.util.List<? extends com.ss.android.ugc.aweme.discover.model.HotSearchItem> r1 = r0.b
            r7 = 1
            r4 = 0
            if (r1 == 0) goto Le5
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Le5
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r9.getParentWord()
            r6 = -1
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r9.getParentWord()
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getWord()
        L25:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L57
            java.util.Iterator r2 = r1.iterator()
            r3 = 0
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r0
            java.lang.String r1 = r0.getWord()
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r9.getParentWord()
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getWord()
        L4a:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L7d
            int r3 = r3 + 1
            goto L30
        L53:
            r0 = r5
            goto L4a
        L55:
            r0 = r5
            goto L25
        L57:
            java.util.Iterator r3 = r1.iterator()
            r2 = 0
        L5c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r0
            java.lang.String r1 = r0.getWord()
            java.lang.String r0 = r9.getWord()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L79
            r6 = r2
        L77:
            r3 = r6
            goto Lc3
        L79:
            int r2 = r2 + 1
            goto L5c
        L7c:
            r3 = -1
        L7d:
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r9.getParentWord()
            if (r0 == 0) goto Lc3
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.getRelatedWords()
            if (r0 == 0) goto Lc3
            java.util.Iterator r5 = r0.iterator()
            r2 = 0
        L8e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r5.next()
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r0
            java.lang.String r1 = r0.getWord()
            java.lang.String r0 = r9.getWord()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lcc
            r6 = r2
        La9:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            if (r2 == 0) goto Lc3
            int r1 = r2.intValue()
            r0 = 2
            if (r1 <= r0) goto Lc3
            int r2 = r2.intValue()
            int r2 = r2 - r7
            r0 = 4634485491540951040(0x4051000000000000, double:68.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            int r2 = r2 * r0
            int r4 = r4 - r2
        Lc3:
            boolean r0 = com.ss.android.ugc.aweme.hotspot.ab.HotspotInnerBugfixAb.LIZ()
            if (r0 == 0) goto Lcf
            if (r3 >= 0) goto Lcf
            return
        Lcc:
            int r2 = r2 + 1
            goto L8e
        Lcf:
            r0 = 4638144666238189568(0x405e000000000000, double:120.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            int r4 = r4 + r0
            kotlin.Lazy r0 = r8.h
            java.lang.Object r0 = r0.getValue()
            X.0kKn r0 = (X.C1319580kKn) r0
            if (r0 == 0) goto Le4
            r0.f = r3
            r0.g = r4
        Le4:
            return
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelFragment.vV(com.ss.android.ugc.aweme.discover.model.HotSearchItem):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NextLiveData<HotSearchItem> nextLiveData;
        MutableLiveData<HotSearchItem> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        QLiveData<HotSearchListResponse> qLiveData;
        MutableLiveData<HotSearchListResponse> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vp_);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.g = linearLayoutManager;
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        C1319940kLN c1319940kLN = new C1319940kLN(this);
        this.f = c1319940kLN;
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1319940kLN);
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            recyclerView3.setRecycledViewPool(C1EHU.LIZ);
        }
        C1EHU.LIZ.setMaxRecycledViews(0, C1EHU.LIZJ);
        FpsMonitorFactory.Companion.create("hotspot_channel_recyclerView").startRecyclerView(this.e);
        C1319940kLN c1319940kLN2 = this.f;
        if (c1319940kLN2 != null) {
            c1319940kLN2.LLLLIL((List) this.k.getValue(), null, true);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1319580kKn c1319580kKn = (C1319580kKn) this.h.getValue();
            if (c1319580kKn != null && (mutableLiveData3 = c1319580kKn.a) != null) {
                mutableLiveData3.observe(activity, new C509510Jrm(new ALambdaS912S0100000_28(this, 155)));
            }
            C1319580kKn c1319580kKn2 = (C1319580kKn) this.h.getValue();
            if (c1319580kKn2 != null && (qLiveData = c1319580kKn2.b) != null) {
                qLiveData.observe(activity, new AObserverS258S0100000_28(this, 17));
            }
            C1319610kKq c1319610kKq = (C1319610kKq) this.j.getValue();
            if (c1319610kKq != null && (mutableLiveData2 = c1319610kKq.b) != null) {
                mutableLiveData2.observe(activity, new C509510Jrm(new ALambdaS912S0100000_28(this, 156)));
            }
            C1319610kKq c1319610kKq2 = (C1319610kKq) this.j.getValue();
            if (c1319610kKq2 != null && (mutableLiveData = c1319610kKq2.w) != null) {
                mutableLiveData.observe(activity, new C509510Jrm(new ALambdaS912S0100000_28(this, 157)));
            }
            HotSpotMainViewModel hotSpotMainViewModelUV = uV();
            if (hotSpotMainViewModelUV != null && (nextLiveData = hotSpotMainViewModelUV.l) != null) {
                nextLiveData.observe(activity, new C509510Jrm(new ALambdaS912S0100000_28(this, 158)));
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15db, viewGroup, false);
    }
}
