package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import O.O;
import X.C1697090u9g;
import X.C1698240uBX;
import X.C1698260uBZ;
import X.C554370Lhw;
import X.C857520Xdj;
import X.InterfaceC1698100uBJ;
import Y.AComparatorS63S0000000_9;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class AnnieXPocketRegister {
    public SeriesStructV2 LIZ;
    public SeriesStructV2 LIZIZ;
    public AnnieXLynxView LIZJ;
    public Aweme LIZLLL;
    public FragmentActivity LJ;
    public AnnieXPocketRegister$registerJsb$1 LJFF;
    public InterfaceC1698100uBJ LJI;
    public FeedParam LJIIIZ;
    public PlayletVideoParam LJIIJ;
    public boolean LJIIJJI;
    public PocketDialogShowType LJIIL;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public final CopyOnWriteArrayList<C1698260uBZ> LJIILIIL = new CopyOnWriteArrayList<>();

    public final void LJI(Map<String, Object> map) {
        String aid;
        Aweme aweme = this.LIZLLL;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("current_aweme_id", aid);
    }

    public final List<Aweme> LJFF(List<? extends Aweme> list) {
        SeriesStructV2 seriesStructV2;
        String str;
        String seriesId;
        String str2;
        String str3;
        List list2 = CollectionsKt___CollectionsKt.toList(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Aweme aweme = (Aweme) obj;
            String str4 = null;
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (str = seriesStructV2.seriesId) != null && !StringsKt__StringsKt.isBlank(str)) {
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null) {
                    seriesId = aweme2.getSeriesId();
                } else {
                    seriesId = null;
                }
                SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                if (seriesStructV22 != null) {
                    str2 = seriesStructV22.seriesId;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(seriesId, str2)) {
                    SeriesStructV2 seriesStructV23 = this.LIZ;
                    if (seriesStructV23 != null) {
                        str3 = seriesStructV23.seriesId;
                    } else {
                        str3 = null;
                    }
                    SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                    if (seriesStructV24 != null) {
                        str4 = seriesStructV24.seriesId;
                    }
                    if (Intrinsics.areEqual(str3, str4)) {
                    }
                }
                String aid = aweme.getAid();
                if (aid != null && !StringsKt__StringsKt.isBlank(aid)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS63S0000000_9(2));
    }

    public final void LJII(final Map<String, ? extends Object> map) {
        ArrayList arrayList;
        int size;
        String str;
        try {
            AnnieXLynxView annieXLynxView = this.LIZJ;
            if (annieXLynxView != null) {
                TimonTransmit.android_view_View_post(annieXLynxView, new Runnable() { // from class: X.0GAQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnnieXLynxView annieXLynxView2 = this.a.LIZJ;
                        if (annieXLynxView2 != null) {
                            annieXLynxView2.updateData(map);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ly.ann88", "ud", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error msg: ");
            sb.append(e.getMessage());
            ALog.e("AnnieXPocketRegister", StringBuilderCache.release(sb));
        }
        Aweme aweme = this.LIZLLL;
        PocketDialogShowType pocketDialogShowType = this.LJIIL;
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = map.get("refreshType");
        Object obj2 = map.get("playlet_list");
        if ((obj2 instanceof ArrayList) && (arrayList = (ArrayList) obj2) != null && (size = arrayList.size()) > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playlet_list_size", String.valueOf(size));
            linkedHashMap.put("update_type", String.valueOf(obj));
            if (pocketDialogShowType == PocketDialogShowType.AUTO) {
                str = "auto";
            } else {
                str = "click";
            }
            linkedHashMap.put("open_way", str);
            C1697090u9g.LJIILJJIL("playlet", "playlet_lynx_episode_panel_client_update_playlet_list", linkedHashMap, aweme, null);
        }
    }

    public final void LIZ(SeriesViewModel seriesViewModel) {
        List<Aweme> listLJFF;
        LifecycleCoroutineScope lifecycleScope;
        List<E> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJI(linkedHashMap);
        BaseDataFlowViewModel<T, K>.a aVar = seriesViewModel.f10126t;
        Boolean value = BaseDataFlowViewModel.this.c.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            ALog.d("AnnieXPocketRegister", "refreshStatus : 1");
            linkedHashMap.put("refreshStatus", 1);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.j.getValue(), bool)) {
            ALog.d("AnnieXPocketRegister", "refreshStatus : 2");
            linkedHashMap.put("refreshStatus", 2);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.i.getValue(), bool)) {
            ALog.d("AnnieXPocketRegister", "refreshStatus : 3");
            linkedHashMap.put("refreshStatus", 3);
        }
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.f.getValue(), bool)) {
            linkedHashMap.put("loadMoreUpwardsStatus", 1);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.o.getValue(), bool)) {
            linkedHashMap.put("loadMoreUpwardsStatus", 2);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.p.getValue(), bool)) {
            linkedHashMap.put("loadMoreUpwardsStatus", 3);
        }
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), bool)) {
            linkedHashMap.put("loadMoreDownwardsStatus", 1);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.n.getValue(), bool)) {
            linkedHashMap.put("loadMoreDownwardsStatus", 2);
        } else if (Intrinsics.areEqual(BaseDataFlowViewModel.this.f10125m.getValue(), bool)) {
            linkedHashMap.put("loadMoreDownwardsStatus", 3);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C554370Lhw c554370Lhw = (C554370Lhw) seriesViewModel.ol1().getValue();
        if (c554370Lhw != null && (list = c554370Lhw.LIZIZ) != 0) {
            listLJFF = LJFF(list);
        } else {
            listLJFF = null;
        }
        if (!CollectionUtils.isEmpty(listLJFF)) {
            linkedHashMap.put("has_more", Boolean.valueOf(seriesViewModel.Ml1()));
        }
        FragmentActivity fragmentActivity = this.LJ;
        if (fragmentActivity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivity)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnnieXPocketRegister$checkPanelInitData$1(listLJFF, this, jCurrentTimeMillis, seriesViewModel, linkedHashMap, null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r1.isMe(r0) == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<org.json.JSONObject> LJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r12, com.ss.android.ugc.aweme.playlet.pocket.lynx.RequestType r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister.LJ(java.util.List, com.ss.android.ugc.aweme.playlet.pocket.lynx.RequestType):java.util.List");
    }

    public static C1698240uBX LIZIZ(List list, String currentId, RequestType requestType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(currentId, "currentId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Iterator it = CollectionsKt___CollectionsKt.toList(list).iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), currentId)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return null;
        }
        int i2 = i + 1;
        int iMax = Math.max(0, i2);
        int iMin = Math.min(list.size() - 1, i2 + 7);
        int iMax2 = Math.max(0, iMax);
        int iMin2 = Math.min(iMin + 1, list.size());
        if (iMin2 < list.size() - 1) {
            z = true;
        }
        return new C1698240uBX(CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(iMax2, iMin2)), null, Boolean.valueOf(z), requestType);
    }

    public static C1698240uBX LIZJ(List list, String currentAid, RequestType requestType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(currentAid, "currentAid");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Iterator it = CollectionsKt___CollectionsKt.toList(list).iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), currentAid)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return null;
        }
        int i2 = i - 1;
        int iMax = Math.max(0, i2 - 7);
        int iMin = Math.min(list.size() - 1, i2);
        int iMax2 = Math.max(0, iMax);
        int iMin2 = Math.min(iMin + 1, list.size());
        if (iMax2 > 0) {
            z = true;
        }
        return new C1698240uBX(CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(iMax2, iMin2)), Boolean.valueOf(z), null, requestType);
    }

    public static C1698240uBX LIZLLL(List list, String str, RequestType requestType) {
        int iMax;
        int iMin;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Iterator it = CollectionsKt___CollectionsKt.toList(list).iterator();
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), str)) {
                    if (i != -1) {
                        iMax = Math.max(0, i - 3);
                    }
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        iMax = 0;
        if (i == -1) {
            iMin = Math.min(7, list.size() - 1);
        } else {
            iMin = Math.min(list.size() - 1, i + 3);
        }
        ArrayList arrayList = new ArrayList();
        if (iMax <= iMin) {
            int i2 = iMax;
            while (true) {
                arrayList.add(list.get(i2));
                if (i2 == iMin) {
                    break;
                }
                i2++;
            }
        }
        int size = 8 - arrayList.size();
        if (size > 0) {
            int iMax2 = Math.max(0, i - size);
            int i3 = iMin + 1;
            int i4 = size + iMin;
            if (i3 <= i4) {
                while (true) {
                    if (i3 < list.size()) {
                        arrayList.add(list.get(i3));
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3++;
                }
            }
            int i5 = iMax - 1;
            if (iMax2 <= i5) {
                while (true) {
                    if (i5 >= 0) {
                        arrayList.add(0, list.get(i5));
                    }
                    if (i5 == iMax2) {
                        break;
                    }
                    i5--;
                }
            }
        }
        if (iMax > 0) {
            z = true;
        } else {
            z = false;
        }
        if (iMin < list.size() - 1) {
            z2 = true;
        }
        return new C1698240uBX(arrayList, Boolean.valueOf(z), Boolean.valueOf(z2), requestType);
    }

    public final void LJIIIIZZ(SeriesViewModel seriesViewModel, Map<String, Object> map, C1698240uBX c1698240uBX) {
        if (c1698240uBX == null) {
            return;
        }
        Boolean bool = c1698240uBX.LIZIZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            map.put("hasMoreUpwards", bool2);
        } else if (Intrinsics.areEqual(c1698240uBX.LIZIZ, Boolean.FALSE)) {
            map.put("hasMoreUpwards", Boolean.valueOf(BaseDataFlowViewModel.this.r));
        }
        if (Intrinsics.areEqual(c1698240uBX.LIZJ, bool2)) {
            map.put("hasMoreDownwards", bool2);
        } else if (Intrinsics.areEqual(c1698240uBX.LIZJ, Boolean.FALSE)) {
            map.put("hasMoreDownwards", Boolean.valueOf(seriesViewModel.Ml1()));
        }
        map.put("refreshType", Integer.valueOf(c1698240uBX.LIZLLL.getValue()));
        if (c1698240uBX.LIZLLL != RequestType.refresh) {
            CopyOnWriteArrayList<C1698260uBZ> copyOnWriteArrayList = this.LJIILIIL;
            ArrayList arrayList = new ArrayList();
            Iterator<C1698260uBZ> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1698260uBZ next = it.next();
                if (next.LIZIZ == c1698240uBX.LIZLLL.getValue()) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = new ArrayList(arrayList).iterator();
            while (it2.hasNext()) {
                C1698260uBZ c1698260uBZ = (C1698260uBZ) it2.next();
                map.put("refreshType", Integer.valueOf(c1698260uBZ.LIZIZ));
                try {
                    this.LJIILIIL.remove(c1698260uBZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ly.ann88", "updateHasMoreStatus", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("AnnieXPocketRegister", O.C("remove Task error : ", e.getMessage()));
                }
            }
        }
    }

    public final void LJIIIZ(Aweme aweme, FragmentActivity initOuterActivity, boolean z, boolean z2) {
        String aid;
        Intrinsics.checkNotNullParameter(initOuterActivity, "initOuterActivity");
        this.LIZLLL = aweme;
        if (aweme != null) {
            this.LIZIZ = aweme.seriesInfo;
        }
        this.LJ = initOuterActivity;
        this.LJII = "playlet";
        if (z2) {
            C857520Xdj.LIZ.getClass();
            LIZ((SeriesViewModel) C857520Xdj.LJ(initOuterActivity, null, z).get(SeriesViewModel.class));
        } else {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            LJII(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_aweme_id", aid)));
        }
    }
}
