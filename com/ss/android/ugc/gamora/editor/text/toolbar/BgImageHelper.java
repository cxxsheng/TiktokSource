package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C0GU1;
import X.C2268221DjV;
import X.C346550DbW;
import X.C535310KsI;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEffectState;
import com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class BgImageHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(765));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(764));
    public static final AtomicBoolean LIZJ = new AtomicBoolean();

    public static C0GU1 LJFF() {
        return (C0GU1) LIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJ() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper.LJ():kotlin.Pair");
    }

    public static String LJII(String str) {
        if (str != null && str.length() != 0) {
            return (String) ((HashMap) LIZIZ.getValue()).get(str);
        }
        return null;
    }

    public static boolean LIZ(String pathOrUri) {
        if (pathOrUri != null && pathOrUri.length() != 0) {
            Intrinsics.checkNotNullParameter(pathOrUri, "pathOrUri");
            if (C346550DbW.LIZ(pathOrUri, CollectionsKt__CollectionsJVMKt.listOf("image/png")) || C346550DbW.LIZ(pathOrUri, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"image/jpeg", "image/jpg"}))) {
                return true;
            }
        }
        return false;
    }

    public static String LJI(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return "";
        }
        return (String) listSplit$default.get(0);
    }

    public static void LIZLLL(final PrefetchEnterType enterType, final Function0 function0) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        if (C2268221DjV.LIZ().getAccountService().isTeenModeOn()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real prefetch enterType:");
        sb.append(enterType);
        C535310KsI.LIZ(StringBuilderCache.release(sb));
        LJFF().LJIILL("origintextbackground", false, new IFetchEffectChannelListener() { // from class: X.0m27
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uniformFetchList onFail error: ");
                sb2.append(exceptionResult);
                C535310KsI.LIZIZ(StringBuilderCache.release(sb2));
                BgImageHelper.LIZJ.set(false);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                String secUid;
                InterfaceC497690JWy accountService;
                User curUser;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                C535310KsI.LIZ("uniformFetchList onSuccess");
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    PrefetchEnterType prefetchEnterType = enterType;
                    Function0<Unit> function02 = function0;
                    if (prefetchEnterType == PrefetchEnterType.SHOW) {
                        BgImageHelper.LIZJ(allCategoryEffects, prefetchEnterType, function02);
                        return;
                    }
                    Object obj = null;
                    if (C3126012z.LIZ) {
                        Lazy lazy = BgImageHelper.LIZ;
                        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
                            secUid = curUser.getSecUid();
                        } else {
                            secUid = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("origin_text_bg_image_header_for_user_");
                        if (secUid == null) {
                            secUid = "";
                        }
                        sb2.append(secUid);
                        String string = Keva.getRepo("repo_origin_text").getString(StringBuilderCache.release(sb2), "");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("downloadLastEffect bgImageId:");
                        sb3.append(string);
                        String msg = StringBuilderCache.release(sb3);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "origin_text", msg);
                        Iterator<T> it = allCategoryEffects.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((Effect) next).getEffectId(), string)) {
                                obj = next;
                                break;
                            }
                        }
                        Effect effect = (Effect) obj;
                        if (effect == null || BgImageHelper.LJFF().LJIJJ(effect)) {
                            return;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("downloadLastEffect ");
                        sb4.append(effect.getName());
                        String msg2 = StringBuilderCache.release(sb4);
                        Intrinsics.checkNotNullParameter(msg2, "msg");
                        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "origin_text", msg2);
                        BgImageHelper.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(string), prefetchEnterType, 0, new IFetchEffectListListener() { // from class: X.0m28
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                            public final void onFail(ExceptionResult exceptionResult) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final /* bridge */ /* synthetic */ void onSuccess(List<Effect> list) {
                            }
                        });
                        return;
                    }
                    BgImageHelper.LIZJ(allCategoryEffects, prefetchEnterType, null);
                }
            }
        });
    }

    public static void LIZJ(List list, final PrefetchEnterType prefetchEnterType, final Function0 function0) {
        String effect_id;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Effect effect = (Effect) it.next();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (LJFF().LJIJJ(effect)) {
                PrefetchEffectState prefetchEffectState = PrefetchEffectState.Exist;
                if (effect == null || (effect_id = effect.getEffect_id()) == null) {
                    effect_id = "";
                }
                LJIIIIZZ(prefetchEffectState, effect_id, 0, prefetchEnterType, System.currentTimeMillis() - jCurrentTimeMillis);
            } else {
                LJFF().LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.0m2h
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadEffect onStart, effect = ");
                        sb.append(effect2);
                        C535310KsI.LIZIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        Lazy lazy = BgImageHelper.LIZ;
                        BgImageHelper.LJIIIIZZ(PrefetchEffectState.Success, effect.getEffect_id(), 0, prefetchEnterType, System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadEffect onSuccess, effect = ");
                        sb.append(effect);
                        C535310KsI.LIZIZ(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, ExceptionResult exception) {
                        String effect_id2;
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        Lazy lazy = BgImageHelper.LIZ;
                        PrefetchEffectState prefetchEffectState2 = PrefetchEffectState.Fail;
                        if (effect2 == null || (effect_id2 = effect2.getEffect_id()) == null) {
                            effect_id2 = "";
                        }
                        BgImageHelper.LJIIIIZZ(prefetchEffectState2, effect_id2, 0, prefetchEnterType, System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadEffect onFail, effect = ");
                        sb.append(effect2);
                        sb.append(" , error: ");
                        sb.append(exception);
                        C535310KsI.LIZIZ(StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }

    public static void LIZIZ(final List effectId, final PrefetchEnterType enterType, final int i, final IFetchEffectListListener callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LJFF().LIZJ(effectId, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", "origintextbackground")), new IFetchEffectListListener() { // from class: X.0m2i
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String str;
                callback.onFail(exceptionResult);
                List<String> list = effectId;
                int i2 = i;
                PrefetchEnterType prefetchEnterType = enterType;
                long j = jCurrentTimeMillis;
                for (String str2 : list) {
                    Lazy lazy = BgImageHelper.LIZ;
                    PrefetchEffectState prefetchEffectState = PrefetchEffectState.Fail;
                    if (str2 == null) {
                        str = "";
                    } else {
                        str = str2;
                    }
                    BgImageHelper.LJIIIIZZ(prefetchEffectState, str, i2, prefetchEnterType, System.currentTimeMillis() - j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffect onFail, effect = ");
                    sb.append(str2);
                    sb.append(" , error: ");
                    sb.append(exceptionResult);
                    C535310KsI.LIZIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                callback.onSuccess(list2);
                if (list2 != null) {
                    int i2 = i;
                    PrefetchEnterType prefetchEnterType = enterType;
                    long j = jCurrentTimeMillis;
                    for (Effect effect : list2) {
                        Lazy lazy = BgImageHelper.LIZ;
                        BgImageHelper.LJIIIIZZ(PrefetchEffectState.Success, effect.getEffect_id(), i2, prefetchEnterType, System.currentTimeMillis() - j);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadEffect onSuccess, effect = ");
                        sb.append(effect);
                        C535310KsI.LIZIZ(StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    public static void LJIIIIZZ(final PrefetchEffectState prefetchEffectState, final String str, final int i, final PrefetchEnterType prefetchEnterType, final long j) {
        CreativeMonitorExperiment.LJII("text_mode_preload_bg_event", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper$mobEffectPreload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("state", prefetchEffectState.getState());
                creativeMobEvent.appendParam("download_effect_id", str);
                creativeMobEvent.appendParam("retry_times", i);
                creativeMobEvent.appendParam("download_type", prefetchEnterType.getType());
                creativeMobEvent.appendParam("download_time", j);
                return Unit.INSTANCE;
            }
        });
    }
}
