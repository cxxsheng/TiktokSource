package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.C05O3;
import X.C09BC;
import X.C1298460jmj;
import X.C1306220jzF;
import X.C1306420jzZ;
import X.C1309640k4l;
import X.C1318760kJT;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS42S0100000_4;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeGestureSeekContainer;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeSeekBar;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumLandscapePlayControlWidgetView extends TeenLandscapePlayControlWidgetView {
    public ImageView H0;
    public boolean L0;

    /* renamed from: X, reason: collision with root package name */
    public final Function2<View, MotionEvent, Unit> f12896X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f12897Y;
    public final Lazy Z;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJJII() {
        ImageView imageView = this.K;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0200000_28(this, imageView, 25));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    /* renamed from: LJJIJIL, reason: merged with bridge method [inline-methods] */
    public final C1306220jzF LJIJI() {
        return (C1306220jzF) this.Z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJJIFFI() {
        TeenAlbumFeedFragment teenAlbumFeedFragment;
        Fragment fragment = this.e;
        if ((fragment instanceof TeenAlbumFeedFragment) && (teenAlbumFeedFragment = (TeenAlbumFeedFragment) fragment) != null && teenAlbumFeedFragment.W) {
            LJJI();
        } else {
            super.LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        if (!this.j) {
            C1306420jzZ.LIZ(1, this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJJIIZI() {
        ViewGroup viewGroup = this.E;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            C1306420jzZ.LIZ(1, this.f);
            TrackerAttributionWrapper.LIZLLL("teen_time_bar_page_show", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobAlbumSeekBarShow", "()V", "0");
        }
        super.LJJIIZI();
    }

    public final Boolean LJJIJL() {
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        int iIntValue;
        String albumId;
        String title;
        MutableLiveData<Integer> mutableLiveData2;
        TeenAlbumStatus status;
        Integer currentEpisode;
        MutableLiveData<Integer> mutableLiveData3;
        Integer value2;
        C1306220jzF c1306220jzFLJIJI = LJIJI();
        if (c1306220jzFLJIJI != null && (mutableLiveData = c1306220jzFLJIJI.a) != null && (value = mutableLiveData.getValue()) != null) {
            C1306220jzF c1306220jzFLJIJI2 = LJIJI();
            if (c1306220jzFLJIJI2 != null && (mutableLiveData3 = c1306220jzFLJIJI2.l) != null && (value2 = mutableLiveData3.getValue()) != null) {
                iIntValue = value2.intValue();
            } else {
                iIntValue = 0;
            }
            int iIntValue2 = -1;
            if (iIntValue < value.size() - 1) {
                Aweme curAweme = value.get(iIntValue);
                int i = iIntValue + 1;
                String aid = value.get(i).getAid();
                String str = this.f;
                Intrinsics.checkNotNullParameter(curAweme, "curAweme");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                TeenAlbumInfo teenAlbumInfo = curAweme.teenAlbumInfo;
                if (teenAlbumInfo == null || (albumId = teenAlbumInfo.getAlbumId()) == null) {
                    albumId = "";
                }
                eventMapBuilderNewBuilder.appendParam("album_id", albumId);
                if (str == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                TeenAlbumInfo teenAlbumInfo2 = curAweme.teenAlbumInfo;
                if (teenAlbumInfo2 == null || (title = teenAlbumInfo2.getTitle()) == null) {
                    title = "";
                }
                eventMapBuilderNewBuilder.appendParam("album_title", title);
                String aid2 = curAweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                if (aid == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("to_group_id", aid);
                TeenAlbumInfo teenAlbumInfo3 = curAweme.teenAlbumInfo;
                if (teenAlbumInfo3 != null && (status = teenAlbumInfo3.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                    iIntValue2 = currentEpisode.intValue();
                }
                eventMapBuilderNewBuilder.appendParam("episode", iIntValue2);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                Intrinsics.checkNotNull(mapBuilder);
                c1298460jmj.onEvent("teen_video_next_click", mapBuilder);
                C1306220jzF c1306220jzFLJIJI3 = LJIJI();
                if (c1306220jzFLJIJI3 != null && (mutableLiveData2 = c1306220jzFLJIJI3.f3141m) != null) {
                    mutableLiveData2.setValue(Integer.valueOf(i));
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return null;
    }

    @Override // X.InterfaceC1309380k4L
    public final void LIZIZ(MotionEvent motionEvent) {
        this.f12896X.invoke(null, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView, X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        super.LJIIIZ(c1318760kJT);
        c1318760kJT.al1("choose_episode_panel_show", this, false);
        c1318760kJT.al1("choose_episode_panel_hide", this, false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJIJJLI(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        super.LJIJJLI(z);
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.f12897Y.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.o) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView, X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        LifecycleOwner viewLifecycleOwner;
        MutableLiveData<Unit> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        super.LJII(c1309640k4l);
        Fragment fragment = this.e;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            C1306220jzF c1306220jzFLJIJI = LJIJI();
            if (c1306220jzFLJIJI != null && (mutableLiveData2 = c1306220jzFLJIJI.l) != null) {
                mutableLiveData2.observe(viewLifecycleOwner, new C05O3(new ALambdaS912S0100000_28(this, 403)));
            }
            C1306220jzF c1306220jzFLJIJI2 = LJIJI();
            if (c1306220jzFLJIJI2 != null && (mutableLiveData = c1306220jzFLJIJI2.k) != null) {
                mutableLiveData.observe(viewLifecycleOwner, new C05O3(new ALambdaS888S0100000_4(this, 714)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView, X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view == null) {
            return;
        }
        super.LJIIIIZZ(view);
        ImageView imageView = this.H0;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 538));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.agd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    /* renamed from: LJJIIJ */
    public final void onChanged(C09BC c09bc) {
        if (c09bc == null) {
            return;
        }
        super.onChanged(c09bc);
        String str = c09bc.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -930734455) {
            if (iHashCode == -930407356 && str.equals("choose_episode_panel_show")) {
                LJJI();
                return;
            }
            return;
        }
        if (!str.equals("choose_episode_panel_hide")) {
            return;
        }
        LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJJIII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af8);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bki);
        this.f12920m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af9);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c66);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c67);
        this.s = (TeenLandscapeGestureSeekContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af7);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af__res_0x7f0a078f);
        this.x = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u2g);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbi);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af3);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af4);
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af2);
        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n76);
        this.F = (TeenLandscapeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af6);
        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_pop_time_current);
        this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_pop_time_total);
        this.f12918J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvp);
        this.K = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_play);
        this.H0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.njh);
        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af1);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af0);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af5);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
    public final void LJIL(SeekBar seekBar, boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        super.LJIL(seekBar, z);
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.f12897Y.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.p) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TeenAlbumLandscapePlayControlWidgetView(View view, Function2<? super View, ? super MotionEvent, Unit> doubleClickAction) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(doubleClickAction, "doubleClickAction");
        this.f12896X = doubleClickAction;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f12897Y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 685));
        this.Z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 686));
    }
}
