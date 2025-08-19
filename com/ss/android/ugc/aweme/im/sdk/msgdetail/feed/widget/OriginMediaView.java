package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.widget;

import X.C053U;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS150S0101000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OriginMediaView {
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Context LIZLLL;
    public LinearLayout LJ;
    public TextView LJFF;
    public ImageView LJI;
    public View LJII;
    public C053U LJIIIIZZ;

    static {
        FunctoolsKt.LIZJ(12);
    }

    public final void LIZ() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS833S0100000_2(this, 314));
    }

    public final void LIZIZ() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS833S0100000_2(this, 315));
    }

    public final void LIZJ() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS833S0100000_2(this, 316));
    }

    public final void LIZLLL(int i) {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS150S0101000_2(i, this, 4));
    }

    public final void LJ(SimpleDraweeView pictureIv, String fileSize) {
        Intrinsics.checkNotNullParameter(fileSize, "fileSize");
        Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS833S0100000_2(this, 317));
    }

    public OriginMediaView(View rootView, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = function0;
        this.LIZJ = function02;
        this.LIZLLL = rootView.getContext();
        this.LJIIIIZZ = new C053U(R.string.__res_0x7f1148d4, "");
    }
}
