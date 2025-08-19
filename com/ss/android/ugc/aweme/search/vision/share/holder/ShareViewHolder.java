package com.ss.android.ugc.aweme.search.vision.share.holder;

import X.InterfaceC1199650hDM;
import X.InterfaceC1199710hDS;
import X.InterfaceC1199770hDY;
import Y.ACListenerS27S0300000_26;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.search.mob.ShotPanelMobEvent;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ShareViewHolder extends RecyclerView.ViewHolder implements InterfaceC1199650hDM {
    public static final /* synthetic */ int i = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public PhotoEnterModel d;
    public AnimatorSet e;
    public final List<Animator> f;
    public InterfaceC1199710hDS g;
    public int h;

    @Override // X.InterfaceC1199650hDM
    public final void LJFF(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.InterfaceC1199650hDM
    public final void LJI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // X.InterfaceC1199650hDM
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 556));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 555));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 557));
        this.f = new ArrayList();
        this.h = -1;
    }

    public final void h2(final Function0<Unit> action) {
        Context context;
        Activity activity;
        String searchEnterFrom;
        Intrinsics.checkNotNullParameter(action, "action");
        View view = this.itemView;
        String enterMethod = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (AccountProxyService.userService().isLogin()) {
                action.invoke();
                return;
            }
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(activity);
            PhotoEnterModel photoEnterModel = this.d;
            if (photoEnterModel != null) {
                searchEnterFrom = photoEnterModel.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            loginParamBuilder.setEnterFrom(searchEnterFrom);
            PhotoEnterModel photoEnterModel2 = this.d;
            if (photoEnterModel2 != null) {
                enterMethod = photoEnterModel2.getEnterMethod();
            }
            loginParamBuilder.setEnterMethod(enterMethod);
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0hDZ
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i2, int i3, Object obj) {
                    if (i3 == 1) {
                        action.invoke();
                    }
                }
            });
            iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
        }
    }

    @Override // X.InterfaceC1199650hDM
    public final void LLILZLL(InterfaceC1199770hDY t2, int i2, PhotoEnterModel photoEnterModel, InterfaceC1199710hDS interfaceC1199710hDS) {
        String searchEntrance;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(t2, "t");
        this.h = i2;
        this.d = photoEnterModel;
        this.g = interfaceC1199710hDS;
        TextView textView = (TextView) this.c.getValue();
        if (textView != null) {
            textView.setText(t2.name());
        }
        int iId = t2.id();
        if (iId != 1) {
            if (iId != 2) {
                if (iId == 3 && (imageView = (ImageView) this.a.getValue()) != null) {
                    imageView.setImageDrawable(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084b93));
                }
            } else {
                ImageView imageView2 = (ImageView) this.a.getValue();
                if (imageView2 != null) {
                    imageView2.setImageDrawable(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084ba3));
                }
                ImageView imageView3 = (ImageView) this.b.getValue();
                if (imageView3 != null) {
                    imageView3.setImageDrawable(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084bac));
                }
                this.e = new AnimatorSet();
                Object value = this.a.getValue();
                if (value != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(value, "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(value, "scaleX", 1.0f, 0.7f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(value, "scaleY", 1.0f, 0.7f);
                    List<Animator> list = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    ((ArrayList) list).add(objectAnimatorOfFloat);
                    List<Animator> list2 = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                    ((ArrayList) list2).add(objectAnimatorOfFloat2);
                    List<Animator> list3 = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                    ((ArrayList) list3).add(objectAnimatorOfFloat3);
                }
                Object value2 = this.b.getValue();
                if (value2 != null) {
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(value2, "alpha", 0.0f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(value2, "scaleX", 1.0f, 1.5f);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(value2, "scaleY", 1.0f, 1.5f);
                    List<Animator> list4 = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                    ((ArrayList) list4).add(objectAnimatorOfFloat4);
                    List<Animator> list5 = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat5);
                    ((ArrayList) list5).add(objectAnimatorOfFloat5);
                    List<Animator> list6 = this.f;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat6);
                    ((ArrayList) list6).add(objectAnimatorOfFloat6);
                }
                AnimatorSet animatorSet = this.e;
                if (animatorSet != null) {
                    animatorSet.playTogether(this.f);
                }
                CountDownTimer countDownTimer = new CountDownTimer() { // from class: X.0hDX
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j) {
                    }

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            AnimatorSet animatorSet2 = this.LIZ.e;
                            if (animatorSet2 != null) {
                                animatorSet2.setDuration(600L);
                            }
                            AnimatorSet animatorSet3 = this.LIZ.e;
                            if (animatorSet3 != null) {
                                animatorSet3.start();
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    {
                        super(2000L, 1000L);
                    }
                };
                CallbackContextCarrier.captureAndSet(countDownTimer);
                countDownTimer.start();
            }
        } else {
            ImageView imageView4 = (ImageView) this.a.getValue();
            if (imageView4 != null) {
                imageView4.setImageDrawable(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084b90));
            }
        }
        View view = this.itemView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS27S0300000_26(this, t2, photoEnterModel, 16));
        }
        ShotPanelMobEvent shotPanelMobEvent = new ShotPanelMobEvent("ecom_screen_shot_panel_button_show");
        String searchEnterFrom = null;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        shotPanelMobEvent.LJJI("search_entrance", searchEntrance);
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        }
        shotPanelMobEvent.LJJIJIIJI(searchEnterFrom);
        shotPanelMobEvent.LJJI("button_type", t2.LIZ());
        shotPanelMobEvent.post();
    }
}
