package kotlin.jvm.internal;

import X.C0PDH;
import X.C0PX9;
import X.C271010Acy;
import X.C644930PBg;
import X.C653970PeC;
import X.C653980PeD;
import X.InterfaceC639050OvE;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.ss.avframework.livestreamv2.filter.KtvMidiData;
import com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter;
import com.ss.bytedance.ies.audiorecord.api.IMidiService;
import com.ss.bytertc.engine.UserInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS66S1000000_15 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S1000000_15(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS66S1000000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.pause(aLambdaS66S1000000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((UserInfo) obj).uid, aLambdaS66S1000000_15.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C644930PBg.LIZ(aLambdaS66S1000000_15.s0, "VideoChorusFeedWidget", "feed_cdn_sei");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C644930PBg.LIZ(aLambdaS66S1000000_15.s0, "VideoChorusWidget", "rtc_sei");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C644930PBg.LIZ(aLambdaS66S1000000_15.s0, "VideoChorusWidget", "live_cdn_sei");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) throws JSONException {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "$this$json");
        json.put("status", "0");
        JSONObject jSONObjectPut = json.put("color", aLambdaS66S1000000_15.s0);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, aLambdaS66S1000000_15.s0, null, null, false, 959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, null, null, aLambdaS66S1000000_15.s0, null, false, 895);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        C0PX9 updateStage = (C0PX9) obj;
        Intrinsics.checkNotNullParameter(updateStage, "$this$updateStage");
        return C0PX9.LIZ(updateStage, aLambdaS66S1000000_15.s0, null, null, false, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<KtvMidiData> midiDrawingData = LiveCoreKaraokFilter.getMidiDrawingData(aLambdaS66S1000000_15.s0);
        if (midiDrawingData == null) {
            return null;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(midiDrawingData, new Comparator() { // from class: X.0PeB
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((KtvMidiData) obj2).getStartMs() - ((KtvMidiData) obj3).getStartMs();
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(midiDrawingData, 10));
        Iterator<T> it2 = midiDrawingData.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((KtvMidiData) it2.next()).getPitch(), null));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        IMidiService iMidiService;
        List<com.ss.bytedance.ies.audiorecord.api.model.KtvMidiData> midiDrawingData;
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null || (iMidiService = (IMidiService) iHostPlugin.getOrNull(IMidiService.class)) == null || (midiDrawingData = iMidiService.getMidiDrawingData(aLambdaS66S1000000_15.s0)) == null) {
            return null;
        }
        CollectionsKt___CollectionsKt.sortedWith(midiDrawingData, new Comparator() { // from class: X.0PeI
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((com.ss.bytedance.ies.audiorecord.api.model.KtvMidiData) obj2).getStartMs() - ((com.ss.bytedance.ies.audiorecord.api.model.KtvMidiData) obj3).getStartMs();
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(midiDrawingData, 10));
        Iterator<T> it2 = midiDrawingData.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((com.ss.bytedance.ies.audiorecord.api.model.KtvMidiData) it2.next()).getPitch(), null));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        Integer result = (Integer) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        List<KtvMidiData> midiDrawingData = LiveCoreKaraokFilter.getMidiDrawingData(aLambdaS66S1000000_15.s0);
        Intrinsics.checkNotNull(midiDrawingData);
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(midiDrawingData, new Comparator() { // from class: X.0Pe7
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((KtvMidiData) obj2).getStartMs() - ((KtvMidiData) obj3).getStartMs();
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((KtvMidiData) it.next()).getPitch(), null));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<KtvMidiData> midiDrawingData = LiveCoreKaraokFilter.getMidiDrawingData(aLambdaS66S1000000_15.s0);
        if (midiDrawingData == null) {
            return null;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(midiDrawingData, new Comparator() { // from class: X.0Pe9
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((KtvMidiData) obj2).getStartMs() - ((KtvMidiData) obj3).getStartMs();
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(midiDrawingData, 10));
        Iterator<T> it2 = midiDrawingData.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((KtvMidiData) it2.next()).getPitch(), null));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS66S1000000_15 aLambdaS66S1000000_15, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<KtvMidiData> midiDrawingData = LiveCoreKaraokFilter.getMidiDrawingData(aLambdaS66S1000000_15.s0);
        if (midiDrawingData == null) {
            return null;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(midiDrawingData, new Comparator() { // from class: X.0PeA
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((KtvMidiData) obj2).getStartMs() - ((KtvMidiData) obj3).getStartMs();
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(midiDrawingData, 10));
        Iterator<T> it2 = midiDrawingData.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C653970PeC(new C653980PeD(r6.getStartMs(), r6.getStartMs() + r6.getDurationMs()), ((KtvMidiData) it2.next()).getPitch(), null));
        }
        return arrayList;
    }
}
