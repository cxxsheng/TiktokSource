package com.ss.android.ugc.aweme.editSticker.infosticker;

import X.C0SFO;
import X.C0SZ4;
import X.C733290Siq;
import X.C733480Sj9;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC733950Sju;
import X.InterfaceC734980SlZ;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerComponent extends LogicComponent<C0SZ4> implements C0SZ4, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC734980SlZ b;
    public final Lazy c;
    public final Lazy d;
    public final InfoStickerComponent e;
    public final MutableLiveData<C733480Sj9> f;
    public final MutableLiveData<C733480Sj9> g;
    public final MutableLiveData<C733480Sj9> h;
    public final MutableLiveData<C733480Sj9> i;
    public final MutableLiveData<C733480Sj9> j;

    @Override // X.C0SZ4
    public final boolean L9() {
        return false;
    }

    @Override // X.C0SZ4
    public final void dN(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.C0SZ4
    public final MutableLiveData Ig0() {
        return this.i;
    }

    @Override // X.C0SZ4
    public final MutableLiveData TT() {
        return this.f;
    }

    @Override // X.C0SZ4
    public final MutableLiveData Ya0() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SZ4
    public final MutableLiveData sZ0() {
        return this.h;
    }

    @Override // X.C0SZ4
    public final MutableLiveData AI0() {
        return new MutableLiveData();
    }

    @Override // X.C0SZ4
    public final LiveData<C733480Sj9> su0() {
        return su0();
    }

    public final InterfaceC733950Sju t0() {
        return (InterfaceC733950Sju) this.c.getValue();
    }

    @Override // X.C0SZ4
    public final List<C733480Sj9> b60() {
        List<BaseSticker> listLJLLI = t0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.C0SZ4
    public final void LJJJJZ() {
        List<BaseSticker> listLJJIIJZLJL = t0().LJJIIJZLJL(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Zn((C733480Sj9) it.next(), false);
        }
        List<BaseSticker> listLJJIIJZLJL2 = t0().LJJIIJZLJL(11);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJJIIJZLJL2) {
            if (obj2 instanceof C733480Sj9) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Zn((C733480Sj9) it2.next(), false);
        }
    }

    @Override // X.C0SZ4
    public final void qo() {
        List<BaseSticker> listLJJIIJZLJL = t0().LJJIIJZLJL(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Ly((C733480Sj9) it.next());
        }
        List<BaseSticker> listLJJIIJZLJL2 = t0().LJJIIJZLJL(11);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJJIIJZLJL2) {
            if (obj2 instanceof C733480Sj9) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Ly((C733480Sj9) it2.next());
        }
    }

    @Override // X.C0SZ4
    public final void Ly(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        t0().LJIILIIL(sticker);
    }

    @Override // X.C0SZ4
    public final void Qr(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.g.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void X11(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.j.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void fT(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.h.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void gg1(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.f.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void xJ(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.i.setValue(sticker);
    }

    @Override // X.C0SZ4
    public final void LL0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.b.LIZJ().invoke(sticker, Integer.valueOf(sticker.L.LIZIZ.getIndex()), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    @Override // X.C0SZ4
    public final void PK0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.b.LJII().invoke(sticker, Integer.valueOf(sticker.L.LIZIZ.getIndex()), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    @Override // X.C0SZ4
    public final void ZB(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.L.LIZIZ.isPin()) {
            int index = sticker.L.LIZIZ.getIndex();
            this.b.LJFF().invoke(Integer.valueOf(index), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
            sticker.L.LIZIZ.setPin(false);
            sticker.f2231O.LJJIIZ().LJII();
        }
    }

    @Override // X.C0SZ4
    public final void Mp(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<BaseSticker> listLJJIIJZLJL = t0().LJJIIJZLJL(sticker.LJJLI());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (!Intrinsics.areEqual(obj, sticker)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BaseSticker) it.next()).LJJJJJL().LJJI(sticker.LJJJJZI());
        }
    }

    @Override // X.C0SZ4
    public final C733480Sj9 g31(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<BaseSticker> listLJLLI = t0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listLJLLI) {
            if (obj2 instanceof C733480Sj9) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                obj = next;
                break;
            }
        }
        return (C733480Sj9) obj;
    }

    @Override // X.C0SZ4
    public final void jO0(String str) {
        List<BaseSticker> listLJLLI = t0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C733480Sj9) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C733480Sj9) next).L.LIZIZ.getInPixelTemplate()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Ly((C733480Sj9) it2.next());
        }
    }

    @Override // X.C0SZ4
    public final void lW0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<BaseSticker> listLJJIIJZLJL = t0().LJJIIJZLJL(sticker.LJJLI());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (!Intrinsics.areEqual(obj, sticker)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker = (BaseSticker) it.next();
            baseSticker.LLFFF(sticker.LJIL());
            baseSticker.LLFII(sticker.LJJ());
        }
    }

    @Override // X.C0SZ4
    public final void Zn(C733480Sj9 sticker, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        PK0(sticker);
        Ly(sticker);
    }

    public InfoStickerComponent(ObjectContainer diContainer, InterfaceC734980SlZ editor) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = diContainer;
        this.b = editor;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 75));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 74));
        this.e = this;
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
    }

    @Override // X.C0SZ4
    public final void O40(String str, String str2) {
        if (str != null) {
            List<BaseSticker> listLJLLI = t0().LJLLI();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                PK0((C733480Sj9) it2.next());
            }
        }
    }

    @Override // X.C0SZ4
    public final void Zp(String str, String str2) {
        if (str != null) {
            List<BaseSticker> listLJLLI = t0().LJLLI();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), str)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Ly((C733480Sj9) it2.next());
            }
        }
    }

    @Override // X.C0SZ4
    public final void Ai1(FragmentActivity context, List models, List features) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(features, "features");
        Iterator it = models.iterator();
        while (it.hasNext()) {
            C0SFO c0sfo = (C0SFO) it.next();
            if (c0sfo.LIZIZ.getInfoStickerType() == 11) {
                lc0(context, c0sfo.LIZ, c0sfo.LIZIZ, features, "");
            } else if (c0sfo.LIZIZ.getInfoStickerType() == 0) {
                AV(0, context, c0sfo.LIZ, c0sfo.LIZIZ, "", features);
            }
        }
    }

    @Override // X.C0SZ4
    public final C733480Sj9 lc0(Context context, C733290Siq c733290Siq, InfoStickerBizModel bizModel, List<? extends BubbleItemType> features, String curPackUuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C733480Sj9 c733480Sj9S0 = s0(context, 11, c733290Siq, bizModel, features);
        t0().LJIJ(c733480Sj9S0);
        c733480Sj9S0.g = t0().LJJIIZI();
        return c733480Sj9S0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C733480Sj9 s0(android.content.Context r47, int r48, X.C733290Siq r49, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel r50, java.util.List<? extends com.ss.android.ugc.tools.sticker.bubble.BubbleItemType> r51) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.infosticker.InfoStickerComponent.s0(android.content.Context, int, X.0Siq, com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel, java.util.List):X.0Sj9");
    }

    @Override // X.C0SZ4
    public final C733480Sj9 AV(int i, FragmentActivity context, C733290Siq c733290Siq, InfoStickerBizModel bizModel, String curPackUuid, List features) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C733480Sj9 c733480Sj9S0 = s0(context, i, c733290Siq, bizModel, features);
        t0().LJIJ(c733480Sj9S0);
        c733480Sj9S0.g = t0().LJJIIZI();
        return c733480Sj9S0;
    }
}
