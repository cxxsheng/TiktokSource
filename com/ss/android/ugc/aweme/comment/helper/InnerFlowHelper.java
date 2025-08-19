package com.ss.android.ugc.aweme.comment.helper;

import X.C1044620dBJ;
import X.C1051100dLl;
import X.C1051930dN6;
import X.C1051940dN7;
import X.C1051960dN9;
import X.C1051970dNA;
import X.C1051980dNB;
import X.C1052350dNm;
import X.C1055690dTA;
import X.InterfaceC1052820dOX;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.PortraitInputPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.CommentBugfixSettingsForImageEdit;
import com.ss.android.ugc.aweme.experiment.CommentEvaluationKeyboardExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class InnerFlowHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1055690dTA inputContext, int i) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        EvaluationKeyboardHelper.LIZLLL(3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i))));
        EvaluationKeyboardHelper.LJ(3, "previewevent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subEventType", Integer.valueOf(i))), inputContext.F);
        EventBusWrapper.post(new C1051100dLl(16, Integer.valueOf(i)));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.util.List] */
    public static void LIZJ(C1055690dTA inputContext, int i) {
        String str;
        int iHashCode;
        List<ImageModel> list;
        Emoji emoji;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        LIZIZ(inputContext, 2);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InputContent inputContentLJI = inputContext.LJI();
        String str2 = "IMAGE";
        if (inputContentLJI == null || (emoji = inputContentLJI.LJ) == null) {
            str = "IMAGE";
        } else {
            CommentImageStruct commentImageStruct = new CommentImageStruct();
            commentImageStruct.setCropUrl(emoji.getAnimateUrl());
            commentImageStruct.setOriginUrl(emoji.getAnimateUrl());
            commentImageStruct.setMediumUrl(emoji.getAnimateUrl());
            commentImageStruct.setThumbUrl(emoji.getAnimateUrl());
            objectRef.element = CollectionsKt__CollectionsJVMKt.listOf(commentImageStruct);
            str = "EMOJI";
        }
        InputContent inputContentLJI2 = inputContext.LJI();
        if (inputContentLJI2 != null && (list = inputContentLJI2.LJFF) != null) {
            objectRef.element = C1044620dBJ.LJI(list);
        } else {
            str2 = str;
        }
        ArrayList arrayList = null;
        final C1051930dN6 c1051930dN6 = new C1051930dN6(inputContext.b, null, inputContext.e, null, (List) objectRef.element, new ALambdaS855S0100000_24(inputContext, 300), null, null, str2, false, 0, false, null);
        List<CommentImageStruct> list2 = c1051930dN6.LJ;
        String strValueOf = null;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Object obj : list2) {
                Comment comment = new Comment();
                comment.setUser(AccountProxyService.userService().getCurUser());
                comment.setImageList(CollectionsKt__CollectionsJVMKt.listOf(obj));
                arrayList.add(comment);
            }
        }
        InterfaceC1052820dOX interfaceC1052820dOX = new InterfaceC1052820dOX() { // from class: com.ss.android.ugc.aweme.comment.helper.InnerFlowHelper$toFullPagePreviewFlow$intercept$1
            @Override // X.InterfaceC1052820dOX
            public final void LJIIJJI(Aweme aweme) {
            }

            @Override // X.InterfaceC1052820dOX
            public final void onStart() {
                KeyboardFragment keyboardFragment;
                KeyboardFragmentPanel keyboardFragmentPanel;
                CommentKeyboardFragmentPanel commentKeyboardFragmentPanel;
                PortraitKeyboardFragment portraitKeyboardFragment;
                Fragment fragmentFindFragmentByTag;
                KeyboardFragment keyboardFragment2;
                KeyboardFragmentPanel keyboardFragmentPanel2;
                CommentKeyboardFragmentPanel commentKeyboardFragmentPanel2;
                PortraitKeyboardFragment portraitKeyboardFragment2;
                Fragment fragment = c1051930dN6.LIZJ;
                if ((fragment instanceof PortraitKeyboardFragment) && (portraitKeyboardFragment2 = (PortraitKeyboardFragment) fragment) != null) {
                    PortraitInputPanel portraitInputPanel = portraitKeyboardFragment2.c;
                    Intrinsics.checkNotNull(portraitInputPanel);
                    if (portraitInputPanel != null) {
                        portraitInputPanel.hideKeyBoard();
                    }
                }
                if (CommentEvaluationKeyboardExperiment.LIZ() && (fragmentFindFragmentByTag = c1051930dN6.LIZ.getSupportFragmentManager().findFragmentByTag(KeyboardTag.EVALUATE.toString())) != null && (fragmentFindFragmentByTag instanceof KeyboardFragment) && (keyboardFragment2 = (KeyboardFragment) fragmentFindFragmentByTag) != null && (keyboardFragmentPanel2 = keyboardFragment2.k) != null && keyboardFragmentPanel2.isFragmentShowing() && (keyboardFragmentPanel2 instanceof CommentKeyboardFragmentPanel) && (commentKeyboardFragmentPanel2 = (CommentKeyboardFragmentPanel) keyboardFragmentPanel2) != null) {
                    commentKeyboardFragmentPanel2.getPanel();
                    commentKeyboardFragmentPanel2.hideKeyBoard();
                }
                Fragment fragmentFindFragmentByTag2 = c1051930dN6.LIZ.getSupportFragmentManager().findFragmentByTag("input");
                if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof PortraitKeyboardFragment) && (portraitKeyboardFragment = (PortraitKeyboardFragment) fragmentFindFragmentByTag2) != null && portraitKeyboardFragment.k) {
                    PortraitInputPanel portraitInputPanel2 = portraitKeyboardFragment.c;
                    Intrinsics.checkNotNull(portraitInputPanel2);
                    portraitInputPanel2.hideKeyBoard();
                }
                Fragment fragmentFindFragmentByTag3 = c1051930dN6.LIZ.getSupportFragmentManager().findFragmentByTag(KeyboardTag.COMMENT.toString());
                if (fragmentFindFragmentByTag3 != null && (fragmentFindFragmentByTag3 instanceof KeyboardFragment) && (keyboardFragment = (KeyboardFragment) fragmentFindFragmentByTag3) != null && (keyboardFragmentPanel = keyboardFragment.k) != null && keyboardFragmentPanel.isFragmentShowing() && (keyboardFragmentPanel instanceof CommentKeyboardFragmentPanel) && (commentKeyboardFragmentPanel = (CommentKeyboardFragmentPanel) keyboardFragmentPanel) != null) {
                    commentKeyboardFragmentPanel.getPanel();
                    commentKeyboardFragmentPanel.hideKeyBoard();
                }
            }

            @Override // X.InterfaceC1052820dOX
            public void onLifecycleEvent(Lifecycle.Event event) {
                C1052350dNm.onLifecycleEvent(this, event);
            }

            @Override // X.InterfaceC1052820dOX
            public final void LJIIJ(Aweme aweme) {
                MapModeKtxKt.runOnUiThread(this, 300L, new ALambdaS855S0100000_24(c1051930dN6, 301));
            }
        };
        C1051940dN7 c1051940dN7 = new C1051940dN7();
        C1051980dNB c1051980dNB = new C1051980dNB(c1051930dN6.LJI, arrayList, null, null, 12);
        String str3 = c1051930dN6.LJIIIIZZ;
        if (CommentBugfixSettingsForImageEdit.LIZ()) {
            CommentRoot<?> commentRoot = c1051930dN6.LIZLLL;
            if (commentRoot != null) {
                strValueOf = commentRoot.LIZ;
            }
        } else {
            Fragment fragment = c1051930dN6.LIZJ;
            if (fragment != null) {
                iHashCode = fragment.hashCode();
            } else {
                iHashCode = 0;
            }
            strValueOf = String.valueOf(iHashCode);
        }
        c1051940dN7.LIZLLL(c1051980dNB, new C1051960dN9(str3, true, i, 0, false, false, strValueOf, null, null, true, null, 6000));
        c1051940dN7.LIZIZ.f9034m = interfaceC1052820dOX;
        c1051940dN7.LJFF = interfaceC1052820dOX;
        c1051940dN7.LIZJ(new C1051970dNA(c1051930dN6.LIZ, null, null, null, Boolean.TRUE, null, false, 238));
    }

    public static void LIZ(CommentRoot commentRoot, String str, boolean z) {
        String str2;
        String uid;
        User userLIZIZ;
        String str3;
        String uid2;
        User userLIZIZ2;
        String strLJIILJJIL = null;
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            if (commentRoot != null) {
                str3 = commentRoot.LIZ;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            eventMapBuilderNewBuilder.appendParam("page", "cmt_input_box");
            if (commentRoot != null && (userLIZIZ2 = commentRoot.LIZIZ()) != null) {
                uid2 = userLIZIZ2.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid2);
            if (commentRoot != null && commentRoot.LIZIZ() != null) {
                strLJIILJJIL = C1044620dBJ.LJIILJJIL(commentRoot);
            }
            eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("preview_image_comment_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentPreviewFlowStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentPreviewFlowStatistics", "mobPreviewFlowShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", str);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str2);
        eventMapBuilderNewBuilder2.appendParam("page", "cmt_input_box");
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", uid);
        if (commentRoot != null && commentRoot.LIZIZ() != null) {
            strLJIILJJIL = C1044620dBJ.LJIILJJIL(commentRoot);
        }
        eventMapBuilderNewBuilder2.appendParam("is_author", strLJIILJJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("preview_image_comment_close", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentPreviewFlowStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentPreviewFlowStatistics", "mobPreviewFlowClose", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;)V", "0");
    }
}
