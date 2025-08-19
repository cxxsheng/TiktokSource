package com.ss.android.ugc.aweme.xsearch.horizontallist;

import X.C2235601CVf;
import android.content.Context;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SearchHorizontalBounceView extends UISimpleView<AndroidView> {
    public static final C2235601CVf Companion = new Object() { // from class: X.1CVf
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalBounceView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidView(context);
    }
}
