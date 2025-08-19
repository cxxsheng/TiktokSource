package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0G0D;
import X.C10726041h;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1830460xcn;
import X.C1833900xiL;
import X.C1833930xiO;
import X.C1833970xiS;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C555440Ljf;
import X.InterfaceC1710110uUg;
import X.InterfaceC1833140xh7;
import X.InterfaceC1834020xiX;
import X.InterfaceC1847080y3b;
import X.InterfaceC1850430y90;
import X.InterfaceC2201251Aym;
import X.ViewOnTouchListenerC1833990xiU;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS73S0100000_36;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.common.utils.UExKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupAvatarDetailActivity extends BackPressOwnerActivity implements InterfaceC1710110uUg, WeakHandler.IHandler, InterfaceC2201251Aym {
    public static final /* synthetic */ int w = 0;
    public boolean b;
    public boolean c;
    public String d;
    public Conversation e;
    public InterfaceC1833140xh7 g;
    public ImageRequest h;
    public ConversationModelImpl i;
    public ObjectAnimator j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10614m;
    public boolean n;
    public RemoteImageView o;
    public ImTextTitleBar p;
    public LinearLayout q;
    public ViewGroup r;
    public FixedRatioFrameLayout s;
    public String f = "";

    /* renamed from: t, reason: collision with root package name */
    public final C1833970xiS f10615t = new BaseRequestListener() { // from class: X.0xiS
        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
            super.onRequestSuccess(imageRequest, str, z);
            this.LIZ.f10614m = true;
        }

        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
            super.onRequestStart(imageRequest, obj, str, z);
        }

        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
            super.onRequestFailure(imageRequest, str, th, z);
            Task.call(new Callable() { // from class: X.09BN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114139, 0, 12);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupAvatar internet loading failure");
        }
    };
    public final C1833900xiL u = new InterfaceC1834020xiX() { // from class: X.0xiL
        @Override // X.InterfaceC1834020xiX
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1834020xiX
        public final void LJJJJZ() {
            if (this.LIZ.isDestroyed()) {
                return;
            }
            this.LIZ.onBackPressed();
        }

        @Override // X.InterfaceC1834020xiX
        public final void LIZ(boolean z) {
            int i;
            float f;
            ArrayList arrayList = new ArrayList();
            LinearLayout linearLayout = this.LIZ.q;
            ImTextTitleBar imTextTitleBar = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                linearLayout = null;
            }
            arrayList.add(linearLayout);
            ImTextTitleBar imTextTitleBar2 = this.LIZ.p;
            if (imTextTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            } else {
                imTextTitleBar = imTextTitleBar2;
            }
            arrayList.add(imTextTitleBar);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final View view = (View) it.next();
                if (view != null && view.getVisibility() != 8) {
                    if (z) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    view.setVisibility(i);
                    float alpha = view.getAlpha();
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    AlphaAnimation alphaAnimation = new AlphaAnimation(alpha, f);
                    alphaAnimation.setDuration(200L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xiP
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            view.clearAnimation();
                        }
                    });
                    view.setAnimation(alphaAnimation);
                    alphaAnimation.start();
                }
            }
        }

        @Override // X.InterfaceC1834020xiX
        public final void LIZIZ(float f, float f2, boolean z) {
            ArrayList arrayList = new ArrayList();
            if (this.LIZ.r == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            }
            ViewGroup viewGroup = this.LIZ.r;
            ImTextTitleBar imTextTitleBar = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            if (viewGroup.getBackground() != null) {
                ViewGroup viewGroup2 = this.LIZ.r;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup2 = null;
                }
                viewGroup2.getBackground().setAlpha((int) (f * 255));
            }
            LinearLayout linearLayout = this.LIZ.q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                linearLayout = null;
            }
            arrayList.add(linearLayout);
            ImTextTitleBar imTextTitleBar2 = this.LIZ.p;
            if (imTextTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            } else {
                imTextTitleBar = imTextTitleBar2;
            }
            arrayList.add(imTextTitleBar);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null) {
                    view.setAlpha(f2);
                }
            }
            if (!this.LIZ.n) {
                C2232208i5.LIZ(arrayList, false);
                this.LIZ.n = true;
            }
            if (z) {
                C2232208i5.LIZ(arrayList, true);
                this.LIZ.n = false;
            }
        }
    };
    public final C1833930xiO v = new AmeSSActivity.IOnActivityResultListener() { // from class: X.0xiO
        @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
        public final void onActivityResult(int i, int i2, Intent intent) {
            InterfaceC1833140xh7 interfaceC1833140xh7 = this.a.g;
            if (interfaceC1833140xh7 != null) {
                interfaceC1833140xh7.onActivityResult(i, i2, intent);
            }
        }
    };

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // X.InterfaceC2201251Aym
    public final void onUploadAvatar() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f0103eb);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.i;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarDetailActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarDetailActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        ImageView imageView = this.k;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            objectAnimator.start();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.k, "rotation", 0.0f, 360.0f);
            this.j = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(600L);
            }
            ObjectAnimator objectAnimator2 = this.j;
            if (objectAnimator2 != null) {
                objectAnimator2.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator3 = this.j;
            if (objectAnimator3 != null) {
                objectAnimator3.setInterpolator(new LinearInterpolator());
            }
            ObjectAnimator objectAnimator4 = this.j;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
            ObjectAnimator objectAnimator5 = this.j;
            if (objectAnimator5 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new Animator.AnimatorListener() { // from class: X.0xiM
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView3 = this.a.k;
                        if (imageView3 != null) {
                            imageView3.setScaleX(1.0f);
                        }
                        ImageView imageView4 = this.a.k;
                        if (imageView4 != null) {
                            imageView4.setScaleY(1.0f);
                        }
                        ImageView imageView5 = this.a.k;
                        if (imageView5 != null) {
                            imageView5.setAlpha(1.0f);
                        }
                        ImageView imageView6 = this.a.k;
                        if (imageView6 != null) {
                            imageView6.setRotation(0.0f);
                        }
                        ImageView imageView7 = this.a.k;
                        if (imageView7 != null) {
                            imageView7.setVisibility(0);
                        }
                    }
                });
            }
        }
        Worker.postWorker(new Runnable() { // from class: X.0zFo
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0101  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01c6  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x01ca  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 509
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1893090zFo.run():void");
            }
        });
    }

    @Subscribe
    public final void onRefreshEvent(C1830460xcn c1830460xcn) {
        String str;
        if (c1830460xcn != null) {
            str = c1830460xcn.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, RefreshFrom.CHANGE_AVATAR.getValue())) {
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.imagepipeline.request.ImageRequest X3(java.lang.String r23) {
        /*
            r22 = this;
            r10 = r23
            android.net.Uri r2 = android.net.Uri.parse(r10)
            java.lang.String r0 = r2.getPath()
            boolean r0 = com.ss.android.ugc.aweme.video.FileHelper.LIZ(r0)
            r9 = 0
            r14 = 0
            r8 = 1
            if (r0 == 0) goto L79
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r1.inJustDecodeBounds = r8
            java.lang.String r0 = r2.getPath()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r1)
            int r7 = r1.outWidth
            int r6 = r1.outHeight
            r5 = 720(0x2d0, float:1.009E-42)
            r4 = 1280(0x500, float:1.794E-42)
            if (r7 > r5) goto L69
            if (r6 > r4) goto L69
            r1 = 1
        L2e:
            r0 = 2
            int[] r0 = new int[r0]
            int r7 = r7 >> r1
            r0[r9] = r7
            int r6 = r6 >> r1
            r0[r8] = r6
            r1 = r0[r9]
            if (r1 <= 0) goto L79
            r0 = r0[r8]
            if (r0 <= 0) goto L79
            com.facebook.imagepipeline.common.ResizeOptions r13 = new com.facebook.imagepipeline.common.ResizeOptions
            r13.<init>(r1, r0)
        L44:
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper r9 = com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZ
            com.facebook.imagepipeline.common.Priority r11 = com.facebook.imagepipeline.common.Priority.MEDIUM
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.RGB_565
            r15 = 1
            r16 = 0
            r21 = 1984(0x7c0, float:2.78E-42)
            r17 = r16
            r18 = r16
            r19 = r14
            r20 = r14
            com.facebook.imagepipeline.request.ImageRequestBuilder r1 = com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJJIFFI(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            if (r1 == 0) goto L68
            r0 = r22
            X.0xiS r0 = r0.f10615t
            r1.setRequestListener(r0)
            com.facebook.imagepipeline.request.ImageRequest r14 = r1.build()
        L68:
            return r14
        L69:
            int r3 = r7 >> 1
            int r2 = r6 >> 1
            r1 = 1
        L6e:
            int r0 = r3 / r1
            if (r0 <= r5) goto L2e
            int r0 = r2 / r1
            if (r0 <= r4) goto L2e
            int r1 = r1 << 1
            goto L6e
        L79:
            r13 = r14
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarDetailActivity.X3(java.lang.String):com.facebook.imagepipeline.request.ImageRequest");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            IMLog2.LIZLLL(IMModuleTag.GROUP_SETTING, "onAvatarUploadFailed error", (Throwable) obj);
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            return;
        }
        if (!(obj instanceof AvatarUri)) {
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
        AvatarUri avatarUri = (AvatarUri) obj;
        if (!C0G0D.LIZIZ(avatarUri.getUrlList()).isEmpty()) {
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            Conversation conversation = this.e;
            List<String> urlList = avatarUri.getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xiE
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailure: ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    C398470Fd4.LIZJ(this.a, iMError, true);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(Conversation conversation2, IMError iMError) {
                    String conversationId;
                    String conversationId2;
                    Conversation conversation3 = conversation2;
                    C1833190xhC.LIZ(this.a, iMError);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "updateGroupAvatarUrl onSuccess", null);
                    String value = RefreshFrom.CHANGE_AVATAR.getValue();
                    if (conversation3 != null) {
                        conversationId = conversation3.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                    String strLJJJI = ConversationExtKt.LJJJI(this.a.e);
                    String strLJJJJ = ConversationExtKt.LJJJJ(this.a.e);
                    Conversation conversation4 = this.a.e;
                    if (conversation4 != null) {
                        conversationId2 = conversation4.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    C1848800y6N.LJIILJJIL(null, strLJJJI, strLJJJJ, conversationId2, null);
                }
            };
            c1835430xko.getClass();
            C1835430xko.LIZJ(conversation, str, null, iRequestListener2);
            return;
        }
        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
    }

    @Override // X.InterfaceC2201251Aym
    public final void onChooseAvatar(String str) {
        String conversationId = null;
        ChatProfileLogger.LIZ(this.e, null, "");
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            finish();
            return;
        }
        String strLJJJI = ConversationExtKt.LJJJI(this.e);
        String strLJJJJ = ConversationExtKt.LJJJJ(this.e);
        Conversation conversation = this.e;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        C1848800y6N.LJLILLLLZI(strLJJJI, strLJJJJ, conversationId);
        InterfaceC1833140xh7 interfaceC1833140xh7 = this.g;
        if (interfaceC1833140xh7 != null) {
            interfaceC1833140xh7.LJJIII(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        String string;
        String strLJJJI;
        String strLJJJJ;
        ConversationCoreInfo coreInfo;
        String icon;
        String name = GroupAvatarDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        setTheme(R.style.__res_0x7f1208d4);
        getWindow().requestFeature(12);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0101);
        overridePendingTransition(R.anim.__res_0x7f0101b3, R.anim.__res_0x7f0103eb);
        View viewFindViewById = findViewById(R.id.bdx);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.o = (RemoteImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.p = (ImTextTitleBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.lwo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.q = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.jj3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.s = (FixedRatioFrameLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._03e_res_0x7f0ab01a);
        C1833900xiL c1833900xiL = this.u;
        RemoteImageView remoteImageView = this.o;
        String str = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            remoteImageView = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById6, new ViewOnTouchListenerC1833990xiU(this, c1833900xiL, remoteImageView));
        boolean z2 = false;
        viewFindViewById6.setVisibility(0);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f0603d9);
        immersionBarWith.init();
        ViewGroup viewGroup = this.r;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        ImTextTitleBar imTextTitleBar = this.p;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        IMViewExtKt.setTopMargin(imTextTitleBar, StatusBarUtils.getStatusBarHeight(this));
        ImTextTitleBar imTextTitleBar2 = this.p;
        if (imTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar2 = null;
        }
        imTextTitleBar2.getTitleTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        ImTextTitleBar imTextTitleBar3 = this.p;
        if (imTextTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar3 = null;
        }
        int iLIZIZ = UExKt.LIZIZ(24);
        int iLIZIZ2 = UExKt.LIZIZ(24);
        AutoRTLImageView autoRTLImageView = imTextTitleBar3.G;
        if (autoRTLImageView != null) {
            ViewGroup.LayoutParams layoutParams = autoRTLImageView.getLayoutParams();
            layoutParams.width = iLIZIZ;
            layoutParams.height = iLIZIZ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar3.G, layoutParams);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            z = extras.getBoolean("can_save_image");
        } else {
            z = false;
        }
        this.c = z;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            z2 = extras2.getBoolean("can_change_avatar");
        }
        this.b = z2;
        Bundle extras3 = getIntent().getExtras();
        if (extras3 == null || (string = extras3.getString("conversation_id")) == null) {
            string = "";
        }
        this.d = string;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = this.d;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        this.e = c20433414qfLIZ.LJII(str2);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1850430y90 profile = platformAbility.getProfile();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "GroupAvatarDetailActivity_initParams");
        this.g = profile.LJFF(this, null, weakHandler, this);
        Conversation conversation = this.e;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (icon = coreInfo.getIcon()) != null) {
            this.h = X3(icon);
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(this.h);
        RemoteImageView remoteImageView2 = this.o;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            remoteImageView2 = null;
        }
        remoteImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        if (this.b) {
            C10726041h c10726041h = new C10726041h(this);
            String string2 = getResources().getString(R.string.__res_0x7f1140a2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ImageView imageView = c10726041h.a;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082835);
            }
            DmtTextView dmtTextView = c10726041h.b;
            if (dmtTextView != null) {
                dmtTextView.setText(string2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10726041h, new ACListenerS16S0200000_2(new ACListenerS45S0100000_8(this, 40), c10726041h, 1232));
            LinearLayout linearLayout = this.q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                linearLayout = null;
            }
            linearLayout.addView(c10726041h);
        }
        if (this.c) {
            C10726041h c10726041h2 = new C10726041h(this);
            String string3 = getResources().getString(R.string.__res_0x7f1140a3);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ImageView imageView2 = c10726041h2.a;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f082838);
            }
            DmtTextView dmtTextView2 = c10726041h2.b;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(string3);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10726041h2, new ACListenerS16S0200000_2(new ACListenerS73S0100000_36(this, 30), c10726041h2, 1232));
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(c10726041h2);
            this.k = c10726041h2.getAnimIcon();
            this.l = c10726041h2.getIcon();
        }
        Conversation conversation2 = this.e;
        if (conversation2 != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation2);
        } else {
            strLJJJI = null;
        }
        Conversation conversation3 = this.e;
        if (conversation3 != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversation3);
        } else {
            strLJJJJ = null;
        }
        String str3 = this.d;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str3 = null;
        }
        int i = ObjectExtKt.toInt(this.b);
        int i2 = ObjectExtKt.toInt(this.c);
        String str4 = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", strLJJJI);
        c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJIL(i, "show_change_profile_pic");
        c1849320y7D.LJIL(i2, "show_save_profile_pic");
        C1866710yZG.LJFF("show_group_profile_pic_detail", c1849320y7D.builder());
        ImTextTitleBar imTextTitleBar4 = this.p;
        if (imTextTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar4 = null;
        }
        imTextTitleBar4.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xiQ
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        String str5 = this.d;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
        } else {
            str = str5;
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
        this.i = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
        setOnActivityResultListener(this.v);
        EventBusWrapper.register(this);
        platformAbility.getPad().executeOperationInPadMode(new ALambdaS867S0100000_36(this, 342));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupAvatarDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        ConversationCoreInfo coreInfo;
        String icon;
        RemoteImageView remoteImageView = null;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (icon = coreInfo.getIcon()) != null && !TextUtils.isEmpty(icon) && !TextUtils.equals(this.f, icon)) {
            this.f = icon;
            this.h = X3(icon);
            if (conversation != null) {
                RemoteImageView remoteImageView2 = this.o;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarView");
                } else {
                    remoteImageView = remoteImageView2;
                }
                C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                c555440Ljf.LIZ("cause_GroupAvatarDetailActivity");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = icon;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
        }
    }
}
