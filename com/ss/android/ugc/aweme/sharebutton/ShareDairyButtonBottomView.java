package com.ss.android.ugc.aweme.sharebutton;

import X.AbstractC550300LbN;
import X.C0LMC;
import X.C0LML;
import X.C1093580eSH;
import X.C1318760kJT;
import X.C547910LUc;
import X.InterfaceC550250LbI;
import Y.ACListenerS26S0200000_13;
import Y.AObjectS70S0200000_13;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ShareDairyButtonBottomView extends AbstractC550300LbN {
    public final boolean q;
    public final AtomicBoolean r;
    public View s;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        FragmentActivity fragmentActivityLJIILIIL;
        FragmentManager supportFragmentManager;
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = this.l;
        if (fragmentLifecycleCallbacks != null && (fragmentActivityLJIILIIL = LJIILIIL(this.d)) != null && (supportFragmentManager = fragmentActivityLJIILIIL.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
        }
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        C0LMC c0lmcR2;
        C0LML c0lmlLLLLILI;
        final DmtEditText dmtEditTextBu;
        if (this.q && (c0lmcR2 = this.i.r2()) != null && (c0lmlLLLLILI = c0lmcR2.LLLLILI()) != null && (dmtEditTextBu = c0lmlLLLLILI.bu()) != null) {
            TimonTransmit.android_view_View_post(dmtEditTextBu, new Runnable() { // from class: com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView.onShow.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditText = dmtEditTextBu;
                    OneShotPreDrawListener.Companion.add(dmtEditText, new ALambdaS287S0300000_13(dmtEditText, this, dmtEditText, 14));
                }
            });
        }
    }

    public final String LJJIFFI() {
        String eventType;
        String eventType2;
        FeedParam feedParam = this.o;
        String from = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "collection_video")) {
            return "collection_video";
        }
        FeedParam feedParam2 = this.o;
        if (feedParam2 != null) {
            eventType2 = feedParam2.getEventType();
        } else {
            eventType2 = null;
        }
        if (!TextUtils.isEmpty(eventType2)) {
            FeedParam feedParam3 = this.o;
            if (feedParam3 != null) {
                from = feedParam3.getEventType();
            }
            Intrinsics.checkNotNull(from);
            return from;
        }
        FeedParam feedParam4 = this.o;
        if (feedParam4 != null) {
            from = feedParam4.getFrom();
        }
        if (Intrinsics.areEqual(from, "from_profile_self")) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C547910LUc viewModel = this.i.getViewModel();
        viewModel.j.observe(owner, new AObjectS70S0200000_13(this, viewModel, 10));
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
            textView.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f11243a));
        }
        View view2 = this.s;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS26S0200000_13(this, view, 87));
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        Aweme aweme;
        String str;
        TextView textView;
        LJI(videoItemParams);
        View view = this.s;
        if (view != null) {
            view.setEnabled(true);
        }
        View viewLJIILJJIL = LJIILJJIL();
        if (viewLJIILJJIL != null) {
            viewLJIILJJIL.setAlpha(1.0f);
        }
        View view2 = this.s;
        String eventType = null;
        if ((view2 instanceof TextView) && (textView = (TextView) view2) != null) {
            textView.setText(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJFF());
        }
        View view3 = this.s;
        if (view3 != null && view3.isShown() && (aweme = this.a) != null) {
            String strLJJIFFI = LJJIFFI();
            FeedParam feedParam = this.o;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            }
            if (Intrinsics.areEqual(eventType, "collection_video")) {
                str = "share_favourite_video";
            } else {
                str = "share_like_video";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", strLJJIFFI);
            eventMapBuilder.appendParam("from_group_id", aweme.getAid());
            eventMapBuilder.appendParam("enter_method", str);
            eventMapBuilder.appendParam("from_aweme_type", aweme.getAwemeType());
            String str2 = ProfileManager.VERSION;
            eventMapBuilder.appendParam("is_enable", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str2 = "0";
            }
            eventMapBuilder.appendParam("is_own_video", str2);
            eventMapBuilder.appendParam("share_to_story_type", C1093580eSH.LIZIZ.LJFF().LJIIIIZZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView", "com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView", "mobShowShareToDiary", "()V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareDairyButtonBottomView(View view, InterfaceC550250LbI managerContext, boolean z) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.q = z;
        this.r = new AtomicBoolean(false);
    }
}
