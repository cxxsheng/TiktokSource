package kotlin.jvm.internal;

import X.C1E2L;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.card.MiniAppCardClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS21S0202000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0202000_49 aLambdaS21S0202000_49) {
        ((MiniAppCardClient) aLambdaS21S0202000_49.l1).logInfo("onSurfaceChanged");
        ((MiniAppCardClient) aLambdaS21S0202000_49.l1).surfaceHolder.surfaceChanged((Surface) aLambdaS21S0202000_49.l0, aLambdaS21S0202000_49.i3, aLambdaS21S0202000_49.i2);
        if (((MiniAppCardClient) aLambdaS21S0202000_49.l1).getCanvasRenderer().engineType() == CanvasRenderEngineType.SONIC) {
            BdpPool.postMain(100L, new ALambdaS880S0100000_49((MiniAppCardClient) aLambdaS21S0202000_49.l1, 284));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0202000_49 aLambdaS21S0202000_49) {
        ((MiniAppCardClient) aLambdaS21S0202000_49.l1).logInfo("onSurfaceCreate");
        ((MiniAppCardClient) aLambdaS21S0202000_49.l1).surfaceHolder.surfaceCreated((Surface) aLambdaS21S0202000_49.l0, aLambdaS21S0202000_49.i3, aLambdaS21S0202000_49.i2);
        MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS21S0202000_49.l1;
        miniAppCardClient.createCanvasView(miniAppCardClient.setupResultListener);
        if (((MiniAppCardClient) aLambdaS21S0202000_49.l1).getCanvasRenderer().engineType() == CanvasRenderEngineType.SONIC) {
            BdpPool.postMain(100L, new ALambdaS880S0100000_49((MiniAppCardClient) aLambdaS21S0202000_49.l1, 285));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0202000_49 aLambdaS21S0202000_49) {
        boolean z;
        String str;
        byte[] bArr = (byte[]) aLambdaS21S0202000_49.l0;
        if (bArr == null) {
            ((C1E2L) aLambdaS21S0202000_49.l1).LIZIZ("data = null");
        } else {
            String str2 = new String(bArr, Charsets.UTF_8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpeechMessage：type: ");
            sb.append(aLambdaS21S0202000_49.i3);
            sb.append(", info: ");
            ((C1E2L) aLambdaS21S0202000_49.l1).getClass();
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "";
            if (!z) {
                try {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(str2), "reqid");
                    Result.m1866constructorimpl(string);
                    str = string;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for.asr.FormatASRHelper", "greqid", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(str)) {
                    str3 = str;
                }
                str3 = str3;
            }
            sb.append(str3);
            sb.append(", len: ");
            sb.append(aLambdaS21S0202000_49.i2);
            ALogger.i("FormatASRHelper", StringBuilderCache.release(sb));
            int i = aLambdaS21S0202000_49.i3;
            if (i != 1201) {
                if (i != 1204) {
                    switch (i) {
                        case 1001:
                            ((C1E2L) aLambdaS21S0202000_49.l1).getClass();
                            ALogger.i("FormatASRHelper", "onEngineStart");
                            break;
                        case 1002:
                            C1E2L c1e2l = (C1E2L) aLambdaS21S0202000_49.l1;
                            c1e2l.getClass();
                            ALogger.i("FormatASRHelper", "onEngineStop");
                            c1e2l.LIZ.onSpeechEngineStop(c1e2l.LIZIZ);
                            c1e2l.LIZIZ = 0;
                            break;
                        case 1003:
                            ((C1E2L) aLambdaS21S0202000_49.l1).LIZIZ(str2);
                            break;
                        default:
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("other type：");
                            sb2.append(aLambdaS21S0202000_49.i3);
                            ALogger.i("FormatASRHelper", StringBuilderCache.release(sb2));
                            break;
                    }
                } else {
                    C1E2L c1e2l2 = (C1E2L) aLambdaS21S0202000_49.l1;
                    c1e2l2.getClass();
                    c1e2l2.LIZ.onSpeechRecognize(C1E2L.LIZ(str2), true, 0);
                    ALogger.i("FormatASRHelper", "onSpeechRecognizeFinish");
                }
            } else {
                C1E2L c1e2l3 = (C1E2L) aLambdaS21S0202000_49.l1;
                c1e2l3.getClass();
                String strLIZ = C1E2L.LIZ(str2);
                if (strLIZ.length() > 0) {
                    c1e2l3.LIZ.onSpeechRecognize(strLIZ, false, 0);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpeechRecognize: ");
                    sb3.append(strLIZ);
                    ALogger.i("FormatASRHelper", StringBuilderCache.release(sb3));
                } else {
                    ALogger.i("FormatASRHelper", "no recognize text");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0202000_49 aLambdaS21S0202000_49) {
        boolean z;
        String str;
        byte[] bArr = (byte[]) aLambdaS21S0202000_49.l0;
        if (bArr == null) {
            ((AudioASRHelper) aLambdaS21S0202000_49.l1).LIZIZ("data = null");
        } else {
            String str2 = new String(bArr, Charsets.UTF_8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpeechMessage：type: ");
            sb.append(aLambdaS21S0202000_49.i3);
            sb.append(", info: ");
            ((AudioASRHelper) aLambdaS21S0202000_49.l1).getClass();
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "";
            if (!z) {
                try {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(str2), "reqid");
                    Result.m1866constructorimpl(string);
                    str = string;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud29", "greqid", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(str)) {
                    str3 = str;
                }
                str3 = str3;
            }
            sb.append(str3);
            sb.append(", len: ");
            sb.append(aLambdaS21S0202000_49.i2);
            IMLog.i(StringBuilderCache.release(sb));
            int i = aLambdaS21S0202000_49.i3;
            if (i != 1201) {
                if (i != 1204) {
                    switch (i) {
                        case 1001:
                            ((AudioASRHelper) aLambdaS21S0202000_49.l1).getClass();
                            IMLog.i("onEngineStart");
                            break;
                        case 1002:
                            AudioASRHelper audioASRHelper = (AudioASRHelper) aLambdaS21S0202000_49.l1;
                            audioASRHelper.getClass();
                            IMLog.i("onEngineStop");
                            audioASRHelper.LIZ.onSpeechEngineStop(audioASRHelper.LIZIZ);
                            audioASRHelper.LIZIZ = 0;
                            break;
                        case 1003:
                            ((AudioASRHelper) aLambdaS21S0202000_49.l1).LIZIZ(str2);
                            break;
                        default:
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("other type：");
                            sb2.append(aLambdaS21S0202000_49.i3);
                            IMLog.i(StringBuilderCache.release(sb2));
                            break;
                    }
                } else {
                    AudioASRHelper audioASRHelper2 = (AudioASRHelper) aLambdaS21S0202000_49.l1;
                    audioASRHelper2.getClass();
                    audioASRHelper2.LIZ.onSpeechRecognize(AudioASRHelper.LIZ(str2), true, 0);
                    IMLog.i("onSpeechRecognizeFinish");
                }
            } else {
                AudioASRHelper audioASRHelper3 = (AudioASRHelper) aLambdaS21S0202000_49.l1;
                audioASRHelper3.getClass();
                String strLIZ = AudioASRHelper.LIZ(str2);
                if (strLIZ.length() > 0) {
                    audioASRHelper3.LIZ.onSpeechRecognize(strLIZ, false, 0);
                    IMLog.i("onSpeechRecognize");
                } else {
                    IMLog.i("no recognize text");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0202000_49(byte[] bArr, C1E2L c1e2l, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = bArr;
        this.l1 = c1e2l;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0202000_49(MiniAppCardClient miniAppCardClient, Surface surface, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = miniAppCardClient;
        this.l0 = surface;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0202000_49(byte[] bArr, AudioASRHelper audioASRHelper, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = bArr;
        this.l1 = audioASRHelper;
        this.i3 = i;
        this.i2 = i2;
    }
}
