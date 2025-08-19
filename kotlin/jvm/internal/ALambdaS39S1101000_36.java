package kotlin.jvm.internal;

import X.C06S0;
import X.C1820690xN2;
import X.C1823570xRg;
import X.C1859740yO1;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.view.NotDisplayConfirmBottomSheetDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ALambdaS39S1101000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S1101000_36 aLambdaS39S1101000_36) {
        IXrAudioPlayerAbility iXrAudioPlayerAbility = ((C1820690xN2) aLambdaS39S1101000_36.l1).LIZJ;
        if (iXrAudioPlayerAbility != null) {
            iXrAudioPlayerAbility.preloadEffect(aLambdaS39S1101000_36.i2, aLambdaS39S1101000_36.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S1101000_36 aLambdaS39S1101000_36) {
        IXrAudioPlayerAbility iXrAudioPlayerAbility = ((C1820690xN2) aLambdaS39S1101000_36.l1).LIZJ;
        if (iXrAudioPlayerAbility != null) {
            int i = aLambdaS39S1101000_36.i2;
            String str = aLambdaS39S1101000_36.s0;
            Intrinsics.checkNotNull(str);
            iXrAudioPlayerAbility.preloadEffect(i, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S1101000_36 aLambdaS39S1101000_36) {
        final String str = aLambdaS39S1101000_36.s0;
        final Context context = (Context) aLambdaS39S1101000_36.l1;
        final int i = aLambdaS39S1101000_36.i2;
        C1859740yO1 c1859740yO1 = NotDisplayConfirmBottomSheetDialog.Companion;
        C06S0 c06s0 = new C06S0() { // from class: X.0yNv
            @Override // X.C06S0
            public final void LIZIZ(NotDisplayConfirmBottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }

            @Override // X.C06S0
            public final void LIZ(NotDisplayConfirmBottomSheetDialog dialog) {
                InterfaceC1754870ves interfaceC1754870vesLJL;
                String str2;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                String str3 = str;
                int i2 = i;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str3);
                if (conversationLJII != null) {
                    if (i2 == 14) {
                        str2 = "folding_box";
                    } else {
                        str2 = "message";
                    }
                    C1859610yNo.LIZJ(new C1859620yNp("chat_disappear_click", "long_press", "group", conversationLJII.getConversationId(), "", str2, ConversationExtKt.LJJJLZIJ(conversationLJII), false, true, 1536));
                }
                if (C1754270vdu.LJI().LIZ() && (interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(context)) != null) {
                    interfaceC1754870vesLJL.Ar(str);
                }
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIL(str)) {
                    c1838840xqJ.quit().LJFF(context, false, str, null);
                } else {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    String conversationId = str;
                    c20433414qfLIZ.getClass();
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    C20433614qh.LJ().e2(conversationId);
                }
                dialog.dismiss();
            }
        };
        c1859740yO1.getClass();
        C1859740yO1.LIZ(context, c06s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S1101000_36 aLambdaS39S1101000_36) {
        Boolean boolValueOf;
        C1823570xRg value = ((XrCollectDeviceManager) aLambdaS39S1101000_36.l1).LIZLLL.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.LIZ);
        } else {
            boolValueOf = null;
        }
        ((XrCollectDeviceManager) aLambdaS39S1101000_36.l1).LIZLLL.setValue(new C1823570xRg(aLambdaS39S1101000_36.i2, boolValueOf, aLambdaS39S1101000_36.s0, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S1101000_36 aLambdaS39S1101000_36) throws Resources.NotFoundException {
        XrCollectDeviceManager xrCollectDeviceManager = (XrCollectDeviceManager) aLambdaS39S1101000_36.l1;
        String[] strArr = RtcConfig.LJIIIIZZ;
        String string = XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11bb43);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ALambdaS25S1101000_36 aLambdaS25S1101000_36 = new ALambdaS25S1101000_36((XrCollectDeviceManager) aLambdaS39S1101000_36.l1, aLambdaS39S1101000_36.i2, aLambdaS39S1101000_36.s0, 1);
        xrCollectDeviceManager.getClass();
        XrCollectDeviceManager.LIZIZ(strArr, string, aLambdaS25S1101000_36);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S1101000_36(XrCollectDeviceManager xrCollectDeviceManager, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = xrCollectDeviceManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S1101000_36(String str, Context context, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = context;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S1101000_36(C1820690xN2 c1820690xN2, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1820690xN2;
        this.i2 = i;
        this.s0 = str;
    }
}
