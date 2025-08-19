package com.ss.android.ugc.campaign.coin.sidebar;

import X.C1157360g79;
import X.C849860XFl;
import X.InterfaceC1158220g8X;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedSideBarUGComponent;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class DefaultRedSideBarUGComponent extends BaseSideBarCellComponent {
    public ILuckyLynxView p;
    public final Lazy q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public BulletContainerView f13771t;
    public Button u;
    public volatile float v;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        CampaignLogger.INSTANCE.i("DefaultRedSideBarUGComponent", "onCreate");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        CampaignLogger.INSTANCE.i("DefaultRedSideBarUGComponent", "onDestroy");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        CampaignLogger.INSTANCE.i("DefaultRedSideBarUGComponent", "onComponentShow");
        ILuckyLynxView iLuckyLynxView = this.p;
        if (iLuckyLynxView != null) {
            iLuckyLynxView.sendEvent("viewDisappeared", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        CampaignLogger.INSTANCE.i("DefaultRedSideBarUGComponent", "onComponentShow");
        ILuckyLynxView iLuckyLynxView = this.p;
        if (iLuckyLynxView != null) {
            iLuckyLynxView.sendEvent("viewAppeared", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRedSideBarUGComponent(C849860XFl sideBarCellContext) {
        super(sideBarCellContext);
        Intrinsics.checkNotNullParameter(sideBarCellContext, "sideBarCellContext");
        this.q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS837S0100000_6(this, 352));
        this.v = 276.0f;
    }

    public final int LJJJJLI(Context context) {
        float f = this.v * 0.4710145f;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHeight, rit = 0.4710145, realHeight = ");
        sb.append(f);
        campaignLogger.d("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb));
        return (int) UIUtils.dip2Px(context, f);
    }

    public final synchronized void LJJJJL(ILuckyLynxView iLuckyLynxView) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("DefaultRedSideBarUGComponent", "doLoadUrl call()");
        String strValueOf = String.valueOf(this.a.LJ.get("schema_url"));
        String redirectSchema = C1157360g79.LIZ().getRedirectSchema(strValueOf);
        Intrinsics.checkNotNull(redirectSchema);
        if (redirectSchema.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doLoadUrl(), url: ");
            sb.append(strValueOf);
            campaignLogger.i("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb));
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(redirectSchema).buildUpon();
        builderBuildUpon.appendQueryParameter("realWidth", String.valueOf((int) this.v));
        builderBuildUpon.appendQueryParameter("container_bgcolor", "#00000000");
        Uri uriBuild = builderBuildUpon.build();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doLoadUrl(), loadUri: ");
        sb2.append(uriBuild);
        campaignLogger.d("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb2));
        if (iLuckyLynxView != null) {
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iLuckyLynxView.loadUrl(string, null, new InterfaceC1158220g8X() { // from class: X.1Azo
                @Override // X.InterfaceC1158220g8X
                public final void LIZLLL(Uri uri) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadUriSuccess, uri: ");
                    sb3.append(uri);
                    campaignLogger2.i("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb3));
                    View view = this.LIZ.r;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    ((View) this.LIZ.q.getValue()).setVisibility(8);
                    Button button = this.LIZ.u;
                    if (button != null) {
                        button.setEnabled(true);
                    }
                }

                @Override // X.InterfaceC1158220g8X
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadFail, uri: ");
                    sb3.append(uri);
                    sb3.append(", e: ");
                    sb3.append(e.getMessage());
                    campaignLogger2.i("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb3));
                    DefaultRedSideBarUGComponent defaultRedSideBarUGComponent = this.LIZ;
                    BulletContainerView bulletContainerView = defaultRedSideBarUGComponent.f13771t;
                    if (bulletContainerView != null) {
                        if (bulletContainerView.getChildCount() > 0) {
                            int childCount = bulletContainerView.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletContainerView, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1042403vf) {
                                    defaultRedSideBarUGComponent.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                                    }
                                }
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onLoadFail, childCount count: ");
                            sb4.append(bulletContainerView.getChildCount());
                            campaignLogger2.e("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb4));
                        }
                        Context contextRequireContext = defaultRedSideBarUGComponent.a.LIZ.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerView, (View) defaultRedSideBarUGComponent.q.getValue());
                        bulletContainerView.addView((View) defaultRedSideBarUGComponent.q.getValue(), new ViewGroup.LayoutParams((int) UIUtils.dip2Px(contextRequireContext, defaultRedSideBarUGComponent.v), defaultRedSideBarUGComponent.LJJJJLI(contextRequireContext)));
                        Button button = defaultRedSideBarUGComponent.u;
                        if (button != null) {
                            button.setEnabled(true);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        View realView;
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        CampaignLogger.INSTANCE.i("DefaultRedSideBarUGComponent", "onCreateView");
        try {
            this.v = bundle.getInt("container_width");
            Context contextRequireContext = this.a.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ILuckyLynxView luckyLynxView = C1157360g79.LIZIZ().getLuckyLynxView(contextRequireContext);
            this.p = luckyLynxView;
            if (luckyLynxView == null || (realView = luckyLynxView.getRealView()) == null) {
                realView = null;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView, new ViewGroup.LayoutParams((int) UIUtils.dip2Px(contextRequireContext, this.v), LJJJJLI(contextRequireContext)));
            }
            this.s = realView;
            if (realView instanceof BulletContainerView) {
                bulletContainerView = (BulletContainerView) realView;
            } else {
                bulletContainerView = null;
            }
            this.f13771t = bulletContainerView;
            LJJJJL(this.p);
            return this.s;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.si.def51", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateView, e: ");
            sb.append(e.getMessage());
            campaignLogger.i("DefaultRedSideBarUGComponent", StringBuilderCache.release(sb));
            campaignLogger.i("DefaultRedSideBarUGComponent", "onCreateView return null");
            return null;
        }
    }
}
