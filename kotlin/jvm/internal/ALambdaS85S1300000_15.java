package kotlin.jvm.internal;

import X.C0P1E;
import X.C0P20;
import X.C0P27;
import X.C0P2L;
import X.C0P30;
import X.C0P3X;
import X.C0P5N;
import X.C0P9S;
import X.C642590P2g;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.base.sei.SeiDataType;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.sei.AndroidSeiManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import io.reactivex.subjects.BehaviorSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public class ALambdaS85S1300000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S1300000_15 aLambdaS85S1300000_15) {
        C0P20 c0p20LIZJ;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishAudioStream roomId=");
        sb.append(aLambdaS85S1300000_15.s0);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS85S1300000_15.l3).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJJIIJ((StreamIndex) aLambdaS85S1300000_15.l2, (AudioContentTypeConfig) aLambdaS85S1300000_15.l1);
        }
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((CommonAudioManager) aLambdaS85S1300000_15.l3).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS85S1300000_15.s0)) != null) {
            c0p20LIZJ.LIZLLL((StreamIndex) aLambdaS85S1300000_15.l2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S1300000_15 aLambdaS85S1300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Map map = (Map) aLambdaS85S1300000_15.l2;
        String str = aLambdaS85S1300000_15.s0;
        StreamIndex streamIndex = (StreamIndex) aLambdaS85S1300000_15.l1;
        CommonAudioManager commonAudioManager = (CommonAudioManager) aLambdaS85S1300000_15.l3;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (!StringsKt__StringsKt.isBlank(str2)) {
                RemoteStreamKey remoteStreamKey = new RemoteStreamKey(str, str2, streamIndex);
                InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = commonAudioManager.LIZ.LJIIZILJ();
                if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                    interfaceC642410P1oLIZ.LJFF(remoteStreamKey, iIntValue);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S1300000_15 aLambdaS85S1300000_15) {
        C0P27 c0p27LIZIZ;
        String stringFromByteBuffer;
        LiveCore.Builder builderLJIILLIIL;
        C0P1E c0p1eLJIJJLI;
        C0P30 c0p30LIZLLL = ((AndroidSeiManager) aLambdaS85S1300000_15.l3).LIZ.LIZLLL();
        if (c0p30LIZLLL != null) {
            InterceptModule interceptModule = InterceptModule.SEI_MANAGER;
            C0P3X c0p3x = new C0P3X("process_sei_to_biz");
            HashMap map = new HashMap();
            String str = aLambdaS85S1300000_15.s0;
            Object obj = aLambdaS85S1300000_15.l1;
            SeiDataType seiDataType = (SeiDataType) aLambdaS85S1300000_15.l2;
            map.put("interactId", str);
            map.put("seiData", obj);
            map.put("seiDataType", seiDataType);
            c0p27LIZIZ = c0p30LIZLLL.LIZIZ(new C642590P2g(interceptModule, c0p3x, map));
        } else {
            c0p27LIZIZ = null;
        }
        if (c0p27LIZIZ == null || !c0p27LIZIZ.LIZ) {
            C0P1E c0p1eLJIJJLI2 = ((AndroidSeiManager) aLambdaS85S1300000_15.l3).LIZ.LJIJJLI();
            if (c0p1eLJIJJLI2 != null && (builderLJIILLIIL = c0p1eLJIJJLI2.LJIILLIIL()) != null && builderLJIILLIIL.needMergeRtcExtraDataToLiveStream() && (c0p1eLJIJJLI = ((AndroidSeiManager) aLambdaS85S1300000_15.l3).LIZ.LJIJJLI()) != null) {
                c0p1eLJIJJLI.addSeiField(null, aLambdaS85S1300000_15.l1, 1, false, false, 0);
            }
            if (((SeiDataType) aLambdaS85S1300000_15.l2) == SeiDataType.SEI_TYPE_NORMAL) {
                Object obj2 = aLambdaS85S1300000_15.l1;
                if ((obj2 instanceof ByteBuffer) && (stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, (ByteBuffer) obj2)) != null) {
                    AndroidSeiManager androidSeiManager = (AndroidSeiManager) aLambdaS85S1300000_15.l3;
                    String str2 = aLambdaS85S1300000_15.s0;
                    InterfaceC642540P2b interfaceC642540P2bLJIILL = androidSeiManager.LIZ.LJIILL();
                    if (interfaceC642540P2bLJIILL != null) {
                        EventCategory eventCategory = EventCategory.SEI_MANAGER;
                        C0P5N c0p5n = C0P5N.LIZIZ;
                        HashMap map2 = new HashMap();
                        map2.put("interactId", str2);
                        map2.put("seiMsgStr", stringFromByteBuffer);
                        interfaceC642540P2bLJIILL.LIZJ(new C0P2L(eventCategory, c0p5n, map2));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S1300000_15 aLambdaS85S1300000_15) {
        long jLongValue;
        int i = 0;
        if (Intrinsics.areEqual(aLambdaS85S1300000_15.s0, "link_mic")) {
            List list = (List) aLambdaS85S1300000_15.l1;
            List list2 = (List) aLambdaS85S1300000_15.l2;
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) aLambdaS85S1300000_15.l3;
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Number) obj).longValue();
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list2, i2);
                if (!Intrinsics.areEqual(orNull, multiSceneEnterRoomStatisticsUtils.LJII("hybriyd_main_did_mount")) && !Intrinsics.areEqual(orNull, multiSceneEnterRoomStatisticsUtils.LJII("hybriyd_render_did_mount")) && !Intrinsics.areEqual(orNull, multiSceneEnterRoomStatisticsUtils.LJII("guest_seat_render"))) {
                    arrayList.add(obj);
                }
                i2 = i3;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                jLongValue = ((Number) it.next()).longValue();
                while (it.hasNext()) {
                    long jLongValue2 = ((Number) it.next()).longValue();
                    if (jLongValue < jLongValue2) {
                        jLongValue = jLongValue2;
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        } else if (!Intrinsics.areEqual(aLambdaS85S1300000_15.s0, "grouppk") && !Intrinsics.areEqual(aLambdaS85S1300000_15.s0, "room_grouppk") && !Intrinsics.areEqual(aLambdaS85S1300000_15.s0, "guest_battle")) {
            Iterator it2 = ((List) aLambdaS85S1300000_15.l1).iterator();
            if (it2.hasNext()) {
                jLongValue = ((Number) it2.next()).longValue();
                while (it2.hasNext()) {
                    long jLongValue3 = ((Number) it2.next()).longValue();
                    if (jLongValue < jLongValue3) {
                        jLongValue = jLongValue3;
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        } else {
            List list3 = (List) aLambdaS85S1300000_15.l1;
            List list4 = (List) aLambdaS85S1300000_15.l2;
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2 = (MultiSceneEnterRoomStatisticsUtils) aLambdaS85S1300000_15.l3;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Number) obj2).longValue();
                if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(list4, i), multiSceneEnterRoomStatisticsUtils2.LJII("playmode_start"))) {
                    arrayList2.add(obj2);
                }
                i = i4;
            }
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                jLongValue = ((Number) it3.next()).longValue();
                while (it3.hasNext()) {
                    long jLongValue4 = ((Number) it3.next()).longValue();
                    if (jLongValue < jLongValue4) {
                        jLongValue = jLongValue4;
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        return Long.valueOf(jLongValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S1300000_15(String str, CommonAudioManager commonAudioManager, StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = commonAudioManager;
        this.l2 = streamIndex;
        this.l1 = audioContentTypeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S1300000_15(AndroidSeiManager androidSeiManager, Object obj, SeiDataType seiDataType, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = androidSeiManager;
        this.l1 = obj;
        this.l2 = seiDataType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1300000_15(String str, String str2, List<Long> list, List<BehaviorSubject<Long>> list2, MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils) {
        super(0);
        this.$t = multiSceneEnterRoomStatisticsUtils;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = list;
        this.l3 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S1300000_15(Map map, Map<String, Integer> map2, String str, StreamIndex streamIndex, CommonAudioManager commonAudioManager) {
        super(0);
        this.$t = commonAudioManager;
        this.l2 = map;
        this.s0 = map2;
        this.l1 = str;
        this.l3 = streamIndex;
    }
}
