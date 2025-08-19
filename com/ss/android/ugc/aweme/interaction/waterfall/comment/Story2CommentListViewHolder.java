package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.AbstractC1069170dou;
import X.C1051520dMR;
import X.C1056150dTu;
import X.C1078470e3u;
import X.InterfaceC1051330dM8;
import X.InterfaceC1059790dZm;
import X.InterfaceC1060090daG;
import X.InterfaceC1060100daH;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2CommentTextView;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2CommentListViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1059790dZm a;
    public final Story2CommentTextView b;
    public final DuxTextView c;
    public Comment d;
    public final AObjectS162S0100000_24 e;

    public final Story2CommentPostViewModel h2() {
        Fragment fragment;
        Story2CommentPostViewModel story2CommentPostViewModel;
        C1078470e3u c1078470e3uLJJJJLL = this.a.LJJJJLL();
        if (c1078470e3uLJJJJLL == null || (fragment = c1078470e3uLJJJJLL.d) == null || (story2CommentPostViewModel = (Story2CommentPostViewModel) ViewModelProviders.of(fragment).get(Story2CommentPostViewModel.class)) == null) {
            return null;
        }
        return story2CommentPostViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2CommentListViewHolder(View view, InterfaceC1059790dZm adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        Story2CommentTextView story2CommentTextView = (Story2CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1zw_res_0x7f0ab5d3);
        this.b = story2CommentTextView;
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1z2_res_0x7f0ab5d9);
        DuxTextView duxTextView = this.c;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 653);
        if (duxTextView != null) {
            String string = context.getString(R.string.__res_0x7f112eb2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            final Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060280));
            final WeakReference weakReference = new WeakReference(duxTextView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1069170dou(numValueOf, weakReference, aLambdaS855S0100000_24) { // from class: X.0dZt
                public final Integer e;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    Integer num = this.e;
                    if (num != null) {
                        ds.setColor(num.intValue());
                    }
                    ds.setUnderlineText(false);
                }

                {
                    super(weakReference, aLambdaS855S0100000_24);
                    this.e = numValueOf;
                }
            }, 5, spannableString.length(), 17);
            duxTextView.setText(spannableString);
            duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (story2CommentTextView != null) {
            story2CommentTextView.setMovementMethod(LinkMovementMethod.getInstance());
            story2CommentTextView.setCommentSpanListener(new InterfaceC1060100daH() { // from class: X.0dZs
                @Override // X.InterfaceC1060100daH
                public final void onShow() {
                }

                /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00e7  */
                @Override // X.InterfaceC1060100daH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.ss.android.ugc.aweme.model.TextExtraStruct r9) {
                    /*
                        Method dump skipped, instructions count: 246
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1059850dZs.LIZ(com.ss.android.ugc.aweme.model.TextExtraStruct):void");
                }
            });
            story2CommentTextView.setCommentItemListener(new InterfaceC1060090daG() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder.3
                @Override // X.InterfaceC1060090daG
                public final void LIZ(Comment comment) {
                    InterfaceC1051330dM8 interfaceC1051330dM8Yk1;
                    Fragment fragment;
                    String str;
                    String aid;
                    C1056150dTu c1056150dTuLIZLLL;
                    Aweme aweme;
                    Aweme aweme2;
                    InterfaceC1051330dM8 interfaceC1051330dM8Yk12;
                    C1051520dMR c1051520dMRLIZ;
                    Intrinsics.checkNotNullParameter(comment, "comment");
                    Story2CommentPostViewModel story2CommentPostViewModelH2 = Story2CommentListViewHolder.this.h2();
                    if (story2CommentPostViewModelH2 != null && (interfaceC1051330dM8Yk12 = story2CommentPostViewModelH2.Yk1()) != null && (c1051520dMRLIZ = interfaceC1051330dM8Yk12.LIZ()) != null) {
                        c1051520dMRLIZ.LJIIIIZZ = new ALambdaS893S0100000_9(comment, 219);
                        c1051520dMRLIZ.LJI(AFLambdaS422S0000000_9.get$arr$(11));
                    }
                    Story2CommentPostViewModel story2CommentPostViewModelH22 = Story2CommentListViewHolder.this.h2();
                    if (story2CommentPostViewModelH22 != null && (interfaceC1051330dM8Yk1 = story2CommentPostViewModelH22.Yk1()) != null) {
                        C1078470e3u c1078470e3uLJJJJLL = Story2CommentListViewHolder.this.a.LJJJJLL();
                        Aweme aweme3 = null;
                        if (c1078470e3uLJJJJLL != null) {
                            fragment = c1078470e3uLJJJJLL.e;
                        } else {
                            fragment = null;
                        }
                        User author = null;
                        BravoInputConfig bravoInputConfig = new BravoInputConfig(CommentPublishScene.FRIENDS, null, new InputAreaConfig(true, "评论", -1, null), new RichEditorConfig(false, false, false, true, false, true, true, true, true, true, null, new ArrayList(), false), new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false), new ExtConfig(false, false, false, true, false, null), new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32));
                        C1078470e3u c1078470e3uLJJJJLL2 = Story2CommentListViewHolder.this.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL2 != null) {
                            str = c1078470e3uLJJJJLL2.f;
                        } else {
                            str = null;
                        }
                        C1078470e3u c1078470e3uLJJJJLL3 = Story2CommentListViewHolder.this.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL3 == null || (aweme2 = c1078470e3uLJJJJLL3.c) == null || (aid = aweme2.getAid()) == null) {
                            aid = "";
                        }
                        C1078470e3u c1078470e3uLJJJJLL4 = Story2CommentListViewHolder.this.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL4 != null && (aweme = c1078470e3uLJJJJLL4.c) != null) {
                            author = aweme.getAuthor();
                        }
                        C1078470e3u c1078470e3uLJJJJLL5 = Story2CommentListViewHolder.this.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL5 != null) {
                            aweme3 = c1078470e3uLJJJJLL5.c;
                        }
                        InputControllerImpl inputControllerImplLJ = interfaceC1051330dM8Yk1.LJ(fragment, new BravoConfig("0", aid, str, author, aweme3, null, null, 96), bravoInputConfig, comment.getUser(), null, null, null);
                        if (inputControllerImplLJ != null && (c1056150dTuLIZLLL = inputControllerImplLJ.LIZLLL()) != null) {
                            c1056150dTuLIZLLL.LJFF = new ALambdaS908S0100000_24(Story2CommentListViewHolder.this, 542);
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x011b  */
                @Override // X.InterfaceC1060090daG
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(com.ss.android.ugc.aweme.comment.model.Comment r19) {
                    /*
                        Method dump skipped, instructions count: 295
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder.AnonymousClass3.LIZIZ(com.ss.android.ugc.aweme.comment.model.Comment):void");
                }
            });
        }
        this.e = new AObjectS162S0100000_24(this, 86);
    }
}
