package com.bytedance.live.photoviewer.game;

import X.AbstractC831000Wc3;
import X.C0WHQ;
import X.C1248304nm;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C830960Wbz;
import X.C830970Wc0;
import X.C834200WhD;
import X.InterfaceC832290We8;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS5S0200000_20;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.live.photoviewer.game.PhotoViewerDialogActivity;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PhotoViewerDialogActivity extends FragmentActivity {
    public RecyclerView a;
    public ViewGroup b;
    public ImageView c;
    public View d;
    public View e;
    public TextView f;
    public TextView g;
    public C1248304nm h;
    public C830960Wbz i;
    public int j;
    public int k;
    public PhotoViewerListener l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC831000Wc3<?> f7894m;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C1248304nm c1248304nm = this.h;
        if (c1248304nm != null) {
            c1248304nm.disable();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        PhotoViewerListener photoViewerListener = this.l;
        if (photoViewerListener != null) {
            if (this.f7894m != null) {
                photoViewerListener.onDestroy(0);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.photoviewer.PhotoViewerAdapter");
            }
        }
        AbstractC831000Wc3<?> abstractC831000Wc3 = this.f7894m;
        if (abstractC831000Wc3 != null) {
            abstractC831000Wc3.onDestroy();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.l.photoviewer.gam.PhotoViewerDialogActivity", "com_bytedance_live_photoviewer_game_PhotoViewerDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.l.photoviewer.gam.PhotoViewerDialogActivity", "com_bytedance_live_photoviewer_game_PhotoViewerDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void addOverFlyView(View view) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
        }
        viewGroup.addView(view);
    }

    public final void removeOverFlyView(View view) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
    }

    public final void setPosition(int i) {
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvPosition");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append(" / ");
        sb.append(this.k);
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.gam.PhotoViewerDialogActivity", "INVOKESPECIAL_com_bytedance_live_photoviewer_game_PhotoViewerDialogActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (configuration.orientation == 2) {
            ImageView imageView = this.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = C0WHQ.LIZ(97, this);
                ImageView imageView2 = this.c;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                AbstractC831000Wc3<?> abstractC831000Wc3 = this.f7894m;
                if (abstractC831000Wc3 != null) {
                    abstractC831000Wc3.LLLLIL(configuration);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
        }
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
        }
        ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
        if (layoutParams2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.leftMargin = C0WHQ.LIZ(19, this);
            ImageView imageView4 = this.c;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, marginLayoutParams2);
            AbstractC831000Wc3<?> abstractC831000Wc32 = this.f7894m;
            if (abstractC831000Wc32 == null) {
                return;
            }
            abstractC831000Wc32.LLLLIL(configuration);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [X.04nm, android.view.OrientationEventListener] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name = PhotoViewerDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            Rect rect = (Rect) getIntent().getParcelableExtra("start_rect");
            Window window2 = getWindow();
            PhotoViewerListener photoViewerListener = null;
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 7942);
            }
            int i = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(1.0f);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d27db);
            View viewFindViewById = findViewById(R.id.d0e);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.content_view)");
            this.b = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.iv_back);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.iv_back)");
            this.c = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id.bj6);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.back_click_view)");
            this.d = viewFindViewById3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 1139));
            View viewFindViewById4 = findViewById(R.id.ds__res_0x7f0a1cdc);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.cl_top)");
            this.e = viewFindViewById4;
            viewFindViewById4.setVisibility(0);
            View viewFindViewById5 = findViewById(R.id.tv_title);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "findViewById(R.id.tv_title)");
            this.f = (TextView) viewFindViewById5;
            View viewFindViewById6 = findViewById(R.id._2y__res_0x7f0abc08);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "findViewById(R.id.tv_position)");
            this.g = (TextView) viewFindViewById6;
            ViewGroup viewGroup = this.b;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            }
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), android.R.color.black));
            if (rect != null) {
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                }
                Drawable background = viewGroup2.getBackground();
                Intrinsics.checkExpressionValueIsNotNull(background, "mRootContainer.background");
                background.setAlpha(0);
            } else {
                ViewGroup viewGroup3 = this.b;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                }
                Drawable background2 = viewGroup3.getBackground();
                Intrinsics.checkExpressionValueIsNotNull(background2, "mRootContainer.background");
                background2.setAlpha(255);
            }
            RecyclerView recyclerView = new RecyclerView(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
            this.a = recyclerView;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            RecyclerView recyclerView2 = this.a;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            }
            linearLayoutManager.setOrientation(0);
            recyclerView2.setLayoutManager(linearLayoutManager);
            PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
            RecyclerView recyclerView3 = this.a;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            }
            pagerSnapHelper.attachToRecyclerView(recyclerView3);
            ViewGroup viewGroup4 = this.b;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            }
            RecyclerView recyclerView4 = this.a;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            }
            viewGroup4.addView(recyclerView4, 0);
            RecyclerView recyclerView5 = this.a;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            }
            recyclerView5.addOnScrollListener(new ASListenerS5S0200000_20(this, linearLayoutManager, 0));
            SoftReference<PhotoViewerListener> softReference = C830970Wc0.LIZ;
            if (softReference != null) {
                photoViewerListener = softReference.get();
            }
            this.l = photoViewerListener;
            try {
                ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("model_list");
                Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "intent.getParcelableArrayListExtra(\"model_list\")");
                C834200WhD c834200WhD = new C834200WhD(this, parcelableArrayListExtra, this.l);
                this.f7894m = c834200WhD;
                RecyclerView recyclerView6 = this.a;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                }
                recyclerView6.setAdapter(c834200WhD);
                AbstractC831000Wc3<?> abstractC831000Wc3 = this.f7894m;
                if (abstractC831000Wc3 != null) {
                    abstractC831000Wc3.c = new InterfaceC832290We8() { // from class: X.0Wby
                        @Override // X.InterfaceC832290We8
                        public final void onTransitionBegin(int i2) {
                        }

                        @Override // X.InterfaceC832290We8
                        public final void onTransitionEnd(int i2) {
                            if (i2 == 0) {
                                RecyclerView recyclerView7 = this.LIZ.a;
                                if (recyclerView7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                                }
                                RecyclerView.LayoutManager layoutManager = recyclerView7.getLayoutManager();
                                if (layoutManager != null) {
                                    PhotoViewerDialogActivity photoViewerDialogActivity = this.LIZ;
                                    int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
                                    C830960Wbz c830960Wbz = photoViewerDialogActivity.i;
                                    if (c830960Wbz != null) {
                                        c830960Wbz.LIZ(iFindFirstCompletelyVisibleItemPosition);
                                    }
                                    PhotoViewerListener photoViewerListener2 = photoViewerDialogActivity.l;
                                    if (photoViewerListener2 != null) {
                                        photoViewerListener2.onPageSelected(iFindFirstCompletelyVisibleItemPosition);
                                        return;
                                    }
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
                            }
                            if (i2 != 2) {
                                return;
                            }
                            this.LIZ.finish();
                        }

                        @Override // X.InterfaceC832290We8
                        public final void onTransitionChanged(int i2, float f) {
                            ViewGroup viewGroup5 = this.LIZ.b;
                            if (viewGroup5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                            }
                            Drawable background3 = viewGroup5.getBackground();
                            Intrinsics.checkExpressionValueIsNotNull(background3, "mRootContainer.background");
                            background3.setAlpha((int) (255 * f));
                            View view = this.LIZ.e;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mClTopView");
                            }
                            view.setAlpha(f);
                            this.LIZ.getWindow().setDimAmount(f);
                        }
                    };
                }
                this.j = getIntent().getIntExtra("position", 0);
                this.k = getIntent().getIntExtra("total", 0);
                String stringExtra = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
                TextView textView = this.f;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                }
                textView.setText(stringExtra);
                setPosition(this.j);
                boolean booleanExtra = getIntent().getBooleanExtra("show_back", true);
                ImageView imageView = this.c;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIvBack");
                }
                if (!booleanExtra) {
                    i = 4;
                }
                imageView.setVisibility(i);
                RecyclerView recyclerView7 = this.a;
                if (recyclerView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                }
                recyclerView7.scrollToPosition(this.j);
                if (rect == null) {
                    int i2 = this.j;
                    C830960Wbz c830960Wbz = this.i;
                    if (c830960Wbz != null) {
                        c830960Wbz.LIZ(i2);
                    }
                    PhotoViewerListener photoViewerListener2 = this.l;
                    if (photoViewerListener2 != null) {
                        photoViewerListener2.onPageSelected(i2);
                    }
                } else {
                    AbstractC831000Wc3<?> abstractC831000Wc32 = this.f7894m;
                    if (abstractC831000Wc32 != null && this.j < abstractC831000Wc32.getItemCount()) {
                        abstractC831000Wc32.a = true;
                        abstractC831000Wc32.getClass();
                        abstractC831000Wc32.b = rect;
                    }
                }
                ?? r0 = new OrientationEventListener(this) { // from class: X.04nm
                    public final int LIZ = 10;
                    public int LIZIZ = -1;

                    @Override // android.view.OrientationEventListener
                    public final void onOrientationChanged(int i3) {
                        Integer numValueOf;
                        int i4;
                        if (i3 >= 0 && i3 < 360) {
                            int i5 = this.LIZ;
                            if (i3 <= 360 - i5 && i3 >= i5) {
                                if (i3 > 90 - i5 && i3 < i5 + 90) {
                                    i4 = 8;
                                } else if (i3 > 180 - i5 && i3 < i5 + 180) {
                                    i4 = 9;
                                } else if (i3 > 270 - i5 && i3 < i5 + 270) {
                                    i4 = 0;
                                } else {
                                    i4 = -1;
                                }
                                numValueOf = Integer.valueOf(i4);
                            } else {
                                numValueOf = 1;
                            }
                            int iIntValue = numValueOf.intValue();
                            if (this.LIZIZ != iIntValue && iIntValue != -1) {
                                this.LIZIZ = iIntValue;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this.LIZJ, iIntValue);
                            }
                        }
                    }
                };
                this.h = r0;
                r0.enable();
                this.i = new C830960Wbz(this);
                PhotoViewerListener photoViewerListener3 = this.l;
                if (photoViewerListener3 != null) {
                    photoViewerListener3.onShow(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.photoviewer.gam.PhotoViewerDialogActivity", "com_bytedance_live_photoviewer_game_PhotoViewerDialogActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                finish();
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PhotoViewerDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
