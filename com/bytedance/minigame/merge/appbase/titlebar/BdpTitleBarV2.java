package com.bytedance.minigame.merge.appbase.titlebar;

import X.C0XNL;
import X.C492840JEh;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTitleBarV2 extends AbsBdpTitleBar {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public boolean com_bytedance_minigame_merge_appbase_titlebar_BdpTitleBarV2__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_titlebar_BdpTitleBarV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getCapsuleContainerHalfWidth() {
        return C492840JEh.LIZ(getContext(), 38.0f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getGameCenterButtonHeight() {
        return C492840JEh.LIZ(getContext(), 24.0f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getGameCenterButtonWidth() {
        return C492840JEh.LIZ(getContext(), 24.0f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar, com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getSingleButtonWidth() {
        return C492840JEh.LIZ(getContext(), 32.0f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public Drawable getButtonBackground() {
        int i;
        Context context = getContext();
        if (isLightBackground()) {
            i = R.drawable.__res_0x7f0847c5;
        } else {
            i = R.drawable.__res_0x7f0847c3;
        }
        return context.getDrawable(i);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getDividerLineColor() {
        int i;
        Resources resources = getResources();
        if (isLightBackground()) {
            i = R.color.__res_0x7f0613d9;
        } else {
            i = R.color.__res_0x7f0613db;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public Drawable getCloseIconDrawable() {
        IAppInfo appInfo;
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && appInfo.isPlayableGame()) {
            return AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f08473e);
        }
        return AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f08473f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar
    public void setLightBackground(boolean z) {
        int i;
        super.setLightBackground(z);
        getConfig().getNativizeTitleBar().invoke(getDrawableStyle());
        getDrawableStyle().setDividerColor(Integer.valueOf(getDividerLineColor()));
        getDrawableStyle().commit(true);
        TextView title = getTitle();
        if (z) {
            i = ViewCompat.MEASURED_STATE_MASK;
        } else {
            i = -1;
        }
        title.setTextColor(i);
        if (getLoadingDrawable().isRunning()) {
            AnimatedRotateDrawable loadingDrawable = getLoadingDrawable();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            loadingDrawable.setDrawable(getLoadingImageDrawable(context));
        }
        setStatusBar();
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public void setCapsuleContainerBackground(Drawable drawable) {
        int i;
        int i2;
        int i3;
        int i4;
        IAppInfo appInfo;
        int i5;
        ImageView moreIcon = getMoreIcon();
        if (isLightBackground()) {
            i = R.drawable.__res_0x7f0847ca;
        } else {
            i = R.drawable.__res_0x7f0847c7;
        }
        moreIcon.setBackground(ResUtils.getDrawable(i));
        ImageView closeIcon = getCloseIcon();
        if (isLightBackground()) {
            i2 = R.drawable.__res_0x7f0847cb;
        } else {
            i2 = R.drawable.__res_0x7f0847c8;
        }
        closeIcon.setBackground(ResUtils.getDrawable(i2));
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && appInfo.isPlayableGame()) {
            ImageView closeIcon2 = getCloseIcon();
            if (isLightBackground()) {
                i5 = R.drawable.__res_0x7f0847c9;
            } else {
                i5 = R.drawable.__res_0x7f0847c6;
            }
            closeIcon2.setBackground(ResUtils.getDrawable(i5));
        }
        View capsuleContainer = getCapsuleContainer();
        if (isLightBackground()) {
            i3 = R.drawable.__res_0x7f0847c4;
        } else {
            i3 = R.drawable.__res_0x7f0847c2;
        }
        capsuleContainer.setBackground(ResUtils.getDrawable(i3));
        View capsuleDividerContainer = getCapsuleDividerContainer();
        if (isLightBackground()) {
            i4 = R.drawable.__res_0x7f0847cd;
        } else {
            i4 = R.drawable.__res_0x7f0847cc;
        }
        capsuleDividerContainer.setBackground(ResUtils.getDrawable(i4));
    }

    public BdpTitleBarV2(Context context, BdpAppContext bdpAppContext) {
        super(context);
        this.appContext = bdpAppContext;
    }

    public static boolean com_bytedance_minigame_merge_appbase_titlebar_BdpTitleBarV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BdpTitleBarV2 bdpTitleBarV2, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bdpTitleBarV2.com_bytedance_minigame_merge_appbase_titlebar_BdpTitleBarV2__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bdpTitleBarV2);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.BdpTitleBarV2", "com_bytedance_minigame_merge_appbase_titlebar_BdpTitleBarV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final class Companion {
        public final BdpTitleBarV2 create(Context context, BdpAppContext bdpAppContext, Function1<? super AbsBdpTitleBar, AbsBdpTitleBar.TitleBarConfig> initConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(initConfig, "initConfig");
            BdpTitleBarV2 bdpTitleBarV2 = new BdpTitleBarV2(context, bdpAppContext);
            bdpTitleBarV2.setConfig(initConfig.invoke(bdpTitleBarV2));
            bdpTitleBarV2.getConfig().getNativizeTitleBar().invoke(bdpTitleBarV2.getDrawableStyle());
            bdpTitleBarV2.getDrawableStyle().commit(false);
            return bdpTitleBarV2;
        }
    }
}
