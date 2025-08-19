package com.ss.android.ugc.aweme.comment.keyboard.refactor.videocomment;

import X.C0BJV;
import X.C1044620dBJ;
import X.C1048740dHx;
import X.C1048750dHy;
import X.C1048760dHz;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.InterfaceC1048780dI1;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049520dJD;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.VideoReplyHelper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class VideoCommentModule extends BaseCmtInputModule<C1048750dHy, C1048740dHx> implements InterfaceC1048780dI1 {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8996m;
    public final Lazy n;
    public FadeImageView o;
    public TextView p;
    public C0BJV q;

    @Override // X.InterfaceC1048780dI1
    public final void DL() {
    }

    @Override // X.InterfaceC1048780dI1
    public final void lB0() {
    }

    public final boolean LJJIJ() {
        InterfaceC1049520dJD interfaceC1049520dJD;
        InterfaceC1049520dJD interfaceC1049520dJD2;
        Comment replyComment;
        Comment replyComment2;
        Comment replyComment3;
        List<CommentImageStruct> imageList;
        Comment replyComment4;
        if (!VideoReplyHelper.LIZ(this.e.d) || (interfaceC1049520dJD = this.e.B) == null || interfaceC1049520dJD.getReplyComment() == null) {
            return false;
        }
        InterfaceC1049520dJD interfaceC1049520dJD3 = this.e.B;
        if (interfaceC1049520dJD3 != null && (replyComment4 = interfaceC1049520dJD3.getReplyComment()) != null && replyComment4.getAliasAweme() != null) {
            return false;
        }
        InterfaceC1049520dJD interfaceC1049520dJD4 = this.e.B;
        if ((interfaceC1049520dJD4 != null && (replyComment3 = interfaceC1049520dJD4.getReplyComment()) != null && (imageList = replyComment3.getImageList()) != null && !imageList.isEmpty()) || (interfaceC1049520dJD2 = this.e.B) == null || (replyComment = interfaceC1049520dJD2.getReplyComment()) == null || C1044620dBJ.LJJJJIZL(replyComment)) {
            return false;
        }
        InterfaceC1049520dJD interfaceC1049520dJD5 = this.e.B;
        if (interfaceC1049520dJD5 != null && (replyComment2 = interfaceC1049520dJD5.getReplyComment()) != null && replyComment2.getCommentAudio() != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    @Override // X.InterfaceC1048780dI1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean cf1() {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.comment.experiment.CommentVideoReplyChangeSetting.LIZ()
            r4 = 0
            if (r0 == 0) goto L8
            return r4
        L8:
            X.0dTA r0 = r5.e
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.A
            r3 = 1
            if (r0 == 0) goto L16
            boolean r0 = r0.isVideoCommentDisabled()
            if (r0 != r3) goto L16
        L15:
            return r4
        L16:
            X.0dTA r0 = r5.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto L23
            boolean r0 = X.C1052020dNF.LJIILJJIL(r0)
            if (r0 != 0) goto L23
            return r4
        L23:
            boolean r0 = r5.LJJIJ()
            if (r0 != 0) goto L31
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.util.VideoCommentHelper.LIZ
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment.LIZ()
            if (r0 == 0) goto L15
        L31:
            boolean r0 = X.C1068710doA.LIZIZ()
            if (r0 != 0) goto L15
            X.0dTA r0 = r5.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            boolean r0 = X.C1047100dFJ.LJ(r0)
            if (r0 != 0) goto L15
            X.0dTA r2 = r5.e
            com.ss.android.ugc.aweme.comment.param.CommentPublishScene r1 = r2.r
            com.ss.android.ugc.aweme.comment.param.CommentPublishScene r0 = com.ss.android.ugc.aweme.comment.param.CommentPublishScene.DETAIL_PAGE
            if (r1 != r0) goto L60
            java.lang.String r1 = r2.q
            java.lang.String r0 = "others_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L15
            X.0dTA r0 = r5.e
            java.lang.String r1 = r0.q
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            return r4
        L60:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.videocomment.VideoCommentModule.cf1():boolean");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FadeImageView fadeImageViewIJ;
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
        C1055690dTA c1055690dTA = this.e;
        c1048760dHz.getClass();
        InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA);
        if (interfaceC1049390dJ0LIZ != null) {
            fadeImageViewIJ = interfaceC1049390dJ0LIZ.iJ();
        } else {
            fadeImageViewIJ = null;
        }
        this.o = fadeImageViewIJ;
        if (!this.e.f) {
            if (fadeImageViewIJ != null) {
                fadeImageViewIJ.setImageResource(R.drawable.__res_0x7f082b6d);
                DrawableCompat.setTint(fadeImageViewIJ.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fadeImageViewIJ.getContext(), R.color.TextReverse2));
                fadeImageViewIJ.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
        } else if (fadeImageViewIJ != null) {
            Context context = fadeImageViewIJ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fadeImageViewIJ.setImageDrawable(CommentColorUtil.LIZIZ(context, R.drawable.__res_0x7f080836, CommentColorMode.MODE_LIGHT));
        }
        View view = this.d;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v2y);
        } else {
            textView = null;
        }
        this.p = textView;
        FadeImageView fadeImageView = this.o;
        if (fadeImageView != null) {
            Drawable drawable = fadeImageView.getDrawable();
            Context context2 = fadeImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            DrawableCompat.setTint(drawable, CommentColorUtil.LIZ(context2, R.color.TextSecondary, this.e.g));
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.videocomment.VideoCommentModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1048750dHy) obj).LIZ;
            }
        }, new VideoCommentModule$initView$2(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCommentModule(C1055690dTA inputContext, C1048740dHx viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f8996m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 325));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, 326));
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1048780dI1.class, this, fragment);
        }
    }
}
