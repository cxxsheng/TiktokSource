package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar;

import X.AbstractC1047660dGD;
import X.AbstractC1051160dLr;
import X.C0BJV;
import X.C0G0D;
import X.C1037450czk;
import X.C1037630d02;
import X.C1039430d2w;
import X.C1041280d5v;
import X.C1043750d9u;
import X.C1047690dGG;
import X.C1048700dHt;
import X.C1049320dIt;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1056400dUJ;
import X.C1063160dfD;
import X.C1063240dfL;
import X.C19452010wl;
import X.C846490X2m;
import X.HandlerC1048660dHp;
import X.InterfaceC1039100d2P;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047440dFr;
import X.InterfaceC1049520dJD;
import X.InterfaceC1065500diz;
import X.InterfaceC374110Ees;
import Y.ACallableS411S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.util.VideoReplyHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListInputBarModule extends UIModule<C1037630d02, CommentInputBarViewModel> implements InterfaceC1039100d2P {
    public static final /* synthetic */ int v = 0;
    public final C1047690dGG e;
    public ViewGroup f;
    public MentionEditText g;
    public TextView h;
    public ViewGroup i;
    public ViewGroup j;
    public final InterfaceC1049520dJD k;
    public C1055180dSL l;

    /* renamed from: m, reason: collision with root package name */
    public FadeImageView f8968m;
    public C0BJV n;
    public ViewGroup o;
    public ImageView p;
    public final Lazy q;
    public final HandlerC1048660dHp r;
    public C1048700dHt s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f8969t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final boolean LJJIFFI() {
        return C1037450czk.LIZ;
    }

    @Override // X.InterfaceC1039100d2P
    public final View sy() {
        return this.f;
    }

    public final boolean LJJIIJ() {
        Integer numValueOf;
        Editable text;
        InputContent inputContentNa;
        InterfaceC1049520dJD interfaceC1049520dJD = this.k;
        if (interfaceC1049520dJD == null || (inputContentNa = interfaceC1049520dJD.Na()) == null || !inputContentNa.LIZIZ()) {
            MentionEditText mentionEditText = this.g;
            if (mentionEditText != null && (text = mentionEditText.getText()) != null) {
                numValueOf = Integer.valueOf(text.length());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) <= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1039100d2P
    public final void Q21() {
        int i;
        C1048700dHt c1048700dHt = this.s;
        if (c1048700dHt != null) {
            boolean zLJJIIJ = LJJIIJ();
            int i2 = 0;
            if (c1048700dHt.LIZIZ) {
                TextView textView = c1048700dHt.LIZJ;
                if (textView != null) {
                    if (zLJJIIJ) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    textView.setVisibility(i);
                }
                ViewGroup viewGroup = c1048700dHt.LJFF;
                if (viewGroup != null) {
                    if (!zLJJIIJ) {
                        i2 = 8;
                    }
                    viewGroup.setVisibility(i2);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = c1048700dHt.LJ;
            if (viewGroup2 == null) {
                return;
            }
            Intrinsics.checkNotNull(viewGroup2);
            C1049320dIt.LIZJ(viewGroup2, zLJJIIJ);
            ViewGroup viewGroup3 = c1048700dHt.LJFF;
            if (viewGroup3 == null) {
                return;
            }
            if (!zLJJIIJ) {
                i2 = 8;
            }
            viewGroup3.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC1039100d2P
    public final void z00() {
        MentionEditText mentionEditText;
        if (!this.e.f && (mentionEditText = this.g) != null) {
            Intrinsics.checkNotNull(mentionEditText);
            if (mentionEditText.getText() != null && this.f8969t != null) {
                boolean zLJJIIJ = LJJIIJ();
                ViewGroup viewGroup = this.f8969t;
                Intrinsics.checkNotNull(viewGroup);
                C1049320dIt.LIZJ(viewGroup, zLJJIIJ);
            }
        }
    }

    @Override // X.InterfaceC1039100d2P
    public final void rP0() {
        int i;
        InputContent inputContentNa;
        MentionEditText mentionEditText = this.g;
        if (mentionEditText != null) {
            Intrinsics.checkNotNull(mentionEditText);
            Editable editableText = mentionEditText.getEditableText();
            Intrinsics.checkNotNullExpressionValue(editableText, "getEditableText(...)");
            if (editableText.length() > 0 && this.k != null) {
                C1047690dGG c1047690dGG = this.e;
                if (!c1047690dGG.f) {
                    MentionEditText mentionEditText2 = this.g;
                    Resources resources = c1047690dGG.b.getResources();
                    if (!C1041280d5v.LIZLLL(this.e.g)) {
                        i = R.color.__res_0x7f0601f4;
                    } else {
                        i = R.color.Secondary;
                    }
                    C1049320dIt.LIZIZ(mentionEditText2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
                    ArrayList arrayList = new ArrayList();
                    InterfaceC1049520dJD interfaceC1049520dJD = this.k;
                    if (interfaceC1049520dJD != null && (inputContentNa = interfaceC1049520dJD.Na()) != null && inputContentNa.LJIIIZ != null) {
                        arrayList.add("[群聊]");
                    }
                    C846490X2m.LIZIZ(this.g, this.e.g, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    @Override // X.InterfaceC1039100d2P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sd1() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule.Sd1():void");
    }

    @Override // X.InterfaceC1039100d2P
    public final void Df(int i) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        Integer num;
        C1037630d02 s = (C1037630d02) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        C1063160dfD<Integer> c1063160dfD = s.LIZ;
        if (c1063160dfD != null && (num = c1063160dfD.LIZ) != null) {
            Df(num.intValue());
            z00();
        }
    }

    public final void LJJIIJZLJL(boolean z) {
        MentionEditText mentionEditText;
        MentionEditText mentionEditText2;
        if (z) {
            FadeImageView fadeImageView = this.f8968m;
            if (fadeImageView != null) {
                fadeImageView.setVisibility(0);
            }
            Task.callInBackground(new ACallableS411S0100000_24(this, 2));
            if (!this.e.f && (mentionEditText2 = this.g) != null) {
                mentionEditText2.setPadding(0, mentionEditText2.getPaddingTop(), 0, mentionEditText2.getPaddingBottom());
                return;
            }
            return;
        }
        FadeImageView fadeImageView2 = this.f8968m;
        if (fadeImageView2 != null) {
            fadeImageView2.setVisibility(8);
        }
        if (this.e.f || (mentionEditText = this.g) == null) {
            return;
        }
        mentionEditText.setPadding(DuxUnitExtensionKt.dp2px(10), mentionEditText.getPaddingTop(), 0, mentionEditText.getPaddingBottom());
    }

    @Override // X.InterfaceC1039100d2P
    public final void Mg1(Comment comment) {
        String uid;
        User user;
        User curUser = AccountProxyService.userService().getCurUser();
        User user2 = null;
        if (!C1039430d2w.LIZ && curUser != null) {
            String uid2 = curUser.getUid();
            if (comment != null && (user = comment.getUser()) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (TextUtils.equals(uid2, uid)) {
                return;
            }
        }
        if (!CommentControlUtil.LJ(this.e.d)) {
            return;
        }
        MentionEditText mentionEditText = this.g;
        if (mentionEditText != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Object[] objArr = new Object[1];
            if (comment != null) {
                user2 = comment.getUser();
            }
            Intrinsics.checkNotNull(user2);
            objArr[0] = UserNameUtils.LIZIZ(user2, "");
            mentionEditText.setHint(applicationContext.getString(R.string.__res_0x7f110a4b, objArr));
        }
        InterfaceC1049520dJD interfaceC1049520dJD = this.k;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.Gb(VideoReplyHelper.LIZ(this.e.d));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f9  */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule.LJJII(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentListInputBarModule(C1047690dGG cmtContext, CommentInputBarViewModel viewModel) {
        Aweme awemeLIZIZ;
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 275));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0dHp
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 123) {
                    if (i == 124) {
                        CommentListInputBarModule commentListInputBarModule = this.r;
                        if (!msg.getData().getBoolean("show_icon_video_wrapper")) {
                            commentListInputBarModule.getClass();
                            return;
                        } else {
                            if (commentListInputBarModule.n != null) {
                                return;
                            }
                            ViewGroup viewGroup = commentListInputBarModule.f;
                            Intrinsics.checkNotNull(viewGroup);
                            commentListInputBarModule.n = new C0BJV((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v2y), commentListInputBarModule.g);
                            return;
                        }
                    }
                    return;
                }
                this.r.LJJIIJZLJL(msg.getData().getBoolean("show_icon_video"));
            }
        };
        QmiHandler.setName2(transmitHandler, "CommentListInputBarModule_<init>");
        this.r = (HandlerC1048660dHp) transmitHandler;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 274));
        this.u = lazy;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1039100d2P.class, this, fragment);
        }
        InterfaceC1049520dJD interfaceC1049520dJD = ((C1043750d9u) lazy.getValue()).G;
        this.k = interfaceC1049520dJD;
        InterfaceC1065500diz interfaceC1065500dizLJFF = C19452010wl.LIZIZ.LJFF();
        CommentRoot<?> commentRoot = cmtContext.d;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (interfaceC1065500dizLJFF.LIZ(awemeLIZIZ) && interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null) {
            commentInputParam.LJIIJJI = 10;
        }
        Fragment fragment2 = cmtContext.e;
        if (fragment2 != null) {
            InterfaceC1047300dFd interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment2);
            if (interfaceC1047300dFd != null) {
                interfaceC1047300dFd.OC(new AbstractC1051160dLr() { // from class: X.0dHq
                    @Override // X.AbstractC1051160dLr
                    public final void LIZ(boolean z, CommentMobParameters commentMobParameters) {
                        this.LIZ.rP0();
                        this.LIZ.z00();
                        this.LIZ.Sd1();
                    }
                });
            }
            InterfaceC1047440dFr interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment2);
            if (interfaceC1047440dFr != null) {
                interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dHr
                    @Override // X.AbstractC1047660dGD
                    public final void LIZJ() {
                        CharSequence charSequenceCS;
                        String strLJIIJ;
                        C1055130dSG c1055130dSGYd2;
                        InterfaceC1055630dT4 interfaceC1055630dT4;
                        CommentListInputBarModule commentListInputBarModule = this.LIZ;
                        InterfaceC1049520dJD interfaceC1049520dJD2 = commentListInputBarModule.k;
                        String enterFrom = null;
                        if (interfaceC1049520dJD2 != null && (c1055130dSGYd2 = interfaceC1049520dJD2.yd()) != null && (interfaceC1055630dT4 = c1055130dSGYd2.A) != null) {
                            charSequenceCS = interfaceC1055630dT4.CS();
                        } else {
                            charSequenceCS = null;
                        }
                        CommentRoot<?> commentRoot2 = commentListInputBarModule.e.d;
                        if (commentRoot2 != null) {
                            strLJIIJ = C1052020dNF.LJIIJ(commentRoot2);
                        } else {
                            strLJIIJ = null;
                        }
                        if (Intrinsics.areEqual(charSequenceCS, strLJIIJ)) {
                            VideoCommentPageParam videoCommentPageParam = commentListInputBarModule.e.h;
                            if (videoCommentPageParam != null) {
                                enterFrom = videoCommentPageParam.getEnterFrom();
                            }
                            CommentRoot<?> commentRoot3 = commentListInputBarModule.e.d;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(C1052020dNF.LIZIZ(commentRoot3)));
                            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(C1052020dNF.LIZIZ(commentRoot3)));
                            eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(C1052020dNF.LIZIZ(commentRoot3)));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("pic_challenge_text_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobPicChallengeTextShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", "0");
                        }
                    }
                });
            }
        }
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(cmtContext.b);
        Fragment fragment3 = cmtContext.e;
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 26);
        c1050390dKcLIZ.getClass();
        if (fragment3 != null) {
            c1050390dKcLIZ.i.observe(fragment3, aObjectS162S0100000_24);
        }
    }
}
