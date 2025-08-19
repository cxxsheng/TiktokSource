package com.edu.onetex.html.nodes;

import X.C2220151BoA;
import com.edu.onetex.html.HtmlNodeCustomViewGenerator;
import com.edu.onetex.latex.view.ILaTeXView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class InnerCustomViewGenerator extends C2220151BoA {
    public final void finalize() {
    }

    public final native long nCreate(HtmlNodeCustomViewGenerator htmlNodeCustomViewGenerator);

    public final native void nFinalize(long j);

    @Override // X.C2220151BoA, com.edu.onetex.html.HtmlNodeCustomViewGenerator
    public final boolean interceptTag(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (super.interceptTag(name)) {
            return true;
        }
        return false;
    }

    @Override // X.C2220151BoA, com.edu.onetex.html.HtmlNodeCustomViewGenerator
    public final ILaTeXView createView(String name, Map<String, String> attribute, Object obj) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (!super.interceptTag(name)) {
            return null;
        }
        ILaTeXView iLaTeXViewCreateView = super.createView(name, attribute, obj);
        if (iLaTeXViewCreateView != null) {
            throw null;
        }
        return iLaTeXViewCreateView;
    }
}
