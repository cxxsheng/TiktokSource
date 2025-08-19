package com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel;

import X.AbstractC1081430e8g;
import X.AbstractC1082920eB5;
import X.C1035600cwl;
import X.C1067900dmr;
import X.C1069100don;
import X.C1069150dos;
import X.C1070030dqI;
import X.C1081130e8C;
import X.C1082430eAI;
import X.C1082940eB7;
import X.C1086920eHX;
import X.C1089840eMF;
import X.C1091320eOd;
import X.C1295080jhH;
import X.C20647415k5;
import X.C689430QuI;
import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSharePanelEnableBigEmoji;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.share.api.abtest.SharePanelHeightOptimizeExp;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SharePanelModelSimpleNew extends AbstractC1081430e8g {
    public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"users", "channels", "actions"});
    public final Map<ChannelKey, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ChannelKey.douPlus, Integer.valueOf(ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey())));

    @Override // X.AbstractC1081430e8g
    public final List<String> LJI() {
        return this.LIZ;
    }

    public static VisualMode LJIIIZ(C1086920eHX c1086920eHX) {
        c1086920eHX.getClass();
        if (TiktokSkinHelper.isNightMode()) {
            return VisualMode.night;
        }
        return VisualMode.light;
    }

    public final int LJIIJ(boolean z) {
        boolean z2;
        if (!z) {
            return C689430QuI.LIZ(133);
        }
        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
        if (c20647415k5.enableElderMode()) {
            return C689430QuI.LIZ(157);
        }
        float bigFontScale = c20647415k5.getBigFontScale();
        if (bigFontScale == 1.15f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (c20647415k5.LIZ()) {
                if (ABIMSharePanelEnableBigEmoji.LIZ()) {
                    return C689430QuI.LIZ(125);
                }
                return C689430QuI.LIZ(108);
            }
            return C689430QuI.LIZ(144);
        }
        if (bigFontScale == 1.3f) {
            return C689430QuI.LIZ(145);
        }
        if (c20647415k5.LIZ()) {
            if (ABIMSharePanelEnableBigEmoji.LIZ()) {
                return C689430QuI.LIZ(125);
            }
            return C689430QuI.LIZ(105);
        }
        return C689430QuI.LIZ(133);
    }

    @Override // X.AbstractC1081430e8g
    public final SharePanelModel LIZJ(C1086920eHX config) {
        List listLJ;
        AbstractC1082920eB5 abstractC1082920eB5;
        int i;
        boolean z;
        C1067900dmr c1067900dmr;
        C1082940eB7 c1082940eB7;
        Intrinsics.checkNotNullParameter(config, "config");
        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
        final boolean zEnable = c20647415k5.enable();
        C1069150dos c1069150dos = new C1069150dos(new ModelWithSocialPresenter(false), zEnable, 1);
        C1069100don c1069100don = new C1069100don(R.layout.__res_0x7f0d3374, new C1035600cwl(), false, 10);
        final C1082430eAI c1082430eAI = new C1082430eAI(config);
        c1069100don.LJII(-1, new SharePanelModel(c1082430eAI, zEnable) { // from class: X.0e88
            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJI(int i2, ShareChannelModel channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                return this;
            }

            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJII(int i2, SharePanelModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return this;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(R.layout.__res_0x7f0d33df, c1082430eAI, zEnable);
                Intrinsics.checkNotNullParameter(c1082430eAI, "presenter");
            }
        });
        final C1089840eMF c1089840eMF = new C1089840eMF(new ALambdaS908S0100000_24(c1069150dos, 639));
        c1069150dos.LJII(R.id.yof, new SharePanelModel(c1089840eMF, zEnable) { // from class: X.0e8q
            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJI(int i2, ShareChannelModel channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                return this;
            }

            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJII(int i2, SharePanelModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return this;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(R.layout.__res_0x7f0d33c4, c1089840eMF, zEnable);
                Intrinsics.checkNotNullParameter(c1089840eMF, "presenter");
            }
        });
        c1069150dos.o = true;
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
        boolean z2 = config.LIZJ;
        List<ShareChannelModel> arrayList = config.LJIIZILJ.get("users");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        List<ShareChannelModel> listLJFF = AbstractC1081430e8g.LJFF("users", arrayList, z2);
        if (experimentService.LJZ() && !experimentService.LJLLI(config.LJIILIIL)) {
            boolean z3 = config.LIZJ;
            List<ShareChannelModel> arrayList2 = config.LJIIZILJ.get("channels");
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            listLJ = AbstractC1081430e8g.LJFF("channels", arrayList2, z3);
        } else {
            boolean z4 = config.LIZJ;
            List<ShareChannelModel> arrayList3 = config.LJIIZILJ.get("channels");
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
            }
            listLJ = AbstractC1081430e8g.LJ(arrayList3, z4);
        }
        SocialCoreModel socialCoreModel = config.LJIJ;
        Aweme awemeLJIIIIZZ = null;
        if (socialCoreModel != null) {
            abstractC1082920eB5 = socialCoreModel.p;
        } else {
            abstractC1082920eB5 = null;
        }
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
        }
        String string = config.LJFF.getExtras().getString("schema_type");
        if (string == null || string.length() == 0) {
            if (awemeLJIIIIZZ != null && awemeLJIIIIZZ.getAwemeType() == 68) {
                i = 37;
            } else {
                i = 1;
            }
            config.LJFF.getExtras().putString("schema_type", String.valueOf(i));
        }
        config.LJFF.getExtras().putString("panel_name", "share_2row_panel");
        ShareSettings shareSettings = C1295080jhH.LIZJ().c;
        if (shareSettings != null && shareSettings.LJJLJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<ShareChannelModel> arrayList4 = config.LJIIZILJ.get("actions");
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
            }
            List listLJ2 = AbstractC1081430e8g.LJ(arrayList4, false);
            if (!listLJ2.isEmpty()) {
                C1081130e8C c1081130e8C = new C1081130e8C(R.layout.__res_0x7f0d338f, new ScrollPresenter() { // from class: X.0e8o
                    @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
                    public final void V(RecyclerView recycleView) {
                        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                        C20647315k4.LIZLLL(recycleView, null, null, Integer.valueOf(this.e.LJIIJ(zEnable)), false);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                    }

                    @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
                    public final void T(SharePanelModel model, C1081130e8C qModel, RecyclerView recycleView) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(qModel, "qModel");
                        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                        recycleView.addItemDecoration(new C2245508kE(C689430QuI.LIZ(12)));
                    }
                }, new C1067900dmr(10, 16, 6, 10), zEnable);
                AbstractC1081430e8g.LIZ(listLJ2, c1081130e8C, LJIIIZ(config), ChannelUiKey.COMMON_FULL_TYPE.getKey(), this.LIZIZ);
                c1069100don.LJII(-1, c1081130e8C);
            }
        }
        if (!listLJ.isEmpty()) {
            final int iLJIIJ = LJIIJ(zEnable);
            ScrollPresenter scrollPresenter = new ScrollPresenter() { // from class: X.0e8n
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
                public final void V(RecyclerView recycleView) {
                    Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                    C20647315k4.LIZLLL(recycleView, null, null, Integer.valueOf(iLJIIJ), false);
                }

                @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
                public final void T(SharePanelModel model, C1081130e8C qModel, RecyclerView recycleView) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(qModel, "qModel");
                    Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                    if (C20647415k5.LIZIZ.LIZ()) {
                        recycleView.addItemDecoration(new C2245508kE(C689430QuI.LIZ(6)));
                    } else {
                        recycleView.addItemDecoration(new C2245508kE(C689430QuI.LIZ(12)));
                    }
                }
            };
            if (c20647415k5.LIZ()) {
                c1067900dmr = new C1067900dmr(10, 12, 6, 12);
            } else if (((Number) SharePanelHeightOptimizeExp.LIZ.getValue()).intValue() == 1) {
                c1067900dmr = new C1067900dmr(10, 28, 6, 16);
            } else {
                c1067900dmr = new C1067900dmr(10, 14, 6, 16);
            }
            C1081130e8C c1081130e8C2 = new C1081130e8C(R.layout.__res_0x7f0d338f, scrollPresenter, c1067900dmr, zEnable);
            c1069150dos.p = iLJIIJ;
            if (!listLJFF.isEmpty()) {
                LJIIIIZZ(listLJFF, c1081130e8C2, LJIIIZ(config), ChannelUiKey.COMMON_FULL_TYPE.getKey());
            }
            AbstractC1081430e8g.LIZ(listLJ, c1081130e8C2, LJIIIZ(config), ChannelUiKey.COMMON_FILLED_TYPE_56.getKey(), this.LIZIZ);
            c1069100don.LJII(-1, c1081130e8C2);
        }
        AwemeShareMobHelper.LIZ("share_2row_panel", listLJFF, false, listLJ, config.LJIILIIL);
        c1069150dos.LJII(R.id.share_container, c1069100don);
        ILongPressPanelService iLongPressPanelService = C1091320eOd.LIZ;
        if (iLongPressPanelService.LIZJ(config.LJIIJJI)) {
            c1069150dos.LJII(R.id.zlx, new C1070030dqI(zEnable));
            iLongPressPanelService.LJI();
        }
        return c1069150dos;
    }

    @Override // X.AbstractC1081430e8g
    public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(activity, fragment, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, false), true);
        commonShareDialogPanel.init(model, 3);
        return commonShareDialogPanel;
    }
}
