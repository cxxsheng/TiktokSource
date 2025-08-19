package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.AbstractC1869050yd2;
import X.C0UPQ;
import X.C1868370ybw;
import X.C1868740ycX;
import X.C802890VUu;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController;
import com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes32.dex */
public final class EngineDelegateImpl implements IEngineDelegate {
    public static EngineDelegateImpl LIZJ() {
        return new EngineDelegateImpl();
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final C1868740ycX create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1868740ycX(context);
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final void LIZ(Object engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        EvilEngine evilEngine = (EvilEngine) engine;
        C802890VUu c802890VUu = evilEngine.LJFF;
        if (c802890VUu.LIZIZ) {
            EventBus.getDefault().unregister(c802890VUu);
            c802890VUu.LIZ.clear();
        }
        Iterator<Map.Entry<String, Card>> it = evilEngine.LIZ.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Card value = it.next().getValue();
            if (value.LJIIJ.LJIILL) {
                value.LIZLLL();
            } else if (value.LJFF.LIZIZ != Lifecycle.State.INITIALIZED) {
                value.LIZJ(Lifecycle.State.UNLOADED);
            }
            it.remove();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final void LIZIZ(Object engine, byte[] bytes) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        DefaultPipeLineController defaultPipeLineController = DefaultPipeLineController.LIZ;
        DefaultPipeLineController.LIZIZ(bytes, (EvilEngine) engine);
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final void publishEvent(Object engine, String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EvilEngine evilEngine = (EvilEngine) engine;
        evilEngine.getClass();
        C802890VUu c802890VUu = evilEngine.LJFF;
        C0UPQ c0upq = new C0UPQ(name, params);
        c802890VUu.getClass();
        C802890VUu.LIZ(c0upq, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final void registerBridge(Object engine, Class<? extends AbstractC1869050yd2> clazz, Object... initParams) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        C1868740ycX c1868740ycX = (C1868740ycX) engine;
        Object[] initParams2 = Arrays.copyOf(initParams, initParams.length);
        c1868740ycX.getClass();
        Intrinsics.checkNotNullParameter(initParams2, "initParams");
        synchronized (c1868740ycX.LJIILJJIL) {
            c1868740ycX.LJIILJJIL.add(TuplesKt.to(clazz, initParams2));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate
    public final void preloadToView(Object engine, Context context, String uri, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        EvilEngine evilEngine = (EvilEngine) engine;
        evilEngine.getClass();
        EvilView evilView = new EvilView(context);
        evilView.setEvilEngine(evilEngine);
        C1868370ybw c1868370ybw = new C1868370ybw(null, 0.0f, null, true, true, null, false, false, 8111);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        evilView.LJIIIIZZ(uri, mapEmptyMap, c1868370ybw);
        new ETKitHelper(evilView);
    }
}
