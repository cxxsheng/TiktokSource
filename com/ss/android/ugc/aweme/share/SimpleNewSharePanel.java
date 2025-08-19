package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1084170eD6;
import X.C1086920eHX;
import X.C1087030eHi;
import X.C1091770ePM;
import X.C1091800ePP;
import X.C1093370eRw;
import X.C2256571DDw;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SimpleNewSharePanel {
    public final C1091800ePP LIZ;
    public final Function1<C1086920eHX, SharePanelModel> LIZIZ;
    public final C1086920eHX LIZJ;
    public final int LIZLLL;
    public final Activity LJ;

    public final void LIZ(Function1<? super Dialog, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        SharePanelModel sharePanelModelInvoke = this.LIZIZ.invoke(this.LIZJ);
        sharePanelModelInvoke.l = this.LIZ;
        C1086920eHX c1086920eHX = this.LIZJ;
        Intrinsics.checkNotNullParameter(c1086920eHX, "<set-?>");
        sharePanelModelInvoke.n = c1086920eHX;
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(this.LJ, null, this.LIZLLL, false);
        commonShareDialogPanel.needNotSlideDismiss();
        commonShareDialogPanel.init(sharePanelModelInvoke, 3);
        AbsFragmentInfer absFragmentInfer = new AbsFragmentInfer();
        absFragmentInfer.setDialog(commonShareDialogPanel);
        absFragmentInfer.setIsNeedCloseByConfigChange(C2256571DDw.LIZIZ.LJIILL(commonShareDialogPanel));
        Activity activity = this.LJ;
        ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(this, (SimpleNewSharePanel) cb, (Function1<? super Dialog, Unit>) 145);
        Intrinsics.checkNotNullParameter(activity, "activity");
        absFragmentInfer.init(activity, null, new ALambdaS497S0200000_24(absFragmentInfer, (AbsFragmentInfer) aLambdaS497S0200000_24, (Function1<? super Dialog, Unit>) 144));
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        absFragmentInfer.show(supportFragmentManager, "SHARE_PANEL");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0doj, X.0eB5, X.0ePP] */
    public SimpleNewSharePanel(final C1091770ePM builder) {
        IIMService iIMServiceLJIILLIIL;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ?? r4 = new AbstractC1082920eB5(builder) { // from class: X.0ePP
            public final String LJII;
            public final int LJIIIIZZ;
            public String LJIIIZ;

            @Override // X.AbstractC1082920eB5
            public final String LJ() {
                return this.LJII;
            }

            @Override // X.AbstractC1082920eB5
            public final String LJFF() {
                return this.LJIIIZ;
            }

            @Override // X.AbstractC1082920eB5
            public final int LJI() {
                return this.LJIIIIZZ;
            }

            @Override // X.AbstractC1082920eB5
            public final void LJII(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LJIIIZ = str;
            }

            {
                this.LJII = builder.LIZLLL;
                this.LJIIIIZZ = builder.LJ;
                this.LJIIIZ = builder.LJFF;
            }
        };
        SharePackage sharePackage = builder.LIZIZ;
        Intrinsics.checkNotNullParameter(sharePackage, "<set-?>");
        r4.LIZIZ = sharePackage;
        InterfaceC1084240eDD interfaceC1084240eDD = builder.LIZJ.LJIIJJI;
        if (interfaceC1084240eDD != null) {
            r4.LJI = new C1084170eD6(interfaceC1084240eDD, builder.LIZIZ, builder.LIZ);
        }
        this.LIZ = r4;
        HashMap map = new HashMap();
        map.put("schema_type", Integer.valueOf(builder.LJ));
        String string = builder.LIZIZ.getExtras().getString("enter_from");
        map.put("enter_from", string == null ? "" : string);
        C1093370eRw.LIZIZ(map);
        Iterator it = ((ArrayList) builder.LJIIIZ).iterator();
        while (it.hasNext()) {
            ShareChannelModel shareChannelModel = (ShareChannelModel) it.next();
            shareChannelModel.p = this.LIZ;
            shareChannelModel.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
            Activity activity = builder.LIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareChannelModel.LJIILJJIL((FragmentActivity) activity);
            if (shareChannelModel.LJI()) {
                C1087030eHi c1087030eHi = builder.LIZJ;
                c1087030eHi.getClass();
                List<ShareChannelModel> arrayList = (List) ((LinkedHashMap) c1087030eHi.LJIJJLI).get("users");
                arrayList = arrayList == null ? new ArrayList<>() : arrayList;
                arrayList.size();
                arrayList.add(arrayList.size(), shareChannelModel);
                c1087030eHi.LJIJJLI.put("users", arrayList);
            }
        }
        Iterator it2 = ((ArrayList) builder.LJIIIIZZ).iterator();
        while (it2.hasNext()) {
            ShareChannelModel shareChannelModel2 = (ShareChannelModel) it2.next();
            shareChannelModel2.p = this.LIZ;
            shareChannelModel2.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
            Activity activity2 = builder.LIZ;
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareChannelModel2.LJIILJJIL((FragmentActivity) activity2);
            if (!Intrinsics.areEqual(shareChannelModel2.LJIIJ().getValue(), ChannelKey.chat_merge.getValue()) || (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) == null || !iIMServiceLJIILLIIL.isImReduction()) {
                if (shareChannelModel2.LJI()) {
                    builder.LIZJ.LIZ(-1, shareChannelModel2);
                }
            }
        }
        C1087030eHi c1087030eHi2 = builder.LIZJ;
        c1087030eHi2.LJIIIZ = builder.LIZIZ;
        C1086920eHX c1086920eHXLJ = c1087030eHi2.LJ();
        SocialCoreModel socialCoreModel = new SocialCoreModel();
        socialCoreModel.p = this.LIZ;
        socialCoreModel.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        Activity activity3 = builder.LIZ;
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        socialCoreModel.LJIILJJIL((FragmentActivity) activity3);
        c1086920eHXLJ.LJIJ = socialCoreModel;
        this.LIZJ = c1086920eHXLJ;
        Function1 function1 = builder.LJI;
        this.LIZIZ = function1 == null ? new ALambdaS908S0100000_24(this, 628) : function1;
        this.LJ = builder.LIZ;
        this.LIZLLL = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(builder.LJII, true);
    }
}
