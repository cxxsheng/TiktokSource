package com.ss.android.ugc.aweme.feed.mensa.core;

import X.C0G0D;
import X.C1241470iIo;
import X.C14HE;
import X.C192190100r;
import X.C19RT;
import X.C19TB;
import X.C19TC;
import X.C19TL;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedVideoTitleEventExp;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaRenderTaskCleanExp;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine$transformInternal$2$2$1$initialAction$1;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaViewProperty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MensaTransformEngine {
    public static Object LJ(List list) {
        Object objRemove = null;
        if (list.size() <= 0) {
            return null;
        }
        try {
            objRemove = list.remove(0);
            return objRemove;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.co.men10", "rematsaf1", "java/lang/Exception", ProfileManager.VERSION);
            return objRemove;
        }
    }

    public final void LJFF(MensaContext mensaContext) {
        ScrollMentionTextView scrollMentionTextViewLIZLLL;
        if (MensaRenderTaskCleanExp.LIZ()) {
            try {
                mensaContext.removeExpiredRunnable();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.men10", "rempre1taifnee1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Runnable nextDescRunnable = mensaContext.getNextDescRunnable();
        if (nextDescRunnable != null && (scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext)) != null) {
            TimonTransmit.android_view_View_removeCallbacks(scrollMentionTextViewLIZLLL, nextDescRunnable);
        }
        if (mensaContext.getCurGlobalLayoutListener() != null) {
            mensaContext.runOnUi(new ALambdaS565S0200000_40(mensaContext, this, 14));
        }
    }

    public static boolean LIZ(MensaContext mensaContext, String str) {
        if (mensaContext.hasInterceptTask()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("breakByInterceptTask on phase ");
            sb.append(str);
            C1241470iIo.LIZJ(mensaContext, 5, StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void LJI(final MensaContext mensaContext, final C19TL c19tl) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            mensaContext.runOnWork(new Runnable() { // from class: X.19TJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MensaTransformEngine mensaTransformEngine = this.a;
                    MensaContext mensaContext2 = mensaContext;
                    mensaTransformEngine.getClass();
                    if (MensaTransformEngine.LIZ(mensaContext2, "beforeTransform")) {
                        return;
                    }
                    c19tl.run();
                }
            });
        } else {
            c19tl.run();
        }
    }

    public static void LIZIZ(MensaContext mensaContext, boolean z) {
        Integer numValueOf;
        Layout layout;
        if (LIZ(mensaContext, "onDescRenderFinish")) {
            return;
        }
        ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext);
        if (scrollMentionTextViewLIZLLL != null && (layout = scrollMentionTextViewLIZLLL.getLayout()) != null) {
            numValueOf = Integer.valueOf(layout.getLineCount());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > mensaContext.getMParams().LJIJI) {
            mensaContext.setDescSafely("render_end", mensaContext.getMParams().LJI, true);
        }
        C19TC renderRecorder = mensaContext.getRenderRecorder();
        if (renderRecorder != null) {
            renderRecorder.LJI = SystemClock.elapsedRealtime() - renderRecorder.LJFF;
        }
        mensaContext.onRenderFinish();
        MensaViewProperty mensaViewPropertyLJII = mensaContext.getMParams().LJII();
        mensaViewPropertyLJII.getClass();
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        if (FeedVideoTitleEventExp.LIZ(C19RT.LJ(mensaContext))) {
            MensaParams mParams = mensaContext.getMParams();
            ScrollMentionTextView scrollMentionTextViewLIZLLL2 = C19RT.LIZLLL(mensaContext);
            if (scrollMentionTextViewLIZLLL2 != null) {
                int lineHeight = scrollMentionTextViewLIZLLL2.getLineHeight();
                int measuredHeight = mensaContext.getQContext().getUiManager().rootView().getMeasuredHeight();
                int measuredWidth = mensaContext.getQContext().getUiManager().rootView().getMeasuredWidth();
                if (measuredHeight == 0) {
                    measuredHeight = C14HE.LJIJI;
                }
                if (measuredWidth == 0) {
                    measuredWidth = ScreenUtils.getFixedScreenWidth(mensaContext.getQContext().context());
                }
                if ((measuredHeight != 0 || (measuredHeight = ScreenUtils.getScreenHeight(mensaContext.getQContext().context())) != 0) && measuredWidth != 0) {
                    float f = measuredHeight;
                    mensaViewPropertyLJII.LJIIJ = (mParams.LJIJI * lineHeight) / f;
                    mensaViewPropertyLJII.LJIIJJI = (lineHeight * mParams.LJIJ) / f;
                    float measuredWidth2 = scrollMentionTextViewLIZLLL2.getMeasuredWidth() / measuredWidth;
                    mensaViewPropertyLJII.LJIIL = measuredWidth2;
                    mensaViewPropertyLJII.LJIILIIL = mensaViewPropertyLJII.LJIIJ * measuredWidth2;
                    mensaViewPropertyLJII.LJIILJJIL = measuredWidth2 * mensaViewPropertyLJII.LJIIJJI;
                } else {
                    Exception exc = new Exception("MensaViewSizeZero");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("height: ");
                    sb.append(measuredHeight);
                    sb.append(", width: ");
                    sb.append(measuredWidth);
                    EnsureManager.ensureNotReachHere(exc, StringBuilderCache.release(sb));
                }
            }
        }
        if (z) {
            MensaObserverForwarder observerForwarder = mensaContext.getObserverForwarder();
            if (observerForwarder != null) {
                Iterator<C19TB> it = observerForwarder.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJ(mensaContext);
                }
                C1241470iIo.LIZIZ(mensaContext, "onReRenderFinish", false);
                return;
            }
            return;
        }
        MensaObserverForwarder observerForwarder2 = mensaContext.getObserverForwarder();
        if (observerForwarder2 != null) {
            Iterator<C19TB> it2 = observerForwarder2.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LJIIJJI(mensaContext);
            }
        }
    }

    public final void LIZLLL(String str, MensaContext mensaContext, Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        mensaContext.recordStartRender(true);
        LJFF(mensaContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reRenderLayout by ");
        sb.append(str);
        sb.append(", renderCounter: ");
        sb.append(mensaContext.getRenderCounter());
        C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb), false);
        LJI(mensaContext, new C19TL(new ALambdaS569S0200000_44(this, mensaContext, 42)));
    }

    @Deprecated(message = "使用之前需要重置 MensaParams，推荐使用 MensaAsyncPresenter#reRenderLayout")
    public final void LIZJ(final String source, final MensaContext context, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isRendering()) {
            context.pushInterceptTask(new Runnable() { // from class: X.19TP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(source, context, runnable);
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reRenderLayout by ");
            sb.append(source);
            sb.append(", isRendering so delay it");
            C1241470iIo.LIZJ(context, 6, StringBuilderCache.release(sb));
            return;
        }
        if (context.getRenderCounter() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reRenderLayout by ");
            sb2.append(source);
            sb2.append(", but renderCounter == 0, ignore it");
            C1241470iIo.LIZJ(context, 6, StringBuilderCache.release(sb2));
            return;
        }
        LIZLLL(source, context, runnable);
    }

    public final void LJII(final MensaContext mensaContext, List<? extends MensaTransformParent> list, final boolean z) {
        final ScrollMentionTextView scrollMentionTextViewLIZLLL;
        String desc;
        final MensaParams mParams = mensaContext.getMParams();
        final Aweme aweme = mParams.LIZ;
        if (aweme == null || (scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext)) == null) {
            return;
        }
        MensaObserverForwarder observerForwarder = mensaContext.getObserverForwarder();
        if (observerForwarder != null) {
            Iterator<C19TB> it = observerForwarder.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LJ(mensaContext);
            }
        }
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        MensaParams mParams2 = mensaContext.getMParams();
        mParams2.getClass();
        Aweme aweme2 = mParams2.LIZ;
        if (aweme2 == null || (desc = aweme2.getDesc()) == null) {
            desc = "";
        }
        mParams2.LJI = new SpannableStringBuilder(desc);
        mensaContext.setDescSafely("origin", mParams.LJI, true);
        for (MensaTransformParent mensaTransformParent : list) {
            int i = C192190100r.LIZ[mensaTransformParent.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    arrayList2.add(mensaTransformParent);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                arrayList.add(mensaTransformParent);
            }
        }
        final AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = AFLambdaS403S0000000_44.get$arr$(146);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Ck
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Function1 function1 = aFLambdaS403S0000000_44;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t2), (Comparable) function1.invoke(t3));
                }
            });
        }
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: X.02Cl
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Function1 function1 = aFLambdaS403S0000000_44;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t2), (Comparable) function1.invoke(t3));
                }
            });
        }
        C19TC renderRecorder = mensaContext.getRenderRecorder();
        if (renderRecorder != null) {
            renderRecorder.LIZLLL = SystemClock.elapsedRealtime();
        }
        Aweme aweme3 = mensaContext.getMParams().LIZ;
        if (aweme3 != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MensaTransformParent transform = (MensaTransformParent) it2.next();
                C19TC renderRecorder2 = mensaContext.getRenderRecorder();
                if (renderRecorder2 != null) {
                    Intrinsics.checkNotNullParameter(transform, "transform");
                    if (!renderRecorder2.LJII.containsKey(transform.LIZJ().name())) {
                        renderRecorder2.LJII.put(transform.LIZJ().name(), Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                }
                if (transform.LJFF(mensaContext, aweme3)) {
                    transform.LJI(mensaContext, aweme3);
                }
                C19TC renderRecorder3 = mensaContext.getRenderRecorder();
                if (renderRecorder3 != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Long l = (Long) ((LinkedHashMap) renderRecorder3.LJII).get(transform.LIZJ().name());
                    if (l != null) {
                        renderRecorder3.LJII.put(transform.LIZJ().name(), Long.valueOf(jElapsedRealtime - l.longValue()));
                    }
                }
            }
        }
        C19TC renderRecorder4 = mensaContext.getRenderRecorder();
        if (renderRecorder4 != null) {
            renderRecorder4.LJ = SystemClock.elapsedRealtime() - renderRecorder4.LIZLLL;
        }
        mensaContext.setDescSafely("before_layout", mParams.LJI, true);
        mensaContext.getMParams().LJII = FeedDescExternalKt.LJII(mensaContext.getMParams().LJI, false);
        C19TC renderRecorder5 = mensaContext.getRenderRecorder();
        if (renderRecorder5 != null) {
            renderRecorder5.LJFF = SystemClock.elapsedRealtime();
        }
        final String aid = null;
        if (arrayList2.isEmpty()) {
            Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ != null) {
                aid = awemeLIZIZ.getAid();
            }
            ScrollMentionTextView scrollMentionTextView = mensaContext.getMParams().LIZIZ.LIZ;
            if (scrollMentionTextView != null) {
                final int renderCounter = mensaContext.getRenderCounter();
                final String str = aid;
                Runnable runnable = new Runnable() { // from class: X.19T8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String aid2;
                        String str2 = str;
                        Aweme aweme4 = mensaContext.getMParams().LIZ;
                        String aid3 = null;
                        if (aweme4 != null) {
                            aid2 = aweme4.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(str2, aid2) && mensaContext.getRenderCounter() == renderCounter) {
                            MensaTransformEngine mensaTransformEngine = this;
                            MensaContext mensaContext2 = mensaContext;
                            boolean z2 = z;
                            mensaTransformEngine.getClass();
                            MensaTransformEngine.LIZIZ(mensaContext2, z2);
                            return;
                        }
                        MensaContext mensaContext3 = mensaContext;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("postWithCheck, verify failed: ");
                        sb.append(str);
                        sb.append(" -> ");
                        Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext);
                        if (awemeLIZIZ2 != null) {
                            aid3 = awemeLIZIZ2.getAid();
                        }
                        sb.append(aid3);
                        sb.append(", counter: ");
                        sb.append(renderCounter);
                        sb.append(" -> ");
                        sb.append(mensaContext.getRenderCounter());
                        C1241470iIo.LIZJ(mensaContext3, 6, StringBuilderCache.release(sb));
                    }
                };
                if (MensaRenderTaskCleanExp.LIZ()) {
                    mensaContext.viewPost(scrollMentionTextView, runnable);
                    return;
                } else {
                    TimonTransmit.android_view_View_post(scrollMentionTextView, runnable);
                    return;
                }
            }
            return;
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ2 != null) {
            aid = awemeLIZIZ2.getAid();
        }
        ScrollMentionTextView scrollMentionTextView2 = mensaContext.getMParams().LIZIZ.LIZ;
        if (scrollMentionTextView2 == null) {
            return;
        }
        final int renderCounter2 = mensaContext.getRenderCounter();
        Runnable runnable2 = new Runnable() { // from class: X.19Sz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid2;
                String str2 = aid;
                Aweme aweme4 = mensaContext.getMParams().LIZ;
                final String aid3 = null;
                if (aweme4 != null) {
                    aid2 = aweme4.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(str2, aid2) && mensaContext.getRenderCounter() == renderCounter2) {
                    MensaTransformEngine mensaTransformEngine = this;
                    MensaContext mensaContext2 = mensaContext;
                    mensaTransformEngine.getClass();
                    if (!MensaTransformEngine.LIZ(mensaContext2, "beforeRecursive")) {
                        final MensaContext mensaContext3 = mensaContext;
                        final ScrollMentionTextView scrollMentionTextView3 = mensaContext3.getMParams().LIZIZ.LIZ;
                        if (scrollMentionTextView3 != null) {
                            SpannableStringBuilder spannableStringBuilder = mensaContext3.getMParams().LJI;
                            CharSequence text = scrollMentionTextView3.getText();
                            MensaCommonHelper.LIZ.getClass();
                            boolean z2 = false;
                            if (MensaCommonHelper.LIZ(mensaContext3) && text != null && spannableStringBuilder.length() == text.length()) {
                                z2 = true;
                            }
                            final int renderCounter3 = mensaContext3.getRenderCounter();
                            if (z2) {
                                Aweme awemeLIZIZ3 = C19RT.LIZIZ(mensaContext3);
                                if (awemeLIZIZ3 != null) {
                                    aid3 = awemeLIZIZ3.getAid();
                                }
                                final MensaTransformEngine mensaTransformEngine2 = this;
                                final MensaContext mensaContext4 = mensaContext;
                                final List list2 = arrayList2;
                                final ScrollMentionTextView scrollMentionTextView4 = scrollMentionTextViewLIZLLL;
                                final boolean z3 = z;
                                final Aweme aweme5 = aweme;
                                final Set set = linkedHashSet;
                                final MensaParams mensaParams = mParams;
                                final String str3 = aid3;
                                C19TV c19tv = new C19TV(str3) { // from class: X.19T1
                                    public CallbackRunnable _d_p;

                                    @Override // X.C19TV
                                    public final void LIZ(String str4) {
                                        String aid4;
                                        String aid5;
                                        Aweme awemeLIZIZ4 = C19RT.LIZIZ(mensaContext3);
                                        String aid6 = null;
                                        if (awemeLIZIZ4 != null) {
                                            aid4 = awemeLIZIZ4.getAid();
                                        } else {
                                            aid4 = null;
                                        }
                                        if (Intrinsics.areEqual(str4, aid4) && mensaContext3.getRenderCounter() == renderCounter3) {
                                            MensaTransformEngine mensaTransformEngine3 = mensaTransformEngine2;
                                            MensaContext mensaContext5 = mensaContext4;
                                            mensaTransformEngine3.getClass();
                                            if (!MensaTransformEngine.LIZ(mensaContext5, "afterNextLayoutWithCheck")) {
                                                MensaTransformEngine mensaTransformEngine4 = mensaTransformEngine2;
                                                List list3 = list2;
                                                mensaTransformEngine4.getClass();
                                                MensaTransformParent mensaTransformParent2 = (MensaTransformParent) MensaTransformEngine.LJ(list3);
                                                if (mensaTransformParent2 == null) {
                                                    MensaTransformEngine mensaTransformEngine5 = mensaTransformEngine2;
                                                    MensaContext mensaContext6 = mensaContext4;
                                                    boolean z4 = z3;
                                                    mensaTransformEngine5.getClass();
                                                    MensaTransformEngine.LIZIZ(mensaContext6, z4);
                                                } else {
                                                    MensaTransformEngine$transformInternal$2$2$1$initialAction$1 mensaTransformEngine$transformInternal$2$2$1$initialAction$1 = new MensaTransformEngine$transformInternal$2$2$1$initialAction$1(mensaTransformEngine2, mensaContext4, scrollMentionTextView4, mensaTransformParent2, aweme5, set, list2, mensaParams, z3);
                                                    if (scrollMentionTextView4.getLayout() == null) {
                                                        MensaContext mensaContext7 = mensaContext4;
                                                        Aweme awemeLIZIZ5 = C19RT.LIZIZ(mensaContext7);
                                                        if (awemeLIZIZ5 != null) {
                                                            aid5 = awemeLIZIZ5.getAid();
                                                        } else {
                                                            aid5 = null;
                                                        }
                                                        ScrollMentionTextView scrollMentionTextView5 = mensaContext7.getMParams().LIZIZ.LIZ;
                                                        if (scrollMentionTextView5 != null) {
                                                            C19T6 c19t6 = new C19T6(aid5, mensaContext7, mensaContext7.getRenderCounter(), mensaContext7, mensaTransformEngine$transformInternal$2$2$1$initialAction$1);
                                                            if (MensaRenderTaskCleanExp.LIZ()) {
                                                                mensaContext7.viewPost(scrollMentionTextView5, c19t6);
                                                            } else {
                                                                TimonTransmit.android_view_View_post(scrollMentionTextView5, c19t6);
                                                            }
                                                        }
                                                        C1241470iIo.LIZJ(mensaContext4, 6, "do initialAction but layout is null");
                                                    } else {
                                                        mensaTransformEngine$transformInternal$2$2$1$initialAction$1.invoke();
                                                    }
                                                }
                                            }
                                            C1241470iIo.LIZ(mensaContext3, 3, null, "afterNextLayoutWithCheck, doOnNextFrame, aid: " + str4 + ", recorder: " + mensaContext3.getRenderCounter() + ", " + mensaContext3.logExtraInfo(), true);
                                            return;
                                        }
                                        MensaContext mensaContext8 = mensaContext3;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("afterNextLayoutWithCheck, doOnNextFrame verify failed, aid: ");
                                        sb.append(str4);
                                        sb.append(" -> ");
                                        Aweme awemeLIZIZ6 = C19RT.LIZIZ(mensaContext3);
                                        if (awemeLIZIZ6 != null) {
                                            aid6 = awemeLIZIZ6.getAid();
                                        }
                                        sb.append(aid6);
                                        sb.append(", recorder: ");
                                        sb.append(renderCounter3);
                                        sb.append(" -> ");
                                        sb.append(mensaContext3.getRenderCounter());
                                        C1241470iIo.LIZJ(mensaContext8, 6, StringBuilderCache.release(sb));
                                    }
                                };
                                mensaContext3.setNextDescRunnable(c19tv);
                                if (MensaRenderTaskCleanExp.LIZ()) {
                                    mensaContext3.viewPost(scrollMentionTextView3, c19tv);
                                    return;
                                } else {
                                    TimonTransmit.android_view_View_post(scrollMentionTextView3, c19tv);
                                    return;
                                }
                            }
                            ViewTreeObserver viewTreeObserver = scrollMentionTextView3.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                Aweme awemeLIZIZ4 = C19RT.LIZIZ(mensaContext3);
                                if (awemeLIZIZ4 != null) {
                                    aid3 = awemeLIZIZ4.getAid();
                                }
                                final MensaTransformEngine mensaTransformEngine3 = this;
                                final MensaContext mensaContext5 = mensaContext;
                                final List list3 = arrayList2;
                                final ScrollMentionTextView scrollMentionTextView5 = scrollMentionTextViewLIZLLL;
                                final boolean z4 = z;
                                final Aweme aweme6 = aweme;
                                final Set set2 = linkedHashSet;
                                final MensaParams mensaParams2 = mParams;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new AbstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd(scrollMentionTextView3, mensaContext3, renderCounter3, aid3, mensaTransformEngine3, mensaContext5, list3, scrollMentionTextView5, z4, aweme6, set2, mensaParams2) { // from class: X.19T0
                                    public final /* synthetic */ ScrollMentionTextView c;
                                    public final /* synthetic */ MensaContext d;
                                    public final /* synthetic */ int e;
                                    public final /* synthetic */ MensaTransformEngine f;
                                    public final /* synthetic */ MensaContext g;
                                    public final /* synthetic */ List h;
                                    public final /* synthetic */ ScrollMentionTextView i;
                                    public final /* synthetic */ boolean j;
                                    public final /* synthetic */ Aweme k;
                                    public final /* synthetic */ Set l;

                                    /* renamed from: m, reason: collision with root package name */
                                    public final /* synthetic */ MensaParams f4502m;

                                    @Override // X.AbstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd
                                    public final void LIZ(String str4) {
                                        String aid4;
                                        String aid5;
                                        String aid6 = null;
                                        try {
                                            ViewTreeObserver viewTreeObserver2 = this.c.getViewTreeObserver();
                                            if (viewTreeObserver2 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                            }
                                            this.b.setCurGlobalLayoutListener(null);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.co.MensaTransformEngine$transformInternal$lambda$9$lambda$8$$inlined$afterNextLayoutWithCheck$2", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                                            C1241470iIo.LIZJ(this.b, 6, "error when removeOnGlobalLayoutListener");
                                        }
                                        Aweme awemeLIZIZ5 = C19RT.LIZIZ(this.d);
                                        if (awemeLIZIZ5 != null) {
                                            aid4 = awemeLIZIZ5.getAid();
                                        } else {
                                            aid4 = null;
                                        }
                                        if (Intrinsics.areEqual(str4, aid4) && this.d.getRenderCounter() == this.e) {
                                            MensaTransformEngine mensaTransformEngine4 = this.f;
                                            MensaContext mensaContext6 = this.g;
                                            mensaTransformEngine4.getClass();
                                            if (!MensaTransformEngine.LIZ(mensaContext6, "afterNextLayoutWithCheck")) {
                                                MensaTransformEngine mensaTransformEngine5 = this.f;
                                                List list4 = this.h;
                                                mensaTransformEngine5.getClass();
                                                MensaTransformParent mensaTransformParent2 = (MensaTransformParent) MensaTransformEngine.LJ(list4);
                                                if (mensaTransformParent2 == null) {
                                                    MensaTransformEngine mensaTransformEngine6 = this.f;
                                                    MensaContext mensaContext7 = this.g;
                                                    boolean z5 = this.j;
                                                    mensaTransformEngine6.getClass();
                                                    MensaTransformEngine.LIZIZ(mensaContext7, z5);
                                                } else {
                                                    MensaTransformEngine$transformInternal$2$2$1$initialAction$1 mensaTransformEngine$transformInternal$2$2$1$initialAction$1 = new MensaTransformEngine$transformInternal$2$2$1$initialAction$1(this.f, this.g, this.i, mensaTransformParent2, this.k, this.l, this.h, this.f4502m, this.j);
                                                    if (this.i.getLayout() == null) {
                                                        MensaContext mensaContext8 = this.g;
                                                        Aweme awemeLIZIZ6 = C19RT.LIZIZ(mensaContext8);
                                                        if (awemeLIZIZ6 != null) {
                                                            aid5 = awemeLIZIZ6.getAid();
                                                        } else {
                                                            aid5 = null;
                                                        }
                                                        ScrollMentionTextView scrollMentionTextView6 = mensaContext8.getMParams().LIZIZ.LIZ;
                                                        if (scrollMentionTextView6 != null) {
                                                            C19T6 c19t6 = new C19T6(aid5, mensaContext8, mensaContext8.getRenderCounter(), mensaContext8, mensaTransformEngine$transformInternal$2$2$1$initialAction$1);
                                                            if (MensaRenderTaskCleanExp.LIZ()) {
                                                                mensaContext8.viewPost(scrollMentionTextView6, c19t6);
                                                            } else {
                                                                TimonTransmit.android_view_View_post(scrollMentionTextView6, c19t6);
                                                            }
                                                        }
                                                        C1241470iIo.LIZJ(this.g, 6, "do initialAction but layout is null");
                                                    } else {
                                                        mensaTransformEngine$transformInternal$2$2$1$initialAction$1.invoke();
                                                    }
                                                }
                                            }
                                            C1241470iIo.LIZ(this.b, 3, null, "afterNextLayoutWithCheck, aid: " + str4 + ", counter: " + this.d.getRenderCounter() + ", " + this.b.logExtraInfo(), true);
                                            return;
                                        }
                                        MensaContext mensaContext9 = this.b;
                                        StringBuilder sb = new StringBuilder("afterNextLayoutWithCheck verify failed, aid: ");
                                        sb.append(str4);
                                        sb.append(" -> ");
                                        Aweme awemeLIZIZ7 = C19RT.LIZIZ(this.d);
                                        if (awemeLIZIZ7 != null) {
                                            aid6 = awemeLIZIZ7.getAid();
                                        }
                                        sb.append(aid6);
                                        sb.append(", counter: ");
                                        sb.append(this.e);
                                        sb.append(" -> ");
                                        sb.append(this.d.getRenderCounter());
                                        C1241470iIo.LIZJ(mensaContext9, 6, sb.toString());
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(aid3);
                                        this.c = scrollMentionTextView3;
                                        this.d = mensaContext3;
                                        this.e = renderCounter3;
                                        this.f = mensaTransformEngine3;
                                        this.g = mensaContext5;
                                        this.h = list3;
                                        this.i = scrollMentionTextView5;
                                        this.j = z4;
                                        this.k = aweme6;
                                        this.l = set2;
                                        this.f4502m = mensaParams2;
                                        this.b.setCurGlobalLayoutListener(this);
                                    }
                                });
                            }
                            scrollMentionTextView3.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                MensaContext mensaContext6 = mensaContext;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("postWithCheck, verify failed: ");
                sb.append(aid);
                sb.append(" -> ");
                Aweme awemeLIZIZ5 = C19RT.LIZIZ(mensaContext);
                if (awemeLIZIZ5 != null) {
                    aid3 = awemeLIZIZ5.getAid();
                }
                sb.append(aid3);
                sb.append(", counter: ");
                sb.append(renderCounter2);
                sb.append(" -> ");
                sb.append(mensaContext.getRenderCounter());
                C1241470iIo.LIZJ(mensaContext6, 6, StringBuilderCache.release(sb));
            }
        };
        if (MensaRenderTaskCleanExp.LIZ()) {
            mensaContext.viewPost(scrollMentionTextView2, runnable2);
        } else {
            TimonTransmit.android_view_View_post(scrollMentionTextView2, runnable2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(final com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine r28, final com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r29, final com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r30, final com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent r31, final com.ss.android.ugc.aweme.feed.model.Aweme r32, final java.util.Set r33, final java.util.List r34, final com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r35, final boolean r36) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine.LJIIIIZZ(com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine, com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView, com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Set, java.util.List, com.ss.android.ugc.aweme.feed.mensa.model.MensaParams, boolean):void");
    }
}
