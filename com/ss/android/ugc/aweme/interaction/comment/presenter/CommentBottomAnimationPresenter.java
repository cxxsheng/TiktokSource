package com.ss.android.ugc.aweme.interaction.comment.presenter;

import X.C1050820dLJ;
import X.C1655810t56;
import X.C818380Vwn;
import X.C963380b4H;
import Y.AConsumerS111S0100000_24;
import Y.AObjectS162S0100000_24;
import Y.AObserverS254S0100000_24;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class CommentBottomAnimationPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public AnimationImageView f10943m;
    public boolean n;
    public CompositeDisposable o;

    @Override // X.C818380Vwn
    public final boolean U() {
        return true;
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        reset();
    }

    public final void reset() {
        AnimationImageView animationImageView = this.f10943m;
        if (animationImageView != null) {
            animationImageView.setVisibility(8);
        }
        this.n = false;
        AnimationImageView animationImageView2 = this.f10943m;
        if (animationImageView2 != null) {
            animationImageView2.cancelAnimation();
        }
        AnimationImageView animationImageView3 = this.f10943m;
        if (animationImageView3 != null) {
            animationImageView3.clearAnimation();
        }
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.o = null;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        AnimationImageView animationImageView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View view = this.b;
        if (view != null) {
            animationImageView = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axv);
        } else {
            animationImageView = null;
        }
        this.f10943m = animationImageView;
        if (animationImageView != null) {
            int screenHeight = UIUtils.getScreenHeight(this.a);
            ViewGroup.LayoutParams layoutParams = animationImageView.getLayoutParams();
            layoutParams.height = screenHeight / 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, layoutParams);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Integer, CommentEmoji>> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.j) != null) {
            qLiveData2.observe(fragment, new AObjectS162S0100000_24(this, 84));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 31));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFastCommentEmojiEvent(C963380b4H event) {
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(this.j);
        String desc = null;
        if (commentRootLIZ != null) {
            str = commentRootLIZ.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, event.LIZ)) {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" FastCommentAnimation receive: ");
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append("  ");
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                desc = aweme2.getDesc();
            }
            sb.append(desc);
            sb.append(" emojiName ");
            sb.append(event.LJ);
            socialLog.LIZ("CommentBottomAnimationPresenter", StringBuilderCache.release(sb));
            CommentEmoji commentEmoji = new CommentEmoji();
            commentEmoji.LJI(event.LIZJ);
            commentEmoji.LJFF(event.LIZLLL);
            commentEmoji.LJII(event.LJ);
            W(commentEmoji);
        }
    }

    public final void V(CommentEmoji commentEmoji) {
        AnimationImageView animationImageView = this.f10943m;
        if (animationImageView != null) {
            Drawable drawableLIZJ = commentEmoji.LIZJ();
            Bitmap bitmap = null;
            if (drawableLIZJ != null) {
                try {
                    int intrinsicWidth = drawableLIZJ.getIntrinsicWidth();
                    int intrinsicHeight = drawableLIZJ.getIntrinsicHeight();
                    double d = intrinsicWidth;
                    if (d > 120.0d || intrinsicHeight > 120.0d) {
                        if (intrinsicWidth < intrinsicHeight) {
                            intrinsicWidth = intrinsicHeight;
                        }
                        double d2 = 120.0d / intrinsicWidth;
                        intrinsicWidth = (int) (d * d2);
                        intrinsicHeight = (int) (d2 * intrinsicHeight);
                    }
                    drawableLIZJ.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        drawableLIZJ.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                        drawableLIZJ.draw(canvas);
                        bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.com4.pre.com170", "dra1tbit", "java/lang/Exception", ProfileManager.VERSION);
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("drawableToBitmap Exception:");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sb.append(Unit.INSTANCE);
                    socialLog.LIZLLL("CommentBottomAnimationPresenter", StringBuilderCache.release(sb));
                }
            }
            animationImageView.updateBitmap("image_0", bitmap, true);
        }
        AnimationImageView animationImageView2 = this.f10943m;
        if (animationImageView2 != null) {
            animationImageView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0e6X
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "onAnimationCancel");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "onAnimationEnd");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "onAnimationRepeat");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SocialLog.LIZ.LIZ("CommentBottomAnimationPresenter", "onAnimationStart");
                }
            });
        }
        AnimationImageView animationImageView3 = this.f10943m;
        if (animationImageView3 != null) {
            animationImageView3.playAnimation();
        }
    }

    public final void W(CommentEmoji commentEmoji) {
        AnimationImageView animationImageView;
        final Context context;
        if (commentEmoji.LIZLLL() != null || (animationImageView = this.f10943m) == null || (context = this.a) == null) {
            return;
        }
        animationImageView.setVisibility(0);
        try {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLottieFromAsset mHasInitLottieAnimation: ");
            sb.append(this.n);
            socialLog.LIZ("CommentBottomAnimationPresenter", StringBuilderCache.release(sb));
            if (this.n) {
                V(commentEmoji);
                return;
            }
            if (this.o == null) {
                this.o = new CompositeDisposable();
            }
            Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.02iO
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<InputStream> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onNext(context.getAssets().open("bottom_comment_emoji_lottie.json"));
                    it.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS270S0300000_48(animationImageView, this, commentEmoji, 12), 50), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(96), 50));
            CompositeDisposable compositeDisposable = this.o;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.com4.pre.com170", "stani", "java/lang/Exception", ProfileManager.VERSION);
            SocialLog.LIZ.LIZLLL("CommentBottomAnimationPresenter", "loadLottieFromAsset failure");
        }
    }
}
