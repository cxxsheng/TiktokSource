package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C0SPT;
import X.C0UCE;
import X.C2312821FYf;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C732440ShT;
import X.C732460ShV;
import X.C732470ShW;
import X.C743850Szs;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes10.dex */
public final class InfiniGestureServiceDelegate implements C0SPT, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public final Map<String, C732460ShV> h;
    public final MutableSharedFlow<C732440ShT> i;
    public C2312821FYf j;
    public final Lazy k;

    @Override // X.C0SPT
    public final void LJFF() {
        this.j = null;
    }

    @Override // X.C0SPT
    public final C2312821FYf LIZIZ() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final EditStickerAdaptApi LJII() {
        return (EditStickerAdaptApi) this.c.getValue(this, l[1]);
    }

    public final InfiniWindowsPreviewApi LJIIIIZZ() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, l[0]);
    }

    @Override // X.InterfaceC726790SWc
    public final FrameLayout getRootView() {
        return (FrameLayout) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniGestureServiceDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniGestureServiceDelegate.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniGestureServiceDelegate.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniGestureServiceDelegate.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniGestureServiceDelegate.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0SPT
    public final void LIZJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.j = interactItem;
    }

    @Override // X.InterfaceC726790SWc
    public final void LIZ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        Iterator it = ((LinkedHashMap) this.h).entrySet().iterator();
        while (it.hasNext()) {
            C732470ShW c732470ShW = ((C732460ShV) ((Map.Entry) it.next()).getValue()).LIZ;
            c732470ShW.getClass();
            ((ArrayList) c732470ShW.LIZ).remove(interactItem);
        }
    }

    @Override // X.InterfaceC726790SWc
    public final void LJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        String uuid = LJIIIIZZ().r5().getData().getUuid();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
        Object c732460ShV = linkedHashMap.get(uuid);
        if (c732460ShV == null) {
            c732460ShV = new C732460ShV();
            linkedHashMap.put(uuid, c732460ShV);
        }
        C732470ShW c732470ShW = ((C732460ShV) c732460ShV).LIZ;
        c732470ShW.getClass();
        ((ArrayList) c732470ShW.LIZ).add(0, interactItem);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(c732470ShW.LIZ, c732470ShW.LIZJ);
    }

    public InfiniGestureServiceDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 708));
        this.h = new LinkedHashMap();
        this.i = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 707));
    }

    public final void LJIIIZ(MutableSharedFlow mutableSharedFlow, C732440ShT c732440ShT) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(((LifecycleOwner) this.g.getValue()).getLifecycle()), Dispatchers.getMain().getImmediate(), null, new InfiniGestureServiceDelegate$send$1(mutableSharedFlow, c732440ShT, null), 2, null);
    }

    @Override // X.C0SPT
    public final void LIZLLL(String curPackUuid, C2312821FYf interactItem) {
        Object next;
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        Iterator<T> it = LJIIIIZZ().Ae().LJJIJLIJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), curPackUuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = (InterfaceC741680SwN) next;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = LJIIIIZZ().r5();
        }
        int iIndexOf = LJIIIIZZ().Ae().LJJIJLIJ().indexOf(interfaceC741680SwNR5);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index: ");
        sb.append(iIndexOf);
        sb.append(" item:");
        sb.append(interactItem);
        c743850Szs.LJIILLIIL("GestureService", "addInteractView", StringBuilderCache.release(sb));
        String uuid = interfaceC741680SwNR5.getData().getUuid();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
        Object c732460ShV = linkedHashMap.get(uuid);
        if (c732460ShV == null) {
            c732460ShV = new C732460ShV();
            linkedHashMap.put(uuid, c732460ShV);
        }
        C732470ShW c732470ShW = ((C732460ShV) c732460ShV).LIZ;
        c732470ShW.getClass();
        ((ArrayList) c732470ShW.LIZ).add(0, interactItem);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(c732470ShW.LIZ, c732470ShW.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0240 A[LOOP:9: B:94:0x023a->B:96:0x0240, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.tools.sticker.manager.BaseSticker LJI(final X.InterfaceC741680SwN r21, final int r22, final int r23, float r24, float r25) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniGestureServiceDelegate.LJI(X.0SwN, int, int, float, float):com.ss.android.ugc.tools.sticker.manager.BaseSticker");
    }
}
