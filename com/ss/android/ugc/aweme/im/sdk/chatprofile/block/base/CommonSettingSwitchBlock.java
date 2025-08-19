package com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1485705ky;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class CommonSettingSwitchBlock extends AbstractC1755130vfI<CommonSettingSwitchBlock> {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16fe;
    }

    public abstract void LJJIZ(boolean z);

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SwitchCompat LJJIJL() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwitchCompat) value;
    }

    public final DuxTextView LJJIJLIJ() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final DuxTextView LJJIL() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        Context context = LJJI();
        Intrinsics.checkNotNullParameter(context, "context");
        LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
    }

    @Override // X.AbstractC1755130vfI
    public void LJJIIZI() {
        int i;
        int i2;
        if (C1485705ky.LIZ()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        if (C1485705ky.LIZ()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2690));
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            LJJIJL().setTextOn("开启开关");
            LJJIJL().setTextOff("关闭开关");
            LJJIJL().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0M2f
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!host.isEnabled()) {
                        return;
                    }
                    super.onInitializeAccessibilityEvent(host, event);
                }
            });
        }
        LJJIJL().setTrackTintList(AppCompatResources.getColorStateList(LJJI(), i));
        LJJIJL().setThumbTintList(AppCompatResources.getColorStateList(LJJI(), i2));
        LJJIL().setText(this.s.LIZ);
        String str = this.s.LIZIZ;
        if (str != null && str.length() != 0) {
            LJJIJLIJ().setText(this.s.LIZIZ);
            LJJIJLIJ().setVisibility(0);
        } else {
            LJJIJLIJ().setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSettingSwitchBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 561));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 563));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 562));
    }
}
