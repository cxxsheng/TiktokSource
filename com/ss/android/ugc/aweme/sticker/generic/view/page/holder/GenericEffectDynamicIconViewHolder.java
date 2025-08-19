package com.ss.android.ugc.aweme.sticker.generic.view.page.holder;

import X.AbstractC1390720mBX;
import X.C0XNL;
import X.C1369740ldh;
import X.C1826750xWo;
import X.C1827240xXb;
import X.C709000Rkl;
import X.C779970Ubw;
import X.InterfaceC1825220xUL;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcher;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.helper.DynamicStickerIconHelper;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GenericEffectDynamicIconViewHolder extends GenericEffectViewHolder {
    public final C1827240xXb g;

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            o2(this, view);
        } else {
            OperateMonitor.onClick(view, GenericEffectDynamicIconViewHolder.class.getName());
            o2(this, view);
        }
    }

    public final void m2(boolean z) {
        int adapterPosition;
        String name;
        GenericEffectPanelModel data = getData();
        if (data == null || -1 == (adapterPosition = getAdapterPosition())) {
            return;
        }
        Map<String, List<Integer>> subTitleIndexList = getGenericEffectDataManager().getSubTitleIndexList();
        GenericEffectCategoryModel currentCategoryModel = getGenericEffectDataManager().getCurrentCategoryModel();
        Integer num = null;
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        List<Integer> list = subTitleIndexList.get(name);
        if (list != null) {
            ListIterator<Integer> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Integer numPrevious = listIterator.previous();
                if (adapterPosition > numPrevious.intValue()) {
                    num = numPrevious;
                    break;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                num2.intValue();
            }
        }
        if (!z && !Intrinsics.areEqual(getGenericEffectDataManager().getCurrentEffect(), data)) {
            DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
            if (dynamicStickerIconHelper.judgeEffectShowingDynamicIcon(1, hashCode(), data.LIZ)) {
                dynamicStickerIconHelper.removeShowDynamicIconEffectId(1, hashCode(), data.LIZ);
                l2(data);
            }
        }
        InterfaceC1825220xUL<GenericEffectPanelModel> interfaceC1825220xUL = this.d;
        int categoryPosition = getCategoryPosition();
        boolean z2 = this.g.LJJJJZ;
        Bundle bundle = new Bundle();
        bundle.putString("tab_type", "main_panel");
        interfaceC1825220xUL.requestSelectSticker(new C709000Rkl<>(data, adapterPosition, categoryPosition, z2, false, true, bundle, this, null, new ALambdaS867S0100000_36(this, 861), 272));
    }

    public final void l2(GenericEffectPanelModel genericEffectPanelModel) {
        String str;
        boolean z;
        Function0<AbstractC1390720mBX> function0;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Function0<AbstractC1390720mBX> function02;
        AbstractC1390720mBX abstractC1390720mBXInvoke2;
        StickerIconOptiConfig stickerIconOptiConfig;
        StickerIconOptiConfig stickerIconOptiConfig2;
        StickerIconOptiConfig stickerIconOptiConfig3;
        C1827240xXb c1827240xXb;
        if (this.g.LJJJJIZL.LIZLLL()) {
            return;
        }
        String str2 = genericEffectPanelModel.LJI;
        if (str2 == null || str2.length() == 0 || ((c1827240xXb = this.f) != null && c1827240xXb.LJJJJL)) {
            str = genericEffectPanelModel.LJFF;
        } else {
            str = genericEffectPanelModel.LJI;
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
                if (getGenericEffectDataManager().getEffectIconClickTime() != -1 || getGenericEffectDataManager().LJIILL() != -1) {
                    StickerIconLoadListener.LIZ.getClass();
                    frescoConfig.requestListener(new C779970Ubw());
                    frescoConfig.controllerListener(new C1826750xWo(getGenericEffectDataManager(), getLoadIconCallback()));
                }
                C1827240xXb c1827240xXb3 = this.f;
                if (c1827240xXb3 != null && (stickerIconOptiConfig2 = c1827240xXb3.LJJJJIZL) != null && stickerIconOptiConfig2.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                }
                C1827240xXb c1827240xXb4 = this.f;
                if (c1827240xXb4 != null && (stickerIconOptiConfig = c1827240xXb4.LJJJJIZL) != null && stickerIconOptiConfig.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                AVFresco.INSTANCE.getClass();
                AVFresco.LIZ(frescoConfig, null);
                return;
            }
            if (getGenericEffectDataManager().getEffectIconClickTime() == -1 && getGenericEffectDataManager().LJIILL() == -1) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                C1827240xXb c1827240xXb5 = this.f;
                if (c1827240xXb5 != null && (function02 = c1827240xXb5.LJJJJJL) != null && (abstractC1390720mBXInvoke2 = function02.invoke()) != null) {
                    abstractC1390720mBXInvoke2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_4"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke2;
                }
                C1369740ldh.LJ(effectResourceStickerView, str, abstractC1390720mBX);
                return;
            }
            EffectResourceStickerView effectResourceStickerView2 = this.a;
            StickerIconLoadListener.LIZ.getClass();
            C779970Ubw c779970Ubw = new C779970Ubw();
            C1826750xWo c1826750xWo = new C1826750xWo(getGenericEffectDataManager(), getLoadIconCallback());
            C1827240xXb c1827240xXb6 = this.f;
            if (c1827240xXb6 != null && (function0 = c1827240xXb6.LJJJJJL) != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_5"));
                abstractC1390720mBX = abstractC1390720mBXInvoke;
            }
            C1369740ldh.LIZLLL(effectResourceStickerView2, str, c779970Ubw, c1826750xWo, abstractC1390720mBX);
        }
    }

    public static void o2(GenericEffectDynamicIconViewHolder genericEffectDynamicIconViewHolder, View view) {
        String simpleName;
        genericEffectDynamicIconViewHolder.m2(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(genericEffectDynamicIconViewHolder.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.generic.v.pag.hol.GenericEffectDynamicIconViewHolder", "com_ss_android_ugc_aweme_sticker_generic_view_page_holder_GenericEffectDynamicIconViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final /* bridge */ /* synthetic */ void bindStateActual(GenericEffectPanelModel genericEffectPanelModel, CommonDataState commonDataState, Integer num) {
        bindStateActual(genericEffectPanelModel, commonDataState, num);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder
    public final void h2(GenericEffectPanelModel effect, int i, int i2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        AutoUseGenericEffectMatcher autoUseMatcher = getAutoUseMatcher();
        if (autoUseMatcher != null && autoUseMatcher.LIZ()) {
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0xVV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.itemView.getParent() != null) {
                        this.a.m2(true);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder
    /* renamed from: i2 */
    public final void bindStateActual(GenericEffectPanelModel data, CommonDataState state, Integer num) {
        String url;
        Function0<AbstractC1390720mBX> function0;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        super.bindStateActual(data, state, num);
        Effect effect = GenericEffectPanelModelKt.getEffect(data);
        AbstractC1390720mBX abstractC1390720mBX = null;
        if (effect != null && (url = DynamicStickerIconHelper.LIZ.getDynamicIcon(effect, this.g.LJJIJIL)) != null && url.length() != 0) {
            String effectId = data.getEffectId();
            if (effectId == null) {
                return;
            }
            DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
            if (!dynamicStickerIconHelper.judgeEffectShowingDynamicIcon(1, hashCode(), effectId)) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                C1827240xXb c1827240xXb = this.f;
                if (c1827240xXb != null && (function0 = c1827240xXb.LJJJJJL) != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
                    abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_6"));
                    abstractC1390720mBX = abstractC1390720mBXInvoke;
                }
                Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
                Intrinsics.checkNotNullParameter(url, "url");
                AVFrescoHelper.bindGifImage(effectResourceStickerView.getDynamicView(), url, abstractC1390720mBX);
                dynamicStickerIconHelper.setShowDynamicIconEffectId(1, hashCode(), effectId);
                return;
            }
            return;
        }
        l2(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectDynamicIconViewHolder(View itemView, EffectResourceStickerView stickerImageView, IGenericEffectDataManager stickerDataManager, GenericEffectPanelActions genericEffectPanelActions, InterfaceC1825220xUL<GenericEffectPanelModel> viewModel, C1827240xXb stickerViewHolderConfigure) {
        super(itemView, stickerImageView, stickerDataManager, genericEffectPanelActions, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(stickerViewHolderConfigure, "stickerViewHolderConfigure");
        this.g = stickerViewHolderConfigure;
    }
}
