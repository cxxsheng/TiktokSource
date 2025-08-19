package com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area;

import X.C19VF;
import X.C19VI;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS249S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisualSpeechSharePresenter extends VisualSpeechPresenterParent {
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f10127m;

    public final void LJJIJLIJ() {
        FragmentActivity activity;
        C19VI c19vi;
        Aweme aweme;
        String from;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C19VF c19vf = this.i;
        if (c19vf != null && (mutableLiveData2 = c19vf.f4513m) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        C19VF c19vf2 = this.i;
        if (c19vf2 != null && (mutableLiveData = c19vf2.o) != null) {
            mutableLiveData.setValue("share");
        }
        Fragment fragment = this.h;
        if (fragment != null && (activity = fragment.getActivity()) != null && (c19vi = this.g) != null && (aweme = c19vi.getAweme()) != null) {
            if (aweme.isPaidLiveVideo()) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f111c2e).show();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("event_type", c19vi.getEventType());
            bundle.putString("enter_method", c19vi.e);
            FeedParam feedParamLJJ = c19vi.LJJ();
            if (feedParamLJJ == null || (from = feedParamLJJ.getFrom()) == null) {
                from = "";
            }
            bundle.putString("from", from);
            bundle.putInt("share_aweme_dialog_style", 0);
            ShareService shareService = ShareProxyService.shareService();
            InterfaceC2238708j8<C21629419e5> mOnInternalEventListener = c19vi.mOnInternalEventListener;
            Intrinsics.checkNotNullExpressionValue(mOnInternalEventListener, "mOnInternalEventListener");
            shareService.shareAweme(activity, fragment, aweme, false, mOnInternalEventListener, bundle);
            VisualSpeechTracker.LIZJ(c19vi);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(C19VI panelParams) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<CharSequence> qLiveData;
        CharSequence value;
        QLiveData<CharSequence> qLiveData2;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.k = LJJIJ(R.id.oj2);
        this.l = (ImageView) LJJIJ(R.id.nt9);
        this.f10127m = (TextView) LJJIJ(R.id._3kb_res_0x7f0abffd);
        ImageView imageView = this.l;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new LongTouchListener(imageView, UserPublishActiveness.INVALID_VALUE, true, AFLambdaS356S0000000_4.get$arr$(324)));
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2160));
        }
        View view = this.k;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 554));
        }
        TextView textView = this.f10127m;
        if (textView != null) {
            FeedItemFragmentVM feedItemFragmentVM2 = this.j;
            if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.F4) != null) {
                value = qLiveData2.getValue();
            } else {
                value = null;
            }
            textView.setText(value);
        }
        Fragment fragment = this.h;
        if (fragment != null && (feedItemFragmentVM = this.j) != null && (qLiveData = feedItemFragmentVM.F4) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 26));
        }
    }
}
