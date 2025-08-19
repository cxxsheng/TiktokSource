package com.ss.android.ugc.aweme.tools.draft.repository.task;

import X.C0GUS;
import X.C1883160yzn;
import X.C2317371Fga;
import X.C423290Gc0;
import X.C426470Gh8;
import X.C426490GhA;
import X.C426560GhH;
import X.C429080GlL;
import X.C429090GlM;
import X.C429110GlO;
import X.C429140GlR;
import X.InterfaceC426510GhC;
import X.InterfaceC429150GlS;
import X.InterfaceC679930Qey;
import Y.ACListenerS22S0200000_9;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftLoadFailException;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.HandlerCenter;
import com.ss.android.ugc.aweme.tools.draft.repository.task.RestoreDraftTask;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.settings.DeleteAndReeditToEditShowLoading;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS2S0220000_9;
import kotlin.jvm.internal.ALambdaS330S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class RestoreDraftTask {
    public C429110GlO LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(671));
    public Job LIZJ;

    public final C426560GhH LIZJ() {
        return (C426560GhH) this.LIZIZ.getValue();
    }

    public final void LIZLLL() {
        List<C426470Gh8<InterfaceC426510GhC>> list;
        C429110GlO c429110GlO = this.LIZ;
        if (c429110GlO != null && (list = c429110GlO.LJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC426510GhC) ((C426470Gh8) it.next()).LIZ).LIZJ();
            }
        }
    }

    public final Single<C429090GlM> LIZ(Single<C429090GlM> single, C429110GlO c429110GlO) {
        Single<C429090GlM> singleDoOnSuccess = single.doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, c429110GlO, BalanceExecutionNormalLow.ID), 86));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    public static void LIZIZ(C429110GlO c429110GlO, C429090GlM c429090GlM) {
        if (!c429110GlO.LJFF.get()) {
            if (c429090GlM.LIZ != 0 && !c429090GlM.LIZLLL) {
                throw new DraftLoadFailException(c429090GlM);
            }
            return;
        }
        throw new DraftLoadFailException(C423290Gc0.LIZIZ(-500, false));
    }

    public final Single<Boolean> LJFF(final AwemeDraft draft, final VideoPublishEditModel model, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        final C429080GlL c429080GlL = new C429080GlL(model, DraftPathService.Companion.LIZIZ(model), new WeakReference(context), draft);
        LIZJ().LIZJ("restoreFilesOnEditPage start");
        C2317371Fga.LJJIII.LJJIIZ();
        if (DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(z)) && ((ArrayList) HandlerCenter.LIZJ(draft, model)).isEmpty()) {
            LIZJ().LIZ("restoreFilesOnEditPage end with enableDraftToEditOpti");
            Single<Boolean> singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        Single<Boolean> map = Single.fromCallable(new Callable() { // from class: X.0GlK
            @Override // java.util.concurrent.Callable
            public final Object call() throws DraftLoadFailException {
                String string;
                int i;
                List listLIZJ = HandlerCenter.LIZJ(draft, model);
                DraftRepositoryUtilsKt.LIZ(listLIZJ, c429080GlL);
                C429090GlM c429090GlM = C429090GlM.LJI;
                C429080GlL c429080GlL2 = c429080GlL;
                RestoreDraftTask restoreDraftTask = this;
                Iterator it = ((ArrayList) listLIZJ).iterator();
                while (it.hasNext()) {
                    C426470Gh8 c426470Gh8 = (C426470Gh8) it.next();
                    try {
                        ((InterfaceC429060GlJ) c426470Gh8.LIZ).LIZIZ(c429080GlL2);
                        C429090GlM c429090GlM2 = C429090GlM.LJI;
                        if (-1 > c429090GlM.LIZJ) {
                            c429090GlM = c429090GlM2;
                        }
                        C426560GhH c426560GhHLIZJ = restoreDraftTask.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c426470Gh8.LIZIZ);
                        sb.append(" restored success");
                        c426560GhHLIZJ.LIZJ(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[RestoreDraftTask] ");
                        sb2.append(c426470Gh8.LIZIZ);
                        sb2.append(" restored");
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.ta.RestoreDraftTask$restoreFilesOnEditPage$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        C426560GhH c426560GhHLIZJ2 = restoreDraftTask.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("handler ");
                        sb3.append(c426470Gh8.LIZIZ);
                        sb3.append(" restored error ");
                        sb3.append(th.getMessage());
                        c426560GhHLIZJ2.LIZIZ(StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[RestoreDraftTask] restored error ");
                        sb4.append(th.getMessage());
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                        Context context2 = c429080GlL2.LIZJ.get();
                        if (context2 != null) {
                            C427300GiT c427300GiT = DraftCopyException.Companion;
                            String message = th.getMessage();
                            c427300GiT.getClass();
                            if (C427300GiT.LIZIZ(message)) {
                                i = R.string.__res_0x7f112680;
                            } else {
                                i = R.string.__res_0x7f112cb7;
                            }
                            string = context2.getString(i);
                        } else {
                            string = null;
                        }
                        return new C429090GlM(-600, string, th.getMessage(), false, 5, null, 16);
                    }
                }
                return c429090GlM;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnEvent(new C429140GlR(new ALambdaS585S0200000_9(c429080GlL, this, 17))).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(455), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final C429090GlM LJI(C429110GlO c429110GlO, C426470Gh8<InterfaceC426510GhC> c426470Gh8, int i, Function0<C429090GlM> function0) {
        C429090GlM c429090GlMInvoke;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            c429090GlMInvoke = function0.invoke();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str = "";
                    } else {
                        str = "check2";
                    }
                } else {
                    str = "download";
                }
            } else {
                str = "check";
            }
            C426560GhH c426560GhHLIZJ = LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handler ");
            sb.append(c426470Gh8.LIZIZ);
            sb.append(' ');
            sb.append(str);
            sb.append(" result: ");
            sb.append(c429090GlMInvoke.LIZ);
            sb.append(" | ");
            sb.append(c429090GlMInvoke.LIZIZ);
            sb.append(", cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c426560GhHLIZJ.LIZJ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[RestoreDraftTask] ");
            sb2.append(c426470Gh8.LIZIZ);
            sb2.append(' ');
            sb2.append(str);
            sb2.append(" result: ");
            sb2.append(c429090GlMInvoke.LIZ);
            sb2.append(" | ");
            sb2.append(c429090GlMInvoke.LIZIZ);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            try {
                C429110GlO.LIZIZ(c429110GlO, c426470Gh8, c429090GlMInvoke.LIZ, System.currentTimeMillis() - jCurrentTimeMillis, i, null, c429090GlMInvoke.LJFF, c429090GlMInvoke.LJ, 16);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            c429110GlO.LIZ(c426470Gh8, c429090GlMInvoke);
            return c429090GlMInvoke;
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.ta.res65", "ruandmo", "java/lang/Throwable", ProfileManager.VERSION);
            C426560GhH c426560GhHLIZJ2 = LIZJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handler ");
            sb3.append(c426470Gh8.LIZIZ);
            sb3.append(" crash happened, stage = ");
            sb3.append(i);
            sb3.append(" , cost: ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c426560GhHLIZJ2.LIZIZ(StringBuilderCache.release(sb3));
            LIZJ().LIZIZ(th.getMessage());
            C429110GlO.LIZIZ(c429110GlO, c426470Gh8, -1000, System.currentTimeMillis() - jCurrentTimeMillis, i, th.getMessage(), null, null, 96);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [T, X.0Qey] */
    public final Completable LJ(DraftLoadFrom draftLoadFrom, AwemeDraft draft, boolean z, Context context, long j, InterfaceC429150GlS interfaceC429150GlS, boolean z2) {
        long jLongValue;
        Context context2;
        Intrinsics.checkNotNullParameter(draftLoadFrom, "draftLoadFrom");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference weakReference = new WeakReference(context);
        C426490GhA c426490GhA = new C426490GhA(draft, DraftPathService.Companion.LIZ(draft), weakReference, j, new HashMap());
        int editDraftFrom = draftLoadFrom.getEditDraftFrom();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RestoreDraftTask]: from = ");
        sb.append(editDraftFrom);
        sb.append(" start restore: creation id = ");
        sb.append(draft.LJJIII());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        C426560GhH c426560GhHLIZJ = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start restore: creation id = ");
        sb2.append(draft.LJJIII());
        c426560GhHLIZJ.LIZJ(StringBuilderCache.release(sb2));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (editDraftFrom != 6 && ((editDraftFrom != 9 || ((Number) DeleteAndReeditToEditShowLoading.LIZ.getValue()).longValue() < 99999) && (context2 = (Context) weakReference.get()) != null)) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZIZ = true;
            c1883160yzn.LJII = new ACListenerS22S0200000_9(atomicBoolean, arrayList2, 25);
            objectRef.element = CreativeStyleProgressFactory.LIZ(context2, 1010, creativeStyleProgressBuilder);
        }
        if (editDraftFrom == 9) {
            jLongValue = ((Number) DeleteAndReeditToEditShowLoading.LIZ.getValue()).longValue();
        } else if (C0GUS.LIZ(draft)) {
            jLongValue = 0;
        } else {
            jLongValue = 200;
        }
        if (jLongValue != 0) {
            this.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RestoreDraftTask$generateNewContext$2(jLongValue, objectRef, null), 3, null);
        } else {
            DraftMonitorLog.LIZIZ("[RestoreDraftTask]: start restore: show loading");
            InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) objectRef.element;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.show();
            }
        }
        if (interfaceC429150GlS != null) {
            Job job = this.LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            InterfaceC679930Qey interfaceC679930Qey2 = (InterfaceC679930Qey) objectRef.element;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.dismiss();
            }
        }
        this.LIZ = new C429110GlO(j, c426490GhA, draftLoadFrom, arrayList, arrayList2, atomicBoolean, new HashMap(), new ArrayList(), (InterfaceC679930Qey) objectRef.element, this.LIZJ, interfaceC429150GlS);
        C426560GhH c426560GhHLIZJ2 = LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("restore, startEditTime = ");
        sb3.append(j);
        c426560GhHLIZJ2.LIZJ(StringBuilderCache.release(sb3));
        C429110GlO c429110GlO = this.LIZ;
        Intrinsics.checkNotNull(c429110GlO);
        Single<C429090GlM> map = Single.just(C429090GlM.LJI).subscribeOn(Schedulers.io()).map(new AFunctionS443S0100000_9(new ALambdaS2S0220000_9(this, c429110GlO, z, z2, 0), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Single<R> map2 = LIZ(map, c429110GlO).map(new AFunctionS443S0100000_9(new ALambdaS482S0200000_9(c429110GlO, this, 162), 16));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        Completable completableIgnoreElement = LIZ(LIZ(map2, c429110GlO), c429110GlO).doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c429110GlO, 727), 86)).observeOn(AndroidSchedulers.mainThread()).doOnEvent(new C429140GlR(new ALambdaS330S0300000_9(this, c429110GlO, interfaceC429150GlS, 4))).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "ignoreElement(...)");
        return completableIgnoreElement;
    }
}
