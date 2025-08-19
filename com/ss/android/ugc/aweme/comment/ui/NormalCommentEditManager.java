package com.ss.android.ugc.aweme.comment.ui;

import X.C0BJV;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1052650dOG;
import X.C1055250dSS;
import X.C1065250dia;
import X.InterfaceC1048600dHj;
import X.InterfaceC1048630dHm;
import X.InterfaceC1049520dJD;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS111S0100000_24;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputEditFontScaleExp;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class NormalCommentEditManager implements InterfaceC1048630dHm {
    public final InterfaceC1048600dHj LIZ;
    public FadeImageView LIZIZ;
    public FadeImageView LIZJ;
    public FadeImageView LIZLLL;
    public FadeImageView LJ;
    public EditText LJFF;
    public FastCommentEmojiBar LJI;
    public FadeImageView LJII;
    public FadeImageView LJIIIIZZ;
    public TextView LJIIIZ;
    public C0BJV LJIIJ;
    public InterfaceC1049520dJD LJIIJJI;
    public Disposable LJIIL;

    @Override // X.InterfaceC1048630dHm
    public void l3(boolean z) {
    }

    @Override // X.InterfaceC1048630dHm
    public void m3(Comment comment) {
    }

    @Override // X.InterfaceC1048630dHm
    public void o3() {
    }

    @Override // X.InterfaceC1048630dHm
    public void i3() {
        Aweme awemeLIZIZ;
        FadeImageView fadeImageView;
        CommentRoot<?> commentRootLJIIJJI = this.LIZ.LJIIJJI();
        if (commentRootLJIIJJI != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
        } else {
            awemeLIZIZ = null;
        }
        if (C1055250dSS.LIZJ(awemeLIZIZ) && (fadeImageView = this.LJII) != null) {
            fadeImageView.setVisibility(0);
            FadeImageView fadeImageView2 = this.LJII;
            if (fadeImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageView2, new ACListenerS43S0100000_6(this, 420));
                return;
            }
            return;
        }
        FadeImageView fadeImageView3 = this.LJII;
        if (fadeImageView3 == null) {
            return;
        }
        fadeImageView3.setVisibility(8);
    }

    @Override // X.InterfaceC1048630dHm
    public void n3(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
    }

    @Override // X.InterfaceC1048630dHm
    public void p3(PublishMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public NormalCommentEditManager(C1052650dOG dependency) {
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LIZ = dependency;
    }

    public void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new NormalCommentEditManager_ViewBinding(this, view);
    }

    @Override // X.InterfaceC1048630dHm
    public void v1(boolean z) {
        LIZLLL(this.LIZIZ, z);
        LIZLLL(this.LIZJ, z);
    }

    public static void LIZ(FadeImageView fadeImageView) {
        float f = 3;
        C1065250dia.LIZ(fadeImageView, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public void LIZJ(CommentRoot<?> commentRoot) {
        boolean z;
        Disposable disposable = this.LJIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkForMultiImageIcon: aweme is null = ");
        if (commentRoot == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (commentRoot == null) {
            this.LJIIL = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 249), 16));
            return;
        }
        if (NoDoubleClickUtils.LIZ(this.LJ, 800L)) {
            return;
        }
        FadeImageView fadeImageView = this.LIZLLL;
        if (fadeImageView != null) {
            fadeImageView.setVisibility(8);
        }
        FadeImageView fadeImageView2 = this.LJ;
        if (fadeImageView2 != null) {
            fadeImageView2.setVisibility(8);
        }
        InterfaceC1049520dJD interfaceC1049520dJD = this.LJIIJJI;
        if (interfaceC1049520dJD != null) {
            commentRoot.LJ();
            interfaceC1049520dJD.td();
        }
    }

    @Override // X.InterfaceC1048630dHm
    public void k3(InputContent inputContent, View view) {
        EditText editText;
        EditText editText2;
        Editable text;
        boolean z = true;
        int i = 0;
        if ((inputContent == null || !inputContent.LIZIZ()) && ((editText = this.LJFF) == null || editText.getText() == null || (editText2 = this.LJFF) == null || (text = editText2.getText()) == null || text.length() <= 0)) {
            z = false;
        }
        if (view != null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.detail.ui.FadeImageView r3, boolean r4) {
        /*
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            if (r4 == 0) goto L55
            com.ss.android.ugc.aweme.detail.ui.FadeImageView r0 = r2.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L26
            X.0dJD r0 = r2.LJIIJJI
            if (r0 == 0) goto L50
            boolean r0 = r0.m3()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
            r0 = 0
        L22:
            r3.setVisibility(r0)
            return
        L26:
            com.ss.android.ugc.aweme.detail.ui.FadeImageView r0 = r2.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L3b
            X.0dJD r0 = r2.LJIIJJI
            if (r0 == 0) goto L50
            boolean r0 = r0.C4()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L19
        L3b:
            com.ss.android.ugc.aweme.detail.ui.FadeImageView r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L52
            X.0dJD r0 = r2.LJIIJJI
            if (r0 == 0) goto L50
            boolean r0 = r0.Y9()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L19
        L50:
            r1 = 0
            goto L19
        L52:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L19
        L55:
            r0 = 8
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager.LIZLLL(com.ss.android.ugc.aweme.detail.ui.FadeImageView, boolean):void");
    }

    @Override // X.InterfaceC1048630dHm
    public void onViewCreated(View view, Bundle bundle) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DuxUnitExtensionKt.dp2px(42), DuxUnitExtensionKt.dp2px(42));
        layoutParams.gravity = 17;
        FadeImageView fadeImageView = this.LIZIZ;
        if (fadeImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadeImageView, layoutParams);
            fadeImageView.setImageResource(R.drawable.__res_0x7f082b14);
            Drawable drawable = fadeImageView.getDrawable();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fadeImageView.getContext(), R.color.__res_0x7f060097);
            if (drawable != null) {
                DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            fadeImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LIZ(fadeImageView);
        }
        FadeImageView fadeImageView2 = this.LIZJ;
        if (fadeImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadeImageView2, layoutParams);
            fadeImageView2.setImageResource(R.drawable.__res_0x7f082c46);
            Drawable drawable2 = fadeImageView2.getDrawable();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fadeImageView2.getContext(), R.color.__res_0x7f060097);
            if (drawable2 != null) {
                DrawableCompat.setTint(drawable2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            fadeImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LIZ(fadeImageView2);
        }
        FadeImageView fadeImageView3 = this.LJ;
        if (fadeImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadeImageView3, layoutParams);
            fadeImageView3.setImageResource(R.drawable.__res_0x7f082e51);
            Drawable drawable3 = fadeImageView3.getDrawable();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fadeImageView3.getContext(), R.color.__res_0x7f060097);
            if (drawable3 != null) {
                DrawableCompat.setTint(drawable3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
            }
            fadeImageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LIZ(fadeImageView3);
        }
        FadeImageView fadeImageView4 = this.LIZLLL;
        if (fadeImageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadeImageView4, layoutParams);
            fadeImageView4.setImageResource(R.drawable.__res_0x7f082d36);
            Drawable drawable4 = fadeImageView4.getDrawable();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fadeImageView4.getContext(), R.color.__res_0x7f060097);
            if (drawable4 != null) {
                DrawableCompat.setTint(drawable4, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            }
            fadeImageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LIZ(fadeImageView4);
        }
        EditText editText = this.LJFF;
        if (editText != null) {
            editText.setSingleLine(true);
            editText.setKeyListener(null);
            editText.setEllipsize(TextUtils.TruncateAt.END);
            CommentInputEditFontScaleExp.LIZ(editText, 15.0f);
        }
    }

    @Override // X.InterfaceC1048630dHm
    public final void j3(CommentInputManager commentInputManager, MentionEditText mentionEditText, final String str, final String str2) {
        this.LJIIJJI = commentInputManager;
        if (commentInputManager != null) {
            commentInputManager.LJIILLIIL();
            commentInputManager.LJIIJ(this.LIZIZ, "commentInputManager_at");
            commentInputManager.LJIIJ(this.LIZJ, "commentInputManager_emoji");
            commentInputManager.LJIIJ(this.LIZLLL, "commentInputManager_image");
            commentInputManager.LJIIJ(this.LJ, "commentInputManager_multi");
            commentInputManager.LJIIJ(mentionEditText, "commentInputManager_edit");
            commentInputManager.LJIIJ(null, "commentInputManager_video_reply");
            commentInputManager.LJIIJ(null, "commentInputManager_photo");
            commentInputManager.LJIILL(new ICmtInputManagerParam() { // from class: X.0dLz
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    if (commentInputParam != null) {
                        C1054510dRG c1054510dRG = commentInputParam.LJFF;
                        if (c1054510dRG != null) {
                            c1054510dRG.LIZ = str;
                        }
                        C1054510dRG c1054510dRG2 = commentInputParam.LJFF;
                        if (c1054510dRG2 != null) {
                            c1054510dRG2.LIZIZ = str2;
                        }
                    }
                    if (!Intrinsics.areEqual(this.LIZ.getEnterFrom(), "comment_board") && commentInputParam != null) {
                        commentInputParam.LJIIL = true;
                    }
                }
            });
            commentInputManager.build();
        }
    }
}
