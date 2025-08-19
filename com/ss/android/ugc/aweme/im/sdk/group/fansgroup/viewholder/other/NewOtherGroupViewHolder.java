package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other;

import X.C1435605ct;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1836900xnB;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NewOtherGroupViewHolder extends C1435605ct {
    public static final /* synthetic */ int l = 0;
    public final Context d;
    public final RemoteImageView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final DuxButton j;
    public final Lazy k;

    public final OtherPublicGroupViewModel o2() {
        return (OtherPublicGroupViewModel) this.k.getValue();
    }

    @Override // X.C1435605ct
    public final void l2() {
        OtherPublicGroup otherPublicGroup;
        Long lLJIIIIZZ;
        OtherPublicGroupViewModel otherPublicGroupViewModelO2 = o2();
        if (otherPublicGroupViewModelO2 != null) {
            Object obj = this.a;
            if ((obj instanceof OtherPublicGroup) && (otherPublicGroup = (OtherPublicGroup) obj) != null && (lLJIIIIZZ = otherPublicGroup.LJIIIIZZ()) != null) {
                long jLongValue = lLJIIIIZZ.longValue();
                if (jLongValue != -1 && !((Set) otherPublicGroupViewModelO2.C.getValue()).contains(Long.valueOf(jLongValue))) {
                    ((Set) otherPublicGroupViewModelO2.C.getValue()).add(Long.valueOf(jLongValue));
                    String str = otherPublicGroupViewModelO2.d;
                    String strValueOf = String.valueOf(jLongValue);
                    int i = otherPublicGroupViewModelO2.c;
                    String str2 = otherPublicGroupViewModelO2.i;
                    HashMap map = new HashMap();
                    map.put("enter_from", "others_fan_group_list");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("");
                    map.put("follow_status", StringBuilderCache.release(sb));
                    map.put("group_id", strValueOf);
                    map.put("author_id", str);
                    if (!"".equals(str2)) {
                        map.put("enter_method", str2);
                    }
                    C1866710yZG.LJFF("im_group_full_show", map);
                }
            }
        }
    }

    @Override // X.C1435605ct
    public final void onAttachedToWindow() throws NumberFormatException {
        OtherPublicGroup otherPublicGroup;
        Long lLJIIIIZZ;
        String string;
        OtherPublicGroup otherPublicGroup2;
        String strLJIIIZ;
        String strLJ;
        String strLJIIJJI;
        String strLJII;
        String string2;
        String strLJIILLIIL;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> map;
        String str5;
        String str6;
        String str7;
        OtherPublicGroup otherPublicGroup3;
        OtherPublicGroup otherPublicGroup4;
        Integer numLJIIZILJ;
        OtherPublicGroup otherPublicGroup5;
        OtherPublicGroup otherPublicGroup6;
        OtherPublicGroup otherPublicGroup7;
        Set set;
        Set set2;
        OtherPublicGroup otherPublicGroup8;
        Long lLJIIIIZZ2;
        int iIntValue;
        int i;
        String str8;
        OtherPublicGroupViewModel otherPublicGroupViewModelO2 = o2();
        String str9 = null;
        if (otherPublicGroupViewModelO2 != null) {
            Object obj = this.a;
            if ((obj instanceof OtherPublicGroup) && (otherPublicGroup8 = (OtherPublicGroup) obj) != null && (lLJIIIIZZ2 = otherPublicGroup8.LJIIIIZZ()) != null) {
                lLJIIIIZZ2.longValue();
                if (!CollectionsKt___CollectionsKt.contains((Set) otherPublicGroupViewModelO2.B.getValue(), otherPublicGroup8.LJIIIIZZ())) {
                    Set set3 = (Set) otherPublicGroupViewModelO2.B.getValue();
                    Long lLJIIIIZZ3 = otherPublicGroup8.LJIIIIZZ();
                    Intrinsics.checkNotNull(lLJIIIIZZ3);
                    set3.add(lLJIIIIZZ3);
                    String groupId = String.valueOf(otherPublicGroup8.LJIIIIZZ());
                    Integer numLJIIZILJ2 = otherPublicGroup8.LJIIZILJ();
                    if (numLJIIZILJ2 != null) {
                        iIntValue = numLJIIZILJ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String tag = otherPublicGroup8.LJIILL();
                    String enterFrom = otherPublicGroupViewModelO2.h;
                    String enterMethod = otherPublicGroupViewModelO2.i;
                    String strLJFF = otherPublicGroup8.LJFF();
                    if (strLJFF != null) {
                        i = Integer.parseInt(strLJFF);
                    } else {
                        i = 0;
                    }
                    if (otherPublicGroup8.LJIJJ()) {
                        str8 = "full";
                    } else {
                        str8 = "open";
                    }
                    String str10 = C1848800y6N.LIZ;
                    Intrinsics.checkNotNullParameter(groupId, "groupId");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("group_id", groupId);
                    c1849320y7D.LJJIFFI("enter_from", enterFrom);
                    c1849320y7D.LJJIFFI("enter_method", enterMethod);
                    c1849320y7D.LJIL(iIntValue, "member_cnt");
                    c1849320y7D.LJJIFFI("tag", tag);
                    c1849320y7D.LJIL(i, "group_create_type");
                    c1849320y7D.LJJIFFI("group_status", str8);
                    C1866710yZG.LJFF("show_join_group_card", c1849320y7D.builder());
                }
            }
        }
        Object obj2 = this.a;
        if ((obj2 instanceof OtherPublicGroup) && (otherPublicGroup = (OtherPublicGroup) obj2) != null && (lLJIIIIZZ = otherPublicGroup.LJIIIIZZ()) != null && (string = lLJIIIIZZ.toString()) != null) {
            OtherPublicGroupViewModel otherPublicGroupViewModelO22 = o2();
            if (otherPublicGroupViewModelO22 != null && (set2 = (Set) otherPublicGroupViewModelO22.D.getValue()) != null && set2.contains(string)) {
                return;
            }
            OtherPublicGroupViewModel otherPublicGroupViewModelO23 = o2();
            if (otherPublicGroupViewModelO23 != null && (set = (Set) otherPublicGroupViewModelO23.D.getValue()) != null) {
                set.add(string);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("conversation_id", string);
            Object obj3 = this.a;
            if (obj3 instanceof OtherPublicGroup) {
                otherPublicGroup2 = (OtherPublicGroup) obj3;
            } else {
                otherPublicGroup2 = null;
            }
            String str11 = "";
            if (otherPublicGroup2 == null || (strLJIIIZ = otherPublicGroup2.LJIIIZ()) == null) {
                strLJIIIZ = "";
            }
            linkedHashMap.put("group_owner_user_id", strLJIIIZ);
            Object obj4 = this.a;
            if (!(obj4 instanceof OtherPublicGroup) || (otherPublicGroup7 = (OtherPublicGroup) obj4) == null || (strLJ = otherPublicGroup7.LJ()) == null) {
                strLJ = "";
            }
            linkedHashMap.put("group_category", strLJ);
            Object obj5 = this.a;
            if (!(obj5 instanceof OtherPublicGroup) || (otherPublicGroup6 = (OtherPublicGroup) obj5) == null || (strLJIIJJI = otherPublicGroup6.LJIIJJI()) == null) {
                strLJIIJJI = "";
            }
            linkedHashMap.put("group_create_type_new", strLJIIJJI);
            Object obj6 = this.a;
            if (!(obj6 instanceof OtherPublicGroup) || (otherPublicGroup5 = (OtherPublicGroup) obj6) == null || (strLJII = otherPublicGroup5.LJII()) == null) {
                strLJII = "";
            }
            linkedHashMap.put("group_threshold", strLJII);
            Object obj7 = this.a;
            if (!(obj7 instanceof OtherPublicGroup) || (otherPublicGroup4 = (OtherPublicGroup) obj7) == null || (numLJIIZILJ = otherPublicGroup4.LJIIZILJ()) == null || (string2 = numLJIIZILJ.toString()) == null) {
                string2 = "";
            }
            linkedHashMap.put("group_user_cnt", string2);
            Object obj8 = this.a;
            if (!(obj8 instanceof OtherPublicGroup) || (otherPublicGroup3 = (OtherPublicGroup) obj8) == null || (strLJIILLIIL = otherPublicGroup3.LJIILLIIL()) == null) {
                strLJIILLIIL = "";
            }
            linkedHashMap.put("group_name", strLJIILLIIL);
            OtherPublicGroupViewModel otherPublicGroupViewModelO24 = o2();
            if (otherPublicGroupViewModelO24 != null) {
                str = otherPublicGroupViewModelO24.l;
            } else {
                str = null;
            }
            if (C1748690vUu.LIZ(str)) {
                OtherPublicGroupViewModel otherPublicGroupViewModelO25 = o2();
                if (otherPublicGroupViewModelO25 == null || (str7 = otherPublicGroupViewModelO25.l) == null) {
                    str7 = "";
                }
                linkedHashMap.put("previous_page", str7);
            }
            OtherPublicGroupViewModel otherPublicGroupViewModelO26 = o2();
            if (otherPublicGroupViewModelO26 != null) {
                str2 = otherPublicGroupViewModelO26.f10721m;
            } else {
                str2 = null;
            }
            if (C1748690vUu.LIZ(str2)) {
                OtherPublicGroupViewModel otherPublicGroupViewModelO27 = o2();
                if (otherPublicGroupViewModelO27 == null || (str6 = otherPublicGroupViewModelO27.f10721m) == null) {
                    str6 = "";
                }
                linkedHashMap.put("last_group_id", str6);
            }
            OtherPublicGroupViewModel otherPublicGroupViewModelO28 = o2();
            if (otherPublicGroupViewModelO28 != null) {
                str9 = otherPublicGroupViewModelO28.o;
            }
            if (C1748690vUu.LIZ(str9)) {
                OtherPublicGroupViewModel otherPublicGroupViewModelO29 = o2();
                if (otherPublicGroupViewModelO29 == null || (str5 = otherPublicGroupViewModelO29.o) == null) {
                    str5 = "";
                }
                linkedHashMap.put("room_id", str5);
            }
            OtherPublicGroupViewModel otherPublicGroupViewModelO210 = o2();
            if (otherPublicGroupViewModelO210 != null && (map = otherPublicGroupViewModelO210.H) != null) {
                linkedHashMap.putAll(map);
            }
            InterfaceC1836900xnB interfaceC1836900xnBLIZIZ = C1838840xqJ.LIZIZ.LIZIZ();
            OtherPublicGroupViewModel otherPublicGroupViewModelO211 = o2();
            if (otherPublicGroupViewModelO211 == null || (str3 = otherPublicGroupViewModelO211.k) == null) {
                str3 = "";
            }
            OtherPublicGroupViewModel otherPublicGroupViewModelO212 = o2();
            if (otherPublicGroupViewModelO212 != null && (str4 = otherPublicGroupViewModelO212.j) != null) {
                str11 = str4;
            }
            interfaceC1836900xnBLIZIZ.LIZ(str3, str11, linkedHashMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOtherGroupViewHolder(View view, Context context) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9z);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w5u);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dw_res_0x7f0ab8a5);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2de_res_0x7f0ab893);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dg_res_0x7f0ab895);
        this.j = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nu4);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 303));
    }

    @Override // X.C1435605ct
    public final void h2(int i, OtherPublicGroup otherPublicGroup) {
        this.a = otherPublicGroup;
        this.b = i;
        DuxButton joinBtn = this.j;
        Intrinsics.checkNotNullExpressionValue(joinBtn, "joinBtn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(joinBtn, new ACListenerS40S0100000_2(this, 2768));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 2769));
        if (otherPublicGroup != null) {
            String strLJIIL = otherPublicGroup.LJIIL();
            RemoteImageView avatar = this.e;
            Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
            C1435605ct.j2(avatar, strLJIIL);
            DuxTextView duxTextView = this.f;
            String strLJIILLIIL = otherPublicGroup.LJIILLIIL();
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            duxTextView.setText(strLJIILLIIL);
            this.g.setText(this.itemView.getContext().getString(R.string.__res_0x7f11414d, otherPublicGroup.LJIIZILJ()));
            if (TextUtils.isEmpty(otherPublicGroup.LJI())) {
                this.h.setVisibility(8);
            } else {
                this.h.setVisibility(0);
                this.h.setText(otherPublicGroup.LJI());
            }
            if (TextUtils.isEmpty(otherPublicGroup.LIZLLL())) {
                this.i.setVisibility(8);
            } else {
                this.i.setVisibility(0);
                this.i.setText(this.itemView.getContext().getString(R.string.__res_0x7f113df5, otherPublicGroup.LIZLLL()));
            }
            DuxButton joinBtn2 = this.j;
            Intrinsics.checkNotNullExpressionValue(joinBtn2, "joinBtn");
            k2(otherPublicGroup, joinBtn2);
        }
    }
}
