package com.ss.android.ugc.aweme.mix.publish;

import X.C20842216aP;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension;
import com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService;
import com.ss.android.ugc.aweme.services.publish.AddCompilationPublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCompilationHelperService implements IAddCompilationHelperService {
    public static volatile AddCompilationHelperService LIZ;

    public static AddCompilationHelperService LJ() {
        if (LIZ == null) {
            synchronized (AddCompilationHelperService.class) {
                if (LIZ == null) {
                    LIZ = new AddCompilationHelperService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final PublishCallback LIZIZ() {
        return new AddCompilationPublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final IAVPublishExtension<AddCompilationPublishModel> LIZJ() {
        return new AddCompilationPublishExtension();
    }

    public static IAddCompilationHelperService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAddCompilationHelperService.class, false);
        if (serviceFromMap != null) {
            return (IAddCompilationHelperService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final void LIZ(Aweme aweme, FragmentManager fragmentManager, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C20842216aP c20842216aP = CompilationCollectionListDialog.Companion;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        c20842216aP.getClass();
        C20842216aP.LIZ(fragmentManager, enterFrom, aweme, mapEmptyMap);
    }
}
