package kotlin.jvm.internal;

import X.C0R93;
import X.C0T40;
import X.C0T42;
import X.C0T85;
import X.C0TQG;
import X.C0TQH;
import X.C0TQN;
import X.C425320GfH;
import X.C711530Roq;
import X.C745140T4r;
import X.C745610T6m;
import X.C745640T6p;
import X.C745730T6y;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizMixedMaterialsMonitor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.SingleEmitter;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS53S0500000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        ALambdaS491S0200000_18.invoke$next$1((File) aLambdaS53S0500000_18.l1, (Bitmap) aLambdaS53S0500000_18.l2, (NaviScene) aLambdaS53S0500000_18.l4, (NCChooseEditActivityParams) aLambdaS53S0500000_18.l3, (Activity) aLambdaS53S0500000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        String creationId = ((CreationData) aLambdaS53S0500000_18.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQN c0tqnLJIILL = C0TQG.LJIILL((CreationData) aLambdaS53S0500000_18.l0, ((C745140T4r) aLambdaS53S0500000_18.l2).LIZ, (C0TQH) aLambdaS53S0500000_18.l4, ((PublishModel) aLambdaS53S0500000_18.l3).getPrePublishType(), "MixedMaterialsPublisher");
        LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS53S0500000_18.l1;
        Intrinsics.checkNotNull(linkedHashMap);
        return new C745610T6m(creationId, c0tqnLJIILL, linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        String creationId = ((CreationData) aLambdaS53S0500000_18.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQN c0tqnLJIILL = C0TQG.LJIILL((CreationData) aLambdaS53S0500000_18.l0, ((C745140T4r) aLambdaS53S0500000_18.l2).LIZ, (C0TQH) aLambdaS53S0500000_18.l4, ((PublishModel) aLambdaS53S0500000_18.l3).getPrePublishType(), "InfiniSingleVideoPublisher");
        LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS53S0500000_18.l1;
        Intrinsics.checkNotNull(linkedHashMap);
        return new C745610T6m(creationId, c0tqnLJIILL, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS53S0500000_18 r7) {
        /*
            java.lang.Object r0 = r7.l4
            com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker r0 = (com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker) r0
            java.lang.Boolean r0 = r0.LIZ
            if (r0 == 0) goto L4d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4d
            kotlin.jvm.internal.ALambdaS491S0200000_18 r3 = new kotlin.jvm.internal.ALambdaS491S0200000_18
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r2 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData) r2
            java.lang.Object r1 = r7.l2
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager r1 = (com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager) r1
            r0 = 93
            r3.<init>(r2, r1, r0)
            java.lang.String r0 = "tns_video_push_words_sh"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r3)
            java.lang.Object r6 = r7.l0
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r5 = r7.l4
            com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker r5 = (com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker) r5
            kotlin.jvm.internal.ALambdaS849S0100000_18 r4 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            java.lang.Object r1 = r7.l1
            io.reactivex.SingleEmitter r1 = (io.reactivex.SingleEmitter) r1
            r0 = 294(0x126, float:4.12E-43)
            r4.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS543S0200000_18 r3 = new kotlin.jvm.internal.ALambdaS543S0200000_18
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r2 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData) r2
            java.lang.Object r1 = r7.l2
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager r1 = (com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager) r1
            r0 = 25
            r3.<init>(r2, r1, r0)
            X.C0TKF.LIZ(r6, r5, r4, r3)
        L4a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4d:
            java.lang.Object r1 = r7.l1
            io.reactivex.SingleEmitter r1 = (io.reactivex.SingleEmitter) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            X.C0GEE.LIZIZ(r1, r0)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS53S0500000_18.invoke$1(kotlin.jvm.internal.ALambdaS53S0500000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS53S0500000_18.l1).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS53S0500000_18.l1;
        C745140T4r c745140T4r = ((CreationXBizMixedMaterialsMonitor) aLambdaS53S0500000_18.l4).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        C0TQN c0tqnLJIILL = C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS53S0500000_18.l3, ((PublishModel) aLambdaS53S0500000_18.l2).getPrePublishType(), "mixed_materials");
        List list = (List) aLambdaS53S0500000_18.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0T85) it.next()).LIZIZ);
        }
        return new C745640T6p(creationId, c0tqnLJIILL, C0TQG.LJII(arrayList, true, false, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS53S0500000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS53S0500000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizMixedMaterialsMonitor) aLambdaS53S0500000_18.l4).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        C0TQN c0tqnLJIILL = C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS53S0500000_18.l2, ((PublishModel) aLambdaS53S0500000_18.l1).getPrePublishType(), "mixed_materials");
        List list = (List) aLambdaS53S0500000_18.l3;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0T85) it.next()).LIZIZ);
        }
        return new C745730T6y(creationId, c0tqnLJIILL, C0TQG.LJII(arrayList, false, true, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0500000_18 aLambdaS53S0500000_18) {
        String strLIZJ;
        String template_id;
        String req_id;
        String plusIconType;
        Boolean boolIsPortrait;
        String loki_id;
        long sub_type;
        CKGenericTemplateModel genericTemplateModel;
        HashMap map = new HashMap();
        SearchPropMobEvent searchPropMobEvent = (SearchPropMobEvent) aLambdaS53S0500000_18.l2;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS53S0500000_18.l4;
        Effect effect = (Effect) aLambdaS53S0500000_18.l1;
        C711530Roq c711530Roq = (C711530Roq) aLambdaS53S0500000_18.l3;
        CreationData creationData = (CreationData) aLambdaS53S0500000_18.l0;
        SearchPropMobEvent.GenericEffectShow genericEffectShow = (SearchPropMobEvent.GenericEffectShow) searchPropMobEvent;
        map.put("search_id", genericEffectShow.getSearchId());
        map.put("search_method", genericEffectShow.getSearchMethod());
        map.put("is_panel_unfold", genericEffectShow.getPanelUnfold());
        map.put("mv_index", String.valueOf(genericEffectShow.getIndex()));
        String str = "";
        if (cKGenericTemplateModel == null) {
            strLIZJ = "";
        } else {
            int type = (int) cKGenericTemplateModel.getType();
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                sub_type = genericTemplateModel.getSub_type();
            } else {
                sub_type = 0;
            }
            strLIZJ = GenericTemplateExtKt.LIZJ(type, Long.valueOf(sub_type));
        }
        map.put("mv_type", strLIZJ);
        if (cKGenericTemplateModel == null || (template_id = cKGenericTemplateModel.getTemplate_id()) == null) {
            template_id = "";
        }
        map.put("mv_id", template_id);
        if (cKGenericTemplateModel != null && (loki_id = cKGenericTemplateModel.getLoki_id()) != null) {
            str = loki_id;
        }
        map.put("mv_loki_id", str);
        map.put("tab_name", "search");
        String str2 = "0";
        if (cKGenericTemplateModel == null || (req_id = cKGenericTemplateModel.getReq_id()) == null) {
            req_id = "0";
        }
        map.put("mv_request_id", req_id);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slide_bar_mv_");
        sb.append(genericEffectShow.getSearchMethod());
        map.put("mv_source", StringBuilderCache.release(sb));
        map.put("pic_cnt", String.valueOf(c711530Roq.LIZIZ));
        map.put("video_cnt", String.valueOf(c711530Roq.LIZ));
        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(creationData);
        if (mvMobModelLJJLIIIJLLLLLLLZ != null && (boolIsPortrait = mvMobModelLJJLIIIJLLLLLLLZ.isPortrait()) != null) {
            if (!boolIsPortrait.booleanValue()) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_non_portrait", str2);
        }
        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ2 = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(creationData);
        if (mvMobModelLJJLIIIJLLLLLLLZ2 != null && (plusIconType = mvMobModelLJJLIIIJLLLLLLLZ2.getPlusIconType()) != null) {
            map.put("plus_icon_type", plusIconType);
        }
        String strLJJJJ = VideoPublishEditModelExtKt.LJJJJ(creationData);
        if (strLJJJJ != null && (!StringsKt__StringsKt.isBlank(strLJJJJ))) {
            map.put("is_posterior_upload_type", strLJJJJ);
        }
        Map mapLIZLLL = C425320GfH.LIZLLL(cKGenericTemplateModel, "show_mv_template");
        if (mapLIZLLL != null) {
            map.putAll(mapLIZLLL);
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS53S0500000_18 r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS53S0500000_18.invoke$4(kotlin.jvm.internal.ALambdaS53S0500000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS53S0500000_18(CreationData creationData, CreationData creationData2, C745140T4r c745140T4r, C0TQH c0tqh, PublishModel publishModel, LinkedHashMap<String, String> linkedHashMap) {
        super(0);
        this.$t = linkedHashMap;
        this.l0 = creationData;
        this.l2 = creationData2;
        this.l4 = c745140T4r;
        this.l3 = c0tqh;
        this.l1 = publishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0500000_18(C0T40 c0t40, CreationData creationData, InfiniPackData infiniPackData, C0T42 c0t42, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0t40;
        this.l1 = creationData;
        this.l4 = infiniPackData;
        this.l0 = c0t42;
        this.l3 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0500000_18(File file, Bitmap bitmap, NaviScene naviScene, NCChooseEditActivityParams nCChooseEditActivityParams, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = file;
        this.l2 = bitmap;
        this.l4 = naviScene;
        this.l3 = nCChooseEditActivityParams;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0500000_18(SearchPropMobEvent searchPropMobEvent, CKGenericTemplateModel cKGenericTemplateModel, Effect effect, C711530Roq c711530Roq, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchPropMobEvent;
        this.l4 = cKGenericTemplateModel;
        this.l1 = effect;
        this.l3 = c711530Roq;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS53S0500000_18(TitleSensitivityChecker titleSensitivityChecker, TitleSensitivityChecker titleSensitivityChecker2, Context context, SingleEmitter<Unit> singleEmitter, PublishData publishData, LoginManager loginManager) {
        super(0);
        this.$t = loginManager;
        this.l4 = titleSensitivityChecker;
        this.l0 = titleSensitivityChecker2;
        this.l1 = context;
        this.l3 = singleEmitter;
        this.l2 = publishData;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS53S0500000_18(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4, com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizMixedMaterialsMonitor r5, X.C0TQH r6, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r7, java.util.List<X.C0T85<com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData>> r8) {
        /*
            r2 = this;
            r2.$t = r8
            int r8 = 6 - r8
            if (r8 == 0) goto L16
            r1 = r2
            r1.l0 = r3
            r1.l4 = r4
            r1.l2 = r5
            r1.l1 = r6
            r1.l3 = r7
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l1 = r3
            r1.l4 = r4
            r1.l3 = r5
            r1.l2 = r6
            r1.l0 = r7
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS53S0500000_18.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizMixedMaterialsMonitor, X.0TQH, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel, java.util.List, int):void");
    }
}
