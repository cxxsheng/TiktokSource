package kotlin.jvm.internal;

import X.C0KK2;
import X.C2184291ATw;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl;
import com.ss.android.ugc.aweme.search.ui.DoubleBallTextDialog;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S3400000_12;
import kotlin.jvm.internal.ALambdaS4S2500000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS1S3600000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3600000_12 aLambdaS1S3600000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS1S3600000_12.l3;
        final String str = aLambdaS1S3600000_12.s1;
        final SearchVideoEditorImpl searchVideoEditorImpl = (SearchVideoEditorImpl) aLambdaS1S3600000_12.l8;
        final Map map = (Map) aLambdaS1S3600000_12.l5;
        final Map map2 = (Map) aLambdaS1S3600000_12.l7;
        final C0KK2 c0kk2 = (C0KK2) aLambdaS1S3600000_12.l4;
        final String str2 = aLambdaS1S3600000_12.s2;
        final String str3 = aLambdaS1S3600000_12.s0;
        final Map map3 = (Map) aLambdaS1S3600000_12.l6;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl$enterVideoEditPageV2$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                SearchVideoEditorImpl searchVideoEditorImpl2 = searchVideoEditorImpl;
                Activity activity2 = activity;
                searchVideoEditorImpl2.getClass();
                DoubleBallTextDialog doubleBallTextDialog = new DoubleBallTextDialog(activity2);
                doubleBallTextDialog.setText("加载中");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallTextDialog);
                System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AI_SEARCH_");
                sb.append(System.currentTimeMillis());
                String strRelease = StringBuilderCache.release(sb);
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                iComposerServiceComposerService.callbackService().setCallback(strRelease, CreationDslKt.callback(new ALambdaS4S2500000_12(iComposerServiceComposerService, (IComposerService) strRelease, (String) new Ref.ObjectRef(), (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) searchVideoEditorImpl, (SearchVideoEditorImpl) activity, (Activity) str, (String) doubleBallTextDialog, (DoubleBallTextDialog) 2)));
                Creation creation = CreationDslKt.creation(new ALambdaS1S3400000_12((Map) map, (Map<String, String>) strRelease, (String) map2, (Map<String, String>) c0kk2, (C0KK2) str2, str3, (String) map3, (Map<String, Object>) 1));
                Activity activity3 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity3, infiniEditor, creation.getPublish(), creation.getBizData(), null, creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 400, null);
                System.currentTimeMillis();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3600000_12 aLambdaS1S3600000_12, Object obj) {
        List listListOf;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ICloneXService iCloneXServiceCloneXService = execute.cloneXService();
        iCloneXServiceCloneXService.setLightInteractionMsgListener(new ALambdaS621S0200000_46((Ref.ObjectRef) aLambdaS1S3600000_12.l6, (Ref.ObjectRef<String>) aLambdaS1S3600000_12.l7, (Ref.LongRef) 2));
        iCloneXServiceCloneXService.setPrivateChatPageListener(new ALambdaS235S0300000_12((CloneXServiceBridgeImpl) aLambdaS1S3600000_12.l8, (Context) aLambdaS1S3600000_12.l3, (User) aLambdaS1S3600000_12.l5, 37));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C2184291ATw.LIZIZ((User) aLambdaS1S3600000_12.l5));
        String uid = ((User) aLambdaS1S3600000_12.l4).getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        String uid2 = ((User) aLambdaS1S3600000_12.l5).getUid();
        if (uid2 != null) {
            str = uid2;
        }
        if (Intrinsics.areEqual(uid, str)) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new UserStruct((User) aLambdaS1S3600000_12.l4));
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new UserStruct[]{new UserStruct((User) aLambdaS1S3600000_12.l4), new UserStruct((User) aLambdaS1S3600000_12.l5)});
        }
        iCloneXServiceCloneXService.start((Context) aLambdaS1S3600000_12.l3, ProfileNaviParam.Companion.build(new ALambdaS1S3400000_12(aLambdaS1S3600000_12.s0, aLambdaS1S3600000_12.s1, aLambdaS1S3600000_12.s2, (String) listListOf, (List<UserStruct>) aLambdaS1S3600000_12.l3, (Context) aLambdaS1S3600000_12.l5, (User) arrayList, (ArrayList<LightInteractModel>) 0)), AFLambdaS365S0000000_12.get$arr$(462));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3600000_12(User user, User user2, User user3, Context context, Ref.ObjectRef<String> objectRef, Ref.LongRef longRef, CloneXServiceBridgeImpl cloneXServiceBridgeImpl, String str, String str2, String str3) {
        super(1);
        this.$t = str3;
        this.l5 = user;
        this.l4 = user2;
        this.l3 = user3;
        this.l6 = context;
        this.l7 = objectRef;
        this.l8 = longRef;
        this.s0 = cloneXServiceBridgeImpl;
        this.s1 = str;
        this.s2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3600000_12(Activity activity, Activity activity2, String str, SearchVideoEditorImpl searchVideoEditorImpl, Map<String, String> map, Map<String, String> map2, C0KK2 c0kk2, String str2, String str3, Map<String, Object> map3) {
        super(1);
        this.$t = map3;
        this.l3 = activity;
        this.s1 = activity2;
        this.l8 = str;
        this.l5 = searchVideoEditorImpl;
        this.l7 = map;
        this.l4 = map2;
        this.s2 = c0kk2;
        this.s0 = str2;
        this.l6 = str3;
    }
}
