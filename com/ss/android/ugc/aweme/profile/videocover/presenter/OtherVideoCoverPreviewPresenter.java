package com.ss.android.ugc.aweme.profile.videocover.presenter;

import X.C1355440lGd;
import X.C1683700to5;
import X.C2191008bR;
import X.C220900mS;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class OtherVideoCoverPreviewPresenter extends QPresenter {
    public FrameLayout a;
    public DuxTextView b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 672));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683700to5 c1683700to5;
        C1355440lGd c1355440lGd;
        if ((qModel instanceof C1683700to5) && (c1683700to5 = (C1683700to5) qModel) != null && (c1355440lGd = c1683700to5.b) != null && c1355440lGd.LIZIZ == 1) {
            this.a = (FrameLayout) getQuery().find(R.id.uju).viewNullable();
            this.b = (DuxTextView) getQuery().find(R.id.gkx).viewNullable();
            if (C220900mS.LIZ) {
                FrameLayout frameLayout = this.a;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                DuxTextView duxTextView = this.b;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getQContext().context().getString(R.string.__res_0x7f116d28));
                spannableStringBuilder.append((CharSequence) "  ");
                C2191008bR c2191008bR = new C2191008bR(getQContext().activity());
                c2191008bR.a = -4;
                spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                DuxTextView duxTextView2 = this.b;
                if (duxTextView2 != null) {
                    duxTextView2.setText(spannableStringBuilder);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(8);
        }
    }
}
