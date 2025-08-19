package com.ss.android.ugc.aweme.comment.commentinputmanager;

import X.C1035290cwG;
import X.C1044620dBJ;
import X.InterfaceC1049520dJD;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS2S3300000_9;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputManagerExtKt {
    public static final Callback LIZIZ() {
        return CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(198));
    }

    public static final EditComposerCompat LIZLLL(Fragment fragment, Function1<? super CameraCommentInputStruct, Unit> onCameraFinishCallback) {
        Intrinsics.checkNotNullParameter(onCameraFinishCallback, "onCameraFinishCallback");
        return CreationDslKt.editor(new ALambdaS485S0200000_12(fragment, (Fragment) onCameraFinishCallback, (Function1<? super CameraCommentInputStruct, Unit>) 57));
    }

    public static final BizDataCompat LIZ(String shootWay, String enterMethod, CommentVideoConfig commentVideoConfig) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(commentVideoConfig, "commentVideoConfig");
        return CreationDslKt.bizData(new ALambdaS34S2100000_12(shootWay, enterMethod, commentVideoConfig, 3));
    }

    public static final CameraComposer LIZJ(Context context, User user, CommentRoot<?> commentRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CreationDslKt.camera(new ALambdaS2S3300000_9("snap", (String) user, (User) UGCMonitor.TYPE_PHOTO, UGCMonitor.TYPE_VIDEO, (String) context, (Context) commentRoot, (CommentRoot<?>) 0));
    }

    public static final void LJ(InterfaceC1049520dJD interfaceC1049520dJD, String showEnterFrom, String actionType) {
        String enterFrom;
        String str;
        CommentRoot<?> group;
        Integer numValueOf;
        CommentRoot<?> group2;
        User userLIZIZ;
        CommentRoot<?> group3;
        User userLIZIZ2;
        CommentRoot<?> group4;
        Intrinsics.checkNotNullParameter(showEnterFrom, "showEnterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", showEnterFrom);
        String uid = null;
        if (interfaceC1049520dJD != null) {
            enterFrom = interfaceC1049520dJD.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (interfaceC1049520dJD != null && (group4 = interfaceC1049520dJD.getGroup()) != null) {
            str = group4.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        if (interfaceC1049520dJD != null) {
            CommentRoot<?> group5 = interfaceC1049520dJD.getGroup();
            if (group5 != null) {
                group5.LIZIZ();
            }
            group = interfaceC1049520dJD.getGroup();
        } else {
            group = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(group));
        if (interfaceC1049520dJD != null && (group3 = interfaceC1049520dJD.getGroup()) != null && (userLIZIZ2 = group3.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(C1035290cwG.LIZ(userLIZIZ2)));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        if (interfaceC1049520dJD != null && (group2 = interfaceC1049520dJD.getGroup()) != null && (userLIZIZ = group2.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_add_or_quit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt", "com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt", "mobAlterDialogAction", "(Lcom/ss/android/ugc/aweme/comment/commentinputmanager/ICommentInputManagerProxy;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJFF(Activity activity, CharSequence charSequence, List<? extends TextExtraStruct> list, CameraCommentInputStruct cameraCommentInputStruct) {
        Intent intentLIZIZ;
        Serializable serializableExtra;
        ArrayList<TextExtraStruct> arrayList;
        if (cameraCommentInputStruct != null) {
            intentLIZIZ = cameraCommentInputStruct.LIZIZ();
        } else {
            intentLIZIZ = null;
        }
        if (intentLIZIZ != null) {
            serializableExtra = intentLIZIZ.getSerializableExtra("args");
        } else {
            serializableExtra = null;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        CommentVideoModel commentVideoModel = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().getCommentVideoModel(serializableExtra);
        if (activity != null && intentLIZIZ != null && commentVideoModel != null) {
            commentVideoModel.setCommentContent(String.valueOf(charSequence));
            if (list != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            commentVideoModel.setCommentTextExtraList(arrayList);
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().setCommentVideoModel(serializableExtra, commentVideoModel);
            intentLIZIZ.putExtra("args", serializableExtra);
            intentLIZIZ.putExtra("comment_video_model", commentVideoModel);
            intentLIZIZ.putExtra("silent_publish", true);
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().silentPublish(activity, intentLIZIZ, CreationDslKt.publish(new ALambdaS896S0100000_12(cameraCommentInputStruct.LIZJ(), 172)), (BizData) null, (Callback) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[PHI: r7
      0x002b: PHI (r7v6 X.0dJD) = (r7v0 X.0dJD), (r7v7 X.0dJD) binds: [B:16:0x0029, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[PHI: r7
      0x0031: PHI (r7v5 X.0dJD) = (r7v0 X.0dJD), (r7v6 X.0dJD) binds: [B:16:0x0029, B:18:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039 A[PHI: r5 r7
      0x0039: PHI (r5v0 com.ss.android.ugc.aweme.comment.input.InputContent) = (r5v5 com.ss.android.ugc.aweme.comment.input.InputContent), (r5v7 com.ss.android.ugc.aweme.comment.input.InputContent) binds: [B:21:0x0037, B:18:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r7v1 X.0dJD) = (r7v5 X.0dJD), (r7v6 X.0dJD) binds: [B:21:0x0037, B:18:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d A[PHI: r5 r7
      0x003d: PHI (r5v3 com.ss.android.ugc.aweme.comment.input.InputContent) = (r5v0 com.ss.android.ugc.aweme.comment.input.InputContent), (r5v5 com.ss.android.ugc.aweme.comment.input.InputContent) binds: [B:23:0x003b, B:21:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r7v4 X.0dJD) = (r7v1 X.0dJD), (r7v5 X.0dJD) binds: [B:23:0x003b, B:21:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(X.C1055690dTA r11, final boolean r12, final boolean r13, final java.lang.String r14, X.InterfaceC1049520dJD r15, final kotlin.jvm.functions.Function0<kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt.LJI(X.0dTA, boolean, boolean, java.lang.String, X.0dJD, kotlin.jvm.functions.Function0):void");
    }
}
