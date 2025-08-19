package com.bytedance.ies.ui_for_d.api;

import X.C2186281Aad;
import X.C2187091Abw;
import X.C2187341AcL;
import X.C2187421AcT;
import X.C2317381Fgb;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.ui_for_d.view.ProfileNaviActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.ChosenUser;
import com.ss.android.ugc.aweme.services.clonex.FontEndInfo;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.IFriendsFetcher;
import com.ss.android.ugc.aweme.services.clonex.IGeckoLoader;
import com.ss.android.ugc.aweme.services.clonex.IMusicFetcher;
import com.ss.android.ugc.aweme.services.clonex.IProfile;
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviService implements ICloneXService {
    public static Function1<? super String, Unit> LIZJ;
    public static Function2<? super String, ? super String, Unit> LIZLLL;
    public static Function1<? super NaviPublishMediaInfo, Unit> LJ;
    public static Function1<? super NaviPublishMediaInfo, Unit> LJFF;
    public static IShare LJI;
    public static IProfile LJII;
    public static IMusicFetcher LJIIIIZZ;
    public static Function2<? super LogLevel, ? super String, Unit> LJIIIZ;
    public static IFriendsFetcher LJIIJJI;
    public static IGeckoLoader LJIIL;
    public static final ProfileNaviService LIZ = new ProfileNaviService();
    public static final List<Function1<ResultData, Unit>> LIZIZ = new CopyOnWriteArrayList();
    public static final Map<Integer, Object> LJIIJ = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void destroyCloneX() {
        ((CopyOnWriteArrayList) LIZIZ).clear();
        LIZJ = null;
        LIZLLL = null;
        LJ = null;
        LJFF = null;
        LJI = null;
        LJII = null;
        LJIIIIZZ = null;
        LJIIJJI = null;
        LJIIL = null;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setEditVideoListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJ = callback;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setFriendsFetcher(IFriendsFetcher fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        LJIIJJI = fetcher;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setGeckoLoader(IGeckoLoader api) {
        Intrinsics.checkNotNullParameter(api, "api");
        LJIIL = api;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setLightInteractionMsgListener(Function2<? super String, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL = callback;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setLogger(Function2<? super LogLevel, ? super String, Unit> logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        LJIIIZ = logger;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setMusicFetcher(IMusicFetcher fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        LJIIIIZZ = fetcher;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setPrivateChatPageListener(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ = callback;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setProfileApi(IProfile api) {
        Intrinsics.checkNotNullParameter(api, "api");
        LJII = api;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setPublishListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJFF = callback;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setShareApi(IShare api) {
        Intrinsics.checkNotNullParameter(api, "api");
        LJI = api;
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final EffectManager getEffectManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = C2317381Fgb.LIZ;
        C2317381Fgb.LJ(context);
        return C2317381Fgb.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void startService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ(context);
        LIZ(context, null);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void notifyAndClear(ResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<Function1<ResultData, Unit>> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().invoke(data);
        }
        ((CopyOnWriteArrayList) LIZIZ).clear();
    }

    public static void LIZIZ(Context context) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJIIJ;
        String str = (String) linkedHashMap.get(8732);
        if (str != null && str.length() > 0) {
            boolean z = C2317381Fgb.LIZ;
            C2317381Fgb.LIZIZ = str;
        }
        Boolean bool = (Boolean) linkedHashMap.get(8733);
        if (bool != null) {
            C2317381Fgb.LIZJ = bool.booleanValue();
        }
        Boolean bool2 = (Boolean) linkedHashMap.get(1536);
        if (bool2 != null) {
            C2317381Fgb.LIZ = bool2.booleanValue();
        }
        C2187341AcL.LIZ = 82800000L;
        boolean z2 = C2317381Fgb.LIZ;
        C2317381Fgb.LJ = "0";
        if (((Boolean) linkedHashMap.get(8738)) != null) {
            C2317381Fgb.LIZLLL = !r0.booleanValue();
        }
        C2317381Fgb.LJIIIIZZ = C2187091Abw.LIZ;
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        C2187341AcL.LIZLLL(context, iOExecutor);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void setExperiment(int i, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LJIIJ.put(Integer.valueOf(i), value);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void clearUserConfigCache(Context context, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        C2187341AcL.LIZLLL(context, iOExecutor);
        C2187341AcL.LJFF(uid);
    }

    public static void LIZ(final Context context, ProfileNaviParam profileNaviParam) {
        final String effectNameEditPanel;
        boolean z = C2317381Fgb.LIZ;
        if (profileNaviParam != null) {
            effectNameEditPanel = profileNaviParam.getEffectNameEditPanel();
        } else {
            effectNameEditPanel = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        C2317381Fgb.LJ(context);
        C2317381Fgb.LIZJ(context).fetchCategoryEffect(C2317381Fgb.LIZIZ, "xbusiness", 0, 0, 0, "0", new IFetchCategoryEffectListener() { // from class: X.1Abg
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                boolean z2 = C2317381Fgb.LIZ;
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchCategory ");
                    sb.append(C2317381Fgb.LIZIZ);
                    sb.append("}_xbusiness");
                    interfaceC2186971Abk.LIZ(exceptionResult, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                CategoryEffectModel categoryEffects;
                List<Effect> effects;
                String strRelease;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
                    Context context2 = context;
                    String str = effectNameEditPanel;
                    for (Effect effect : effects) {
                        if (Intrinsics.areEqual(effect.getName(), "AvatarConfig")) {
                            C1899480zQ7 c1899480zQ7 = new C1899480zQ7(effect);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            C21687819nV.LIZIZ(c1899480zQ7.LIZIZ("AvatarCreation"), context2, "p_creative_fps");
                            C21687819nV.LIZIZ(c1899480zQ7.LIZIZ("AvatarCoshooting"), context2, "p_coshooting_fps");
                            C21687819nV.LIZIZ(c1899480zQ7.LIZJ("AvatarCreation"), context2, "p_creative_lod");
                            C21687819nV.LIZIZ(c1899480zQ7.LIZJ("AvatarCoshooting"), context2, "p_coshooting_lod");
                        } else {
                            String name = effect.getName();
                            boolean z2 = C2317381Fgb.LIZ;
                            if (str != null && str.length() > 0) {
                                strRelease = str;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AvatarUIJson");
                                sb.append(C2317381Fgb.LJ);
                                strRelease = StringBuilderCache.release(sb);
                            }
                            if (Intrinsics.areEqual(name, strRelease)) {
                                C2317381Fgb.LIZ(3, effect, null);
                            }
                        }
                    }
                }
            }
        });
        C2317381Fgb.LJ(context);
        C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
        C2187341AcL.LIZIZ(C2317381Fgb.LIZIZ, "default_dress", new IFetchCategoryEffectListener() { // from class: X.1Abj
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                List<Effect> effects;
                CategoryEffectModel categoryEffects;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                boolean z2 = C2317381Fgb.LIZ;
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                    effects = categoryEffects.getEffects();
                } else {
                    effects = null;
                }
                C2317381Fgb.LJIIIZ = effects;
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                boolean z2 = C2317381Fgb.LIZ;
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchCategory ");
                    sb.append(C2317381Fgb.LIZIZ);
                    sb.append("}_default_dress");
                    interfaceC2186971Abk.LIZ(exceptionResult, StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void start(Context context, ProfileNaviParam param, Function1<? super ResultData, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        C2186281Aad.LIZ("点击入口");
        LIZIZ(context);
        if (function1 != null) {
            ((CopyOnWriteArrayList) LIZIZ).add(function1);
        }
        Intent intent = new Intent(context, (Class<?>) ProfileNaviActivity.class);
        intent.putExtra("enter_param", param);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        LIZ(context, param);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public final void showChangeRoleBottomSheet(FragmentActivity activity, FontEndInfo frontEndInfo, Function1<? super ArrayList<ChosenUser>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(frontEndInfo, "frontEndInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ((ProfileNaviMultipleRolesViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(activity, 93)).getValue()).init();
        ProfileNaviChangeRoleBottomSheet profileNaviChangeRoleBottomSheet = new ProfileNaviChangeRoleBottomSheet(frontEndInfo, callBack);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(profileNaviChangeRoleBottomSheet, ProfileNaviChangeRoleBottomSheet.class.getCanonicalName());
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }
}
