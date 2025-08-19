package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.C1084170eD6;
import X.C1086920eHX;
import X.C1087030eHi;
import X.C1091830ePS;
import X.C2256571DDw;
import X.InterfaceC1084240eDD;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommonSharePanel {
    public final C1091830ePS LIZ;
    public final Function1<C1086920eHX, SharePanelModel> LIZIZ;
    public final C1086920eHX LIZJ;
    public final int LIZLLL;
    public final Activity LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public static final class Builder {
        public final Activity LIZ;
        public final SharePackage LIZIZ;
        public final C1087030eHi LIZJ;
        public final String LIZLLL;
        public boolean LJ;
        public boolean LJFF;
        public int LJI;
        public final String LJII;
        public Function1<? super C1086920eHX, ? extends SharePanelModel> LJIIIIZZ;
        public final int LJIIIZ;
        public final List<ShareChannelModel> LJIIJ;
        public final List<ShareChannelModel> LJIIJJI;
        public boolean LJIIL;

        public final void setSchemaType(int i) {
            this.LJI = i;
        }

        public final void LIZ(ShareChannelModel channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            ((ArrayList) this.LJIIJ).add(channel);
        }

        public final void LIZIZ(InterfaceC1094210eTI channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            LIZ(new AdapterChannelModel(channel));
        }

        public final void LIZJ(List<? extends ShareChannelModel> channels) {
            Intrinsics.checkNotNullParameter(channels, "channels");
            Iterator<? extends ShareChannelModel> it = channels.iterator();
            while (it.hasNext()) {
                LIZ(it.next());
            }
        }

        public final void LIZLLL(SheetAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            ((ArrayList) this.LJIIJJI).add(new AdapterChannelModel(action));
        }

        public final void LJ(List<? extends ShareChannelModel> actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            for (ShareChannelModel action : actions) {
                Intrinsics.checkNotNullParameter(action, "action");
                ((ArrayList) this.LJIIJJI).add(action);
            }
        }

        public Builder(Activity activity, SharePackage sharePackage, C1087030eHi newConfigBuilder) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(newConfigBuilder, "newConfigBuilder");
            this.LIZ = activity;
            this.LIZIZ = sharePackage;
            this.LIZJ = newConfigBuilder;
            this.LIZLLL = "default";
            this.LJI = -1;
            this.LJII = "";
            this.LJIIIZ = R.style.__res_0x7f120718;
            this.LJIIJ = new ArrayList();
            this.LJIIJJI = new ArrayList();
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0doj, X.0eB5, X.0ePS] */
    public CommonSharePanel(final Builder builder) {
        IIMService iIMServiceLJIILLIIL;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ?? r4 = new AbstractC1082920eB5(builder) { // from class: X.0ePS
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
                this.LJIIIIZZ = builder.LJI;
                this.LJIIIZ = builder.LJII;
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
        Iterator it = ((ArrayList) builder.LJIIJ).iterator();
        while (it.hasNext()) {
            ShareChannelModel shareChannelModel = (ShareChannelModel) it.next();
            shareChannelModel.p = this.LIZ;
            if (!Intrinsics.areEqual(shareChannelModel.LJIIJ().getValue(), ChannelKey.chat_merge.getValue()) || (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) == null || !iIMServiceLJIILLIIL.isImReduction()) {
                if (shareChannelModel.LJI()) {
                    builder.LIZJ.LIZ(-1, shareChannelModel);
                }
            }
        }
        Iterator it2 = ((ArrayList) builder.LJIIJJI).iterator();
        while (it2.hasNext()) {
            ShareChannelModel shareChannelModel2 = (ShareChannelModel) it2.next();
            shareChannelModel2.p = this.LIZ;
            if (shareChannelModel2.LJI()) {
                builder.LIZJ.LIZJ(-1, shareChannelModel2);
            }
        }
        C1087030eHi c1087030eHi = builder.LIZJ;
        c1087030eHi.LJIIIZ = builder.LIZIZ;
        this.LIZJ = c1087030eHi.LJ();
        this.LJFF = builder.LJ;
        this.LJI = builder.LJIIL;
        Function1 function1 = builder.LJIIIIZZ;
        this.LIZIZ = function1 == null ? new ALambdaS497S0200000_24(this, builder, 141) : function1;
        this.LJ = builder.LIZ;
        this.LIZLLL = builder.LJIIIZ;
    }

    public final void LIZ(Function1<? super Dialog, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        SharePanelModel sharePanelModelInvoke = this.LIZIZ.invoke(this.LIZJ);
        sharePanelModelInvoke.l = this.LIZ;
        C1086920eHX c1086920eHX = this.LIZJ;
        Intrinsics.checkNotNullParameter(c1086920eHX, "<set-?>");
        sharePanelModelInvoke.n = c1086920eHX;
        if (this.LJFF) {
            Dialog dialogLJJJ = ShareUtilImpl.LJJJLIIL().LJJJ(this.LJ, R.style.__res_0x7f12073f, sharePanelModelInvoke);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJJJ);
            cb.invoke(dialogLJJJ);
            return;
        }
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(this.LJ, null, this.LIZLLL, false);
        if (!this.LJI) {
            commonShareDialogPanel.needNotSlideDismiss();
        }
        CommonShareDialogPanel.init$default(commonShareDialogPanel, sharePanelModelInvoke, 0, 2, null);
        AbsFragmentInfer absFragmentInfer = new AbsFragmentInfer();
        absFragmentInfer.setDialog(commonShareDialogPanel);
        absFragmentInfer.setIsNeedCloseByConfigChange(C2256571DDw.LIZIZ.LJIILL(commonShareDialogPanel));
        Activity activity = this.LJ;
        ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(this, (CommonSharePanel) cb, (Function1<? super Dialog, Unit>) 143);
        Intrinsics.checkNotNullParameter(activity, "activity");
        absFragmentInfer.init(activity, null, new ALambdaS497S0200000_24(absFragmentInfer, (AbsFragmentInfer) aLambdaS497S0200000_24, (Function1<? super Dialog, Unit>) 142));
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        absFragmentInfer.show(supportFragmentManager, "SHARE_PANEL");
    }
}
