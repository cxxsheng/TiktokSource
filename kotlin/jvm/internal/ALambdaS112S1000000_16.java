package kotlin.jvm.internal;

import X.AbstractC753930Tb2;
import X.C1776050wD2;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ALambdaS112S1000000_16 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS112S1000000_16 aLambdaS112S1000000_16) {
        final String str = aLambdaS112S1000000_16.s0;
        return new AbstractC753930Tb2(str) { // from class: X.0R9D
            public final String a;

            {
                this.a = str;
            }

            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                int i;
                int i2;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof C0R9E) {
                        if (next != null) {
                            C0R9E c0r9e = (C0R9E) next;
                            String str2 = this.a;
                            if (str2 != null) {
                                C0R8G c0r8g = c0r9e.LIZ;
                                if (c0r8g != null) {
                                    i = c0r8g.LIZ;
                                    i2 = c0r8g.LIZIZ;
                                } else {
                                    i = OpenOptimizeTakePhotoMaxW.OPTION_W;
                                    i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
                                }
                                int i3 = ExtractFrameConfig.LIZ[0];
                                if (i3 < i) {
                                    i2 = (int) (i3 * ((i2 * 1.0d) / i));
                                    i = i3;
                                }
                                c0r9e.LIZIZ = new C0R8G(i, i2, str2, null, null, 0, true, null, null, null, 944);
                            }
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r9e, false);
                            return;
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S1000000_16 aLambdaS112S1000000_16) {
        C1776050wD2.LIZ.getClass();
        String taskId = aLambdaS112S1000000_16.s0;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            scan.ResumeTask(taskId);
            return Unit.INSTANCE;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S1000000_16 aLambdaS112S1000000_16) {
        C1776050wD2.LIZ.getClass();
        String taskId = aLambdaS112S1000000_16.s0;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            scan.PauseTask(taskId);
            return Unit.INSTANCE;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1000000_16(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
