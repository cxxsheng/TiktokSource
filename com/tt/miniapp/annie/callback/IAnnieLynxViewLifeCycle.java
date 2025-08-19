package com.tt.miniapp.annie.callback;

import android.view.View;

/* loaded from: classes4.dex */
public interface IAnnieLynxViewLifeCycle {
    void onLoadFail(String str);

    void onLoadStart();

    void onLoadSuccess(View view);
}
