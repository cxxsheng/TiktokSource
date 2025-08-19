package com.ss.android.ugc.aweme.im.group.api.model.join;

import X.C1748690vUu;
import X.C1835810xlQ;
import X.C1836420xmP;
import X.C1836600xmh;
import X.C1838840xqJ;
import X.C1839270xr0;
import X.InterfaceC1836980xnJ;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupJoinSourceConvertMap;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class OtherPublicGroup {

    @SerializedName("group_id")
    public final Long LIZ;

    @SerializedName("group_name")
    public final String LIZIZ;

    @SerializedName("group_icon")
    public final String LIZJ;

    @SerializedName("group_member_count")
    public Integer LIZLLL;

    @SerializedName("status")
    public Integer LJ;

    @SerializedName("entry_limit")
    public String LJFF;

    @SerializedName("group_tags")
    public final List<String> LJI;

    @SerializedName("join_text")
    public final String LJII;

    @SerializedName("group_desc")
    public String LJIIIIZZ;

    @SerializedName("group_category")
    public String LJIIJ;

    @SerializedName("group_type_new")
    public String LJIIJJI;

    @SerializedName("group_entry_limit")
    public String LJIIL;

    @SerializedName("group_owner_uid")
    public String LJIILIIL;

    @SerializedName("follow_status")
    public Integer LJIILL;

    @SerializedName("has_more")
    public boolean LJIILLIIL;
    public transient boolean LJIJ;

    @SerializedName("group_create_type")
    public String LJIIIZ = "0";

    @SerializedName("group_owner_sec_uid")
    public final String LJIILJJIL = "";

    @SerializedName("next_cursor")
    public Long LJIIZILJ = 0L;

    public int LIZJ() {
        return 50;
    }

    public int LJIJ() {
        return 1;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIL;
    }

    public final Long LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LJIILIIL;
    }

    public final String LJIIJ() {
        return this.LJIILJJIL;
    }

    public final String LJIIJJI() {
        return this.LJIIJJI;
    }

    public final String LJIIL() {
        return this.LIZJ;
    }

    public final Integer LJIILIIL() {
        return this.LJ;
    }

    public final String LJIILJJIL() {
        return this.LJII;
    }

    public final String LJIILLIIL() {
        return this.LIZIZ;
    }

    public final Integer LJIIZILJ() {
        return this.LIZLLL;
    }

    public final boolean LJIJI() {
        Integer num = this.LJ;
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public final boolean LJIJJ() {
        Integer num = this.LJ;
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public final String LJIILL() {
        LinkedList linkedList = new LinkedList();
        if (C1748690vUu.LIZIZ(this.LJI)) {
            List<String> list = this.LJI;
            Intrinsics.checkNotNull(list);
            linkedList.addAll(list);
        }
        while (linkedList.size() > 3) {
            linkedList.removeLast();
        }
        Iterator it = linkedList.iterator();
        String strRelease = "";
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z) {
                strRelease = str;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(',');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            z = false;
        }
        return strRelease;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iIntValue;
        int iIntValue2;
        Long l = this.LIZ;
        int iHashCode4 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer num = this.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i4 = (i3 + iIntValue) * 31;
        Integer num2 = this.LJ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i5 = (i4 + iIntValue2) * 31;
        String str3 = this.LJFF;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return i5 + iHashCode4;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinStatus ");
        sb.append(this.LJ);
        sb.append(" groupId ");
        sb.append(this.LIZ);
        sb.append(" name ");
        sb.append(this.LIZIZ);
        sb.append(" numberCount ");
        sb.append(this.LIZLLL);
        sb.append(" joinStatus ");
        sb.append(this.LJ);
        sb.append(" entryLimit ");
        sb.append(this.LJFF);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public final void LJIL(Integer num) {
        this.LJ = num;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return super.equals(obj);
        }
        if (obj instanceof OtherPublicGroup) {
            return Intrinsics.areEqual(((OtherPublicGroup) obj).LIZ, this.LIZ);
        }
        return false;
    }

    public final void LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1839270xr0.LIZIZ.LJIIIIZZ(context, this.LIZ, z, null);
    }

    public Map<String, String> LIZIZ(String str, String str2) {
        int iIntValue;
        Long longOrNull;
        String str3;
        Integer intOrNull;
        Map<String, String> map = IMGroupJoinSourceConvertMap.LIZ;
        if (str != null && (str3 = (String) ((Map) IMGroupJoinSourceConvertMap.LIZIZ.getValue()).get(str)) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 14;
        }
        if (str2 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        } else {
            longOrNull = null;
        }
        return C1836420xmP.LIZ(iIntValue, NullableExtensionsKt.LIZIZ(longOrNull), null);
    }

    public final boolean LJIJJLI(C1836600xmh params, Function2<? super C1835810xlQ, ? super CheckMsgInfo, Unit> callback) throws JSONException {
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.LJFF == -1) {
            callback.invoke(null, null);
            return false;
        }
        Integer num2 = this.LJ;
        if (num2 != null && num2.intValue() == 3) {
            LIZ(params.LIZ, params.LIZIZ);
            callback.invoke(null, null);
            return false;
        }
        Integer num3 = this.LJ;
        if ((num3 != null && num3.intValue() == 1) || ((num = this.LJ) != null && num.intValue() == 2)) {
            Map<String, String> mapLIZIZ = LIZIZ(params.LIZLLL, params.LJ);
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(String.valueOf(this.LIZ));
            addGroupMemberParams.LIZ(mapLIZIZ);
            addGroupMemberParams.LJII("OtherPublicGroup");
            String str = params.LIZJ;
            if (str == null) {
                str = "";
            }
            addGroupMemberParams.LJI(str);
            ((JSONObject) addGroupMemberParams.LJFF.getValue()).put("group_reserve_v2_ab", "2");
            addGroupMemberParams.LIZIZ(params.LJI);
            addGroupMemberParams.LJII = new ALambdaS920S0100000_36(callback, (Function2<? super C1835810xlQ, ? super CheckMsgInfo, Unit>) 165);
            interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
            return true;
        }
        callback.invoke(null, null);
        return false;
    }
}
