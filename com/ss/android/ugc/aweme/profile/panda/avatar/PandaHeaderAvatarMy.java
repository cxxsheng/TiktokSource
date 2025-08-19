package com.ss.android.ugc.aweme.profile.panda.avatar;

import X.AnonymousClass1087;
import X.C098S;
import X.C108N;
import X.C108Q;
import X.C10K4;
import X.C10RI;
import X.C10TZ;
import X.C112J;
import X.C112K;
import X.C1783520wP5;
import X.C1883240yzv;
import X.C1883960z15;
import X.C19348710g6;
import X.C19498111Aa;
import X.C19498411Ad;
import X.C1AVY;
import X.C207700kK;
import X.C215300lY;
import X.C21606319aM;
import X.C21629419e5;
import X.C539690KzM;
import X.C815490Vs8;
import X.C819550Vyg;
import X.C819590Vyk;
import X.InterfaceC539680KzL;
import Y.AObjectS175S0100000_38;
import android.util.Pair;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.ITwiceVerifyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.clonex.CloneXSmartAvatarView;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.clonex.CloneXGuideChangeAvatarTrigger;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaHeaderLiveUtils;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class PandaHeaderAvatarMy extends PandaHeaderAvatar implements InterfaceC539680KzL, C108Q {
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f11824J;
    public DmtTextView K;
    public AvatarPresenter L;
    public ImageView M;
    public boolean Q;
    public Integer S;
    public final IMainService N = MainServiceImpl.createIMainServicebyMonsterPlugin(false);

    /* renamed from: O, reason: collision with root package name */
    public final UserPresenter f11825O = new UserPresenter(1);
    public final C19498411Ad P = new C19498411Ad(this);
    public boolean R = true;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderAvatarMy";
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final void LJJIIZI() {
        super.LJJIIZI();
        ViewUtils.LJ(this.s);
        if (C215300lY.LIZ) {
            this.S = null;
        }
        LLD();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLLILLLL() {
        C10TZ c10tz;
        User user = this.v;
        if (user == null) {
            return;
        }
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        if ((basePandaFragmentLJJJIL instanceof MyPandaFragment) && basePandaFragmentLJJJIL != null && (c10tz = basePandaFragmentLJJJIL.f) != null && c10tz.i) {
            Lazy lazy = PandaHeaderLiveUtils.LIZ;
            PandaHeaderLiveUtils.LIZIZ(user, LJJJJLL(), LJJIJLIJ(), true, this.n, null);
        }
    }

    public final void LLD() {
        int iLJIIL = PandaViewUtils.LJIIL(2.0f);
        View view = this.I;
        if (view != null) {
            LayoutParamExtensionsKt.setLayoutMarginBottom(view, iLJIIL);
        }
        View view2 = this.I;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJII(iLJIIL, view2);
        }
        View view3 = this.I;
        if (view3 != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(view3, iLJIIL);
        }
        View view4 = this.I;
        if (view4 != null) {
            LayoutParamExtensionsKt.LJFF(view4, iLJIIL);
        }
    }

    public final void LL() {
        Boolean boolValueOf;
        DmtTextView dmtTextView = this.K;
        if (dmtTextView != null) {
            boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(dmtTextView));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C10RI.LJIJJ(MathKt__MathJVMKt.roundToInt(41.6f), this.f11824J);
            ImageView imageView = this.M;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.M;
        if (imageView2 != null) {
            UtilityKotlinExtentionsKt.LJ(imageView2, false);
        }
        C10RI.LJIJJ(MathKt__MathJVMKt.roundToInt(31.199999f), this.M);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.3f);
        ImageView imageView3 = this.M;
        if (imageView3 == null) {
            return;
        }
        imageView3.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        FragmentActivity fragmentActivityLJJIJIIJI;
        if (this.R && LJJJLZIJ() && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null && !fragmentActivityLJJIJIIJI.isFinishing()) {
            if (this.L == null) {
                AvatarPresenter avatarPresenter = new AvatarPresenter();
                avatarPresenter.setMobInfo("personal_homepage", "click_head");
                this.L = avatarPresenter;
                avatarPresenter.bindView(this);
                AvatarPresenter avatarPresenter2 = this.L;
                if (avatarPresenter2 != null) {
                    avatarPresenter2.initHeadUploadHelper(LJJIJIIJI(), LJJJIL());
                }
            }
            C819550Vyg.LIZJ(LJJIJIIJI(), this.L, LJJJIL(), true);
        }
        this.R = false;
        User user = this.v;
        if (user != null) {
            LJL(user.isLive(), false, PandaHeaderAvatar.DisplayLiveSource.DEFAULT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJL() {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy.LJLJL():void");
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        AvatarPresenter avatarPresenter = this.L;
        if (avatarPresenter != null) {
            avatarPresenter.uploadAvatar();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJJZ(user);
        LLD();
    }

    public final void LJZL(boolean z) {
        if (z) {
            ViewUtils.LJ(this.s);
            return;
        }
        User user = this.v;
        if (user != null && user.isAvatarAuditing()) {
            ViewUtils.LJIILLIIL(this.s);
        } else {
            ViewUtils.LJ(this.s);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        AvatarPresenter avatarPresenter = this.L;
        if (avatarPresenter != null) {
            avatarPresenter.dismissProgressDialog();
        }
        C819590Vyk.LJFF(LJJIJIIJI(), exc, R.string.__res_0x7f1101c1);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLIIIL(UrlModel urlModel) {
        UrlModel urlModel2;
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        final CloneXSmartAvatarView cloneXSmartAvatarView = this.k;
        if (cloneXSmartAvatarView == null) {
            return;
        }
        Object tag = cloneXSmartAvatarView.getTag();
        if (tag instanceof UrlModel) {
            urlModel2 = (UrlModel) tag;
        } else {
            urlModel2 = null;
        }
        if (!C19498111Aa.LIZ(urlModel2, urlModel)) {
            cloneXSmartAvatarView.setTag(urlModel);
            C1883240yzv.LIZ(cloneXSmartAvatarView, urlModel, this.e, new C1883960z15() { // from class: X.11Ae
                @Override // X.C1883970z16, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    cloneXSmartAvatarView.setTag(null);
                }
            });
        }
        View view = this.I;
        if (view != null) {
            view.setVisibility(8);
        }
        LJZL(true);
        LL();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJZI(PandaEventViewModel.PageVisibleChangedEvent event) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJZI(event);
        if (event.isVisible() && C1AVY.b.LIZ() && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null) {
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivityLJJIJIIJI, fragmentActivityLJJIJIIJI), CloneXGuideChangeAvatarTrigger.LIZ);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        AvatarPresenter avatarPresenter = this.L;
        if (avatarPresenter != null) {
            avatarPresenter.dismissProgressDialog();
        }
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(LJJIJIIJI(), R.string.__res_0x7f1101c1).show();
        } else {
            this.f11825O.updateAvatar(avatarUri);
            this.P.LIZ = avatarUri;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJJZZIII(User user) {
        if (user == null) {
            return;
        }
        Pair pairLIZLLL = C21606319aM.LIZLLL(LJJIJIIJIL(), user, "displayFormatStatusView");
        if (!user.isLive() && ((Boolean) pairLIZLLL.first).booleanValue()) {
            SmartImageView smartImageView = this.f11822m;
            if (smartImageView != null) {
                if (smartImageView.getVisibility() != 0) {
                    smartImageView.setVisibility(0);
                }
                C21606319aM.LJFF(smartImageView, true, ((FormatMyProfileAvatarStatus) pairLIZLLL.second).getCode());
                SmartAvatarBorderView smartAvatarBorderView = this.j;
                if (smartAvatarBorderView != null) {
                    smartAvatarBorderView.setBackgroundResource(0);
                }
                SmartAvatarBorderView smartAvatarBorderView2 = this.j;
                if (smartAvatarBorderView2 != null) {
                    smartAvatarBorderView2.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.f11822m;
        if (smartImageView2 != null && smartImageView2.getVisibility() == 0) {
            SmartImageView smartImageView3 = this.f11822m;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(8);
                smartImageView3.stopAnimation();
            }
            LJLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJLJI(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayUserHeaderWithFile ");
        sb.append(localFile.getAbsoluteFile());
        C1783520wP5.LIZ("PandaHeaderAvatarMy", StringBuilderCache.release(sb));
        CloneXSmartAvatarView cloneXSmartAvatarView = this.k;
        if (cloneXSmartAvatarView != null) {
            int[] iArrLIZ = C10K4.LIZ(102);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f084253);
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.LJJIZ = false;
            lightenImageRequestBuilderLoad.into(cloneXSmartAvatarView);
            lightenImageRequestBuilderLoad.display();
        }
        LJZL(true);
        LL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = null;
        if (event.LIZ == 15 && this.N.isMainPage(LJJIJIIJI())) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            IAvatarDecorationViewService.LIZ.getClass();
            AnonymousClass1087.LIZJ(aweme);
        }
        if (event.LIZ == 15 && this.N.isMainPage(LJJIJIIJI())) {
            Object obj2 = event.LIZIZ;
            if (obj2 instanceof Aweme) {
                aweme2 = (Aweme) obj2;
            }
            if (!C815490Vs8.LIZIZ() || !PrivacyPermissionService.LIZIZ.LIZ(aweme2)) {
                C108N.LIZLLL(1);
                C108N.LIZJ(1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(final com.ss.android.ugc.aweme.base.model.UrlModel r8) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy.LJLIIL(com.ss.android.ugc.aweme.base.model.UrlModel):void");
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (i == 4) {
            AvatarPresenter avatarPresenter = this.L;
            if (avatarPresenter != null) {
                avatarPresenter.dismissProgressDialog();
            }
            SingleObserver<String> singleObserver = new SingleObserver<String>() { // from class: X.11AW
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DmtToast.makeNeutralToast(this.a.LJJIJIIJI(), R.string.__res_0x7f1170f7).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String o) {
                    Intrinsics.checkNotNullParameter(o, "o");
                    C19498411Ad c19498411Ad = this.a.P;
                    AvatarUri avatarUri = c19498411Ad.LIZ;
                    if (avatarUri != null) {
                        c19498411Ad.LIZIZ.onAvatarUploadSuccess(avatarUri);
                        c19498411Ad.LIZ = null;
                    }
                }
            };
            ITwiceVerifyService iTwiceVerifyServiceLIZIZ = TwiceVerifyManager.LIZIZ();
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            Intrinsics.checkNotNull(exc);
            if (!iTwiceVerifyServiceLIZIZ.LIZ(fragmentActivityLJJIJIIJI, exc, singleObserver)) {
                C819590Vyk.LJFF(LJJIJIIJI(), exc, R.string.__res_0x7f1170f7);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJJJJZI = super.LJJJJZI(viewGroup, activity);
        ImageView imageView2 = null;
        if (viewLJJJJZI != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id.sa7);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewLJJJJZI != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id.sa8);
        } else {
            imageView = null;
        }
        this.f11824J = imageView;
        if (viewLJJJJZI != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id.sa9);
        } else {
            dmtTextView = null;
        }
        this.K = dmtTextView;
        if (viewLJJJJZI != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id.c1d);
        }
        this.M = imageView2;
        this.f11825O.bindView(this);
        View view = this.I;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f084f10);
        }
        LLD();
        LJLLLL();
        LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, BuildConfig.VERSION_CODE));
        return viewLJJJJZI;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar
    public final void LJL(boolean z, boolean z2, PandaHeaderAvatar.DisplayLiveSource source) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C207700kK.LIZ()) {
            z = false;
        }
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            aweme = c19348710g6LJJJJLL.LIZIZ;
        } else {
            aweme = null;
        }
        if (!PandaHeaderAvatar.LJJLJ(aweme) && z && this.y) {
            LJLLL();
        } else {
            LJLLJ();
        }
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 == 4) {
                if (i == 2) {
                    if (!StringExtKt.isNotNullOrEmpty(toast)) {
                        toast = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1170f7);
                        Intrinsics.checkNotNull(toast);
                    }
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), toast).show();
                    return;
                }
                if (i == 1 && StringExtKt.isNotNullOrEmpty(toast)) {
                    z2 = true;
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), toast).show();
                }
                AvatarPresenter avatarPresenter = this.L;
                if (avatarPresenter != null) {
                    avatarPresenter.dismissProgressDialog();
                }
                User user2 = this.v;
                if (user2 != null) {
                    LJLIL(user2);
                }
                C539690KzM.LIZ(i2, !z2);
                UserProfileTaskManager.LJI();
                return;
            }
            return;
        }
        C539690KzM.LIZ(i2, false);
        UserProfileTaskManager.LJII();
    }
}
