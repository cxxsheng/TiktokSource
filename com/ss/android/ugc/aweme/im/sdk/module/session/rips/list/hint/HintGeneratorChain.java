package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint;

import X.C0MQA;
import X.C1862060yRl;
import X.InterfaceC1862950yTC;
import X.InterfaceC1863000yTH;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABHintColorReVerify;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class HintGeneratorChain {
    public static final int LIZIZ = ABHintColorReVerify.LIZ();
    public static final List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 4, 14, 56, 13, 37, 48, 33, 54, 57});
    public static final List<Integer> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 14, 56, 13, 37, 48, 33, 57});
    public final List<InterfaceC1863000yTH> LIZ;

    public HintGeneratorChain() {
        this(0);
    }

    public /* synthetic */ HintGeneratorChain(int i) {
        this((List<? extends InterfaceC1863000yTH>) CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HintGeneratorChain(List<? extends InterfaceC1863000yTH> generators) {
        Intrinsics.checkNotNullParameter(generators, "generators");
        this.LIZ = generators;
    }

    public final C1862060yRl LIZ(InterfaceC1862950yTC hintContext) {
        String conversationId;
        String strLJJLIIIJLJLI;
        List<Integer> listLIZ;
        Object next;
        int i;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        C1862060yRl c1862060yRl = new C1862060yRl(new StringBuilder(), new ArrayList(), new ArrayList());
        int i2 = 0;
        boolean zLIZIZ = true;
        while (i2 < this.LIZ.size() && zLIZIZ && (!(zLIZIZ = LIZIZ(hintContext, this.LIZ.get(i2), c1862060yRl)) || ((i = i2 + 1) < this.LIZ.size() && (i2 = i) >= 0))) {
        }
        if (!zLIZIZ && (listLIZ = this.LIZ.get(i2).LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Iterator<T> it2 = this.LIZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((InterfaceC1863000yTH) next).LIZLLL() == iIntValue) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC1863000yTH interfaceC1863000yTH = (InterfaceC1863000yTH) next;
                if (interfaceC1863000yTH != null) {
                    LIZIZ(hintContext, interfaceC1863000yTH, c1862060yRl);
                }
            }
        }
        InterfaceC1863000yTH interfaceC1863000yTH2 = this.LIZ.get(i2);
        Iterator<InterfaceC1863000yTH> it3 = this.LIZ.iterator();
        while (it3.hasNext()) {
            it3.next().LIZJ(hintContext, interfaceC1863000yTH2, c1862060yRl);
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("hint", c1862060yRl.LIZ.toString());
        pairArr[1] = TuplesKt.to("hintContext.name", hintContext.getName());
        Conversation conversation = hintContext.getConversation();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        pairArr[2] = TuplesKt.to("cid", conversationId);
        Conversation conversation2 = hintContext.getConversation();
        if (conversation2 != null) {
            strLJJLIIIJLJLI = ConversationExtKt.LJJLIIIJLJLI(conversation2);
        } else {
            strLJJLIIIJLJLI = null;
        }
        pairArr[3] = TuplesKt.to("cname", strLJJLIIIJLJLI);
        pairArr[4] = TuplesKt.to("index", Integer.valueOf(i2));
        pairArr[5] = TuplesKt.to("generator", this.LIZ.get(i2).getClass().getSimpleName());
        pairArr[6] = TuplesKt.to("hintType", String.valueOf(this.LIZ.get(i2).LIZLLL()));
        pairArr[7] = TuplesKt.to("result.types", String.valueOf(c1862060yRl.LIZJ));
        pairArr[8] = TuplesKt.to("continueNext", String.valueOf(zLIZIZ));
        pairArr[9] = TuplesKt.to("thread", String.valueOf(ThreadMethodProxy.currentThread().getName()));
        pairArr[10] = TuplesKt.to("hashCode", Integer.toHexString(hashCode()));
        pairArr[11] = TuplesKt.to("hintContext.ext.allowColorHighlight", String.valueOf(hintContext.getExt().LIZIZ));
        IMLog2.LIZ(iMModuleTag, "HintGeneratorChain_getHint 2", MapsKt__MapsKt.mapOf(pairArr));
        if (!hintContext.getExt().LIZIZ) {
            C0MQA.LIZ(c1862060yRl.LIZIZ, AFLambdaS394S0000000_36.get$arr$(107));
            c1862060yRl.LJ = null;
        }
        return c1862060yRl;
    }

    public static boolean LIZIZ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        StringBuilder sb = new StringBuilder(c1862060yRl.LIZ);
        boolean zLJ = interfaceC1863000yTH.LJ(interfaceC1862950yTC, c1862060yRl);
        if (!Intrinsics.areEqual(sb.toString(), c1862060yRl.LIZ.toString())) {
            c1862060yRl.LIZJ.add(Integer.valueOf(interfaceC1863000yTH.LIZLLL()));
            interfaceC1863000yTH.LIZIZ(interfaceC1862950yTC);
        }
        return zLJ;
    }
}
