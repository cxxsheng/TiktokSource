package com.ss.android.ugc.aweme.ad.feed.turnarounds;

import X.AbstractC21394618hJ;
import X.C1323370kQu;
import X.C13ZT;
import X.C146D;
import X.C1532150pre;
import X.C1570200qr1;
import X.C1572520qul;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1918690zv6;
import X.C1918700zv7;
import X.C1918830zvK;
import X.C19818112Zc;
import X.C21394918hM;
import X.C21395318hQ;
import X.C21396218hZ;
import X.C951690alQ;
import X.InterfaceC21394818hL;
import X.InterfaceC21395018hN;
import X.InterfaceC21396718he;
import X.InterfaceC944310aZW;
import Y.AObjectS162S0100000_24;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.turnarounds.IAdTurnaroundsService;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CNYUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdCNYTurnaroundsComponent extends AbstractC21394618hJ {
    public C1572520qul G;
    public InterfaceC21395018hN H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS181S0100000_44 f8503J;
    public final AObjectS181S0100000_44 K;
    public final AObjectS181S0100000_44 L;
    public final AObjectS162S0100000_24 M;

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.CNYTurnaround;
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        LJJZZI("adtrace_unselect", null);
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIIJLJLI() {
        super.LJJLIIIJLJLI();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1572520qul c1572520qul = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class);
        }
        this.G = c1572520qul;
        if (c1572520qul != null) {
            c1572520qul.b.observe(fragment, this.f8503J);
            c1572520qul.a.observe(fragment, this.K);
            c1572520qul.c.observe(fragment, this.L);
            c1572520qul.d.observe(fragment, this.M);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIL() {
        this.I = true;
        LJJZ("easter_egg", "othershow", null);
        LJJZZI("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLJ() {
        super.LJJLJ();
        C1572520qul c1572520qul = this.G;
        if (c1572520qul != null) {
            c1572520qul.b.removeObserver(this.f8503J);
            c1572520qul.a.removeObserver(this.K);
            c1572520qul.c.removeObserver(this.L);
            c1572520qul.d.removeObserver(this.M);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        InterfaceC21395018hN interfaceC21395018hNCreateCNYMediaPlayer;
        C1918690zv6 c1918690zv6;
        String strLIZ;
        String strLIZIZ;
        super.LJJJJJL();
        IAdTurnaroundsService.LIZ.getClass();
        IAdTurnaroundsService value = IAdTurnaroundsService.Companion.LIZIZ.getValue();
        if (value != null) {
            interfaceC21395018hNCreateCNYMediaPlayer = value.createCNYMediaPlayer();
        } else {
            interfaceC21395018hNCreateCNYMediaPlayer = null;
        }
        this.H = interfaceC21395018hNCreateCNYMediaPlayer;
        if (interfaceC21395018hNCreateCNYMediaPlayer != null) {
            C1532150pre c1532150pre = C1532150pre.LJ;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c1918690zv6 = C1918830zvK.LIZ;
                C1918690zv6 c1918690zv62 = (C1918690zv6) settingsManager.getValueSafely("cny_compass_enable_gecko_channel_path", C1918690zv6.class, c1918690zv6);
                if (c1918690zv62 != null) {
                    c1918690zv6 = c1918690zv62;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.cny2", "gcnyres2set", "java/lang/Throwable", ProfileManager.VERSION);
                c1918690zv6 = C1918830zvK.LIZ;
            }
            C1918700zv7 c1918700zv7LIZ = c1918690zv6.LIZ();
            if (c1918700zv7LIZ == null || (strLIZ = c1918700zv7LIZ.LIZ()) == null) {
                strLIZ = "interaction_space_script";
            }
            C1918700zv7 c1918700zv7LIZ2 = c1918690zv6.LIZ();
            if (c1918700zv7LIZ2 == null || (strLIZIZ = c1918700zv7LIZ2.LIZIZ()) == null) {
                strLIZIZ = "/resource/cny/compass.mp3";
            }
            String channelPath = ResLoadUtils.getChannelPath(c1532150pre.LJI(), c1532150pre.LIZ(), strLIZ);
            if (channelPath == null) {
                channelPath = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channelPath);
            sb.append(strLIZIZ);
            interfaceC21395018hNCreateCNYMediaPlayer.prepare(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r20v0, types: [X.18hK] */
    @Override // X.AbstractC21394618hJ
    public final C21396218hZ LJJLIIIJJIZ() {
        Context context;
        Fragment fragment;
        String aid;
        Activity activity;
        SimpleDraweeView simpleDraweeView;
        Activity activity2;
        View viewFindViewById;
        View rootView = this.a.getRootView();
        if (rootView == null || (context = rootView.getContext()) == null || (fragment = this.a.getFragment()) == null) {
            return null;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean z = context instanceof Activity;
        if (z && (activity = (Activity) context) != null && (simpleDraweeView = (SimpleDraweeView) activity.findViewById(R.id._27_res_0x7f0a04e2)) != null && z && (activity2 = (Activity) context) != null && (viewFindViewById = activity2.findViewById(R.id._25_res_0x7f0a04e0)) != null) {
            this.C = simpleDraweeView;
            return new C21396218hZ(simpleDraweeView, viewFindViewById, fragment, 1, false, true, true, 0, 0, 0, LJJLIIIJL(), "/cny/turnarounds/image/", aid, true, new InterfaceC21396718he() { // from class: X.18hK
                @Override // X.InterfaceC21396718he
                public final void LIZ() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJLJ();
                }
            }, new ALambdaS928S0100000_44(this, 50));
        }
        return null;
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        QArchLiveData<Object> qArchLiveData;
        C21395318hQ c21395318hQ = this.A;
        if (c21395318hQ != null && (qArchLiveData = c21395318hQ.e) != null) {
            qArchLiveData.setValue(null);
        }
        super.LJJIZ(i);
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        LJJLJLI(true);
        if (this.I) {
            InterfaceC21394818hL interfaceC21394818hL = this.B;
            if (interfaceC21394818hL != null) {
                interfaceC21394818hL.LIZ();
            }
            LJJLL(0);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLJLI(boolean z) {
        C13ZT c13zt;
        ISimplifyPlayer iSimplifyPlayer;
        WeakReference<C13ZT> weakReference = C1323370kQu.LIZ.a;
        if (weakReference != null && (c13zt = weakReference.get()) != null && (iSimplifyPlayer = c13zt.a) != null) {
            iSimplifyPlayer.setVolume(1.0f, 1.0f);
        }
        super.LJJLJLI(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCNYTurnaroundsComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f8503J = new AObjectS181S0100000_44(this, 45);
        this.K = new AObjectS181S0100000_44(this, 44);
        this.L = new AObjectS181S0100000_44(this, 46);
        this.M = new AObjectS162S0100000_24(this, 10);
    }

    public final void LJJLL(int i) {
        Context context;
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            Aweme aweme = this.a.getAweme();
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            if (CNYUtils.LIZ(context, aweme, z)) {
                this.I = false;
            }
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIJ(C21394918hM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.LIZ;
        if (i != 0) {
            if (i == 1) {
                LJJZZI("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
                return;
            }
            return;
        }
        Pair[] pairArr = new Pair[1];
        String str = result.LIZIZ;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("fail_reason", str);
        LJJZ("easter_egg", "othershow_fail", MapsKt__MapsKt.mutableMapOf(pairArr));
        LJJZZI("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1)));
    }

    public final void LJJZZI(String str, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        String string2;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            Long creativeId = awemeRawAdLIZIZ.getCreativeId();
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "0";
            }
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", str, string, logExtra, string2, null, "cny_egg_component", 32));
            c1570200qr1LIZ.LJIILIIL.LIZLLL(40001, "ad_rit");
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
        }
    }

    public final void LJJZ(String str, String str2, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str2, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL(str, "refer");
            c19818112ZcLIZ.LIZJ("turn", "trigger_method");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
