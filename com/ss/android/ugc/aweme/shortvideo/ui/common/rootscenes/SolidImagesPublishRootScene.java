package com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes;

import X.C0GW1;
import X.C0L8U;
import X.C0QV0;
import X.C0RMG;
import X.C0RMH;
import X.C0S0O;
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
import X.C0U1Z;
import X.C1386490m4i;
import X.C1I2D;
import X.C1IBU;
import X.C1IBV;
import X.C2269431DlS;
import X.C2285121EPr;
import X.C674460QQv;
import X.C680150QfK;
import X.C680170QfM;
import X.C739230SsQ;
import X.C748910TJe;
import X.C758540TiT;
import X.C761470TnC;
import X.C763150Tpu;
import X.C766080Tud;
import X.C769950U2c;
import X.InterfaceC1386410m4a;
import X.InterfaceC1387300m61;
import X.InterfaceC529360Kih;
import X.InterfaceC674480QQx;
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
import X.InterfaceC759760TkR;
import X.InterfaceC760050Tku;
import X.InterfaceC766090Tue;
import X.InterfaceC769800U1n;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.PublishTitleTemplateExperiment;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublish;
import com.ss.android.ugc.aweme.services.composer.flow.service.BottomBarComponentFactory;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.share.PublishIMShareComponent;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.atfriend.AtFriendComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.CustomBottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.CustomBottomBarScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.BottomBarGroupComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.checkpoint.CheckPointComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.music.PublishMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.noteanchorprocess.NoteAnchorProcessComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprecheck.PublishPreCheckComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Scene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes49.dex */
public final class SolidImagesPublishRootScene extends BasePublishRootScene implements InterfaceC680210QfQ, InterfaceC693700R2v {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer b;
    public final PublishPageParams c;
    public final Lazy d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene
    public final void LLJJIJIIJIL(AlsComponentBuilder alsComponentBuilder, C0SRB componentLoadConditions) {
        FlowPublish flowPublish;
        FlowControl nextFlowControl;
        Object next;
        FlowPublish flowPublish2;
        PagePublish pagePublish;
        List<String> customTag;
        FlowPublish flowPublish3;
        FlowControl nextFlowControl2;
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "<this>");
        Intrinsics.checkNotNullParameter(componentLoadConditions, "componentLoadConditions");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C0T93.class.getName());
        sb.append(" api ");
        sb.append(C0T95.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, C0T95.class, C0T93.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 88));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(C674460QQv.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC674480QQx.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC674480QQx.class, C674460QQv.class, new ALambdaS489S0200000_16(new C0GW1(), alsComponentBuilder, 257));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(PublishPrefMobComponent.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC748370THc.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC748370THc.class, PublishPrefMobComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 89));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(C0U1Z.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC769800U1n.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC769800U1n.class, C0U1Z.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 46));
        boolean zKm0 = LLJJJ().Km0();
        Visibility visibility = Visibility.SHOW;
        if (zKm0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register slotUIComponent ");
            sb5.append(ActionBarComponent.class.getName());
            sb5.append(" api ");
            sb5.append(C0T62.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, C0T62.class, ActionBarComponent.class, ActionBarScene.class, R.id.it6, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 48));
        }
        if (LLJJJ().getCover()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register slotUIComponent ");
            sb6.append(ImagesPublishCoverComponent.class.getName());
            sb6.append(" api ");
            sb6.append(InterfaceC746150T8o.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, InterfaceC746150T8o.class, ImagesPublishCoverComponent.class, ImagesPublishCoverScene.class, R.id.i0g, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 48));
        }
        if (LLJJJ().getEdit()) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register slotUIComponent ");
            sb7.append(TitleEditorComponent.class.getName());
            sb7.append(" api ");
            sb7.append(C0TMB.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, C0TMB.class, TitleEditorComponent.class, TitleEditorScene.class, R.id.i8i, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 49));
        }
        if (!C0T54.LIZIZ(this.c.a) && LLJJJ().b40()) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register slotUIComponent ");
            sb8.append(HorizontalHashTagComponent.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC747680TEl.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, InterfaceC747680TEl.class, HorizontalHashTagComponent.class, HorizontalHashTagScene.class, R.id.i0f, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 49));
        }
        boolean music = LLJJJ().getMusic();
        Visibility visibility2 = Visibility.HIDE;
        if (music) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register uiGroupComponent ");
            sb9.append(PublishMusicComponent.class.getName());
            sb9.append(" api ");
            sb9.append(InterfaceC729880SdL.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            alsComponentBuilder.LIZ.LIZJ(null, attachOption, null, InterfaceC729880SdL.class, PublishMusicComponent.class, R.id.i2h, visibility2, new ALambdaS271S0300000_49(new C0GW1(), alsComponentBuilder, this, 43));
        }
        if (LLJJJ().getSettings()) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("register slotUIComponent ");
            sb10.append(SettingsListV2Component.class.getName());
            sb10.append(" api ");
            sb10.append(InterfaceC746870TBi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb10));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, InterfaceC746870TBi.class, SettingsListV2Component.class, SettingsListV2Scene.class, R.id.i6u, visibility, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 50));
        }
        FlowConfig flowConfig = this.c.a.getFlowConfig();
        if (flowConfig == null || (flowPublish3 = flowConfig.getFlowPublish()) == null || (nextFlowControl2 = flowPublish3.getNextFlowControl()) == null || !Intrinsics.areEqual(nextFlowControl2.getEmptyBottom(), Boolean.TRUE)) {
            FlowConfig flowConfig2 = this.c.a.getFlowConfig();
            if (flowConfig2 != null && (flowPublish = flowConfig2.getFlowPublish()) != null && (nextFlowControl = flowPublish.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
                Set services = ServiceManager.get().getServices(BottomBarComponentFactory.class);
                Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
                Iterator it = services.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String strTag = ((BottomBarComponentFactory) next).tag();
                    FlowConfig flowConfig3 = this.c.a.getFlowConfig();
                    if (Intrinsics.areEqual(strTag, (flowConfig3 == null || (flowPublish2 = flowConfig3.getFlowPublish()) == null) ? null : flowPublish2.getBottomBarComponentTag())) {
                        break;
                    }
                }
                BottomBarComponentFactory bottomBarComponentFactory = (BottomBarComponentFactory) next;
                if (!Intrinsics.areEqual(bottomBarComponentFactory != null ? Boolean.valueOf(bottomBarComponentFactory.mount(alsComponentBuilder, this, R.id.ivn)) : null, Boolean.TRUE)) {
                    Visibility visibility3 = Visibility.SHOW;
                    AttachOption attachOption2 = AttachOption.IMMEDIATE;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("register slotUIComponent ");
                    sb11.append(CustomBottomBarComponent.class.getName());
                    sb11.append(" api ");
                    sb11.append(C0TC3.class.getName());
                    C2269431DlS.LIZ(StringBuilderCache.release(sb11));
                    alsComponentBuilder.LIZ.LIZIZ(null, attachOption2, null, C0TC3.class, CustomBottomBarComponent.class, CustomBottomBarScene.class, R.id.ivn, visibility3, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 45));
                }
            } else if (C1I2D.LIZ()) {
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("register uiGroupComponent ");
                sb12.append(BottomBarGroupComponent.class.getName());
                sb12.append(" api ");
                sb12.append(C0TC3.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb12));
                alsComponentBuilder.LIZ.LIZJ(null, attachOption, null, C0TC3.class, BottomBarGroupComponent.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 50));
            } else {
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("register slotUIComponent ");
                sb13.append(BottomBarComponent.class.getName());
                sb13.append(" api ");
                sb13.append(C0TC3.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb13));
                alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, C0TC3.class, BottomBarComponent.class, BottomBarScene.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 46));
            }
        } else {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("register slotUIComponent ");
            sb14.append(C1386490m4i.class.getName());
            sb14.append(" api ");
            sb14.append(C0TC3.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb14));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, null, C0TC3.class, C1386490m4i.class, C0S0O.class, R.id.ivn, visibility, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 44));
        }
        if (this.c.d) {
            Visibility visibility4 = Visibility.SHOW;
            AttachOption attachOption3 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register slotUIComponent " + C0TEJ.class.getName() + " api " + C0TEM.class.getName());
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption3, null, C0TEM.class, C0TEJ.class, C0QV0.class, R.id.ivs, visibility4, new ALambdaS274S0300000_52(new C0GW1(), alsComponentBuilder, this, 47));
        }
        AttachOption attachOption4 = AttachOption.IMMEDIATE;
        C2269431DlS.LIZ("register component " + DraftAndPublishComponent.class.getName() + " api " + DraftAndPublishApi.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, DraftAndPublishApi.class, DraftAndPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 90));
        if (C0T4D.LIZ()) {
            C2269431DlS.LIZ("register component " + C0TC7.class.getName() + " api " + InterfaceC747030TBy.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC747030TBy.class, C0TC7.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 96));
        }
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZJ(alsComponentBuilder, 2);
        }
        if (LLJJJ().Jz()) {
            C2269431DlS.LIZ("register component " + C769950U2c.class.getName() + " api " + InterfaceC747040TBz.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC747040TBz.class, C769950U2c.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, this, 47));
        }
        if (LLJJJ().IJ()) {
            C2269431DlS.LIZ("register component " + AtFriendComponent.class.getName() + " api " + InterfaceC758860Tiz.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC758860Tiz.class, AtFriendComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 97));
        }
        if (C0L8U.LIZ() && LLJJJ().zz()) {
            C2269431DlS.LIZ("register component " + C739230SsQ.class.getName() + " api " + InterfaceC739240SsR.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC739240SsR.class, C739230SsQ.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 98));
        }
        C2269431DlS.LIZ("register component " + OtherLogicComponent.class.getName() + " api " + InterfaceC746230T8w.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC746230T8w.class, OtherLogicComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 91));
        C2269431DlS.LIZ("register component " + C766080Tud.class.getName() + " api " + InterfaceC766090Tue.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC766090Tue.class, C766080Tud.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 92));
        if (LLJJJ().be1()) {
            C2269431DlS.LIZ("register component " + PublishPreCheckComponent.class.getName() + " api " + C0TFP.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TFP.class, PublishPreCheckComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 99));
        }
        if (LLJJJ().eg1()) {
            C2269431DlS.LIZ("register component " + C0T9A.class.getName() + " api " + C0T9B.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0T9B.class, C0T9A.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 100));
        }
        if (LLJJJ().Gk0()) {
            C2269431DlS.LIZ("register component " + CheckPointComponent.class.getName() + " api " + InterfaceC759760TkR.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC759760TkR.class, CheckPointComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 101));
        }
        if (LLJJJ().y21()) {
            C2269431DlS.LIZ("register component " + C2285121EPr.class.getName() + " api " + C0TFN.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TFN.class, C2285121EPr.class, new ALambdaS521S0200000_49(new C0GW1(), alsComponentBuilder, 45));
        }
        if (LLJJJ().ed()) {
            C2269431DlS.LIZ("register component " + PublishIMShareComponent.class.getName() + " api " + InterfaceC1387300m61.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC1387300m61.class, PublishIMShareComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 102));
        }
        if (CreationXBizExpr.LIZ()) {
            C2269431DlS.LIZ("register component " + CreationXBizPublishComponent.class.getName() + " api " + C0T63.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0T63.class, CreationXBizPublishComponent.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 93));
        }
        if (LLJJJ().Bm0()) {
            C758540TiT c758540TiT = C758540TiT.LIZ;
            if (C758540TiT.LIZLLL()) {
                C2269431DlS.LIZ("register component " + C748910TJe.class.getName() + " api " + C0TJZ.class.getName());
                alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0TJZ.class, C748910TJe.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 95));
            }
        }
        if ((C0T54.LIZIZ(this.c.a) || C0T54.LIZJ(this.c.a)) && ((Boolean) PublishTitleTemplateExperiment.LIZ.getValue()).booleanValue() && LLJJJ().np0()) {
            C2269431DlS.LIZ("register component " + PublishTitleTemplateComponent.class.getName() + " api " + InterfaceC529360Kih.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC529360Kih.class, PublishTitleTemplateComponent.class, new ALambdaS482S0200000_9(new C0GW1(), alsComponentBuilder, 116));
        }
        if (LLJJJ().Q40() && C0T54.LIZJ(this.c.a) && CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen()) {
            C2269431DlS.LIZ("register component " + NoteAnchorProcessComponent.class.getName() + " api " + InterfaceC760050Tku.class.getName());
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, InterfaceC760050Tku.class, NoteAnchorProcessComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 88));
        }
        FeatureConfig featureConfig = this.c.a.getFeatureConfig();
        if (featureConfig != null && (pagePublish = featureConfig.getPagePublish()) != null && (customTag = pagePublish.getCustomTag()) != null) {
            List list = (List) this.d.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (customTag.contains(((C1IBV) obj).getTag())) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C1IBV) it2.next()).LIZ();
            }
        }
        AttachOption attachOption5 = AttachOption.IMMEDIATE;
        C2269431DlS.LIZ("register component " + C0RMG.class.getName() + " api " + C0RMH.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption5, null, C0RMH.class, C0RMG.class, new ALambdaS524S0200000_52(new C0GW1(), alsComponentBuilder, 94));
    }

    public final C1IBU LLJJJ() {
        return (C1IBU) this.e.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SolidImagesPublishRootScene.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/config/PublishOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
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
    public SolidImagesPublishRootScene(ObjectContainer diContainer, C761470TnC rootSceneParams) {
        super(rootSceneParams);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(rootSceneParams, "rootSceneParams");
        this.b = diContainer;
        this.c = rootSceneParams.LIZ;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(535));
        this.e = C680170QfM.LIZ(diContainer, C1IBU.class);
    }
}
