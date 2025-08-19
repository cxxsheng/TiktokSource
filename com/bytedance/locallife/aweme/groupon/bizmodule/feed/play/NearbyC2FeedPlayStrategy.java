package com.bytedance.locallife.aweme.groupon.bizmodule.feed.play;

import X.C982310bYo;
import X.C990500bm1;
import X.C990530bm4;
import X.InterfaceC972570bJ6;
import X.InterfaceC988160biF;
import X.InterfaceC990540bm5;
import X.InterfaceC997150bwk;
import android.util.Range;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.struct.HalfShowedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS93S0110000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class NearbyC2FeedPlayStrategy implements InterfaceC988160biF, INearbyC2PlayStateListener, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final List<InterfaceC972570bJ6> a;
    public final NearbyC2DialogHelper b;
    public final Queue<C990500bm1> c;
    public final Set<C990500bm1> d;
    public CoroutineScope e;
    public InterfaceC990540bm5 f;
    public int g;
    public boolean h;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public final void LJIIIIZZ() {
        this.f = null;
        LJI(AFLambdaS381S0000000_23.get$arr$(50));
    }

    public final C982310bYo LJFF() {
        Object next;
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C982310bYo) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C982310bYo)) {
            return null;
        }
        return (C982310bYo) next;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CoroutineScope coroutineScope = this.e;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.e = null;
        InterfaceC990540bm5 interfaceC990540bm5 = this.f;
        if (interfaceC990540bm5 != null) {
            interfaceC990540bm5.stop();
        }
        this.f = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new NearbyC2FeedPlayStrategy$onResume$1$1(this, null), 3, null);
        this.e = coroutineScopeMainScope;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener
    public final void LIZLLL(InterfaceC997150bwk player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.f = null;
        C990500bm1 c990500bm1 = new C990500bm1(player, null, 0, false, 30);
        ((PriorityQueue) this.c).remove(c990500bm1);
        ((HashSet) this.d).add(c990500bm1);
        LJII(false);
        this.g = 0;
    }

    public final void LJ(String uniqueId) {
        Object next;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.h = false;
        Iterator it = ((PriorityQueue) this.c).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C990500bm1) next).b, uniqueId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C990500bm1 c990500bm1 = (C990500bm1) next;
        if (c990500bm1 != null) {
            InterfaceC990540bm5 interfaceC990540bm5 = this.f;
            if (interfaceC990540bm5 != null) {
                interfaceC990540bm5.stop();
            }
            this.f = null;
            ((PriorityQueue) this.c).remove(c990500bm1);
            ((PriorityQueue) this.c).offer(new C990500bm1(c990500bm1.a, c990500bm1.b, c990500bm1.c, true, 16));
            LJI(new ALambdaS907S0100000_23(this, 51));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, X.0bm1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void LJI(Function1<? super InterfaceC990540bm5, Unit> function1) {
        ?? r4;
        String str;
        InterfaceC990540bm5 interfaceC990540bm5;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        while (true) {
            C990500bm1 c990500bm1 = (C990500bm1) ((PriorityQueue) this.c).peek();
            String uniqueId = null;
            if (c990500bm1 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("peek ; uniqueId : ");
                sb.append(c990500bm1.b);
                sb.append(" ; playUniqueId : ");
                sb.append(c990500bm1.a.getUniqueId());
                CrashlyticsWrapper.log("NearbyC2 ; NearbyC2FeedPlayStrategy ;", StringBuilderCache.release(sb));
                r4 = c990500bm1;
            } else {
                r4 = 0;
            }
            objectRef.element = r4;
            if (r4 != 0) {
                str = r4.b;
                InterfaceC990540bm5 interfaceC990540bm52 = r4.a;
                if (interfaceC990540bm52 != null) {
                    uniqueId = interfaceC990540bm52.getUniqueId();
                }
            } else {
                str = null;
            }
            boolean z = !Intrinsics.areEqual(str, uniqueId);
            boolean zContains = CollectionsKt___CollectionsKt.contains(this.d, objectRef.element);
            if (!z && !zContains) {
                break;
            } else {
                this.c.remove();
            }
        }
        C990500bm1 c990500bm12 = (C990500bm1) objectRef.element;
        if (c990500bm12 != null && (interfaceC990540bm5 = c990500bm12.a) != null) {
            function1.invoke(interfaceC990540bm5);
        }
    }

    public final void LJII(boolean z) {
        boolean z2;
        NearbyHalfDialogManager nearbyHalfDialogManager;
        NearbyHalfDialogManager nearbyHalfDialogManager2;
        NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL;
        NearbyHalfScreenStruct halfScreen;
        HalfShowedAction halfShowedAction;
        Integer stayFeedPlay;
        List<InterfaceC972570bJ6> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC972570bJ6) it.next()).LIZIZ()) {
                    return;
                }
            }
        }
        InterfaceC990540bm5 interfaceC990540bm5 = this.f;
        if (interfaceC990540bm5 != null) {
            if (((PriorityQueue) this.c).contains(new C990500bm1(interfaceC990540bm5, null, 0, false, 30)) && interfaceC990540bm5.isPlaying()) {
                return;
            }
        }
        NearbyC2DialogHelper nearbyC2DialogHelper = this.b;
        if (nearbyC2DialogHelper != null && (nearbyHalfDialogManager2 = nearbyC2DialogHelper.LIZIZ) != null && (nearbyBottomDialogStructLIZLLL = nearbyHalfDialogManager2.LIZLLL()) != null && (halfScreen = nearbyBottomDialogStructLIZLLL.getHalfScreen()) != null && (halfShowedAction = halfScreen.getHalfShowedAction()) != null && (stayFeedPlay = halfShowedAction.getStayFeedPlay()) != null && stayFeedPlay.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        NearbyC2DialogHelper nearbyC2DialogHelper2 = this.b;
        if (nearbyC2DialogHelper2 != null && (nearbyHalfDialogManager = nearbyC2DialogHelper2.LIZIZ) != null && nearbyHalfDialogManager.LJFF() && !z2) {
            return;
        }
        InterfaceC990540bm5 interfaceC990540bm52 = this.f;
        if (interfaceC990540bm52 != null) {
            interfaceC990540bm52.stop();
        }
        this.f = null;
        LJI(new ALambdaS93S0110000_23(this, z, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyC2FeedPlayStrategy(List<? extends InterfaceC972570bJ6> playControllers, NearbyC2DialogHelper nearbyC2DialogHelper) {
        Intrinsics.checkNotNullParameter(playControllers, "playControllers");
        this.a = playControllers;
        this.b = nearbyC2DialogHelper;
        this.c = new PriorityQueue();
        this.d = new HashSet();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener
    public final void LIZIZ(InterfaceC997150bwk player, INearbyC2PlayStateListener.FailedReason reason) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f = null;
        if (C990530bm4.LIZ[reason.ordinal()] == 1) {
            CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
            BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new NearbyC2FeedPlayStrategy$onFailed$1$1(this, null), 3, null);
            this.e = coroutineScopeMainScope;
        } else {
            ((PriorityQueue) this.c).remove(new C990500bm1(player, null, 0, false, 30));
            LJII(false);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener
    public final void LIZ(InterfaceC990540bm5 player, Range<Float> range) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(range, "range");
        C990500bm1 c990500bm1 = new C990500bm1(player, null, 0, false, 30);
        ((PriorityQueue) this.c).remove(c990500bm1);
        float fFloatValue = ((Number) range.getUpper()).floatValue();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        if (fFloatValue - ((Number) lower).floatValue() <= 0.0f) {
            ((HashSet) this.d).remove(c990500bm1);
        }
    }

    @Override // X.InterfaceC988160biF
    public final void LIZJ(InterfaceC990540bm5 player, Range<Float> range) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.contains(player.LJIJJLI(range)) && player.LJ() != -1) {
            C990500bm1 c990500bm1 = new C990500bm1(player, null, 0, false, 30);
            if (!((PriorityQueue) this.c).contains(c990500bm1) && player.LJIIL()) {
                if (((PriorityQueue) this.c).peek() != null && ((C990500bm1) ((PriorityQueue) this.c).peek()).a.priority() < c990500bm1.a.priority() && ((C990500bm1) ((PriorityQueue) this.c).peek()).c == c990500bm1.c + 1 && !c990500bm1.d && c990500bm1.a.priority() == 1000) {
                    return;
                }
                if (((PriorityQueue) this.c).peek() != null && ((C990500bm1) ((PriorityQueue) this.c).peek()).a.priority() > c990500bm1.a.priority() && ((C990500bm1) ((PriorityQueue) this.c).peek()).c + 1 == c990500bm1.c && !((C990500bm1) ((PriorityQueue) this.c).peek()).d && ((C990500bm1) ((PriorityQueue) this.c).peek()).a.priority() == 1000) {
                    this.c.remove();
                }
                ((PriorityQueue) this.c).offer(c990500bm1);
                return;
            }
            return;
        }
        LIZ(player, range);
    }
}
