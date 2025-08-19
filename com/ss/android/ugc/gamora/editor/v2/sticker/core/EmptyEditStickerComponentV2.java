package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C694510R5y;
import X.C731040SfD;
import X.C737260SpF;
import X.C737920SqJ;
import X.InterfaceC383470Ety;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EmptyEditStickerComponentV2 extends LogicComponent<InterfaceC730710Seg> implements InterfaceC730710Seg {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(389));
    public final MutableLiveData b = new MutableLiveData();
    public final MutableLiveData c = new MutableLiveData();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> e = new MutableLiveData<>();

    @Override // X.InterfaceC730710Seg
    public final void Aq0(View view, float f, float f2, float f3) {
    }

    @Override // X.InterfaceC730710Seg
    public final void At(Effect effect, String str, StickerMobParams stickerMobParams, String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // X.InterfaceC730710Seg
    public final void B71() {
    }

    @Override // X.InterfaceC730710Seg
    public final void Ba1() {
    }

    @Override // X.InterfaceC730710Seg
    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC730710Seg
    public final void Ed(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC730710Seg
    public final void Gl0(boolean z) {
    }

    @Override // X.InterfaceC730710Seg
    public final boolean IT() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final boolean LJJIJLIJ() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void LLZILL() {
    }

    @Override // X.InterfaceC730710Seg
    public final boolean M60() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void QK() {
    }

    @Override // X.InterfaceC730710Seg
    public final void TP(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
    }

    @Override // X.InterfaceC730710Seg
    public final boolean Ua() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void ZS0(boolean z) {
    }

    @Override // X.InterfaceC730710Seg
    public final void a2() {
    }

    @Override // X.InterfaceC730710Seg
    public final void aW0() {
    }

    @Override // X.InterfaceC730710Seg
    public final void bO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC730710Seg
    public final void bp0(boolean z) {
    }

    @Override // X.InterfaceC730710Seg
    public final boolean f10(String str) {
        return true;
    }

    @Override // X.InterfaceC730710Seg
    public final void fb0(float f, float f2, float f3, View view, int i, boolean z) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC730710Seg
    public final void hc1() {
    }

    @Override // X.InterfaceC730710Seg
    public final void i90(Context context, CustomSticker sticker, String path, StickerMobParams stickerMobParams, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // X.InterfaceC730710Seg
    public final void init() {
    }

    @Override // X.InterfaceC730710Seg
    public final void k61(int i) {
    }

    @Override // X.InterfaceC730710Seg
    public final boolean mx() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void nK() {
    }

    @Override // X.InterfaceC730710Seg
    public final boolean ne() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void oQ(List<String> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
    }

    @Override // X.InterfaceC730710Seg
    public final boolean oa1() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void qi1() {
    }

    @Override // X.InterfaceC730710Seg
    public final void qr0(boolean z) {
    }

    @Override // X.InterfaceC730710Seg
    public final void xW0(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<String> B3() {
        return this.c;
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> BT0() {
        return this.e;
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<Function0<InterfaceC733950Sju>> ce() {
        return this.b;
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Boolean> n51() {
        return this.d;
    }

    @Override // X.InterfaceC730710Seg
    public final C731040SfD OA() {
        return new C731040SfD(0);
    }

    @Override // X.InterfaceC730710Seg
    public final InterfaceC737140Sp3 hf0() {
        return (InterfaceC737140Sp3) this.a.getValue();
    }

    public EmptyEditStickerComponentV2() {
        new MutableLiveData();
        new C694510R5y();
        new C694510R5y();
    }
}
