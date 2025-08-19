package com.ss.android.ugc.aweme.ad.feed.ad3dvideo;

import X.C21393618h9;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public interface IAdFeed3dVideoService {
    public static final Companion LIZ = Companion.LIZ;

    void LIZ(String str, List<String> list);

    DataSource LIZIZ(List list);

    C21393618h9 LIZJ(Context context, Fragment fragment, ViewGroup viewGroup);

    String LIZLLL(List<String> list);

    boolean LJ(Aweme aweme);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IAdFeed3dVideoService> LIZIZ = LazyKt__LazyJVMKt.lazy((IAdFeed3dVideoService$Companion$instance$2) new Function0<IAdFeed3dVideoService>() { // from class: com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService$Companion$instance$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IAdFeed3dVideoService invoke() {
                try {
                    return AdFeed3dVideoServiceImpl.LJFF();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.IAdFeed3dVideoService$Companion$instance$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });

        public static IAdFeed3dVideoService LIZ() {
            return LIZIZ.getValue();
        }
    }
}
