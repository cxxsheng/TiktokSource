package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InfoBoxMessageBackGround")
/* loaded from: classes51.dex */
public final class InfoBoxBackGroundImMessage extends InfoBoxBackGround {
    public static final C21247717yi a;

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("background_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1570)), new C21247917yk("background_alpha", 1, C0A2Z.LIZJ, null), new C21247917yk("background_color", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InfoBoxBackGroundImMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InfoBoxMessageBackGround");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        a = new C21247717yi(InfoBoxBackGroundImMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
