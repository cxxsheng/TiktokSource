package com.ss.android.ugc.aweme.social.at.ui;

import X.C05FK;
import X.C1062920dep;
import X.InterfaceC1082820eAv;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommentAtSearchViewHolder extends RecyclerView.ViewHolder {
    public C05FK a;
    public C1062920dep b;
    public final Lazy c;
    public final Lazy d;
    public InterfaceC1082820eAv e;

    public final CommentAtAvaterWithVerify i2() {
        return (CommentAtAvaterWithVerify) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 578));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1030));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 4003));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(X.C1062920dep r14, com.ss.android.ugc.aweme.comment.root.CommentRoot r15, int r16, X.C05FK r17, int r18, boolean r19, java.lang.String r20, com.ss.android.ugc.aweme.comment.constants.CommentColorMode r21) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchViewHolder.h2(X.0dep, com.ss.android.ugc.aweme.comment.root.CommentRoot, int, X.05FK, int, boolean, java.lang.String, com.ss.android.ugc.aweme.comment.constants.CommentColorMode):void");
    }
}
