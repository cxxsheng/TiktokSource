package com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment;

import X.C1036370cy0;
import X.C1041290d5w;
import X.C1048340dHJ;
import X.C1052020dNF;
import X.C1052580dO9;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1055870dTS;
import X.C1055880dTT;
import X.C1055900dTV;
import X.C1055910dTW;
import X.C1056400dUJ;
import X.C1058500dXh;
import X.C1059240dYt;
import X.C1063240dfL;
import X.C1064290dh2;
import X.C1064340dh7;
import X.C10W6;
import X.C19452010wl;
import X.C1973707hU;
import X.C782110UfO;
import X.C782150UfS;
import X.C846490X2m;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049550dJG;
import X.InterfaceC1058480dXf;
import X.InterfaceC1058560dXn;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentDanmakuQuickEmojiShowFixSetting;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickEmojiShowFixSetting;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.controller.quickcomment.NestedRecyclerView;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class QuickEmojiCommentModule extends BaseCmtInputModule<C1055910dTW, C1055900dTV> implements InterfaceC1058560dXn {

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f8994m;
    public final FragmentActivity n;
    public final CommentMentionEditText o;
    public C1055880dTT p;
    public final Lazy q;
    public final C782150UfS r;
    public final Map<Integer, Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public long f8995t;

    @Override // X.InterfaceC1058560dXn
    public final boolean dt0() {
        return LJJIJIIJI();
    }

    @Override // X.InterfaceC1058560dXn
    public final void oy() {
        InterfaceC1049520dJD interfaceC1049520dJD;
        List<String> list;
        boolean z;
        C1055880dTT c1055880dTT = this.p;
        if (c1055880dTT != null && (interfaceC1049520dJD = this.e.B) != null) {
            C1055870dTS c1055870dTS = c1055880dTT.LIZIZ;
            if (c1055870dTS != null) {
                list = c1055870dTS.d;
                z = c1055870dTS.f;
            } else {
                list = null;
                z = false;
            }
            interfaceC1049520dJD.Md(1, list, z);
        }
    }

    @Override // X.InterfaceC1058560dXn
    public final void c7() {
        C1048340dHJ c1048340dHJ;
        ViewGroup viewGroup = this.f8994m;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (((Boolean) CommentQuickEmojiShowFixSetting.LIZ.getValue()).booleanValue() && (c1048340dHJ = (C1048340dHJ) this.q.getValue()) != null) {
            c1048340dHJ.d = false;
        }
    }

    public final boolean LJJIJIIJI() {
        boolean z;
        boolean z2;
        boolean z3;
        AwemeStatistics statistics;
        CommentRoot<?> commentRoot;
        CommentRoot<?> commentRoot2;
        CommentRoot<?> commentRoot3;
        String str;
        if (this.e.f) {
            return false;
        }
        if (((Boolean) CommentQuickEmojiShowFixSetting.LIZ.getValue()).booleanValue()) {
            InputFunctionConfig inputFunctionConfig = this.e.A;
            if (inputFunctionConfig != null && inputFunctionConfig.isEmojiDisabled()) {
                return false;
            }
            InputFunctionConfig inputFunctionConfig2 = this.e.A;
            if (inputFunctionConfig2 != null && Intrinsics.areEqual(inputFunctionConfig2.getFastEmojiX3Style(), Boolean.FALSE)) {
                return false;
            }
        }
        CommentRoot<?> commentRoot4 = this.e.d;
        if (commentRoot4 != null && !C1052020dNF.LJIILJJIL(commentRoot4)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if ((((Boolean) CommentDanmakuQuickEmojiShowFixSetting.LIZ.getValue()).booleanValue() && (commentRoot3 = this.e.d) != null && (!C1052020dNF.LJIILJJIL(commentRoot3)) && ((str = commentRoot3.LIZIZ) == null || str.length() == 0 || Intrinsics.areEqual(commentRoot3.LIZIZ, "1501"))) || (commentRoot = this.e.d) == null || CommentRoot.LIZ(commentRoot) != 0 || (commentRoot2 = this.e.d) == null || commentRoot2.LJ()) {
                return false;
            }
            return true;
        }
        if (!CommentControlUtil.LIZ(this.e.d) || !CommentControlUtil.LJ(this.e.d) || C1059240dYt.LIZ()) {
            return false;
        }
        CommentRoot<?> commentRoot5 = this.e.d;
        Aweme awemeLIZIZ = null;
        if (commentRoot5 != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot5);
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if ((c19452010wl.LJ().LIZJ(new C1973707hU(awemeLIZIZ)) && c19452010wl.LJ().LIZIZ()) || awemeLIZIZ == null || awemeLIZIZ.isAwemeFromXiGua() || awemeLIZIZ.isAwemeFromDongCheDi() || awemeLIZIZ.getAuthor() == null || C10W6.LJIL(awemeLIZIZ.getAuthor())) {
            return false;
        }
        C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
        if (c1048340dHJLIZ != null) {
            z2 = c1048340dHJLIZ.d;
        } else {
            z2 = false;
        }
        C1048340dHJ c1048340dHJLIZ2 = C1041290d5w.LIZ();
        if (c1048340dHJLIZ2 != null) {
            z3 = c1048340dHJLIZ2.e;
        } else {
            z3 = false;
        }
        if (z2) {
            return true;
        }
        if (z3 || awemeLIZIZ == null || awemeLIZIZ.getStatistics() == null || (statistics = awemeLIZIZ.getStatistics()) == null || statistics.getCommentCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1058560dXn
    public final void Nr(boolean z) {
        int i = 8;
        if (LJJIJIIJI()) {
            ViewGroup viewGroup = this.f8994m;
            if (viewGroup != null) {
                if (z) {
                    i = 0;
                }
                viewGroup.setVisibility(i);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.f8994m;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // X.InterfaceC1058560dXn
    public final void YF(Aweme aweme) {
        View operationLayout;
        C1055690dTA c1055690dTA = this.e;
        if ((!c1055690dTA.h && (c1055690dTA.i || c1055690dTA.k)) || !LJJIJIIJI()) {
            c7();
            return;
        }
        ViewGroup viewGroup = this.f8994m;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C1048340dHJ c1048340dHJ = (C1048340dHJ) this.q.getValue();
        if (c1048340dHJ != null) {
            c1048340dHJ.d = true;
        }
        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
        C1055690dTA c1055690dTA2 = this.e;
        c1036370cy0.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA2);
        if (interfaceC1049550dJGLIZ != null && (operationLayout = interfaceC1049550dJGLIZ.getOperationLayout()) != null) {
            operationLayout.setVisibility(8);
        }
        C1055880dTT c1055880dTT = this.p;
        if (c1055880dTT == null) {
            return;
        }
        C1055870dTS c1055870dTS = c1055880dTT.LIZIZ;
        if (c1055870dTS != null) {
            c1055870dTS.LLLLIL(aweme);
        }
        NestedRecyclerView nestedRecyclerView = c1055880dTT.LIZ;
        if (nestedRecyclerView == null) {
            return;
        }
        nestedRecyclerView.scrollToPosition(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0dTa] */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.LJJII(r6)
            android.view.ViewGroup r0 = r5.f8994m
            if (r0 != 0) goto L69
            r0 = 2131382373(0x7f0a5065, float:1.838509E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r5.f8994m = r4
            if (r4 == 0) goto L51
            android.content.Context r2 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0dTA r0 = r5.e
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r1 = r0.g
            r0 = 2131099652(0x7f060004, float:1.7811663E38)
            int r0 = com.ss.android.ugc.aweme.comment.util.CommentColorUtil.LIZ(r2, r0, r1)
            r4.setBackgroundColor(r0)
            int r0 = com.ss.android.ugc.aweme.comment.Constants.LJIIIIZZ
            r3 = 0
            r4.setPadding(r0, r3, r3, r3)
            X.0dTT r2 = new X.0dTT
            androidx.fragment.app.FragmentActivity r0 = r5.n
            r2.<init>(r0)
            r5.p = r2
            X.0dTA r0 = r5.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1052020dNF.LIZIZ(r0)
            r0 = 1
            android.view.View r0 = r2.LIZ(r1, r3, r0)
            if (r0 == 0) goto L69
            r4.addView(r0)
        L51:
            X.0dTT r1 = r5.p
            if (r1 == 0) goto L5d
            X.0dTR r0 = new X.0dTR
            r0.<init>()
            r1.LIZIZ(r0)
        L5d:
            X.0dTT r1 = r5.p
            if (r1 == 0) goto L69
            X.0dTa r0 = new X.0dTa
            r0.<init>(r5)
            r1.LIZJ(r0)
        L69:
            X.0UfS r3 = r5.r
            if (r3 == 0) goto L82
            X.0dTA r0 = r5.e
            androidx.fragment.app.FragmentActivity r2 = r0.b
            Y.AObjectS162S0100000_24 r1 = new Y.AObjectS162S0100000_24
            r0 = 39
            r1.<init>(r5, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r3.a
            r0.observe(r2, r1)
        L82:
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r3 = r5.a
            com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1 r2 = new kotlin.jvm.internal.PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1
                static {
                    /*
                        com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1 r0 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1) com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1.INSTANCE com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1.<clinit>():void");
                }

                {
                    /*
                        r4 = this;
                        java.lang.Class<X.0dTW> r3 = X.C1055910dTW.class
                        java.lang.String r2 = "getPageEvent()Lcom/ss/android/ugc/aweme/arch/logic/DataWrapper;"
                        r1 = 0
                        java.lang.String r0 = "pageEvent"
                        r4.<init>(r3, r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1.<init>():void");
                }

                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public java.lang.Object get(java.lang.Object r2) {
                    /*
                        r1 = this;
                        X.0dTW r2 = (X.C1055910dTW) r2
                        X.0dfD<X.0dJZ> r0 = r2.LIZ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$1.get(java.lang.Object):java.lang.Object");
                }
            }
            com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$2 r1 = new com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule$initView$2
            r0 = 0
            r1.<init>(r5, r0)
            r3.gl1(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule.LJJII(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickEmojiCommentModule(C1055690dTA inputContext, C1055900dTV viewModel) {
        CommentMentionEditText editText;
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.n = inputContext.b;
        InterfaceC1058480dXf.g0.getClass();
        InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(inputContext);
        if (interfaceC1058480dXfLIZ != null) {
            editText = interfaceC1058480dXfLIZ.getEditText();
        } else {
            editText = null;
        }
        this.o = editText;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(184));
        this.s = new LinkedHashMap();
        this.f8995t = -1L;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058560dXn.class, this, fragment);
        }
        C1063240dfL.LIZ(inputContext.b);
        C782110UfO c782110UfO = C782150UfS.b;
        FragmentActivity fragmentActivity = inputContext.b;
        c782110UfO.getClass();
        this.r = C782110UfO.LIZ(fragmentActivity);
    }

    public final void LJJIJ(Integer num, String str, boolean z) {
        int selectionStart;
        int selectionEnd;
        Editable text;
        Integer numValueOf;
        C1055130dSG c1055130dSGYd;
        C1055130dSG c1055130dSGYd2;
        C1055130dSG c1055130dSGYd3;
        C1055130dSG c1055130dSGYd4;
        C1055130dSG c1055130dSGYd5;
        C1055130dSG c1055130dSGYd6;
        Editable text2;
        CommentMentionEditText commentMentionEditText = this.o;
        if (commentMentionEditText != null) {
            selectionStart = commentMentionEditText.getSelectionStart();
        } else {
            selectionStart = 0;
        }
        CommentMentionEditText commentMentionEditText2 = this.o;
        if (commentMentionEditText2 != null) {
            selectionEnd = commentMentionEditText2.getSelectionEnd();
        } else {
            selectionEnd = 0;
        }
        int iMax = Math.max(0, selectionStart);
        int iMax2 = Math.max(0, selectionEnd);
        if (iMax == iMax2) {
            CommentMentionEditText commentMentionEditText3 = this.o;
            if (commentMentionEditText3 != null && (text2 = commentMentionEditText3.getText()) != null) {
                text2.insert(iMax, str);
            }
        } else if (iMax < iMax2) {
            try {
                CommentMentionEditText commentMentionEditText4 = this.o;
                if (commentMentionEditText4 != null && (text = commentMentionEditText4.getText()) != null) {
                    text.replace(iMax, iMax2, str);
                }
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.qui1.qui6", "acon2tkey", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
                C1052580dO9 c1052580dO9 = new C1052580dO9(e.toString(), null);
                ReportType reportType = ReportType.NORMAL;
                c1064290dh2.getClass();
                C1064290dh2.LIZLLL("QuickEmojiCommentPresenter", c1052580dO9, reportType);
            }
        } else {
            DuxToast.showText(this.n, R.string.__res_0x7f110a92);
            return;
        }
        int length = iMax + str.length();
        CommentMentionEditText commentMentionEditText5 = this.o;
        if (commentMentionEditText5 != null) {
            numValueOf = Integer.valueOf(commentMentionEditText5.length());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        if (length >= numValueOf.intValue()) {
            CommentMentionEditText commentMentionEditText6 = this.o;
            commentMentionEditText6.setSelection(commentMentionEditText6.length());
        } else {
            this.o.setSelection(length);
        }
        try {
            C846490X2m.LIZIZ(this.o, CommentColorMode.MODE_LIGHT, null);
        } catch (ArrayStoreException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.ke.re.qui1.qui6", "che4em", "java/lang/ArrayStoreException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
        if (z) {
            InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
            if (interfaceC1049520dJD != null && (c1055130dSGYd6 = interfaceC1049520dJD.yd()) != null) {
                c1055130dSGYd6.K = "click_3_emoji";
            }
            InterfaceC1049520dJD interfaceC1049520dJD2 = this.e.B;
            if (interfaceC1049520dJD2 != null && (c1055130dSGYd5 = interfaceC1049520dJD2.yd()) != null) {
                c1055130dSGYd5.L = null;
            }
            InterfaceC1049520dJD interfaceC1049520dJD3 = this.e.B;
            if (interfaceC1049520dJD3 != null && (c1055130dSGYd4 = interfaceC1049520dJD3.yd()) != null) {
                c1055130dSGYd4.M = null;
            }
        } else {
            InterfaceC1049520dJD interfaceC1049520dJD4 = this.e.B;
            if (interfaceC1049520dJD4 != null && (c1055130dSGYd3 = interfaceC1049520dJD4.yd()) != null) {
                c1055130dSGYd3.K = "recommend_cmt";
            }
            InterfaceC1049520dJD interfaceC1049520dJD5 = this.e.B;
            if (interfaceC1049520dJD5 != null && (c1055130dSGYd2 = interfaceC1049520dJD5.yd()) != null) {
                c1055130dSGYd2.L = str;
            }
            InterfaceC1049520dJD interfaceC1049520dJD6 = this.e.B;
            if (interfaceC1049520dJD6 != null && (c1055130dSGYd = interfaceC1049520dJD6.yd()) != null) {
                c1055130dSGYd.M = num;
            }
        }
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.setText(this.o.getText());
        }
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1049520dJD interfaceC1049520dJD7 = c1055690dTA.B;
        if (interfaceC1049520dJD7 != null) {
            interfaceC1049520dJD7.u4(c1055690dTA.LJI());
        }
    }
}
