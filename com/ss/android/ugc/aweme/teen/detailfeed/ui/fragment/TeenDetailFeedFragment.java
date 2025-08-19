package com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment;

import X.AbstractC1306010jyu;
import X.C1021320cZj;
import X.C1023000ccR;
import X.C1304650jwi;
import X.C1304740jwr;
import X.C1305840jyd;
import X.C1305870jyg;
import X.C1308860k3V;
import X.C1315904yg;
import X.C903803Yj;
import X.C951950alq;
import X.InterfaceC1304780jwv;
import X.InterfaceC1308480k2t;
import X.InterfaceC1403770mWa;
import X.InterfaceC1658006Ul;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS160S0100000_22;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenSearchBoxInfo;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SeekBarType;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyAutoPlayNextAweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyLastAwemeInListEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.detailfeed.model.DetailParams;
import com.ss.android.ugc.aweme.teen.detailfeed.model.GrootParams;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenDetailFeedFragment;
import com.ss.android.ugc.aweme.teen.detailfeed.viewmodel.TeenDetailFeedViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenDetailFeedFragment extends AbstractC1306010jyu implements InterfaceC1304780jwv {
    public static final /* synthetic */ int I = 0;
    public DmtStatusView A;
    public DmtTextView B;
    public DetailParams C;
    public String D;
    public String E;
    public String F;
    public String G;
    public C1023000ccR r;
    public boolean v;
    public GrootParams w;
    public TeenDetailFeedPanel x;
    public FeedSwipeRefreshLayout y;
    public LoadMoreFrameLayout z;
    public Map<Integer, View> o = new LinkedHashMap();
    public final Lazy p = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 677));
    public final Lazy q = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(568));
    public final Lazy s = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 776));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12952t = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 775));
    public final Lazy u = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 774));
    public final C951950alq H = new OnUIPlayListener() { // from class: X.0alq
        public String a;

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
            MutableLiveData<Aweme> mutableLiveData;
            Aweme value;
            List<ImageUrlStruct> list;
            C1305840jyd c1305840jydPV = this.b.PV();
            if (c1305840jydPV != null && (mutableLiveData = c1305840jydPV.d) != null && (value = mutableLiveData.getValue()) != null && value.getAwemeType() == 68 && (list = value.images) != null && list.size() > 1) {
                return;
            }
            this.b.MV();
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayProgressChange(String str, long j, long j2) {
            List<Aweme> value;
            if (!Intrinsics.areEqual(this.a, str) && (value = this.b.NV().a.getValue()) != null) {
                int size = value.size();
                Integer value2 = this.b.NV().l.getValue();
                if (value2 != null) {
                    if (value2.intValue() == size - 1) {
                        EventBusWrapper.post(new TeenNotifyLastAwemeInListEvent(true));
                    } else {
                        EventBusWrapper.post(new TeenNotifyLastAwemeInListEvent(false));
                    }
                    this.a = str;
                }
            }
        }
    };

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/detailfeed/ui/fragment/TeenDetailFeedFragment";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenDetailFeedFragment";
    }

    @Override // X.InterfaceC1306040jyx
    public final C1305840jyd Dp() {
        return PV();
    }

    @Override // X.InterfaceC1306040jyx
    public final C1304650jwi getFeedVM() {
        return NV();
    }

    @Override // X.AbstractC1306010jyu
    public final TeenBaseFeedPanel HV() {
        TeenDetailFeedPanel teenDetailFeedPanel = this.x;
        if (teenDetailFeedPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailFragmentPanel");
            return null;
        }
        return teenDetailFeedPanel;
    }

    public final TeenDetailFeedViewModel NV() {
        return (TeenDetailFeedViewModel) this.p.getValue();
    }

    public final C1304650jwi OV() {
        return (C1304650jwi) this.q.getValue();
    }

    public final C1305840jyd PV() {
        return (C1305840jyd) this.s.getValue();
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.o).clear();
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onDestroy();
        C1305840jyd c1305840jydPV = PV();
        if (c1305840jydPV != null && (interfaceC1308480k2t = c1305840jydPV.a) != null) {
            interfaceC1308480k2t.LJIIL(this.H);
        }
        this.r = null;
        EventBusWrapper.unregister(this);
    }

    public final void MV() {
        int iIntValue;
        List<Aweme> value = NV().a.getValue();
        if (value != null) {
            int size = value.size();
            Integer value2 = NV().l.getValue();
            if (value2 != null && (iIntValue = value2.intValue()) < size - 1) {
                MutableLiveData<Boolean> mutableLiveData = C1308860k3V.LIZ;
                int i = iIntValue + 1;
                C1308860k3V.LIZIZ = i;
                NV().n.setValue(Integer.valueOf(i));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.AbstractC1306010jyu
    public final String FV() {
        String str = this.G;
        if (str != null) {
            switch (str.hashCode()) {
                case -1457625719:
                    if (str.equals("personal_homepage_like")) {
                        return "like_page";
                    }
                    break;
                case -1359906087:
                    if (str.equals("operation_creation_detail")) {
                        return "operation_creation_detail";
                    }
                    break;
                case -1271119582:
                    if (str.equals("homepage_follow")) {
                        return "author_page";
                    }
                    break;
                case -285180908:
                    if (str.equals("sys_push_message")) {
                        return "push_page";
                    }
                    break;
                case 3277:
                    if (str.equals("h5")) {
                        return "h5_page";
                    }
                    break;
                case 366828357:
                    if (str.equals("groot_page")) {
                        return "groot_page";
                    }
                    break;
                case 437224522:
                    if (str.equals("species_pedia_page")) {
                        return "species_pedia_page";
                    }
                    break;
                case 809483594:
                    if (str.equals("others_homepage")) {
                        return "author_page";
                    }
                    break;
                case 954925063:
                    if (str.equals("message")) {
                        return "message_page";
                    }
                    break;
                case 998835423:
                    if (str.equals("general_search")) {
                        return "general_search";
                    }
                    break;
                case 1104663031:
                    if (str.equals("personal_homepage_favourite")) {
                        return "collect_page";
                    }
                    break;
                case 1425879700:
                    if (str.equals("search_result")) {
                        return "vertical_search";
                    }
                    break;
            }
        }
        return "unknown";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        Serializable serializable;
        DetailParams detailParams;
        String string;
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        Bundle arguments = getArguments();
        DetailParams detailParams2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("detail_params");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof DetailParams) || (detailParams = (DetailParams) serializable) == null) {
            detailParams = new DetailParams("", 1, false, MobParamsKt.getEMPTY_MOB_PARAMS(), new GrootParams("", -1, ""));
        }
        this.C = detailParams;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("load_more_text");
        } else {
            string = null;
        }
        this.D = string;
        DetailParams detailParams3 = this.C;
        if (detailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            detailParams3 = null;
        }
        TeenDetailFeedPanel teenDetailFeedPanel = new TeenDetailFeedPanel(detailParams3.getPanelType());
        this.x = teenDetailFeedPanel;
        sparseArrayRegisterComponents.append(0, teenDetailFeedPanel);
        TeenDetailFeedPanel teenDetailFeedPanel2 = this.x;
        if (teenDetailFeedPanel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailFragmentPanel");
            teenDetailFeedPanel2 = null;
        }
        DetailParams detailParams4 = this.C;
        if (detailParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
        } else {
            detailParams2 = detailParams4;
        }
        MobParams mobParams = detailParams2.getMobParams();
        teenDetailFeedPanel2.getClass();
        Intrinsics.checkNotNullParameter(mobParams, "<set-?>");
        teenDetailFeedPanel2.a = mobParams;
        return sparseArrayRegisterComponents;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.o.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handelAutoPlayNextAweme(TeenNotifyAutoPlayNextAweme event) {
        String aid;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.getAid();
        C1305840jyd c1305840jydPV = PV();
        if (c1305840jydPV != null && (mutableLiveData = c1305840jydPV.d) != null && (value = mutableLiveData.getValue()) != null) {
            aid = value.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        MV();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEyeRemindEvent(TeenEyeRemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isShow()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(_$_findCachedViewById(R.id._0nc_res_0x7f0aad80));
            C903803Yj.LIZIZ(arrayList, null).start();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(_$_findCachedViewById(R.id._0nc_res_0x7f0aad80));
            C903803Yj.LIZ(arrayList2).start();
        }
    }

    @Override // X.InterfaceC1304780jwv
    public final void vR(Aweme aweme) {
        TeenSearchBoxInfo teenSearchBoxInfo;
        TeenSearchBoxInfo teenSearchBoxInfo2;
        String word;
        String word2;
        String word3;
        String id = null;
        if (aweme != null) {
            teenSearchBoxInfo = aweme.teenSearchBoxInfo;
        } else {
            teenSearchBoxInfo = null;
        }
        if (teenSearchBoxInfo != null && (teenSearchBoxInfo2 = aweme.teenSearchBoxInfo) != null && (word = teenSearchBoxInfo2.getWord()) != null && word.length() != 0) {
            DmtTextView dmtTextView = this.B;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchText");
                dmtTextView = null;
            }
            TeenSearchBoxInfo teenSearchBoxInfo3 = aweme.teenSearchBoxInfo;
            if (teenSearchBoxInfo3 != null) {
                word2 = teenSearchBoxInfo3.getWord();
            } else {
                word2 = null;
            }
            dmtTextView.setText(word2);
            TeenSearchBoxInfo teenSearchBoxInfo4 = aweme.teenSearchBoxInfo;
            if (teenSearchBoxInfo4 != null) {
                word3 = teenSearchBoxInfo4.getWord();
            } else {
                word3 = null;
            }
            this.E = word3;
            TeenSearchBoxInfo teenSearchBoxInfo5 = aweme.teenSearchBoxInfo;
            if (teenSearchBoxInfo5 != null) {
                id = teenSearchBoxInfo5.getId();
            }
            this.F = id;
            return;
        }
        DmtTextView dmtTextView2 = this.B;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchText");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(getString(R.string.__res_0x7f1188b1));
        this.E = null;
        this.F = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020 A[PHI: r6
      0x0020: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:12:0x001e, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void RV(boolean r21) {
        /*
            r20 = this;
            r3 = r20
            X.0jyd r0 = r3.PV()
            r12 = 0
            if (r0 == 0) goto Ldc
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.d
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
        L13:
            java.lang.String r7 = ""
            if (r0 == 0) goto L1d
            java.lang.String r6 = r0.getAid()
            if (r6 != 0) goto L20
        L1d:
            r6 = r7
            if (r0 == 0) goto L27
        L20:
            java.lang.String r0 = r0.getAuthorUid()
            if (r0 == 0) goto L27
            r7 = r0
        L27:
            com.ss.android.ugc.aweme.teen.detailfeed.model.DetailParams r0 = r3.C
            java.lang.String r11 = "detailParams"
            if (r0 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)
            r0 = r12
        L31:
            com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams r0 = r0.getMobParams()
            java.lang.String r5 = r0.getEnterFrom()
            com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r13 = new com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam
            java.lang.String r19 = "search_result_video_feed_top_bar"
            java.lang.String r14 = ""
            r15 = r14
            r16 = r14
            r18 = r7
            r17 = r6
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r9 = "enter_from"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r9, r5)
            r0 = 0
            r2[r0] = r1
            java.lang.String r8 = "group_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r8, r6)
            r0 = 1
            r2[r0] = r1
            java.lang.String r4 = "author_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r7)
            r0 = 2
            r2[r0] = r1
            java.util.HashMap r10 = kotlin.collections.MapsKt.hashMapOf(r2)
            android.content.Context r1 = r3.getContext()
            java.lang.String r0 = "//teen_mode_only/search"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            java.lang.String r0 = "key_search_request_param"
            r2.withParam(r0, r13)
            java.lang.String r1 = "key_out_guess_word"
            java.lang.String r0 = r3.E
            r2.withParam(r1, r0)
            java.lang.String r1 = "key_out_guess_id"
            java.lang.String r0 = r3.F
            r2.withParam(r1, r0)
            java.lang.String r1 = "special_from"
            java.lang.String r0 = "search_result_video_feed_top_bar"
            r2.withParam(r1, r0)
            java.lang.String r0 = "mob_map"
            r2.withParam(r0, r10)
            r2.open()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r2.appendParam(r9, r5)
            r2.appendParam(r8, r6)
            r2.appendParam(r4, r7)
            java.lang.String r1 = "is_teen_mode"
            java.lang.String r0 = "1"
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.teen.detailfeed.model.DetailParams r0 = r3.C
            if (r0 != 0) goto Lda
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)
        Lb2:
            com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams r0 = r12.getMobParams()
            java.util.HashMap r0 = r0.getExtraMob()
            r2.appendParam(r0)
            if (r21 == 0) goto Lc6
            java.lang.String r1 = "words_content"
            java.lang.String r0 = r3.E
            r2.appendParam(r1, r0)
        Lc6:
            java.lang.String r0 = "enter_search"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenDetailFeedFragment"
            java.lang.String r3 = "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenDetailFeedFragment"
            java.lang.String r4 = "jumpToSearchPage"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        Lda:
            r12 = r0
            goto Lb2
        Ldc:
            r0 = r12
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenDetailFeedFragment.RV(boolean):void");
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        DetailParams detailParams;
        String string;
        boolean z;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("detail_params");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof DetailParams) || (detailParams = (DetailParams) serializable) == null) {
            detailParams = new DetailParams("", 1, false, MobParamsKt.getEMPTY_MOB_PARAMS(), new GrootParams("", -1, ""));
        }
        this.C = detailParams;
        GrootParams grootParams = detailParams.getGrootParams();
        this.w = grootParams;
        if (grootParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grootParams");
            grootParams = null;
        }
        this.r = C1021320cZj.LIZ(grootParams.getReactId());
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("load_more_text");
        } else {
            string = null;
        }
        this.D = string;
        TeenDetailFeedPanel teenDetailFeedPanel = this.x;
        if (teenDetailFeedPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailFragmentPanel");
            teenDetailFeedPanel = null;
        }
        DetailParams detailParams2 = this.C;
        if (detailParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            detailParams2 = null;
        }
        MobParams mobParams = detailParams2.getMobParams();
        teenDetailFeedPanel.getClass();
        Intrinsics.checkNotNullParameter(mobParams, "<set-?>");
        teenDetailFeedPanel.a = mobParams;
        DetailParams detailParams3 = this.C;
        if (detailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            detailParams3 = null;
        }
        if (detailParams3.getPanelType() != 6 && detailParams3.getPanelType() != 7) {
            z = false;
        } else {
            z = true;
        }
        this.v = z;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("enter_from");
        }
        this.G = string2;
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1023000ccR c1023000ccR;
        MutableLiveData<Integer> mutableLiveData;
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<List<Aweme>> mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5;
        MutableLiveData<Integer> mutableLiveData6;
        MutableLiveData<List<Aweme>> mutableLiveData7;
        MutableLiveData<Boolean> mutableLiveData8;
        MutableLiveData<Integer> mutableLiveData9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.y = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.z = (LoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.A = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 4129));
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id._0nc_res_0x7f0aad80).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtil.getStatusBarHeight();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_e_res_0x7f0aaad3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0q);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_5_res_0x7f0aaaee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
        imageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4130));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS40S0100000_2(this, 4131));
        DmtStatusView dmtStatusView = this.A;
        DetailParams detailParams = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4128));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d361e, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8).setText(getString(R.string.__res_0x7f11b77c));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f1150e1);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.LJFF(viewInflate);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        DmtStatusView dmtStatusView2 = this.A;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showOnRefresh(false);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.y;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setCanTouch(false);
        LoadMoreFrameLayout loadMoreFrameLayout = this.z;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.setLoadMoreListener(new InterfaceC1658006Ul() { // from class: X.0jwq
            @Override // X.InterfaceC1658006Ul
            public final void onLoadMore() {
                C1023000ccR c1023000ccR2;
                MutableLiveData<Boolean> mutableLiveData10;
                MutableLiveData<Boolean> mutableLiveData11;
                TeenDetailFeedFragment teenDetailFeedFragment = this.LIZ;
                if (teenDetailFeedFragment.getActivity() != null && teenDetailFeedFragment.isAdded()) {
                    if (!NetworkUtils.isNetworkAvailable(teenDetailFeedFragment.getActivity())) {
                        DmtToast.makeNeutralToast(teenDetailFeedFragment.getActivity(), R.string.__res_0x7f11891f).show();
                        return;
                    }
                    C1304650jwi c1304650jwiOV = teenDetailFeedFragment.OV();
                    if (c1304650jwiOV != null && (mutableLiveData11 = c1304650jwiOV.i) != null) {
                        mutableLiveData11.setValue(Boolean.TRUE);
                    }
                    if (!teenDetailFeedFragment.v || (c1023000ccR2 = teenDetailFeedFragment.r) == null || (mutableLiveData10 = c1023000ccR2.f) == null) {
                        return;
                    }
                    mutableLiveData10.setValue(Boolean.TRUE);
                }
            }
        });
        vV(new ALambdaS912S0100000_28(this, 443));
        if (StringUtilsKt.isNonNullOrEmpty(this.D)) {
            LoadMoreFrameLayout loadMoreFrameLayout2 = this.z;
            if (loadMoreFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
                loadMoreFrameLayout2 = null;
            }
            loadMoreFrameLayout2.setLoadMoreEmptyText(this.D);
        }
        TeenDetailFeedPanel teenDetailFeedPanel = this.x;
        if (teenDetailFeedPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailFragmentPanel");
            teenDetailFeedPanel = null;
        }
        teenDetailFeedPanel.onViewCreated(view, bundle);
        C1304740jwr c1304740jwr = (C1304740jwr) this.f12952t.getValue();
        if (c1304740jwr != null) {
            View view2 = getView();
            if (view2 instanceof SupportSeekBarFrameLayout) {
                supportSeekBarFrameLayout = (SupportSeekBarFrameLayout) view2;
            } else {
                supportSeekBarFrameLayout = null;
            }
            c1304740jwr.a = supportSeekBarFrameLayout;
        }
        C1304740jwr c1304740jwr2 = (C1304740jwr) this.f12952t.getValue();
        if (c1304740jwr2 != null) {
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xm_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            c1304740jwr2.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        C1304740jwr c1304740jwr3 = (C1304740jwr) this.f12952t.getValue();
        if (c1304740jwr3 != null) {
            SeekBarType seekBarType = SeekBarType.DETAIL;
            Intrinsics.checkNotNullParameter(seekBarType, "<set-?>");
            c1304740jwr3.d = seekBarType;
        }
        C1304740jwr c1304740jwr4 = (C1304740jwr) this.f12952t.getValue();
        if (c1304740jwr4 != null) {
            View view4 = getView();
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.xms);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c1304740jwr4.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        NV().d.observe(this, new AObjectS165S0100000_28(this, 150));
        NV().e.observe(this, new AObjectS165S0100000_28(this, 151));
        NV().l.observe(this, new AObjectS165S0100000_28(this, 152));
        if (this.v) {
            C1023000ccR c1023000ccR2 = this.r;
            if (c1023000ccR2 != null && (mutableLiveData9 = c1023000ccR2.g) != null) {
                mutableLiveData9.observe(this, new C1315904yg(new ALambdaS907S0100000_23(this, 469)));
            }
            C1023000ccR c1023000ccR3 = this.r;
            if (c1023000ccR3 != null && (mutableLiveData8 = c1023000ccR3.f) != null) {
                mutableLiveData8.observe(this, new C1315904yg(new ALambdaS907S0100000_23(this, 470)));
            }
        }
        C1304650jwi c1304650jwiOV = OV();
        if (c1304650jwiOV != null && (mutableLiveData7 = c1304650jwiOV.a) != null) {
            mutableLiveData7.observe(this, new AObjectS160S0100000_22(this, 253));
        }
        C1304650jwi c1304650jwiOV2 = OV();
        if (c1304650jwiOV2 != null && (mutableLiveData6 = c1304650jwiOV2.d) != null) {
            mutableLiveData6.observe(this, new AObjectS160S0100000_22(this, 254));
        }
        C1304650jwi c1304650jwiOV3 = OV();
        if (c1304650jwiOV3 != null && (mutableLiveData5 = c1304650jwiOV3.e) != null) {
            mutableLiveData5.observe(this, new AObjectS160S0100000_22(this, 255));
        }
        if (this.v) {
            C1023000ccR c1023000ccR4 = this.r;
            if (c1023000ccR4 != null && (mutableLiveData4 = c1023000ccR4.c) != null) {
                mutableLiveData4.observe(this, new AObjectS160S0100000_22(this, 256));
            }
            C1023000ccR c1023000ccR5 = this.r;
            if (c1023000ccR5 != null && (mutableLiveData3 = c1023000ccR5.d) != null) {
                mutableLiveData3.observe(this, new AObjectS160S0100000_22(this, 257));
            }
            C1023000ccR c1023000ccR6 = this.r;
            if (c1023000ccR6 != null && (mutableLiveData2 = c1023000ccR6.e) != null) {
                mutableLiveData2.observe(this, new AObjectS160S0100000_22(this, 258));
            }
        }
        C1304650jwi c1304650jwiOV4 = OV();
        C1304650jwi c1304650jwi = C1305870jyg.LIZ;
        if (c1304650jwi != null && Intrinsics.areEqual(c1304650jwi, c1304650jwiOV4)) {
            C1305870jyg.LIZ = null;
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.u.getValue();
        if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
            cleanModeEvent.observe(this, new C1315904yg(new ALambdaS912S0100000_28(this, 444)));
        }
        Set of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{5, 51, 10, 11});
        DetailParams detailParams2 = this.C;
        if (detailParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            detailParams2 = null;
        }
        boolean zContains = of.contains(Integer.valueOf(detailParams2.getPanelType()));
        if (TeenEnableAutoPlayExperiment.LIZJ && zContains) {
            C1308860k3V.LIZ.observe(this, new C1315904yg(new ALambdaS912S0100000_28(this, 445)));
        }
        DetailParams detailParams3 = this.C;
        if (detailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            detailParams3 = null;
        }
        if (!detailParams3.getUseOutModel()) {
            DetailParams detailParams4 = this.C;
            if (detailParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParams");
                detailParams4 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(detailParams4.getAid())) {
                LoadMoreFrameLayout loadMoreFrameLayout3 = this.z;
                if (loadMoreFrameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
                    loadMoreFrameLayout3 = null;
                }
                loadMoreFrameLayout3.setEnableLoadMore(false);
                TeenDetailFeedViewModel teenDetailFeedViewModelNV = NV();
                DetailParams detailParams5 = this.C;
                if (detailParams5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailParams");
                } else {
                    detailParams = detailParams5;
                }
                teenDetailFeedViewModelNV.Yk1(detailParams.getAid());
            }
        }
        if (this.v && (c1023000ccR = this.r) != null && (mutableLiveData = c1023000ccR.d) != null) {
            mutableLiveData.setValue(0);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3645, viewGroup, false);
    }
}
