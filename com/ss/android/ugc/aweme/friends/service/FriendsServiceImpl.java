package com.ss.android.ugc.aweme.friends.service;

import X.AnonymousClass1137;
import X.AnonymousClass1164;
import X.C0XMA;
import X.C108K;
import X.C10W0;
import X.C10WC;
import X.C10Y8;
import X.C10YA;
import X.C10YY;
import X.C11BA;
import X.C19306510Yi;
import X.C19331710dM;
import X.C19362310iI;
import X.C19380710lG;
import X.C19390810mt;
import X.C19391210mx;
import X.C19425410sT;
import X.InterfaceC19302810Wx;
import X.InterfaceC19319810bR;
import X.InterfaceC19321910bm;
import X.InterfaceC19333410dd;
import X.InterfaceC19391610n1;
import X.InterfaceC19392010n5;
import X.InterfaceC19393110nG;
import X.InterfaceC194728110h;
import X.InterfaceC381930ErU;
import X.InterfaceC398340Fcr;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.AddFriendsPageParams;
import com.ss.android.ugc.aweme.friends.enums.FragmentType;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListDataLayer;
import com.ss.android.ugc.aweme.friends.friendrecommend.FamiliarRecFriendsFragment;
import com.ss.android.ugc.aweme.friends.model.CancelFollowParams;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.friends.remove.FamiliarMarkFriendApi;
import com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment;
import com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.friends.ui.ThirdPartyAddFriendView;
import com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.mate.experiment.EnableMateForMusicianSetting;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.mate.feedcard.MateObdFeedAddMateCardManager;
import com.ss.android.ugc.aweme.mate.feedcard.exp.MateObdFeedCardSettings;
import com.ss.android.ugc.aweme.mate.feedcard.vm.MateObdFeedAddMateCardVM;
import com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMateObservePublishCallback;
import com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendsServiceImpl implements IFriendsService {
    public static volatile FriendsServiceImpl LIZ;

    public static FriendsServiceImpl LJJIJIL() {
        if (LIZ == null) {
            synchronized (FriendsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FriendsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d1304;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final int LJJ() {
        return R.style.__res_0x7f1207e1;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19321910bm LJIIIIZZ() {
        return C19331710dM.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19391610n1 LJIIL() {
        return new InterfaceC19391610n1() { // from class: X.10mz
            @Override // X.InterfaceC19391610n1
            public final boolean LIZ() {
                if (LIZIZ(true) || LIZIZ(false)) {
                    return true;
                }
                return false;
            }

            public static boolean LIZIZ(boolean z) {
                if (Intrinsics.areEqual("fans_notice_add_friends_mix", "follow_relation_tab")) {
                    return z;
                }
                if (!Intrinsics.areEqual("fans_notice_add_friends_mix", "fans_notice_add_friends_mix") || !C19391710n2.LIZIZ.LJIL().LIZ()) {
                    return false;
                }
                return z;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19302810Wx LJIILIIL() {
        return UnDoubleFollowWrapper.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final C10YY LJIILLIIL() {
        return C19306510Yi.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19319810bR LJIJJ() {
        return C19391210mx.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19392010n5 LJIL() {
        return C108K.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC194728110h LJJIIJZLJL() {
        return new InterfaceC194728110h() { // from class: X.10my
            @Override // X.InterfaceC194728110h
            public final String LIZIZ() {
                int i;
                String stringValue = "";
                if (C108M.LIZ()) {
                    stringValue = ABManager.getInstance().getStringValue(true, "fans_notice_page_name", 31744, "");
                    Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                }
                if (stringValue.length() <= 0) {
                    C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                    if (c19391710n2.LJIL().LIZ()) {
                        if (c19391710n2.LJIIL().LIZ()) {
                            i = R.string.__res_0x7f112f0d;
                        } else {
                            i = R.string.__res_0x7f112f0c;
                        }
                    } else {
                        i = R.string.__res_0x7f112f0b;
                    }
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                return stringValue;
            }

            @Override // X.InterfaceC194728110h
            public final int LIZ(String str) {
                if (str == null) {
                    str = "";
                }
                if (!C19391710n2.LIZIZ.LJIIIIZZ().LIZJ() || str.length() <= SettingsManager.getInstance().getIntValue("fans_notice_content_max_count_for_cut_name", 8)) {
                    return 8;
                }
                return Math.min(8, 4);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC381930ErU LJJIIZI() {
        return FriendListDataLayer.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LJJIJIIJI() {
        return new FamiliarRecFriendsFragment();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final PublishCallback LJ() {
        StoryUnMateObservePublishCallback.Companion.getClass();
        if (!C19362310iI.LIZIZ.LJIIIIZZ() || !AnonymousClass1164.LIZIZ.LJIIJJI().LJFF()) {
            return null;
        }
        return new StoryUnMateObservePublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJII() {
        if (AnonymousClass1164.LIZIZ.LJIIJJI().LJFF()) {
            C11BA.LIZ().storeBoolean("publish_permission_set_to_mate", true);
            EventBusWrapper.post(new Object() { // from class: X.10n6
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final List<Object> getRouteInterceptors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IInterceptor() { // from class: X.10n9
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "FansDetailUrlInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                if (routeIntent == null) {
                    return false;
                }
                return Intrinsics.areEqual(routeIntent.getHost(), "notification_fans");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                if (routeIntent == null) {
                    return false;
                }
                C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                if (c19391710n2.LJIIIIZZ().LIZLLL()) {
                    RelationLog.i("fans_notice", "router: hit single tab");
                    return false;
                }
                if (c19391710n2.LJIL().LIZ()) {
                    RelationLog.i("fans_notice", "router: hit mix tab");
                    Uri uri = Uri.parse(routeIntent.getUrl());
                    if (uri == null) {
                        CrashlyticsWrapper.log("FansDetailUrlInterceptor", "uri is null!");
                        return false;
                    }
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    boolean zContains = queryParameterNames.contains("key_index");
                    boolean zContains2 = queryParameterNames.contains("list_type");
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (!zContains && !zContains2) {
                        builderBuildUpon.appendQueryParameter("list_type", String.valueOf(FragmentType.MESSAGE_FANS.getType()));
                    } else {
                        C1212670hYM.LIZIZ("params contains index!");
                        CrashlyticsWrapper.log("FansDetailUrlInterceptor", "params contains index!");
                    }
                    routeIntent.setUrl(builderBuildUpon.authority("add_friends").toString());
                }
                RelationLog.i("fans_notice", "router: not intercept");
                return false;
            }
        });
        arrayList.add(new IInterceptor() { // from class: X.10nB
            public static final /* synthetic */ int a = 0;

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "FindFriendsInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            public final void LIZ(String str) {
                ALog.i("FindFriendsInterceptor", str);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                String strRelease = StringBuilderCache.release(sb);
                if (!Intrinsics.areEqual(strRelease, "add_friends") && !Intrinsics.areEqual(strRelease, "user/invite")) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x004d A[PHI: r4
              0x004d: PHI (r4v8 java.lang.String) = (r4v5 java.lang.String), (r4v9 java.lang.String) binds: [B:21:0x004b, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[PHI: r4
              0x005b: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v8 java.lang.String), (r4v8 java.lang.String) binds: [B:21:0x004b, B:23:0x0051, B:25:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(final android.content.Context r13, final com.bytedance.router.RouteIntent r14) {
                /*
                    Method dump skipped, instructions count: 428
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19392610nB.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        });
        arrayList.add(new IInterceptor() { // from class: X.10nA
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                String path = null;
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                }
                sb.append(path);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("url : ");
                sb2.append(strRelease);
                C19393210nH.LIZ(StringBuilderCache.release(sb2));
                return Intrinsics.areEqual(strRelease, "mate/manage_page");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String originUrl;
                UserCertInfo accountCertInfoStruct;
                OriginalMusician originalMusician;
                Integer labelStyle;
                Intent extra;
                String stringExtra = null;
                if (routeIntent != null) {
                    originUrl = routeIntent.getOriginUrl();
                } else {
                    originUrl = null;
                }
                C19393210nH.LIZ(String.valueOf(originUrl));
                if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                    stringExtra = extra.getStringExtra("enter_from");
                }
                if (!Intrinsics.areEqual(stringExtra, "inner_push") && !Intrinsics.areEqual(stringExtra, "outer_push")) {
                    Map<String, Integer> map = MateEnableExperiment.LIZ;
                    if (MateEnableExperiment.LIZ()) {
                        return false;
                    }
                    C19393210nH.LIZ("not ensure mate manage page");
                    return true;
                }
                C19362310iI.LIZIZ.LJIIIZ(1);
                C19393210nH.LIZ("link from push");
                if (C1381380lwT.LIZ()) {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (!curUser.isBusinessAccount() && (((accountCertInfoStruct = curUser.getAccountCertInfoStruct()) == null || (labelStyle = accountCertInfoStruct.getLabelStyle()) == null || labelStyle.intValue() != 4) && ((originalMusician = curUser.getOriginalMusician()) == null || originalMusician.getLunaDiversion() == null || ((Boolean) EnableMateForMusicianSetting.LIZ.getValue()).booleanValue()))) {
                        return false;
                    }
                }
                C19393210nH.LIZ("not ensure mate manage page");
                return true;
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC398340Fcr LJIIJ(ViewModelProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return (InterfaceC398340Fcr) provider.get(RawFamiliarFriendsViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final View LJFF(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d131d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LJJIFFI(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        RawFamiliarFriendsFragment.f10259Y.getClass();
        RawFamiliarFriendsFragment rawFamiliarFriendsFragment = new RawFamiliarFriendsFragment();
        rawFamiliarFriendsFragment.setArguments(args);
        return rawFamiliarFriendsFragment;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final String LJJIIJ(User user) {
        if (user == null) {
            return "";
        }
        return LJIJJLI(user.recommendTemplate, user.getRecommendReason(), user.recommendReasonData, new RecommendReasonRevealParams(user));
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LIZLLL(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            MateListManageFragment mateListManageFragment = new MateListManageFragment();
            mateListManageFragment.setArguments(args);
            return mateListManageFragment;
        }
        RawFamiliarFriendsFragment.f10259Y.getClass();
        RawFamiliarFriendsFragment rawFamiliarFriendsFragment = new RawFamiliarFriendsFragment();
        rawFamiliarFriendsFragment.setArguments(args);
        return rawFamiliarFriendsFragment;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Intent LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RawFamiliarFriendsFragment.f10259Y.getClass();
        Intent intent = new Intent(context, (Class<?>) RawAddFriendsActivity.class);
        intent.putExtra("enter_from", "homepage_familiar");
        intent.putExtra("key_index", FragmentType.FRIEND_LIST.getType());
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJIIJJI(Function0<Unit> call) {
        boolean z;
        Intrinsics.checkNotNullParameter(call, "call");
        MateObdCardInsertState mateObdCardInsertState = C19390810mt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mayDoAfterObdCardNoInsert currentInsertState=");
        sb.append(C19390810mt.LIZ.name());
        RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
        if (C19390810mt.LIZ == MateObdCardInsertState.DECISION_NO_INSERT) {
            call.invoke();
            return;
        }
        if (C19390810mt.LIZ == MateObdCardInsertState.DECISION_MAKING_WAIT_REC) {
            z = true;
        } else {
            z = false;
        }
        C19390810mt.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final boolean LJJIIZ(Fragment fragment) {
        RawFamiliarFriendsFragment rawFamiliarFriendsFragment;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel;
        List<Object> list;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof RawFamiliarFriendsFragment) && (rawFamiliarFriendsFragment = (RawFamiliarFriendsFragment) fragment) != null && (rawFamiliarFriendsViewModel = rawFamiliarFriendsFragment.d) != null && (list = rawFamiliarFriendsViewModel.Yk1().LIZ) != null && (numValueOf = Integer.valueOf(C19425410sT.LIZJ(list))) != null && numValueOf.intValue() > -1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJIJIIJIL(Fragment fragment) {
        RawFamiliarFriendsFragment rawFamiliarFriendsFragment;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel;
        List<Object> list;
        int iLIZJ;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof RawFamiliarFriendsFragment) && (rawFamiliarFriendsFragment = (RawFamiliarFriendsFragment) fragment) != null && (rawFamiliarFriendsViewModel = rawFamiliarFriendsFragment.d) != null && (list = rawFamiliarFriendsViewModel.Yk1().LIZ) != null && (iLIZJ = C19425410sT.LIZJ(list)) != -1 && (recyclerView = rawFamiliarFriendsFragment.k) != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iLIZJ + 1)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.n3t)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.performClick();
        }
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LIZJ(CancelFollowParams cancelFollowParams) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(cancelFollowParams, "cancelFollowParams");
        User userLJI = cancelFollowParams.LJI();
        if (userLJI != null) {
            Activity topActivity = ActivityStack.getTopActivity();
            if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                CancelDoubleFollowDialogFragment.Builder builder = new CancelDoubleFollowDialogFragment.Builder(userLJI);
                String strLIZIZ = cancelFollowParams.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                builder.LIZIZ = strLIZIZ;
                cancelFollowParams.LIZJ();
                String strLJ = cancelFollowParams.LJ();
                if (strLJ != null) {
                    str = strLJ;
                }
                builder.LIZJ = str;
                builder.LJ = cancelFollowParams.LIZLLL();
                builder.LJFF = cancelFollowParams.LJFF();
                Function0<Unit> cancelDoubleFollowListener = cancelFollowParams.LIZ();
                Intrinsics.checkNotNullParameter(cancelDoubleFollowListener, "cancelDoubleFollowListener");
                builder.LIZLLL = cancelDoubleFollowListener;
                new CancelDoubleFollowDialogFragment(builder).show(supportFragmentManager, "CancelDoubleFollowDialogFragment");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJII(int i, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) RawAddFriendsActivity.class);
        intent.putExtra("key_index", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Observable<C10W0> LJJIII(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markFriend ");
        sb.append(uid);
        sb.append(", isAdd=");
        sb.append(z);
        ALog.i("friends_list_log", StringBuilderCache.release(sb));
        return FamiliarMarkFriendApi.LIZ(uid, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19333410dd LJI(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d12f3, null, false), R.id._0g7_res_0x7f0aac87);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.ui.ThirdPartyAddFriendView");
        ThirdPartyAddFriendView thirdPartyAddFriendView = (ThirdPartyAddFriendView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        thirdPartyAddFriendView.d.setVisibility(8);
        thirdPartyAddFriendView.setAddContactsFriendsClickListener(new ACListenerS56S0100000_19(activity, 60));
        thirdPartyAddFriendView.setAddWeChatFriendsClickListener(new ACListenerS43S0100000_6(activity, 469));
        thirdPartyAddFriendView.setAddQQFriendsClickListener(new ACListenerS43S0100000_6(activity, 470));
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(thirdPartyAddFriendView.h, R.id._3or_res_0x7f0ac0ae)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(thirdPartyAddFriendView.getContext(), R.color.__res_0x7f060095));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(thirdPartyAddFriendView.h, R.id._3os_res_0x7f0ac0af)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(thirdPartyAddFriendView.getContext(), R.color.__res_0x7f060095));
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(thirdPartyAddFriendView.h, R.id.lj6)).setImageResource(R.drawable.__res_0x7f082105);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(thirdPartyAddFriendView.h, R.id.xwi)).setImageResource(R.drawable.__res_0x7f082123);
        }
        return thirdPartyAddFriendView;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Intent LJIILJJIL(Context context, AddFriendsPageParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(context, (Class<?>) RawAddFriendsActivity.class);
        intent.putExtra("bundle_recommend_count", params.getNewRecommendCount());
        intent.putExtra("inviteType", params.getRecommendUserType());
        intent.putExtra("enter_from", params.getEnterFrom());
        intent.putExtra("key_index", FragmentType.FIND_FRIEND.getType());
        intent.putExtra("uid", params.getTopUidIds());
        intent.putExtra("previous_page", params.getPreviousPage());
        intent.putExtra("enter_type", params.getEntertype());
        intent.putExtra("unread_recommend_users", params.getUnreadRecommendUsers());
        intent.putExtra("notice_type", params.getNoticeType());
        intent.putExtra("activity_id", params.getCoinParams().get("activity_id"));
        intent.putExtra("task_token", params.getCoinParams().get("task_token"));
        intent.putExtra(MiPushMessage.KEY_TOPIC, params.getCoinParams().get(MiPushMessage.KEY_TOPIC));
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJIJ(Context context, C10YA params, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(user, "user");
        C10Y8.LIZ.LIZ(context, params, user);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final LinearLayout LJIJI(FragmentActivity activity, LinearLayout defaultView, InterfaceC19333410dd addFriendView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(defaultView, "defaultView");
        Intrinsics.checkNotNullParameter(addFriendView, "addFriendView");
        ViewParent parent = ((View) addFriendView).getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) addFriendView);
        }
        defaultView.addView((View) addFriendView);
        return defaultView;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final MateObdCardInsertState LJIIZILJ(int i, Function2 insetToPosition, boolean z) {
        Intrinsics.checkNotNullParameter(insetToPosition, "insetToPosition");
        MateObdCardInsertState mateObdCardInsertState = C19390810mt.LIZ;
        MateObdCardInsertState mateObdCardInsertState2 = C19390810mt.LIZ;
        MateObdCardInsertState mateObdCardInsertState3 = MateObdCardInsertState.DECISION_INSERT;
        if (mateObdCardInsertState2 != mateObdCardInsertState3) {
            MateObdCardInsertState mateObdCardInsertState4 = C19390810mt.LIZ;
            MateObdCardInsertState mateObdCardInsertState5 = MateObdCardInsertState.DECISION_NO_INSERT;
            if (mateObdCardInsertState4 != mateObdCardInsertState5) {
                RelationLog.i("MateObdCardInserter", "innerInsertInFeedChain 开始决策是否可以插入");
                if (C19390810mt.LIZJ()) {
                    RelationLog.i("MateObdCardInserter", "实验频控不允许插入");
                } else if (i <= MateObdFeedCardSettings.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("朋友Feed的dataSize=");
                    sb.append(i);
                    RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
                    if (z) {
                        mateObdCardInsertState5 = MateObdCardInsertState.DECISION_MAKING_WAIT_FEED;
                    }
                } else {
                    MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                    Lazy lazy = MateObdFeedAddMateCardManager.LIZIZ;
                    if (((LiveData) ((MateObdFeedAddMateCardVM) lazy.getValue()).b.getValue()).getValue() == MateObdFeedAddMateCardVM.RequestState.Loading) {
                        RelationLog.i("MateObdCardInserter", "正在加载数据，先不插入");
                        mateObdCardInsertState5 = MateObdCardInsertState.DECISION_MAKING_WAIT_REC;
                    } else if (((ArrayList) ((MateObdFeedAddMateCardVM) lazy.getValue()).c).size() == 0) {
                        RelationLog.i("MateObdCardInserter", "推人数据为0 不插入");
                    } else {
                        mateObdCardInsertState5 = mateObdCardInsertState3;
                    }
                }
                C19390810mt.LIZ = mateObdCardInsertState5;
                if (C19390810mt.LIZ == mateObdCardInsertState3) {
                    insetToPosition.invoke(Integer.valueOf(MateObdFeedCardSettings.LIZIZ()), C19390810mt.LIZ());
                }
                return C19390810mt.LIZ;
            }
        }
        return C19390810mt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Observable LJIJ(int i, int i2, Integer num, boolean z) {
        FriendListRepository friendListRepository = FriendListRepository.a;
        AnonymousClass1137 anonymousClass1137 = new AnonymousClass1137(i, i2, num, "", 0, 0, 1, false, z, null, 1536, 0);
        friendListRepository.getClass();
        return FriendListRepository.LJJ(anonymousClass1137);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01aa  */
    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJJLI(com.ss.ugc.aweme.RecommendTemplateStruct r17, java.lang.String r18, com.ss.ugc.aweme.RecommendReasonData r19, com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams r20) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.service.FriendsServiceImpl.LJIJJLI(com.ss.ugc.aweme.RecommendTemplateStruct, java.lang.String, com.ss.ugc.aweme.RecommendReasonData, com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19393110nG LJJI(User user, LifecycleOwner owner, Context context, View moreView, boolean z) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreView, "moreView");
        return new C10WC(user, owner, context, moreView, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LIZ(String uid, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        if (!TextUtils.isEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.remove.RemoveFriendsMobUtils", "com.ss.android.ugc.aweme.friends.remove.RemoveFriendsMobUtils", "mobRemoveFriend", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final View LJIILL(Context context, AttributeSet attributeSet, int i, int i2, C0XMA mobParams, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C19380710lG c19380710lG = new C19380710lG(context, i2, mobParams, z, 14);
        c19380710lG.LIZ();
        return c19380710lG;
    }
}
