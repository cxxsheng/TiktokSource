package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import X.C081900Cg;
import X.C1037980d0b;
import X.C1043750d9u;
import X.C1050390dKc;
import X.C1050820dLJ;
import X.C1051930dN6;
import X.C1051940dN7;
import X.C1051960dN9;
import X.C1051970dNA;
import X.C1051980dNB;
import X.C1052020dNF;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1059590dZS;
import X.C1065530dj2;
import X.InterfaceC1048380dHN;
import X.InterfaceC1049520dJD;
import X.InterfaceC1052820dOX;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.helper.InnerFlowHelper;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.PortraitInputPanel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageLiveVideoStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.experiment.CommentBugfixSettingsForImageEdit;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class EmojiGifHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Emoji emoji) {
        if (emoji != null) {
            if (emoji.getStickerType() == 11) {
                if (emoji instanceof XEmoji) {
                    return ((XEmoji) emoji).getXmojiId();
                }
                if (emoji == null) {
                    return "";
                }
            }
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl != null) {
                return animateUrl.getUri();
            }
            return "";
        }
        return "";
    }

    public static void LIZIZ(C1050390dKc commentActionViewModel, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(commentActionViewModel, "commentActionViewModel");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (z) {
            if (!commentActionViewModel.v) {
                commentActionViewModel.w.remove(aid);
                commentActionViewModel.Yk1(aid);
                new Pair(0, 0);
                return;
            }
            return;
        }
        commentActionViewModel.Yk1(aid);
        commentActionViewModel.v = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.util.ArrayList] */
    public static void LIZJ(C1055690dTA inputContext, int i, ImageView imageView) {
        Fragment commentListFragment;
        String str;
        String str2;
        FeedPlayerContext feedPlayerContext;
        C1043750d9u c1043750d9uLIZIZ;
        Object feedPlayerContext2;
        FeedPlayerContext feedPlayerContext3;
        Boolean boolValueOf;
        List arrayList;
        boolean z;
        int iHashCode;
        String strValueOf;
        FragmentManager childFragmentManager;
        int iHashCode2;
        FragmentActivity activity;
        C1055130dSG c1055130dSGYd;
        List<ImageModel> list;
        boolean z2;
        Emoji emoji;
        UrlModel originUrl;
        Integer width;
        UrlModel originUrl2;
        Integer height;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        InputFunctionConfig inputFunctionConfig = inputContext.A;
        if (inputFunctionConfig != null && inputFunctionConfig.isPreviewFlowDisabled()) {
            return;
        }
        Lazy lazy = CommentListPageRouter.LIZIZ;
        InterfaceC1048380dHN interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, CommentListPageRouter.LIZJ(inputContext.b));
        ImageView imageView2 = null;
        if (interfaceC1048380dHN != null) {
            commentListFragment = interfaceC1048380dHN.getCommentListFragment();
        } else {
            commentListFragment = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InputContent inputContentLJI = inputContext.LJI();
        String str3 = "IMAGE";
        if (inputContentLJI == null || (emoji = inputContentLJI.LJ) == null) {
            str = "IMAGE";
        } else {
            CommentImageStruct commentImageStruct = new CommentImageStruct();
            commentImageStruct.setCropUrl(emoji.getAnimateUrl());
            commentImageStruct.setOriginUrl(emoji.getAnimateUrl());
            commentImageStruct.setMediumUrl(emoji.getAnimateUrl());
            commentImageStruct.setThumbUrl(emoji.getAnimateUrl());
            UrlModel originUrl3 = commentImageStruct.getOriginUrl();
            if (originUrl3 != null && C081900Cg.LIZ && (originUrl = commentImageStruct.getOriginUrl()) != null && (width = originUrl.getWidth()) != null && width.intValue() == 0 && (originUrl2 = commentImageStruct.getOriginUrl()) != null && (height = originUrl2.getHeight()) != null && height.intValue() == 0) {
                originUrl3.setWidth(Integer.valueOf(emoji.getWidth()));
                originUrl3.setHeight(Integer.valueOf(emoji.getHeight()));
            }
            objectRef.element = CollectionsKt__CollectionsJVMKt.listOf(commentImageStruct);
            str = "EMOJI";
        }
        InputContent inputContentLJI2 = inputContext.LJI();
        if (inputContentLJI2 != null && (list = inputContentLJI2.LJFF) != null) {
            ?? arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ImageModel imageModel : list) {
                Intrinsics.checkNotNullParameter(imageModel, "<this>");
                CommentImageStruct commentImageStruct2 = new CommentImageStruct();
                commentImageStruct2.setOriginUrl(imageModel);
                commentImageStruct2.setCropUrl(imageModel);
                commentImageStruct2.setMediumUrl(imageModel);
                commentImageStruct2.setThumbUrl(imageModel);
                if (CommentFeatureSettingsForPreviewEdit.LIZ()) {
                    UrlModel originLiveVideo = imageModel.getOriginLiveVideo();
                    if (originLiveVideo != null) {
                        CommentImageLiveVideoStruct commentImageLiveVideoStruct = new CommentImageLiveVideoStruct();
                        commentImageLiveVideoStruct.setUrlList(originLiveVideo.getUrlList());
                        commentImageStruct2.setLiveVideo(commentImageLiveVideoStruct);
                    }
                    if (imageModel.getLiveVideo() == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    commentImageStruct2.setStatic(z2);
                } else {
                    UrlModel liveVideo = imageModel.getLiveVideo();
                    if (liveVideo != null) {
                        CommentImageLiveVideoStruct commentImageLiveVideoStruct2 = new CommentImageLiveVideoStruct();
                        commentImageLiveVideoStruct2.setUrlList(liveVideo.getUrlList());
                        commentImageStruct2.setLiveVideo(commentImageLiveVideoStruct2);
                    }
                }
                String uri = imageModel.getUri();
                if (uri != null && uri.length() != 0) {
                    commentImageStruct2.setUploadProgress(100);
                } else {
                    commentImageStruct2.setUploadProgress(0);
                }
                arrayList2.add(commentImageStruct2);
            }
            objectRef.element = arrayList2;
            if (CommentFeatureSettingsForPreviewEdit.LIZ() && list.get(0).getOriginLiveVideo() != null) {
                str3 = "LIVE_PHOTO";
            }
            str = str3;
        }
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(inputContext, 312);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        CommentRoot<?> commentRoot = inputContext.d;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(iAwemeServiceLJIJI.getAwemeById(str2));
        FragmentActivity fragmentActivity = inputContext.b;
        Fragment fragment = inputContext.e;
        List list2 = (List) objectRef.element;
        String str4 = inputContext.q;
        InterfaceC1049520dJD interfaceC1049520dJD = inputContext.B;
        if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null) {
            feedPlayerContext = c1055130dSGYd.q;
        } else {
            feedPlayerContext = null;
        }
        final C1051930dN6 c1051930dN6 = new C1051930dN6(fragmentActivity, commentListFragment, fragment, commentRootLIZ, list2, aLambdaS855S0100000_24, str4, feedPlayerContext, str, inputContext.f, i, inputContext.f2864J, imageView);
        FragmentActivity fragmentActivity2 = c1051930dN6.LIZ;
        Fragment fragment2 = c1051930dN6.LIZIZ;
        CommentRoot<?> commentRoot2 = c1051930dN6.LIZLLL;
        Comment comment = new Comment();
        comment.setUser(AccountProxyService.userService().getCurUser());
        comment.setImageList(c1051930dN6.LJ);
        if (fragment2 != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment2);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(fragmentActivity2);
        }
        VideoCommentPageParam value = c1043750d9uLIZIZ.b.getValue();
        if (value != null) {
            feedPlayerContext2 = value.getFeedPlayerContext();
        } else {
            feedPlayerContext2 = null;
        }
        if ((!(feedPlayerContext2 instanceof FeedPlayerContext) || (feedPlayerContext3 = (FeedPlayerContext) feedPlayerContext2) == null) && (feedPlayerContext3 = c1051930dN6.LJII) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(feedPlayerContext3.LJIJJLI(C1052020dNF.LIZIZ(commentRoot2)));
        }
        c1043750d9uLIZIZ.T = boolValueOf;
        c1043750d9uLIZIZ.U = System.currentTimeMillis();
        InterfaceC1052820dOX interfaceC1052820dOX = new InterfaceC1052820dOX() { // from class: X.0dNX
            @Override // X.InterfaceC1052820dOX
            public final void LJIIJJI(Aweme aweme) {
            }

            @Override // X.InterfaceC1052820dOX
            public final void onStart() {
                KeyboardFragment keyboardFragment;
                KeyboardFragmentPanel keyboardFragmentPanel;
                CommentKeyboardFragmentPanel commentKeyboardFragmentPanel;
                PortraitKeyboardFragment portraitKeyboardFragment;
                PortraitKeyboardFragment portraitKeyboardFragment2;
                C1051930dN6 c1051930dN62 = c1051930dN6;
                InnerFlowHelper.LIZ(c1051930dN62.LIZLLL, c1051930dN62.LJI, true);
                Fragment fragment3 = c1051930dN6.LIZJ;
                if ((fragment3 instanceof PortraitKeyboardFragment) && (portraitKeyboardFragment2 = (PortraitKeyboardFragment) fragment3) != null) {
                    PortraitInputPanel portraitInputPanel = portraitKeyboardFragment2.c;
                    Intrinsics.checkNotNull(portraitInputPanel);
                    if (portraitInputPanel != null) {
                        portraitInputPanel.hideKeyBoard();
                    }
                }
                Fragment fragmentFindFragmentByTag = c1051930dN6.LIZ.getSupportFragmentManager().findFragmentByTag("input");
                if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof PortraitKeyboardFragment) && (portraitKeyboardFragment = (PortraitKeyboardFragment) fragmentFindFragmentByTag) != null && portraitKeyboardFragment.k) {
                    PortraitInputPanel portraitInputPanel2 = portraitKeyboardFragment.c;
                    Intrinsics.checkNotNull(portraitInputPanel2);
                    portraitInputPanel2.hideKeyBoard();
                }
                Fragment fragmentFindFragmentByTag2 = c1051930dN6.LIZ.getSupportFragmentManager().findFragmentByTag(KeyboardTag.COMMENT.toString());
                if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof KeyboardFragment) && (keyboardFragment = (KeyboardFragment) fragmentFindFragmentByTag2) != null && (keyboardFragmentPanel = keyboardFragment.k) != null && keyboardFragmentPanel.isFragmentShowing() && (keyboardFragmentPanel instanceof CommentKeyboardFragmentPanel) && (commentKeyboardFragmentPanel = (CommentKeyboardFragmentPanel) keyboardFragmentPanel) != null) {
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
                C1051930dN6 c1051930dN62 = c1051930dN6;
                InnerFlowHelper.LIZ(c1051930dN62.LIZLLL, c1051930dN62.LJI, false);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "InnerFlowHelper$toCommentFeed$intercept$1_onExit");
                final C1051930dN6 c1051930dN63 = c1051930dN6;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0dNj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1051930dN63.LJFF.invoke();
                    }
                }, 300L);
            }
        };
        C1059590dZS c1059590dZS = new C1059590dZS(C1052020dNF.LIZIZ(c1051930dN6.LIZLLL), feedPlayerContext3);
        Fragment fragment3 = null;
        for (Fragment parentFragment = c1051930dN6.LIZJ; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof DialogFragment) {
                fragment3 = parentFragment;
            }
        }
        C1051940dN7 c1051940dN7 = new C1051940dN7();
        String str5 = c1051930dN6.LJI;
        List<CommentImageStruct> imageList = comment.getImageList();
        if (imageList != null && imageList.size() == 1) {
            arrayList = CollectionsKt__CollectionsJVMKt.listOf(comment);
        } else {
            List<CommentImageStruct> imageList2 = comment.getImageList();
            if (imageList2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList2, 10));
                for (Object obj : imageList2) {
                    Comment comment2 = new Comment();
                    comment2.setUser(comment.getUser());
                    comment2.setImageList(CollectionsKt__CollectionsJVMKt.listOf(obj));
                    arrayList.add(comment2);
                }
            } else {
                arrayList = 0;
            }
        }
        C1051980dNB c1051980dNB = new C1051980dNB(str5, arrayList, null, "preview_image_comment", 4);
        String str6 = c1051930dN6.LJIIIIZZ;
        int i2 = c1051930dN6.LJIIJ;
        List<CommentImageStruct> imageList3 = comment.getImageList();
        if (imageList3 != null && imageList3.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (CommentBugfixSettingsForImageEdit.LIZ()) {
            Fragment fragment4 = c1051930dN6.LIZJ;
            if (fragment4 != null && (activity = fragment4.getActivity()) != null) {
                iHashCode2 = activity.hashCode();
            } else {
                iHashCode2 = 0;
            }
            strValueOf = String.valueOf(iHashCode2);
        } else {
            Fragment fragment5 = c1051930dN6.LIZJ;
            if (fragment5 != null) {
                iHashCode = fragment5.hashCode();
            } else {
                iHashCode = 0;
            }
            strValueOf = String.valueOf(iHashCode);
        }
        c1051940dN7.LIZLLL(c1051980dNB, new C1051960dN9(str6, true, i2, 0, false, z, strValueOf, c1051930dN6.LIZLLL, null, false, null, 7728));
        CommentFeedFragment commentFeedFragment = c1051940dN7.LIZIZ;
        commentFeedFragment.f9034m = interfaceC1052820dOX;
        c1051940dN7.LJFF = interfaceC1052820dOX;
        commentFeedFragment.n = c1059590dZS;
        c1051940dN7.LJI = c1059590dZS;
        FragmentActivity fragmentActivity3 = c1051930dN6.LIZ;
        boolean z3 = c1051930dN6.LJIIIZ;
        if (fragment3 != null) {
            childFragmentManager = fragment3.getChildFragmentManager();
        } else {
            childFragmentManager = null;
        }
        boolean z4 = c1051930dN6.LJIIJJI;
        if (C1065530dj2.LIZ()) {
            imageView2 = c1051930dN6.LJIIL;
        }
        c1051940dN7.LIZJ(new C1051970dNA(fragmentActivity3, Integer.valueOf(R.id.d_s_res_0x7f0a205e), Boolean.valueOf(z3), childFragmentManager, null, imageView2, z4, 80));
    }
}
