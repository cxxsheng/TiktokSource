package com.bytedance.android.livesdkapi.depend.live;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public interface IQuickRecordPopupWindow {
    void dismiss();

    long getRecordTimes();

    boolean isShowing();

    void setDismissListener(Function1<? super Long, Unit> function1);

    void setRecordTimes(long j);

    void showAtLocation(View view, int i, int i2, int i3);
}
