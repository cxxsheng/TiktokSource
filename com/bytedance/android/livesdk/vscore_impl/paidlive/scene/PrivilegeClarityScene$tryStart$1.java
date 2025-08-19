package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C075J;
import X.C07NM;
import X.C07U1;
import X.C07U3;
import X.C1912407Uh;
import X.C2556109tE;
import X.C289860BHp;
import X.C289910BHu;
import X.InterfaceC1913507Us;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class PrivilegeClarityScene$tryStart$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PrivilegeClarityScene$tryStart$1(Object obj) {
        super(0, obj, PrivilegeClarityScene.class, "endTask", "endTask()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Long lValueOf;
        String string;
        String currentResolution;
        String strLIZJ;
        Boolean boolValueOf;
        String strLIZJ2;
        C07U1 c07u1LJLJJI;
        C07U1 c07u1LJLJJI2;
        int iIntValue;
        Integer numLIZLLL;
        final PrivilegeClarityScene privilegeClarityScene = (PrivilegeClarityScene) this.receiver;
        privilegeClarityScene.LJJ("enter room watching task end.");
        Room roomLJJJJLI = privilegeClarityScene.LJJJJLI();
        String strAX0 = null;
        if (roomLJJJJLI != null) {
            lValueOf = Long.valueOf(roomLJJJJLI.getRoomId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        C2556109tE c2556109tELJLJI = privilegeClarityScene.LJLJI();
        if (c2556109tELJLJI != null) {
            string = Long.valueOf(c2556109tELJLJI.a).toString();
        } else {
            string = null;
        }
        HashMap map = (HashMap) ((C289860BHp) privilegeClarityScene.B.getValue()).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append(string);
        map.put(StringBuilderCache.release(sb), 1);
        C289860BHp c289860BHp = (C289860BHp) privilegeClarityScene.B.getValue();
        c289860BHp.getClass();
        C289910BHu.LJ(c289860BHp, map);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentResolution = currentClient.getCurrentResolution();
        } else {
            currentResolution = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cur res = ");
        sb2.append(currentResolution);
        sb2.append(" extra info = ");
        C075J c075jLJLIL = privilegeClarityScene.LJLIL();
        if (c075jLJLIL != null) {
            strLIZJ = c075jLJLIL.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb2.append(strLIZJ);
        sb2.append(" enable = ");
        C07U1 c07u1LJLJJI3 = privilegeClarityScene.LJLJJI();
        if (c07u1LJLJJI3 != null) {
            boolValueOf = Boolean.valueOf(c07u1LJLJJI3.ed1());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        privilegeClarityScene.LJJ(StringBuilderCache.release(sb2));
        if (currentResolution != null) {
            C075J c075jLJLIL2 = privilegeClarityScene.LJLIL();
            if (c075jLJLIL2 != null) {
                strLIZJ2 = c075jLJLIL2.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            if (!Intrinsics.areEqual(currentResolution, strLIZJ2) && (c07u1LJLJJI = privilegeClarityScene.LJLJJI()) != null && c07u1LJLJJI.ed1()) {
                if (!((Boolean) privilegeClarityScene.C.getValue()).booleanValue()) {
                    privilegeClarityScene.LJJ("auto change disable show guide ");
                    InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) privilegeClarityScene.getAbility(InterfaceC1913507Us.class);
                    if (interfaceC1913507Us != null) {
                        C1912407Uh c1912407Uh = new C1912407Uh();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("当前内容支持");
                        C07U1 c07u1LJLJJI4 = privilegeClarityScene.LJLJJI();
                        if (c07u1LJLJJI4 != null) {
                            strAX0 = c07u1LJLJJI4.AX0();
                        }
                        sb3.append(strAX0);
                        c1912407Uh.LIZ(StringBuilderCache.release(sb3));
                        c1912407Uh.LIZIZ = "切换";
                        c1912407Uh.LIZJ = new ALambdaS834S0100000_3(privilegeClarityScene, 433);
                        interfaceC1913507Us.hA0(c1912407Uh, true);
                    }
                    C07U3 c07u3 = (C07U3) privilegeClarityScene.getAbility(C07U3.class);
                    if (c07u3 != null) {
                        C075J c075jLJLIL3 = privilegeClarityScene.LJLIL();
                        if (c075jLJLIL3 != null && (numLIZLLL = c075jLJLIL3.LIZLLL()) != null) {
                            iIntValue = numLIZLLL.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        c07u3.Bf0(iIntValue, new PrivilegeClarityScene$endTask$2(privilegeClarityScene));
                        return;
                    }
                    return;
                }
                if (!((Boolean) privilegeClarityScene.C.getValue()).booleanValue() || (c07u1LJLJJI2 = privilegeClarityScene.LJLJJI()) == null) {
                    return;
                }
                c07u1LJLJJI2.E90(true, new C07NM() { // from class: X.07UT
                    @Override // X.C07NM
                    public final void LIZ() {
                        privilegeClarityScene.LJJ("auto change to paid resolution failed ");
                    }

                    @Override // X.C07NM
                    public final void LIZIZ() {
                        privilegeClarityScene.LJJ("auto change to paid resolution success start temp watch ");
                        C07UR.LIZJ(privilegeClarityScene.g, new C1914207Uz());
                    }
                });
            }
        }
    }
}
