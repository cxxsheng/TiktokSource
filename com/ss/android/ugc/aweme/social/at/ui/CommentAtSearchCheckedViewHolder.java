package com.ss.android.ugc.aweme.social.at.ui;

import X.C05FK;
import X.C1062920dep;
import Y.ACListenerS1S0301000_2;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAtSearchCheckedViewHolder extends CommentAtSearchViewHolder {
    public final Lazy f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchCheckedViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(itemView, 721));
    }

    @Override // com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchViewHolder
    public final void h2(C1062920dep item, CommentRoot commentRoot, int i, C05FK c05fk, int i2, boolean z, String searchKey, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        super.h2(item, commentRoot, i, c05fk, i2, z, searchKey, colorMode);
        if (item.LIZ() == null) {
            return;
        }
        if (z) {
            View view = (View) this.f.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = (View) this.f.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        CompoundButton compoundButton = (CompoundButton) this.f.getValue();
        if (compoundButton != null) {
            compoundButton.setChecked(item.LJ);
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) this.f.getValue();
        if (appCompatCheckBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatCheckBox, new ACListenerS1S0301000_2(i, c05fk, appCompatCheckBox, item, 14));
        }
        if (item.LJ && z) {
            CommentAtAvaterWithVerify commentAtAvaterWithVerifyI2 = i2();
            if (commentAtAvaterWithVerifyI2 != null) {
                commentAtAvaterWithVerifyI2.setAlpha(0.5f);
                return;
            }
            return;
        }
        CommentAtAvaterWithVerify commentAtAvaterWithVerifyI22 = i2();
        if (commentAtAvaterWithVerifyI22 == null) {
            return;
        }
        commentAtAvaterWithVerifyI22.setAlpha(1.0f);
    }
}
