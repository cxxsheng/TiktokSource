package com.ss.android.ugc.aweme.commercialize.feed;

import X.C966050b8a;
import X.InterfaceC1681770tky;
import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdIdentifyOffsetMaxOpt;
import com.ss.android.ugc.aweme.commercialize.utils.FeedSlideSource;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS122S0201000_33;
import kotlin.jvm.internal.ALambdaS168S0110000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdIdentifyHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedAdIdentifyHelper$MAX_OFFSET$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.FeedAdIdentifyHelper$MAX_OFFSET$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(((Number) FeedAdIdentifyOffsetMaxOpt.LIZ.getValue()).intValue());
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(103));

    public static IFeedAdPageObserverService LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFeedAdPageObserverService) value;
    }

    public static void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TRY] ");
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Fragment fragment) {
        Object objCreateFailure;
        boolean z;
        InterfaceC1681770tky interfaceC1681770tky;
        IFeedViewHolder viewHolder;
        VideoItemParams videoItemParams;
        try {
            if ((fragment instanceof InterfaceC1681770tky) && (interfaceC1681770tky = (InterfaceC1681770tky) fragment) != null && (viewHolder = interfaceC1681770tky.getViewHolder()) != null && (videoItemParams = viewHolder.getVideoItemParams()) != null) {
                int pageType = videoItemParams.getPageType();
                FeedSlideSource.LIZ.getClass();
                if (((Boolean) FeedSlideSource.LJ.getValue()).booleanValue()) {
                    Map<Integer, C966050b8a> map = FeedSlideSource.LJFF;
                    Integer numValueOf = Integer.valueOf(pageType);
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                    Object obj = linkedHashMap.get(numValueOf);
                    if (obj == null) {
                        obj = FeedSlideSource.LIZIZ;
                        linkedHashMap.put(numValueOf, obj);
                    }
                    C966050b8a c966050b8a = (C966050b8a) obj;
                    if (c966050b8a.LIZJ > c966050b8a.LIZIZ) {
                        z = true;
                    }
                    z = false;
                } else {
                    if (FeedSlideSource.LIZLLL > FeedSlideSource.LIZJ) {
                        z = true;
                    }
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                z = true;
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.fee369", "for6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    @JvmStatic
    public static final void LJ(int i, Fragment fragment) {
        boolean zLIZ = LIZ(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoRenderReady for on position ");
        sb.append(i);
        sb.append(", forward = ");
        sb.append(zLIZ);
        LIZJ(StringBuilderCache.release(sb));
        LIZLLL(fragment, i, new ALambdaS168S0110000_33(fragment, zLIZ, 0));
    }

    @JvmStatic
    public static final void LJFF(int i, Fragment fragment) {
        boolean zLIZ = LIZ(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderBind on position ");
        sb.append(i);
        sb.append(", forward = ");
        sb.append(zLIZ);
        LIZJ(StringBuilderCache.release(sb));
        LIZLLL(fragment, i, new ALambdaS168S0110000_33(fragment, zLIZ, 1));
    }

    @JvmStatic
    public static final void LJI(int i, Fragment fragment) {
        boolean zLIZ = LIZ(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected on position ");
        sb.append(i);
        sb.append(", forward = ");
        sb.append(zLIZ);
        LIZJ(StringBuilderCache.release(sb));
        LIZLLL(fragment, i, new ALambdaS168S0110000_33(fragment, zLIZ, 2));
    }

    @JvmStatic
    public static final void LJII(int i, Fragment fragment) {
        boolean zLIZ = LIZ(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewPagerIdle for on position ");
        sb.append(i);
        sb.append(", forward = ");
        sb.append(zLIZ);
        LIZJ(StringBuilderCache.release(sb));
        LIZLLL(fragment, i, new ALambdaS168S0110000_33(fragment, zLIZ, 3));
    }

    public static void LIZLLL(Fragment fragment, int i, Function2 function2) {
        final ALambdaS122S0201000_33 aLambdaS122S0201000_33 = new ALambdaS122S0201000_33(fragment, (Fragment) i, (int) function2, (Function2<? super Aweme, ? super Integer, Unit>) 0);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.commercialize.feed.FeedAdIdentifyHelper$callInBackground$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BACKGROUND;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    aLambdaS122S0201000_33.invoke();
                }
            });
            transaction.commit();
            return;
        }
        aLambdaS122S0201000_33.invoke();
    }
}
