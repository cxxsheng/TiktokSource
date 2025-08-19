package com.bytedance.forest.pollyfill;

import X.C1530500poz;
import X.C1530850ppY;
import X.InterfaceC1530750ppO;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CDNFetchDepender$fetchResourceFile$result$1 extends FetchTask {
    public final /* synthetic */ Function1 LJIIIIZZ;
    public final /* synthetic */ Response LJIIIZ;
    public final /* synthetic */ Request LJIIJ;
    public final /* synthetic */ InterfaceC1530750ppO LJIIJJI;
    public final /* synthetic */ boolean LJIIL;
    public final /* synthetic */ C1530850ppY LJIILIIL;

    @Override // com.bytedance.forest.pollyfill.FetchTask
    public final void LIZJ() {
        this.LJIIIZ.LIZIZ = true;
    }

    @Override // com.bytedance.forest.pollyfill.FetchTask
    public final void LIZ() {
        super.LIZ();
        this.LJIIIIZZ.invoke(Boolean.FALSE);
    }

    @Override // com.bytedance.forest.pollyfill.FetchTask
    public final void LJ() {
        super.LJ();
        this.LJIIIIZZ.invoke(Boolean.TRUE);
    }

    @Override // com.bytedance.forest.pollyfill.FetchTask
    public final void LIZLLL(String str) {
        super.LIZLLL(str);
        this.LJIILIIL.LJI.LIZIZ(4, "cdnfetcher", false, null, "", new ALambdaS105S1000000_7(str, 86));
        Object webResourceRequest = this.LJIIIZ.LJIILLIIL.getWebResourceRequest();
        if (!(webResourceRequest instanceof WebResourceRequest)) {
            webResourceRequest = null;
        }
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) webResourceRequest;
        if (webResourceRequest2 != null && webResourceRequest2.isForMainFrame()) {
            LJ();
            return;
        }
        this.LJIIJ.setUrl(str);
        this.LJIIJ.setSupportShuffle(false);
        C1530850ppY c1530850ppY = this.LJIILIIL;
        c1530850ppY.LJ = "redirection";
        C1530500poz.LIZ(this.LJIIJ, this.LJIIIZ, null, c1530850ppY).LIZIZ(new ALambdaS915S0100000_31(this, 63));
    }

    @Override // com.bytedance.forest.pollyfill.FetchTask
    public final void LIZIZ(Throwable th, boolean z) {
        String strPop;
        super.LIZIZ(th, z);
        this.LJIIIZ.getErrorInfo().LJIIJ = String.valueOf(th.getMessage());
        if (!this.LJIIIZ.LIZ && z) {
            Lazy lazy = CDNFetchDepender.LIZ;
            Request request = this.LJIIJ;
            if (request.getSupportShuffle()) {
                LinkedList<String> remainedFallbackDomains$forest_release = request.getRemainedFallbackDomains$forest_release();
                if (remainedFallbackDomains$forest_release.size() > 0 && (strPop = remainedFallbackDomains$forest_release.pop()) != null) {
                    Uri uri$forest_release = request.getUri$forest_release();
                    String string = new Uri.Builder().scheme(uri$forest_release.getScheme()).authority(strPop).query(uri$forest_release.getQuery()).path(uri$forest_release.getPath()).toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "Uri.Builder().scheme(uri…path(uri.path).toString()");
                    request.setUrl(string);
                    if (request.getUrl() != null) {
                        this.LJIIJJI.LIZ(this.LJIIIZ, this, this.LJIIL);
                        return;
                    }
                }
            }
        }
        Response response = this.LJIIIZ;
        if (!response.LIZ) {
            ErrorInfo errorInfo = response.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.CDN;
            String message = th.getMessage();
            if (message == null) {
                message = "download failed";
            }
            errorInfo.LIZJ(type, 3, message);
        }
        this.LJIIIIZZ.invoke(Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CDNFetchDepender$fetchResourceFile$result$1(Function1 function1, Response response, Request request, InterfaceC1530750ppO interfaceC1530750ppO, boolean z, C1530850ppY c1530850ppY, Response response2, C1530850ppY c1530850ppY2) {
        super(response2, c1530850ppY2);
        this.LJIIIIZZ = function1;
        this.LJIIIZ = response;
        this.LJIIJ = request;
        this.LJIIJJI = interfaceC1530750ppO;
        this.LJIIL = z;
        this.LJIILIIL = c1530850ppY;
    }
}
