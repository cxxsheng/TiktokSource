package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity;

import X.AbstractC1401105Tq;
import X.C0XH9;
import X.C1017930cUG;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19922012qN;
import X.C20227113yU;
import X.C20228813yl;
import X.C20231413zB;
import X.C303060BnZ;
import X.InterfaceC1017920cUF;
import X.InterfaceC20287414Jp;
import X.InterfaceC817150Vuo;
import Y.ACallableS133S0200000_40;
import Y.ACallableS427S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MiniAppMorePageActivity extends AmeSSActivity implements C0XH9<LandingPageMiniAppInfo>, DraggableRecyclerView.b, InterfaceC1017920cUF {
    public ImageView A;
    public boolean B;
    public boolean C;
    public BaseListPresenter<C19922012qN> F;
    public NormalTitleBar a;
    public ImmersionBar b;
    public View c;
    public C20227113yU e;
    public DraggableRecyclerView f;
    public LoadMoreAdapter<RecyclerView.ViewHolder> g;
    public com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b h;
    public MiniAppMorePageActivity$initRecyclerView$1$2 i;
    public boolean j;
    public View n;
    public DmtTextView o;
    public SimpleDraweeView p;
    public View q;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f11248t;
    public int u;
    public View v;
    public View w;
    public TextView x;
    public ImageView y;
    public TextView z;
    public final Rect d = new Rect();
    public final Rect k = new Rect();
    public final Rect l = new Rect();

    /* renamed from: m, reason: collision with root package name */
    public final Rect f11247m = new Rect();
    public final Rect r = new Rect();
    public final Rect D = new Rect();
    public final Rect E = new Rect();
    public boolean G = true;
    public int H = 1;
    public String I = "";

    public static final class a {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<LandingPageMiniAppInfo> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    public static final class c implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ b.d a;

        public c(b.d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.itemView.setClickable(true);
            this.a.itemView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        BaseListPresenter<C19922012qN> baseListPresenter = this.F;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        return baseListPresenter.getModel().d;
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        BaseListPresenter<C19922012qN> baseListPresenter = this.F;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        baseListPresenter.sendRequest(1);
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

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter<C19922012qN> baseListPresenter = this.F;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        baseListPresenter.sendRequest(4);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
        C20227113yU c20227113yU = this.e;
        if (c20227113yU != null) {
            c20227113yU.LJIIIZ(new ArrayList<>());
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.g;
        if (loadMoreAdapter2 != null) {
            loadMoreAdapter2.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        if (hasMore()) {
            LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
            if (loadMoreAdapter != null) {
                loadMoreAdapter.LLLLJI(1);
                return;
            }
            return;
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.g;
        if (loadMoreAdapter2 == null) {
            return;
        }
        loadMoreAdapter2.LLLLJI(0);
    }

    public static final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ DraggableRecyclerView a;
        public final /* synthetic */ ArrayList<C20228813yl> b;
        public final /* synthetic */ MiniAppMorePageActivity c;

        public b(DraggableRecyclerView draggableRecyclerView, ArrayList<C20228813yl> arrayList, MiniAppMorePageActivity miniAppMorePageActivity) {
            this.a = draggableRecyclerView;
            this.b = arrayList;
            this.c = miniAppMorePageActivity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int itemCount;
            MiniAppMorePageActivity$initRecyclerView$1$2 miniAppMorePageActivity$initRecyclerView$1$2;
            if (this.a.computeVerticalScrollRange() >= this.a.getHeight()) {
                this.b.add(com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b.j);
                MiniAppMorePageActivity miniAppMorePageActivity = this.c;
                com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b bVar = miniAppMorePageActivity.h;
                if (bVar != null) {
                    ArrayList<C20228813yl> arrayList = this.b;
                    C20227113yU c20227113yU = miniAppMorePageActivity.e;
                    if (c20227113yU != null) {
                        c20227113yU.LJIIIZ(arrayList);
                    }
                    if (miniAppMorePageActivity.u < bVar.getItemCount()) {
                        itemCount = miniAppMorePageActivity.u;
                    } else {
                        itemCount = bVar.getItemCount();
                    }
                    if (miniAppMorePageActivity.f11248t > 0 && (miniAppMorePageActivity$initRecyclerView$1$2 = miniAppMorePageActivity.i) != null) {
                        miniAppMorePageActivity$initRecyclerView$1$2.scrollToPosition(itemCount);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.b;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        BaseListPresenter<C19922012qN> baseListPresenter = this.F;
        BaseListPresenter<C19922012qN> baseListPresenter2 = null;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter = null;
        }
        baseListPresenter.unBindModel();
        BaseListPresenter<C19922012qN> baseListPresenter3 = this.F;
        if (baseListPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            baseListPresenter2 = baseListPresenter3;
        }
        baseListPresenter2.unBindView();
        C20227113yU c20227113yU = this.e;
        if (c20227113yU != null) {
            synchronized (c20227113yU) {
                c20227113yU.LIZ.clear();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        this.b = immersionBarWith;
        immersionBarWith.init();
    }

    public final void Y3() {
        TextView textView = this.z;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteText");
            textView = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        ImageView imageView2 = this.A;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
            imageView2 = null;
        }
        DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        TextView textView2 = this.x;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectText");
            textView2 = null;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
        } else {
            imageView = imageView3;
        }
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
    }

    public final void a4() {
        TextView textView = this.z;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteText");
            textView = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        ImageView imageView2 = this.A;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
            imageView2 = null;
        }
        DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        TextView textView2 = this.x;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectText");
            textView2 = null;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0613b0));
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
        } else {
            imageView = imageView3;
        }
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0613b0));
    }

    public final void c4() {
        TextView textView = this.z;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteText");
            textView = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0613b0));
        ImageView imageView2 = this.A;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
            imageView2 = null;
        }
        DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0613b0));
        TextView textView2 = this.x;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectText");
            textView2 = null;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
        } else {
            imageView = imageView3;
        }
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0605b0));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        int iFindFirstVisibleItemPosition;
        super.onStop();
        MiniAppMorePageActivity$initRecyclerView$1$2 miniAppMorePageActivity$initRecyclerView$1$2 = this.i;
        int iFindLastVisibleItemPosition = 0;
        if (miniAppMorePageActivity$initRecyclerView$1$2 != null) {
            iFindFirstVisibleItemPosition = miniAppMorePageActivity$initRecyclerView$1$2.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        this.f11248t = iFindFirstVisibleItemPosition;
        MiniAppMorePageActivity$initRecyclerView$1$2 miniAppMorePageActivity$initRecyclerView$1$22 = this.i;
        if (miniAppMorePageActivity$initRecyclerView$1$22 != null) {
            iFindLastVisibleItemPosition = miniAppMorePageActivity$initRecyclerView$1$22.findLastVisibleItemPosition();
        }
        this.u = iFindLastVisibleItemPosition;
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.sec7.act.MiniAppMorePageActivity", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_MiniAppMorePageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.sec7.act.MiniAppMorePageActivity", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_MiniAppMorePageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.b
    public final boolean LLZILL(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.b
    public final void s(RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof b.d) {
            Z3((b.d) viewHolder);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.b
    public final void LJLJI(final RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof b.d) {
            if (Intrinsics.areEqual(this.k, this.l)) {
                BdpLogger.i("MiniAppMorePageActivity", "item not move any more,should clearView");
                DraggableRecyclerView draggableRecyclerView = this.f;
                if (draggableRecyclerView != null) {
                    draggableRecyclerView.b = false;
                    draggableRecyclerView.c = null;
                }
                TimonTransmit.android_view_View_postDelayed(viewHolder.itemView, new Runnable() { // from class: X.13yX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.a.Z3((b.d) viewHolder);
                    }
                }, 500L);
            }
            if (this.s && this.C) {
                viewHolder.itemView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.b
    public final void LLLLILI(RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
        C20228813yl c20228813ylLIZJ;
        boolean zIsCollected;
        Uri imageUri;
        LandingPageMiniAppInfo landingPageMiniAppInfo;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof b.d) {
            this.j = true;
            b.d dVar = (b.d) viewHolder;
            int adapterPosition = dVar.getAdapterPosition();
            C20227113yU c20227113yU = this.e;
            ImageView imageView = null;
            TextView textView = null;
            ImageView imageView2 = null;
            if (c20227113yU != null) {
                c20228813ylLIZJ = c20227113yU.LIZJ(adapterPosition);
            } else {
                c20228813ylLIZJ = null;
            }
            if (c20228813ylLIZJ != null && (landingPageMiniAppInfo = c20228813ylLIZJ.LIZIZ) != null) {
                zIsCollected = landingPageMiniAppInfo.isCollected();
            } else {
                zIsCollected = false;
            }
            DmtTextView dmtTextView = dVar.b;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(4);
            }
            dVar.itemView.animate().alpha(0.1f).start();
            dVar.itemView.getGlobalVisibleRect(this.l);
            dVar.itemView.getGlobalVisibleRect(this.k);
            SmartImageView smartImageView = dVar.a;
            if (smartImageView != null) {
                smartImageView.getGlobalVisibleRect(this.f11247m);
            }
            View view = this.n;
            if (view != null) {
                view.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = this.k.width();
                marginLayoutParams.height = this.k.height();
                Rect rect = this.k;
                marginLayoutParams.topMargin = rect.top;
                marginLayoutParams.leftMargin = rect.left;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                view.animate().scaleX(1.2f).scaleY(1.2f).alpha(0.8f).start();
                SimpleDraweeView simpleDraweeView = this.p;
                if (simpleDraweeView != null) {
                    SmartImageView smartImageView2 = dVar.a;
                    if (smartImageView2 != null) {
                        imageUri = smartImageView2.getImageUri();
                    } else {
                        imageUri = null;
                    }
                    simpleDraweeView.setImageURI(imageUri);
                }
                DmtTextView dmtTextView2 = this.o;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                view.requestLayout();
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f01006f);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.13yZ
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    View view2 = this.a.q;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
            });
            View view2 = this.q;
            if (view2 != null) {
                view2.startAnimation(animationLoadAnimation);
            }
            if (!this.G) {
                View view3 = this.v;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCollect");
                    view3 = null;
                }
                view3.setVisibility(8);
                TextView textView2 = this.z;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                } else {
                    textView = textView2;
                }
                textView.setText(getString(R.string.__res_0x7f115bb1));
            } else {
                View view4 = this.v;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCollect");
                    view4 = null;
                }
                view4.setVisibility(0);
                if (zIsCollected) {
                    TextView textView3 = this.x;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectText");
                        textView3 = null;
                    }
                    textView3.setText(getString(R.string.__res_0x7f115bb1));
                    ImageView imageView3 = this.y;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                    } else {
                        imageView2 = imageView3;
                    }
                    imageView2.setImageResource(R.drawable.__res_0x7f08476d);
                } else {
                    TextView textView4 = this.x;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectText");
                        textView4 = null;
                    }
                    textView4.setText(getString(R.string.__res_0x7f115bac));
                    ImageView imageView4 = this.y;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                    } else {
                        imageView = imageView4;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f08474d);
                }
            }
            Y3();
            C303060BnZ.LIZ(this);
            viewHolder.itemView.setClickable(false);
            int adapterPosition2 = viewHolder.getAdapterPosition();
            C20227113yU c20227113yU2 = this.e;
            if (c20227113yU2 != null) {
                c20227113yU2.LIZJ(adapterPosition2);
            }
        }
    }

    public final void Z3(b.d dVar) throws Resources.NotFoundException {
        C20228813yl c20228813ylLIZJ;
        if (this.j) {
            this.j = false;
            dVar.itemView.setAlpha(1.0f);
            DmtTextView dmtTextView = dVar.b;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            TimonTransmit.android_view_View_postDelayed(dVar.itemView, new c(dVar), 500L);
            View view = this.n;
            if (view != null) {
                view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).start();
                view.setVisibility(8);
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f010070);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.13yY
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    View view2 = this.a.q;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            });
            View view2 = this.q;
            if (view2 != null) {
                view2.startAnimation(animationLoadAnimation);
            }
            int layoutPosition = dVar.getLayoutPosition();
            C20227113yU c20227113yU = this.e;
            if (c20227113yU != null && (c20228813ylLIZJ = c20227113yU.LIZJ(layoutPosition)) != null) {
                if (this.C) {
                    C20227113yU c20227113yU2 = this.e;
                    if (c20227113yU2 != null) {
                        synchronized (c20227113yU2) {
                            if (!c20227113yU2.LIZIZ(layoutPosition)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("removeItem,indexOutOfBounds,position = ");
                                sb.append(layoutPosition);
                                sb.append(" , size = ");
                                sb.append(c20227113yU2.LIZ.size());
                                BdpLogger.e("MiniAppMorePageModel", StringBuilderCache.release(sb));
                            } else {
                                C20228813yl c20228813ylRemove = c20227113yU2.LIZ.remove(layoutPosition);
                                Intrinsics.checkNotNullExpressionValue(c20228813ylRemove, "removeAt(...)");
                                c20227113yU2.LJIIIIZZ(layoutPosition);
                                c20227113yU2.LIZLLL(c20228813ylRemove);
                            }
                        }
                    }
                    if (this.G) {
                        LandingPageMiniAppInfo landingPageMiniAppInfo = c20228813ylLIZJ.LIZIZ;
                        Intrinsics.checkNotNull(landingPageMiniAppInfo);
                        Task.callInBackground(new ACallableS427S0100000_40(landingPageMiniAppInfo, 35));
                        C20231413zB.LJJ(this.H, landingPageMiniAppInfo, landingPageMiniAppInfo.isCollected());
                    } else {
                        LandingPageMiniAppInfo landingPageMiniAppInfo2 = c20228813ylLIZJ.LIZIZ;
                        if (landingPageMiniAppInfo2 != null) {
                            landingPageMiniAppInfo2.setCollected(false);
                        }
                        C20227113yU c20227113yU3 = this.e;
                        if (c20227113yU3 != null) {
                            c20227113yU3.LJFF(layoutPosition);
                        }
                        LandingPageMiniAppInfo landingPageMiniAppInfo3 = c20228813ylLIZJ.LIZIZ;
                        Intrinsics.checkNotNull(landingPageMiniAppInfo3);
                        Task.callInBackground(new ACallableS133S0200000_40(landingPageMiniAppInfo3, this, 6));
                    }
                    this.C = false;
                    return;
                }
                if (this.B) {
                    LandingPageMiniAppInfo landingPageMiniAppInfo4 = c20228813ylLIZJ.LIZIZ;
                    if (landingPageMiniAppInfo4 != null && landingPageMiniAppInfo4.isCollected()) {
                        LandingPageMiniAppInfo landingPageMiniAppInfo5 = c20228813ylLIZJ.LIZIZ;
                        if (landingPageMiniAppInfo5 != null) {
                            landingPageMiniAppInfo5.setCollected(false);
                        }
                        C20227113yU c20227113yU4 = this.e;
                        if (c20227113yU4 != null) {
                            c20227113yU4.LJFF(layoutPosition);
                        }
                        LandingPageMiniAppInfo landingPageMiniAppInfo6 = c20228813ylLIZJ.LIZIZ;
                        Intrinsics.checkNotNull(landingPageMiniAppInfo6);
                        Task.callInBackground(new ACallableS133S0200000_40(landingPageMiniAppInfo6, this, 6));
                    } else {
                        LandingPageMiniAppInfo landingPageMiniAppInfo7 = c20228813ylLIZJ.LIZIZ;
                        if (landingPageMiniAppInfo7 != null) {
                            landingPageMiniAppInfo7.setCollected(true);
                        }
                        C20227113yU c20227113yU5 = this.e;
                        if (c20227113yU5 != null) {
                            c20227113yU5.LIZ(layoutPosition);
                        }
                        LandingPageMiniAppInfo landingPageMiniAppInfo8 = c20228813ylLIZJ.LIZIZ;
                        Intrinsics.checkNotNull(landingPageMiniAppInfo8);
                        Task.callInBackground(new ACallableS133S0200000_40(landingPageMiniAppInfo8, this, 5));
                    }
                    this.B = false;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity$initRecyclerView$1$2] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        DmtTextView titleView;
        int i;
        ImageView endBtn;
        String name = MiniAppMorePageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d011e);
        int i2 = 1001;
        if (getIntent().getIntExtra("model_code", 1001) == 1001) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        this.H = getIntent().getIntExtra("from_source", 1);
        String stringExtra = getIntent().getStringExtra("log_extra");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.I = stringExtra;
        BaseListPresenter<C19922012qN> baseListPresenter = new BaseListPresenter<>();
        this.F = baseListPresenter;
        if (!this.G) {
            i2 = 1002;
        }
        baseListPresenter.bindModel(new C19922012qN(i2, this.H));
        BaseListPresenter<C19922012qN> baseListPresenter2 = this.F;
        BaseListPresenter<C19922012qN> baseListPresenter3 = null;
        if (baseListPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            baseListPresenter2 = null;
        }
        baseListPresenter2.LJJ(this);
        this.a = (NormalTitleBar) findViewById(R.id.q_g_res_0x7f0a728b);
        this.c = findViewById(R.id.q_8_res_0x7f0a727f);
        this.f = (DraggableRecyclerView) findViewById(R.id.q_e_res_0x7f0a7289);
        this.q = findViewById(R.id.q_9_res_0x7f0a7280);
        View viewFindViewById = findViewById(R.id.q___res_0x7f0a7281);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.v = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.q___res_0x7f0a7284);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.w = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.q___res_0x7f0a7283);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.x = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q___res_0x7f0a7282);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.y = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q_b_res_0x7f0a7286);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.z = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.q_a_res_0x7f0a7285);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.A = (ImageView) viewFindViewById6;
        this.n = findViewById(R.id.q_f_res_0x7f0a728a);
        this.p = (SimpleDraweeView) findViewById(R.id.q_n_res_0x7f0a726a);
        this.o = (DmtTextView) findViewById(R.id.q_3_res_0x7f0a727a);
        NormalTitleBar normalTitleBar = this.a;
        if (normalTitleBar != null && (endBtn = normalTitleBar.getEndBtn()) != null) {
            endBtn.setContentDescription(getString(R.string.__res_0x7f115bdb));
        }
        NormalTitleBar normalTitleBar2 = this.a;
        if (normalTitleBar2 != null) {
            TimonTransmit.android_view_View_post(normalTitleBar2, new Runnable() { // from class: X.13v9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    NormalTitleBar normalTitleBar3 = this.a.a;
                    if (normalTitleBar3 != null) {
                        normalTitleBar3.getGlobalVisibleRect(rect);
                    }
                    this.a.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getGlobalVisibleRect(this.a.d);
                }
            });
        }
        NormalTitleBar normalTitleBar3 = this.a;
        if (normalTitleBar3 != null) {
            normalTitleBar3.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.13yd
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.finish();
                    this.a.overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    int i3;
                    MiniAppMorePageActivity miniAppMorePageActivity = this.a;
                    b bVar = miniAppMorePageActivity.h;
                    if (bVar != null) {
                        boolean z2 = miniAppMorePageActivity.G;
                        Intent intent = new Intent(bVar.a, (Class<?>) SearchPageActivity.class);
                        if (!z2) {
                            i3 = 2;
                        } else {
                            i3 = 3;
                        }
                        intent.putExtra("search_range", i3);
                        intent.putExtra("enter_from", bVar.c);
                        intent.putExtra("log_extra", bVar.d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(bVar.a, intent);
                        Context context = bVar.a;
                        if (context instanceof Activity) {
                            ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
                        }
                    }
                    C20231413zB.LJIIZILJ(this.a.H);
                }
            });
        }
        NormalTitleBar normalTitleBar4 = this.a;
        if (normalTitleBar4 != null && (titleView = normalTitleBar4.getTitleView()) != null) {
            if (this.G) {
                i = R.string.__res_0x7f115be5;
            } else {
                i = R.string.__res_0x7f115bae;
            }
            titleView.setText(getString(i));
        }
        View view = this.c;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        this.e = new C20227113yU();
        DraggableRecyclerView draggableRecyclerView = this.f;
        if (draggableRecyclerView != 0) {
            C20227113yU c20227113yU = this.e;
            Intrinsics.checkNotNull(c20227113yU);
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b bVar = new com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b(this, c20227113yU, this.H, this.I, null, true, null);
            this.h = bVar;
            C20227113yU c20227113yU2 = this.e;
            if (c20227113yU2 != null) {
                Intrinsics.checkNotNull(bVar);
                c20227113yU2.LIZIZ = bVar;
                c20227113yU2.LIZJ = draggableRecyclerView;
            }
            this.g = LoadMoreAdapter.LLLLIL(this.h, new InterfaceC20287414Jp() { // from class: X.14Jj
                @Override // X.InterfaceC20287414Jp
                public final AbstractC20287314Jo LIZ(ViewGroup viewGroup) {
                    return new C20287014Jl(new C04AU(this.LIZ));
                }
            });
            ?? r0 = new GridLayoutManager() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity$initRecyclerView$1$2
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return !this.a.j;
                }

                {
                    super(this.a, 4);
                }
            };
            this.i = r0;
            draggableRecyclerView.setLayoutManager(r0);
            draggableRecyclerView.setAdapter(this.g);
            draggableRecyclerView.setOnDragDropListener(this);
            draggableRecyclerView.setOnFlingListener(new C1017930cUG(this.f, this));
            MiniAppMorePageActivity$initRecyclerView$1$2 miniAppMorePageActivity$initRecyclerView$1$2 = this.i;
            if (miniAppMorePageActivity$initRecyclerView$1$2 != null) {
                miniAppMorePageActivity$initRecyclerView$1$2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.13yW
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i3) {
                        Integer numValueOf;
                        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.LIZ.g;
                        if (loadMoreAdapter != null && (numValueOf = Integer.valueOf(loadMoreAdapter.getItemViewType(i3))) != null && numValueOf.intValue() == 0) {
                            return 1;
                        }
                        return 4;
                    }
                });
            }
            draggableRecyclerView.addItemDecoration(new AbstractC1401105Tq() { // from class: X.13yV
                {
                    super(this.g);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
                @Override // X.AbstractC1401105Tq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int LIZLLL(android.view.View r4, androidx.recyclerview.widget.RecyclerView r5) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        int r2 = r5.getChildAdapterPosition(r4)
                        com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity r0 = r3.g
                        com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b r0 = r0.h
                        if (r0 == 0) goto L1f
                        int r1 = r0.getItemViewType(r2)
                        r0 = 1
                        if (r1 != r0) goto L1f
                    L1b:
                        r1 = -1
                        if (r0 == 0) goto L21
                        return r1
                    L1f:
                        r0 = 0
                        goto L1b
                    L21:
                        if (r2 < 0) goto L32
                        com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity r0 = r3.g
                        X.13yU r0 = r0.e
                        if (r0 == 0) goto L32
                        java.util.ArrayList<X.13yl> r0 = r0.LIZ
                        int r0 = r0.size()
                        if (r2 >= r0) goto L32
                        return r2
                    L32:
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20227213yV.LIZLLL(android.view.View, androidx.recyclerview.widget.RecyclerView):int");
                }
            });
        }
        BaseListPresenter<C19922012qN> baseListPresenter4 = this.F;
        if (baseListPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            baseListPresenter3 = baseListPresenter4;
        }
        baseListPresenter3.sendRequest(1);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.b
    public final void LJLL(RecyclerView.ViewHolder viewHolder) {
        C20228813yl c20228813ylLIZJ;
        String string;
        String string2;
        String string3;
        LandingPageMiniAppInfo landingPageMiniAppInfo;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof b.d) {
            b.d dVar = (b.d) viewHolder;
            dVar.itemView.getGlobalVisibleRect(this.k);
            SmartImageView smartImageView = dVar.a;
            if (smartImageView != null) {
                smartImageView.getGlobalVisibleRect(this.f11247m);
            }
            View view = this.n;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Rect rect = this.k;
                marginLayoutParams.topMargin = rect.top;
                marginLayoutParams.leftMargin = rect.left;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                view.requestLayout();
            }
            View view2 = this.q;
            if (view2 != null) {
                view2.getGlobalVisibleRect(this.r);
            }
            boolean z = this.s;
            this.s = X3(this.f11247m, this.r);
            int adapterPosition = viewHolder.getAdapterPosition();
            C20227113yU c20227113yU = this.e;
            ImageView imageView = null;
            if (c20227113yU != null) {
                c20228813ylLIZJ = c20227113yU.LIZJ(adapterPosition);
            } else {
                c20228813ylLIZJ = null;
            }
            boolean zIsCollected = false;
            if (c20228813ylLIZJ != null && (landingPageMiniAppInfo = c20228813ylLIZJ.LIZIZ) != null) {
                zIsCollected = landingPageMiniAppInfo.isCollected();
            }
            View view3 = this.v;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCollect");
                view3 = null;
            }
            view3.getGlobalVisibleRect(this.D);
            View view4 = this.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnDelete");
                view4 = null;
            }
            view4.getGlobalVisibleRect(this.E);
            this.B = X3(this.k, this.D);
            boolean zX3 = X3(this.k, this.E);
            this.C = zX3;
            if (zIsCollected) {
                if (zX3) {
                    TextView textView = this.x;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectText");
                        textView = null;
                    }
                    textView.setText(getString(R.string.__res_0x7f115bb1));
                    ImageView imageView2 = this.y;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                        imageView2 = null;
                    }
                    imageView2.setImageResource(R.drawable.__res_0x7f08476d);
                    TextView textView2 = this.z;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                        textView2 = null;
                    }
                    if (this.G) {
                        string3 = getString(R.string.__res_0x7f115bbc);
                    } else {
                        string3 = getString(R.string.__res_0x7f115bbb);
                    }
                    textView2.setText(string3);
                    ImageView imageView3 = this.A;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                    } else {
                        imageView = imageView3;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f084752);
                    c4();
                } else if (this.B) {
                    TextView textView3 = this.x;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectText");
                        textView3 = null;
                    }
                    textView3.setText(getString(R.string.__res_0x7f115bbb));
                    ImageView imageView4 = this.y;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                        imageView4 = null;
                    }
                    imageView4.setImageResource(R.drawable.__res_0x7f08476d);
                    a4();
                    TextView textView4 = this.z;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                        textView4 = null;
                    }
                    if (this.G) {
                        string2 = getString(R.string.__res_0x7f115bb0);
                    } else {
                        string2 = getString(R.string.__res_0x7f115bb1);
                    }
                    textView4.setText(string2);
                    ImageView imageView5 = this.A;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                    } else {
                        imageView = imageView5;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f084750);
                } else {
                    TextView textView5 = this.x;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectText");
                        textView5 = null;
                    }
                    textView5.setText(getString(R.string.__res_0x7f115bb1));
                    ImageView imageView6 = this.y;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                        imageView6 = null;
                    }
                    imageView6.setImageResource(R.drawable.__res_0x7f08476d);
                    TextView textView6 = this.z;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                        textView6 = null;
                    }
                    if (this.G) {
                        string = getString(R.string.__res_0x7f115bb0);
                    } else {
                        string = getString(R.string.__res_0x7f115bb1);
                    }
                    textView6.setText(string);
                    ImageView imageView7 = this.A;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                    } else {
                        imageView = imageView7;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f084750);
                    Y3();
                }
            } else if (zX3) {
                TextView textView7 = this.x;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectText");
                    textView7 = null;
                }
                textView7.setText(getString(R.string.__res_0x7f115bac));
                ImageView imageView8 = this.y;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                    imageView8 = null;
                }
                imageView8.setImageResource(R.drawable.__res_0x7f08474d);
                TextView textView8 = this.z;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                    textView8 = null;
                }
                textView8.setText(getString(R.string.__res_0x7f115bbc));
                ImageView imageView9 = this.A;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                } else {
                    imageView = imageView9;
                }
                imageView.setImageResource(R.drawable.__res_0x7f084752);
                c4();
            } else if (this.B) {
                TextView textView9 = this.x;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectText");
                    textView9 = null;
                }
                textView9.setText(getString(R.string.__res_0x7f115bb9));
                ImageView imageView10 = this.y;
                if (imageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                    imageView10 = null;
                }
                imageView10.setImageResource(R.drawable.__res_0x7f084751);
                a4();
                TextView textView10 = this.z;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                    textView10 = null;
                }
                textView10.setText(getString(R.string.__res_0x7f115bb0));
                ImageView imageView11 = this.A;
                if (imageView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                } else {
                    imageView = imageView11;
                }
                imageView.setImageResource(R.drawable.__res_0x7f084750);
            } else {
                TextView textView11 = this.x;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectText");
                    textView11 = null;
                }
                textView11.setText(getString(R.string.__res_0x7f115bac));
                ImageView imageView12 = this.y;
                if (imageView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectIcon");
                    imageView12 = null;
                }
                imageView12.setImageResource(R.drawable.__res_0x7f08474d);
                TextView textView12 = this.z;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteText");
                    textView12 = null;
                }
                textView12.setText(getString(R.string.__res_0x7f115bb0));
                ImageView imageView13 = this.A;
                if (imageView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteIcon");
                } else {
                    imageView = imageView13;
                }
                imageView.setImageResource(R.drawable.__res_0x7f084750);
                Y3();
            }
            boolean z2 = this.s;
            if (z2 != z && z2) {
                C303060BnZ.LIZ(this);
            }
        }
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MiniAppMorePageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<LandingPageMiniAppInfo> list, boolean z) {
        int i;
        if (!isViewValid()) {
            return;
        }
        if (list != null && !CollectionUtils.isEmpty(list)) {
            ArrayList<C20228813yl> arrayList = new ArrayList<>();
            if (this.G) {
                i = 1001;
            } else {
                i = 1002;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20228813yl(0, (LandingPageMiniAppInfo) it.next(), i));
            }
            if (!z) {
                arrayList.add(com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b.j);
            }
            C20227113yU c20227113yU = this.e;
            if (c20227113yU != null) {
                c20227113yU.LJIIIZ(arrayList);
            }
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<LandingPageMiniAppInfo> list, boolean z) {
        int i;
        DraggableRecyclerView draggableRecyclerView;
        int itemCount;
        MiniAppMorePageActivity$initRecyclerView$1$2 miniAppMorePageActivity$initRecyclerView$1$2;
        if (!isViewValid()) {
            return;
        }
        if (this.j) {
            BdpLogger.i("MiniAppMorePageActivity", "initRecentUsedData, item is dragging,give up refresh data");
            return;
        }
        if (list == null) {
            return;
        }
        ArrayList<C20228813yl> arrayList = new ArrayList<>();
        if (this.G) {
            i = 1001;
        } else {
            i = 1002;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20228813yl(0, (LandingPageMiniAppInfo) it.next(), i));
        }
        com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b bVar = this.h;
        if (bVar != null) {
            C20227113yU c20227113yU = this.e;
            if (c20227113yU != null) {
                c20227113yU.LJIIIZ(arrayList);
            }
            if (this.u < bVar.getItemCount()) {
                itemCount = this.u;
            } else {
                itemCount = bVar.getItemCount();
            }
            if (this.f11248t > 0 && (miniAppMorePageActivity$initRecyclerView$1$2 = this.i) != null) {
                miniAppMorePageActivity$initRecyclerView$1$2.scrollToPosition(itemCount);
            }
        }
        if (!z && (draggableRecyclerView = this.f) != null) {
            TimonTransmit.android_view_View_post(draggableRecyclerView, new b(draggableRecyclerView, arrayList, this));
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }
}
