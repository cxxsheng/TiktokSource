package com.ss.android.ugc.aweme.ml.video.chapter;

import X.C2337208z1;
import X.InterfaceC1684230tow;
import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterRepeatSeekBarDrawer;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterSeekBarDrawer;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public interface ChapterService {
    public static final Companion Companion = Companion.LIZ;

    Triple<Aweme, Integer, Integer> LIZ();

    void LIZIZ(Aweme aweme);

    void LIZJ(String str);

    void LIZLLL(Aweme aweme, InterfaceC1684230tow interfaceC1684230tow);

    void LJ(String str, List<? extends ChapterInfo> list, String str2, Integer num, String str3, Function2<? super Boolean, ? super Integer, Unit> function2);

    boolean LJFF(int i, String str);

    void LJI(Integer num, VideoItemParams videoItemParams);

    void LJII(int i, boolean z);

    void LJIIIIZZ(String str);

    long LJIIIZ();

    boolean LJIIJ(float f);

    ChapterRepeatSeekBarDrawer LJIIJJI(C2337208z1 c2337208z1);

    boolean LJIIL(int i);

    ChapterSeekBarDrawer LJIILIIL();

    void LJIILJJIL(int i, int i2, String str, HashMap map);

    int LJIILL(String str);

    void loadChapterGuidePic(Function0<String> function0, Function1<? super Uri, Unit> function1);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        @JvmStatic
        public final ChapterService get() {
            ChapterService chapterServiceLJIILLIIL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ChapterService.class, false);
            if (serviceFromMap != null) {
                chapterServiceLJIILLIIL = (ChapterService) serviceFromMap;
            } else {
                chapterServiceLJIILLIIL = ChapterServiceImpl.LJIILLIIL();
            }
            Intrinsics.checkNotNullExpressionValue(chapterServiceLJIILLIIL, "getService(...)");
            return chapterServiceLJIILLIIL;
        }
    }
}
