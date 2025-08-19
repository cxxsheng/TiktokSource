package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadFileAbility;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS34S0301000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0301000_12 aLambdaS34S0301000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.ecommerceIMService().uploadImage((List) aLambdaS34S0301000_12.l1, aLambdaS34S0301000_12.i3, (AuthConfig) aLambdaS34S0301000_12.l0, new ALambdaS896S0100000_12((HostUploadFileAbility) aLambdaS34S0301000_12.l2, 188), new ALambdaS896S0100000_12((HostUploadFileAbility) aLambdaS34S0301000_12.l2, 189), AFLambdaS365S0000000_12.get$arr$(221));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0301000_12 aLambdaS34S0301000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((String[]) aLambdaS34S0301000_12.l1, (String[]) aLambdaS34S0301000_12.l2, 231)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS116S0101000_12(aLambdaS34S0301000_12.i3, (DependHighlightInfo) aLambdaS34S0301000_12.l0, 14)));
        creation.setBizData(CreationDslKt.bizData(AFLambdaS365S0000000_12.get$arr$(554)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0301000_12(String[] strArr, String[] strArr2, int i, DependHighlightInfo dependHighlightInfo, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = strArr;
        this.l2 = strArr2;
        this.i3 = i;
        this.l0 = dependHighlightInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0301000_12(List list, List<String> list2, int i, AuthConfig authConfig, HostUploadFileAbility hostUploadFileAbility) {
        super(1);
        this.$t = hostUploadFileAbility;
        this.l1 = list;
        this.i3 = list2;
        this.l0 = i;
        this.l2 = authConfig;
    }
}
