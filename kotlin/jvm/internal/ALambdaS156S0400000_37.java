package kotlin.jvm.internal;

import X.AbstractC1868520ycB;
import X.C1868410yc0;
import X.C1868420yc1;
import X.C1868540ycD;
import X.C1875930yo8;
import X.C1879150ytK;
import X.C1906080zal;
import X.C1910310zha;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1911490zjU;
import X.C1911500zjV;
import X.C1915450zps;
import X.C1915460zpt;
import X.C545170LJo;
import X.C756170Tee;
import Y.ASListenerS0S0400000_37;
import Y.ASListenerS3S0300000_37;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.NativeStreeTask;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.PreCreateNodeView;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler;
import com.bytedance.locallife.dito.core.manager.DitoDataManager;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS156S0400000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0400000_37(Context context, Card card, EvilView evilView, C1868540ycD c1868540ycD, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = card;
        this.l3 = evilView;
        this.l2 = c1868540ycD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(GenericTemplate genericTemplate, GenericTemplate genericTemplate2, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l0 = genericTemplate;
        this.l3 = genericTemplate2;
        this.l1 = applyGenericTemplateActionWithProcess;
        this.l2 = nPApplyTarget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(GenericTemplate genericTemplate, GenericTemplate genericTemplate2, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l0 = genericTemplate;
        this.l3 = genericTemplate2;
        this.l1 = optimizeApplyGenericTemplateActionWithProcess;
        this.l2 = nPApplyTarget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, DitoLocateActionHandler ditoLocateActionHandler, Ref.ObjectRef<BaseDitoModel<?>> objectRef, C1915460zpt c1915460zpt) {
        super(0);
        this.$t = c1915460zpt;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = ditoLocateActionHandler;
        this.l1 = objectRef;
    }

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
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        ((CoverLoadPresenter) aLambdaS156S0400000_37.l3).LIZ((Aweme) aLambdaS156S0400000_37.l0, (SmartImageView) aLambdaS156S0400000_37.l1, (Pair) ((Ref.ObjectRef) aLambdaS156S0400000_37.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        ((CoverLoadPresenter) aLambdaS156S0400000_37.l3).LIZ((Aweme) aLambdaS156S0400000_37.l0, (SmartImageView) aLambdaS156S0400000_37.l1, (Pair) aLambdaS156S0400000_37.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        T value;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS156S0400000_37.l2;
        IndexedValue indexedValueLIZJ = C1910310zha.LIZJ((C1910310zha) aLambdaS156S0400000_37.l3, (C1910320zhb) aLambdaS156S0400000_37.l1, (List) aLambdaS156S0400000_37.l0);
        if (indexedValueLIZJ != null) {
            value = indexedValueLIZJ.getValue();
        } else {
            value = 0;
        }
        objectRef.element = value;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        ConcurrentHashMap<String, NodeHolder> concurrentHashMapLIZIZ = BuildViewTreeTaskKt.LIZIZ((Context) aLambdaS156S0400000_37.l1, (Card) aLambdaS156S0400000_37.l0, (Card) aLambdaS156S0400000_37.l0, ((EvilView) aLambdaS156S0400000_37.l3).getNodeHolderMap(), null);
        C1868420yc1.LIZ((Card) aLambdaS156S0400000_37.l0, (EvilView) aLambdaS156S0400000_37.l3);
        C1868410yc0.LIZ((C1868540ycD) aLambdaS156S0400000_37.l2, (EvilView) aLambdaS156S0400000_37.l3, concurrentHashMapLIZIZ, (Card) aLambdaS156S0400000_37.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        T value;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS156S0400000_37.l2;
        IndexedValue indexedValueLIZJ = DitoDataManager.LIZJ((DitoDataManager) aLambdaS156S0400000_37.l3, (C1910330zhc) aLambdaS156S0400000_37.l1, (List) aLambdaS156S0400000_37.l0);
        if (indexedValueLIZJ != null) {
            value = indexedValueLIZJ.getValue();
        } else {
            value = 0;
        }
        objectRef.element = value;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        Map<String, Object> dataCtx;
        Map<String, ? extends Object> map;
        SlcTemplateContext templateContext = ((BaseSlcViewManager) aLambdaS156S0400000_37.l3).getTemplateContext();
        IAction iAction = (IAction) aLambdaS156S0400000_37.l0;
        Function0 function0 = (Function0) aLambdaS156S0400000_37.l1;
        if (function0 == null || (dataCtx = (Map) function0.invoke()) == null) {
            dataCtx = ((BaseSlcViewManager) aLambdaS156S0400000_37.l3).getDataCtx();
        }
        Function0 function02 = (Function0) aLambdaS156S0400000_37.l2;
        if (function02 != null) {
            map = (Map) function02.invoke();
        } else {
            map = null;
        }
        String type = templateContext.getEvalAction(iAction, dataCtx, map).getType();
        SlcTemplateContext templateContext2 = ((BaseSlcViewManager) aLambdaS156S0400000_37.l3).getTemplateContext();
        HashMap map2 = new HashMap();
        map2.put("click_interval", Integer.valueOf(templateContext2.getRenderContext().getClickInterval()));
        if (type != null) {
            map2.put("click_action_type", type);
        }
        SlcEventHelper.INSTANCE.getClass();
        SlcEventHelper.LIZ(templateContext2, map2, null, null);
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS156S0400000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS156S0400000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.APPLY_SUCCESS, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS156S0400000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.APPLY_SUCCESS, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS156S0400000_37.l3).LJI((GenericTemplate) aLambdaS156S0400000_37.l0, new C1879150ytK(taskStatus, (NPApplyTarget) aLambdaS156S0400000_37.l1, (ArrayList) aLambdaS156S0400000_37.l2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        String title;
        TaskStatus taskStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【applySuccess】 genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS156S0400000_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS156S0400000_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS156S0400000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS156S0400000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.APPLY_SUCCESS, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS156S0400000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = Status.APPLY_SUCCESS;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS156S0400000_37.l3;
            taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS156S0400000_37.l3).LJFF((GenericTemplate) aLambdaS156S0400000_37.l0, new C1879150ytK(taskStatus, (NPApplyTarget) aLambdaS156S0400000_37.l1, (ArrayList) aLambdaS156S0400000_37.l2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        Drawable drawable;
        RecyclerView recyclerView;
        if (!((Ref.BooleanRef) aLambdaS156S0400000_37.l0).element) {
            com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler ditoLocateActionHandler = (com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler) aLambdaS156S0400000_37.l3;
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel baseDitoModel = (com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel) ((Ref.ObjectRef) aLambdaS156S0400000_37.l2).element;
            C1915450zps c1915450zps = (C1915450zps) aLambdaS156S0400000_37.l1;
            ditoLocateActionHandler.getClass();
            int i = -DimensUtilKt.LIZ(Float.valueOf(c1915450zps.LIZLLL));
            if (c1915450zps.LIZJ) {
                ASListenerS3S0300000_37 aSListenerS3S0300000_37 = new ASListenerS3S0300000_37(ditoLocateActionHandler, baseDitoModel, c1915450zps, 0);
                RecyclerView recyclerView2 = ditoLocateActionHandler.a.a.l;
                if (recyclerView2 != null) {
                    recyclerView2.addOnScrollListener(aSListenerS3S0300000_37);
                }
                ditoLocateActionHandler.a.g.LJLIIL().setValue(new C1911490zjU(baseDitoModel, i, true, c1915450zps.LJ, 0, false, false, false, null, 496));
            } else {
                if (c1915450zps.LJFF && (drawable = c1915450zps.LJIIIIZZ) != null && (recyclerView = ditoLocateActionHandler.a.a.l) != null) {
                    recyclerView.addOnScrollListener(new ASListenerS0S0400000_37(ditoLocateActionHandler, baseDitoModel, drawable, c1915450zps, 0));
                }
                ditoLocateActionHandler.a.g.LJLIIL().setValue(new C1911490zjU(baseDitoModel, i, true, c1915450zps.LJ, 0, false, false, false, null, 496));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        PreCreateNodeView preCreateNodeView;
        AbstractC1868520ycB abstractC1868520ycBLIZ;
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(((EvilStretchTree) aLambdaS156S0400000_37.l3).getPostOrderArray()); lastIndex >= 0; lastIndex--) {
            EvilStretchNode evilStretchNode = ((EvilStretchTree) aLambdaS156S0400000_37.l3).getNodeMap().get(((EvilStretchTree) aLambdaS156S0400000_37.l3).getPostOrderArray().get(lastIndex));
            if (evilStretchNode != null) {
                String tagName = evilStretchNode.getTagName();
                NativeStreeTask nativeStreeTask = NativeStreeTask.LIZ;
                C1868540ycD c1868540ycD = (C1868540ycD) aLambdaS156S0400000_37.l1;
                nativeStreeTask.getClass();
                AbstractC1868520ycB abstractC1868520ycBLIZ2 = NativeStreeTask.LIZ(c1868540ycD, tagName);
                if (abstractC1868520ycBLIZ2 != null) {
                    EvilStretchNode evilStretchNode2 = ((EvilStretchTree) aLambdaS156S0400000_37.l3).getNodeMap().get(evilStretchNode.getSuperNodeId());
                    if (evilStretchNode2 != null && (((abstractC1868520ycBLIZ = NativeStreeTask.LIZ((C1868540ycD) aLambdaS156S0400000_37.l1, evilStretchNode2.getTagName())) != null && abstractC1868520ycBLIZ.LIZIZ()) || (evilStretchNode2 != null && evilStretchNode2.getLazyBuildView()))) {
                        evilStretchNode.setLazyBuildView(true);
                    }
                    if (((C1868540ycD) aLambdaS156S0400000_37.l1).LIZIZ == Card.RefreshFrom.LOAD && (preCreateNodeView = (PreCreateNodeView) aLambdaS156S0400000_37.l2) != null) {
                        preCreateNodeView.preCreate(evilStretchNode.getTagName());
                    }
                    NativeStreeTask.LIZIZ((NativeCard) aLambdaS156S0400000_37.l0, "style", abstractC1868520ycBLIZ2.LIZ, evilStretchNode.getStyleMap());
                    NativeStreeTask.LIZIZ((NativeCard) aLambdaS156S0400000_37.l0, "attribute", abstractC1868520ycBLIZ2.LIZIZ, evilStretchNode.getAttributeMap());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS156S0400000_37 aLambdaS156S0400000_37) {
        Drawable drawable;
        RecyclerView recyclerView;
        if (!((Ref.BooleanRef) aLambdaS156S0400000_37.l0).element) {
            DitoLocateActionHandler ditoLocateActionHandler = (DitoLocateActionHandler) aLambdaS156S0400000_37.l3;
            BaseDitoModel baseDitoModel = (BaseDitoModel) ((Ref.ObjectRef) aLambdaS156S0400000_37.l2).element;
            C1915460zpt c1915460zpt = (C1915460zpt) aLambdaS156S0400000_37.l1;
            ditoLocateActionHandler.getClass();
            int i = -C1906080zal.LIZIZ(Float.valueOf(c1915460zpt.LIZLLL));
            if (c1915460zpt.LIZJ) {
                ASListenerS3S0300000_37 aSListenerS3S0300000_37 = new ASListenerS3S0300000_37(ditoLocateActionHandler, baseDitoModel, c1915460zpt, 1);
                RecyclerView recyclerView2 = ditoLocateActionHandler.a.a.l;
                if (recyclerView2 != null) {
                    recyclerView2.addOnScrollListener(aSListenerS3S0300000_37);
                }
                ditoLocateActionHandler.a.g.LJLIL().setValue(new C1911500zjV(baseDitoModel, i, true, c1915460zpt.LJ, 0, false, false, false, null, 496));
            } else {
                if (c1915460zpt.LJFF && (drawable = c1915460zpt.LJIIIIZZ) != null && (recyclerView = ditoLocateActionHandler.a.a.l) != null) {
                    recyclerView.addOnScrollListener(new ASListenerS0S0400000_37(ditoLocateActionHandler, baseDitoModel, drawable, c1915460zpt, 1));
                }
                ditoLocateActionHandler.a.g.LJLIL().setValue(new C1911500zjV(baseDitoModel, i, true, c1915460zpt.LJ, 0, false, false, false, null, 496));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0237 A[LOOP:1: B:51:0x0231->B:53:0x0237, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS156S0400000_37 r76) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS156S0400000_37.invoke$9(kotlin.jvm.internal.ALambdaS156S0400000_37):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0400000_37(BaseSlcViewManager baseSlcViewManager, IAction iAction, Function0 function0, Function0 function02, int i) {
        super(0);
        this.$t = i;
        this.l3 = baseSlcViewManager;
        this.l0 = iAction;
        this.l1 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(CoverLoadPresenter coverLoadPresenter, CoverLoadPresenter coverLoadPresenter2, Aweme aweme, SmartImageView smartImageView, Ref.ObjectRef<Pair<Integer, Integer>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l3 = coverLoadPresenter;
        this.l0 = coverLoadPresenter2;
        this.l1 = aweme;
        this.l2 = smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(CoverLoadPresenter coverLoadPresenter, CoverLoadPresenter coverLoadPresenter2, Aweme aweme, SmartImageView smartImageView, Pair<Integer, Integer> pair) {
        super(0);
        this.$t = pair;
        this.l3 = coverLoadPresenter;
        this.l0 = coverLoadPresenter2;
        this.l1 = aweme;
        this.l2 = smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0400000_37(EvilStretchTree evilStretchTree, C1868540ycD c1868540ycD, PreCreateNodeView preCreateNodeView, NativeCard nativeCard, int i) {
        super(0);
        this.$t = i;
        this.l3 = evilStretchTree;
        this.l1 = c1868540ycD;
        this.l2 = preCreateNodeView;
        this.l0 = nativeCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl2, List<C756170Tee> list, C1875930yo8 c1875930yo8, Intent intent) {
        super(0);
        this.$t = intent;
        this.l3 = albumAutoFilmChosenResultImpl;
        this.l1 = albumAutoFilmChosenResultImpl2;
        this.l2 = list;
        this.l0 = c1875930yo8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(Ref.ObjectRef objectRef, Ref.ObjectRef<com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?>> objectRef2, C1910310zha c1910310zha, C1910320zhb c1910320zhb, List<? extends com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l1 = c1910310zha;
        this.l0 = c1910320zhb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(Ref.ObjectRef objectRef, Ref.ObjectRef<BaseDitoModel<?>> objectRef2, DitoDataManager ditoDataManager, C1910330zhc c1910330zhc, List<? extends BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l1 = ditoDataManager;
        this.l0 = c1910330zhc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0400000_37(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler ditoLocateActionHandler, Ref.ObjectRef<com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?>> objectRef, C1915450zps c1915450zps) {
        super(0);
        this.$t = c1915450zps;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = ditoLocateActionHandler;
        this.l1 = objectRef;
    }
}
