package com.ss.android.ugc.aweme.xsearch.latex;

import X.C192220101v;
import X.C2220071Bo2;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import com.edu.onetex.latex.icon.LaTeXIcon;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LynxSearchLatex extends LynxUI<C2220071Bo2> {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxSearchLatex(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (context != null) {
            return new C2220071Bo2(context);
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateExtraData(Object obj) {
        if (obj instanceof C192220101v) {
            C2220071Bo2 c2220071Bo2 = (C2220071Bo2) this.mView;
            C192220101v bundle = (C192220101v) obj;
            c2220071Bo2.getClass();
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            c2220071Bo2.b = bundle;
            LaTeXIcon laTeXIcon = bundle.LIZ;
            if (laTeXIcon != null) {
                c2220071Bo2.c.setColorFilter(new PorterDuffColorFilter(laTeXIcon.getLatexParam().getForegroundColor(), PorterDuff.Mode.SRC_IN));
            }
            c2220071Bo2.requestLayout();
        }
    }
}
