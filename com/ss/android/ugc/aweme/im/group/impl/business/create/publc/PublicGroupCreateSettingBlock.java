package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C0FQ7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public abstract class PublicGroupCreateSettingBlock extends CommonSettingTextBlock<PublicGroupCreateSettingBlock> {
    public final Lazy z;

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16fb;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public PublicGroupCreateSettingBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 495));
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIJZLJL() {
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ViewExtensionKt.setMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.content_layout), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), 0);
            IMViewExtKt.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.r7z), UExKt.LIZIZ(16));
            IMViewExtKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id._0o__res_0x7f0aadcd), UExKt.LIZIZ(16));
        }
    }
}
