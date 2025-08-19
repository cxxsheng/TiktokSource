package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.AbstractC1022050cau;
import X.AbstractC1022140cb3;
import X.C1007780cDt;
import X.C1013470cN4;
import X.C1021060cZJ;
import X.C1021390cZq;
import X.C1021400cZr;
import X.C1021510ca2;
import X.C1021550ca6;
import X.C1021570ca8;
import X.C1021920cah;
import X.C1021950cak;
import X.C1021960cal;
import X.C1021970cam;
import X.C1021990cao;
import X.C1022000cap;
import X.C1022120cb1;
import X.C1D5G;
import X.C1FBT;
import X.C1FKK;
import X.C967120bAJ;
import X.InterfaceC1007790cDu;
import X.InterfaceC1021410cZs;
import X.InterfaceC1352940lCb;
import X.InterfaceC2210711BXm;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayRequestBubbleConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleManager;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachComponentBlockReason;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachTrackBlackList;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes17.dex */
public final class MsgReachHandler {
    public final String LIZ;
    public final C1021920cah LIZIZ;
    public final Lazy LIZJ;
    public final Mutex LIZLLL;
    public C1021970cam LJ;
    public Queue<C1021060cZJ> LJFF;
    public final Queue<C1021990cao> LJI;
    public final C1021960cal LJII;
    public final C1021950cak LJIIIIZZ;
    public final Lazy LJIIIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MsgReachNextSignal {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MsgReachNextSignal[] $VALUES;
        public static final MsgReachNextSignal BadgeDismiss;
        public static final MsgReachNextSignal BadgeFailed;
        public static final MsgReachNextSignal BlockByClient;
        public static final MsgReachNextSignal BubbleDismiss;
        public static final MsgReachNextSignal BubbleFailed;
        public static final MsgReachNextSignal InvalidEntity;

        public static EnumEntries<MsgReachNextSignal> getEntries() {
            return $ENTRIES;
        }

        public static MsgReachNextSignal[] values() {
            return (MsgReachNextSignal[]) $VALUES.clone();
        }

        static {
            MsgReachNextSignal msgReachNextSignal = new MsgReachNextSignal("InvalidEntity", 0);
            InvalidEntity = msgReachNextSignal;
            MsgReachNextSignal msgReachNextSignal2 = new MsgReachNextSignal("BlockByClient", 1);
            BlockByClient = msgReachNextSignal2;
            MsgReachNextSignal msgReachNextSignal3 = new MsgReachNextSignal("BadgeFailed", 2);
            BadgeFailed = msgReachNextSignal3;
            MsgReachNextSignal msgReachNextSignal4 = new MsgReachNextSignal("BadgeDismiss", 3);
            BadgeDismiss = msgReachNextSignal4;
            MsgReachNextSignal msgReachNextSignal5 = new MsgReachNextSignal("BubbleFailed", 4);
            BubbleFailed = msgReachNextSignal5;
            MsgReachNextSignal msgReachNextSignal6 = new MsgReachNextSignal("BubbleDismiss", 5);
            BubbleDismiss = msgReachNextSignal6;
            MsgReachNextSignal[] msgReachNextSignalArr = {msgReachNextSignal, msgReachNextSignal2, msgReachNextSignal3, msgReachNextSignal4, msgReachNextSignal5, msgReachNextSignal6};
            $VALUES = msgReachNextSignalArr;
            $ENTRIES = EnumEntriesKt.enumEntries(msgReachNextSignalArr);
        }

        public static MsgReachNextSignal valueOf(String str) {
            return (MsgReachNextSignal) Enum.valueOf(MsgReachNextSignal.class, str);
        }

        public MsgReachNextSignal(String str, int i) {
        }
    }

    public final List<InterfaceC1021410cZs> LJI() {
        return (List) this.LIZJ.getValue();
    }

    public final void LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init for ");
        sb.append(this.LIZ);
        ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
        C1021920cah c1021920cah = this.LIZIZ;
        String tabId = this.LIZ;
        C1021960cal badgeStateChangeListener = this.LJII;
        c1021920cah.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeStateChangeListener, "badgeStateChangeListener");
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
        if (iHomeTabAbilityCommonLIZ != null) {
            iHomeTabAbilityCommonLIZ.observeBadgeStateChange(tabId, badgeStateChangeListener);
        }
        C1021920cah c1021920cah2 = this.LIZIZ;
        String tabId2 = this.LIZ;
        C1021950cak listener = this.LJIIIIZZ;
        c1021920cah2.getClass();
        Intrinsics.checkNotNullParameter(tabId2, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.h6(tabId2, listener);
        }
        if (MsgReachGrouponConfig.LIZIZ()) {
            C1021920cah c1021920cah3 = this.LIZIZ;
            String tabId3 = this.LIZ;
            C1022000cap listener2 = (C1022000cap) this.LJIIIZ.getValue();
            c1021920cah3.getClass();
            Intrinsics.checkNotNullParameter(tabId3, "tabId");
            Intrinsics.checkNotNullParameter(listener2, "listener");
            IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ2 = c1021920cah3.LIZ();
            if (iHomeTabAbilityCommonLIZ2 != null) {
                iHomeTabAbilityCommonLIZ2.addBadgeDowngradeListener(tabId3, listener2);
            }
        }
    }

    public final MsgReachSceneContext LJII(InterfaceC1007790cDu interfaceC1007790cDu) {
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(interfaceC1007790cDu);
        if (msgReachGlobalContextLIZ != null) {
            return msgReachGlobalContextLIZ.LIZIZ(this.LIZ);
        }
        return null;
    }

    public final C1021390cZq LJIIIIZZ(C1021060cZJ c1021060cZJ) {
        MsgReachSceneContext msgReachSceneContextLJII = LJII(c1021060cZJ);
        if (msgReachSceneContextLJII != null) {
            return (C1021390cZq) msgReachSceneContextLJII.LIZJ.getValue();
        }
        return null;
    }

    public final Map<String, String> LJFF(C1021060cZJ c1021060cZJ) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<InterfaceC1021410cZs> listLJI = LJI();
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (it.hasNext()) {
                linkedHashMap.putAll(((InterfaceC1021410cZs) it.next()).LJI(c1021060cZJ));
            }
        }
        return linkedHashMap;
    }

    public final void LJIIZILJ(C1021970cam c1021970cam) {
        String str;
        C1021060cZJ c1021060cZJLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showingState update to ");
        if (c1021970cam != null && (c1021060cZJLIZ = c1021970cam.LIZ()) != null) {
            str = c1021060cZJLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.d("MsgReachHandler", StringBuilderCache.release(sb));
        this.LJ = c1021970cam;
    }

    public final String LIZ(int i) {
        String strCurrentShowTab;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return "guest mode on";
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return "teen mode on";
        }
        C1021920cah c1021920cah = this.LIZIZ;
        String tabId = this.LIZ;
        c1021920cah.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
        if (iHomeTabAbilityCommonLIZ != null) {
            strCurrentShowTab = iHomeTabAbilityCommonLIZ.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, tabId)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(i);
        sb.append("]basicCheck, currentShowTab is ");
        sb.append(this.LIZ);
        ALog.w("MsgReachHandler", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(" is showing");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super java.util.List<X.C1021350cZm>> r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$1
            if (r0 == 0) goto L28
            r7 = r9
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$1 r7 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r0 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r5 = 2
            r1 = 1
            r4 = 0
            if (r2 == 0) goto L42
            if (r2 == r1) goto L36
            if (r2 != r5) goto L2e
            java.lang.Object r3 = r7.L$0
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            goto L6f
        L28:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$1 r7 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$1
            r7.<init>(r8, r9)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            java.lang.Object r3 = r7.L$1
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r2 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L55
        L42:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.sync.Mutex r3 = r8.LIZLLL
            r7.L$0 = r8
            r7.L$1 = r3
            r7.label = r1
            java.lang.Object r0 = r3.lock(r4, r7)
            if (r0 != r6) goto L54
            return r6
        L54:
            r2 = r8
        L55:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Throwable -> L7a
            kotlinx.coroutines.MainCoroutineDispatcher r1 = r0.getImmediate()     // Catch: java.lang.Throwable -> L7a
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$2$1 r0 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$collectComponentDisplayQueue$2$1     // Catch: java.lang.Throwable -> L7a
            r0.<init>(r2, r4)     // Catch: java.lang.Throwable -> L7a
            r7.L$0 = r3     // Catch: java.lang.Throwable -> L7a
            r7.L$1 = r4     // Catch: java.lang.Throwable -> L7a
            r7.label = r5     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)     // Catch: java.lang.Throwable -> L7a
            if (r0 != r6) goto L72
            return r6
        L6f:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L78
        L72:
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L78
            r3.unlock(r4)
            return r0
        L78:
            r0 = move-exception
            goto L7b
        L7a:
            r0 = move-exception
        L7b:
            r3.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIILJJIL(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release for ");
        sb.append(this.LIZ);
        sb.append(", blockType=");
        MsgReachComponentBlockReason.Companion.getClass();
        sb.append(C1021400cZr.LIZ(19));
        sb.append(", subCode=");
        sb.append(num);
        ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
        MsgReachFunnelChartMobExtKt.LJFF(this.LJFF, 19, null, num, 2);
        this.LJFF = new ArrayDeque();
        C1021920cah c1021920cah = this.LIZIZ;
        String tabId = this.LIZ;
        C1021960cal badgeStateChangeListener = this.LJII;
        c1021920cah.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeStateChangeListener, "badgeStateChangeListener");
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
        if (iHomeTabAbilityCommonLIZ != null) {
            iHomeTabAbilityCommonLIZ.removeBadgeStateListener(tabId, badgeStateChangeListener);
        }
        C1021920cah c1021920cah2 = this.LIZIZ;
        String str = this.LIZ;
        C1021950cak c1021950cak = this.LJIIIIZZ;
        c1021920cah2.getClass();
        C1021920cah.LIZLLL(str, c1021950cak);
        if (MsgReachGrouponConfig.LIZIZ()) {
            C1021920cah c1021920cah3 = this.LIZIZ;
            String tabId2 = this.LIZ;
            C1022000cap listener = (C1022000cap) this.LJIIIZ.getValue();
            c1021920cah3.getClass();
            Intrinsics.checkNotNullParameter(tabId2, "tabId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ2 = c1021920cah3.LIZ();
            if (iHomeTabAbilityCommonLIZ2 != null) {
                iHomeTabAbilityCommonLIZ2.removeBadgeDowngradeListener(tabId2, listener);
            }
        }
    }

    public final boolean LIZIZ(C1021510ca2 c1021510ca2, int i) {
        String strLIZ = LIZ(i);
        if (strLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(i);
            sb.append("]handle, basicCheck Failed, ");
            sb.append(strLIZ);
            ALog.w("MsgReachHandler", StringBuilderCache.release(sb));
            MsgReachFunnelChartMobExtKt.LJ(c1021510ca2, 8, strLIZ);
            return false;
        }
        return true;
    }

    public final Map<String, Object> LJ(C1021060cZJ c1021060cZJ, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<InterfaceC1021410cZs> listLJI = LJI();
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (it.hasNext()) {
                linkedHashMap.putAll(((InterfaceC1021410cZs) it.next()).LIZLLL(c1021060cZJ, z));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        ((java.util.ArrayDeque) r5.LJI).add(new X.C1021990cao(r6, r7.LIZIZ, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(X.C1021060cZJ r6, X.AbstractC1022050cau r7) {
        /*
            r5 = this;
            X.0cb3 r0 = r7.LIZIZ
            boolean r0 = r0 instanceof X.C1FKK
            if (r0 == 0) goto L35
            long r1 = java.lang.System.currentTimeMillis()
            java.util.Queue<X.0cao> r0 = r5.LJI
            java.util.Iterator r4 = r0.iterator()
        L10:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r3 = r4.next()
            r0 = r3
            X.0cao r0 = (X.C1021990cao) r0
            X.0cZJ r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L10
            if (r3 != 0) goto L35
        L27:
            java.util.Queue<X.0cao> r4 = r5.LJI
            X.0cao r3 = new X.0cao
            X.0cb3 r0 = r7.LIZIZ
            r3.<init>(r6, r0, r1)
            java.util.ArrayDeque r4 = (java.util.ArrayDeque) r4
            r4.add(r3)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIILIIL(X.0cZJ, X.0cau):void");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cal] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0cak] */
    public MsgReachHandler(String tabId, C1021920cah abilityManager) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(abilityManager, "abilityManager");
        this.LIZ = tabId;
        this.LIZIZ = abilityManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 405));
        this.LIZLLL = MutexKt.Mutex$default(false, 1, null);
        this.LJFF = new ArrayDeque();
        this.LJI = new ArrayDeque();
        this.LJII = new InterfaceC2210711BXm() { // from class: X.0cal
            @Override // X.InterfaceC2210711BXm
            public final void LIZ(Integer num, String tabId2, int i, String componentId, String type, int i2) {
                String str;
                ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus;
                C1021060cZJ c1021060cZJLIZ;
                Intrinsics.checkNotNullParameter(tabId2, "tabId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!Intrinsics.areEqual(tabId2, this.LIZ.LIZ)) {
                    return;
                }
                C1021970cam c1021970cam = this.LIZ.LJ;
                if (c1021970cam != null && (c1021060cZJLIZ = c1021970cam.LIZ()) != null) {
                    str = c1021060cZJLIZ.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(componentId, str) && i == 2) {
                    if (num == null || num.intValue() != 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onStateChange, hide componentId=");
                        sb.append(componentId);
                        ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
                        C1021970cam c1021970cam2 = this.LIZ.LJ;
                        if (c1021970cam2 != null && (conflatedEventBus = c1021970cam2.LIZJ) != null) {
                            conflatedEventBus.LIZ(MsgReachHandler.MsgReachNextSignal.BadgeDismiss);
                        }
                    }
                }
            }
        };
        this.LJIIIIZZ = new InterfaceC1352940lCb() { // from class: X.0cak
            @Override // X.InterfaceC1352940lCb
            public final void LIZ(boolean z) {
                if (z) {
                    while (!((ArrayDeque) this.LIZ.LJI).isEmpty()) {
                        C1021990cao c1021990cao = (C1021990cao) ((ArrayDeque) this.LIZ.LJI).poll();
                        if (c1021990cao != null) {
                            C1021060cZJ c1021060cZJ = c1021990cao.LIZ;
                            String componentId = c1021060cZJ.LIZ;
                            String source = c1021060cZJ.LJI.LIZ();
                            String blockDesc = c1021990cao.LIZIZ.toString();
                            String str = c1021990cao.LIZIZ.LIZJ;
                            float fCurrentTimeMillis = System.currentTimeMillis() - c1021990cao.LIZJ;
                            Intrinsics.checkNotNullParameter(componentId, "componentId");
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(blockDesc, "blockDesc");
                            if (MsgReachTrackBlackList.LIZ("message_reach_delay_show_duration")) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("component_id", componentId);
                                eventMapBuilderNewBuilder.appendParam("source", source);
                                eventMapBuilderNewBuilder.appendParam("block_desc", blockDesc);
                                eventMapBuilderNewBuilder.appendParam("block_detail_info", str);
                                eventMapBuilderNewBuilder.appendParam("delay_duration", Float.valueOf(fCurrentTimeMillis));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_delay_show_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobComponentDelayShowDuration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;F)V", "0");
                            }
                        }
                    }
                }
            }
        };
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 404));
    }

    public final Integer LJIIIZ(C1021060cZJ c1021060cZJ, boolean z) {
        Integer numValueOf;
        if (!z) {
            return c1021060cZJ.LJFF.LJIIZILJ();
        }
        if (!C1021550ca6.LIZ(c1021060cZJ)) {
            return c1021060cZJ.LJFF.LJIIZILJ();
        }
        C1021920cah c1021920cah = this.LIZIZ;
        String tabId = this.LIZ;
        c1021920cah.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
        if (iHomeTabAbilityCommonLIZ != null && (numValueOf = Integer.valueOf(iHomeTabAbilityCommonLIZ.getBadgeStyle(tabId))) != null) {
            if (numValueOf.intValue() == 2) {
                return 103;
            }
            if (numValueOf.intValue() == 3) {
                return 102;
            }
            if (numValueOf.intValue() == 1) {
                return 101;
            }
        }
        return c1021060cZJ.LJFF.LJIIZILJ();
    }

    public final void LJIIJ(C1021060cZJ c1021060cZJ, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBadgeDowngrade, tabId=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(c1021060cZJ.LIZ);
        sb.append(", reason=");
        sb.append(i);
        ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
        List<InterfaceC1021410cZs> listLJI = LJI();
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (it.hasNext()) {
                ((InterfaceC1021410cZs) it.next()).LJIJ(c1021060cZJ, i);
            }
        }
        c1021060cZJ.LJFF.LJIL(101);
        Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
        C1021570ca8.LIZ().LIZLLL(this.LIZ, c1021060cZJ);
    }

    public final void LJIIJJI(C1021060cZJ c1021060cZJ, DismissReason dismissReason) {
        Long lValueOf;
        C1021390cZq c1021390cZqLJIIIIZZ = LJIIIIZZ(c1021060cZJ);
        if (c1021390cZqLJIIIIZZ != null && (lValueOf = Long.valueOf(System.currentTimeMillis())) != null) {
            lValueOf.longValue();
            c1021390cZqLJIIIIZZ.LIZIZ.put("timestamp_last_component_dismiss", lValueOf);
        }
        List<InterfaceC1021410cZs> listLJI = LJI();
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (it.hasNext()) {
                ((InterfaceC1021410cZs) it.next()).LJIILLIIL(c1021060cZJ, dismissReason);
            }
        }
        Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
        C1021570ca8.LIZ().LIZLLL(this.LIZ, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$enterTab$1
            if (r0 == 0) goto Lc1
            r7 = r13
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$enterTab$1 r7 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$enterTab$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc1
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r10 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 91
            java.lang.String r4 = "MsgReachHandler"
            r9 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L7f
            if (r0 == r2) goto L71
            if (r0 != r9) goto Lcb
            int r12 = r7.I$0
            java.lang.Object r8 = r7.L$1
            X.0cam r8 = (X.C1021970cam) r8
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r2 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler) r2
            kotlin.ResultKt.throwOnFailure(r10)
        L34:
            if (r8 == 0) goto L3a
            X.0cZJ r3 = r8.LIZ()
        L3a:
            if (r3 == 0) goto Lc8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r12)
            java.lang.String r0 = "]enter tab with "
            r1.append(r0)
            java.lang.String r0 = r3.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.w(r4, r0)
            java.util.List r0 = r2.LJI()
            if (r0 == 0) goto Lc8
            java.util.Iterator r1 = r0.iterator()
        L61:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r1.next()
            X.0cZs r0 = (X.InterfaceC1021410cZs) r0
            r0.LJIILIIL(r3)
            goto L61
        L71:
            int r12 = r7.I$0
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r2 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto Laa
        L7f:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r12)
            java.lang.String r0 = "]enter tab"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.w(r4, r0)
            kotlinx.coroutines.sync.Mutex r1 = r11.LIZLLL
            r7.L$0 = r11
            r7.L$1 = r1
            r7.I$0 = r12
            r7.label = r2
            java.lang.Object r0 = r1.lock(r3, r7)
            if (r0 != r6) goto La9
            return r6
        La9:
            r2 = r11
        Laa:
            X.0cam r8 = r2.LJ     // Catch: java.lang.Throwable -> Ld3
            r1.unlock(r3)
            r7.L$0 = r2
            r7.L$1 = r8
            r7.I$0 = r12
            r7.label = r9
            r1 = 7
            java.lang.String r0 = "enter tab"
            java.lang.Object r0 = r2.LJIILL(r12, r1, r0, r7)
            if (r0 != r6) goto L34
            return r6
        Lc1:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$enterTab$1 r7 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$enterTab$1
            r7.<init>(r11, r13)
            goto L12
        Lc8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld3:
            r0 = move-exception
            r1.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIL(C1021060cZJ c1021060cZJ, AbstractC1022050cau abstractC1022050cau) {
        C967120bAJ c967120bAJ;
        boolean z;
        Integer numValueOf;
        MsgReachGlobalContext msgReachGlobalContextLIZ;
        C967120bAJ c967120bAJ2;
        long jLIZIZ;
        MsgReachGlobalContext msgReachGlobalContextLIZ2;
        C967120bAJ c967120bAJ3;
        MsgReachGlobalContext msgReachGlobalContextLIZ3;
        StringBuilder sb = StringBuilderCache.get();
        String str = null;
        String str2 = null;
        C1013470cN4 c1013470cN4 = null;
        if (c1021060cZJ != null && (msgReachGlobalContextLIZ3 = C1007780cDt.LIZ(c1021060cZJ)) != null) {
            c967120bAJ = msgReachGlobalContextLIZ3.LJFF;
        } else {
            c967120bAJ = null;
        }
        sb.append(c967120bAJ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        Lazy lazy = MsgReachDelayRequestBubbleConfig.LIZ;
        if (!MsgReachDelayRequestBubbleConfig.LIZ(this.LIZ)) {
            return;
        }
        if (c1021060cZJ != null && (msgReachGlobalContextLIZ2 = C1007780cDt.LIZ(c1021060cZJ)) != null && (c967120bAJ3 = msgReachGlobalContextLIZ2.LJFF) != null && c967120bAJ3.LIZIZ() == DelayRequestType.FROM_SERVER.getType()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryDelaySend client BubbleRequest failed. ");
            if (c1021060cZJ != null) {
                str2 = c1021060cZJ.LIZ;
            }
            sb2.append(str2);
            sb2.append(" for tab ");
            sb2.append(this.LIZ);
            sb2.append(". server delayed");
            ALog.i("MsgReachHandler", StringBuilderCache.release(sb2));
            return;
        }
        if (c1021060cZJ != null && (msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ)) != null && (c967120bAJ2 = msgReachGlobalContextLIZ.LJFF) != null) {
            numValueOf = Integer.valueOf(c967120bAJ2.LIZ());
            if (numValueOf != null && numValueOf.intValue() > 0) {
                MsgReachGlobalContext msgReachGlobalContextLIZ4 = C1007780cDt.LIZ(c1021060cZJ);
                if (msgReachGlobalContextLIZ4 != null) {
                    c1013470cN4 = msgReachGlobalContextLIZ4.LIZIZ;
                }
                AbstractC1022140cb3 abstractC1022140cb3 = abstractC1022050cau.LIZJ;
                if (abstractC1022140cb3 == null) {
                    abstractC1022140cb3 = abstractC1022050cau.LIZIZ;
                }
                if ((abstractC1022140cb3 instanceof C1022120cb1) || (abstractC1022140cb3 instanceof C1FKK) || (abstractC1022140cb3 instanceof C1FBT)) {
                    DelayRequestBubbleManager delayRequestBubbleManager = DelayRequestBubbleManager.LIZ;
                    AbstractC1021500ca1 abstractC1021500ca1 = c1021060cZJ.LJI;
                    C1021390cZq c1021390cZqLJIIIIZZ = LJIIIIZZ(c1021060cZJ);
                    if (c1021390cZqLJIIIIZZ != null) {
                        jLIZIZ = c1021390cZqLJIIIIZZ.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    delayRequestBubbleManager.LIZ(abstractC1021500ca1, jLIZIZ, this.LIZ, numValueOf.intValue(), c1013470cN4, DelayRequestType.FROM_CLIENT);
                    return;
                }
                return;
            }
        } else {
            numValueOf = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryDelaySendBubbleRequest failed. ");
        if (c1021060cZJ != null) {
            str = c1021060cZJ.LIZ;
        }
        sb3.append(str);
        sb3.append(" for tab ");
        sb3.append(this.LIZ);
        sb3.append(". delayTime:");
        sb3.append(numValueOf);
        ALog.i("MsgReachHandler", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(int r12, int r13, java.lang.String r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIILL(int, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(X.C1021060cZJ r22, int r23, long r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIILLIIL(X.0cZJ, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJ(X.C1021060cZJ r23, int r24, kotlin.jvm.functions.Function2<? super X.C1021060cZJ, ? super com.ss.android.ugc.aweme.homepage.touch.DismissReason, kotlin.Unit> r25, kotlin.coroutines.Continuation<? super java.lang.Integer> r26) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIJ(X.0cZJ, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJI(X.C1021970cam r25, final int r26, final kotlin.jvm.functions.Function2<? super X.C1021060cZJ, ? super com.ss.android.ugc.aweme.homepage.touch.DismissReason, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super X.AbstractC1022050cau> r28) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIJI(X.0cam, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(X.C1021060cZJ r13, int r14, com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus<com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.MsgReachNextSignal> r15, com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.MsgReachNextSignal r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.Throwable {
        /*
            r12 = this;
            r3 = r17
            r7 = r13
            r8 = r16
            r10 = r15
            r9 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$1
            if (r0 == 0) goto L2f
            r4 = r3
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$1 r4 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2f
            int r2 = r2 - r1
            r4.label = r2
        L19:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r0 = 1
            r11 = 0
            if (r1 == 0) goto L57
            if (r1 == r0) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r1 = r4.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            goto L92
        L2f:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$1 r4 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$1
            r4.<init>(r12, r3)
            goto L19
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3d:
            int r9 = r4.I$0
            java.lang.Object r1 = r4.L$4
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r8 = r4.L$3
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$MsgReachNextSignal r8 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.MsgReachNextSignal) r8
            java.lang.Object r10 = r4.L$2
            com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus r10 = (com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus) r10
            java.lang.Object r7 = r4.L$1
            X.0cZJ r7 = (X.C1021060cZJ) r7
            java.lang.Object r6 = r4.L$0
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r6 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L72
        L57:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.Mutex r1 = r12.LIZLLL
            r4.L$0 = r12
            r4.L$1 = r7
            r4.L$2 = r10
            r4.L$3 = r8
            r4.L$4 = r1
            r4.I$0 = r9
            r4.label = r0
            java.lang.Object r0 = r1.lock(r11, r4)
            if (r0 != r3) goto L71
            return r3
        L71:
            r6 = r12
        L72:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()     // Catch: java.lang.Throwable -> L9d
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$2$1 r5 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNotice$2$1     // Catch: java.lang.Throwable -> L9d
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L9d
            r4.L$0 = r1     // Catch: java.lang.Throwable -> L9d
            r4.L$1 = r11     // Catch: java.lang.Throwable -> L9d
            r4.L$2 = r11     // Catch: java.lang.Throwable -> L9d
            r4.L$3 = r11     // Catch: java.lang.Throwable -> L9d
            r4.L$4 = r11     // Catch: java.lang.Throwable -> L9d
            r4.label = r2     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)     // Catch: java.lang.Throwable -> L9d
            if (r0 != r3) goto L95
            return r3
        L92:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L9b
        L95:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9b
            r1.unlock(r11)
            return r0
        L9b:
            r0 = move-exception
            goto L9e
        L9d:
            r0 = move-exception
        L9e:
            r1.unlock(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler.LJIJJ(X.0cZJ, int, com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus, com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$MsgReachNextSignal, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
