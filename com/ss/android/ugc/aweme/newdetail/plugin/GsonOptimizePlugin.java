package com.ss.android.ugc.aweme.newdetail.plugin;

import X.C1906430zbK;
import Y.AOSubscribeS375S0200000_37;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GsonOptimizePlugin extends AbsDitoLifeCyclePlugin {
    public final List<Class<?>> d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "gson_optimize_plugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GsonOptimizePlugin(List<? extends Class<?>> gsonList) {
        Intrinsics.checkNotNullParameter(gsonList, "gsonList");
        this.d = gsonList;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoViewModel ditoViewModelLJ = LJ();
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        ditoViewModelLJ.getClass();
        ditoViewModelLJ.n = gsonCreate;
        Iterator<Class<?>> it = this.d.iterator();
        while (it.hasNext()) {
            Observable.create(new AOSubscribeS375S0200000_37(it.next(), this, 4)).subscribeOn(Schedulers.io()).subscribe();
        }
    }
}
