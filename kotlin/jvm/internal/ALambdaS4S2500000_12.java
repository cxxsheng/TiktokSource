package kotlin.jvm.internal;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl;
import com.ss.android.ugc.aweme.search.ui.DoubleBallTextDialog;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.ISearchVideoEditorConfig;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.unity3d.player.api.BuildConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S2500000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS4S2500000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2500000_12 aLambdaS4S2500000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(new ALambdaS7S2400000_12((IComposerService) aLambdaS4S2500000_12.l3, (IComposerService) aLambdaS4S2500000_12.s0, (String) aLambdaS4S2500000_12.l5, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS4S2500000_12.l6, (SearchVideoEditorImpl) aLambdaS4S2500000_12.l2, (Activity) aLambdaS4S2500000_12.s1, (String) 3));
        callback.editCallback(new ALambdaS896S0100000_12((DoubleBallTextDialog) aLambdaS4S2500000_12.l4, 755));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2500000_12 aLambdaS4S2500000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS4S2500000_12.l2;
        final String str = aLambdaS4S2500000_12.s0;
        final SearchVideoEditorImpl searchVideoEditorImpl = (SearchVideoEditorImpl) aLambdaS4S2500000_12.l6;
        final String str2 = aLambdaS4S2500000_12.s1;
        final Map map = (Map) aLambdaS4S2500000_12.l4;
        final Map map2 = (Map) aLambdaS4S2500000_12.l3;
        final Map map3 = (Map) aLambdaS4S2500000_12.l5;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl$enterVideoEditPage$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Object obj2;
                ISearchVideoEditorConfig.AISearchEditAnchorModel aISearchEditAnchorModel;
                Intrinsics.checkNotNullParameter(service, "service");
                SearchVideoEditorImpl searchVideoEditorImpl2 = searchVideoEditorImpl;
                Activity activity2 = activity;
                searchVideoEditorImpl2.getClass();
                DoubleBallTextDialog doubleBallTextDialog = new DoubleBallTextDialog(activity2);
                doubleBallTextDialog.setText("加载中");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallTextDialog);
                System.currentTimeMillis();
                String json = GsonUtil.toJson(new ISearchVideoEditorConfig.AISearchEditorDraftModel(str2, Boolean.TRUE));
                Map<String, Object> map4 = map;
                if (map4 != null) {
                    obj2 = map4.get("anchor");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof ISearchVideoEditorConfig.AISearchEditAnchorModel) {
                    aISearchEditAnchorModel = (ISearchVideoEditorConfig.AISearchEditAnchorModel) obj2;
                } else {
                    aISearchEditAnchorModel = null;
                }
                String json2 = GsonUtil.toJson(new ISearchVideoEditorConfig.AISearchEditPublishModel(aISearchEditAnchorModel));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AI_SEARCH_");
                sb.append(System.currentTimeMillis());
                String strRelease = StringBuilderCache.release(sb);
                Map<String, String> mapMutableMapOf = map2;
                if (mapMutableMapOf == null) {
                    mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("key", "value"));
                }
                Map<String, String> mapMutableMapOf2 = map3;
                if (mapMutableMapOf2 == null) {
                    mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(new Pair("search_params", BuildConfig.VERSION_CODE));
                }
                String json3 = GsonUtil.toJson(new ISearchVideoEditorConfig.AISearchBizDataDraftModel(mapMutableMapOf, null, strRelease, mapMutableMapOf2));
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                iComposerServiceComposerService.callbackService().setCallback(strRelease, CreationDslKt.callback(new ALambdaS4S2500000_12(iComposerServiceComposerService, (IComposerService) strRelease, (String) new Ref.ObjectRef(), (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) searchVideoEditorImpl, (SearchVideoEditorImpl) activity, (Activity) str, (String) doubleBallTextDialog, (DoubleBallTextDialog) 0)));
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, new InfiniEditorComposerDraftModel("SearchVideoEditorTag", json), new PublishComposerDraftModel("SearchVideoPublishTag", json2), new BizDataComposerDraftModel("SearchVideoBizDataTag", json3), null, new FeatureConfigDraftModel("SearchVideoFeatureTag", null), null, null, null, null, null, null, null, null, null, 32720, null);
                System.currentTimeMillis();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2500000_12 aLambdaS4S2500000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.publishCallback(new ALambdaS7S2400000_12((IComposerService) aLambdaS4S2500000_12.l3, (IComposerService) aLambdaS4S2500000_12.s0, (String) aLambdaS4S2500000_12.l5, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS4S2500000_12.l6, (SearchVideoEditorImpl) aLambdaS4S2500000_12.l2, (Activity) aLambdaS4S2500000_12.s1, (String) 4));
        callback.editCallback(new ALambdaS896S0100000_12((DoubleBallTextDialog) aLambdaS4S2500000_12.l4, 757));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2500000_12(Activity activity, Activity activity2, String str, SearchVideoEditorImpl searchVideoEditorImpl, String str2, Map<String, Object> map, Map<String, String> map2, Map<String, String> map3) {
        super(1);
        this.$t = map3;
        this.l2 = activity;
        this.s0 = activity2;
        this.l6 = str;
        this.s1 = searchVideoEditorImpl;
        this.l4 = str2;
        this.l3 = map;
        this.l5 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2500000_12(IComposerService iComposerService, IComposerService iComposerService2, String str, Ref.ObjectRef<IComposerToolsService.ICreativeToast> objectRef, SearchVideoEditorImpl searchVideoEditorImpl, Activity activity, String str2, DoubleBallTextDialog doubleBallTextDialog) {
        super(1);
        this.$t = doubleBallTextDialog;
        this.l3 = iComposerService;
        this.s0 = iComposerService2;
        this.l5 = str;
        this.l6 = objectRef;
        this.l2 = searchVideoEditorImpl;
        this.s1 = activity;
        this.l4 = str2;
    }
}
