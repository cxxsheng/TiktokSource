package com.ss.android.ugc.aweme.profile.clonex;

import X.AnonymousClass1087;
import X.C0L4O;
import X.C1020003s3;
import X.C10QT;
import X.C10W6;
import X.C11B1;
import X.C11B2;
import X.C11B3;
import X.C158900cS;
import X.C159000cT;
import X.C1783520wP5;
import X.C192374107t;
import X.C19295010Tx;
import X.C194890116n;
import X.C1AVR;
import X.C1AVS;
import X.C1AVU;
import X.C1AVZ;
import X.C218600m5;
import X.C939240aRL;
import X.InterfaceC19407610pb;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXKevaUtils;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.profile.clonex.CloneXServiceImpl;
import com.ss.android.ugc.aweme.profile.clonex.CloneXVirtualStateLoopController;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserPermissionStruct;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class CloneXServiceImpl implements ICloneXService, WeakHandler.IHandler {
    public static volatile CloneXServiceImpl h;
    public User b;
    public boolean d;
    public final MutableLiveData<C1AVR> a = new MutableLiveData<>();
    public boolean c = true;
    public final UserPresenter e = new UserPresenter() { // from class: X.0LKP
        @Override // com.ss.android.ugc.aweme.profile.presenter.UserPresenter
        public final void handleException(Exception exc, int i) {
            super.handleException(exc, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UserPresenter handleException type=");
            sb.append(i);
            C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.profile.presenter.UserPresenter
        public final void handleUserInfoUpdateResult(int i, User user, String toast, boolean z, int i2) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(toast, "toast");
            if (i2 != 129 && i2 != 130) {
                return;
            }
            if (i != 0 && i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UserPresenter handleException type=");
                sb.append(i2);
                C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UserPresenter handleUpdateSuccess type=");
            sb2.append(i2);
            C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb2));
        }
    };
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 535));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(543));

    public static CloneXServiceImpl LJIJJ() {
        if (h == null) {
            synchronized (CloneXServiceImpl.class) {
                if (h == null) {
                    h = new CloneXServiceImpl();
                }
            }
        }
        return h;
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final LiveData<C1AVR> LJFF() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final InterfaceC19407610pb LIZLLL() {
        return new C10QT();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final IInterceptor LJII() {
        return new IInterceptor() { // from class: X.1AVV
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CloneXInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                String host2;
                String path2;
                String host3;
                Uri uri;
                Uri uri2;
                Uri uri3;
                Uri uri4;
                Uri uri5;
                Uri uri6;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("//");
                String path3 = null;
                if (routeIntent != null && (uri6 = routeIntent.getUri()) != null) {
                    host = uri6.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri5 = routeIntent.getUri()) != null) {
                    path = uri5.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                if (!TextUtils.equals(StringBuilderCache.release(sb), "//avatar/anchor_virtual_avatar")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("//");
                    if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
                        host2 = uri4.getHost();
                    } else {
                        host2 = null;
                    }
                    sb2.append(host2);
                    if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
                        path2 = uri3.getPath();
                    } else {
                        path2 = null;
                    }
                    sb2.append(path2);
                    if (!TextUtils.equals(StringBuilderCache.release(sb2), "//avatar/create")) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("//");
                        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                            host3 = uri2.getHost();
                        } else {
                            host3 = null;
                        }
                        sb3.append(host3);
                        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                            path3 = uri.getPath();
                        }
                        sb3.append(path3);
                        if (!TextUtils.equals(StringBuilderCache.release(sb3), "//avatar/duet")) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                if (C1AVY.b.LIZ()) {
                    return false;
                }
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), CloneXVirtualAvatarSettings.LIZ().getCloneXUnableToast()).show();
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final C1AVR LJIIIZ() {
        return LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIILJJIL() {
        return C19295010Tx.LJJIJ(AccountProxyService.userService().getCurUser());
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LIZ() {
        boolean z = C158900cS.LIZ;
        if (C158900cS.LIZ) {
            if (this.c || this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LIZIZ() {
        if (LIZ() && LJIJJLI().LJ()) {
            this.e.setAvatarCategory(true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "没有虚拟形象头像", 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LJIILIIL() {
        String uid;
        Lazy lazy = CloneXKevaUtils.LIZ;
        User user = this.b;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        Keva kevaLIZ = CloneXKevaUtils.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append("_clonex_avatar_guide");
        kevaLIZ.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final C1AVR LJIJJLI() {
        if (this.a.getValue() == null) {
            C1783520wP5.LIZ("CloneXVirtualAppearanceServiceImpl", "getCurrentCloneXProfileModel currentCloneXEmotionModel==null??");
            return new C1AVR(null, null);
        }
        C1AVR value = this.a.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public CloneXServiceImpl() {
        AccountProxyService.get().userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1AVQ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "CloneXServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                CloneXServiceImpl cloneXServiceImpl = this.a;
                cloneXServiceImpl.b = null;
                cloneXServiceImpl.a.postValue(null);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String nickname;
                if (!this.a.LIZ()) {
                    return;
                }
                if (user != null) {
                    this.a.LJJ(user, false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLogin ");
                if (user != null) {
                    nickname = user.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.LJJ(newUser, true);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                if (!this.a.LIZ()) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserInfoUpdate newUser = ");
                sb.append(this.a.LJIL(newUser));
                sb.append("，oldUser = ");
                sb.append(this.a.LJIL(user));
                C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
                this.a.LJJ(newUser, true);
            }
        });
        if (AccountProxyService.get().userService().isLogin()) {
            User curUser = AccountProxyService.get().userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            LJJ(curUser, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJI() {
        boolean z;
        boolean z2;
        String uid;
        if (!LIZ() || C218600m5.LIZ) {
            return false;
        }
        C1AVR c1avrLJIJJLI = LJIJJLI();
        boolean z3 = true;
        if (c1avrLJIJJLI.LJ && !c1avrLJIJJLI.LJI() && (c1avrLJIJJLI.LJFF() || c1avrLJIJJLI.LIZIZ() != null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = CloneXKevaUtils.LIZ;
            User user = this.b;
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            Keva kevaLIZ = CloneXKevaUtils.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uid);
            sb.append("_clonex_avatar_guide");
            if (!kevaLIZ.getBoolean(StringBuilderCache.release(sb), false)) {
                C1783520wP5.LIZ("CloneXServiceImpl", "isNeedShowChangeAvatarGuide true");
                return true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isNeedShowChangeAvatarGuide false, isNeedShowAvatar=");
        if (c1avrLJIJJLI.LJ && !c1avrLJIJJLI.LJI() && (c1avrLJIJJLI.LJFF() || c1avrLJIJJLI.LIZIZ() != null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(",ifHasLocalCloneXVirtual()=");
        sb2.append(c1avrLJIJJLI.LJFF());
        sb2.append(" ,getCloneXAnimUrlModel=");
        if (c1avrLJIJJLI.LIZIZ() == null) {
            z3 = false;
        }
        sb2.append(z3);
        C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        this.e.handleMsg(message);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIIIIZZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return LJIILL(user).LIZLLL();
    }

    public static C1AVR LJIJI(User user) {
        C1AVR c1avr = new C1AVR(null, null);
        c1avr.LIZ = user.userVirtualCharacter;
        c1avr.LIZIZ = user.userVirtualEmotion;
        c1avr.LIZJ = user;
        return c1avr;
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!LIZ()) {
            return false;
        }
        return LJIILL(user).LJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final C1AVR LJIILL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (C10W6.LJIL(user)) {
            C1AVR value = this.a.getValue();
            if (value == null) {
                return LJIJI(user);
            }
            return value;
        }
        return LJIJI(user);
    }

    public final void LJIJ(C1AVR c1avr) {
        if (ThreadUtils.isMainThread()) {
            this.a.setValue(c1avr);
        } else {
            this.a.postValue(c1avr);
        }
    }

    public final String LJIL(User user) {
        String nickname;
        UserVirtualCharacterStruct userVirtualCharacterStruct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name = ");
        UserVirtualEmotionStruct userVirtualEmotionStruct = null;
        if (user != null) {
            nickname = user.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" hasUserCloneXModel =");
        if (user != null) {
            userVirtualCharacterStruct = user.userVirtualCharacter;
        } else {
            userVirtualCharacterStruct = null;
        }
        sb.append(userVirtualCharacterStruct);
        sb.append("，hasEmotion=");
        if (user != null) {
            userVirtualEmotionStruct = user.userVirtualEmotion;
        }
        sb.append(userVirtualEmotionStruct);
        sb.append("，isEnable=");
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJ(User user, C11B3 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        C1AVR c1avrLJIILL = LJIILL(user);
        if (c1avrLJIILL.LJFF() && c1avrLJIILL.LJI()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final File LJIIJJI(User user, C11B3 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        return new File(LJIILL(user).LIZJ());
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final UrlModel LJIIJ(User user, C11B1 from) {
        UrlModel urlModel;
        UrlModel urlModel2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!LIZJ(user, from)) {
            return null;
        }
        C1AVR c1avrLJIILL = LJIILL(user);
        if (Intrinsics.areEqual(from, C11B2.LIZ)) {
            UserVirtualCharacterStruct userVirtualCharacterStruct = c1avrLJIILL.LIZ;
            if (userVirtualCharacterStruct != null) {
                UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = userVirtualCharacterStruct.virtualAnimAvatar;
                if (userVirtualAnimAvatarStruct != null && (urlModel2 = userVirtualAnimAvatarStruct.smallVirtualAvatar) != null) {
                    return urlModel2;
                }
                UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct2 = userVirtualCharacterStruct.virtualAnimAvatar;
                if (userVirtualAnimAvatarStruct2 != null) {
                    return userVirtualAnimAvatarStruct2.largeVirtualAvatar;
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(from, C11B3.LIZ)) {
            UserVirtualCharacterStruct userVirtualCharacterStruct2 = c1avrLJIILL.LIZ;
            if (userVirtualCharacterStruct2 != null) {
                UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct3 = userVirtualCharacterStruct2.virtualAnimAvatar;
                if (userVirtualAnimAvatarStruct3 != null && (urlModel = userVirtualAnimAvatarStruct3.largeVirtualAvatar) != null) {
                    return urlModel;
                }
                UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct4 = userVirtualCharacterStruct2.virtualAnimAvatar;
                if (userVirtualAnimAvatarStruct4 != null) {
                    return userVirtualAnimAvatarStruct4.smallVirtualAvatar;
                }
            }
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LIZJ(User user, C11B1 from) {
        boolean z;
        boolean z2;
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct;
        UrlModel urlModel;
        List<String> urlList;
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct2;
        UrlModel urlModel2;
        List<String> urlList2;
        AvatarDecoration avatarDecoration;
        AvatarDecoration avatarDecoration2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        C1AVR c1avrLJIILL = LJIILL(user);
        if (LIZ() && !c1avrLJIILL.LJFF() && c1avrLJIILL.LJI() && (!user.isLive() || !C939240aRL.LIZ() || user.isBlock())) {
            IAvatarDecorationViewService.LIZ.getClass();
            if (AnonymousClass1087.LIZIZ(user) && user.getAvatarDecoration() != null && (((avatarDecoration = user.getAvatarDecoration()) != null && avatarDecoration.getDynamicSourceUrlProfile() != null) || ((avatarDecoration2 = user.getAvatarDecoration()) != null && avatarDecoration2.getSourceUrl() != null))) {
                return false;
            }
            if (Intrinsics.areEqual(from, C11B2.LIZ) && !CloneXVirtualAvatarSettings.LIZ().getFeedUseDynamicAvatar()) {
                return false;
            }
            UserVirtualCharacterStruct userVirtualCharacterStruct = c1avrLJIILL.LIZ;
            if (userVirtualCharacterStruct != null && (userVirtualAnimAvatarStruct2 = userVirtualCharacterStruct.virtualAnimAvatar) != null && (urlModel2 = userVirtualAnimAvatarStruct2.largeVirtualAvatar) != null && (urlList2 = urlModel2.getUrlList()) != null && (!urlList2.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            UserVirtualCharacterStruct userVirtualCharacterStruct2 = c1avrLJIILL.LIZ;
            if (userVirtualCharacterStruct2 != null && (userVirtualAnimAvatarStruct = userVirtualCharacterStruct2.virtualAnimAvatar) != null && (urlModel = userVirtualAnimAvatarStruct.smallVirtualAvatar) != null && (urlList = urlModel.getUrlList()) != null && (!urlList.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z || z2) {
                return true;
            }
        }
        return false;
    }

    public final void LJJ(User user, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        Map<String, UserPermissionStruct> userPermission;
        PublishRemindInfo publishRemindInfo;
        UserPermissionStruct userPermissionStruct;
        String value;
        User user2 = this.b;
        if (user2 != null && Intrinsics.areEqual(user2.getUid(), user.getUid())) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.b = user;
        C1AVS c1avs = null;
        if (!C192374107t.LIZJ(user) && TextUtils.isEmpty(user.getCustomVerify()) && user.getAccountType() == 0 && !user.isUserMusician() && !user.isUserEnterprise() && !user.isUserVerified() && !Intrinsics.areEqual(user.getPigeonDarenStatus(), ProfileManager.VERSION) && (((userPermission = user.getUserPermission()) == null || (userPermissionStruct = userPermission.get("OperationRoleBadge")) == null || (value = userPermissionStruct.getValue()) == null || value.length() == 0) && !C10W6.LJJI(user) && !C10W6.LJJIFFI(user) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && ((publishRemindInfo = user.publishRemindInfo) == null || publishRemindInfo.banType == 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.c = z3;
        this.d = user.isClonexSpecialAllowUser;
        if (z2) {
            C1AVR c1avrLJIJI = LJIJI(user);
            Object value2 = this.g.getValue();
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            UserVirtualCharacterStruct userVirtualCharacterStruct = c1avrLJIJI.LIZ;
            if (userVirtualCharacterStruct != null) {
                i = (int) userVirtualCharacterStruct.version;
            } else {
                i = 0;
            }
            value2.getClass();
            Lazy lazy = CloneXKevaUtils.LIZ;
            String key = C1AVU.LIZIZ(uid, "local_avatar_version");
            Intrinsics.checkNotNullParameter(key, "key");
            int i2 = CloneXKevaUtils.LIZ().getInt(key, -1);
            if (i2 != -1 && i2 > i) {
                String key2 = C1AVU.LIZIZ(uid, "local_deadline");
                Intrinsics.checkNotNullParameter(key2, "key");
                if (CloneXKevaUtils.LIZ().getLong(key2, -1L) >= System.currentTimeMillis()) {
                    String strLIZIZ = CloneXKevaUtils.LIZIZ(C1AVU.LIZIZ(uid, "local_avatar_id"));
                    String strLIZIZ2 = CloneXKevaUtils.LIZIZ(C1AVU.LIZIZ(uid, "local_avatar_path"));
                    String key3 = C1AVU.LIZIZ(uid, "local_avatar_has_upload");
                    Intrinsics.checkNotNullParameter(key3, "key");
                    boolean z4 = CloneXKevaUtils.LIZ().getBoolean(key3, false);
                    String strLIZIZ3 = CloneXKevaUtils.LIZIZ(C1AVU.LIZIZ(uid, "local_emotion_txt"));
                    String strLIZIZ4 = CloneXKevaUtils.LIZIZ(C1AVU.LIZIZ(uid, "local_emotion_icon"));
                    if (FileUtils.LIZ(strLIZIZ2)) {
                        Intrinsics.checkNotNull(strLIZIZ2);
                        if (strLIZIZ != null) {
                            str = strLIZIZ;
                        }
                        c1avs = new C1AVS(strLIZIZ2, str, i2);
                        c1avs.LJI = z4;
                        if (!C1020003s3.LIZIZ(strLIZIZ3) && !C1020003s3.LIZIZ(strLIZIZ4)) {
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strLIZIZ4));
                            c1avs.LIZLLL = new UserVirtualEmotionStruct(strLIZIZ3, urlModel);
                        }
                        c1avrLJIJI.LJII(c1avs);
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCurrentUser needUpdateProfile=true,localModel=");
            sb.append(c1avs);
            C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
            LJIJ(c1avrLJIJI);
            return;
        }
        if (!z) {
            return;
        }
        C1AVR value3 = this.a.getValue();
        if (value3 == null) {
            value3 = LJIJI(user);
        }
        C1AVR c1avrLIZ = value3.LIZ();
        c1avrLIZ.LIZ = user.userVirtualCharacter;
        c1avrLIZ.LIZIZ = user.userVirtualEmotion;
        c1avrLIZ.LIZJ = user;
        LJIJ(c1avrLIZ);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LJIILLIIL(C1AVS cloneXVirtualLocalModel, boolean z) throws JSONException {
        boolean z2;
        String str;
        boolean z3;
        Boolean boolValueOf;
        boolean z4;
        String uid;
        String str2;
        UrlModel urlModel;
        List<String> urlList;
        String str3;
        User user;
        Intrinsics.checkNotNullParameter(cloneXVirtualLocalModel, "cloneXVirtualLocalModel");
        if (!LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" setLocalVirtualAvatar,cloneXVirtualLocalModel=");
            sb.append(cloneXVirtualLocalModel);
            sb.append(",triggerLoopResult=");
            sb.append(z);
            C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setLocalVirtualAvatar cloneXVirtualLocalModel=");
        sb2.append(cloneXVirtualLocalModel);
        C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb2));
        if (FileUtils.LIZ(cloneXVirtualLocalModel.LIZ) && !TextUtils.isEmpty(cloneXVirtualLocalModel.LIZIZ) && cloneXVirtualLocalModel.LIZJ >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_success", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("virtual_avatar_mock_local_avatar", jSONObject, "com.ss.android.ugc.aweme.profile.clonex.CloneXAppMonitor", "com.ss.android.ugc.aweme.profile.clonex.CloneXAppMonitor", "monitorCreateLocalAvatarRate", "(Z)V", "0");
        if (FileUtils.LIZ(cloneXVirtualLocalModel.LIZ) && !TextUtils.isEmpty(cloneXVirtualLocalModel.LIZIZ) && cloneXVirtualLocalModel.LIZJ >= 0) {
            if (z && (user = this.b) != null) {
                CloneXVirtualStateLoopController cloneXVirtualStateLoopController = (CloneXVirtualStateLoopController) this.f.getValue();
                C194890116n c194890116n = new C194890116n(cloneXVirtualLocalModel.LIZJ, cloneXVirtualLocalModel.LIZIZ);
                cloneXVirtualStateLoopController.getClass();
                ScheduledFuture<?> scheduledFuture = cloneXVirtualStateLoopController.LIZIZ;
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    scheduledFuture.cancel(true);
                }
                CloneXVirtualStateLoopController.SearchStateRunnable searchStateRunnable = new CloneXVirtualStateLoopController.SearchStateRunnable(cloneXVirtualStateLoopController, c194890116n);
                searchStateRunnable.c = Math.max(0, CloneXVirtualAvatarSettings.LIZ().getSearchStateLoopTimes());
                if (Math.max(0, CloneXVirtualAvatarSettings.LIZ().getSearchStateLoopTimes()) == 0) {
                    ((ScheduledExecutorService) cloneXVirtualStateLoopController.LIZJ.getValue()).submit(searchStateRunnable);
                } else {
                    ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = ((ScheduledExecutorService) cloneXVirtualStateLoopController.LIZJ.getValue()).scheduleAtFixedRate(searchStateRunnable, 0L, Math.max(0, CloneXVirtualAvatarSettings.LIZ().getSearchStateLoopPeriod()), TimeUnit.SECONDS);
                    searchStateRunnable.b = scheduledFutureScheduleAtFixedRate;
                    cloneXVirtualStateLoopController.LIZIZ = scheduledFutureScheduleAtFixedRate;
                }
                cloneXVirtualStateLoopController.LIZLLL = user;
            }
            C1AVR c1avrLIZ = LJIJJLI().LIZ();
            c1avrLIZ.LJII(cloneXVirtualLocalModel);
            if (cloneXVirtualLocalModel.LJ && C218600m5.LIZ) {
                C0L4O.LIZIZ("aweme_avatar_save");
            }
            if ((cloneXVirtualLocalModel.LJ && C218600m5.LIZ) || (C159000cT.LIZ && cloneXVirtualLocalModel.LIZLLL != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setLocalVirtualAvatar needUseAnimAvatar=");
            sb3.append(z3);
            sb3.append(" , current.useVirtualAvatar=");
            UserVirtualCharacterStruct userVirtualCharacterStruct = c1avrLIZ.LIZ;
            if (userVirtualCharacterStruct != null) {
                boolValueOf = Boolean.valueOf(userVirtualCharacterStruct.useVirtualAvatar);
            } else {
                boolValueOf = null;
            }
            sb3.append(boolValueOf);
            C1783520wP5.LIZ("CloneXServiceImpl", StringBuilderCache.release(sb3));
            UserVirtualCharacterStruct userVirtualCharacterStruct2 = c1avrLIZ.LIZ;
            if (userVirtualCharacterStruct2 == null) {
                UserVirtualCharacterStruct userVirtualCharacterStruct3 = new UserVirtualCharacterStruct();
                userVirtualCharacterStruct3.useVirtualAvatar = z3;
                c1avrLIZ.LIZ = userVirtualCharacterStruct3;
            } else {
                if (!userVirtualCharacterStruct2.useVirtualAvatar && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                userVirtualCharacterStruct2.useVirtualAvatar = z4;
            }
            Object value = this.g.getValue();
            User user2 = this.b;
            if (user2 == null || (uid = user2.getUid()) == null) {
                uid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            value.getClass();
            Lazy lazy = CloneXKevaUtils.LIZ;
            CloneXKevaUtils.LIZJ(C1AVU.LIZIZ(uid, "local_avatar_path"), cloneXVirtualLocalModel.LIZ);
            String key = C1AVU.LIZIZ(uid, "local_avatar_version");
            int i = cloneXVirtualLocalModel.LIZJ;
            Intrinsics.checkNotNullParameter(key, "key");
            CloneXKevaUtils.LIZ().storeInt(key, i);
            CloneXKevaUtils.LIZJ(C1AVU.LIZIZ(uid, "local_avatar_id"), cloneXVirtualLocalModel.LIZIZ);
            String key2 = C1AVU.LIZIZ(uid, "local_avatar_has_upload");
            boolean z5 = cloneXVirtualLocalModel.LJI;
            Intrinsics.checkNotNullParameter(key2, "key");
            CloneXKevaUtils.LIZ().storeBoolean(key2, z5);
            String key3 = C1AVU.LIZIZ(uid, "local_deadline");
            long jCurrentTimeMillis = System.currentTimeMillis() + (CloneXVirtualAvatarSettings.LIZ().getLocalCloneXModelDeadTime() * 60 * 1000);
            Intrinsics.checkNotNullParameter(key3, "key");
            CloneXKevaUtils.LIZ().storeLong(key3, jCurrentTimeMillis);
            String strLIZIZ = C1AVU.LIZIZ(uid, "local_emotion_txt");
            UserVirtualEmotionStruct userVirtualEmotionStruct = cloneXVirtualLocalModel.LIZLLL;
            String str4 = "";
            if (userVirtualEmotionStruct == null || (str2 = userVirtualEmotionStruct.text) == null) {
                str2 = "";
            }
            CloneXKevaUtils.LIZJ(strLIZIZ, str2);
            String strLIZIZ2 = C1AVU.LIZIZ(uid, "local_emotion_icon");
            UserVirtualEmotionStruct userVirtualEmotionStruct2 = cloneXVirtualLocalModel.LIZLLL;
            if (userVirtualEmotionStruct2 != null && (urlModel = userVirtualEmotionStruct2.icon) != null && (urlList = urlModel.getUrlList()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                str4 = str3;
            }
            CloneXKevaUtils.LIZJ(strLIZIZ2, str4);
            LJIJ(c1avrLIZ);
            EventBusWrapper.post(new Object() { // from class: X.0yS5
            });
            return;
        }
        C1783520wP5.LIZ("CloneXServiceImpl", " setLocalVirtualAvatar,cloneXVirtualLocalModel error,break");
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final DialogFragment LJIIZILJ(final User user, final FragmentActivity context, final Function0 closeEmotion) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeEmotion, "closeEmotion");
        return new AvatarChangeGuideDialog(user, new C1AVZ() { // from class: X.1AVT
            @Override // X.C1AVZ
            public final void LIZ(String action) {
                Intrinsics.checkNotNullParameter(action, "action");
                switch (action.hashCode()) {
                    case -2096622365:
                        if (!action.equals("click_use_origin_avatar")) {
                            return;
                        }
                        C0L4O.LIZIZ("profile_cancel_avatar");
                        this.e.setAvatarCategory(false);
                        return;
                    case -454705198:
                        if (!action.equals("click_my_baby")) {
                            return;
                        }
                        C1AUM c1aum = C1AUM.LIZIZ;
                        Context context2 = context;
                        User user2 = user;
                        c1aum.LJIIJJI(context2, user2, user2, "personal_homepage", "profile_popup", null);
                        return;
                    case 142157446:
                        if (!action.equals("click_add_emotion")) {
                            return;
                        }
                        break;
                    case 539162694:
                        if (!action.equals("click_finish_emotion")) {
                            return;
                        }
                        closeEmotion.invoke();
                        return;
                    case 622661244:
                        if (!action.equals("click_update_emotion")) {
                            return;
                        }
                        break;
                    case 1958264400:
                        if (!action.equals("click_change_clothes")) {
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("enter_from", "personal_homepage");
                        bundle.putString("enter_method", "profile_popup_costume");
                        C1AUM.LIZIZ.LJI(context, user, bundle);
                        return;
                    default:
                        return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("enter_from", "personal_homepage");
                bundle2.putString("enter_method", "profile_popup_emotion");
                C1AUM.LIZIZ.LJII(context, user, bundle2);
            }
        });
    }
}
