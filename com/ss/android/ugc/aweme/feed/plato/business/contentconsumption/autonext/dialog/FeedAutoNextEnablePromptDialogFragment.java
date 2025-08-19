package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog;

import X.C08HM;
import X.C1670810tTI;
import X.C1671940tV7;
import X.C855730Xaq;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAutoNextEnablePromptDialogFragment extends FeedAutoNextPromptDialogFragment {
    public static final C1671940tV7 Companion = new C1671940tV7();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/plato/business/contentconsumption/autonext/dialog/FeedAutoNextEnablePromptDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedAutoNextEnablePromptDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment
    public void onPromptShown() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("type")) == null) {
            string = "unknown";
        }
        C08HM.LIZ("autoslide_guide_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", string)));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptCancel() {
        String string;
        Pair[] pairArr = new Pair[2];
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("type")) == null) {
            string = "unknown";
        }
        pairArr[0] = TuplesKt.to("type", string);
        pairArr[1] = TuplesKt.to("action", "close");
        C08HM.LIZ("autoslide_guide_click", MapsKt__MapsKt.mapOf(pairArr));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptLater() {
        String string;
        Pair[] pairArr = new Pair[2];
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("type")) == null) {
            string = "unknown";
        }
        pairArr[0] = TuplesKt.to("type", string);
        pairArr[1] = TuplesKt.to("action", "later");
        C08HM.LIZ("autoslide_guide_click", MapsKt__MapsKt.mapOf(pairArr));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptConfirm() {
        String string;
        String str;
        String string2;
        C855730Xaq.LIZJ.LIZLLL(1, "key_feed_auto_next_enable");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("type");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "launch")) {
            str = "launch_popup";
        } else {
            str = "video_popup";
        }
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        FragmentActivity activity = getActivity();
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(activity);
        if (autoNextViewModelLIZ != null) {
            autoNextViewModelLIZ.al1(str, (QLiveData) autoNextViewModelLIZ.a.getValue());
        }
        Pair[] pairArr = new Pair[2];
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("type")) == null) {
            string2 = "unknown";
        }
        pairArr[0] = TuplesKt.to("type", string2);
        pairArr[1] = TuplesKt.to("action", "turn_on");
        C08HM.LIZ("autoslide_guide_click", MapsKt__MapsKt.mapOf(pairArr));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextPromptDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (viewOnCreateView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.eku);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08129f);
        }
        if (viewOnCreateView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.eky);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f1119bd);
        }
        if (viewOnCreateView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ekw);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f1119b4);
        }
        if (viewOnCreateView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ekt);
        }
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f1119b3);
        }
        return viewOnCreateView;
    }
}
