package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C03NA;
import X.C692300Qyv;
import X.C724500SNh;
import X.C733600SjL;
import Y.AObjectS287S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ReadTextConfig extends AbsBottomBarItemConfig {
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825ca;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.READ_TEXT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        if (LJIILLIIL()) {
            return "更换音色";
        }
        return "读文字";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        if (LJIILLIIL()) {
            return "更换音色";
        }
        return "读文字";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        MutableLiveData mutableLiveDataPU0;
        C692300Qyv hasReadTextAudio;
        ADVEditorStickerApi aDVEditorStickerApi = (ADVEditorStickerApi) this.j.getValue();
        if (aDVEditorStickerApi != null && (hasReadTextAudio = aDVEditorStickerApi.getHasReadTextAudio()) != null) {
            hasReadTextAudio.observe(this.o, new AObjectS287S0100000_17(this, 59));
        }
        ADVEditorStickerApi aDVEditorStickerApi2 = (ADVEditorStickerApi) this.j.getValue();
        if (aDVEditorStickerApi2 != null && (mutableLiveDataPU0 = aDVEditorStickerApi2.pU0()) != null) {
            mutableLiveDataPU0.observe(this.o, new C03NA(new ALambdaS901S0100000_17(this, 289)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILLIIL() {
        BaseSticker baseSticker;
        MutableLiveData mutableLiveDataPU0;
        ADVEditorStickerApi aDVEditorStickerApi = (ADVEditorStickerApi) this.j.getValue();
        if (aDVEditorStickerApi != null && (mutableLiveDataPU0 = aDVEditorStickerApi.pU0()) != null) {
            baseSticker = (BaseSticker) mutableLiveDataPU0.getValue();
        } else {
            baseSticker = null;
        }
        if (baseSticker instanceof TextStickerV2) {
            return ((TextStickerV2) baseSticker).LLIILII().LIZIZ.getHasReadTextAudio();
        }
        if (baseSticker instanceof C733600SjL) {
            return ((C733600SjL) baseSticker).L.LIZIZ.getHasReadTextAudio();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        LIZJ().uC0().LIZIZ((C724500SNh) this.p.getValue());
    }

    public ReadTextConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(233));
    }
}
