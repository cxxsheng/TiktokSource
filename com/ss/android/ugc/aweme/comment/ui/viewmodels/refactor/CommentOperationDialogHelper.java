package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C0VSS;
import X.C1037980d0b;
import X.C1038580d1Z;
import X.C1043750d9u;
import X.C1050770dLE;
import X.C1052020dNF;
import X.C1062810dee;
import X.C16EO;
import X.InterfaceC1050680dL5;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentDualAlignmentLoginActionExp;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentOperationDialogHelper;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentVHHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentOperationDialogHelper {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final C1043750d9u LIZJ;
    public final Lazy LIZLLL;
    public CommentRoot<?> LJ;
    public VideoCommentPageParam LJFF;
    public final Lazy LJI;

    public final String LIZ() {
        VideoCommentPageParam videoCommentPageParamLIZIZ = LIZIZ();
        if (videoCommentPageParamLIZIZ != null) {
            return videoCommentPageParamLIZIZ.getGroupId();
        }
        return null;
    }

    public final VideoCommentPageParam LIZIZ() {
        VideoCommentPageParam videoCommentPageParam = this.LJFF;
        if (videoCommentPageParam == null) {
            return this.LIZJ.b.getValue();
        }
        return videoCommentPageParam;
    }

    public CommentOperationDialogHelper(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LIZJ = c1043750d9uLIZIZ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 395));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(212));
    }

    public final void LIZJ(final Comment comment, final boolean z, final Function1<? super CommentActionParams, Unit> function1) {
        String eventType;
        boolean z2;
        CommentLongPanelCustomParam customItem;
        BravoCommengLongPanelConfig bravoLongPanelConfig;
        BravoCommengLongPanelConfig bravoLongPanelConfig2;
        String eventType2;
        Map<String, Object> extra;
        Map<String, Object> extra2;
        Map<String, Object> extra3;
        boolean z3;
        String eventType3;
        String eventType4;
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivity = this.LIZ;
        boolean z4 = true;
        CommentListScene sceneId = null;
        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
        audioCommentPlayStateModel.LJIIJJI();
        audioCommentPlayStateModel.LJIIIZ("jump_other_page");
        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
        String str = "";
        if (!AccountProxyService.userService().isLogin()) {
            String string = this.LIZ.getString(R.string.__res_0x7f111618);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (CommentDualAlignmentLoginActionExp.LIZ() && !((CommentOrientationViewModel) this.LIZLLL.getValue()).dl1() && !((CommentOrientationViewModel) this.LIZLLL.getValue()).e) {
                FragmentActivity fragmentActivity2 = this.LIZ;
                VideoCommentPageParam videoCommentPageParamLIZIZ = LIZIZ();
                if (videoCommentPageParamLIZIZ != null && (eventType4 = videoCommentPageParamLIZIZ.getEventType()) != null) {
                    str = eventType4;
                }
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                c0vss.LIZ.putString("group_id", LIZ());
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(LIZ()));
                AccountProxyService.showLogin(fragmentActivity2, str, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dLA
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LIZJ(comment, z, function1);
                    }
                });
                return;
            }
            FragmentActivity fragmentActivity3 = this.LIZ;
            VideoCommentPageParam videoCommentPageParamLIZIZ2 = LIZIZ();
            if (videoCommentPageParamLIZIZ2 != null && (eventType3 = videoCommentPageParamLIZIZ2.getEventType()) != null) {
                str = eventType3;
            }
            C0VSS c0vss2 = new C0VSS();
            c0vss2.LIZ.putString("login_title", string);
            c0vss2.LIZ.putString("group_id", LIZ());
            c0vss2.LIZ.putString("log_pb", C16EO.LJIJ(LIZ()));
            AccountProxyService.showLogin(fragmentActivity3, str, "reply_comment", c0vss2.LIZ);
            return;
        }
        final CommentActionParams commentActionParams = new CommentActionParams(this.LIZ);
        commentActionParams.LJIIJ = BtmSDK.INSTANCE.getPageId(PageFinder.via(this.LIZIZ));
        commentActionParams.LJI = this.LJ;
        commentActionParams.LJIIIIZZ = comment;
        C1043750d9u c1043750d9u = this.LIZJ;
        String cid = comment.getCid();
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.LIZ;
        }
        boolean z5 = c1043750d9u.Yk1(lifecycleOwner, cid) instanceof CommentItemViewState;
        commentActionParams.LJII = this.LIZIZ;
        VideoCommentPageParam videoCommentPageParamLIZIZ3 = LIZIZ();
        CommentRoot<?> commentRoot = this.LJ;
        if (commentRoot != null && C1052020dNF.LJIILLIIL(commentRoot) && videoCommentPageParamLIZIZ3 != null && (extra3 = videoCommentPageParamLIZIZ3.getExtra()) != null) {
            CommentRoot<?> commentRoot2 = this.LJ;
            if (commentRoot2 != null) {
                z3 = commentRoot2.LIZJ instanceof HotSpotCardGroupData;
            } else {
                z3 = false;
            }
            extra3.put("trending_cmt_card_level", C1062810dee.LIZJ(comment, z3));
        }
        VideoCommentPageParam videoCommentPageParamLIZIZ4 = LIZIZ();
        if (videoCommentPageParamLIZIZ4 != null) {
            eventType = videoCommentPageParamLIZIZ4.getEventType();
        } else {
            eventType = null;
        }
        if (TextUtils.equals(eventType, "comment_board")) {
            if (videoCommentPageParamLIZIZ3 != null && (extra2 = videoCommentPageParamLIZIZ3.getExtra()) != null) {
                extra2.put("is_pic_inflow", ProfileManager.VERSION);
            }
            if (C1038580d1Z.LIZIZ() && videoCommentPageParamLIZIZ3 != null && (extra = videoCommentPageParamLIZIZ3.getExtra()) != null) {
                extra.put("inflow_icon_position", "bottom");
            }
        }
        commentActionParams.LJIIL = videoCommentPageParamLIZIZ3;
        if (!((CommentOrientationViewModel) this.LIZLLL.getValue()).dl1() && !((CommentOrientationViewModel) this.LIZLLL.getValue()).e) {
            z2 = false;
        } else {
            z2 = true;
        }
        commentActionParams.LJIIJJI = z2;
        VideoCommentPageParam videoCommentPageParamLIZIZ5 = LIZIZ();
        if (videoCommentPageParamLIZIZ5 != null && (eventType2 = videoCommentPageParamLIZIZ5.getEventType()) != null) {
            str = eventType2;
        }
        commentActionParams.LJIIIZ = str;
        commentActionParams.LJIILIIL = z;
        VideoCommentPageParam videoCommentPageParamLIZIZ6 = LIZIZ();
        if (videoCommentPageParamLIZIZ6 != null && (bravoLongPanelConfig2 = videoCommentPageParamLIZIZ6.getBravoLongPanelConfig()) != null) {
            customItem = bravoLongPanelConfig2.getCustomItem();
        } else {
            customItem = null;
        }
        commentActionParams.LJIJI = customItem;
        VideoCommentPageParam videoCommentPageParamLIZIZ7 = LIZIZ();
        if (videoCommentPageParamLIZIZ7 != null && (bravoLongPanelConfig = videoCommentPageParamLIZIZ7.getBravoLongPanelConfig()) != null) {
            sceneId = bravoLongPanelConfig.getSceneId();
        }
        if (sceneId != CommentListScene.HYBRID) {
            z4 = false;
        }
        commentActionParams.LJIIZILJ = z4;
        if (function1 != null) {
            function1.invoke(commentActionParams);
        }
        ((C1050770dLE) this.LJI.getValue()).LIZ(commentActionParams, new InterfaceC1050680dL5() { // from class: X.0dL6
            @Override // X.InterfaceC1050680dL5
            public final InterfaceC1064850dhw LIZ() {
                final CommentOperationDialogHelper commentOperationDialogHelper = this;
                commentOperationDialogHelper.getClass();
                return new InterfaceC1064850dhw() { // from class: X.0dL8
                    @Override // X.InterfaceC1064850dhw
                    public final void LIZ(CommentActionParams commentActionParams2) {
                        InterfaceC1050720dL9 interfaceC1050720dL9;
                        C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(commentOperationDialogHelper.LIZIZ);
                        if (c1036530cyGLIZ != null && (interfaceC1050720dL9 = c1036530cyGLIZ.e) != null) {
                            interfaceC1050720dL9.onPanelShow();
                        }
                    }

                    @Override // X.InterfaceC1064850dhw
                    public final void LIZIZ(CommentActionParams commentActionParams2) {
                        InterfaceC1050720dL9 interfaceC1050720dL9;
                        C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(commentOperationDialogHelper.LIZIZ);
                        if (c1036530cyGLIZ != null && (interfaceC1050720dL9 = c1036530cyGLIZ.e) != null) {
                            interfaceC1050720dL9.LIZ();
                        }
                    }
                };
            }

            @Override // X.InterfaceC1050680dL5
            public final InterfaceC1050660dL3 LIZIZ(final String tag, String str2) {
                InterfaceC1050720dL9 interfaceC1050720dL9;
                Intrinsics.checkNotNullParameter(tag, "tag");
                VideoCommentPageParam videoCommentPageParam = commentActionParams.LJIIL;
                if (videoCommentPageParam != null && videoCommentPageParam.isInFlowExposedShare()) {
                    this.getClass();
                    if (TextUtils.equals(tag, "delete")) {
                        C1047990dGk.LIZJ = new C1047980dGj(comment, tag);
                        Fragment fragment = this.LIZIZ;
                        if (fragment instanceof CommentFeedFragment) {
                            CommentFeedFragment commentFeedFragment = (CommentFeedFragment) fragment;
                            if (commentFeedFragment != null) {
                                commentFeedFragment.uV(false, false);
                            }
                            return null;
                        }
                        commentActionParams.LJFF.finish();
                        return null;
                    }
                }
                VideoCommentPageParam videoCommentPageParamLIZIZ8 = this.LIZIZ();
                if (videoCommentPageParamLIZIZ8 != null) {
                    videoCommentPageParamLIZIZ8.setDoLongClickActionInner(TextUtils.equals(commentActionParams.LJIIIZ, "comment_board"));
                }
                C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(this.LIZIZ);
                if (c1036530cyGLIZ != null && (interfaceC1050720dL9 = c1036530cyGLIZ.e) != null) {
                    interfaceC1050720dL9.LIZIZ(tag, str2);
                }
                final CommentOperationDialogHelper commentOperationDialogHelper = this;
                final Comment comment2 = comment;
                commentOperationDialogHelper.getClass();
                return new InterfaceC1050660dL3() { // from class: X.0dL7
                    @Override // X.InterfaceC1050660dL3
                    public final void LIZ(int i, CommentActionParams actionParams) {
                        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                        if (Intrinsics.areEqual(tag, "delete")) {
                            CommentOperationDialogHelper commentOperationDialogHelper2 = commentOperationDialogHelper;
                            CommentVHHelper.LIZJ(commentOperationDialogHelper2.LIZ, commentOperationDialogHelper2.LIZJ, comment2);
                        }
                    }
                };
            }
        });
    }
}
