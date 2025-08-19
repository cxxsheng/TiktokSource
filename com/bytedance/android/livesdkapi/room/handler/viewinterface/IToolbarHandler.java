package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import android.content.Context;
import android.view.View;

/* loaded from: classes23.dex */
public interface IToolbarHandler {
    View getView(Context context);

    boolean onClick();

    void onDestroy();
}
