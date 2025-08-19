package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat;

import X.C0O3W;
import X.C1036370cy0;
import X.C1041280d5v;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1042140d7J;
import X.C1047110dFK;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1056580dUb;
import X.C1056590dUc;
import X.C1056600dUd;
import X.C1056610dUe;
import X.C10W6;
import X.C21629519e6;
import X.InterfaceC1049000dIN;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049550dJG;
import X.InterfaceC1058160dX9;
import X.InterfaceC1839630xra;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishGroupChatExperiment;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.GroupChatModule;
import com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupChatModule extends BaseCmtInputModule<C1056590dUc, C1056580dUb> implements InterfaceC1049000dIN {

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<DialogInterface> f8986m;

    @Override // X.InterfaceC1049000dIN
    public final boolean LI0() {
        if (this.f8986m != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1049000dIN
    public final void Sx0() {
        TV0(null);
    }

    public final void LJJIJ() {
        int iLJIILLIIL = CommentServiceImpl.LLLL().LJIILLIIL(this.e.b);
        IExternalGroupService groupService = IMProxy.get().getGroupService();
        C1056610dUe c1056610dUe = new C1056610dUe();
        String str = this.e.q;
        if (str == null) {
            str = "";
        }
        c1056610dUe.LIZ.LIZ = str;
        c1056610dUe.LIZ.LIZIZ = "comment_plus";
        boolean zLJ = C1041280d5v.LJ(this.e.g);
        C1056600dUd c1056600dUd = c1056610dUe.LIZ;
        c1056600dUd.LIZJ = zLJ;
        c1056600dUd.LIZLLL = iLJIILLIIL;
        c1056600dUd.LJ = new InterfaceC1839630xra() { // from class: X.0dSx
            @Override // X.InterfaceC1839630xra
            public final void LIZJ() {
                this.LIZ.f8986m = null;
            }

            @Override // X.InterfaceC1839630xra
            public final void LIZ(DialogInterface dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                this.LIZ.f8986m = new WeakReference<>(dialog);
            }

            @Override // X.InterfaceC1839630xra
            public final void LIZIZ(C1055570dSy data) {
                String aid;
                DialogInterface dialogInterface;
                Intrinsics.checkNotNullParameter(data, "data");
                GroupChatModule groupChatModule = this.LIZ;
                CommentGroupChatModel commentGroupChatModel = new CommentGroupChatModel();
                commentGroupChatModel.setConversationId(data.LIZ);
                commentGroupChatModel.setConversationShortId(Long.valueOf(data.LIZIZ));
                commentGroupChatModel.setGroupName(data.LIZLLL);
                groupChatModule.TV0(commentGroupChatModel);
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.LIZ.e.d);
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                } else {
                    aid = null;
                }
                String str2 = data.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("conversation_id", str2);
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("select_cmt_share_group", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobSelectCMTShareGroup", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                WeakReference<DialogInterface> weakReference = this.LIZ.f8986m;
                if (weakReference != null && (dialogInterface = weakReference.get()) != null) {
                    dialogInterface.dismiss();
                }
                this.LIZ.f8986m = null;
            }
        };
        groupService.LIZIZ(c1056600dUd);
    }

    @Override // X.InterfaceC1049000dIN
    public final void onClick() {
        InputContent inputContentNa;
        C1055690dTA c1055690dTA = this.e;
        if (c1055690dTA.h) {
            c1055690dTA.LJIIL(true);
        }
        final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 217);
        InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
        if (interfaceC1049520dJD != null && (inputContentNa = interfaceC1049520dJD.Na()) != null && inputContentNa.LIZIZ()) {
            C1055690dTA c1055690dTA2 = this.e;
            CommentInputManagerExtKt.LJI(c1055690dTA2, false, false, "click_group", c1055690dTA2.B, new ALambdaS832S0100000_1(aLambdaS908S0100000_24, (Function1<? super Boolean, Unit>) 129));
        } else {
            C1055690dTA c1055690dTA3 = this.e;
            if (c1055690dTA3.h) {
                InterfaceC1049550dJG.LLZLLIL.getClass();
                InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA3);
                if (interfaceC1049550dJGLIZ != null) {
                    interfaceC1049550dJGLIZ.openKeyboard(false, 0L, true);
                }
                FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.01UE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS908S0100000_24.invoke(Boolean.FALSE);
                    }
                }, 200L);
            } else {
                aLambdaS908S0100000_24.invoke(Boolean.FALSE);
            }
        }
        C1041840d6p.LIZ(new C1041850d6q("input_groupchat_tap", C0O3W.LIZIZ(this.e.e), this.e.d, null, false, 120), null);
    }

    @Override // X.InterfaceC1049000dIN
    public final boolean Hk0() {
        String uid;
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJIILJJIL();
        if (((Number) CommentPublishGroupChatExperiment.LIZ.getValue()).intValue() == 1) {
            CommentRoot<?> commentRoot = this.e.d;
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            if (commentRoot != null && awemeLIZIZ != null && C1052020dNF.LJIILL(commentRoot) && !C1047110dFK.LIZIZ(C1052020dNF.LIZIZ(commentRoot)) && C1042140d7J.LIZ(commentRoot) && !C21629519e6.LJJIIJ(C1052020dNF.LIZIZ(commentRoot))) {
                if (this.e.f) {
                    C1053000dOp.LJI("supportCommentShareGroupChat isLandscape not support");
                    return false;
                }
                User author = awemeLIZIZ.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, C10W6.LIZJ().getUid()) && !AccountProxyService.userService().getCurUser().commentGroupShareBlock && !AccountProxyService.userService().getCurUser().isRiskCommentUser()) {
                    return true;
                }
                C1053000dOp.LJI("supportCommentShareGroupChat curUser not support");
                return false;
            }
            C1053000dOp.LJI("supportCommentShareGroupChat aweme type not support");
            return false;
        }
        C1053000dOp.LJI("supportCommentShareGroupChat enableMultiPanelGroupChat not support");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
    }

    public final void TV0(CommentGroupChatModel commentGroupChatModel) {
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LJ(commentGroupChatModel);
        }
        InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1058160dX9LJJIIJZLJL != null) {
            interfaceC1058160dX9LJJIIJZLJL.TV0(commentGroupChatModel);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatModule(C1055690dTA inputContext, C1056580dUb viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1049000dIN.class, this, fragment);
        }
    }
}
