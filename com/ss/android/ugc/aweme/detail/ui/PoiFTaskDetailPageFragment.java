package com.ss.android.ugc.aweme.detail.ui;

import X.C1351240l9r;
import X.C2002107m4;
import X.InterfaceC2137908Ja;
import Y.AObjectS179S0100000_42;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.CircleProgressBar;
import com.ss.android.ugc.aweme.detail.ui.PoiFTaskDetailPageFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFTaskDetailPageFragment extends C1351240l9r {
    public int V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public Aweme f9332X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9333Y;
    public Map<Integer, View> T = new LinkedHashMap();
    public final Set<String> U = new LinkedHashSet();
    public String Z = "";
    public final CountDownTimer H0 = new CountDownTimer(Long.MAX_VALUE, 1000, new CountDownTimer.CountDownTimerListener() { // from class: X.0fCv
        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onFinish() {
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onStart() {
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onTick(long j) {
            PoiFTaskDetailPageFragment poiFTaskDetailPageFragment = this.a;
            int i = poiFTaskDetailPageFragment.V + 1;
            poiFTaskDetailPageFragment.V = i;
            PoiFTaskDetailPageFragment.kW(i);
            this.a.hW();
            PoiFTaskDetailPageFragment poiFTaskDetailPageFragment2 = this.a;
            if (poiFTaskDetailPageFragment2.W != 0) {
                if (!poiFTaskDetailPageFragment2.f9333Y) {
                    poiFTaskDetailPageFragment2._$_findCachedViewById(R.id.t7__res_0x7f0a8475).setVisibility(0);
                } else {
                    poiFTaskDetailPageFragment2._$_findCachedViewById(R.id.t7__res_0x7f0a8475).setVisibility(8);
                }
                CircleProgressBar circleProgressBar = (CircleProgressBar) this.a._$_findCachedViewById(R.id.t7_);
                PoiFTaskDetailPageFragment poiFTaskDetailPageFragment3 = this.a;
                circleProgressBar.setProgress((poiFTaskDetailPageFragment3.V * 100) / poiFTaskDetailPageFragment3.W);
                PoiFTaskDetailPageFragment poiFTaskDetailPageFragment4 = this.a;
                int i2 = (poiFTaskDetailPageFragment4.W - poiFTaskDetailPageFragment4.V) + 1;
                if (i2 >= 0) {
                    TextView textView = (TextView) poiFTaskDetailPageFragment4._$_findCachedViewById(R.id.t79);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2);
                    sb.append('s');
                    textView.setText(StringBuilderCache.release(sb));
                }
            }
        }
    });

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/PoiFTaskDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiFTaskDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.T).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.H0.cancel();
    }

    public static String jW() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void mW() {
        String aid;
        Aweme aweme = this.f9332X;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(this.U, aid) && !this.f9333Y && this.W != 0) {
            if (this.H0.isRunning()) {
                return;
            }
            if (this.H0.isPaused()) {
                this.H0.resume();
            }
            this.H0.start();
            return;
        }
        this.H0.cancel();
    }

    public final void hW() {
        String fTaskSceneName;
        PoiFeedParam poiFeedParam;
        if (this.V > this.W && !TextUtils.isEmpty(this.Z)) {
            this.f9333Y = true;
            this.H0.cancel();
            _$_findCachedViewById(R.id.t7__res_0x7f0a8475).setVisibility(8);
            IPoiRequestApiService iPoiRequestApiServiceLJIIL = PoiRequestApiServiceImpl.LJIIL();
            String poiFTask = this.q.getPoiFTask();
            Intrinsics.checkNotNullExpressionValue(poiFTask, "getPoiFTask(...)");
            FeedParam feedParam = this.q;
            String str = "";
            if (feedParam == null || (poiFeedParam = feedParam.getPoiFeedParam()) == null || (fTaskSceneName = poiFeedParam.getFTaskSceneName()) == null) {
                fTaskSceneName = "";
            }
            String str2 = this.Z;
            if (str2 != null) {
                str = str2;
            }
            iPoiRequestApiServiceLJIIL.LJI(poiFTask, fTaskSceneName, str, new ALambdaS856S0100000_25(this, 150), new ALambdaS909S0100000_25(this, 65));
        }
    }

    public static void kW(int i) {
        Keva repo = Keva.getRepo("poi_repo");
        if (repo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache_key");
            sb.append(jW());
            repo.storeInt(StringBuilderCache.release(sb), i);
        }
    }

    public static void lW(String str) {
        Keva repo = Keva.getRepo("poi_repo");
        if (repo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("f_task_token");
            sb.append(jW());
            repo.storeString(StringBuilderCache.release(sb), str);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.T == null) {
            this.T = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.T.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.T.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int i2 = 0;
        if (Intrinsics.areEqual(this.q.getPoiFTask(), "life_feed")) {
            Keva repo = Keva.getRepo("poi_repo");
            if (repo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cache_key");
                sb.append(jW());
                i = repo.getInt(StringBuilderCache.release(sb), 0);
            } else {
                i = 0;
            }
            this.V = i;
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C2002107m4.Yk1(getActivity(), viewLifecycleOwner, new InterfaceC2137908Ja() { // from class: X.16GS
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    this.a.f9332X = aweme;
                }
            });
            QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(this).get(QPlayVM.class);
            qPlayVM.j.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 77));
            qPlayVM.e.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 78));
            qPlayVM.l.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 79));
            qPlayVM.mPausePlay.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 80));
            qPlayVM.b.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 81));
            qPlayVM.n.observe(viewLifecycleOwner, new AObjectS179S0100000_42(this, 82));
        } else {
            _$_findCachedViewById(R.id.t7__res_0x7f0a8475).setVisibility(8);
        }
        Keva repo2 = Keva.getRepo("poi_repo");
        String str = "";
        if (repo2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("f_task_token");
            sb2.append(jW());
            String string = repo2.getString(StringBuilderCache.release(sb2), "");
            if (string != null) {
                str = string;
            }
        }
        this.Z = str;
        Keva repo3 = Keva.getRepo("poi_repo");
        if (repo3 != null) {
            i2 = repo3.getInt("f_task_time", 0);
        }
        this.W = i2;
        if (Intrinsics.areEqual(this.q.getPoiFTask(), "life_feed") && !TextUtils.isEmpty(this.Z)) {
            return;
        }
        IPoiRequestApiService iPoiRequestApiServiceLJIIL = PoiRequestApiServiceImpl.LJIIL();
        String poiFTask = this.q.getPoiFTask();
        Intrinsics.checkNotNullExpressionValue(poiFTask, "getPoiFTask(...)");
        iPoiRequestApiServiceLJIIL.LJII(poiFTask, this.q.getPoiFeedParam().getFTaskSceneName(), new ALambdaS856S0100000_25(this, 151), new ALambdaS926S0100000_42(this, 195));
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b2b, viewGroup, false);
    }
}
