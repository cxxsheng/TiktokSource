package com.ss.android.ugc.aweme.feed.screenshot_panel.utils;

import X.C05WH;
import X.C1213920haN;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotDebugger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ScreenshotDebugger {
    public static final ScreenshotDebugger INSTANCE = new ScreenshotDebugger();

    public final void configPreviewScale(final FragmentActivity fragmentActivity, final ImageView imageView) {
        if (fragmentActivity == null || imageView == null || !((C1213920haN) ScreenshotPanelConfig.LIZIZ.getValue()).LIZLLL()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView, new View.OnLongClickListener() { // from class: X.05WG
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C05WG.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C05WG c05wg, View view) {
                BitmapDrawable bitmapDrawable;
                Bitmap bitmap;
                String simpleName = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c05wg.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.scr7.ut.ScreenshotDebugger$configPreviewScale$1", "com_ss_android_ugc_aweme_feed_screenshot_panel_utils_ScreenshotDebugger$configPreviewScale$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Drawable drawable = imageView.getDrawable();
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    ScreenshotDebugger.PreviewFragment.Companion.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("bitmap", bitmap);
                    ScreenshotDebugger.PreviewFragment previewFragment = new ScreenshotDebugger.PreviewFragment();
                    previewFragment.setArguments(bundle);
                    previewFragment.show(fragmentActivity2.getSupportFragmentManager(), "test");
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public static final class PreviewFragment extends BottomSheetDialogFragment implements SceneInterface {
        public static final C05WH Companion = new Object() { // from class: X.05WH
        };
        public int viewId;

        public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
            imageView.setId(i);
            SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotDebugger$PreviewFragment.onCreateView()");
        }

        @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
        public String getSceneFullName() {
            return "com/ss/android/ugc/aweme/feed/screenshot_panel/utils/ScreenshotDebugger$PreviewFragment";
        }

        @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
        public String getSceneSimpleName() {
            return "ScreenshotDebugger$PreviewFragment";
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle bundle) {
            Bitmap bitmap;
            ImageView imageView;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, bundle);
            Bundle arguments = getArguments();
            if (arguments != null && (bitmap = (Bitmap) arguments.getParcelable("bitmap")) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.viewId)) != null) {
                imageView.setImageBitmap(bitmap);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Context context = getContext();
            if (context == null) {
                return null;
            }
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
            ImageView imageView = new ImageView(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(60, 80, 60, 80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            android_widget_ImageView_fork_by_sceneContext_setId(imageView, View.generateViewId());
            this.viewId = imageView.getId();
            frameLayout.addView(imageView);
            return frameLayout;
        }
    }
}
