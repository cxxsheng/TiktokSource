package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag;

import X.C0S4R;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C733290Siq;
import X.C733700SjV;
import X.C733840Sjj;
import X.C734710Sl8;
import X.C735520SmR;
import X.C736240Snb;
import X.C736350Snm;
import X.C736840SoZ;
import X.C736940Soj;
import X.C736950Sok;
import X.C739590St0;
import X.C741830Swc;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC735680Smh;
import X.InterfaceC737310SpK;
import X.InterfaceC738620SrR;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.FixTagStickerPosition;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class TagStickerComponent extends LogicComponent<InterfaceC738620SrR> implements InterfaceC738620SrR, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final String f;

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
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC738620SrR
    public final void Lj0() {
        s0().M6("").LJJIJL(2019);
    }

    public final InterfaceC732660Shp s0() {
        return (InterfaceC732660Shp) this.c.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TagStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TagStickerComponent.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        List<C736840SoZ> listI9 = I9("");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listI9, 10));
        Iterator<C736840SoZ> it = listI9.iterator();
        while (it.hasNext()) {
            String str = it.next().L.LIZIZ.LIZJ().title;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    public TagStickerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1249));
        this.f = "TagStickerComponent";
    }

    @Override // X.InterfaceC738620SrR
    public final List<C736840SoZ> I9(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        List<BaseSticker> listLJLLI = s0().M6(packUuid).LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C736840SoZ) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC738620SrR
    public final void mA(C736840SoZ sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        s0().M6(packUuid).LJIIZILJ(sticker);
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Pair<Integer, Integer> pairXd;
        int iIntValue;
        int iIntValue2;
        Pair pair;
        float fLJJ;
        C741830Swc c741830Swc;
        int measuredWidth;
        int offsetX;
        float fLIZ;
        float fLIZIZ;
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI;
        IEditDataDelegate iEditDataDelegateLIZLLL;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL;
        int iLIZJ;
        int iLIZ;
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI2;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<C736840SoZ> listI9 = I9(packUuid);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listI9, 10));
        Iterator it = ((ArrayList) listI9).iterator();
        while (it.hasNext()) {
            final C736840SoZ c736840SoZ = (C736840SoZ) it.next();
            IEditPageEventsDelegate iEditPageEventsDelegate = (IEditPageEventsDelegate) this.b.getValue(this, g[0]);
            Intrinsics.checkNotNullParameter(c736840SoZ, "<this>");
            InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("centerX:");
            sb.append(c736840SoZ.LJIL());
            sb.append(" centerY:");
            sb.append(c736840SoZ.LJJ());
            sb.append(" anchorX:");
            sb.append(c736840SoZ.L.LIZIZ.LIZ());
            sb.append(" anchorY:");
            sb.append(c736840SoZ.L.LIZIZ.LIZIZ());
            c743850Szs.LJIILIIL("TagSticker", "toStruct", StringBuilderCache.release(sb));
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            if (iEditPageEventsDelegate != null && (iPreviewApiDelegateLJIIJJI2 = iEditPageEventsDelegate.LJIIJJI()) != null) {
                pairXd = iPreviewApiDelegateLJIIJJI2.Xd();
            } else {
                pairXd = null;
            }
            if (pairXd != null) {
                iIntValue = pairXd.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            intRef.element = iIntValue;
            if (pairXd != null) {
                iIntValue2 = pairXd.getSecond().intValue();
            } else {
                iIntValue2 = 0;
            }
            intRef2.element = iIntValue2;
            boolean z = true;
            if (C0S4R.LIZ()) {
                C734710Sl8 c734710Sl8 = c736840SoZ.g;
                if (c734710Sl8 != null) {
                    iLIZJ = c734710Sl8.LIZJ();
                } else {
                    iLIZJ = 1;
                }
                Integer numValueOf = Integer.valueOf(iLIZJ);
                C734710Sl8 c734710Sl82 = c736840SoZ.g;
                if (c734710Sl82 != null) {
                    iLIZ = c734710Sl82.LIZ();
                } else {
                    iLIZ = 1;
                }
                pair = TuplesKt.to(numValueOf, Integer.valueOf(iLIZ));
            } else {
                C736350Snm c736350Snm = C736350Snm.LIZ;
                StickerContainer stickerContainerLIZ = C735520SmR.LIZ(c736840SoZ.LJJI());
                c736350Snm.getClass();
                pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(stickerContainerLIZ)), Integer.valueOf(C736350Snm.LJII(C735520SmR.LIZ(c736840SoZ.LJJI()))));
            }
            final int iIntValue3 = ((Number) pair.getFirst()).intValue();
            final int iIntValue4 = ((Number) pair.getSecond()).intValue();
            if (iEditPageEventsDelegate != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegate.LIZLLL()) != null && (interfaceC737310SpKLJLLILLLL = iEditDataDelegateLIZLLL.LJLLILLLL()) != null) {
                interfaceC737310SpKLJLLILLLL.LIZIZ();
            }
            if (iEditPageEventsDelegate == null || (iPreviewApiDelegateLJIIJJI = iEditPageEventsDelegate.LJIIJJI()) == null || !iPreviewApiDelegateLJIIJJI.Wd()) {
                z = false;
            }
            if (z) {
                float fLJJ2 = c736840SoZ.LJJ() * iIntValue4;
                fLJJ = (fLJJ2 - ((iIntValue4 - r2) / 2)) / intRef2.element;
            } else {
                fLJJ = c736840SoZ.LJJ();
            }
            Pair<PointF, PointF> pairUpdateLocationWhenCanvasChange = StickerUtils.INSTANCE.updateLocationWhenCanvasChange(new PointF(c736840SoZ.LJIL(), fLJJ), new PointF(c736840SoZ.LJJLIIIJJI(), c736840SoZ.LJJIL()), new Pair<>(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4)), new Pair<>(Integer.valueOf(intRef.element), Integer.valueOf(intRef2.element)));
            View coreView = c736840SoZ.LJJJJJL().LJJIII().getCoreView();
            if (coreView instanceof C741830Swc) {
                c741830Swc = (C741830Swc) coreView;
            } else {
                c741830Swc = null;
            }
            float f = pairUpdateLocationWhenCanvasChange.getFirst().x;
            if (c741830Swc != null) {
                measuredWidth = c741830Swc.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            float f2 = f - ((measuredWidth * 0.5f) / intRef.element);
            if (c741830Swc != null) {
                offsetX = c741830Swc.getOffsetX();
            } else {
                offsetX = 0;
            }
            float fLIZ2 = f2 - (offsetX / intRef.element);
            if (fLIZ2 > 1.0f || fLIZ2 < 0.0f || Float.isNaN(fLIZ2)) {
                fLIZ2 = c736840SoZ.L.LIZIZ.LIZ();
            }
            interactStickerStruct.setType(19);
            LinkedList linkedList = new LinkedList();
            final NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
            normalTrackTimeStamp.setRotation(0.0f);
            normalTrackTimeStamp.setScale(Float.valueOf(1.0f));
            if (FixTagStickerPosition.isOpen()) {
                fLIZ = fLIZ2;
            } else {
                fLIZ = c736840SoZ.L.LIZIZ.LIZ();
            }
            normalTrackTimeStamp.setX(fLIZ);
            if (FixTagStickerPosition.isOpen()) {
                fLIZIZ = pairUpdateLocationWhenCanvasChange.getFirst().y;
            } else {
                fLIZIZ = c736840SoZ.L.LIZIZ.LIZIZ();
            }
            normalTrackTimeStamp.setY(fLIZIZ);
            normalTrackTimeStamp.setStartTime(0.0f);
            normalTrackTimeStamp.setEndTime(0.0f);
            float width = c736840SoZ.LJJJJJL().getWidth();
            float f3 = 0.1f;
            if (Float.isNaN(width) || Float.isInfinite(width)) {
                width = 0.1f;
            }
            normalTrackTimeStamp.setWidth(width);
            float height = c736840SoZ.LJJJJJL().getHeight();
            if (!Float.isNaN(height) && !Float.isInfinite(height)) {
                f3 = height;
            }
            normalTrackTimeStamp.setHeight(f3);
            normalTrackTimeStamp.setGlobalWidth(intRef.element);
            normalTrackTimeStamp.setGlobalHeight(intRef2.element);
            normalTrackTimeStamp.setGlobalX(fLIZ2);
            normalTrackTimeStamp.setGlobalY(pairUpdateLocationWhenCanvasChange.getFirst().y);
            normalTrackTimeStamp.setGlobalW(pairUpdateLocationWhenCanvasChange.getSecond().x);
            normalTrackTimeStamp.setGlobalH(pairUpdateLocationWhenCanvasChange.getSecond().y);
            linkedList.add(normalTrackTimeStamp);
            try {
                C739590St0.LIZLLL(interactStickerStruct, linkedList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.tag.tag11", "tint4stistr5", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment.LJII("exception_tag_set_track", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagStickerComponentKt$toInteractStickerStruct$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("error", 1);
                        creativeMobEvent.appendParam("trackTimeStamp", "centerX=" + c736840SoZ.LJIL() + " centerY=" + c736840SoZ.LJJ() + ", 贴纸容器大小 containerWidth=" + iIntValue3 + ", containerHeight=" + iIntValue4 + ", 编辑页画幅 globalWidth=" + intRef.element + " globalHeight=" + intRef2.element + ", trackTimeStamp.globalX=" + normalTrackTimeStamp.getGlobalX() + ", trackTimeStamp.globalY=" + normalTrackTimeStamp.getGlobalY() + " trackTimeStamp.x=" + normalTrackTimeStamp.getX() + ", trackTimeStamp.y=" + normalTrackTimeStamp.getY() + " trackTimeStamp.globalW=" + normalTrackTimeStamp.getGlobalW() + ", trackTimeStamp.globalH=" + normalTrackTimeStamp.getGlobalH());
                        return Unit.INSTANCE;
                    }
                });
            }
            interactStickerStruct.imageIndex = 0;
            interactStickerStruct.tagInteraction = c736840SoZ.L.LIZIZ.LIZJ();
            interactStickerStruct.clipScope = 2;
            arrayList.add(interactStickerStruct);
        }
        return arrayList;
    }

    @Override // X.InterfaceC738620SrR
    public final C736840SoZ qD(Context context, TagInteractionStickerStruct tagStruct, String packUuid, Function1<? super C733290Siq, C733290Siq> config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagStruct, "tagStruct");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(config, "config");
        ((InterfaceC732900SiD) this.d.getValue(this, g[1])).LJJLIIIJ(packUuid);
        C736840SoZ c736840SoZ = new C736840SoZ(context, new C736940Soj(config.invoke(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735680Smh[]{new C733840Sjj(), new InterfaceC735680Smh() { // from class: X.0Soi
            @Override // X.InterfaceC735680Smh
            public final int LIZ() {
                return R.drawable.__res_0x7f083412;
            }

            @Override // X.InterfaceC735680Smh
            public final int LIZIZ() {
                return R.string.__res_0x7f11221e;
            }

            @Override // X.InterfaceC735680Smh
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC735680Smh
            public final BubbleItemType getItemType() {
                return BubbleItemType.PIN;
            }
        }, new C733700SjV()}), false, 0L, false, false, false, true, 0, -268435457, 1918)), new C736240Snb(tagStruct, 0.5f, 0.5f)), (C736950Sok) this.e.getValue(), s0().M6(packUuid).LJJIIZI());
        s0().M6(packUuid).LJIJ(c736840SoZ);
        c736840SoZ.g = s0().M6(packUuid).LJJIIZI();
        return c736840SoZ;
    }
}
