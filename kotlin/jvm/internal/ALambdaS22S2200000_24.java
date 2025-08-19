package kotlin.jvm.internal;

import X.C1002310c54;
import X.C1090400eN9;
import X.C207613165w;
import X.C2253531D2e;
import X.C2253641D2p;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS22S2200000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S2200000_24 aLambdaS22S2200000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2253531D2e c2253531D2eLIZJ = C1090400eN9.LIZJ((Aweme) aLambdaS22S2200000_24.l2, "click", aLambdaS22S2200000_24.s0, aLambdaS22S2200000_24.s1, (Map) aLambdaS22S2200000_24.l3);
        if (zBooleanValue) {
            C2253641D2p.LIZIZ.LJJIJIIJIL(c2253531D2eLIZJ);
        } else {
            C2253641D2p.LIZIZ.LJIIJ(c2253531D2eLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S2200000_24 aLambdaS22S2200000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2253531D2e c2253531D2eLIZJ = C1090400eN9.LIZJ((Aweme) aLambdaS22S2200000_24.l2, "login_click", aLambdaS22S2200000_24.s0, aLambdaS22S2200000_24.s1, (Map) aLambdaS22S2200000_24.l3);
        if (!zBooleanValue) {
            C2253641D2p.LIZIZ.LJJJJIZL(c2253531D2eLIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S2200000_24 aLambdaS22S2200000_24, Object obj) {
        User userLIZIZ;
        Comment commentLJIIJ;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        VideoReplyPresenter videoReplyPresenter = (VideoReplyPresenter) aLambdaS22S2200000_24.l3;
        String str = aLambdaS22S2200000_24.s1;
        String str2 = aLambdaS22S2200000_24.s0;
        CommentVideoConfig commentVideoConfig = (CommentVideoConfig) aLambdaS22S2200000_24.l2;
        videoReplyPresenter.getClass();
        if (execute.commentService() != null) {
            execute.commentService().setCommentActivityClass(videoReplyPresenter.c.b.getClass());
        } else {
            Hive.INSTANCE.loadServiceByUser(ICommentService.class, "startCameraForCameraComment", new ALambdaS961S0100000_24(videoReplyPresenter, 15));
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            CommentRoot<?> commentRootLJIIJJI = videoReplyPresenter.c.LJIIJJI();
            if (videoReplyPresenter.c.LJIIJ() != null && ((commentLJIIJ = videoReplyPresenter.c.LJIIJ()) == null || commentLJIIJ.getAliasAweme() == null)) {
                commentRootLJIIJJI = null;
            }
            CommentRoot<?> commentRootLJIIJJI2 = videoReplyPresenter.c.LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                userLIZIZ = commentRootLJIIJJI2.LIZIZ();
            } else {
                userLIZIZ = null;
            }
            CameraComposer cameraComposerLIZJ = CommentInputManagerExtKt.LIZJ(currentActivity, userLIZIZ, commentRootLJIIJJI);
            BizDataCompat bizDataCompatLIZ = CommentInputManagerExtKt.LIZ(str, str2, commentVideoConfig);
            EditComposerCompat editComposerCompatLIZLLL = CommentInputManagerExtKt.LIZLLL(videoReplyPresenter.c.e, new ALambdaS908S0100000_24(videoReplyPresenter, 166));
            Callback callbackLIZIZ = CommentInputManagerExtKt.LIZIZ();
            IComposerService iComposerServiceComposerService = execute.composerService();
            if (iComposerServiceComposerService == null) {
                iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            }
            iComposerServiceComposerService.startCamera(currentActivity, cameraComposerLIZJ, editComposerCompatLIZLLL, null, bizDataCompatLIZ, null, null, null, callbackLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S2200000_24 aLambdaS22S2200000_24, Object obj) {
        String str;
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        Hive hive = Hive.INSTANCE;
        String simpleName = then.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        hive.loadServiceByUser(IExternalService.class, simpleName, new ALambdaS600S0200000_24((PoiFlippedRestaurantBottomWidget) aLambdaS22S2200000_24.l3, (RecordConfig.Builder) aLambdaS22S2200000_24.l2, 12));
        PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget = (PoiFlippedRestaurantBottomWidget) aLambdaS22S2200000_24.l3;
        String str2 = aLambdaS22S2200000_24.s1;
        PoiStruct poiStruct = poiFlippedRestaurantBottomWidget.d;
        if (poiStruct != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        String str4 = aLambdaS22S2200000_24.s0;
        if (str4 != null) {
            str3 = str4;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", "poi_favourite_restaurant_tab1");
        eventMapBuilderNewBuilder.appendParam("enter_from", poiFlippedRestaurantBottomWidget.getFeedParam().getEventType());
        eventMapBuilderNewBuilder.appendParam("creation_id", str2);
        eventMapBuilderNewBuilder.appendParam("tag_id", str3);
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("shoot", mapBuilder);
        Aweme aweme = poiFlippedRestaurantBottomWidget.c;
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", poiFlippedRestaurantBottomWidget.getFeedParam().getEventType());
        eventMapBuilderNewBuilder2.appendParam("tag_id", str3);
        C207613165w.LIZIZ(aweme, "click_shoot_restaurant", eventMapBuilderNewBuilder2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S2200000_24(VideoReplyPresenter videoReplyPresenter, String str, String str2, CommentVideoConfig commentVideoConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoReplyPresenter;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = commentVideoConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S2200000_24(PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget, String str, String str2, RecordConfig.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l3 = poiFlippedRestaurantBottomWidget;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S2200000_24(Aweme aweme, Aweme aweme2, String str, String str2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = aweme;
        this.s0 = aweme2;
        this.s1 = str;
        this.l3 = str2;
    }
}
