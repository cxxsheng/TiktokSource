package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1838840xqJ;
import X.C1840170xsS;
import X.C1854550yFe;
import X.C1866710yZG;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.HashMap;

/* loaded from: classes31.dex */
public final class EnteredGroupListEntranceV2 extends BaseCreateGroupEntrance {
    public String title = C1838840xqJ.LIZIZ.create().LIZIZ();

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void cellClick(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        Context context;
        Activity activityLIZIZ;
        HashMap<String, String> map;
        C1840170xsS pageData;
        ContactParams contactParams;
        if (view != null && (context = view.getContext()) != null && (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) != null) {
            if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null) {
                map = contactParams.LJIIJJI;
            } else {
                map = null;
            }
            C1866710yZG.LJFF("my_groups_click", map);
            C1854550yFe.LIZJ = System.currentTimeMillis();
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(2, null);
            builderLIZ.setEnterMethod("");
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.f10894Y = -1;
            enterRelationParams.D = 224;
            C1838840xqJ.LIZIZ.create().LJ(activityLIZIZ, enterRelationParams);
        }
    }
}
