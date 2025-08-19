package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1097260eYD;
import X.C1097270eYE;
import X.C1098780eaf;
import X.C1099180ebJ;
import X.C432830GrO;
import X.C433190Gry;
import X.C765500Tth;
import X.C776690USa;
import android.content.res.Resources;
import android.os.SystemClock;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper$waitForGamePlay$2", f = "CutSameGamePlayEffectHelper.kt", i = {0, 0, 0, 0}, l = {135}, m = "invokeSuspend", n = {"successAll", "errorMsg", "failCount", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes19.dex */
public final class CutSameGamePlayEffectHelper$waitForGamePlay$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C776690USa>, Object> {
    public final /* synthetic */ Function1<Integer, Unit> $onProgress;
    public final /* synthetic */ Function0<Unit> $onStart;
    public final /* synthetic */ ArrayList<MediaItem> $pickItemData;
    public final /* synthetic */ String $templateID;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ CutSameGamePlayEffectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CutSameGamePlayEffectHelper$waitForGamePlay$2(ArrayList<MediaItem> arrayList, Function0<Unit> function0, CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper, Function1<? super Integer, Unit> function1, String str, Continuation<? super CutSameGamePlayEffectHelper$waitForGamePlay$2> continuation) {
        super(2, continuation);
        this.$pickItemData = arrayList;
        this.$onStart = function0;
        this.this$0 = cutSameGamePlayEffectHelper;
        this.$onProgress = function1;
        this.$templateID = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CutSameGamePlayEffectHelper$waitForGamePlay$2 cutSameGamePlayEffectHelper$waitForGamePlay$2 = new CutSameGamePlayEffectHelper$waitForGamePlay$2(this.$pickItemData, this.$onStart, this.this$0, this.$onProgress, this.$templateID, continuation);
        cutSameGamePlayEffectHelper$waitForGamePlay$2.L$0 = obj;
        return cutSameGamePlayEffectHelper$waitForGamePlay$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C776690USa> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        long jUptimeMillis;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef;
        Ref.IntRef intRef;
        Iterator it;
        String string;
        String string2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jUptimeMillis = this.J$0;
                it = (Iterator) this.L$3;
                intRef = (Ref.IntRef) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList<MediaItem> arrayList = this.$pickItemData;
            ArrayList arrayList2 = new ArrayList();
            Iterator<MediaItem> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MediaItem next = it2.next();
                if (next.h.length() > 0) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                return new C776690USa(true, (String) null, MapsKt__MapsKt.emptyMap(), 6);
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                str = "";
                if (it3.hasNext()) {
                    MediaItem mediaItem = (MediaItem) it3.next();
                    boolean zLIZ = C1099180ebJ.LIZ(mediaItem.h);
                    if (zLIZ && (FileAdapterUtils.LJIJ(mediaItem.l, false) || FileAdapterUtils.LJIIZILJ(mediaItem.l, false))) {
                        break;
                    }
                    if (mediaItem.h.length() > 0 && !zLIZ && !FileAdapterUtils.LJIJ(mediaItem.l, false)) {
                        Resources resources = C765500Tth.LIZIZ().getResources();
                        if (resources != null && (string = resources.getString(R.string.__res_0x7f112217)) != null) {
                            str = string;
                        }
                        return new C776690USa(false, str, MapsKt__MapsKt.emptyMap(), 4);
                    }
                } else {
                    Function0<Unit> function0 = this.$onStart;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    jUptimeMillis = SystemClock.uptimeMillis();
                    ToolsLogUtil.d(C433190Gry.LIZIZ, "CutSameGamePlayEffectHe", "serverProcess start");
                    final CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper = this.this$0;
                    final Function1<Integer, Unit> function1 = this.$onProgress;
                    cutSameGamePlayEffectHelper.LIZJ = 0;
                    cutSameGamePlayEffectHelper.LIZLLL = 0;
                    PthreadTimer pthreadTimer = cutSameGamePlayEffectHelper.LIZIZ;
                    if (pthreadTimer != null) {
                        pthreadTimer.cancel();
                    }
                    cutSameGamePlayEffectHelper.LIZIZ = null;
                    PthreadTimer pthreadTimer2 = new PthreadTimer("CutSameGamePlayEffectHelper");
                    pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.0ebK
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper2 = cutSameGamePlayEffectHelper;
                                int i2 = cutSameGamePlayEffectHelper2.LIZJ + 1;
                                cutSameGamePlayEffectHelper2.LIZJ = i2;
                                if (i2 >= 100) {
                                    cutSameGamePlayEffectHelper2.LIZJ = 100;
                                    PthreadTimer pthreadTimer3 = cutSameGamePlayEffectHelper2.LIZIZ;
                                    if (pthreadTimer3 != null) {
                                        pthreadTimer3.cancel();
                                    }
                                    cutSameGamePlayEffectHelper2.LIZIZ = null;
                                }
                                function1.invoke(Integer.valueOf(cutSameGamePlayEffectHelper.LIZ()));
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }
                    }, 0L, 60L);
                    cutSameGamePlayEffectHelper.LIZIZ = pthreadTimer2;
                    booleanRef = new Ref.BooleanRef();
                    booleanRef.element = true;
                    objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    intRef = new Ref.IntRef();
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    ((LinkedHashMap) this.this$0.LJFF).clear();
                    C1097270eYE c1097270eYE = C1097260eYD.LIZ;
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    C1097270eYE c1097270eYE2 = C1097260eYD.LIZ;
                    C1097270eYE c1097270eYE3 = (C1097270eYE) settingsManager.getValueSafely("cutsame_gameplay_config", C1097270eYE.class, c1097270eYE2);
                    if (c1097270eYE3 != null) {
                        c1097270eYE2 = c1097270eYE3;
                    }
                    CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper2 = this.this$0;
                    String str2 = this.$templateID;
                    Function1<Integer, Unit> function12 = this.$onProgress;
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper3 = cutSameGamePlayEffectHelper2;
                        ArrayList arrayList3 = arrayList2;
                        str2 = str2;
                        ((ArrayList) cutSameGamePlayEffectHelper3.LJ).add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1((MediaItem) it4.next(), cutSameGamePlayEffectHelper3, c1097270eYE2, str2, floatRef, arrayList3, function12, objectRef, intRef, booleanRef, null), 3, null));
                        arrayList2 = arrayList3;
                        cutSameGamePlayEffectHelper2 = cutSameGamePlayEffectHelper3;
                    }
                    it = ((ArrayList) this.this$0.LJ).iterator();
                }
            }
            Resources resources2 = C765500Tth.LIZIZ().getResources();
            if (resources2 != null && (string2 = resources2.getString(R.string.__res_0x7f11221b)) != null) {
                str = string2;
            }
            return new C776690USa(false, str, MapsKt__MapsKt.emptyMap(), 4);
        }
        while (it.hasNext()) {
            Deferred deferred = (Deferred) it.next();
            this.L$0 = booleanRef;
            this.L$1 = objectRef;
            this.L$2 = intRef;
            this.L$3 = it;
            this.J$0 = jUptimeMillis;
            this.label = 1;
            if (deferred.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper4 = this.this$0;
        PthreadTimer pthreadTimer3 = cutSameGamePlayEffectHelper4.LIZIZ;
        if (pthreadTimer3 != null) {
            pthreadTimer3.cancel();
        }
        cutSameGamePlayEffectHelper4.LIZIZ = null;
        ((ArrayList) this.this$0.LJ).clear();
        ((LinkedHashMap) C1098780eaf.LIZ).clear();
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        ToolsLogUtil.d(C433190Gry.LIZIZ, "CutSameGamePlayEffectHe", "serverProcess end, cost = " + jUptimeMillis2 + "ms");
        TemplateMonitor.LIZ.LJFF(booleanRef.element, "cutsame_gameplay_time", jUptimeMillis2, C432830GrO.LIZ(), C432830GrO.LJFF, 0, (String) objectRef.element);
        return new C776690USa(booleanRef.element, (String) objectRef.element, intRef.element, this.this$0.LJFF);
    }
}
