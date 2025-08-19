package com.ss.android.ugc.aweme.wavepublish.infini.compile.helper;

import X.C1ICR;
import X.C651402Zh;
import X.InterfaceC2181271AIg;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class InfiniCompilerDataCollectUtils {
    public static final InfiniCompilerDataCollectUtils LIZ = new InfiniCompilerDataCollectUtils();
    public static final C651402Zh<String, Map<String, C1ICR>> LIZIZ = new C651402Zh<>(10);

    public final synchronized void LIZIZ(String creationId, String packId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packId, "packId");
        LJI(creationId, packId, "compile_audio", AFLambdaS412S0000000_52.get$arr$(76));
    }

    public final synchronized void LIZJ(String creationId, String packId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packId, "packId");
        LJI(creationId, packId, "compile_img", AFLambdaS412S0000000_52.get$arr$(77));
    }

    public final synchronized void LIZLLL(String creationId, String packId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packId, "packId");
        LJI(creationId, packId, "compile_video", AFLambdaS412S0000000_52.get$arr$(78));
    }

    public final synchronized void LJ(String creationId, String packId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packId, "packId");
        LJI(creationId, packId, "extract_cover", AFLambdaS412S0000000_52.get$arr$(79));
    }

    public final synchronized void LJFF(String creationId, String packId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packId, "packId");
        LJI(creationId, packId, "instance", AFLambdaS412S0000000_52.get$arr$(80));
    }

    public final synchronized void LIZ(String creationId, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Map<String, C1ICR> map = LIZIZ.get(creationId);
        if (map != null) {
            Collection<C1ICR> collectionValues = map.values();
            Iterator<T> it = collectionValues.iterator();
            if (it.hasNext()) {
                int i = ((C1ICR) it.next()).LIZ;
                while (it.hasNext()) {
                    int i2 = ((C1ICR) it.next()).LIZ;
                    if (i < i2) {
                        i = i2;
                    }
                }
                builder.appendParam("compiler_data_max_instance_cnt", i);
                Iterator<T> it2 = collectionValues.iterator();
                if (it2.hasNext()) {
                    int i3 = ((C1ICR) it2.next()).LIZIZ;
                    while (it2.hasNext()) {
                        int i4 = ((C1ICR) it2.next()).LIZIZ;
                        if (i3 < i4) {
                            i3 = i4;
                        }
                    }
                    builder.appendParam("compiler_data_max_compile_video_cnt", i3);
                    Iterator<T> it3 = collectionValues.iterator();
                    if (it3.hasNext()) {
                        int i5 = ((C1ICR) it3.next()).LIZJ;
                        while (it3.hasNext()) {
                            int i6 = ((C1ICR) it3.next()).LIZJ;
                            if (i5 < i6) {
                                i5 = i6;
                            }
                        }
                        builder.appendParam("compiler_data_max_compile_img_cnt", i5);
                        Iterator<T> it4 = collectionValues.iterator();
                        if (it4.hasNext()) {
                            int i7 = ((C1ICR) it4.next()).LIZLLL;
                            while (it4.hasNext()) {
                                int i8 = ((C1ICR) it4.next()).LIZLLL;
                                if (i7 < i8) {
                                    i7 = i8;
                                }
                            }
                            builder.appendParam("compiler_data_max_compile_audio_cnt", i7);
                            Iterator<T> it5 = collectionValues.iterator();
                            if (it5.hasNext()) {
                                int i9 = ((C1ICR) it5.next()).LJ;
                                while (it5.hasNext()) {
                                    int i10 = ((C1ICR) it5.next()).LJ;
                                    if (i9 < i10) {
                                        i9 = i10;
                                    }
                                }
                                builder.appendParam("compiler_data_max_extract_cover_cnt", i9);
                            } else {
                                throw new NoSuchElementException();
                            }
                        } else {
                            throw new NoSuchElementException();
                        }
                    } else {
                        throw new NoSuchElementException();
                    }
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    public static void LJI(final String str, final String str2, final String str3, Function1 function1) {
        InterfaceC2181271AIg interfaceC2181271AIg = LIZIZ;
        Map map = (Map) interfaceC2181271AIg.get(str);
        if (map == null) {
            map = new HashMap();
        }
        Object c1icr = map.get(str2);
        if (c1icr == null) {
            c1icr = new C1ICR(0);
        }
        map.put(str2, function1.invoke(c1icr));
        interfaceC2181271AIg.put(str, map);
        CreativeMonitorExperiment.LJII("creation_compiler_data_mob", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.compile.helper.InfiniCompilerDataCollectUtils$mobOnceCompile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("pack_id", str2);
                creativeMobEvent.appendParam("tag", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
