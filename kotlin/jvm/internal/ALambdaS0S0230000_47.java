package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.minigame.merge.miniapp.net.contextservice.CpDownloadServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpUploadServiceImpl;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.dycloud.UnityUploadServiceImpl;
import com.tt.miniapp.event.CommonEventHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS0S0230000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0230000_47 aLambdaS0S0230000_47) {
        CommonEventHelper.mpAppendHostCookie(((CpDownloadServiceImpl) aLambdaS0S0230000_47.l1).getAppContext(), ((CpDownloadService.DownloadTask) aLambdaS0S0230000_47.l0).getUrl(), "createDownloadTask", aLambdaS0S0230000_47.z2, aLambdaS0S0230000_47.z3, aLambdaS0S0230000_47.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0230000_47 aLambdaS0S0230000_47) {
        CommonEventHelper.mpAppendHostCookie(((CpRequestServiceImpl) aLambdaS0S0230000_47.l1).getAppContext(), ((HttpRequestTask) aLambdaS0S0230000_47.l0).url, "createRequestTask", aLambdaS0S0230000_47.z2, aLambdaS0S0230000_47.z3, aLambdaS0S0230000_47.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0230000_47 aLambdaS0S0230000_47) {
        CommonEventHelper.mpAppendHostCookie(((CpUploadServiceImpl) aLambdaS0S0230000_47.l1).getAppContext(), ((CpUploadService.UploadTask) aLambdaS0S0230000_47.l0).getUrl(), "createUploadTask", aLambdaS0S0230000_47.z2, aLambdaS0S0230000_47.z3, aLambdaS0S0230000_47.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0230000_47 aLambdaS0S0230000_47) {
        CommonEventHelper.mpAppendHostCookie(((UnityUploadServiceImpl) aLambdaS0S0230000_47.l1).LIZ, ((CpUploadService.UploadTask) aLambdaS0S0230000_47.l0).getUrl(), "createUploadTask", aLambdaS0S0230000_47.z2, aLambdaS0S0230000_47.z3, aLambdaS0S0230000_47.z4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0230000_47(CpRequestServiceImpl cpRequestServiceImpl, HttpRequestTask httpRequestTask, boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.l1 = cpRequestServiceImpl;
        this.l0 = httpRequestTask;
        this.z2 = z;
        this.z3 = z2;
        this.z4 = z3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0230000_47(CpUploadServiceImpl cpUploadServiceImpl, CpUploadService.UploadTask uploadTask, boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.l1 = cpUploadServiceImpl;
        this.l0 = uploadTask;
        this.z2 = z;
        this.z3 = z2;
        this.z4 = z3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0230000_47(UnityUploadServiceImpl unityUploadServiceImpl, CpUploadService.UploadTask uploadTask, boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.l1 = unityUploadServiceImpl;
        this.l0 = uploadTask;
        this.z2 = z;
        this.z3 = z2;
        this.z4 = z3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0230000_47(CpDownloadServiceImpl cpDownloadServiceImpl, CpDownloadService.DownloadTask downloadTask, boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.l1 = cpDownloadServiceImpl;
        this.l0 = downloadTask;
        this.z2 = z;
        this.z3 = z2;
        this.z4 = z3;
    }
}
