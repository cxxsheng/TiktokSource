package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C0XK7;
import X.C1077980e37;
import X.C859310Xgc;
import X.C859370Xgi;
import X.C859400Xgl;
import X.C859600Xh5;
import X.C859610Xh6;
import X.InterfaceC850150XGo;
import X.RunnableC859360Xgh;
import Y.AComparatorS67S0000000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotCons;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.ExtendCommentStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ExtendCommentItemView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentExtendDiscussHolder;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HotSearchCommentListFragment extends AmeBaseFragment {
    public static final /* synthetic */ int q = 0;
    public C859310Xgc c;
    public RecyclerView d;
    public boolean e;
    public C859370Xgi f;
    public HotSpotSearchCommentListAdapter g;
    public DmtStatusView h;
    public DmtStatusView.Builder j;
    public boolean k;
    public HotFlowCardItem l;

    /* renamed from: m, reason: collision with root package name */
    public HotFlowCardItem f10422m;
    public boolean n;
    public boolean o;
    public HotSearchCommentExtendDiscussHolder p;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/hotsearch/comment/tabs/HotSearchCommentListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSearchCommentListFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        vV(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        vV(true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        FpsMonitorFactory.Companion.create("hotspot_discussion").stop();
    }

    public final void uV() {
        List<View> children;
        ExtendCommentItemView extendCommentItemView;
        String sentence;
        ExtendCommentItemView extendCommentItemView2;
        String sentence2;
        long j;
        String sentenceId;
        String sentence3;
        C859600Xh5 c859600Xh5;
        HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        HotSearchCommentExtendDiscussHolder hotSearchCommentExtendDiscussHolder;
        if (this.p == null && (hotSpotSearchCommentListAdapter = this.g) != null) {
            Iterator<T> it = hotSpotSearchCommentListAdapter.LLLLJI().getData().getData().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer cardType = ((HotFlowCardItem) next).getCardType();
                if (cardType != null && cardType.intValue() == 8) {
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        RecyclerView recyclerView = this.d;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof HotSearchCommentExtendDiscussHolder) {
                            hotSearchCommentExtendDiscussHolder = (HotSearchCommentExtendDiscussHolder) viewHolderFindViewHolderForAdapterPosition;
                        } else {
                            hotSearchCommentExtendDiscussHolder = null;
                        }
                        this.p = hotSearchCommentExtendDiscussHolder;
                    }
                } else {
                    i = i2;
                }
            }
        }
        HotSearchCommentExtendDiscussHolder hotSearchCommentExtendDiscussHolder2 = this.p;
        if (hotSearchCommentExtendDiscussHolder2 != null) {
            boolean z = this.e;
            LinearLayout linearLayout = hotSearchCommentExtendDiscussHolder2.a;
            if (linearLayout != null && (children = ViewKt.getChildren(linearLayout)) != null) {
                for (View view : children) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h4a);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && ViewUtils.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) && z) {
                        if ((view instanceof ExtendCommentItemView) && (extendCommentItemView2 = (ExtendCommentItemView) view) != null && !extendCommentItemView2.f) {
                            extendCommentItemView2.f = true;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("view visible: ");
                            ExtendCommentStruct extendCommentStruct = extendCommentItemView2.g;
                            if (extendCommentStruct != null) {
                                sentence2 = extendCommentStruct.getSentence();
                            } else {
                                sentence2 = null;
                            }
                            sb.append(sentence2);
                            StringBuilderCache.release(sb);
                            final DuxTextSwitcher commentTextSwitcher = extendCommentItemView2.getCommentTextSwitcher();
                            C859610Xh6 c859610Xh6 = commentTextSwitcher.a;
                            if (c859610Xh6 != null && (c859600Xh5 = c859610Xh6.LIZLLL) != null) {
                                j = c859600Xh5.LIZIZ;
                            } else {
                                j = 1000;
                            }
                            commentTextSwitcher.b = true;
                            commentTextSwitcher.getMUiHander().postDelayed(new Runnable() { // from class: X.0Xgk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxTextSwitcher duxTextSwitcher = commentTextSwitcher;
                                    if (duxTextSwitcher.b) {
                                        duxTextSwitcher.LIZIZ();
                                    }
                                }
                            }, j);
                            ExtendCommentStruct extendCommentStruct2 = extendCommentItemView2.g;
                            if (extendCommentStruct2 != null) {
                                sentenceId = extendCommentStruct2.getSentenceId();
                            } else {
                                sentenceId = null;
                            }
                            ExtendCommentStruct extendCommentStruct3 = extendCommentItemView2.g;
                            if (extendCommentStruct3 != null) {
                                sentence3 = extendCommentStruct3.getSentence();
                            } else {
                                sentence3 = null;
                            }
                            extendCommentItemView2.LIZIZ("more_hotspot_discussion_item_show", sentenceId, sentence3);
                        }
                    } else if ((view instanceof ExtendCommentItemView) && (extendCommentItemView = (ExtendCommentItemView) view) != null && extendCommentItemView.f) {
                        extendCommentItemView.f = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("view invisible: ");
                        ExtendCommentStruct extendCommentStruct4 = extendCommentItemView.g;
                        if (extendCommentStruct4 != null) {
                            sentence = extendCommentStruct4.getSentence();
                        } else {
                            sentence = null;
                        }
                        sb2.append(sentence);
                        StringBuilderCache.release(sb2);
                        extendCommentItemView.getCommentTextSwitcher().LJ();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem> wV() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment.wV():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        vV(z);
    }

    @Subscribe
    public final void onCommentPublishEvent(C859400Xgl event) {
        C859310Xgc c859310Xgc;
        SortType sortType;
        C859310Xgc c859310Xgc2;
        InterfaceC850150XGo<Long, HotFlowCardItem> paging;
        C0XK7 c0xk7LIZJ;
        Comment comment;
        String sentenceId;
        HotSearchCommentParam hotSearchCommentParam;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null && event.LIZIZ == activity.hashCode() && (c859310Xgc = this.c) != null && (sortType = c859310Xgc.f) != null && sortType.ordinal() == event.LIZJ && (c859310Xgc2 = this.c) != null && (paging = c859310Xgc2.getPaging()) != null && (c0xk7LIZJ = paging.LIZJ()) != null) {
            if (c0xk7LIZJ.size() != 0) {
                c0xk7LIZJ.LJIIIIZZ(0, event.LIZ);
                Lazy lazy = HotSpotCons.LIZ;
                HotFlowCardInfoStruct data = event.LIZ.getData();
                if (data != null) {
                    comment = data.getComment();
                } else {
                    comment = null;
                }
                C859370Xgi c859370Xgi = this.f;
                if (c859370Xgi == null || (hotSearchCommentParam = c859370Xgi.c) == null || (sentenceId = hotSearchCommentParam.getSentenceId()) == null) {
                    sentenceId = "";
                }
                HotSpotCons.LIZJ(comment, sentenceId);
            } else {
                this.f10422m = event.LIZ;
                HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter = this.g;
                if (hotSpotSearchCommentListAdapter != null) {
                    EzListAdapter.LLLLLJIL(hotSpotSearchCommentListAdapter);
                }
            }
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Xgj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = this.a.d;
                        if (recyclerView2 != null) {
                            recyclerView2.scrollToPosition(0);
                        }
                    }
                });
            }
        }
    }

    public final void vV(boolean z) {
        if (z) {
            if (!this.e && getUserVisibleHintCompat() && isResumed() && this.d != null) {
                this.e = true;
                C859310Xgc c859310Xgc = this.c;
                if (c859310Xgc != null && c859310Xgc.size() == 0) {
                    C1077980e37.LIZ(HotSpotPageState.DATA_REQUEST, false);
                    HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter = this.g;
                    if (hotSpotSearchCommentListAdapter != null) {
                        EzListViewModel ezListViewModel = hotSpotSearchCommentListAdapter.e;
                        if (ezListViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            ezListViewModel = null;
                        }
                        ezListViewModel.refresh(true);
                    }
                }
            }
        } else {
            this.e = false;
        }
        uV();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0084 A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:3:0x0005, B:6:0x0010, B:8:0x0016, B:10:0x0021, B:12:0x0025, B:14:0x0029, B:18:0x0032, B:20:0x0038, B:22:0x0044, B:24:0x004a, B:25:0x0052, B:27:0x005e, B:29:0x0064, B:30:0x006c, B:32:0x0072, B:34:0x0078, B:36:0x007e, B:38:0x0084, B:40:0x0090, B:42:0x0096, B:43:0x009d, B:45:0x00a9, B:47:0x00af, B:48:0x00b6, B:50:0x00ba, B:51:0x00c7, B:53:0x00cc, B:55:0x00d2, B:57:0x00dd, B:61:0x00e7, B:63:0x00eb, B:65:0x00f1, B:67:0x00f5, B:69:0x00fb, B:70:0x0108, B:72:0x0116, B:73:0x011a, B:75:0x011e, B:77:0x0122, B:81:0x012b, B:82:0x012e, B:83:0x014b, B:85:0x0151, B:87:0x0157, B:89:0x0164, B:91:0x0168, B:93:0x016c, B:95:0x0172, B:97:0x0176, B:99:0x017c), top: B:105:0x0005 }] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentEvent(X.C1051100dLl r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment.onCommentEvent(X.0dLl):void");
    }

    public final void xV(boolean z) {
        SortType sortType;
        SortType sortType2;
        Comment comment;
        String sentenceId;
        HotSearchCommentParam hotSearchCommentParam;
        C859370Xgi c859370Xgi;
        C859310Xgc c859310Xgc;
        InterfaceC850150XGo<Long, HotFlowCardItem> paging;
        C0XK7 c0xk7LIZJ;
        List<T> list;
        InterfaceC850150XGo<Long, HotFlowCardItem> paging2;
        C0XK7 c0xk7LIZJ2;
        InterfaceC850150XGo<Long, HotFlowCardItem> paging3;
        C0XK7 c0xk7LIZJ3;
        String cid;
        Comment comment2;
        try {
            C859310Xgc c859310Xgc2 = this.c;
            if (c859310Xgc2 != null) {
                sortType = c859310Xgc2.f;
            } else {
                sortType = null;
            }
            Objects.toString(sortType);
            C859310Xgc c859310Xgc3 = this.c;
            if (c859310Xgc3 != null) {
                sortType2 = c859310Xgc3.f;
            } else {
                sortType2 = null;
            }
            if (sortType2 == SortType.REALTIME || z) {
                List<HotFlowCardItem> listWV = wV();
                if (listWV != null && (c859310Xgc = this.c) != null && (paging = c859310Xgc.getPaging()) != null && (c0xk7LIZJ = paging.LIZJ()) != null && (list = c0xk7LIZJ.LIZIZ) != 0) {
                    Object[] objArrPlus = ArraysKt___ArraysJvmKt.plus(list.toArray(new HotFlowCardItem[0]), (Collection) listWV);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : objArrPlus) {
                        HotFlowCardInfoStruct data = ((HotFlowCardItem) obj).getData();
                        if (data != null && (comment2 = data.getComment()) != null) {
                            cid = comment2.getCid();
                        } else {
                            cid = null;
                        }
                        if (hashSet.add(cid)) {
                            arrayList.add(obj);
                        }
                    }
                    List listReversed = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS67S0000000_13(8)));
                    C859310Xgc c859310Xgc4 = this.c;
                    if (c859310Xgc4 != null && (paging3 = c859310Xgc4.getPaging()) != null && (c0xk7LIZJ3 = paging3.LIZJ()) != null) {
                        c0xk7LIZJ3.LJFF(CollectionsKt___CollectionsKt.toSet(list));
                    }
                    C859310Xgc c859310Xgc5 = this.c;
                    if (c859310Xgc5 != null && (paging2 = c859310Xgc5.getPaging()) != null && (c0xk7LIZJ2 = paging2.LIZJ()) != null) {
                        c0xk7LIZJ2.LJI(0, listReversed);
                    }
                }
                RecyclerView recyclerView = this.d;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0M83
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.RecycledViewPool recycledViewPool;
                            try {
                                RecyclerView recyclerView2 = this.a.d;
                                if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
                                    recycledViewPool.clear();
                                }
                                HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter = this.a.g;
                                if (hotSpotSearchCommentListAdapter != null) {
                                    hotSpotSearchCommentListAdapter.notifyDataSetChanged();
                                }
                                RecyclerView recyclerView3 = this.a.d;
                                if (recyclerView3 != null) {
                                    recyclerView3.scrollToPosition(0);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.com4.tab3.HotSearchCommentListFragment$insertStoredPublishItems$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                th.getMessage();
                            }
                        }
                    });
                }
                if (!z || (c859370Xgi = this.f) == null || c859370Xgi.i < 2) {
                    this.o = true;
                } else {
                    View view = getView();
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new RunnableC859360Xgh(this));
                    }
                }
                HotFlowCardItem hotFlowCardItem = this.f10422m;
                if (hotFlowCardItem != null) {
                    Lazy lazy = HotSpotCons.LIZ;
                    HotFlowCardInfoStruct data2 = hotFlowCardItem.getData();
                    if (data2 != null) {
                        comment = data2.getComment();
                    } else {
                        comment = null;
                    }
                    C859370Xgi c859370Xgi2 = this.f;
                    if (c859370Xgi2 == null || (hotSearchCommentParam = c859370Xgi2.c) == null || (sentenceId = hotSearchCommentParam.getSentenceId()) == null) {
                        sentenceId = "";
                    }
                    HotSpotCons.LIZJ(comment, sentenceId);
                    this.f10422m = null;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.com4.tab3.hot8", "inssto4pubite", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0356  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1601, viewGroup, false);
    }
}
