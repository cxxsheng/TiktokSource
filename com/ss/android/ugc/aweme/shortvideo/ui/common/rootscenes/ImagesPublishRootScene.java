package com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes;

import X.C0GW1;
import X.C0L8U;
import X.C0QV0;
import X.C0RMG;
import X.C0RMH;
import X.C0SRB;
import X.C0T4D;
import X.C0T54;
import X.C0T62;
import X.C0T63;
import X.C0T93;
import X.C0T95;
import X.C0T9A;
import X.C0T9B;
import X.C0TC3;
import X.C0TC7;
import X.C0TEJ;
import X.C0TEM;
import X.C0TFN;
import X.C0TFP;
import X.C0TJZ;
import X.C0TMB;
import X.C0TMD;
import X.C0U1Z;
import X.C1I2D;
import X.C2269431DlS;
import X.C2282911EHe;
import X.C2285121EPr;
import X.C692300Qyv;
import X.C739230SsQ;
import X.C748910TJe;
import X.C758540TiT;
import X.C761470TnC;
import X.C763150Tpu;
import X.C766080Tud;
import X.C769950U2c;
import X.InterfaceC1386410m4a;
import X.InterfaceC2282931EHg;
import X.InterfaceC428120Gjn;
import X.InterfaceC529360Kih;
import X.InterfaceC673970QOy;
import X.InterfaceC680210QfQ;
import X.InterfaceC693700R2v;
import X.InterfaceC729880SdL;
import X.InterfaceC739240SsR;
import X.InterfaceC746150T8o;
import X.InterfaceC746230T8w;
import X.InterfaceC746870TBi;
import X.InterfaceC747030TBy;
import X.InterfaceC747040TBz;
import X.InterfaceC747680TEl;
import X.InterfaceC748370THc;
import X.InterfaceC758860Tiz;
import X.InterfaceC759730TkO;
import X.InterfaceC759760TkR;
import X.InterfaceC760050Tku;
import X.InterfaceC760270TlG;
import X.InterfaceC766090Tue;
import X.InterfaceC769800U1n;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorComponent;
import com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhanceComponent;
import com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhanceConfig;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.PublishTitleTemplateExperiment;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.atfriend.AtFriendComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.BottomBarGroupComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.checkpoint.CheckPointComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.materialscheck.MaterialsCheckComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.music.PublishMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.noteanchorprocess.NoteAnchorProcessComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprecheck.PublishPreCheckComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.placeholder.SettingListPlaceHolderScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Scene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import com.ss.android.ugc.aweme.tools.infini.settings.ForceLazyCheckSettings;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ImagesPublishRootScene extends BasePublishRootScene implements InterfaceC680210QfQ, InterfaceC693700R2v {
    public final ObjectContainer b;
    public final PublishPageParams c;
    public final boolean d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v11, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v12, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v13, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v14, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v15, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v16, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v17, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v18, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v19, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v20, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v21, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v22, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v23, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v24, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v25, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v26, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v27, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v28, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v6, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v7, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v8, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r11v9, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r14v10, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v11, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v12, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v13, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v14, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v15, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v16, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v17, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v18, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v19, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v20, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v21, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v22, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v23, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v24, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v25, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v26, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v27, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v28, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v8, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r14v9, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r23v1, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.0m4k] */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene
    public final void LLJJIJIIJIL(AlsComponentBuilder alsComponentBuilder, C0SRB componentLoadConditions) {
        String str;
        AttachOption attachOption;
        Visibility visibility;
        InterfaceC1386410m4a interfaceC1386410m4aLJ;
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "<this>");
        Intrinsics.checkNotNullParameter(componentLoadConditions, "componentLoadConditions");
        if (!this.d) {
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(C0T93.class.getName());
            sb.append(" api ");
            sb.append(C0T95.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            alsComponentBuilder.LIZ.LIZ(null, attachOption2, null, C0T95.class, C0T93.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 49));
        }
        if (this.d) {
            componentLoadConditions.LIZ();
        } else {
            AttachOption attachOption3 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(PublishPrefMobComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC748370THc.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            alsComponentBuilder.LIZ.LIZ(null, attachOption3, null, InterfaceC748370THc.class, PublishPrefMobComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 44));
        }
        AttachOption attachOption4 = AttachOption.IMMEDIATE;
        C2269431DlS.LIZ("register component " + C0U1Z.class.getName() + " api " + InterfaceC769800U1n.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC769800U1n.class, C0U1Z.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 40));
        Visibility visibility2 = Visibility.SHOW;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register slotUIComponent ");
        sb3.append(ActionBarComponent.class.getName());
        sb3.append(" api ");
        sb3.append(C0T62.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0T62.class, ActionBarComponent.class, ActionBarScene.class, R.id.it6, visibility2, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 17));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register slotUIComponent ");
        sb4.append(ImagesPublishCoverComponent.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC746150T8o.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC746150T8o.class, ImagesPublishCoverComponent.class, ImagesPublishCoverScene.class, R.id.i0g, visibility2, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 42));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("register slotUIComponent ");
        sb5.append(TitleEditorComponent.class.getName());
        sb5.append(" api ");
        sb5.append(C0TMB.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb5));
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, C0TMB.class, TitleEditorComponent.class, TitleEditorScene.class, R.id.i8i, visibility2, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 43));
        if (!C0T54.LIZIZ(this.c.a)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register slotUIComponent ");
            sb6.append(HorizontalHashTagComponent.class.getName());
            sb6.append(" api ");
            sb6.append(InterfaceC747680TEl.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption4, null, InterfaceC747680TEl.class, HorizontalHashTagComponent.class, HorizontalHashTagScene.class, R.id.i0f, visibility2, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 18));
        }
        Visibility visibility3 = Visibility.HIDE;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("register uiGroupComponent ");
        sb7.append(PublishMusicComponent.class.getName());
        sb7.append(" api ");
        sb7.append(InterfaceC729880SdL.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb7));
        alsComponentBuilder.LIZ.LIZJ(null, attachOption4, null, InterfaceC729880SdL.class, PublishMusicComponent.class, R.id.i2h, visibility3, new ALambdaS271S0300000_49(new C0GW1(), alsComponentBuilder, this, 38));
        if (EditorNextStepOpt.LIZ().getPublishSettingsLoadDelay()) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register slotUIComponent ");
            sb8.append(C2282911EHe.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC2282931EHg.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            str = null;
            attachOption = attachOption4;
            visibility = visibility2;
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, InterfaceC2282931EHg.class, C2282911EHe.class, SettingListPlaceHolderScene.class, R.id.i6u, visibility, new ALambdaS271S0300000_49(new C0GW1(), alsComponentBuilder, this, 37));
            AttachOption attachOption5 = ForceLazyCheckSettings.LIZ() ? AttachOption.FORCE_LAZY : AttachOption.LAZY;
            C692300Qyv<Boolean> c692300Qyv = componentLoadConditions.LIZ;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register slotUIComponent ");
            sb9.append(SettingsListV2Component.class.getName());
            sb9.append(" api ");
            sb9.append(InterfaceC746870TBi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption5, c692300Qyv, InterfaceC746870TBi.class, SettingsListV2Component.class, SettingsListV2Scene.class, R.id.i6u, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 44));
        } else {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("register slotUIComponent ");
            sb10.append(SettingsListV2Component.class.getName());
            sb10.append(" api ");
            sb10.append(InterfaceC746870TBi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb10));
            str = null;
            attachOption = attachOption4;
            visibility = visibility2;
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, InterfaceC746870TBi.class, SettingsListV2Component.class, SettingsListV2Scene.class, R.id.i6u, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 45));
        }
        if (C1I2D.LIZ()) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("register uiGroupComponent ");
            sb11.append(BottomBarGroupComponent.class.getName());
            sb11.append(" api ");
            sb11.append(C0TC3.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb11));
            alsComponentBuilder.LIZ.LIZJ(str, attachOption, str, C0TC3.class, BottomBarGroupComponent.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 21));
        } else {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("register slotUIComponent ");
            sb12.append(BottomBarComponent.class.getName());
            sb12.append(" api ");
            sb12.append(C0TC3.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb12));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption, str, C0TC3.class, BottomBarComponent.class, BottomBarScene.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 19));
        }
        if (this.c.d) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("register slotUIComponent ");
            sb13.append(C0TEJ.class.getName());
            sb13.append(" api ");
            sb13.append(C0TEM.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb13));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption, str, C0TEM.class, C0TEJ.class, C0QV0.class, R.id.ivs, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 20));
        }
        if (!this.d) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("register component ");
            sb14.append(DraftAndPublishComponent.class.getName());
            sb14.append(" api ");
            sb14.append(DraftAndPublishApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb14));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, DraftAndPublishApi.class, DraftAndPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 50));
        }
        if (!this.d && C0T4D.LIZ()) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("register component ");
            sb15.append(C0TC7.class.getName());
            sb15.append(" api ");
            sb15.append(InterfaceC747030TBy.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb15));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC747030TBy.class, C0TC7.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 51));
        }
        if (!this.d && (interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ()) != null) {
            interfaceC1386410m4aLJ.LIZJ(alsComponentBuilder, 2);
        }
        C2269431DlS.LIZ("register component " + C0TMD.class.getName() + " api " + InterfaceC760270TlG.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC760270TlG.class, C0TMD.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 84));
        if (this.d) {
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("register component ");
            sb16.append(ReeditComponent.class.getName());
            sb16.append(" api ");
            sb16.append(ReeditApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb16));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, ReeditApi.class, ReeditComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 52));
        }
        if (this.d) {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("register component ");
            sb17.append(ReeditImagesDownloadComponent.class.getName());
            sb17.append(" api ");
            sb17.append(InterfaceC759730TkO.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb17));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC759730TkO.class, ReeditImagesDownloadComponent.class, new ALambdaS482S0200000_9(new C0GW1(), alsComponentBuilder, 112));
        }
        C2269431DlS.LIZ("register component " + C769950U2c.class.getName() + " api " + InterfaceC747040TBz.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC747040TBz.class, C769950U2c.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 41));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("register component ");
        sb18.append(AtFriendComponent.class.getName());
        sb18.append(" api ");
        sb18.append(InterfaceC758860Tiz.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb18));
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC758860Tiz.class, AtFriendComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 45));
        if (C0L8U.LIZ()) {
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("register component ");
            sb19.append(C739230SsQ.class.getName());
            sb19.append(" api ");
            sb19.append(InterfaceC739240SsR.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb19));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC739240SsR.class, C739230SsQ.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 46));
        }
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append("register component ");
        sb20.append(OtherLogicComponent.class.getName());
        sb20.append(" api ");
        sb20.append(InterfaceC746230T8w.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb20));
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC746230T8w.class, OtherLogicComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 47));
        if (!this.d) {
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append("register component ");
            sb21.append(C766080Tud.class.getName());
            sb21.append(" api ");
            sb21.append(InterfaceC766090Tue.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb21));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC766090Tue.class, C766080Tud.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 53));
        }
        if (!this.d) {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("register component ");
            sb22.append(PublishPreCheckComponent.class.getName());
            sb22.append(" api ");
            sb22.append(C0TFP.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb22));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0TFP.class, PublishPreCheckComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 54));
        }
        C2269431DlS.LIZ("register component " + C0T9A.class.getName() + " api " + C0T9B.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0T9B.class, C0T9A.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 48));
        if (!this.d) {
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append("register component ");
            sb23.append(CheckPointComponent.class.getName());
            sb23.append(" api ");
            sb23.append(InterfaceC759760TkR.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb23));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC759760TkR.class, CheckPointComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 55));
        }
        C2269431DlS.LIZ("register component " + C2285121EPr.class.getName() + " api " + C0TFN.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0TFN.class, C2285121EPr.class, new ALambdaS521S0200000_49(new C0GW1(), alsComponentBuilder, 42));
        if (CreationXBizExpr.LIZ()) {
            StringBuilder sb24 = StringBuilderCache.get();
            sb24.append("register component ");
            sb24.append(CreationXBizPublishComponent.class.getName());
            sb24.append(" api ");
            sb24.append(C0T63.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb24));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0T63.class, CreationXBizPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 42));
        }
        C758540TiT c758540TiT = C758540TiT.LIZ;
        if (C758540TiT.LIZLLL()) {
            StringBuilder sb25 = StringBuilderCache.get();
            sb25.append("register component ");
            sb25.append(C748910TJe.class.getName());
            sb25.append(" api ");
            sb25.append(C0TJZ.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb25));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0TJZ.class, C748910TJe.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 56));
        }
        if ((C0T54.LIZIZ(this.c.a) || C0T54.LIZJ(this.c.a)) && ((Boolean) PublishTitleTemplateExperiment.LIZ.getValue()).booleanValue()) {
            StringBuilder sb26 = StringBuilderCache.get();
            sb26.append("register component ");
            sb26.append(PublishTitleTemplateComponent.class.getName());
            sb26.append(" api ");
            sb26.append(InterfaceC529360Kih.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb26));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC529360Kih.class, PublishTitleTemplateComponent.class, new ALambdaS482S0200000_9(new C0GW1(), alsComponentBuilder, 110));
        }
        if (C0T54.LIZJ(this.c.a) && CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen()) {
            StringBuilder sb27 = StringBuilderCache.get();
            sb27.append("register component ");
            sb27.append(NoteAnchorProcessComponent.class.getName());
            sb27.append(" api ");
            sb27.append(InterfaceC760050Tku.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb27));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC760050Tku.class, NoteAnchorProcessComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 85));
        }
        ToolsFrescoMonitorComponent.Companion companion = ToolsFrescoMonitorComponent.Companion;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene = ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
        ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 184);
        companion.getClass();
        ToolsFrescoMonitorComponent.Companion.LIZ(alsComponentBuilder, aLSComponentFirstFrameMonitor$MonitorScene, aLambdaS883S0100000_52);
        if (!this.d && PublishFailOpt.LIZ().getEditorToPublishCheckOpt()) {
            StringBuilder sb28 = StringBuilderCache.get();
            sb28.append("register component ");
            sb28.append(MaterialsCheckComponent.class.getName());
            sb28.append(" api ");
            sb28.append(InterfaceC428120Gjn.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb28));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC428120Gjn.class, MaterialsCheckComponent.class, new ALambdaS482S0200000_9(new C0GW1(), alsComponentBuilder, 111));
        }
        C2269431DlS.LIZ("register component " + C0RMG.class.getName() + " api " + C0RMH.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption, str, C0RMH.class, C0RMG.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 43));
        if (BrightnessEnhanceConfig.LIZJ) {
            StringBuilder sb29 = StringBuilderCache.get();
            sb29.append("register component ");
            sb29.append(BrightnessEnhanceComponent.class.getName());
            sb29.append(" api ");
            sb29.append(InterfaceC673970QOy.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb29));
            alsComponentBuilder.LIZ.LIZ(str, attachOption, str, InterfaceC673970QOy.class, BrightnessEnhanceComponent.class, new ALambdaS489S0200000_16(new C0GW1(), alsComponentBuilder, 254));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene
    public final int LLJJIJIL() {
        if (!this.c.a.getUseNewSlidesCover()) {
            Lazy lazy = PublishNewPreviewStyleExperiment.LIZ;
            if (!PublishNewPreviewStyleExperiment.LIZ(this.c.a)) {
                return R.layout.__res_0x7f0d2dfe;
            }
            return R.layout.__res_0x7f0d2dff;
        }
        return R.layout.__res_0x7f0d2dff;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishRootScene(ObjectContainer diContainer, C761470TnC rootSceneParams) {
        super(rootSceneParams);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(rootSceneParams, "rootSceneParams");
        this.b = diContainer;
        PublishPageParams publishPageParams = rootSceneParams.LIZ;
        this.c = publishPageParams;
        this.d = publishPageParams.a.getBusinessType().LIZIZ;
    }
}
