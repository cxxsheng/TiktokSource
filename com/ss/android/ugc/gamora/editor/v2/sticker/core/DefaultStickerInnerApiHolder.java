package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C0RMJ;
import X.C0SH6;
import X.C0SZ4;
import X.InterfaceC383470Ety;
import X.InterfaceC718580S0n;
import X.InterfaceC718610S0q;
import X.InterfaceC722080SDz;
import X.InterfaceC726790SWc;
import X.InterfaceC727360SYh;
import X.InterfaceC731370Sfk;
import X.InterfaceC731620Sg9;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC737190Sp8;
import X.InterfaceC737250SpE;
import X.InterfaceC737800Sq7;
import X.InterfaceC738620SrR;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC739530Ssu;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import defpackage.ECShopBackgroundModuleV2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes10.dex */
public final class DefaultStickerInnerApiHolder implements InterfaceC737140Sp3 {
    public final /* synthetic */ InterfaceC737140Sp3 LIZ;
    public final Map<Class<?>, InterfaceC737190Sp8<?>> LIZIZ;
    public final Lazy LIZJ;
    public final ArrayList<Runnable> LIZLLL;

    public DefaultStickerInnerApiHolder() {
        this(null);
    }

    @Override // X.InterfaceC737140Sp3
    public final ADVEditorTextStickerAbilityApi getAdvEditorTextStickerAbilityApi() {
        return this.LIZ.getAdvEditorTextStickerAbilityApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final ADVEditorTextStickerEditorApi getAdvEditorTextStickerEditorApi() {
        return this.LIZ.getAdvEditorTextStickerEditorApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC718610S0q getCutoutTemplateResourceSlotApi() {
        return this.LIZ.getCutoutTemplateResourceSlotApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final EditStickerGestureInterceptorApi getEditStickerGestureInterceptorApi() {
        return this.LIZ.getEditStickerGestureInterceptorApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC732660Shp getEditStickerServiceApi() {
        return this.LIZ.getEditStickerServiceApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC739530Ssu getFlashMobCommonLogicApi() {
        return this.LIZ.getFlashMobCommonLogicApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final FlashMobDefaultRecListApi getFlashMobRecListDataApi() {
        return this.LIZ.getFlashMobRecListDataApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC739320SsZ getFlashMobStickerApi() {
        return this.LIZ.getFlashMobStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC739180SsL getFlashMobStickerEditApi() {
        return this.LIZ.getFlashMobStickerEditApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC726790SWc getGestureService() {
        return this.LIZ.getGestureService();
    }

    @Override // X.InterfaceC737140Sp3
    public final C0SZ4 getInfoStickerApi() {
        return this.LIZ.getInfoStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC732920SiF getInfoStickerEditApi() {
        return this.LIZ.getInfoStickerEditApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC722080SDz getInteractCompileApi() {
        return this.LIZ.getInteractCompileApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final C0SH6 getLyricStickerApi() {
        return this.LIZ.getLyricStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final C0RMJ getMusicStickerApi() {
        return this.LIZ.getMusicStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC731370Sfk getPixelTemplateResourceSlotApi() {
        return this.LIZ.getPixelTemplateResourceSlotApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC718580S0n getPixelTemplateResourceSlotRestoreApi() {
        return this.LIZ.getPixelTemplateResourceSlotRestoreApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC737800Sq7 getPoiStickerEditApi() {
        return this.LIZ.getPoiStickerEditApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC737250SpE getReadTextEffectApi() {
        return this.LIZ.getReadTextEffectApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC731620Sg9 getStickerRestoreApi() {
        return this.LIZ.getStickerRestoreApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC738620SrR getTagStickerApi() {
        return this.LIZ.getTagStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC734140SkD getTextStickerApi() {
        return this.LIZ.getTextStickerApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final InterfaceC727360SYh getTextStickerEditApi() {
        return this.LIZ.getTextStickerEditApi();
    }

    @Override // X.InterfaceC737140Sp3
    public final <T> T getApiInstance(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC737190Sp8<?> interfaceC737190Sp8 = this.LIZIZ.get(clazz);
        if (interfaceC737190Sp8 == null || (t2 = (T) interfaceC737190Sp8.provideInstance()) == null) {
            return null;
        }
        return t2;
    }

    public DefaultStickerInnerApiHolder(Object obj) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC737140Sp3.class.getClassLoader(), new Class[]{InterfaceC737140Sp3.class}, new InvocationHandler(linkedHashMap) { // from class: X.0Sp5
            public final Map<Class<?>, InterfaceC737190Sp8<?>> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(linkedHashMap, "datas");
                this.a = linkedHashMap;
            }

            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object proxy, Method method, Object[] objArr) {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(method, "method");
                InterfaceC737190Sp8<?> interfaceC737190Sp8 = this.a.get(method.getReturnType());
                if (interfaceC737190Sp8 != null) {
                    return interfaceC737190Sp8.provideInstance();
                }
                return null;
            }
        });
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.core.StickerInnerApiHolder");
        this.LIZ = (InterfaceC737140Sp3) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        this.LIZIZ = linkedHashMap;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(384));
        this.LIZLLL = new ArrayList<>();
    }

    public final <T> void LIZ(Class<T> clazz, final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC737190Sp8<?> interfaceC737190Sp8 = this.LIZIZ.get(clazz);
        if (interfaceC737190Sp8 != null) {
            interfaceC737190Sp8.release();
        }
        this.LIZIZ.put(clazz, new InterfaceC737190Sp8<T>() { // from class: X.0Sp7
            @Override // X.InterfaceC737190Sp8
            public final void release() {
            }

            @Override // X.InterfaceC737190Sp8
            public final T provideInstance() {
                return provider.invoke();
            }
        });
    }

    @Override // X.InterfaceC737140Sp3
    public final <T extends InterfaceC383470Ety> Object waitWhenReady(Class<T> cls, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        waitWhenReady(cls, new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 1123));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // X.InterfaceC737140Sp3
    public final <T extends InterfaceC383470Ety> void waitWhenReady(final Class<T> clazz, final Function1<? super T, Unit> onReady) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        if (this.LIZIZ.containsKey(clazz)) {
            InterfaceC737190Sp8<?> interfaceC737190Sp8 = this.LIZIZ.get(clazz);
            ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 = null;
            if (interfaceC737190Sp8 != null) {
                eCShopBackgroundModuleV2 = (Object) interfaceC737190Sp8.provideInstance();
            }
            if ((eCShopBackgroundModuleV2 instanceof InterfaceC383470Ety) && eCShopBackgroundModuleV2 != null) {
                onReady.invoke(eCShopBackgroundModuleV2);
                return;
            }
            return;
        }
        this.LIZLLL.add(new Runnable() { // from class: X.0Sp4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC737190Sp8<?> interfaceC737190Sp82 = this.a.LIZIZ.get(clazz);
                Object objProvideInstance = null;
                if (interfaceC737190Sp82 != null) {
                    objProvideInstance = interfaceC737190Sp82.provideInstance();
                }
                if ((objProvideInstance instanceof InterfaceC383470Ety) && objProvideInstance != null) {
                    Function1<T, Unit> function1 = onReady;
                    Class<T> cls = clazz;
                    function1.invoke(objProvideInstance);
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on ready clz:");
                    sb.append(cls.getCanonicalName());
                    c743850Szs.LJIIJJI("innerApi", StringBuilderCache.release(sb));
                }
            }
        });
    }
}
