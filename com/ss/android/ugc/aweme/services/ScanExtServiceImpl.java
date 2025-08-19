package com.ss.android.ugc.aweme.services;

import X.C0RLU;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C698520RLj;
import X.InterfaceC698510RLi;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class ScanExtServiceImpl implements IScanExtService {
    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<List<ScanHistory>> getScanHistory() {
        return C2268221DjV.LIZ().LJLJJLL().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<Unit> deleteScanHistory(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return C2268221DjV.LIZ().LJLJJLL().LIZIZ(ids);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void routeToSearchResultPage(Activity activity, IScanExtService.Builder builder, ScanHistory scanHistory, IScanExtService.MobBuilder mobBuilder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(scanHistory, "scanHistory");
        Intrinsics.checkNotNullParameter(mobBuilder, "mobBuilder");
        C698520RLj.LIZJ(activity, builder, scanHistory, mobBuilder, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void handleQRCode(FragmentActivity activity, Object result, boolean z, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C2317371Fga.LJJIII.LJLJJLL().LJI(activity, result, enterFrom, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void publishScanHistory(Activity activity, ScanHistory history, String str, Parcelable parcelable, boolean z) {
        ShortVideoContext shortVideoContext;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(history, "history");
        if (parcelable instanceof ShortVideoContext) {
            shortVideoContext = (ShortVideoContext) parcelable;
        } else {
            shortVideoContext = null;
        }
        C0RLU.LIZ().LIZIZ();
        String str2 = ScanMobHelper.LJI;
        String srcImage = history.getSrcImage();
        if (srcImage != null && !StringsKt__StringsKt.isBlank(srcImage)) {
            InterfaceC698510RLi interfaceC698510RLiLJLJJLL = C2268221DjV.LIZ().LJLJJLL();
            String srcImage2 = history.getSrcImage();
            Intrinsics.checkNotNull(srcImage2);
            interfaceC698510RLiLJLJJLL.LIZLLL(activity, srcImage2, str2, str, history.getCrops(), shortVideoContext, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<ArrayList<?>> scanOnlyQRCode(FragmentActivity activity, String str, String enterFrom, String enterMethod, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if ((str == null || str.length() == 0) && bitmap == null) {
            return null;
        }
        return C2317371Fga.LJJIII.LJLJJLL().LJFF(activity, str, enterFrom, enterMethod, bitmap, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<Unit> scanQRCode(FragmentActivity activity, String str, String enterFrom, String enterMethod, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if ((str == null || str.length() == 0) && bitmap == null) {
            return null;
        }
        return C2317371Fga.LJJIII.LJLJJLL().LJII(activity, str, enterFrom, enterMethod, bitmap, z);
    }
}
