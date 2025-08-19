package com.bytedance.ies.ugc.aweme.photos.detail.slides.utils;

import X.C145200aF;
import X.C1664690tJQ;
import X.C21629519e6;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aweme.ab.NoteRemoveExperiment;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        if (!C21629519e6.LJJJJI(aweme) || !CreateImageAlbumNoteFeedExperiment.getEnable()) {
            return false;
        }
        if (C145200aF.LIZ) {
            return true;
        }
        return LIZIZ(aweme);
    }

    @JvmStatic
    public static final int LIZJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            Integer numValueOf = Integer.valueOf(DuxWindowAdaptManager.LJI(null).LIZJ);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        return ScreenUtils.getScreenWidth(context);
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || !C21629519e6.LJJJJI(aweme) || NoteRemoveExperiment.LIZ() || !CreateImageAlbumNoteFeedExperiment.getEnable()) {
            return false;
        }
        if ((!AwemeUtilKt.isFromNotes(aweme) && (!C21629519e6.LJJIIZ(aweme) || !PoiCommentAsNoteExperiment.DotType.LIZ())) || aweme.isAd() || aweme.isStory()) {
            return false;
        }
        if ((C21629519e6.LJJJJ(aweme) && (!C21629519e6.LJJIIZ(aweme) || !PoiCommentAsNoteExperiment.DotType.LIZ())) || PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return false;
        }
        return true;
    }

    public static Integer LIZLLL(Aweme aweme, String str) {
        if (aweme == null || !C21629519e6.LJJJIL(aweme)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_play_data_");
        sb.append(str);
        C1664690tJQ c1664690tJQ = (C1664690tJQ) aweme.getOtherParam(StringBuilderCache.release(sb));
        if (c1664690tJQ == null) {
            return null;
        }
        return Integer.valueOf(c1664690tJQ.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04e3 A[PHI: r3
      0x04e3: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:205:0x03e9, B:248:0x04ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Type inference failed for: r0v139 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.ss.android.ugc.aweme.commercialize.log.IAdLogService] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [com.ss.android.ugc.aweme.feed.model.AwemeRawAd] */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r20v2, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r21, com.ss.ugc.aweme.TagBean r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, java.lang.String r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LJ(android.content.Context, com.ss.ugc.aweme.TagBean, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.view.View r11, int r12, int r13, int r14, int r15, float r16, com.bytedance.android.horizon.base.model.HorizonScaleType r17, int r18) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LJFF(android.view.View, int, int, int, int, float, com.bytedance.android.horizon.base.model.HorizonScaleType, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(android.view.View r7, int r8, int r9, int r10, int r11, int r12, float r13, com.bytedance.android.horizon.base.model.HorizonScaleType r14, int r15) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils.LJI(android.view.View, int, int, int, int, int, float, com.bytedance.android.horizon.base.model.HorizonScaleType, int):boolean");
    }
}
