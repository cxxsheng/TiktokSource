package com.ss.android.ugc.aweme.familiar.dot;

import X.C1024410cei;
import X.C1024850cfQ;
import X.C19514211Gf;
import X.C1D3Y;
import X.C1D3Z;
import X.C1D42;
import X.C1D43;
import X.C1D4F;
import X.C1D4H;
import X.C1D4K;
import X.C1D4L;
import X.InterfaceC1339640kr9;
import X.InterfaceC2248271CsQ;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.familiar.notice.IFTDListenerService;
import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class FTDHelper implements InterfaceC2248271CsQ {
    public static boolean j = true;
    public final AbsFragment a;
    public volatile boolean b;
    public final AtomicBoolean c;
    public final SortedMap<Integer, IFTDRegistry> d;
    public final Map<FamiliarDotType, IFTDRegistry> e;
    public C1D43 f;
    public final Lazy g;
    public final Lazy h;
    public C19514211Gf i;

    public final FTDHandlerManager LIZIZ() {
        return (FTDHandlerManager) this.g.getValue();
    }

    public final void LIZ() {
        C1D4H.LIZLLL(this, "进入朋友页");
        IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
        if (iFTDListenerServiceLIZIZ != null) {
            iFTDListenerServiceLIZIZ.LIZ(AFLambdaS407S0000000_48.get$arr$(19));
        }
    }

    public final C1024850cfQ LIZJ() {
        boolean z;
        FTDHandlerManager fTDHandlerManagerLIZIZ = LIZIZ();
        fTDHandlerManagerLIZIZ.getClass();
        String strLIZJ = fTDHandlerManagerLIZIZ.LIZJ();
        String strLIZLLL = fTDHandlerManagerLIZIZ.LIZLLL();
        List<String> listLJI = fTDHandlerManagerLIZIZ.LJFF().LJI();
        List<String> list = fTDHandlerManagerLIZIZ.LJFF().LJFF;
        if (!fTDHandlerManagerLIZIZ.LJ().LJ && !fTDHandlerManagerLIZIZ.LJFF().LJ) {
            z = false;
        } else {
            z = true;
        }
        return new C1024850cfQ(strLIZJ, strLIZLLL, z, listLJI, list, null, null, 48);
    }

    public final boolean LJI() {
        boolean z;
        if (LIZIZ().LIZJ().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAvatarShowing: ");
        sb.append(z);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        return z;
    }

    public final boolean LJIIIIZZ() {
        FTDHandlerManager fTDHandlerManagerLIZIZ = LIZIZ();
        boolean zContains = fTDHandlerManagerLIZIZ.LJ.contains(fTDHandlerManagerLIZIZ.LJIIL.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBubbleShowing: ");
        sb.append(zContains);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        return zContains;
    }

    public final void onResume() {
        C1D4H.LIZLLL(this, "onResume: show familiar dot");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume_");
        sb.append(NoticeManager.LIZJ().getLastNoticeCountSource(53));
        LJIIIZ(new C1D3Z(StringBuilderCache.release(sb)));
    }

    public final void LJ() {
        if (this.c.compareAndSet(false, true)) {
            ServiceManager.get();
            for (IFTDRegistry iFTDRegistry : MonsterSingleTon.com_ss_android_ugc_aweme_familiar_notice_IFTDRegistry(false)) {
                Intrinsics.checkNotNull(iFTDRegistry);
                ((TreeMap) this.d).put(Integer.valueOf(iFTDRegistry.getPriority()), iFTDRegistry);
                this.e.put(iFTDRegistry.getType(), iFTDRegistry);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register ");
                sb.append(iFTDRegistry.getType());
                C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
            }
            this.b = true;
            C1D43 c1d43 = this.f;
            if (c1d43 != null) {
                c1d43.run();
            }
            this.f = null;
        }
    }

    @Subscribe
    public final void onFamiliarDotChangeEvent(C1024410cei event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1D4H.LIZLLL(this, "deduplication: show familiar dot");
        LJIIIZ(new C1D3Z("dup_disappear"));
    }

    public FTDHelper(AbsFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new AtomicBoolean(false);
        this.d = new TreeMap();
        this.e = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS346S0000000_48.get$arr$(133));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 99));
    }

    public final void LJIIIZ(C1D3Z trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger, source-");
        sb.append(trigger.LIZ);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        if (!this.b) {
            this.f = new C1D43(this, trigger);
            LJ();
        } else {
            LJIIJ(trigger);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onStartUpFamiliarTabNoticeEvent(C19514211Gf c19514211Gf) {
        C1D4H.LIZLLL(this, "启动事件_EVENTBUS");
        EventBus.getDefault().removeStickyEvent(c19514211Gf);
        if (j && c19514211Gf != null) {
            this.i = c19514211Gf;
            return;
        }
        C1D4H.LIZLLL(this, "cold launch: show familiar dot");
        IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
        if (iFTDListenerServiceLIZIZ != null) {
            iFTDListenerServiceLIZIZ.LIZ(AFLambdaS407S0000000_48.get$arr$(20));
        }
        LJIIIZ(new C1D3Z("cold_launch"));
    }

    public final void LIZLLL(boolean z) {
        FamiliarDotType familiarDotTypeLIZ = C1D3Y.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideFamiliarDot, current type = ");
        sb.append(familiarDotTypeLIZ);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        if (familiarDotTypeLIZ == FamiliarDotType.TRUE_NUMBER_DOT_NEW_FRIEND && !z) {
            C1D4H.LIZLLL(this, "新朋友红点正在展示,无需消失");
            return;
        }
        C1D3Y.LIZ = null;
        FTDHandlerManager fTDHandlerManagerLIZIZ = LIZIZ();
        ((C1D4F) fTDHandlerManagerLIZIZ.LJII.getValue()).LIZIZ(null);
        ((C1D4F) fTDHandlerManagerLIZIZ.LJIIIIZZ.getValue()).LIZIZ(null);
        ((C1D4F) fTDHandlerManagerLIZIZ.LJIIIZ.getValue()).LIZIZ(null);
        fTDHandlerManagerLIZIZ.LJ().LIZIZ(null);
        fTDHandlerManagerLIZIZ.LJFF().LIZIZ(null);
        ((C1D4F) fTDHandlerManagerLIZIZ.LJIIL.getValue()).LIZIZ(null);
        fTDHandlerManagerLIZIZ.LJFF = null;
        IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
        if (iFTDListenerServiceLIZIZ != null) {
            iFTDListenerServiceLIZIZ.LIZ(AFLambdaS407S0000000_48.get$arr$(21));
        }
    }

    public final void LJIIJ(C1D3Z c1d3z) {
        String enterFrom;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        if (!FamiliarTabService.INSTANCE.baseService().haveFamiliarTab()) {
            C1D4H.LIZLLL(this, "not have familiar tab");
            return;
        }
        if (!FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            C1D4H.LIZLLL(this, "isFamiliarDotNoticeSettingOpened false");
            LIZLLL(true);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Collection<IFTDRegistry> collectionValues = ((TreeMap) this.d).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (IFTDRegistry iFTDRegistry : collectionValues) {
            linkedHashMap.put(iFTDRegistry.getType(), iFTDRegistry.LJFF(c1d3z));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((TreeMap) this.d).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IFTDRegistry iFTDRegistry2 = (IFTDRegistry) it.next();
            C1D4K c1d4k = (C1D4K) linkedHashMap.get(iFTDRegistry2.getType());
            if (c1d4k == null) {
                C1D4H.LIZLLL(this, "trigger data is null");
            } else if (iFTDRegistry2.LIZLLL(c1d3z, c1d4k)) {
                arrayList.add(new Pair(iFTDRegistry2, c1d4k));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showList add registry: ");
                sb.append(iFTDRegistry2.getType());
                C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
                break;
            }
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (pair != null) {
            IFTDRegistry iFTDRegistry3 = (IFTDRegistry) pair.getFirst();
            C1D4K c1d4k2 = (C1D4K) pair.getSecond();
            C1D4L c1d4lLIZJ = iFTDRegistry3.LIZJ(c1d3z, c1d4k2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showList is not empty, showRegistry: ");
            sb2.append(iFTDRegistry3.getType());
            sb2.append(", triggerData: ");
            sb2.append(c1d4k2);
            sb2.append(", showData: ");
            sb2.append(c1d4lLIZJ);
            C1D4H.LIZLLL(this, StringBuilderCache.release(sb2));
            FTDHandlerManager fTDHandlerManagerLIZIZ = LIZIZ();
            Pair pair2 = TuplesKt.to(iFTDRegistry3, c1d4lLIZJ);
            ActivityResultCaller activityResultCaller = this.a;
            if (!(activityResultCaller instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) activityResultCaller) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
                enterFrom = "";
            }
            fTDHandlerManagerLIZIZ.LJIIL(new C1D42(pair2, enterFrom, c1d3z.LIZ));
            return;
        }
        C1D4H.LIZLLL(this, "showList is empty");
        LIZLLL(true);
    }

    @Override // X.InterfaceC2248271CsQ
    public final void m1(final int i, final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean zAreEqual = Intrinsics.areEqual(source, "cold_launch");
        if (i == 53) {
            if (!zAreEqual) {
                IFTDListenerService iFTDListenerServiceLIZIZ = FTDListenerService.LIZIZ();
                if (iFTDListenerServiceLIZIZ != null) {
                    iFTDListenerServiceLIZIZ.LIZ(new Function1<FTDListener, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.dot.FTDHelper$onSocialCountResponse$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(FTDListener fTDListener) {
                            FTDListener it = fTDListener;
                            Intrinsics.checkNotNullParameter(it, "it");
                            it.m1(i, source);
                            return Unit.INSTANCE;
                        }
                    });
                }
                LJIIIZ(new C1D3Z(source));
                return;
            }
            C1D4H.LIZLLL(this, "忽略 NotificationIndicator 中的冷启事件");
        }
    }
}
