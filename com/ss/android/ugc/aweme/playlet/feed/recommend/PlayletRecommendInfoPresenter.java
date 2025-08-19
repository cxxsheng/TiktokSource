package com.ss.android.ugc.aweme.playlet.feed.recommend;

import X.C1697090u9g;
import X.C1697140u9l;
import X.C2209308eO;
import X.InterfaceC1697150u9m;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletRecommendInfoPresenter extends FeedKtAsyncPresenter {
    public View q;
    public SmartImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f11634t;
    public TextView u;
    public View v;
    public ViewModel w;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 285));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ("playlet");
        if (interfaceC1697150u9mLJIIIIZZ != null) {
            interfaceC1697150u9mLJIIIIZZ.LJIILJJIL("playlet_from_group_id");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String eventType;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "finish_paly_recommend_single_playlet_show", MapsKt__MapsKt.emptyMap(), LJJIJLIJ(), null);
        String value = MobTrackerChain.Companion.LJI("playlet", "playlet_from_group_id");
        if (value == null) {
            value = String.valueOf(MobTrackerChain.Companion.LJI("playlet", "from_group_id"));
        }
        Intrinsics.checkNotNullParameter(value, "value");
        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ("playlet");
        if (interfaceC1697150u9mLJIIIIZZ != null) {
            interfaceC1697150u9mLJIIIIZZ.LJIIJJI("playlet_from_group_id", value);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.q = view;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 943));
    }

    public static void LJJJJLI(TextView textView, String str, String str2) {
        if (textView != null && str != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse)), 0, str.length(), 33);
            spannableStringBuilder.append((CharSequence) " | ");
            spannableStringBuilder.setSpan(new C2209308eO(textView.getTextSize(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f06158f)), str.length() + 1, str.length() + 2, 33);
            spannableStringBuilder.append((CharSequence) str2);
            try {
                textView.setText(spannableStringBuilder);
                textView.setVisibility(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.rec2.PlayletRecommendInfoPresenter", "appendDivider", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
