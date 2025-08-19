package com.bytedance.nita.api;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.view.NitaViewFactory;

/* loaded from: classes47.dex */
public interface INitaView {
    Object acquireLock(int i);

    View getView(int i, Activity activity, boolean z);

    int[] layoutResIds();

    void onAllContextReplaced(View view, Activity activity, int i);

    ViewGroup parent(Context context);

    NitaSchdulerType schdulerType();

    int theme();

    NitaThreadMode threadMode();

    TtlType ttlType();

    NitaViewFactory viewFactory();

    String viewTag();
}
