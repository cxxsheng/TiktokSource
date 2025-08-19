package kotlin.jvm.internal;

import X.C0S6S;
import X.C0U4F;
import X.C0U4K;
import X.C1G59;
import X.C2259911DQs;
import X.C427620Giz;
import X.C428700Gkj;
import X.C737940SqL;
import X.C738400Sr5;
import X.C738790Sri;
import X.C740630Sug;
import X.InterfaceC1879520ytv;
import X.InterfaceC709620Rll;
import X.InterfaceC737870SqE;
import X.InterfaceC738130Sqe;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingMobUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.gamora.editor.text.TextTopScene;
import com.ss.android.ugc.gamora.editor.text.util.TextMobKt;
import com.ss.android.ugc.gamora.editor.text.util.TextModeQuitType;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes10.dex */
public class ALambdaS31S0200100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        int size;
        ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "云特征提取异常");
        Lazy lazy = ContentUnderstandingMobUtils.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS31S0200100_17.j2;
        List list = (List) aLambdaS31S0200100_17.l1;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ContentUnderstandingMobUtils.LIZ(0, size, jCurrentTimeMillis, "preload");
        ((CancellableContinuation) aLambdaS31S0200100_17.l0).resume(null, AFLambdaS373S0000000_17.get$arr$(181));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextMonitorKt.LIZJ(((InfiniEditTextPanelBottomAreaComponent) aLambdaS31S0200100_17.l1).getCreationData(), false, aLambdaS31S0200100_17.j2);
        C740630Sug c740630Sug = (C740630Sug) aLambdaS31S0200100_17.l0;
        c740630Sug.LJ = null;
        ((InfiniEditTextPanelBottomAreaComponent) aLambdaS31S0200100_17.l1).setState(new ALambdaS901S0100000_17(c740630Sug, 705));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        InterfaceC1879520ytv interfaceC1879520ytv = (InterfaceC1879520ytv) aLambdaS31S0200100_17.l1;
        if (interfaceC1879520ytv != null) {
            interfaceC1879520ytv.LIZIZ((AVMusic) aLambdaS31S0200100_17.l0, false);
        }
        AVMusic aVMusic = (AVMusic) aLambdaS31S0200100_17.l0;
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        StickPointMonitorHelper.LIZLLL(false, aVMusic, exc);
        C0S6S c0s6s = C0S6S.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadMusicFile error ");
        sb.append(th.getMessage());
        C1G59.LJI(c0s6s, StringBuilderCache.release(sb));
        String musicId = ((AVMusic) aLambdaS31S0200100_17.l0).getMusicId();
        UrlModel playUrl = ((AVMusic) aLambdaS31S0200100_17.l0).playUrl;
        Intrinsics.checkNotNullExpressionValue(playUrl, "playUrl");
        StickPointMobUtilsKt.LIZIZ(musicId, String.valueOf(C2259911DQs.LIZJ(playUrl)), false, System.currentTimeMillis() - aLambdaS31S0200100_17.j2, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        if (((Ref.BooleanRef) aLambdaS31S0200100_17.l0).element && CreationReviewerExtKt.v(((InfiniChangeMaterialsConfig) aLambdaS31S0200100_17.l1).LJJJJIZL()) && !((InfiniChangeMaterialsConfig) aLambdaS31S0200100_17.l1).LJJJJIZL().fromDraft()) {
            C427620Giz.LIZIZ(System.currentTimeMillis() - aLambdaS31S0200100_17.j2);
            CutSameTemplateViewModel cutSameTemplateViewModelLJJJJJL = ((InfiniChangeMaterialsConfig) aLambdaS31S0200100_17.l1).LJJJJJL();
            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17((InfiniChangeMaterialsConfig) aLambdaS31S0200100_17.l1, 747);
            cutSameTemplateViewModelLJJJJJL.getClass();
            cutSameTemplateViewModelLJJJJJL.w = aLambdaS901S0100000_17;
            ((InfiniChangeMaterialsConfig) aLambdaS31S0200100_17.l1).LJJJJ(false);
            ((Ref.BooleanRef) aLambdaS31S0200100_17.l0).element = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        String str = (String) obj;
        EditOriginTextModel originTextModel = ((TextTopScene) aLambdaS31S0200100_17.l1).LLJJL().getOriginTextModel();
        if (originTextModel != null) {
            if (str == null) {
                str = "";
            }
            originTextModel.setContent(str);
        }
        DuxMultiStylePrompt duxMultiStylePrompt = (DuxMultiStylePrompt) ((Ref.ObjectRef) aLambdaS31S0200100_17.l0).element;
        if (duxMultiStylePrompt != null) {
            duxMultiStylePrompt.LIZJ();
        }
        ((InterfaceC709620Rll) ((TextTopScene) aLambdaS31S0200100_17.l1).f13884J.getValue()).mS();
        CreativeMonitorExperiment.LJII("save_edit", new ALambdaS900S0100000_16((TextTopScene) aLambdaS31S0200100_17.l1, 1198));
        TextMobKt.LIZ(((TextTopScene) aLambdaS31S0200100_17.l1).LLJJL(), System.currentTimeMillis() - aLambdaS31S0200100_17.j2, TextModeQuitType.SaveEdit);
        ((TextTopScene) aLambdaS31S0200100_17.l1).LLLIILIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        AVRecommendHashTagResponse aVRecommendHashTagResponse = (AVRecommendHashTagResponse) obj;
        HashtagStickerEditComponentV2 hashtagStickerEditComponentV2 = (HashtagStickerEditComponentV2) aLambdaS31S0200100_17.l1;
        Intrinsics.checkNotNull(aVRecommendHashTagResponse);
        long j = aLambdaS31S0200100_17.j2;
        C738400Sr5 c738400Sr5 = (C738400Sr5) aLambdaS31S0200100_17.l0;
        hashtagStickerEditComponentV2.getClass();
        List<C0U4F> listLIZ = C0U4K.LIZ(aVRecommendHashTagResponse);
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        HashtagStickerMobUtils.LIZJ(1, null, null, System.currentTimeMillis() - j, Integer.valueOf(!listLIZ.isEmpty() ? 1 : 0), c738400Sr5);
        if (listLIZ.isEmpty()) {
            hashtagStickerEditComponentV2.z0(new ArrayList(), HashtagNetworkState.Empty, 0);
        } else {
            ((ArrayList) hashtagStickerEditComponentV2.j).clear();
            ((ArrayList) hashtagStickerEditComponentV2.j).addAll(listLIZ);
            if (!hashtagStickerEditComponentV2.k) {
                hashtagStickerEditComponentV2.l = CollectionsKt___CollectionsKt.toMutableList((Collection) hashtagStickerEditComponentV2.j);
                hashtagStickerEditComponentV2.k = true;
            }
            hashtagStickerEditComponentV2.z0(CollectionsKt___CollectionsKt.toMutableList((Collection) hashtagStickerEditComponentV2.j), HashtagNetworkState.NoMore, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        String contentType;
        String contentSource;
        String enterFrom;
        InterfaceC737870SqE shortVideoContext;
        EditReportModel editReportModel;
        InterfaceC738130Sqe mobData;
        InterfaceC738130Sqe mobData2;
        InterfaceC738130Sqe mobData3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS31S0200100_17.j2 - ((C737940SqL) aLambdaS31S0200100_17.l0).LIZIZ.LIZ);
        creativeMobEvent.appendParam("ts_click_entrance", ((C737940SqL) aLambdaS31S0200100_17.l0).LIZIZ.LIZ);
        creativeMobEvent.appendParam("ts_show", aLambdaS31S0200100_17.j2);
        creativeMobEvent.appendParam("is_modify", ((C737940SqL) aLambdaS31S0200100_17.l0).LIZ ? 1 : 0);
        creativeMobEvent.appendParam("from", ((C737940SqL) aLambdaS31S0200100_17.l0).LIZIZ.LIZIZ.LIZ);
        IEditDataDelegate editData = ((TextStickerInputLayoutV3) aLambdaS31S0200100_17.l1).getEditData();
        String shootWay = null;
        if (editData != null && (mobData3 = editData.getMobData()) != null) {
            contentType = mobData3.getContentType();
        } else {
            contentType = null;
        }
        creativeMobEvent.appendParam("content_type", contentType);
        IEditDataDelegate editData2 = ((TextStickerInputLayoutV3) aLambdaS31S0200100_17.l1).getEditData();
        if (editData2 != null && (mobData2 = editData2.getMobData()) != null) {
            contentSource = mobData2.getContentSource();
        } else {
            contentSource = null;
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        IEditDataDelegate editData3 = ((TextStickerInputLayoutV3) aLambdaS31S0200100_17.l1).getEditData();
        if (editData3 != null && (mobData = editData3.getMobData()) != null) {
            enterFrom = mobData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        IEditDataDelegate editData4 = ((TextStickerInputLayoutV3) aLambdaS31S0200100_17.l1).getEditData();
        if (editData4 != null && (shortVideoContext = editData4.getShortVideoContext()) != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS31S0200100_17 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel r9 = (com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel) r9
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r0 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r0.getCreationData()
            long r1 = r8.j2
            r0 = 1
            com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt.LIZJ(r3, r0, r1)
            java.lang.Object r7 = r8.l0
            X.0Sug r7 = (X.C740630Sug) r7
            com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r0 = r9.getCategoryEffects()
            if (r0 == 0) goto L5f
            java.util.List r0 = r0.getEffects()
            if (r0 == 0) goto L5f
            java.lang.Object r6 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r6 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L32:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r2
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r6.getCreationData()
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate.LIZ()
            if (r0 == 0) goto L58
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLLLLL(r1)
            if (r0 != 0) goto L58
        L54:
            r5.add(r3)
            goto L32
        L58:
            boolean r0 = X.C762210ToO.LIZ(r2)
            if (r0 != 0) goto L32
            goto L54
        L5f:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            goto L6e
        L68:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
            if (r0 == 0) goto L5f
        L6e:
            r7.LJ = r0
            java.lang.Object r3 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r3 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r3
            kotlin.jvm.internal.ALambdaS901S0100000_17 r2 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            java.lang.Object r1 = r8.l0
            X.0Sug r1 = (X.C740630Sug) r1
            r0 = 706(0x2c2, float:9.9E-43)
            r2.<init>(r1, r0)
            r3.setState(r2)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r0 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r0
            java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r0.k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L8e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r1.next()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            goto L8e
        L9e:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r0 = (com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent) r0
            java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r0.k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S0200100_17.invoke$4(kotlin.jvm.internal.ALambdaS31S0200100_17, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS31S0200100_17 aLambdaS31S0200100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS31S0200100_17.j2 - ((C738790Sri) aLambdaS31S0200100_17.l1).LIZIZ);
        creativeMobEvent.appendParam("ts_click_entrance", ((C738790Sri) aLambdaS31S0200100_17.l1).LIZIZ);
        creativeMobEvent.appendParam("ts_show", aLambdaS31S0200100_17.j2);
        creativeMobEvent.appendParam("is_modify", ObjectExtKt.toInt(((C738790Sri) aLambdaS31S0200100_17.l1).LIZJ));
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS31S0200100_17.l0).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS31S0200100_17.l0).getMobData().getContentSource());
        creativeMobEvent.appendParam("enter_from", ((IEditDataDelegate) aLambdaS31S0200100_17.l0).getMobData().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((IEditDataDelegate) aLambdaS31S0200100_17.l0).getShortVideoContext().getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(long j, C737940SqL c737940SqL, TextStickerInputLayoutV3 textStickerInputLayoutV3, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c737940SqL;
        this.l1 = textStickerInputLayoutV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(long j, C738790Sri c738790Sri, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c738790Sri;
        this.l0 = iEditDataDelegate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS31S0200100_17) (LINE:67371011) kotlin.jvm.internal.ALambdaS31S0200100_17.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS31S0200100_17) (LINE:67371013) kotlin.jvm.internal.ALambdaS31S0200100_17.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS31S0200100_17, kotlin.jvm.internal.Lambda] */
    public ALambdaS31S0200100_17(long j, long j2, List<String> list, CancellableContinuation<? super C428700Gkj> cancellableContinuation) {
        long j3;
        Object obj;
        lambda.$t = cancellableContinuation;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = list;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(InterfaceC1879520ytv interfaceC1879520ytv, AVMusic aVMusic, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1879520ytv;
        this.l0 = aVMusic;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent, long j, C740630Sug c740630Sug, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniEditTextPanelBottomAreaComponent;
        this.j2 = j;
        this.l0 = c740630Sug;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS31S0200100_17) (LINE:67567616) kotlin.jvm.internal.ALambdaS31S0200100_17.$t int, block:B:2:0x0000 */
    public ALambdaS31S0200100_17(TextTopScene textTopScene, TextTopScene textTopScene2, Ref.ObjectRef<DuxMultiStylePrompt> objectRef, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = textTopScene;
        this.l0 = textTopScene2;
        this.j2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(HashtagStickerEditComponentV2 hashtagStickerEditComponentV2, long j, C738400Sr5 c738400Sr5, int i) {
        super(1);
        this.$t = i;
        this.l1 = hashtagStickerEditComponentV2;
        this.j2 = j;
        this.l0 = c738400Sr5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0200100_17(Ref.BooleanRef booleanRef, InfiniChangeMaterialsConfig infiniChangeMaterialsConfig, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = infiniChangeMaterialsConfig;
        this.j2 = j;
    }
}
