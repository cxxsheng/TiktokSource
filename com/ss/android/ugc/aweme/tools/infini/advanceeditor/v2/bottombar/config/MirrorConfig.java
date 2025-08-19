package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C03KN;
import X.C680160QfL;
import X.C680170QfM;
import X.C724500SNh;
import X.C733480Sj9;
import X.C759160TjT;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MirrorConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final C680160QfL p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "镜像";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825c4;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "镜像";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.MIRROR;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MirrorConfig.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/textsticker/ADVEditorStickerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        MutableLiveData mutableLiveDataPU0;
        ADVEditorStickerApi aDVEditorStickerApi = (ADVEditorStickerApi) this.p.getValue(this, r[0]);
        if (aDVEditorStickerApi != null && (mutableLiveDataPU0 = aDVEditorStickerApi.pU0()) != null) {
            mutableLiveDataPU0.observe(this.o, new C03KN(new ALambdaS901S0100000_17(this, 284)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        BaseSticker baseSticker;
        StickerMobParams stickerMobParams;
        MutableLiveData mutableLiveDataPU0;
        ADVEditorStickerApi aDVEditorStickerApi = (ADVEditorStickerApi) this.p.getValue(this, r[0]);
        if (aDVEditorStickerApi != null && (mutableLiveDataPU0 = aDVEditorStickerApi.pU0()) != null) {
            baseSticker = (BaseSticker) mutableLiveDataPU0.getValue();
        } else {
            baseSticker = null;
        }
        if ((baseSticker instanceof C733480Sj9) && !C759160TjT.LIZLLL(Boolean.valueOf(baseSticker.a.LJJIII)) && ((stickerMobParams = baseSticker.i) == null || !StickerItemModelExtensionKt.LIZ(stickerMobParams))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        LIZJ().uC0().LIZIZ((C724500SNh) this.q.getValue());
    }

    public MirrorConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = C680170QfM.LIZIZ(diContainer, ADVEditorStickerApi.class);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(230));
    }
}
