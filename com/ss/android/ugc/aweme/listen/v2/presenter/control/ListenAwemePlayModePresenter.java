package com.ss.android.ugc.aweme.listen.v2.presenter.control;

import X.C1348770l5s;
import X.C1351160l9j;
import X.C1400400mR9;
import X.C20139813kP;
import X.C20140813kZ;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ListenAwemePlayModePresenter extends C1351160l9j {
    public final boolean i;
    public DuxImageView j;
    public DuxTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public AudioPlayMode f10986m;
    public final Function1<Boolean, Unit> n;
    public final Function1<Boolean, Unit> o;
    public final Function1<AudioPlayMode, Unit> p;
    public final Function1<Boolean, Unit> q;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void b0() {
        AudioPlayMode value;
        MutableLiveData<AudioPlayMode> mutableLiveData;
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU == null || (mutableLiveData = listenAwemeFragmentVMU.r) == null || (value = mutableLiveData.getValue()) == null) {
            value = AudioPlayMode.PLAY_IN_ORDER;
        }
        i0(value);
    }

    public final void e0() {
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && c1400400mR9Y.f != null) {
            return;
        }
        C1400400mR9 c1400400mR9Y2 = Y();
        if (c1400400mR9Y2 != null) {
            c1400400mR9Y2.e = false;
        }
        C1400400mR9 c1400400mR9Y3 = Y();
        if (c1400400mR9Y3 != null) {
            c1400400mR9Y3.f = this.f10986m;
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LJIILLIIL(AudioPlayMode.REPEAT);
        }
    }

    public final void f0() {
        AudioPlayMode audioPlayMode;
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (audioPlayMode = c1400400mR9Y.f) != null) {
            C1400400mR9 c1400400mR9Y2 = Y();
            if (c1400400mR9Y2 != null) {
                c1400400mR9Y2.e = true;
            }
            ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
            if (listenAwemeNewPlayerX != null) {
                listenAwemeNewPlayerX.LJIILLIIL(audioPlayMode);
            }
            C1400400mR9 c1400400mR9Y3 = Y();
            if (c1400400mR9Y3 != null) {
                c1400400mR9Y3.f = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<AudioPlayMode> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        super.onUnBind();
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (mutableLiveData4 = c1400400mR9Y.c) != null) {
            mutableLiveData4.removeObserver(new C1348770l5s(this.o));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (mutableLiveData3 = listenAwemeFragmentVMU.q) != null) {
            mutableLiveData3.removeObserver(new C1348770l5s(this.n));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
        if (listenAwemeFragmentVMU2 != null && (mutableLiveData2 = listenAwemeFragmentVMU2.r) != null) {
            mutableLiveData2.removeObserver(new C1348770l5s(this.p));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU3 = U();
        if (listenAwemeFragmentVMU3 != null && (mutableLiveData = listenAwemeFragmentVMU3.s) != null) {
            mutableLiveData.removeObserver(new C1348770l5s(this.q));
        }
    }

    public void onClick(View view) {
        d0();
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LJ(listenAwemeFragmentVMU, this.f10986m, "player");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0(com.ss.android.ugc.aweme.listen.v2.RefreshParam r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L5
            java.lang.String r0 = r4.c
        L5:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L49
            if (r4 == 0) goto L49
            java.lang.String r2 = r4.c
            if (r2 == 0) goto L43
            int r1 = r2.hashCode()
            r0 = -934531685(0xffffffffc84c2d9b, float:-209078.42)
            if (r1 == r0) goto L55
            r0 = 106006350(0x651874e, float:3.9407937E-35)
            if (r1 == r0) goto L4a
            r0 = 1099846370(0x418e52e2, float:17.79047)
            if (r1 != r0) goto L43
            java.lang.String r0 = "reverse"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.listen.player.AudioPlayMode r1 = com.ss.android.ugc.aweme.listen.player.AudioPlayMode.PLAY_IN_REVERSE
        L2e:
            if (r1 == 0) goto L43
            com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer r0 = r3.X()
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.listen.player.AudioPlayMode r0 = r0.LJIIJ
            if (r1 == r0) goto L43
        L3a:
            com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer r0 = r3.X()
            if (r0 == 0) goto L43
            r0.LJIILLIIL(r1)
        L43:
            if (r4 == 0) goto L49
            java.lang.String r0 = ""
            r4.c = r0
        L49:
            return
        L4a:
            java.lang.String r0 = "order"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.listen.player.AudioPlayMode r1 = com.ss.android.ugc.aweme.listen.player.AudioPlayMode.PLAY_IN_ORDER
            goto L2e
        L55:
            java.lang.String r0 = "repeat"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.listen.player.AudioPlayMode r1 = com.ss.android.ugc.aweme.listen.player.AudioPlayMode.REPEAT
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayModePresenter.a0(com.ss.android.ugc.aweme.listen.v2.RefreshParam):void");
    }

    public final void i0(AudioPlayMode audioPlayMode) {
        this.f10986m = audioPlayMode;
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && !c1400400mR9Y.e) {
            return;
        }
        if (this.i) {
            DuxImageView duxImageView = this.j;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f082ce1);
            }
            View view = getView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("播放列表按钮，当前播放顺序为");
            sb.append(audioPlayMode.getDesc());
            view.setContentDescription(StringBuilderCache.release(sb));
        } else {
            DuxImageView duxImageView2 = this.j;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(audioPlayMode.getIconRes());
            }
            View view2 = getView();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(audioPlayMode.getDesc());
            sb2.append("按钮");
            view2.setContentDescription(StringBuilderCache.release(sb2));
        }
        DuxTextView duxTextView = this.k;
        if (duxTextView != null) {
            duxTextView.setText(audioPlayMode.getTitle());
        }
    }

    @Override // X.C1351160l9j, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        DuxImageView duxImageView;
        DuxTextView duxTextView;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<AudioPlayMode> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        DuxTextView duxTextView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(this, 3024));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n46);
        DuxTextView duxTextView3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxImageView) {
            duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            duxImageView = null;
        }
        this.j = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n47);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof DuxTextView) {
            duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            duxTextView = null;
        }
        this.k = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n48);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof DuxTextView) {
            duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        this.l = duxTextView3;
        if (((Number) ListenAwemePlayerUISimplityOptExperiment.LIZIZ.getValue()).intValue() == 2 && (duxTextView2 = this.l) != null) {
            duxTextView2.setText(getQContext().context().getString(R.string.__res_0x7f115129));
        }
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (mutableLiveData4 = c1400400mR9Y.c) != null) {
            mutableLiveData4.observe(fragment, new C1348770l5s(this.o));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null && (mutableLiveData3 = listenAwemeFragmentVMU.q) != null) {
            mutableLiveData3.observe(fragment, new C1348770l5s(this.n));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
        if (listenAwemeFragmentVMU2 != null && (mutableLiveData2 = listenAwemeFragmentVMU2.r) != null) {
            mutableLiveData2.observe(fragment, new C1348770l5s(this.p));
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU3 = U();
        if (listenAwemeFragmentVMU3 != null && (mutableLiveData = listenAwemeFragmentVMU3.s) != null) {
            mutableLiveData.observe(fragment, new C1348770l5s(this.q));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemePlayModePresenter(Fragment fragment, boolean z) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        MutableLiveData<AudioPlayMode> mutableLiveData;
        AudioPlayMode value;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = z;
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        this.f10986m = (listenAwemeNewPlayerX == null || (listenAwemeFragmentVM = listenAwemeNewPlayerX.LJII) == null || (mutableLiveData = listenAwemeFragmentVM.r) == null || (value = mutableLiveData.getValue()) == null) ? AudioPlayMode.PLAY_IN_ORDER : value;
        this.n = new ALambdaS912S0100000_28(this, 183);
        this.o = new ALambdaS912S0100000_28(this, 186);
        this.p = new ALambdaS912S0100000_28(this, 184);
        this.q = new ALambdaS912S0100000_28(this, 185);
    }
}
