package com.ss.android.ugc.aweme.teen.api;

import X.C0RNN;
import android.view.View;
import android.webkit.WebView;
import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarBalanceEntranceResponse;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarTakeCashEntranceResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface ITeenInnerService {
    boolean LIZ(String str, String str2);

    Observable<SidebarTakeCashEntranceResponse> LIZIZ();

    void LIZJ(boolean z);

    C0RNN LIZLLL();

    boolean LJ();

    Observable<SidebarBalanceEntranceResponse> LJFF();

    void monitorPopupWindowShow(PopupWindow popupWindow, View view);

    String onLoadUrl(WebView webView, String str);

    boolean shouldOverrideUrlLoading(WebView webView, String str);
}
