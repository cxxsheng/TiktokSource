package com.ss.android.ugc.aweme.xtab.newtab.view;

import X.AbstractC932020aFh;
import X.AbstractRunnableC939990aSY;
import X.C0APH;
import X.C0XNL;
import X.C1621630sBy;
import X.C931970aFc;
import X.C931990aFe;
import X.C932000aFf;
import X.C932080aFn;
import X.C932530aGW;
import X.C933440aHz;
import X.InterfaceC931810aFM;
import X.InterfaceC931920aFX;
import X.InterfaceC932060aFl;
import X.InterfaceC932330aGC;
import Y.ASListenerS13S0100000_22;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.LiveTabCommonLayoutManager;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui.LiveTabCommonRecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveChannelMultiTabView extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public final String a;
    public final LiveTabCommonRecyclerView b;
    public C932000aFf c;
    public LiveTabCommonLayoutManager d;
    public final List<C0APH> e;
    public InterfaceC931920aFX f;
    public C932080aFn g;
    public InterfaceC932060aFl h;
    public LiveMultiTabScene i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveChannelMultiTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final C933440aHz getChannelViewModel() {
        InterfaceC931920aFX interfaceC931920aFX = this.f;
        if (interfaceC931920aFX != null) {
            return interfaceC931920aFX.LIZJ();
        }
        return null;
    }

    private final LiveTabFeedCommonViewModel getFeedCommonViewModel() {
        InterfaceC931920aFX interfaceC931920aFX = this.f;
        if (interfaceC931920aFX != null) {
            return interfaceC931920aFX.LIZ();
        }
        return null;
    }

    public final void LIZJ() {
        MutableLiveData<Pair<LiveMultiTabScene, Integer>> mutableLiveData;
        Pair<LiveMultiTabScene, Integer> value;
        LiveTabFeedCommonViewModel feedCommonViewModel = getFeedCommonViewModel();
        if (feedCommonViewModel != null && (mutableLiveData = feedCommonViewModel.n) != null && (value = mutableLiveData.getValue()) != null) {
            int iIntValue = value.getSecond().intValue();
            LiveTabCommonLayoutManager liveTabCommonLayoutManager = this.d;
            if (liveTabCommonLayoutManager != null) {
                int iFindFirstCompletelyVisibleItemPosition = liveTabCommonLayoutManager.findFirstCompletelyVisibleItemPosition();
                LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.d;
                if (liveTabCommonLayoutManager2 != null) {
                    int iFindLastCompletelyVisibleItemPosition = liveTabCommonLayoutManager2.findLastCompletelyVisibleItemPosition();
                    if (iIntValue < iFindFirstCompletelyVisibleItemPosition || iIntValue > iFindLastCompletelyVisibleItemPosition) {
                        LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.b;
                        if (liveTabCommonRecyclerView != null) {
                            liveTabCommonRecyclerView.scrollToPosition(iIntValue);
                        }
                        C932530aGW.LIZIZ(this.a, "scroll once");
                    }
                }
            }
        }
    }

    public final void LIZLLL() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        String moduleName;
        LiveTabCommonLayoutManager liveTabCommonLayoutManager = this.d;
        if (liveTabCommonLayoutManager != null) {
            iFindFirstVisibleItemPosition = liveTabCommonLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.d;
        if (liveTabCommonLayoutManager2 != null) {
            iFindLastVisibleItemPosition = liveTabCommonLayoutManager2.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindLastVisibleItemPosition > CollectionsKt__CollectionsKt.getLastIndex(this.e) || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            C0APH c0aph = (C0APH) ((ArrayList) this.e).get(iFindFirstVisibleItemPosition);
            LiveMultiTabScene liveMultiTabScene = this.i;
            if (liveMultiTabScene == null || (moduleName = liveMultiTabScene.getModuleName()) == null) {
                moduleName = "";
            }
            LiveChannelLogger.LJIIIZ(c0aph, iFindFirstVisibleItemPosition, moduleName);
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0aFs] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0aDI, X.0aFn, com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider, java.lang.Object] */
    public final void LJFF() {
        final LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        if (LiveTabPerformanceOptSetting.LIZ(64) && (liveTabCommonRecyclerView = this.b) != null && this.c != null && this.g == null) {
            Intrinsics.checkNotNull(liveTabCommonRecyclerView);
            final C932000aFf adapter = this.c;
            Intrinsics.checkNotNull(adapter);
            int iLIZJ = LiveTabPerformanceOptSetting.LIZIZ().LIZJ();
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            liveTabCommonRecyclerView.getRecycledViewPool().setMaxRecycledViews(0, iLIZJ);
            final ?? r0 = new InterfaceC932330aGC() { // from class: X.0aFs
                @Override // X.InterfaceC932330aGC
                public final RecyclerView.ViewHolder LIZ(int i) {
                    if (i == 0) {
                        return adapter.createViewHolder(liveTabCommonRecyclerView, i);
                    }
                    return null;
                }

                @Override // X.InterfaceC932330aGC
                public final void LIZIZ(int i, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRelease, type:");
                    sb.append(i);
                    sb.append(", viewHolder:");
                    sb.append(viewHolder);
                    C932530aGW.LIZ("LiveTabMultiTabViewHolderProvider", StringBuilderCache.release(sb));
                    liveTabCommonRecyclerView.getRecycledViewPool().putRecycledView(viewHolder);
                }
            };
            ?? r3 = new AbsLiveTabViewHolderPreloadProvider(r0) { // from class: X.0aFn
                @Override // X.InterfaceC930530aDI
                public final String LLJLLIL() {
                    return "LiveTabMultiTabViewHolderProvider";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r0);
                    Intrinsics.checkNotNullParameter(r0, "preloadHelper");
                }
            };
            r3.LIZIZ(new C931970aFc(0, iLIZJ));
            this.g = r3;
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreloadProvider ");
            sb.append((Object) r3);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            C932000aFf c932000aFf = this.c;
            if (c932000aFf != null) {
                c932000aFf.e = r3;
            }
            r3.LIZ();
        }
    }

    public final void setRvFadingLength(float f) {
        LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.b;
        if (liveTabCommonRecyclerView != null) {
            liveTabCommonRecyclerView.setHorizontalFadingEdgeEnabled(true);
            liveTabCommonRecyclerView.setFadingEdgeLength(C1621630sBy.LIZJ(f));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveChannelMultiTabView", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveChannelMultiTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(InterfaceC931920aFX interfaceC931920aFX) {
        Context context;
        LiveData liveData;
        InterfaceC931810aFM interfaceC931810aFM;
        this.f = interfaceC931920aFX;
        LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.b;
        if (liveTabCommonRecyclerView != null) {
            liveTabCommonRecyclerView.setCommonVM(getFeedCommonViewModel());
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.f;
        if (interfaceC931920aFX2 != null) {
            this.c = new C932000aFf(interfaceC931920aFX2);
            InterfaceC931920aFX interfaceC931920aFX3 = this.f;
            if (interfaceC931920aFX3 != null) {
                context = interfaceC931920aFX3.getContext();
            } else {
                context = null;
            }
            this.d = new LiveTabCommonLayoutManager(context);
            LiveTabCommonRecyclerView liveTabCommonRecyclerView2 = this.b;
            if (liveTabCommonRecyclerView2 != null) {
                liveTabCommonRecyclerView2.setAdapter(this.c);
                liveTabCommonRecyclerView2.setLayoutManager(this.d);
                final C931990aFe c931990aFe = new C931990aFe(this);
                liveTabCommonRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(c931990aFe) { // from class: X.0QRg
                    public final InterfaceC674580QRh a;
                    public final int b;
                    public final int c;

                    {
                        Intrinsics.checkNotNullParameter(c931990aFe, "callback");
                        this.a = c931990aFe;
                        this.b = (int) UIUtils.dip2Px(c931990aFe.LIZIZ(), 12.0f);
                        this.c = (int) UIUtils.dip2Px(c931990aFe.LIZIZ(), 4.0f);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Pair pair;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition == 0) {
                            pair = new Pair(Integer.valueOf(this.b), Integer.valueOf(this.c));
                        } else if (childAdapterPosition == this.a.LIZ() - 1) {
                            pair = new Pair(Integer.valueOf(this.c), Integer.valueOf(this.c));
                        } else {
                            pair = new Pair(Integer.valueOf(this.c), Integer.valueOf(this.c));
                        }
                        int iIntValue = ((Number) pair.getFirst()).intValue();
                        int iIntValue2 = ((Number) pair.getSecond()).intValue();
                        outRect.left = iIntValue;
                        outRect.right = iIntValue2;
                    }
                });
                liveTabCommonRecyclerView2.addOnScrollListener(new ASListenerS13S0100000_22(this, 4));
            }
            if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LJ()) {
                LJFF();
                return;
            }
            LiveTabFeedCommonViewModel feedCommonViewModel = getFeedCommonViewModel();
            if (feedCommonViewModel == null || (liveData = (LiveData) feedCommonViewModel.B.getValue()) == null || (interfaceC931810aFM = (InterfaceC931810aFM) liveData.getValue()) == null) {
                return;
            }
            interfaceC931810aFM.LIZ(new AbstractRunnableC939990aSY() { // from class: X.0aFm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LJFF();
                }

                {
                    super("multab_tab");
                }
            });
        }
    }

    public final void LJ(C0APH selectedItem) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        LiveTabCommonLayoutManager liveTabCommonLayoutManager;
        LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        int width;
        View viewFindViewByPosition;
        int width2;
        View viewFindViewByPosition2;
        AbstractC932020aFh abstractC932020aFh;
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.d;
        if (liveTabCommonLayoutManager2 != null) {
            iFindFirstVisibleItemPosition = liveTabCommonLayoutManager2.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager3 = this.d;
        if (liveTabCommonLayoutManager3 != null) {
            iFindLastVisibleItemPosition = liveTabCommonLayoutManager3.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((C0APH) it.next()).LIZ == selectedItem.LIZ) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (iFindFirstVisibleItemPosition != -1 && iFindFirstVisibleItemPosition <= CollectionsKt__CollectionsKt.getLastIndex(this.e) && iFindLastVisibleItemPosition != -1 && iFindLastVisibleItemPosition <= CollectionsKt__CollectionsKt.getLastIndex(this.e) && i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(this.e)) {
            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                int i2 = iFindFirstVisibleItemPosition;
                while (true) {
                    LiveTabCommonRecyclerView liveTabCommonRecyclerView2 = this.b;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (liveTabCommonRecyclerView2 != null) {
                        viewHolderFindViewHolderForAdapterPosition = liveTabCommonRecyclerView2.findViewHolderForAdapterPosition(i2);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC932020aFh) && (abstractC932020aFh = (AbstractC932020aFh) viewHolderFindViewHolderForAdapterPosition) != null) {
                        abstractC932020aFh.h2(selectedItem);
                    }
                    if (i2 == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (selectedItem.LIZ == ((C0APH) ((ArrayList) this.e).get(iFindFirstVisibleItemPosition)).LIZ) {
                LiveTabCommonRecyclerView liveTabCommonRecyclerView3 = this.b;
                if (liveTabCommonRecyclerView3 != null) {
                    LiveTabCommonLayoutManager liveTabCommonLayoutManager4 = this.d;
                    if (liveTabCommonLayoutManager4 != null && (viewFindViewByPosition2 = liveTabCommonLayoutManager4.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
                        width2 = viewFindViewByPosition2.getWidth();
                    } else {
                        width2 = 0;
                    }
                    liveTabCommonRecyclerView3.scrollBy(-width2, 0);
                    return;
                }
                return;
            }
            if (selectedItem.LIZ == ((C0APH) ((ArrayList) this.e).get(iFindLastVisibleItemPosition)).LIZ && (liveTabCommonRecyclerView = this.b) != null) {
                LiveTabCommonLayoutManager liveTabCommonLayoutManager5 = this.d;
                if (liveTabCommonLayoutManager5 != null && (viewFindViewByPosition = liveTabCommonLayoutManager5.findViewByPosition(iFindLastVisibleItemPosition)) != null) {
                    width = viewFindViewByPosition.getWidth();
                } else {
                    width = 0;
                }
                liveTabCommonRecyclerView.scrollBy(width, 0);
            }
            if ((i < iFindFirstVisibleItemPosition || i > iFindLastVisibleItemPosition) && this.b != null && (liveTabCommonLayoutManager = this.d) != null) {
                liveTabCommonLayoutManager.scrollToPositionWithOffset(i, 0);
            }
        }
    }

    public final void LIZ(String caller, List tabItems) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Intrinsics.checkNotNullParameter(tabItems, "tabItems");
        Intrinsics.checkNotNullParameter(caller, "caller");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(caller);
        sb.append(" --- tabSize: ");
        final ArrayList arrayList = (ArrayList) tabItems;
        sb.append(arrayList.size());
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        if (arrayList.isEmpty()) {
            if (!((ArrayList) this.e).isEmpty()) {
                ((ArrayList) this.e).clear();
                C932000aFf c932000aFf = this.c;
                if (c932000aFf != null) {
                    c932000aFf.LLLLIL(this.e, !((ArrayList) c932000aFf.c).isEmpty());
                }
                LiveTabFeedCommonViewModel feedCommonViewModel = getFeedCommonViewModel();
                if (feedCommonViewModel != null && (mutableLiveData3 = feedCommonViewModel.c) != null) {
                    Boolean value = mutableLiveData3.getValue();
                    Boolean bool = Boolean.FALSE;
                    if (!Intrinsics.areEqual(value, bool)) {
                        mutableLiveData3.setValue(bool);
                    }
                }
                InterfaceC932060aFl interfaceC932060aFl = this.h;
                if (interfaceC932060aFl != null) {
                    interfaceC932060aFl.onDismiss();
                }
                String str2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(caller);
                sb2.append(" --- tab data is empty, clear multitab area!");
                C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
            }
            String str3 = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(caller);
            sb3.append(" --- empty tab data proccess done");
            C932530aGW.LJ(str3, StringBuilderCache.release(sb3));
            return;
        }
        if (arrayList.size() == 1) {
            ((ArrayList) this.e).clear();
            C932000aFf c932000aFf2 = this.c;
            if (c932000aFf2 != null) {
                c932000aFf2.LLLLIL(this.e, true);
            }
            LiveTabFeedCommonViewModel feedCommonViewModel2 = getFeedCommonViewModel();
            if (feedCommonViewModel2 != null && (mutableLiveData2 = feedCommonViewModel2.c) != null) {
                Boolean value2 = mutableLiveData2.getValue();
                Boolean bool2 = Boolean.FALSE;
                if (!Intrinsics.areEqual(value2, bool2)) {
                    mutableLiveData2.setValue(bool2);
                }
            }
            InterfaceC932060aFl interfaceC932060aFl2 = this.h;
            if (interfaceC932060aFl2 != null) {
                interfaceC932060aFl2.onDismiss();
            }
            String str4 = this.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(caller);
            sb4.append(" --- tab data size is one, clear multitab area!");
            C932530aGW.LJ(str4, StringBuilderCache.release(sb4));
            return;
        }
        InterfaceC932060aFl interfaceC932060aFl3 = this.h;
        if (interfaceC932060aFl3 != null) {
            interfaceC932060aFl3.onShow();
        }
        LiveTabFeedCommonViewModel feedCommonViewModel3 = getFeedCommonViewModel();
        if (feedCommonViewModel3 != null && (mutableLiveData = feedCommonViewModel3.c) != null) {
            Boolean value3 = mutableLiveData.getValue();
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.areEqual(value3, bool3)) {
                mutableLiveData.setValue(bool3);
            }
        }
        C932000aFf c932000aFf3 = this.c;
        if (c932000aFf3 != null && (!((ArrayList) c932000aFf3.c).isEmpty()) && !((C0APH) ((ArrayList) c932000aFf3.c).get(0)).LJIIL) {
            final List<C0APH> list = this.e;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, arrayList) { // from class: X.0aFg
                public final List<C0APH> a;
                public final List<C0APH> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final Object getChangePayload(int i, int i2) {
                    return "main_live_tab_partial_update";
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list, "oldData");
                    Intrinsics.checkNotNullParameter(arrayList, "newData");
                    this.a = list;
                    this.b = arrayList;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    return Intrinsics.areEqual(this.a.get(i).LIZJ, this.b.get(i2).LIZJ);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    if (this.a.get(i).LIZ == this.b.get(i2).LIZ) {
                        return true;
                    }
                    return false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            ((ArrayList) this.e).clear();
            ((ArrayList) this.e).addAll(arrayList);
            C932000aFf c932000aFf4 = this.c;
            if (c932000aFf4 != null) {
                c932000aFf4.LLLLIL(this.e, false);
            }
            C932000aFf c932000aFf5 = this.c;
            if (c932000aFf5 != null) {
                diffResultCalculateDiff.dispatchUpdatesTo(c932000aFf5);
            }
            String str5 = this.a;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(caller);
            sb5.append(" --- try partial update multitab area!");
            C932530aGW.LJ(str5, StringBuilderCache.release(sb5));
            InterfaceC932060aFl interfaceC932060aFl4 = this.h;
            if (interfaceC932060aFl4 != null) {
                interfaceC932060aFl4.LIZIZ();
            }
            LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.b;
            if (liveTabCommonRecyclerView != null) {
                TimonTransmit.android_view_View_post(liveTabCommonRecyclerView, new Runnable() { // from class: X.0aFo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL();
                    }
                });
                return;
            }
            return;
        }
        String str6 = this.a;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(caller);
        sb6.append(" --- update all");
        C932530aGW.LJ(str6, StringBuilderCache.release(sb6));
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(arrayList);
        C932000aFf c932000aFf6 = this.c;
        if (c932000aFf6 != null) {
            c932000aFf6.LLLLIL(this.e, true);
        }
        InterfaceC932060aFl interfaceC932060aFl5 = this.h;
        if (interfaceC932060aFl5 == null) {
            return;
        }
        interfaceC932060aFl5.LIZ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveChannelMultiTabView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = "LiveChannelMultiTabView";
        this.e = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d23a1, this, true);
        this.b = (LiveTabCommonRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o82);
    }
}
