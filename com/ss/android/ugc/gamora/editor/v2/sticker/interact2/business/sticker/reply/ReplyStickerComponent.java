package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.reply;

import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C733290Siq;
import X.C733790Sje;
import X.C734710Sl8;
import X.C737070Sow;
import X.C737110Sp0;
import X.C737120Sp1;
import X.C737130Sp2;
import X.C739670St8;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737580Spl;
import android.content.Context;
import android.graphics.PointF;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ReplyStickerComponent extends LogicComponent<InterfaceC737580Spl> implements InterfaceC737580Spl, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final String f;
    public final ReplyStickerComponent g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.g;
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

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.d.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReplyStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public final List<C737070Sow> LJLLI() {
        List<BaseSticker> listLJJIIJZLJL;
        CommentVideoModel commentVideoModel = jy().LIZLLL().getCommentVideoModel();
        if (commentVideoModel == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        InterfaceC733950Sju interfaceC733950Sju = (InterfaceC733950Sju) this.c.getValue();
        if (interfaceC733950Sju != null && (listLJJIIJZLJL = interfaceC733950Sju.LJJIIJZLJL(C739670St8.LIZ(commentVideoModel))) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJIIJZLJL) {
                if (obj instanceof C737070Sow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public ReplyStickerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1248));
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1247));
        this.f = "ReplyStickerComponent";
        this.g = this;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<C737070Sow> listLJLLI = LJLLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJLLI, 10));
        Iterator<T> it = listLJLLI.iterator();
        while (it.hasNext()) {
            arrayList.add(C739670St8.LIZIZ((C737070Sow) it.next(), sizeConfig, coordinateConfig, jy()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<C737070Sow> listLJLLI = LJLLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJLLI, 10));
        Iterator<T> it = listLJLLI.iterator();
        while (it.hasNext()) {
            arrayList.add(C739670St8.LIZIZ((C737070Sow) it.next(), sizeConfig, coordinateConfig, jy()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC737580Spl
    public final C737070Sow pd0(Context context, CommentVideoModel commentVideoModel, Function1 config) {
        List listLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commentVideoModel, "commentVideoModel");
        Intrinsics.checkNotNullParameter(config, "config");
        int duration = jy().getEditor().getDuration();
        if (commentVideoModel.isVideoReply()) {
            listLIZLLL = C733790Sje.LIZLLL(new BubbleItemType[]{BubbleItemType.PLAY_VIDEO});
        } else if (commentVideoModel.isCommentVideoNewType() || C2268221DjV.LIZ().LIZLLL().enableCommentStickerNative()) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listLIZLLL = C733790Sje.LIZLLL(new BubbleItemType[]{BubbleItemType.SET_TIME_RANGE});
        }
        C737120Sp1 c737120Sp1 = new C737120Sp1(new C733290Siq(commentVideoModel.getCenterX(), commentVideoModel.getCenterY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, commentVideoModel.getRotate(), commentVideoModel.getScale(), 0.0f, 0.0f, 0.0f, 0, commentVideoModel.getStartTime(), duration, commentVideoModel.getStartTime(), duration, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, listLIZLLL, false, 0L, false, false, false, false, 0, -123268, 2046), new C737130Sp2(commentVideoModel));
        C737070Sow c737070Sow = new C737070Sow(context, C739670St8.LIZ(commentVideoModel), new C737120Sp1((C733290Siq) config.invoke(c737120Sp1.LIZ), c737120Sp1.LIZIZ), (C737110Sp0) this.e.getValue(), ((InterfaceC733950Sju) this.c.getValue()).LJJIIZI());
        InterfaceC733950Sju interfaceC733950Sju = (InterfaceC733950Sju) this.c.getValue();
        if (interfaceC733950Sju != null) {
            interfaceC733950Sju.LJIJ(c737070Sow);
        }
        c737070Sow.g = ((InterfaceC733950Sju) this.c.getValue()).LJJIIZI();
        return c737070Sow;
    }
}
