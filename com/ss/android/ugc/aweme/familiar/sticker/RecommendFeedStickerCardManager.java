package com.ss.android.ugc.aweme.familiar.sticker;

import X.C1340210ks4;
import X.C1340250ks8;
import X.C503210Jhc;
import X.InterfaceC1340260ks9;
import Y.AConsumerS115S0100000_28;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.sticker.api.FamiliarPromotePostReportApi;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes22.dex */
public final class RecommendFeedStickerCardManager {
    public static C1340210ks4 LIZJ;
    public static InterfaceC1340260ks9 LIZLLL;
    public static int LJ;
    public static final String LJI;
    public static final List<String> LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static boolean LJIIJ;
    public static Function0<Unit> LJIIJJI;
    public static final RecommendFeedStickerCardManager LIZ = new RecommendFeedStickerCardManager();
    public static List<NewFaceStickerBean> LIZIZ = new ArrayList();
    public static String LJFF = String.valueOf(System.currentTimeMillis());

    static {
        ArrayList<String> arrayListLJFF = C1340250ks8.LIZIZ.LJFF();
        if (arrayListLJFF == null) {
            arrayListLJFF = C1340250ks8.LIZ;
        }
        String str = (String) CollectionsKt___CollectionsKt.randomOrNull(arrayListLJFF, Random.Default);
        if (str == null) {
            str = "";
        }
        LJI = str;
        LJII = new ArrayList();
        LJIIIIZZ = "";
        LJIIIZ = "";
    }

    public static void LIZIZ() {
        if (LJIIIIZZ.length() == 0) {
            return;
        }
        FamiliarPromotePostReportApi.LIZ.getClass();
        FamiliarPromotePostReportApi value = FamiliarPromotePostReportApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        value.reportPromotePost(2, LJIIIIZZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(58), 38), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(275), 38));
        LJIIIIZZ = "";
    }

    public static List LIZ(int i, boolean z) {
        String strRelease;
        if (!z) {
            LJ = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 <= i; i2++) {
            int i3 = LJ;
            if (i3 < 0 || i3 >= LIZIZ.size()) {
                break;
            }
            arrayList.add(new C503210Jhc(LIZIZ.get(LJ), i2, z));
            LJ++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C503210Jhc c503210Jhc = (C503210Jhc) it.next();
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS896S0100000_12(c503210Jhc.LIZ, 332));
            List<String> list = LJII;
            String str = c503210Jhc.LIZ.id;
            if (str == null) {
                str = "";
            }
            ((ArrayList) list).add(str);
            String str2 = c503210Jhc.LIZ.id;
            int i4 = c503210Jhc.LIZIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("prop_req_id", LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("impr_position", i4);
            eventMapBuilderNewBuilder.appendParam("card_position", i4);
            eventMapBuilderNewBuilder.appendParam("prop_selected_from", "prop_card");
            eventMapBuilderNewBuilder.appendParam("prop_id", str2);
            eventMapBuilderNewBuilder.appendParam("enter_from", "prop_card");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "mobPropShow", "(Ljava/lang/String;I)V", "0");
        }
        ArrayList arrayList2 = (ArrayList) LJII;
        if (arrayList2.size() == 1) {
            if (LJIIIIZZ.length() == 0) {
                strRelease = (String) arrayList2.get(0);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIIIIZZ);
                sb.append(',');
                sb.append((String) arrayList2.get(0));
                strRelease = StringBuilderCache.release(sb);
            }
            LJIIIIZZ = strRelease;
        } else {
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (i5 == 0) {
                    if (LJIIIIZZ.length() == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LJIIIIZZ);
                        sb2.append((String) ((ArrayList) LJII).get(i5));
                        LJIIIIZZ = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(LJIIIIZZ);
                        sb3.append(',');
                        sb3.append((String) ((ArrayList) LJII).get(i5));
                        LJIIIIZZ = StringBuilderCache.release(sb3);
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(LJIIIIZZ);
                    sb4.append(',');
                    sb4.append((String) ((ArrayList) LJII).get(i5));
                    LJIIIIZZ = StringBuilderCache.release(sb4);
                }
            }
        }
        ((ArrayList) LJII).clear();
        return arrayList;
    }
}
