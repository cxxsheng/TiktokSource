package com.bytedance.android.shopping.mall.feed.help;

import X.C0N3M;
import X.C588440Mvn;
import X.C588460Mvp;
import X.C588470Mvq;
import X.InterfaceC582780Mmf;
import X.InterfaceC587460MuD;
import X.InterfaceC588430Mvm;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShelterEventHelp implements InterfaceC587460MuD, InterfaceC582780Mmf {
    public final InterfaceC588430Mvm LIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public RecyclerView LJFF;
    public final List<Pair<String, JSONObject>> LIZIZ = new ArrayList();
    public final Map<Integer, List<Pair<String, JSONObject>>> LJ = new LinkedHashMap();
    public final Set<BaseViewHolder> LJI = new LinkedHashSet();
    public final C588440Mvn LJII = new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0Mvn
        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            RecyclerView recyclerView = this.a.LJFF;
            RecyclerView.ViewHolder childViewHolder = null;
            if (recyclerView != null) {
                childViewHolder = recyclerView.getChildViewHolder(view);
            }
            if ((childViewHolder instanceof BaseViewHolder) && childViewHolder != null) {
                this.a.LJI.remove(childViewHolder);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(View view) {
            BaseViewHolder baseViewHolder;
            int iHashCode;
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(view, "view");
            RecyclerView recyclerView2 = this.a.LJFF;
            RecyclerView.ViewHolder childViewHolder = null;
            if (recyclerView2 != null) {
                childViewHolder = recyclerView2.getChildViewHolder(view);
            }
            if ((childViewHolder instanceof BaseViewHolder) && (baseViewHolder = (BaseViewHolder) childViewHolder) != null) {
                ShelterEventHelp shelterEventHelp = this.a;
                if (baseViewHolder.getAdapterPosition() >= 10) {
                    ((LinkedHashMap) shelterEventHelp.LJ).clear();
                    RecyclerView recyclerView3 = shelterEventHelp.LJFF;
                    if (recyclerView3 != null) {
                        recyclerView3.removeOnChildAttachStateChangeListener(this);
                    }
                }
                if (!shelterEventHelp.LJ.isEmpty()) {
                    ECHybridListItemVO itemData = baseViewHolder.getItemData();
                    if (itemData != null) {
                        iHashCode = itemData.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    List<Pair> list = (List) ((LinkedHashMap) shelterEventHelp.LJ).get(Integer.valueOf(iHashCode));
                    if (list != null) {
                        for (Pair pair : list) {
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3((String) pair.getFirst(), (JSONObject) pair.getSecond(), "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp", "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp$attachListener$1", "onChildViewAttachedToWindow", "(Landroid/view/View;)V", "0");
                        }
                    }
                    shelterEventHelp.LJ.remove(Integer.valueOf(iHashCode));
                    if (shelterEventHelp.LJ.isEmpty() && (recyclerView = shelterEventHelp.LJFF) != null) {
                        recyclerView.removeOnChildAttachStateChangeListener(this);
                        return;
                    }
                    return;
                }
                shelterEventHelp.LJI.add(baseViewHolder);
            }
        }
    };
    public volatile boolean LJIIIIZZ = true;
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 252));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 253));

    @Override // X.InterfaceC582780Mmf
    public final void LJ(boolean z) {
    }

    public final void LIZIZ() {
        RecyclerView recyclerView;
        Integer num;
        ECTrackDataVO trackData;
        List<ECExposureDataVO> exposureData;
        ECExposureDataVO eCExposureDataVO;
        Set<BaseViewHolder> set = this.LJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<BaseViewHolder> it = set.iterator();
        while (true) {
            Integer num2 = null;
            if (!it.hasNext()) {
                break;
            }
            ECHybridListItemVO itemData = it.next().getItemData();
            if (itemData != null && (trackData = itemData.getTrackData()) != null && (exposureData = trackData.getExposureData()) != null && (eCExposureDataVO = (ECExposureDataVO) CollectionsKt___CollectionsKt.firstOrNull((List) exposureData)) != null) {
                num2 = eCExposureDataVO.h;
            }
            arrayList.add(num2);
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        try {
            Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
            while (it2.hasNext()) {
                Pair<String, JSONObject> pair = (Pair) it2.next();
                Object objOpt = pair.getSecond().opt("item_data_flag");
                if ((objOpt instanceof Integer) && (num = (Integer) objOpt) != null && !listFilterNotNull.isEmpty() && !listFilterNotNull.contains(num)) {
                    List<Pair<String, JSONObject>> arrayList2 = (List) ((LinkedHashMap) this.LJ).get(num);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    arrayList2.add(pair);
                    this.LJ.put(num, arrayList2);
                } else {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(pair.getFirst(), pair.getSecond(), "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp", "com.bytedance.android.shopping.mall.feed.help.ShelterEventHelp", "reportPendingEvent", "()V", "0");
                }
                if (this.LJ.isEmpty() && (recyclerView = this.LJFF) != null) {
                    recyclerView.removeOnChildAttachStateChangeListener(this.LJII);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.she5", "rpen1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ((ArrayList) this.LIZIZ).clear();
        InterfaceC588430Mvm interfaceC588430Mvm = this.LIZ;
        if (interfaceC588430Mvm != null) {
            interfaceC588430Mvm.LIZJ((C588470Mvq) this.LJIIJ.getValue());
        }
        InterfaceC588430Mvm interfaceC588430Mvm2 = this.LIZ;
        if (interfaceC588430Mvm2 != null) {
            interfaceC588430Mvm2.LJ((C588460Mvp) this.LJIIIZ.getValue());
        }
    }

    @Override // X.InterfaceC582780Mmf
    public final void LJFF(boolean z) {
        this.LIZJ = z;
        if (!this.LIZLLL) {
            LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Mvn] */
    public ShelterEventHelp(InterfaceC588430Mvm interfaceC588430Mvm) {
        this.LIZ = interfaceC588430Mvm;
    }

    @Override // X.InterfaceC587460MuD
    public final boolean LIZ(String eventName, JSONObject eventParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (this.LIZ != null && this.LJIIIIZZ) {
            C0N3M.LIZJ(new ALambdaS143S1200000_14(this, eventName, eventParams, 14));
            return true;
        }
        return false;
    }
}
