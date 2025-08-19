package com.ss.android.ugc.aweme.comment.settings;

import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C10W6;
import X.C1975607hn;
import X.C21629519e6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentControlUtil {
    public static final CommentControlUtil LIZ = new CommentControlUtil();

    @JvmStatic
    public static final int LIZJ(Aweme aweme) {
        CommentPermissionInfo commentPermissionInfo;
        if (aweme != null && (commentPermissionInfo = aweme.commentPermissionInfo) != null) {
            return commentPermissionInfo.commentPermissionStatus;
        }
        return 0;
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (aweme != null && !aweme.isCmtSwt() && !CommonAdDataBaseUtils.LJJIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Aweme aweme) {
        User author;
        if (aweme == null || aweme.getAuthor() == null || !C21629519e6.LJJJJLL(aweme) || (author = aweme.getAuthor()) == null || author.getCommentSetting() != 0 || aweme.getCommentSetting() == 3) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        User author;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (awemeLIZIZ == null || awemeLIZIZ.getAuthor() == null || (author = awemeLIZIZ.getAuthor()) == null) {
            return false;
        }
        if (author.getCommentSetting() != 3 && awemeLIZIZ.getCommentSetting() != 3) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        User author;
        String str = null;
        if (CommentEvaluatePageBuildExp.LIZ()) {
            if (commentRoot != null) {
                str = commentRoot.LIZIZ;
            }
            if (Intrinsics.areEqual(str, "1201")) {
                return true;
            }
        }
        if (commentRoot == null || (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) == null || awemeLIZIZ.getAuthor() == null || (author = awemeLIZIZ.getAuthor()) == null) {
            return true;
        }
        int commentSetting = author.getCommentSetting();
        if (AccountService.LIZLLL().userService().isMe(author.getUid())) {
            if (commentSetting != 3 && awemeLIZIZ.getCommentSetting() != 3) {
                return true;
            }
            return false;
        }
        if (commentSetting == 0) {
            return true;
        }
        if (commentSetting == 1) {
            C1975607hn.LIZ.getClass();
            if (C1975607hn.LIZ(awemeLIZIZ)) {
                return true;
            }
        } else if (commentSetting == 2) {
            C1975607hn.LIZ.getClass();
            User author2 = awemeLIZIZ.getAuthor();
            if (author2 != null && author2.getFollowStatus() == 1) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(CommentRoot<?> commentRoot) {
        int iLIZJ;
        String str;
        Aweme awemeLIZIZ = null;
        if (CommentEvaluatePageBuildExp.LIZ()) {
            if (commentRoot != null) {
                str = commentRoot.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "1201")) {
                return true;
            }
        }
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        }
        if (C21629519e6.LJJJJLL(awemeLIZIZ) || awemeLIZIZ == null || (iLIZJ = LIZJ(awemeLIZIZ)) == 0) {
            return true;
        }
        if (iLIZJ != 1) {
            if (iLIZJ != 2) {
                if (iLIZJ != 3) {
                    return true;
                }
                return false;
            }
            return C10W6.LJIIJ(awemeLIZIZ.getAuthor());
        }
        return C10W6.LJIILL(awemeLIZIZ.getAuthor());
    }

    public static boolean LJII(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        boolean z;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(commentRoot, (CommentRoot<?>) 342);
        if (commentRoot != null && !C1052020dNF.LJIILJJIL(commentRoot)) {
            z = true;
        } else {
            z = false;
        }
        if (videoCommentPageParam != null && videoCommentPageParam.isEnableComment()) {
            if (z || ((Boolean) aLambdaS855S0100000_24.invoke()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(CommentRoot<?> commentRoot, String str) throws Resources.NotFoundException {
        Aweme awemeLIZIZ;
        Integer numValueOf = null;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && !LJ(commentRoot)) {
            final String strLIZ = CommentHelper.LIZ(Integer.valueOf(LIZJ(awemeLIZIZ)));
            if (!TextUtils.isEmpty(str)) {
                String aid = awemeLIZIZ.getAid();
                String authorUid = awemeLIZIZ.getAuthorUid();
                User author = awemeLIZIZ.getAuthor();
                if (author != null) {
                    numValueOf = Integer.valueOf(author.getFollowStatus());
                }
                String strValueOf = String.valueOf(numValueOf);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf);
                C1044620dBJ.LIZ(MiPushCommandMessage.KEY_REASON, strLIZ, eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_fail_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendCommentFailToastShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CommentControlUtil_checkCommentPermission_handler");
            transmitHandler.post(new Runnable() { // from class: X.07px
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), strLIZ).show();
                }
            });
            C1052230dNa.LIZ("checkCommentPermission=false");
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIIIIZZ(int i, Context context, String str) {
        if (context == null) {
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setTitle(i);
        builder.setMessage(str);
        builder.setPositiveButton(R.string.__res_0x7f110ec2, new DialogInterface.OnClickListener() { // from class: X.0dPH
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
            }
        });
        builder.create().showDefaultDialog().setCancelable(false);
    }
}
