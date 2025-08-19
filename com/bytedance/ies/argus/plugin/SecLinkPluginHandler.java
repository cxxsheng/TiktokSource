package com.bytedance.ies.argus.plugin;

import X.AbstractC1524220per;
import X.C1523860peH;
import X.C1523870peI;
import X.C1524030peY;
import X.C1524050pea;
import X.C1524170pem;
import X.C1557280qWB;
import X.C1571470qt4;
import X.InterfaceC1524250peu;
import android.webkit.WebView;
import com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.ALambdaS25S2200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class SecLinkPluginHandler extends AbstractC1524220per {
    public static final Lazy<String> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(145));
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final C1524170pem LIZ() {
        return (C1524170pem) this.LIZIZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecLinkPluginHandler(SecurePluginType type, String str) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS126S1000000_31(str, 5));
        this.LIZJ = LIZ().LIZIZ();
        this.LIZLLL = LIZ().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZIZ(boolean z, String checkScene, C1523860peH viewContext, AspectContext<C1523870peI, C1524050pea>.a calculateContext) {
        WebView webViewLJIIIZ;
        boolean z2;
        String str;
        Integer numLIZJ;
        Integer numLJ;
        InterfaceC1524250peu interfaceC1524250peu;
        Intrinsics.checkNotNullParameter(checkScene, "checkScene");
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        Intrinsics.checkNotNullParameter(calculateContext, "calculateContext");
        C1523870peI c1523870peI = (C1523870peI) calculateContext.LIZJ.LIZIZ;
        Pair<? extends ISecLinkStrategy, String> pair = viewContext.LJIIJ;
        if ((pair == null || !Intrinsics.areEqual(pair.getSecond(), checkScene)) && (webViewLJIIIZ = viewContext.LJIIIZ()) != null) {
            viewContext.LJIIJ = new Pair<>(SecLinkFacade.generateAsyncStrategy(webViewLJIIIZ, checkScene), checkScene);
        }
        C1524030peY<REWRITE_PAYLOAD> c1524030peY = calculateContext.LIZIZ;
        String strLIZIZ = c1523870peI.LIZIZ();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z) {
            C1524030peY.LJI(c1524030peY, ArgusWebLoadVerifyReason.REWRITE_BY_SEC_LINK, "use sync", new ALambdaS25S2200000_31(objectRef, (Ref.ObjectRef<String>) this, (SecLinkPluginHandler) strLIZIZ, checkScene, (String) 0), 4);
        } else {
            C1557280qWB c1557280qWB = (C1557280qWB) C1571470qt4.LIZIZ(0, strLIZIZ, "", checkScene, "argus", null, true).get();
            C1524050pea c1524050pea = c1524030peY.LIZIZ;
            if (c1524050pea != null && (interfaceC1524250peu = c1524050pea.LIZIZ) != null) {
                interfaceC1524250peu.LIZ(viewContext.LJIIIZ(), c1557280qWB);
            }
            int iIntValue = -1;
            if (c1557280qWB.LIZLLL || (calculateContext.LIZJ.LIZ != ArgusWebViewAspect.WEB_REDIRECT ? !((numLIZJ = LIZ().LIZJ()) == null || c1557280qWB.LIZJ <= (iIntValue = numLIZJ.intValue())) : !((numLJ = LIZ().LJ()) == null || c1557280qWB.LIZJ <= (iIntValue = numLJ.intValue())))) {
                z2 = true;
            } else {
                z2 = false;
            }
            String key = this.LIZ;
            Map<String, Object> value = MapsKt__MapsKt.mapOf(TuplesKt.to("checkScene", checkScene), TuplesKt.to("isNeedShowPage", Boolean.valueOf(c1557280qWB.LIZLLL)), TuplesKt.to("risk", Integer.valueOf(c1557280qWB.LIZJ)), TuplesKt.to("limitLevel", Integer.valueOf(iIntValue)));
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            c1524030peY.LJFF.put(key, value);
            if (z2) {
                ArgusWebLoadVerifyReason argusWebLoadVerifyReason = ArgusWebLoadVerifyReason.REWRITE_BY_SEC_LINK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use async,needShow=");
                sb.append(c1557280qWB.LIZLLL);
                sb.append(",limit=");
                sb.append(iIntValue);
                sb.append(",server=");
                sb.append(c1557280qWB.LIZJ);
                C1524030peY.LJI(c1524030peY, argusWebLoadVerifyReason, StringBuilderCache.release(sb), new ALambdaS25S2200000_31(objectRef, (Ref.ObjectRef<String>) this, (SecLinkPluginHandler) strLIZIZ, checkScene, (String) 1), 4);
                if (c1557280qWB.LIZJ == 9) {
                    str = "black_secLink";
                } else {
                    str = "grey_secLink";
                }
                c1523870peI.LJIIJJI = str;
            } else {
                C1524030peY.LJFF(c1524030peY, ArgusWebLoadVerifyReason.PASS_BY_SEC_LINK_SERVER, null, 6);
                c1523870peI.LJIIJJI = "white_secLink";
            }
        }
        return (String) objectRef.element;
    }
}
