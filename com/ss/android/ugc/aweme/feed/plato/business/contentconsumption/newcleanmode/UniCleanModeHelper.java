package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C2248551Css;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class UniCleanModeHelper {
    public static volatile long LIZ = -1;
    public static volatile String LIZIZ = "";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(358));

    public static void LIZLLL(FragmentActivity fragmentActivity, String str, boolean z) {
        List listListOf;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "widget_uni_clean_mode");
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LJFF = false;
        if (C2248551Css.LIZIZ.LJIILL()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.iff));
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.y9_));
        }
        cleanModeCommand.LJIIIIZZ(CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.duo))));
        CleanModeService.INSTANCE.toggleCleanMode(fragmentActivity, str, cleanModeCommand);
    }

    public static void LIZ(FragmentActivity fragmentActivity, String str, String exitMethod, Aweme aweme) {
        String str2 = str;
        LIZLLL(fragmentActivity, str2, false);
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        if (LIZ != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
            LIZ = -1L;
            LIZJ(str2, LIZIZ, exitMethod, "2", aweme, jCurrentTimeMillis, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "clearMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper.LIZ = r0
            java.lang.String r3 = ""
            if (r10 != 0) goto Lb7
            r0 = r3
        L10:
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper.LIZIZ = r0
            java.lang.String r5 = "enter_clear_screen_mode"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r9 != 0) goto L1b
            r9 = r3
        L1b:
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r9)
            java.lang.String r0 = "enter_method"
            r4.appendParam(r0, r10)
            if (r8 == 0) goto L2d
            java.lang.String r1 = r8.getAid()
            if (r1 != 0) goto L2e
        L2d:
            r1 = r3
        L2e:
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r1)
            if (r8 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.getUid()
            if (r1 != 0) goto L42
        L41:
            r1 = r3
        L42:
            java.lang.String r0 = "author_id"
            r4.appendParam(r0, r1)
            java.lang.String r0 = "clear_mode"
            r4.appendParam(r0, r11)
            r2 = 1
            if (r8 == 0) goto Lb5
            boolean r0 = X.C1693080u3D.LJIIZILJ(r8)
            if (r0 != r2) goto Laa
            java.lang.String r1 = r8.getSeriesId()
        L59:
            java.lang.String r0 = "ce_content_id"
            r4.appendParam(r0, r1)
            if (r8 == 0) goto L68
            boolean r0 = X.C1693080u3D.LJIIZILJ(r8)
            if (r0 != r2) goto La1
            java.lang.String r3 = "playlet"
        L68:
            java.lang.String r0 = "ce_content_type"
            r4.appendParam(r0, r3)
            X.0u5g r0 = X.C1694610u5g.LIZIZ
            java.lang.String r1 = r0.LJIIL(r8)
            java.lang.String r0 = "ce_contentsale_type"
            r4.appendParam(r0, r1)
            if (r8 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.model.Video r0 = r8.getVideo()
            if (r0 == 0) goto L8f
            int r0 = r0.getDuration()
            if (r0 <= 0) goto L8f
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r0
            java.lang.String r0 = "item_duration"
            r4.appendParam(r0, r2)
        L8f:
            java.util.Map r6 = r4.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper"
            java.lang.String r9 = "mobEnterCleanMode"
            java.lang.String r10 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        La1:
            boolean r0 = r8.isMixAweme()
            if (r0 != r2) goto L68
            java.lang.String r3 = "compilation"
            goto L68
        Laa:
            boolean r0 = r8.isMixAweme()
            if (r0 != r2) goto Lb5
            java.lang.String r1 = r8.getMixId()
            goto L59
        Lb5:
            r1 = r3
            goto L59
        Lb7:
            r0 = r10
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, long r11, java.lang.Integer r13) {
        /*
            java.lang.String r0 = "clearMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = -1
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper.LIZ = r0
            java.lang.String r5 = "quit_clear_screen_mode"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = ""
            if (r6 != 0) goto L14
            r6 = r1
        L14:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r6)
            if (r7 != 0) goto L1c
            r7 = r1
        L1c:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "exit_method"
            r2.appendParam(r0, r8)
            if (r10 == 0) goto L2e
            java.lang.String r3 = r10.getAid()
            if (r3 != 0) goto L2f
        L2e:
            r3 = r1
        L2f:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r3)
            if (r10 == 0) goto L42
            com.ss.android.ugc.aweme.profile.model.User r0 = r10.getAuthor()
            if (r0 == 0) goto L42
            java.lang.String r3 = r0.getUid()
            if (r3 != 0) goto L43
        L42:
            r3 = r1
        L43:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "clear_mode"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r11)
            java.lang.String r0 = "slide_degree"
            r2.appendParam(r0, r13)
            r4 = 1
            if (r10 == 0) goto Lc0
            boolean r0 = X.C1693080u3D.LJIIZILJ(r10)
            if (r0 != r4) goto Lb5
            java.lang.String r3 = r10.getSeriesId()
        L64:
            java.lang.String r0 = "ce_content_id"
            r2.appendParam(r0, r3)
            if (r10 == 0) goto L73
            boolean r0 = X.C1693080u3D.LJIIZILJ(r10)
            if (r0 != r4) goto Lac
            java.lang.String r1 = "playlet"
        L73:
            java.lang.String r0 = "ce_content_type"
            r2.appendParam(r0, r1)
            X.0u5g r0 = X.C1694610u5g.LIZIZ
            java.lang.String r1 = r0.LJIIL(r10)
            java.lang.String r0 = "ce_contentsale_type"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.Video r0 = r10.getVideo()
            if (r0 == 0) goto L9a
            int r0 = r0.getDuration()
            if (r0 <= 0) goto L9a
            long r3 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            java.lang.String r0 = "item_duration"
            r2.appendParam(r0, r3)
        L9a:
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper"
            java.lang.String r9 = "mobExitCleanMode"
            java.lang.String r10 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;JLjava/lang/Integer;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        Lac:
            boolean r0 = r10.isMixAweme()
            if (r0 != r4) goto L73
            java.lang.String r1 = "compilation"
            goto L73
        Lb5:
            boolean r0 = r10.isMixAweme()
            if (r0 != r4) goto Lc0
            java.lang.String r3 = r10.getMixId()
            goto L64
        Lc0:
            r3 = r1
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeHelper.LIZJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, long, java.lang.Integer):void");
    }
}
