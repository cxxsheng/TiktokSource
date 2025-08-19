package com.ss.android.ugc.aweme.im.service.model;

import X.AbstractC396900FaX;
import X.C1835810xlQ;
import X.InterfaceC396620Fa5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class AddGroupMemberParams {
    public static final /* synthetic */ int LJIJI = 0;
    public final String LIZ;
    public int LIZJ;
    public IRequestListener2<List<Member>> LJI;
    public Function1<? super C1835810xlQ, Unit> LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIL;
    public String LJIILIIL;
    public AbstractC396900FaX LJIILJJIL;
    public InterfaceC396620Fa5 LJIILL;
    public String LJIIZILJ;
    public int LJIJ;
    public final List<String> LIZIZ = new ArrayList();
    public final Map<String, String> LIZLLL = new LinkedHashMap();
    public final Map<String, String> LJ = new LinkedHashMap();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(165));
    public String LJIIJJI = "unknown";
    public String LJIILLIIL = LiveAudienceAvatarConfig.DEFAULT;

    public final Map<String, String> LJ() {
        Map<String, String> map = this.LIZLLL;
        if (((JSONObject) this.LJFF.getValue()).length() != 0) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) this.LJFF.getValue());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            map.put("client_ab_param", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return map;
    }

    public final List<Long> LJFF() {
        List<String> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(it.next());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        return arrayList;
    }

    public final void LIZIZ(Long l) {
        if (l != null) {
            ((ArrayList) this.LIZIZ).add(l.toString());
        }
    }

    public final void LJI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (TextUtils.isEmpty(enterFrom)) {
            return;
        }
        this.LJIIL = enterFrom;
    }

    public final void LJII(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (TextUtils.isEmpty(from)) {
            return;
        }
        this.LJIIJJI = from;
    }

    public AddGroupMemberParams(String str) {
        this.LIZ = str;
    }

    public final void LIZ(Map<String, String> map) {
        String strRemove;
        int iIntValue;
        if (map != null) {
            this.LIZLLL.putAll(map);
            if (this.LIZLLL.containsKey("source_type_del_after_transfer") && (strRemove = this.LIZLLL.remove("source_type_del_after_transfer")) != null) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strRemove);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                this.LIZJ = iIntValue;
            }
        }
    }

    public final void LIZJ(List<Long> list) {
        if (list != null) {
            List<String> list2 = this.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                String strValueOf = String.valueOf(it.next().longValue());
                if (strValueOf != null) {
                    arrayList.add(strValueOf);
                }
            }
            ((ArrayList) list2).addAll(arrayList);
        }
    }

    public final void LIZLLL(List<? extends IMUser> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!TextUtils.isEmpty(((IMUser) obj).getUid())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String uid = ((IMUser) it.next()).getUid();
                if (uid != null) {
                    arrayList2.add(uid);
                }
            }
            ((ArrayList) this.LIZIZ).addAll(arrayList2);
        }
    }
}
