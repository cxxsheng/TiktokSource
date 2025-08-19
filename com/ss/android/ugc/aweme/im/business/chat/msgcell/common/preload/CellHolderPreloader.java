package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload;

import com.bytedance.im.core.utils.IImHandler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@Deprecated(message = "不再区分业务Cell和公共Cell，使用[CellHolderPreloader2]，为防止改出问题暂时保留原实现")
/* loaded from: classes29.dex */
public final class CellHolderPreloader {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(385));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(386));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(383));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(384));
    public static final ConcurrentHashMap<Integer, LinkedBlockingQueue<Object>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, LinkedBlockingQueue<Object>> LJFF = new ConcurrentHashMap<>();

    public static void LIZ() {
        ((IImHandler) LIZLLL.getValue()).removeCallbacksAndMessages(null);
        ((IImHandler) LIZIZ.getValue()).removeCallbacksAndMessages(null);
        LJ.clear();
        LJFF.clear();
    }
}
