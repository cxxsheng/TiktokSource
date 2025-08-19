package com.ss.android.ugc.aweme.aigc.loading;

import X.C0GGY;
import X.C0GID;
import X.C0GO5;
import X.C0GQK;
import X.C1G59;
import X.C2268221DjV;
import X.C2274461DtZ;
import X.C416920GGh;
import X.C418770GNk;
import X.C418810GNo;
import X.C418820GNp;
import X.C419890GRs;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS22S0200000_9;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.ab.AigcTemplateLoadingAlphaEnable;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingNoticeBtnState;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessLoadingOpt;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingNoticeBtnToTitle;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingScene extends UIScene<C418770GNk, C418820GNp> {
    public View a;
    public SmartImageView b;
    public View c;
    public View d;
    public View e;
    public DuxTextView f;
    public ProgressBar g;
    public DuxTextView h;
    public DuxTextView i;
    public DuxImageView j;
    public AutoRTLImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f8551m;
    public DuxTextView n;
    public DuxBanner o;
    public DuxTextView p;
    public View q;
    public CountDownTimer r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f8552t;
    public Animator u;
    public BottomSheetBehavior<?> v;
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 27));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(101));
    public boolean y;
    public boolean z;

    public final void LLJJIJIIJIL() {
        ValueAnimator valueAnimator = this.f8552t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Animator animator = this.u;
        if (animator != null) {
            animator.cancel();
        }
        CountDownTimer countDownTimer = this.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void LLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe avatarState: ");
        sb.append(getUiStates().getState().LJIILLIIL);
        LLJJJIL(StringBuilderCache.release(sb));
        DuxBanner duxBanner = this.o;
        if (duxBanner != null) {
            UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = getUiStates().getState().LJ;
            if (unifyAIGCEditLoadingState != null && unifyAIGCEditLoadingState.isLoadingState() && getUiStates().getState().LJIILLIIL.LIZ && (!getUiStates().getState().LJIILLIIL.LIZJ.isEmpty())) {
                duxBanner.setVisibility(0);
                duxBanner.LJ();
                if (duxBanner.getRealCount() != getUiStates().getState().LJIILLIIL.LIZJ.size()) {
                    List<AICreationInfiniAvatar> list = getUiStates().getState().LJIILLIIL.LIZJ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C0GQK((AICreationInfiniAvatar) it.next()));
                    }
                    duxBanner.setData(arrayList);
                    return;
                }
                return;
            }
            duxBanner.setVisibility(8);
            duxBanner.LIZJ();
        }
    }

    public final void LLJJJIL(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "UnifyAIGCEditLoadingScene", str);
    }

    public final String LLJJL(String str) {
        C416920GGh c416920GGh;
        C0GID c0gid;
        String str2;
        if (AIGCRetryConfig.LIZ() && (c416920GGh = getUiStates().getState().LJIIIIZZ) != null && (c0gid = c416920GGh.LIZJ) != null && (str2 = c0gid.LIZIZ) != null) {
            return str2;
        }
        return str;
    }

    public final void T1(final int i) {
        LLJZIJLIL(true);
        LLJLIL(false);
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            TimonTransmit.android_view_View_post(progressBar, new Runnable() { // from class: X.0GQF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView = this.a.f;
                    if (duxTextView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i);
                        sb.append('%');
                        duxTextView.setText(StringBuilderCache.release(sb));
                    }
                    if (AIGCRetryConfig.LIZ() && Build.VERSION.SDK_INT >= 24) {
                        ProgressBar progressBar2 = this.a.g;
                        if (progressBar2 != null) {
                            progressBar2.setProgress(i, true);
                            return;
                        }
                        return;
                    }
                    ProgressBar progressBar3 = this.a.g;
                    if (progressBar3 == null) {
                        return;
                    }
                    progressBar3.setProgress(i);
                }
            });
        }
    }

    public static String LLJJIJIL(int i) {
        long j = i;
        if (j >= 60000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) (j / 60000));
            sb.append(" 分钟");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j / 1000);
        sb2.append(" 秒");
        return StringBuilderCache.release(sb2);
    }

    public final String LLJJJ(String str) {
        Activity activity;
        Scene parentScene = getParentScene();
        if (parentScene != null && (activity = parentScene.getActivity()) != null) {
            boolean z = getUiStates().getState().LJIIL;
            getUiStates().getState();
            return C0GO5.LIZLLL(activity, str, z);
        }
        return null;
    }

    public final void LLJLIL(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.i;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
        } else {
            DuxTextView duxTextView2 = this.i;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DuxTextView duxTextView3 = this.n;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
            }
        }
        if (getUiStates().getState().LJI == UnifyAIGCLoadingSceneType.AIGC_EXPOSE) {
            if (!z) {
                LLJLLL(UnifyAIGCLoadingNoticeBtnState.VISIBLE);
            } else {
                LLJLLL(UnifyAIGCLoadingNoticeBtnState.GONE);
            }
        }
    }

    public final void LLJZIJLIL(boolean z) {
        if (getUiStates().getState().LJ == UnifyAIGCEditLoadingState.NONE) {
            return;
        }
        if (z) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
            ProgressBar progressBar = this.g;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        ProgressBar progressBar2 = this.g;
        if (progressBar2 == null) {
            return;
        }
        progressBar2.setVisibility(8);
    }

    public final void LLLFF(boolean z) {
        BottomSheetBehavior<?> bottomSheetBehavior;
        BottomSheetBehavior<?> bottomSheetBehavior2;
        if (z) {
            BottomSheetBehavior<?> bottomSheetBehavior3 = this.v;
            if ((bottomSheetBehavior3 != null && bottomSheetBehavior3.getState() == 3) || (bottomSheetBehavior2 = this.v) == null) {
                return;
            }
            bottomSheetBehavior2.setState(3);
            return;
        }
        BottomSheetBehavior<?> bottomSheetBehavior4 = this.v;
        if (bottomSheetBehavior4 == null || bottomSheetBehavior4.getState() != 3 || (bottomSheetBehavior = this.v) == null) {
            return;
        }
        bottomSheetBehavior.setState(4);
    }

    public final void LLLII(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            DuxTextView duxTextView = this.h;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.h;
            if (duxTextView2 != null) {
                duxTextView2.setText(charSequence);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.h;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setVisibility(8);
    }

    public final void LLJLLL(UnifyAIGCLoadingNoticeBtnState unifyAIGCLoadingNoticeBtnState) {
        long showNoticeConsuming;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNoticeBtnState: ");
        sb.append(unifyAIGCLoadingNoticeBtnState);
        sb.append(", enableSyncToAsync: ");
        sb.append(getUiStates().getState().LJIIJ);
        LLJJJIL(StringBuilderCache.release(sb));
        if (!getUiStates().getState().LJIIJ) {
            DuxTextView duxTextView = this.l;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (getUiStates().getState().LJFF != UnifyAIGCLoadingSceneDisplay.TEMPLATE && SupportUnifyAIGCEditLoadingNoticeBtnToTitle.INSTANCE.getEnable() && getUiStates().getState().LJIIJJI) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setNoticeBtnState: ");
            sb2.append(unifyAIGCLoadingNoticeBtnState);
            sb2.append(", enableNoticeTitle: true");
            LLJJJIL(StringBuilderCache.release(sb2));
            DuxTextView duxTextView2 = this.f8551m;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.l;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.f8551m;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(8);
        }
        int i = C418810GNo.LIZIZ[unifyAIGCLoadingNoticeBtnState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.z = false;
                        DuxTextView duxTextView5 = this.l;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.y = false;
                this.z = false;
                DuxTextView duxTextView6 = this.l;
                if ((duxTextView6 == null || duxTextView6.getVisibility() != 8 || getUiStates().getState().LJ != UnifyAIGCEditLoadingState.ERROR) && getUiStates().getState().LJ != UnifyAIGCEditLoadingState.CANCEL) {
                    DuxTextView duxTextView7 = this.l;
                    if (duxTextView7 != null) {
                        duxTextView7.setEnabled(false);
                    }
                    DuxTextView duxTextView8 = this.l;
                    if (duxTextView8 != null) {
                        duxTextView8.setAlpha(0.5f);
                    }
                    DuxTextView duxTextView9 = this.l;
                    if (duxTextView9 == null) {
                        return;
                    }
                    duxTextView9.setVisibility(0);
                    return;
                }
                CountDownTimer countDownTimer = this.r;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                    return;
                }
                return;
            }
            if (this.y && !this.z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isWaitingTimeState: ");
                sb3.append(this.y);
                sb3.append(", waitingTimeArrive: ");
                sb3.append(this.z);
                LLJJJIL(StringBuilderCache.release(sb3));
                return;
            }
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "trans_async_enable", null, AFLambdaS362S0000000_9.get$arr$(57));
            this.y = false;
            this.z = false;
            DuxTextView duxTextView10 = this.l;
            if (duxTextView10 != null) {
                duxTextView10.setEnabled(true);
            }
            DuxTextView duxTextView11 = this.l;
            if (duxTextView11 != null) {
                duxTextView11.setAlpha(1.0f);
            }
            DuxTextView duxTextView12 = this.l;
            if (duxTextView12 == null) {
                return;
            }
            duxTextView12.setVisibility(0);
            return;
        }
        if (getUiStates().getState().LJ == UnifyAIGCEditLoadingState.NONE) {
            this.z = false;
            DuxTextView duxTextView13 = this.l;
            if (duxTextView13 != null) {
                duxTextView13.setVisibility(8);
                return;
            }
            return;
        }
        if ((getUiStates().getState().LJIJI != -1 || getUiStates().getState().LJ == UnifyAIGCEditLoadingState.LOADING_SHORT) && !this.z && !Intrinsics.areEqual(getUiStates().getState().LJIILIIL, Boolean.TRUE)) {
            this.y = true;
            DuxTextView duxTextView14 = this.l;
            if (duxTextView14 != null) {
                duxTextView14.setVisibility(8);
            }
            if (this.r == null) {
                if (getUiStates().getState().LJIJI == -1) {
                    showNoticeConsuming = ((UnifyLoadingTimeConsumingModel) this.w.getValue()).getShowNoticeConsuming();
                } else {
                    showNoticeConsuming = getUiStates().getState().LJIJI * 1000;
                }
                this.r = new CountDownTimer(showNoticeConsuming, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0GQI
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onTick(long j) {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() {
                        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = this.a;
                        if (!unifyAIGCEditLoadingScene.s) {
                            unifyAIGCEditLoadingScene.z = true;
                            unifyAIGCEditLoadingScene.LLJLLL(UnifyAIGCLoadingNoticeBtnState.VISIBLE);
                        }
                    }
                });
            }
            CountDownTimer countDownTimer2 = this.r;
            Intrinsics.checkNotNull(countDownTimer2);
            if (countDownTimer2.isRunning()) {
                return;
            }
            CountDownTimer countDownTimer3 = this.r;
            if (countDownTimer3 != null) {
                countDownTimer3.start();
            }
            LLJJJIL("start timer");
            return;
        }
        this.y = false;
        this.z = false;
        DuxTextView duxTextView15 = this.l;
        if (duxTextView15 != null) {
            duxTextView15.setVisibility(0);
        }
        if (Intrinsics.areEqual(getUiStates().getState().LJIILIIL, Boolean.TRUE)) {
            LLJLLL(UnifyAIGCLoadingNoticeBtnState.ENABLE);
        } else {
            LLJLLL(UnifyAIGCLoadingNoticeBtnState.DISABLE);
        }
    }

    public final void LLLIIIIL(int i, boolean z) {
        ProgressBar progressBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProgressState show:");
        sb.append(z);
        sb.append("，progress:");
        sb.append(i);
        sb.append("，progressText:");
        sb.append(this.f);
        LLJJJIL(StringBuilderCache.release(sb));
        if (z) {
            ProgressBar progressBar2 = this.g;
            if ((progressBar2 == null || progressBar2.getVisibility() != 0) && (progressBar = this.g) != null) {
                progressBar.setVisibility(0);
            }
            T1(i);
            return;
        }
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0GQH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView2 = this.a.f;
                    if (duxTextView2 != null) {
                        duxTextView2.setText("...");
                    }
                }
            });
        }
        ProgressBar progressBar3 = this.g;
        if (progressBar3 == null) {
            return;
        }
        progressBar3.setVisibility(8);
    }

    public final void LLLIIL(UnifyAIGCEditLoadingState unifyAIGCEditLoadingState, String str) {
        View view;
        Context context;
        int i = C418810GNo.LIZ[unifyAIGCEditLoadingState.ordinal()];
        String string = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.s = true;
                            LLJZIJLIL(false);
                            LLJLIL(true);
                            LLLII(str);
                            return;
                        }
                        return;
                    }
                    if (str == null && ((view = this.a) == null || (context = view.getContext()) == null || (str = context.getString(R.string.__res_0x7f110447)) == null)) {
                        return;
                    }
                    this.s = true;
                    LLJZIJLIL(false);
                    LLJLIL(true);
                    LLLII(str);
                    return;
                }
                LLJLIL(false);
                LLJZIJLIL(true);
                LLLIIIIL(0, false);
                Scene parentScene = getParentScene();
                if (parentScene != null) {
                    string = parentScene.getString(R.string.__res_0x7f11b4eb);
                }
                LLLII(string);
                return;
            }
            LLJLIL(false);
            LLJZIJLIL(true);
            if (getUiStates().getState().LIZJ > 0 && getUiStates().getState().LJIIZILJ.length() == 0) {
                LLLII(LLJJJ(LLJJIJIL((int) getUiStates().getState().LIZJ)));
                return;
            }
            Scene parentScene2 = getParentScene();
            if (parentScene2 != null) {
                string = parentScene2.getString(R.string.__res_0x7f11b4eb);
            }
            LLLII(string);
            return;
        }
        LLJLIL(false);
        LLJZIJLIL(true);
        if (str == null) {
            Scene parentScene3 = getParentScene();
            if (parentScene3 != null) {
                str = parentScene3.getString(R.string.__res_0x7f11b4ed);
            } else {
                str = null;
            }
        }
        LLLII(str);
    }

    public static void LLJLLIL(UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene, UnifyAIGCEditLoadingState unifyAIGCEditLoadingState) {
        ValueAnimator valueAnimator;
        unifyAIGCEditLoadingScene.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoadingState: ");
        sb.append(unifyAIGCEditLoadingState);
        unifyAIGCEditLoadingScene.LLJJJIL(StringBuilderCache.release(sb));
        View view = unifyAIGCEditLoadingScene.d;
        if (view != null) {
            view.setVisibility(0);
        }
        unifyAIGCEditLoadingScene.LLL();
        if (unifyAIGCEditLoadingState != null) {
            int i = C418810GNo.LIZ[unifyAIGCEditLoadingState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                unifyAIGCEditLoadingScene.y = false;
                                unifyAIGCEditLoadingScene.z = false;
                                unifyAIGCEditLoadingScene.LLJLLL(UnifyAIGCLoadingNoticeBtnState.DISABLE);
                                unifyAIGCEditLoadingScene.LLLIIL(unifyAIGCEditLoadingState, null);
                                unifyAIGCEditLoadingScene.LLJJIJIIJIL();
                                return;
                            }
                        } else {
                            unifyAIGCEditLoadingScene.y = false;
                            unifyAIGCEditLoadingScene.z = false;
                            unifyAIGCEditLoadingScene.LLJLLL(UnifyAIGCLoadingNoticeBtnState.DISABLE);
                            unifyAIGCEditLoadingScene.LLLIIL(unifyAIGCEditLoadingState, null);
                            unifyAIGCEditLoadingScene.LLJJIJIIJIL();
                            return;
                        }
                    } else {
                        if (unifyAIGCEditLoadingScene.getUiStates().getState().LJIJI != -1 && !Intrinsics.areEqual(unifyAIGCEditLoadingScene.getUiStates().getState().LJIILIIL, Boolean.TRUE)) {
                            unifyAIGCEditLoadingScene.y = true;
                        } else {
                            unifyAIGCEditLoadingScene.y = false;
                        }
                        unifyAIGCEditLoadingScene.LLLIIIIL(0, false);
                        unifyAIGCEditLoadingScene.LLLIIL(unifyAIGCEditLoadingState, null);
                        Animator animator = unifyAIGCEditLoadingScene.u;
                        if (animator == null) {
                            return;
                        }
                        animator.cancel();
                        return;
                    }
                } else {
                    if (unifyAIGCEditLoadingScene.getUiStates().getState().LJIJI != -1 && !Intrinsics.areEqual(unifyAIGCEditLoadingScene.getUiStates().getState().LJIILIIL, Boolean.TRUE)) {
                        unifyAIGCEditLoadingScene.y = true;
                    } else {
                        unifyAIGCEditLoadingScene.y = false;
                    }
                    unifyAIGCEditLoadingScene.LLLIIIIL(0, true);
                    unifyAIGCEditLoadingScene.LLLIIL(unifyAIGCEditLoadingState, null);
                    Animator animator2 = unifyAIGCEditLoadingScene.u;
                    if (animator2 != null) {
                        animator2.start();
                    }
                    if (unifyAIGCEditLoadingScene.getUiStates().getState().LJIIZILJ.length() != 0 || (valueAnimator = unifyAIGCEditLoadingScene.f8552t) == null) {
                        return;
                    }
                    valueAnimator.start();
                    return;
                }
            } else {
                unifyAIGCEditLoadingScene.LLJLLL(UnifyAIGCLoadingNoticeBtnState.VISIBLE);
                unifyAIGCEditLoadingScene.LLLIIL(unifyAIGCEditLoadingState, null);
                return;
            }
        }
        LLJLLIL(unifyAIGCEditLoadingScene, C0GO5.LJ(unifyAIGCEditLoadingScene.getUiStates().getState().LIZJ, (UnifyLoadingTimeConsumingModel) unifyAIGCEditLoadingScene.w.getValue()));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Function1<View, Unit> function1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.k = (AutoRTLImageView) requireViewById(R.id.anp);
        this.a = requireViewById(R.id.u3b);
        this.b = (SmartImageView) requireViewById(R.id.u2s);
        this.c = requireViewById(R.id.u2v);
        this.d = requireViewById(R.id.q3_);
        this.e = requireViewById(R.id.e8);
        this.f = (DuxTextView) requireViewById(R.id.pyk);
        this.g = (ProgressBar) requireViewById(R.id.progress);
        this.h = (DuxTextView) requireViewById(R.id.ehv);
        this.i = (DuxTextView) requireViewById(R.id.f3j);
        this.j = (DuxImageView) requireViewById(R.id.hvr);
        this.l = (DuxTextView) requireViewById(R.id.sbu);
        this.f8551m = (DuxTextView) requireViewById(R.id.sdg);
        this.n = (DuxTextView) requireViewById(R.id.v6o);
        this.p = (DuxTextView) requireViewById(R.id.lru);
        requireViewById(R.id._13p_res_0x7f0ab66c);
        if (((Boolean) AICreationCreateProcessLoadingOpt.LIZ.getValue()).booleanValue()) {
            DuxBanner duxBanner = (DuxBanner) requireViewById(R.id.lrn);
            Activity activity = getActivity();
            if (activity != null) {
                C2274461DtZ.LIZ(activity, new ALambdaS840S0100000_9(duxBanner, 26));
            }
            duxBanner.setBackgroundResource(R.drawable.__res_0x7f080fc6);
            duxBanner.getViewPager2().setUserInputEnabled(false);
            duxBanner.setUserInputEnabled(false);
            duxBanner.setCustomSwitchDuration(750L);
            duxBanner.getViewPager2().setPageTransformer(new ViewPager2.PageTransformer() { // from class: X.08Ix
                public final float LIZ = -0.5f;

                @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
                public final void transformPage(View page, float f) {
                    Intrinsics.checkNotNullParameter(page, "page");
                    int width = page.getWidth();
                    if (f <= -1.0f) {
                        page.setAlpha(0.0f);
                        page.setTranslationX(0.0f);
                        return;
                    }
                    float f2 = this.LIZ;
                    if (f <= f2) {
                        page.setAlpha(0.0f);
                        page.setTranslationX((-width) * f);
                        return;
                    }
                    if (f > f2 && f <= 0.0f) {
                        page.setAlpha(1 + (f / 0.5f));
                        page.setTranslationX((-width) * f);
                    } else if (f > 0.0f && f <= 0.5f) {
                        page.setAlpha(1 - (f / 0.5f));
                        page.setTranslationX((-width) * f);
                    } else if (f > 0.5f && f < 1.0f) {
                        page.setAlpha(0.0f);
                        page.setTranslationX((-width) * f);
                    } else {
                        page.setAlpha(0.0f);
                        page.setTranslationX(0.0f);
                    }
                }
            });
            duxBanner.registerViewHolder(C419890GRs.i);
            this.o = duxBanner;
        }
        AutoRTLImageView autoRTLImageView = this.k;
        if (autoRTLImageView != null && (function1 = getUiActions().LIZLLL) != null) {
            function1.invoke(autoRTLImageView);
        }
        AutoRTLImageView autoRTLImageView2 = this.k;
        if (autoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView2, new ACListenerS16S0200000_2(autoRTLImageView2, this, 307));
        }
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 308));
        }
        DuxTextView duxTextView2 = this.n;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS22S0200000_9(duxTextView2, this, 1));
        }
        if (((Boolean) this.x.getValue()).booleanValue()) {
            ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
            View viewRequireViewById = requireViewById(R.id.mt__res_0x7f0a5658);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
            ViewZoomUtils.LIZLLL(1.15f, viewRequireViewById);
            View viewRequireViewById2 = requireViewById(R.id.phn);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
            ViewZoomUtils.LJ((TextView) viewRequireViewById2, 1.15f);
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                ViewZoomUtils.LJ(duxTextView3, 1.15f);
            }
            ProgressBar progressBar = this.g;
            if (progressBar != null) {
                ViewZoomUtils.LIZLLL(1.15f, progressBar);
            }
            DuxImageView duxImageView = this.j;
            if (duxImageView != null) {
                ViewZoomUtils.LIZLLL(1.15f, duxImageView);
            }
            DuxTextView duxTextView4 = this.h;
            if (duxTextView4 != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(duxTextView4, true);
            }
            DuxTextView duxTextView5 = this.i;
            if (duxTextView5 != null) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(duxTextView5, true);
            }
        }
        if (AICreationCancelInProgressTask.LIZIZ()) {
            View viewRequireViewById3 = requireViewById(R.id.lrt);
            Intrinsics.checkNotNull(viewRequireViewById3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS16S0200000_2(viewRequireViewById3, this, 312));
            this.q = viewRequireViewById3;
            View viewRequireViewById4 = requireViewById(R.id.lrs);
            Intrinsics.checkNotNull(viewRequireViewById4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById4, new ACListenerS16S0200000_2(viewRequireViewById4, this, 309));
            ViewGroup.LayoutParams layoutParams = viewRequireViewById4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            BottomSheetBehavior<?> bottomSheetBehavior = new BottomSheetBehavior<>();
            this.v = bottomSheetBehavior;
            bottomSheetBehavior.setHideable(true);
            bottomSheetBehavior.setState(5);
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0GQJ
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LIZ.LLLFF(false);
                                return;
                            }
                            return;
                        }
                        this.LIZ.LLLFF(false);
                        return;
                    }
                    this.LIZ.LLLFF(true);
                }
            });
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(bottomSheetBehavior);
            View viewRequireViewById5 = requireViewById(R.id.lrr);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(-1);
            float fDp2px = DuxUnitExtensionKt.dp2px(20.0f);
            gradientDrawable.setCornerRadii(new float[]{fDp2px, fDp2px, fDp2px, fDp2px, 0.0f, 0.0f, 0.0f, 0.0f});
            viewRequireViewById5.setBackground(gradientDrawable);
            View viewRequireViewById6 = requireViewById(R.id.lrp);
            Intrinsics.checkNotNull(viewRequireViewById6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById6, new ACListenerS16S0200000_2(viewRequireViewById6, this, 310));
            View viewRequireViewById7 = requireViewById(R.id.lrq);
            Intrinsics.checkNotNull(viewRequireViewById7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById7, new ACListenerS16S0200000_2(viewRequireViewById7, this, 311));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((C418770GNk) obj).LIZJ);
            }
        }, null, new ALambdaS893S0100000_9(this, 70), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LIZLLL;
            }
        }, null, new ALambdaS888S0100000_4(this, 129), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIIIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 72), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 73), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJI;
            }
        }, null, new ALambdaS893S0100000_9(this, 60), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIILIIL;
            }
        }, null, new ALambdaS893S0100000_9(this, 61), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIILLIIL;
            }
        }, null, new ALambdaS893S0100000_9(this, 62), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIIZILJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 63), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C418770GNk) obj).LJIL);
            }
        }, null, new ALambdaS893S0100000_9(this, 64), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 65), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJII;
            }
        }, null, new ALambdaS893S0100000_9(this, 66), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 67), 2, null);
        if (((Boolean) AigcTemplateLoadingAlphaEnable.LIZ.getValue()).booleanValue()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$25
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C418770GNk) obj).LIZIZ;
                }
            }, null, new ALambdaS893S0100000_9(this, 68), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C418770GNk) obj).LJIJJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 69), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene$initObserver$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C418770GNk) obj).LJIJJLI);
            }
        }, null, new ALambdaS893S0100000_9(this, 71), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (((Boolean) AICreationCreateProcessLoadingOpt.LIZ.getValue()).booleanValue()) {
            i = R.layout.__res_0x7f0d2eb3;
        } else {
            i = R.layout.__res_0x7f0d2eb1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (AICreationCancelInProgressTask.LIZIZ()) {
            FrameLayout frameLayout = new FrameLayout(inflater.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            frameLayout.addView(viewGroup);
            frameLayout.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb2, frameLayout, false));
            return frameLayout;
        }
        return viewGroup;
    }
}
