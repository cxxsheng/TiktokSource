package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount;

import X.C1055690dTA;
import X.C1059330dZ2;
import X.C1059350dZ4;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class WordCountModule extends BaseCmtInputModule<C1059350dZ4, C1059330dZ2> {

    /* renamed from: m, reason: collision with root package name */
    public CommentWordCountView f8985m;
    public TextView n;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount.WordCountModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1059350dZ4) obj).LIZ;
            }
        }, new WordCountModule$initView$2(this, null));
        this.f8985m = (CommentWordCountView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hy__res_0x7f0a3741);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_r);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordCountModule(C1055690dTA inputContext, C1059330dZ2 viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
