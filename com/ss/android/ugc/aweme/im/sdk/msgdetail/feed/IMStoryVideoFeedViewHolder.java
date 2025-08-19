package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.AbstractC1681660tkn;
import X.C0G0D;
import X.C0KV4;
import X.C0LRC;
import X.C0M17;
import X.C0MGX;
import X.C0MZI;
import X.C1065250dia;
import X.C10838045p;
import X.C1240304mU;
import X.C1280360jJX;
import X.C1351240l9r;
import X.C1670800tTH;
import X.C1681900tlB;
import X.C1707880uR5;
import X.C1731680v3T;
import X.C1733910v74;
import X.C1733920v75;
import X.C1746020vQb;
import X.C1752000vaF;
import X.C1752010vaG;
import X.C1752030vaI;
import X.C1752200vaZ;
import X.C1752310vak;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C20456814uR;
import X.C2350161GsN;
import X.C23573095k;
import X.C405980FpB;
import X.C515560K3r;
import X.C558610Lom;
import X.C558620Lon;
import X.C574620MYv;
import X.InterfaceC1240004mR;
import X.InterfaceC2351151Gty;
import X.InterfaceC558320LoJ;
import X.RunnableC1751980vaD;
import Y.ATListenerS453S0200000_33;
import Y.ATListenerS639S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bytedance.io.BdFileSystem;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLivePhotoSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaVideoOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoPlayTouchBarSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.HistoryMediaActivity;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.VideoSource;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.IMStoryVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.StoryVideoSeekBarUtil;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class IMStoryVideoFeedViewHolder extends AbsIMStoryTypeViewHolder implements InterfaceC2351151Gty {
    public static final /* synthetic */ int P0 = 0;
    public View A;
    public View B;
    public FrameLayout C;
    public LinearLayout D;
    public TextView E;
    public View F;
    public TextView G;
    public final boolean H;
    public boolean H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C1670800tTH f10783J;
    public StoryVideoSeekBarUtil K;
    public final SeekBarAnimateState L;
    public final RunnableC1751980vaD L0;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f10784O;
    public EncryptedVideoContent P;
    public long Q;
    public C1752030vaI R;
    public Boolean S;
    public boolean T;
    public boolean U;
    public final Lazy V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f10785X;

    /* renamed from: Y, reason: collision with root package name */
    public int f10786Y;
    public boolean Z;
    public FrameLayout r;
    public DmtStatusView s;

    /* renamed from: t, reason: collision with root package name */
    public RemoteImageView f10787t;
    public KeepSurfaceTextureView u;
    public ImageView v;
    public ImageView w;
    public String x;
    public View y;
    public CustomizedUISeekBar z;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public boolean LIZIZ() {
        return !(this instanceof IMOnceViewVideoFeedViewHolder);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public int LJI() {
        return R.layout.__res_0x7f0d17e1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILIIL() {
    }

    public void LJIJJLI() {
    }

    public void LJJI(C1752000vaF c1752000vaF) {
    }

    public Postprocessor LJJIIZI() {
        return null;
    }

    public int LJJJJIZL() {
        return 0;
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2351151Gty
    public void onVideoSizeChanged(int i, int i2) {
    }

    public boolean LJJIFFI() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final SimpleDraweeView LJFF() {
        return LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIZ() {
        LJIJ(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIL() {
        Log.INSTANCE.d("ch.kb", "onResume");
        LJIJJ();
    }

    public final ImageView LJJIII() {
        ImageView imageView = this.v;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
        return null;
    }

    public final FrameLayout LJJIIJ() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playVideoLayout");
        return null;
    }

    public final TTVideoPlayerManager LJJIIZ() {
        return (TTVideoPlayerManager) this.f10785X.getValue();
    }

    public final RemoteImageView LJJIJ() {
        RemoteImageView remoteImageView = this.f10787t;
        if (remoteImageView != null) {
            return remoteImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
        return null;
    }

    public final CustomizedUISeekBar LJJIJIIJI() {
        CustomizedUISeekBar customizedUISeekBar = this.z;
        if (customizedUISeekBar != null) {
            return customizedUISeekBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
        return null;
    }

    public final KeepSurfaceTextureView LJJIJIIJIL() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.u;
        if (keepSurfaceTextureView != null) {
            return keepSurfaceTextureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoTextureView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void unBind() {
        if (this.Q > 0) {
            LJJIJL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIJJI() {
        Log.INSTANCE.d("ch.kb", "onPause");
        LJJIIZ().LJIIJ();
    }

    public void LJIJJ() {
        String uuid;
        LJJIIZ().LJIIJJI();
        C1733910v74 c1733910v74 = C1733910v74.a;
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1733910v74.getClass();
        C1733910v74.LJFF(jCurrentTimeMillis, uuid);
    }

    public final void LJJ() {
        TimonTransmit.android_view_View_removeCallbacks(this.q, this.L0);
        DmtStatusView dmtStatusView = this.s;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
    }

    public final String LJJII() {
        String uuid;
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        return VideoSource.LIZ(uuid, this.R);
    }

    public void LJJJI() {
        TimonTransmit.android_view_View_removeCallbacks(this.q, this.L0);
        TimonTransmit.android_view_View_postDelayed(this.q, this.L0, 400L);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void onDestroy() {
        super.onDestroy();
        LJJIIZ().d = null;
        LJJIIZ().LJIILJJIL();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LJIILL() {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "onViewHolderUnSelected", null);
        if (CommonExtKt.LJJJJJ(this.e)) {
            LJJIIZ().LJJII();
        } else {
            LJJIIZ().LJIIJ();
        }
        EventBusWrapper.unregister(this);
        this.H0 = false;
    }

    public final void LJJIZ() {
        StoryPictureContent storyPictureContent;
        BaseContent baseContent = this.e;
        UrlModel urlModelLJ = null;
        if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null) {
            urlModelLJ = C0MGX.LJ(storyPictureContent.getUrl(), storyPictureContent.getPicturePath(this.c));
        }
        new DownloadPicOrVideoUtil().LIZIZ(this.d, urlModelLJ, this.c);
    }

    public final void LJJJJI() {
        int iLJJJJIZL = LJJJJIZL();
        if (iLJJJJIZL < 0) {
            return;
        }
        C10838045p c10838045p = new C10838045p(iLJJJJIZL);
        LJJIJIIJIL().setOutlineProvider(c10838045p);
        LJJIJIIJIL().setClipToOutline(true);
        LJJIJ().setOutlineProvider(c10838045p);
        LJJIJ().setClipToOutline(true);
    }

    public void onPlayComplete() {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "onPlayComplete", null);
        C1754270vdu.LIZIZ().LJJIL();
        C1731680v3T.LIZ.LJIILIIL(this.c);
        LJIJI("im_video_play_finish");
        if (CommonExtKt.LJJJJJ(this.e)) {
            LJJIJ().animate().alpha(1.0f).setDuration(500L).start();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LJIILJJIL() {
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "onViewHolderSelected", null);
        String strLJJII = LJJII();
        C1752310vak.LJ(strLJJII);
        if (Intrinsics.areEqual(this.S, Boolean.FALSE)) {
            LJJJIL(R.string.__res_0x7f114529);
            C558610Lom c558610Lom = new C558610Lom(5);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "onViewHolderSelected";
            C1752310vak.LIZIZ(strLJJII, c558620Lon);
            C1752310vak.LJFF(strLJJII, UGCMonitor.TYPE_VIDEO, false);
        } else {
            LJJJI();
            if (Intrinsics.areEqual(this.S, Boolean.TRUE) && LJJIJIIJIL().c) {
                this.T = false;
                LJIJJ();
                C1752310vak.LIZ(strLJJII, this.U);
                C1754270vdu.LIZIZ().LJJIL();
                C1731680v3T.LIZ.LJIILJJIL(this.c);
            } else {
                this.T = true;
            }
        }
        EventBusWrapper.register(this);
    }

    public void reset() {
        IMLog.i("save_video, IMStoryVideoFeedViewHolder reset");
        this.U = false;
        this.R = new C1752030vaI(0);
        ImageView imageView = null;
        this.S = null;
        this.T = false;
        this.f10784O = null;
        this.P = null;
        this.f10786Y = 0;
        this.Q = 0L;
        LJJIJ().setAlpha(1.0f);
        LJJIII().setAlpha(0.0f);
        ImageView imageView2 = this.w;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pauseControlButton");
            imageView2 = null;
        }
        imageView2.setAlpha(0.0f);
        LJJIII().setVisibility(8);
        ImageView imageView3 = this.w;
        if (imageView3 != null) {
            imageView = imageView3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("pauseControlButton");
        }
        imageView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILLIIL() {
        Boolean boolValueOf;
        FragmentActivity fragmentActivity;
        String str;
        Message message = this.c;
        String str2 = C1848800y6N.LIZ;
        if (message != null) {
            if (IMEnum.ConversationType.GROUP_CHAT == message.getConversationType()) {
                str = "group";
            } else {
                str = "private";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "message");
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("enter_method", "fullscreen_click");
            C1866710yZG.LJFF("download_video_chat", c1849320y7D.builder());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save_video IMStoryVideoFeedViewHolder video = ");
        sb.append(this.P);
        sb.append(" msgContent = ");
        sb.append(this.e);
        sb.append(", ");
        BaseContent baseContent = this.e;
        if (baseContent != null) {
            boolValueOf = Boolean.valueOf(CommonExtKt.LJJJJJ(baseContent));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(",  ");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getAvTools().LJII());
        IMLog.i(StringBuilderCache.release(sb));
        BaseContent baseContent2 = this.e;
        if (baseContent2 != null && CommonExtKt.LJJJJJ(baseContent2)) {
            if (platformAbility.getAvTools().LJII() && ((Boolean) ImLivePhotoSaveOptExperiment.LIZ.getValue()).booleanValue()) {
                Activity activityLIZIZ = C1280360jJX.LIZIZ(this.d);
                if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
                    C1240304mU c1240304mU = LivePhotoSaveChooseDialog.Companion;
                    FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    InterfaceC1240004mR interfaceC1240004mR = new InterfaceC1240004mR() { // from class: X.0JdL
                        @Override // X.InterfaceC1240004mR
                        public final void LIZ() {
                            this.LIZ.LJJIZ();
                        }

                        @Override // X.InterfaceC1240004mR
                        public final void LIZIZ() {
                            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = this.LIZ;
                            iMStoryVideoFeedViewHolder.getClass();
                            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveLivePhoto new start", null);
                            MediaProcessor.LJ(iMStoryVideoFeedViewHolder.c, new ALambdaS896S0100000_12(iMStoryVideoFeedViewHolder, 464));
                        }
                    };
                    c1240304mU.getClass();
                    if (!supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
                        LivePhotoSaveChooseDialog livePhotoSaveChooseDialog = new LivePhotoSaveChooseDialog();
                        livePhotoSaveChooseDialog.setListener(interfaceC1240004mR);
                        livePhotoSaveChooseDialog.show(supportFragmentManager, (String) null);
                        return;
                    }
                    return;
                }
                return;
            }
            LJJIZ();
            return;
        }
        C1280360jJX.LIZIZ(this.d);
        new IMStoryVideoUtil(this.e, this.c, null).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LJIIZILJ() {
        boolean z;
        long jLIZJ;
        String strLIZLLL;
        String str;
        Message message = this.c;
        if (message == null) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null && (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) == null) {
            z = true;
        } else {
            z = contentObj instanceof StoryVideoContent;
        }
        if (!z) {
            contentObj = null;
        }
        StoryVideoContent storyVideoContent = (StoryVideoContent) contentObj;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShowOriginPicBtn start ");
        sb.append(message.getUuid());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!ImMediaVideoOptExperiment.LIZ() || message.isSelf() || storyVideoContent == null || !storyVideoContent.isSendRaw()) {
            return false;
        }
        if (C1900090zR6.LIZ(C1752010vaG.LJ(message, ".mp4"))) {
            IMLog2.LJIIJ(iMModuleTag, "shouldShowOriginPicBtn originLocalPath checkFileExists", null);
            return false;
        }
        C1752000vaF c1752000vaFLJII = C1752010vaG.LJII(message);
        if (c1752000vaFLJII != null) {
            jLIZJ = c1752000vaFLJII.LIZJ();
            strLIZLLL = c1752000vaFLJII.LIZLLL();
        } else {
            jLIZJ = 0;
            strLIZLLL = null;
        }
        String str2 = C0KV4.LIZ;
        if (strLIZLLL == null) {
            str = "";
        } else {
            str = strLIZLLL;
        }
        boolean zLIZIZ = C0KV4.LIZIZ(str);
        if (zLIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldShowOriginPicBtn isDownloading ");
            sb2.append(zLIZIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shouldShowOriginPicBtn dataSize ");
        sb3.append(jLIZJ);
        sb3.append(" originalUrl ");
        sb3.append(strLIZLLL);
        sb3.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        if (jLIZJ <= 0 || !IMExtensionsKt.isNonNullOrEmpty(strLIZLLL)) {
            return false;
        }
        return true;
    }

    public void LJIL() {
        String uuid;
        C1351240l9r c1351240l9r;
        StoryVideoSeekBarUtil storyVideoSeekBarUtil = null;
        if (CommonExtKt.LJJJJJ(this.e)) {
            if (this.a.LJ.getActivity() == null) {
                return;
            }
            Fragment fragment = this.a.LJ;
            if ((fragment instanceof C1351240l9r) && (c1351240l9r = (C1351240l9r) fragment) != null) {
                c1351240l9r.back(true);
                return;
            }
            return;
        }
        if (LJJIIZ().LJIIIZ()) {
            LJJIIZ().LJIIJ();
            if (this.M) {
                StoryVideoSeekBarUtil storyVideoSeekBarUtil2 = this.K;
                if (storyVideoSeekBarUtil2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBarUtil");
                } else {
                    storyVideoSeekBarUtil = storyVideoSeekBarUtil2;
                }
                SeekBarState.Action action = SeekBarState.Action.PAUSE;
                storyVideoSeekBarUtil.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                storyVideoSeekBarUtil.a.LJFF(action);
                return;
            }
            return;
        }
        LJJIIZ().LJIIJJI();
        C1733910v74 c1733910v74 = C1733910v74.a;
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1733910v74.getClass();
        C1733910v74.LJFF(jCurrentTimeMillis, uuid);
        if (!this.M) {
            return;
        }
        StoryVideoSeekBarUtil storyVideoSeekBarUtil3 = this.K;
        if (storyVideoSeekBarUtil3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBarUtil");
        } else {
            storyVideoSeekBarUtil = storyVideoSeekBarUtil3;
        }
        SeekBarState.Action action2 = SeekBarState.Action.RESUME;
        storyVideoSeekBarUtil.getClass();
        Intrinsics.checkNotNullParameter(action2, "action");
        storyVideoSeekBarUtil.a.LJFF(action2);
    }

    public void onRenderStart() {
        Vibrator vibrator;
        C1733920v75 c1733920v75LIZIZ;
        String uuid = null;
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "onRenderStart start", null);
        LJJIJ().setAlpha(0.0f);
        LJJ();
        C1733910v74 c1733910v74 = C1733910v74.a;
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1733910v74.getClass();
        if (uuid != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid)) != null) {
            c1733920v75LIZIZ.LJIIIIZZ = Long.valueOf(jCurrentTimeMillis);
        }
        C1733910v74.LIZLLL(this.c);
        Message message2 = this.c;
        if (message2 != null && !C574620MYv.LIZJ(message2, false)) {
            int msgType = message2.getMsgType();
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(msgType, PushMessageHelper.MESSAGE_TYPE);
            C1866710yZG.LJFF("im_duoshan_unavailable_video_display", c1849320y7D.builder());
        }
        if (CommonExtKt.LJJIIZI(this.c) && !this.H0) {
            Object systemService = this.d.getSystemService("vibrator");
            if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                vibrator.vibrate(50L);
            }
            this.H0 = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LJIIIIZZ() {
        super.LJIIIIZZ();
        Context context = null;
        if (this.M) {
            View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.k_c)).inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            this.y = viewInflate;
            C1707880uR5.LJFF(viewInflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldr);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.D = linearLayout;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldq);
            CustomizedUISeekBar customizedUISeekBar = (CustomizedUISeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            customizedUISeekBar.setDefaultAnimateState(this.L);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
            this.z = customizedUISeekBar;
            LJJIJIIJI().setPadding(0, C23573095k.LIZLLL(14), 0, C23573095k.LIZLLL(2));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldp);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldl);
            C1707880uR5.LJFF(LJJIJIIJI());
            View view = this.A;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarMaskLayer");
                view = null;
            }
            C1707880uR5.LJFF(view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            this.C = frameLayout;
            int i = (int) ImVideoPlayTouchBarSetting.LIZIZ;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarTouchView");
                frameLayout = null;
            }
            C1065250dia.LIZLLL(i, frameLayout);
            FrameLayout frameLayout2 = this.C;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarTouchView");
                frameLayout2 = null;
            }
            C1707880uR5.LJFF(frameLayout2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldk);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.E = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldm);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.ldo);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.G = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            LJJIJIIJI().LJFF(SeekBarState.Action.VIDEO_CHANGE);
            C2350161GsN c2350161GsN = LJJIIZ().c;
            c2350161GsN.a.setIntOption(402, 1);
            c2350161GsN.a.setIntOption(509, 1);
        }
        View view2 = this.q;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.oe3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(frameLayout3, "<set-?>");
        this.r = frameLayout3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_8_res_0x7f0a9226);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        Intrinsics.checkNotNullParameter(remoteImageView, "<set-?>");
        this.f10787t = remoteImageView;
        LJJIJ().setAlpha(1.0f);
        LJJIJ().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zbt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        Intrinsics.checkNotNullParameter(keepSurfaceTextureView, "<set-?>");
        this.u = keepSurfaceTextureView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.na__res_0x7f0a59ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.v = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullParameter(imageView2, "<set-?>");
        this.w = imageView2;
        LJJJJI();
        LJJIJIIJIL().setSurfaceTextureListener(new C0M17() { // from class: X.0vaB
            @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.LJJIIZ().LJJII();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i2, int i3) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.LJJIIZ().LJJI(this.a.LJJIJIIJIL().getSurface());
                IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = this.a;
                if (iMStoryVideoFeedViewHolder.T) {
                    iMStoryVideoFeedViewHolder.LJIILJJIL();
                }
            }
        });
        DmtStatusView dmtStatusView = this.s;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(view2.getContext()));
        GestureDetector gestureDetector = new GestureDetector(this.d, new GestureDetector.SimpleOnGestureListener() { // from class: X.0vQj
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
                this.a.LJIJ(true);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJIL();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJ(e.getX(), e.getY());
                return true;
            }
        });
        if (this.N) {
            C1670800tTH c1670800tTH = this.f10783J;
            KeepSurfaceTextureView keepSurfaceTextureViewLJJIJIIJIL = LJJIJIIJIL();
            FrameLayout frameLayoutLJJIIJ = LJJIIJ();
            c1670800tTH.getClass();
            if (keepSurfaceTextureViewLJJIJIIJIL != null) {
                context = keepSurfaceTextureViewLJJIJIIJIL.getContext();
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1670800tTH.b.LJIIIIZZ((FragmentActivity) context);
            c1670800tTH.b.LJIIIZ(keepSurfaceTextureViewLJJIJIIJIL);
            c1670800tTH.c = frameLayoutLJJIIJ;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJJIIJ(), new ATListenerS453S0200000_33(this, gestureDetector, 0));
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS559S0200000_34(view2, this, 88));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAudioRecord(C1752200vaZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = this.c;
        if (message != null) {
            message.getUuid();
        }
        throw null;
    }

    public final void LJJJIL(int i) {
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.d.getString(i));
        LJJ();
        if (!CommonExtKt.LJJJJJ(this.e)) {
            LJJJJ(false);
        }
    }

    public void LLD(boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadingSwitch ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            LJIJI("im_video_playing_loading");
        }
    }

    @Override // X.InterfaceC2351151Gty
    public final void onError(String str) {
        LJJ();
        LJJJIL(R.string.__res_0x7f114cb0);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError errorMessage ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageRecalled(C0LRC event) {
        String uuid;
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid, event.LIZ)) {
            LJJIIZ().LJIIJ();
        }
    }

    public final void LJIJI(String str) throws JSONException {
        Integer numValueOf;
        String str2;
        if (this.c == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Message message = this.c;
        Long lValueOf = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf = null;
        }
        jSONObject.put(PushMessageHelper.MESSAGE_TYPE, numValueOf);
        Message message2 = this.c;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getSender());
        }
        jSONObject.put("from_user_id", lValueOf);
        Message message3 = this.c;
        int i = 1;
        if (message3 != null && C20456814uR.LIZIZ(message3)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        jSONObject.put("chat_type", str2);
        Message message4 = this.c;
        if (message4 == null || !message4.isSelf()) {
            i = 0;
        }
        jSONObject.put("is_from_me", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder", "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder", "addVideoPlayPoint", "(Ljava/lang/String;)V", "0");
    }

    public final void LJJJJ(boolean z) {
        if (z) {
            if (LJJIII().getVisibility() == 0) {
                final ImageView imageViewLJJIII = LJJIII();
                if (LJJIII().getVisibility() == 0 && imageViewLJJIII != null) {
                    imageViewLJJIII.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0Uap
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageViewLJJIII.setVisibility(8);
                        }
                    }).start();
                    return;
                }
                return;
            }
            return;
        }
        if (LJJIII().getVisibility() == 0) {
            return;
        }
        ImageView imageViewLJJIII2 = LJJIII();
        imageViewLJJIII2.setScaleX(2.5f);
        imageViewLJJIII2.setScaleY(2.5f);
        imageViewLJJIII2.setAlpha(0.0f);
        imageViewLJJIII2.setVisibility(0);
        imageViewLJJIII2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0vaT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        }).start();
    }

    @Override // X.InterfaceC2351151Gty
    public void m(boolean z) {
        int currentPlaybackTime;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStateSwitch ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        StoryVideoSeekBarUtil storyVideoSeekBarUtil = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        LJJ();
        if (!CommonExtKt.LJJJJJ(this.e) && !this.Z) {
            LJJJJ(z);
        }
        LJJIJL(z);
        if (this.M && !z && !this.Z) {
            IMLog2.LJIIJ(iMModuleTag, "setSeekBarProgress start", null);
            StoryVideoSeekBarUtil storyVideoSeekBarUtil2 = this.K;
            if (storyVideoSeekBarUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarUtil");
            } else {
                storyVideoSeekBarUtil = storyVideoSeekBarUtil2;
            }
            CustomizedUISeekBar customizedUISeekBar = storyVideoSeekBarUtil.a;
            C2350161GsN c2350161GsN = storyVideoSeekBarUtil.b.c;
            if (c2350161GsN.a.getDuration() > 0) {
                currentPlaybackTime = (c2350161GsN.a.getCurrentPlaybackTime() * 100) / c2350161GsN.a.getDuration();
            } else {
                currentPlaybackTime = 0;
            }
            customizedUISeekBar.setProgressWithAnim(currentPlaybackTime);
        }
        this.Z = false;
    }

    public void LJJIJL(boolean z) {
        String str;
        String str2;
        Object objValueOf;
        String str3;
        if (z) {
            this.Q = System.currentTimeMillis();
        } else if (this.Q < 1) {
            return;
        }
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity != null && (previousActivity instanceof HistoryMediaActivity)) {
            str = "chat_detail";
        } else {
            str = "im_item_play_page";
        }
        if (Intrinsics.areEqual(this.a.LJI.LJ().getEnterFrom(), "chat_cell_show")) {
            str = "chat_cell_show";
        }
        if (z) {
            str2 = "video_play";
        } else {
            str2 = "play_time";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        Message message = this.c;
        if (message != null) {
            objValueOf = Long.valueOf(message.getSender());
        } else {
            objValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", objValueOf);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(System.currentTimeMillis() - this.Q));
            this.Q = 0L;
        }
        Message message2 = this.c;
        if (message2 != null && message2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str3 = "group";
        } else {
            str3 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder", "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder", "mobVideoPlay", "(Z)V", "0");
    }

    public final void LJJJ(boolean z) {
        EncryptedVideoContent encryptedVideoContent;
        String uuid;
        C1733920v75 c1733920v75LIZIZ;
        C1733920v75 c1733920v75LIZIZ2;
        String tosKey = null;
        if (ImMediaVideoOptExperiment.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setVideoResourceNew start", null);
            VideoSource.LIZIZ(this.c, this.R, new ALambdaS145S0110000_34(z, this, 6));
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setVideoSourceOld start", null);
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 930);
        if (IMExtensionsKt.isNonNullOrEmpty(this.f10784O)) {
            this.U = false;
            this.R.LIZLLL = this.f10784O;
            aLambdaS865S0100000_34.invoke();
            return;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.x)) {
            String str = this.x;
            if (!C1900090zR6.LJIILL(str) ? !(TextUtils.isEmpty(str) || !BdFileSystem.isUriExists(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) : !(TextUtils.isEmpty(str) || !FileHelper.LIZ(str))) {
                this.R.LIZJ = this.x;
                this.U = false;
                aLambdaS865S0100000_34.invoke();
                C1733910v74 c1733910v74 = C1733910v74.a;
                Message message = this.c;
                if (message != null) {
                    tosKey = message.getUuid();
                }
                c1733910v74.getClass();
                if (tosKey == null || (c1733920v75LIZIZ2 = C1733910v74.LIZIZ(tosKey)) == null) {
                    return;
                }
                c1733920v75LIZIZ2.LIZLLL = true;
                return;
            }
        }
        EncryptedVideoContent encryptedVideoContent2 = this.P;
        if (encryptedVideoContent2 != null && encryptedVideoContent2.getTosKey() != null && (encryptedVideoContent = this.P) != null && encryptedVideoContent.getSecretKey() != null) {
            C1733910v74 c1733910v742 = C1733910v74.a;
            Message message2 = this.c;
            if (message2 != null) {
                uuid = message2.getUuid();
            } else {
                uuid = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1733910v742.getClass();
            if (uuid != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid)) != null) {
                c1733920v75LIZIZ.LJFF = Long.valueOf(jCurrentTimeMillis);
            }
            String str2 = EncryptedVideoApiManager.LIZ;
            EncryptedVideoContent encryptedVideoContent3 = this.P;
            if (encryptedVideoContent3 != null) {
                tosKey = encryptedVideoContent3.getTosKey();
            }
            Intrinsics.checkNotNull(tosKey);
            EncryptedVideoApiManager.LIZLLL(tosKey, this.c, new ALambdaS507S0200000_34(this, (IMStoryVideoFeedViewHolder) aLambdaS865S0100000_34, (Function0<Unit>) 116));
            return;
        }
        aLambdaS865S0100000_34.invoke();
    }

    public final void LJJIL(final int i, final int i2) {
        TimonTransmit.android_view_View_post(LJJIIJ(), new Runnable() { // from class: X.0vaA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = C0MZI.LIZ;
                int height = this.a.LJJIIJ().getHeight();
                if (C0MZI.LIZ <= 0) {
                    C0MZI.LIZ = height;
                }
                IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = this.a;
                iMStoryVideoFeedViewHolder.LJJIJLIJ(((Number) iMStoryVideoFeedViewHolder.V.getValue()).floatValue(), ((Number) this.a.W.getValue()).floatValue(), i, i2);
            }
        });
    }

    public void onProgressUpdate(int i, int i2) {
        if (i >= 0 && i2 > 0) {
            this.f10786Y = i;
            if (this.M) {
                StoryVideoSeekBarUtil storyVideoSeekBarUtil = this.K;
                if (storyVideoSeekBarUtil == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBarUtil");
                    storyVideoSeekBarUtil = null;
                }
                float f = i;
                float f2 = i2;
                storyVideoSeekBarUtil.a.setCachedProgress(Float.valueOf((100.0f * f) / f2));
                if (!storyVideoSeekBarUtil.h && storyVideoSeekBarUtil.a.isShown()) {
                    storyVideoSeekBarUtil.a.setProgressWithAnim((f * 100) / f2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIJ(String downloadUrl, String str) {
        String uuid;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        IMLog2.LJIIJ(iMModuleTag, "onOriginMediaDownloadSuc start", null);
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid, str) && ImMediaVideoOptExperiment.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resetDataSource currentPlayProgress ");
            sb.append(this.f10786Y);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Message message2 = this.c;
            if (message2 != null && (localExt = message2.getLocalExt()) != null) {
                localExt.put("im_media_use_origin_url", ProfileManager.VERSION);
            }
            LJJIIZ().LJJII();
            this.Z = true;
            LJJJ(true);
            LJJIIZ().c.a.setStartTime(this.f10786Y);
            LJJIIZ().LJIIJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.0vaD] */
    public IMStoryVideoFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = this.d.getSystemService("vibrator") instanceof Vibrator;
        this.H = true;
        this.I = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS865S0100000_34(this, 931));
        this.f10783J = new C1670800tTH();
        this.L = new SeekBarAnimateState(0, 0.0f, 0.0f, 0L, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), C23573095k.LIZLLL(2), 0, 76, 1090519039, 4292467161L, 255, 0, 0, 0.0f, 0.0f, false, null, 0L, 0, 8380702);
        this.M = LJJIFFI();
        this.N = LJJIFFI();
        this.R = new C1752030vaI(0);
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 928));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 927));
        this.f10785X = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 929));
        this.L0 = new Runnable() { // from class: X.0vaD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView = this.a.s;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                    dmtStatusView = null;
                }
                dmtStatusView.showLoading();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LIZ(final Message msg, BaseContent baseContent) {
        boolean z;
        int iLJI;
        int iLJI2;
        Integer numValueOf;
        Integer numValueOf2;
        UrlModel storyCover;
        Integer numValueOf3;
        Integer numValueOf4;
        boolean z2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.LIZ(msg, baseContent);
        reset();
        BaseContent baseContent2 = this.e;
        if (CommonExtKt.LJJJJJ(baseContent2)) {
            LJJIIZ().LJJ(false);
        } else {
            LJJIIZ().LJJ(true);
        }
        StoryVideoSeekBarUtil storyVideoSeekBarUtil = null;
        if (baseContent2 instanceof StoryVideoContent) {
            LIZLLL();
            final StoryVideoContent storyVideoContent = (StoryVideoContent) baseContent2;
            StoryVideoContent.Companion.updateContentLocal(storyVideoContent, msg);
            int i = C0MZI.LIZ;
            Pair pairLIZIZ = C0MZI.LIZIZ(storyVideoContent);
            LJJIL(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue());
            this.P = storyVideoContent.getVideo();
            this.x = storyVideoContent.getLocalVideo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMStoryVideoFeedViewHolder bindStoryContent video = ");
            sb.append(this.P);
            sb.append(" msg = ");
            sb.append(msg.getMsgId());
            sb.append(" convShortId = ");
            sb.append(msg.getConversationShortId());
            IMLog.i("save_video", StringBuilderCache.release(sb));
            final EncryptUrlModel poster = storyVideoContent.getPoster();
            if (poster != null && poster.hasUrlList("")) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!C0MGX.LJI(msg, null, false, 6) && !z2) {
                if (poster != null) {
                    poster.fetchUrlList("", new InterfaceC558320LoJ() { // from class: X.0MGK
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = this.LIZ;
                            Message message = msg;
                            StoryVideoContent storyVideoContent2 = storyVideoContent;
                            iMStoryVideoFeedViewHolder.getClass();
                            iMStoryVideoFeedViewHolder.LJJIJIL(StoryVideoContent.getDisplayPoster$default(storyVideoContent2, null, 1, null), storyVideoContent2.getLocalPoster(), message);
                            msg.updateContent(storyVideoContent);
                            Message message2 = msg;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message2, UpdateMessageParam.LJIIJ);
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Failed fetching url_list! oid = ");
                            sb2.append(poster.getOid());
                            sb2.append(", size = ");
                            IMLog.LIZJ(StringBuilderCache.release(sb2));
                        }
                    });
                }
            } else {
                LJJIJIL(StoryVideoContent.getDisplayPoster$default(storyVideoContent, null, 1, null), storyVideoContent.getLocalPoster(), msg);
            }
        } else if (C1746020vQb.LIZ(baseContent2)) {
            if (baseContent2 != null) {
                if (baseContent2 instanceof StoryReplyContent) {
                    StoryReplyContent storyReplyContent = (StoryReplyContent) baseContent2;
                    StoryContent storyContent = storyReplyContent.getStoryContent();
                    if (storyContent != null) {
                        numValueOf3 = Integer.valueOf(storyContent.getVideoWidth());
                    } else {
                        numValueOf3 = null;
                    }
                    iLJI = C0G0D.LJI(numValueOf3);
                    StoryContent storyContent2 = storyReplyContent.getStoryContent();
                    if (storyContent2 != null) {
                        numValueOf4 = Integer.valueOf(storyContent2.getVideoHeight());
                    } else {
                        numValueOf4 = null;
                    }
                    iLJI2 = C0G0D.LJI(numValueOf4);
                    StoryContent storyContent3 = storyReplyContent.getStoryContent();
                    if (storyContent3 != null) {
                        storyCover = storyContent3.getStoryCover();
                    } else {
                        storyCover = null;
                    }
                    LJJIL(iLJI, iLJI2);
                    this.f10784O = msg.getLocalExt().get("l:story_data_url");
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(LJJIJ());
                    frescoLoadParams.setUrlModel(storyCover);
                    frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                    frescoLoadParams.setCallerId(this.b);
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                } else {
                    if (baseContent2 instanceof SelfStoryReplyContent) {
                        SelfStoryReplyContent selfStoryReplyContent = (SelfStoryReplyContent) baseContent2;
                        StoryContent storyContent4 = selfStoryReplyContent.getStoryContent();
                        if (storyContent4 != null) {
                            numValueOf = Integer.valueOf(storyContent4.getVideoWidth());
                        } else {
                            numValueOf = null;
                        }
                        iLJI = C0G0D.LJI(numValueOf);
                        StoryContent storyContent5 = selfStoryReplyContent.getStoryContent();
                        if (storyContent5 != null) {
                            numValueOf2 = Integer.valueOf(storyContent5.getVideoHeight());
                        } else {
                            numValueOf2 = null;
                        }
                        iLJI2 = C0G0D.LJI(numValueOf2);
                        StoryContent storyContent6 = selfStoryReplyContent.getStoryContent();
                        if (storyContent6 != null) {
                            storyCover = storyContent6.getStoryCover();
                        }
                        LJJIL(iLJI, iLJI2);
                        this.f10784O = msg.getLocalExt().get("l:story_data_url");
                        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(LJJIJ());
                        frescoLoadParams2.setUrlModel(storyCover);
                        frescoLoadParams2.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        frescoLoadParams2.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                        frescoLoadParams2.setCallerId(this.b);
                        ImFrescoHelper.loadFresco(frescoLoadParams2);
                    } else {
                        iLJI = 0;
                        iLJI2 = 0;
                    }
                    storyCover = null;
                    LJJIL(iLJI, iLJI2);
                    this.f10784O = msg.getLocalExt().get("l:story_data_url");
                    FrescoLoadParams frescoLoadParams22 = new FrescoLoadParams(LJJIJ());
                    frescoLoadParams22.setUrlModel(storyCover);
                    frescoLoadParams22.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    frescoLoadParams22.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                    frescoLoadParams22.setCallerId(this.b);
                    ImFrescoHelper.loadFresco(frescoLoadParams22);
                }
            }
        } else if (baseContent2 instanceof StoryPictureContent) {
            final StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent2;
            this.P = storyPictureContent.getLivePhotoVideo();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("livePhoto/detail, bind picture = ");
            sb2.append(this.P);
            IMLog.i(StringBuilderCache.release(sb2));
            this.x = msg.getLocalExt().get("live_photo_local_video_path");
            int i2 = C0MZI.LIZ;
            Pair pairLIZIZ2 = C0MZI.LIZIZ(storyPictureContent);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("livePhoto/detail, bindStoryPictureContent width = ");
            sb3.append(((Number) pairLIZIZ2.getFirst()).intValue());
            sb3.append(", height = ");
            sb3.append(((Number) pairLIZIZ2.getSecond()).intValue());
            sb3.append(", curVideoUrl = ");
            sb3.append(this.x);
            IMLog.i(StringBuilderCache.release(sb3));
            LJJIL(((Number) pairLIZIZ2.getFirst()).intValue(), ((Number) pairLIZIZ2.getSecond()).intValue());
            final EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
            if (originUrl != null && originUrl.hasUrlList("")) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("livePhoto/detail, bindStoryPictureContent1, ");
            sb4.append(C0MGX.LJI(msg, null, false, 6));
            sb4.append(", ");
            sb4.append(z);
            IMLog.i(StringBuilderCache.release(sb4));
            if (!C0MGX.LJI(msg, null, false, 6) && !z) {
                IMLog.i("livePhoto/detail, bindStoryPictureContent3");
                if (originUrl != null) {
                    originUrl.fetchUrlList("", new InterfaceC558320LoJ() { // from class: X.0MGL
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IMLog.i("livePhoto/detail, bindStoryPictureContent4");
                            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = this.LIZ;
                            Message message = msg;
                            StoryPictureContent storyPictureContent2 = storyPictureContent;
                            iMStoryVideoFeedViewHolder.getClass();
                            iMStoryVideoFeedViewHolder.LJJIJIL(storyPictureContent2.getUrl(), storyPictureContent2.getPicturePath(message), message);
                            msg.updateContent(storyPictureContent);
                            Message message2 = msg;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message2, UpdateMessageParam.LJIIJ);
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            IMLog.i("livePhoto/detail, bindStoryPictureContent5");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Failed fetching url_list! oid = ");
                            sb5.append(originUrl.getOid());
                            sb5.append(", size = ");
                            IMLog.LIZJ(StringBuilderCache.release(sb5));
                        }
                    });
                }
            } else {
                IMLog.i("livePhoto/detail, bindStoryPictureContent2");
                LJJIJIL(storyPictureContent.getUrl(), storyPictureContent.getPicturePath(msg), msg);
            }
        }
        LJIJJLI();
        LJJIIZ().d = this;
        if (CommonExtKt.LJJJJJ(baseContent2)) {
            View view = this.B;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
        } else {
            View view2 = this.B;
            if (view2 != null) {
                C1707880uR5.LJFF(view2);
            }
        }
        if (this.M) {
            CustomizedUISeekBar customizedUISeekBarLJJIJIIJI = LJJIJIIJI();
            TTVideoPlayerManager tTVideoPlayerManagerLJJIIZ = LJJIIZ();
            LinearLayout linearLayout = this.D;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoDuration");
                linearLayout = null;
            }
            TextView textView = this.E;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurrentSeekVideoTimeView");
                textView = null;
            }
            TextView textView2 = this.G;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTotalVideoTimeView");
                textView2 = null;
            }
            View view3 = this.F;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDurationDiagonal");
                view3 = null;
            }
            this.K = new StoryVideoSeekBarUtil(new C1681900tlB(customizedUISeekBarLJJIJIIJI, tTVideoPlayerManagerLJJIIZ, linearLayout, textView, textView2, view3));
            FrameLayout frameLayout = this.C;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarTouchView");
                frameLayout = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS639S0100000_33(this, 8));
            CustomizedUISeekBar customizedUISeekBarLJJIJIIJI2 = LJJIJIIJI();
            if (customizedUISeekBarLJJIJIIJI2 != null) {
                StoryVideoSeekBarUtil storyVideoSeekBarUtil2 = this.K;
                if (storyVideoSeekBarUtil2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBarUtil");
                } else {
                    storyVideoSeekBarUtil = storyVideoSeekBarUtil2;
                }
                customizedUISeekBarLJJIJIIJI2.setOnSeekBarChangeListener((AbstractC1681660tkn) storyVideoSeekBarUtil);
            }
        }
        if (LJJIIZ().k) {
            this.S = Boolean.TRUE;
            this.U = true;
            if (this.T) {
                LJIILJJIL();
            }
        } else {
            LJJJ(false);
        }
        C1733910v74 c1733910v74 = C1733910v74.a;
        String uuid = msg.getUuid();
        c1733910v74.getClass();
        C1733920v75 c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid);
        if (c1733920v75LIZIZ != null) {
            c1733920v75LIZIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
        BaseContent baseContent3 = this.e;
        WaitCollShootView waitCollShootView = (WaitCollShootView) this.I.getValue();
        if (waitCollShootView != null) {
            waitCollShootView.LIZJ(0, 0, 0.0f, msg, baseContent3, false, new ALambdaS236S0300000_13(msg, baseContent3, this, 25));
        }
    }

    public final void LJJIJIL(UrlModel urlModel, String str, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        UrlModel urlModelLJ = C0MGX.LJ(urlModel, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/detail, loadPoster ");
        sb.append(C405980FpB.LIZ(urlModelLJ));
        IMLog.i(StringBuilderCache.release(sb));
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(LJJIJ());
        frescoLoadParams.setUrlModel(urlModelLJ);
        frescoLoadParams.setPostprocessor(LJJIIZI());
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(this.b);
        C515560K3r.LIZ(msg, urlModelLJ);
        ImFrescoHelper.loadFresco(frescoLoadParams);
        C1733910v74 c1733910v74 = C1733910v74.a;
        String uuid = msg.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        c1733910v74.getClass();
        C1733910v74.LJ(uuid, str);
    }

    public void LJJIJLIJ(float f, float f2, int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f3 = i2 / i;
            ViewGroup.LayoutParams layoutParams = LJJIIJ().getLayoutParams();
            if (f3 > (f2 / f) * 0.8f) {
                layoutParams.width = (int) (f2 / f3);
                layoutParams.height = (int) f2;
            } else {
                layoutParams.width = (int) f;
                layoutParams.height = (int) (f * f3);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJIIJ(), layoutParams);
        }
    }
}
