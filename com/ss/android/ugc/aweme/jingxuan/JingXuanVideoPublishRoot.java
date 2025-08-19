package com.ss.android.ugc.aweme.jingxuan;

import X.C0GW1;
import X.C0L8U;
import X.C0QV0;
import X.C0SRB;
import X.C0T4D;
import X.C0T62;
import X.C0T63;
import X.C0T93;
import X.C0T95;
import X.C0T9A;
import X.C0T9B;
import X.C0TC3;
import X.C0TC7;
import X.C0TCG;
import X.C0TEJ;
import X.C0TEM;
import X.C0TFN;
import X.C0TFP;
import X.C0THA;
import X.C0TI6;
import X.C0TJZ;
import X.C0TMB;
import X.C1396450mKm;
import X.C1I2D;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2285121EPr;
import X.C729850SdI;
import X.C739230SsQ;
import X.C748910TJe;
import X.C758540TiT;
import X.C761470TnC;
import X.C763150Tpu;
import X.C766080Tud;
import X.C769950U2c;
import X.InterfaceC1386410m4a;
import X.InterfaceC680210QfQ;
import X.InterfaceC693700R2v;
import X.InterfaceC729860SdJ;
import X.InterfaceC739240SsR;
import X.InterfaceC746230T8w;
import X.InterfaceC746870TBi;
import X.InterfaceC747030TBy;
import X.InterfaceC747040TBz;
import X.InterfaceC747680TEl;
import X.InterfaceC748370THc;
import X.InterfaceC748900TJd;
import X.InterfaceC758860Tiz;
import X.InterfaceC758870Tj0;
import X.InterfaceC759760TkR;
import X.InterfaceC760070Tkw;
import X.InterfaceC766090Tue;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.atfriend.AtFriendComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.BottomBarGroupComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.checkpoint.CheckPointComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprecheck.PublishPreCheckComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprogress.PublishProgressComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Scene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class JingXuanVideoPublishRoot extends BasePublishRootScene implements InterfaceC680210QfQ, InterfaceC693700R2v {
    public final ObjectContainer b;
    public final PublishPageParams c;
    public final boolean d;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene
    public final int LLJJIJIL() {
        return R.layout.__res_0x7f0d2ea6;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JingXuanVideoPublishRoot(ObjectContainer diContainer, C761470TnC rootSceneParams) {
        super(rootSceneParams);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(rootSceneParams, "rootSceneParams");
        this.b = diContainer;
        PublishPageParams publishPageParams = rootSceneParams.LIZ;
        this.c = publishPageParams;
        this.d = publishPageParams.a.getBusinessType().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene
    public final void LLJJIJIIJIL(AlsComponentBuilder alsComponentBuilder, C0SRB componentLoadConditions) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ;
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "<this>");
        Intrinsics.checkNotNullParameter(componentLoadConditions, "componentLoadConditions");
        if (!this.d) {
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(C0T93.class.getName());
            sb.append(" api ");
            sb.append(C0T95.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            alsComponentBuilder.LIZ.LIZ(null, attachOption, null, C0T95.class, C0T93.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 31));
        }
        if (!this.d) {
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(PublishPrefMobComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC748370THc.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            alsComponentBuilder.LIZ.LIZ(null, attachOption2, null, InterfaceC748370THc.class, PublishPrefMobComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 32));
        }
        if (!this.d) {
            PublishData publishData = this.c.a;
            Intrinsics.checkNotNullParameter(publishData, "<this>");
            if (publishData instanceof EditModelPublishData) {
                ((EditModelPublishData) publishData).getEditModel();
            } else if (publishData instanceof CreationDataPublishData) {
                if (CreationReviewerExtKt.i(((CreationDataPublishData) publishData).getCreationData())) {
                    AttachOption attachOption3 = AttachOption.IMMEDIATE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("register component ");
                    sb3.append(C729850SdI.class.getName());
                    sb3.append(" api ");
                    sb3.append(InterfaceC729860SdJ.class.getName());
                    C2269431DlS.LIZ(StringBuilderCache.release(sb3));
                    alsComponentBuilder.LIZ.LIZ(null, attachOption3, null, InterfaceC729860SdJ.class, C729850SdI.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 56));
                }
            } else {
                throw new IllegalStateException();
            }
        }
        Visibility visibility = Visibility.SHOW;
        AttachOption attachOption4 = AttachOption.IMMEDIATE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register slotUIComponent ");
        sb4.append(ActionBarComponent.class.getName());
        sb4.append(" api ");
        sb4.append(C0T62.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0T62.class, ActionBarComponent.class, ActionBarScene.class, R.id.it6, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 10));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("register slotUIComponent ");
        sb5.append(TitleEditorComponent.class.getName());
        sb5.append(" api ");
        sb5.append(C0TMB.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb5));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0TMB.class, TitleEditorComponent.class, TitleEditorScene.class, R.id.i8i, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 12));
        if (C2268221DjV.LIZ().LJIJJLI().getEnablePreUploadByUser(true)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register slotUIComponent ");
            sb6.append(PublishProgressComponent.class.getName());
            sb6.append(" api ");
            sb6.append(C0TCG.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0TCG.class, PublishProgressComponent.class, C1396450mKm.class, R.id.i8_, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 11));
        }
        if (PublishVideoTitleExperiment.INSTANCE.isOpen()) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register slotUIComponent ");
            sb7.append(TitleEditorExtraComponent.class.getName());
            sb7.append(" api ");
            sb7.append(InterfaceC758870Tj0.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC758870Tj0.class, TitleEditorExtraComponent.class, TitleEditorExtraScene.class, R.id.ivd, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 15));
        }
        C2269431DlS.LIZ("register slotUIComponent " + JingXuanSingleVideoPublishCoverComponent.class.getName() + " api " + InterfaceC760070Tkw.class.getName());
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC760070Tkw.class, JingXuanSingleVideoPublishCoverComponent.class, JingXuanVideoPublishCoverScene.class, R.id.i62, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 13));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("register slotUIComponent ");
        sb8.append(HorizontalHashTagComponent.class.getName());
        sb8.append(" api ");
        sb8.append(InterfaceC747680TEl.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb8));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC747680TEl.class, HorizontalHashTagComponent.class, HorizontalHashTagScene.class, R.id.i0f, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 12));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("register slotUIComponent ");
        sb9.append(SettingsListV2Component.class.getName());
        sb9.append(" api ");
        sb9.append(InterfaceC746870TBi.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb9));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC746870TBi.class, SettingsListV2Component.class, SettingsListV2Scene.class, R.id.i6u, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 14));
        if (C1I2D.LIZ()) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("register uiGroupComponent ");
            sb10.append(BottomBarGroupComponent.class.getName());
            sb10.append(" api ");
            sb10.append(C0TC3.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb10));
            alsComponentBuilder.LIZ.LIZJ(null, attachOption4, null, C0TC3.class, BottomBarGroupComponent.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 16));
        } else {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("register slotUIComponent ");
            sb11.append(BottomBarComponent.class.getName());
            sb11.append(" api ");
            sb11.append(C0TC3.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb11));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0TC3.class, BottomBarComponent.class, BottomBarScene.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 13));
        }
        if (this.c.d) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("register slotUIComponent ");
            sb12.append(C0TEJ.class.getName());
            sb12.append(" api ");
            sb12.append(C0TEM.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb12));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0TEM.class, C0TEJ.class, C0QV0.class, R.id.ivs, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 14));
        }
        if (!this.d) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("register component ");
            sb13.append(DraftAndPublishComponent.class.getName());
            sb13.append(" api ");
            sb13.append(DraftAndPublishApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb13));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, DraftAndPublishApi.class, DraftAndPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 33));
        }
        if (!this.d && C0T4D.LIZ()) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("register component ");
            sb14.append(C0TC7.class.getName());
            sb14.append(" api ");
            sb14.append(InterfaceC747030TBy.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb14));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC747030TBy.class, C0TC7.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 34));
        }
        if (!this.d && (interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ()) != null) {
            interfaceC1386410m4aLJ.LIZJ(alsComponentBuilder, 2);
        }
        if (this.d) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("register component ");
            sb15.append(ReeditComponent.class.getName());
            sb15.append(" api ");
            sb15.append(ReeditApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb15));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, ReeditApi.class, ReeditComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 35));
        }
        if (this.d) {
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("register slotUIComponent ");
            sb16.append(JingXuanReeditVideoDownloadComponent.class.getName());
            sb16.append(" api ");
            sb16.append(InterfaceC748900TJd.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb16));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC748900TJd.class, JingXuanReeditVideoDownloadComponent.class, ReeditVideoDownLoadScene.class, R.id.ix__res_0x7f0a3d53, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 15));
        }
        C2269431DlS.LIZ("register component " + C769950U2c.class.getName() + " api " + InterfaceC747040TBz.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC747040TBz.class, C769950U2c.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 11));
        C2269431DlS.LIZ("register component " + AtFriendComponent.class.getName() + " api " + InterfaceC758860Tiz.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC758860Tiz.class, AtFriendComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 24));
        if (C0L8U.LIZ()) {
            C2269431DlS.LIZ("register component " + C739230SsQ.class.getName() + " api " + InterfaceC739240SsR.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC739240SsR.class, C739230SsQ.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 25));
        }
        C2269431DlS.LIZ("register component " + OtherLogicComponent.class.getName() + " api " + InterfaceC746230T8w.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC746230T8w.class, OtherLogicComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 26));
        if (!this.d) {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("register component ");
            sb17.append(C766080Tud.class.getName());
            sb17.append(" api ");
            sb17.append(InterfaceC766090Tue.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb17));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC766090Tue.class, C766080Tud.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 36));
        }
        if (!this.d) {
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append("register component ");
            sb18.append(PublishPreCheckComponent.class.getName());
            sb18.append(" api ");
            sb18.append(C0TFP.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb18));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TFP.class, PublishPreCheckComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 37));
        }
        C2269431DlS.LIZ("register component " + C0T9A.class.getName() + " api " + C0T9B.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0T9B.class, C0T9A.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 27));
        if (!this.d) {
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("register component ");
            sb19.append(CheckPointComponent.class.getName());
            sb19.append(" api ");
            sb19.append(InterfaceC759760TkR.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb19));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC759760TkR.class, CheckPointComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 38));
        }
        if (!this.d) {
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("register component ");
            sb20.append(C0THA.class.getName());
            sb20.append(" api ");
            sb20.append(C0TI6.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb20));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TI6.class, C0THA.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 29));
        }
        C2269431DlS.LIZ("register component " + C2285121EPr.class.getName() + " api " + C0TFN.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TFN.class, C2285121EPr.class, new ALambdaS521S0200000_49(new C0GW1(), alsComponentBuilder, 30));
        if (CreationXBizExpr.LIZ()) {
            C2269431DlS.LIZ("register component " + CreationXBizPublishComponent.class.getName() + " api " + C0T63.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0T63.class, CreationXBizPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 28));
        }
        C758540TiT c758540TiT = C758540TiT.LIZ;
        if (C758540TiT.LIZLLL()) {
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append("register component ");
            sb21.append(C748910TJe.class.getName());
            sb21.append(" api ");
            sb21.append(C0TJZ.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb21));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TJZ.class, C748910TJe.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 30));
        }
    }
}
