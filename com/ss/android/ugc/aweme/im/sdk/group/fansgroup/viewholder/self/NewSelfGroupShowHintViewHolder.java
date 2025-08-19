package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.self;

import X.C1435605ct;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NewSelfGroupShowHintViewHolder extends C1435605ct {
    public static final /* synthetic */ int j = 0;
    public final Lazy d;
    public final DuxTextView e;
    public final LinearLayout f;
    public final ImageView g;
    public final DuxTextView h;
    public final DuxTextView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewSelfGroupShowHintViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(view, 307));
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ypa);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yo__res_0x7f0aa133);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ypf);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        String str;
        boolean z;
        int size;
        this.a = selfFansGroup;
        this.b = i;
        LinearLayout sortLayout = this.f;
        Intrinsics.checkNotNullExpressionValue(sortLayout, "sortLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sortLayout, new ACListenerS40S0100000_2(this, 2775));
        String string = null;
        if (selfFansGroup != null) {
            str = selfFansGroup.LJIILJJIL;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            if (selfFansGroup != null) {
                string = selfFansGroup.LJIILJJIL;
            }
        } else {
            string = this.itemView.getContext().getString(R.string.__res_0x7f114940);
        }
        SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) this.d.getValue();
        if (selfFansGroupViewModel != null && selfFansGroupViewModel.gl1().size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(" (");
            SelfFansGroupViewModel selfFansGroupViewModel2 = (SelfFansGroupViewModel) this.d.getValue();
            if (selfFansGroupViewModel2 != null) {
                size = selfFansGroupViewModel2.gl1().size();
            } else {
                size = 0;
            }
            sb.append(size);
            sb.append(')');
            string = StringBuilderCache.release(sb);
        }
        this.i.setText(string);
        if (selfFansGroup != null) {
            if (selfFansGroup.LJIIJJI.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.e.setText(selfFansGroup.LJIIJJI);
                this.e.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
            this.e.setVisibility(8);
            this.f.setVisibility(0);
            SelfFansGroupViewModel selfFansGroupViewModel3 = (SelfFansGroupViewModel) this.d.getValue();
            if (selfFansGroupViewModel3 != null && selfFansGroupViewModel3.ll1()) {
                this.g.setVisibility(8);
                this.h.setText(this.itemView.getContext().getString(R.string.__res_0x7f114b21));
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
            } else {
                this.g.setVisibility(0);
                this.h.setText(this.itemView.getContext().getString(R.string.__res_0x7f114b20));
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
            }
        }
    }
}
