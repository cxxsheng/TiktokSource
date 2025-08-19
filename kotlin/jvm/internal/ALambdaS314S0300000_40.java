package kotlin.jvm.internal;

import X.C13FO;
import X.C13GW;
import X.C13H0;
import X.C14C6;
import X.C14FQ;
import X.C14FV;
import X.C14FX;
import X.C14FZ;
import X.C1693080u3D;
import X.C1894750zIU;
import X.C19470910zo;
import X.C20234613zh;
import X.C20264814Ax;
import X.C20275514Fa;
import X.C20289914Ko;
import X.C2127808Fd;
import X.C2194581Ao1;
import X.InterfaceC20137713k4;
import X.InterfaceC20267514By;
import X.InterfaceC20290214Kr;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.clientai.ClientAIServiceImpl;
import com.bytedance.android.ec.model.clientai.SimpleFeatureQuery;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.newfollow.component.FollowFeedSkyLightWatchedComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagImages;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagTexts;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.listen.v2.adpter.CoverPlaceHolder;
import com.ss.android.ugc.aweme.listen.v2.adpter.LACompilationAdapter;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchAsyncFetchAdRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.cache.DebugWrapper;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelMultiImagesInfo;
import com.ss.ugc.aweme.LabelMultiTextsInfo;
import com.ss.ugc.aweme.LabelMultiTextsStyle;
import com.ss.ugc.aweme.LabelTextInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS314S0300000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(C14FV c14fv, C14FQ c14fq, LabelCandidate labelCandidate, int i) {
        super(0);
        this.$t = i;
        this.l2 = c14fv;
        this.l0 = c14fq;
        this.l1 = labelCandidate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS314S0300000_40(FlowAwemeSet flowAwemeSet, FlowAwemeSet flowAwemeSet2, LACompilationAdapter<T> lACompilationAdapter, CompilationFlow compilationFlow) {
        super(0);
        this.$t = compilationFlow;
        this.l0 = flowAwemeSet;
        this.l2 = flowAwemeSet2;
        this.l1 = lACompilationAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(BaseCommentPresenter baseCommentPresenter, QModel qModel, C14C6 c14c6, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseCommentPresenter;
        this.l0 = qModel;
        this.l1 = c14c6;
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
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ClientAIServiceImpl clientAIServiceImpl = (ClientAIServiceImpl) aLambdaS314S0300000_40.l2;
        List list = (List) aLambdaS314S0300000_40.l1;
        clientAIServiceImpl.getClass();
        ((Function1) aLambdaS314S0300000_40.l0).invoke(ClientAIServiceImpl.LIZ(list));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        C20264814Ax c20264814Ax = (C20264814Ax) aLambdaS314S0300000_40.l2;
        C2194581Ao1 c2194581Ao1 = (C2194581Ao1) aLambdaS314S0300000_40.l0;
        MediaQuality mediaQuality = (MediaQuality) aLambdaS314S0300000_40.l1;
        c20264814Ax.getClass();
        return C20264814Ax.LIZIZ(c2194581Ao1, mediaQuality, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((DVideoPreloadManager) aLambdaS314S0300000_40.l2).LIZLLL.LIZIZ((SimVideoUrlModel) aLambdaS314S0300000_40.l0, (PreloadTaskInfo) aLambdaS314S0300000_40.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        return ((DebugWrapper) aLambdaS314S0300000_40.l2).LIZIZ.LIZLLL((SimVideoUrlModel) aLambdaS314S0300000_40.l1, (ICacheManager.CacheMode) aLambdaS314S0300000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((InterfaceC20267514By) aLambdaS314S0300000_40.l2).LJIIIIZZ((Aweme) aLambdaS314S0300000_40.l1, (DiggAction) aLambdaS314S0300000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((InterfaceC20267514By) aLambdaS314S0300000_40.l2).LJFF((Aweme) aLambdaS314S0300000_40.l1, (DiggAction) aLambdaS314S0300000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((InterfaceC20267514By) aLambdaS314S0300000_40.l2).LIZLLL((Aweme) aLambdaS314S0300000_40.l1, (DiggAction) aLambdaS314S0300000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((BaseCommentPresenter) aLambdaS314S0300000_40.l2).LJJIJIL((QModel) aLambdaS314S0300000_40.l0, (C14C6) aLambdaS314S0300000_40.l1);
        BaseCommentPresenter baseCommentPresenter = (BaseCommentPresenter) aLambdaS314S0300000_40.l2;
        CommentViewModel commentViewModel = baseCommentPresenter.i;
        if (commentViewModel != null) {
            InterfaceC20290214Kr interfaceC20290214KrLJJIJ = baseCommentPresenter.LJJIJ();
            C20289914Ko c20289914Ko = commentViewModel.e;
            if (interfaceC20290214KrLJJIJ != null) {
                c20289914Ko.LIZ.remove(interfaceC20290214KrLJJIJ);
            } else {
                c20289914Ko.getClass();
            }
        }
        baseCommentPresenter.g = null;
        baseCommentPresenter.h = null;
        baseCommentPresenter.i = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        ((SearchAsyncFetchAdRequestHandler) aLambdaS314S0300000_40.l2).LIZIZ((C13FO) aLambdaS314S0300000_40.l1, ((C13H0) ((C13GW) aLambdaS314S0300000_40.l0).LIZ).LIZJ);
        Lazy lazy = SearchTraceUtils.LIZ;
        SearchTraceUtils.LIZ("request_success_no_diff_async", (C13H0) ((C13GW) aLambdaS314S0300000_40.l0).LIZ, "", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ((C13H0) ((C13GW) aLambdaS314S0300000_40.l0).LIZ).LJIIL))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        String displayContent;
        C14FV c14fv = (C14FV) aLambdaS314S0300000_40.l2;
        C14FQ ability = (C14FQ) aLambdaS314S0300000_40.l0;
        LabelCandidate labelCandidate = (LabelCandidate) aLambdaS314S0300000_40.l1;
        c14fv.getClass();
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        Map<String, String> mapLJIILIIL = c14fv.LJIILIIL(ability, labelCandidate);
        if (mapLJIILIIL == null) {
            mapLJIILIIL = MapsKt__MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIILIIL);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TemplateTagView templateTagViewLIZ = ability.LIZ().LIZ();
        if (templateTagViewLIZ != null && (displayContent = templateTagViewLIZ.getDisplayContent()) != null) {
            linkedHashMap.put("label_title", displayContent);
        }
        mutableMap.putAll(linkedHashMap);
        return mutableMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aLambdaS314S0300000_40.l2;
        LabelElement labelElement = (LabelElement) aLambdaS314S0300000_40.l1;
        LabelMultiImagesInfo labelMultiImagesInfo = labelElement.multiImages;
        List list = (List) aLambdaS314S0300000_40.l0;
        Context context = templateTagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TemplateTagImages templateTagImages = new TemplateTagImages(context);
        templateTagImages.LIZ(labelMultiImagesInfo);
        List actions = C14FX.LIZ(list, labelElement.eventId);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Iterator it = ((ArrayList) actions).iterator();
        while (it.hasNext()) {
            C14FZ c14fz = (C14FZ) it.next();
            if (c14fz instanceof C20275514Fa) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(templateTagImages, new ACListenerS16S0200000_2(c14fz, templateTagImages, 547));
            }
        }
        templateTagContainer.addView(templateTagImages);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        int currentPosition;
        String aid;
        FollowFeedDataContextImpl dataContext;
        C20234613zh feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        C20234613zh feedContext2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        IUnwatchStateMachine.WatchedScene watchedScene = (IUnwatchStateMachine.WatchedScene) aLambdaS314S0300000_40.l1;
        if (watchedScene == IUnwatchStateMachine.WatchedScene.RecentUpdateUnreadFeed || watchedScene == IUnwatchStateMachine.WatchedScene.SkyLightHighValueRecentUpdateUnreadFeed) {
            InterfaceC20137713k4 interfaceC20137713k4GZ0 = ((FollowFeedSkyLightWatchedComponent) aLambdaS314S0300000_40.l2).gZ0();
            if (interfaceC20137713k4GZ0 != null && (feedContext2 = interfaceC20137713k4GZ0.getFeedContext()) != null && (iFeedDataContextFeedDataContext2 = feedContext2.feedDataContext()) != null) {
                currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            InterfaceC20137713k4 interfaceC20137713k4GZ02 = ((FollowFeedSkyLightWatchedComponent) aLambdaS314S0300000_40.l2).gZ0();
            if (interfaceC20137713k4GZ02 != null && (feedContext = interfaceC20137713k4GZ02.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                aid = currentItem.getAid();
            } else {
                aid = null;
            }
            C2127808Fd c2127808Fd = new C2127808Fd();
            DeleteParams deleteParams = c2127808Fd.LIZ;
            deleteParams.LIZ = 1;
            deleteParams.LIZIZ = 4;
            deleteParams.LIZJ = currentPosition;
            deleteParams.LIZLLL = aid;
            c2127808Fd.LIZIZ((String) ((C19470910zo) aLambdaS314S0300000_40.l0).LIZ);
            DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
            InterfaceC20137713k4 interfaceC20137713k4GZ03 = ((FollowFeedSkyLightWatchedComponent) aLambdaS314S0300000_40.l2).gZ0();
            if (interfaceC20137713k4GZ03 != null && (dataContext = interfaceC20137713k4GZ03.getDataContext()) != null) {
                Intrinsics.checkNotNull(deleteParamsLIZ);
                dataContext.LIZ(deleteParamsLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        List<LabelTextInfo> list;
        LabelMultiTextsStyle labelMultiTextsStyle;
        Integer num;
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aLambdaS314S0300000_40.l2;
        LabelElement labelElement = (LabelElement) aLambdaS314S0300000_40.l1;
        LabelMultiTextsInfo labelMultiTextsInfo = labelElement.multiTexts;
        List list2 = (List) aLambdaS314S0300000_40.l0;
        Context context = templateTagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TemplateTagTexts templateTagTexts = new TemplateTagTexts(context);
        if ((labelMultiTextsInfo instanceof LabelMultiTextsInfo) && (list = labelMultiTextsInfo.texts) != null && !list.isEmpty() && (labelMultiTextsStyle = labelMultiTextsInfo.style) != null) {
            int i = labelMultiTextsStyle.layout;
            if (i != 0) {
                if (i == 1) {
                    templateTagTexts.setOrientation(1);
                }
            } else {
                templateTagTexts.setOrientation(0);
            }
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Intrinsics.checkNotNull(obj);
                Context context2 = templateTagTexts.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1894750zIU c1894750zIU = new C1894750zIU(context2);
                c1894750zIU.LJIJJLI(obj);
                if (i2 < list.size() - 1) {
                    List<Integer> list3 = labelMultiTextsStyle.padding;
                    if (list3 == null || (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) == null) {
                        num = 4;
                    }
                    if (templateTagTexts.getOrientation() == 0) {
                        c1894750zIU.setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    } else {
                        c1894750zIU.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
                templateTagTexts.addView(c1894750zIU);
                i2 = i3;
            }
        }
        List actions = C14FX.LIZ(list2, labelElement.eventId);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Iterator it = ((ArrayList) actions).iterator();
        while (it.hasNext()) {
            C14FZ c14fz = (C14FZ) it.next();
            if (c14fz instanceof C20275514Fa) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(templateTagTexts, new ACListenerS16S0200000_2(c14fz, templateTagTexts, 549));
            }
        }
        templateTagContainer.addView(templateTagTexts);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS314S0300000_40 aLambdaS314S0300000_40) {
        List arrayList;
        Aweme aweme;
        Collection collection;
        FlowAwemeSet flowAwemeSet = (FlowAwemeSet) aLambdaS314S0300000_40.l0;
        if (flowAwemeSet == null || (collection = flowAwemeSet.LIZIZ) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList(collection)) == null) {
            arrayList = new ArrayList();
        }
        ((LACompilationAdapter) aLambdaS314S0300000_40.l2).getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            if (!C1693080u3D.LIZLLL(aweme) || !C1693080u3D.LIZJ(aweme) || !AppContextManager.INSTANCE.isDouyinLite()) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            if (BaseDataFlowViewModel.this.r) {
                arrayList2.add(0, CoverPlaceHolder.FIRST);
            }
            if (BaseDataFlowViewModel.this.q) {
                arrayList2.add(arrayList2.size(), CoverPlaceHolder.LAST);
            }
        }
        LACompilationAdapter lACompilationAdapter = (LACompilationAdapter) aLambdaS314S0300000_40.l2;
        lACompilationAdapter.f = lACompilationAdapter.g;
        lACompilationAdapter.g = arrayList2;
        DiffUtil.calculateDiff(lACompilationAdapter.h).dispatchUpdatesTo(lACompilationAdapter);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS314S0300000_40(IUnwatchStateMachine.WatchedScene watchedScene, IUnwatchStateMachine.WatchedScene watchedScene2, FollowFeedSkyLightWatchedComponent followFeedSkyLightWatchedComponent, C19470910zo<String> c19470910zo) {
        super(0);
        this.$t = c19470910zo;
        this.l1 = watchedScene;
        this.l2 = watchedScene2;
        this.l0 = followFeedSkyLightWatchedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS314S0300000_40(ClientAIServiceImpl clientAIServiceImpl, ClientAIServiceImpl clientAIServiceImpl2, List<SimpleFeatureQuery> list, Function1<? super JSONObject, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = clientAIServiceImpl;
        this.l1 = clientAIServiceImpl2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(DebugWrapper debugWrapper, SimVideoUrlModel simVideoUrlModel, ICacheManager.CacheMode cacheMode, int i) {
        super(0);
        this.$t = i;
        this.l2 = debugWrapper;
        this.l1 = simVideoUrlModel;
        this.l0 = cacheMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS314S0300000_40(TemplateTagContainer templateTagContainer, TemplateTagContainer templateTagContainer2, LabelElement labelElement, List<? extends C14FZ> list) {
        super(0);
        this.$t = list;
        this.l2 = templateTagContainer;
        this.l1 = templateTagContainer2;
        this.l0 = labelElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(InterfaceC20267514By interfaceC20267514By, Aweme aweme, DiggAction diggAction, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC20267514By;
        this.l1 = aweme;
        this.l0 = diggAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS314S0300000_40(SearchAsyncFetchAdRequestHandler searchAsyncFetchAdRequestHandler, SearchAsyncFetchAdRequestHandler searchAsyncFetchAdRequestHandler2, C13FO c13fo, C13GW<C13H0> c13gw) {
        super(0);
        this.$t = c13gw;
        this.l2 = searchAsyncFetchAdRequestHandler;
        this.l1 = searchAsyncFetchAdRequestHandler2;
        this.l0 = c13fo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(DVideoPreloadManager dVideoPreloadManager, SimVideoUrlModel simVideoUrlModel, PreloadTaskInfo preloadTaskInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = dVideoPreloadManager;
        this.l0 = simVideoUrlModel;
        this.l1 = preloadTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS314S0300000_40(C20264814Ax c20264814Ax, C2194581Ao1 c2194581Ao1, MediaQuality mediaQuality, int i) {
        super(0);
        this.$t = i;
        this.l2 = c20264814Ax;
        this.l0 = c2194581Ao1;
        this.l1 = mediaQuality;
    }
}
