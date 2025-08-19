package com.ss.android.ugc.aweme.sticker.generic.view.page.holder;

import X.AbstractC1390720mBX;
import X.C1354350lEs;
import X.C1369740ldh;
import X.C1826750xWo;
import X.C1827240xXb;
import X.C709000Rkl;
import X.C779970Ubw;
import X.InterfaceC1825220xUL;
import X.InterfaceC700690RTs;
import X.ViewOnTouchListenerC1018903rs;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcher;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class GenericEffectViewHolder extends BaseStickerViewHolder<GenericEffectPanelModel> implements View.OnClickListener, InterfaceC700690RTs {
    public final EffectResourceStickerView a;
    public final IGenericEffectDataManager b;
    public final GenericEffectPanelActions c;
    public InterfaceC1825220xUL<GenericEffectPanelModel> d;
    public AutoUseGenericEffectMatcher e;
    public C1827240xXb f;

    public final AutoUseGenericEffectMatcher getAutoUseMatcher() {
        return this.e;
    }

    public final IGenericEffectDataManager getGenericEffectDataManager() {
        return this.b;
    }

    public final GenericEffectPanelActions getUiAction() {
        return this.c;
    }

    @Override // X.InterfaceC700690RTs
    public final void LJJJZ() {
        this.a.LJIJ(true);
    }

    @Override // X.InterfaceC700690RTs
    public void LLLLL() {
        this.a.LJIJ(false);
    }

    public final void setAutoUseMatcher(AutoUseGenericEffectMatcher autoUseGenericEffectMatcher) {
        this.e = autoUseGenericEffectMatcher;
    }

    public void k2(GenericEffectPanelModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.itemView.setContentDescription(data.getName());
    }

    public void onClick(View view) {
        int adapterPosition;
        ViewEventTracker.onViewClick(view);
        GenericEffectPanelModel data = getData();
        if (data == null || -1 == (adapterPosition = getAdapterPosition())) {
            return;
        }
        this.d.requestSelectSticker(j2(data, adapterPosition));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void enableItemTouchScale(boolean z, float f) {
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new ViewOnTouchListenerC1018903rs(f, this.a));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, null);
        }
    }

    public C709000Rkl<GenericEffectPanelModel> j2(GenericEffectPanelModel effect, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "effect");
        int categoryPosition = getCategoryPosition();
        C1827240xXb c1827240xXb = this.f;
        if (c1827240xXb != null) {
            z = c1827240xXb.LJJJJZ;
        } else {
            z = true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("tab_type", "main_panel");
        return new C709000Rkl<>(effect, i, categoryPosition, z, false, true, bundle, this, null, new ALambdaS867S0100000_36(this, 862), 272);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindDataActual(GenericEffectPanelModel genericEffectPanelModel, int i) {
        String str;
        boolean z;
        Function0<AbstractC1390720mBX> function0;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Function0<AbstractC1390720mBX> function02;
        AbstractC1390720mBX abstractC1390720mBXInvoke2;
        Function0<AbstractC1390720mBX> function03;
        AbstractC1390720mBX abstractC1390720mBXInvoke3;
        StickerIconOptiConfig stickerIconOptiConfig;
        StickerIconOptiConfig stickerIconOptiConfig2;
        StickerIconOptiConfig stickerIconOptiConfig3;
        C1827240xXb c1827240xXb;
        GenericEffectPanelModel data = genericEffectPanelModel;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.getName());
        String str2 = data.LJI;
        if (str2 == null || str2.length() == 0 || ((c1827240xXb = this.f) != null && c1827240xXb.LJJJJL)) {
            str = data.LJFF;
        } else {
            str = data.LJI;
        }
        if (str != null) {
            C1827240xXb c1827240xXb2 = this.f;
            if (c1827240xXb2 != null && (stickerIconOptiConfig3 = c1827240xXb2.LJJJJIZL) != null && stickerIconOptiConfig3.getEnable()) {
                z = true;
            } else {
                z = false;
            }
            AbstractC1390720mBX abstractC1390720mBX = null;
            if (z) {
                AVFresco.FrescoConfig frescoConfig = new AVFresco.FrescoConfig(this.a.getImageView());
                frescoConfig.url(str);
                if (this.b.getEffectIconClickTime() != -1 || this.b.LJIILL() != -1) {
                    StickerIconLoadListener.LIZ.getClass();
                    frescoConfig.requestListener(new C779970Ubw());
                    frescoConfig.controllerListener(new C1826750xWo(this.b, getLoadIconCallback()));
                }
                C1827240xXb c1827240xXb3 = this.f;
                if (c1827240xXb3 != null && (stickerIconOptiConfig2 = c1827240xXb3.LJJJJIZL) != null && stickerIconOptiConfig2.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                }
                C1827240xXb c1827240xXb4 = this.f;
                if (c1827240xXb4 != null && (stickerIconOptiConfig = c1827240xXb4.LJJJJIZL) != null && stickerIconOptiConfig.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                AVFresco aVFresco = AVFresco.INSTANCE;
                C1827240xXb c1827240xXb5 = this.f;
                if (c1827240xXb5 != null && (function03 = c1827240xXb5.LJJJJJL) != null && (abstractC1390720mBXInvoke3 = function03.invoke()) != null) {
                    abstractC1390720mBXInvoke3.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_1"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke3;
                }
                aVFresco.getClass();
                AVFresco.LIZ(frescoConfig, abstractC1390720mBX);
            } else if (this.b.getEffectIconClickTime() == -1 && this.b.LJIILL() == -1) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                C1827240xXb c1827240xXb6 = this.f;
                if (c1827240xXb6 != null && (function02 = c1827240xXb6.LJJJJJL) != null && (abstractC1390720mBXInvoke2 = function02.invoke()) != null) {
                    abstractC1390720mBXInvoke2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_2"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke2;
                }
                C1369740ldh.LJ(effectResourceStickerView, str, abstractC1390720mBX);
            } else {
                EffectResourceStickerView effectResourceStickerView2 = this.a;
                StickerIconLoadListener.LIZ.getClass();
                C779970Ubw c779970Ubw = new C779970Ubw();
                C1826750xWo c1826750xWo = new C1826750xWo(this.b, getLoadIconCallback());
                C1827240xXb c1827240xXb7 = this.f;
                if (c1827240xXb7 != null && (function0 = c1827240xXb7.LJJJJJL) != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                    abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_3"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke;
                }
                C1369740ldh.LIZLLL(effectResourceStickerView2, str, c779970Ubw, c1826750xWo, abstractC1390720mBX);
            }
        }
        k2(data);
        this.a.getImageView().setPadding(0, 0, 0, 0);
        h2(data, getCategoryPosition(), i);
    }

    public void h2(GenericEffectPanelModel effect, int i, int i2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        AutoUseGenericEffectMatcher autoUseGenericEffectMatcher = this.e;
        if (autoUseGenericEffectMatcher == null || !autoUseGenericEffectMatcher.LIZ() || i2 == 1) {
            return;
        }
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0lU2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.itemView.getParent() != null) {
                    this.a.itemView.performClick();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public void bindStateActual(GenericEffectPanelModel data, CommonDataState state, Integer num) {
        String effectId;
        Function1<GenericEffectPanelModel, Boolean> function1IsUseCurrentData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        String effectId2 = data.getEffectId();
        GenericEffectPanelModel data2 = getData();
        if (data2 != null) {
            effectId = data2.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            return;
        }
        int i = C1354350lEs.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                if (i == 5) {
                    if (num == null) {
                        this.a.LJIL();
                    } else {
                        this.a.LJIJJ(num.intValue());
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                this.a.LJIJJLI();
            }
        } else {
            this.a.LJJ();
        }
        this.a.LJIJI(data.LIZ());
        GenericEffectPanelActions genericEffectPanelActions = this.c;
        if (genericEffectPanelActions != null && (function1IsUseCurrentData = genericEffectPanelActions.isUseCurrentData()) != null && function1IsUseCurrentData.invoke(data).booleanValue()) {
            C1369740ldh.LJI(this.a, true);
        } else {
            C1369740ldh.LJI(this.a, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectViewHolder(View itemView, EffectResourceStickerView stickerImageView, IGenericEffectDataManager genericEffectDataManager, GenericEffectPanelActions genericEffectPanelActions, InterfaceC1825220xUL<GenericEffectPanelModel> viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = stickerImageView;
        this.b = genericEffectDataManager;
        this.c = genericEffectPanelActions;
        this.d = viewModel;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        stickerImageView.setShowDownloadIcon(true);
    }
}
