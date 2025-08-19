package com.ss.android.ugc.aweme.feed.long_press_panel.utils;

import X.C1090680eNb;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelConfigGroupModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LongPressPanelItemDetector implements CoroutineScope {
    public final LongPressPanelContext a;
    public final C1090680eNb b;
    public final LongPressPanelParams c;
    public final Lazy d;
    public final Lazy e;
    public Job f;
    public Job g;
    public volatile boolean h;
    public final Function0<Job> i;
    public final Function0<Job> j;
    public final CoroutineContext k;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.k;
    }

    public final void LIZ() {
        Job job = this.g;
        if (job != null && !job.isCompleted()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = BuildersKt__Builders_commonKt.launch$default(this, null, null, new LongPressPanelItemDetector$detectItemOnScrollReal$1(this, null), 3, null);
    }

    public final void LIZIZ() {
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this, null, null, new LongPressPanelItemDetector$detectItemsOnCreate$1(this, null), 3, null);
        jobLaunch$default.start();
        this.f = jobLaunch$default;
    }

    public final void LIZJ() {
        Job job = this.f;
        if (job != null) {
            if (!job.isCompleted()) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.i.invoke();
                TimonTransmit.android_view_View_post(this.a.LIZ, new Runnable() { // from class: X.0eNu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                });
                return;
            }
            LIZ();
            return;
        }
        LIZ();
    }

    public final void LJ(LongPressPanelAbsModule lppModule) {
        Intrinsics.checkNotNullParameter(lppModule, "lppModule");
        if (!this.h) {
            return;
        }
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Set) value).add(lppModule.LJJ())) {
            lppModule.onShow();
            BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LongPressPanelItemDetector$onExpandableModuleExpanded$1(lppModule, this, null), 2, null);
        }
    }

    public LongPressPanelItemDetector(LongPressPanelContext lppContext) {
        Intrinsics.checkNotNullParameter(lppContext, "lppContext");
        this.a = lppContext;
        C1090680eNb c1090680eNb = lppContext.LJ;
        if (c1090680eNb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pUIManager");
            c1090680eNb = null;
        }
        this.b = c1090680eNb;
        this.c = c1090680eNb.LIZJ;
        this.d = LazyKt__LazyJVMKt.lazy((LongPressPanelItemDetector$subModuleShouldNotifySet$2) new Function0<Set<QUIModule>>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$subModuleShouldNotifySet$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<QUIModule> invoke() {
                return Collections.synchronizedSet(new LinkedHashSet());
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(429));
        this.i = new ALambdaS839S0100000_8(this, 130);
        this.j = new ALambdaS839S0100000_8(this, 131);
        this.k = ((CoroutineScope) lppContext.LJIIIIZZ.getValue()).getCoroutineContext();
    }

    public final Object LIZLLL(boolean z, Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullExpressionValue(this.d.getValue(), "getValue(...)");
        if (!(!((Set) r0).isEmpty())) {
            List listFlatten = CollectionsKt__IterablesKt.flatten(((LinkedHashMap) this.b.LIZLLL).values());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFlatten) {
                if (!(obj instanceof LongPressPanelConfigGroupModule)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Object value = this.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((Set) value).addAll(arrayList);
            }
        }
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LongPressPanelItemDetector$detectModuleVisible$2(this, z, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
