package com.ss.android.ugc.aweme.feed.mensa.model;

import X.C1025120cfr;
import X.C1229530hzY;
import X.C1241470iIo;
import X.C1318760kJT;
import X.C19RT;
import X.C19SJ;
import X.C19TC;
import X.C19TY;
import X.InterfaceC21581719Rk;
import Y.AComparatorS802S0100000_19;
import android.os.SystemClock;
import android.text.Layout;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedLongDescPreComputeOpt;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedLongDescTextFutureThreadOpt;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaRenderMonitorOpt;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaObserverForwarder;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MensaContext {
    public static final C19TY Companion = new Object() { // from class: X.19TY
    };
    public ViewTreeObserver.OnGlobalLayoutListener curGlobalLayoutListener;
    public C1318760kJT dataCenter;
    public Layout descLayout;
    public final Lazy descRunnableRefs$delegate;
    public Float descViewWidth;
    public C19SJ eventDispatcher;
    public final List<InterfaceC21581719Rk> extendEvents;
    public Fragment feedItemFragment;
    public final Lazy feedItemFragmentVM$delegate;
    public final LinkedList<Runnable> interceptRenderTasks;
    public boolean isRenderingLegacy;
    public MensaParams mParams;
    public final Lazy maskLayerVM$delegate;
    public Runnable nextDescRunnable;
    public MensaObserverForwarder observerForwarder;
    public final QContext qContext;
    public AsyncQuery query;
    public int renderCounter;
    public C19TC renderRecorder;
    public final MensaTransformEngine transformEngine;

    public final ViewTreeObserver.OnGlobalLayoutListener getCurGlobalLayoutListener() {
        return this.curGlobalLayoutListener;
    }

    public final C1318760kJT getDataCenter() {
        return this.dataCenter;
    }

    public final Layout getDescLayout() {
        return this.descLayout;
    }

    public final Float getDescViewWidth() {
        return this.descViewWidth;
    }

    public final C19SJ getEventDispatcher() {
        return this.eventDispatcher;
    }

    public final List<InterfaceC21581719Rk> getExtendEvents() {
        return this.extendEvents;
    }

    public final Fragment getFeedItemFragment() {
        return this.feedItemFragment;
    }

    public final MensaParams getMParams() {
        return this.mParams;
    }

    public final Runnable getNextDescRunnable() {
        return this.nextDescRunnable;
    }

    public final MensaObserverForwarder getObserverForwarder() {
        return this.observerForwarder;
    }

    public final QContext getQContext() {
        return this.qContext;
    }

    public final AsyncQuery getQuery() {
        return this.query;
    }

    public final int getRenderCounter() {
        return this.renderCounter;
    }

    public final C19TC getRenderRecorder() {
        return this.renderRecorder;
    }

    public final MensaTransformEngine getTransformEngine() {
        return this.transformEngine;
    }

    private final void executeInterceptTask() {
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.19TD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnablePollFirst = this.a.interceptRenderTasks.pollFirst();
                if (runnablePollFirst == null) {
                    return;
                }
                if (this.a.interceptRenderTasks.size() > 0) {
                    C1241470iIo.LIZJ(this.a, 6, "executeInterceptTask but task queue has more than 1 item");
                } else {
                    this.a.renderCounter = 0;
                    runnablePollFirst.run();
                }
            }
        });
    }

    public final List<WeakReference<Runnable>> getDescRunnableRefs() {
        return (List) this.descRunnableRefs$delegate.getValue();
    }

    public final FeedItemFragmentVM getFeedItemFragmentVM() {
        return (FeedItemFragmentVM) this.feedItemFragmentVM$delegate.getValue();
    }

    public final C1229530hzY getMaskLayerVM() {
        return (C1229530hzY) this.maskLayerVM$delegate.getValue();
    }

    public final boolean hasInterceptTask() {
        if (this.interceptRenderTasks.size() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isRendering() {
        C19TC c19tc = this.renderRecorder;
        if (c19tc != null) {
            return c19tc.LIZ;
        }
        return this.isRenderingLegacy;
    }

    public final String logExtraInfo() {
        String nickname;
        String desc;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nickname: ");
        Aweme awemeLIZIZ = C19RT.LIZIZ(this);
        CharSequence charSequenceSubstringSafely = null;
        if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", desc: ");
        Aweme awemeLIZIZ2 = C19RT.LIZIZ(this);
        if (awemeLIZIZ2 != null && (desc = awemeLIZIZ2.getDesc()) != null) {
            charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(desc, 0, 5);
        }
        sb.append((Object) charSequenceSubstringSafely);
        return StringBuilderCache.release(sb);
    }

    public final void onRenderFinish() {
        final C19TC c19tc = this.renderRecorder;
        if (c19tc != null) {
            c19tc.LIZ = false;
            if (c19tc.LIZIZ != 0) {
                c19tc.LIZJ = SystemClock.elapsedRealtime() - c19tc.LIZIZ;
                c19tc.LIZIZ = 0L;
                final MensaParams mParams = getMParams();
                final Aweme aweme = mParams.LIZ;
                LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.19Sy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String eventType;
                        String aid;
                        long jLongValue;
                        long jLongValue2;
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        IFeedDataContext iFeedDataContextFeedDataContext;
                        C19TC c19tc2 = c19tc;
                        SortedMap sortedMap = MapsKt__MapsJVMKt.toSortedMap(c19tc2.LJII, new AComparatorS802S0100000_19(c19tc2, 3));
                        ((LinkedHashMap) c19tc.LJII).clear();
                        Set setKeySet = sortedMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        List list = CollectionsKt___CollectionsKt.toList(setKeySet);
                        Collection collectionValues = sortedMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        List list2 = CollectionsKt___CollectionsKt.toList(collectionValues);
                        JSONObject jSONObject = new JSONObject();
                        MensaParams mensaParams = mParams;
                        Aweme aweme2 = aweme;
                        MensaContext mensaContext = this;
                        C19TC c19tc3 = c19tc;
                        VideoItemParams videoItemParams = mensaParams.LIZJ;
                        Integer numValueOf = null;
                        String aid2 = null;
                        numValueOf = null;
                        numValueOf = null;
                        if (videoItemParams != null) {
                            eventType = videoItemParams.getEventType();
                        } else {
                            eventType = null;
                        }
                        jSONObject.put("event_type", eventType);
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        jSONObject.put("group_id", aid);
                        jSONObject.put("render_count", mensaContext.getRenderCounter());
                        VideoItemParams videoItemParams2 = mensaParams.LIZJ;
                        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            }
                            numValueOf = Integer.valueOf(iFeedDataContextFeedDataContext.getAwemePosition(aid2));
                        }
                        jSONObject.put("item_position", numValueOf);
                        jSONObject.put("total_duration", c19tc3.LIZJ);
                        jSONObject.put("before_layout_duration", c19tc3.LJ);
                        jSONObject.put("invoke_layout_duration", c19tc3.LJI);
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                        Object obj = "";
                        if (orNull == null) {
                            orNull = "";
                        }
                        jSONObject.put("top1_transform", orNull);
                        Long l = (Long) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        long jLongValue3 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        jSONObject.put("top1_transform_duration", jLongValue);
                        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                        if (orNull2 == null) {
                            orNull2 = "";
                        }
                        jSONObject.put("top2_transform", orNull2);
                        Long l2 = (Long) CollectionsKt___CollectionsKt.getOrNull(list2, 1);
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        jSONObject.put("top2_transform_duration", jLongValue2);
                        Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 2);
                        if (orNull3 != null) {
                            obj = orNull3;
                        }
                        jSONObject.put("top3_transform", obj);
                        Long l3 = (Long) CollectionsKt___CollectionsKt.getOrNull(list2, 2);
                        if (l3 != null) {
                            jLongValue3 = l3.longValue();
                        }
                        jSONObject.put("top3_transform_duration", jLongValue3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("mensa_render_monitor", jSONObject, "com.ss.android.ugc.aweme.feed.mensa.external.MensaRenderRecorder", "com.ss.android.ugc.aweme.feed.mensa.external.MensaRenderRecorder$report$1", "run", "()V", "0");
                    }
                });
            }
        }
        this.isRenderingLegacy = false;
    }

    public final void removeExpiredRunnable() {
        if (getDescRunnableRefs().isEmpty()) {
            return;
        }
        Iterator<WeakReference<Runnable>> it = getDescRunnableRefs().iterator();
        int size = getDescRunnableRefs().size();
        while (it.hasNext()) {
            Runnable runnable = it.next().get();
            it.remove();
            ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(this).LIZ;
            if (scrollMentionTextView != null) {
                TimonTransmit.android_view_View_removeCallbacks(scrollMentionTextView, runnable);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeExpiredRunnable size ");
        sb.append(size);
        C1241470iIo.LIZJ(this, 5, StringBuilderCache.release(sb));
    }

    public final void setCurGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.curGlobalLayoutListener = onGlobalLayoutListener;
    }

    public final void setDataCenter(C1318760kJT c1318760kJT) {
        this.dataCenter = c1318760kJT;
    }

    public final void setDescLayout(Layout layout) {
        this.descLayout = layout;
    }

    public final void setDescViewWidth(Float f) {
        this.descViewWidth = f;
    }

    public final void setEventDispatcher(C19SJ c19sj) {
        this.eventDispatcher = c19sj;
    }

    public final void setFeedItemFragment(Fragment fragment) {
        this.feedItemFragment = fragment;
    }

    public final void setNextDescRunnable(Runnable runnable) {
        this.nextDescRunnable = runnable;
    }

    public final void setObserverForwarder(MensaObserverForwarder mensaObserverForwarder) {
        this.observerForwarder = mensaObserverForwarder;
    }

    public final void setQuery(AsyncQuery asyncQuery) {
        this.query = asyncQuery;
    }

    public final void setMParams(MensaParams mensaParams) {
        Intrinsics.checkNotNullParameter(mensaParams, "<set-?>");
        this.mParams = mensaParams;
    }

    public final void pushInterceptTask(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.interceptRenderTasks.addLast(task);
        executeInterceptTask();
    }

    public final void runOnWork(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QExecutor.INSTANCE.LIZIZ().post(runnable);
    }

    public final void runOnUi(final Function0<Unit> updater) {
        Intrinsics.checkNotNullParameter(updater, "updater");
        TimonTransmit.android_app_Activity_runOnUiThread(this.qContext.activity(), new Runnable(updater) { // from class: X.19TT
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(updater, "function");
                this.a = updater;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    public final void recordStartRender(boolean z) {
        if (z) {
            this.renderCounter++;
        } else {
            this.interceptRenderTasks.clear();
            this.renderCounter = 1;
        }
        Lazy lazy = MensaRenderMonitorOpt.LIZ;
        if (((Boolean) MensaRenderMonitorOpt.LIZ.getValue()).booleanValue()) {
            C19TC c19tc = new C19TC();
            c19tc.LIZ = true;
            c19tc.LIZIZ = SystemClock.elapsedRealtime();
            this.renderRecorder = c19tc;
            return;
        }
        this.isRenderingLegacy = true;
    }

    public final void setSpannedDesc(Object who, CharSequence charSequence) {
        String simpleName;
        Intrinsics.checkNotNullParameter(who, "who");
        MensaParams mensaParams = this.mParams;
        mensaParams.getClass();
        mensaParams.LJI = FeedDescExternalKt.LJII(charSequence, true);
        if (who instanceof String) {
            simpleName = (String) who;
        } else if (who instanceof MensaTransformParent) {
            simpleName = ((MensaTransformParent) who).LIZJ().name();
        } else {
            simpleName = who.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpannableDesc from ");
        sb.append(simpleName);
        sb.append(": ");
        sb.append((Object) FeedDescExternalKt.substringSafely(this.mParams.LJI, 0, 50));
        C1241470iIo.LIZIZ(this, StringBuilderCache.release(sb), false);
    }

    public final void viewPost(View view, final Runnable runnable) {
        String aid;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.01zf
            public CallbackRunnable _d_p;
            public final /* synthetic */ MensaContext b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                runnable.run();
                MensaContext mensaContext = this.b;
                Runnable runnable2 = runnable;
                try {
                    List<WeakReference<Runnable>> descRunnableRefs = mensaContext.getDescRunnableRefs();
                    Intrinsics.checkNotNullExpressionValue(descRunnableRefs, "access$getDescRunnableRefs(...)");
                    Iterator<T> it = descRunnableRefs.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((WeakReference) next).get(), runnable2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    WeakReference weakReference = (WeakReference) next;
                    if (weakReference != null) {
                        weakReference.clear();
                    }
                    Result.m1866constructorimpl(Boolean.valueOf(mensaContext.getDescRunnableRefs().remove(weakReference)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.mo.MensaContext$viewPost$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        try {
            getDescRunnableRefs().add(new WeakReference<>(runnable));
            if (getDescRunnableRefs().size() > 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viewPost, descRunnableRefs size : ");
                sb.append(getDescRunnableRefs().size());
                sb.append(", ");
                Aweme aweme = this.mParams.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                C1241470iIo.LIZJ(this, 5, StringBuilderCache.release(sb));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.mo.men18", "viewPost", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Deprecated(message = "禁止业务方直接使用")
    public final void setDescSafely(String from, CharSequence desc, boolean z) {
        Executor backgroundExecutor;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(desc, "desc");
        try {
            if (!z) {
                if (((Boolean) FeedLongDescPreComputeOpt.LIZ.getValue()).booleanValue()) {
                    Lazy lazy = FeedLongDescTextFutureThreadOpt.LIZ;
                    if (((Number) lazy.getValue()).intValue() != 0) {
                        AsyncQuery asyncQuery = this.query;
                        if (asyncQuery != null) {
                            AsyncQuery asyncQueryLJIIJ = asyncQuery.LJIIJ(R.id.desc);
                            int iIntValue = ((Number) lazy.getValue()).intValue();
                            if (iIntValue != 1) {
                                if (iIntValue != 2) {
                                    if (iIntValue != 3) {
                                        if (iIntValue == 4) {
                                            backgroundExecutor = ThreadPoolHelper.getDefaultExecutor();
                                            Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "getDefaultExecutor(...)");
                                        } else {
                                            backgroundExecutor = new Executor() { // from class: X.03Wj
                                                @Override // java.util.concurrent.Executor
                                                public final void execute(Runnable runnable) {
                                                    QExecutor.INSTANCE.LIZIZ().post(runnable);
                                                }
                                            };
                                        }
                                    } else {
                                        backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                                        Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "getBackgroundExecutor(...)");
                                    }
                                } else {
                                    backgroundExecutor = new Executor() { // from class: X.19WE
                                        @Override // java.util.concurrent.Executor
                                        public final void execute(Runnable runnable) {
                                            C1F6P.LJ.LIZIZ().post(runnable);
                                        }
                                    };
                                }
                            } else {
                                backgroundExecutor = new Executor() { // from class: X.0ffr
                                    @Override // java.util.concurrent.Executor
                                    public final void execute(Runnable runnable) {
                                        C1179530ggu.LIZ.post(runnable);
                                    }
                                };
                            }
                            asyncQueryLJIIJ.LJJIIZ(desc, backgroundExecutor);
                        }
                    } else {
                        AsyncQuery asyncQuery2 = this.query;
                        if (asyncQuery2 != null) {
                            asyncQuery2.LJIIJ(R.id.desc).LJJIIZ(desc, new Executor() { // from class: X.0t2z
                                @Override // java.util.concurrent.Executor
                                public final void execute(final Runnable runnable) {
                                    QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0t30
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            runnable.run();
                                        }
                                    });
                                }
                            });
                        }
                    }
                } else {
                    AsyncQuery asyncQuery3 = this.query;
                    if (asyncQuery3 != null) {
                        asyncQuery3.LJIIJ(R.id.desc).LJJIII(desc);
                    }
                }
            } else {
                AsyncQuery asyncQuery4 = this.query;
                if (asyncQuery4 != null) {
                    asyncQuery4.LJIIJ(R.id.desc).LJJIII(desc);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDescSafely, from: ");
            sb.append(from);
            sb.append(", directly: ");
            sb.append(z);
            sb.append(" desc: ");
            sb.append((Object) FeedDescExternalKt.substringSafely(desc, 0, 50));
            C1241470iIo.LIZIZ(this, StringBuilderCache.release(sb), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.mo.men18", "sedes1saf1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MensaContext(QContext qContext, MensaParams mensaParams, List<? extends InterfaceC21581719Rk> list, MensaTransformEngine mensaTransformEngine) {
        C1025120cfr c1025120cfr;
        this.qContext = qContext;
        this.mParams = mensaParams;
        this.extendEvents = list;
        this.transformEngine = mensaTransformEngine;
        VideoItemParams videoItemParams = mensaParams.LIZJ;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        this.feedItemFragment = c1025120cfr;
        this.feedItemFragmentVM$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 324));
        this.maskLayerVM$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 278));
        this.descRunnableRefs$delegate = LazyKt__LazyJVMKt.lazy((MensaContext$descRunnableRefs$2) new Function0<List<WeakReference<Runnable>>>() { // from class: com.ss.android.ugc.aweme.feed.mensa.model.MensaContext$descRunnableRefs$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<WeakReference<Runnable>> invoke() {
                return Collections.synchronizedList(new ArrayList());
            }
        });
        this.interceptRenderTasks = new LinkedList<>();
    }
}
