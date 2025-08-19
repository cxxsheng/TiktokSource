package com.ss.android.ugc.aweme.manager;

import X.C0SDB;
import X.C527300KfN;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.ImagePixelMaxSize32Bit;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes10.dex */
public final class VEImageBufferManager {
    public static final VEImageBufferManager LIZ = new VEImageBufferManager();
    public static final ConcurrentHashMap<String, C0SDB> LIZIZ = new ConcurrentHashMap<>();
    public static final List<Long> LIZJ = Collections.synchronizedList(new LinkedList());
    public static final CoroutineScope LIZLLL = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
    public static final Gson LJ = new Gson();

    public static void LIZ() {
        LIZIZ.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(VideoPublishEditModel.getImageEditRootDir());
        sb.append("image_buffer");
        FileUtils.LJIJ(StringBuilderCache.release(sb));
    }

    public static void LJII(int i) {
        CreativeMonitorExperiment.LJII("ve_images_render_action", new ALambdaS31S0001000_16(i, 8));
    }

    public static C0SDB LIZJ(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        C0SDB c0sdb = LIZIZ.get(imagePath);
        Intrinsics.checkNotNull(c0sdb);
        return c0sdb;
    }

    public static boolean LJ(String str) {
        Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
        if (pairLIZJ.getFirst().intValue() < pairLIZJ.getSecond().intValue()) {
            return true;
        }
        return false;
    }

    public static void LJFF(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        BuildersKt__Builders_commonKt.launch$default(LIZLLL, null, null, new VEImageBufferManager$load$1(creationId, null), 3, null);
    }

    public static void LJIIIIZZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        ConcurrentHashMap<String, C0SDB> concurrentHashMap = LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C0SDB> entry : concurrentHashMap.entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) creationId, false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VEImageBufferManager$save$3$1(linkedHashMap, creationId, null), 2, null);
    }

    public static int[] LIZIZ(String srcPath, String localPath) {
        Pair pair;
        ImagePixelMaxSize32Bit.MaxSize maxSize = (ImagePixelMaxSize32Bit.MaxSize) ImagePixelMaxSize32Bit.LIZJ.getValue();
        if (LJ(srcPath)) {
            pair = TuplesKt.to(Integer.valueOf(maxSize.getPortraitMaxWidth()), Integer.valueOf(maxSize.getPortraitMaxHeight()));
        } else {
            pair = TuplesKt.to(Integer.valueOf(maxSize.getLandscapeMaxWidth()), Integer.valueOf(maxSize.getLandscapeMaxHeight()));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        return TEImageInterface.decodeBufferToLocalPathStatic(srcPath, localPath, iIntValue, iIntValue2, false, true);
    }

    public static void LJI(final int i, final String fileSize, final String fileName, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(fileSize, "fileSize");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        CreativeMonitorExperiment.LJII("ve_images_decode_action", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.manager.VEImageBufferManager$mobDecoding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                creativeMobEvent.appendParam("successed", z ? 1 : 0);
                creativeMobEvent.appendParam("source_file_size", fileSize);
                creativeMobEvent.appendParam("decoding_way", i);
                creativeMobEvent.appendParam("file_name", fileName);
                creativeMobEvent.appendParam("file_exist", Boolean.valueOf(z2));
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0 A[EDGE_INSN: B:47:0x01a0->B:48:0x01b6 BREAK  A[LOOP:0: B:17:0x00cc->B:20:0x00d2]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C0SD9 r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.manager.VEImageBufferManager.LIZLLL(X.0SD9, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
