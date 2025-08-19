package com.bytedance.lynx.hybrid.resource.pipeline;

import X.C0WCJ;
import X.C1562880qfD;
import X.C1563240qfn;
import X.C1563330qfw;
import X.C595820NIj;
import X.InterfaceC595830NIk;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.model.LoaderPriority;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ResourceLoaderChain {
    public LoaderPriority LIZ;
    public LoaderPriority LIZIZ;
    public boolean LIZJ;
    public IHybridResourceLoader LIZLLL;
    public final List<Class<? extends IHybridResourceLoader>> LJ;
    public final IResourceService LJFF;
    public static final C0WCJ LJII = new C0WCJ();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((ResourceLoaderChain$Companion$CACHE_POOL$2) new Function0<Map<Class<? extends IHybridResourceLoader>, IHybridResourceLoader>>() { // from class: com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain$Companion$CACHE_POOL$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Class<? extends IHybridResourceLoader>, IHybridResourceLoader> invoke() {
            return Collections.synchronizedMap(new LinkedHashMap());
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceLoaderChain(List<? extends Class<? extends IHybridResourceLoader>> list, IResourceService iResourceService) {
        this.LJ = list;
        this.LJFF = iResourceService;
    }

    public final void LIZ(C1563240qfn c1563240qfn, Function1<? super C1563240qfn, Unit> function1, Function1<? super Throwable, Unit> function12) throws IllegalAccessException, InstantiationException {
        LoaderPriority loaderPriority;
        IHybridResourceLoader instance;
        ResourceInfo resourceInfoLoadSync;
        if (c1563240qfn.LIZJ) {
            Iterator<Class<? extends IHybridResourceLoader>> it = this.LJ.iterator();
            if (!it.hasNext()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ResourceLoaderChain# no processor for ");
                sb.append(c1563240qfn.LIZ.getSrcUri());
                function12.invoke(new Throwable(StringBuilderCache.release(sb)));
                return;
            }
            LIZIZ(c1563240qfn, it, function1, function12, new C1563330qfw(), 0);
        } else {
            C1563330qfw c1563330qfw = new C1563330qfw();
            Iterator<T> it2 = this.LJ.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Class cls = (Class) it2.next();
                try {
                    Map<Class<? extends IHybridResourceLoader>, LoaderPriority> map = C1562880qfD.LIZ;
                    if (map.containsKey(cls)) {
                        loaderPriority = (LoaderPriority) ((LinkedHashMap) map).get(cls);
                    } else {
                        loaderPriority = LoaderPriority.DEFAULT;
                    }
                    this.LIZIZ = loaderPriority;
                    LoaderPriority loaderPriority2 = this.LIZ;
                    LoaderPriority loaderPriority3 = LoaderPriority.LOW;
                    if (loaderPriority2 != loaderPriority3 && loaderPriority == loaderPriority3) {
                        c1563330qfw.LIZ();
                    }
                    this.LIZ = this.LIZIZ;
                    LJII.getClass();
                    if (C0WCJ.LIZ().containsKey(cls)) {
                        Object obj = C0WCJ.LIZ().get(cls);
                        if (obj != null) {
                            instance = (IHybridResourceLoader) obj;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader");
                        }
                    } else {
                        instance = (IHybridResourceLoader) cls.newInstance();
                        Map mapLIZ = C0WCJ.LIZ();
                        Intrinsics.checkExpressionValueIsNotNull(instance, "instance");
                        mapLIZ.put(cls, instance);
                    }
                    instance.setService(this.LJFF);
                    this.LIZLLL = instance;
                    resourceInfoLoadSync = instance.loadSync(c1563240qfn.LIZ, c1563240qfn.LIZIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.pip1.res35", "losyimp", "java/lang/Throwable", ProfileManager.VERSION);
                    if (i == this.LJ.size() - 1) {
                        function12.invoke(th);
                    }
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ResourceLoaderChain# onException ");
                    sb2.append(th.getMessage());
                    C595820NIj.LIZIZ(StringBuilderCache.release(sb2), null, null, 6);
                }
                if (resourceInfoLoadSync == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(cls.getCanonicalName());
                    sb3.append(" return null");
                    Throwable th2 = new Throwable(StringBuilderCache.release(sb3));
                    if (i == this.LJ.size() - 1) {
                        function12.invoke(th2);
                    }
                    C595820NIj.LIZJ(th2, null, 6);
                    if (this.LIZJ) {
                        function12.invoke(new Throwable("ResourceLoaderChain# on cancel load"));
                        break;
                    }
                    i++;
                } else {
                    c1563240qfn.LIZ = resourceInfoLoadSync;
                    Intrinsics.checkExpressionValueIsNotNull(cls.getSimpleName(), "clz.simpleName");
                    function1.invoke(c1563240qfn);
                    break;
                }
            }
        }
        InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Load url = ");
        sb4.append(c1563240qfn.LIZ.getSrcUri());
        sb4.append(", message = ");
        sb4.append(c1563240qfn.LIZ.getPipelineStatus());
        C595820NIj.LIZIZ(StringBuilderCache.release(sb4), null, null, 6);
    }

    public final void LIZIZ(final C1563240qfn c1563240qfn, final Iterator<? extends Class<? extends IHybridResourceLoader>> it, final Function1<? super C1563240qfn, Unit> function1, final Function1<? super Throwable, Unit> function12, final C1563330qfw c1563330qfw, final int i) throws IllegalAccessException, InstantiationException {
        LoaderPriority loaderPriority;
        final IHybridResourceLoader instance;
        final Class<? extends IHybridResourceLoader> next = it.next();
        Map<Class<? extends IHybridResourceLoader>, LoaderPriority> map = C1562880qfD.LIZ;
        if (map.containsKey(next)) {
            loaderPriority = (LoaderPriority) ((LinkedHashMap) map).get(next);
        } else {
            loaderPriority = LoaderPriority.DEFAULT;
        }
        this.LIZIZ = loaderPriority;
        LoaderPriority loaderPriority2 = this.LIZ;
        LoaderPriority loaderPriority3 = LoaderPriority.LOW;
        if (loaderPriority2 != loaderPriority3 && loaderPriority == loaderPriority3) {
            c1563330qfw.LIZ();
        }
        this.LIZ = this.LIZIZ;
        final boolean zHasNext = it.hasNext();
        LJII.getClass();
        if (C0WCJ.LIZ().containsKey(next)) {
            Object obj = C0WCJ.LIZ().get(next);
            if (obj != null) {
                instance = (IHybridResourceLoader) obj;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader");
            }
        } else {
            instance = next.newInstance();
            Map mapLIZ = C0WCJ.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(instance, "instance");
            mapLIZ.put(next, instance);
        }
        instance.setService(this.LJFF);
        this.LIZLLL = instance;
        try {
            final IHybridResourceLoader iHybridResourceLoader = instance;
            instance.loadAsync(c1563240qfn.LIZ, c1563240qfn.LIZIZ, new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain$loadAsyncInner$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) throws JSONException {
                    ResourceInfo resourceInfo2 = resourceInfo;
                    if (this.this$0.LIZJ) {
                        function12.invoke(new Throwable("ResourceLoaderChain# on cancel load"));
                    } else {
                        c1563240qfn.LIZ = resourceInfo2;
                        Intrinsics.checkExpressionValueIsNotNull(next.getSimpleName(), "clz.simpleName");
                        resourceInfo2.getClass();
                        function1.invoke(c1563240qfn);
                        JSONArray pipelineStatus = c1563240qfn.LIZ.getPipelineStatus();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", iHybridResourceLoader.getTAG());
                        jSONObject.put("status", "success");
                        pipelineStatus.put(jSONObject);
                    }
                    return Unit.INSTANCE;
                }
            }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain$loadAsyncInner$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException, IllegalAccessException, InstantiationException {
                    Throwable th2 = th;
                    JSONArray pipelineStatus = c1563240qfn.LIZ.getPipelineStatus();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", instance.getTAG());
                    jSONObject.put("status", "fail");
                    jSONObject.put("message", String.valueOf(th2.getMessage()));
                    pipelineStatus.put(jSONObject);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    C595820NIj.LIZIZ(message, null, null, 6);
                    ResourceLoaderChain resourceLoaderChain = this.this$0;
                    if (resourceLoaderChain.LIZJ) {
                        function12.invoke(new Throwable("ResourceLoaderChain# on cancel load"));
                    } else if (zHasNext) {
                        resourceLoaderChain.LIZIZ(c1563240qfn, it, function1, function12, c1563330qfw, i + 1);
                    } else {
                        function12.invoke(th2);
                    }
                    return Unit.INSTANCE;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.pip1.res35", "loasinn", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceLoaderChain# onException ");
            sb.append(th.getMessage());
            C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (it.hasNext()) {
                LIZIZ(c1563240qfn, it, function1, function12, c1563330qfw, i + 1);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ResourceLoaderChain# ");
            sb2.append(th.getMessage());
            function12.invoke(new Throwable(StringBuilderCache.release(sb2)));
        }
    }
}
