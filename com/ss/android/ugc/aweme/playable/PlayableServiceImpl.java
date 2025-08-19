package com.ss.android.ugc.aweme.playable;

import X.C1515490pQm;
import X.C1515500pQn;
import X.C1545470qD8;
import X.C1545640qDP;
import X.C1552700qOn;
import X.C1552720qOp;
import X.C1552730qOq;
import X.C1552780qOv;
import X.C1554120qR5;
import X.C1554470qRe;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class PlayableServiceImpl implements IPlayableService {
    public static volatile PlayableServiceImpl LIZ;

    public static PlayableServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PlayableServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PlayableServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPlayableService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayableService.class, false);
        if (serviceFromMap != null) {
            return (IPlayableService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.playable.IPlayableService
    public final void LIZJ(Aweme aweme) throws JSONException {
        String aid;
        C1552780qOv c1552780qOv;
        Lazy lazy = PlayablePreRenderManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind:  ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(aweme, PlayablePreRenderManager.LIZJ) && (c1552780qOv = PlayablePreRenderManager.LIZIZ) != null) {
            c1552780qOv.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.IPlayableService
    public final C1552780qOv LIZLLL(FragmentActivity fragmentActivity, Aweme aweme) {
        Long creativeId;
        String logExtra;
        PlayableLandPageConfig playableLandPageConfig;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy = PlayablePreRenderManager.LIZ;
        String playableStyle = null;
        if (PlayablePreRenderManager.LIZIZ != null) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = PlayablePreRenderManager.LIZJ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                C1552780qOv c1552780qOv = PlayablePreRenderManager.LIZIZ;
                Intrinsics.checkNotNull(c1552780qOv);
                return c1552780qOv;
            }
        }
        C1552700qOn c1552700qOn = new C1552700qOn();
        c1552700qOn.LIZ = fragmentActivity;
        ContainerType containerType = ContainerType.FRAGMENT;
        Intrinsics.checkNotNullParameter(containerType, "<set-?>");
        c1552700qOn.LIZIZ = containerType;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        c1552700qOn.LIZJ = creativeId;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        c1552700qOn.LIZLLL = logExtra;
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (playableLandPageConfig = awemeRawAdLIZIZ3.getPlayableLandPageConfig()) != null) {
            playableStyle = playableLandPageConfig.getPlayableStyle();
        }
        c1552700qOn.LJ = playableStyle;
        c1552700qOn.LIZIZ = containerType;
        BasePlayableRifle basePlayableRifleLIZ = C1552720qOp.LIZ(c1552700qOn);
        Intrinsics.checkNotNull(basePlayableRifleLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playable.PlayableFragmentRifle");
        C1552780qOv c1552780qOv2 = (C1552780qOv) basePlayableRifleLIZ;
        PlayablePreRenderManager.LIZJ = aweme;
        PlayablePreRenderManager.LIZIZ = c1552780qOv2;
        Intrinsics.checkNotNull(c1552780qOv2);
        return c1552780qOv2;
    }

    @Override // com.ss.android.ugc.aweme.playable.IPlayableService
    public final String LIZ(Context context, Bundle bundle, AwemeRawAd awemeRawAd) {
        String lynxScheme;
        NativeSiteConfig nativeSiteConfig;
        List<String> geckoChannel;
        NativeSiteConfig nativeSiteConfig2;
        Intrinsics.checkNotNullParameter(context, "context");
        C1554470qRe c1554470qRe = C1554470qRe.LIZ;
        if (!c1554470qRe.LIZIZ(awemeRawAd)) {
            return null;
        }
        String str = "";
        if (awemeRawAd == null || (nativeSiteConfig2 = awemeRawAd.getNativeSiteConfig()) == null || (lynxScheme = nativeSiteConfig2.getLynxScheme()) == null) {
            lynxScheme = "";
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hide_nav_bar", true);
        bundle.putBoolean("hide_status_bar", false);
        bundle.putBoolean("enable_canvas", true);
        bundle.putBoolean("bundle_nav_bar_status_padding", true);
        if (awemeRawAd != null && (nativeSiteConfig = awemeRawAd.getNativeSiteConfig()) != null && (geckoChannel = nativeSiteConfig.getGeckoChannel()) != null && !geckoChannel.isEmpty()) {
            str = geckoChannel.get(0);
        }
        bundle.putString("lynx_channel_name", str);
        bundle.putBoolean("is_lynx_landing_page", true);
        Uri uri = Uri.parse(lynxScheme);
        if (uri.isHierarchical()) {
            bundle.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
            if (TextUtils.equals(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                bundle.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - StatusBarUtil.getStatusBarHeight(), 1073741824));
                bundle.putBoolean("preset_safe_point", true);
                bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse(lynxScheme).buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        C1554120qR5 c1554120qR5 = new C1554120qR5();
        c1554120qR5.LIZ(awemeRawAd);
        c1554470qRe.LIZLLL(builderBuildUpon, c1554120qR5);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.playable.IPlayableService
    public final void LIZIZ(Context context, AwemeRawAd awemeRawAd, Intent intent, String str) throws Resources.NotFoundException {
        Long creativeId;
        String logExtra;
        String playableStyle;
        String string;
        Bundle bundle;
        String string2;
        PlayableLandPageConfig playableLandPageConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1552700qOn c1552700qOn = new C1552700qOn();
        c1552700qOn.LIZ = context;
        if (awemeRawAd != null) {
            creativeId = awemeRawAd.getCreativeId();
        } else {
            creativeId = null;
        }
        c1552700qOn.LIZJ = creativeId;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        c1552700qOn.LIZLLL = logExtra;
        if (awemeRawAd != null && (playableLandPageConfig = awemeRawAd.getPlayableLandPageConfig()) != null) {
            playableStyle = playableLandPageConfig.getPlayableStyle();
        } else {
            playableStyle = null;
        }
        c1552700qOn.LJ = playableStyle;
        ContainerType containerType = ContainerType.ACTIVITY;
        Intrinsics.checkNotNullParameter(containerType, "<set-?>");
        c1552700qOn.LIZIZ = containerType;
        BasePlayableRifle basePlayableRifleLIZ = C1552720qOp.LIZ(c1552700qOn);
        Intrinsics.checkNotNull(basePlayableRifleLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playable.PlayableActivityRifle");
        final C1552730qOq c1552730qOq = (C1552730qOq) basePlayableRifleLIZ;
        Bundle extras = intent.getExtras();
        String strLIZ = LIZ(context, extras, awemeRawAd);
        if (strLIZ != null) {
            str = strLIZ;
        }
        final Context context2 = c1552730qOq.LJIIL.LIZ;
        if (context2 != null && str != null) {
            if (extras != null) {
                string = extras.getString("bundle_web_title");
            } else {
                string = null;
            }
            if (TextUtils.isEmpty(string) && extras != null) {
                Resources resources = context2.getResources();
                if (resources != null) {
                    string2 = resources.getString(R.string.__res_0x7f118579);
                } else {
                    string2 = null;
                }
                extras.putString("bundle_web_title", string2);
            }
            c1552730qOq.LIZLLL.setUrl(str);
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerActivityStrategy() { // from class: X.0qOt
                @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return context2;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerActivityStrategy
                public final BaseBulletActivityDelegate getActivityDelegate() {
                    return c1552730qOq.LJIILIIL.get();
                }
            });
            rifleLoaderBuilderWith.bridgeMethodProvider(new C1515490pQm(c1552730qOq));
            rifleLoaderBuilderWith.LJIIL = new C1515500pQn(c1552730qOq);
            rifleLoaderBuilderWith.uriLoadDelegate(c1552730qOq.LJIIIZ);
            rifleLoaderBuilderWith.LJJIIJZLJL = "playable";
            rifleLoaderBuilderWith.lynxClientDelegate(c1552730qOq.LJIIJ);
            if (extras == null) {
                bundle = new Bundle();
            } else {
                bundle = new Bundle(extras);
                bundle.putBoolean("media_playback_requires_user_gesture", false);
                bundle.putBoolean("enable_long_click", false);
            }
            C1545640qDP.LIZ(bundle, rifleLoaderBuilderWith, c1552730qOq.LJII(extras), c1552730qOq.LJIIIIZZ);
            C1545470qD8.LIZ(extras, rifleLoaderBuilderWith, null);
            c1552730qOq.LJII = rifleLoaderBuilderWith.load();
        }
    }
}
