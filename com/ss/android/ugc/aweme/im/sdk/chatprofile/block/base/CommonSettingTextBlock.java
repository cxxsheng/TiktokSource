package com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import Y.ACListenerS40S0100000_2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class CommonSettingTextBlock<T> extends AbstractC1755130vfI<T> {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16fa;
    }

    public abstract void LJJIZ();

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final DuxTextView LJJIJL() {
        return (DuxTextView) this.w.getValue();
    }

    public final DuxTextView LJJIJLIJ() {
        return (DuxTextView) this.v.getValue();
    }

    public final DuxTextView LJJIL() {
        return (DuxTextView) this.x.getValue();
    }

    @Override // X.AbstractC1755130vfI
    public void LJJIIZI() {
        DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
        if (duxTextViewLJJIJLIJ != null) {
            duxTextViewLJJIJLIJ.setText(this.s.LIZ);
        }
        DuxTextView duxTextViewLJJIJL = LJJIJL();
        if (duxTextViewLJJIJL != null) {
            duxTextViewLJJIJL.setText(this.s.LIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2691));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSettingTextBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((CommonSettingTextBlock) this, 229));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((CommonSettingTextBlock) this, 228));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((CommonSettingTextBlock) this, 231));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((CommonSettingTextBlock) this, 230));
    }
}
