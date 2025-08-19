package com.ss.android.ugc.aweme.comment.capture;

import X.C1044620dBJ;
import X.C1051420dMH;
import X.C1051480dMN;
import X.C1053000dOp;
import X.C112J;
import X.C112K;
import X.InterfaceC1880970ywG;
import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class CommentScreenshotPopviewManager {
    public static boolean LIZLLL;
    public static C1051480dMN LJ;
    public static CommentScreenshotPopviewManager$tryRefreshData$1 LJFF;
    public static String LJI;
    public static CountDownTimer LJIIIIZZ;
    public static final CommentScreenshotPopviewManager LIZ = new CommentScreenshotPopviewManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(71));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(70));
    public static long LJII = 300;

    public static void LIZJ() {
        C1053000dOp.LJI("CommentScreenshot: cancel popview");
        CountDownTimer countDownTimer = LJIIIIZZ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        LJIIIIZZ = null;
        PopViewManager.LIZ(CommentScreenshotPopViewTrigger.LIZ);
    }

    static {
        final Application application = ApplicationHolder.getApplication();
        if (application != null) {
            InterfaceC1880970ywG interfaceC1880970ywG = new InterfaceC1880970ywG() { // from class: X.0dYq
                @Override // X.InterfaceC1880970ywG
                public final Application getApplication() {
                    return application;
                }
            };
            FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
            fileAdapterUtils.getClass();
            FileAdapterUtils.LJII.setValue(fileAdapterUtils, FileAdapterUtils.LIZIZ[3], interfaceC1880970ywG);
        }
    }

    public static void LIZIZ(C1051420dMH c1051420dMH) {
        String str;
        FragmentActivity fragmentActivity = c1051420dMH.LIZ;
        Fragment fragment = c1051420dMH.LIZIZ;
        C1051480dMN c1051480dMN = LJ;
        if (c1051480dMN != null && (str = c1051480dMN.LIZIZ) != null) {
            if (!new File(str).exists()) {
                C1053000dOp.LJI("CommentScreenshot: trigger popview failed, file does not exist");
                return;
            }
            View view = c1051420dMH.LIZJ;
            if (view != null && view.isShown()) {
                C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, fragmentActivity, fragment);
                PopViewManager.LJIIIIZZ(c112jLIZ.LIZIZ, new String[]{"comment_screenshot_anchor"}, new ALambdaS855S0100000_24(c1051420dMH, 262));
                PopViewManager.LJIIIIZZ(c112jLIZ.LIZIZ, new String[]{"popview_context"}, new ALambdaS855S0100000_24(c1051420dMH, 263));
                PopViewManager.LJIIJJI(c112jLIZ, CommentScreenshotPopViewTrigger.LIZ);
                return;
            }
            C1053000dOp.LJI("CommentScreenshot: trigger popview failed, anchor view is not showing");
        }
    }

    public static void LIZ(CommentRoot commentRoot, String str, String str2) {
        String str3;
        String str4;
        String uid;
        User userLIZIZ;
        if (TextUtils.equals(str2, "show")) {
            str3 = "screenshot_cmt_bubble_show";
        } else {
            str3 = "screenshot_cmt_bubble_fadeout";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String strLJIILJJIL = null;
        if (commentRoot != null) {
            str4 = commentRoot.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null && commentRoot.LIZIZ() != null) {
            strLJIILJJIL = C1044620dBJ.LJIILJJIL(commentRoot);
        }
        eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager", "com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager", "mobBubbleShowOrDismiss", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", "0");
    }
}
