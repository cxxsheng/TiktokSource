package kotlin.jvm.internal;

import X.C0B1C;
import X.C0C07;
import X.C283190Awc;
import X.C289910BHu;
import android.widget.CompoundButton;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationPanelDailog;
import com.bytedance.android.live.livepkaudience.dialog.PkApplyPermissionSwitchDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class ALambdaS37S0210000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0210000_6 aLambdaS37S0210000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk update_setting ");
        sb.append(((Ref.ObjectRef) aLambdaS37S0210000_6.l0).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIIJIL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS37S0210000_6.z2);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C283190Awc(aLambdaS37S0210000_6.z2));
        ((C0B1C) aLambdaS37S0210000_6.l1).FV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0210000_6 aLambdaS37S0210000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk update_setting ");
        sb.append(((Ref.ObjectRef) aLambdaS37S0210000_6.l0).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIIJIL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS37S0210000_6.z2);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C283190Awc(aLambdaS37S0210000_6.z2));
        TalkRoomLogUtils.LJJLIIIJJI(((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS37S0210000_6.l1).findViewById(R.id.zpk)).isChecked(), ((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS37S0210000_6.l1).findViewById(R.id.zql)).isChecked(), aLambdaS37S0210000_6.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0210000_6 aLambdaS37S0210000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk update_setting ");
        sb.append(((Ref.ObjectRef) aLambdaS37S0210000_6.l0).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        TalkRoomLogUtils.LJJLIIIJJI(aLambdaS37S0210000_6.z2, ((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS37S0210000_6.l1).findViewById(R.id.zql)).isChecked(), ((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS37S0210000_6.l1).findViewById(R.id.zqm)).isChecked());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0210000_6 aLambdaS37S0210000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk update_setting ");
        sb.append(((Ref.ObjectRef) aLambdaS37S0210000_6.l0).element);
        ALogger.i("ttlive_pk", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIIJIL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS37S0210000_6.z2);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C283190Awc(aLambdaS37S0210000_6.z2));
        ((PkApplyPermissionSwitchDialog) aLambdaS37S0210000_6.l1).toggleNeedApplyActionState();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0210000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<HashMap<String, Object>> objectRef2, boolean z, VideoTalkIntegrationPanelDailog videoTalkIntegrationPanelDailog) {
        super(1);
        this.$t = videoTalkIntegrationPanelDailog;
        this.l0 = objectRef;
        this.z2 = objectRef2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0210000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<HashMap<String, Object>> objectRef2, boolean z, PkApplyPermissionSwitchDialog pkApplyPermissionSwitchDialog) {
        super(1);
        this.$t = pkApplyPermissionSwitchDialog;
        this.l0 = objectRef;
        this.z2 = objectRef2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0210000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<HashMap<String, Object>> objectRef2, boolean z, C0B1C c0b1c) {
        super(1);
        this.$t = c0b1c;
        this.l0 = objectRef;
        this.z2 = objectRef2;
        this.l1 = z;
    }
}
