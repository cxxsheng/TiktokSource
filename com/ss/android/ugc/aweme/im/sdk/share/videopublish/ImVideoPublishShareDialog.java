package com.ss.android.ugc.aweme.im.sdk.share.videopublish;

import X.C0MPN;
import X.C557340Lmj;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImVideoPublishShareDialog extends ImHintDialogFragment {
    public static final C557340Lmj Companion = new Object() { // from class: X.0Lmj
    };
    public Callback<Bundle> callback;
    public Callback<RelationPanelData> callbackWrapper;
    public FragmentActivity curActivity;
    public String curConversationId;
    public Runnable dismissRunnable;
    public C0MPN imVideoPublishShareWidget;
    public Intent intentData;

    public ImVideoPublishShareDialog() {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight((int) UIUtils.dip2Px(getContext(), 420.0f));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C0MPN c0mpn = this.imVideoPublishShareWidget;
        if (c0mpn != null) {
            ImPublishShareCacheViewModel imPublishShareCacheViewModel = c0mpn.n;
            SharePanelViewModel sharePanelViewModel = c0mpn.k;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            Set<IMContact> contacts = sharePanelViewModel.LIZJ();
            imPublishShareCacheViewModel.getClass();
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            imPublishShareCacheViewModel.Yk1().clear();
            imPublishShareCacheViewModel.Yk1().addAll(contacts);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Runnable runnable = this.dismissRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6c);
        Callback<RelationPanelData> callback = null;
        if (textView != null) {
            textView.setText(PlatformAbility.LIZIZ.getBrand().getString(R.string.__res_0x7f114cb6, (Map<String, String>) null));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x2e);
        if (textView2 != null) {
            textView2.setText(PlatformAbility.LIZIZ.getBrand().getString(R.string.__res_0x7f114cb4, (Map<String, String>) null));
        }
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.les);
        this.callbackWrapper = new Callback() { // from class: X.0Lmi
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                if (relationPanelData != null) {
                    if (this.LIZ.isAdded()) {
                        this.LIZ.dismissAllowingStateLoss();
                    }
                    Callback<Bundle> callback2 = this.LIZ.callback;
                    if (callback2 != null) {
                        callback2.run(relationPanelData.getExtra());
                    }
                }
            }
        };
        FragmentActivity fragmentActivity = this.curActivity;
        if (fragmentActivity != null && (intent = this.intentData) != null) {
            Intrinsics.checkNotNull(linearLayout);
            String str = this.curConversationId;
            Callback<RelationPanelData> callback2 = this.callbackWrapper;
            if (callback2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callbackWrapper");
            } else {
                callback = callback2;
            }
            this.imVideoPublishShareWidget = new C0MPN(fragmentActivity, linearLayout, str, callback, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17b9, viewGroup, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImVideoPublishShareDialog(FragmentActivity curActivity, String str, Intent intent, Runnable runnable, Callback<Bundle> callback) {
        this();
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.curActivity = curActivity;
        this.curConversationId = str;
        this.intentData = intent;
        this.callback = callback;
        this.dismissRunnable = runnable;
    }
}
