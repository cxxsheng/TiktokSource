package com.ss.android.ugc.aweme.interaction.clonex.dialog;

import X.C0LKU;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloneXEmojiCreateGuideDialog extends BottomSheetDialogFragment {
    public SmartImageView ivAvatar;
    public TextView tvGoToCreate;
    public TextView tvNotNow;
    public final String url = C0LKU.LIZ().LIZIZ();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12077a);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.ivAvatar = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgm);
        this.tvNotNow = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1j7_res_0x7f0ab357);
        this.tvGoToCreate = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1jo_res_0x7f0ab344);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) this.url);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.into(this.ivAvatar);
        lightenImageRequestBuilderLoad.display();
        TextView textView = this.tvNotNow;
        if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS896S0100000_12(this, 481));
        }
        TextView textView2 = this.tvGoToCreate;
        if (textView2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView2, new ALambdaS896S0100000_12(this, 482));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("avatar_friend_interaction_section_show", new EventMapBuilder().builder(), "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXEmojiCreateGuideDialog", "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXEmojiCreateGuideDialog", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1063, viewGroup, false);
    }
}
