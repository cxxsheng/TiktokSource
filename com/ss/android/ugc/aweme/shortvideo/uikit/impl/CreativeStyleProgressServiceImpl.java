package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import X.C1261570ipE;
import X.C1883140yzl;
import X.C1883150yzm;
import X.C1883200yzr;
import X.C818860VxZ;
import X.InterfaceC1883190yzq;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS9S0101000_4;
import Y.ADListenerS103S0101000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class CreativeStyleProgressServiceImpl implements InterfaceC1883190yzq {

    public static final class CreativeProgressDialog extends Dialog {
        public int backgroundRes;
        public ImageView cancelView;
        public Runnable cancelViewRunnable;
        public CreativeStyleProgressBuilder.CancelType cancelViewVisibleType;
        public DoubleColorBallAnimationView colorBallLoadingView;
        public boolean isShowProgress;
        public CircularProgressView loadingCircularView;
        public View loadingLayout;
        public View loadingProgressView;
        public int maxProgress;
        public CharSequence message;
        public TextView messageView;
        public View.OnClickListener onCancelViewListener;
        public int[] paddingArr;
        public int progressIntValue;
        public TextView progressTextView;
        public View rootView;
        public Size size;
        public Integer statusGravity;

        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            CircularProgressView circularProgressView = this.loadingCircularView;
            if (circularProgressView != null) {
                circularProgressView.LIZJ();
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.colorBallLoadingView;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.LIZJ();
            }
            ImageView imageView = this.cancelView;
            if (imageView != null) {
                TimonTransmit.android_view_View_removeCallbacks(imageView, this.cancelViewRunnable);
            }
            super.dismiss();
        }

        private final void initView() {
            this.rootView = findViewById(R.id.root);
            this.messageView = (TextView) findViewById(R.id.nhr);
            this.loadingCircularView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
            this.loadingProgressView = findViewById(R.id.fhd);
            this.cancelView = (ImageView) findViewById(R.id.c1q);
            this.progressTextView = (TextView) findViewById(R.id.progress);
            ImageView imageView = this.cancelView;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3992));
            }
            this.loadingLayout = findViewById(R.id.loading_view);
            DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) findViewById(R.id.bbj);
            this.colorBallLoadingView = doubleColorBallAnimationView;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.LIZIZ();
            }
        }

        public final void setOnCancelViewListener(View.OnClickListener onClickListener) {
            this.onCancelViewListener = onClickListener;
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CreativeProgressDialog creativeProgressDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(creativeProgressDialog, false);
            }
            creativeProgressDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CreativeProgressDialog creativeProgressDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(creativeProgressDialog, true);
            }
            creativeProgressDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CreativeProgressDialog creativeProgressDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(creativeProgressDialog, false);
            }
            creativeProgressDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$CreativeProgressDialog__onStop$___twin___();
        }

        public final void setBackgroundRes(int i) {
            View view;
            if (i != -1 && (view = this.rootView) != null) {
                view.setBackgroundResource(i);
            }
            this.backgroundRes = i;
        }

        public final void setMax(int i) {
            CircularProgressView circularProgressView = this.loadingCircularView;
            if (circularProgressView != null) {
                circularProgressView.setMaxProgress(i);
            }
            this.maxProgress = i;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreativeProgressDialog(Context context) {
            super(context, R.style.__res_0x7f1204c5);
            Intrinsics.checkNotNullParameter(context, "context");
            this.maxProgress = 100;
            this.cancelViewVisibleType = CreativeStyleProgressBuilder.CancelType.GONE;
            this.cancelViewRunnable = new Runnable() { // from class: X.0yzs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = this.a.cancelView;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                }
            };
            this.backgroundRes = -1;
        }

        public final void setMessage(CharSequence charSequence) {
            int i;
            TextView textView = this.messageView;
            if (textView != null) {
                textView.setText(charSequence);
            }
            TextView textView2 = this.messageView;
            if (textView2 != null) {
                if (TextUtils.isEmpty(charSequence)) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
            this.message = charSequence;
        }

        public final void setRootViewPadding(int[] iArr) {
            if (iArr == null || iArr.length < 4) {
                return;
            }
            this.paddingArr = iArr;
            View view = this.rootView;
            if (view != null) {
                view.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d1f02);
            initView();
            setMessage(this.message);
            setMax(this.maxProgress);
            setBackgroundRes(this.backgroundRes);
            setContentViewSize(this.size);
            setStatusViewGravity(this.statusGravity);
            setRootViewPadding(this.paddingArr);
            setProgress(this.progressIntValue);
            isShowProgress(this.isShowProgress);
            setCancelViewVisibleType(this.cancelViewVisibleType);
            setCanceledOnTouchOutside(false);
        }

        public final void setContentViewSize(Size size) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (size == null) {
                return;
            }
            this.size = size;
            View view = this.rootView;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setMinimumWidth(size.getWidth());
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setMinimumHeight(size.getHeight());
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = size.getWidth();
                    layoutParams.height = size.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }

        public final void setProgress(int i) {
            TextView textView = this.progressTextView;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView.setText(StringBuilderCache.release(sb));
            }
            CircularProgressView circularProgressView = this.loadingCircularView;
            if (circularProgressView != null) {
                circularProgressView.setProgress(i);
            }
            this.progressIntValue = i;
        }

        public final void isShowProgress(boolean z) {
            this.isShowProgress = z;
            if (z) {
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.colorBallLoadingView;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.LIZJ();
                }
                View view = this.loadingLayout;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.loadingProgressView;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                CircularProgressView circularProgressView = this.loadingCircularView;
                if (circularProgressView != null) {
                    circularProgressView.LIZIZ();
                    return;
                }
                return;
            }
            View view3 = this.loadingLayout;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.colorBallLoadingView;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.LIZIZ();
            }
            CircularProgressView circularProgressView2 = this.loadingCircularView;
            if (circularProgressView2 != null) {
                circularProgressView2.LIZJ();
            }
            View view4 = this.loadingProgressView;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
        }

        public final void setCancelViewVisibleType(CreativeStyleProgressBuilder.CancelType cancelType) {
            Intrinsics.checkNotNullParameter(cancelType, "cancelType");
            this.cancelViewVisibleType = cancelType;
            int i = C1883140yzl.LIZ[cancelType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ImageView imageView = this.cancelView;
                            if (imageView != null) {
                                TimonTransmit.android_view_View_postDelayed(imageView, this.cancelViewRunnable, 15000L);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    ImageView imageView2 = this.cancelView;
                    if (imageView2 == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(imageView2, this.cancelViewRunnable, 5000L);
                    return;
                }
                ImageView imageView3 = this.cancelView;
                if (imageView3 == null) {
                    return;
                }
                imageView3.setVisibility(0);
                return;
            }
            ImageView imageView4 = this.cancelView;
            if (imageView4 == null) {
                return;
            }
            imageView4.setVisibility(8);
        }

        public final void setStatusViewGravity(Integer num) {
            LinearLayout.LayoutParams layoutParams;
            LinearLayout linearLayout;
            if (num != null) {
                num.intValue();
                this.statusGravity = num;
                View view = this.loadingLayout;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (view != null) {
                    layoutParams2 = view.getLayoutParams();
                }
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.gravity = num.intValue();
                    View view2 = this.loadingLayout;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                    View view3 = this.rootView;
                    if (view3 != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d0e)) != null) {
                        linearLayout.setGravity(num.intValue());
                    }
                    View view4 = this.rootView;
                    if (view4 != null) {
                        view4.requestLayout();
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0yzr] */
    @Override // X.InterfaceC1883190yzq
    public final C1883200yzr LIZ(Context context, final CreativeStyleProgressBuilder builder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i = C1883150yzm.LIZ[builder.LIZ.LIZ.ordinal()];
        final int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = 1;
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 3;
            }
        }
        final CreativeProgressDialog creativeProgressDialog = new CreativeProgressDialog(context);
        creativeProgressDialog.setCancelable(builder.LIZ.LIZLLL);
        creativeProgressDialog.setMessage(builder.LIZ.LIZJ);
        creativeProgressDialog.setCancelViewVisibleType(builder.LIZ.LIZ);
        creativeProgressDialog.setProgress(0);
        creativeProgressDialog.setBackgroundRes(builder.LIZ.LJIIIIZZ);
        creativeProgressDialog.setContentViewSize(builder.LIZ.LJIIIZ);
        creativeProgressDialog.setStatusViewGravity(builder.LIZ.LJIIJ);
        creativeProgressDialog.setRootViewPadding(builder.LIZ.LJIIJJI);
        creativeProgressDialog.isShowProgress(builder.LIZ.LIZIZ);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(creativeProgressDialog, new ADListenerS103S0101000_4(builder, i2, 0));
        creativeProgressDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0yzo
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i3;
                C1883160yzn c1883160yzn = builder.LIZ;
                int i4 = c1883160yzn.LJIIL;
                String str = c1883160yzn.LIZJ;
                if (c1883160yzn.LIZIZ) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                UIKitEventMonitorHelper.LIZIZ(1, i4, i3, i2, str);
                DialogInterface.OnShowListener onShowListener = builder.LIZ.LJFF;
                if (onShowListener != null) {
                    onShowListener.onShow(dialogInterface);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(creativeProgressDialog, new DialogInterface.OnCancelListener() { // from class: X.0yzp
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogInterface.OnCancelListener onCancelListener = builder.LIZ.LJI;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                }
            }
        });
        creativeProgressDialog.setOnCancelViewListener(new ACListenerS9S0101000_4(i2, builder, 7));
        return new InterfaceC679930Qey() { // from class: X.0yzr
            @Override // X.InterfaceC679930Qey
            public final Dialog LIZ() {
                return creativeProgressDialog;
            }

            @Override // X.InterfaceC679930Qey
            public final boolean isShowing() {
                return creativeProgressDialog.isShowing();
            }

            @Override // X.InterfaceC679930Qey
            public final void dismiss() {
                if (creativeProgressDialog.isShowing()) {
                    try {
                        creativeProgressDialog.dismiss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$createProgress$1", "dis", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            @Override // X.InterfaceC679930Qey
            public final void show() {
                if (!creativeProgressDialog.isShowing()) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(creativeProgressDialog);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$createProgress$1", "s", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            @Override // X.InterfaceC679930Qey
            public final void T1(int i3) {
                if (creativeProgressDialog.isShowing()) {
                    creativeProgressDialog.setProgress(i3);
                }
            }
        };
    }
}
