package kotlin.jvm.internal;

import X.C1DRD;
import Y.ACListenerS543S0100000_16;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.imagetemplate.anchor.AnchorServiceIml;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS1S5400000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S5400000_48 aLambdaS1S5400000_48, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((List) aLambdaS1S5400000_48.l7).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !it.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            AnchorServiceIml anchorServiceIml = (AnchorServiceIml) aLambdaS1S5400000_48.l8;
            Activity activity = (Activity) aLambdaS1S5400000_48.l5;
            String str = aLambdaS1S5400000_48.s3;
            String str2 = aLambdaS1S5400000_48.s4;
            Aweme aweme = (Aweme) aLambdaS1S5400000_48.l6;
            String str3 = aLambdaS1S5400000_48.s0;
            String str4 = aLambdaS1S5400000_48.s2;
            anchorServiceIml.getClass();
            AnchorServiceIml.LIZJ(activity, str, str2, aweme, str3, str4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S5400000_48 aLambdaS1S5400000_48, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((List) aLambdaS1S5400000_48.l7).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !it.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            AnchorServiceIml anchorServiceIml = (AnchorServiceIml) aLambdaS1S5400000_48.l8;
            Activity activity = (Activity) aLambdaS1S5400000_48.l5;
            String str = aLambdaS1S5400000_48.s3;
            String str2 = aLambdaS1S5400000_48.s4;
            Aweme aweme = (Aweme) aLambdaS1S5400000_48.l6;
            String str3 = aLambdaS1S5400000_48.s0;
            String str4 = aLambdaS1S5400000_48.s2;
            anchorServiceIml.getClass();
            AnchorServiceIml.LIZJ(activity, str, str2, aweme, str3, str4);
        } else {
            AnchorServiceIml anchorServiceIml2 = (AnchorServiceIml) aLambdaS1S5400000_48.l8;
            Activity activity2 = (Activity) aLambdaS1S5400000_48.l5;
            anchorServiceIml2.getClass();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = activity2.getString(R.string.__res_0x7f1166ca);
            c1drd.LIZ(activity2.getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.1DSt
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            c1drd.LIZIZ(activity2.getString(R.string.__res_0x7f1166c9), new ACListenerS543S0100000_16(activity2, 14));
            c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.1DSs
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                }
            };
            CreativeStyleDialogFactory.LIZ(activity2, 1304, c1drd).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S5400000_48(List list, List<String> list2, AnchorServiceIml anchorServiceIml, Activity activity, String str, String str2, Aweme aweme, String str3, String str4, String str5) {
        super(1);
        this.$t = str5;
        this.l7 = list;
        this.l8 = list2;
        this.l5 = anchorServiceIml;
        this.s3 = activity;
        this.s4 = str;
        this.l6 = str2;
        this.s0 = aweme;
        this.s2 = str3;
        this.s1 = str4;
    }
}
