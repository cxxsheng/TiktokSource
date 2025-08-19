package com.tt.miniapp.video.plugin.feature.gesture;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.device.ResultCallback;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.util.VideoUtils;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginHost;
import com.tt.miniapp.video.plugin.event.BasePluginCommand;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.report.VideoReportLogic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class VideoGesturePlugin extends BaseVideoPlugin implements VideoGestureSupportViewGroup.GestureCallback {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Integer[] brightnessIndicatorImageRes;
    public final Lazy deviceService$delegate;
    public final Lazy fastForwardDrawable$delegate;
    public boolean hasCalledHideToast;
    public boolean hasReportInOneScroll;
    public Boolean isActionDownOnLeftPart;
    public boolean isFullscreen;
    public boolean isPlaying;
    public boolean isStartSeeking;
    public float lastSettingBrightness;
    public float lastSettingVolume;
    public final float maxAdjustmentVerticalDistancePx;
    public Float pendingSeekProgress;
    public int playedDuration;
    public int playedDurationWhenActionDown;
    public TextView progressTv;
    public final Lazy progressTvHideAnimator$delegate;
    public final Lazy progressTvShowAnimator$delegate;
    public final Lazy rewindDrawable$delegate;
    public Float screenBrightnessWhenActionDown;
    public VideoGestureScreenIndicator screenIndicator;
    public final VideoGesturePlugin$setScreenBrightnessCallback$1 setScreenBrightnessCallback;
    public VideoModelWrap showStateEntity;
    public Float systemVolumeWhenActionDown;
    public int videoDuration;
    public final Integer[] volumeIndicatorImageRes;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 209;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final DeviceService getDeviceService() {
        return (DeviceService) this.deviceService$delegate.getValue();
    }

    private final Drawable getFastForwardDrawable() {
        return (Drawable) this.fastForwardDrawable$delegate.getValue();
    }

    private final ObjectAnimator getProgressTvHideAnimator() {
        return (ObjectAnimator) this.progressTvHideAnimator$delegate.getValue();
    }

    private final ObjectAnimator getProgressTvShowAnimator() {
        return (ObjectAnimator) this.progressTvShowAnimator$delegate.getValue();
    }

    private final Drawable getRewindDrawable() {
        return (Drawable) this.rewindDrawable$delegate.getValue();
    }

    private final void updateIndicatorPosition() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        VideoGestureScreenIndicator videoGestureScreenIndicator = this.screenIndicator;
        if (videoGestureScreenIndicator != null) {
            layoutParams = videoGestureScreenIndicator.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context = getContext();
            if (this.isFullscreen) {
                i = 68;
            } else {
                i = 20;
            }
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, i * 1.0f);
            VideoGestureScreenIndicator videoGestureScreenIndicator2 = this.screenIndicator;
            Intrinsics.checkNotNull(videoGestureScreenIndicator2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoGestureScreenIndicator2, layoutParams);
        }
    }

    private final void initViewIfNeed() {
        if (this.screenIndicator == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.screenIndicator = new VideoGestureScreenIndicator(context, null, 0);
            getPluginMainContainer().addView(this.screenIndicator, new ViewGroup.LayoutParams(-1, -1));
            getPluginMainContainer().getGestureCallbacks().add(this);
            updateIndicatorPosition();
        }
        if (this.progressTv == null) {
            TextView textView = new TextView(getContext());
            this.progressTv = textView;
            Intrinsics.checkNotNull(textView);
            textView.setGravity(17);
            TextView textView2 = this.progressTv;
            Intrinsics.checkNotNull(textView2);
            textView2.setTextSize(24.0f);
            TextView textView3 = this.progressTv;
            Intrinsics.checkNotNull(textView3);
            textView3.setShadowLayer(2.0f, 0.0f, 2.0f, 1996488704);
            TextView textView4 = this.progressTv;
            Intrinsics.checkNotNull(textView4);
            textView4.setAlpha(0.0f);
            VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
            TextView textView5 = this.progressTv;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            pluginMainContainer.addView(textView5, layoutParams);
        }
    }

    private final void updatePluginContainerGestureEnableState() {
        if (this.showStateEntity != null) {
            VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
            VideoModelWrap videoModelWrap = this.showStateEntity;
            Intrinsics.checkNotNull(videoModelWrap);
            pluginMainContainer.setEnableHorizontalGesture(videoModelWrap.enableProgressGesture);
            VideoGestureSupportViewGroup pluginMainContainer2 = getPluginMainContainer();
            VideoModelWrap videoModelWrap2 = this.showStateEntity;
            Intrinsics.checkNotNull(videoModelWrap2);
            pluginMainContainer2.setEnableVerticalGesture(videoModelWrap2.isBrightnessAndVolumeGestureEnabled(this.isFullscreen));
            VideoGestureSupportViewGroup pluginMainContainer3 = getPluginMainContainer();
            VideoModelWrap videoModelWrap3 = this.showStateEntity;
            Intrinsics.checkNotNull(videoModelWrap3);
            pluginMainContainer3.setEnableDoubleTapGesture(videoModelWrap3.enablePlayGesture);
            return;
        }
        getPluginMainContainer().setEnableHorizontalGesture(false);
        getPluginMainContainer().setEnableVerticalGesture(false);
        getPluginMainContainer().setEnableDoubleTapGesture(false);
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionDown() {
        Float fValueOf;
        this.hasCalledHideToast = false;
        if (getPluginMainContainer().getEnableVerticalGesture()) {
            this.screenBrightnessWhenActionDown = getDeviceService().getScreenBrightness();
            DataFetchResult<Float> systemVolume = getDeviceService().getSystemVolume();
            if (systemVolume.isSuccess()) {
                fValueOf = systemVolume.getData();
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
            this.systemVolumeWhenActionDown = fValueOf;
            this.lastSettingBrightness = -1.0f;
            this.lastSettingVolume = -1.0f;
            this.isActionDownOnLeftPart = null;
        }
        if (getPluginMainContainer().getEnableHorizontalGesture()) {
            this.playedDurationWhenActionDown = this.playedDuration;
        }
        this.pendingSeekProgress = null;
        this.hasReportInOneScroll = false;
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onDoubleTap() throws JSONException {
        TTBaseVideoController tTBaseVideoController;
        VideoReportLogic videoReporter;
        TTBaseVideoController tTBaseVideoController2;
        VideoReportLogic videoReporter2;
        VideoModelWrap videoModelWrap = this.showStateEntity;
        if (videoModelWrap != null && videoModelWrap.enablePlayGesture) {
            if (this.isPlaying) {
                IVideoPluginHost host = getHost();
                if (host != null) {
                    host.execCommand(2008);
                }
                IVideoPluginHost host2 = getHost();
                if ((host2 instanceof TTBaseVideoController) && (tTBaseVideoController2 = (TTBaseVideoController) host2) != null && (videoReporter2 = tTBaseVideoController2.getVideoReporter()) != null) {
                    videoReporter2.reportVideoGestureTypeControl("pause");
                    return;
                }
                return;
            }
            IVideoPluginHost host3 = getHost();
            if (host3 != null) {
                host3.execCommand(2007);
            }
            IVideoPluginHost host4 = getHost();
            if (!(host4 instanceof TTBaseVideoController) || (tTBaseVideoController = (TTBaseVideoController) host4) == null || (videoReporter = tTBaseVideoController.getVideoReporter()) == null) {
                return;
            }
            videoReporter.reportVideoGestureTypeControl("play");
        }
    }

    private final float clampValue(float f) {
        return MathUtils.clamp(f, 0.0f, 1.0f);
    }

    private final void reportMPGesture(String str) throws JSONException {
        TTBaseVideoController tTBaseVideoController;
        VideoReportLogic videoReporter;
        IVideoPluginHost host = getHost();
        if (host instanceof TTBaseVideoController) {
            tTBaseVideoController = (TTBaseVideoController) host;
        } else {
            tTBaseVideoController = null;
        }
        if (tTBaseVideoController != null && (!this.hasReportInOneScroll) && (videoReporter = tTBaseVideoController.getVideoReporter()) != null) {
            videoReporter.reportVideoGestureTypeControl(str);
        }
        this.hasReportInOneScroll = true;
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionUpOrCancel(MotionEvent e) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        Float f = this.pendingSeekProgress;
        if (f != null) {
            Intrinsics.checkNotNull(f);
            changeVideoProgressTo(f.floatValue(), null, false);
            getProgressTvShowAnimator().cancel();
            getProgressTvHideAnimator().cancel();
            getProgressTvHideAnimator().start();
        }
        VideoGestureScreenIndicator videoGestureScreenIndicator = this.screenIndicator;
        if (videoGestureScreenIndicator != null) {
            videoGestureScreenIndicator.hideToast(false);
        }
        this.isStartSeeking = false;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [com.tt.miniapp.video.plugin.feature.gesture.VideoGesturePlugin$setScreenBrightnessCallback$1] */
    public VideoGesturePlugin(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.brightnessIndicatorImageRes = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f08471c), Integer.valueOf(R.drawable.__res_0x7f08471d), Integer.valueOf(R.drawable.__res_0x7f08471e)};
        this.volumeIndicatorImageRes = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f084724), Integer.valueOf(R.drawable.__res_0x7f084725), Integer.valueOf(R.drawable.__res_0x7f084726)};
        this.lastSettingBrightness = -1.0f;
        this.lastSettingVolume = -1.0f;
        this.maxAdjustmentVerticalDistancePx = UIUtils.dip2Px(appContext.getApplicationContext(), 150.0f);
        this.deviceService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 320));
        this.setScreenBrightnessCallback = new ResultCallback() { // from class: com.tt.miniapp.video.plugin.feature.gesture.VideoGesturePlugin$setScreenBrightnessCallback$1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.ResultCallback
            public void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.ResultCallback
            public void onSucceed() {
            }
        };
        this.progressTvShowAnimator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 323));
        this.progressTvHideAnimator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 322));
        this.fastForwardDrawable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 321));
        this.rewindDrawable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 324));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleVideoEvent(com.tt.miniapp.video.plugin.base.IVideoPluginEvent r7) throws org.json.JSONException {
        /*
            r6 = this;
            if (r7 == 0) goto L31
            android.os.Bundle r2 = r7.getArgs()
            int r1 = r7.getType()
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r5 = "position"
            if (r1 == r0) goto Lbd
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto Lbd
            r0 = 113(0x71, float:1.58E-43)
            r4 = 0
            if (r1 == r0) goto Lb9
            r0 = 200(0xc8, float:2.8E-43)
            r3 = 1
            if (r1 == r0) goto Ld3
            r0 = 116(0x74, float:1.63E-43)
            if (r1 == r0) goto L86
            r0 = 117(0x75, float:1.64E-43)
            if (r1 == r0) goto L58
            r0 = 202(0xca, float:2.83E-43)
            if (r1 == r0) goto L47
            r0 = 203(0xcb, float:2.84E-43)
            if (r1 == r0) goto L39
            switch(r1) {
                case 101: goto Lb9;
                case 102: goto Lb9;
                case 103: goto L36;
                case 104: goto Lb9;
                default: goto L31;
            }
        L31:
            boolean r0 = super.handleVideoEvent(r7)
            return r0
        L36:
            r6.isPlaying = r3
            goto L31
        L39:
            java.lang.String r0 = "showState"
            java.io.Serializable r0 = r2.getSerializable(r0)
            com.tt.miniapp.component.nativeview.api.VideoModelWrap r0 = (com.tt.miniapp.component.nativeview.api.VideoModelWrap) r0
            r6.showStateEntity = r0
            r6.updatePluginContainerGestureEnableState()
            goto L31
        L47:
            if (r2 == 0) goto L31
            java.lang.String r0 = "fullscreen"
            boolean r0 = r2.getBoolean(r0)
            r6.isFullscreen = r0
            r6.updatePluginContainerGestureEnableState()
            r6.updateIndicatorPosition()
            goto L31
        L58:
            android.animation.ObjectAnimator r0 = r6.getProgressTvShowAnimator()
            r0.cancel()
            android.animation.ObjectAnimator r0 = r6.getProgressTvHideAnimator()
            r0.cancel()
            android.animation.ObjectAnimator r2 = r6.getProgressTvHideAnimator()
            r0 = 2
            float[] r1 = new float[r0]
            android.widget.TextView r0 = r6.progressTv
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.getAlpha()
            r1[r4] = r0
            r0 = 0
            r1[r3] = r0
            r2.setFloatValues(r1)
            android.animation.ObjectAnimator r0 = r6.getProgressTvHideAnimator()
            r0.start()
            goto L31
        L86:
            boolean r0 = r2.containsKey(r5)
            if (r0 == 0) goto L31
            java.lang.String r1 = "seekFrom"
            r0 = 0
            java.lang.String r1 = r2.getString(r1, r0)
            java.lang.String r0 = "seekBar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L31
            int r2 = r2.getInt(r5)
            float r1 = (float) r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            int r0 = r6.videoDuration
            float r0 = (float) r0
            float r1 = r1 / r0
            float r1 = r6.clampValue(r1)
            int r0 = r6.playedDuration
            if (r2 < r0) goto Lb0
            r4 = 1
        Lb0:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r6.changeVideoProgressTo(r1, r0, r3)
            goto L31
        Lb9:
            r6.isPlaying = r4
            goto L31
        Lbd:
            if (r2 == 0) goto L31
            java.lang.String r0 = "duration"
            int r0 = r2.getInt(r0)
            if (r0 <= 0) goto Lc9
            r6.videoDuration = r0
        Lc9:
            int r0 = r2.getInt(r5)
            if (r0 <= 0) goto L31
            r6.playedDuration = r0
            goto L31
        Ld3:
            r6.initViewIfNeed()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.plugin.feature.gesture.VideoGesturePlugin.handleVideoEvent(com.tt.miniapp.video.plugin.base.IVideoPluginEvent):boolean");
    }

    private final int pickIndicatorImageRes(Integer[] numArr, float f) {
        return numArr[Math.min((int) (f * numArr.length), numArr.length - 1)].intValue();
    }

    private final void changeScreenBrightness(float f, boolean z) throws JSONException {
        VideoGestureScreenIndicator videoGestureScreenIndicator = this.screenIndicator;
        Intrinsics.checkNotNull(videoGestureScreenIndicator);
        videoGestureScreenIndicator.setImageResource(Integer.valueOf(pickIndicatorImageRes(this.brightnessIndicatorImageRes, f)));
        VideoGestureScreenIndicator videoGestureScreenIndicator2 = this.screenIndicator;
        Intrinsics.checkNotNull(videoGestureScreenIndicator2);
        videoGestureScreenIndicator2.setProgress(f);
        if (!z) {
            getDeviceService().setScreenBrightness(f, this.setScreenBrightnessCallback);
            reportMPGesture("light");
        }
    }

    private final void changeSystemVolume(float f, boolean z) throws JSONException {
        Integer numValueOf;
        VideoGestureScreenIndicator videoGestureScreenIndicator = this.screenIndicator;
        Intrinsics.checkNotNull(videoGestureScreenIndicator);
        if (f == 0.0f) {
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f084723);
        } else {
            numValueOf = Integer.valueOf(pickIndicatorImageRes(this.volumeIndicatorImageRes, f));
        }
        videoGestureScreenIndicator.setImageResource(numValueOf);
        VideoGestureScreenIndicator videoGestureScreenIndicator2 = this.screenIndicator;
        Intrinsics.checkNotNull(videoGestureScreenIndicator2);
        videoGestureScreenIndicator2.setProgress(f);
        if (!z) {
            getDeviceService().setSystemVolume(f);
            reportMPGesture("volume");
        }
    }

    private final void changeVideoProgressTo(float f, Boolean bool, boolean z) throws JSONException {
        String str;
        Drawable rewindDrawable;
        int i = (int) (f * this.videoDuration);
        if (this.progressTv != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.videoDuration > 3600000) {
                str = "%d:%02d:%02d";
            } else {
                str = "%02d:%02d";
            }
            spannableStringBuilder.append((CharSequence) VideoUtils.formatTime(i, str));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, spannableStringBuilder.length(), 18);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append('/').append((CharSequence) VideoUtils.formatTime(this.videoDuration, str));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1291845633), length, spannableStringBuilder.length(), 18);
            TextView textView = this.progressTv;
            Intrinsics.checkNotNull(textView);
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.progressTv;
            Intrinsics.checkNotNull(textView2);
            if (textView2.getAlpha() < 1.0f && !getProgressTvShowAnimator().isRunning()) {
                ObjectAnimator progressTvShowAnimator = getProgressTvShowAnimator();
                TextView textView3 = this.progressTv;
                Intrinsics.checkNotNull(textView3);
                progressTvShowAnimator.setFloatValues(textView3.getAlpha(), 1.0f);
                getProgressTvHideAnimator().cancel();
                getProgressTvShowAnimator().cancel();
                getProgressTvShowAnimator().start();
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    rewindDrawable = getFastForwardDrawable();
                } else {
                    rewindDrawable = getRewindDrawable();
                }
                TextView textView4 = this.progressTv;
                Intrinsics.checkNotNull(textView4);
                if (!Intrinsics.areEqual(rewindDrawable, textView4.getCompoundDrawables()[0])) {
                    TextView textView5 = this.progressTv;
                    Intrinsics.checkNotNull(textView5);
                    textView5.setCompoundDrawables(rewindDrawable, null, null, null);
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        bundle.putString("seekFrom", "seekGesture");
        getHost().notifyVideoPluginEvent(new VideoCommonEvent(116, bundle));
        if (!z) {
            IVideoPluginHost host = getHost();
            if (host != null) {
                host.execCommand(2007);
            }
            IVideoPluginHost host2 = getHost();
            if (host2 != null) {
                host2.execCommand(new BasePluginCommand(2009, Integer.valueOf(i)));
            }
            reportMPGesture("progress");
        }
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2) throws JSONException {
        VideoModelWrap videoModelWrap;
        VideoModelWrap videoModelWrap2;
        Float fValueOf;
        boolean z;
        if (num != null && motionEvent != null && motionEvent2 != null) {
            boolean z2 = false;
            if (num.intValue() == 2 && (videoModelWrap2 = this.showStateEntity) != null && videoModelWrap2.isBrightnessAndVolumeGestureEnabled(this.isFullscreen)) {
                int width = getPluginMainContainer().getWidth();
                int height = getPluginMainContainer().getHeight();
                if (width > 0 && height > 0) {
                    if (this.isActionDownOnLeftPart == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(getPluginMainContainer(), new int[2]);
                        if (motionEvent.getRawX() - r2[0] <= width / 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.isActionDownOnLeftPart = Boolean.valueOf(z);
                    }
                    float y = (motionEvent.getY() - motionEvent2.getY()) / this.maxAdjustmentVerticalDistancePx;
                    Boolean bool = this.isActionDownOnLeftPart;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        if (this.screenBrightnessWhenActionDown == null) {
                            Float screenBrightness = getDeviceService().getScreenBrightness();
                            if (screenBrightness == null) {
                                screenBrightness = Float.valueOf(0.0f);
                            }
                            this.screenBrightnessWhenActionDown = screenBrightness;
                        }
                        Float f = this.screenBrightnessWhenActionDown;
                        Intrinsics.checkNotNull(f);
                        float fClampValue = clampValue(f.floatValue() + y);
                        if (Math.abs(fClampValue - this.lastSettingBrightness) >= 0.02f) {
                            changeScreenBrightness(fClampValue, false);
                            this.lastSettingBrightness = fClampValue;
                            return;
                        } else {
                            changeScreenBrightness(fClampValue, true);
                            return;
                        }
                    }
                    if (this.systemVolumeWhenActionDown == null) {
                        DataFetchResult<Float> systemVolume = getDeviceService().getSystemVolume();
                        if (systemVolume.isSuccess()) {
                            fValueOf = systemVolume.getData();
                        } else {
                            fValueOf = Float.valueOf(0.0f);
                        }
                        this.systemVolumeWhenActionDown = fValueOf;
                    }
                    Float f2 = this.systemVolumeWhenActionDown;
                    Intrinsics.checkNotNull(f2);
                    float fClampValue2 = clampValue(f2.floatValue() + y);
                    if (Math.abs(fClampValue2 - this.lastSettingVolume) >= 0.02f) {
                        changeSystemVolume(fClampValue2, false);
                        this.lastSettingVolume = fClampValue2;
                        return;
                    } else {
                        changeSystemVolume(fClampValue2, true);
                        return;
                    }
                }
                return;
            }
            if (num.intValue() != 1 || (videoModelWrap = this.showStateEntity) == null || !videoModelWrap.enableProgressGesture) {
                return;
            }
            if (!this.hasCalledHideToast) {
                VideoGestureScreenIndicator videoGestureScreenIndicator = this.screenIndicator;
                if (videoGestureScreenIndicator != null) {
                    videoGestureScreenIndicator.hideToast(true);
                }
                this.hasCalledHideToast = true;
            }
            if (getPluginMainContainer().getWidth() <= 0 || this.videoDuration <= 0) {
                return;
            }
            float x = (motionEvent2.getX() - motionEvent.getX()) / getPluginMainContainer().getWidth();
            int i = this.videoDuration;
            int i2 = this.playedDurationWhenActionDown;
            float f3 = (i2 * 1.0f) / i;
            float fClampValue3 = clampValue((((x * i) * 0.7f) + i2) / i);
            if (!this.isStartSeeking) {
                getHost().execCommand(2010);
                this.isStartSeeking = true;
            }
            if (fClampValue3 >= f3) {
                z2 = true;
            }
            changeVideoProgressTo(fClampValue3, Boolean.valueOf(z2), true);
            this.pendingSeekProgress = Float.valueOf(fClampValue3);
        }
    }
}
