package com.ss.android.ugc.aweme.tools.infini.aitext;

import X.C08VT;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C721720SCp;
import X.C740120Str;
import X.C740180Stx;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC676000QWt;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC736600SoB;
import X.InterfaceC737140Sp3;
import X.RunnableC740130Sts;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.text2.aitext.AiTextStickerTask;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.aitext.InfiniAiTextComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAiTextComponent extends LogicComponent<InterfaceC676000QWt> implements InterfaceC676000QWt, InterfaceC680210QfQ, InterfaceC736600SoB, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13172m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public C740180Stx f;
    public long g;
    public AiTextStickerTask h;
    public final Map<String, TextStickerV2> i;
    public boolean j;
    public final String k;
    public final C740120Str l;

    @Override // X.InterfaceC736600SoB
    public final void LJLLLLLL() {
    }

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
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC676000QWt
    public final boolean ti0() {
        return this.j;
    }

    @Override // X.InterfaceC676000QWt
    public final int PD() {
        return this.i.size();
    }

    public final InterfaceC730710Seg s0() {
        return (InterfaceC730710Seg) this.d.getValue(this, f13172m[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        ThreadUtils.LIZIZ(new RunnableC740130Sts(this));
        AiTextStickerTask aiTextStickerTask = this.h;
        if (aiTextStickerTask != null && (disposable = aiTextStickerTask.LIZJ) != null) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAiTextComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAiTextComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAiTextComponent.class, "creation", "getCreation()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAiTextComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAiTextComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        f13172m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC676000QWt
    public final void VD() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        AiTextStickerTask aiTextStickerTask = new AiTextStickerTask();
        MediaModel mediaModel = new MediaModel(-1L);
        int i = 4;
        List<InfiniClipOriginalData> originDataList = ((InfiniWindowsPreviewApi) this.e.getValue(this, f13172m[4])).r5().getData().getOriginDataList();
        if (originDataList.isEmpty()) {
            mediaModel.setFileLocalUriPath("");
            mediaModel.setWidth(1080);
            mediaModel.setHeight(1920);
            mediaModel.setType(1);
        } else {
            mediaModel.setFileLocalUriPath(originDataList.get(0).getOriginResourcePath());
            mediaModel.setWidth(originDataList.get(0).getOriginWidth());
            mediaModel.setHeight(originDataList.get(0).getOriginHeight());
            if (originDataList.get(0).getType() == InfiniResourceMode.IMAGE) {
                i = 1;
            }
            mediaModel.setType(i);
        }
        aiTextStickerTask.LIZ(mediaModel, new ALambdaS848S0100000_17(this, 443), new ALambdaS954S0100000_17(this, 77));
        this.h = aiTextStickerTask;
        if (!this.j) {
            InterfaceC730710Seg interfaceC730710SegS0 = s0();
            if (interfaceC730710SegS0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null) {
                interfaceC733950SjuXw0.LJI(this);
            }
            this.j = true;
        }
        CreativeMonitorExperiment.LJII("ai_script_edit", new ALambdaS141S1100000_16(this, "ai_script_edit", 58));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Str] */
    public InfiniAiTextComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC716520Rwt.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = new LinkedHashMap();
        this.k = "InfiniAiTextComponent";
        this.l = new C08VT() { // from class: X.0Str
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                InterfaceC734140SkD textStickerApi;
                Pair pair = (Pair) obj;
                InfiniAiTextComponent infiniAiTextComponent = this.a;
                for (Map.Entry entry : ((LinkedHashMap) infiniAiTextComponent.i).entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), ((BaseSticker) pair.getFirst()).j) && ((Boolean) pair.getSecond()).booleanValue()) {
                        TextStickerV2 textStickerV2 = (TextStickerV2) entry.getValue();
                        textStickerV2.LLIILII().LIZIZ.clearTextStickerLabel();
                        InterfaceC730710Seg interfaceC730710SegS0 = infiniAiTextComponent.s0();
                        if (interfaceC730710SegS0 != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegS0.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null) {
                            textStickerApi.Bg(textStickerV2);
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC736600SoB
    public final void LLJLIL(BaseSticker baseSticker, String str) {
        C721720SCp.LIZJ(baseSticker, str);
    }

    @Override // X.InterfaceC736600SoB
    public final void LLLLLJIL(BaseSticker baseSticker, String str) {
        C721720SCp.LIZIZ(baseSticker, str);
    }

    @Override // X.InterfaceC736600SoB
    public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (baseSticker == null) {
            return;
        }
        this.i.remove(packUuid);
    }
}
