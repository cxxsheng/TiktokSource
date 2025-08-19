package com.bytedance.ies.ugc.aweme.book.book.comment.uimodule;

import X.C10E8;
import X.C10EA;
import X.C10EI;
import X.C19254110Ee;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentTitleUiModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentTitleUiModule";
    }

    public CommentTitleUiModule() {
        super(R.id.b21);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BaseCommentPresenter() { // from class: X.10EZ
            public TextView e;
            public TextView f;
            public TextView g;
            public ConstraintLayout h;

            @Override // X.C10FX
            public final void W() {
                C10EI c10ei;
                String strLJ;
                C10EA c10ea;
                C10EY c10ey;
                C10EA c10ea2;
                this.e = (TextView) V(R.id.b23);
                View viewV = V(R.id.b22);
                TextView textView = null;
                if (viewV == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("close");
                    viewV = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewV, new ACListenerS18S0200000_4(viewV, this, 45));
                this.f = (TextView) V(R.id.b25);
                this.g = (TextView) V(R.id.b24);
                this.h = (ConstraintLayout) U(R.id.okb);
                C19254110Ee c19254110Ee = this.d;
                if (c19254110Ee != null && (c10ea2 = c19254110Ee.b) != null) {
                    c10ei = c10ea2.LIZLLL;
                } else {
                    c10ei = null;
                }
                if (Intrinsics.areEqual(c10ei, C10E9.LIZIZ)) {
                    TextView textView2 = this.g;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleHint");
                        textView2 = null;
                    }
                    ViewExtensionsKt.LJIIIIZZ(textView2);
                    ConstraintLayout constraintLayout = this.h;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ratingContainer");
                        constraintLayout = null;
                    }
                    constraintLayout.setPadding(0, DuxUnitExtensionKt.dp2px(17), 0, 0);
                    TextView textView3 = this.f;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleUpdate");
                        textView3 = null;
                    }
                    ViewExtensionsKt.LJIIIIZZ(textView3);
                } else {
                    TextView textView4 = this.e;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                        textView4 = null;
                    }
                    ViewExtensionsKt.LJIIIIZZ(textView4);
                    ConstraintLayout constraintLayout2 = this.h;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ratingContainer");
                        constraintLayout2 = null;
                    }
                    constraintLayout2.setPadding(0, DuxUnitExtensionKt.dp2px(5), 0, 0);
                    TextView textView5 = this.e;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                        textView5 = null;
                    }
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115045);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    Object[] objArr = new Object[1];
                    C19254110Ee c19254110Ee2 = this.d;
                    if (c19254110Ee2 != null && (c10ea = c19254110Ee2.b) != null && (c10ey = c10ea.LIZIZ) != null) {
                        strLJ = c10ey.LJ();
                    } else {
                        strLJ = null;
                    }
                    objArr[0] = strLJ;
                    String str = String.format(strLJFF, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView5.setText(str);
                }
                TextView textView6 = this.g;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleHint");
                } else {
                    textView = textView6;
                }
                textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f115074));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C10EI c10ei;
        if (qModel instanceof C19254110Ee) {
            C10EA c10ea = ((C19254110Ee) qModel).b;
            if (c10ea != null) {
                c10ei = c10ea.LIZLLL;
            } else {
                c10ei = null;
            }
            if (c10ei instanceof C10E8) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2155, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
