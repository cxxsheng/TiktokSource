package com.ss.android.ugc.gamora.recorder.inspire;

import X.AbstractC423170Gbo;
import X.C04AB;
import X.C2249161Ctr;
import X.C2268221DjV;
import X.C423090Gbg;
import X.C423460GcH;
import X.C423650Gca;
import X.C423850Gcu;
import X.C423870Gcw;
import X.C424020GdB;
import X.C424230GdW;
import X.C424240GdX;
import X.C424250GdY;
import X.C424260GdZ;
import X.C424270Gda;
import X.C424280Gdb;
import X.C424330Gdg;
import X.C424380Gdl;
import X.C425330GfI;
import X.C699860RQn;
import X.C706770RhA;
import X.C759160TjT;
import X.InterfaceC420390GTq;
import X.InterfaceC424300Gdd;
import Y.AConsumerS97S0100000_9;
import Y.ASListenerS4S0100000_9;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireAIGCTestCategoryIds;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialSource;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraRecommendCustomBanner;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardOperationalConfig;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardUiOptimize;
import com.ss.android.ugc.aweme.setting.InspirationDetailPageDefaultCoverUrl;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.InspireTabDynamicCoverOptimize;
import com.ss.android.ugc.aweme.setting.InspireTabItemUIOptimize;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.ErrorType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.EventType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.MvDataChangeEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class InspireRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements IFetcherCallback<InspirePanel> {
    public static final /* synthetic */ int D = 0;
    public final Lazy A;
    public boolean B;
    public boolean C;
    public final Activity a;
    public final InspireCategory b;
    public final InspireRVFetcher c;
    public final C424250GdY d;
    public Function0<Unit> e;
    public Function2<? super LoadType, ? super Integer, Unit> f;
    public final List<Function1<LoadType, Unit>> g;
    public Function0<Boolean> h;
    public Function0<Boolean> i;
    public Function0<Boolean> j;
    public Function1<? super Integer, Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f14000m;
    public boolean n;
    public int o;
    public final boolean p;
    public AiProfileModelResponse q;
    public final C423850Gcu r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f14001t;
    public int u;
    public final int v;
    public final int w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: Removed duplicated region for block: B:286:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x08bb  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r23, int r24) {
        /*
            Method dump skipped, instructions count: 2347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.r.LIZJ() + 1;
    }

    public final String LLLLLZIL() {
        InspireCategory inspireCategoryT71;
        InterfaceC424300Gdd interfaceC424300GddInvoke = this.d.LJIILJJIL.invoke();
        if (interfaceC424300GddInvoke != null && (inspireCategoryT71 = interfaceC424300GddInvoke.t71()) != null) {
            return inspireCategoryT71.getName();
        }
        return null;
    }

    public final boolean LLLLZ() {
        boolean z;
        ArrayList<MaterialDetail> arrayList = this.r.LIZIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void LLLLLLZ() {
        C2268221DjV.LIZ().LJJJJLI().updateInspireLogic(this.d.LJIILL.invoke());
        IRecordInspireListRepo iRecordInspireListRepo = this.d.LJIIIZ;
        if (iRecordInspireListRepo != null) {
            C2268221DjV.LIZ().LJJJJLI().updateInspireRepo(iRecordInspireListRepo);
        }
    }

    public final void LLLLIL() {
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null && this.b.getId() == c424380GdlLIZ.LJIIIZ()) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.r.LIZIZ, (Function1) AFLambdaS362S0000000_9.get$arr$(609));
            Iterator<MaterialDetail> it = this.r.LIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().getSource() == InspirationMaterialSource.RECOMMEND.getType()) {
                    if (i >= 0) {
                        ArrayList<MaterialDetail> arrayList = this.r.LIZIZ;
                        MaterialDetail materialDetail = new MaterialDetail(-1, null, null, null, null, null, null, -1);
                        materialDetail.setSource(InspirationMaterialSource.EMPTY.getType());
                        arrayList.add(i, materialDetail);
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    public final boolean LLZIL() {
        C424380Gdl c424380GdlLIZ;
        if (InspirationTabAllMaterialsSupportCollection.getEnable() || ((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && this.b.getId() == c424380GdlLIZ.LIZ())) {
            return true;
        }
        C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ2 != null && this.b.getId() == c424380GdlLIZ2.LJIIIIZZ()) {
            return true;
        }
        C424380Gdl c424380GdlLIZ3 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ3 != null && this.b.getId() == c424380GdlLIZ3.LIZIZ()) {
            return true;
        }
        C424380Gdl c424380GdlLIZ4 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ4 != null && this.b.getId() == c424380GdlLIZ4.LJIIIZ()) {
            return true;
        }
        Object[] objArr = (Object[]) RecordInspireAIGCTestCategoryIds.LIZIZ.getValue();
        if (objArr != null && ArraysKt___ArraysKt.contains((String[]) objArr, String.valueOf(this.b.getId()))) {
            return true;
        }
        return false;
    }

    public final void LLLLJI(Function1<? super LoadType, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.g).add(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS4S0100000_9(this, 4));
    }

    public static boolean LLLLZI(int i) {
        if (i != InspirationMaterialType.VideoTemplateVimo.getType() && i != InspirationMaterialType.VideoTemplatePixel.getType() && i != InspirationMaterialType.VideoTemplateXingTu.getType() && i != InspirationMaterialType.UlikeVimoTemplate.getType() && i != InspirationMaterialType.UlikeTemplate.getType() && i != InspirationMaterialType.ImageTemplate.getType()) {
            return false;
        }
        return true;
    }

    public final RecordConfig LLLLLZ(String str) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.enterFrom(str);
        String str2 = this.d.LIZ;
        if (str2 == null) {
            str2 = "record_inspire_card";
        }
        builder.shootWay(str2);
        String str3 = this.d.LIZLLL;
        if (str3 == null) {
            str3 = "inspiration_page";
        }
        builder.shootEnterFrom(str3);
        builder.shootPreviousPage("record_inspire_card");
        return builder.build();
    }

    public final MaterialDetail LLLLLZL(int i) {
        boolean z = false;
        if (!InspireTabDynamicCoverOptimize.INSTANCE.getValue() ? i >= this.r.LIZJ() - 1 : i >= this.r.LIZJ()) {
            z = true;
        }
        C423850Gcu c423850Gcu = this.r;
        if (c423850Gcu.LIZ) {
            if (i <= 0 || z) {
                return null;
            }
        } else if (i < 0 || i >= c423850Gcu.LIZJ()) {
            return null;
        }
        return this.r.LIZ(i);
    }

    public static boolean LLLZZ(MaterialDetail materialDetail) {
        String lokiId;
        if (materialDetail.getType() != InspirationMaterialType.VideoTemplatePixel.getType()) {
            if (materialDetail.getType() == InspirationMaterialType.VideoTemplateVimo.getType() || materialDetail.getType() == InspirationMaterialType.UlikeVimoTemplate.getType()) {
                TemplateResponseItem template = materialDetail.getTemplate();
                String lokiId2 = null;
                if (template != null && (lokiId = template.getLokiId()) != null && !StringsKt__StringsKt.isBlank(lokiId)) {
                    TemplateResponseItem template2 = materialDetail.getTemplate();
                    if (template2 != null) {
                        lokiId2 = template2.getLokiId();
                    }
                    if (Intrinsics.areEqual("0", lokiId2)) {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        if (!C424330Gdg.LJII(materialDetail.getTemplate())) {
            return true;
        }
        return false;
    }

    public final boolean LLLLZIL(UrlModel urlModel) {
        List<String> urlList;
        C424380Gdl c424380GdlLIZ;
        List<String> urlList2;
        if (InspirationTabAllMaterialsSupportCollection.getEnable() && (c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && this.b.getId() == c424380GdlLIZ.LIZJ()) {
            if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null && (!urlList2.isEmpty()) && (!(urlList2 instanceof Collection) || !urlList2.isEmpty())) {
                for (String str : urlList2) {
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        return true;
                    }
                }
            }
        } else if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void LLLZIL(UrlModel urlModel) {
        List<String> urlList;
        if (LLZIL() && LLLLZIL(urlModel)) {
            ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadDetailCoverIfNeeded, coverModel ");
            sb.append(urlModel);
            ToolsLogUtil.i(recordInspire, StringBuilderCache.release(sb));
            if (urlModel != null) {
                urlList = urlModel.getUrlList();
            } else {
                urlList = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
            lightenImageRequestBuilderLoad.LIZLLL = this.a;
            lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.LOW;
            lightenImageRequestBuilderLoad.LIZIZ();
        }
    }

    public final void LLLZL(int i) {
        float fLIZ;
        InspireTabItemUIOptimize inspireTabItemUIOptimize = InspireTabItemUIOptimize.INSTANCE;
        if (inspireTabItemUIOptimize.useItemViewStrategy1()) {
            fLIZ = C04AB.LIZ(this.a, 42.0f);
        } else if (inspireTabItemUIOptimize.useItemViewStrategy2()) {
            fLIZ = C04AB.LIZ(this.a, 60.0f);
        } else {
            fLIZ = C04AB.LIZ(this.a, 44.0f);
        }
        this.u = (int) fLIZ;
        int i2 = (i - this.w) / 2;
        this.x = i2;
        float f = i2;
        this.y = (int) ((f / 3.0f) * 4.0f);
        this.z = (int) ((f / AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getWidthRatio()) * AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getHeightRatio());
        notifyDataSetChanged();
    }

    public final boolean LLZILL(int i) {
        C424380Gdl c424380GdlLIZ;
        C424380Gdl c424380GdlLIZ2;
        C424380Gdl c424380GdlLIZ3;
        if (InspireTabDynamicCoverOptimize.INSTANCE.getValue()) {
            if (LLLLZI(i) && (((c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ()) == null || this.b.getId() != c424380GdlLIZ2.LJIIIIZZ()) && ((c424380GdlLIZ3 = RecordInspireApiConfigSettings.LIZ()) == null || this.b.getId() != c424380GdlLIZ3.LJIIIZ()))) {
                return true;
            }
            return false;
        }
        if (!LLLLZI(i)) {
            return true;
        }
        C424380Gdl c424380GdlLIZ4 = RecordInspireApiConfigSettings.LIZ();
        if ((c424380GdlLIZ4 == null || this.b.getId() != c424380GdlLIZ4.LJIIIIZZ()) && ((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) == null || this.b.getId() != c424380GdlLIZ.LJIIIZ())) {
            return true;
        }
        return false;
    }

    public static boolean LLLLLLZZ(MaterialDetail materialDetail) {
        String str;
        TemplateResponseItem template;
        Long lValueOf;
        int type = materialDetail.getType();
        if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType()) {
            if ((type == InspirationMaterialType.VideoTemplateXingTu.getType() || type == InspirationMaterialType.VideoTemplateVimo.getType() || type == InspirationMaterialType.VideoTemplatePixel.getType() || type == InspirationMaterialType.UlikeTemplate.getType() || type == InspirationMaterialType.UlikeVimoTemplate.getType() || type == InspirationMaterialType.ImageTemplate.getType()) && (template = materialDetail.getTemplate()) != null && (lValueOf = Long.valueOf(template.getId())) != null) {
                if (C2268221DjV.LIZ().LJJJJLI().LJJJIL(lValueOf.longValue()) == null) {
                    TemplateResponseItem template2 = materialDetail.getTemplate();
                    if (template2 != null && template2.isCollected()) {
                        return true;
                    }
                    return false;
                }
                return Intrinsics.areEqual(C2268221DjV.LIZ().LJJJJLI().LJJJIL(lValueOf.longValue()), Boolean.TRUE);
            }
            return false;
        }
        NewFaceStickerBean effect = materialDetail.getEffect();
        if (effect != null && (str = effect.id) != null) {
            if (C2268221DjV.LIZ().LJJJJLI().LJJIL(str) == null) {
                NewFaceStickerBean effect2 = materialDetail.getEffect();
                if (effect2 != null && effect2.isFavorite) {
                    return true;
                }
                return false;
            }
            return Intrinsics.areEqual(C2268221DjV.LIZ().LJJJJLI().LJJIL(str), Boolean.TRUE);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.r.LIZ && i == 0) {
            C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
            if (c424380GdlLIZ != null && this.b.getId() == c424380GdlLIZ.LIZIZ()) {
                return 4;
            }
            C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
            if (c424380GdlLIZ2 != null && this.b.getId() == c424380GdlLIZ2.LJIIIIZZ() && AICreationUgcLoraRecommendCustomBanner.LIZ()) {
                return 4;
            }
            C424380Gdl c424380GdlLIZ3 = RecordInspireApiConfigSettings.LIZ();
            if (c424380GdlLIZ3 != null && this.b.getId() == c424380GdlLIZ3.LIZ()) {
                return 3;
            }
        }
        if (i == this.r.LIZJ()) {
            return 1;
        }
        MaterialDetail materialDetailLIZ = this.r.LIZ(i);
        C424380Gdl c424380GdlLIZ4 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ4 != null && this.b.getId() == c424380GdlLIZ4.LJIIIZ() && materialDetailLIZ.getSource() == InspirationMaterialSource.EMPTY.getType()) {
            if (i == 0) {
                return 5;
            }
            return 6;
        }
        int type = materialDetailLIZ.getType();
        if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType() && type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.ImageTemplate.getType() && type != InspirationMaterialType.VideoTemplateXingTu.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
            return 0;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLLLLJIL(com.ss.android.ugc.aweme.inspire.model.MaterialDetail r10) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.LLLLLJIL(com.ss.android.ugc.aweme.inspire.model.MaterialDetail):java.lang.String");
    }

    public final void LLLLL(LightenImageRequestBuilder lightenImageRequestBuilder, int i) {
        if (this.r.LIZ) {
            if (i == 1) {
                lightenImageRequestBuilder.display((DummyImageDisplayListener) this.s.getValue());
                return;
            }
        } else if (i == 0) {
            lightenImageRequestBuilder.display((DummyImageDisplayListener) this.s.getValue());
            return;
        }
        lightenImageRequestBuilder.display();
    }

    public final void LLZ(RecyclerView recyclerView, boolean z) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int[] iArrFindLastVisibleItemPositions;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null)) != null && iArrFindLastVisibleItemPositions[0] >= this.r.LIZJ() - 4 && z && this.h.invoke().booleanValue() && !this.f14000m && !this.i.invoke().booleanValue() && NetworkUtils.isNetworkAvailableFast(this.a)) {
            this.f14000m = true;
            Function0<Unit> function0 = this.e;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void LLLLLLL(BaseImageUrlModel baseImageUrlModel, final C424230GdW c424230GdW) {
        LLLZLZ(c424230GdW, this.x, this.y, false);
        SmartImageView smartImageView = c424230GdW.b;
        if (smartImageView != null) {
            smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            smartImageView.setActualImageScaleType(ScaleType.FIT_CENTER);
            int i = (this.x - this.v) / 2;
            smartImageView.setPadding(i, 0, i, 0);
            c424230GdW.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FFFFFF"));
            if (this.d.LJIILLIIL.invoke().booleanValue()) {
                C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(c424230GdW, 559), AFLambdaS305S0000000_9.get$arr$(849), false);
            }
        }
        View view = c424230GdW.c;
        if (view != null) {
            C759160TjT.LIZ(view);
        }
        final LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
        lightenImageRequestBuilderLoad.LIZLLL = this.a;
        lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
        lightenImageRequestBuilderLoad.LJII = true;
        lightenImageRequestBuilderLoad.LJIIIZ = true;
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter$doBindCustomIconCover$3
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                LightenImageRequestBuilder lightenImageRequestBuilder = lightenImageRequestBuilderLoad;
                lightenImageRequestBuilder.into(c424230GdW.b);
                lightenImageRequestBuilder.display();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap == null) {
                    LightenImageRequestBuilder lightenImageRequestBuilder = lightenImageRequestBuilderLoad;
                    lightenImageRequestBuilder.into(c424230GdW.b);
                    lightenImageRequestBuilder.display();
                } else {
                    SmartImageView smartImageView2 = c424230GdW.b;
                    if (smartImageView2 != null) {
                        smartImageView2.setImageBitmap(bitmap);
                    }
                    MomentService.INSTANCE.LJIILIIL(bitmap).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c424230GdW, 1126), 103), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(610), 103));
                }
            }
        });
        SmartImageView smartImageView2 = c424230GdW.b;
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(InspirationDetailPageDefaultCoverUrl.INSTANCE.getValue()));
        smartImageView2.setTag(R.id.vn__res_0x7f0a8e0b, urlModel);
    }

    public final void LLLZLL(MaterialDetail materialDetail, C424230GdW c424230GdW) {
        UrlModel originCover;
        UrlModel originCover2;
        UrlModel cover;
        UrlModel cover2;
        Video video;
        Video video2;
        Video video3;
        UrlModel originCover3;
        Video video4;
        Video video5;
        Video video6;
        UrlModel cover3;
        Video video7;
        Video video8;
        if (materialDetail.getType() == InspirationMaterialType.AigcEffect.getType()) {
            Aweme aweme = materialDetail.getAweme();
            UrlModel cover4 = null;
            if (aweme != null && aweme.getVideo() != null) {
                Aweme aweme2 = materialDetail.getAweme();
                if (aweme2 != null && (video8 = aweme2.getVideo()) != null) {
                    originCover = video8.getOriginCover();
                } else {
                    originCover = null;
                }
                if (!LLLLZIL(originCover)) {
                    Aweme aweme3 = materialDetail.getAweme();
                    if (aweme3 != null && (video7 = aweme3.getVideo()) != null) {
                        cover3 = video7.getCover();
                    } else {
                        cover3 = null;
                    }
                    if (!LLLLZIL(cover3)) {
                        return;
                    }
                }
                Aweme aweme4 = materialDetail.getAweme();
                if (aweme4 != null && (video6 = aweme4.getVideo()) != null) {
                    originCover2 = video6.getOriginCover();
                } else {
                    originCover2 = null;
                }
                if (LLLLZIL(originCover2)) {
                    SmartImageView smartImageView = c424230GdW.b;
                    Aweme aweme5 = materialDetail.getAweme();
                    if (aweme5 != null && (video5 = aweme5.getVideo()) != null) {
                        originCover3 = video5.getOriginCover();
                    } else {
                        originCover3 = null;
                    }
                    smartImageView.setTag(R.id.voa, originCover3);
                    Aweme aweme6 = materialDetail.getAweme();
                    if (aweme6 != null && (video4 = aweme6.getVideo()) != null) {
                        cover4 = video4.getOriginCover();
                    }
                    LLLZIL(cover4);
                    return;
                }
                Aweme aweme7 = materialDetail.getAweme();
                if (aweme7 != null && (video3 = aweme7.getVideo()) != null) {
                    cover = video3.getCover();
                } else {
                    cover = null;
                }
                if (!LLLLZIL(cover)) {
                    return;
                }
                SmartImageView smartImageView2 = c424230GdW.b;
                Aweme aweme8 = materialDetail.getAweme();
                if (aweme8 != null && (video2 = aweme8.getVideo()) != null) {
                    cover2 = video2.getCover();
                } else {
                    cover2 = null;
                }
                smartImageView2.setTag(R.id.voa, cover2);
                Aweme aweme9 = materialDetail.getAweme();
                if (aweme9 != null && (video = aweme9.getVideo()) != null) {
                    cover4 = video.getCover();
                }
                LLLZIL(cover4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    /* renamed from: LLLZIIL, reason: merged with bridge method [inline-methods] */
    public final void onFetchSuccess(LoadType type, InspirePanel data) {
        int type2;
        C424380Gdl c424380GdlLIZ;
        Function1<? super Integer, Unit> function1;
        int size;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchSuccess category:");
        sb.append(this.b);
        sb.append(", type:");
        sb.append(type);
        sb.append(", hasMore:");
        sb.append(data.getHasNext());
        ToolsLogUtil.i(recordInspire, StringBuilderCache.release(sb));
        int i = C423460GcH.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.j.invoke().booleanValue()) {
                    size = 0;
                } else {
                    size = this.r.LIZIZ.size();
                }
                List<MaterialDetail> effects = data.getEffects();
                if (effects != null) {
                    List<MaterialDetail> listLIZ = ((C424260GdZ) this.f14001t.getValue()).LIZ(this.b.getId(), effects);
                    if (true ^ listLIZ.isEmpty()) {
                        this.r.LIZIZ.addAll(size, listLIZ);
                    }
                    LLLLIL();
                    notifyItemRangeChanged(size, this.r.LIZJ());
                }
                this.f14000m = false;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.r.LIZIZ.clear();
            List<MaterialDetail> effects2 = data.getEffects();
            if (effects2 != null) {
                List<MaterialDetail> listLIZ2 = ((C424260GdZ) this.f14001t.getValue()).LIZ(this.b.getId(), effects2);
                if (!listLIZ2.isEmpty()) {
                    this.r.LIZIZ.addAll(listLIZ2);
                }
                LLLLIL();
            }
            this.n = data.isCache();
            MaterialDetail materialDetail = (MaterialDetail) CollectionsKt___CollectionsKt.firstOrNull((List) this.r.LIZIZ);
            if (materialDetail != null) {
                type2 = materialDetail.getType();
            } else {
                type2 = -1;
            }
            this.o = type2;
            notifyDataSetChanged();
            C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
            if (((c424380GdlLIZ2 != null && this.b.getId() == c424380GdlLIZ2.LIZJ()) || ((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && this.b.getId() == c424380GdlLIZ.LJIIIZ())) && (function1 = this.k) != null) {
                function1.invoke(0);
            }
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(type);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            InspireTabItemUIOptimize inspireTabItemUIOptimize = InspireTabItemUIOptimize.INSTANCE;
                            if (inspireTabItemUIOptimize.useItemViewStrategy1()) {
                                i2 = R.layout.__res_0x7f0d1d63;
                            } else if (inspireTabItemUIOptimize.useItemViewStrategy2()) {
                                i2 = R.layout.__res_0x7f0d1d64;
                            } else {
                                AigcUgcFusionInspireCardUiOptimize aigcUgcFusionInspireCardUiOptimize = AigcUgcFusionInspireCardUiOptimize.INSTANCE;
                                if (aigcUgcFusionInspireCardUiOptimize.useNoShootSame()) {
                                    i2 = R.layout.__res_0x7f0d1d61;
                                } else if (aigcUgcFusionInspireCardUiOptimize.useHasShootSame()) {
                                    i2 = R.layout.__res_0x7f0d1d62;
                                } else {
                                    i2 = R.layout.__res_0x7f0d1d60;
                                }
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
                            if (this.d.LJIIJ.LIZIZ) {
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                                if (layoutParams != null) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.bottomMargin = marginLayoutParams.topMargin;
                                    marginLayoutParams.topMargin = 0;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                }
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(Integer.valueOf(i2));
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C424230GdW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e12, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._24e_res_0x7f0abcd6);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(textView.getContext().getString(R.string.__res_0x7f114eae));
                        sb.append((char) 65292);
                        sb.append(StyleRecommendTextManager.LIZ(14));
                        textView.setText(StringBuilderCache.release(sb));
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0Gdi
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                                C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 581), AFLambdaS305S0000000_9.get$arr$(870), false);
                            }
                        };
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e13, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._24e_res_0x7f0abcd6)).setText(StyleRecommendTextManager.LIZ(14));
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0Gdj
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                            C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 582), AFLambdaS305S0000000_9.get$arr$(871), false);
                        }
                    };
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d5e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                return new C424020GdB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this.b, this.d);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d5d, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            return new C424240GdX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this.b, this.d, new ALambdaS840S0100000_9(this, 561), new ALambdaS893S0100000_9(this, 1130));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0201, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
        return new C423650Gca(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
    }

    public static final void LLLZI(MaterialDetail materialDetail, InspireRVAdapter inspireRVAdapter, Effect effect) {
        String str;
        if (!C424330Gdg.LJI(effect)) {
            C2268221DjV.LIZ().LJJJJLI().LJJIZ(materialDetail.getEffect(), inspireRVAdapter.b, materialDetail.getLogid(), inspireRVAdapter.a, inspireRVAdapter.LLLLLZ("inspiration_page"), "shoot_icon", inspireRVAdapter.LLLLLZIL());
            return;
        }
        IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
        NewFaceStickerBean effect2 = materialDetail.getEffect();
        if (effect2 != null) {
            str = effect2.id;
        } else {
            str = null;
        }
        iRecordInspireDetailServiceLJJJJLI.LJJJJI(str, inspireRVAdapter.b, materialDetail.getLogid(), inspireRVAdapter.a, inspireRVAdapter.LLLLLZ("inspiration_page"), "shoot_icon", inspireRVAdapter.LLLLLZIL());
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    public final void onFetchFailed(LoadType type, int i, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchFailed category:");
        sb.append(this.b);
        sb.append(", type:");
        sb.append(type);
        sb.append(", errCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        ToolsLogUtil.e(recordInspire, StringBuilderCache.release(sb));
        Function2<? super LoadType, ? super Integer, Unit> function2 = this.f;
        if (function2 != null) {
            function2.invoke(type, Integer.valueOf(i));
        }
        if (type == LoadType.MORE) {
            this.f14000m = false;
            notifyItemChanged(this.r.LIZJ());
        } else {
            if (type != LoadType.FIRST) {
                return;
            }
            if ((i != -2 && i != -3) || this.c.hasMore(this.b)) {
                return;
            }
            this.r.LIZIZ.clear();
            this.n = false;
            this.o = -1;
            notifyDataSetChanged();
        }
    }

    public final void LLLLLLLLLL(MaterialDetail materialDetail, C424230GdW c424230GdW, int i) {
        String str;
        UrlModel urlModel;
        Effect effectFindEffectById;
        List<com.ss.android.ugc.effectmanager.common.model.UrlModel> covers;
        com.ss.android.ugc.effectmanager.common.model.UrlModel urlModel2;
        List<String> url_list;
        UrlModel urlModel3;
        List<String> urlList;
        UrlModel urlModel4;
        C424380Gdl c424380GdlLIZ;
        List<String> urlList2;
        NewFaceStickerBean effect = materialDetail.getEffect();
        Video video = null;
        urlList = null;
        List<String> urlList3 = null;
        Video video2 = null;
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        NewFaceStickerBean effect2 = materialDetail.getEffect();
        if (effect2 != null) {
            urlModel = effect2.iconUrl;
        } else {
            urlModel = null;
        }
        if (InspirationTabAllMaterialsSupportCollection.getEnable() && (c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && this.b.getId() == c424380GdlLIZ.LIZJ() && materialDetail.getAweme() == null && urlModel != null && (urlList2 = urlModel.getUrlList()) != null && !urlList2.isEmpty()) {
            LLLLLLL(new BaseImageUrlModel(urlModel.getUrlList()), c424230GdW);
        } else {
            NewFaceStickerBean effect3 = materialDetail.getEffect();
            if (effect3 != null && (urlModel3 = effect3.effectCover) != null && (urlList = urlModel3.getUrlList()) != null && !urlList.isEmpty()) {
                NewFaceStickerBean effect4 = materialDetail.getEffect();
                if (effect4 != null && (urlModel4 = effect4.effectCover) != null) {
                    urlList3 = urlModel4.getUrlList();
                }
                LLLLLLJ(new BaseImageUrlModel(urlList3), c424230GdW, i, false);
            } else if (str != null) {
                InterfaceC420390GTq interfaceC420390GTqInvoke = this.d.LJIILL.invoke();
                if (interfaceC420390GTqInvoke != null && (effectFindEffectById = interfaceC420390GTqInvoke.findEffectById(str)) != null && (covers = effectFindEffectById.getCovers()) != null && (urlModel2 = (com.ss.android.ugc.effectmanager.common.model.UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null && (url_list = urlModel2.getUrl_list()) != null && !url_list.isEmpty()) {
                    LLLLLLJ(new BaseImageUrlModel(urlModel2.getUrl_list()), c424230GdW, i, false);
                } else {
                    Aweme aweme = materialDetail.getAweme();
                    if (aweme != null) {
                        video2 = aweme.getVideo();
                    }
                    LLLLLLLLL(video2, c424230GdW, i, materialDetail.getType());
                }
            } else {
                Aweme aweme2 = materialDetail.getAweme();
                if (aweme2 != null) {
                    video = aweme2.getVideo();
                }
                LLLLLLLLL(video, c424230GdW, i, materialDetail.getType());
            }
        }
        LLLZLL(materialDetail, c424230GdW);
        C759160TjT.LJ(c424230GdW.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLZLL(com.ss.android.ugc.aweme.inspire.model.InspireCategory r25, int r26, com.ss.android.ugc.aweme.inspire.model.MaterialDetail r27) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.LLLLZLL(com.ss.android.ugc.aweme.inspire.model.InspireCategory, int, com.ss.android.ugc.aweme.inspire.model.MaterialDetail):void");
    }

    public final void LLLLLL(MaterialDetail materialDetail, C424230GdW c424230GdW, int i) {
        UrlModel urlModel;
        List<String> urlListImpl;
        AiPortraitModelListResponse value;
        LiveData<AiPortraitModelListResponse> liveDataGO0;
        LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> liveDataI50;
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value2;
        AiProfileModelResponse second;
        AiPortraitModelStruct model;
        UrlStruct coverImpl;
        List<String> urlListImpl2;
        LiveData<AiPortraitModelListResponse> liveDataGO02;
        LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> liveDataI502;
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value3;
        AiProfileModelResponse second2;
        AiPortraitModelStruct model2;
        UrlStruct coverImpl2;
        List<String> urlListImpl3;
        LiveData<AiPortraitModelListResponse> liveDataGO03;
        LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> liveDataI503;
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value4;
        AiProfileModelResponse second3;
        AiPortraitModelStruct model3;
        UrlStruct coverImpl3;
        LLLLLLZ();
        if (LLZIL()) {
            SmartImageView smartImageView = c424230GdW.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
            Aweme awemeLIZLLL = RecordInspireKt.LIZLLL(materialDetail);
            if (awemeLIZLLL == null) {
                awemeLIZLLL = RecordInspireKt.fakeAweme(materialDetail);
            }
            AiPortraitModelListResponse value5 = null;
            String strLJII = null;
            value = null;
            AiPortraitModelListResponse value6 = null;
            value5 = null;
            if (C424280Gdb.LIZ(materialDetail)) {
                NewFaceStickerBean effect = materialDetail.getEffect();
                if (effect != null) {
                    strLJII = C699860RQn.LJII(effect.extra, "ai_creation_ad_url");
                }
                if (StringExtKt.isNotNullOrEmpty(strLJII)) {
                    C2249161Ctr c2249161CtrLJI = C2268221DjV.LIZ().LJI();
                    Intrinsics.checkNotNull(strLJII);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("hide_nav_bar", ProfileManager.VERSION);
                    c2249161CtrLJI.LIZLLL(strLJII, map);
                    LLLLZLLIL(this.b, i, materialDetail, "main", true);
                    return;
                }
                return;
            }
            if (awemeLIZLLL != null) {
                Object tag = smartImageView.getTag(R.id.voa);
                if (!(tag instanceof UrlModel) || (urlModel = (UrlModel) tag) == null) {
                    Object tag2 = smartImageView.getTag(R.id.vn__res_0x7f0a8e0b);
                    if (tag2 instanceof UrlModel) {
                        urlModel = (UrlModel) tag2;
                    } else {
                        urlModel = null;
                    }
                }
                C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                if (c424380GdlLIZ != null && this.b.getId() == c424380GdlLIZ.LJIIIZ()) {
                    if (materialDetail.getSource() == InspirationMaterialSource.SEARCH.getType()) {
                        Activity activity = this.a;
                        InspireCategory inspireCategory = this.b;
                        ArrayList<MaterialDetail> arrayList = this.r.LIZIZ;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<MaterialDetail> it = arrayList.iterator();
                        while (it.hasNext()) {
                            MaterialDetail next = it.next();
                            MaterialDetail materialDetail2 = next;
                            if (materialDetail2.getSource() == InspirationMaterialSource.SEARCH.getType() && !C424280Gdb.LIZ(materialDetail2)) {
                                arrayList2.add(next);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                        InterfaceC420390GTq interfaceC420390GTqInvoke = this.d.LJIILL.invoke();
                        if (interfaceC420390GTqInvoke != null && (liveDataI503 = interfaceC420390GTqInvoke.i50()) != null && (value4 = liveDataI503.getValue()) != null && (second3 = value4.getSecond()) != null && (model3 = second3.getModel()) != null && (coverImpl3 = model3.getCoverImpl()) != null) {
                            urlListImpl3 = coverImpl3.getUrlListImpl();
                        } else {
                            urlListImpl3 = null;
                        }
                        C424250GdY c424250GdY = this.d;
                        String str = c424250GdY.LJFF;
                        String str2 = c424250GdY.LJII;
                        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel = c424250GdY.LJIIJJI;
                        InterfaceC420390GTq interfaceC420390GTqInvoke2 = c424250GdY.LJIILL.invoke();
                        if (interfaceC420390GTqInvoke2 != null && (liveDataGO03 = interfaceC420390GTqInvoke2.gO0()) != null) {
                            value6 = liveDataGO03.getValue();
                        }
                        C424270Gda.LIZ(activity, inspireCategory, mutableList, i, smartImageView, awemeLIZLLL, urlModel, urlListImpl3, str, str2, creativeRecommendEffectMobModel, value6, LLLLLZIL(), new ALambdaS893S0100000_9(this, 1127));
                    } else if (materialDetail.getSource() == InspirationMaterialSource.RECOMMEND.getType()) {
                        Activity activity2 = this.a;
                        InspireCategory inspireCategory2 = this.b;
                        ArrayList<MaterialDetail> arrayList3 = this.r.LIZIZ;
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<MaterialDetail> it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            MaterialDetail next2 = it2.next();
                            MaterialDetail materialDetail3 = next2;
                            if (materialDetail3.getSource() == InspirationMaterialSource.RECOMMEND.getType() && !C424280Gdb.LIZ(materialDetail3)) {
                                arrayList4.add(next2);
                            }
                        }
                        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                        InterfaceC420390GTq interfaceC420390GTqInvoke3 = this.d.LJIILL.invoke();
                        if (interfaceC420390GTqInvoke3 != null && (liveDataI502 = interfaceC420390GTqInvoke3.i50()) != null && (value3 = liveDataI502.getValue()) != null && (second2 = value3.getSecond()) != null && (model2 = second2.getModel()) != null && (coverImpl2 = model2.getCoverImpl()) != null) {
                            urlListImpl2 = coverImpl2.getUrlListImpl();
                        } else {
                            urlListImpl2 = null;
                        }
                        C424250GdY c424250GdY2 = this.d;
                        String str3 = c424250GdY2.LJFF;
                        String str4 = c424250GdY2.LJII;
                        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel2 = c424250GdY2.LJIIJJI;
                        InterfaceC420390GTq interfaceC420390GTqInvoke4 = c424250GdY2.LJIILL.invoke();
                        if (interfaceC420390GTqInvoke4 != null && (liveDataGO02 = interfaceC420390GTqInvoke4.gO0()) != null) {
                            value5 = liveDataGO02.getValue();
                        }
                        C424270Gda.LIZ(activity2, inspireCategory2, mutableList2, i, smartImageView, awemeLIZLLL, urlModel, urlListImpl2, str3, str4, creativeRecommendEffectMobModel2, value5, LLLLLZIL(), new ALambdaS893S0100000_9(this, 1128));
                    }
                } else {
                    Activity activity3 = this.a;
                    InspireCategory inspireCategory3 = this.b;
                    ArrayList<MaterialDetail> arrayList5 = this.r.LIZIZ;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<MaterialDetail> it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        MaterialDetail next3 = it3.next();
                        if (!C424280Gdb.LIZ(next3)) {
                            arrayList6.add(next3);
                        }
                    }
                    List mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
                    InterfaceC420390GTq interfaceC420390GTqInvoke5 = this.d.LJIILL.invoke();
                    if (interfaceC420390GTqInvoke5 != null && (liveDataI50 = interfaceC420390GTqInvoke5.i50()) != null && (value2 = liveDataI50.getValue()) != null && (second = value2.getSecond()) != null && (model = second.getModel()) != null && (coverImpl = model.getCoverImpl()) != null) {
                        urlListImpl = coverImpl.getUrlListImpl();
                    } else {
                        urlListImpl = null;
                    }
                    C424250GdY c424250GdY3 = this.d;
                    String str5 = c424250GdY3.LJFF;
                    String str6 = c424250GdY3.LJII;
                    CreativeRecommendEffectMobModel creativeRecommendEffectMobModel3 = c424250GdY3.LJIIJJI;
                    InterfaceC420390GTq interfaceC420390GTqInvoke6 = c424250GdY3.LJIILL.invoke();
                    if (interfaceC420390GTqInvoke6 != null && (liveDataGO0 = interfaceC420390GTqInvoke6.gO0()) != null) {
                        value = liveDataGO0.getValue();
                    } else {
                        value = null;
                    }
                    C424270Gda.LIZ(activity3, inspireCategory3, mutableList3, i, smartImageView, awemeLIZLLL, urlModel, urlListImpl, str5, str6, creativeRecommendEffectMobModel3, value, null, new ALambdaS893S0100000_9(this, 1129));
                }
                LLLLZLLIL(this.b, i, materialDetail, "main", false);
                return;
            }
            LLLZ(materialDetail, i, smartImageView);
            return;
        }
        LLLLZLLLI(materialDetail, i, this.b, c424230GdW.b, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZ(com.ss.android.ugc.aweme.inspire.model.MaterialDetail r38, int r39, com.bytedance.lighten.loader.SmartImageView r40) {
        /*
            Method dump skipped, instructions count: 1439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.LLLZ(com.ss.android.ugc.aweme.inspire.model.MaterialDetail, int, com.bytedance.lighten.loader.SmartImageView):void");
    }

    public static void LLLLLIL(LightenImageRequestBuilder lightenImageRequestBuilder, int i, int i2, UrlModel urlModel) {
        if (urlModel != null && urlModel.getWidth().intValue() > 0 && urlModel.getHeight().intValue() > 0 && i > 0 && i2 > 0) {
            if (urlModel.getWidth().intValue() >= i * 2 || urlModel.getHeight().intValue() >= i2 * 2) {
                lightenImageRequestBuilder.resize(i, i2);
            }
        }
    }

    public final void LLLLLLJ(BaseImageUrlModel baseImageUrlModel, C424230GdW c424230GdW, int i, boolean z) {
        int i2 = this.y;
        if (z) {
            LLLZLZ(c424230GdW, this.x, this.z, true);
            c424230GdW.b.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        } else {
            LLLZLZ(c424230GdW, this.x, i2, false);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
        lightenImageRequestBuilderLoad.LIZLLL = this.a;
        lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
        lightenImageRequestBuilderLoad.LJII = true;
        lightenImageRequestBuilderLoad.LJIIIZ = true;
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.into(c424230GdW.b);
        LLLLL(lightenImageRequestBuilderLoad, i);
        SmartImageView smartImageView = c424230GdW.b;
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(baseImageUrlModel.LIZ);
        smartImageView.setTag(R.id.vn__res_0x7f0a8e0b, urlModel);
    }

    public final void LLLZLZ(C424230GdW c424230GdW, int i, int i2, boolean z) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = c424230GdW.itemView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = i;
            if (!z) {
                i2 += this.u;
            }
            marginLayoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c424230GdW.itemView, marginLayoutParams);
        }
        float f = 16;
        c424230GdW.d.setMaxWidth(i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        InspireTabItemUIOptimize inspireTabItemUIOptimize = InspireTabItemUIOptimize.INSTANCE;
        if (inspireTabItemUIOptimize.useItemViewStrategy2()) {
            TextView textView2 = c424230GdW.f1574m;
            if (textView2 != null) {
                textView2.setMaxWidth(i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        if (!inspireTabItemUIOptimize.useItemViewStrategy1() || (textView = c424230GdW.f1574m) == null) {
            return;
        }
        textView.setMaxWidth(i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void LLLLLILLIL(MaterialDetail materialDetail, C424230GdW c424230GdW, int i, boolean z) {
        String str;
        UrlModel urlModel;
        Effect effectFindEffectById;
        List<com.ss.android.ugc.effectmanager.common.model.UrlModel> covers;
        com.ss.android.ugc.effectmanager.common.model.UrlModel urlModel2;
        List<String> url_list;
        UrlModel urlModel3;
        List<String> urlList;
        UrlModel urlModel4;
        C424380Gdl c424380GdlLIZ;
        List<String> urlList2;
        NewFaceStickerBean effect = materialDetail.getEffect();
        Video video = null;
        urlList = null;
        List<String> urlList3 = null;
        Video video2 = null;
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        NewFaceStickerBean effect2 = materialDetail.getEffect();
        if (effect2 != null) {
            urlModel = effect2.iconUrl;
        } else {
            urlModel = null;
        }
        if (InspirationTabAllMaterialsSupportCollection.getEnable() && (c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && this.b.getId() == c424380GdlLIZ.LIZJ() && materialDetail.getAweme() == null && urlModel != null && (urlList2 = urlModel.getUrlList()) != null && !urlList2.isEmpty() && !C424280Gdb.LIZ(materialDetail)) {
            LLLLLLL(new BaseImageUrlModel(urlModel.getUrlList()), c424230GdW);
        } else {
            NewFaceStickerBean effect3 = materialDetail.getEffect();
            if (effect3 != null && (urlModel3 = effect3.effectCover) != null && (urlList = urlModel3.getUrlList()) != null && !urlList.isEmpty()) {
                NewFaceStickerBean effect4 = materialDetail.getEffect();
                if (effect4 != null && (urlModel4 = effect4.effectCover) != null) {
                    urlList3 = urlModel4.getUrlList();
                }
                LLLLLLJ(new BaseImageUrlModel(urlList3), c424230GdW, i, z);
            } else if (str != null) {
                InterfaceC420390GTq interfaceC420390GTqInvoke = this.d.LJIILL.invoke();
                if (interfaceC420390GTqInvoke != null && (effectFindEffectById = interfaceC420390GTqInvoke.findEffectById(str)) != null && (covers = effectFindEffectById.getCovers()) != null && (urlModel2 = (com.ss.android.ugc.effectmanager.common.model.UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null && (url_list = urlModel2.getUrl_list()) != null && !url_list.isEmpty()) {
                    LLLLLLJ(new BaseImageUrlModel(urlModel2.getUrl_list()), c424230GdW, i, false);
                } else {
                    Aweme aweme = materialDetail.getAweme();
                    if (aweme != null) {
                        video2 = aweme.getVideo();
                    }
                    LLLLLLLZIL(video2, c424230GdW, i, materialDetail.getType());
                }
            } else {
                Aweme aweme2 = materialDetail.getAweme();
                if (aweme2 != null) {
                    video = aweme2.getVideo();
                }
                LLLLLLLZIL(video, c424230GdW, i, materialDetail.getType());
            }
        }
        LLLZLL(materialDetail, c424230GdW);
    }

    public InspireRVAdapter(Activity context, InspireCategory category, InspireRVFetcher fetcher, C424250GdY adapterConfig) {
        boolean z;
        float fLIZ;
        float fLIZ2;
        C424380Gdl c424380GdlLIZ;
        C424380Gdl c424380GdlLIZ2;
        C424380Gdl c424380GdlLIZ3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        this.a = context;
        this.b = category;
        this.c = fetcher;
        this.d = adapterConfig;
        this.g = new ArrayList();
        this.h = AFLambdaS305S0000000_9.get$arr$(850);
        this.i = AFLambdaS305S0000000_9.get$arr$(853);
        this.j = AFLambdaS305S0000000_9.get$arr$(852);
        this.o = -1;
        InspireTabItemUIOptimize inspireTabItemUIOptimize = InspireTabItemUIOptimize.INSTANCE;
        if (!inspireTabItemUIOptimize.useItemViewStrategy1() && !AigcUgcFusionInspireCardUiOptimize.INSTANCE.useNoShootSame()) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        this.r = new C423850Gcu(adapterConfig.LJIIJ.LIZ && (((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && category.getId() == c424380GdlLIZ.LIZ()) || (((c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ()) != null && category.getId() == c424380GdlLIZ2.LIZIZ()) || (AICreationUgcLoraRecommendCustomBanner.LIZ() && (c424380GdlLIZ3 = RecordInspireApiConfigSettings.LIZ()) != null && category.getId() == c424380GdlLIZ3.LJIIIIZZ()))) && !AigcUgcFusionMainConfig.LIZ(), 2);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 558));
        this.f14001t = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(851));
        C04AB.LIZ(context, 44.0f);
        if (inspireTabItemUIOptimize.useItemViewStrategy1()) {
            fLIZ = C04AB.LIZ(context, 42.0f);
        } else if (inspireTabItemUIOptimize.useItemViewStrategy2()) {
            fLIZ = C04AB.LIZ(context, 60.0f);
        } else {
            fLIZ = C04AB.LIZ(context, 44.0f);
        }
        this.u = (int) fLIZ;
        this.v = (int) C04AB.LIZ(context, 90.0f);
        if (inspireTabItemUIOptimize.enableOptimize()) {
            fLIZ2 = C04AB.LIZ(context, 4.0f);
        } else {
            fLIZ2 = C04AB.LIZ(context, 8.0f);
        }
        int i = (int) fLIZ2;
        this.w = i;
        int iLJIIIZ = (C706770RhA.LJIIIZ(context) - i) / 2;
        this.x = iLJIIIZ;
        float f = iLJIIIZ;
        this.y = (int) ((f / 3.0f) * 4.0f);
        this.z = (int) ((f / AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getWidthRatio()) * AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getHeightRatio());
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(943));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLLL(com.ss.android.ugc.aweme.feed.model.Video r17, X.C424230GdW r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.LLLLLLLLL(com.ss.android.ugc.aweme.feed.model.Video, X.0GdW, int, int):void");
    }

    public final void LLLLLLLZIL(Video video, C424230GdW c424230GdW, int i, int i2) {
        UrlModel originCover;
        UrlModel cover;
        List<String> urlList;
        UrlModel cover2;
        UrlModel cover3;
        UrlModel cover4;
        UrlModel originCover2;
        List<String> urlList2;
        UrlModel originCover3;
        UrlModel originCover4;
        UrlModel originCover5;
        UrlModel cover5 = null;
        List<String> urlList3 = null;
        cover5 = null;
        if (video != null) {
            if (LLLLZIL(video.getDynamicCover())) {
                ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doBindVideoCover 1, video ");
                sb.append(video);
                ToolsLogUtil.i(recordInspire, StringBuilderCache.release(sb));
                UrlModel dynamicCover = video.getDynamicCover();
                SmartImageView smartImageView = c424230GdW.b;
                Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
                Pair<Integer, Integer> pairLLLLLJLJLL = LLLLLJLJLL(dynamicCover, video, smartImageView, LLLLZI(i2), null);
                LLLZLZ(c424230GdW, pairLLLLLJLJLL.getFirst().intValue(), pairLLLLLJLJLL.getSecond().intValue(), false);
                UrlModel dynamicCover2 = video.getDynamicCover();
                if (dynamicCover2 != null) {
                    urlList3 = dynamicCover2.getUrlList();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList3));
                lightenImageRequestBuilderLoad.LIZLLL = this.a;
                lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
                lightenImageRequestBuilderLoad.LIZJ();
                lightenImageRequestBuilderLoad.LJII = true;
                lightenImageRequestBuilderLoad.LJIIIZ = true;
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(c424230GdW.b);
                LLLLLIL(lightenImageRequestBuilderLoad, pairLLLLLJLJLL.getFirst().intValue(), pairLLLLLJLJLL.getSecond().intValue(), video.getDynamicCover());
                LLLLL(lightenImageRequestBuilderLoad, i);
                if (LLLLZIL(video.getOriginCover())) {
                    cover5 = video.getOriginCover();
                } else {
                    cover5 = video.getCover();
                }
                c424230GdW.b.setTag(R.id.vn__res_0x7f0a8e0b, cover5);
                LLLZIL(cover5);
            }
            originCover = video.getOriginCover();
        } else {
            originCover = null;
        }
        if (LLLLZIL(originCover) && LLZILL(i2)) {
            if (video != null) {
                originCover2 = video.getOriginCover();
            } else {
                originCover2 = null;
            }
            SmartImageView smartImageView2 = c424230GdW.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView2, "<get-coverView>(...)");
            Pair<Integer, Integer> pairLLLLLJLJLL2 = LLLLLJLJLL(originCover2, video, smartImageView2, LLLLZI(i2), null);
            LLLZLZ(c424230GdW, pairLLLLLJLJLL2.getFirst().intValue(), pairLLLLLJLJLL2.getSecond().intValue(), false);
            if (video != null && (originCover5 = video.getOriginCover()) != null) {
                urlList2 = originCover5.getUrlList();
            } else {
                urlList2 = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(urlList2));
            lightenImageRequestBuilderLoad2.LIZLLL = this.a;
            lightenImageRequestBuilderLoad2.callerId("InspireRVAdapter");
            lightenImageRequestBuilderLoad2.LJII = true;
            lightenImageRequestBuilderLoad2.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad2.into(c424230GdW.b);
            int iIntValue = pairLLLLLJLJLL2.getFirst().intValue();
            int iIntValue2 = pairLLLLLJLJLL2.getSecond().intValue();
            if (video != null) {
                originCover3 = video.getOriginCover();
            } else {
                originCover3 = null;
            }
            LLLLLIL(lightenImageRequestBuilderLoad2, iIntValue, iIntValue2, originCover3);
            LLLLL(lightenImageRequestBuilderLoad2, i);
            SmartImageView smartImageView3 = c424230GdW.b;
            if (video != null) {
                originCover4 = video.getOriginCover();
            } else {
                originCover4 = null;
            }
            smartImageView3.setTag(R.id.vn__res_0x7f0a8e0b, originCover4);
        } else {
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            SmartImageView smartImageView4 = c424230GdW.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView4, "<get-coverView>(...)");
            Pair<Integer, Integer> pairLLLLLJLJLL3 = LLLLLJLJLL(cover, video, smartImageView4, LLLLZI(i2), null);
            LLLZLZ(c424230GdW, pairLLLLLJLJLL3.getFirst().intValue(), pairLLLLLJLJLL3.getSecond().intValue(), false);
            if (video != null && (cover4 = video.getCover()) != null) {
                urlList = cover4.getUrlList();
            } else {
                urlList = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(new BaseImageUrlModel(urlList));
            lightenImageRequestBuilderLoad3.LIZLLL = this.a;
            lightenImageRequestBuilderLoad3.callerId("InspireRVAdapter");
            lightenImageRequestBuilderLoad3.LJII = true;
            lightenImageRequestBuilderLoad3.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad3.into(c424230GdW.b);
            int iIntValue3 = pairLLLLLJLJLL3.getFirst().intValue();
            int iIntValue4 = pairLLLLLJLJLL3.getSecond().intValue();
            if (video != null) {
                cover2 = video.getCover();
            } else {
                cover2 = null;
            }
            LLLLLIL(lightenImageRequestBuilderLoad3, iIntValue3, iIntValue4, cover2);
            LLLLL(lightenImageRequestBuilderLoad3, i);
            SmartImageView smartImageView5 = c424230GdW.b;
            if (video != null) {
                cover3 = video.getCover();
            } else {
                cover3 = null;
            }
            smartImageView5.setTag(R.id.vn__res_0x7f0a8e0b, cover3);
        }
        LLLZIL(cover5);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0 A[PHI: r1
      0x00b0: PHI (r1v1 java.lang.Integer) = (r1v0 java.lang.Integer), (r1v0 java.lang.Integer), (r1v0 java.lang.Integer), (r1v16 java.lang.Integer) binds: [B:44:0x009d, B:46:0x00a3, B:48:0x00a9, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LLLLLJLJLL(com.ss.android.ugc.aweme.base.model.UrlModel r5, com.ss.android.ugc.aweme.feed.model.Video r6, com.bytedance.lighten.loader.SmartImageView r7, boolean r8, android.view.TextureView r9) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter.LLLLLJLJLL(com.ss.android.ugc.aweme.base.model.UrlModel, com.ss.android.ugc.aweme.feed.model.Video, com.bytedance.lighten.loader.SmartImageView, boolean, android.view.TextureView):kotlin.Pair");
    }

    public final void LLLLZLLIL(final InspireCategory inspireCategory, final int i, final MaterialDetail materialDetail, final String str, final boolean z) {
        String str2;
        Long lValueOf;
        String bizExtra = null;
        if (RecordInspireKt.LIZ(materialDetail)) {
            CreativeRecommendEffectMobModel creativeRecommendEffectMobModel = this.d.LJIIJJI;
            TemplateResponseItem template = materialDetail.getTemplate();
            if (template != null) {
                lValueOf = Long.valueOf(template.getId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            TemplateResponseItem template2 = materialDetail.getTemplate();
            if (template2 != null) {
                bizExtra = template2.getBizExtra();
            }
            C425330GfI.LIZJ(strValueOf, bizExtra, creativeRecommendEffectMobModel);
        } else {
            Intrinsics.checkNotNullParameter(materialDetail, "<this>");
            if (materialDetail.getType() == InspirationMaterialType.AigcEffect.getType()) {
                CreativeRecommendEffectMobModel creativeRecommendEffectMobModel2 = this.d.LJIIJJI;
                NewFaceStickerBean effect = materialDetail.getEffect();
                if (effect != null) {
                    str2 = effect.id;
                } else {
                    str2 = null;
                }
                String strValueOf2 = String.valueOf(str2);
                NewFaceStickerBean effect2 = materialDetail.getEffect();
                if (effect2 != null) {
                    bizExtra = effect2.bizExtra;
                }
                C425330GfI.LIZLLL(creativeRecommendEffectMobModel2, strValueOf2, bizExtra, true);
            }
        }
        CreativeMonitorExperiment.LJII("click_inspiration_card", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter$mobEnterDetail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:105:0x0255  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0257  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0259  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01d8  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r15) {
                /*
                    Method dump skipped, instructions count: 642
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter$mobEnterDetail$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null && inspireCategory.getId() == c424380GdlLIZ.LIZJ()) {
            return;
        }
        C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ2 != null && inspireCategory.getId() == c424380GdlLIZ2.LIZ()) {
            return;
        }
        C424380Gdl c424380GdlLIZ3 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ3 != null && inspireCategory.getId() == c424380GdlLIZ3.LJIIIIZZ()) {
            return;
        }
        C424380Gdl c424380GdlLIZ4 = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ4 != null && inspireCategory.getId() == c424380GdlLIZ4.LJIIIZ()) {
            return;
        }
        Object[] objArr = (Object[]) RecordInspireAIGCTestCategoryIds.LIZIZ.getValue();
        if (objArr != null && ArraysKt___ArraysKt.contains((String[]) objArr, String.valueOf(inspireCategory.getId()))) {
            return;
        }
        int type = materialDetail.getType();
        if (type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.ImageTemplate.getType() && type != InspirationMaterialType.VideoTemplateXingTu.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_mv_card", new ALambdaS33S0301000_9(this, inspireCategory, materialDetail, i, 11));
    }

    public final void LLLLZLLLI(MaterialDetail materialDetail, int i, final InspireCategory inspireCategory, SmartImageView smartImageView, boolean z) {
        C424380Gdl c424380GdlLIZ;
        String str;
        String string;
        String string2;
        Object objCreateFailure;
        List<String> featureList;
        Integer provider;
        NewMvItem newMvItemLIZ = C423090Gbg.LIZ(materialDetail);
        if (newMvItemLIZ == null) {
            return;
        }
        C2268221DjV.LIZ().LJJJJLI().updateShootSame();
        Intent intent = new Intent();
        String str2 = "record_inspire_card";
        intent.putExtra("enter_from", "record_inspire_card");
        C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
        if ((c424380GdlLIZ2 != null && inspireCategory.getId() == c424380GdlLIZ2.LJIIIIZZ()) || ((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && inspireCategory.getId() == c424380GdlLIZ.LJIIIZ())) {
            str = "inspiration_tab";
        } else {
            str = "mv_list";
        }
        intent.putExtra("mv_source", str);
        String str3 = this.d.LIZ;
        if (str3 != null) {
            str2 = str3;
        }
        intent.putExtra("shoot_way", str2);
        intent.putExtra("content_type", newMvItemLIZ.getContentType());
        intent.putExtra("mv_type", newMvItemLIZ.mvTypeStr());
        intent.putExtra("category_id", String.valueOf(inspireCategory.getId()));
        intent.putExtra("category_name", inspireCategory.getName());
        intent.putExtra("card_type", C424330Gdg.LJIIIIZZ(materialDetail.getType()));
        TemplateResponseItem template = materialDetail.getTemplate();
        String strJoinToString$default = null;
        if (template == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            NewFaceStickerBean effect = materialDetail.getEffect();
            if (effect != null) {
                string = effect.id;
            } else {
                string = null;
            }
        }
        intent.putExtra("material_id", string);
        intent.putExtra("req_id", materialDetail.getLogid());
        intent.putExtra("inspiration_mv_type", C424280Gdb.LIZLLL(materialDetail));
        TemplateResponseItem template2 = materialDetail.getTemplate();
        if (template2 != null && (provider = template2.getProvider()) != null) {
            string2 = provider.toString();
        } else {
            string2 = null;
        }
        intent.putExtra("mv_provider", string2);
        TemplateResponseItem template3 = materialDetail.getTemplate();
        if (template3 != null && (featureList = template3.getFeatureList()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(featureList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        intent.putExtra("mv_ability", strJoinToString$default);
        String vidFeatures = newMvItemLIZ.getVidFeatures();
        if (vidFeatures != null && !StringsKt__StringsKt.isBlank(vidFeatures)) {
            intent.putExtra("extra_features_json", vidFeatures);
        }
        IToolsTemplateService iToolsTemplateServiceLIZ = ToolsTemplateServiceImpl.LIZ();
        Activity activity = this.a;
        C423850Gcu c423850Gcu = this.r;
        Intrinsics.checkNotNullParameter(c423850Gcu, "<this>");
        ArrayList<MaterialDetail> arrayList = c423850Gcu.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<MaterialDetail> it = arrayList.iterator();
        while (it.hasNext()) {
            MaterialDetail next = it.next();
            if (RecordInspireKt.LIZ(next)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            try {
                objCreateFailure = C423090Gbg.LIZ((MaterialDetail) it2.next());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.ins1.ins21", "tnemvitli", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                arrayList3.add(objCreateFailure);
            }
        }
        iToolsTemplateServiceLIZ.routerMvDetailActivity(activity, intent, arrayList3, i, new AbstractC423170Gbo() { // from class: X.0Gbn
            @Override // X.AbstractC423170Gbo
            public final void LIZ() {
                this.LIZIZ = true;
                final InspireRVAdapter inspireRVAdapter = this.LIZLLL;
                InspireRVFetcher inspireRVFetcher = inspireRVAdapter.c;
                final InspireCategory inspireCategory2 = inspireCategory;
                inspireRVFetcher.loadMore(inspireCategory2, new IFetcherCallback<InspirePanel>() { // from class: X.0Gbl
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
                    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
                    public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                        ?? EmptyList;
                        Object objCreateFailure2;
                        InspirePanel data = (InspirePanel) iPanel;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(data, "data");
                        C423160Gbn c423160Gbn = this.a;
                        c423160Gbn.LIZIZ = false;
                        c423160Gbn.LIZJ = data.getHasNext();
                        List<MaterialDetail> effects = data.getEffects();
                        if (effects != null && !effects.isEmpty()) {
                            inspireRVAdapter.onFetchSuccess(LoadType.MORE, data);
                            C423160Gbn c423160Gbn2 = this.a;
                            EventType eventType = EventType.LOAD_MORE;
                            List<MaterialDetail> effects2 = data.getEffects();
                            if (effects2 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : effects2) {
                                    if (RecordInspireKt.LIZ((MaterialDetail) obj)) {
                                        arrayList4.add(obj);
                                    }
                                }
                                EmptyList = new ArrayList();
                                Iterator it3 = arrayList4.iterator();
                                while (it3.hasNext()) {
                                    try {
                                        objCreateFailure2 = C423090Gbg.LIZ((MaterialDetail) it3.next());
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.rec1.ins1.ins21", "tnemvitli", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure2 = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    }
                                    if (!Result.m1872isFailureimpl(objCreateFailure2) && objCreateFailure2 != null) {
                                        EmptyList.add(objCreateFailure2);
                                    }
                                }
                            } else {
                                EmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            c423160Gbn2.LIZIZ(new MvDataChangeEvent(eventType, EmptyList, data.getHasNext(), true, ErrorType.NONE));
                            return;
                        }
                        LIZIZ(new MvDataChangeEvent(EventType.LOAD_MORE, CollectionsKt__CollectionsKt.emptyList(), data.getHasNext(), false, ErrorType.NONE));
                    }

                    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
                    public final void onFetchFailed(LoadType type, int i2, String str4) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        C423160Gbn c423160Gbn = this.a;
                        c423160Gbn.LIZIZ = false;
                        c423160Gbn.LIZJ = inspireRVAdapter.c.hasMore(inspireCategory2);
                        inspireRVAdapter.onFetchFailed(LoadType.MORE, i2, str4);
                        LIZIZ(new MvDataChangeEvent(EventType.LOAD_MORE, CollectionsKt__CollectionsKt.emptyList(), inspireRVAdapter.c.hasMore(inspireCategory2), false, ErrorType.NONE));
                    }
                });
            }
        }, smartImageView);
        this.l = true;
        if (!z) {
            LLLLZLLIL(inspireCategory, i, materialDetail, "main", false);
        }
    }
}
