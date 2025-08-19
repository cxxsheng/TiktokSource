package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel;

import X.AbstractC1227920hwx;
import X.C0MRZ;
import X.C2153008Ov;
import X.C2153308Oy;
import X.C509420Jrd;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.ui.FeedVideoRedPacketLynxTemplateView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class FeedVideoRedPacketLynxPanelFragment extends Fragment implements SceneInterface {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10305m = 0;
    public C2153308Oy c;
    public AnimatedConstraintLayout d;
    public FeedVideoRedPacketLynxTemplateView e;
    public QUIManager f;
    public FeedVideoRedPacketLynxPanelRootModule g;
    public Function2<? super Boolean, ? super RedPacketInfo, Unit> h;
    public boolean j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 567));
    public final Lazy l = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 273));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/fund/redpacket/videoredpacket/lynxpanel/FeedVideoRedPacketLynxPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedVideoRedPacketLynxPanelFragment";
    }

    public final void hide() {
        try {
            AnimatedConstraintLayout animatedConstraintLayout = this.d;
            if (animatedConstraintLayout != null) {
                AnimatedConstraintLayout.D1(animatedConstraintLayout, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vid227.lyn115.fee297", "hi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        QUIManager qUIManager;
        super.onDestroyView();
        if (this.g != null && (qUIManager = this.f) != null) {
            qUIManager.unbind(FeedVideoRedPacketLynxPanelRootModule.class);
        }
    }

    public final void onHidden() {
        FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView = this.e;
        if (feedVideoRedPacketLynxTemplateView != null) {
            EventCenter.unregisterJsEventSubscriber("AWEPayVideoRPEvent", feedVideoRedPacketLynxTemplateView);
            feedVideoRedPacketLynxTemplateView.release();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!this.j) {
                this.j = true;
                FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.dj__res_0x7f0a1b6e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
            activity.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        QUIManager qUIManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VisualBottomSheetBehavior visualBottomSheetBehaviorLJFF = VisualBottomSheetBehavior.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ik6));
        visualBottomSheetBehaviorLJFF.k = true;
        visualBottomSheetBehaviorLJFF.l = true;
        visualBottomSheetBehaviorLJFF.b = ((Number) this.k.getValue()).intValue();
        AbstractC1227920hwx abstractC1227920hwx = new AbstractC1227920hwx() { // from class: X.0jtV
            @Override // X.AbstractC1227920hwx
            public final void LIZIZ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    this.LIZ.hide();
                }
            }

            @Override // X.AbstractC1227920hwx
            public final void LIZ(View bottomSheet, float f) {
                MutableLiveData<Float> mutableLiveData;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                C2153008Ov c2153008Ov = (C2153008Ov) this.LIZ.l.getValue();
                if (c2153008Ov != null && (mutableLiveData = c2153008Ov.b) != null) {
                    mutableLiveData.setValue(Float.valueOf(f));
                }
            }
        };
        if (!visualBottomSheetBehaviorLJFF.v.contains(abstractC1227920hwx)) {
            visualBottomSheetBehaviorLJFF.v.add(abstractC1227920hwx);
        }
        C2153008Ov c2153008Ov = (C2153008Ov) this.l.getValue();
        if (c2153008Ov != null) {
            c2153008Ov.a.observe(getViewLifecycleOwner(), new C509420Jrd(new ALambdaS912S0100000_28(this, 146)));
            c2153008Ov.e.observe(getViewLifecycleOwner(), new C509420Jrd(new ALambdaS912S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        }
        if (this.g != null && (qUIManager = this.f) != null) {
            qUIManager.bind(FeedVideoRedPacketLynxPanelRootModule.class, this.c);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1b6e, viewGroup, false);
        this.d = (AnimatedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.ik6);
        FeedVideoRedPacketLynxTemplateView feedVideoRedPacketLynxTemplateView = this.e;
        if (feedVideoRedPacketLynxTemplateView != null) {
            feedVideoRedPacketLynxTemplateView.setCloseCallback(new ALambdaS912S0100000_28(this, 148));
            AnimatedConstraintLayout animatedConstraintLayout = this.d;
            if (animatedConstraintLayout != null) {
                animatedConstraintLayout.addView(feedVideoRedPacketLynxTemplateView, new FrameLayout.LayoutParams(-1, -1));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            FeedVideoRedPacketLynxPanelRootModule feedVideoRedPacketLynxPanelRootModule = new FeedVideoRedPacketLynxPanelRootModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            QUIManager qUIManager = new QUIManager();
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(feedVideoRedPacketLynxPanelRootModule, context);
            this.f = qUIManager;
            this.g = feedVideoRedPacketLynxPanelRootModule;
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxView is null and savedInstanceState == null : ");
        if (bundle == null) {
            z = true;
        }
        sb.append(z);
        C0MRZ.LIZIZ("FeedVideoRedPacketFragment", StringBuilderCache.release(sb));
        onHidden();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
