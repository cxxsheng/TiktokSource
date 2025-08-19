package kotlin.jvm.internal;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS0S4200000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4200000_12 aLambdaS0S4200000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (execute.publishService().checkIsAlreadyPublished((Context) aLambdaS0S4200000_12.l5)) {
            final Context context = (Context) aLambdaS0S4200000_12.l5;
            final String str = aLambdaS0S4200000_12.s0;
            final String str2 = aLambdaS0S4200000_12.s3;
            final JSONObject jSONObject = (JSONObject) aLambdaS0S4200000_12.l4;
            final String str3 = aLambdaS0S4200000_12.s2;
            final String str4 = aLambdaS0S4200000_12.s1;
            execute.asyncService(context, "direct_shoot", new IExternalService.ServiceLoadCallback() { // from class: X.0krJ
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("shoot_way", str2);
                    eventMapBuilderNewBuilder.appendParam("creation_id", string);
                    eventMapBuilderNewBuilder.appendParam("has_output", str3);
                    eventMapBuilderNewBuilder.appendParam("group_id", CurPlayVideoRecord.INSTANCE.getVideoId());
                    eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZJ());
                    eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                    if (!TextUtils.isEmpty(str4)) {
                        eventMapBuilderNewBuilder.appendParam("lite_guide_content", str4);
                    }
                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 292));
                    RecordConfig.Builder builder = new RecordConfig.Builder();
                    builder.creationId(string);
                    builder.prepareFilter(true);
                    builder.enterFrom(str);
                    builder.shootWay(str2);
                    builder.shootEnterFrom(str);
                    builder.fromMain(false);
                    builder.startRecordTime(System.currentTimeMillis());
                    builder.musicType(1);
                    builder.translationType(3);
                    builder.activityMobContent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    service.uiService().recordService().startRecord(context, builder.build());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4200000_12 aLambdaS0S4200000_12, Object obj) {
        List<UserStruct> listListOf;
        ProfileNaviParam build = (ProfileNaviParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setDestination(5);
        build.setEnterMethod(aLambdaS0S4200000_12.s2);
        build.setEnterFrom(aLambdaS0S4200000_12.s1);
        build.setEnterScene(aLambdaS0S4200000_12.s3);
        if (((User) aLambdaS0S4200000_12.l5) == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new UserStruct((User) aLambdaS0S4200000_12.l4));
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new UserStruct[]{new UserStruct((User) aLambdaS0S4200000_12.l4), new UserStruct((User) aLambdaS0S4200000_12.l5)});
        }
        build.setUsers(listListOf);
        build.setActionPoseApplyKey(aLambdaS0S4200000_12.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4200000_12(Context context, String str, String str2, JSONObject jSONObject, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l5 = context;
        this.s0 = str;
        this.s3 = str2;
        this.l4 = jSONObject;
        this.s2 = str3;
        this.s1 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4200000_12(String str, String str2, String str3, User user, User user2, String str4, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s1 = str2;
        this.s3 = str3;
        this.l5 = user;
        this.l4 = user2;
        this.s0 = str4;
    }
}
