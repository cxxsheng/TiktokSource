package com.bytedance.sdk.bdlynx.template;

import X.AbstractC19835712cS;
import X.C19831612bn;
import X.C19831712bo;
import X.C19832712by;
import X.C19832812bz;
import X.C19834012cB;
import X.C19834312cE;
import X.C19835912cU;
import X.C19836112cW;
import X.C19836212cX;
import X.InterfaceC19832212bt;
import X.InterfaceC19834412cF;
import X.InterfaceC19834712cI;
import X.InterfaceC19836012cV;
import Y.ARunnableS4S2400000_39;
import android.os.SystemClock;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxThreads;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LynxTemplateManager implements InterfaceC19834712cI {
    public final C19832812bz LIZ = new C19832812bz();
    public final C19834312cE LIZIZ = new C19834312cE();
    public final C19835912cU LIZJ = new Object() { // from class: X.12cU
    };
    public final LinkedList<InterfaceC19834412cF> LIZLLL = new LinkedList<>();

    @Override // X.InterfaceC19834712cI
    public final void LIZ(String groupId, String cardId, C19834012cB c19834012cB, AbstractC19835712cS callback) throws JSONException {
        String str;
        C19834012cB c19834012cB2 = c19834012cB;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19831712bo c19831712bo = new C19831712bo(groupId, cardId);
        if (c19834012cB2 != null) {
            str = c19834012cB2.LJ;
        } else {
            str = null;
        }
        C19832712by c19832712byLIZ = C19831612bn.LIZ(c19831712bo, str);
        if (c19834012cB2 == null) {
            c19834012cB2 = new C19834012cB();
        }
        c19834012cB2.getClass();
        c19832712byLIZ.LIZJ = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "load_tpl_start");
        C19832712by.LJFF(c19832712byLIZ, "bdlynx_load_event", jSONObject, null, 12);
        Lazy lazy = BDLynxThreads.LIZ;
        new ARunnableS4S2400000_39(this, groupId, cardId, c19834012cB2, callback, c19832712byLIZ, 1);
        ((InterfaceC19832212bt) BDLynxThreads.LIZ.getValue()).LJFF();
    }

    public final void LIZIZ(LinkedList<InterfaceC19834412cF> linkedList, final String str, final String str2, final C19834012cB c19834012cB, final InterfaceC19836012cV interfaceC19836012cV) {
        if (linkedList.isEmpty()) {
            C19836212cX.LIZJ("TemplateProvider", "load template from all provider failed");
            if (interfaceC19836012cV != null) {
                interfaceC19836012cV.onFail(5);
                return;
            }
            return;
        }
        final LinkedList linkedList2 = new LinkedList(linkedList);
        final InterfaceC19834412cF interfaceC19834412cF = (InterfaceC19834412cF) linkedList2.removeFirst();
        new Function1<C19836112cW, Unit>() { // from class: com.bytedance.sdk.bdlynx.template.LynxTemplateManager$fetchConfigSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19836112cW c19836112cW) {
                if (c19836112cW == null) {
                    this.this$0.LIZIZ(linkedList2, str, str2, c19834012cB, interfaceC19836012cV);
                    return Unit.INSTANCE;
                }
                C19832812bz c19832812bz = this.this$0.LIZ;
                String name = interfaceC19834412cF.getName();
                c19832812bz.getClass();
                Intrinsics.checkNotNullParameter(name, "<set-?>");
                c19832812bz.LIZJ = name;
                throw null;
            }
        };
        interfaceC19834412cF.LIZ();
    }
}
