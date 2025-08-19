package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C19923512qc;
import X.C20231413zB;
import X.C303060BnZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.ACallableS427S0100000_40;
import Y.ACallableS9S0200100_40;
import Y.AContinuationS14S0100100_40;
import Y.AContinuationS685S0100000_40;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageActivity extends AmeSSActivity {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public String H;
    public LandingPageMiniAppInfo K;
    public View L;
    public float M;
    public float N;
    public NormalTitleBar b;
    public ImmersionBar c;
    public LinearLayout d;
    public LinearLayout e;
    public LinearLayout f;
    public ImageView g;
    public TextView h;
    public ImageView i;
    public TextView j;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f11244m;
    public ImageView n;
    public TextView o;
    public View q;
    public C19923512qc s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f11245t;
    public c u;
    public MiniAppLandingPageActivity$initRecyclerView$1$2 v;
    public boolean w;
    public SmartImageView x;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Rect k = new Rect();
    public final Rect l = new Rect();
    public final Rect p = new Rect();
    public final Rect r = new Rect();
    public final Rect y = new Rect();
    public DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType z = DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public final HomePageLandingParam f11243J = new HomePageLandingParam();

    public static final class a {
    }

    public static int Z3(boolean z, boolean z2) {
        return z ? z2 ? R.string.__res_0x7f115bbe : R.string.__res_0x7f115bf4 : z2 ? R.string.__res_0x7f115bb6 : R.string.__res_0x7f115ba7;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        c4(false);
        d4();
        a4();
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

    public final void a4() {
        BdpLogger.d("MiniApp_ProfileBaseActivity", "initCollectedData");
        Task.callInBackground(new ACallableS427S0100000_40(this, 14)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 0), Task.UI_THREAD_EXECUTOR);
    }

    public final void d4() {
        BdpLogger.d("MiniApp_ProfileBaseActivity", "initRecentUsedData");
        Task.callInBackground(new ACallableS427S0100000_40(this, 16)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C20231413zB.LJJIIJZLJL(this.F, System.currentTimeMillis() - this.G, this.f11243J);
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        C19923512qc c19923512qc = this.s;
        if (c19923512qc != null) {
            synchronized (c19923512qc) {
                c19923512qc.LJI.clear();
                ((ArrayList) c19923512qc.LIZIZ).clear();
                c19923512qc.LIZJ.clear();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.fir3.act.min111", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_activity_MiniAppLandingPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.fir3.act.min111", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_activity_MiniAppLandingPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        this.c = immersionBarWith;
        immersionBarWith.init();
    }

    public final void h4() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        SmartImageView smartImageView = this.x;
        if (smartImageView != null) {
            smartImageView.getGlobalVisibleRect(this.y);
        }
        LinearLayout linearLayout = this.f11244m;
        if (linearLayout != null) {
            linearLayout.getGlobalVisibleRect(this.p);
        }
        if (X3(this.y, this.p)) {
            if (!this.C) {
                C303060BnZ.LIZ(this);
                this.C = true;
            }
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613b3);
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f084752);
            }
            TextView textView = this.o;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f115bbe);
            }
        } else {
            this.C = false;
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613b1);
            ImageView imageView2 = this.n;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f084750);
            }
            TextView textView2 = this.o;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f115bf4);
            }
        }
        ImageView imageView3 = this.n;
        if (imageView3 != null) {
            imageView3.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    public final void j4() throws Resources.NotFoundException {
        boolean zIsCollected;
        LandingPageMiniAppInfo landingPageMiniAppInfo = this.K;
        if (landingPageMiniAppInfo != null) {
            zIsCollected = landingPageMiniAppInfo.isCollected();
        } else {
            zIsCollected = false;
        }
        SmartImageView smartImageView = this.x;
        if (smartImageView != null) {
            if (smartImageView.getVisibility() == 0) {
                SmartImageView smartImageView2 = this.x;
                if (smartImageView2 != null) {
                    smartImageView2.getGlobalVisibleRect(this.y);
                }
            } else {
                this.y.set(0, 0, 0, 0);
            }
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            linearLayout.getGlobalVisibleRect(this.k);
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 != null) {
            linearLayout2.getGlobalVisibleRect(this.l);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613b3);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0613b1);
        boolean zX3 = X3(this.y, this.l);
        int i = R.drawable.__res_0x7f08476d;
        if (zX3) {
            if (!this.B) {
                C303060BnZ.LIZ(this);
                this.B = true;
            }
            this.A = false;
            ImageView imageView = this.g;
            if (imageView != null) {
                if (!zIsCollected) {
                    i = R.drawable.__res_0x7f084751;
                }
                imageView.setImageResource(i);
            }
            TextView textView = this.h;
            if (textView != null) {
                textView.setText(Z3(zIsCollected, true));
            }
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f084750);
            }
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f115be7);
            }
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                imageView4.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            TextView textView4 = this.j;
            if (textView4 != null) {
                textView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                return;
            }
            return;
        }
        if (X3(this.y, this.k)) {
            if (!this.A) {
                C303060BnZ.LIZ(this);
                this.A = true;
            }
            this.B = false;
            ImageView imageView5 = this.g;
            if (imageView5 != null) {
                if (!zIsCollected) {
                    i = R.drawable.__res_0x7f08474d;
                }
                imageView5.setImageResource(i);
            }
            TextView textView5 = this.h;
            if (textView5 != null) {
                textView5.setText(Z3(zIsCollected, false));
            }
            ImageView imageView6 = this.g;
            if (imageView6 != null) {
                imageView6.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            TextView textView6 = this.h;
            if (textView6 != null) {
                textView6.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            ImageView imageView7 = this.i;
            if (imageView7 != null) {
                imageView7.setImageResource(R.drawable.__res_0x7f084752);
            }
            TextView textView7 = this.j;
            if (textView7 != null) {
                textView7.setText(R.string.__res_0x7f115bbd);
            }
            ImageView imageView8 = this.i;
            if (imageView8 != null) {
                imageView8.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            TextView textView8 = this.j;
            if (textView8 == null) {
                return;
            }
            textView8.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            return;
        }
        this.B = false;
        this.A = false;
        ImageView imageView9 = this.g;
        if (imageView9 != null) {
            if (!zIsCollected) {
                i = R.drawable.__res_0x7f08474d;
            }
            imageView9.setImageResource(i);
        }
        TextView textView9 = this.h;
        if (textView9 != null) {
            textView9.setText(Z3(zIsCollected, false));
        }
        ImageView imageView10 = this.g;
        if (imageView10 != null) {
            imageView10.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView10 = this.h;
        if (textView10 != null) {
            textView10.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        ImageView imageView11 = this.i;
        if (imageView11 != null) {
            imageView11.setImageResource(R.drawable.__res_0x7f084750);
        }
        TextView textView11 = this.j;
        if (textView11 != null) {
            textView11.setText(R.string.__res_0x7f115be7);
        }
        ImageView imageView12 = this.i;
        if (imageView12 != null) {
            imageView12.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView12 = this.j;
        if (textView12 != null) {
            textView12.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        LinearLayout linearLayout3 = this.d;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.requestLayout();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return Y3(motionEvent);
        }
        boolean zY3 = Y3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zY3;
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

    public final void c4(boolean z) {
        if (this.E) {
            return;
        }
        BdpLogger.d("MiniApp_ProfileBaseActivity", "initOrderListData");
        Task.callInBackground(new ACallableS427S0100000_40(this, 15)).continueWith(new e(System.currentTimeMillis(), z), Task.UI_THREAD_EXECUTOR);
    }

    public static final class e implements Continuation<MiniAppOrderListResponse, Void> {
        public final /* synthetic */ long b;
        public final /* synthetic */ boolean c;

        /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[PHI: r11
          0x00c5: PHI (r11v1 java.lang.Integer) = (r11v0 java.lang.Integer), (r11v4 java.lang.Integer) binds: [B:49:0x00c1, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // bolts.Continuation
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Void then(bolts.Task<com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse> r16) {
            /*
                r15 = this;
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity.this
                boolean r0 = r0.isViewValid()
                r6 = 0
                if (r0 == 0) goto L1c
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r1 = com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity.this
                boolean r0 = r1.w
                r14 = 1
                java.lang.String r2 = "MiniApp_ProfileBaseActivity"
                r3 = 0
                if (r0 == 0) goto L1d
                java.lang.Object[] r1 = new java.lang.Object[r14]
                java.lang.String r0 = "initRecentUsedData, item is dragging,give up refresh data"
                r1[r3] = r0
                com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            L1c:
                return r6
            L1d:
                long r7 = r15.b
                int r9 = r1.F
                java.lang.String r10 = "https://aweme.snssdk.com/aweme/v2/microapp/deep/relation/"
                if (r16 == 0) goto Lc0
                java.lang.Object r0 = r16.getResult()
                com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
                if (r0 == 0) goto Lc0
                int r0 = r0.status_code
                java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            L33:
                java.lang.Object r0 = r16.getResult()
                com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
                if (r0 == 0) goto Lc5
                java.lang.String r12 = r0.status_msg
            L3d:
                java.lang.Exception r13 = r16.getError()
            L41:
                X.C20231413zB.LJJII(r7, r9, r10, r11, r12, r13, r14)
                if (r16 == 0) goto Lcb
                java.lang.Object r1 = r16.getResult()
                com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse r1 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse) r1
                if (r1 == 0) goto Lcb
                int r0 = r1.status_code
                if (r0 != 0) goto Lcb
                java.util.List r5 = r1.getMicroAppOrders()
                if (r5 == 0) goto Lcb
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity.this
                X.12qc r4 = r0.s
                if (r4 == 0) goto L7e
                java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
                r4.LIZ = r0
                r0 = 4
                int r2 = r4.LIZJ(r0)
                r0 = -1
                if (r2 == r0) goto La6
                boolean r0 = r5.isEmpty()
                if (r0 == 0) goto L8c
                java.util.ArrayList<X.12qe> r0 = r4.LJI
                r0.remove(r2)
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c r0 = r4.LJII
                if (r0 == 0) goto L7e
                r0.notifyItemRemoved(r2)
            L7e:
                boolean r0 = r15.c
                if (r0 == 0) goto L1c
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity.this
                androidx.recyclerview.widget.RecyclerView r0 = r0.f11245t
                if (r0 == 0) goto L1c
                r0.scrollToPosition(r3)
                return r6
            L8c:
                java.util.ArrayList<X.12qe> r0 = r4.LJI
                java.lang.Object r1 = r0.get(r2)
                java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.OrderViewItem"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                X.12qb r1 = (X.C19923412qb) r1
                r1.getClass()
                r1.LIZIZ = r5
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c r0 = r4.LJII
                if (r0 == 0) goto L7e
                r0.notifyItemChanged(r2)
                goto L7e
            La6:
                boolean r0 = r5.isEmpty()
                if (r0 != 0) goto L7e
                java.util.ArrayList<X.12qe> r2 = r4.LJI
                X.12qb r1 = new X.12qb
                java.util.List<com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo> r0 = r4.LIZ
                r1.<init>(r0)
                r2.add(r3, r1)
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c r0 = r4.LJII
                if (r0 == 0) goto L7e
                r0.notifyItemInserted(r3)
                goto L7e
            Lc0:
                r11 = r6
                if (r16 == 0) goto Lc5
                goto L33
            Lc5:
                r12 = r6
                if (r16 != 0) goto L3d
                r13 = r6
                goto L41
            Lcb:
                java.lang.Object[] r1 = new java.lang.Object[r14]
                java.lang.String r0 = "load order list error"
                r1[r3] = r0
                com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity.e.then(bolts.Task):java.lang.Object");
        }

        public e(long j, boolean z) {
            this.b = j;
            this.c = z;
        }
    }

    public final boolean Y3(MotionEvent ev) throws Resources.NotFoundException {
        LinearLayout linearLayout;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter;
        List<LandingPageMiniAppInfo> list;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter2;
        List<LandingPageMiniAppInfo> list2;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter3;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.K != null) {
            if (ev.getAction() == 2) {
                float x = ev.getX() - this.M;
                float y = ev.getY() - this.N;
                if (this.z == DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED) {
                    j4();
                } else {
                    h4();
                }
                int i = (int) x;
                int i2 = (int) y;
                SmartImageView smartImageView = this.x;
                if (smartImageView != null) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin += i;
                    marginLayoutParams.topMargin += i2;
                    smartImageView.requestLayout();
                }
            } else if ((ev.getAction() == 1 || ev.getAction() == 3) && this.w) {
                LandingPageMiniAppInfo landingPageMiniAppInfo = this.K;
                if (landingPageMiniAppInfo != null) {
                    if (this.z == DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED) {
                        if (this.A) {
                            C20231413zB.LJJ(this.F, landingPageMiniAppInfo, landingPageMiniAppInfo.isCollected());
                            C19923512qc c19923512qc = this.s;
                            if (c19923512qc != null) {
                                synchronized (c19923512qc) {
                                    c cVar = c19923512qc.LJII;
                                    if (cVar != null && (draggableMiniAppRecyclerViewAdapter3 = cVar.n) != null && (iIndexOf = draggableMiniAppRecyclerViewAdapter3.b.indexOf(landingPageMiniAppInfo)) != -1) {
                                        draggableMiniAppRecyclerViewAdapter3.b.remove(iIndexOf);
                                        if (draggableMiniAppRecyclerViewAdapter3.b.isEmpty()) {
                                            int iLIZJ = c19923512qc.LIZJ(0);
                                            c19923512qc.LJI.remove(iLIZJ);
                                            c19923512qc.LJI.remove(iLIZJ);
                                            c cVar2 = c19923512qc.LJII;
                                            if (cVar2 != null) {
                                                cVar2.notifyItemRangeRemoved(iLIZJ, 2);
                                            }
                                        } else {
                                            draggableMiniAppRecyclerViewAdapter3.notifyItemRemoved(iIndexOf);
                                            if (draggableMiniAppRecyclerViewAdapter3.b.size() == 8) {
                                                int iLIZJ2 = c19923512qc.LIZJ(0);
                                                c cVar3 = c19923512qc.LJII;
                                                if (cVar3 != null) {
                                                    cVar3.notifyItemChanged(iLIZJ2);
                                                }
                                            }
                                        }
                                    }
                                }
                                c cVar4 = c19923512qc.LJII;
                                if (cVar4 != null && (draggableMiniAppRecyclerViewAdapter2 = cVar4.n) != null && (list2 = draggableMiniAppRecyclerViewAdapter2.b) != null && list2.size() == 10) {
                                    BdpLogger.d("MiniApp_ProfileBaseActivity", "delayUpdateRecentUsedData");
                                    Task<Void> taskDelay = Task.delay(200L);
                                    Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
                                    Task<TContinuationResult> taskContinueWith = taskDelay.continueWith(new AContinuationS685S0100000_40(this, 6), Task.BACKGROUND_EXECUTOR);
                                    Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
                                    taskContinueWith.continueWith(new AContinuationS685S0100000_40(this, 7), Task.UI_THREAD_EXECUTOR);
                                }
                            }
                            Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), this, 2));
                        } else if (this.B) {
                            if (landingPageMiniAppInfo.isCollected()) {
                                C20231413zB.LJIJJLI(this.F, landingPageMiniAppInfo, true);
                                C19923512qc c19923512qc2 = this.s;
                                if (c19923512qc2 != null) {
                                    c19923512qc2.LIZLLL(landingPageMiniAppInfo);
                                    c cVar5 = c19923512qc2.LJII;
                                    if (cVar5 != null && (draggableMiniAppRecyclerViewAdapter = cVar5.o) != null && (list = draggableMiniAppRecyclerViewAdapter.b) != null && list.size() == 10) {
                                        BdpLogger.d("MiniApp_ProfileBaseActivity", "delayUpdateCollectedData");
                                        Task<Void> taskDelay2 = Task.delay(200L);
                                        Intrinsics.checkNotNullExpressionValue(taskDelay2, "delay(...)");
                                        Task<TContinuationResult> taskContinueWith2 = taskDelay2.continueWith(new AContinuationS685S0100000_40(this, 4), Task.BACKGROUND_EXECUTOR);
                                        Intrinsics.checkNotNullExpressionValue(taskContinueWith2, "continueWith(...)");
                                        taskContinueWith2.continueWith(new AContinuationS685S0100000_40(this, 5), Task.UI_THREAD_EXECUTOR);
                                    }
                                }
                                Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), this, 1));
                                landingPageMiniAppInfo.setCollected(false);
                            } else {
                                C20231413zB.LJIL(this.F, landingPageMiniAppInfo);
                                C19923512qc c19923512qc3 = this.s;
                                if (c19923512qc3 != null) {
                                    c19923512qc3.LIZ(landingPageMiniAppInfo);
                                }
                                Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), this, 0));
                                landingPageMiniAppInfo.setCollected(true);
                            }
                            C19923512qc c19923512qc4 = this.s;
                            if (c19923512qc4 != null) {
                                c19923512qc4.LJFF(landingPageMiniAppInfo);
                            }
                        }
                    } else if (this.C) {
                        C20231413zB.LJIJJLI(this.F, landingPageMiniAppInfo, false);
                        C19923512qc c19923512qc5 = this.s;
                        if (c19923512qc5 != null) {
                            c19923512qc5.LIZLLL(landingPageMiniAppInfo);
                        }
                        Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), this, 1));
                        landingPageMiniAppInfo.setCollected(false);
                    }
                }
                SmartImageView smartImageView2 = this.x;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(8);
                }
                if (this.z == DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED) {
                    linearLayout = this.d;
                } else {
                    linearLayout = this.f11244m;
                }
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f010070);
                animationLoadAnimation.setAnimationListener(new h(linearLayout));
                if (linearLayout != null) {
                    linearLayout.startAnimation(animationLoadAnimation);
                }
                this.w = false;
                this.K = null;
                View view = this.L;
                if (view != null) {
                    view.setVisibility(0);
                }
                this.L = null;
                h4();
                j4();
            }
        }
        this.M = ev.getX();
        this.N = ev.getY();
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity$initRecyclerView$1$2] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        int i;
        String name = MiniAppLandingPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d011b);
        try {
            String stringExtra = getIntent().getStringExtra("enter_from");
            if (stringExtra != null) {
                i = Integer.parseInt(stringExtra);
            } else {
                i = 0;
            }
            objCreateFailure = Integer.valueOf(i);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.fir3.act.min111", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_activity_MiniAppLandingPageActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        this.F = ((Number) objCreateFailure).intValue();
        this.H = getIntent().getStringExtra("sub_micro_app_id");
        String stringExtra2 = getIntent().getStringExtra("log_extra");
        String str = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.I = stringExtra2;
        HomePageLandingParam homePageLandingParam = this.f11243J;
        String stringExtra3 = getIntent().getStringExtra("homepage_enter_from");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        homePageLandingParam.setHomepageEnterFrom(stringExtra3);
        HomePageLandingParam homePageLandingParam2 = this.f11243J;
        String stringExtra4 = getIntent().getStringExtra("homepage_enter_method");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        homePageLandingParam2.setHomepageEnterMethod(stringExtra4);
        HomePageLandingParam homePageLandingParam3 = this.f11243J;
        String stringExtra5 = getIntent().getStringExtra("homepage_entrance_status");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        homePageLandingParam3.setHomepageEntranceStatus(stringExtra5);
        HomePageLandingParam homePageLandingParam4 = this.f11243J;
        String stringExtra6 = getIntent().getStringExtra("homepage_group_id");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        homePageLandingParam4.setHomepageGroupId(stringExtra6);
        HomePageLandingParam homePageLandingParam5 = this.f11243J;
        String stringExtra7 = getIntent().getStringExtra("homepage_biz_id");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        homePageLandingParam5.setHomepageBizId(stringExtra7);
        HomePageLandingParam homePageLandingParam6 = this.f11243J;
        String stringExtra8 = getIntent().getStringExtra("homepage_component_id");
        if (stringExtra8 != null) {
            str = stringExtra8;
        }
        homePageLandingParam6.setHomepageComponentId(str);
        if (getIntent().getStringExtra("no_banner") != null) {
            z = true;
        } else {
            z = false;
        }
        this.D = z;
        if (getIntent().getStringExtra("no_order") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = z2;
        View viewFindViewById = findViewById(R.id.q_t_res_0x7f0a7270);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = (NormalTitleBar) viewFindViewById;
        this.q = findViewById(R.id.q_s_res_0x7f0a726f);
        this.f11245t = (RecyclerView) findViewById(R.id.q_r_res_0x7f0a726e);
        this.x = (SmartImageView) findViewById(R.id.q_q_res_0x7f0a726d);
        this.d = (LinearLayout) _$_findCachedViewById(R.id.q_d_res_0x7f0a7288);
        this.e = (LinearLayout) _$_findCachedViewById(R.id.q_l_res_0x7f0a7290);
        this.f = (LinearLayout) _$_findCachedViewById(R.id.q_h_res_0x7f0a7264);
        this.f11244m = (LinearLayout) _$_findCachedViewById(R.id.q_h_res_0x7f0a728c);
        this.g = (ImageView) _$_findCachedViewById(R.id.q_i_res_0x7f0a7265);
        this.h = (TextView) _$_findCachedViewById(R.id.q_j_res_0x7f0a7266);
        this.i = (ImageView) _$_findCachedViewById(R.id.q_m_res_0x7f0a7291);
        this.j = (TextView) _$_findCachedViewById(R.id.q_n_res_0x7f0a7292);
        this.n = (ImageView) _$_findCachedViewById(R.id.q_i_res_0x7f0a728d);
        this.o = (TextView) _$_findCachedViewById(R.id.q_j_res_0x7f0a728e);
        NormalTitleBar normalTitleBar = this.b;
        NormalTitleBar normalTitleBar2 = null;
        if (normalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitleBar");
            normalTitleBar = null;
        }
        normalTitleBar.getEndBtn().setContentDescription(getString(R.string.__res_0x7f115bdb));
        NormalTitleBar normalTitleBar3 = this.b;
        if (normalTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitleBar");
            normalTitleBar3 = null;
        }
        TimonTransmit.android_view_View_post(normalTitleBar3, new r(this));
        NormalTitleBar normalTitleBar4 = this.b;
        if (normalTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitleBar");
            normalTitleBar4 = null;
        }
        ImageView startBtn = normalTitleBar4.getStartBtn();
        if (startBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, new ACListenerS40S0100000_2(this, 3140));
        }
        NormalTitleBar normalTitleBar5 = this.b;
        if (normalTitleBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitleBar");
        } else {
            normalTitleBar2 = normalTitleBar5;
        }
        ImageView endBtn = normalTitleBar2.getEndBtn();
        if (endBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endBtn, new ACListenerS53S0100000_16(this, 85));
        }
        View view = this.q;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        this.s = new C19923512qc();
        RecyclerView recyclerView = this.f11245t;
        if (recyclerView != 0) {
            C19923512qc c19923512qc = this.s;
            Intrinsics.checkNotNull(c19923512qc);
            c cVar = new c(this, c19923512qc, new o(this), this.F, this.I, this.f11243J);
            this.u = cVar;
            C19923512qc c19923512qc2 = this.s;
            if (c19923512qc2 != null) {
                Intrinsics.checkNotNull(cVar);
                c19923512qc2.LJII = cVar;
            }
            ?? r0 = new GridLayoutManager() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity$initRecyclerView$1$2
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return !this.a.w;
                }

                {
                    super(this.a, 2);
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (IndexOutOfBoundsException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.fir3.act.MiniAppLandingPageActivity$initRecyclerView$1$2", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    }
                }
            };
            this.v = r0;
            recyclerView.setLayoutManager(r0);
            recyclerView.setAdapter(this.u);
            MiniAppLandingPageActivity$initRecyclerView$1$2 miniAppLandingPageActivity$initRecyclerView$1$2 = this.v;
            if (miniAppLandingPageActivity$initRecyclerView$1$2 != null) {
                miniAppLandingPageActivity$initRecyclerView$1$2.setSpanSizeLookup(new p(this));
            }
            recyclerView.addItemDecoration(new q(this, (int) getResources().getDimension(R.dimen.__res_0x7f070822), (int) getResources().getDimension(R.dimen.__res_0x7f070821)));
        }
        c4(true);
        d4();
        a4();
        if (!this.D) {
            BdpLogger.d("MiniApp_ProfileBaseActivity", "initBannerListData");
            Task.callInBackground(new ACallableS427S0100000_40(this, 17)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 2), Task.UI_THREAD_EXECUTOR);
        }
        BdpLogger.d("MiniApp_ProfileBaseActivity", "initExpandModuleListData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskCallInBackground = Task.callInBackground(new ACallableS427S0100000_40(this, 18));
        AContinuationS14S0100100_40 aContinuationS14S0100100_40 = new AContinuationS14S0100100_40(jCurrentTimeMillis, this, 3);
        Executor executor = Task.UI_THREAD_EXECUTOR;
        taskCallInBackground.continueWith(aContinuationS14S0100100_40, executor);
        Task.callInBackground(new ACallableS427S0100000_40(this, 19)).continueWith(new AContinuationS14S0100100_40(System.currentTimeMillis(), this, 4), executor);
        this.G = System.currentTimeMillis();
        C20231413zB.LJJIIJ(this.F, 1, this.f11243J);
    }

    public final boolean X3(Rect rect, Rect rect2) {
        int iHeight = rect.bottom - (rect.height() / 2);
        int iWidth = rect.right - (rect.width() / 2);
        if (iHeight >= rect2.top && iHeight <= rect2.bottom && iWidth >= rect2.left && iWidth <= rect2.right) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MiniAppLandingPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
