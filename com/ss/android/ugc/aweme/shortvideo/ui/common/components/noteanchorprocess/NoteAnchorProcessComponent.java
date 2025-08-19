package com.ss.android.ugc.aweme.shortvideo.ui.common.components.noteanchorprocess;

import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC744940T3x;
import X.InterfaceC746870TBi;
import X.InterfaceC753170TZo;
import X.InterfaceC760050Tku;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.commerce.Anchor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class NoteAnchorProcessComponent extends LogicComponent<InterfaceC760050Tku> implements InterfaceC760050Tku, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final Lazy d;
    public final String e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.b.getValue(this, f[0])).a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoteAnchorProcessComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NoteAnchorProcessComponent.class, "settingsListApi", "getSettingsListApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/settingslist/SettingsListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC760050Tku
    public final void Hl() throws UnsupportedBranchException {
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = f;
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.Ib();
        }
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        PublishData publishDataS0 = s0();
        if (!(publishDataS0 instanceof EditModelPublishData)) {
            if (publishDataS0 instanceof CreationDataPublishData) {
                if (!interfaceC753170TZoLJJIIJ.LJIILIIL((InterfaceC744940T3x) this.d.getValue(), ((CreationDataPublishData) publishDataS0).getCreationData())) {
                    return;
                }
                Anchor anchor = s0().getCommerceModel().getAnchor();
                if (anchor != null && anchor.getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
                    InterfaceC746870TBi interfaceC746870TBi2 = (InterfaceC746870TBi) this.c.getValue(this, kPropertyArr[1]);
                    if (interfaceC746870TBi2 != null) {
                        String from = anchor.getFrom();
                        if (from == null) {
                            from = "unknown";
                        }
                        int type = anchor.getType();
                        String content = anchor.getContent();
                        if (content == null) {
                            content = "";
                        }
                        AnchorTransData anchorTransData = new AnchorTransData(from, type, content, anchor.getTitle(), anchor.getTag(), Integer.valueOf(anchor.getSource()), anchor.getId(), anchor.getIcon(), null);
                        anchorTransData.setCanModifyAnchor(anchor.getCanModifyAnchor());
                        anchorTransData.setSilentAdd(anchor.isSilentAdd());
                        interfaceC746870TBi2.hh1(anchorTransData);
                        return;
                    }
                    return;
                }
                InterfaceC746870TBi interfaceC746870TBi3 = (InterfaceC746870TBi) this.c.getValue(this, kPropertyArr[1]);
                if (interfaceC746870TBi3 == null) {
                    return;
                }
                interfaceC746870TBi3.RZ();
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataS0).getEditModel();
        throw new UnsupportedBranchException();
    }

    public NoteAnchorProcessComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC746870TBi.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 202));
        this.e = "PublishFlashMobStickerComponent";
    }
}
