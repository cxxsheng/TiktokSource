package dmt.av.video.superentrance;

import X.C2261011DUy;
import X.C2317371Fga;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.global.config.settings.pojo.SuperEntranceConfig;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SuperEntranceServiceImpl implements ISuperEntranceService {
    public static final Lazy<SuperEntranceServiceImpl> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(724));
    public final C2261011DUy LIZ = new C2261011DUy();

    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    public final boolean isSuperEntranceResReady() {
        String videoMd5;
        String loopVideoMd5;
        Effect effect;
        String str = SuperEntranceResProvide.LIZIZ;
        if (FileUtils.LIZJ(str)) {
            SuperEntranceConfig superEntranceConfigLIZJ = SuperEntranceResProvide.LIZJ();
            String unzipPath = "";
            if (superEntranceConfigLIZJ == null || (videoMd5 = superEntranceConfigLIZJ.getVideoMd5()) == null) {
                videoMd5 = "";
            }
            if (!SuperEntranceResProvide.LIZ(str, videoMd5)) {
                String str2 = SuperEntranceResProvide.LIZJ;
                if (FileUtils.LIZJ(str2)) {
                    SuperEntranceConfig superEntranceConfigLIZJ2 = SuperEntranceResProvide.LIZJ();
                    if (superEntranceConfigLIZJ2 == null || (loopVideoMd5 = superEntranceConfigLIZJ2.getLoopVideoMd5()) == null) {
                        loopVideoMd5 = "";
                    }
                    if (!SuperEntranceResProvide.LIZ(str2, loopVideoMd5) && FileUtils.LIZJ(SuperEntranceResProvide.LIZLLL) && FileUtils.LIZJ(SuperEntranceResProvide.LJ)) {
                        String string = SuperEntranceResProvide.LJFF.LIZ.getString("super_entrance_effect", "");
                        if (!TextUtils.isEmpty(string) && (effect = (Effect) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, string, Effect.class)) != null) {
                            unzipPath = effect.getUnzipPath();
                        }
                        if (FileUtils.LIZJ(unzipPath)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0184  */
    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void preDownloadSuperEntranceRes(android.content.Context r20) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.av.video.superentrance.SuperEntranceServiceImpl.preDownloadSuperEntranceRes(android.content.Context):void");
    }

    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    public final void setSuperEntranceRecordClicked(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LIZ.storeBoolean("clicked_plus_entracne", z);
    }
}
