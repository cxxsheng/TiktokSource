package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS1S0610000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) throws NumberFormatException {
        ((Ref.BooleanRef) aLambdaS1S0610000_12.l0).element = true;
        ((GroupMemberTagComponent) aLambdaS1S0610000_12.l5).LJIJ(true, ((Ref.BooleanRef) aLambdaS1S0610000_12.l3).element, aLambdaS1S0610000_12.z6, (List) aLambdaS1S0610000_12.l4, (String) ((Ref.ObjectRef) aLambdaS1S0610000_12.l2).element, (Function3) aLambdaS1S0610000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) throws NumberFormatException {
        ((Ref.BooleanRef) aLambdaS1S0610000_12.l3).element = true;
        ((GroupMemberTagComponent) aLambdaS1S0610000_12.l5).LJIJ(((Ref.BooleanRef) aLambdaS1S0610000_12.l0).element, true, aLambdaS1S0610000_12.z6, (List) aLambdaS1S0610000_12.l4, (String) ((Ref.ObjectRef) aLambdaS1S0610000_12.l2).element, (Function3) aLambdaS1S0610000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) {
        ((Ref.BooleanRef) aLambdaS1S0610000_12.l0).element = true;
        ((GroupMemberTagComponent2) aLambdaS1S0610000_12.l5).LJIJ(true, ((Ref.BooleanRef) aLambdaS1S0610000_12.l3).element, aLambdaS1S0610000_12.z6, (List) aLambdaS1S0610000_12.l4, (String) ((Ref.ObjectRef) aLambdaS1S0610000_12.l2).element, (Function3) aLambdaS1S0610000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) {
        ((Ref.BooleanRef) aLambdaS1S0610000_12.l3).element = true;
        ((GroupMemberTagComponent2) aLambdaS1S0610000_12.l5).LJIJ(((Ref.BooleanRef) aLambdaS1S0610000_12.l0).element, true, aLambdaS1S0610000_12.z6, (List) aLambdaS1S0610000_12.l4, (String) ((Ref.ObjectRef) aLambdaS1S0610000_12.l2).element, (Function3) aLambdaS1S0610000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) throws NumberFormatException {
        if (((List) obj) != null) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS1S0610000_12.l0;
            Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS1S0610000_12.l3;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S0610000_12.l2;
            GroupMemberTagComponent groupMemberTagComponent = (GroupMemberTagComponent) aLambdaS1S0610000_12.l5;
            boolean z = aLambdaS1S0610000_12.z6;
            List<? extends IMMember> list = (List) aLambdaS1S0610000_12.l4;
            Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3 = (Function3) aLambdaS1S0610000_12.l1;
            booleanRef.element = true;
            booleanRef2.element = true;
            objectRef.element = "net";
            groupMemberTagComponent.LJIJ(booleanRef.element, true, z, list, "net", function3);
        } else {
            Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) aLambdaS1S0610000_12.l0;
            Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) aLambdaS1S0610000_12.l3;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS1S0610000_12.l2;
            GroupMemberTagComponent groupMemberTagComponent2 = (GroupMemberTagComponent) aLambdaS1S0610000_12.l5;
            boolean z2 = aLambdaS1S0610000_12.z6;
            List<? extends IMMember> list2 = (List) aLambdaS1S0610000_12.l4;
            Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function32 = (Function3) aLambdaS1S0610000_12.l1;
            booleanRef3.element = true;
            booleanRef4.element = true;
            objectRef2.element = "db";
            groupMemberTagComponent2.LJIJ(booleanRef3.element, true, z2, list2, "db", function32);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0610000_12 aLambdaS1S0610000_12, Object obj) {
        if (((List) obj) != null) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS1S0610000_12.l0;
            Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS1S0610000_12.l3;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S0610000_12.l2;
            GroupMemberTagComponent2 groupMemberTagComponent2 = (GroupMemberTagComponent2) aLambdaS1S0610000_12.l5;
            boolean z = aLambdaS1S0610000_12.z6;
            List<? extends IMMember> list = (List) aLambdaS1S0610000_12.l4;
            Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3 = (Function3) aLambdaS1S0610000_12.l1;
            booleanRef.element = true;
            booleanRef2.element = true;
            objectRef.element = "net";
            groupMemberTagComponent2.LJIJ(booleanRef.element, true, z, list, "net", function3);
        } else {
            Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) aLambdaS1S0610000_12.l0;
            Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) aLambdaS1S0610000_12.l3;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS1S0610000_12.l2;
            GroupMemberTagComponent2 groupMemberTagComponent22 = (GroupMemberTagComponent2) aLambdaS1S0610000_12.l5;
            boolean z2 = aLambdaS1S0610000_12.z6;
            List<? extends IMMember> list2 = (List) aLambdaS1S0610000_12.l4;
            Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function32 = (Function3) aLambdaS1S0610000_12.l1;
            booleanRef3.element = true;
            booleanRef4.element = true;
            objectRef2.element = "db";
            groupMemberTagComponent22.LJIJ(booleanRef3.element, true, z2, list2, "db", function32);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0610000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.ObjectRef<String> objectRef, GroupMemberTagComponent2 groupMemberTagComponent2, boolean z, List<? extends IMMember> list, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = booleanRef3;
        this.l5 = objectRef;
        this.z6 = groupMemberTagComponent2;
        this.l4 = z;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0610000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.ObjectRef<String> objectRef, GroupMemberTagComponent groupMemberTagComponent, boolean z, List<? extends IMMember> list, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = booleanRef3;
        this.l5 = objectRef;
        this.z6 = groupMemberTagComponent;
        this.l4 = z;
        this.l1 = list;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0610000_12(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2 r5, kotlin.jvm.internal.Ref.BooleanRef r6, boolean r7, java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r8, kotlin.jvm.internal.Ref.ObjectRef<java.lang.String> r9, kotlin.jvm.functions.Function3<? super java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember>, ? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r10) {
        /*
            r2 = this;
            r2.$t = r10
            int r10 = 4 - r10
            if (r10 == 0) goto L1a
            r1 = r2
            r1.l3 = r3
            r1.l5 = r4
            r1.l0 = r5
            r1.z6 = r6
            r1.l4 = r7
            r1.l2 = r8
            r1.l1 = r9
            r0 = 1
        L16:
            r1.<init>(r0)
            return
        L1a:
            r1 = r2
            r1.l0 = r3
            r1.l5 = r4
            r1.l3 = r5
            r1.z6 = r6
            r1.l4 = r7
            r1.l2 = r8
            r1.l1 = r9
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0610000_12.<init>(kotlin.jvm.internal.Ref$BooleanRef, com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2, kotlin.jvm.internal.Ref$BooleanRef, boolean, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function3, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0610000_12(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent r5, kotlin.jvm.internal.Ref.BooleanRef r6, boolean r7, java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r8, kotlin.jvm.internal.Ref.ObjectRef<java.lang.String> r9, kotlin.jvm.functions.Function3<? super java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember>, ? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r10) {
        /*
            r2 = this;
            r2.$t = r10
            int r10 = 1 - r10
            if (r10 == 0) goto L1a
            r1 = r2
            r1.l3 = r3
            r1.l5 = r4
            r1.l0 = r5
            r1.z6 = r6
            r1.l4 = r7
            r1.l2 = r8
            r1.l1 = r9
            r0 = 1
        L16:
            r1.<init>(r0)
            return
        L1a:
            r1 = r2
            r1.l0 = r3
            r1.l5 = r4
            r1.l3 = r5
            r1.z6 = r6
            r1.l4 = r7
            r1.l2 = r8
            r1.l1 = r9
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0610000_12.<init>(kotlin.jvm.internal.Ref$BooleanRef, com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent, kotlin.jvm.internal.Ref$BooleanRef, boolean, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function3, int):void");
    }
}
