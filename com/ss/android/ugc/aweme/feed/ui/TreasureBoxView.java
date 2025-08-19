package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C2234501CQz;
import X.C266380APh;
import X.C791400UuN;
import X.C921650Zyy;
import X.C924930a4G;
import Y.AConsumerS93S0100000_5;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AvatarPendant;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class TreasureBoxView extends FrameLayout {
    public static final C924930a4G u = new C924930a4G();
    public final ViewGroup a;
    public final ViewGroup b;
    public final ViewGroup c;
    public final SimpleDraweeView d;
    public final SimpleDraweeView e;
    public final TextView f;
    public final TextView g;
    public HeadBubble h;
    public AvatarPendant i;
    public AnimatorSet j;
    public boolean k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectAnimator f10103m;
    public Animator n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Aweme r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final Interpolator f10104t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TreasureBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final HeadBubble getBubble() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJ();
    }

    public static boolean LIZJ() {
        if (!AppContextManager.INSTANCE.isDouyinLite() || !LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        Aweme aweme = this.r;
        if (aweme == null) {
            return;
        }
        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
        liveLogParamLJFF.LIZ = "homepage_hot";
        liveLogParamLJFF.LIZIZ = "live_cell";
        liveLogParamLJFF.LJ = "click";
        liveLogParamLJFF.LIZJ("icon_name", "gem_task");
        liveLogParamLJFF.LIZJ("icon_position", "feed_livehead");
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_click", liveLogParamLJFF);
    }

    public final void LJ() {
        setVisibility(8);
        this.q = false;
        this.h = null;
        this.p = false;
        this.o = false;
        TextView textView = this.f;
        if (textView != null) {
            textView.setTranslationY(0.0f);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setTranslationY(0.0f);
        }
        TextView textView4 = this.g;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
    }

    public final void LJII() {
        ObjectAnimator objectAnimator;
        AnimatorSet animatorSet;
        if (!LIZJ()) {
            return;
        }
        this.o = false;
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = false;
        AnimatorSet animatorSet2 = this.j;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.j) != null) {
            animatorSet.end();
        }
        ObjectAnimator objectAnimator2 = this.f10103m;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.f10103m) != null) {
            objectAnimator.cancel();
        }
        Animator animator = this.n;
        if (animator != null) {
            animator.end();
        }
    }

    public final boolean LIZIZ() {
        ImageModel icon;
        HeadBubble headBubble = this.h;
        if (headBubble != null && (icon = headBubble.getIcon()) != null && icon.isValid() && headBubble.getRollAfterMs() > 0 && (C266380APh.LIZIZ(headBubble) || C266380APh.LIZ(headBubble))) {
            List<String> rollTips = headBubble.getRollTips();
            if (rollTips != null) {
                for (String str : rollTips) {
                    if (str == null || str.length() == 0) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void LJI() {
        ObjectAnimator objectAnimator;
        AnimatorSet animatorSet;
        HeadBubble headBubble;
        Animator animator;
        if (!LIZJ() || !this.p) {
            return;
        }
        this.o = true;
        HeadBubble headBubble2 = this.h;
        if (headBubble2 != null && C266380APh.LIZ(headBubble2)) {
            if (LIZIZ() && this.p && this.o) {
                Animator animator2 = this.n;
                if ((animator2 != null && animator2.isStarted()) || (animator = this.n) == null) {
                    return;
                }
                animator.start();
                return;
            }
            return;
        }
        if (LIZIZ() && this.p && this.o && (((animatorSet = this.j) == null || !animatorSet.isRunning()) && !this.k && ((headBubble = this.h) == null || !headBubble.getHasRollTipShown()))) {
            this.k = true;
            HeadBubble headBubble3 = this.h;
            if (headBubble3 != null) {
                this.l = Observable.timer(headBubble3.getRollAfterMs(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS906S0100000_22(this, 365), 55), new AConsumerS93S0100000_5((Function1) new ALambdaS906S0100000_22(this, 366), 55));
            }
        }
        if (!LIZIZ() || !this.p || !this.o) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.f10103m;
        if ((objectAnimator2 != null && objectAnimator2.isRunning()) || (objectAnimator = this.f10103m) == null) {
            return;
        }
        objectAnimator.start();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.tre10", "com_ss_android_ugc_aweme_feed_ui_TreasureBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(com.ss.android.ugc.aweme.feed.ui.TreasureBoxView r6, boolean r7) {
        /*
            X.0a4G r0 = com.ss.android.ugc.aweme.feed.ui.TreasureBoxView.u
            r0.getClass()
            if (r6 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.AvatarPendant r0 = r6.i
            r5 = 0
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getPendantText()
            r2 = 1
            if (r0 == 0) goto L39
            int r0 = r0.length()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.feed.model.AvatarPendant r0 = r6.i
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getPendantIcon()
            if (r0 == 0) goto L39
            int r0 = r0.length()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.feed.model.AvatarPendant r0 = r6.i
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getPendantBackground()
            if (r0 == 0) goto L39
            int r0 = r0.length()
            if (r0 != 0) goto L3a
        L39:
            r2 = 0
        L3a:
            r1 = 8
            if (r2 != 0) goto L74
            boolean r0 = LIZJ()
            if (r0 == 0) goto L74
            boolean r0 = r6.LIZIZ()
            if (r0 == 0) goto L74
            boolean r0 = r6.q
            if (r0 == 0) goto L74
            if (r7 == 0) goto L6d
            com.bytedance.android.livesdkapi.depend.model.live.HeadBubble r0 = r6.h
            if (r0 == 0) goto L67
            long r3 = r0.getCouponMateId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L67
            com.ss.android.ugc.aweme.live.ILiveOuterService r2 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            long r0 = r6.s
            r2.LLLIIII(r3, r0)
        L67:
            r6.setVisibility(r5)
        L6a:
            r6.p = r7
        L6c:
            return
        L6d:
            r6.setVisibility(r1)
            r6.LJII()
            goto L6a
        L74:
            r6.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.TreasureBoxView.LJFF(com.ss.android.ugc.aweme.feed.ui.TreasureBoxView, boolean):void");
    }

    @JvmStatic
    public static final void LIZ(final TreasureBoxView treasureBoxView, Aweme aweme) {
        Object objCreateFailure;
        boolean zBooleanValue;
        Boolean boolLJI;
        List<String> urls;
        String str;
        SimpleDraweeView simpleDraweeView;
        List<String> urls2;
        String str2;
        SimpleDraweeView simpleDraweeView2;
        String str3;
        HeadBubble headBubble;
        RoomAppearance roomAppearance;
        User author;
        u.getClass();
        if (treasureBoxView != null) {
            treasureBoxView.LJ();
            if (!LIZJ()) {
                treasureBoxView.setVisibility(8);
                return;
            }
            treasureBoxView.r = aweme;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                treasureBoxView.s = author.roomId;
            }
            Object obj = null;
            if (aweme != null) {
                User author2 = aweme.getAuthor();
                if (author2 != null && (str3 = author2.roomData) != null) {
                    try {
                        Room room = (Room) GsonUtil.fromJson(str3, Room.class);
                        if (room != null && (roomAppearance = room.appearance) != null) {
                            headBubble = roomAppearance.bubble;
                        } else {
                            headBubble = null;
                        }
                        treasureBoxView.h = headBubble;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.tre10", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    treasureBoxView.i = awemeRawAdLIZIZ.getAvatarPendant();
                }
            }
            if (!treasureBoxView.LIZIZ()) {
                treasureBoxView.setVisibility(8);
                return;
            }
            treasureBoxView.q = true;
            HeadBubble headBubble2 = treasureBoxView.h;
            if (headBubble2 == null) {
                return;
            }
            if (C266380APh.LIZIZ(headBubble2)) {
                ViewGroup viewGroup = treasureBoxView.b;
                if (viewGroup != null) {
                    CJPayViewExtensionsKt.viewVisible(viewGroup);
                }
                ViewGroup viewGroup2 = treasureBoxView.c;
                if (viewGroup2 != null) {
                    CJPayViewExtensionsKt.viewGone(viewGroup2);
                }
                ImageModel icon = headBubble2.getIcon();
                if (icon != null && icon.isValid() && (urls2 = icon.getUrls()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2)) != null && (simpleDraweeView2 = treasureBoxView.d) != null) {
                    simpleDraweeView2.setImageURI(str2);
                }
                List<String> rollTips = headBubble2.getRollTips();
                if (rollTips != null && rollTips.size() >= 2) {
                    TextView textView = treasureBoxView.f;
                    if (textView != null) {
                        textView.setText(rollTips.get(0));
                    }
                    TextView textView2 = treasureBoxView.g;
                    if (textView2 != null) {
                        textView2.setText(rollTips.get(1));
                    }
                }
                if (headBubble2.getHasRollTipShown()) {
                    TextView textView3 = treasureBoxView.f;
                    if (textView3 != null) {
                        textView3.setVisibility(4);
                    }
                    TextView textView4 = treasureBoxView.g;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                } else {
                    TextView textView5 = treasureBoxView.f;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                    TextView textView6 = treasureBoxView.g;
                    if (textView6 != null) {
                        textView6.setVisibility(4);
                    }
                }
                if (treasureBoxView.f != null && treasureBoxView.g != null && treasureBoxView.j == null) {
                    treasureBoxView.j = new AnimatorSet();
                    float fDip2Px = UIUtils.dip2Px(treasureBoxView.getContext(), 26.0f);
                    TextView textView7 = treasureBoxView.f;
                    Intrinsics.checkNotNull(textView7);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView7, "translationY", 0.0f, -fDip2Px);
                    objectAnimatorOfFloat.setDuration(480L);
                    objectAnimatorOfFloat.setInterpolator(treasureBoxView.f10104t);
                    TextView textView8 = treasureBoxView.f;
                    Intrinsics.checkNotNull(textView8);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView8, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat2.setDuration(320L);
                    objectAnimatorOfFloat2.setInterpolator(treasureBoxView.f10104t);
                    TextView textView9 = treasureBoxView.g;
                    Intrinsics.checkNotNull(textView9);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView9, "translationY", fDip2Px, 0.0f);
                    objectAnimatorOfFloat3.setDuration(480L);
                    objectAnimatorOfFloat3.setInterpolator(treasureBoxView.f10104t);
                    TextView textView10 = treasureBoxView.g;
                    Intrinsics.checkNotNull(textView10);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView10, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat4.setDuration(360L);
                    objectAnimatorOfFloat4.setInterpolator(treasureBoxView.f10104t);
                    objectAnimatorOfFloat4.setStartDelay(120L);
                    AnimatorSet animatorSet = treasureBoxView.j;
                    if (animatorSet != null) {
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    }
                    AnimatorSet animatorSet2 = treasureBoxView.j;
                    if (animatorSet2 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0aAf
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                TextView textView11 = this.a.f;
                                if (textView11 != null) {
                                    textView11.setVisibility(0);
                                }
                                TextView textView12 = this.a.g;
                                if (textView12 != null) {
                                    textView12.setVisibility(0);
                                }
                                TextView textView13 = this.a.g;
                                if (textView13 != null) {
                                    textView13.setAlpha(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                TextView textView11 = this.a.f;
                                if (textView11 != null) {
                                    textView11.setVisibility(4);
                                }
                                TextView textView12 = this.a.g;
                                if (textView12 != null) {
                                    textView12.setVisibility(0);
                                }
                                TextView textView13 = this.a.f;
                                if (textView13 != null) {
                                    textView13.setTranslationY(0.0f);
                                }
                                TextView textView14 = this.a.f;
                                if (textView14 != null) {
                                    textView14.setAlpha(1.0f);
                                }
                                TextView textView15 = this.a.g;
                                if (textView15 != null) {
                                    textView15.setTranslationY(0.0f);
                                }
                                TextView textView16 = this.a.g;
                                if (textView16 != null) {
                                    textView16.setAlpha(1.0f);
                                }
                            }
                        });
                    }
                }
                if (treasureBoxView.a == null) {
                    return;
                }
                float fDip2Px2 = UIUtils.dip2Px(treasureBoxView.getContext(), 2.0f);
                ViewGroup viewGroup3 = treasureBoxView.a;
                Intrinsics.checkNotNull(viewGroup3);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewGroup3, "translationY", 0.0f, fDip2Px2, 0.0f, fDip2Px2, 0.0f);
                objectAnimatorOfFloat5.setDuration(1000L);
                objectAnimatorOfFloat5.setInterpolator(treasureBoxView.f10104t);
                objectAnimatorOfFloat5.setStartDelay(1000L);
                treasureBoxView.f10103m = objectAnimatorOfFloat5;
                objectAnimatorOfFloat5.setRepeatCount(-1);
                return;
            }
            if (!C266380APh.LIZ(headBubble2)) {
                return;
            }
            ViewGroup viewGroup4 = treasureBoxView.c;
            if (viewGroup4 != null) {
                CJPayViewExtensionsKt.viewVisible(viewGroup4);
            }
            ViewGroup viewGroup5 = treasureBoxView.b;
            if (viewGroup5 != null) {
                CJPayViewExtensionsKt.viewGone(viewGroup5);
            }
            ImageModel icon2 = headBubble2.getIcon();
            if (icon2 != null && icon2.isValid() && (urls = icon2.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null && (simpleDraweeView = treasureBoxView.e) != null) {
                simpleDraweeView.setImageURI(str);
            }
            Animator animator = treasureBoxView.n;
            if (animator != null) {
                animator.cancel();
            }
            HeadBubble headBubble3 = treasureBoxView.h;
            if (headBubble3 == null) {
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            try {
                objCreateFailure = (JsonObject) GsonUtil.fromJson(headBubble3.getExtra(), JsonObject.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ui.tre20", "sholooic", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            JsonObject jsonObject = (JsonObject) obj;
            if (jsonObject != null && (boolLJI = JsonObjectExtensionKt.LJI(jsonObject, "treasure_box_effect_repeat")) != null) {
                zBooleanValue = boolLJI.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                List<ObjectAnimator> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{ObjectAnimator.ofFloat(treasureBoxView, "translationY", 0.0f, TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f), ObjectAnimator.ofFloat(treasureBoxView, "scaleX", 1.0f, 0.9f, 1.0f), ObjectAnimator.ofFloat(treasureBoxView, "scaleY", 1.0f, 0.9f, 1.0f)});
                for (ObjectAnimator objectAnimator : listListOf) {
                    objectAnimator.setRepeatCount(-1);
                    objectAnimator.setDuration(800L);
                }
                animatorSet3.playTogether(listListOf);
            } else {
                List<ObjectAnimator> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{ObjectAnimator.ofFloat(treasureBoxView, "translationY", 0.0f, TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), ObjectAnimator.ofFloat(treasureBoxView, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(treasureBoxView, "scaleY", 1.0f, 0.0f)});
                for (ObjectAnimator objectAnimator2 : listListOf2) {
                    objectAnimator2.setRepeatCount(0);
                    objectAnimator2.setDuration(800L);
                    objectAnimator2.setStartDelay(1000L);
                }
                animatorSet3.playTogether(listListOf2);
            }
            treasureBoxView.n = animatorSet3;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TreasureBoxView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.f10104t = interpolatorCreate;
        if (!C791400UuN.LIZ() || ABManager.getInstance().getBooleanValue(true, "feed_layout_x2c_open_reverse_enable", 31744, false)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09e4, this, true);
        } else {
            C2234501CQz.LIZJ(context, R.layout.__res_0x7f0d09e4, this);
        }
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06i_res_0x7f0ab096);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0l6_res_0x7f0aad4e);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k02);
        this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06k_res_0x7f0ab098);
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k03);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06l_res_0x7f0ab099);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._06j_res_0x7f0ab097);
    }
}
