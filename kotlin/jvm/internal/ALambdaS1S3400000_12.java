package kotlin.jvm.internal;

import X.C0KK2;
import X.C2184291ATw;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS1S3400000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3400000_12 aLambdaS1S3400000_12, Object obj) {
        ProfileNaviParam build = (ProfileNaviParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setDestination(4);
        build.setEnterFrom(aLambdaS1S3400000_12.s0);
        build.setEnterMethod(aLambdaS1S3400000_12.s1);
        build.setEnterScene(aLambdaS1S3400000_12.s2);
        build.setUsers((List) aLambdaS1S3400000_12.l6);
        build.setDailyHint(((Context) aLambdaS1S3400000_12.l3).getString(R.string.__res_0x7f112cff, MomentStoryDisplayName.INSTANCE.getName()));
        User user = (User) aLambdaS1S3400000_12.l4;
        Intrinsics.checkNotNullParameter(user, "user");
        build.setUserName(UserNameUtils.LIZIZ(user, ""));
        build.setUserState(C2184291ATw.LIZLLL((User) aLambdaS1S3400000_12.l4));
        build.setInteractList((ArrayList) aLambdaS1S3400000_12.l5);
        build.setNightMode(TiktokSkinHelper.isNightMode());
        build.setFontEndSchema(CloneXVirtualAvatarSettings.LIZ().getCloneXSummerActivityPageSchema());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3400000_12 aLambdaS1S3400000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS44S1300000_12((Map) aLambdaS1S3400000_12.l4, (Map<String, String>) aLambdaS1S3400000_12.s0, (String) aLambdaS1S3400000_12.l6, (Map<String, String>) aLambdaS1S3400000_12.l3, (C0KK2) 20)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS22S2000000_12(aLambdaS1S3400000_12.s2, aLambdaS1S3400000_12.s1, 20)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((Map) aLambdaS1S3400000_12.l5, (Map<String, Object>) 759)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS896S0100000_12((C0KK2) aLambdaS1S3400000_12.l3, 761)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(668)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3400000_12(Map map, Map<String, String> map2, String str, Map<String, String> map3, C0KK2 c0kk2, String str2, String str3, Map<String, Object> map4) {
        super(1);
        this.$t = map4;
        this.l4 = map;
        this.s0 = map2;
        this.l6 = str;
        this.l3 = map3;
        this.s2 = c0kk2;
        this.s1 = str2;
        this.l5 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3400000_12(String str, String str2, String str3, String str4, List<UserStruct> list, Context context, User user, ArrayList<LightInteractModel> arrayList) {
        super(1);
        this.$t = arrayList;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l6 = str4;
        this.l3 = list;
        this.l4 = context;
        this.l5 = user;
    }
}
