package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C03B7;
import X.C1068800doJ;
import X.C14L9;
import X.C14M9;
import X.C14MB;
import X.C14MK;
import X.C1561810qdU;
import X.C1B63;
import X.C1B8J;
import X.C1BKR;
import X.C20293114Lu;
import X.C20295714Mu;
import X.C21629419e5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1231840i3H;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class HangoutMainComponent extends C1B8J implements InterfaceC1067450dm8, InterfaceC1231840i3H {
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final FeedScene b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    public final PageContext LJJIIJZLJL() {
        return (PageContext) this.c.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        RecyclerView recyclerView;
        EventBusWrapper.unregister(this);
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // X.C1B8J
    public final void LJIL() {
        ((QGroupPresenter) this.h.getValue()).unbind();
        ((C20295714Mu) this.e.getValue()).g = null;
        HangoutFeedHistoryManager hangoutFeedHistoryManager = HangoutFeedHistoryManager.LIZ;
        ((AtomicBoolean) HangoutFeedHistoryManager.LIZLLL.getValue()).compareAndSet(false, true);
        ((AtomicBoolean) HangoutFeedHistoryManager.LJIIIZ.getValue()).compareAndSet(false, true);
    }

    @Override // X.C1B8J
    public final void LJJ() {
        this.j = false;
        CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).b, Boolean.FALSE);
        if (this.i) {
            this.i = false;
            CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).d, false);
        }
    }

    @Override // X.C1B8J
    public final void LJJII() {
        C14M9 c14m9Zk1 = ((HangoutPageBridge) this.d.getValue()).Zk1();
        if (c14m9Zk1 != null) {
            c14m9Zk1.LIZIZ.storeString("hangout_consume_date_key", new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(Calendar.getInstance().getTime()));
            c14m9Zk1.LIZIZ.storeInt("hangout_consume_cnt_key", c14m9Zk1.LJ + c14m9Zk1.LIZJ.size());
        }
    }

    public HangoutMainComponent() {
        C14MB c14mb = new C14MB(FeedScene.ID.HOMEPAGE_HANGOUT);
        String eventType = C1BKR.LIZIZ.getEventType();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        c14mb.LIZIZ = eventType;
        c14mb.LIZJ = 39;
        c14mb.LJ = this;
        this.b = c14mb.LIZ();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 36));
        this.d = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 12));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 10));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 13));
        this.g = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 14));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 11));
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        Intent intent;
        Bundle extras = null;
        BtmSDK.INSTANCE.registerBtmPageOnCreate(LJIILIIL().getFragment(), "a1128.b90199", (String) null);
        PageReportPresenter pageReportPresenter = (PageReportPresenter) this.g.getValue();
        pageReportPresenter.getClass();
        FragmentActivity activity = pageReportPresenter.c.LIZIZ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            extras = intent.getExtras();
        }
        HashMap<String, C14L9> map = HangoutLaunchReporter.LJIL;
        if (map.get("hangout_launch_monitor") == null) {
            map.put("hangout_launch_monitor", new HangoutLaunchReporter("hangout_launch_monitor", extras));
        }
        PageHeaderVM pageHeaderVM = (PageHeaderVM) pageReportPresenter.i.getValue();
        pageHeaderVM.getClass();
        pageHeaderVM.f = System.currentTimeMillis();
        EventBusWrapper.register(this);
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("hangout_tab_show", "homepage_hangout", new ArrayList());
    }

    @Override // X.C1B8J
    public final void onResume() {
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity == null || !Intrinsics.areEqual(ActivityStack.getValidTopActivity(), activity)) {
            return;
        }
        boolean z = true;
        this.j = true;
        CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).b, Boolean.TRUE);
        if (!this.k) {
            z = false;
        }
        if (this.i != z) {
            this.i = z;
            CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).d, Boolean.valueOf(z));
        }
    }

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        if (z) {
            handlePageResume(false);
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
        if (this.k) {
            return;
        }
        LJJIIZI(true);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Fragment fragment = LJIILIIL().getFragment();
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
        if (!this.k) {
            return;
        }
        LJJIIZI(false);
        BtmSDK.INSTANCE.onPageHide(LJIILIIL().getFragment(), (Boolean) null);
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
        params.LIZJ("0", "is_related_sug", false, "default");
        C1068800doJ.LIZJ(params, "pre_enter_method", C14MK.LIZIZ, "default");
    }

    public final void LJJIIZI(boolean z) {
        boolean z2;
        if (!LJIILIIL().getFragment().isDetached() && LJIILIIL().getFragment().getActivity() != null) {
            this.k = z;
            CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).c, Boolean.valueOf(z));
            if (z && this.j) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.i != z2) {
                this.i = z2;
                CommonUtilsKt.LJJI(((C20293114Lu) this.f.getValue()).d, Boolean.valueOf(z2));
            }
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && obj != null && event.LIZ == 2) {
            int i = 0;
            int i2 = -1;
            for (Aweme aweme : LJIILIIL().getDataContext()) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(aweme.getAid(), obj)) {
                    i2 = i;
                }
                i = i3;
            }
            if (i2 != -1) {
                LJIILIIL().getDataContext().remove(i2);
                C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
                if (c1b63 != null) {
                    c1b63.LJ();
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0823ee);
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f0823ef);
        if (zIsNightMode) {
            numValueOf = numValueOf2;
        }
        view.setBackgroundResource(numValueOf.intValue());
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
        recyclerView.setPadding(recyclerView.getPaddingLeft(), l, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        recyclerView.setClipToPadding(false);
        ((C20295714Mu) this.e.getValue()).g = this.b;
        ((QGroupPresenter) this.h.getValue()).bind(null, view, null);
    }
}
