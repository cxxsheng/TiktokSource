package com.ss.android.ugc.aweme.o.oseekbar.model;

import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public final class ChapterConfig implements QModel {
    public float a = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public float b = TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final int c = -2130706433;
    public final int d = -1;
    public final boolean e = true;
    public Function1<? super TextView, Unit> f;
    public AbsSeekBarDrawer g;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final void setUseChapter(boolean z) {
    }
}
