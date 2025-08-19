package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1838840xqJ;
import X.C1838980xqX;
import X.C1840170xsS;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.im.sdk.service.ImF2fServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.service.IIMF2fService;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes31.dex */
public final class F2fCreateGroupEntranceV2 extends BaseCreateGroupEntrance {
    public String subTitle;
    public String title;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public String getSubTitle() {
        return this.subTitle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public String getTitle() {
        return this.title;
    }

    public F2fCreateGroupEntranceV2() {
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        this.title = c1838840xqJ.create().LJIILL();
        this.subTitle = c1838840xqJ.create().LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void cellClick(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        Context context;
        ContactParams contactParams;
        String str;
        String str2;
        C1838980xqX pageInfo;
        String str3;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        C1840170xsS pageData;
        if (view != null && (context = view.getContext()) != null) {
            if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null) {
                contactParams = pageData.LIZ.r;
            } else {
                contactParams = null;
            }
            String str4 = "";
            if (contactParams == null || (map2 = contactParams.LJIIJJI) == null || (str = map2.get("enter_from")) == null) {
                str = "";
            }
            if (contactParams == null || (map = contactParams.LJIIJJI) == null || (str2 = map.get("enter_method")) == null) {
                str2 = "";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_method", str2);
            c1849320y7D.LJJIFFI("enter_from", str);
            C1866710yZG.LJFF("group_face_to_face_click", c1849320y7D.builder());
            IIMF2fService iIMF2fServiceLIZJ = ImF2fServiceImpl.LIZJ();
            Pair[] pairArr = new Pair[1];
            if (interfaceC1838970xqW != null && (pageInfo = interfaceC1838970xqW.getPageInfo()) != null && (str3 = pageInfo.LIZ.W) != null) {
                str4 = str3;
            }
            pairArr[0] = TuplesKt.to(UserBox.TYPE, str4);
            iIMF2fServiceLIZJ.LIZ(context, "im_create_group", str, str2, MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }
}
