package com.ss.android.ugc.aweme.friends.utils;

import X.C0VVO;
import X.C19302610Wv;
import X.C19512111Fk;
import X.InterfaceC19302810Wx;
import Y.ACListenerS552S0100000_28;
import Y.ACListenerS560S0100000_38;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment;
import com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UnDoubleFollowWrapper implements InterfaceC19302810Wx {
    public static final UnDoubleFollowWrapper INSTANCE = new UnDoubleFollowWrapper();
    public static final Set<String> notSeeHimDialogShowPages = SetsKt__SetsKt.setOf((Object[]) new String[]{"following", "fans", "message_fans", "video_like_list", "others_homepage", "clean_following", "other_following", "other_fans", "compilation_detail"});

    private final boolean showNotSeeHimItem(String str) {
        return CollectionsKt___CollectionsKt.contains(notSeeHimDialogShowPages, str);
    }

    private final boolean shouldShowOptCancelFollowDialog(String str) {
        if (!Intrinsics.areEqual(str, "video_like_list") && !Intrinsics.areEqual(str, "video_play_list") && !Intrinsics.areEqual(str, "video_favourite_list")) {
            return false;
        }
        return true;
    }

    private final void mobToastFollowCancel(C19302610Wv c19302610Wv) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c19302610Wv.LIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", c19302610Wv.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", c19302610Wv.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toast_follow_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper", "com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper", "mobToastFollowCancel", "(Lcom/ss/android/ugc/aweme/friends/UnDoubleFollowDialogMobParams;)V", "0");
    }

    public final void mobQuiteFollowCancel(C19302610Wv c19302610Wv) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c19302610Wv.LIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", c19302610Wv.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", c19302610Wv.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_follow_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper", "com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper", "mobQuiteFollowCancel", "(Lcom/ss/android/ugc/aweme/friends/UnDoubleFollowDialogMobParams;)V", "0");
    }

    @Override // X.InterfaceC19302810Wx
    public void wrapWithAlterDialog(Context context, User user, C19302610Wv c19302610Wv, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(task, "task");
        wrapWithAlterDialog(false, context, user, c19302610Wv, task);
    }

    @Override // X.InterfaceC19302810Wx
    public void wrapWithAlterDialog(boolean z, Context context, User user, final C19302610Wv c19302610Wv, Function0<Unit> task) {
        String str;
        String str2;
        TextView textView;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(task, "task");
        if (user.getFollowStatus() == 2 && !z) {
            String str5 = null;
            if (c19302610Wv != null) {
                str = c19302610Wv.LIZ;
            } else {
                str = null;
            }
            String str6 = "";
            if (shouldShowOptCancelFollowDialog(str)) {
                CancelDoubleFollowDialogFragment.Builder builder = new CancelDoubleFollowDialogFragment.Builder(user);
                builder.LIZLLL = task;
                if (c19302610Wv != null && (str4 = c19302610Wv.LIZ) != null) {
                    str6 = str4;
                }
                builder.LIZIZ = str6;
                if (c19302610Wv != null) {
                    str5 = c19302610Wv.LIZIZ;
                }
                builder.LJ = str5;
                builder.LJFF = false;
                CancelDoubleFollowDialogFragment cancelDoubleFollowDialogFragment = new CancelDoubleFollowDialogFragment(builder);
                Activity activityLIZ = C0VVO.LIZ(context);
                Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) activityLIZ).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                cancelDoubleFollowDialogFragment.show(supportFragmentManager, "CancelDoubleFollowDialogFragment");
            } else {
                C19512111Fk.LIZIZ.getBlockService().LIZIZ();
                if (c19302610Wv != null) {
                    str2 = c19302610Wv.LIZ;
                } else {
                    str2 = null;
                }
                if (showNotSeeHimItem(str2)) {
                    CancelDoubleFollowDialogFragment.Builder builder2 = new CancelDoubleFollowDialogFragment.Builder(user);
                    builder2.LIZLLL = task;
                    if (c19302610Wv != null && (str3 = c19302610Wv.LIZ) != null) {
                        str6 = str3;
                    }
                    builder2.LIZIZ = str6;
                    if (c19302610Wv != null) {
                        str5 = c19302610Wv.LIZIZ;
                    }
                    builder2.LJ = str5;
                    CancelDoubleFollowDialogFragment cancelDoubleFollowDialogFragment2 = new CancelDoubleFollowDialogFragment(builder2);
                    Activity activityLIZ2 = C0VVO.LIZ(context);
                    Intrinsics.checkNotNull(activityLIZ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager2 = ((FragmentActivity) activityLIZ2).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                    cancelDoubleFollowDialogFragment2.show(supportFragmentManager2, "CancelDoubleFollowDialogFragment");
                } else {
                    DmtDialog.Builder builder3 = new DmtDialog.Builder(context);
                    builder3.setTitle(R.string.__res_0x7f11b4b0);
                    builder3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.10Ww
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            C19302610Wv c19302610Wv2 = c19302610Wv;
                            if (c19302610Wv2 != null) {
                                UnDoubleFollowWrapper.INSTANCE.mobQuiteFollowCancel(c19302610Wv2);
                            }
                        }
                    });
                    builder3.setNegativeButton(R.string.__res_0x7f1108d8, new ACListenerS560S0100000_38(c19302610Wv, 1));
                    builder3.setPositiveButton(R.string.__res_0x7f11b5cf, new ACListenerS552S0100000_28(task, 6));
                    Dialog dialogShowDmtDialog = builder3.create().showDmtDialog();
                    View viewFindViewById = dialogShowDmtDialog.findViewById(R.id.tv_right);
                    if ((viewFindViewById instanceof TextView) && (textView = (TextView) viewFindViewById) != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601e7));
                    }
                    if (dialogShowDmtDialog.findViewById(R.id.tv_content) != null) {
                        dialogShowDmtDialog.findViewById(R.id.tv_content).setVisibility(8);
                    }
                }
            }
            if (c19302610Wv != null) {
                INSTANCE.mobToastFollowCancel(c19302610Wv);
                return;
            }
            return;
        }
        task.invoke();
    }
}
