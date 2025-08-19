package com.ss.android.ugc.aweme.live_ad.common.view;

import X.C19FI;
import X.C19HM;
import X.C928880aAd;
import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveAdLandingPageDialog extends BottomSheetDialog {
    public boolean isFullScreen;
    public List<C19HM> onBackPressedListener;

    public final List<C19HM> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Iterator<C19HM> it = this.onBackPressedListener.iterator();
        while (it.hasNext()) {
            if (it.next().onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    public final void setOnBackPressedListener(List<C19HM> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onBackPressedListener = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAdLandingPageDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onBackPressedListener = new ArrayList();
        C19FI c19fi = C928880aAd.LIZ.LIZ;
        if (c19fi != null && !c19fi.isDigHole(context)) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            this.isFullScreen = true;
        }
    }
}
