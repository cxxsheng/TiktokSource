package com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog;

import X.C08HN;
import X.C1091750ePK;
import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedAutoNextEnablePromptStyle1DialogFragment extends FeedAutoNextPromptDialogFragment implements InterfaceC2256481DDn {
    public static final C1091750ePK Companion = new Object() { // from class: X.0ePK
    };
    public Aweme mAweme;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/plato/business/pad/palycontrol/autoplay/dialog/FeedAutoNextEnablePromptStyle1DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedAutoNextEnablePromptStyle1DialogFragment";
    }

    public final Aweme getMAweme() {
        return this.mAweme;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment
    public void onPromptShown() {
        C08HN.LIZ("autoslide_pop_show", null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptCancel() {
        C08HN.LIZ("autoslide_pop_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "cancel")));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptLater() {
        C08HN.LIZ("autoslide_pop_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "cancel")));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment
    public boolean onPromptConfirm() {
        if (this.mAweme != null && getContext() != null) {
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            builder.LIZJ(this.mAweme);
            builder.LJII("FeedAutoNextEnablePromptStyle2DialogFragment");
            LongPressPanelLauncher.LIZIZ(getContext(), new LongPressDialogConfig(builder), LongPressPanelOccasion.STANDARD);
        }
        C08HN.LIZ("autoslide_pop_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "open")));
        return true;
    }

    public final void setMAweme(Aweme aweme) {
        this.mAweme = aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextPromptDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.eku)).setImageResource(R.drawable.__res_0x7f0812a0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.eky)).setText(R.string.__res_0x7f1119b8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ekw)).setText(R.string.__res_0x7f1119b7);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ekt)).setText(R.string.__res_0x7f1119b6);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ekv)).setText(R.string.__res_0x7f1119b5);
        }
        return viewOnCreateView;
    }
}
