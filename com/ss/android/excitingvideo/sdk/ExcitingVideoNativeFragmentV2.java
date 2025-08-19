package com.ss.android.excitingvideo.sdk;

import X.AbstractC21471018td;
import X.C1254780ieH;
import X.C21433018nV;
import X.C21458518rc;
import X.C21465818sn;
import X.C21466018sp;
import X.C21466218sr;
import X.C21470418tX;
import X.C21470518tY;
import X.C21470818tb;
import X.C21471118te;
import X.C21472018tn;
import X.C21473618u3;
import X.InterfaceC21459818rp;
import X.InterfaceC21471318tg;
import Y.ACListenerS81S0100000_44;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS44S1200000_44;
import Y.AUListenerS227S0100000_44;
import Y.AUListenerS230S0200000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.AlertDialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IDownloadStatus;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.IVideoCreativeListener;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdDownloadInfo;
import com.ss.android.excitingvideo.model.DialogInfo;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.sdk.DownloadProgressView;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner;
import com.ss.android.excitingvideo.sdk.RewardAdVideoNativeEvent;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.RouterUtils;
import com.ss.android.excitingvideo.utils.ToolUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.video.BaseVideoView;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class ExcitingVideoNativeFragmentV2 extends Fragment implements IFragmentBack, View.OnTouchListener, SceneInterface {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public AbstractC21471018td E;
    public VideoController F;
    public C21470518tY G;
    public final int H;
    public final C21471118te I;

    /* renamed from: J, reason: collision with root package name */
    public C21470418tX f8342J;
    public final C21473618u3 K;
    public final Map<Integer, View> L = new LinkedHashMap();
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public AlertDialog k;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f8343m;
    public View n;
    public String o;
    public String p;
    public ExcitingAdParamsModel q;
    public VideoAd r;
    public VideoCacheModel s;

    /* renamed from: t, reason: collision with root package name */
    public ExcitingVideoListener f8344t;
    public IRewardCompleteListener u;
    public IFragmentCloseListenerInner v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final View _$_findCachedViewById(int i) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.L;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) linkedHashMap.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) == null) {
                return null;
            }
            linkedHashMap.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/excitingvideo/sdk/ExcitingVideoNativeFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExcitingVideoNativeFragmentV2";
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return true;
    }

    public static Interpolator AV() {
        return PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.L).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        RewardLogUtils.aLogInfo("ExcitingVideoNativeFragment onStop()");
    }

    public final void wV() {
        if (this.r != null) {
            if (!this.D) {
                GV(RewardAdVideoNativeEvent.SHOW_OVER);
                this.D = true;
            }
            CV();
            IFragmentCloseListenerInner iFragmentCloseListenerInner = this.v;
            if (iFragmentCloseListenerInner != null) {
                iFragmentCloseListenerInner.closeFragment(false);
            }
        }
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentBack
    public final boolean onBackPressed() {
        boolean z;
        AbstractC21471018td abstractC21471018td;
        VideoAd videoAd = this.r;
        if (videoAd == null) {
            return false;
        }
        if (this.x && ((abstractC21471018td = this.E) == null || abstractC21471018td.LIZIZ() <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.w && !z && !videoAd.isDisableShowAlertDialog()) {
            HV();
            return true;
        }
        wV();
        GV(RewardAdVideoNativeEvent.CLOSE);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        AlertDialog alertDialog;
        super.onDestroy();
        C21458518rc c21458518rc = C21458518rc.LIZ;
        C21471118te handler = this.I;
        Intrinsics.checkNotNullParameter(handler, "handler");
        C21458518rc.LIZJ.remove(handler);
        CV();
        VideoController videoController = this.F;
        if (videoController != null) {
            videoController.release();
        }
        AlertDialog alertDialog2 = this.k;
        if (alertDialog2 != null && alertDialog2.isShowing() && (alertDialog = this.k) != null) {
            alertDialog.dismiss();
        }
        this.k = null;
        this.f8342J = null;
        this.n = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        VideoController videoController;
        super.onResume();
        this.B = false;
        if (isHidden()) {
            return;
        }
        AlertDialog alertDialog = this.k;
        if ((alertDialog == null || !alertDialog.isShowing()) && (videoController = this.F) != null) {
            videoController.resume();
        }
        VideoAd videoAd = this.r;
        if (videoAd != null) {
            vV(videoAd);
        }
        RewardLogUtils.aLogInfo("ExcitingVideoNativeFragment onResume()");
    }

    public final void uV() {
        ImageView imageView;
        if (FlavorUtils.isAweme()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.v79);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        View view = this.n;
        if (!(view instanceof ImageView) || (imageView = (ImageView) view) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.__res_0x7f081cca);
    }

    public final int BV() {
        int iDip2Px;
        int iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 280.0f);
        int realScreenSizeHeight = UIUtils.getRealScreenSizeHeight(getActivity());
        if (realScreenSizeHeight == 0) {
            realScreenSizeHeight = UIUtils.getScreenHeight(getActivity());
        }
        VideoAd videoAd = this.r;
        if (videoAd != null && videoAd.isHorizonVideo()) {
            iDip2Px = _$_findCachedViewById(R.id.v8f).getHeight();
        } else {
            iDip2Px = (int) UIUtils.dip2Px(getActivity(), 211.0f);
        }
        return ((realScreenSizeHeight - iDip2Px) - iDip2Px2) / 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        IDownloadListener iDownloadListener;
        super.onPause();
        if (!this.D) {
            GV(RewardAdVideoNativeEvent.SHOW_OVER);
            this.D = true;
        }
        this.B = true;
        if (isHidden()) {
            return;
        }
        VideoController videoController = this.F;
        if (videoController != null) {
            videoController.pause();
        }
        VideoAd videoAd = this.r;
        if (videoAd != null && Intrinsics.areEqual(videoAd.getType(), "app") && (iDownloadListener = (IDownloadListener) this.c.getValue()) != null) {
            iDownloadListener.unbind(getActivity(), videoAd.getDownloadUrl(), videoAd);
        }
        RewardLogUtils.aLogInfo("ExcitingVideoNativeFragment onPause()");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.18te] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.18tX] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.18u3] */
    public ExcitingVideoNativeFragmentV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(113));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(114));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(112));
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS870S0100000_39(this, 445));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 67));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 66));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 39));
        this.H = 1;
        this.I = new InterfaceC21459818rp() { // from class: X.18te
            @Override // X.InterfaceC21459818rp
            public final void LIZ(AbstractC21459318rk event) {
                AbstractC21471018td abstractC21471018td;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C21460818rz) {
                    AbstractC21471018td abstractC21471018td2 = this.LIZ.E;
                    if (abstractC21471018td2 != null) {
                        abstractC21471018td2.LIZJ();
                        return;
                    }
                    return;
                }
                if (!(event instanceof C21460918s0) || (abstractC21471018td = this.LIZ.E) == null) {
                    return;
                }
                abstractC21471018td.LIZLLL();
            }
        };
        this.f8342J = new VideoStatusListener() { // from class: X.18tX
            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPause() {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onRenderFirstFrame(int i) {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onStartPlay() {
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlay() {
                VideoController videoController;
                AbstractC21471018td abstractC21471018td = this.LIZ.E;
                if (abstractC21471018td != null) {
                    abstractC21471018td.LJFF();
                }
                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = this.LIZ;
                VideoController videoController2 = excitingVideoNativeFragmentV2.F;
                if (videoController2 != null) {
                    videoController2.setMute(excitingVideoNativeFragmentV2.A);
                }
                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV22 = this.LIZ;
                excitingVideoNativeFragmentV22.x = true;
                AlertDialog alertDialog = excitingVideoNativeFragmentV22.k;
                if (((alertDialog != null && alertDialog.isShowing()) || this.LIZ.B) && (videoController = this.LIZ.F) != null) {
                    videoController.pause();
                }
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onComplete() {
                int iDip2Px;
                AbstractC21471018td abstractC21471018td = this.LIZ.E;
                if (abstractC21471018td != null) {
                    abstractC21471018td.LIZ();
                }
                final ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = this.LIZ;
                if (excitingVideoNativeFragmentV2.getActivity() != null) {
                    FragmentActivity activity = excitingVideoNativeFragmentV2.getActivity();
                    if ((activity != null && activity.isFinishing()) || excitingVideoNativeFragmentV2.z) {
                        return;
                    }
                    excitingVideoNativeFragmentV2.z = true;
                    View view_$_findCachedViewById = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131);
                    if (view_$_findCachedViewById != null) {
                        view_$_findCachedViewById.setClickable(false);
                    }
                    View view_$_findCachedViewById2 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8a);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setClickable(false);
                    }
                    if (excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v78) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) excitingVideoNativeFragmentV2.j.getValue(), excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v78));
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 22.0f), (int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 12.0f));
                        layoutParams.bottomMargin = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 16.0f);
                        layoutParams.rightMargin = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 16.0f);
                        layoutParams.addRule(12);
                        layoutParams.addRule(21);
                        ((ViewGroup) excitingVideoNativeFragmentV2.j.getValue()).addView(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v78), layoutParams);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setInterpolator(ExcitingVideoNativeFragmentV2.AV());
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    VideoAd videoAd = excitingVideoNativeFragmentV2.r;
                    if (videoAd != null && videoAd.isHorizonVideo() && 1 != 0) {
                        iDip2Px = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f).getHeight();
                    } else {
                        iDip2Px = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 211.0f);
                    }
                    int screenWidth = UIUtils.getScreenWidth(excitingVideoNativeFragmentV2.getContext());
                    int realScreenSizeHeight = UIUtils.getRealScreenSizeHeight(excitingVideoNativeFragmentV2.getContext());
                    if (realScreenSizeHeight == 0) {
                        realScreenSizeHeight = UIUtils.getScreenHeight(excitingVideoNativeFragmentV2.getContext());
                    }
                    View reward_ad_native_card_root = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131);
                    Intrinsics.checkNotNullExpressionValue(reward_ad_native_card_root, "reward_ad_native_card_root");
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(reward_ad_native_card_root, PropertyValuesHolder.ofInt("left", reward_ad_native_card_root.getLeft(), 0), PropertyValuesHolder.ofInt("top", reward_ad_native_card_root.getTop(), iDip2Px), PropertyValuesHolder.ofInt("right", reward_ad_native_card_root.getRight(), screenWidth), PropertyValuesHolder.ofInt("bottom", reward_ad_native_card_root.getBottom(), realScreenSizeHeight));
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(v…rtyRight, propertyBottom)");
                    objectAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS230S0200000_38(excitingVideoNativeFragmentV2, reward_ad_native_card_root, 0));
                    arrayList.add(objectAnimatorOfPropertyValuesHolder);
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131), "backgroundColor", Integer.MIN_VALUE, -167772161);
                    objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                    arrayList.add(objectAnimatorOfInt);
                    animatorSet2.setDuration(500L);
                    animatorSet2.setInterpolator(ExcitingVideoNativeFragmentV2.AV());
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0hbh
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            View view_$_findCachedViewById3 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131);
                            if (view_$_findCachedViewById3 != null) {
                                view_$_findCachedViewById3.setBackgroundResource(R.drawable.__res_0x7f081cda);
                            }
                            RelativeLayout relativeLayout = (RelativeLayout) excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131);
                            if (relativeLayout != null) {
                                relativeLayout.requestLayout();
                            }
                        }
                    });
                    animatorSet2.playTogether(arrayList);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f), "translationY", 0.0f, -excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f).getTop());
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.setInterpolator(ExcitingVideoNativeFragmentV2.AV());
                    int iDip2Px2 = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 56.0f);
                    float fDip2Px = ((int) UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 68.0f)) / iDip2Px2;
                    float fBV = excitingVideoNativeFragmentV2.BV();
                    float screenWidth2 = ((UIUtils.getScreenWidth(excitingVideoNativeFragmentV2.getActivity()) / 2) - (r1 / 2)) - UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 6.0f);
                    float fDip2Px2 = fBV + UIUtils.dip2Px(excitingVideoNativeFragmentV2.getActivity(), 10.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v79), "translationX", screenWidth2);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v79), "translationY", fDip2Px2);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v79), "scaleX", 1.0f, fDip2Px);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v79), "scaleY", 1.0f, fDip2Px);
                    objectAnimatorOfFloat4.addUpdateListener(new AUListenerS227S0100000_44(excitingVideoNativeFragmentV2, 2));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.setInterpolator(ExcitingVideoNativeFragmentV2.AV());
                    animatorSet3.setDuration(500L);
                    animatorSet3.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8c), "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8a), "alpha", 1.0f, 0.0f);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.setDuration(100L);
                    animatorSet4.setInterpolator(new LinearInterpolator());
                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0hbg
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            ViewGroup.LayoutParams layoutParams2;
                            ViewGroup.LayoutParams layoutParams3;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV22 = excitingVideoNativeFragmentV2;
                            if (excitingVideoNativeFragmentV22.getActivity() != null) {
                                FragmentActivity activity2 = excitingVideoNativeFragmentV22.getActivity();
                                if (activity2 != null && activity2.isFinishing()) {
                                    return;
                                }
                                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV23 = excitingVideoNativeFragmentV2;
                                View view_$_findCachedViewById3 = excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8g);
                                ViewGroup.LayoutParams layoutParams4 = null;
                                if (view_$_findCachedViewById3 != null) {
                                    layoutParams2 = view_$_findCachedViewById3.getLayoutParams();
                                } else {
                                    layoutParams2 = null;
                                }
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams2;
                                layoutParams5.width = -1;
                                layoutParams5.height = -2;
                                layoutParams5.topMargin = excitingVideoNativeFragmentV23.BV() + ((int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 76.0f));
                                layoutParams5.rightMargin = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 48.0f);
                                layoutParams5.leftMargin = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 48.0f);
                                layoutParams5.addRule(3, R.id.h0u);
                                layoutParams5.addRule(17, 0);
                                layoutParams5.addRule(16, 0);
                                layoutParams5.addRule(20, 0);
                                layoutParams5.addRule(10, -1);
                                TextView textView = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8c);
                                if (textView != null) {
                                    textView.setTextSize(1, 24.0f);
                                }
                                TextView textView2 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8c);
                                if (textView2 != null) {
                                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#111111"));
                                }
                                View view_$_findCachedViewById4 = excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8c);
                                if (view_$_findCachedViewById4 != null) {
                                    layoutParams3 = view_$_findCachedViewById4.getLayoutParams();
                                } else {
                                    layoutParams3 = null;
                                }
                                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                ((LinearLayout.LayoutParams) layoutParams3).gravity = 1;
                                TextView textView3 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (textView3 != null) {
                                    textView3.setTextSize(1, 14.0f);
                                }
                                TextView textView4 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (textView4 != null) {
                                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#999999"));
                                }
                                TextView textView5 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (textView5 != null) {
                                    textView5.setMaxLines(2);
                                }
                                View view_$_findCachedViewById5 = excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (view_$_findCachedViewById5 != null) {
                                    view_$_findCachedViewById5.setAlpha(1.0f);
                                }
                                TextView textView6 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (textView6 != null) {
                                    textView6.setGravity(1);
                                }
                                View view_$_findCachedViewById6 = excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8e);
                                if (view_$_findCachedViewById6 != null) {
                                    layoutParams4 = view_$_findCachedViewById6.getLayoutParams();
                                }
                                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams4;
                                layoutParams6.gravity = 1;
                                layoutParams6.topMargin = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 7.0f);
                                TextView textView7 = (TextView) excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8a);
                                if (textView7 != null) {
                                    textView7.setTextSize(1, 16.0f);
                                }
                                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams7.width = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 208.0f);
                                layoutParams7.height = (int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 44.0f);
                                layoutParams7.topMargin = ((int) UIUtils.dip2Px(excitingVideoNativeFragmentV23.getActivity(), 236.0f)) + excitingVideoNativeFragmentV23.BV();
                                layoutParams7.addRule(21, 0);
                                layoutParams7.addRule(10, -1);
                                layoutParams7.addRule(14, -1);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(excitingVideoNativeFragmentV23._$_findCachedViewById(R.id.v8a), layoutParams7);
                                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV24 = excitingVideoNativeFragmentV2;
                                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV24._$_findCachedViewById(R.id.v8c), "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(excitingVideoNativeFragmentV24._$_findCachedViewById(R.id.v8a), "alpha", 0.0f, 1.0f);
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                animatorSet5.setInterpolator(new LinearInterpolator());
                                animatorSet5.setDuration(300L);
                                animatorSet5.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                animatorSet5.setStartDelay(100L);
                                animatorSet5.start();
                            }
                        }
                    });
                    animatorSet4.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                    VideoAd videoAd2 = excitingVideoNativeFragmentV2.r;
                    if (videoAd2 != null && videoAd2.isHorizonVideo()) {
                        animatorSet.playTogether(objectAnimatorOfFloat, animatorSet2, animatorSet3, animatorSet4);
                    } else {
                        animatorSet.playTogether(animatorSet2, animatorSet3, animatorSet4);
                    }
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.18tc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) throws JSONException {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            View view_$_findCachedViewById3 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9131);
                            if (view_$_findCachedViewById3 != null) {
                                view_$_findCachedViewById3.setClickable(true);
                            }
                            View view_$_findCachedViewById4 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8a);
                            if (view_$_findCachedViewById4 != null) {
                                view_$_findCachedViewById4.setClickable(true);
                            }
                            ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV22 = excitingVideoNativeFragmentV2;
                            VideoAd videoAd3 = excitingVideoNativeFragmentV22.r;
                            if (videoAd3 != null) {
                                excitingVideoNativeFragmentV22.vV(videoAd3);
                            }
                            excitingVideoNativeFragmentV2.GV(RewardAdVideoNativeEvent.OTHER_SHOW);
                        }
                    });
                    animatorSet.start();
                }
            }

            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onPlayProgress(int i, int i2) {
                int i3 = i / 1000;
                AbstractC21471018td abstractC21471018td = this.LIZ.E;
                if (abstractC21471018td != null) {
                    abstractC21471018td.LJ(i3);
                }
                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = this.LIZ;
                if (excitingVideoNativeFragmentV2.r != null || i3 > 0) {
                    excitingVideoNativeFragmentV2.getClass();
                }
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.18tY] */
            @Override // com.ss.android.excitingvideo.video.VideoStatusListener
            public final void onError(int i, String str) {
                final ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = this.LIZ;
                excitingVideoNativeFragmentV2.w = true;
                if (excitingVideoNativeFragmentV2.G == null) {
                    excitingVideoNativeFragmentV2.G = new InterfaceC21433918ne() { // from class: X.18tY
                        @Override // X.InterfaceC21433918ne
                        public final int LIZ() {
                            return excitingVideoNativeFragmentV2.H;
                        }

                        @Override // X.InterfaceC21433918ne
                        public final void close() {
                            IFragmentCloseListenerInner iFragmentCloseListenerInner = excitingVideoNativeFragmentV2.v;
                            if (iFragmentCloseListenerInner != null) {
                                iFragmentCloseListenerInner.closeFragment(false);
                            }
                        }

                        @Override // X.InterfaceC21433918ne
                        public final void retry() {
                            BaseVideoView baseVideoView = (BaseVideoView) excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f);
                            if (baseVideoView != null) {
                                baseVideoView.initStateView(1);
                            }
                            ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV22 = excitingVideoNativeFragmentV2;
                            VideoController videoController = excitingVideoNativeFragmentV22.F;
                            if (videoController != null) {
                                VideoPlayModel videoPlayModelFrom = VideoPlayModel.Companion.from(excitingVideoNativeFragmentV22.r);
                                VideoAd videoAd = excitingVideoNativeFragmentV2.r;
                                boolean z = false;
                                if (videoAd != null && videoAd.isHorizonVideo()) {
                                    z = true;
                                }
                                videoController.play(videoPlayModelFrom, true ^ z);
                            }
                        }

                        @Override // X.InterfaceC21433918ne
                        public void onStateChangeEvent(int i2) {
                            if (excitingVideoNativeFragmentV2.getActivity() != null) {
                                ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV22 = excitingVideoNativeFragmentV2;
                                if (excitingVideoNativeFragmentV22.r != null) {
                                    FragmentActivity activity = excitingVideoNativeFragmentV22.getActivity();
                                    Intrinsics.checkNotNull(activity);
                                    VideoAd videoAd = excitingVideoNativeFragmentV2.r;
                                    Intrinsics.checkNotNull(videoAd);
                                    C21436918o8.onStateChangeEvent(activity, i2, videoAd);
                                }
                            }
                        }
                    };
                }
                BaseVideoView baseVideoView = (BaseVideoView) excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f);
                if (baseVideoView != null) {
                    baseVideoView.setRewardStateCallBack(excitingVideoNativeFragmentV2.G);
                }
                View view_$_findCachedViewById = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8f);
                if (view_$_findCachedViewById != null) {
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new ARunnableS380S0100000_44(excitingVideoNativeFragmentV2, 30));
                }
            }
        };
        this.K = new IDownloadStatus() { // from class: X.18u3
            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloadStart() {
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112784));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onIdle() {
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112784));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFail(AdDownloadInfo downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112c5a));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.IDLE);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onFinish(AdDownloadInfo downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112783));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onInstalled(AdDownloadInfo downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112785));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.FINISH);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onDownloading(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(currBytes);
                    sb.append('%');
                    textView.setText(StringBuilderCache.release(sb));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.DOWNLOADING);
                }
                DownloadProgressView downloadProgressView2 = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView2 != null) {
                    downloadProgressView2.setProgressInt(currBytes);
                }
            }

            @Override // com.ss.android.excitingvideo.IDownloadStatus
            public final void onPause(AdDownloadInfo adDownloadInfo) {
                int currBytes;
                if (adDownloadInfo != null && adDownloadInfo.getTotalBytes() != 0) {
                    currBytes = (int) ((adDownloadInfo.getCurrBytes() * 100) / adDownloadInfo.getTotalBytes());
                } else {
                    currBytes = 0;
                }
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (textView != null) {
                    textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112781));
                }
                DownloadProgressView downloadProgressView = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView != null) {
                    downloadProgressView.setStatus(DownloadProgressView.Status.PAUSE);
                }
                DownloadProgressView downloadProgressView2 = (DownloadProgressView) this.LIZ._$_findCachedViewById(R.id.v8a);
                if (downloadProgressView2 != null) {
                    downloadProgressView2.setProgressInt(currBytes);
                }
            }
        };
    }

    public final void CV() throws JSONException {
        int inspireTime;
        int showTimesWithoutChangeAd;
        VideoAd videoAd = this.r;
        if (videoAd == null || this.C) {
            return;
        }
        int i = 1;
        this.C = true;
        AbstractC21471018td abstractC21471018td = this.E;
        if (abstractC21471018td != null) {
            inspireTime = abstractC21471018td.c;
        } else {
            inspireTime = videoAd.getInspireTime();
        }
        VideoAd videoAd2 = this.r;
        if (videoAd2 != null) {
            RewardLogUtils.LogInfo logInfo = new RewardLogUtils.LogInfo("ExcitingVideoNativeFragment executeOnComplete()", null);
            logInfo.appendParam("playTime", Integer.valueOf(inspireTime));
            logInfo.appendParam("effectTime", Integer.valueOf(videoAd2.getInspireTime()));
            logInfo.appendParam("duration", Integer.valueOf(videoAd2.getDuration()));
            logInfo.toString();
            if (!this.y) {
                if (inspireTime >= videoAd2.getInspireTime()) {
                    GV(RewardAdVideoNativeEvent.RECEIVE_AWARD);
                    VideoAd videoAd3 = this.r;
                    int inspireTime2 = videoAd2.getInspireTime();
                    VideoCacheModel videoCacheModel = this.s;
                    if (videoCacheModel != null) {
                        showTimesWithoutChangeAd = videoCacheModel.getShowTimesWithoutChangeAd();
                    } else {
                        showTimesWithoutChangeAd = 1;
                    }
                    ExcitingSdkMonitorUtils.monitorReceiveAward(videoAd3, inspireTime, inspireTime2, showTimesWithoutChangeAd, null);
                }
                ExcitingVideoListener excitingVideoListener = this.f8344t;
                if (excitingVideoListener != null) {
                    excitingVideoListener.onComplete(inspireTime, videoAd2.getInspireTime(), videoAd2.getDuration());
                }
                IRewardCompleteListener iRewardCompleteListener = this.u;
                if (iRewardCompleteListener != null) {
                    VideoCacheModel videoCacheModel2 = this.s;
                    if (videoCacheModel2 != null && videoCacheModel2.getShowTimesWithoutChangeAd() > 1) {
                        if (inspireTime >= videoAd2.getInspireTime()) {
                            i = 4;
                        } else {
                            i = 3;
                        }
                    } else if (inspireTime >= videoAd2.getInspireTime()) {
                        i = 2;
                    }
                    IRewardCompleteListener.RewardCompleteParams rewardCompleteParams = new IRewardCompleteListener.RewardCompleteParams(inspireTime, videoAd2.getInspireTime());
                    rewardCompleteParams.LIZJ = C21433018nV.LIZ(this.s, null);
                    iRewardCompleteListener.onRewardComplete(i, rewardCompleteParams);
                    iRewardCompleteListener.onClose();
                }
            }
        }
        InnerVideoAd.inst().removeAdCache(videoAd.getAdFrom(), this.p);
    }

    public final void HV() {
        DialogInfo dialogInfoBuild;
        String str;
        VideoAd videoAd = this.r;
        if (videoAd != null) {
            VideoController videoController = this.F;
            if (videoController != null) {
                videoController.pause();
            }
            AbstractC21471018td abstractC21471018td = this.E;
            if (abstractC21471018td != null) {
                abstractC21471018td.LIZJ();
            }
            try {
                AbstractC21471018td abstractC21471018td2 = this.E;
                if (abstractC21471018td2 != null) {
                    IDialogInfoListener iDialogInfoListener = (IDialogInfoListener) this.e.getValue();
                    String title = null;
                    if (iDialogInfoListener != null && (dialogInfoBuild = iDialogInfoListener.getCustomDialogInfo(abstractC21471018td2.LIZIZ(), videoAd.getQuitText())) != null) {
                        str = "dialogInfoListener?.getC…logInfo.Builder().build()";
                    } else {
                        dialogInfoBuild = new DialogInfo.Builder().build();
                        str = "Builder().build()";
                    }
                    Intrinsics.checkNotNullExpressionValue(dialogInfoBuild, str);
                    VideoCacheModel videoCacheModel = this.s;
                    if (videoCacheModel != null) {
                        videoCacheModel.getCurrentRewardInfoListener();
                    }
                    if (TextUtils.isEmpty(null)) {
                        title = dialogInfoBuild.getTitle();
                    }
                    xV(dialogInfoBuild.getUrl(), dialogInfoBuild.getBitmap(), title, dialogInfoBuild.getContinueText(), dialogInfoBuild.getCloseText());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.exc.sd.ExcitingVideoNativeFragmentV2", "showAlertDialog", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showAlertDialog e:");
                sb.append(th);
                RewardLogUtils.debug(StringBuilderCache.release(sb));
            }
        }
    }

    public final void vV(VideoAd videoAd) throws JSONException {
        if (Intrinsics.areEqual(videoAd.getType(), "app")) {
            zV(videoAd);
            IDownloadListener iDownloadListener = (IDownloadListener) this.c.getValue();
            if (iDownloadListener != null) {
                iDownloadListener.bind(getActivity(), videoAd.getId(), videoAd.getDownloadUrl(), this.K, videoAd);
            }
        }
    }

    public final void zV(VideoAd videoAd) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.z) {
                jSONObject.put("style_type", "background");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.ExcitingVideoNativeFragmentV2", "generateExtraDataModel", "org/json/JSONException", ProfileManager.VERSION);
            RewardLogUtils.debug("generateDownloadEventModel JSONException e: " + e);
        }
        C21466218sr c21466218sr = new C21466218sr();
        c21466218sr.LIZ = jSONObject;
        videoAd.setAdExtraDataModel(new C21465818sn(c21466218sr));
    }

    public final void EV(VideoAd videoAd) {
        zV(videoAd);
        IVideoCreativeListener iVideoCreativeListener = (IVideoCreativeListener) this.d.getValue();
        if (iVideoCreativeListener != null) {
            iVideoCreativeListener.openCreative(getActivity(), videoAd, null);
        }
        if (videoAd.isAction()) {
            GV(RewardAdVideoNativeEvent.CLICK_ACTION);
            RewardAdVideoNativeEvent rewardAdVideoNativeEvent = RewardAdVideoNativeEvent.CLICK_CALL_ACTION;
            GV(rewardAdVideoNativeEvent);
            ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd, "bdar_click", rewardAdVideoNativeEvent.getRefer());
            return;
        }
        if (!videoAd.isForm()) {
            return;
        }
        RewardAdVideoNativeEvent rewardAdVideoNativeEvent2 = RewardAdVideoNativeEvent.CLICK_FORM;
        GV(rewardAdVideoNativeEvent2);
        ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd, "bdar_click", rewardAdVideoNativeEvent2.getRefer());
    }

    public final void GV(RewardAdVideoNativeEvent rewardAdVideoNativeEvent) {
        Pair<Integer, String> rewardInfo;
        String rewardInfo2;
        VideoAd videoAd = this.r;
        if (videoAd != null) {
            AdLog.Log log = AdLog.get(videoAd);
            log.tag(rewardAdVideoNativeEvent.getTag());
            log.label(rewardAdVideoNativeEvent.getLabel());
            VideoAd videoAd2 = this.r;
            Intrinsics.checkNotNull(videoAd2);
            log.creativeId(videoAd2.getId());
            VideoAd videoAd3 = this.r;
            Intrinsics.checkNotNull(videoAd3);
            log.logExtra(videoAd3.getLogExtra());
            log.refer(rewardAdVideoNativeEvent.getRefer());
            if (this.z) {
                log.adExtraData("style_type", "background");
            }
            if (rewardAdVideoNativeEvent == RewardAdVideoNativeEvent.RECEIVE_AWARD) {
                ExcitingAdParamsModel excitingAdParamsModel = this.q;
                if (excitingAdParamsModel != null && (rewardInfo2 = excitingAdParamsModel.getRewardInfo()) != null) {
                    rewardInfo = ExtensionsKt.getRewardInfo(rewardInfo2);
                } else {
                    rewardInfo = null;
                }
                ExtensionsKt.appendRewardInfo(log, rewardInfo);
            }
            log.sendV1(null, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        IRewardCompleteListener rewardCompleteListener;
        super.onCreate(bundle);
        if (this.s == null) {
            this.s = InnerVideoAd.inst().getVideoCacheModel(this.o, this.p);
        }
        VideoCacheModel videoCacheModel = this.s;
        if (videoCacheModel != null) {
            this.r = videoCacheModel.getVideoAd();
            this.f8344t = videoCacheModel.getVideoListener();
            this.u = videoCacheModel.getRewardCompleteListener();
        }
        VideoAd videoAd = this.r;
        if (videoAd == null) {
            RewardLogUtils.aLogInfo("ExcitingVideoNativeFragment mVideoAd == null");
            ExcitingSdkMonitorUtils.monitorInvaildAdModel(this.o, this.p, "3");
            IFragmentCloseListenerInner iFragmentCloseListenerInner = this.v;
            if (iFragmentCloseListenerInner != null) {
                iFragmentCloseListenerInner.closeFragment(false);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(videoAd.getVideoId())) {
            RewardLogUtils.aLogInfo("ExcitingVideoNativeFragment na不支持直投落地页不下发video_id的播放，直接发奖励");
            ExcitingSdkMonitorUtils.monitorLogInfo(this.r, 13, "enter na", null, 1);
            this.y = true;
            IFragmentCloseListenerInner iFragmentCloseListenerInner2 = this.v;
            if (iFragmentCloseListenerInner2 != null) {
                iFragmentCloseListenerInner2.closeFragment(true);
                return;
            }
            return;
        }
        VideoAd videoAd2 = this.r;
        if (videoAd2 != null) {
            videoAd2.setDownloadMode(4);
            try {
                JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(videoAd2.getAdJsonObject(), "dynamic_ad"), "data").put("download_mode", 4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.ExcitingVideoNativeFragmentV2", "oc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        VideoCacheModel videoCacheModel2 = this.s;
        if (videoCacheModel2 != null && (rewardCompleteListener = videoCacheModel2.getRewardCompleteListener()) != null) {
            rewardCompleteListener.onShow(videoCacheModel2.getShowTimes(), videoCacheModel2.getShowTimesWithoutChangeAd());
        }
    }

    public final void FV(VideoAd videoAd, RewardAdVideoNativeEvent rewardAdVideoNativeEvent) {
        RouterUtils.open(getContext(), videoAd, 1);
        GV(rewardAdVideoNativeEvent);
        ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd, "bdar_click", rewardAdVideoNativeEvent.getRefer());
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [X.18ta] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException, Resources.NotFoundException {
        View view2;
        AbstractC21471018td c21470818tb;
        String buttonText;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VideoController videoController = new VideoController((BaseVideoView) _$_findCachedViewById(R.id.v8f), this.r, "reward", 1);
        this.F = videoController;
        videoController.setVideoPlayerEvent(new C21466018sp(this.r, false));
        VideoController videoController2 = this.F;
        if (videoController2 != null) {
            videoController2.setVideoStatusListener(this.f8342J);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.v8b);
        if (view_$_findCachedViewById != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new ARunnableS44S1200000_44(this, view_$_findCachedViewById, "SAFE_AREA_TOP", 0));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.v7_);
        if (view_$_findCachedViewById2 != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById2, new ARunnableS44S1200000_44(this, view_$_findCachedViewById2, "SAFE_AREA_TOP", 0));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.v7__res_0x7f0a9131);
        if (view_$_findCachedViewById3 != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById3, new ARunnableS44S1200000_44(this, view_$_findCachedViewById3, "SAFE_AREA_BOTTOM", 0));
        }
        BaseVideoView baseVideoView = (BaseVideoView) _$_findCachedViewById(R.id.v8f);
        if (baseVideoView != null) {
            baseVideoView.addRewardStateView();
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.v7__res_0x7f0a9131);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setElevation(UIUtils.dip2Px(getActivity(), 3.0f));
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.v78);
        if (view_$_findCachedViewById5 != null) {
            view_$_findCachedViewById5.setElevation(UIUtils.dip2Px(getActivity(), 4.0f));
        }
        UIUtils.expandViewTouchDelegate(_$_findCachedViewById(R.id.v8b), (int) UIUtils.dip2Px(getActivity(), 10.0f));
        IAdImageView iAdImageView = (IAdImageView) this.g.getValue();
        if (iAdImageView != null) {
            view2 = iAdImageView.getView();
        } else {
            view2 = null;
        }
        this.n = view2;
        IAdImageView iAdImageView2 = (IAdImageView) this.g.getValue();
        if (iAdImageView2 != null) {
            iAdImageView2.setCornersRadius(UIUtils.dip2Px(getContext(), 8.0f));
        }
        View view3 = this.n;
        if (view3 != null) {
            Intrinsics.checkNotNull(view3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new LinearLayout.LayoutParams(-1, -1));
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.v79);
            if (viewGroup != null) {
                viewGroup.addView(this.n);
            }
        } else {
            uV();
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.v7__res_0x7f0a9131);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, new ACListenerS81S0100000_44(this, 10));
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.v8c);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, new ACListenerS81S0100000_44(this, 12));
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.v8e);
        if (view_$_findCachedViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, new ACListenerS81S0100000_44(this, 13));
        }
        View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.v79);
        if (view_$_findCachedViewById9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById9, new ACListenerS81S0100000_44(this, 14));
        }
        View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.v7_);
        if (view_$_findCachedViewById10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById10, new ACListenerS81S0100000_44(this, 15));
        }
        View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.v8b);
        if (view_$_findCachedViewById11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById11, new ACListenerS81S0100000_44(this, 16));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.v8a), new ACListenerS81S0100000_44(this, 17));
        VideoAd videoAd = this.r;
        if (videoAd != null) {
            final ?? r11 = new InterfaceC21471318tg() { // from class: X.18ta
                @Override // X.InterfaceC21471318tg
                public final void onStart() {
                    ImageView imageView = (ImageView) this.LIZ._$_findCachedViewById(R.id.v8b);
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                }

                @Override // X.InterfaceC21471318tg
                public final void onFinish() {
                    View view_$_findCachedViewById12 = this.LIZ._$_findCachedViewById(R.id.v8d);
                    if (view_$_findCachedViewById12 != null) {
                        view_$_findCachedViewById12.setVisibility(8);
                    }
                    View view_$_findCachedViewById13 = this.LIZ._$_findCachedViewById(R.id.v7__res_0x7f0a9133);
                    if (view_$_findCachedViewById13 != null) {
                        view_$_findCachedViewById13.setVisibility(8);
                    }
                    TextView textView3 = (TextView) this.LIZ._$_findCachedViewById(R.id.v7__res_0x7f0a9134);
                    if (textView3 != null) {
                        textView3.setText(this.LIZ.getResources().getString(R.string.__res_0x7f112c58));
                    }
                }

                @Override // X.InterfaceC21471318tg
                public final void LIZ() {
                    ExcitingVideoNativeFragmentV2 excitingVideoNativeFragmentV2 = this.LIZ;
                    AbstractC21471018td abstractC21471018td = excitingVideoNativeFragmentV2.E;
                    if (abstractC21471018td != null) {
                        if (abstractC21471018td.LIZIZ() > 0) {
                            TextView textView3 = (TextView) excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8d);
                            if (textView3 != null) {
                                textView3.setText(excitingVideoNativeFragmentV2.getResources().getString(R.string.__res_0x7f112c59, Integer.valueOf(abstractC21471018td.LIZIZ())));
                                return;
                            }
                            return;
                        }
                        View view_$_findCachedViewById12 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v7__res_0x7f0a9133);
                        if (view_$_findCachedViewById12 != null) {
                            view_$_findCachedViewById12.setVisibility(8);
                        }
                        View view_$_findCachedViewById13 = excitingVideoNativeFragmentV2._$_findCachedViewById(R.id.v8d);
                        if (view_$_findCachedViewById13 == null) {
                            return;
                        }
                        view_$_findCachedViewById13.setVisibility(8);
                    }
                }
            };
            SdkAbTestParams sdkAbTestParams = videoAd.getSdkAbTestParams();
            if (sdkAbTestParams != null && sdkAbTestParams.LJIJJ()) {
                c21470818tb = new C21470818tb(videoAd.getInspireTime(), r11);
            } else {
                videoAd.ensureInspireTimeUnderVideoDuration();
                final int inspireTime = videoAd.getInspireTime();
                c21470818tb = new AbstractC21471018td(inspireTime, r11) { // from class: X.18tf
                    @Override // X.AbstractC21471018td
                    public final void LJFF() {
                        InterfaceC21471318tg interfaceC21471318tg = this.b;
                        if (interfaceC21471318tg != null) {
                            interfaceC21471318tg.onStart();
                        }
                    }

                    @Override // X.AbstractC21471018td
                    public final void LIZ() {
                        this.c = this.a;
                        InterfaceC21471318tg interfaceC21471318tg = this.b;
                        if (interfaceC21471318tg != null) {
                            interfaceC21471318tg.onFinish();
                        }
                    }

                    @Override // X.AbstractC21471018td
                    public final void LJ(int i) {
                        this.c = i;
                        InterfaceC21471318tg interfaceC21471318tg = this.b;
                        if (interfaceC21471318tg != null) {
                            interfaceC21471318tg.LIZ();
                        }
                    }
                };
            }
            this.E = c21470818tb;
            C21472018tn.LIZIZ(videoAd);
            BaseVideoView baseVideoView2 = (BaseVideoView) _$_findCachedViewById(R.id.v8f);
            if (baseVideoView2 != null) {
                baseVideoView2.setSize(videoAd.getWidth(), videoAd.getHeight());
            }
            MonitorParams monitorParams = videoAd.getMonitorParams();
            if (monitorParams != null) {
                monitorParams.setNaRenderSuccessCurTime(System.currentTimeMillis());
            }
            VideoController videoController3 = this.F;
            if (videoController3 != null) {
                videoController3.play(VideoPlayModel.Companion.from(videoAd), !videoAd.isHorizonVideo());
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.v8c);
            if (textView3 != null) {
                textView3.setText(videoAd.getSource());
            }
            if (TextUtils.isEmpty(videoAd.getTitle())) {
                View view_$_findCachedViewById12 = _$_findCachedViewById(R.id.v8e);
                if (view_$_findCachedViewById12 != null) {
                    view_$_findCachedViewById12.setVisibility(8);
                }
            } else {
                TextView textView4 = (TextView) _$_findCachedViewById(R.id.v8e);
                if (textView4 != null) {
                    textView4.setText(videoAd.getTitle());
                }
            }
            if (!TextUtils.isEmpty(videoAd.getLabel()) && (textView2 = (TextView) _$_findCachedViewById(R.id.v78)) != null) {
                textView2.setText(videoAd.getLabel());
            }
            AbstractC21471018td abstractC21471018td = this.E;
            if (abstractC21471018td != null && (textView = (TextView) _$_findCachedViewById(R.id.v8d)) != null) {
                textView.setText(getResources().getString(R.string.__res_0x7f112c59, Integer.valueOf(abstractC21471018td.LIZIZ())));
            }
            this.A = videoAd.isMute();
            if (Intrinsics.areEqual("app", videoAd.getType())) {
                TextView textView5 = (TextView) _$_findCachedViewById(R.id.v8a);
                if (textView5 != null) {
                    if (ToolUtils.isInstalledApp(getActivity(), videoAd.getPackageName())) {
                        buttonText = getResources().getString(R.string.__res_0x7f112785);
                    } else {
                        IDownloadListener iDownloadListener = (IDownloadListener) this.c.getValue();
                        if (iDownloadListener != null && iDownloadListener.isDownloaded(getActivity(), videoAd.getDownloadUrl())) {
                            buttonText = getResources().getString(R.string.__res_0x7f112783);
                        } else {
                            buttonText = videoAd.getButtonText();
                        }
                    }
                    textView5.setText(buttonText);
                }
            } else {
                TextView textView6 = (TextView) _$_findCachedViewById(R.id.v8a);
                if (textView6 != null) {
                    textView6.setText(videoAd.getButtonText());
                }
            }
            if (TextUtils.isEmpty(videoAd.getAvatarUrl())) {
                uV();
            } else {
                IAdImageView iAdImageView3 = (IAdImageView) this.g.getValue();
                if (iAdImageView3 != null) {
                    iAdImageView3.display(new AdImageParams(videoAd.getAvatarUrl(), (int) UIUtils.dip2Px(getActivity(), 56.0f), (int) UIUtils.dip2Px(getActivity(), 56.0f)), new IAdImageDisplayListener() { // from class: X.18lL
                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onSuccess(AdImageInfo imageInfo) {
                            Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                        }

                        @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                        public final void onFailed(String str, Throwable th) {
                            this.LIZ.uV();
                        }
                    });
                }
            }
            List<String> trackUrl = videoAd.getTrackUrl();
            Intrinsics.checkNotNullExpressionValue(trackUrl, "trackUrl");
            if (!trackUrl.isEmpty()) {
                TrackerManager.sendShow(videoAd, videoAd.getTrackUrl());
            }
            GV(RewardAdVideoNativeEvent.SHOW);
            GV(RewardAdVideoNativeEvent.OTHER_SHOW);
            ExcitingSdkMonitorUtils.monitorUserIndicator(videoAd, "bdar_show_event", null);
        }
        C21458518rc c21458518rc = C21458518rc.LIZ;
        C21458518rc.LIZ(this.I);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1254780ieH.LIZIZ(this, super.onCreateView(inflater, viewGroup, bundle));
        return (View) this.j.getValue();
    }

    public final void xV(String str, Bitmap bitmap, String str2, String str3, String str4) throws Resources.NotFoundException {
        WindowManager.LayoutParams attributes;
        Window window;
        Window window2;
        Window window3;
        View imageView;
        ImageView imageView2;
        ImageView imageView3;
        String quitText;
        AlertDialog alertDialog;
        String string = str2;
        Bitmap bitmapDecodeResource = bitmap;
        String str5 = str4;
        String str6 = str3;
        String quitText2 = null;
        if (this.k != null && this.l != null) {
            TextView textView = this.f8343m;
            if (textView != null) {
                if (TextUtils.isEmpty(string)) {
                    VideoAd videoAd = this.r;
                    if (videoAd != null) {
                        quitText2 = videoAd.getQuitText();
                    }
                    if (!TextUtils.isEmpty(quitText2)) {
                        VideoAd videoAd2 = this.r;
                        Intrinsics.checkNotNull(videoAd2);
                        string = videoAd2.getQuitText();
                    } else {
                        string = getResources().getString(R.string.__res_0x7f1176ae);
                    }
                }
                textView.setText(string);
            }
        } else {
            RelativeLayout relativeLayout = new RelativeLayout(getActivity());
            this.l = relativeLayout;
            relativeLayout.setBackgroundColor(-1);
            int iDip2Px = (int) UIUtils.dip2Px(getActivity(), 270.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2Px, -2);
            RelativeLayout relativeLayout2 = this.l;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
            }
            RelativeLayout relativeLayout3 = this.l;
            if (relativeLayout3 != null) {
                TextView textView2 = new TextView(getActivity());
                this.f8343m = textView2;
                textView2.setId(R.id.h1b);
                SceneContextHookUtil.setViewInvokePoint(textView2, "com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2.buildAndBindTitle()");
                TextView textView3 = this.f8343m;
                if (textView3 != null) {
                    if (TextUtils.isEmpty(string)) {
                        VideoAd videoAd3 = this.r;
                        if (videoAd3 != null) {
                            quitText = videoAd3.getQuitText();
                        } else {
                            quitText = null;
                        }
                        if (!TextUtils.isEmpty(quitText)) {
                            VideoAd videoAd4 = this.r;
                            Intrinsics.checkNotNull(videoAd4);
                            string = videoAd4.getQuitText();
                        } else {
                            string = relativeLayout3.getResources().getString(R.string.__res_0x7f1176ae);
                        }
                    }
                    textView3.setText(string);
                }
                TextView textView4 = this.f8343m;
                if (textView4 != null) {
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#222222"));
                }
                TextView textView5 = this.f8343m;
                if (textView5 != null) {
                    textView5.setTextSize(1, 18.0f);
                }
                TextView textView6 = this.f8343m;
                if (textView6 != null) {
                    textView6.setEllipsize(TextUtils.TruncateAt.END);
                }
                TextView textView7 = this.f8343m;
                if (textView7 != null) {
                    textView7.setMaxLines(2);
                }
                TextView textView8 = this.f8343m;
                if (textView8 != null) {
                    textView8.setGravity(1);
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = (int) UIUtils.dip2Px(getActivity(), 20.0f);
                layoutParams2.rightMargin = (int) UIUtils.dip2Px(getActivity(), 20.0f);
                layoutParams2.topMargin = (int) UIUtils.dip2Px(getActivity(), 32.0f);
                layoutParams2.addRule(14);
                TextView textView9 = this.f8343m;
                if (textView9 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView9, layoutParams2);
                }
                relativeLayout3.addView(this.f8343m);
            }
            RelativeLayout relativeLayout4 = this.l;
            if (relativeLayout4 != null) {
                if (this.h.getValue() != null) {
                    IAdImageView iAdImageView = (IAdImageView) this.h.getValue();
                    if (iAdImageView != null) {
                        iAdImageView.setCornersRadius(0.0f);
                    }
                    IAdImageView iAdImageView2 = (IAdImageView) this.h.getValue();
                    if (iAdImageView2 != null && (imageView = iAdImageView2.getView()) != null) {
                    }
                } else {
                    imageView = new ImageView(getActivity());
                }
                boolean z = imageView instanceof ImageView;
                if (z && (imageView3 = (ImageView) imageView) != null) {
                    imageView3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                }
                imageView.setId(R.id.h0__res_0x7f0a378f);
                SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2.buildAndBindImage()");
                int iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 208.0f);
                int iDip2Px3 = (int) UIUtils.dip2Px(getActivity(), 90.0f);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iDip2Px2, iDip2Px3);
                layoutParams3.addRule(14);
                layoutParams3.topMargin = (int) UIUtils.dip2Px(getActivity(), 14.0f);
                layoutParams3.addRule(3, R.id.h1b);
                layoutParams3.addRule(14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
                if (!TextUtils.isEmpty(str) && this.h.getValue() != null) {
                    IAdImageView iAdImageView3 = (IAdImageView) this.h.getValue();
                    if (iAdImageView3 != null) {
                        iAdImageView3.display(new AdImageParams(str, iDip2Px2, iDip2Px3), null);
                    }
                } else {
                    if (bitmapDecodeResource == null) {
                        bitmapDecodeResource = BitmapFactory.decodeResource(imageView.getResources(), R.drawable.__res_0x7f081ccc);
                    }
                    if (z && (imageView2 = (ImageView) imageView) != null) {
                        imageView2.setImageBitmap(bitmapDecodeResource);
                    }
                }
                relativeLayout4.addView(imageView);
            }
            RelativeLayout relativeLayout5 = this.l;
            if (relativeLayout5 != null) {
                LinearLayout linearLayout = new LinearLayout(getActivity());
                linearLayout.setId(R.id.h0_);
                SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2.buildAndBindCloseText()");
                linearLayout.setGravity(17);
                linearLayout.setBackgroundDrawable(relativeLayout5.getResources().getDrawable(R.drawable.__res_0x7f081cdd));
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams4.width = (int) UIUtils.dip2Px(getActivity(), 206.0f);
                layoutParams4.height = (int) UIUtils.dip2Px(getActivity(), 44.0f);
                layoutParams4.topMargin = (int) UIUtils.dip2Px(getActivity(), 24.0f);
                layoutParams4.addRule(14);
                layoutParams4.addRule(3, R.id.h0__res_0x7f0a378f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams4);
                TextView textView10 = new TextView(getActivity());
                if (TextUtils.isEmpty(str6)) {
                    str6 = "继续观看";
                }
                textView10.setText(str6);
                textView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                textView10.setTextSize(1, 16.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS81S0100000_44(this, 11));
                linearLayout.addView(textView10);
                relativeLayout5.addView(linearLayout);
            }
            RelativeLayout relativeLayout6 = this.l;
            if (relativeLayout6 != null) {
                LinearLayout linearLayout2 = new LinearLayout(getActivity());
                linearLayout2.setId(R.id.h08);
                SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2.buildAndBindCloseText()");
                linearLayout2.setGravity(17);
                linearLayout2.setBackgroundDrawable(relativeLayout6.getResources().getDrawable(R.drawable.__res_0x7f081ccb));
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams5.width = (int) UIUtils.dip2Px(getActivity(), 206.0f);
                layoutParams5.height = (int) UIUtils.dip2Px(getActivity(), 40.0f);
                layoutParams5.addRule(14);
                layoutParams5.addRule(3, R.id.h0_);
                layoutParams5.topMargin = (int) UIUtils.dip2Px(getActivity(), 12.0f);
                layoutParams5.bottomMargin = (int) UIUtils.dip2Px(getActivity(), 24.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams5);
                TextView textView11 = new TextView(getActivity());
                if (TextUtils.isEmpty(str5)) {
                    str5 = "关闭广告";
                }
                textView11.setText(str5);
                textView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F04142"));
                textView11.setTextSize(1, 14.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS81S0100000_44(this, 18));
                linearLayout2.addView(textView11);
                relativeLayout6.addView(linearLayout2);
            }
            AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity(), R.style.__res_0x7f120776).create();
            this.k = alertDialogCreate;
            if (alertDialogCreate != null && (window3 = alertDialogCreate.getWindow()) != null) {
                attributes = window3.getAttributes();
                if (attributes != null) {
                    attributes.width = iDip2Px;
                    attributes.height = -2;
                }
            } else {
                attributes = null;
            }
            AlertDialog alertDialog2 = this.k;
            if (alertDialog2 != null && (window2 = alertDialog2.getWindow()) != null) {
                window2.setAttributes(attributes);
            }
            AlertDialog alertDialog3 = this.k;
            if (alertDialog3 != null && (window = alertDialog3.getWindow()) != null) {
                window.setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f081cd9));
            }
            AlertDialog alertDialog4 = this.k;
            if (alertDialog4 != null) {
                alertDialog4.setCancelable(false);
            }
        }
        AlertDialog alertDialog5 = this.k;
        if (alertDialog5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog5);
        }
        RelativeLayout relativeLayout7 = this.l;
        if (relativeLayout7 != null && (alertDialog = this.k) != null) {
            Intrinsics.checkNotNull(relativeLayout7);
            alertDialog.setContentView(relativeLayout7);
        }
    }
}
