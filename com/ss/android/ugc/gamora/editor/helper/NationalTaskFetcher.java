package com.ss.android.ugc.gamora.editor.helper;

import X.C1DRD;
import X.C2268221DjV;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NationalTaskFetcher {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, boolean z) {
        if (str != null && !z && !Intrinsics.areEqual(str, C2268221DjV.LIZ().getAccountService().getCurUser().getUid()) && context != null) {
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f110823);
            c1drd.LIZIZ(context.getString(R.string.__res_0x7f110824), null);
            CreativeStyleDialogFactory.LIZ(context, 1205, c1drd).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.AVNationalTask LIZIZ(android.os.Bundle r18, android.content.Context r19, android.app.Activity r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.helper.NationalTaskFetcher.LIZIZ(android.os.Bundle, android.content.Context, android.app.Activity, boolean):com.ss.android.ugc.aweme.shortvideo.AVNationalTask");
    }
}
