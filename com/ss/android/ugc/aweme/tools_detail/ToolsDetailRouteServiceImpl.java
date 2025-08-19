package com.ss.android.ugc.aweme.tools_detail;

import X.C1338530kpM;
import X.C1342780kwD;
import X.C1342790kwE;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ToolsDetailRouteServiceImpl implements ToolsDetailRouteService {
    public static volatile ToolsDetailRouteServiceImpl LIZJ;
    public final C1338530kpM LIZ = new C1338530kpM();
    public final C1338530kpM LIZIZ = new C1338530kpM();

    public static ToolsDetailRouteServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (ToolsDetailRouteServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ToolsDetailRouteServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static ToolsDetailRouteService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ToolsDetailRouteService.class, false);
        if (serviceFromMap != null) {
            return (ToolsDetailRouteService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LJ(Bundle bundle) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1338530kpM c1338530kpM = this.LIZ;
        if (System.currentTimeMillis() - c1338530kpM.LIZ > 600) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) validTopActivity;
            } else {
                fragmentActivity = null;
            }
            HalfStickerPropDetailFragment.Companion.getClass();
            HalfStickerPropDetailFragment halfStickerPropDetailFragmentLIZ = C1342790kwE.LIZ(bundle, null);
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(halfStickerPropDetailFragmentLIZ, "sticker_prop_detail_fragment_tag");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            c1338530kpM.LIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZJ(Bundle bundle, Function0<Unit> function0) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1338530kpM c1338530kpM = this.LIZIZ;
        if (System.currentTimeMillis() - c1338530kpM.LIZ > 600) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) validTopActivity;
            } else {
                fragmentActivity = null;
            }
            HalfMovieDetailFragment.Companion.getClass();
            HalfMovieDetailFragment halfMovieDetailFragmentLIZ = C1342780kwD.LIZ(bundle, function0);
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(halfMovieDetailFragmentLIZ, "movie_detail_fragment_tag");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            c1338530kpM.LIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZ(Context context, Aweme aweme, String image_template_id, String str, String enterFrom, String groupId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(image_template_id, "image_template_id");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//image/template/detail");
        smartRouteBuildRoute.withParam("image_template_id", image_template_id);
        smartRouteBuildRoute.withParam("image_template_model", str);
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("group_id", groupId);
        smartRouteBuildRoute.withParam("author_id", aweme.getAuthorUid());
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0191 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0199 A[PHI: r4
      0x0199: PHI (r4v31 java.lang.String) = (r4v30 java.lang.String), (r4v37 java.lang.String) binds: [B:107:0x018f, B:110:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0273 A[Catch: JSONException -> 0x0279, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0279, blocks: (B:158:0x025e, B:160:0x0273), top: B:237:0x025e }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1DWR] */
    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r24, com.ss.android.ugc.aweme.feed.model.Aweme r25, android.os.Bundle r26, java.lang.String r27, java.lang.String r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, android.os.Bundle, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZLLL(Context context, String mvId, String enterFrom, String groupId, int i, String str, int i2, String mvSource, int i3, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        C1338530kpM c1338530kpM = this.LIZIZ;
        if (System.currentTimeMillis() - c1338530kpM.LIZ > 600) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//movie/detail");
            smartRouteBuildRoute.withParam("mv_id", mvId);
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            smartRouteBuildRoute.withParam("group_id", groupId);
            smartRouteBuildRoute.withParam("type", i);
            smartRouteBuildRoute.withParam("mv_type", i);
            smartRouteBuildRoute.withParam("new_selected_type", str);
            smartRouteBuildRoute.withParam("mv_source", mvSource);
            smartRouteBuildRoute.withParam("is_dynamic_template", i3);
            smartRouteBuildRoute.withParam("template_transition_path", str2);
            smartRouteBuildRoute.open(i2);
            c1338530kpM.LIZ = System.currentTimeMillis();
        }
    }
}
