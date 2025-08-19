package kotlin.jvm.internal;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.tools.imagetemplate.anchor.AnchorServiceIml;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS0S5300000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5300000_48 aLambdaS0S5300000_48, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnchorServiceIml anchorServiceIml = (AnchorServiceIml) aLambdaS0S5300000_48.l7;
        Activity activity = (Activity) aLambdaS0S5300000_48.l5;
        String str = aLambdaS0S5300000_48.s3;
        String str2 = aLambdaS0S5300000_48.s4;
        Aweme aweme = (Aweme) aLambdaS0S5300000_48.l6;
        String str3 = aLambdaS0S5300000_48.s0;
        String str4 = aLambdaS0S5300000_48.s2;
        anchorServiceIml.getClass();
        AnchorServiceIml.LIZJ(activity, str, str2, aweme, str3, str4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5300000_48 aLambdaS0S5300000_48, Object obj) {
        List notGrantedPermission = (List) obj;
        Intrinsics.checkNotNullParameter(notGrantedPermission, "notGrantedPermission");
        Activity activity = (Activity) aLambdaS0S5300000_48.l5;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CreativePermissionManager.LJJII((FragmentActivity) activity, (String[]) notGrantedPermission.toArray(new String[0]), 2, new ALambdaS0S5300000_48((AnchorServiceIml) aLambdaS0S5300000_48.l7, (Activity) aLambdaS0S5300000_48.l5, aLambdaS0S5300000_48.s3, aLambdaS0S5300000_48.s4, (Aweme) aLambdaS0S5300000_48.l6, aLambdaS0S5300000_48.s0, aLambdaS0S5300000_48.s2, aLambdaS0S5300000_48.s1, 0), new ALambdaS1S5400000_48(notGrantedPermission, (AnchorServiceIml) aLambdaS0S5300000_48.l7, (Activity) aLambdaS0S5300000_48.l5, aLambdaS0S5300000_48.s3, aLambdaS0S5300000_48.s4, (Aweme) aLambdaS0S5300000_48.l6, aLambdaS0S5300000_48.s0, aLambdaS0S5300000_48.s2, aLambdaS0S5300000_48.s1, 0), new ALambdaS1S5400000_48(notGrantedPermission, (AnchorServiceIml) aLambdaS0S5300000_48.l7, (Activity) aLambdaS0S5300000_48.l5, aLambdaS0S5300000_48.s3, aLambdaS0S5300000_48.s4, (Aweme) aLambdaS0S5300000_48.l6, aLambdaS0S5300000_48.s0, aLambdaS0S5300000_48.s2, aLambdaS0S5300000_48.s1, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5300000_48(AnchorServiceIml anchorServiceIml, Activity activity, String str, String str2, Aweme aweme, String str3, String str4, String str5, int i) {
        super(1);
        this.$t = i;
        this.l7 = anchorServiceIml;
        this.l5 = activity;
        this.s3 = str;
        this.s4 = str2;
        this.l6 = aweme;
        this.s0 = str3;
        this.s2 = str4;
        this.s1 = str5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5300000_48(Activity activity, AnchorServiceIml anchorServiceIml, String str, String str2, Aweme aweme, String str3, String str4, String str5, int i) {
        super(1);
        this.$t = i;
        this.l5 = activity;
        this.l7 = anchorServiceIml;
        this.s3 = str;
        this.s4 = str2;
        this.l6 = aweme;
        this.s0 = str3;
        this.s2 = str4;
        this.s1 = str5;
    }
}
