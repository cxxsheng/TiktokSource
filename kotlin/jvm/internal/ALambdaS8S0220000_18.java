package kotlin.jvm.internal;

import X.C753240TZv;
import X.C759080TjL;
import X.C759220TjZ;
import X.C772170UAq;
import X.C772180UAr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS8S0220000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0220000_18 aLambdaS8S0220000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", C753240TZv.LIZ((BaseShortVideoContext) aLambdaS8S0220000_18.l1));
        creativeMobEvent.appendParam("type", ((PublicationExamineConfig) aLambdaS8S0220000_18.l0).getItemType());
        if (aLambdaS8S0220000_18.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        creativeMobEvent.appendParam("popup_type", str);
        if (aLambdaS8S0220000_18.z3) {
            str2 = "publish";
        } else {
            str2 = "publish_not";
        }
        creativeMobEvent.appendParam("button_type", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0220000_18 aLambdaS8S0220000_18, Object obj) {
        boolean z;
        Boolean bool;
        C759220TjZ setState = (C759220TjZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (!aLambdaS8S0220000_18.z3 && !aLambdaS8S0220000_18.z2 && ((bool = (Boolean) aLambdaS8S0220000_18.l0) == null || bool.booleanValue() || ((TitleEditorExtraComponent) aLambdaS8S0220000_18.l1).s0())) {
            z = true;
        } else {
            z = false;
        }
        return C759220TjZ.LIZ(setState, z, false, false, 30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0220000_18 aLambdaS8S0220000_18, Object obj) {
        C772170UAq setState = (C772170UAq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C772170UAq.LIZ(setState, false, new C772180UAr(aLambdaS8S0220000_18.z3, (String) ((Ref.ObjectRef) aLambdaS8S0220000_18.l1).element, (String) ((Ref.ObjectRef) aLambdaS8S0220000_18.l0).element, aLambdaS8S0220000_18.z2), null, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0220000_18 aLambdaS8S0220000_18, Object obj) {
        boolean zBooleanValue;
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean boolValueOf = Boolean.valueOf(((TitleEditorComponent) aLambdaS8S0220000_18.l1).N0().gH0());
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            boolean z = aLambdaS8S0220000_18.z3;
            boolean z2 = aLambdaS8S0220000_18.z2;
            Boolean bool = (Boolean) aLambdaS8S0220000_18.l0;
            TitleEditorComponent titleEditorComponent = (TitleEditorComponent) aLambdaS8S0220000_18.l1;
            if (!z && !z2 && (bool == null || bool.booleanValue() || titleEditorComponent.t0())) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
        }
        return C759080TjL.LIZ(setState, 0, null, false, false, false, zBooleanValue, false, null, null, null, null, null, 0, false, false, false, -262145, 255);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0220000_18(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig publicationExamineConfig, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseShortVideoContext;
        this.l0 = publicationExamineConfig;
        this.z2 = z;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0220000_18(TitleEditorComponent titleEditorComponent, boolean z, boolean z2, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = titleEditorComponent;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0220000_18(boolean z, boolean z2, Boolean bool, TitleEditorExtraComponent titleEditorExtraComponent, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = bool;
        this.l1 = titleEditorExtraComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0220000_18(boolean z, boolean z2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, boolean z3) {
        super(1);
        this.$t = z3 ? 1 : 0;
        this.z3 = z;
        this.l1 = z2;
        this.l0 = objectRef;
        this.z2 = objectRef2;
    }
}
