package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect;

import X.AbstractC1390720mBX;
import X.C0XNL;
import X.C1473905j4;
import X.C1826750xWo;
import X.C1827240xXb;
import X.C556170Lkq;
import X.C709000Rkl;
import X.C779970Ubw;
import X.InterfaceC1825220xUL;
import X.InterfaceC1826760xWp;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfigModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcher;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectDynamicIconViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFresco;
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
public final class ADVEditorEffectDynamicIconViewHolder extends GenericEffectViewHolder {
    public final C1827240xXb g;
    public String h;
    public Integer i;
    public boolean j;

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder, X.InterfaceC700690RTs
    public final void LLLLL() {
        super.LLLLL();
        final GenericEffectPanelModel data = getData();
        if (data != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            TimonTransmit.android_view_View_postDelayed(itemView, new Runnable() { // from class: X.0xVA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GenericEffectPanelActions uiAction = this.a.getUiAction();
                    Intrinsics.checkNotNull(uiAction);
                    if (uiAction.isUseCurrentData().invoke(data).booleanValue()) {
                        View itemView2 = this.a.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.itemView.getContext().getResources().getString(R.string.__res_0x7f11239a));
                        sb.append(data.getName());
                        sb.append("效果");
                        C1473905j4.LIZ(itemView2, StringBuilderCache.release(sb));
                    }
                }
            }, 800L);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder
    public final void k2(final GenericEffectPanelModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ViewCompat.setAccessibilityDelegate(this.itemView, new AccessibilityDelegateCompat() { // from class: X.0xWz
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onInitializeAccessibilityEvent(host, event);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Integer num;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                GenericEffectPanelActions uiAction = this.a.getUiAction();
                Intrinsics.checkNotNull(uiAction);
                boolean zBooleanValue = uiAction.isUseCurrentData().invoke(data).booleanValue();
                ADVEditorEffectDynamicIconViewHolder aDVEditorEffectDynamicIconViewHolder = this.a;
                GenericEffectPanelModel genericEffectPanelModel = data;
                if (aDVEditorEffectDynamicIconViewHolder.getState() == CommonDataState.DOWNLOADING && (num = aDVEditorEffectDynamicIconViewHolder.i) != null && num.intValue() != 100) {
                    info.setCheckable(false);
                    info.setChecked(false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("下载中");
                    sb.append(genericEffectPanelModel.getName());
                    sb.append("效果");
                    info.setText(StringBuilderCache.release(sb));
                } else {
                    info.setCheckable(true);
                    info.setChecked(zBooleanValue);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(genericEffectPanelModel.getName());
                    sb2.append("效果");
                    info.setText(StringBuilderCache.release(sb2));
                }
                info.setClickable(true);
                info.setClassName(Button.class.getName());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            m2(this, view);
        } else {
            OperateMonitor.onClick(view, ADVEditorEffectDynamicIconViewHolder.class.getName());
            m2(this, view);
        }
    }

    public final void l2(boolean z) {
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
        if (!z) {
            Intrinsics.areEqual(getGenericEffectDataManager().getCurrentEffect(), data);
        }
        InterfaceC1825220xUL<GenericEffectPanelModel> interfaceC1825220xUL = this.d;
        int categoryPosition = getCategoryPosition();
        boolean z2 = this.g.LJJJJZ;
        Bundle bundle = new Bundle();
        bundle.putString("tab_type", "main_panel");
        interfaceC1825220xUL.requestSelectSticker(new C709000Rkl<>(data, adapterPosition, categoryPosition, z2, false, true, bundle, this, null, new ALambdaS867S0100000_36(this, 884), 272));
    }

    public static void m2(ADVEditorEffectDynamicIconViewHolder aDVEditorEffectDynamicIconViewHolder, View view) {
        String simpleName;
        aDVEditorEffectDynamicIconViewHolder.l2(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aDVEditorEffectDynamicIconViewHolder.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.ef.ADVEditorEffectDynamicIconViewHolder", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_effect_ADVEditorEffectDynamicIconViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0xX0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.itemView.getParent() != null) {
                        this.a.l2(true);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder
    /* renamed from: i2 */
    public final void bindStateActual(GenericEffectPanelModel data, CommonDataState state, Integer num) {
        Function0<AbstractC1390720mBX> function0;
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Boolean bool;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        super.bindStateActual(data, state, num);
        this.i = num;
        if (!this.j && state == CommonDataState.DOWNLOADING && num != null && num.intValue() != 100) {
            this.j = true;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("下载中");
            sb.append(data.getName());
            sb.append("效果");
            C1473905j4.LIZ(itemView, StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual(this.h, data.getEffectId())) {
            return;
        }
        this.h = data.getEffectId();
        String str = data.LJI;
        if (str == null) {
            return;
        }
        int iLIZIZ = (int) C556170Lkq.LIZIZ(54);
        WeakNetworkRecordEffectLoadConfigModel weakNetworkRecordEffectLoadConfigModel = WeakNetworkRecordEffectLoadConfig.LIZ;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        Intrinsics.checkNotNullExpressionValue(imageRequestBuilderNewBuilderWithSource, "newBuilderWithSource(...)");
        if (WeakNetworkRecordEffectLoadConfig.LIZ().isCoverUseCustomCache()) {
            AVFresco.INSTANCE.getClass();
            AVFresco.LIZLLL(imageRequestBuilderNewBuilderWithSource);
        }
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(iLIZIZ, iLIZIZ));
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.IMMEDIATE);
        imageRequestBuilderNewBuilderWithSource.setMimeType("image/");
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageDecodeOptionsBuilder.setForceStaticImage(false);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        C1827240xXb c1827240xXb = this.f;
        if (c1827240xXb != null && (bool = c1827240xXb.LJJJJZI) != null) {
            imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(bool.booleanValue());
        }
        if (getGenericEffectDataManager().getEffectIconClickTime() != -1 || getGenericEffectDataManager().LJIILL() != -1) {
            StickerIconLoadListener.LIZ.getClass();
            imageRequestBuilderNewBuilderWithSource.setRequestListener(new C779970Ubw());
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.a.getDynamicView().getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        if (getGenericEffectDataManager().getEffectIconClickTime() != -1 || getGenericEffectDataManager().LJIILL() != -1) {
            StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
            InterfaceC1826760xWp loadIconCallback = getLoadIconCallback();
            IGenericEffectDataManager genericEffectDataManager = getGenericEffectDataManager();
            stickerIconLoadListener.getClass();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1826750xWo(genericEffectDataManager, loadIconCallback));
        }
        C1827240xXb c1827240xXb2 = this.f;
        if (c1827240xXb2 != null && (function0 = c1827240xXb2.LJJJJJL) != null && (abstractC1390720mBXInvoke = function0.invoke()) != null) {
            abstractC1390720mBXInvoke.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "panel_7"));
            if (abstractC1390720mBXInvoke.LIZ()) {
                abstractC1390720mBXInvoke.LIZIZ();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBXInvoke);
            }
        }
        this.a.getDynamicView().setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorEffectDynamicIconViewHolder(View itemView, EffectResourceStickerView stickerImageView, IGenericEffectDataManager stickerDataManager, GenericEffectPanelActions uiAction, InterfaceC1825220xUL<GenericEffectPanelModel> viewModel, C1827240xXb stickerViewHolderConfigure) {
        super(itemView, stickerImageView, stickerDataManager, uiAction, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(stickerViewHolderConfigure, "stickerViewHolderConfigure");
        this.g = stickerViewHolderConfigure;
    }
}
