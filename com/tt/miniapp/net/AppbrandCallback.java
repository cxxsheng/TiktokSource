package com.tt.miniapp.net;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* loaded from: classes4.dex */
public abstract class AppbrandCallback implements Callback {
    public abstract String callbackFrom();

    public abstract void onSuccess(Call call, Response response);

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        onSuccess(call, response);
    }
}
