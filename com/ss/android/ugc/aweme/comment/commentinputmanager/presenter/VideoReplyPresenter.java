package com.ss.android.ugc.aweme.comment.commentinputmanager.presenter;

import X.AbstractC1044100dAT;
import X.AbstractC1048610dHk;
import X.AbstractC1053660dPt;
import X.AbstractC1055280dSV;
import X.C1044110dAU;
import X.C1044620dBJ;
import X.C1045850dDI;
import X.C1047100dFJ;
import X.C1053220dPB;
import X.C1053310dPK;
import X.C1054440dR9;
import X.C1054450dRA;
import X.C1055130dSG;
import X.C1055240dSR;
import X.C1055440dSl;
import X.C1056400dUJ;
import X.C1063530dfo;
import X.C1068710doA;
import X.C1143070fk6;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052210dNY;
import X.InterfaceC1055120dSF;
import X.InterfaceC1055400dSh;
import X.InterfaceC1055490dSq;
import X.InterfaceC1055620dT3;
import X.InterfaceC1056080dTn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyChangeSetting;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentComposerExtensionsKt;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.util.VideoCommentHelper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.experiment.CameraSupportsCommentAndReply;
import com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS137S0110000_24;
import kotlin.jvm.internal.ALambdaS22S2200000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class VideoReplyPresenter extends AbstractC1055280dSV<AbstractC1048610dHk> implements InterfaceC1055620dT3 {
    public View f;
    public VideoReplyPresenter$onBind$1 g;
    public final Lazy h;
    public final Lazy i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter$onBind$1, com.ss.android.ugc.aweme.comment.services.OnKeyBoardService] */
    @Override // X.AbstractC1055280dSV
    public final void LIZJ() {
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        ?? r1 = new OnKeyBoardService() { // from class: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter$onBind$1
            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZ(boolean z) {
                InputContent inputContent = this.LIZ.c.u;
                if (inputContent != null && inputContent.LIZIZ()) {
                    VideoReplyPresenter videoReplyPresenter = this.LIZ;
                    CommentInputManagerExtKt.LJI(null, true, false, "click_camera", videoReplyPresenter.c.l, new ALambdaS137S0110000_24(videoReplyPresenter, z, 2));
                } else {
                    this.LIZ.YQ0(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
            public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    View view = this.LIZ.f;
                    if ((view instanceof FadeImageView) && view != null && view.getVisibility() == 0) {
                        View view2 = this.LIZ.f;
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.FadeImageView");
                        ImageView imageView = (ImageView) view2;
                        if (!((AbstractC1053660dPt) this.LIZ.a).f) {
                            imageView.setImageResource(R.drawable.__res_0x7f082b6d);
                            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse2));
                            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            return;
                        } else {
                            Context context = imageView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            imageView.setImageDrawable(CommentColorUtil.LIZIZ(context, R.drawable.__res_0x7f080836, CommentColorMode.MODE_LIGHT));
                            return;
                        }
                    }
                    return;
                }
                View view3 = this.LIZ.f;
                if (!(view3 instanceof FadeImageView) || view3 == null || view3.getVisibility() != 0) {
                    return;
                }
                View view4 = this.LIZ.f;
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.FadeImageView");
                ImageView imageView2 = (ImageView) view4;
                if (!((AbstractC1053660dPt) this.LIZ.a).f) {
                    imageView2.setImageResource(R.drawable.__res_0x7f082b6d);
                    DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView2.getContext(), R.color.TextReverse2));
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    Context context2 = imageView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    imageView2.setImageDrawable(CommentColorUtil.LIZIZ(context2, R.drawable.__res_0x7f080836, CommentColorMode.MODE_LIGHT));
                }
            }
        };
        this.g = r1;
        InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
        if (interfaceC1055400dSh != 0) {
            interfaceC1055400dSh.PL0(r1);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            iAVMobServiceProvideMobService.registerMobInterceptor((C1055240dSR) this.i.getValue());
        }
    }

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        InterfaceC1055400dSh interfaceC1055400dSh;
        VideoReplyPresenter$onBind$1 videoReplyPresenter$onBind$1 = this.g;
        if (videoReplyPresenter$onBind$1 != null && (interfaceC1055400dSh = this.c.C) != null) {
            interfaceC1055400dSh.hy(videoReplyPresenter$onBind$1);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            iAVMobServiceProvideMobService.unRegisterMobInterceptor((C1055240dSR) this.i.getValue());
        }
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.AbstractC1055280dSV
    public final void LJI(boolean z) {
        Gb(false);
    }

    @Override // X.InterfaceC1055620dT3
    public final void YQ0(boolean z) {
        Zf1("comment_click", z, null);
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        this.f = viewProvider.LIZ(this.b);
    }

    @Override // X.InterfaceC1055620dT3
    public final void pc(FadeImageView fadeImageView) {
        this.f = fadeImageView;
        if (fadeImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView, new ACListenerS40S0100000_2(this, 1612));
        }
    }

    @Override // X.InterfaceC1055620dT3
    public final void Gb(boolean z) {
        View view;
        C1045850dDI c1045850dDI;
        Comment comment;
        List<CommentImageStruct> imageList;
        Comment comment2;
        if (!CommentVideoReplyChangeSetting.LIZ() && this.f != null) {
            C1055130dSG c1055130dSG = this.c;
            if (!c1055130dSG.f) {
                Integer numLJFF = c1055130dSG.LJFF();
                if ((numLJFF != null && numLJFF.intValue() == 14) || C1068710doA.LIZIZ()) {
                    return;
                }
                C1045850dDI c1045850dDI2 = (C1045850dDI) this.h.getValue();
                int i = 0;
                if (c1045850dDI2 != null && c1045850dDI2.f) {
                    C1045850dDI c1045850dDI3 = (C1045850dDI) this.h.getValue();
                    if ((c1045850dDI3 == null || (comment2 = c1045850dDI3.j) == null || comment2.getAliasAweme() == null) && ((c1045850dDI = (C1045850dDI) this.h.getValue()) == null || (comment = c1045850dDI.j) == null || (imageList = comment.getImageList()) == null || imageList.isEmpty())) {
                        if (!z) {
                            return;
                        }
                    } else if (z) {
                        return;
                    }
                } else {
                    this.c.LJIIJJI();
                    Lazy lazy = VideoCommentHelper.LIZ;
                    if (CommentVideoCommentExperiment.LIZ()) {
                        return;
                    }
                }
                if (!C1047100dFJ.LJ(this.c.LJIIJJI()) && (view = this.f) != null) {
                    if (!z) {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoReplyPresenter(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1055620dT3.class, this);
        managerContext.F = this;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(managerContext, 268));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(managerContext, this, 22));
    }

    @Override // X.InterfaceC1055620dT3
    public final void Zf1(String commentEnterMethod, boolean z, VideoCommentPageParam videoCommentPageParam) {
        String str;
        String str2;
        InterfaceC1051350dMA commentTrackNode;
        User userLIZIZ;
        User user;
        String uid;
        InterfaceC1052210dNY interfaceC1052210dNYU31;
        MentionEditText mentionEditText;
        AbstractC1044100dAT abstractC1044100dAT;
        Intrinsics.checkNotNullParameter(commentEnterMethod, "commentEnterMethod");
        Fragment fragment = this.c.e;
        if (fragment != null && (abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044110dAU.class, fragment)) != null) {
            abstractC1044100dAT.LIZ(Boolean.TRUE);
        }
        InterfaceC1055120dSF interfaceC1055120dSF = this.c.B;
        int i = 0;
        if (interfaceC1055120dSF != null && interfaceC1055120dSF.Aj(this.f)) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ICommentService iCommentService = (ICommentService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICommentService.class));
            if (iCommentService != null && iCommentService.isRecording()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.finish();
                    return;
                }
                return;
            }
            if (this.c.LJIIJ() == null) {
                str = "video_reply";
            } else {
                str = "comment_reply";
            }
            if (TextUtils.equals("comment_click", commentEnterMethod)) {
                str2 = "click_button";
            } else {
                str2 = "press";
            }
            Comment commentLJIIJ = this.c.LJIIJ();
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            ActivityResultCaller activityResultCaller = this.c.e;
            String str3 = null;
            if (activityResultCaller != null && (activityResultCaller instanceof InterfaceC1056080dTn)) {
                InterfaceC1056080dTn interfaceC1056080dTn = (InterfaceC1056080dTn) activityResultCaller;
                if (interfaceC1056080dTn != null) {
                    interfaceC1056080dTn.Et(commentLJIIJ, str2);
                }
            } else {
                String str4 = C1143070fk6.LIZJ;
                if (commentRootLJIIJJI != null) {
                    str3 = commentRootLJIIJJI.LIZ;
                }
                C1054440dR9.LJIIJJI(new C1054450dRA(str4, str2, str3, "", 0, 0, C1044620dBJ.LJIIIZ(commentLJIIJ), "", commentRootLJIIJJI, "", commentLJIIJ, 2048));
            }
            CommentVideoModel commentVideoModelLIZ = CommentComposerExtensionsKt.LIZ(commentEnterMethod, z, false, this.c);
            if (commentVideoModelLIZ == null) {
                return;
            }
            CommentVideoConfig commentVideoConfig = new CommentVideoConfig();
            commentVideoConfig.setCommentVideoModel(commentVideoModelLIZ);
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay(str);
            builder.enterMethod(commentEnterMethod);
            builder.translationType(3);
            builder.commentVideoConfig(commentVideoConfig);
            builder.shootEnterMethod("comment_press");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_enter_detail_method", "comment_press");
            if (videoCommentPageParam != null) {
                commentTrackNode = videoCommentPageParam.getCommentTrackNode();
            } else {
                commentTrackNode = null;
            }
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, commentTrackNode, SupportedCmtTrackChainEvents.VIDEO_REPLY);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            builder.passThroughMobParams(mapBuilder);
            CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                userLIZIZ = commentRootLJIIJJI2.LIZIZ();
            } else {
                userLIZIZ = null;
            }
            Comment commentLJIIJ2 = this.c.LJIIJ();
            if (commentLJIIJ2 != null) {
                user = commentLJIIJ2.getUser();
            } else {
                user = null;
            }
            if (userLIZIZ != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                if (user != null && (user.getFollowStatus() == 2 || user.getFollowerStatus() == 1)) {
                    i = 1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"is_reply_fans\":\"");
                sb.append(i);
                sb.append("\"        }");
                builder.activityExtraJsonContent(StringBuilderCache.release(sb));
            }
            if (CameraSupportsCommentAndReply.LIZ() && this.c.LJIIJ() == null) {
                EditText editText = null;
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(this.c.getContext());
                asyncServiceAsyncSpi.execute(new ALambdaS22S2200000_24(this, str, commentEnterMethod, commentVideoConfig, 0));
                if (!Intrinsics.areEqual(this.c.f2863t, Boolean.TRUE)) {
                    C1055130dSG c1055130dSG = this.c;
                    InterfaceC1055400dSh interfaceC1055400dSh = c1055130dSG.C;
                    if (interfaceC1055400dSh != null) {
                        C1053310dPK c1053310dPK = new C1053310dPK();
                        c1053310dPK.LJIIIIZZ = "post_comment";
                        InterfaceC1055490dSq interfaceC1055490dSq = c1055130dSG.x;
                        if (interfaceC1055490dSq != null) {
                            editText = interfaceC1055490dSq.getEditText();
                        }
                        if ((editText instanceof MentionEditText) && (mentionEditText = (MentionEditText) editText) != null) {
                            c1053310dPK.LJIIIZ = CommentHelper.LIZLLL(this.c.getContext(), String.valueOf(mentionEditText.getText()), mentionEditText.getTextExtraStructList());
                        }
                        interfaceC1055400dSh.K7(new CommentMobParameters(c1053310dPK));
                    }
                } else {
                    InterfaceC1055400dSh interfaceC1055400dSh2 = this.c.C;
                    if (interfaceC1055400dSh2 != null && (interfaceC1052210dNYU31 = interfaceC1055400dSh2.U31()) != null) {
                        interfaceC1052210dNYU31.hideKeyBoard();
                    }
                }
            } else {
                AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS247S0300000_24(this, builder, commentVideoModelLIZ, 9));
                InterfaceC1055400dSh interfaceC1055400dSh3 = this.c.C;
                if (interfaceC1055400dSh3 != null) {
                    C1053310dPK c1053310dPK2 = new C1053310dPK();
                    c1053310dPK2.LJIIIIZZ = "post_comment";
                    c1053310dPK2.LJIIIZ = "";
                    interfaceC1055400dSh3.K7(new CommentMobParameters(c1053310dPK2));
                }
            }
            for (Map.Entry entry : ((LinkedHashMap) C1063530dfo.LIZIZ).entrySet()) {
                if (((Set) entry.getValue()).contains("detach_from_screen")) {
                    ((Set) entry.getValue()).add("jump_other_page");
                }
            }
        }
    }
}
