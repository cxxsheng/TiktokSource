package com.ss.android.ugc.aweme.live.goodsshelves.adapter;

import X.AbstractC2342381Gfp;
import X.C1511290pK0;
import X.C1GS9;
import X.C2341741Gen;
import X.C2341811Geu;
import X.C2342441Gfv;
import X.C2342481Gfz;
import X.C2342671GgI;
import X.C2343021Ggr;
import X.C509860JsL;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ClientStyleConfig;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS24S0102000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class LiveLocalLifePagedGoodsAdapter extends AbstractC2342381Gfp<C2342481Gfz, RecyclerView.ViewHolder> {
    public static final C2342671GgI l = new DiffUtil.ItemCallback<C2342481Gfz>() { // from class: X.1GgI
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(C2342481Gfz oldItem, C2342481Gfz newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(C2342481Gfz c2342481Gfz, C2342481Gfz newItem) {
            C2342481Gfz oldItem = c2342481Gfz;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (Intrinsics.areEqual(oldItem, newItem) && !oldItem.LIZLLL) {
                return true;
            }
            return false;
        }
    };
    public final Function0<Unit> c;
    public final Function0<Unit> d;
    public LinearLayoutManager e;
    public C1GS9 f;
    public LiveGoodsShelvesViewModel g;
    public int h;
    public FragmentActivity i;
    public int j;
    public Function0<Unit> k;

    public final LinearLayoutManager LLLLLL() {
        LinearLayoutManager linearLayoutManager = this.e;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        return null;
    }

    @Override // X.C1AJ2
    public final void LLLLJI() {
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.g;
        if (liveGoodsShelvesViewModel != null) {
            liveGoodsShelvesViewModel.ml1(SystemClock.elapsedRealtime());
        }
        this.c.invoke();
        this.d.invoke();
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            function0.invoke();
            this.k = null;
        }
    }

    public final String LLLLLJLJLL() {
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.g;
        if (liveGoodsShelvesViewModel == null || (liveLocalLifeShelfDSLEngine = liveGoodsShelvesViewModel.F) == null || (str = liveLocalLifeShelfDSLEngine.LJIIIZ) == null) {
            return LiveLocalLiveDSLSourceProvider.LIZJ();
        }
        return str;
    }

    public final void LLLLLJIL(final Function0<Unit> function0) {
        MutableLiveData<WeakReference<RecyclerView>> mutableLiveData;
        WeakReference<RecyclerView> value;
        RecyclerView recyclerView;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.g;
        if (liveGoodsShelvesViewModel != null && (mutableLiveData = liveGoodsShelvesViewModel.o) != null && (value = mutableLiveData.getValue()) != null && (recyclerView = value.get()) != null) {
            if (recyclerView.isComputingLayout()) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0JbD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            } else {
                function0.invoke();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) throws NumberFormatException {
        LiveGoodsShelvesCard liveGoodsShelvesCard;
        long j;
        String cardId;
        C2342481Gfz c2342481Gfz;
        try {
            PagedList<C2342481Gfz> pagedListLLLLIL = LLLLIL();
            if (pagedListLLLLIL != null && (c2342481Gfz = (C2342481Gfz) pagedListLLLLIL.LJIJI().get(i)) != null) {
                liveGoodsShelvesCard = c2342481Gfz.LIZ;
            } else {
                liveGoodsShelvesCard = null;
            }
            long cloneFlag = 1;
            if (liveGoodsShelvesCard == null || (cardId = liveGoodsShelvesCard.getCardId()) == null) {
                j = 1;
                if (liveGoodsShelvesCard != null) {
                }
                return j * cloneFlag;
            }
            j = Long.parseLong(cardId);
            cloneFlag = liveGoodsShelvesCard.getCloneFlag();
            return j * cloneFlag;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.ada.LiveLocalLifePagedGoodsAdapter", "gitid", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalLifePagedGoodsAdapter(Function0<Unit> checkShowListener, Function0<Unit> onListNotifyChangeListener) {
        super(l);
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        Intrinsics.checkNotNullParameter(onListNotifyChangeListener, "onListNotifyChangeListener");
        this.c = checkShowListener;
        this.d = onListNotifyChangeListener;
        setHasStableIds(true);
    }

    public final void LLLLLLJ(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, Fragment fragment) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = liveGoodsShelvesViewModel;
        if (liveGoodsShelvesViewModel != null && (mutableLiveData2 = liveGoodsShelvesViewModel.N) != null) {
            mutableLiveData2.observe(fragment, new C509860JsL(new ALambdaS935S0100000_51(this, 211)));
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.g;
        if (liveGoodsShelvesViewModel2 != null && (mutableLiveData = liveGoodsShelvesViewModel2.f11050O) != null) {
            mutableLiveData.observe(fragment, new C509860JsL(new ALambdaS935S0100000_51(this, 212)));
        }
    }

    public final void LLLLLLL(C2341741Gen c2341741Gen, int i) {
        int firstScreenCardNum;
        LiveData<PagedList<C2342481Gfz>> liveData;
        GoodsShelvesRepository goodsShelvesRepository;
        C2341811Geu c2341811GeuLIZJ;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel;
        int top;
        C2342481Gfz c2342481GfzDl1;
        LiveGoodsShelvesCard liveGoodsShelvesCard;
        View viewFindViewByPosition;
        GoodsShelvesRepository goodsShelvesRepository2;
        C2341811Geu c2341811GeuLIZJ2;
        ClientStyleConfig clientStyleConfig;
        LiveData<PagedList<C2342481Gfz>> liveData2;
        PagedList<C2342481Gfz> value = null;
        if (c2341741Gen == null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.g;
            if (liveGoodsShelvesViewModel2 != null && (liveData2 = liveGoodsShelvesViewModel2.H) != null) {
                value = liveData2.getValue();
            }
            LLLLLIL(value);
            return;
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = c2341741Gen.e;
        if (liveGoodsShelvesResponse != null && (clientStyleConfig = liveGoodsShelvesResponse.getClientStyleConfig()) != null) {
            firstScreenCardNum = clientStyleConfig.getFirstScreenCardNum();
        } else {
            firstScreenCardNum = 4;
        }
        Math.max(firstScreenCardNum, Math.max(4, i));
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.g;
        int localOrder = 0;
        if (liveGoodsShelvesViewModel3 != null && (goodsShelvesRepository = liveGoodsShelvesViewModel3.G) != null && (c2341811GeuLIZJ = goodsShelvesRepository.LIZJ()) != null && c2341811GeuLIZJ.LJIILIIL == 1 && ((liveGoodsShelvesViewModel = this.g) == null || (goodsShelvesRepository2 = liveGoodsShelvesViewModel.G) == null || (c2341811GeuLIZJ2 = goodsShelvesRepository2.LIZJ()) == null || c2341811GeuLIZJ2.LJI != 3)) {
            if (LLLLLL().getItemCount() > 0 && (viewFindViewByPosition = LLLLLL().findViewByPosition(LLLLLL().findFirstVisibleItemPosition())) != null) {
                top = viewFindViewByPosition.getTop();
            } else {
                top = 0;
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel4 = this.g;
            if (liveGoodsShelvesViewModel4 != null && (c2342481GfzDl1 = liveGoodsShelvesViewModel4.dl1()) != null && (liveGoodsShelvesCard = c2342481GfzDl1.LIZ) != null) {
                localOrder = liveGoodsShelvesCard.getLocalOrder();
            }
            this.k = new ALambdaS24S0102000_51(localOrder, this, top, 4);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel5 = this.g;
        if (liveGoodsShelvesViewModel5 != null && (liveData = liveGoodsShelvesViewModel5.H) != null) {
            value = liveData.getValue();
        }
        LLLLLIL(value);
    }

    @Override // X.AbstractC2342381Gfp
    public final void LLLLLILLIL(RecyclerView.ViewHolder holder, int i, List<Object> list) {
        Map<String, Object> map;
        int iLIZIZ;
        MutableLiveData<C2341741Gen> mutableLiveData;
        C2341741Gen value;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Boolean boolIsTalentShowcase;
        C1511290pK0 c1511290pK0;
        Map<String, Object> map2;
        int iLIZIZ2;
        MutableLiveData<C2341741Gen> mutableLiveData2;
        C2341741Gen value2;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2;
        Boolean boolIsTalentShowcase2;
        C1511290pK0 c1511290pK02;
        int iLIZIZ3;
        MutableLiveData<C2341741Gen> mutableLiveData3;
        C2341741Gen value3;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3;
        Boolean boolIsTalentShowcase3;
        C1511290pK0 c1511290pK03;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i > getItemCount() - 1) {
            return;
        }
        C2342481Gfz item = getItem(i);
        boolean zBooleanValue = false;
        if (item != null) {
            item.LIZLLL = false;
        }
        LiveGoodsShelvesCard liveGoodsShelvesCard = null;
        if (holder instanceof LiveLocalLifeGoodsShelvesViewHolder) {
            LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder = (LiveLocalLifeGoodsShelvesViewHolder) holder;
            if (item != null) {
                liveGoodsShelvesCard = item.LIZ;
            }
            FragmentActivity fragmentActivity = this.i;
            int i2 = this.h;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.g;
            if (liveGoodsShelvesViewModel != null && (c1511290pK03 = liveGoodsShelvesViewModel.K) != null) {
                iLIZIZ3 = c1511290pK03.LIZ;
            } else {
                iLIZIZ3 = ShelfDefaultTabManager.LIZIZ();
            }
            C1GS9 c1gs9 = this.f;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.g;
            if (liveGoodsShelvesViewModel2 != null && (mutableLiveData3 = liveGoodsShelvesViewModel2.I) != null && (value3 = mutableLiveData3.getValue()) != null && (liveGoodsShelvesResponse3 = value3.e) != null && (boolIsTalentShowcase3 = liveGoodsShelvesResponse3.isTalentShowcase()) != null) {
                zBooleanValue = boolIsTalentShowcase3.booleanValue();
            }
            liveLocalLifeGoodsShelvesViewHolder.h2(i, i2, iLIZIZ3, fragmentActivity, liveGoodsShelvesCard, c1gs9, Boolean.valueOf(zBooleanValue), false);
            return;
        }
        if (holder instanceof C2342441Gfv) {
            C2342441Gfv c2342441Gfv = (C2342441Gfv) holder;
            if (item != null) {
                map2 = item.LIZIZ;
                liveGoodsShelvesCard = item.LIZ;
            } else {
                map2 = null;
            }
            FragmentActivity fragmentActivity2 = this.i;
            int i3 = this.h;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.g;
            if (liveGoodsShelvesViewModel3 != null && (c1511290pK02 = liveGoodsShelvesViewModel3.K) != null) {
                iLIZIZ2 = c1511290pK02.LIZ;
            } else {
                iLIZIZ2 = ShelfDefaultTabManager.LIZIZ();
            }
            C1GS9 c1gs92 = this.f;
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel4 = this.g;
            if (liveGoodsShelvesViewModel4 != null && (mutableLiveData2 = liveGoodsShelvesViewModel4.I) != null && (value2 = mutableLiveData2.getValue()) != null && (liveGoodsShelvesResponse2 = value2.e) != null && (boolIsTalentShowcase2 = liveGoodsShelvesResponse2.isTalentShowcase()) != null) {
                zBooleanValue = boolIsTalentShowcase2.booleanValue();
            }
            c2342441Gfv.h2(map2, liveGoodsShelvesCard, i, fragmentActivity2, i3, iLIZIZ2, c1gs92, Boolean.valueOf(zBooleanValue));
            return;
        }
        if (!(holder instanceof C2343021Ggr)) {
            return;
        }
        C2343021Ggr c2343021Ggr = (C2343021Ggr) holder;
        if (item != null) {
            map = item.LIZJ;
            liveGoodsShelvesCard = item.LIZ;
        } else {
            map = null;
        }
        FragmentActivity fragmentActivity3 = this.i;
        int i4 = this.h;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel5 = this.g;
        if (liveGoodsShelvesViewModel5 != null && (c1511290pK0 = liveGoodsShelvesViewModel5.K) != null) {
            iLIZIZ = c1511290pK0.LIZ;
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        C1GS9 c1gs93 = this.f;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel6 = this.g;
        if (liveGoodsShelvesViewModel6 != null && (mutableLiveData = liveGoodsShelvesViewModel6.I) != null && (value = mutableLiveData.getValue()) != null && (liveGoodsShelvesResponse = value.e) != null && (boolIsTalentShowcase = liveGoodsShelvesResponse.isTalentShowcase()) != null) {
            zBooleanValue = boolIsTalentShowcase.booleanValue();
        }
        c2343021Ggr.m2(map, liveGoodsShelvesCard, i, fragmentActivity3, i4, iLIZIZ, c1gs93, Boolean.valueOf(zBooleanValue));
    }
}
