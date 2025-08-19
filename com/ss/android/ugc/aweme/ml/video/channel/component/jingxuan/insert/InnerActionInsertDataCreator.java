package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C1688640tw3;
import X.C1690890tzg;
import X.C1B52;
import X.C1B5T;
import X.C1B5U;
import X.C1B5V;
import X.C1B5X;
import X.C1B5Y;
import X.C21331418Td;
import X.C2202911B3m;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoDynamicInsertConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InnerActionInsertDataCreator implements C1B5X {
    @Override // X.C1B5X
    public final boolean LIZ(C1B5T insertEvent) {
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        if (insertEvent.LIZ == InsertType.INNER_ACTION_INSERT) {
            return true;
        }
        return false;
    }

    @Override // X.C1B5X
    public final void LIZIZ(RecyclerView recyclerView, int i) {
        C1B5Y.LIZIZ(recyclerView, i);
    }

    @Override // X.C1B5X
    public final C1B5U LIZJ(C1B52 viewModel, C1B5T insertEvent) {
        int size;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        List<C2Model> list = viewModel.al1().LIZJ;
        Integer numValueOf = Integer.valueOf(MLVideoDynamicInsertConfig.LIZ().LJ());
        if (numValueOf.intValue() > 0) {
            size = numValueOf.intValue();
        } else {
            size = insertEvent.LIZIZ.size();
        }
        List listTake = CollectionsKt___CollectionsKt.take(insertEvent.LIZIZ, size);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(insertEvent.LIZJ, listTake);
        C1B5U c1b5u = new C1B5U(insertEvent.LIZ, arrayList, listTake);
        c1b5u.LIZLLL = new ALambdaS163S0400000_46(listTake, (List<? extends C2Model>) this, (InnerActionInsertDataCreator) viewModel, (C1B52) c1b5u, (C1B5U) 18);
        c1b5u.LJFF = AFLambdaS344S0000000_46.get$arr$(420);
        c1b5u.LJ = new Function1<RecyclerView, Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InnerActionInsertDataCreator$createData$dynamicInsertData$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RecyclerView recyclerView) {
                int i;
                String str;
                int i2;
                String str2;
                Aweme aweme;
                RecyclerView recyclerView2 = recyclerView;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                C1688640tw3 c1688640tw3 = C1B5V.LIZJ;
                int i3 = 0;
                if (c1688640tw3 != null) {
                    i = c1688640tw3.LIZIZ;
                } else {
                    i = 0;
                }
                InnerActionInsertDataCreator innerActionInsertDataCreator = this.this$0;
                innerActionInsertDataCreator.getClass();
                C1B5Y.LIZ(innerActionInsertDataCreator, recyclerView2, i);
                DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
                defaultItemAnimator.setAddDuration(MLVideoDynamicInsertConfig.LIZ().LIZ());
                defaultItemAnimator.setRemoveDuration(MLVideoDynamicInsertConfig.LIZ().LIZ());
                recyclerView2.setItemAnimator(defaultItemAnimator);
                if (C1B5V.LJ != null) {
                    C1B5V.LJFF++;
                    C1688640tw3 c1688640tw32 = C1B5V.LIZJ;
                    if (c1688640tw32 != null && (aweme = c1688640tw32.LIZ) != null) {
                        aweme.putOtherParams("ALREADY_FORK_DATA", Boolean.TRUE);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1690890tzg c1690890tzg = C1B5V.LIZLLL;
                    String str3 = "";
                    if (c1690890tzg == null || (str = c1690890tzg.LIZIZ) == null) {
                        str = "";
                    }
                    linkedHashMap.put("enter_from", str);
                    linkedHashMap.put("result", "success");
                    C1690890tzg c1690890tzg2 = C1B5V.LIZLLL;
                    if (c1690890tzg2 != null && (str2 = c1690890tzg2.LIZ) != null) {
                        str3 = str2;
                    }
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str3);
                    linkedHashMap.put("count", String.valueOf(C1B5V.LJFF));
                    C2202911B3m c2202911B3m = C1B5V.LJ;
                    if (c2202911B3m != null) {
                        i2 = c2202911B3m.LIZ;
                    } else {
                        i2 = 0;
                    }
                    linkedHashMap.put("pre_gid_cnt", String.valueOf(i2));
                    C2202911B3m c2202911B3m2 = C1B5V.LJ;
                    if (c2202911B3m2 != null) {
                        i3 = c2202911B3m2.LIZIZ;
                    }
                    linkedHashMap.put("gid_cnt", String.valueOf(i3));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_preload_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "mobInsertSuccess", "(Ljava/util/Map;)V", "0");
                }
                C1B5V.LIZJ = null;
                C1B5V.LJ = null;
                C1B5V.LIZLLL = null;
                C21331418Td.LIZIZ("real insert inner");
                return Unit.INSTANCE;
            }
        };
        return c1b5u;
    }
}
