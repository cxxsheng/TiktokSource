package com.ss.android.ugc.aweme.closefriends.service;

import X.C039I;
import X.C0BQU;
import X.C0CZM;
import X.C0L0B;
import X.C0LZO;
import X.C1119820f8b;
import X.C1402410mUO;
import X.C1402420mUP;
import X.C1402430mUQ;
import X.C1402450mUS;
import X.C1402590mUg;
import X.C1403400mVz;
import X.C1404460mXh;
import X.C1404470mXi;
import X.C1404760mYB;
import X.C1404770mYC;
import X.C1404810mYG;
import X.C1404840mYJ;
import X.C1405340mZ7;
import X.C1405430mZG;
import X.C14GB;
import X.C1669240tQl;
import X.C194921117s;
import X.C21629519e6;
import X.C2264311DdC;
import X.C500980Je1;
import X.C551480LdH;
import X.C8284035j;
import X.C963800b4x;
import X.InterfaceC1149720fup;
import X.InterfaceC1402580mUf;
import X.InterfaceC1403940mWr;
import X.InterfaceC1406370mam;
import X.InterfaceC1653120t0l;
import X.InterfaceC1683750toA;
import X.InterfaceC1774060w9p;
import X.InterfaceC1853260yDZ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.browse.EnableMomentBrowseRecord;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPublishMateDowngradeSetting;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentRecallExp;
import com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagModule;
import com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsSeeTagModule;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPermissionPublishView;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionDialogV2;
import com.ss.android.ugc.aweme.closefriends.moment3.container.MomentActivity;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentRouterInterceptor;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentAudioViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentLivePhotoViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPageVideoViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.typeconfig.CloseFriendsMomentPhotosViewHolderTypeConfig;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.ext.StoryMomentToProfilePresenter;
import com.ss.android.ugc.aweme.closefriends.util.MomentLargeFontModeUtil;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class MomentServiceImp implements IMomentService {
    public static volatile MomentServiceImp LIZIZ;
    public volatile Boolean LIZ;

    public static MomentServiceImp LJJJLIIL() {
        if (LIZIZ == null) {
            synchronized (MomentServiceImp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MomentServiceImp();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJ(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Object LJIIZILJ() {
        return CloseFriendsMomentPhotosViewHolderTypeConfig.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1653120t0l LJJ() {
        return new InterfaceC1653120t0l() { // from class: X.0t0k
            @Override // X.InterfaceC1653120t0l
            public final boolean LIZ(Aweme aweme, InterfaceC8241033s interfaceC8241033s) {
                if (aweme == null || !(interfaceC8241033s instanceof IFeedViewHolder) || interfaceC8241033s == null) {
                    return false;
                }
                if (C21629519e6.LJIJ(aweme)) {
                    return interfaceC8241033s instanceof MomentAudioViewHolder;
                }
                if (C21629519e6.LJIJJ(aweme)) {
                    return interfaceC8241033s instanceof MomentLivePhotoViewHolder;
                }
                if (C21629519e6.LJJ(aweme)) {
                    return interfaceC8241033s instanceof MomentPageVideoViewHolder;
                }
                return interfaceC8241033s instanceof MomentPagePhotosViewHolder;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1402580mUf LJJII() {
        return C1119820f8b.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1853260yDZ LJJJI() {
        return new InterfaceC1853260yDZ() { // from class: X.0mUV
            @Override // X.InterfaceC1853260yDZ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1853260yDZ
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1853260yDZ
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1853260yDZ
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1853260yDZ
            public final void LJ() {
                GaussianBlurManager.LIZJ().clear();
            }

            @Override // X.InterfaceC1853260yDZ
            public final C2244611CmW LJII() {
                return new C2244611CmW();
            }

            @Override // X.InterfaceC1853260yDZ
            public final boolean LJIIIZ() {
                return C194921117s.LIZIZ.isExperimentOn();
            }

            @Override // X.InterfaceC1853260yDZ
            public final boolean LJIILL() {
                return C8284035j.LIZ();
            }

            @Override // X.InterfaceC1853260yDZ
            public final void LJFF() {
                C1401420mSn.LIZ.getClass();
                C1401420mSn.LIZIZ.clear();
            }

            @Override // X.InterfaceC1853260yDZ
            public final boolean LIZ(String str) {
                C382480EsN c382480EsNLJFF;
                C1401420mSn.LIZ.getClass();
                if (str == null || !C1401420mSn.LIZIZ.contains(str) || (c382480EsNLJFF = CloseFriendsRelationService.LIZIZ.LJFF(str)) == null || c382480EsNLJFF.LIZJ != 2) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1853260yDZ
            public final boolean LJI(Aweme aweme) {
                if (aweme != null && aweme.getOtherParam("is_moment_draft") != null && C21629519e6.LJIJI(aweme)) {
                    Object otherParam = aweme.getOtherParam("is_moment_draft");
                    Intrinsics.checkNotNull(otherParam, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) otherParam).booleanValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1149720fup LJJJJLL() {
        return MomentLargeFontModeUtil.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LIZJ() {
        return C8284035j.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIJ() {
        return MomentPublishMateDowngradeSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QUIModule LJIL() {
        return new FeedCloseFriendsSeeTagModule();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIFFI() {
        return ActivityStack.getTopActivity() instanceof MomentActivity;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Aweme LJJIIJZLJL() {
        return C1402590mUg.LIZJ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QUIModule LJJIIZ() {
        return new FeedCloseFriendsMomentTagModule();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final IInterceptor LJJIIZI() {
        return new MomentRouterInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final float LJJIJIIJIL() {
        return MomentUtilsInnerKt.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QPresenter LJJIJL() {
        return new StoryMomentToProfilePresenter();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Map<String, String> getDefaultMapForMoment() {
        BrandService.INSTANCE.getClass();
        return BrandService.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Activity LIZLLL() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof MomentActivity)) {
            return null;
        }
        return topActivity;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIL() {
        return ABManager.getInstance().getBooleanValue(true, "story_browse_record_ignore_permission", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJI() {
        EnableMomentBrowseRecord.LIZ.getClass();
        return EnableMomentBrowseRecord.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJIZL() {
        return ABManager.getInstance().getBooleanValue(true, "moment_skylight_long_press_disable", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJFF() {
        Integer momentStoryMerge;
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData != null && (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) != null && momentStoryMerge.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final List<IInterceptor> LJI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IInterceptor() { // from class: X.0mYK
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CloseFriendsSettingsInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "aweme/closefriends/friends_settings_panel", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String string;
                InterfaceC1403940mWr interfaceC1403940mWrLJJIZ;
                InterfaceC1404880mYN interfaceC1404880mYN;
                Intent extra;
                Bundle extras;
                if (!(context instanceof Activity)) {
                    context = AhaUtil.Companion.activity().LIZIZ();
                }
                if (context == null) {
                    return false;
                }
                if (routeIntent != null && (extra = routeIntent.getExtra()) != null && (extras = extra.getExtras()) != null) {
                    string = extras.getString("previous_page", "");
                } else {
                    string = null;
                }
                if ((context instanceof MomentActivity) && (interfaceC1403940mWrLJJIZ = MomentService.INSTANCE.LJJIZ()) != null && (interfaceC1404880mYN = (InterfaceC1404880mYN) interfaceC1403940mWrLJJIZ.LJLLLL(InterfaceC1404880mYN.class)) != null) {
                    interfaceC1404880mYN.LJJIZ(string);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new IInterceptor() { // from class: X.0mYL
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CloseFriendsWidgetGuideInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                String path;
                Uri uri;
                Uri uri2;
                StringBuilder sb = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                sb.append(host);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path = uri.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "aweme/closefriends/widget_guide", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Context contextLIZIZ;
                InterfaceC1403940mWr interfaceC1403940mWrLJJIZ;
                InterfaceC1404880mYN interfaceC1404880mYN;
                if (context instanceof Activity) {
                    contextLIZIZ = context;
                } else {
                    contextLIZIZ = AhaUtil.Companion.activity().LIZIZ();
                }
                if (contextLIZIZ == null) {
                    return false;
                }
                if ((contextLIZIZ instanceof MomentActivity) && (interfaceC1403940mWrLJJIZ = MomentService.INSTANCE.LJJIZ()) != null && (interfaceC1404880mYN = (InterfaceC1404880mYN) interfaceC1403940mWrLJJIZ.LJLLLL(InterfaceC1404880mYN.class)) != null) {
                    Bundle bundle = new Bundle();
                    FragmentBundleDataDelegateKt.put(bundle, "enter_method", "moment_guide_video");
                    interfaceC1404880mYN.LJLIIIL(context, bundle);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new C0L0B());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIJ() {
        Boolean bool = (Boolean) ((LinkedHashMap) C0CZM.LIZ).get(AccountProxyService.userService().getCurUserId());
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIJJLI() {
        if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() || C039I.LIZIZ || !C039I.LIZ().getBoolean("key_obd_show_comment", true)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LJJIL() {
        if (MomentService.INSTANCE.LJJI()) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            return brandService.getString(R.string.__res_0x7f112d43, BrandService.LIZIZ);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final MomentFeedPageParam LJII() {
        FragmentActivity fragmentActivity;
        C1405340mZ7 c1405340mZ7;
        C1403400mVz c1403400mVz;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof MomentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        } else {
            fragmentActivity = null;
        }
        if (!(fragmentActivity instanceof FragmentActivity) || fragmentActivity == null || (c1405340mZ7 = (C1405340mZ7) C551480LdH.LIZJ(fragmentActivity, "MomentActivityExtHelper")) == null || (c1403400mVz = c1405340mZ7.LIZJ) == null) {
            return null;
        }
        return c1403400mVz.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1403940mWr LJJIZ() {
        C1404460mXh c1404460mXh;
        C1404470mXi c1404470mXi;
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ == null) {
            return null;
        }
        if (!(activityLIZIZ instanceof MomentActivity)) {
            activityLIZIZ = null;
        }
        MomentActivity momentActivity = (MomentActivity) activityLIZIZ;
        if (momentActivity == null || (c1404460mXh = momentActivity.c) == null || (c1404470mXi = c1404460mXh.j) == null) {
            return null;
        }
        return c1404470mXi.a.f;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LJJJJJ() {
        BrandService brandService = BrandService.INSTANCE;
        String str = "{social_brand}支持查看所有人的浏览记录了";
        String stringValue = SettingsManager.getInstance().getStringValue("story_browse_record_ignore_permission_text", "{social_brand}支持查看所有人的浏览记录了");
        Intrinsics.checkNotNull(stringValue);
        if ((!StringsKt__StringsKt.isBlank(stringValue)) && stringValue != null) {
            str = stringValue;
        }
        return brandService.getString(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIIIZZ() {
        Long cfBizAccountDemotionTime;
        final boolean z = false;
        if (!Lego.INSTANCE.isBootFinish()) {
            ALog.i("moment_bAccountDemotionEnable", "check but not isBootFinish ");
        } else if (AccountProxyService.userService().getCurUser().isBusinessAccount()) {
            C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
            if (c2264311DdC.LJIIJJI().get() == null) {
                ALog.i("moment_bAccountDemotionEnable", "check but SocialFamiliarSettingsManager.responseData null");
            } else {
                SocialFamiliarSettingData socialFamiliarSettingData = c2264311DdC.LJIIJJI().get();
                if (socialFamiliarSettingData != null && (cfBizAccountDemotionTime = socialFamiliarSettingData.getCfBizAccountDemotionTime()) != null && cfBizAccountDemotionTime.longValue() != 0) {
                    if (NetworkUtils.getServerTime() <= cfBizAccountDemotionTime.longValue()) {
                        ALog.i("moment_bAccountDemotionEnable", "check but demotionTime not arrived");
                    } else {
                        ALog.i("moment_bAccountDemotionEnable", "check but demotionTime  arrived");
                    }
                }
            }
            z = true;
        }
        if (this.LIZ != null && !Intrinsics.areEqual(Boolean.valueOf(z), this.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check need refresh event result: ");
            sb.append(z);
            sb.append(" last: ");
            sb.append(this.LIZ);
            ALog.i("moment_bAccountDemotionEnable", StringBuilderCache.release(sb));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MomentServiceImp_bAccountDemotionEnable");
            transmitHandler.post(new Runnable(z) { // from class: X.036E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ISocialCommonBusinessInnerService.LIZ.getClass();
                    Iterator it = C800102xg.LIZ().iterator();
                    while (it.hasNext()) {
                        ((ISocialCommonBusinessInnerService) it.next()).LJIIJ();
                    }
                }
            });
        }
        this.LIZ = Boolean.valueOf(z);
        return z;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final void LJJJJL(boolean z) {
        C1404810mYG.LIZIZ.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJLI(Activity activity) {
        if (activity == null) {
            return false;
        }
        return activity instanceof MomentActivity;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJZI(Aweme aweme) {
        return C1404840mYJ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LIZIZ(Aweme aweme) {
        if (aweme != null && C1402420mUP.LJFF(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Observable<Integer> LJIILIIL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return MomentUtilsInnerKt.LJIIJ(null, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1774060w9p LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MomentPermissionPublishView(context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final List<Aweme> LJIJI(C500980Je1 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return C1405430mZG.LIZ(param.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final C0LZO LJJIJIIJI(Activity activity) {
        MomentActivity momentActivity;
        C1404460mXh c1404460mXh;
        if (!(activity instanceof MomentActivity) || (momentActivity = (MomentActivity) activity) == null || (c1404460mXh = momentActivity.c) == null) {
            return null;
        }
        return c1404460mXh.h;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIIZ(Aweme aweme) {
        if (!C1404810mYG.LIZIZ.LIZ || aweme == null || !C21629519e6.LJIJI(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIILLIIL(Aweme aweme) {
        if (!C21629519e6.LJJLIIIJILLIZJL(aweme) && !C21629519e6.LJIJJ(aweme) && !C21629519e6.LJJLIIIJ(aweme) && !C21629519e6.LJIJ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIJ(Aweme aweme) {
        if (!C21629519e6.LJIJI(aweme) || (aweme != null && aweme.cfCanComment == 1)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJ(Aweme aweme) {
        String aid;
        if (aweme == null || (aid = aweme.getAid()) == null || !StringsKt__StringsJVMKt.startsWith$default(aid, "moment_status_", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJZ(Activity activity) {
        C0LZO c0lzoLJJIJIIJI = MomentService.INSTANCE.LJJIJIIJI(activity);
        if (c0lzoLJJIJIIJI == null || !c0lzoLJJIJIIJI.LLZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LIZ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return "mate";
        }
        if (privacyPermissionService.LJIIJJI(aweme)) {
            return "friends";
        }
        if (!privacyPermissionService.LJJIJIL(aweme)) {
            return "";
        }
        return "close_friends";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIJJI(QModel model) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) model;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null || !C21629519e6.LJIJI(videoItemParams.getAweme()) || (videoItemParams.LJJ() instanceof MomentFeedPageParam)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIIJ(Aweme aweme) {
        if (!C21629519e6.LJIJI(aweme)) {
            if (aweme != null && aweme.getOtherParam("is_moment_draft") != null && C21629519e6.LJJLIIIIJ(aweme)) {
                Object otherParam = aweme.getOtherParam("is_moment_draft");
                Intrinsics.checkNotNull(otherParam, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) otherParam).booleanValue()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Pair<Integer, Integer> LJJIJIL(String str) {
        if (Intrinsics.areEqual(str, "密友") && C8284035j.LIZ()) {
            return new Pair<>(Integer.valueOf(R.color.__res_0x7f060152), Integer.valueOf(R.drawable.__res_0x7f081e44));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIJLIJ(Aweme aweme) {
        if (!((Boolean) MomentRecallExp.LIZ.getValue()).booleanValue() || aweme == null || Intrinsics.areEqual(aweme.getOtherParam("MOMENT_SUPPORT_RECALL_CHECK"), Boolean.FALSE) || Intrinsics.areEqual(aweme.getOtherParam("MOMENT_FAKE_AWEME_TAG"), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashSet] */
    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJI(String str) {
        ?? EmptySet;
        if (!C194921117s.LIZIZ.LJIILIIL()) {
            return false;
        }
        String stringValue = SettingsManager.getInstance().getStringValue("enable_moment_obd_selection_remaster", "all");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (StringExtKt.isNotNullOrEmpty(stringValue)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            EmptySet = new HashSet();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                EmptySet.add(it.next());
            }
        } else {
            EmptySet = SetsKt__SetsKt.emptySet();
        }
        if (!EmptySet.contains("all")) {
            if (str == null) {
                str = "";
            }
            if (!EmptySet.contains(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String replaceBrand(String str, Map<String, String> map) {
        return BrandService.INSTANCE.getString(str, map);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIII(Aweme aweme, String str) {
        String aid;
        boolean zBooleanValue;
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_scene_");
        sb.append(str);
        Boolean bool = DoubleCameraController.LIZJ(aid, StringBuilderCache.release(sb)).LIZIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return !zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1683750toA LJJJIL(final Fragment fragment, Fragment viewModelStoreOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentFeedViewModel:");
        sb.append(enterFrom);
        final String enterFrom2 = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        return (C0BQU) C1669240tQl.LIZIZ(fragment, viewModelStoreOwner, new ViewModelProvider.Factory(fragment, enterFrom2) { // from class: X.0BQS
            public final LifecycleOwner a;
            public final String b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C0BQU(this.a, this.b);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                this.a = fragment;
                this.b = enterFrom2;
            }
        }).get(enterFrom2, C0BQU.class);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final ImageUrlStruct LJJJ(Aweme aweme, Integer num, Boolean bool) {
        Video video;
        List<ImageUrlStruct> list;
        NowPostInfo nowPostInfo;
        NowPostInfo nowPostInfo2;
        List<ImageUrlStruct> list2;
        UrlModel originCover = null;
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme == null || (list2 = aweme.images) == null) {
                return null;
            }
            return (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
        }
        if (MomentService.INSTANCE.LIZIZ(aweme)) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                if (aweme != null && (nowPostInfo2 = aweme.nowPostInfo) != null) {
                    originCover = nowPostInfo2.frontImage;
                }
            } else if (aweme != null && (nowPostInfo = aweme.nowPostInfo) != null) {
                originCover = nowPostInfo.backImage;
            }
            return C1402450mUS.LIZ(originCover);
        }
        if (C21629519e6.LJIL(aweme)) {
            if (aweme == null || (list = aweme.images) == null) {
                return null;
            }
            return (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        if (aweme != null && (video = aweme.getVideo()) != null) {
            originCover = video.getOriginCover();
        }
        return C1402450mUS.LIZ(originCover);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String appendUrlParamForMomentMemory(String str, String str2, String shootWay) {
        boolean z;
        Object objCreateFailure;
        boolean z2;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        boolean z3 = false;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            objCreateFailure = new JSONObject(str2).optString("moment_memory_from");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.se.mom23", "apurparfomommem2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        if (str3 != null && str3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            if (str == null || str.length() == 0) {
                z3 = true;
            }
            if (!z3) {
                return Uri.parse(str).buildUpon().appendQueryParameter("moment_memory_from", str3).appendQueryParameter("moment_memory_shoot_way", shootWay).toString();
            }
            return str;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJJL(Aweme aweme, RemoteImageView remoteImageView, C14GB c14gb, int i) {
        Video video;
        UrlModel originCover;
        List<String> urlList;
        Video video2;
        UrlModel originCover2;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (c14gb instanceof AtMe) {
            FrescoHelper.LJIIJJI(((AtMe) c14gb).getImageUrl(), remoteImageView);
            return false;
        }
        String str = null;
        if (c14gb instanceof CommentNotice) {
            Aweme aweme2 = ((CommentNotice) c14gb).getAweme();
            if (aweme2 != null && (video2 = aweme2.getVideo()) != null && (originCover2 = video2.getOriginCover()) != null && (urlList2 = originCover2.getUrlList()) != null) {
                str = urlList2.get(0);
            }
            FrescoHelper.bindImage(remoteImageView, str);
            return false;
        }
        if (c14gb instanceof DiggNotice) {
            Aweme aweme3 = ((DiggNotice) c14gb).getAweme();
            if (aweme3 != null && (video = aweme3.getVideo()) != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
                str = urlList.get(0);
            }
            FrescoHelper.bindImage(remoteImageView, str);
            return false;
        }
        FrescoHelper.bindDrawableResource(remoteImageView, i);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final void LJIILL(Aweme aweme, String str, String str2, String str3, Long l, String str4) {
        C1402430mUQ c1402430mUQ = new C1402430mUQ();
        c1402430mUQ.LIZ = aweme;
        C1402410mUO.LJIILIIL(c1402430mUQ, str, str2, str3, l, str4);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1406370mam LJIJJ(FragmentManager fragmentManager, int i, List list, Function0 function0, List list2, String str, Function1 onPermissionSetListener, Function1 onPublishListener) {
        List<Integer> mutableList;
        MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2;
        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
        Intrinsics.checkNotNullParameter(onPublishListener, "onPublishListener");
        C1404770mYC c1404770mYC = MomentPublishPermissionDialogV2.Companion;
        C1404760mYB c1404760mYB = new C1404760mYB();
        c1404760mYB.LIZ = i;
        if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            mutableList = c1404760mYB.LIZIZ;
        }
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        c1404760mYB.LIZIZ = mutableList;
        c1404760mYB.LIZLLL = onPermissionSetListener;
        c1404760mYB.LIZJ = function0;
        c1404760mYB.LJ = onPublishListener;
        c1404760mYB.LJFF = str;
        c1404760mYB.LJI = true;
        c1404770mYC.getClass();
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("MomentPublishPermissionDialogV2");
        }
        if ((fragmentFindFragmentByTag instanceof MomentPublishPermissionDialogV2) && (momentPublishPermissionDialogV2 = (MomentPublishPermissionDialogV2) fragmentFindFragmentByTag) != null) {
            return momentPublishPermissionDialogV2;
        }
        MomentPublishPermissionDialogV2 momentPublishPermissionDialogV22 = new MomentPublishPermissionDialogV2();
        momentPublishPermissionDialogV22.setShowPermissionList(c1404760mYB.LIZIZ);
        momentPublishPermissionDialogV22.mobForShow = c1404760mYB.LIZJ;
        momentPublishPermissionDialogV22.onPermissionSetListener = c1404760mYB.LIZLLL;
        momentPublishPermissionDialogV22.onPublishListener = c1404760mYB.LJ;
        momentPublishPermissionDialogV22.initialPermission = c1404760mYB.LIZ;
        momentPublishPermissionDialogV22.publishBtnText = c1404760mYB.LJFF;
        momentPublishPermissionDialogV22.showFriendsPermission = c1404760mYB.LJI;
        return momentPublishPermissionDialogV22;
    }
}
