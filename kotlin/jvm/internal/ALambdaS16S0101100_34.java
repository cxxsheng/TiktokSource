package kotlin.jvm.internal;

import X.C1715760udn;
import X.C1715770udo;
import X.C1715800udr;
import android.content.Context;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS16S0101100_34 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0101100_34 aLambdaS16S0101100_34, Object obj) {
        Context context = (Context) obj;
        if (context == null) {
            IMLog2.LJIIJ(IMModuleTag.PRELOAD, "preloadContext == null ", null);
        } else {
            if (ImInputDrawerExp.LIZ(Integer.valueOf(aLambdaS16S0101100_34.i1))) {
                IMLog2.LJIIJ(IMModuleTag.PRELOAD, "ImInputDrawerExpFix.open=true ", null);
                Nita nita = Nita.INSTANCE;
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0udq
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d1ac5};
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "chat_room_input_drawer";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }
                });
                nita.preCreateView("chat_room_input_drawer", 1, context);
                nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0udp
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d1920};
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "chat_room_input_drawer_input_icon";
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }
                });
                nita.preCreateView("chat_room_input_drawer_input_icon", 4, context);
            } else {
                IMLog2.LJIIJ(IMModuleTag.PRELOAD, "ImInputDrawerExpFix.open=false ", null);
            }
            Nita nita2 = Nita.INSTANCE;
            nita2.addNitaView(new C1715770udo());
            nita2.preCreateView("chat_room_action_bar", 1, context);
            if (!ImInputDrawerExp.LIZ(Integer.valueOf(aLambdaS16S0101100_34.i1)) && aLambdaS16S0101100_34.j2 == 0) {
                if (aLambdaS16S0101100_34.i1 == 5) {
                    nita2.addNitaView(new C1715800udr());
                    nita2.preCreateView("chat_room_input", 1, context);
                } else {
                    nita2.addNitaView(new C1715760udn());
                    nita2.preCreateView("chat_room_input", 1, context);
                }
            }
            if (((PreloadScene) aLambdaS16S0101100_34.l0) == PreloadScene.SMART_PREDICT) {
                NitaPreloader.LIZIZ.getClass();
                NitaPreloader.LIZLLL = true;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS16S0101100_34 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS16S0101100_34.invoke$1(kotlin.jvm.internal.ALambdaS16S0101100_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0101100_34(int i, long j, PreloadScene preloadScene, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = preloadScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0101100_34(int i, long j, ModifyMsgPropertyMsg modifyMsgPropertyMsg, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = modifyMsgPropertyMsg;
    }
}
