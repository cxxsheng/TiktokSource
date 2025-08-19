package kotlin.jvm.internal;

import X.AbstractC1602990rhu;
import X.C0PDH;
import X.C0PKS;
import X.C0PV8;
import X.C0PYR;
import X.C648540PPd;
import X.InterfaceC657880PkV;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.soloktv.viewmodel.SoloTemplateViewModel;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.LyricComponentListenerPresenter;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS97S1200000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S1200000_15 aLambdaS97S1200000_15, Object obj) {
        C0PKS liveMiniGamePlayService;
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            String str = aLambdaS97S1200000_15.s0;
            if (str != null && (liveMiniGamePlayService = HostProxy.getHostService().getLiveService().getLiveMiniGamePlayService()) != null) {
                liveMiniGamePlayService.LIZIZ(str);
            }
            ((Function0) aLambdaS97S1200000_15.l2).invoke();
        } else {
            ((Function0) aLambdaS97S1200000_15.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS97S1200000_15 aLambdaS97S1200000_15, Object obj) {
        AudioDeviceModule adm;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS97S1200000_15.s0);
        sb.append("audio_metrics_v1.3.model");
        String strRelease = StringBuilderCache.release(sb);
        LiveCore liveCore = (LiveCore) aLambdaS97S1200000_15.l2;
        if (liveCore != null && (adm = liveCore.getADM()) != null) {
            adm.setDiagnosisModelPath(strRelease);
        }
        Client client = (Client) aLambdaS97S1200000_15.l1;
        if (client != null) {
            client.LLIILII(strRelease, new SSettingKey<String>() { // from class: X.0Oht
            }.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS97S1200000_15 aLambdaS97S1200000_15, Object obj) {
        String str = (String) obj;
        if (str == null) {
            InterfaceC657880PkV interfaceC657880PkV = ((SoloTemplateViewModel) aLambdaS97S1200000_15.l2).c;
            if (interfaceC657880PkV != null) {
                interfaceC657880PkV.LIZ((KtvMVInfo) aLambdaS97S1200000_15.l1);
            }
        } else {
            InterfaceC657880PkV interfaceC657880PkV2 = ((SoloTemplateViewModel) aLambdaS97S1200000_15.l2).c;
            if (interfaceC657880PkV2 != null) {
                interfaceC657880PkV2.LIZIZ((KtvMVInfo) aLambdaS97S1200000_15.l1, str, aLambdaS97S1200000_15.s0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS97S1200000_15 aLambdaS97S1200000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        C0PYR c0pyr = ((LyricComponentListenerPresenter) aLambdaS97S1200000_15.l2).LIZ;
        String str = aLambdaS97S1200000_15.s0;
        c0pyr.LIZ(str, C648540PPd.LJFF(((C0PV8) aLambdaS97S1200000_15.l1).LJIIIZ(), str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S1200000_15 aLambdaS97S1200000_15, Object obj) {
        AbstractC1602990rhu abstractC1602990rhu;
        byte[] bArr;
        IMessage iMessage = (IMessage) obj;
        if ((iMessage instanceof AbstractC1602990rhu) && (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) != null && (bArr = abstractC1602990rhu.rawPayload) != null) {
            try {
                ((CallContext) aLambdaS97S1200000_15.l1).sendJsEvent("H5_commonMessageLatch", UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((IExternalProtobufDecoder) aLambdaS97S1200000_15.l2).LIZIZ(aLambdaS97S1200000_15.s0, bArr))), TuplesKt.to(MiPushMessage.KEY_MESSAGE_TYPE, aLambdaS97S1200000_15.s0)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.RegisterMessageLatchMethod$register$listener$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1200000_15(IExternalProtobufDecoder iExternalProtobufDecoder, String str, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = iExternalProtobufDecoder;
        this.s0 = str;
        this.l1 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1200000_15(String str, String str2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1200000_15(String str, LiveCore liveCore, Client client, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = liveCore;
        this.l1 = client;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1200000_15(LyricComponentListenerPresenter lyricComponentListenerPresenter, String str, C0PV8 c0pv8, int i) {
        super(1);
        this.$t = i;
        this.l2 = lyricComponentListenerPresenter;
        this.s0 = str;
        this.l1 = c0pv8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1200000_15(SoloTemplateViewModel soloTemplateViewModel, KtvMVInfo ktvMVInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = soloTemplateViewModel;
        this.l1 = ktvMVInfo;
        this.s0 = str;
    }
}
