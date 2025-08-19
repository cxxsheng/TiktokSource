package com.bytedance.timon.permission_keeper.scene_store;

import X.C0WGI;
import X.InterfaceC832770Weu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class SceneStore {
    public static final SceneStore LIZIZ = new SceneStore();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    public static InterfaceC832770Weu LIZIZ() {
        return (InterfaceC832770Weu) LIZ.getValue();
    }

    public final synchronized int LIZ(String str, String str2) {
        Object next;
        Iterator<T> it = C0WGI.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((List) next).contains(str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List list = (List) next;
        int i = -1;
        if (list != null) {
            InterfaceC832770Weu interfaceC832770WeuLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('+');
            sb.append((String) CollectionsKt___CollectionsKt.first(list));
            i = interfaceC832770WeuLIZIZ.getInt(StringBuilderCache.release(sb), -1);
        }
        if (i == 0) {
            return 0;
        }
        return LIZIZ().getInt(str + '+' + str2, 0);
    }

    public final synchronized void LIZJ(int i, String str, String str2) {
        InterfaceC832770Weu interfaceC832770WeuLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('+');
        sb.append(str2);
        if (interfaceC832770WeuLIZIZ.contains(StringBuilderCache.release(sb))) {
            InterfaceC832770Weu interfaceC832770WeuLIZIZ2 = LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('+');
            sb2.append(str2);
            interfaceC832770WeuLIZIZ2.putInt(StringBuilderCache.release(sb2), i);
        }
    }
}
