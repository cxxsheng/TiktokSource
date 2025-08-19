package com.ss.android.ugc.aweme.pad_impl.channel.cinema.page;

import O.O;
import X.C109C;
import X.C109X;
import X.C1254780ieH;
import X.C810570VkC;
import X.C854210XWe;
import X.C854220XWf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadChannelNovelFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class PadChannelNovelFragment extends Fragment implements SceneInterface {
    public BulletContainerView c;
    public DmtStatusView d;
    public DmtStatusView e;
    public FrameLayout f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(459));
    public final C854210XWe h = new C854220XWf() { // from class: X.0XWe
        {
            super("pad_channel_novel");
        }

        @Override // X.C854220XWf, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadStart(uri, iBulletContainer);
            C109X.LIZ("PadBulletLifeCycle", "[onLoadStart]");
        }

        @Override // X.C854220XWf, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onLoadFail] ");
            sb.append(uri);
            C109X.LIZIZ("PadBulletLifeCycle", StringBuilderCache.release(sb));
            DmtStatusView dmtStatusView = this.f.e;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.f.d;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showError();
            }
        }

        @Override // X.C854220XWf, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadUriSuccess(uri, iKitViewService);
            C109X.LIZ("PadBulletLifeCycle", "[onLoadUriSuccess]");
            DmtStatusView dmtStatusView = this.f.e;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            if (iKitViewService != null && iKitViewService.realView() != null) {
                PadChannelNovelFragment padChannelNovelFragment = this.f;
                Intrinsics.checkNotNull(iKitViewService.realView(), "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
                padChannelNovelFragment.getClass();
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/cinema/page/PadChannelNovelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadChannelNovelFragment";
    }

    public final void vV() {
        String string;
        Uri.Builder builderAppendQueryParameter;
        DmtStatusView dmtStatusView = this.d;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        DmtStatusView dmtStatusView2 = this.d;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            BulletContainerView bulletContainerView = this.c;
            if (bulletContainerView != null) {
                Bundle arguments = getArguments();
                String str = "";
                if (arguments == null || (string = arguments.getString("novel_schema")) == null) {
                    string = "";
                }
                try {
                    Uri uri = Uri.parse(string);
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    int i = 0;
                    String strAddCommonParams = NetUtil.addCommonParams(URLDecoder.decode(queryParameter, "utf-8"), false);
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    if (queryParameterNames != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queryParameterNames, 10));
                        for (Object obj : queryParameterNames) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str2 = (String) obj;
                            if (Intrinsics.areEqual(str2, "url")) {
                                builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str2, strAddCommonParams);
                            } else {
                                builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                            }
                            arrayList.add(builderAppendQueryParameter);
                            i = i2;
                        }
                    }
                    String string2 = builderClearQuery.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    str = string2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.cha1.cin.pag.pad45", "insc", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C109X.LIZIZ("PadChannelNovelFragment", O.C("init schema error:", thM1869exceptionOrNullimpl.getMessage()));
                    }
                }
                Uri uri2 = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                bulletContainerView.loadUri(uri2, null, null, this.h);
            }
            DmtStatusView dmtStatusView3 = this.e;
            if (dmtStatusView3 != null) {
                dmtStatusView3.showLoading();
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView4 = this.d;
        if (dmtStatusView4 != null) {
            dmtStatusView4.showError();
        }
    }

    public final DmtStatusView uV(Context context) {
        Drawable nightDrawable;
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        String string = context.getString(R.string.__res_0x7f11b48d);
        String string2 = context.getString(R.string.__res_0x7f11b489);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3302);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context2 = getContext();
        if (context2 != null) {
            nightDrawable = ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f0840bf);
        } else {
            nightDrawable = null;
        }
        builder.placeHolderDrawable(nightDrawable);
        builder.LJFF(string);
        builder.LIZJ(string2);
        builder.needLimitedRefreshWhenFestival();
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS40S0100000_2);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        return dmtStatusView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setPadding(view.getPaddingLeft(), StatusBarUtil.getStatusBarHeight(), view.getPaddingRight(), view.getPaddingBottom());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C810570VkC.LIZIZ(this), ((C109C) this.g.getValue()).LIZJ));
        if (!TiktokSkinHelper.isNightMode()) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0607c3));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout;
        DuxNormalTitleBar duxNormalTitleBar;
        DuxNormalTitleBar duxNormalTitleBar2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getContext() == null) {
            C1254780ieH.LIZIZ(this, super.onCreateView(inflater, viewGroup, bundle));
        }
        if (getActivity() == null) {
            C1254780ieH.LIZIZ(this, super.onCreateView(inflater, viewGroup, bundle));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2059, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.svq);
        } else {
            frameLayout = null;
        }
        this.f = frameLayout;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        this.c = bulletContainerView;
        bulletContainerView.bind("default_bid");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new FrameLayout.LayoutParams(-1, -1));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (duxNormalTitleBar2 = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.suv)) != null) {
            duxNormalTitleBar2.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0Wcv
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view) {
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
            duxNormalTitleBar2.LIZLLL(true);
            duxNormalTitleBar2.setDividerLineBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C810570VkC.LIZIZ(this), ((C109C) this.g.getValue()).LJFF));
        }
        if (this.e == null && getContext() != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DmtStatusView dmtStatusViewUV = uV(contextRequireContext);
            this.e = dmtStatusViewUV;
            dmtStatusViewUV.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireContext().getResources(), R.color.BGPrimary));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            DmtStatusView dmtStatusView = this.e;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.e, layoutParams);
            }
        }
        if (this.d == null && getContext() != null) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DmtStatusView dmtStatusViewUV2 = uV(contextRequireContext2);
            this.d = dmtStatusViewUV2;
            dmtStatusViewUV2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireContext().getResources(), R.color.BGPrimary));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout3 = this.f;
            if (frameLayout3 != null) {
                frameLayout3.addView(this.d, layoutParams2);
            }
        }
        FrameLayout frameLayout4 = this.f;
        if (frameLayout4 != null) {
            frameLayout4.addView(this.c);
        }
        Context context2 = getContext();
        if (context2 != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGPrimary);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary);
            BulletContainerView bulletContainerView2 = this.c;
            if (bulletContainerView2 != null) {
                bulletContainerView2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (duxNormalTitleBar = (DuxNormalTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.suv)) != null) {
                duxNormalTitleBar.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                DrawableCompat.setTint(duxNormalTitleBar.getStartBtn().getDrawable(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                duxNormalTitleBar.getTitleView().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
        }
        vV();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
