package com.bytedance.minigame.merge.app.minigame.basic.volume;

import X.C496360JRv;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes43.dex */
public class GameVolViewHelper {
    public static float sPanelBarNormalHeight = 60.0f;
    public static float sPanelBarSingleHeight = 72.0f;
    public static float sPanelMusicNormalOffsetY = 0.0f;
    public static float sPanelSeekProgressHeight = 2.0f;
    public static float sPanelSeekThumbHeight = 15.5f;

    public interface OnVolumeSeekListener {
        void onCallVolumeChange(int i, int i2, int i3);

        void onMusicVolumeChange(int i, int i2, int i3);
    }

    public static class OnVolChangedListener implements SeekBar.OnSeekBarChangeListener {
        public OnVolumeSeekListener mListener;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public OnVolChangedListener(OnVolumeSeekListener onVolumeSeekListener) {
            this.mListener = onVolumeSeekListener;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z && this.mListener != null) {
                Object tag = seekBar.getTag(R.layout.__res_0x7f0d2593);
                if (tag instanceof Integer) {
                    int iIntValue = ((Integer) tag).intValue();
                    if (3841 == iIntValue) {
                        this.mListener.onMusicVolumeChange(i, 0, seekBar.getMax());
                    } else {
                        if (3842 != iIntValue) {
                            return;
                        }
                        this.mListener.onCallVolumeChange(i, 0, seekBar.getMax());
                    }
                }
            }
        }
    }

    public static int getPanelTopMargin(Context context, boolean z) {
        float statusBarHeight;
        float fLIZIZ;
        if (z) {
            statusBarHeight = 0;
            fLIZIZ = C496360JRv.LIZIZ(14.0f);
        } else {
            statusBarHeight = DevicesUtil.getStatusBarHeight(context);
            fLIZIZ = C496360JRv.LIZIZ(0.0f);
        }
        return (int) (((int) (statusBarHeight + fLIZIZ)) + C496360JRv.LIZIZ(6.0f));
    }

    public static void initSeekBarStyle(SeekBar seekBar, int i) {
        seekBar.setPadding(seekBar.getPaddingLeft(), i, seekBar.getPaddingRight(), i);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor());
        Drawable thumb = seekBar.getThumb();
        if (thumb instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) thumb;
            seekBar.getContext();
            gradientDrawable.setStroke((int) C496360JRv.LIZIZ(1.5f), -1);
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        Drawable progressDrawable = seekBar.getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            for (int i2 = 0; i2 < layerDrawable.getNumberOfLayers(); i2++) {
                if (layerDrawable.getId(i2) == 16908288) {
                    layerDrawable.getDrawable(i2).setColorFilter(-2368549, PorterDuff.Mode.MULTIPLY);
                } else if (layerDrawable.getId(i2) == 16908301) {
                    layerDrawable.getDrawable(i2).setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.MULTIPLY);
                }
                layerDrawable.setLayerGravity(i2, 19);
                layerDrawable.setLayerHeight(i2, (int) sPanelSeekProgressHeight);
            }
        }
    }

    public static VolumeLayout initView(final IVolController iVolController, FrameLayout frameLayout, OnVolumeSeekListener onVolumeSeekListener) {
        int i;
        boolean zIsLandScape;
        Drawable.ConstantState constantState;
        final Context hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            hostApplication = frameLayout.getContext();
        }
        final VolumeLayout volumeLayout = (VolumeLayout) LayoutInflater.from(hostApplication).inflate(R.layout.__res_0x7f0d2593, (ViewGroup) null);
        Drawable background = volumeLayout.getBackground();
        if (background != null && (constantState = background.getConstantState()) != null) {
            background = constantState.newDrawable().mutate();
        }
        final float fLIZIZ = C496360JRv.LIZIZ(8.0f);
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(fLIZIZ);
            volumeLayout.setBackground(background);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            volumeLayout.setOutlineAmbientShadowColor(ViewCompat.MEASURED_STATE_MASK);
        }
        float fLIZIZ2 = C496360JRv.LIZIZ(5.0f);
        final int iLIZIZ = (int) C496360JRv.LIZIZ(2.0f);
        volumeLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0XBI
            public final /* synthetic */ int LIZ = 0;
            public final /* synthetic */ float LIZLLL = 0.2f;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
                rect.offset(this.LIZ, iLIZIZ);
                outline.setRoundRect(rect, fLIZIZ);
                outline.setAlpha(this.LIZLLL);
            }
        });
        volumeLayout.setElevation(fLIZIZ2);
        final int iLIZIZ2 = (int) C496360JRv.LIZIZ(353.0f);
        if (iVolController.getContext().getAppInfo().isLandScape()) {
            i = iLIZIZ2;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        layoutParams.gravity = 49;
        Resources resources = hostApplication.getResources();
        if (resources != null) {
            if (2 == resources.getConfiguration().orientation) {
                zIsLandScape = true;
            } else {
                zIsLandScape = false;
            }
        } else {
            zIsLandScape = iVolController.getContext().getAppInfo().isLandScape();
        }
        int panelTopMargin = getPanelTopMargin(hostApplication, zIsLandScape);
        layoutParams.topMargin = panelTopMargin;
        layoutParams.bottomMargin = panelTopMargin;
        int iLIZIZ3 = (int) C496360JRv.LIZIZ(16.0f);
        layoutParams.leftMargin = iLIZIZ3;
        layoutParams.rightMargin = iLIZIZ3;
        AppBrandLogger.d("_Volume_G.View.Helper", "init Volume View top margin:", Integer.valueOf(layoutParams.topMargin));
        initVolumeView(volumeLayout, iVolController, onVolumeSeekListener);
        volumeLayout.setMinimumWidth((int) C496360JRv.LIZIZ(328.0f));
        volumeLayout.setMaxWidth(iLIZIZ2);
        volumeLayout.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolViewHelper.1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                boolean zIsLandScape2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) volumeLayout.getLayoutParams();
                Resources resources2 = hostApplication.getResources();
                if (resources2 != null) {
                    if (2 == resources2.getConfiguration().orientation) {
                        zIsLandScape2 = true;
                    } else {
                        zIsLandScape2 = false;
                    }
                } else {
                    zIsLandScape2 = iVolController.getContext().getAppInfo().isLandScape();
                }
                layoutParams2.topMargin = GameVolViewHelper.getPanelTopMargin(hostApplication, zIsLandScape2);
                if (volumeLayout.getMeasuredWidth() > iLIZIZ2) {
                    volumeLayout.getLayoutParams().width = iLIZIZ2;
                }
                AppBrandLogger.d("_Volume_G.View.Helper", "update Volume View top margin:", Integer.valueOf(layoutParams2.topMargin));
                volumeLayout.requestLayout();
                return view.onApplyWindowInsets(windowInsets);
            }
        });
        frameLayout.addView(volumeLayout, layoutParams);
        return volumeLayout;
    }

    public static void initVolumeView(View view, IVolController iVolController, OnVolumeSeekListener onVolumeSeekListener) {
        boolean z;
        boolean z2;
        if (view != null && iVolController != null) {
            OnVolChangedListener onVolChangedListener = new OnVolChangedListener(onVolumeSeekListener);
            view.getContext();
            sPanelSeekThumbHeight = C496360JRv.LIZIZ(15.5f);
            view.getContext();
            sPanelSeekProgressHeight = C496360JRv.LIZIZ(2.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2__res_0x7f0a70f1);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.layout.__res_0x7f0d2593, 3841);
            int id = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId();
            if (iVolController.getMusicVolume() != iVolController.getMusicVolumeMin()) {
                z = true;
            } else {
                z = false;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(id, Boolean.valueOf(z));
            view.setTag(R.id.q2__res_0x7f0a70f1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            SeekBar seekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q6s);
            view.getContext();
            sPanelBarNormalHeight = C496360JRv.LIZIZ(60.0f);
            view.getContext();
            sPanelBarSingleHeight = C496360JRv.LIZIZ(72.0f);
            initSeekBarStyle(seekBar, (int) ((sPanelBarNormalHeight - sPanelSeekThumbHeight) / 2.0f));
            seekBar.setMax(iVolController.getMusicVolumeMax());
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                seekBar.setMin(0);
            }
            seekBar.setProgress(iVolController.getMusicVolume());
            seekBar.setTag(R.layout.__res_0x7f0d2593, 3841);
            seekBar.setOnSeekBarChangeListener(onVolChangedListener);
            view.setTag(R.id.q6s, seekBar);
            sPanelMusicNormalOffsetY = seekBar.getTranslationY();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2_);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag(R.layout.__res_0x7f0d2593, 3842);
            int id2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getId();
            if (iVolController.getCallVolume() != iVolController.getCallVolumeMin()) {
                z2 = true;
            } else {
                z2 = false;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag(id2, Boolean.valueOf(z2));
            view.setTag(R.id.q2_, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            SeekBar seekBar2 = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q6r);
            initSeekBarStyle(seekBar2, (int) ((sPanelBarNormalHeight - sPanelSeekThumbHeight) / 2.0f));
            seekBar2.setMax(iVolController.getCallVolumeMax());
            if (i >= 26) {
                seekBar2.setMin(0);
            }
            seekBar2.setProgress(iVolController.getCallVolume());
            seekBar2.setTag(R.layout.__res_0x7f0d2593, 3842);
            seekBar2.setOnSeekBarChangeListener(onVolChangedListener);
            view.setTag(R.id.q6r, seekBar2);
            AppBrandLogger.d("_Volume_G.View.Helper", "initVolumeView: build Ctrl Views");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0101 A[PHI: r1 r6 r10
      0x0101: PHI (r1v2 java.lang.Integer) = (r1v0 java.lang.Integer), (r1v10 java.lang.Integer) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0101: PHI (r6v2 int) = (r6v0 int), (r6v4 int) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0101: PHI (r10v2 java.lang.Integer) = (r10v0 java.lang.Integer), (r10v4 java.lang.Integer) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0104 A[PHI: r1 r6 r10
      0x0104: PHI (r1v1 java.lang.Integer) = (r1v0 java.lang.Integer), (r1v10 java.lang.Integer) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r6v1 int) = (r6v0 int), (r6v4 int) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r10v1 java.lang.Integer) = (r10v0 java.lang.Integer), (r10v4 java.lang.Integer) binds: [B:43:0x00e9, B:46:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void refreshVolumeView(android.view.View r11, com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolViewHelper.refreshVolumeView(android.view.View, com.bytedance.minigame.merge.app.minigame.basic.volume.IVolController, int, boolean):void");
    }
}
