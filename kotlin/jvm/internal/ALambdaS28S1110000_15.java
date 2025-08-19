package kotlin.jvm.internal;

import X.C0P1O;
import X.C0P1Y;
import X.C0P22;
import X.C0P9S;
import X.C642490P1w;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS28S1110000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        ((CommonAudioManager) aLambdaS28S1110000_15.l1).LJIL(aLambdaS28S1110000_15.s0, aLambdaS28S1110000_15.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS28S1110000_15 aLambdaS28S1110000_15) throws JSONException {
        ((LinkManager) aLambdaS28S1110000_15.l1).LJJII(aLambdaS28S1110000_15.s0, aLambdaS28S1110000_15.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        ((KSongSettingDialog) aLambdaS28S1110000_15.l1).confirmCallback.invoke(SwitchItemType.AUDIENCE_SING, Boolean.valueOf(aLambdaS28S1110000_15.z2), aLambdaS28S1110000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        ((KSongSettingDialog) aLambdaS28S1110000_15.l1).confirmCallback.invoke(SwitchItemType.AUDIENCE_SING, Boolean.valueOf(aLambdaS28S1110000_15.z2), aLambdaS28S1110000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        ((KSongSettingDialog) aLambdaS28S1110000_15.l1).confirmCallback.invoke(SwitchItemType.MULTI_CHORUS, Boolean.valueOf(aLambdaS28S1110000_15.z2), aLambdaS28S1110000_15.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        C0P1O c0p1oLJFF;
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS28S1110000_15.l1).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIILLIIL(aLambdaS28S1110000_15.s0, aLambdaS28S1110000_15.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        ISpatialAudio iSpatialAudioLJIIJ = C642490P1w.LJIIJ((SpatialAudioManager) aLambdaS28S1110000_15.l1, aLambdaS28S1110000_15.s0);
        if (iSpatialAudioLJIIJ != null) {
            iSpatialAudioLJIIJ.enableSpatialAudio(aLambdaS28S1110000_15.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S1110000_15 aLambdaS28S1110000_15) {
        C0P1O c0p1oLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteVideoStream interactId=");
        sb.append(aLambdaS28S1110000_15.s0);
        sb.append(" mute=");
        sb.append(aLambdaS28S1110000_15.z2);
        sb.append(", call muteRemoteVideoStream mute=");
        sb.append(aLambdaS28S1110000_15.z2);
        sb.append(", call updateMixStream updateLayout=true updateImage=false");
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS28S1110000_15.l1).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIIJ(aLambdaS28S1110000_15.s0, aLambdaS28S1110000_15.z2);
        }
        C0P22 c0p22LJIJ = ((AndroidClient) aLambdaS28S1110000_15.l1).LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            c0p22LJIJ.LJFF(true, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(AndroidClient androidClient, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = androidClient;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(KSongSettingDialog kSongSettingDialog, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = kSongSettingDialog;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(SpatialAudioManager spatialAudioManager, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = spatialAudioManager;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(LinkManager linkManager, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = linkManager;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(CommonAudioManager commonAudioManager, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonAudioManager;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1110000_15(String str, boolean z, AndroidClient androidClient, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = androidClient;
    }
}
