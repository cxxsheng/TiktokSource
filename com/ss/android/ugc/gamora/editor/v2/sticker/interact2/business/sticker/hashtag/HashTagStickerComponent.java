package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag;

import X.C680160QfL;
import X.C680170QfM;
import X.C726540SVd;
import X.C733290Siq;
import X.C733790Sje;
import X.C734710Sl8;
import X.C737430SpW;
import X.C738800Srj;
import X.C739010Ss4;
import X.C739030Ss6;
import X.C739080SsB;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC733950Sju;
import X.InterfaceC737310SpK;
import X.InterfaceC737530Spg;
import X.InterfaceC738150Sqg;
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
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.HashTagExtraStyleFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.model.HashTagStickerBizModel;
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
public final class HashTagStickerComponent extends LogicComponent<InterfaceC738150Sqg> implements InterfaceC738150Sqg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C739030Ss6 b;
    public String c;
    public final Lazy d;
    public final C680160QfL e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final HashTagStickerComponent i;
    public final int j;
    public final String k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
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

    @Override // X.InterfaceC738150Sqg
    public final int getType() {
        return this.j;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashTagStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC738150Sqg
    public final C734710Sl8 LJJIIZI() {
        return this.b.LIZ.invoke("").LJJIIZI();
    }

    @Override // X.InterfaceC738150Sqg
    public final List<HashTagSticker> LJLLI() {
        List<BaseSticker> listLJJIIJZLJL = this.b.LIZ.invoke("").LJJIIJZLJL(this.j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof HashTagSticker) {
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
                if (obj instanceof HashTagSticker) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((HashTagSticker) it2.next()).M.LIZIZ.getContent().getHashtagName());
        }
        return arrayList3;
    }

    @Override // X.InterfaceC738150Sqg
    public final void LLLJ(String str) {
        this.c = str;
    }

    @Override // X.InterfaceC738150Sqg
    public final void mK0(HashTagSticker hashTagSticker) {
        if (hashTagSticker == null) {
            return;
        }
        this.b.LIZ.invoke(hashTagSticker.j).LJIIZILJ(hashTagSticker);
    }

    public /* synthetic */ HashTagStickerComponent(ObjectContainer objectContainer) {
        this(objectContainer, new C739030Ss6(new ALambdaS848S0100000_17(objectContainer, 1193), new ALambdaS848S0100000_17(objectContainer, 1194), new ALambdaS848S0100000_17(objectContainer, 1195), new ALambdaS901S0100000_17(objectContainer, 919)));
    }

    @Override // X.InterfaceC738150Sqg
    public final void to0(HashTagSticker hashTagSticker, boolean z) {
        if (hashTagSticker == null) {
            return;
        }
        hashTagSticker.w = z;
    }

    @Override // X.InterfaceC738150Sqg
    public final void zc1(HashTagSticker hashTagSticker, boolean z) {
        if (hashTagSticker == null) {
            return;
        }
        hashTagSticker.N.setVisible(z);
    }

    @Override // X.InterfaceC738150Sqg
    public final HashTagSticker V3(HashTagSticker sticker, HashtagStruct hashTagStruct) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(hashTagStruct, "hashTagStruct");
        sticker.M.LIZIZ.setContent(hashTagStruct);
        sticker.LJJJJJL().LJJIIJ();
        return sticker;
    }

    public HashTagStickerComponent(ObjectContainer diContainer, C739030Ss6 componentConfig) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.a = diContainer;
        this.b = componentConfig;
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC737530Spg.class);
        this.e = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1197));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(398));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1196));
        this.i = this;
        this.j = 2009;
        this.k = "HashTagStickerComponent";
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<HashTagSticker> listLJLLI = LJLLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJLLI, 10));
        Iterator it = ((ArrayList) listLJLLI).iterator();
        while (it.hasNext()) {
            arrayList.add(C739010Ss4.LIZJ((HashTagSticker) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.e.getValue(this, l[0])));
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
                sb.append("[HashTagStickerComponent:stickerOutsideVideo] getAllStickers true: ");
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
            if (obj instanceof HashTagSticker) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C739010Ss4.LIZJ((HashTagSticker) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.e.getValue(this, l[0])));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC738150Sqg
    public final HashTagSticker wi0(Context context, HashtagStruct hashTagStruct, StickerMobParams stickerMobParams, String str, Function1<? super C733290Siq, C733290Siq> config) {
        C733290Siq c733290Siq;
        String str2;
        EditStickerAdaptApi editStickerAdaptApi;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        IEditDataDelegate iEditDataDelegateLIZLLL;
        IEditDataDelegate iEditDataDelegateLIZLLL2;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL;
        InterfaceC737310SpK interfaceC737310SpKLJLLILLLL2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hashTagStruct, "hashTagStruct");
        Intrinsics.checkNotNullParameter(config, "config");
        C739080SsB c739080SsBLIZ = C739010Ss4.LIZ(hashTagStruct, this.b.LIZLLL.invoke().intValue());
        C733290Siq c733290Siq2 = c739080SsBLIZ.LIZ;
        HashTagStickerBizModel hashTagStickerBizModel = c739080SsBLIZ.LIZIZ;
        boolean z = true;
        List listLIZLLL = C733790Sje.LIZLLL(new BubbleItemType[]{BubbleItemType.EDIT});
        if (c733290Siq2 != null) {
            c733290Siq = C733290Siq.LIZ(c733290Siq2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, listLIZLLL, false, false, false, -1, 2046);
        } else {
            c733290Siq = new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, listLIZLLL, false, 0L, false, false, false, false, 0, -1, 2046);
        }
        C733290Siq c733290SiqInvoke = config.invoke(c733290Siq);
        hashTagStickerBizModel.setExtraStyle(((HashTagExtraStyleFetcher) this.f.getValue()).LJ());
        String str3 = this.c;
        if (str3 != null) {
            hashTagStickerBizModel.setEffectId(str3);
        }
        String str4 = "";
        HashTagSticker hashTagSticker = new HashTagSticker(context, this.j, new C739080SsB(c733290SiqInvoke, hashTagStickerBizModel), (C738800Srj) this.h.getValue(), this.b.LIZ.invoke("").LJJIIZI());
        hashTagSticker.i = stickerMobParams;
        if (!ToolsVideoTemplateMainRatio.LIZ() || (editStickerAdaptApi = (EditStickerAdaptApi) this.a.LJIILIIL(null, EditStickerAdaptApi.class)) == null || (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) == null || (((iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) == null || (interfaceC737310SpKLJLLILLLL2 = iEditDataDelegateLIZLLL.LJLLILLLL()) == null || !interfaceC737310SpKLJLLILLLL2.LJIIJJI()) && ((iEditDataDelegateLIZLLL2 = iEditPageEventsDelegateJy.LIZLLL()) == null || (interfaceC737310SpKLJLLILLLL = iEditDataDelegateLIZLLL2.LJLLILLLL()) == null || !interfaceC737310SpKLJLLILLLL.LJIIIZ()))) {
            z = false;
        }
        hashTagSticker.o = z;
        Function1<String, InterfaceC733950Sju> function1 = this.b.LIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        function1.invoke(str2).LJIJ(hashTagSticker);
        Function1<String, InterfaceC733950Sju> function12 = this.b.LIZ;
        if (str != null) {
            str4 = str;
        }
        hashTagSticker.g = function12.invoke(str4).LJJIIZI();
        return hashTagSticker;
    }
}
