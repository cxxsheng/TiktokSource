package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import X.AbstractActivityC1297010jkO;
import X.C0M1H;
import X.C0M1J;
import X.C0M5H;
import X.C0M5I;
import X.C0M5T;
import X.C0M5U;
import X.C0M7T;
import X.C0M7U;
import X.C0M7W;
import X.C0MXY;
import X.C0MXZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C1743530vMa;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C459910Hty;
import X.C553460LgT;
import X.C558860LpB;
import X.C559630LqQ;
import X.C560550Lru;
import X.C566920M5f;
import X.C567100M5x;
import X.C567130M6a;
import X.C567150M6c;
import X.C567350M6w;
import X.C683590Qks;
import X.InterfaceC559030LpS;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import Y.AObjectS151S0100000_13;
import Y.AObjectS70S0200000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.common.utils.UExKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.compat.TabLayoutMediatorStub;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSerializeOptSetting;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSupportScrollMultiChooseSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MixMediaChooseFragment2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class MediaChooseActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int f = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final MediaChooseOptProxy b = new MediaChooseOptProxy(this, this, C567350M6w.LIZIZ());
    public C1743530vMa c;
    public Disposable d;
    public boolean e;

    public final class MediaChooseOptProxy implements C0M1J {
        public final FragmentActivity a;
        public MediaChooseViewModel2 b;
        public C0M5T c;
        public MediaChooseViewModel2 d;
        public View e;
        public C567100M5x f;
        public MixMediaChooseFragment2 g;
        public final Lazy h;
        public TextView i;
        public ImageView j;
        public boolean k;
        public Uri l;

        /* renamed from: m, reason: collision with root package name */
        public PopupToast f10531m;
        public final Lazy n;
        public ViewPager2 o;
        public View p;
        public final C0M5H q;
        public long r;
        public final /* synthetic */ MediaChooseActivity s;

        public final Pair<List<Mode>, List<MixMediaChooseFragment2>> LIZJ() {
            return (Pair) this.h.getValue();
        }

        public final MediaChooseViewModel2 LJ() {
            MediaChooseViewModel2 mediaChooseViewModel2 = this.d;
            if (mediaChooseViewModel2 != null) {
                return mediaChooseViewModel2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            return null;
        }

        public final boolean LJII() {
            return ((Boolean) this.n.getValue()).booleanValue();
        }

        public final int LIZLLL() {
            int height = this.s._$_findCachedViewById(R.id.ji2).getHeight();
            if (this.s._$_findCachedViewById(R.id.pne).getVisibility() == 0) {
                return height + this.s._$_findCachedViewById(R.id.pne).getHeight();
            }
            return height;
        }

        public final void LJFF() {
            if (SystemClock.uptimeMillis() - this.r < 500) {
                ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0M5V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJFF();
                    }
                });
                return;
            }
            PopupToast popupToast = this.f10531m;
            if (popupToast != null) {
                popupToast.hidePopupToast();
            }
            this.f10531m = null;
        }

        public final void LJIIJ() {
            C566920M5f.LIZ("mediaFragment?.setMediaList() start");
            if (!LJII()) {
                Iterator<T> it = LIZJ().getSecond().iterator();
                while (it.hasNext()) {
                    ((MixMediaChooseFragment2) it.next()).wV();
                }
            } else {
                MixMediaChooseFragment2 mixMediaChooseFragment2 = this.g;
                if (mixMediaChooseFragment2 != null) {
                    mixMediaChooseFragment2.wV();
                }
            }
        }

        public final void LIZ() {
            if (!LJ().sl1()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zLIZIZ = C683590Qks.LIZIZ(this.s);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPartPermission partialMediaAccess ");
            sb.append(zLIZIZ);
            sb.append("  cost ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            if (!zLIZIZ) {
                View view = this.e;
                if (view != null) {
                    C1707880uR5.LIZLLL(view);
                    return;
                }
                return;
            }
            if (this.e == null) {
                this.e = this.s._$_findCachedViewById(R.id.y_h_res_0x7f0aa4da);
            }
            View view2 = this.e;
            if (view2 != null) {
                C1707880uR5.LJFF(view2);
            }
            View view3 = this.e;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS26S0200000_13(this, this.s, 43));
            }
        }

        public final void LJIIIIZZ() {
            Cursor value;
            if (ImAlbumRefactorExp.LIZ() || ((value = LJ().g.getValue()) != null && value.getCount() > 0)) {
                if (this.f == null) {
                    this.f = new C567100M5x(this.s, LJ(), LIZLLL());
                }
                C567100M5x c567100M5x = this.f;
                if (c567100M5x != null && c567100M5x.isShowing()) {
                    C567100M5x c567100M5x2 = this.f;
                    if (c567100M5x2 != null) {
                        C567100M5x.LIZIZ(c567100M5x2);
                    }
                    LIZIZ(false);
                    return;
                }
                C567100M5x c567100M5x3 = this.f;
                if (c567100M5x3 != null) {
                    c567100M5x3.setHeight(LIZLLL());
                }
                C567100M5x c567100M5x4 = this.f;
                if (c567100M5x4 != null) {
                    View anchorView = this.s._$_findCachedViewById(R.id.title_bar);
                    Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                    c567100M5x4.LIZLLL(c567100M5x4.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706e6) + StatusBarUtils.getStatusBarHeight(c567100M5x4.LIZ), anchorView);
                }
                LIZIZ(true);
            }
        }

        public final void LJIIJJI() {
            boolean zBooleanValue;
            NextLiveData<MediaAlbum2> nextLiveDataTl1;
            MediaAlbum2 value;
            C0M5U c0m5u;
            C0M5U c0m5u2;
            IMExtKt.LJIJJLI(new ALambdaS844S0100000_13(this, 454), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e2 = exc;
                    Intrinsics.checkNotNullParameter(e2, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return Unit.INSTANCE;
                }
            });
            NextLiveData<Boolean> nextLiveData = LJ().q;
            Boolean value2 = LJ().q.getValue();
            if (value2 != null) {
                zBooleanValue = value2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            nextLiveData.setValue(Boolean.valueOf(!zBooleanValue));
            C0M5T c0m5t = this.c;
            if (c0m5t != null && (c0m5u2 = c0m5t.LIZ) != null) {
                c0m5u2.LIZ();
            }
            MediaChooseViewModel2 mediaChooseViewModel2LJ = LJ();
            if (mediaChooseViewModel2LJ != null && (nextLiveDataTl1 = mediaChooseViewModel2LJ.tl1()) != null && (value = nextLiveDataTl1.getValue()) != null) {
                C0M5T c0m5t2 = this.c;
                if (c0m5t2 != null && (c0m5u = c0m5t2.LIZ) != null) {
                    c0m5u.LIZLLL();
                }
                C0M5T c0m5t3 = this.c;
                if (c0m5t3 != null) {
                    C0M5T.LIZ(c0m5t3, value);
                }
            }
        }

        public final void LJIIIZ() {
            Serializable serializableExtra;
            if (((Boolean) IMAlbumSerializeOptSetting.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 33) {
                serializableExtra = this.s.getIntent().getSerializableExtra("extra_choose_parameters", MediaChooseParameters.class);
            } else {
                Intent intent = this.s.getIntent();
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_choose_parameters");
                } else {
                    serializableExtra = null;
                }
            }
            if (serializableExtra instanceof MediaChooseParameters) {
                MediaChooseViewModel2 mediaChooseViewModel2LJ = LJ();
                MediaChooseParameters param = (MediaChooseParameters) serializableExtra;
                mediaChooseViewModel2LJ.getClass();
                Intrinsics.checkNotNullParameter(param, "param");
                mediaChooseViewModel2LJ.f = param;
                LJ().h = param.getSendRaw();
                LJ().ul1().setValue(param.getSelectedList());
                LJ().f10535m = param.getSupportEdit();
                this.s.e = param.getEditEntranceOnBottomBar();
                if (LJ().sl1()) {
                    LJ().s = C683590Qks.LIZIZ(this.s);
                }
            }
        }

        public final void LJI() {
            Pair pair;
            C0M5U c0m5u;
            C0M5U c0m5u2;
            LJ().l.observe(this.s, new AObjectS151S0100000_13(this, 80));
            if (this.b != null && LJ().tl1().getValue() != null) {
                pair = TuplesKt.to(LJ().tl1().getValue(), null);
            } else {
                MediaAlbum2 mediaAlbum2 = new MediaAlbum2(MediaAlbum2.k, MediaAlbum2.h, null, MediaAlbum2.i, 0L);
                mediaAlbum2.g = 150;
                pair = TuplesKt.to(mediaAlbum2, 5);
            }
            MediaAlbum2 mediaAlbum22 = (MediaAlbum2) pair.getFirst();
            if (mediaAlbum22 != null) {
                TextView textView = this.i;
                if (textView != null) {
                    textView.setText(mediaAlbum22.LIZ(this.s));
                }
                if (ImAlbumRefactorExp.LIZ()) {
                    QueryMediaType queryMediaTypeLJ = ExtentionsKt.LJ(LJ().f);
                    NextLiveData<C567150M6c> nextLiveData = LJ().k;
                    C0M7W c0m7w = C0M7T.LIZ;
                    nextLiveData.setValue(C0M7T.LIZIZ(queryMediaTypeLJ, mediaAlbum22));
                    LJ().tl1().setValue(mediaAlbum22);
                }
                if (pair.getSecond() != null) {
                    C0M5T c0m5t = this.c;
                    if (c0m5t != null) {
                        Object second = pair.getSecond();
                        Intrinsics.checkNotNull(second);
                        int iIntValue = ((Number) second).intValue();
                        C0M5U c0m5u3 = c0m5t.LIZ;
                        if (c0m5u3 != null) {
                            c0m5u3.LJI(mediaAlbum22, iIntValue);
                        }
                    }
                } else {
                    C0M5T c0m5t2 = this.c;
                    if (c0m5t2 != null && (c0m5u2 = c0m5t2.LIZ) != null) {
                        c0m5u2.LJI(mediaAlbum22, 2);
                    }
                }
            } else {
                C559630LqQ.LJFF("error happen defaultAlbum is null", false, false, false, 14);
            }
            LJ().k.observe(this.s, new AObjectS151S0100000_13(this, 81));
            LJ().r.observe(this.s, new AObjectS151S0100000_13(this, 82));
            NextLiveData<MediaAlbum2> nextLiveDataTl1 = LJ().tl1();
            MediaChooseActivity mediaChooseActivity = this.s;
            nextLiveDataTl1.observe(mediaChooseActivity, new AObjectS70S0200000_13(mediaChooseActivity, this, 6));
            C0M5T c0m5t3 = this.c;
            if (c0m5t3 != null && (c0m5u = c0m5t3.LIZ) != null) {
                c0m5u.LIZIZ();
            }
            LJ().u.observe(this.s, new Observer() { // from class: X.03C6
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            });
        }

        public final void LIZIZ(boolean z) {
            float f;
            float f2;
            if (z) {
                ((ImImageView) this.s._$_findCachedViewById(R.id.close)).setVisibility(8);
                f = 0.0f;
                f2 = 180.0f;
            } else {
                ((ImImageView) this.s._$_findCachedViewById(R.id.close)).setVisibility(0);
                f = 180.0f;
                f2 = 0.0f;
            }
            RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(500L);
            rotateAnimation.setFillAfter(true);
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.startAnimation(rotateAnimation);
            }
        }

        @Override // X.C0M1J
        public final void sg(Uri uri) {
            ImageView imageView;
            this.l = uri;
            C567100M5x c567100M5x = this.f;
            if (c567100M5x != null && c567100M5x.isShowing() && (imageView = this.j) != null) {
                imageView.performClick();
            }
            LJ().ul1().setValue(new ArrayList());
            if (C459910Hty.LIZ()) {
                LJIIJJI();
            } else {
                this.k = true;
            }
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.0M5H] */
        public MediaChooseOptProxy(MediaChooseActivity mediaChooseActivity, FragmentActivity fragmentActivity, MediaChooseViewModel2 mediaChooseViewModel2) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            this.s = mediaChooseActivity;
            this.a = fragmentActivity;
            this.b = mediaChooseViewModel2;
            QmiHandler.setName2(new TransmitHandler(C558860LpB.LIZ()), "MediaChooseActivity$MediaChooseOptProxy_<init>_handler");
            this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 452));
            this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 453));
            this.q = new ViewPager2.OnPageChangeCallback() { // from class: X.0M5H
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = this.a;
                    mediaChooseOptProxy.g = mediaChooseOptProxy.LIZJ().getSecond().get(i);
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101b0);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        MediaChooseOptProxy mediaChooseOptProxy = this.b;
        mediaChooseOptProxy.LIZ();
        if (mediaChooseOptProxy.k) {
            mediaChooseOptProxy.k = false;
            mediaChooseOptProxy.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C567100M5x c567100M5x;
        MediaChooseOptProxy mediaChooseOptProxy = this.b;
        if (mediaChooseOptProxy != null && (c567100M5x = mediaChooseOptProxy.f) != null && c567100M5x.isShowing()) {
            MediaChooseOptProxy mediaChooseOptProxy2 = this.b;
            if (mediaChooseOptProxy2 != null) {
                C567100M5x c567100M5x2 = mediaChooseOptProxy2.f;
                if (c567100M5x2 != null) {
                    C567100M5x.LIZIZ(c567100M5x2);
                }
                mediaChooseOptProxy2.LIZIZ(false);
                return;
            }
            return;
        }
        this.b.LJ().ul1().setValue(new ArrayList());
        setResult(2011, new Intent());
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        C0M5U c0m5u;
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        MediaChooseOptProxy mediaChooseOptProxy = this.b;
        if (mediaChooseOptProxy != null) {
            C0M5T c0m5t = mediaChooseOptProxy.c;
            if (c0m5t != null && (c0m5u = c0m5t.LIZ) != null) {
                c0m5u.onAnimEnd();
            }
            if (!ImAlbumRefactorExp.LIZ()) {
                C567130M6a.LIZ.getClass();
                C567130M6a.LIZIZ(mediaChooseOptProxy);
            }
        }
        C553460LgT.LIZIZ(1);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.med46", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_MediaChooseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.med46", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_MediaChooseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void d4() {
        float fVl1 = this.b.LJ().vl1();
        ((TextView) _$_findCachedViewById(R.id.cn3)).setSelected(this.b.LJ().h);
        if (fVl1 > 0.0f && this.b.LJ().h) {
            _$_findCachedViewById(R.id.cn1).setVisibility(8);
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fVl1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView textView = (TextView) _$_findCachedViewById(R.id.cn1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(str);
            sb.append("MB)");
            textView.setText(StringBuilderCache.release(sb));
            return;
        }
        _$_findCachedViewById(R.id.cn1).setVisibility(8);
    }

    public final void c4() {
        List<MediaModel> value;
        MediaChooseViewModel2 mediaChooseViewModel2LJ;
        NextLiveData<List<MediaModel>> nextLiveDataUl1;
        if (!isViewValid()) {
            return;
        }
        MediaChooseOptProxy mediaChooseOptProxy = this.b;
        if (mediaChooseOptProxy != null && (mediaChooseViewModel2LJ = mediaChooseOptProxy.LJ()) != null && (nextLiveDataUl1 = mediaChooseViewModel2LJ.ul1()) != null) {
            value = nextLiveDataUl1.getValue();
        } else {
            value = null;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.bko);
        Z3(C1748690vUu.LIZIZ(value));
        if (value != null && !value.isEmpty()) {
            textView.setText(getResources().getString(R.string.__res_0x7f114955, Integer.valueOf(value.size())));
            textView.setEnabled(true);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060005));
        } else {
            textView.setText(getResources().getString(R.string.__res_0x7f114952));
            textView.setEnabled(false);
            ((TextView) _$_findCachedViewById(R.id.bko)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextReverse3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r4 = this;
            super.onDestroy()
            com.gyf.barlibrary.ImmersionBar r0 = com.gyf.barlibrary.ImmersionBar.with(r4)
            r0.destroy()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r4)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity$MediaChooseOptProxy r2 = r4.b
            r2.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp.LIZ()
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0M6c> r0 = r0.k
            java.lang.Object r1 = r0.getValue()
            X.0M6c r1 = (X.C567150M6c) r1
            if (r1 == 0) goto Leb
            com.ss.android.ugc.aweme.im.abtest.QueryMediaType r0 = com.ss.android.ugc.aweme.im.abtest.QueryMediaType.All
            java.util.List r0 = r1.LJFF(r0)
            if (r0 == 0) goto Leb
            int r1 = r0.size()
        L32:
            X.0LpS r3 = X.C1866710yZG.LIZLLL()
            X.0y7D r3 = (X.C1849320y7D) r3
            java.lang.String r0 = "show_cnt"
            r3.LJIL(r1, r0)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters r0 = r0.f
            int r1 = r0.getScene()
            java.lang.String r0 = "scene"
            r3.LJIL(r1, r0)
            java.lang.String r1 = "permission"
            int r0 = X.C0M7U.LIZ()
            r3.LJIL(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp.LIZ()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            java.lang.StringBuilder r0 = r0.e
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "ui_data_trace"
            r3.LJJIFFI(r0, r1)
        L6a:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp.LIZ()
            if (r0 == 0) goto Lda
            java.lang.String r1 = "1"
        L72:
            java.lang.String r0 = "is_album_opt"
            r3.LJJIFFI(r0, r1)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            int r1 = r0.j
            java.lang.String r0 = "show_position"
            r3.LJIL(r1, r0)
            java.util.Map r1 = r3.builder()
            java.lang.String r0 = "im_album_show_event"
            X.C1866710yZG.LJFF(r0, r1)
            X.0M5T r0 = r2.c
            if (r0 == 0) goto L96
            X.0M5U r0 = r0.LIZ
            if (r0 == 0) goto L96
            r0.onDestroy()
        L96:
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r1 = r0.ul1()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.setValue(r0)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity r0 = r2.s
            X.0vMa r0 = r0.c
            if (r0 == 0) goto Lb2
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.LIZLLL
            r0 = 1
            r1.set(r0)
        Lb2:
            com.bytedance.dux.toast.PopupToast r0 = r2.f10531m
            if (r0 == 0) goto Lb9
            r0.hidePopupToast()
        Lb9:
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity r0 = r2.s
            io.reactivex.disposables.Disposable r0 = r0.d
            if (r0 == 0) goto Lc2
            r0.dispose()
        Lc2:
            androidx.viewpager2.widget.ViewPager2 r1 = r2.o
            if (r1 == 0) goto Lcb
            X.0M5H r0 = r2.q
            r1.unregisterOnPageChangeCallback(r0)
        Lcb:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp.LIZ()
            if (r0 != 0) goto Ld9
            X.0M6a r0 = X.C567130M6a.LIZ
            r0.getClass()
            X.C567130M6a.LIZJ(r2)
        Ld9:
            return
        Lda:
            java.lang.String r1 = "0"
            goto L72
        Ldd:
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r0 = r2.LJ()
            android.database.Cursor r0 = r0.w
            if (r0 == 0) goto Leb
            int r1 = r0.getCount()
            goto L32
        Leb:
            r1 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity.onDestroy():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImMediaChangeEvent(C0M1H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.b.LJ().f.setStartClickTime(System.currentTimeMillis());
        this.b.sg(event.LIZ);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPreloadActivityDestroy(C0M5I event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isDestroyed()) {
            return;
        }
        com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper.LIZIZ("onPreloadActivityDestroy reInit");
        MediaChooseOptProxy mediaChooseOptProxy = this.b;
        mediaChooseOptProxy.b = null;
        int i = MediaChooseViewModel2.z;
        MediaChooseViewModel2 mediaChooseViewModel2LIZIZ = C560550Lru.LIZIZ(mediaChooseOptProxy.s);
        Intrinsics.checkNotNullParameter(mediaChooseViewModel2LIZIZ, "<set-?>");
        mediaChooseOptProxy.d = mediaChooseViewModel2LIZIZ;
        mediaChooseOptProxy.LJIIIZ();
        mediaChooseOptProxy.LJ().tl1().observe(mediaChooseOptProxy.s, new AObjectS151S0100000_13(mediaChooseOptProxy, 83));
        NextLiveData<List<MediaModel>> nextLiveDataUl1 = mediaChooseOptProxy.LJ().ul1();
        MediaChooseActivity mediaChooseActivity = mediaChooseOptProxy.s;
        nextLiveDataUl1.observe(mediaChooseActivity, new AObjectS151S0100000_13(mediaChooseActivity, 84));
        mediaChooseOptProxy.LJI();
    }

    public final void X3(boolean z) {
        if (!z) {
            setResult(2011, new Intent());
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<MediaModel> value = this.b.LJ().ul1().getValue();
        if (value != null) {
            arrayList.addAll(value);
        }
        C1743530vMa c1743530vMa = new C1743530vMa(arrayList, this.b.LJ().f.getExtraParams());
        this.c = c1743530vMa;
        this.d = c1743530vMa.LJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 427), 57), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(130), 57));
        c1743530vMa.LIZLLL();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String extraParam = this.b.LJ().f.getExtraParam("chat_type");
        if (extraParam != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", extraParam);
        }
        String extraParam2 = this.b.LJ().f.getExtraParam(Scene.SCENE_SERVICE);
        if (extraParam2 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI(Scene.SCENE_SERVICE, extraParam2);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(0, "is_add_text");
        c1849320y7D.LJIL(0, "is_corp");
        c1849320y7D.LJIL(0, "is_ai_script");
        c1849320y7D.LJIL(0, "is_edit");
        c1849320y7D.LJIL(arrayList.size(), "cnt");
        C1866710yZG.LJFF("add_pic_to_emoji", c1849320y7D.builder());
    }

    public final void Z3(boolean z) {
        int iDip2Px;
        if (!z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8);
        if (view_$_findCachedViewById2 == null || view_$_findCachedViewById2.getVisibility() != 8) {
            return;
        }
        final View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view_$_findCachedViewById3, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        if (view_$_findCachedViewById3.getHeight() > 0.0f) {
            iDip2Px = view_$_findCachedViewById3.getHeight();
        } else {
            iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 56);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view_$_findCachedViewById3, "translationY", iDip2Px, 0.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.07o2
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
                view_$_findCachedViewById3.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MediaChooseViewModel2 mediaChooseViewModel2LJ;
        MediaChooseViewModel2 mediaChooseViewModel2LIZIZ;
        boolean z;
        int i;
        String name = MediaChooseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.__res_0x7f0101af, R.anim.__res_0x7f01019e);
        C566920M5f.LIZ("setAlbumContentLayout albumPreloadView not hit");
        LayoutInflater layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(this);
        if (layoutInflaterLIZJ != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, layoutInflaterLIZJ.inflate(R.layout.__res_0x7f0d1658, (ViewGroup) null));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1658);
        }
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        final MediaChooseOptProxy mediaChooseOptProxy = this.b;
        boolean z2 = false;
        if (mediaChooseOptProxy != null) {
            if (ImAlbumRefactorExp.LIZ() || (mediaChooseViewModel2LIZIZ = mediaChooseOptProxy.b) == null) {
                int i2 = MediaChooseViewModel2.z;
                mediaChooseViewModel2LIZIZ = C560550Lru.LIZIZ(mediaChooseOptProxy.s);
            }
            Intrinsics.checkNotNullParameter(mediaChooseViewModel2LIZIZ, "<set-?>");
            mediaChooseOptProxy.d = mediaChooseViewModel2LIZIZ;
            mediaChooseOptProxy.LJ().i = true;
            FragmentActivity fragmentActivity = mediaChooseOptProxy.a;
            if (mediaChooseOptProxy.b != null) {
                z = true;
            } else {
                z = false;
            }
            mediaChooseOptProxy.c = new C0M5T(fragmentActivity, z, mediaChooseOptProxy.LJ());
            mediaChooseOptProxy.LJIIIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(mediaChooseOptProxy.s, 2504));
            TextView textView = (TextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id._1nt_res_0x7f0ab3ec);
            mediaChooseOptProxy.i = textView;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(mediaChooseOptProxy, 2505));
            }
            ImageView imageView = (ImageView) mediaChooseOptProxy.s._$_findCachedViewById(R.id.mj6);
            mediaChooseOptProxy.j = imageView;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(mediaChooseOptProxy, 2506));
            }
            mediaChooseOptProxy.LJ().tl1().observe(mediaChooseOptProxy.s, new AObjectS151S0100000_13(mediaChooseOptProxy, 87));
            C1707880uR5.LIZLLL(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cn2));
            new C0MXZ().LJIIJ(mediaChooseOptProxy.i, mediaChooseOptProxy.j);
            if (mediaChooseOptProxy.LJII()) {
                mediaChooseOptProxy.s._$_findCachedViewById(R.id.n_1_res_0x7f0a5f99).setVisibility(0);
                mediaChooseOptProxy.s._$_findCachedViewById(R.id.cnz).setVisibility(8);
                mediaChooseOptProxy.s._$_findCachedViewById(R.id.pne).setVisibility(8);
                mediaChooseOptProxy.s._$_findCachedViewById(R.id.bko).setVisibility(8);
                mediaChooseOptProxy.s._$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8).setVisibility(8);
                mediaChooseOptProxy.s._$_findCachedViewById(R.id._18d_res_0x7f0ab728).setVisibility(0);
                ((TextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id.ce5)).setTextSize(1, 15.0f);
                Drawable drawable = ContextCompat.getDrawable(mediaChooseOptProxy.s, R.drawable.__res_0x7f082e4c);
                if (drawable != null) {
                    MediaChooseActivity mediaChooseActivity = mediaChooseOptProxy.s;
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mediaChooseActivity, R.color.white));
                    drawableMutate.setBounds(0, 0, UExKt.LIZIZ(20), UExKt.LIZIZ(20));
                    ((TextView) mediaChooseActivity._$_findCachedViewById(R.id.ce5)).setCompoundDrawables(drawableMutate, null, null, null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id._18d_res_0x7f0ab728), new ACListenerS26S0200000_13(mediaChooseOptProxy, mediaChooseOptProxy.s, 44));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.ce5), new ACListenerS40S0100000_2(mediaChooseOptProxy.s, 2492));
                NextLiveData<List<MediaModel>> nextLiveDataUl1 = mediaChooseOptProxy.LJ().ul1();
                MediaChooseActivity mediaChooseActivity2 = mediaChooseOptProxy.s;
                nextLiveDataUl1.observe(mediaChooseActivity2, new AObjectS70S0200000_13(mediaChooseActivity2, mediaChooseOptProxy, 7));
            } else {
                if (mediaChooseOptProxy.LJ().f.supportGif() && !ImGifLimitSetting.LIZ().LIZ()) {
                    mediaChooseOptProxy.s._$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8).setVisibility(8);
                }
                if (mediaChooseOptProxy.LJ().f.getScene() == 4) {
                    mediaChooseOptProxy.s._$_findCachedViewById(R.id.n_c_res_0x7f0a5fa8).setVisibility(8);
                } else {
                    C1707880uR5.LJFF(mediaChooseOptProxy.s._$_findCachedViewById(R.id.bko));
                    C1707880uR5.LJFF(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cnz));
                    C1707880uR5.LIZLLL(mediaChooseOptProxy.s._$_findCachedViewById(R.id.pne));
                    View view_$_findCachedViewById = mediaChooseOptProxy.s._$_findCachedViewById(R.id.bko);
                    if (C1865790yXm.LJIILJJIL()) {
                        ((AppCompatTextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id.cny)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.im_selector_select_icon_dark, 0, 0, 0);
                    }
                    ((TextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id.cny)).setSelected(mediaChooseOptProxy.LJ().h);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cnz), new ACListenerS16S0200000_2(mediaChooseOptProxy, mediaChooseOptProxy.s, 657));
                    C1707880uR5.LJFF(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cl_));
                    C1707880uR5.LJFF(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cn0));
                    C1707880uR5.LIZLLL(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cnz));
                    ((TextView) mediaChooseOptProxy.s._$_findCachedViewById(R.id.cn3)).setSelected(mediaChooseOptProxy.LJ().h);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cl__res_0x7f0a157b), new ACListenerS16S0200000_2(mediaChooseOptProxy, mediaChooseOptProxy.s, 658));
                    MediaChooseActivity mediaChooseActivity3 = mediaChooseOptProxy.s;
                    if (mediaChooseActivity3.e) {
                        View view_$_findCachedViewById2 = mediaChooseActivity3._$_findCachedViewById(R.id.cl__res_0x7f0a157b);
                        MediaChooseActivity mediaChooseActivity4 = mediaChooseOptProxy.s;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) view_$_findCachedViewById2;
                        appCompatTextView.setText(R.string.__res_0x7f113e8a);
                        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                            i = R.drawable.__res_0x7f082b0d;
                        } else {
                            i = R.drawable.__res_0x7f082b0f;
                        }
                        Drawable drawable2 = ContextCompat.getDrawable(mediaChooseActivity4, i);
                        if (drawable2 != null) {
                            drawable2.setBounds(0, 0, ZoomUtils.LJI(mediaChooseActivity4, 24), ZoomUtils.LJI(mediaChooseActivity4, 24));
                        } else {
                            drawable2 = null;
                        }
                        appCompatTextView.setCompoundDrawables(drawable2, null, null, null);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cl_), new ACListenerS16S0200000_2(mediaChooseOptProxy, mediaChooseOptProxy.s, 659));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.cn0), new ACListenerS16S0200000_2(mediaChooseOptProxy, mediaChooseOptProxy.s, 660));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(mediaChooseOptProxy.s, 2497));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.og__res_0x7f0a60f0), new ACListenerS40S0100000_2(mediaChooseOptProxy.s, 2498));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaChooseOptProxy.s._$_findCachedViewById(R.id.og__res_0x7f0a60ef), new ACListenerS40S0100000_2(mediaChooseOptProxy.s, 2499));
                    C0MXZ c0mxz = new C0MXZ();
                    final MediaChooseActivity mediaChooseActivity5 = mediaChooseOptProxy.s;
                    c0mxz.a = new C0MXY() { // from class: X.0M1B
                        @Override // X.C0MXY
                        public final void onActionDown() {
                            this.LIZ._$_findCachedViewById(R.id.cnz).requestFocus();
                        }
                    };
                    c0mxz.LJIIJ(mediaChooseActivity5._$_findCachedViewById(R.id.cn0), mediaChooseOptProxy.s._$_findCachedViewById(R.id.cl_), mediaChooseOptProxy.s._$_findCachedViewById(R.id.cnz), view_$_findCachedViewById, mediaChooseOptProxy.s._$_findCachedViewById(R.id.oek), mediaChooseOptProxy.s._$_findCachedViewById(R.id.og__res_0x7f0a60ef), mediaChooseOptProxy.s._$_findCachedViewById(R.id.og__res_0x7f0a60f0));
                    NextLiveData<List<MediaModel>> nextLiveDataUl12 = mediaChooseOptProxy.LJ().ul1();
                    MediaChooseActivity mediaChooseActivity6 = mediaChooseOptProxy.s;
                    nextLiveDataUl12.observe(mediaChooseActivity6, new AObjectS151S0100000_13(mediaChooseActivity6, 85));
                    mediaChooseOptProxy.s.c4();
                }
            }
            mediaChooseOptProxy.p = mediaChooseOptProxy.s.findViewById(R.id.qm__res_0x7f0a6e6f);
            mediaChooseOptProxy.o = (ViewPager2) mediaChooseOptProxy.s.findViewById(R.id.znt);
            TabLayout tabLayout = (TabLayout) mediaChooseOptProxy.s.findViewById(R.id.zws);
            if (mediaChooseOptProxy.LJII()) {
                ViewPager2 viewPager2 = mediaChooseOptProxy.o;
                if (viewPager2 != null) {
                    C1707880uR5.LIZLLL(viewPager2);
                }
                if (tabLayout != null) {
                    C1707880uR5.LIZLLL(tabLayout);
                }
                FragmentTransaction fragmentTransactionBeginTransaction = mediaChooseOptProxy.s.getSupportFragmentManager().beginTransaction();
                MixMediaChooseFragment2 mixMediaChooseFragment2 = new MixMediaChooseFragment2();
                mixMediaChooseFragment2.k = Mode.ALL;
                mediaChooseOptProxy.g = mixMediaChooseFragment2;
                fragmentTransactionBeginTransaction.add(R.id.ji2, mixMediaChooseFragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                if (mediaChooseOptProxy.LIZJ().getFirst().size() == 1 && tabLayout != null) {
                    C1707880uR5.LIZLLL(tabLayout);
                }
                ViewPager2 viewPager22 = mediaChooseOptProxy.o;
                if (viewPager22 != null) {
                    final FragmentActivity fragmentActivity2 = mediaChooseOptProxy.a;
                    viewPager22.setAdapter(new FragmentStateAdapter(fragmentActivity2) { // from class: X.0M5X
                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            return mediaChooseOptProxy.LIZJ().getSecond().size();
                        }

                        @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                        public final long getItemId(int i3) {
                            return mediaChooseOptProxy.LIZJ().getSecond().get(i3).hashCode();
                        }

                        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                        public final boolean containsItem(long j) {
                            List<MixMediaChooseFragment2> second = mediaChooseOptProxy.LIZJ().getSecond();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
                            Iterator<T> it = second.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Long.valueOf(((Fragment) it.next()).hashCode()));
                            }
                            return arrayList.contains(Long.valueOf(j));
                        }

                        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                        public final Fragment createFragment(int i3) {
                            MixMediaChooseFragment2 mixMediaChooseFragment22 = mediaChooseOptProxy.LIZJ().getSecond().get(i3);
                            ArrayList<Integer> arrayList = IMAlbumSupportScrollMultiChooseSetting.LIZ;
                            if (IMAlbumSupportScrollMultiChooseSetting.LIZ(Integer.valueOf(mediaChooseOptProxy.LJ().f.getScene()))) {
                                final MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy2 = mediaChooseOptProxy;
                                mixMediaChooseFragment22.f10533m = new C0M6Y() { // from class: X.0M5Y
                                    @Override // X.C0M6Y
                                    public final void LIZ(boolean z3) {
                                        ViewPager2 viewPager23 = mediaChooseOptProxy2.o;
                                        if (viewPager23 != null) {
                                            viewPager23.setUserInputEnabled(z3);
                                        }
                                    }
                                };
                            }
                            return mixMediaChooseFragment22;
                        }
                    });
                }
                ViewPager2 viewPager23 = mediaChooseOptProxy.o;
                if (viewPager23 != null) {
                    viewPager23.registerOnPageChangeCallback(mediaChooseOptProxy.q);
                }
                tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0M5O
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        mediaChooseOptProxy.LJ().f.setStartClickTime(System.currentTimeMillis());
                    }
                });
                tabLayout.setTabIndicatorFullWidth(true);
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    tabLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mediaChooseOptProxy.a, R.color.BGPrimary)));
                } else {
                    tabLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mediaChooseOptProxy.a, R.color.BGReverse)));
                }
                ViewPager2 viewPager24 = mediaChooseOptProxy.o;
                Intrinsics.checkNotNull(viewPager24);
                new TabLayoutMediatorStub(tabLayout, viewPager24, new TabLayoutMediatorStub.TabConfigurationStrategy() { // from class: X.0M5P
                    @Override // com.google.android.material.tabs.compat.TabLayoutMediatorStub.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i3) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        tab.setText(mediaChooseOptProxy.LIZJ().getFirst().get(i3).getText());
                    }
                }).attach();
            }
            mediaChooseOptProxy.LJI();
            int iLIZ = C0M7U.LIZ();
            int scene = mediaChooseOptProxy.LJ().f.getScene();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addEnterPoint albumPermissionStatus ");
            sb.append(iLIZ);
            sb.append(" scene ");
            sb.append(scene);
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(iLIZ, "permission");
            c1849320y7D.LJIL(scene, Scene.SCENE_SERVICE);
            C1866710yZG.LJFF("enter_album_list", c1849320y7D.builder());
            mediaChooseOptProxy.LIZ();
        }
        MediaChooseOptProxy mediaChooseOptProxy2 = this.b;
        if (mediaChooseOptProxy2 != null && (mediaChooseViewModel2LJ = mediaChooseOptProxy2.LJ()) != null) {
            z2 = mediaChooseViewModel2LJ.h;
        }
        a4(_$_findCachedViewById(R.id.cnz), ((DmtTextView) _$_findCachedViewById(R.id.cny)).getText().toString(), z2);
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MediaChooseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void a4(View view, String str, boolean z) {
        String string;
        if (z) {
            string = view.getContext().getResources().getString(R.string.__res_0x7f113d96);
        } else {
            string = view.getContext().getResources().getString(R.string.__res_0x7f113d97);
        }
        Intrinsics.checkNotNull(string);
        if (str.length() == 0) {
            C1435805cv.LIZIZ(view, string);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        C1435805cv.LIZIZ(view, spannableStringBuilder.toString());
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Serializable serializableExtra;
        String stringExtra;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("MediaChooseActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 2022) {
            if (i2 == -1) {
                setResult(-1);
                finish();
            }
        } else if (i == 2002 || i == 10) {
            MediaChooseResult mediaChooseResult = null;
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("extra_choose_result");
            } else {
                serializableExtra = null;
            }
            if (serializableExtra instanceof MediaChooseResult) {
                mediaChooseResult = (MediaChooseResult) serializableExtra;
            }
            if (intent == null || (stringExtra = intent.getStringExtra("extra_choose_enter_from")) == null) {
                stringExtra = "";
            }
            if (i2 == 2011) {
                if (mediaChooseResult != null) {
                    TextView textView = (TextView) _$_findCachedViewById(R.id.cny);
                    if (textView != null) {
                        textView.setSelected(mediaChooseResult.getSendRaw());
                    }
                    MediaChooseViewModel2 mediaChooseViewModel2LJ = this.b.LJ();
                    mediaChooseViewModel2LJ.h = mediaChooseResult.getSendRaw();
                    mediaChooseViewModel2LJ.ul1().setValue(mediaChooseResult.getSelectedList());
                }
            } else {
                Y3(this, true, false, mediaChooseResult, stringExtra, 16);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0296 A[PHI: r1
      0x0296: PHI (r1v3 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>) = 
      (r1v2 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>)
      (r1v5 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>)
     binds: [B:112:0x0292, B:100:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0213 A[PHI: r1
      0x0213: PHI (r1v5 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>) = 
      (r1v2 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>)
      (r1v6 java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>)
     binds: [B:112:0x0292, B:98:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Y3(com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity r18, boolean r19, boolean r20, com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult r21, java.lang.String r22, int r23) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity.Y3(com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity, boolean, boolean, com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult, java.lang.String, int):void");
    }
}
