package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention;

import X.C680160QfL;
import X.C680170QfM;
import X.C726540SVd;
import X.C733290Siq;
import X.C733790Sje;
import X.C734710Sl8;
import X.C737010Soq;
import X.C737040Sot;
import X.C737430SpW;
import X.C738640SrT;
import X.C738660SrV;
import X.C738690SrY;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC733950Sju;
import X.InterfaceC737020Sor;
import X.InterfaceC737310SpK;
import X.InterfaceC738680SrX;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.MentionExtraStyleFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.mention.model.MentionStickerBizModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MentionStickerComponent extends LogicComponent<InterfaceC738680SrX> implements InterfaceC738680SrX, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C738690SrY b;
    public final C680160QfL c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public String h;
    public final int i;
    public final String j;
    public final MentionStickerComponent k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC738680SrX
    public final int getType() {
        return this.i;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MentionStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC738680SrX
    public final C734710Sl8 LJJIIZI() {
        return this.b.LIZ.invoke("").LJJIIZI();
    }

    @Override // X.InterfaceC738680SrX
    public final List<C737040Sot> LJLLI() {
        List<BaseSticker> listLJJIIJZLJL = this.b.LIZ.invoke("").LJJIIJZLJL(this.i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C737040Sot) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC738860Srp
    public final List<String> LLJ() {
        List<InterfaceC733950Sju> listInvoke = this.b.LIZIZ.invoke();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            List<BaseSticker> listLJLLI = ((InterfaceC733950Sju) it.next()).LJLLI();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C737040Sot) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt___CollectionsKt.toList(arrayList2));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C737040Sot) it2.next()).M.LIZIZ.getContent().getUsername());
        }
        return arrayList3;
    }

    @Override // X.InterfaceC738680SrX
    public final void LLLJ(String str) {
        this.h = str;
    }

    @Override // X.InterfaceC738680SrX
    public final void ms0(C737040Sot c737040Sot) {
        if (c737040Sot == null) {
            return;
        }
        this.b.LIZ.invoke(c737040Sot.j).LJIIZILJ(c737040Sot);
    }

    public /* synthetic */ MentionStickerComponent(ObjectContainer objectContainer) {
        this(objectContainer, new C738690SrY(new ALambdaS848S0100000_17(objectContainer, 1224), new ALambdaS848S0100000_17(objectContainer, 1225), new ALambdaS848S0100000_17(objectContainer, 1226), new ALambdaS901S0100000_17(objectContainer, 930)));
    }

    @Override // X.InterfaceC738680SrX
    public final void fU0(C737040Sot c737040Sot, boolean z) {
        if (c737040Sot == null) {
            return;
        }
        c737040Sot.w = z;
    }

    @Override // X.InterfaceC738680SrX
    public final void Tw(C737040Sot c737040Sot, boolean z) {
        if (c737040Sot == null) {
            return;
        }
        c737040Sot.N.setVisible(z);
    }

    @Override // X.InterfaceC738680SrX
    public final C737040Sot q60(C737040Sot sticker, MentionStruct mentionStruct) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(mentionStruct, "mentionStruct");
        sticker.M.LIZIZ.setContent(mentionStruct);
        sticker.LJJJJJL().LJJIIJ();
        return sticker;
    }

    public MentionStickerComponent(ObjectContainer diContainer, C738690SrY componentConfig) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.a = diContainer;
        this.b = componentConfig;
        this.c = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC737020Sor.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1228));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(401));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1227));
        this.i = 2008;
        this.j = "MentionStickerComponent";
        this.k = this;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<C737040Sot> listLJLLI = LJLLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJLLI, 10));
        Iterator it = ((ArrayList) listLJLLI).iterator();
        while (it.hasNext()) {
            arrayList.add(C738640SrT.LIZ((C737040Sot) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.c.getValue(this, l[0])));
        }
        return arrayList;
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF videoRect, InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(videoRect, "videoRect");
        Iterator it = ((ArrayList) LJLLI()).iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            RectF rectFLIZ = C726540SVd.LIZ(baseSticker.LJJJJJ());
            if (rectFLIZ.top < videoRect.top || rectFLIZ.bottom > videoRect.bottom) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[MentionStickerComponent:stickerOutsideVideo] getAllStickers true: ");
                sb.append(baseSticker);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<BaseSticker> listLJLLI = this.b.LIZ.invoke(packUuid).LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C737040Sot) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C738640SrT.LIZ((C737040Sot) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.c.getValue(this, l[0])));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC738680SrX
    public final C737040Sot mL(Context context, MentionStruct mentionStruct, StickerMobParams stickerMobParams, String str, Function1<? super C733290Siq, C733290Siq> config) {
        C733290Siq c733290Siq;
        String str2;
        EditStickerAdaptApi editStickerAdaptApi;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        IEditDataDelegate iEditDataDelegateLIZLLL;
        IEditDataDelegate iEditDataDelegateLIZLLL2;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mentionStruct, "mentionStruct");
        Intrinsics.checkNotNullParameter(config, "config");
        int iIntValue = this.b.LIZLLL.invoke().intValue();
        C738660SrV c738660SrV = new C738660SrV(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, iIntValue, 0, iIntValue, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -81921, 2047), new MentionStickerBizModel(mentionStruct, null, null));
        C733290Siq c733290Siq2 = c738660SrV.LIZ;
        MentionStickerBizModel mentionStickerBizModel = c738660SrV.LIZIZ;
        mentionStickerBizModel.setExtraStyle(((MentionExtraStyleFetcher) this.e.getValue()).LJ());
        String str3 = this.h;
        if (str3 != null) {
            mentionStickerBizModel.setEffectId(str3);
        }
        boolean z = true;
        List listLIZLLL = C733790Sje.LIZLLL(new BubbleItemType[]{BubbleItemType.EDIT});
        if (c733290Siq2 != null) {
            c733290Siq = C733290Siq.LIZ(c733290Siq2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, listLIZLLL, false, false, false, -1, 2046);
        } else {
            c733290Siq = new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, listLIZLLL, false, 0L, false, false, false, false, 0, -1, 2046);
        }
        C733290Siq c733290SiqInvoke = config.invoke(c733290Siq);
        String str4 = "";
        C737040Sot c737040Sot = new C737040Sot(context, this.i, new C738660SrV(c733290SiqInvoke, mentionStickerBizModel), (C737010Soq) this.g.getValue(), this.b.LIZ.invoke("").LJJIIZI());
        c737040Sot.i = stickerMobParams;
        if (!ToolsVideoTemplateMainRatio.LIZ() || (editStickerAdaptApi = (EditStickerAdaptApi) this.a.LJIILIIL(null, EditStickerAdaptApi.class)) == null || (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) == null || (((iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) == null || (interfaceC737310SpKLJLLILLLL2 = iEditDataDelegateLIZLLL.LJLLILLLL()) == null || !interfaceC737310SpKLJLLILLLL2.LJIIJJI()) && ((iEditDataDelegateLIZLLL2 = iEditPageEventsDelegateJy.LIZLLL()) == null || (interfaceC737310SpKLJLLILLLL = iEditDataDelegateLIZLLL2.LJLLILLLL()) == null || !interfaceC737310SpKLJLLILLLL.LJIIIZ()))) {
            z = false;
        }
        c737040Sot.o = z;
        Function1<String, InterfaceC733950Sju> function1 = this.b.LIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        function1.invoke(str2).LJIJ(c737040Sot);
        Function1<String, InterfaceC733950Sju> function12 = this.b.LIZ;
        if (str != null) {
            str4 = str;
        }
        c737040Sot.g = function12.invoke(str4).LJJIIZI();
        return c737040Sot;
    }
}
