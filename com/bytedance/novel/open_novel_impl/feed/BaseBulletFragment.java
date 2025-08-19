package com.bytedance.novel.open_novel_impl.feed;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public abstract class BaseBulletFragment extends Fragment implements SceneInterface {
    public static final Companion k = new Companion(0);
    public static final Lazy<String> l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(57));
    public BulletContainerView c;
    public DmtStatusView d;
    public boolean e;
    public int f;
    public final BaseBulletFragment$lifeCycle$1 g = new IBulletLifeCycle.Base() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment$lifeCycle$1
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.a.onLoadStart(uri, iBulletContainer);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            DmtStatusView dmtStatusView = this.a.d;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            this.a.onLoadUriSuccess(uri, iKitViewService);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            BaseBulletFragment baseBulletFragment = this.a;
            String message = e.getMessage();
            DmtStatusView dmtStatusView = baseBulletFragment.d;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            NovelTabReport.LIZ.getClass();
            NovelTabReport.LIZLLL(message);
            this.a.onLoadFail(uri, e);
        }
    };
    public FrameLayout h;
    public boolean j;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/novel/open_novel_impl/feed/BaseBulletFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseBulletFragment";
    }

    public abstract String getSchema();

    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            bulletContainerView.removeLifeCycleListener(this.g);
        }
        this.c = null;
    }

    public void initView() throws Resources.NotFoundException {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        this.c = bulletContainerView;
        bulletContainerView.bind("default_bid");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new FrameLayout.LayoutParams(-1, -1));
        bulletContainerView.setPadding(bulletContainerView.getPaddingLeft(), 0, bulletContainerView.getPaddingRight(), bulletContainerView.getBottom());
        FrameLayout frameLayout = this.h;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrameView");
            frameLayout = null;
        }
        BulletContainerView bulletContainerView2 = this.c;
        Intrinsics.checkNotNull(bulletContainerView2);
        frameLayout.addView(bulletContainerView2);
        FrameLayout frameLayout3 = this.h;
        if (frameLayout3 != null) {
            frameLayout2 = frameLayout3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrameView");
        }
        this.d = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._4q0_res_0x7f0ac754);
        Context context2 = getContext();
        if (context2 != null) {
            Drawable drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0840bf);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
            builder.placeHolderDrawable(drawable);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment$initLoadingStatusView$1$errorStatus$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, BaseBulletFragment$initLoadingStatusView$1$errorStatus$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(BaseBulletFragment$initLoadingStatusView$1$errorStatus$1 baseBulletFragment$initLoadingStatusView$1$errorStatus$1, View view) throws JSONException {
                    String simpleName;
                    baseBulletFragment$initLoadingStatusView$1$errorStatus$1.a.uV(false);
                    BaseBulletFragment baseBulletFragment = baseBulletFragment$initLoadingStatusView$1$errorStatus$1.a;
                    int i = baseBulletFragment.f + 1;
                    baseBulletFragment.f = i;
                    NovelTabReport.LIZ.getClass();
                    NovelTabReport.LIZ(i);
                    Bundle arguments = baseBulletFragment$initLoadingStatusView$1$errorStatus$1.a.getArguments();
                    if (arguments != null) {
                        arguments.putBoolean("is_reload", true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(baseBulletFragment$initLoadingStatusView$1$errorStatus$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.nov.ope17.f.BaseBulletFragment$initLoadingStatusView$1$errorStatus$1", "com_bytedance_novel_open_novel_impl_feed_BaseBulletFragment$initLoadingStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
            builderCreateDefaultBuilder.setColorMode(0);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.d;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.d;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            DmtStatusView dmtStatusView3 = this.d;
            if (dmtStatusView3 != null) {
                dmtStatusView3.setBackgroundColor(-1);
            }
            DmtStatusView dmtStatusView4 = this.d;
            if (dmtStatusView4 != null) {
                dmtStatusView4.setForceLightTheme(Boolean.TRUE);
            }
        }
    }

    public final void uV(boolean z) {
        boolean z2;
        DmtStatusView dmtStatusView = this.d;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        k.getClass();
        String value = l.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[loadUri] auto:");
        sb.append(z);
        sb.append(", autoRender:");
        sb.append(this.j);
        sb.append(", inited:");
        if (this.h != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        ALog.i(value, StringBuilderCache.release(sb));
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtStatusView dmtStatusView2 = this.d;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showError();
                }
                NovelTabReport.LIZ.getClass();
                NovelTabReport.LIZLLL("network is unavailable");
                return;
            }
        }
        if (!z && this.h == null) {
            this.j = true;
            return;
        }
        if ((this.j || !z) && !this.e) {
            String schema = getSchema();
            if (schema.length() > 0) {
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                Bundle arguments = getArguments();
                novelTabReport.getClass();
                if (arguments != null) {
                    arguments.putLong("start_time", SystemClock.elapsedRealtime());
                }
                NovelTabReport.LIZJ("novel_xtab", false);
                BulletContainerView bulletContainerView = this.c;
                if (bulletContainerView != null) {
                    Uri uri = Uri.parse(schema);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    bulletContainerView.loadUri(uri, getArguments(), this.g);
                }
                DmtStatusView dmtStatusView3 = this.d;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.showLoading();
                }
            }
            this.e = true;
        }
    }

    public final void vV(final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IEvent iEvent = new IEvent() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment$sendEvent$event$1
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return eventName;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    return new JSONObject();
                }
                return jSONObject2;
            }
        };
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(iEvent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.e = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1eff, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.h = frameLayout;
        initView();
        uV(true);
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrameView");
            return null;
        }
        return frameLayout2;
    }
}
