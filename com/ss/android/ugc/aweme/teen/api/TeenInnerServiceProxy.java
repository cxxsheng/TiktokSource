package com.ss.android.ugc.aweme.teen.api;

import X.C0RNN;
import android.view.View;
import android.webkit.WebView;
import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarBalanceEntranceResponse;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarTakeCashEntranceResponse;
import com.ss.android.ugc.aweme.teen.host.service.TeenInnerServiceImpl;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenInnerServiceProxy implements ITeenInnerService {
    public static final TeenInnerServiceProxy INSTANCE = new TeenInnerServiceProxy();
    public final /* synthetic */ ITeenInnerService LIZ = TeenInnerServiceImpl.LJI();

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final boolean LIZ(String str, String renderMethodName) {
        Intrinsics.checkNotNullParameter(renderMethodName, "renderMethodName");
        return this.LIZ.LIZ(str, renderMethodName);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final Observable<SidebarTakeCashEntranceResponse> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final void LIZJ(boolean z) {
        this.LIZ.LIZJ(z);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final C0RNN LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public final Observable<SidebarBalanceEntranceResponse> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public void monitorPopupWindowShow(PopupWindow popupWindow, View view) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.LIZ.monitorPopupWindowShow(popupWindow, view);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return this.LIZ.onLoadUrl(webView, str);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenInnerService
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return this.LIZ.shouldOverrideUrlLoading(webView, str);
    }
}
