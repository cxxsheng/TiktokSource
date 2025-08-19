package com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.fragment;

import X.InterfaceC20607915di;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class VerifiedExchangeBFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int e = 0;
    public VerifiedExchangeModel.VerifiedExchangeData c;
    public InterfaceC20607915di d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/verifiedexchange/ui/fragment/VerifiedExchangeBFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifiedExchangeBFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            verifiedExchangeData = (VerifiedExchangeModel.VerifiedExchangeData) arguments.getParcelable("data_model");
        } else {
            verifiedExchangeData = null;
        }
        this.c = verifiedExchangeData;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_z_res_0x7f0ac47f);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_v_res_0x7f0ac47b);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_1_res_0x7f0ac481);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_0_res_0x7f0ac480);
        textView.setTextColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        textView2.setTextColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        textView3.setTextColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823")));
        duxTextView.setTextColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")));
        VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData = this.c;
        if (verifiedExchangeData != null) {
            Intrinsics.checkNotNull(verifiedExchangeData);
            textView2.setText(verifiedExchangeData.LJII());
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData2 = this.c;
            Intrinsics.checkNotNull(verifiedExchangeData2);
            textView3.setText(verifiedExchangeData2.LJI());
            String string = getString(R.string.__res_0x7f116580);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.__res_0x7f116582);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
            final URLSpan uRLSpan = new URLSpan("https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/c8ca32a5-b8d6-4cd9-ab1b-49bd0046e622.html");
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan(uRLSpan.getURL()) { // from class: com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.fragment.VerifiedExchangeBFragment.onViewCreated.1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    SmartRouter.buildRoute(this.getContext(), new Uri.Builder().scheme("sslocal").authority("webview").appendQueryParameter("url", uRLSpan.getURL()).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).build().toString()).open();
                }
            }, iIndexOf$default, string2.length() + iIndexOf$default, 33);
            duxTextView.setText(spannableString);
            duxTextView.setLinkTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
            duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        InterfaceC20607915di interfaceC20607915di = this.d;
        if (interfaceC20607915di != null) {
            Intrinsics.checkNotNull(duxTextView);
            interfaceC20607915di.LIZ(duxTextView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d274b, viewGroup, false);
    }
}
