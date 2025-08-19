package com.ss.android.ugc.aweme.privewedit.adapter;

import X.AbstractC2201941Azt;
import X.AbstractC2274651Dts;
import X.AbstractC721500SBt;
import X.C0S4I;
import X.C0SCS;
import X.C0SCW;
import X.C721580SCb;
import X.InterfaceC726790SWc;
import X.InterfaceC734140SkD;
import android.view.ViewGroup;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS109S0201000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagesEditPagerSceneAdapter extends ScenePageAdapter implements C0S4I {
    public final List<ImageEditBean> a;
    public final InterfaceC726790SWc b;
    public final C0SCW c;
    public final Function2<Integer, PreviewImageItemScene, Unit> d;
    public final C0SCS e;
    public final Function2<AlsComponentBuilder, AbstractC2274651Dts, Unit> f;
    public boolean g;
    public int h;
    public final Map<Integer, ViewGroup> i;
    public final Map<Integer, PreviewImageItemScene> j;
    public boolean k;

    @Override // X.C0S4I
    public final void g8(boolean z) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // X.C0S4I
    public final Integer getCurrentPosition() {
        return Integer.valueOf(this.h);
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final PreviewImageItemScene getCurrentScene() {
        AbstractC2201941Azt currentScene = super.getCurrentScene();
        if (currentScene instanceof PreviewImageItemScene) {
            return (PreviewImageItemScene) currentScene;
        }
        return null;
    }

    @Override // X.C0S4I
    public final void LJJJJLL() {
        PreviewImageItemScene currentScene = getCurrentScene();
        if (currentScene != null) {
            currentScene.LJJJJLL();
        }
    }

    @Override // X.C0S4I
    public final void i8() {
        PreviewImageItemScene currentScene = getCurrentScene();
        if (currentScene != null) {
            currentScene.LLJJL();
        }
    }

    public final void LJJI() {
        Map<Integer, PreviewImageItemScene> map = this.j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            if (entry.getValue() instanceof PreviewImageItemScene) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene");
                PreviewImageItemScene previewImageItemScene = (PreviewImageItemScene) value;
                boolean z = this.k;
                previewImageItemScene.f11784t = z;
                C721580SCb c721580SCb = previewImageItemScene.n;
                if (c721580SCb != null) {
                    c721580SCb.setPreview(z);
                }
            }
            linkedHashMap.put(key, Unit.INSTANCE);
        }
    }

    @Override // X.C0S4I
    public final Boolean h8(int i) {
        boolean z;
        PreviewImageItemScene currentScene = getCurrentScene();
        if (currentScene != null) {
            List<BaseSticker> listLJLLI = currentScene.LLJLLL().LJLLI();
            if (listLJLLI != null && !listLJLLI.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(!z);
        }
        return null;
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    public final AbstractC2201941Azt getItem(int i) {
        PreviewImageItemScene previewImageItemScene = new PreviewImageItemScene(i, this.a.get(i), this.b, this.c, this.e, this.f);
        this.i.put(Integer.valueOf(i), previewImageItemScene.n);
        this.j.put(Integer.valueOf(i), previewImageItemScene);
        boolean z = this.k;
        previewImageItemScene.f11784t = z;
        C721580SCb c721580SCb = previewImageItemScene.n;
        if (c721580SCb != null) {
            c721580SCb.setPreview(z);
        }
        previewImageItemScene.d = new ALambdaS109S0201000_17(this, i, previewImageItemScene, 2);
        if (this.h == i) {
            previewImageItemScene.LLJJIJIIJIL(true);
        }
        return previewImageItemScene;
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        List<TextStickerV2> listBu0;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        this.i.remove(Integer.valueOf(i));
        if (object instanceof PreviewImageItemScene) {
            ((AbstractC721500SBt) object).LLJJIJIIJIL(false);
        }
        if (!this.g) {
            PreviewImageItemScene previewImageItemScene = (PreviewImageItemScene) ((LinkedHashMap) this.j).get(Integer.valueOf(i));
            if (previewImageItemScene != null) {
                if (!previewImageItemScene.LLJLLL().Qe()) {
                    InterfaceC734140SkD interfaceC734140SkDLLJZIJLIL = previewImageItemScene.LLJZIJLIL();
                    if (interfaceC734140SkDLLJZIJLIL != null && (listBu0 = interfaceC734140SkDLLJZIJLIL.Bu0(null)) != null && (!(listBu0 instanceof Collection) || !listBu0.isEmpty())) {
                        Iterator<T> it = listBu0.iterator();
                        while (it.hasNext()) {
                            if (((BaseSticker) it.next()).F) {
                                this.g = true;
                                break;
                            }
                        }
                    }
                } else {
                    this.g = true;
                    break;
                }
            }
        }
        this.j.remove(Integer.valueOf(i));
        super.destroyItem(container, i, object);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImagesEditPagerSceneAdapter(List<ImageEditBean> items, AbstractC2274651Dts parentScene, InterfaceC726790SWc gestureService, C0SCW callback, Function2<? super Integer, ? super PreviewImageItemScene, Unit> onItemBeforeSelect, C0SCS config, Function2<? super AlsComponentBuilder, ? super AbstractC2274651Dts, Unit> registerExternalComponents) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onItemBeforeSelect, "onItemBeforeSelect");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registerExternalComponents, "registerExternalComponents");
        this.a = items;
        this.b = gestureService;
        this.c = callback;
        this.d = onItemBeforeSelect;
        this.e = config;
        this.f = registerExternalComponents;
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = true;
    }
}
