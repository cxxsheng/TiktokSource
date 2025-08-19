package com.ss.android.ugc.aweme.social.schemacheck;

import X.C1245204nH;
import X.InterfaceC2260321DSh;
import android.app.Dialog;
import android.content.Context;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.creation.SchemaValidCheck;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class ComposerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2 implements InterfaceC2260321DSh {
    public Dialog LIZ;
    public final /* synthetic */ String LIZIZ;

    public ComposerSafeCheckServiceKt$checkBizInfoValid$onFail$1$2(String str) {
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC2260321DSh
    public final void LIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ = dialog;
    }

    @Override // X.InterfaceC2260321DSh
    public final void LIZIZ(Context context, FrameLayout parentView) {
        String errorTitle;
        String errorMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        SchemaValidCheck schemaValidCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaValidCheck();
        String strReplace$default = null;
        if (schemaValidCheck != null) {
            errorTitle = schemaValidCheck.getErrorTitle();
        } else {
            errorTitle = null;
        }
        SchemaValidCheck schemaValidCheck2 = ComposerShootWayCheckerSettings.LIZ().getSchemaValidCheck();
        if (schemaValidCheck2 != null && (errorMessage = schemaValidCheck2.getErrorMessage()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(errorMessage, "{reason}", this.LIZIZ, false, 4, (Object) null);
        }
        parentView.addView(new C1245204nH(context, errorTitle, strReplace$default, new ALambdaS879S0100000_48(this, 512)));
    }
}
