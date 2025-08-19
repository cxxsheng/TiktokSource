package com.ss.android.ugc.aweme.favorites.ui.video.sub;

import X.AbstractC1023460cdB;
import X.AbstractC1331840keZ;
import X.C00EE;
import X.C08HF;
import X.C0MC6;
import X.C0VSS;
import X.C10G5;
import X.C10GA;
import X.C10GB;
import X.C10GE;
import X.C10GF;
import X.C10H8;
import X.C10HT;
import X.C10I7;
import X.C10I8;
import X.C10IV;
import X.C10W6;
import X.C1214150hak;
import X.C1308504xU;
import X.C1341480ku7;
import X.C1865690yXc;
import X.C19253310Dw;
import X.C19260810Gt;
import X.C19261010Gv;
import X.C19261110Gw;
import X.C19270310Kk;
import X.C1HGI;
import X.C2018807ol;
import X.C21629419e5;
import X.C2191008bR;
import X.C2244551CmQ;
import X.C2258008mF;
import X.C369801Oz;
import X.C564520LyJ;
import X.C817760Vvn;
import X.C931360aEd;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0400000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS125S0100000_38;
import Y.ASListenerS18S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.collection.CollectionFolderKevaManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesVideoListAdapter;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.favorites.viewmodel.FavoritesInfoModel;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxRevisitLayoutStyleExp;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecoration2Staggered;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FavoritesSubFragmentVideoList extends C10HT {
    public static final /* synthetic */ int P1 = 0;
    public DuxPopover B;
    public View C;
    public TextView C1;
    public DuxButton D;
    public DuxButton E;
    public DmtTextView F;
    public FrameLayout G;
    public ProfileSerialGradientView H;
    public DmtTextView H0;
    public TextView H1;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f9759J;
    public String K;
    public ViewGroup L;
    public DmtTextView L0;
    public C10I7 L1;
    public View M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f9760O;
    public ViewGroup P0;
    public FavoritesFolderInfo Q;
    public Long R;
    public Integer S;
    public ConstraintLayout T;
    public boolean U;
    public boolean V;
    public DuxImageView V0;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9761X;

    /* renamed from: Y, reason: collision with root package name */
    public DmtTextView f9762Y;
    public SmartAvatarImageView Z;
    public boolean b1;
    public boolean g1;
    public TextView p1;
    public TextView u1;
    public TextView v1;
    public TextView x1;
    public TextView y1;
    public final C10G5 z = new C10G5();
    public final C19261110Gw A = new InterfaceC1477705jg() { // from class: X.10Gw
        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final void onClick(View view, Aweme aweme, String str) {
            String str2;
            String name;
            Long id;
            Long lValueOf;
            Long id2;
            int i;
            String str3;
            Intent intent;
            Bundle extras;
            FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = this.a;
            favoritesSubFragmentVideoList.getClass();
            if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && favoritesSubFragmentVideoList.getActivity() != null) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNeutralToast(favoritesSubFragmentVideoList.getContext(), R.string.network_unavailable).show();
                    return;
                }
                C562600LvD.LIZ = favoritesSubFragmentVideoList.z;
                String str4 = "folder_page";
                if (favoritesSubFragmentVideoList.b1) {
                    str2 = "folder_other_page";
                } else if (!favoritesSubFragmentVideoList.g1) {
                    str2 = "folder_page";
                } else {
                    str2 = "follow_folder_page";
                }
                Bundle bundle = new Bundle();
                bundle.putString("id", aweme.getAid());
                if (!favoritesSubFragmentVideoList.r) {
                    str4 = "folder_other_page";
                }
                bundle.putString("video_from", str4);
                bundle.putInt("video_type999", 16);
                bundle.putString("userid", favoritesSubFragmentVideoList.o);
                bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
                bundle.putString("refer", str2);
                bundle.putString("previous_page", favoritesSubFragmentVideoList.YV());
                bundle.putString("tab_name", favoritesSubFragmentVideoList.d);
                FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
                if (favoritesFolderInfo == null || (name = favoritesFolderInfo.getName()) == null) {
                    name = "";
                }
                bundle.putString("folder_name", name);
                FavoritesFolderInfo favoritesFolderInfo2 = favoritesSubFragmentVideoList.Q;
                String name2 = null;
                if (favoritesFolderInfo2 != null) {
                    id = favoritesFolderInfo2.getId();
                } else {
                    id = null;
                }
                bundle.putString("folder_id", String.valueOf(id));
                FavoritesFolderInfo favoritesFolderInfo3 = favoritesSubFragmentVideoList.Q;
                if (favoritesFolderInfo3 != null) {
                    lValueOf = Long.valueOf(favoritesFolderInfo3.getUserId());
                } else {
                    lValueOf = null;
                }
                bundle.putString("to_user_id", String.valueOf(lValueOf));
                bundle.putString("tab_name", C19292310Sw.LIZIZ(16));
                FavoritesFolderInfo favoritesFolderInfo4 = favoritesSubFragmentVideoList.Q;
                if (favoritesFolderInfo4 != null) {
                    id2 = favoritesFolderInfo4.getId();
                } else {
                    id2 = null;
                }
                bundle.putString("folder_id", String.valueOf(id2));
                FavoritesFolderInfo favoritesFolderInfo5 = favoritesSubFragmentVideoList.Q;
                if (favoritesFolderInfo5 != null) {
                    name2 = favoritesFolderInfo5.getName();
                }
                bundle.putString("folder_name", name2);
                FragmentActivity activity = favoritesSubFragmentVideoList.getActivity();
                if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    i = extras.getInt("is_from_toast", 0);
                } else {
                    i = 0;
                }
                bundle.putInt("is_from_toast", i);
                if (favoritesSubFragmentVideoList.b1) {
                    str3 = " 1";
                } else {
                    str3 = "0";
                }
                bundle.putString("other_folder", str3);
                bundle.putString("previous_page", favoritesSubFragmentVideoList.YV());
                bundle.putSerializable("feed_param_extra", MapsKt__MapsKt.hashMapOf(TuplesKt.to("from_collection_detail", "true")));
                if (view == null) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(favoritesSubFragmentVideoList.getActivity(), "aweme://aweme/detail/");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                } else {
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(favoritesSubFragmentVideoList.getActivity(), "aweme://aweme/detail/");
                    smartRouteBuildRoute2.withParam(bundle);
                    smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                    smartRouteBuildRoute2.open();
                }
                VideoPreLoadHelper.LIZ(aweme);
            }
        }
    };
    public final C19261010Gv P = new C10IV() { // from class: X.10Gv
        @Override // X.C10IV
        public final void LIZ(boolean z) {
            int iIntValue;
            Integer value = this.LIZ.z.b.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            if (z) {
                iIntValue++;
            } else if (iIntValue > 0) {
                iIntValue--;
            }
            this.LIZ.z.b.setValue(Integer.valueOf(iIntValue));
        }
    };
    public final ASListenerS18S0100000_28 W = new ASListenerS18S0100000_28(this, 2);

    static {
        new C19260810Gt();
    }

    @Override // X.C10HT
    public final int JV() {
        return 15;
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/video/sub/FavoritesSubFragmentVideoList";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FavoritesSubFragmentVideoList";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.bindModel(this.z);
        }
    }

    @Override // X.C10HT, X.InterfaceC1017920cUF
    public final boolean hasMore() {
        if (this.f3892t && !this.f3891m.isShowingEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean isPublic() {
        FavoritesFolderInfo favoritesFolderInfo = this.Q;
        if (favoritesFolderInfo == null || favoritesFolderInfo.isPrivate()) {
            return false;
        }
        return true;
    }

    public final void UV() {
        AbstractC1331840keZ abstractC1331840keZ;
        BaseAdapter baseAdapter = this.n;
        if ((baseAdapter instanceof FavoritesVideoListAdapter) && (abstractC1331840keZ = (AbstractC1331840keZ) baseAdapter) != null) {
            View view = abstractC1331840keZ.x;
            abstractC1331840keZ.setData(null);
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    public final boolean eW() {
        User userInfo;
        FavoritesFolderInfo favoritesFolderInfo = this.Q;
        if (favoritesFolderInfo == null || (userInfo = favoritesFolderInfo.getUserInfo()) == null || !C10W6.LJIL(userInfo) || this.b1) {
            return false;
        }
        return true;
    }

    public final boolean gW() {
        FavoritesFolderInfo favoritesFolderInfo;
        if (eW() || !this.g1 || (favoritesFolderInfo = this.Q) == null || !favoritesFolderInfo.isPrivate()) {
            return true;
        }
        return false;
    }

    public final void lW() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        DmtStatusView dmtStatusView = this.f3891m;
        if (dmtStatusView != null) {
            ViewGroup.LayoutParams layoutParams = dmtStatusView.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null || marginLayoutParams.topMargin == 0) {
                return;
            }
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
        }
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        FavoritesVideoListAdapter favoritesVideoListAdapter;
        super.onDestroy();
        BaseAdapter baseAdapter = this.n;
        if ((baseAdapter instanceof FavoritesVideoListAdapter) && (favoritesVideoListAdapter = (FavoritesVideoListAdapter) baseAdapter) != null) {
            favoritesVideoListAdapter.onDestroy();
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FavoritesVideoListAdapter favoritesVideoListAdapter;
        super.onDestroyView();
        BaseAdapter baseAdapter = this.n;
        if ((baseAdapter instanceof FavoritesVideoListAdapter) && (favoritesVideoListAdapter = (FavoritesVideoListAdapter) baseAdapter) != null) {
            favoritesVideoListAdapter.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.I) {
            this.I = false;
            tryRefreshList();
            if (C00EE.LIZ && eW()) {
                kW();
            }
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10Gw] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.10Gv] */
    public FavoritesSubFragmentVideoList() {
        UIUtils.dip2Px(65.0f);
    }

    public final String XV() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from", "");
        } else {
            string = null;
        }
        if (TextUtils.equals(string, "personal_homepage")) {
            return "folder_page";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_from", "")) == null) {
            return "";
        }
        return string2;
    }

    public final String YV() {
        String string;
        Intent intent;
        Bundle extras;
        if (!FavoritesOptBySocialExp.LIZ()) {
            return this.f9759J;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("enter_from", "");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "reflow") && !Intrinsics.areEqual(string, "chat")) {
            return "folder_second_page";
        }
        return "others";
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.10I7, X.1CmQ] */
    public final void kW() {
        Long id;
        if (!FavoritesOptBySocialExp.LIZ()) {
            return;
        }
        if (this.L1 == null) {
            ?? r1 = new C2244551CmQ<FavoritesInfoModel, C10I8>() { // from class: X.10I7
                {
                    bindModel(new FavoritesInfoModel());
                }

                @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onSuccess() {
                    List<FavoritesFolderInfo> listLIZ;
                    FavoritesFolderInfo favoritesFolderInfo;
                    C10I8 c10i8;
                    super.onSuccess();
                    C562830Lva c562830Lva = (C562830Lva) this.mModel.getData();
                    if (c562830Lva != null) {
                        listLIZ = c562830Lva.LIZ();
                    } else {
                        listLIZ = null;
                    }
                    if (!CollectionUtils.isEmpty(listLIZ)) {
                        if (listLIZ != null && (favoritesFolderInfo = listLIZ.get(0)) != null && (c10i8 = (C10I8) this.mView) != null) {
                            c10i8.lA(favoritesFolderInfo);
                            return;
                        }
                        return;
                    }
                    C10I8 c10i82 = (C10I8) this.mView;
                    if (c10i82 == null) {
                        return;
                    }
                    c10i82.onFail();
                }

                @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onFailed(Exception exc) {
                    super.onFailed(exc);
                    C10I8 c10i8 = (C10I8) this.mView;
                    if (c10i8 != null) {
                        c10i8.onFail();
                    }
                }
            };
            r1.LJJ(new C10I8() { // from class: X.10GL
                @Override // X.C10I8
                public final void onFail() {
                    this.a.z.d.setValue(4);
                }

                @Override // X.C10I8
                public final void lA(FavoritesFolderInfo favInfo) {
                    Long id2;
                    Intrinsics.checkNotNullParameter(favInfo, "favInfo");
                    FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = this.a;
                    favoritesSubFragmentVideoList.Q = favInfo;
                    NextLiveData<Integer> nextLiveData = favoritesSubFragmentVideoList.z.e;
                    int followStatus = favInfo.getFollowStatus();
                    if (followStatus == null) {
                        followStatus = 0;
                    }
                    nextLiveData.setValue(followStatus);
                    this.a.fW();
                    this.a.updateTitleBar();
                    this.a.RV();
                    this.a.aW();
                    if (this.a.eW() && favInfo.getReviewStatus() == 2 && (id2 = favInfo.getId()) != null) {
                        long jLongValue = id2.longValue();
                        Lazy lazy = CollectionFolderKevaManager.LIZ;
                        Keva keva = (Keva) lazy.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has_shown_reset_collection_toast ");
                        sb.append(jLongValue);
                        if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "你的标题不符合规范，现已恢复到默认").show();
                            long jLongValue2 = id2.longValue();
                            Keva keva2 = (Keva) lazy.getValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("has_shown_reset_collection_toast ");
                            sb2.append(jLongValue2);
                            keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                        }
                    }
                    this.a.jW();
                    this.a.getClass();
                }
            });
            this.L1 = r1;
        }
        FavoritesFolderInfo favoritesFolderInfo = this.Q;
        if (favoritesFolderInfo == null || (id = favoritesFolderInfo.getId()) == null) {
            id = this.R;
        }
        C10I7 c10i7 = this.L1;
        if (c10i7 != null) {
            c10i7.sendRequest(id, this.S);
        }
        DmtStatusView dmtStatusView = this.f3891m;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public final boolean onBackPress() {
        DuxPopover duxPopover = this.B;
        if (duxPopover != null && duxPopover.isShowing()) {
            DuxPopover duxPopover2 = this.B;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            return true;
        }
        ActionsOnFavoritesVideos value = this.z.a.getValue();
        if (value == null || C10GA.LIZ[value.ordinal()] != 2) {
            return false;
        }
        this.z.a.setValue(ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY);
        updateTitleBar();
        return true;
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadEmpty() {
        if (this.z.f) {
            MV();
            loadMore();
        } else {
            if (!FavoritesOptBySocialExp.LIZ()) {
                super.showLoadEmpty();
            }
            this.z.d.setValue(1);
        }
    }

    public final void SV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ConstraintLayout.LayoutParams layoutParams;
        if (!FavoritesOptBySocialExp.LIZ()) {
            return;
        }
        View view = this.M;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xw2)) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.verticalBias = 0.2f;
            }
        }
        View view2 = this.M;
        int i2 = 0;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ceg)) != null) {
            if (eW()) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
        }
        View view3 = this.M;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3nx_res_0x7f0ac08c)) != null) {
            if (FavoritesOptBySocialExp.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                AhaUtil.Companion.getClass();
                textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f116de7));
            }
            if (!eW()) {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
    }

    public final void VV() {
        User userInfo;
        FavoritesFolderInfo favoritesFolderInfo = this.Q;
        if (favoritesFolderInfo != null && (userInfo = favoritesFolderInfo.getUserInfo()) != null && (!eW())) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("uid", userInfo.getUid());
            c0vss.LIZ.putString("sec_user_id", userInfo.getSecUid());
            c0vss.LIZ.putString("enter_from_request_id", userInfo.getRequestId());
            smartRouteBuildRoute.withParam(c0vss.LIZ);
            smartRouteBuildRoute.open();
        }
    }

    public final void aW() {
        TextView textView;
        int i;
        if (!dW()) {
            return;
        }
        C564520LyJ.LIZ(this.p1);
        TextView textView2 = this.p1;
        if (textView2 != null) {
            if (dW()) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
        TextView textView3 = this.p1;
        if (textView3 != null && textView3.getVisibility() == 8) {
            return;
        }
        this.z.e.observe(getViewLifecycleOwner(), new C1308504xU(new ALambdaS897S0100000_13(this, 152)));
        if (ProfileCollectLargeFontModeExp.LIZ() && (textView = this.p1) != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        Integer value = this.z.e.getValue();
        if (value != null) {
            pW(value.intValue(), this.p1);
        }
        TextView textView4 = this.p1;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS50S0100000_13(this, 93));
        }
    }

    public final void jW() {
        Observable<C369801Oz> observableObserveOn = FavoritesFolderApi.LIZIZ().reportFavoritesListStat(1, String.valueOf(this.R)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(183), 56), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(321), 56));
    }

    @Override // X.C10HT
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (!this.s) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
            this.z.d.setValue(4);
            this.s = true;
            return false;
        }
        this.s = false;
        this.f3891m.showLoading();
        boolean z = !this.v.isLoading();
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        if (!TextUtils.isEmpty(this.o)) {
            refreshData();
        }
        return z;
    }

    public final void TV() {
        if (!FavoritesOptBySocialExp.LIZ()) {
            return;
        }
        if (this.Q != null && eW() && FavoritesOptBySocialExp.LIZ()) {
            FavoritesFolderInfo favoritesFolderInfo = this.Q;
            if (favoritesFolderInfo != null && favoritesFolderInfo.isDeleted()) {
                this.z.d.setValue(2);
            } else {
                this.z.d.setValue(0);
            }
        }
        if (this.Q != null && !eW() && FavoritesOptBySocialExp.LIZ()) {
            FavoritesFolderInfo favoritesFolderInfo2 = this.Q;
            if (favoritesFolderInfo2 != null && favoritesFolderInfo2.isVisibleToOthers()) {
                this.z.d.setValue(0);
                return;
            }
            FavoritesFolderInfo favoritesFolderInfo3 = this.Q;
            if (favoritesFolderInfo3 != null && favoritesFolderInfo3.isDeleted()) {
                this.z.d.setValue(2);
            } else {
                this.z.d.setValue(3);
            }
        }
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        int i;
        if (getActivity() == null) {
            return null;
        }
        if (FavoritesOptBySocialExp.LIZ()) {
            i = R.layout.__res_0x7f0d333b;
        } else {
            i = R.layout.__res_0x7f0d333a;
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(i, (ViewGroup) null);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ceg);
        Intrinsics.checkNotNull(duxButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 478));
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxButton.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ny_res_0x7f0ac08d)).setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3nx_res_0x7f0ac08c)).setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.li__res_0x7f0a4e46);
            PandaViewUtils.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ProfileLargeFontModeUtil.LJIIZILJ(56));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            IndicatorExternalsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ProfileLargeFontModeUtil.LJIIZILJ(56));
        }
        this.M = viewInflate;
        SV();
        if (viewInflate == null) {
            return super.createEmptyView();
        }
        return viewInflate;
    }

    public final boolean dW() {
        FavoritesFolderInfo favoritesFolderInfo;
        boolean z;
        FavoritesFolderInfo favoritesFolderInfo2;
        FavoritesFolderInfo favoritesFolderInfo3;
        Integer followStatus;
        Integer followStatus2;
        FavoritesFolderInfo favoritesFolderInfo4;
        FavoritesFolderInfo favoritesFolderInfo5;
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        }
        if ((!this.g1 && !this.b1 && !TextUtils.equals(string, "chat")) || (favoritesFolderInfo = this.Q) == null) {
            return false;
        }
        if (favoritesFolderInfo.getStates() == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((!z && (((favoritesFolderInfo4 = this.Q) == null || favoritesFolderInfo4.getStates() != 1) && ((favoritesFolderInfo5 = this.Q) == null || favoritesFolderInfo5.getStates() != 2))) || (favoritesFolderInfo2 = this.Q) == null || favoritesFolderInfo2.getFollowStatus() == null) {
            return false;
        }
        FavoritesFolderInfo favoritesFolderInfo6 = this.Q;
        if (favoritesFolderInfo6 != null && Intrinsics.areEqual(favoritesFolderInfo6.isNormalStatus(), Boolean.TRUE)) {
            return false;
        }
        FavoritesFolderInfo favoritesFolderInfo7 = this.Q;
        if ((favoritesFolderInfo7 == null || (followStatus2 = favoritesFolderInfo7.getFollowStatus()) == null || followStatus2.intValue() != 1) && ((favoritesFolderInfo3 = this.Q) == null || (followStatus = favoritesFolderInfo3.getFollowStatus()) == null || followStatus.intValue() != 2)) {
            return false;
        }
        return true;
    }

    public final void fW() {
        FavoritesFolderInfo favoritesFolderInfo;
        String string;
        String string2;
        if (isAdded() && (favoritesFolderInfo = this.Q) != null && this.z.a.getValue() == ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY && !this.f9761X) {
            Bundle arguments = getArguments();
            String str = "";
            if (arguments == null || (string = arguments.getString("enter_from", "")) == null) {
                string = "";
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string2 = arguments2.getString("enter_method", "")) != null) {
                str = string2;
            }
            if (str.length() <= 0) {
                if (!Intrinsics.areEqual(string, "favorite_page") && !Intrinsics.areEqual(string, "personal_homepage")) {
                    str = "favourite_folder_toast";
                } else {
                    str = "favourite_folder";
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_folder_detail_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("folder_name", favoritesFolderInfo.getName()), TuplesKt.to("folder_id", String.valueOf(favoritesFolderInfo.getId())), TuplesKt.to("enter_from", string), TuplesKt.to("enter_method", str)), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderDetailShow", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            this.f9761X = true;
        }
    }

    public final void hW() {
        long jLongValue;
        User userInfo;
        String nickname;
        long jLongValue2;
        String name;
        int videosCount;
        String secUid;
        Long id;
        Long id2;
        FragmentActivity activity = getActivity();
        if (activity != null && FavoritesOptBySocialExp.LIZ() && isPublic()) {
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            Bundle bundle = new Bundle();
            FavoritesFolderInfo favoritesFolderInfo = this.Q;
            if (favoritesFolderInfo != null && (id2 = favoritesFolderInfo.getId()) != null) {
                jLongValue = id2.longValue();
            } else {
                jLongValue = 0;
            }
            FavoritesFolderInfo favoritesFolderInfo2 = this.Q;
            String uid = null;
            if (favoritesFolderInfo2 != null) {
                userInfo = favoritesFolderInfo2.getUserInfo();
            } else {
                userInfo = null;
            }
            bundle.putString("folder_id", String.valueOf(jLongValue));
            bundle.putBoolean("report_enable", !eW());
            if (userInfo != null) {
                nickname = userInfo.getNickname();
            } else {
                nickname = null;
            }
            bundle.putString("folder_owner_name", nickname);
            FavoritesFolderInfo favoritesFolderInfo3 = this.Q;
            if (favoritesFolderInfo3 != null && (id = favoritesFolderInfo3.getId()) != null) {
                jLongValue2 = id.longValue();
            } else {
                jLongValue2 = -1;
            }
            bundle.putLong("collects_folder_id", jLongValue2);
            FavoritesFolderInfo favoritesFolderInfo4 = this.Q;
            if (favoritesFolderInfo4 != null) {
                name = favoritesFolderInfo4.getName();
            } else {
                name = null;
            }
            bundle.putString(MiPushMessage.KEY_TITLE, name);
            FavoritesFolderInfo favoritesFolderInfo5 = this.Q;
            if (favoritesFolderInfo5 != null) {
                videosCount = favoritesFolderInfo5.getVideosCount();
            } else {
                videosCount = 0;
            }
            bundle.putInt("collects_count", videosCount);
            if (userInfo != null) {
                uid = userInfo.getUid();
            }
            bundle.putString("author_id", uid);
            if (userInfo == null || (secUid = userInfo.getSecUid()) == null) {
                secUid = "";
            }
            bundle.putString("sec_user_id", secUid);
            bundle.putString("enter_from", XV());
            shareServiceLIZIZ.shareCollectionFolder(activity, bundle);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("other_folder", !eW() ? 1 : 0);
            eventMapBuilder.appendParam("enter_from", XV());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_folder_share_panel_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList", "com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList", "realShare", "()V", "0");
        }
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        final FavoritesVideoListAdapter favoritesVideoListAdapter = new FavoritesVideoListAdapter(this.A, this.z);
        favoritesVideoListAdapter.E = this.P;
        favoritesVideoListAdapter.G = true;
        favoritesVideoListAdapter.H = this.U;
        String str = this.K;
        if (str == null) {
            str = "";
        }
        favoritesVideoListAdapter.I = str;
        favoritesVideoListAdapter.K = this.f9760O;
        favoritesVideoListAdapter.o = new InterfaceC1512505pI() { // from class: X.10Gl
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = this.a;
                if (favoritesSubFragmentVideoList.z.f) {
                    favoritesSubFragmentVideoList.loadMore();
                }
            }
        };
        if (FavoritesOptBySocialExp.LIZ()) {
            favoritesVideoListAdapter.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.10H1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (favoritesVideoListAdapter.LLLLZIL() && i == 0) {
                        return 3;
                    }
                    return 1;
                }
            };
            final View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.__res_0x7f0d32c5, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            this.f9762Y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jbi);
            this.Z = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8z);
            this.H0 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a_0_res_0x7f0a0cb4);
            this.L0 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fd__res_0x7f0a275f);
            this.p1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jez);
            this.H1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d50);
            this.P0 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sd_res_0x7f0aae5c);
            this.u1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4_6_res_0x7f0acaff);
            this.x1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tiw);
            this.y1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jc5);
            this.C1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f_j);
            this.v1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jc6);
            this.V0 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m23);
            TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.10H0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = this;
                    viewInflate.getMeasuredHeight();
                    favoritesSubFragmentVideoList.getClass();
                }
            });
            if (ProfileCollectLargeFontModeExp.LIZ()) {
                SmartAvatarImageView smartAvatarImageView = this.Z;
                if (smartAvatarImageView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(smartAvatarImageView, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                SmartAvatarImageView smartAvatarImageView2 = this.Z;
                if (smartAvatarImageView2 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(smartAvatarImageView2, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
                DmtTextView dmtTextView = this.H0;
                if (dmtTextView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
                }
                DmtTextView dmtTextView2 = this.L0;
                if (dmtTextView2 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
                }
                DmtTextView dmtTextView3 = this.f9762Y;
                if (dmtTextView3 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    dmtTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(24));
                }
                TextView textView = this.H1;
                if (textView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
                }
            }
            Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
            favoritesVideoListAdapter.LLLZ(viewInflate);
        }
        if (this.f9760O) {
            favoritesVideoListAdapter.p = null;
        }
        return favoritesVideoListAdapter;
    }

    public final void RV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i;
        User userInfo;
        SmartAvatarImageView smartAvatarImageView;
        Number numberValueOf;
        Drawable drawableLIZ;
        int dp;
        User userInfo2;
        String nickname;
        String strLIZ;
        User userInfo3;
        String nickname2;
        String name;
        AbstractC1331840keZ abstractC1331840keZ;
        View view;
        if (isViewValid()) {
            BaseAdapter baseAdapter = this.n;
            if ((baseAdapter instanceof FavoritesVideoListAdapter) && (abstractC1331840keZ = (AbstractC1331840keZ) baseAdapter) != null && (view = abstractC1331840keZ.x) != null) {
                view.setVisibility(0);
            }
            DmtTextView dmtTextView = this.f9762Y;
            String str = "";
            if (dmtTextView != null) {
                FavoritesFolderInfo favoritesFolderInfo = this.Q;
                if (favoritesFolderInfo == null || (name = favoritesFolderInfo.getName()) == null) {
                    name = "";
                }
                String strLIZ2 = C08HF.LIZ(9, name);
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                dmtTextView.setText(strLIZ2);
            }
            DmtTextView dmtTextView2 = this.H0;
            if (dmtTextView2 != null) {
                FavoritesFolderInfo favoritesFolderInfo2 = this.Q;
                if (favoritesFolderInfo2 == null || (userInfo3 = favoritesFolderInfo2.getUserInfo()) == null || (nickname2 = userInfo3.getNickname()) == null || (strLIZ = C08HF.LIZ(12, nickname2)) == null) {
                    strLIZ = "";
                }
                dmtTextView2.setText(strLIZ);
            }
            DmtTextView dmtTextView3 = this.L0;
            if (dmtTextView3 != null) {
                dmtTextView3.setText("创建");
            }
            ViewGroup viewGroup = this.P0;
            if (viewGroup != null) {
                FavoritesFolderInfo favoritesFolderInfo3 = this.Q;
                if (favoritesFolderInfo3 != null && (userInfo2 = favoritesFolderInfo3.getUserInfo()) != null && (nickname = userInfo2.getNickname()) != null) {
                    str = nickname;
                }
                viewGroup.setContentDescription(str);
            }
            C564520LyJ.LIZ(this.P0);
            TextView textView = this.H1;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.u1;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.x1;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.v1;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.y1;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.C1;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.H1;
            if (textView7 != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                StringBuilder sb = StringBuilderCache.get();
                FavoritesFolderInfo favoritesFolderInfo4 = this.Q;
                long followedCount = 0;
                if (favoritesFolderInfo4 != null) {
                    numberValueOf = Integer.valueOf(favoritesFolderInfo4.getVideosCount());
                } else {
                    numberValueOf = 0L;
                }
                sb.append(C1HGI.LIZIZ(numberValueOf.longValue()));
                sb.append("个作品");
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                spannableStringBuilder.append((CharSequence) " · ");
                if (isPublic()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    FavoritesFolderInfo favoritesFolderInfo5 = this.Q;
                    if (favoritesFolderInfo5 != null) {
                        followedCount = favoritesFolderInfo5.getFollowedCount();
                    }
                    sb2.append(C1HGI.LIZIZ(followedCount));
                    sb2.append("人关注");
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
                } else {
                    spannableStringBuilder.append((CharSequence) getString(R.string.__res_0x7f116dd6));
                    Context context = getContext();
                    if (context != null && (drawableLIZ = C19270310Kk.LIZIZ.LJIILJJIL().LIZ(context)) != null) {
                        if (ProfileCollectLargeFontModeExp.LIZ()) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            dp = ProfileLargeFontModeUtil.LJIIZILJ(12);
                        } else {
                            dp = DimensUtilKt.getDp(12);
                        }
                        drawableLIZ.setBounds(0, 0, dp, dp);
                        C2191008bR c2191008bR = new C2191008bR(drawableLIZ, 1);
                        c2191008bR.a = DimensUtilKt.getDp(2);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
                    }
                }
                textView7.setText(spannableStringBuilder);
            }
            FavoritesFolderInfo favoritesFolderInfo6 = this.Q;
            if (favoritesFolderInfo6 != null && (userInfo = favoritesFolderInfo6.getUserInfo()) != null) {
                UrlModel avatarThumb = userInfo.getAvatarThumb();
                if (avatarThumb != null) {
                    FrescoHelper.LIZJ(this.Z, avatarThumb);
                }
                String nickname3 = userInfo.getNickname();
                if (nickname3 != null && (smartAvatarImageView = this.Z) != null) {
                    smartAvatarImageView.setContentDescription(nickname3);
                }
            }
            SmartAvatarImageView smartAvatarImageView2 = this.Z;
            if (smartAvatarImageView2 != null) {
                FavoritesFolderInfo favoritesFolderInfo7 = this.Q;
                if (favoritesFolderInfo7 != null && favoritesFolderInfo7.getName() != null) {
                    i = 0;
                } else {
                    i = 4;
                }
                smartAvatarImageView2.setVisibility(i);
            }
            ViewGroup viewGroup2 = this.P0;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 2026));
            }
            DmtTextView dmtTextView4 = this.f9762Y;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 2027));
            }
            SV();
            TV();
        }
        if (this.Q != null) {
            DuxImageView duxImageView = this.V0;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            View view2 = this.C;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._25y_res_0x7f0abd13)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            View view3 = this.C;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1wa_res_0x7f0ab545)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            View view4 = this.C;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._138_res_0x7f0ab67f)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
    }

    public final void updateTitleBar() {
        int i;
        TextView textView;
        ImageView imageView;
        TextView textView2;
        ImageView imageView2;
        int i2;
        int i3;
        String name;
        TextView textView3;
        View viewFindViewById;
        TextView textView4;
        View viewFindViewById2;
        TextView textView5;
        ImageView imageView3;
        TextView textView6;
        ImageView imageView4;
        View viewFindViewById3;
        FragmentActivity activity;
        View viewFindViewById4;
        String name2;
        TextView textView7;
        ImageView imageView5;
        TextView textView8;
        TextView textView9;
        ImageView imageView6;
        Drawable drawable;
        String name3;
        ActionsOnFavoritesVideos value = this.z.a.getValue();
        if (value == null) {
            i = -1;
        } else {
            i = C10GA.LIZ[value.ordinal()];
        }
        if (i != 2) {
            if (i != 3) {
                if (FavoritesOptBySocialExp.LIZ()) {
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null) {
                        textView7 = (TextView) activity2.findViewById(R.id._1_2_res_0x7f0ab7ba);
                    } else {
                        textView7 = null;
                    }
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        imageView5 = (ImageView) activity3.findViewById(R.id.mzj);
                    } else {
                        imageView5 = null;
                    }
                    FragmentActivity activity4 = getActivity();
                    if (activity4 != null) {
                        textView8 = (TextView) activity4.findViewById(R.id._1_3_res_0x7f0ab7bb);
                        if (textView8 != null) {
                            textView8.setVisibility(4);
                        }
                    } else {
                        textView8 = null;
                    }
                    FragmentActivity activity5 = getActivity();
                    if (activity5 != null) {
                        textView9 = (TextView) activity5.findViewById(R.id._1_1_res_0x7f0ab7b9);
                    } else {
                        textView9 = null;
                    }
                    FragmentActivity activity6 = getActivity();
                    if (activity6 != null) {
                        imageView6 = (ImageView) activity6.findViewById(R.id.mzh);
                    } else {
                        imageView6 = null;
                    }
                    FragmentActivity activity7 = getActivity();
                    if (activity7 != null) {
                        activity7.findViewById(R.id.mzi);
                    }
                    if (ProfileCollectLargeFontModeExp.LIZ()) {
                        if (textView7 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            textView7.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                        }
                        if (imageView5 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(imageView5, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(imageView5, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        if (imageView6 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(imageView6, ProfileLargeFontModeUtil.LJIIZILJ(34));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(imageView6, ProfileLargeFontModeUtil.LJIIZILJ(24));
                        }
                    }
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    if (textView7 != null) {
                        textView7.setText("");
                    }
                    int i4 = 8;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    if (textView8 != null) {
                        FavoritesFolderInfo favoritesFolderInfo = this.Q;
                        if (favoritesFolderInfo != null) {
                            name3 = favoritesFolderInfo.getName();
                        } else {
                            name3 = null;
                        }
                        textView8.setText(name3);
                    }
                    if (textView9 != null) {
                        if (!eW()) {
                            Context context = getContext();
                            if (context != null && dW()) {
                                this.z.e.observe(getViewLifecycleOwner(), new C1308504xU(new ALambdaS486S0200000_13(this, textView9, 33)));
                                textView9.setTextSize(1, 13.0f);
                                ViewGroup.LayoutParams layoutParams = textView9.getLayoutParams();
                                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.rightMargin = DimensUtilKt.getDp(14);
                                    marginLayoutParams.width = DimensUtilKt.getDp(64);
                                    marginLayoutParams.height = DimensUtilKt.getDp(30);
                                    textView9.requestLayout();
                                }
                                textView9.setPadding(0, 0, 0, 0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS4S0300000_2(this, textView9, context, 71));
                            }
                            drawable = null;
                        } else {
                            if (eW()) {
                                i4 = 0;
                            }
                            textView9.setVisibility(i4);
                            textView9.setText("管理");
                            textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView9.getContext(), R.color.TextPrimary));
                            drawable = null;
                            textView9.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f084eaf, null));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS16S0200000_2(this, textView9, 479));
                            ViewGroup.LayoutParams layoutParams2 = textView9.getLayoutParams();
                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = DimensUtilKt.getDp(14);
                                textView9.requestLayout();
                            }
                        }
                    } else {
                        drawable = null;
                    }
                    if (imageView6 != null) {
                        Drawable drawable2 = ContextCompat.getDrawable(imageView6.getContext(), R.drawable.__res_0x7f082ad3);
                        if (drawable2 != null) {
                            if (TiktokSkinHelper.isNightMode()) {
                                DrawableCompat.wrap(drawable2);
                                DrawableCompat.setTint(drawable2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView6.getContext(), R.color.white));
                            }
                        } else {
                            drawable2 = drawable;
                        }
                        imageView6.setImageDrawable(drawable2);
                        imageView6.setEnabled(true);
                        imageView6.setVisibility(0);
                        return;
                    }
                    return;
                }
                TextView textView10 = null;
                FragmentActivity activity8 = getActivity();
                if (activity8 != null) {
                    textView5 = (TextView) activity8.findViewById(R.id._1_2_res_0x7f0ab7ba);
                } else {
                    textView5 = null;
                }
                FragmentActivity activity9 = getActivity();
                if (activity9 != null) {
                    imageView3 = (ImageView) activity9.findViewById(R.id.mzj);
                } else {
                    imageView3 = null;
                }
                FragmentActivity activity10 = getActivity();
                if (activity10 != null && (textView10 = (TextView) activity10.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
                    textView10.setVisibility(4);
                }
                FragmentActivity activity11 = getActivity();
                if (activity11 != null) {
                    textView6 = (TextView) activity11.findViewById(R.id._1_1_res_0x7f0ab7b9);
                } else {
                    textView6 = null;
                }
                FragmentActivity activity12 = getActivity();
                if (activity12 != null) {
                    imageView4 = (ImageView) activity12.findViewById(R.id.mzh);
                } else {
                    imageView4 = null;
                }
                FragmentActivity activity13 = getActivity();
                if (activity13 != null) {
                    viewFindViewById3 = activity13.findViewById(R.id.mzi);
                } else {
                    viewFindViewById3 = null;
                }
                if (ProfileCollectLargeFontModeExp.LIZ()) {
                    if (textView5 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        textView5.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    if (imageView3 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        IndicatorExternalsKt.LIZ(imageView3, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        PandaViewUtils.LJIILIIL(imageView3, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    if (imageView4 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        IndicatorExternalsKt.LIZ(imageView4, ProfileLargeFontModeUtil.LJIIZILJ(34));
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        PandaViewUtils.LJIILIIL(imageView4, ProfileLargeFontModeUtil.LJIIZILJ(24));
                    }
                }
                if (textView10 != null) {
                    FavoritesFolderInfo favoritesFolderInfo2 = this.Q;
                    if (favoritesFolderInfo2 != null) {
                        name2 = favoritesFolderInfo2.getName();
                    } else {
                        name2 = null;
                    }
                    textView10.setText(name2);
                }
                if (textView5 != null) {
                    textView5.setVisibility(4);
                    textView5.setText("");
                }
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                if (imageView4 != null) {
                    imageView4.setEnabled(true);
                    imageView4.setVisibility(0);
                    imageView4.setImageResource(R.drawable.__res_0x7f085842);
                }
                if (textView6 != null) {
                    textView6.setVisibility(4);
                    textView6.setText("");
                }
                if (viewFindViewById3 != null) {
                    UtilityKotlinExtentionsKt.LJ(viewFindViewById3, this.U);
                }
                if (!this.U || (activity = getActivity()) == null || (viewFindViewById4 = activity.findViewById(R.id._1_3_res_0x7f0ab7bb)) == null) {
                    return;
                }
                com.bytedance.common.utility.UIUtils.updateLayoutMargin(viewFindViewById4, DimensUtilKt.getDp(84), 0, DimensUtilKt.getDp(84), 0);
                return;
            }
            FragmentActivity activity14 = getActivity();
            if (activity14 != null) {
                textView3 = (TextView) activity14.findViewById(R.id._1_2_res_0x7f0ab7ba);
            } else {
                textView3 = null;
            }
            FragmentActivity activity15 = getActivity();
            if (activity15 != null) {
                viewFindViewById = activity15.findViewById(R.id.mzj);
            } else {
                viewFindViewById = null;
            }
            FragmentActivity activity16 = getActivity();
            if (activity16 != null) {
                textView4 = (TextView) activity16.findViewById(R.id._1_3_res_0x7f0ab7bb);
                if (textView4 != null) {
                    textView4.setVisibility(4);
                }
            } else {
                textView4 = null;
            }
            FragmentActivity activity17 = getActivity();
            if (activity17 != null) {
                activity17.findViewById(R.id._1_1_res_0x7f0ab7b9);
            }
            FragmentActivity activity18 = getActivity();
            if (activity18 != null) {
                viewFindViewById2 = activity18.findViewById(R.id.mzh);
            } else {
                viewFindViewById2 = null;
            }
            FragmentActivity activity19 = getActivity();
            if (activity19 != null) {
                activity19.findViewById(R.id.mzi);
            }
            if (ProfileCollectLargeFontModeExp.LIZ()) {
                if (textView3 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                }
                if (viewFindViewById != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(viewFindViewById, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(viewFindViewById, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (viewFindViewById2 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(viewFindViewById2, ProfileLargeFontModeUtil.LJIIZILJ(34));
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(viewFindViewById2, ProfileLargeFontModeUtil.LJIIZILJ(24));
                }
            }
            if (textView4 != null) {
                AhaUtil.Companion.getClass();
                textView4.setText(C817760Vvn.LJFF(R.string.__res_0x7f11157a));
                return;
            }
            return;
        }
        TextView textView11 = null;
        FragmentActivity activity20 = getActivity();
        if (activity20 != null) {
            textView = (TextView) activity20.findViewById(R.id._1_2_res_0x7f0ab7ba);
        } else {
            textView = null;
        }
        FragmentActivity activity21 = getActivity();
        if (activity21 != null) {
            imageView = (ImageView) activity21.findViewById(R.id.mzj);
        } else {
            imageView = null;
        }
        FragmentActivity activity22 = getActivity();
        if (activity22 != null && (textView11 = (TextView) activity22.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
            textView11.setVisibility(4);
        }
        FragmentActivity activity23 = getActivity();
        if (activity23 != null) {
            textView2 = (TextView) activity23.findViewById(R.id._1_1_res_0x7f0ab7b9);
        } else {
            textView2 = null;
        }
        FragmentActivity activity24 = getActivity();
        if (activity24 != null) {
            imageView2 = (ImageView) activity24.findViewById(R.id.mzh);
        } else {
            imageView2 = null;
        }
        FragmentActivity activity25 = getActivity();
        if (activity25 != null) {
            activity25.findViewById(R.id.mzi);
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            if (textView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            if (imageView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                ProfileLargeFontModeUtil.LIZ.getClass();
                PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (imageView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                IndicatorExternalsKt.LIZ(imageView2, ProfileLargeFontModeUtil.LJIIZILJ(34));
                ProfileLargeFontModeUtil.LIZ.getClass();
                PandaViewUtils.LJIILIIL(imageView2, ProfileLargeFontModeUtil.LJIIZILJ(24));
            }
        }
        if (textView != null) {
            textView.setVisibility(0);
            AhaUtil.Companion.getClass();
            textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f117b6d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, imageView, 480));
        }
        if (textView11 != null) {
            FavoritesFolderInfo favoritesFolderInfo3 = this.Q;
            if (favoritesFolderInfo3 != null) {
                name = favoritesFolderInfo3.getName();
            } else {
                name = null;
            }
            textView11.setText(name);
        }
        if (imageView != null) {
            if (FavoritesOptBySocialExp.LIZ()) {
                i3 = 8;
            } else {
                i3 = 4;
            }
            imageView.setVisibility(i3);
        }
        if (imageView2 != null) {
            imageView2.setEnabled(false);
            if (FavoritesOptBySocialExp.LIZ()) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            imageView2.setVisibility(i2);
        }
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(4);
        textView2.setText("");
    }

    @Override // X.C10HT, X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (this.f3891m.isShowingEmpty()) {
            return;
        }
        super.handleHasMore(z);
    }

    @Subscribe
    public void onCollectEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.I = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            updateTitleBar();
        }
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            super.showLoadError(exc);
            this.z.d.setValue(4);
        }
    }

    @Override // X.C10HT
    public final void PV(DmtStatusView.Builder builder) {
        if (FavoritesOptBySocialExp.LIZ() && builder != null) {
            this.u.setErrorViewStatus(C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 2029)));
            ViewGroup viewGroup = null;
            View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d32c3, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            builder.LJFF(viewInflate);
            if (viewInflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewInflate;
            }
            this.L = viewGroup;
        }
    }

    public final void oW(String str) {
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        c10geLIZ.LIZIZ = "favorite_page";
        c10geLIZ.LJIILIIL = true;
        c10geLIZ.LJIIIIZZ = this.Q;
        c10geLIZ.LJIIZILJ.putString("mob_panel_enter_from", "folder_page");
        c10geLIZ.LJIIZILJ.putString("mob_panel_evoke_by", str);
        StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
        FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, new ALambdaS869S0100000_38(this, 230), null, null, null);
        Intrinsics.checkNotNullParameter(stepChooseVideos2Favorites, "<set-?>");
        c10geLIZ.LIZ = stepChooseVideos2Favorites;
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        long jLongValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable("current_selected_folder_info", this.Q);
        Long l = this.R;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        outState.putLong("folder_id", jLongValue);
        Integer num = this.S;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        outState.putInt("state_enter_from", iIntValue);
    }

    public final void rW(boolean z) {
        TextView textView;
        View view = this.C;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ns_res_0x7f0aba37)) != null) {
            if (z) {
                textView.setTextColor(UtilityKotlinExtentionsKt.LIZLLL(R.color.TextPrimary));
                textView.setEnabled(true);
            } else {
                textView.setTextColor(UtilityKotlinExtentionsKt.LIZLLL(R.color.__res_0x7f060187));
                textView.setEnabled(false);
            }
        }
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Collection collection;
        List<T> list;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ProfileCoverDiggTintExp.LIZ() && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            if ((obj instanceof String) && obj != null) {
                BaseAdapter baseAdapter = this.n;
                if ((baseAdapter instanceof FavoritesVideoListAdapter) && baseAdapter != null && (collection = baseAdapter.mItems) != null) {
                    for (Object obj2 : collection) {
                        if (Intrinsics.areEqual(((Aweme) obj2).getAid(), obj)) {
                            if (obj2 != null && (list = baseAdapter.mItems) != 0) {
                                int iIndexOf = list.indexOf(obj2);
                                int i = 0;
                                while (baseAdapter.getItemViewType(i) != 0) {
                                    i++;
                                }
                                baseAdapter.notifyItemChanged(iIndexOf + i, 101);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void updateBackground(boolean z) {
        if (!TiktokSkinHelper.isNightMode() && this.f9760O) {
            if (z) {
                FrameLayout frameLayout = this.G;
                if (frameLayout != null) {
                    ViewExtensionsKt.makeGone(frameLayout);
                }
                FrameLayout frameLayout2 = this.G;
                if (frameLayout2 != null) {
                    frameLayout2.setBackgroundColor(0);
                }
                ProfileSerialGradientView profileSerialGradientView = this.H;
                if (profileSerialGradientView != null) {
                    ViewExtensionsKt.makeGone(profileSerialGradientView);
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = this.G;
            if (frameLayout3 != null) {
                ViewExtensionsKt.LJIIIIZZ(frameLayout3);
            }
            ProfileSerialGradientView profileSerialGradientView2 = this.H;
            if (profileSerialGradientView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(profileSerialGradientView2);
            }
            FrameLayout frameLayout4 = this.G;
            if (frameLayout4 == null) {
                return;
            }
            frameLayout4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061629));
        }
    }

    public final void ZV(int i) {
        List data;
        if (!FavoritesOptBySocialExp.LIZ()) {
            return;
        }
        int iMax = Math.max(i, this.N);
        boolean z = true;
        if (iMax != 0) {
            if (iMax != 1) {
                if (iMax != 2) {
                    if (iMax != 3) {
                        if (iMax != 4) {
                            lW();
                            DmtStatusView dmtStatusView = this.f3891m;
                            if (dmtStatusView != null) {
                                C931360aEd.LIZJ(dmtStatusView);
                            }
                        } else {
                            if (this.V) {
                                UV();
                            }
                            this.f3891m.showError();
                        }
                    } else {
                        lW();
                        mW(R.drawable.__res_0x7f084fac, R.string.__res_0x7f116e1c);
                        if (this.V) {
                            UV();
                        }
                    }
                } else {
                    lW();
                    mW(R.drawable.__res_0x7f084fc5, R.string.__res_0x7f116e1b);
                    if (this.V) {
                        UV();
                    }
                }
            } else {
                super.showLoadEmpty();
                lW();
                if (FavoritesOptBySocialExp.LIZ()) {
                    RecyclerView recyclerView = this.l;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                    BaseAdapter baseAdapter = this.n;
                    if (baseAdapter != null) {
                        baseAdapter.setData(null);
                    }
                }
                BaseAdapter baseAdapter2 = this.n;
                if (baseAdapter2 != null) {
                    baseAdapter2.resetShowFooter(false);
                }
            }
        } else {
            lW();
        }
        BaseAdapter baseAdapter3 = this.n;
        if (baseAdapter3 != null && (data = baseAdapter3.getData()) != null && !data.isEmpty()) {
            z = false;
        }
        updateBackground(z);
        this.N = i;
    }

    @Override // X.C10HT
    public final void initView(View view) {
        super.initView(view);
        if (this.f9760O) {
            this.l.setOverScrollMode(2);
            this.l.setLayoutManager(new ScrollTopStaggerdLayoutManager(getContext()));
            this.l.addItemDecoration(new AmeDecoration2Staggered());
            this.l.addOnScrollListener(this.W);
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                C1214150hak.LJIIIIZZ(recyclerView, DimensUtilKt.getDp(12));
            }
            RecyclerView recyclerView2 = this.l;
            if (recyclerView2 != null) {
                recyclerView2.setPadding(0, 0, 0, DimensUtilKt.getDp(0));
            }
            RecyclerView recyclerView3 = this.l;
            if (recyclerView3 != null) {
                recyclerView3.setItemAnimator(null);
                return;
            }
            return;
        }
        this.l.setOverScrollMode(2);
        this.l.setLayoutManager(new ScrollTopLayoutManager(getContext()));
        this.l.addItemDecoration(C19270310Kk.LIZIZ.LJJIJL((int) com.bytedance.common.utility.UIUtils.dip2Px(getContext(), 1.0f)));
        this.l.addOnScrollListener(this.W);
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 != null) {
            C1214150hak.LJIIIIZZ(recyclerView4, DimensUtilKt.getDp(12));
        }
        RecyclerView recyclerView5 = this.l;
        if (recyclerView5 == null) {
            return;
        }
        recyclerView5.setPadding(0, 0, 0, DimensUtilKt.getDp(0));
    }

    public final void nW(View view) {
        TextView textView;
        boolean z;
        int i;
        List data;
        String str;
        if (!eW()) {
            return;
        }
        DmtTextView dmtTextView = this.F;
        if (dmtTextView != null) {
            if (!isPublic()) {
                str = "设置为公开";
            } else {
                str = "设置为私密";
            }
            dmtTextView.setText(str);
        }
        View view2 = this.C;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2ns_res_0x7f0aba37)) != null) {
            BaseAdapter baseAdapter = this.n;
            List data2 = null;
            if (baseAdapter != null) {
                data2 = baseAdapter.getData();
            }
            if (data2 != null && !data2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            textView.setEnabled(!z);
            BaseAdapter baseAdapter2 = this.n;
            if (baseAdapter2 != null && (data = baseAdapter2.getData()) != null && !data.isEmpty()) {
                i = R.color.TextPrimary;
            } else {
                i = R.color.__res_0x7f060187;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i));
        }
        DuxPopover duxPopover = this.B;
        if (duxPopover != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.alpha = 0.85f;
                activity.getWindow().setAttributes(attributes);
            }
            if (FavoritesOptBySocialExp.LIZ()) {
                duxPopover.LJIIIZ = DimensUtilKt.getDp(14);
            }
            PopoverHelper.LIZ.autoOffsetShow(duxPopover, view, 80, true, 0, DimensUtilKt.getDp(Float.valueOf(-4.0f)));
        }
        FavoritesFolderInfo favoritesFolderInfo = this.Q;
        if (favoritesFolderInfo != null) {
            C10H8.LIZLLL(favoritesFolderInfo, "click");
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        FavoritesFolderInfo favoritesFolderInfo;
        Integer numValueOf;
        Long lValueOf;
        String string;
        String string2;
        Long lValueOf2;
        int followStatus;
        boolean z;
        boolean z2;
        boolean z3;
        Long id;
        String name;
        FavoritesFolderInfo favoritesFolderInfo2;
        Drawable drawable;
        Serializable serializable2;
        Long id2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Integer num = null;
        if (arguments == null || (serializable = arguments.getSerializable("current_selected_folder_info")) == null) {
            if (bundle != null) {
                serializable = bundle.getSerializable("current_selected_folder_info");
            } else {
                serializable = null;
            }
        }
        if (serializable instanceof FavoritesFolderInfo) {
            favoritesFolderInfo = (FavoritesFolderInfo) serializable;
        } else {
            favoritesFolderInfo = null;
        }
        this.Q = favoritesFolderInfo;
        Bundle arguments2 = getArguments();
        boolean z4 = false;
        if (arguments2 != null) {
            numValueOf = Integer.valueOf(arguments2.getInt("state_enter_from", 0));
        } else if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("state_enter_from", 0));
        } else {
            numValueOf = null;
        }
        this.S = numValueOf;
        Bundle arguments3 = getArguments();
        long jLongValue = 0;
        if (arguments3 != null) {
            lValueOf = Long.valueOf(arguments3.getLong("folder_id", 0L));
        } else if (bundle != null) {
            lValueOf = Long.valueOf(bundle.getLong("folder_id", 0L));
        } else {
            lValueOf = null;
        }
        this.R = lValueOf;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string = arguments4.getString("previous_page", "");
        } else {
            string = null;
        }
        this.f9759J = string;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string2 = arguments5.getString("enter_from");
        } else {
            string2 = null;
        }
        this.K = string2;
        this.V = Intrinsics.areEqual("message", string2);
        FavoritesFolderInfo favoritesFolderInfo3 = this.Q;
        if (favoritesFolderInfo3 != null && (id2 = favoritesFolderInfo3.getId()) != null && id2.longValue() > 0) {
            FavoritesFolderInfo favoritesFolderInfo4 = this.Q;
            if (favoritesFolderInfo4 != null) {
                lValueOf2 = favoritesFolderInfo4.getId();
            } else {
                lValueOf2 = null;
            }
        } else {
            Long l = this.R;
            if (l != null) {
                jLongValue = l.longValue();
            }
            lValueOf2 = Long.valueOf(jLongValue);
        }
        C10G5 c10g5 = this.z;
        c10g5.i = lValueOf2;
        NextLiveData<Integer> nextLiveData = c10g5.e;
        FavoritesFolderInfo favoritesFolderInfo5 = this.Q;
        if (favoritesFolderInfo5 == null || (followStatus = favoritesFolderInfo5.getFollowStatus()) == null) {
            followStatus = 0;
        }
        nextLiveData.setValue(followStatus);
        Bundle arguments6 = getArguments();
        if (arguments6 != null && (serializable2 = arguments6.getSerializable("current_action_on_favorites_video")) != null) {
            this.z.a.setValue(serializable2);
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z = arguments7.getBoolean("is_from_profile_sub_tab", false);
        } else {
            z = false;
        }
        this.U = z;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z2 = arguments8.getBoolean("is_from_other_homepage_tab", false);
        } else {
            z2 = false;
        }
        this.b1 = z2;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z3 = arguments9.getBoolean("key_is_from_followed_collect_folder_sub_tab", false);
        } else {
            z3 = false;
        }
        this.g1 = z3;
        if (bundle != null) {
            this.c = true;
        }
        Bundle arguments10 = getArguments();
        if (arguments10 != null && arguments10.getBoolean("is_from_after_folder_add_video_after_created_in_profile", false) && (drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f082b8f)) != null) {
            DrawableCompat.wrap(drawable);
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060096));
            DuxToast.showToast(getContext(), "创建成功", drawable);
        }
        fW();
        if (gW()) {
            kW();
        } else {
            jW();
        }
        if (!gW() && this.b1 && (favoritesFolderInfo2 = this.Q) != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("folder_id", favoritesFolderInfo2.getId());
            eventMapBuilder.appendParam("folder_name", favoritesFolderInfo2.getName());
            eventMapBuilder.appendParam("to_user_id", favoritesFolderInfo2.getUserId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("others_favorite_folder_detail_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderDetailShowFromOther", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;)V", ProfileManager.VERSION);
        }
        FavoritesFolderInfo favoritesFolderInfo6 = this.Q;
        if (this.g1) {
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            if (favoritesFolderInfo6 != null) {
                id = favoritesFolderInfo6.getId();
            } else {
                id = null;
            }
            eventMapBuilder2.appendParam("folder_id", id);
            if (favoritesFolderInfo6 != null) {
                name = favoritesFolderInfo6.getName();
            } else {
                name = null;
            }
            eventMapBuilder2.appendParam("folder_name", name);
            if (favoritesFolderInfo6 != null && favoritesFolderInfo6.isPrivate()) {
                num = 1;
            }
            eventMapBuilder2.appendParam("is_private", num);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_favorite_folder_detail_show", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList", "com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList", "setFollowedFolderDetailShowMobEvent", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;)V", "0");
        }
        if (JxRevisitLayoutStyleExp.LIZ() && !this.b1) {
            z4 = true;
        }
        this.f9760O = z4;
    }

    public final void WV(Context context, TextView textView) {
        Integer followStatus;
        if (textView != null && context != null) {
            FavoritesFolderInfo favoritesFolderInfo = this.Q;
            int i = 1;
            if (favoritesFolderInfo != null && (followStatus = favoritesFolderInfo.getFollowStatus()) != null && followStatus.intValue() == 1) {
                i = 2;
            }
            pW(i, textView);
            FavoritesFolderInfo favoritesFolderInfo2 = this.Q;
            getActivity();
            C0MC6.LIZ(context, favoritesFolderInfo2, textView, "folderDetail", new ALambdaS869S0100000_38(this, 228), new ALambdaS869S0100000_38(this, 229));
        }
    }

    @Override // X.C10HT, X.C0XH9
    public final void onLoadMoreResult(List<Object> list, boolean z) {
        if (isViewValid()) {
            this.n.resetLoadMoreState();
            this.n.LLLLZI(list);
            if (list != null && list.isEmpty() && z) {
                loadMore();
            } else {
                this.f3891m.setVisibility(4);
                if (this.l.getVisibility() == 4) {
                    this.l.setVisibility(0);
                }
            }
            this.f3892t = z;
            handleHasMore(z);
        }
    }

    public final void mW(int i, int i2) {
        ViewGroup viewGroup = this.L;
        if (viewGroup != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.li7);
            AppCompatTextView appCompatTextView = null;
            if (imageView != null) {
                imageView.setImageResource(i);
            } else {
                imageView = null;
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3nr_res_0x7f0ac086);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(viewGroup.getContext().getString(i2));
                appCompatTextView = appCompatTextView2;
            }
            if (ProfileCollectLargeFontModeExp.LIZ()) {
                if (imageView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(56));
                    IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(56));
                }
                if (appCompatTextView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
                }
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3ns_res_0x7f0ac087);
                if (appCompatTextView3 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    appCompatTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
                }
            }
        }
        DmtStatusView dmtStatusView = this.f3891m;
        if (dmtStatusView != null) {
            dmtStatusView.showError2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    @Override // X.C10HT, X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.util.List<java.lang.Object> r6, boolean r7) {
        /*
            r5 = this;
            r5.TV()
            X.10G5 r0 = r5.z
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.b
            r4 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.setValue(r0)
            int r0 = r5.N
            if (r0 != 0) goto L16
            super.onRefreshResult(r6, r7)
        L16:
            r1 = 1
            if (r6 == 0) goto L5d
            boolean r0 = r6.isEmpty()
            if (r0 != r1) goto L26
            if (r7 != 0) goto L24
            r5.showLoadEmpty()
        L24:
            if (r6 == 0) goto L5d
        L26:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L5d
            r0 = 0
        L2d:
            r0 = r0 ^ 1
            r5.rW(r0)
            int r0 = r5.N
            if (r0 != 0) goto L50
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L50
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r3 = r5.f3891m
            if (r3 == 0) goto L50
            X.10Gz r2 = new X.10Gz
            r2.<init>()
            r0 = 100
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L50:
            if (r6 == 0) goto L58
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L59
        L58:
            r4 = 1
        L59:
            r5.updateBackground(r4)
            return
        L5d:
            r0 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList.onRefreshResult(java.util.List, boolean):void");
    }

    public final void onVideoMovedSuccess(long j, FavoritesFolderInfo favoritesFolderInfo) {
        String name;
        this.z.b.setValue(0);
        if (favoritesFolderInfo != null) {
            C10H8.LJIIIIZZ(j, favoritesFolderInfo);
        }
        tryRefreshList();
        EventBusWrapper.post(new FavoriteFolderRefreshEvent());
        Context context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已收藏到\"");
        Long id = null;
        if (favoritesFolderInfo != null) {
            name = favoritesFolderInfo.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append('\"');
        DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb)).show();
        C2018807ol c2018807olLIZ = C10GB.LIZ(this);
        if (c2018807olLIZ != null) {
            if (favoritesFolderInfo != null) {
                id = favoritesFolderInfo.getId();
            }
            c2018807olLIZ.Yk1(id, ActionsOnFavoritesVideos.ACTION_MANAGE_IN_BATCH);
        }
        onBackPress();
    }

    public final void pW(int i, TextView textView) {
        Context context = getContext();
        if (context != null && textView != null) {
            if (i == 1) {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba1));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                textView.setBackgroundResource(R.drawable.__res_0x7f084eb0);
            } else {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba2));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                textView.setBackgroundResource(R.drawable.__res_0x7f084ead);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, java.lang.Boolean] */
    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DuxButton duxButton;
        DuxButton duxButton2;
        FrameLayout frameLayout;
        ViewParent parent;
        DuxPopover duxPopoverBuild;
        boolean z;
        View viewFindViewById;
        TextView textView;
        int i;
        ImageView imageView;
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        DmtTextView dmtTextView5;
        View view2;
        int dp;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.z.d.observe(this, new C1308504xU(new ALambdaS912S0100000_28(this, 105)));
        ActionsOnFavoritesVideos value = this.z.a.getValue();
        ActionsOnFavoritesVideos actionsOnFavoritesVideos = ActionsOnFavoritesVideos.ACTION_VIEW_ALL_FAVORITES_VIDEOS;
        if (value != actionsOnFavoritesVideos) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        }
        updateTitleBar();
        ActionsOnFavoritesVideos value2 = this.z.a.getValue();
        ProfileSerialGradientView profileSerialGradientView = null;
        if (value2 != actionsOnFavoritesVideos && value2 != ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d32cb, (ViewGroup) null);
            if (viewInflate != null) {
                if (FavoritesOptBySocialExp.LIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(DimensUtilKt.getDp(150), -2));
                }
                if (ProfileCollectLargeFontModeExp.LIZ()) {
                    AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1mj_res_0x7f0ab3ba);
                    if (appCompatTextView != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ns_res_0x7f0aba37);
                    if (appCompatTextView2 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._25y_res_0x7f0abd13);
                    if (appCompatTextView3 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1wa_res_0x7f0ab545);
                    if (appCompatTextView4 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._138_res_0x7f0ab67f);
                    if (appCompatTextView5 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView5.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                }
            } else {
                viewInflate = null;
            }
            this.C = viewInflate;
            if (this.U && !FavoritesOptBySocialExp.LIZ()) {
                View view3 = this.C;
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1mj_res_0x7f0ab3ba)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
                View view4 = this.C;
                if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4ni_res_0x7f0ac6c9)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
            FragmentActivity activity = getActivity();
            if (activity != null && (view2 = this.C) != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(false);
                builder.setView(view2);
                builder.setOutSideTouchable(true);
                builder.setNeedArrow(true);
                if (FavoritesOptBySocialExp.LIZ()) {
                    dp = DimensUtilKt.getDp(14);
                } else {
                    dp = 0;
                }
                builder.setYOffset(dp);
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0WEu
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            WindowManager.LayoutParams attributes = currentActivity.getWindow().getAttributes();
                            attributes.alpha = 1.0f;
                            currentActivity.getWindow().setAttributes(attributes);
                        }
                    }
                });
                AhaUtil.Companion.getClass();
                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary));
                builder.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060144);
                duxPopoverBuild = builder.build();
            } else {
                duxPopoverBuild = null;
            }
            this.B = duxPopoverBuild;
            if (duxPopoverBuild != null) {
                duxPopoverBuild.setEnableAutoDismiss(false);
            }
            View view5 = this.C;
            if (view5 != null && (dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._138_res_0x7f0ab67f)) != null) {
                if (FavoritesOptBySocialExp.LIZ()) {
                    dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView5.getContext(), R.color.__res_0x7f060156));
                }
                AhaUtil.Companion.getClass();
                dmtTextView5.setText(C817760Vvn.LJFF(R.string.__res_0x7f117c81));
                cW(dmtTextView5, this, new ALambdaS922S0100000_38(this, 326));
            }
            View view6 = this.C;
            if (view6 != null && (dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._25y_res_0x7f0abd13)) != null) {
                cW(dmtTextView4, this, new ALambdaS922S0100000_38(this, 327));
            }
            View view7 = this.C;
            if (view7 != null && (dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._2ns_res_0x7f0aba37)) != null) {
                cW(dmtTextView3, this, new ALambdaS922S0100000_38(this, 328));
            }
            View view8 = this.C;
            if (view8 != null && (dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1mj_res_0x7f0ab3ba)) != null) {
                cW(dmtTextView2, this, new ALambdaS886S0100000_2(this, 208));
            }
            if (FavoritesOptBySocialExp.LIZ()) {
                View view9 = this.C;
                if (view9 != null && (dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._1wa_res_0x7f0ab545)) != null) {
                    dmtTextView.setVisibility(0);
                    cW(dmtTextView, this, new ALambdaS912S0100000_28(this, 104));
                } else {
                    dmtTextView = null;
                }
                this.F = dmtTextView;
                View view10 = this.C;
                if (view10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.f_c_res_0x7f0a2ce7)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            FavoritesFolderInfo favoritesFolderInfo = this.Q;
            if (favoritesFolderInfo != null && favoritesFolderInfo.getVideosCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            rW(z);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (imageView = (ImageView) activity2.findViewById(R.id.mzh)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0200000_28(imageView, this, 6));
                if (gW()) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                    }
                } else {
                    imageView.setVisibility(8);
                }
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (textView = (TextView) activity3.findViewById(R.id._1_1_res_0x7f0ab7b9)) != null) {
                if (FavoritesOptBySocialExp.LIZ() && eW()) {
                    i = 0;
                } else {
                    i = 4;
                }
                textView.setVisibility(i);
                if (ProfileCollectLargeFontModeExp.LIZ()) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                }
            }
            FragmentActivity activity4 = getActivity();
            if (activity4 != null && (viewFindViewById = activity4.findViewById(R.id.mzi)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2028));
            }
        }
        if (this.T == null) {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d32c6, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            this.T = (ConstraintLayout) viewInflate2;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(12, 1);
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                parent = recyclerView.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
            ((ViewGroup) parent).addView(this.T, layoutParams2);
            ConstraintLayout constraintLayout = this.T;
            if (constraintLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, null);
            }
            AhaUtil.Companion.getClass();
            this.l.setPadding(0, 0, 0, C1865690yXc.LIZ(56.0f));
        }
        ConstraintLayout constraintLayout2 = this.T;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.T;
        if (constraintLayout3 != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.cki);
        } else {
            duxButton = null;
        }
        this.D = duxButton;
        if (duxButton != null) {
            duxButton.setEnabled(false);
        }
        ConstraintLayout constraintLayout4 = this.T;
        if (constraintLayout4 != null) {
            duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id.cnq);
        } else {
            duxButton2 = null;
        }
        this.E = duxButton2;
        if (duxButton2 != null) {
            duxButton2.setEnabled(false);
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            DuxButton duxButton3 = this.D;
            if (duxButton3 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                duxButton3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
            }
            DuxButton duxButton4 = this.E;
            if (duxButton4 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                duxButton4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
            }
        }
        RV();
        aW();
        View view11 = getView();
        if (view11 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.i0__res_0x7f0a3dcc);
        } else {
            frameLayout = null;
        }
        this.G = frameLayout;
        View view12 = getView();
        if (view12 != null) {
            profileSerialGradientView = (ProfileSerialGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.u0g);
        }
        this.H = profileSerialGradientView;
        updateBackground(true);
        this.z.a.observe(this, new C1308504xU(new ALambdaS922S0100000_38(this, 329)));
        this.z.b.observe(this, new C1308504xU(new ALambdaS922S0100000_38(this, 330)));
    }

    public static final void cW(DmtTextView dmtTextView, FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, Function1 function1) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS1S0400000_2(dmtTextView, function1, dmtTextView, favoritesSubFragmentVideoList, 15));
    }
}
