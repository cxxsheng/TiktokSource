package com.ss.android.ugc.aweme.share.action;

import X.AbstractC20671015nt;
import X.C1093370eRw;
import X.C1094360eTX;
import X.C19914512pA;
import X.C20648215kD;
import X.C20648415kF;
import X.C20662215mT;
import X.C20671215nv;
import X.C21692819oJ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastLocation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class LinkSharePlatformAction extends BaseCopyAction {
    public static final Lazy<Map<String, String>> h = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(591));
    public final int c;
    public final SharePackage d;
    public final C20662215mT e;
    public final ShareLinkParams f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return this.f.LIZIZ(this.d);
    }

    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f.LJI(this.d, null);
        CrashlyticsWrapper.log(4, "LinkSharePlatformAction", "first visible to user");
    }

    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void execute(Context context, SharePackage sharePackage) {
        String strLJFF;
        Function1<? super AbstractC20671015nt, Unit> function1;
        Function1<? super AbstractC20671015nt, Unit> function12;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20648215kD c20648215kD = new C20648215kD(this.c);
        DuxToastLocation duxToastLocation = null;
        C20648215kD.LJ(c20648215kD, "share_link_click_button", null, 6);
        boolean z = true;
        if (this.f.LIZJ(context, sharePackage, true)) {
            C20648215kD.LIZIZ(c20648215kD, "share_link_check_valid", null, 6);
            CrashlyticsWrapper.log(4, "LinkSharePlatformAction", "intercepted by shareLinkParams, return.");
            C20648415kF.LIZJ(this.c, System.currentTimeMillis() - jCurrentTimeMillis, "link_intercept", "link");
            C20662215mT c20662215mT = this.e;
            if (c20662215mT != null && (function12 = c20662215mT.LIZLLL) != null) {
                function12.invoke(new AbstractC20671015nt() { // from class: X.15nu
                });
                return;
            }
            return;
        }
        String strLJIILIIL = this.f.LJIILIIL(sharePackage);
        if (strLJIILIIL.length() == 0) {
            DuxToast.showToast(context, R.string.__res_0x7f118101, (Drawable) null);
            C20648215kD.LIZIZ(c20648215kD, "share_link_check_valid", null, 6);
            C20648415kF.LIZJ(this.c, System.currentTimeMillis() - jCurrentTimeMillis, "link_invalid", "link");
            C20662215mT c20662215mT2 = this.e;
            if (c20662215mT2 != null && (function1 = c20662215mT2.LIZLLL) != null) {
                function1.invoke(new AbstractC20671015nt() { // from class: X.15nu
                });
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        int i = sharePackage.getExtras().getInt("schema_type");
        if (i == 0) {
            i = this.c;
        }
        map.put("schema_type", Integer.valueOf(i));
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        map.put("object_id", sharePackage.getIdentifier());
        map.put("click_area", key());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj = sharePackage.getExtras().get("panel_name");
        if (obj == null) {
            obj = "share_3row_panel";
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        this.f.LJ(sharePackage, this.e);
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        C20671215nv c20671215nv = new C20671215nv();
        c20671215nv.LIZ = strLJIILIIL;
        int i2 = this.c;
        c20671215nv.LJFF = i2;
        String desc = C21692819oJ.LIZ(i2, this.f.LJIIJJI(sharePackage));
        Intrinsics.checkNotNullParameter(desc, "desc");
        c20671215nv.LJIIIIZZ = desc;
        c20671215nv.LJIILL = C21692819oJ.LIZJ(this.c);
        HashMap<String, String> activityInfo = this.f.LJIIIZ(sharePackage);
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        c20671215nv.LIZIZ = activityInfo;
        HashMap<String, String> extraParams = this.f.LJIIL(sharePackage);
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        c20671215nv.LIZJ = extraParams;
        c20671215nv.LJIIL = this.f.LJIILJJIL(sharePackage);
        String belong = this.f.LJIIJ(sharePackage);
        Intrinsics.checkNotNullParameter(belong, "belong");
        c20671215nv.LIZLLL = belong;
        if (!this.f.LJIIIIZZ() || !this.g) {
            z = false;
        }
        c20671215nv.LJIILIIL = z;
        DuxToastLocation duxToastLocationLJIIZILJ = this.f.LJIIZILJ();
        if (duxToastLocationLJIIZILJ != null) {
            duxToastLocation = duxToastLocationLJIIZILJ;
        }
        c20671215nv.LJIILJJIL = duxToastLocation;
        c20671215nv.LJIIIZ = this.f.LJIILLIIL();
        c20671215nv.LJIIJ = this.f.LJIILL();
        c20671215nv.LJIILLIIL = sharePackage.getIdentifier();
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c20671215nv.LIZ(string2);
        if (c20671215nv.LJFF == 4 && (strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF()) != null) {
            Map<String, String> extraKey = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_share_ext", strLJFF));
            Intrinsics.checkNotNullParameter(extraKey, "extraKey");
            c20671215nv.LJ = extraKey;
        }
        iShareUtilServiceLJJJLIIL.LJJIIJ(new ShareLinkConfig(c20671215nv), context, new ALambdaS515S0200000_42(sharePackage, this, 84));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSharePlatformAction(int i, SharePackage sharePackage, C20662215mT c20662215mT, ShareLinkParams shareLinkParams) {
        super(i, "", true);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.c = i;
        this.d = sharePackage;
        this.e = c20662215mT;
        if (shareLinkParams == null && (shareLinkParams = C1094360eTX.LIZ(i)) == null) {
            shareLinkParams = new ShareLinkParams();
        }
        this.f = shareLinkParams;
        this.g = true;
    }
}
