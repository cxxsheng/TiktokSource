package com.tt.miniapp.secrecy.ui;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.secrecy.SecrecyEntity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class MenuBtnHelper {
    public Animation mHideAnim;
    public Animation mShowAnim;
    public Animation mStressAnim;
    public final SecrecyUIHelper mUIHelper;
    public final List<WeakReference<ImageView>> mViewRefs = new LinkedList();

    private BdpTitleBar getCurrentPageTitleBar() {
        return this.mUIHelper.getCurrentPageTitleBar();
    }

    private void initAnimation() {
        WeakReference weakReference = new WeakReference(this);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.4f);
        this.mStressAnim = alphaAnimation;
        alphaAnimation.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        this.mStressAnim.setDuration(800L);
        this.mStressAnim.setRepeatMode(2);
        this.mStressAnim.setRepeatCount(1);
        this.mStressAnim.setAnimationListener(new CheckListener(weakReference, 1600L));
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.mHideAnim = alphaAnimation2;
        alphaAnimation2.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.4f, 1.0f, 0.6f));
        this.mHideAnim.setDuration(800L);
        this.mHideAnim.setFillAfter(true);
        this.mHideAnim.setAnimationListener(new SwitchListener(weakReference, 800L));
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.0f, 1.0f);
        this.mShowAnim = alphaAnimation3;
        alphaAnimation3.setInterpolator(PathInterpolatorCompat.create(0.2f, 0.6f, 0.0f, 0.4f));
        this.mShowAnim.setDuration(800L);
        this.mShowAnim.setFillAfter(true);
        this.mShowAnim.setAnimationListener(new CheckListener(weakReference, 800L));
    }

    public MenuBtnHelper(SecrecyUIHelper secrecyUIHelper) {
        this.mUIHelper = secrecyUIHelper;
        initAnimation();
    }

    public void unRegisterView(ImageView imageView) {
        List<WeakReference<ImageView>> list = this.mViewRefs;
        if (list != null) {
            list.remove(new WeakReference(imageView));
        }
    }

    public static abstract class AnimEndListener implements Animation.AnimationListener {
        public Runnable animationEndRunnable;
        public WeakReference<MenuBtnHelper> btnHelperRef;
        public Long duration;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(final Animation animation) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MenuBtnHelper", "onAnimationStart");
            }
            if (this.duration != null) {
                this.animationEndRunnable = new Runnable() { // from class: com.tt.miniapp.secrecy.ui.MenuBtnHelper.AnimEndListener.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!animation.hasEnded()) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("MenuBtnHelper", "force animation end");
                            }
                            AnimEndListener.this.onAnimationEnd(animation);
                        }
                    }
                };
                BdpPool.postMain(this.duration.longValue() + 50, this.animationEndRunnable);
            }
        }

        public AnimEndListener(WeakReference<MenuBtnHelper> weakReference, Long l) {
            this.btnHelperRef = weakReference;
            this.duration = l;
        }
    }

    public static class CheckListener extends AnimEndListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MenuBtnHelper", "onAnimationEnd");
            }
            BdpPool.cancelRunnable(this.animationEndRunnable);
            MenuBtnHelper menuBtnHelper = this.btnHelperRef.get();
            if (menuBtnHelper != null) {
                menuBtnHelper.updateState(3);
            }
        }

        public CheckListener(WeakReference<MenuBtnHelper> weakReference, Long l) {
            super(weakReference, l);
        }
    }

    public static class SwitchListener extends AnimEndListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MenuBtnHelper", "onAnimationEnd");
            }
            BdpPool.cancelRunnable(this.animationEndRunnable);
            MenuBtnHelper menuBtnHelper = this.btnHelperRef.get();
            if (menuBtnHelper != null) {
                menuBtnHelper.mUIHelper.switch2NextSecrecy();
            }
        }

        public SwitchListener(WeakReference<MenuBtnHelper> weakReference, Long l) {
            super(weakReference, l);
        }
    }

    public void registerView(ImageView imageView) {
        int i = 0;
        boolean z = false;
        while (i < this.mViewRefs.size()) {
            ImageView imageView2 = this.mViewRefs.get(i).get();
            if (imageView2 == null) {
                this.mViewRefs.remove(i);
            } else {
                if (Objects.equals(imageView, imageView2)) {
                    z = true;
                }
                i++;
            }
        }
        if (z) {
            return;
        }
        this.mViewRefs.add(new WeakReference<>(imageView));
    }

    private void clearAnimWithoutCallback(ImageView imageView) {
        this.mStressAnim.setAnimationListener(null);
        this.mHideAnim.setAnimationListener(null);
        this.mShowAnim.setAnimationListener(null);
        imageView.clearAnimation();
        WeakReference weakReference = new WeakReference(this);
        this.mStressAnim.setAnimationListener(new CheckListener(weakReference, 1600L));
        this.mShowAnim.setAnimationListener(new CheckListener(weakReference, 800L));
        this.mHideAnim.setAnimationListener(new SwitchListener(weakReference, 800L));
    }

    public void updateState(final int i) {
        if (!BdpPool.isOnMain()) {
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.secrecy.ui.MenuBtnHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MenuBtnHelper.this.updateState(i);
                }
            });
            return;
        }
        int i2 = 0;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateState: ");
            sb.append(i);
            BdpLogger.d("MenuBtnHelper", StringBuilderCache.release(sb));
        }
        while (i2 < this.mViewRefs.size()) {
            ImageView imageView = this.mViewRefs.get(i2).get();
            if (imageView == null) {
                this.mViewRefs.remove(i2);
            } else {
                updateState(imageView, i, null);
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.drawable.Drawable getImageDrawable(int r5, com.bytedance.bdp.appbase.titlebar.BdpTitleBar r6, android.widget.ImageView r7) {
        /*
            r4 = this;
            if (r6 == 0) goto L1a
            boolean r3 = r6.d
            int r2 = r6.getNewType()
        L8:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.RECORD_AUDIO
            int r0 = r0.getPermissionId()
            if (r0 != r5) goto L36
            if (r3 != 0) goto L2e
            r0 = 2131248849(0x7f0846d1, float:1.811427E38)
            android.graphics.drawable.Drawable r0 = com.bytedance.bdp.appbase.util.ResUtils.getDrawable(r0)
            return r0
        L1a:
            if (r7 == 0) goto L2c
            java.lang.Object r1 = r7.getTag()
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L2c
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r2 = r1.intValue()
        L2a:
            r3 = 0
            goto L8
        L2c:
            r2 = -1
            goto L2a
        L2e:
            r0 = 2131248850(0x7f0846d2, float:1.8114273E38)
            android.graphics.drawable.Drawable r0 = com.bytedance.bdp.appbase.util.ResUtils.getDrawable(r0)
            return r0
        L36:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.LOCATION
            int r0 = r0.getPermissionId()
            if (r0 != r5) goto L52
            if (r3 != 0) goto L4a
            r0 = 2131248847(0x7f0846cf, float:1.8114267E38)
            android.graphics.drawable.Drawable r0 = com.bytedance.bdp.appbase.util.ResUtils.getDrawable(r0)
        L47:
            if (r0 == 0) goto L52
            return r0
        L4a:
            r0 = 2131248848(0x7f0846d0, float:1.8114269E38)
            android.graphics.drawable.Drawable r0 = com.bytedance.bdp.appbase.util.ResUtils.getDrawable(r0)
            goto L47
        L52:
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig r0 = com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig.getCustomUiConfig()
            if (r0 == 0) goto L78
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig r1 = r0.getBdpCustomDrawableConfig()
            if (r6 != 0) goto L64
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar r6 = r4.getCurrentPageTitleBar()
            if (r6 == 0) goto L71
        L64:
            boolean r0 = r6.isLightBackground()
            if (r0 == 0) goto L71
            android.graphics.drawable.Drawable r0 = r1.getAppMoreMenuBlackDrawable()
            if (r0 == 0) goto L78
            return r0
        L71:
            android.graphics.drawable.Drawable r0 = r1.getAppMoreMenuDrawable()
            if (r0 == 0) goto L78
            return r0
        L78:
            if (r3 == 0) goto L85
            r0 = 3
            if (r2 > r0) goto L85
            r0 = 2131248755(0x7f084673, float:1.811408E38)
        L80:
            android.graphics.drawable.Drawable r0 = com.bytedance.bdp.appbase.util.ResUtils.getDrawable(r0)
            return r0
        L85:
            r0 = 2131248754(0x7f084672, float:1.8114078E38)
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.secrecy.ui.MenuBtnHelper.getImageDrawable(int, com.bytedance.bdp.appbase.titlebar.BdpTitleBar, android.widget.ImageView):android.graphics.drawable.Drawable");
    }

    private void updateState(ImageView imageView, int i, BdpTitleBar bdpTitleBar) {
        SecrecyEntity shownEntity = this.mUIHelper.getShownEntity();
        clearAnimWithoutCallback(imageView);
        if (shownEntity == null) {
            imageView.setImageDrawable(getImageDrawable(-1, bdpTitleBar, imageView));
            return;
        }
        imageView.setImageDrawable(getImageDrawable(shownEntity.type, bdpTitleBar, imageView));
        if (2 == i) {
            imageView.startAnimation(this.mShowAnim);
            return;
        }
        if (1 == i) {
            imageView.startAnimation(this.mStressAnim);
        } else if (this.mUIHelper.needAnim2Hide()) {
            imageView.startAnimation(this.mHideAnim);
        } else {
            imageView.startAnimation(this.mStressAnim);
        }
    }
}
