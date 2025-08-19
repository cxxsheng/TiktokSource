package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.emoji;

import X.C1038650d1g;
import X.C1038870d22;
import X.C1038920d27;
import X.C1039090d2O;
import X.C1039110d2Q;
import X.C1041280d5v;
import X.C1047690dGG;
import X.InterfaceC1039100d2P;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputBarEmojiModule extends C1038650d1g<C1038870d22, C1038920d27<C1038870d22>> {
    public final C1047690dGG e;
    public ImageView f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ImageView imageView;
        ImageView imageView2;
        View viewSy;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        C1039090d2O c1039090d2O = InterfaceC1039100d2P.LLZLI;
        Fragment fragment = this.e.e;
        c1039090d2O.getClass();
        InterfaceC1039100d2P interfaceC1039100d2PLIZ = C1039090d2O.LIZ(fragment);
        if (interfaceC1039100d2PLIZ != null && (viewSy = interfaceC1039100d2PLIZ.sy()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSy, R.id.mxm);
        } else {
            imageView = null;
        }
        this.f = imageView;
        C1047690dGG c1047690dGG = this.e;
        CommentColorMode commentColorMode = c1047690dGG.g;
        if (!c1047690dGG.f) {
            if (C1041280d5v.LIZLLL(commentColorMode)) {
                C1039110d2Q.LIZ(this.f, R.drawable.__res_0x7f082c46, R.color.TextPrimary, this.e.g);
                return;
            } else {
                C1039110d2Q.LIZ(this.f, R.drawable.__res_0x7f082c46, R.color.__res_0x7f06028c, this.e.g);
                return;
            }
        }
        if (C1041280d5v.LJ(commentColorMode)) {
            ImageView imageView3 = this.f;
            if (imageView3 == null) {
                return;
            }
            imageView3.setImageDrawable(ContextCompat.getDrawable(this.e.b, R.drawable.__res_0x7f08083e));
            return;
        }
        if (C1041280d5v.LJFF(commentColorMode)) {
            ImageView imageView4 = this.f;
            if (imageView4 == null) {
                return;
            }
            imageView4.setImageDrawable(ContextCompat.getDrawable(this.e.b, R.drawable.__res_0x7f08084f));
            return;
        }
        if (!C1041280d5v.LIZLLL(commentColorMode) || (imageView2 = this.f) == null) {
            return;
        }
        imageView2.setImageDrawable(ContextCompat.getDrawable(this.e.b, R.drawable.__res_0x7f080850));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentInputBarEmojiModule(C1047690dGG cmtContext, C1038920d27<C1038870d22> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 277));
        this.g = lazy;
    }
}
