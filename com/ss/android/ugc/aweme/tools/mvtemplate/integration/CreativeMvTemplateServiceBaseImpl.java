package com.ss.android.ugc.aweme.tools.mvtemplate.integration;

import X.C432630Gr4;
import X.C708550Rk2;
import com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class CreativeMvTemplateServiceBaseImpl implements ICreativeMvTemplateService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1095));

    @Override // com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService
    public final String cutSameSDKVersion() {
        return C432630Gr4.LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService
    public final String LIZ() {
        String strLIZ = C708550Rk2.LIZ("contact_video");
        Intrinsics.checkNotNullExpressionValue(strLIZ, "createMvThemeDir(...)");
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService
    public final ICreativeMvTemplateService.IMvThemeUtil LIZJ() {
        return (ICreativeMvTemplateService.IMvThemeUtil) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService
    public final void LIZIZ(String str, List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        PhotoMvGoNextHelper.LIZ.getClass();
        PhotoMvGoNextHelper.LIZIZ(str, items);
    }

    public static void LIZLLL(File[] fileArr, Set set) {
        if (fileArr != null && fileArr.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArr);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.exists()) {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNull(absolutePath);
                    if (absolutePath.length() == 0) {
                        return;
                    }
                    if (file.isFile() && !set.contains(absolutePath)) {
                        FileHelper.LJIJJ(absolutePath);
                    }
                }
            }
        }
    }
}
