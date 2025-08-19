package com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public interface IContactView {
    View getView();

    void onClick(Function1<? super Boolean, Unit> function1);

    void setMaxContactNameLines(int i);

    void updateData(Object obj);

    void updateSelectedStatus(boolean z);
}
