package com.larus.business.markdown.impl;

import X.C2298551ErK;
import X.C2299641Et5;
import X.C2300121Etr;
import X.C2300141Ett;
import X.C2305061F4j;
import X.InterfaceC2298331Eqy;
import Y.AComparatorS822S0100000_49;
import android.app.Application;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.common.ReuseDrawablePoolNew;
import com.larus.business.markdown.api.depend.IMarkdownConfig;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManagerKt;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import com.larus.business.markdown.impl.common.MarkdownConfigManager;
import com.larus.business.markdown.impl.markwon.JumpAnalyzer;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import com.larus.business.markdown.impl.widget.MarkdownMultiWidgetHelper;
import com.larus.business.markdown.impl.widget.MarkdownWidgetHelper;
import io.noties.markwon.core.spans.BulletListItemSpan2;
import io.noties.markwon.core.spans.OrderedListItemSpan2;
import io.noties.markwon.inject.IInjectParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class MarkdownServiceImpl implements MarkdownService {
    public final Lazy markdownConfigManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(98));
    public Deferred<Unit> prepareDeferred;

    public final MarkdownConfigManager getMarkdownConfigManager() {
        return (MarkdownConfigManager) this.markdownConfigManager$delegate.getValue();
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void clearMarkdownDrawableCachePool() {
        ((ReuseDrawablePoolNew) getMarkdownConfigManager().LIZLLL.getValue()).clear();
        ((C2298551ErK) getMarkdownConfigManager().LJ.getValue()).LIZ.evictAll();
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void registerInjectParser(IInjectParser iInjectParser) {
        getMarkdownConfigManager().LJII = iInjectParser;
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public String getNodeReportName(Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Map<Class<? extends Node>, String> map = JumpAnalyzer.LIZLLL;
        return C2305061F4j.LIZ(node);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void registerLinkResolver(Function3<? super View, ? super String, ? super Boolean, Unit> resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        MarkdownConfigManager markdownConfigManager = getMarkdownConfigManager();
        markdownConfigManager.getClass();
        markdownConfigManager.LIZIZ = resolver;
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void registerLinkResolver(InterfaceC2298331Eqy resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        MarkdownConfigManager markdownConfigManager = getMarkdownConfigManager();
        markdownConfigManager.getClass();
        markdownConfigManager.LIZJ = resolver;
    }

    @DebugMetadata(c = "com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContent$1", f = "MarkdownServiceImpl.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContent$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Deferred<Unit> $deferred;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Deferred<Unit> deferred, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deferred = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Unit> deferred = this.$deferred;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContent$2", f = "MarkdownServiceImpl.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContent$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Deferred<Unit> $deferred;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Deferred<Unit> deferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deferred = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Unit> deferred = this.$deferred;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContentFromNode$1", f = "MarkdownServiceImpl.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownContentFromNode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2429881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Deferred<Unit> $deferred;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429881(Deferred<Unit> deferred, Continuation<? super C2429881> continuation) {
            super(2, continuation);
            this.$deferred = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429881(this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Unit> deferred = this.$deferred;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownNode$1", f = "MarkdownServiceImpl.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.larus.business.markdown.impl.MarkdownServiceImpl$createMarkdownNode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2429891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Deferred<Unit> $deferred;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429891(Deferred<Unit> deferred, Continuation<? super C2429891> continuation) {
            super(2, continuation);
            this.$deferred = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429891(this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Unit> deferred = this.$deferred;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public String formatCopyText(MarkdownContent markdownContent) {
        MarkwonContent markwonContent;
        int spanStart;
        Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
        SpannableStringBuilder markdown = markdownContent.getMarkdown();
        int length = markdown.length();
        StringBuilder sb = new StringBuilder(markdown.subSequence(0, length));
        if ((markdownContent instanceof MarkwonContent) && (markwonContent = (MarkwonContent) markdownContent) != null) {
            Object[] spans = markwonContent.getMarkdown().getSpans(0, markdown.length(), LeadingMarginSpan.class);
            Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
            for (LeadingMarginSpan leadingMarginSpan : CollectionsKt___CollectionsKt.sortedWith(ArraysKt___ArraysKt.toList(spans), new AComparatorS822S0100000_49(markwonContent, 0))) {
                if (leadingMarginSpan instanceof OrderedListItemSpan2) {
                    int spanStart2 = markwonContent.getMarkdown().getSpanStart(leadingMarginSpan);
                    if (spanStart2 >= 0 && spanStart2 < length) {
                        sb.insert(spanStart2, ((OrderedListItemSpan2) leadingMarginSpan).getOrderNumber());
                    }
                } else if ((leadingMarginSpan instanceof BulletListItemSpan2) && (spanStart = markwonContent.getMarkdown().getSpanStart(leadingMarginSpan)) >= 0 && spanStart < length) {
                    sb.insert(spanStart, "- ");
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "copyText.toString()");
        return StringsKt__StringsKt.trim((CharSequence) string).toString();
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void init(Application context, IMarkdownConfig config) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        MarkdownService.Companion.getClass();
        if (MarkdownService.Companion.LIZJ == null) {
            MarkdownService.Companion.LIZJ = context;
        }
        MarkdownConfigManager markdownConfigManager = getMarkdownConfigManager();
        markdownConfigManager.getClass();
        markdownConfigManager.LIZIZ().LIZ = config.getMarkdownSettings();
        C2300141Ett c2300141EttLIZ = markdownConfigManager.LIZ();
        boolean zIsMarkdownStreamOptimized = markdownConfigManager.LIZIZ().isMarkdownStreamOptimized();
        c2300141EttLIZ.getClass();
        IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>optimized=");
            sb.append(zIsMarkdownStreamOptimized);
            markdownLoggerDelegate.d("ASTModifier", StringBuilderCache.release(sb));
        }
        c2300141EttLIZ.LIZ = zIsMarkdownStreamOptimized;
        C2300141Ett c2300141EttLIZ2 = markdownConfigManager.LIZ();
        boolean zEnableMarkdownLatexOpt = markdownConfigManager.LIZIZ().enableMarkdownLatexOpt();
        c2300141EttLIZ2.getClass();
        IMarkdownLogger markdownLoggerDelegate2 = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
        if (markdownLoggerDelegate2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("==>latex optimized=");
            sb2.append(zEnableMarkdownLatexOpt);
            markdownLoggerDelegate2.d("ASTModifier", StringBuilderCache.release(sb2));
        }
        c2300141EttLIZ2.LIZIZ = zEnableMarkdownLatexOpt;
        if (this.prepareDeferred != null) {
            return;
        }
        try {
            this.prepareDeferred = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MarkdownServiceImpl$init$1$1(context, this, null), 3, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MarkdownService.Companion.getClass();
            IMarkdownEnsureManager iMarkdownEnsureManager = MarkdownService.Companion.LJ;
            if (iMarkdownEnsureManager != null) {
                iMarkdownEnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "latexPluginDelegate init");
            }
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public IMarkwonStruct createCacheMarkwonStruct(Context context, Integer num, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        if (z) {
            return C2299641Et5.LIZ(context, getMarkdownConfigManager(), num, customMarkDownInfo, map);
        }
        return C2299641Et5.LIZIZ(context, getMarkdownConfigManager(), num, customMarkDownInfo, map);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public MarkdownContent createMarkdownContent(IMarkdownTextView iMarkdownTextView, String text, boolean z, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        try {
            Deferred<Unit> deferred = this.prepareDeferred;
            if (deferred != null && !deferred.isCompleted()) {
                BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(deferred, null), 1, null);
            }
            return C2300121Etr.LIZIZ(iMarkdownTextView, getMarkdownConfigManager(), text, z, customMarkDownInfo, map);
        } catch (Exception e) {
            IMarkdownEnsureManager iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ();
            if (iMarkdownEnsureManagerLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ErrorParseMd]text: ");
                sb.append(text);
                iMarkdownEnsureManagerLIZ.ensureNotReachHere(e, StringBuilderCache.release(sb));
            }
            return C2300121Etr.LJII(getMarkdownConfigManager(), text);
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public Node createMarkdownNode(Context context, String content, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Node nodeLIZLLL = null;
        try {
            Deferred<Unit> deferred = this.prepareDeferred;
            if (deferred != null && !deferred.isCompleted()) {
                BuildersKt__BuildersKt.runBlocking$default(null, new C2429891(deferred, null), 1, null);
            }
            nodeLIZLLL = C2300121Etr.LIZLLL(iMarkwonStruct, z, context, getMarkdownConfigManager(), customMarkDownInfo, content, function1);
            return nodeLIZLLL;
        } catch (Exception e) {
            IMarkdownEnsureManager iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ();
            if (iMarkdownEnsureManagerLIZ != null) {
                iMarkdownEnsureManagerLIZ.ensureNotReachHere(e, "createMarkdownNode");
            }
            return nodeLIZLLL;
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public void createMarkdownWidget(Context context, int i, boolean z, Node rootNode, ViewGroup viewGroup, Node node, List<? extends IMarkdownWidgetHandler> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        MarkdownMultiWidgetHelper.INSTANCE.getClass();
        MarkdownMultiWidgetHelper.LIZ(context, i, z, rootNode, viewGroup, node, list);
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public MarkdownContent createMarkdownContent(Context context, int i, String text, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, CharSequence charSequence, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        try {
            Deferred<Unit> deferred = this.prepareDeferred;
            if (deferred != null && !deferred.isCompleted()) {
                BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(deferred, null), 1, null);
            }
            return C2300121Etr.LIZ(iMarkwonStruct, z, context, getMarkdownConfigManager(), i, customMarkDownInfo, map, text, charSequence);
        } catch (Exception e) {
            IMarkdownEnsureManager iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ();
            if (iMarkdownEnsureManagerLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ErrorParseMd]text: ");
                sb.append(text);
                iMarkdownEnsureManagerLIZ.ensureNotReachHere(e, StringBuilderCache.release(sb));
            }
            return C2300121Etr.LJII(getMarkdownConfigManager(), text);
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public MarkdownContent createMarkdownContentFromNode(Context context, int i, Node node, boolean z, CustomMarkDownInfo customMarkDownInfo, CharSequence charSequence, Map<String, ? extends Object> map, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        try {
            Deferred<Unit> deferred = this.prepareDeferred;
            if (deferred != null && !deferred.isCompleted()) {
                BuildersKt__BuildersKt.runBlocking$default(null, new C2429881(deferred, null), 1, null);
            }
            return C2300121Etr.LIZJ(getMarkdownConfigManager(), iMarkwonStruct, z, context, i, customMarkDownInfo, map, node, charSequence, function1);
        } catch (Exception e) {
            IMarkdownEnsureManager iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ();
            if (iMarkdownEnsureManagerLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ErrorParseMd]node: ");
                sb.append(node);
                iMarkdownEnsureManagerLIZ.ensureNotReachHere(e, StringBuilderCache.release(sb));
            }
            return C2300121Etr.LJII(getMarkdownConfigManager(), "");
        }
    }

    @Override // com.larus.business.markdown.api.MarkdownService
    public List<Node> createMarkdownWidgets(Context context, int i, Node markdownRootNode, boolean z, boolean z2, CustomMarkDownInfo customMarkDownInfo, ViewGroup viewGroup, List<? extends Node> list, List<? extends IMarkdownWidgetHandler> list2, boolean z3, IMarkwonStruct iMarkwonStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(markdownRootNode, "markdownRootNode");
        Intrinsics.checkNotNullParameter(customMarkDownInfo, "customMarkDownInfo");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        CoroutineScope coroutineScope = MarkdownWidgetHelper.LIZ;
        ArrayList arrayList = new ArrayList();
        Node node = markdownRootNode.firstChild;
        if (node != null) {
            arrayList.add(node);
            while (true) {
                Node node2 = node.LIZIZ;
                if (node2 == null) {
                    break;
                }
                arrayList.add(node2);
                node = node.LIZIZ;
            }
        }
        CoroutineScope coroutineScope2 = MarkdownWidgetHelper.LIZ;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Node node3 = (Node) next;
            if ((node3 instanceof HtmlBlock) || ((node3 instanceof FencedCodeBlock) && Intrinsics.areEqual(customMarkDownInfo.LJJIIZI, Boolean.TRUE))) {
                arrayList3.add(Integer.valueOf(i3));
                node3.LJFF();
            }
            i3 = i4;
        }
        int size = arrayList.size();
        if (arrayList3.isEmpty()) {
            arrayList2.add(MarkdownWidgetHelper.LIZIZ(arrayList));
        } else {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (i2 < iIntValue) {
                    arrayList2.add(MarkdownWidgetHelper.LIZIZ(arrayList.subList(i2, iIntValue)));
                    arrayList2.add(arrayList.get(iIntValue));
                    i2 = iIntValue + 1;
                } else if (i2 == iIntValue) {
                    arrayList2.add(arrayList.get(iIntValue));
                    i2++;
                } else if (size == iIntValue) {
                    arrayList2.add(arrayList.get(iIntValue));
                } else if (i2 > iIntValue && iIntValue < size) {
                    arrayList2.add(MarkdownWidgetHelper.LIZIZ(arrayList.subList(iIntValue + 1, size)));
                }
            }
            if (i2 <= size) {
                List listSubList = arrayList.subList(i2, size);
                if (!listSubList.isEmpty()) {
                    arrayList2.add(MarkdownWidgetHelper.LIZIZ(listSubList));
                }
            }
        }
        CoroutineScope coroutineScope3 = MarkdownWidgetHelper.LIZ;
        MarkdownWidgetHelper.LIZLLL(getMarkdownConfigManager(), context, i, arrayList2, list, z, z2, customMarkDownInfo, viewGroup, list2, z3, iMarkwonStruct);
        return arrayList2;
    }
}
