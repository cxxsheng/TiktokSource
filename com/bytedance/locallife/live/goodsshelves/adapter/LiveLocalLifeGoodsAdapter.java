package com.bytedance.locallife.live.goodsshelves.adapter;

import X.AnonymousClass0290;
import X.C0JY8;
import X.C1FAI;
import X.C1FAS;
import X.C1GSS;
import X.C2236851Ca0;
import X.C2243891ClM;
import X.C2321321Fmx;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2342231Gfa;
import X.C2342261Gfd;
import X.C2342301Gfh;
import X.C2342431Gfu;
import X.C2343031Ggs;
import X.C2343191Gh8;
import X.InterfaceC1912620zlJ;
import X.ViewOnAttachStateChangeListenerC2343071Ggw;
import Y.ACListenerS26S0400000_51;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeGoodsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function0<Unit> a;
    public final Function1<Boolean, Unit> b;
    public final ArrayList<LiveGoodsShelvesCard> c;
    public int d;
    public LiveGoodsShelvesResponse e;
    public C2342231Gfa f;
    public int g;
    public FragmentActivity h;
    public int i;
    public RecyclerView.ViewHolder j;
    public LiveGoodsShelvesViewModel k;
    public RecyclerView.LayoutManager l;

    /* renamed from: m, reason: collision with root package name */
    public C1GSS f8003m;
    public boolean n;
    public boolean o;
    public final C2243891ClM p;

    public final void LLLLIL() {
        C2342231Gfa c2342231Gfa = this.f;
        if (c2342231Gfa != null) {
            c2342231Gfa.LJIIIZ(null, new ALambdaS882S0100000_51(this, 191));
        }
    }

    public final String LLLLL() {
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.k;
        if (liveGoodsShelvesViewModel == null || (liveLocalLifeShelfDSLEngine = liveGoodsShelvesViewModel.F) == null || (str = liveLocalLifeShelfDSLEngine.LJIIIZ) == null) {
            return C1FAI.LIZJ();
        }
        return str;
    }

    public final boolean LLLLLJIL() {
        C2342231Gfa c2342231Gfa;
        if (!AnonymousClass0290.LIZ() || (c2342231Gfa = this.f) == null || !c2342231Gfa.LJFF(true)) {
            return false;
        }
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        if (!LiveLocalLifeDSLEngine.LIZIZ("live_life_shelf_item", LLLLL())) {
            return false;
        }
        return true;
    }

    public final void LLLLLJLJLL() {
        List<Map<String, Object>> listLIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2342231Gfa c2342231Gfa = this.f;
        if (c2342231Gfa != null && (listLIZLLL = c2342231Gfa.LIZLLL()) != null) {
            linkedHashMap.put("data", listLIZLLL);
        }
        MsgCenter.a.LJFF(new C2236851Ca0("live_life_deliver_list_to_topbar", linkedHashMap, null, 4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        if (this.c.size() <= 0) {
            size = 0;
        } else if (LiveLocalLifeMultiThreadOPT.LIZIZ() && !this.n && this.g < this.c.size()) {
            size = this.g;
        } else {
            size = this.c.size();
        }
        if (this.i == 2 && size == 0) {
            return 0;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) throws NumberFormatException {
        long j;
        try {
            String cardId = this.c.get(i).getCardId();
            if (cardId != null) {
                j = Long.parseLong(cardId);
            } else {
                j = 0;
            }
            return j * this.c.get(i).getCloneFlag();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.ada.liv644", "gitid", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public final void LLLLJI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.n && this.f != null) {
            if (LiveLocalLifeMultiThreadOPT.LIZIZ()) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multi thread intercept forceSync ");
                sb.append(reason);
                sb.append(' ');
                interfaceC1912620zlJLJ.d("LiveLocalLifeGoodsAdapter", StringBuilderCache.release(sb));
                return;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("force load data due to ");
            sb2.append(reason);
            interfaceC1912620zlJLJ2.d("LiveLocalLifeGoodsAdapter", StringBuilderCache.release(sb2));
            this.n = true;
            C2342231Gfa c2342231Gfa = this.f;
            if (c2342231Gfa != null) {
                c2342231Gfa.LJIIIZ(null, null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLLJIL() && i < this.c.size() && this.c.get(i).getCardDynamicType() >= 2) {
            return 8;
        }
        if (C2340471Gck.LIZJ(C2342301Gfh.LJIIJJI()) && this.f != null) {
            if (i < this.c.size() && this.c.get(i).getCardDynamicType() >= 1) {
                return 7;
            }
            return 0;
        }
        LiveLifeSaaSUtil.LJ().d("lynx_list", "cardDynamicType is native");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLL(com.bytedance.locallife.live.message.LiveLocalLifeMessage r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.LLLLLLL(com.bytedance.locallife.live.message.LiveLocalLifeMessage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveLocalLifeGoodsAdapter(Function0<Unit> checkShowListener, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.a = checkShowListener;
        this.b = function1;
        this.c = new ArrayList<>();
        this.g = 4;
        this.i = 1;
        this.p = new C2243891ClM("event_live_reload_shelf", null, new C0JY8() { // from class: com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter$listDataChangeListener$1
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C2321321Fmx.LJII(new ALambdaS576S0200000_51((Map) map, (Map<String, ? extends Object>) this.LIZ, (LiveLocalLifeGoodsAdapter) 46));
            }
        });
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C2342231Gfa c2342231Gfa;
        List<Map<String, Object>> arrayList;
        List<Map<String, Object>> listLIZLLL;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < 0) {
            return;
        }
        if (i >= this.g) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scrolled to index > ");
            sb.append(this.g);
            LLLLJI(StringBuilderCache.release(sb));
        }
        LiveGoodsShelvesCard liveGoodsShelvesCard = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(liveGoodsShelvesCard, "data[dataPosition]");
        LiveGoodsShelvesCard liveGoodsShelvesCard2 = liveGoodsShelvesCard;
        Boolean boolIsTalentShowcase = null;
        if (holder instanceof ViewOnAttachStateChangeListenerC2343071Ggw) {
            ViewOnAttachStateChangeListenerC2343071Ggw viewOnAttachStateChangeListenerC2343071Ggw = (ViewOnAttachStateChangeListenerC2343071Ggw) holder;
            FragmentActivity fragmentActivity = this.h;
            int i2 = this.d;
            int i3 = this.i;
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.e;
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            C1GSS c1gss = this.f8003m;
            if (liveGoodsShelvesResponse != null) {
                boolIsTalentShowcase = liveGoodsShelvesResponse.isTalentShowcase();
            }
            viewOnAttachStateChangeListenerC2343071Ggw.h2(i, i2, i3, fragmentActivity, liveGoodsShelvesCard2, c1gss, boolIsTalentShowcase, false);
            return;
        }
        if (holder instanceof C2343191Gh8) {
            C2343191Gh8 c2343191Gh8 = (C2343191Gh8) holder;
            FragmentActivity fragmentActivity2 = this.h;
            C1GSS c1gss2 = this.f8003m;
            c2343191Gh8.e = fragmentActivity2;
            c2343191Gh8.f = c1gss2;
            c2343191Gh8.b.setVisibility(8);
            c2343191Gh8.c.setText((CharSequence) null);
            c2343191Gh8.d.setText((CharSequence) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2343191Gh8.b, new ACListenerS26S0400000_51(c2343191Gh8, fragmentActivity2, c1gss2, 0));
            return;
        }
        if (holder instanceof C2342431Gfu) {
            C2342231Gfa c2342231Gfa2 = this.f;
            if (c2342231Gfa2 == null || (listLIZLLL = c2342231Gfa2.LIZLLL()) == null || i >= listLIZLLL.size()) {
                return;
            }
            C2342431Gfu c2342431Gfu = (C2342431Gfu) holder;
            Map<String, Object> map = listLIZLLL.get(i);
            FragmentActivity fragmentActivity3 = this.h;
            int i4 = this.d;
            int i5 = this.i;
            LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.e;
            C2340481Gcl c2340481Gcl2 = C2340481Gcl.LIZ;
            C1GSS c1gss3 = this.f8003m;
            if (liveGoodsShelvesResponse2 != null) {
                boolIsTalentShowcase = liveGoodsShelvesResponse2.isTalentShowcase();
            }
            c2342431Gfu.h2(map, liveGoodsShelvesCard2, i, fragmentActivity3, i4, i5, c1gss3, boolIsTalentShowcase);
            if (i != 0 || !liveGoodsShelvesCard2.is_showing()) {
                return;
            }
            this.j = holder;
            return;
        }
        if (!(holder instanceof C2343031Ggs) || (c2342231Gfa = this.f) == null) {
            return;
        }
        if (c2342231Gfa.LJFF(false)) {
            arrayList = c2342231Gfa.LIZJ();
            if (arrayList == null) {
                return;
            }
        } else {
            arrayList = new ArrayList<>();
        }
        if (i >= arrayList.size()) {
            return;
        }
        C2343031Ggs c2343031Ggs = (C2343031Ggs) holder;
        Map<String, Object> map2 = arrayList.get(i);
        FragmentActivity fragmentActivity4 = this.h;
        int i6 = this.d;
        int i7 = this.i;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = this.e;
        C2340481Gcl c2340481Gcl3 = C2340481Gcl.LIZ;
        C1GSS c1gss4 = this.f8003m;
        if (liveGoodsShelvesResponse3 != null) {
            boolIsTalentShowcase = liveGoodsShelvesResponse3.isTalentShowcase();
        }
        c2343031Ggs.m2(map2, liveGoodsShelvesCard2, i, fragmentActivity4, i6, i7, c1gss4, boolIsTalentShowcase);
        if (i != 0 || !liveGoodsShelvesCard2.is_showing()) {
            return;
        }
        this.j = holder;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r8, int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLLLLIL(LiveGoodsShelvesResponse liveGoodsShelvesResponse, C2342231Gfa c2342231Gfa, int i) {
        List<LiveGoodsShelvesCard> card_list;
        String str;
        List<Map<String, Object>> listLIZ;
        if (liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null) {
            boolean zIsEmpty = this.c.isEmpty();
            boolean zIsEmpty2 = card_list.isEmpty();
            String str2 = ProfileManager.VERSION;
            if (!zIsEmpty) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (!zIsEmpty2) {
                str2 = "0";
            }
            C2342261Gfd.LIZIZ(str, str2);
            if (card_list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(card_list);
            Iterator it = arrayList.iterator();
            int i2 = 0;
            int i3 = 0;
            int i4 = -1;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) next;
                if (liveGoodsShelvesCard.is_showing() && i4 == -1) {
                    i4 = i3;
                }
                liveGoodsShelvesCard.setLocalOrder(i5);
                liveGoodsShelvesCard.setRequest_id(liveGoodsShelvesResponse.getRequest_id());
                i3 = i5;
            }
            if (c2342231Gfa != null && (listLIZ = c2342231Gfa.LIZ()) != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listLIZ);
                c2342231Gfa.LJII = arrayList2;
                int i6 = -1;
                for (Object obj : listLIZ) {
                    int i7 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((Map) obj).get("is_showing"), Boolean.TRUE) && i6 == -1) {
                        i6 = i2;
                    }
                    i2 = i7;
                }
                c2342231Gfa.LJ(i6);
            }
            LLLLLL(arrayList, liveGoodsShelvesResponse, c2342231Gfa, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLILLIL(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r21, X.C2342231Gfa r22, int r23) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.LLLLLILLIL(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse, X.1Gfa, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(java.util.List<com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard> r18, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r19, X.C2342231Gfa r20, int r21) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.LLLLLL(java.util.List, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse, X.1Gfa, int):void");
    }

    public static final void LLLLLLJ(LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, int i, LiveGoodsShelvesResponse liveGoodsShelvesResponse, C2342231Gfa c2342231Gfa, List<LiveGoodsShelvesCard> list) {
        Integer num;
        MutableLiveData<WeakReference<RecyclerView>> mutableLiveData;
        WeakReference<RecyclerView> value;
        RecyclerView recyclerView;
        int live_room_type;
        C2342231Gfa c2342231Gfa2;
        boolean z = true;
        if (liveLocalLifeGoodsAdapter.i != i) {
            try {
                num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 1, "local_life_shelf_stop_scroll");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv512", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (num != null) {
                if (num.intValue() == 1) {
                }
                RecyclerView.LayoutManager layoutManager = liveLocalLifeGoodsAdapter.l;
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(0);
                }
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = liveLocalLifeGoodsAdapter.k;
            if (liveGoodsShelvesViewModel != null && (mutableLiveData = liveGoodsShelvesViewModel.o) != null && (value = mutableLiveData.getValue()) != null && (recyclerView = value.get()) != null) {
                recyclerView.scrollToPosition(0);
            }
        }
        liveLocalLifeGoodsAdapter.i = i;
        if (liveGoodsShelvesResponse != null) {
            live_room_type = liveGoodsShelvesResponse.getLive_room_type();
        } else {
            live_room_type = 0;
        }
        liveLocalLifeGoodsAdapter.d = live_room_type;
        if (!Intrinsics.areEqual(liveLocalLifeGoodsAdapter.f, c2342231Gfa) && (c2342231Gfa2 = liveLocalLifeGoodsAdapter.f) != null) {
            LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = c2342231Gfa2.LIZJ;
            C1FAS dataReceiver = c2342231Gfa2.LJIILIIL;
            liveLocalLifeShelfDSLEngine.getClass();
            Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
            if (AnonymousClass0290.LIZ()) {
                liveLocalLifeShelfDSLEngine.LJIIL.remove(dataReceiver);
            }
            ((LinkedHashMap) c2342231Gfa2.LJIIJJI).clear();
        }
        liveLocalLifeGoodsAdapter.e = liveGoodsShelvesResponse;
        liveLocalLifeGoodsAdapter.f = c2342231Gfa;
        liveLocalLifeGoodsAdapter.c.clear();
        liveLocalLifeGoodsAdapter.c.addAll(list);
        LiveLifeSaaSUtil.LJ().d("LiveLocalLifeGoodsAdapter", "notifyChange");
        if (!liveLocalLifeGoodsAdapter.LLLLLJIL()) {
            MsgCenter.a.LJFF(new C2236851Ca0("event_shelf_downgrade", null, null, 6));
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = liveLocalLifeGoodsAdapter.k;
        if (liveGoodsShelvesViewModel2 != null) {
            liveGoodsShelvesViewModel2.il1(SystemClock.elapsedRealtime());
        }
        liveLocalLifeGoodsAdapter.LLLLLJLJLL();
        liveLocalLifeGoodsAdapter.notifyDataSetChanged();
        liveLocalLifeGoodsAdapter.a.invoke();
        Function1<Boolean, Unit> function1 = liveLocalLifeGoodsAdapter.b;
        if (function1 != null) {
            if (liveLocalLifeGoodsAdapter.LLLLLJIL() && !liveLocalLifeGoodsAdapter.n) {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }
}
