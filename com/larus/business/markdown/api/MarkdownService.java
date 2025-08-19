package com.larus.business.markdown.api;

import X.InterfaceC2298331Eqy;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.larus.business.markdown.api.depend.IMarkdownConfig;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import io.noties.markwon.inject.IInjectParser;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public interface MarkdownService {
    public static final Companion Companion = Companion.LIZ;

    void clearMarkdownDrawableCachePool();

    IMarkwonStruct createCacheMarkwonStruct(Context context, Integer num, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map, boolean z);

    MarkdownContent createMarkdownContent(Context context, int i, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, CharSequence charSequence, Map<String, ? extends Object> map);

    @Deprecated(message = "尽量使用不包含TextView的同名类")
    MarkdownContent createMarkdownContent(IMarkdownTextView iMarkdownTextView, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, Map<String, ? extends Object> map);

    MarkdownContent createMarkdownContentFromNode(Context context, int i, Node node, boolean z, CustomMarkDownInfo customMarkDownInfo, CharSequence charSequence, Map<String, ? extends Object> map, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1);

    Node createMarkdownNode(Context context, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, Function1<? super MarkwonPerformance, Unit> function1);

    void createMarkdownWidget(Context context, int i, boolean z, Node node, ViewGroup viewGroup, Node node2, List<? extends IMarkdownWidgetHandler> list);

    List<Node> createMarkdownWidgets(Context context, int i, Node node, boolean z, boolean z2, CustomMarkDownInfo customMarkDownInfo, ViewGroup viewGroup, List<? extends Node> list, List<? extends IMarkdownWidgetHandler> list2, boolean z3, IMarkwonStruct iMarkwonStruct);

    String formatCopyText(MarkdownContent markdownContent);

    String getNodeReportName(Node node);

    void init(Application application, IMarkdownConfig iMarkdownConfig);

    void registerInjectParser(IInjectParser iInjectParser);

    void registerLinkResolver(InterfaceC2298331Eqy interfaceC2298331Eqy);

    void registerLinkResolver(Function3<? super View, ? super String, ? super Boolean, Unit> function3);

    /* loaded from: classes47.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static MarkdownService LIZIZ;
        public static Application LIZJ;
        public static IMarkdownLogger LIZLLL;
        public static IMarkdownEnsureManager LJ;

        public final MarkdownService createService() {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.business.markdown.impl.MarkdownServiceImpl").newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.larus.business.markdown.api.MarkdownService");
                return (MarkdownService) objNewInstance;
            } catch (Throwable unused) {
                return null;
            }
        }

        public final MarkdownService getService() {
            MarkdownService markdownService = LIZIZ;
            MarkdownService markdownService2 = null;
            if (markdownService != null) {
                return markdownService;
            }
            synchronized ("com.larus.business.markdown.impl.MarkdownServiceImpl") {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.business.markdown.impl.MarkdownServiceImpl").newInstance();
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.larus.business.markdown.api.MarkdownService");
                    MarkdownService markdownService3 = (MarkdownService) objNewInstance;
                    LIZIZ = markdownService3;
                    if (markdownService3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("instance");
                    } else {
                        markdownService2 = markdownService3;
                    }
                } catch (Throwable unused) {
                    return null;
                }
            }
            return markdownService2;
        }

        public final void initEnsureManager(IMarkdownEnsureManager ensureManager) {
            Intrinsics.checkNotNullParameter(ensureManager, "ensureManager");
            LJ = ensureManager;
        }

        public final void initLogger(IMarkdownLogger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            LIZLLL = logger;
        }
    }

    /* loaded from: classes50.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MarkdownContent createMarkdownContent$default(MarkdownService markdownService, IMarkdownTextView iMarkdownTextView, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    map = null;
                }
                return markdownService.createMarkdownContent(iMarkdownTextView, str, z, customMarkDownInfo, map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMarkdownContent");
        }

        public static /* synthetic */ Node createMarkdownNode$default(MarkdownService markdownService, Context context, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, Function1 function1, int i, Object obj) {
            IMarkwonStruct iMarkwonStruct2 = iMarkwonStruct;
            CustomMarkDownInfo customMarkDownInfo2 = customMarkDownInfo;
            if (obj == null) {
                Function1 function12 = null;
                if ((i & 8) != 0) {
                    customMarkDownInfo2 = null;
                }
                if ((i & 16) != 0) {
                    iMarkwonStruct2 = null;
                }
                if ((i & 32) == 0) {
                    function12 = function1;
                }
                return markdownService.createMarkdownNode(context, str, z, customMarkDownInfo2, iMarkwonStruct2, function12);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMarkdownNode");
        }

        public static /* synthetic */ MarkdownContent createMarkdownContent$default(MarkdownService markdownService, Context context, int i, String str, boolean z, CustomMarkDownInfo customMarkDownInfo, IMarkwonStruct iMarkwonStruct, CharSequence charSequence, Map map, int i2, Object obj) {
            CharSequence charSequence2 = charSequence;
            IMarkwonStruct iMarkwonStruct2 = iMarkwonStruct;
            if (obj == null) {
                Map map2 = null;
                if ((i2 & 32) != 0) {
                    iMarkwonStruct2 = null;
                }
                if ((i2 & 64) != 0) {
                    charSequence2 = null;
                }
                if ((i2 & 128) == 0) {
                    map2 = map;
                }
                return markdownService.createMarkdownContent(context, i, str, z, customMarkDownInfo, iMarkwonStruct2, charSequence2, map2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMarkdownContent");
        }
    }
}
