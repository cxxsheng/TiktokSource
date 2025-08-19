package com.tt.miniapp.service.audiocross;

import android.content.Context;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.util.ChannelUtil;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpAudioCrossConfig {
    public static final BdpAudioCrossConfig INSTANCE = new BdpAudioCrossConfig();
    public static final Lazy bdpAudioCrossConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(273));
    public static final Lazy adOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(270));
    public static final Lazy adOptBlockMpIds$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(271));
    public static final Lazy backgroundAudioManagerOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(272));
    public static final Lazy liveRoomOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(280));
    public static final Lazy crossTalkOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(278));
    public static final Lazy detectDelayTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(279));
    public static final Lazy crossReasonEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(277));
    public static final Lazy componentsUploadEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(276));
    public static final Lazy componentsDealEnbale$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(275));
    public static final Lazy componentsDealBlackList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(274));

    private final int getAdOpt() {
        return ((Number) adOpt$delegate.getValue()).intValue();
    }

    private final HashSet<String> getAdOptBlockMpIds() {
        return (HashSet) adOptBlockMpIds$delegate.getValue();
    }

    private final HashSet<String> getComponentsDealBlackList() {
        return (HashSet) componentsDealBlackList$delegate.getValue();
    }

    private final HashSet<String> getComponentsDealEnbale() {
        return (HashSet) componentsDealEnbale$delegate.getValue();
    }

    public final boolean getBackgroundAudioManagerOpt() {
        return ((Boolean) backgroundAudioManagerOpt$delegate.getValue()).booleanValue();
    }

    public final JSONObject getBdpAudioCrossConfig() {
        return (JSONObject) bdpAudioCrossConfig$delegate.getValue();
    }

    public final HashSet<String> getComponentsUploadEnable() {
        return (HashSet) componentsUploadEnable$delegate.getValue();
    }

    public final HashSet<String> getCrossReasonEnable() {
        return (HashSet) crossReasonEnable$delegate.getValue();
    }

    public final boolean getCrossTalkOpt() {
        return ((Boolean) crossTalkOpt$delegate.getValue()).booleanValue();
    }

    public final int getDetectDelayTime() {
        return ((Number) detectDelayTime$delegate.getValue()).intValue();
    }

    public final int getLiveRoomOpt() {
        return ((Number) liveRoomOpt$delegate.getValue()).intValue();
    }

    public final boolean enableMpIdAdOpt(String str) {
        if (getAdOpt() == 0) {
            return false;
        }
        if (str == null) {
            return true;
        }
        return !getAdOptBlockMpIds().contains(str);
    }

    public final boolean pagePauseComponentPause(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ChannelUtil.isLocalTest() && !DebugUtil.debug()) {
            return true;
        }
        return KVUtil.getSharedPreferences(context, "page_pause_component_pause").getBoolean("value", true);
    }

    public final boolean shareModeEffect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ChannelUtil.isLocalTest() && !DebugUtil.debug()) {
            return true;
        }
        return KVUtil.getSharedPreferences(context, "share_mode_effect").getBoolean("value", true);
    }

    public final boolean enableMpIdAndComponentDeal(String str, String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (!getComponentsDealEnbale().contains(componentName)) {
            return false;
        }
        if (str != null && getComponentsDealBlackList().contains(str)) {
            return false;
        }
        return true;
    }
}
