package com.ss.android.ugc.aweme.im.innerstream.impl.extension.step;

import X.AbstractC2264551Dda;
import X.C0G80;
import X.C1731730v3Y;
import X.C18EJ;
import X.C2244551CmQ;
import X.C2264421DdN;
import X.C2264471DdS;
import X.C2264501DdV;
import X.C2264571Ddc;
import X.C2264581Ddd;
import X.C319450CXk;
import Y.ACallableS434S0100000_48;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AwemeRequestStep extends AbstractC2264551Dda<C2264421DdN, C2264581Ddd, C319450CXk> {
    public final C2264471DdS LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.AbstractC2264521DdX
    public final void LJIIIIZZ() {
        ((C2244551CmQ) this.LJIIIIZZ.getValue()).unBindView();
        ((C2244551CmQ) this.LJIIIIZZ.getValue()).unBindModel();
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIIJJI() {
        ((C2244551CmQ) this.LJIIIIZZ.getValue()).LJJ(this.LJI);
        ((C2244551CmQ) this.LJIIIIZZ.getValue()).bindModel((C0G80) this.LJII.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeRequestStep(C2264501DdV stepContext) {
        super(stepContext);
        Intrinsics.checkNotNullParameter(stepContext, "stepContext");
        this.LJI = new C2264471DdS(this);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(233));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(234));
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIILIIL(C2264571Ddc<C2264421DdN> inputData) throws JSONException {
        C18EJ c18ej;
        String str;
        List<String> list;
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        super.LJIILIIL(inputData);
        List<C1731730v3Y> list2 = inputData.LIZ.LIZ;
        String str2 = "";
        if (list2.isEmpty()) {
            c18ej = new C18EJ(0);
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1731730v3Y c1731730v3Y = (C1731730v3Y) obj;
                if (!c1731730v3Y.LIZJ && !linkedHashSet.contains(c1731730v3Y.LIZ)) {
                    linkedHashSet.add(c1731730v3Y.LIZ);
                    if (c1731730v3Y.LJIIIIZZ) {
                        arrayList3.add(c1731730v3Y.LIZ);
                    } else {
                        arrayList.add(c1731730v3Y.LIZ);
                    }
                    String str3 = c1731730v3Y.LJ;
                    if (str3 != null && str3.length() != 0) {
                        str = c1731730v3Y.LJ;
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    arrayList2.add(str);
                }
                i = i2;
            }
            if (linkedHashSet.isEmpty()) {
                c18ej = new C18EJ(0);
            } else {
                c18ej = new C18EJ(arrayList, arrayList2, arrayList3);
            }
        }
        if ((c18ej.LIZ != null && (!r3.isEmpty())) || ((list = c18ej.LIZJ) != null && (!list.isEmpty()))) {
            JSONObject jSONObject = new JSONObject();
            for (C1731730v3Y c1731730v3Y2 : list2) {
                String str4 = c1731730v3Y2.LJFF;
                if (str4 != null && str4.length() > 0) {
                    jSONObject.put(c1731730v3Y2.LIZ, new JSONArray().put(str4));
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c18ej.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(c18ej.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
            String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(c18ej.LIZJ, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
            C2244551CmQ c2244551CmQ = (C2244551CmQ) this.LJIIIIZZ.getValue();
            Object[] objArr = new Object[8];
            objArr[0] = strJoinToString$default;
            objArr[1] = "";
            IIMAwemeIdProvider iIMAwemeIdProvider = this.LJ.LIZLLL;
            if (iIMAwemeIdProvider != null) {
                iIMAwemeIdProvider.LJIIIIZZ();
                str2 = "chat";
            }
            objArr[2] = str2;
            Boolean bool = Boolean.FALSE;
            objArr[3] = bool;
            objArr[4] = bool;
            objArr[5] = strJoinToString$default2;
            objArr[6] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            objArr[7] = strJoinToString$default3;
            c2244551CmQ.sendRequest(objArr);
            return;
        }
        Task.call(new ACallableS434S0100000_48(this, 10), Task.UI_THREAD_EXECUTOR);
    }
}
