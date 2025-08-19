package com.bytedance.ies.ugc.aweme.evil.cache;

import X.AbstractC1868520ycB;
import X.C1868280ybn;
import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.engine.PreCreateViewMode;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class CacheController {
    public static final RenamedLruCache<Integer, Typeface> LJ;
    public final ConcurrentHashMap<String, Card> LIZ = new ConcurrentHashMap<>();
    public final Map<String, ConcurrentHashMap<String, NodeHolder>> LIZIZ = new LinkedHashMap();
    public final Map<String, ConcurrentLinkedQueue<NodeHolder>> LIZJ = new LinkedHashMap();
    public final Map<String, C1868280ybn> LIZLLL = new LinkedHashMap();

    static {
        new LinkedHashMap();
        LJ = new RenamedLruCache<>(10);
    }

    public final void LIZ(EvilEngine engine, List<? extends AbstractC1868520ycB> evilWidgeNames, Context context, PreCreateViewMode preCreateViewMode) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(evilWidgeNames, "evilWidgeNames");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preCreateViewMode, "preCreateViewMode");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, engine.LJII, null, new CacheController$preCreateViewHolder$1(this, evilWidgeNames, preCreateViewMode, context, null), 2, null);
    }
}
