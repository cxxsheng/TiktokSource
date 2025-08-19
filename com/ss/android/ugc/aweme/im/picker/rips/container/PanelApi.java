package com.ss.android.ugc.aweme.im.picker.rips.container;

import android.app.Dialog;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface PanelApi extends ExposeApi {
    void changeDialogHeight(int i, String str);

    Dialog dialog();

    int initHeight();

    void onBackPressed();
}
