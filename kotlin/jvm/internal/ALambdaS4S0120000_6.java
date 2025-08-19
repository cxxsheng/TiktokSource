package kotlin.jvm.internal;

import X.C289910BHu;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS4S0120000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0120000_6 aLambdaS4S0120000_6, Object obj) {
        DataCenter dataCenter;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS4S0120000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aLambdaS4S0120000_6.l0).EV(), R.id.zm2)).setEnabled(true);
        if (!aLambdaS4S0120000_6.z1 && (dataCenter = ((AudioTalkSettingFragment) aLambdaS4S0120000_6.l0).l) != null) {
            dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
        }
        if (aLambdaS4S0120000_6.z2) {
            ((AudioTalkSettingFragment) aLambdaS4S0120000_6.l0).c.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0120000_6 aLambdaS4S0120000_6, Object obj) {
        DataCenter dataCenter;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS4S0120000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS4S0120000_6.l0).JV(), R.id.zm2)).setEnabled(true);
        if (!aLambdaS4S0120000_6.z1 && (dataCenter = ((VideoTalkSettingFragment) aLambdaS4S0120000_6.l0).n) != null) {
            dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
        }
        ((VideoTalkSettingFragment) aLambdaS4S0120000_6.l0).PV(null);
        if (aLambdaS4S0120000_6.z2) {
            ((VideoTalkSettingFragment) aLambdaS4S0120000_6.l0).c.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0120000_6(boolean z, VideoTalkSettingFragment videoTalkSettingFragment, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoTalkSettingFragment;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0120000_6(boolean z, AudioTalkSettingFragment audioTalkSettingFragment, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = audioTalkSettingFragment;
        this.z2 = z2;
    }
}
