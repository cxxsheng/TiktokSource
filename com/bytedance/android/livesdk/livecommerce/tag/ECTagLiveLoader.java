package com.bytedance.android.livesdk.livecommerce.tag;

import X.C0OQ4;
import X.C1896610zLU;
import X.C599240NVn;
import X.C623130OPk;
import X.C623150OPm;
import X.InterfaceC623030OPa;
import Y.AConsumerS124S0100000_37;
import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ecom.arch.slice.action.utils.DecorViewHelper;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.tag.ECTagLiveLoader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECTagLiveLoader implements InterfaceC623030OPa {
    public static final boolean LJII;
    public static final SlcDisplayMetrics LJIIIIZZ;
    public static final Lazy<SlcTemplatePreloadInfo> LJIIIZ;
    public static final Lazy<SlcElement> LJIIJ;
    public static final Lazy<SlcElement> LJIIJJI;
    public static volatile boolean LJIIL;
    public final LifecycleOwner LIZ;
    public final C1896610zLU LIZIZ;
    public Disposable LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public final long LJFF;
    public final SlcRenderContext LJI;

    public final SlcTemplateViewInfo LJ() {
        if (this.LJI == null) {
            return null;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        SlcRenderContext slcRenderContext = this.LJI;
        SlcElement slcElementDeepClone = LJIIJJI.getValue().deepClone();
        SlcTemplateInfo slcTemplateInfo = new SlcTemplateInfo("native_ectag_group_url", "native_ectag_group", null, null, null, 124);
        sliceRender.getClass();
        return SliceRender.LIZIZ(slcRenderContext, slcElementDeepClone, slcTemplateInfo);
    }

    public final SlcTemplateViewInfo LJFF() {
        if (this.LJI == null) {
            return null;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        SlcRenderContext slcRenderContext = this.LJI;
        SlcElement slcElementDeepClone = LJIIJ.getValue().deepClone();
        Lazy<SlcTemplatePreloadInfo> lazy = LJIIIZ;
        SlcTemplateInfo slcTemplateInfo = new SlcTemplateInfo(lazy.getValue().getUrl(), lazy.getValue().getName(), null, null, null, 124);
        sliceRender.getClass();
        return SliceRender.LIZIZ(slcRenderContext, slcElementDeepClone, slcTemplateInfo);
    }

    static {
        boolean z;
        SlcDisplayMetrics slcDisplayMetricsOnWidthAndScale;
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_LARGE_MODE() && C623130OPk.LIZ() > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        LJII = z;
        if (z) {
            slcDisplayMetricsOnWidthAndScale = SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(0.0f, 1.15f, 1.15f);
        } else {
            slcDisplayMetricsOnWidthAndScale = null;
        }
        LJIIIIZZ = slcDisplayMetricsOnWidthAndScale;
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(83));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(81));
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(82));
    }

    @Override // X.InterfaceC623030OPa
    public final void LIZIZ(C0OQ4 viewWrapper) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        this.LIZIZ.LIZIZ(viewWrapper.LIZ);
    }

    @Override // X.InterfaceC623030OPa
    public final void LIZJ(C623150OPm viewWrapper) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        viewWrapper.LIZJ = null;
        this.LIZIZ.LIZ(viewWrapper.LIZ);
    }

    @Override // X.InterfaceC623030OPa
    public final void release(final String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
        if (!this.LIZLLL) {
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_ec_tag_cache_hit", new Runnable() { // from class: X.0zLW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    double dLongValue;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_ec_tag_cache_hit", BaseParams.INSTANCE);
                    c622230OLy.LIZJ("room_id", roomId);
                    if (Long.valueOf(this.LIZIZ.d).longValue() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        dLongValue = r9.e / r7.longValue();
                    } else {
                        dLongValue = 0.0d;
                    }
                    c622230OLy.LIZJ("cache_hit_rate", String.valueOf(dLongValue));
                    c622230OLy.LIZIZ(this.LJ, "preload_cost_time");
                    c622230OLy.LIZIZ(this.LJFF, "create_render_context_cost_time");
                    c622230OLy.LJII(null);
                }
            });
        }
        this.LIZLLL = true;
    }

    public ECTagLiveLoader(FragmentActivity lifecycleOwner) {
        C1896610zLU c1896610zLU;
        SlcRenderContext slcRenderContext;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        synchronized (C1896610zLU.f) {
            ConcurrentHashMap<LifecycleOwner, C1896610zLU> concurrentHashMap = C1896610zLU.g;
            c1896610zLU = concurrentHashMap.get(lifecycleOwner);
            slcRenderContext = null;
            if (c1896610zLU == null) {
                c1896610zLU = new C1896610zLU(lifecycleOwner, null, null);
                concurrentHashMap.put(lifecycleOwner, c1896610zLU);
                lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0zLX
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            C1896610zLU.g.remove(source);
                        }
                    }
                });
            }
        }
        this.LIZIZ = c1896610zLU;
        this.LJ = -1L;
        this.LJFF = -1L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
        Activity activity = SlcOsUtils.getActivity(lifecycleOwner);
        if (activity == null) {
            ECExceptionMonitor.ensureNotReachHere("context 不是一个 Activity context");
        } else {
            DecorViewHelper decorViewHelper = DecorViewHelper.INSTANCE;
            Object tag = decorViewHelper.decorView(activity).getTag(R.id.ryl);
            SlcRenderContext slcRenderContext2 = (SlcRenderContext) (tag instanceof SlcRenderContext ? tag : null);
            if (slcRenderContext2 == null) {
                if (!LJIIL) {
                    SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "native_ectag_template_loader_id", "ecom_pdp_card_template", C599240NVn.LIZIZ(lifecycleOwner), new ALambdaS868S0100000_37(new SlcGeckoChannelPreloadInfo(CollectionsKt__CollectionsJVMKt.listOf(LJIIIZ.getValue()), null, false), 40), null, 16, null);
                    LJIIL = true;
                }
                ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader("native_ectag_template_loader_id", "native_ectag_template_loader_id");
                SlcExprCacheManager exprCache = pageLoader.getExprCache();
                slcRenderContext = new SlcRenderContext(lifecycleOwner, "native_ectag", new SlcExprContext(exprCache == null ? new SlcExprCacheManager(1000) : exprCache));
                SlcDisplayMetrics slcDisplayMetrics = LJIIIIZZ;
                if (slcDisplayMetrics != null) {
                    slcRenderContext.setDisplayMetrics(slcDisplayMetrics);
                }
                slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
                slcRenderContext.setEnableLynxTypeface(true);
                decorViewHelper.setTag(activity, R.id.ryl, slcRenderContext);
            } else {
                slcRenderContext = slcRenderContext2;
            }
        }
        this.LJFF = SystemClock.elapsedRealtime() - jElapsedRealtime;
        this.LJI = slcRenderContext;
    }

    public final void LJI(final int i, final int i2) {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = Single.fromCallable(new Callable() { // from class: X.0zLV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ECTagLiveLoader eCTagLiveLoader = this.a;
                if (eCTagLiveLoader.LJI == null) {
                    ECExceptionMonitor.ensureNotReachHere("renderContext is null");
                } else {
                    int i3 = i2;
                    for (int i4 = 0; i4 < i3; i4++) {
                        SlcTemplateViewInfo slcTemplateViewInfoLJ = eCTagLiveLoader.LJ();
                        if (slcTemplateViewInfoLJ != null) {
                            eCTagLiveLoader.LIZIZ.LIZIZ(slcTemplateViewInfoLJ);
                        }
                    }
                    int i5 = i;
                    ECTagLiveLoader eCTagLiveLoader2 = this.a;
                    for (int i6 = 0; i6 < i5; i6++) {
                        SlcTemplateViewInfo slcTemplateViewInfoLJFF = eCTagLiveLoader2.LJFF();
                        if (slcTemplateViewInfoLJFF != null) {
                            eCTagLiveLoader2.LIZIZ.LIZ(slcTemplateViewInfoLJFF);
                        }
                    }
                    this.a.LJ = SystemClock.elapsedRealtime() - jElapsedRealtime;
                }
                return Unit.INSTANCE;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(17), 20), new AConsumerS124S0100000_37((Function1) AFLambdaS377S0000000_19.get$arr$(91), 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    @Override // X.InterfaceC623030OPa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C623150OPm LIZ(android.content.Context r10, X.C0OJO r11, java.lang.Float r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, X.InterfaceC1896590zLS r16) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.tag.ECTagLiveLoader.LIZ(android.content.Context, X.0OJO, java.lang.Float, java.lang.String, java.lang.String, java.lang.String, X.0zLS):X.0OPm");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[RETURN] */
    @Override // X.InterfaceC623030OPa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OQ4 LIZLLL(android.content.Context r14, X.C0OJP r15, java.lang.Float r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, float r20) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.tag.ECTagLiveLoader.LIZLLL(android.content.Context, X.0OJP, java.lang.Float, java.lang.String, java.lang.String, java.lang.String, float):X.0OQ4");
    }
}
