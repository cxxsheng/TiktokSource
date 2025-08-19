package com.ss.android.ugc.aweme.miniapp.ad.download;

import X.InterfaceC1565110qio;
import android.content.Context;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class MiniAppMannorDownloadHandler implements IMannorDownloadHandler {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public final IMannorDownloaderIpcProvider LIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IMannorDownloaderIpcProvider) value;
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZJ() {
        LIZ().getDownloadPauseTask(this.LIZ, this.LIZIZ);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZLLL() {
        LIZ().getDownloadingTask(this.LIZ, this.LIZIZ);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void onDestroy() {
        LIZ().onDestroy(this.LIZ, this.LIZIZ);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZIZ(JSONObject jSONObject) {
        LIZ().getInstallStatus(this.LIZ, this.LIZIZ, jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void cancelDownload(JSONObject jSONObject) {
        LIZ().cancelDownload(this.LIZ, this.LIZIZ, jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void unSubscribe(JSONObject jSONObject) {
        LIZ().unSubscribe(this.LIZ, this.LIZIZ, jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LJ(JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio) {
        LIZ().getAdDownloadList(this.LIZ, this.LIZIZ, jSONObject, interfaceC1565110qio);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LJFF(JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio) {
        LIZ().downloadOrder(this.LIZ, this.LIZIZ, jSONObject, interfaceC1565110qio);
    }

    public MiniAppMannorDownloadHandler(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = str;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(106));
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void download(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ().download(this.LIZ, this.LIZIZ, jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void subscribe(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ().subscribe(this.LIZ, this.LIZIZ, jSONObject);
    }
}
