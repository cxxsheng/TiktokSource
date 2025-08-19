package com.ss.android.ugc.aweme.video.simkit;

import X.C974000bLP;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS1025S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class MdlCacheHook implements VideoUrlHook {
    public static final MdlCacheHook a = new MdlCacheHook();
    public static final boolean b;
    public static final boolean c;
    public static final IAwemeService d;
    public static final List<String> e;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "MdlCacheHooker";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        if (PlayerSettingCenter.isEnableMdlCacheHookOpt() && !b && !c) {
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
        b = z;
        boolean z2 = PlayerLaunchOpt.LIZJ().getBoolean("simplayer_last_encrypt", true);
        PlayerLaunchOpt.LIZJ().storeBoolean("simplayer_last_encrypt", z);
        c = z2;
        d = AwemeService.LJIJI();
        e = C974000bLP.LIZ.splitToListBy(PlayerSettingCenter.getMdlCacheHookDisableList(), ',');
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ALambdaS1025S0100000_40 aLambdaS1025S0100000_40 = new ALambdaS1025S0100000_40(objectRef, (Ref.ObjectRef<String>) 2);
        Aweme awemeById = d.getAwemeById(sourceId);
        Input input3 = null;
        if (awemeById != null) {
            if (e.contains(String.valueOf(awemeById.getAwemeType()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MdlCacheHook: is not enable for ");
                sb.append(awemeById.getAwemeType());
                StringBuilderCache.release(sb);
            } else {
                Video video = awemeById.getVideo();
                int size = 0;
                if (video == null || !video.hasDashBitrate()) {
                    Video video2 = awemeById.getVideo();
                    if (video2 != null && (bitRate2 = video2.getBitRate()) != null) {
                        size = bitRate2.size();
                    }
                    if (size > 0) {
                        Video video3 = awemeById.getVideo();
                        if (video3 != null && (bitRate = video3.getBitRate()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(bitRate)) != null) {
                            for (BitRate bitRate3 : listFilterNotNull) {
                                String urlKey = bitRate3.getUrlKey();
                                Intrinsics.checkNotNullExpressionValue(urlKey, "getUrlKey(...)");
                                if (((Boolean) aLambdaS1025S0100000_40.invoke(urlKey, Long.valueOf(bitRate3.getSize()), "bitRate")).booleanValue()) {
                                    break;
                                }
                            }
                        }
                    } else if (chain != null && (input = chain.input()) != null && (urlModel = input.getUrlModel()) != null) {
                        String urlKey2 = urlModel.getUrlKey();
                        Intrinsics.checkNotNullExpressionValue(urlKey2, "getUrlKey(...)");
                        ((Boolean) aLambdaS1025S0100000_40.invoke(urlKey2, Long.valueOf(urlModel.getSize()), "urlModel")).booleanValue();
                    }
                }
            }
        }
        if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
            String str = (String) objectRef.element;
            if (chain != null) {
                input3 = chain.input();
            }
            return new Output(str, this, input3);
        }
        if (chain == null) {
            return null;
        }
        return chain.proceed(chain.input());
    }
}
