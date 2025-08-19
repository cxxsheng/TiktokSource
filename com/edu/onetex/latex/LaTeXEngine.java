package com.edu.onetex.latex;

import X.C2220051Bo0;
import X.InterfaceC2220161BoB;
import com.edu.onetex.html.HtmlNodeCustomViewGenerator;
import com.edu.onetex.latex.icon.LaTeXIcon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LaTeXEngine {
    public static boolean debugMode;
    public static volatile boolean isInitialized;
    public static final LaTeXEngine INSTANCE = new LaTeXEngine();
    public static final List<InterfaceC2220161BoB> onParseErrorListeners = new ArrayList();

    private final native boolean nCanParseLaTeX(LaTeXParam laTeXParam);

    private final native String nGetSpeechText(String str);

    private final native long[] nIconComponentWithLaTeX(LaTeXParam laTeXParam);

    private final native void nInit();

    private final native long[] nParse(LaTeXParam laTeXParam);

    private final native long[] nParseHtml(LaTeXParam laTeXParam, HtmlNodeCustomViewGenerator htmlNodeCustomViewGenerator);

    public final boolean getDebugMode() {
        return debugMode;
    }

    public final boolean isInitialized() {
        return isInitialized;
    }

    public final void init() {
        nInit();
        isInitialized = true;
    }

    public final synchronized void release() {
        isInitialized = false;
    }

    public final void setDebugMode(boolean z) {
        debugMode = z;
    }

    @JvmStatic
    public static final String getSpeechText(String latexContent) {
        Intrinsics.checkNotNullParameter(latexContent, "latexContent");
        String strNGetSpeechText = INSTANCE.nGetSpeechText(latexContent);
        if (strNGetSpeechText == null) {
            return "";
        }
        return strNGetSpeechText;
    }

    public final void removeOnParseErrorListener(InterfaceC2220161BoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        onParseErrorListeners.remove(listener);
    }

    public final void addOnParseErrorListener(InterfaceC2220161BoB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC2220161BoB> list = onParseErrorListeners;
        if (!list.contains(listener)) {
            list.add(listener);
        }
    }

    @JvmStatic
    public static final List<LaTeXIcon> iconComponentWithLaTeX(LaTeXParam latexParam) {
        Intrinsics.checkNotNullParameter(latexParam, "latexParam");
        long[] jArrNIconComponentWithLaTeX = INSTANCE.nIconComponentWithLaTeX(latexParam);
        if (jArrNIconComponentWithLaTeX != null) {
            ArrayList arrayList = new ArrayList(jArrNIconComponentWithLaTeX.length);
            for (long j : jArrNIconComponentWithLaTeX) {
                arrayList.add(new LaTeXIcon(j, latexParam));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean canParseLaTeX(String latex) {
        Intrinsics.checkNotNullParameter(latex, "latex");
        return nCanParseLaTeX(new LaTeXParam(latex, new C2220051Bo0(100.0f, 1), new C2220051Bo0(20.0f, 1), 0.0f, 0, 0.0d, null, 0, 0, false, false, null, false, 8184, null));
    }

    @JvmStatic
    public static final void onParseError(String parseContent, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(parseContent, "parseContent");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Iterator<InterfaceC2220161BoB> it = onParseErrorListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }
}
