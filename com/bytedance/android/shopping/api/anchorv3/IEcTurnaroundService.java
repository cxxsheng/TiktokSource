package com.bytedance.android.shopping.api.anchorv3;

import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes53.dex */
public interface IEcTurnaroundService {
    void bindActivity(AppCompatActivity appCompatActivity);

    boolean onBackPressed();

    void tryAddBackThirdPartyAppBtn(Window window);

    void tryAddTurnaroundView();
}
