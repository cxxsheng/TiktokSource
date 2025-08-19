package com.ss.android.ugc.aweme.video.simkit;

import X.C974000bLP;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS494S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LaunchMdlCacheHook implements VideoUrlHook {
    public static final LaunchMdlCacheHook a = new LaunchMdlCacheHook();
    public static String b;
    public static String c;
    public static final boolean d;
    public static final boolean e;
    public static final List<String> f;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "LaunchMdlCacheHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        if (PlayerSettingCenter.INSTANCE.isEnableLaunchMdlCacheHookOpt() && !d && !e) {
            return true;
        }
        return false;
    }

    static {
        boolean z;
        if (ABManager.getInstance().getIntValue(true, "player_data_encrpt", 31744, 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        d = z;
        boolean z2 = PlayerLaunchOpt.LIZJ().getBoolean("simplayer_last_encrypt", true);
        PlayerLaunchOpt.LIZJ().storeBoolean("simplayer_last_encrypt", z);
        e = z2;
        f = C974000bLP.LIZ.splitToListBy(PlayerSettingCenter.INSTANCE.getLaunchMdlCacheHookDisableList(), ',');
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        String sourceId;
        Input input;
        SimVideoUrlModel urlModel;
        List<BitRate> bitRate;
        List<BitRate> listFilterNotNull;
        List<BitRate> bitRate2;
        Input input2;
        SimVideoUrlModel urlModel2;
        if (chain == null || (input2 = chain.input()) == null || (urlModel2 = input2.getUrlModel()) == null || (sourceId = urlModel2.getSourceId()) == null) {
            sourceId = "";
        }
        Input input3 = null;
        if (!TextUtils.isEmpty(b) && !Intrinsics.areEqual(sourceId, b)) {
            if (chain == null) {
                return null;
            }
            return chain.proceed(chain.input());
        }
        if (!TextUtils.isEmpty(c)) {
            if (new File(c).exists()) {
                String str = c;
                if (chain != null) {
                    input3 = chain.input();
                }
                return new Output(str, this, input3);
            }
            b = "LaunchMdlCacheHookUnWork";
            if (chain == null) {
                return null;
            }
            return chain.proceed(chain.input());
        }
        AFLambdaS494S0000000_40 aFLambdaS494S0000000_40 = AFLambdaS494S0000000_40.get$arr$(2);
        Aweme awemeLIZJ = CacheHelper.LIZJ(sourceId);
        if (awemeLIZJ != null) {
            if (f.contains(String.valueOf(awemeLIZJ.getAwemeType()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LaunchMdlCacheHook: is not enable for ");
                sb.append(awemeLIZJ.getAwemeType());
                StringBuilderCache.release(sb);
            } else {
                Video video = awemeLIZJ.getVideo();
                int size = 0;
                if (video == null || !video.hasDashBitrate()) {
                    Video video2 = awemeLIZJ.getVideo();
                    if (video2 != null && (bitRate2 = video2.getBitRate()) != null) {
                        size = bitRate2.size();
                    }
                    if (size > 0) {
                        Video video3 = awemeLIZJ.getVideo();
                        if (video3 != null && (bitRate = video3.getBitRate()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(bitRate)) != null) {
                            for (BitRate bitRate3 : listFilterNotNull) {
                                String urlKey = bitRate3.getUrlKey();
                                Intrinsics.checkNotNullExpressionValue(urlKey, "getUrlKey(...)");
                                if (((Boolean) aFLambdaS494S0000000_40.invoke(urlKey, Long.valueOf(bitRate3.getSize()), "bitRate")).booleanValue()) {
                                    break;
                                }
                            }
                        }
                    } else if (chain != null && (input = chain.input()) != null && (urlModel = input.getUrlModel()) != null) {
                        String urlKey2 = urlModel.getUrlKey();
                        Intrinsics.checkNotNullExpressionValue(urlKey2, "getUrlKey(...)");
                        ((Boolean) aFLambdaS494S0000000_40.invoke(urlKey2, Long.valueOf(urlModel.getSize()), "urlModel")).booleanValue();
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(c)) {
            b = sourceId;
            String str2 = c;
            if (chain != null) {
                input3 = chain.input();
            }
            return new Output(str2, this, input3);
        }
        b = "LaunchMdlCacheHookUnWork";
        if (chain == null) {
            return null;
        }
        return chain.proceed(chain.input());
    }
}
