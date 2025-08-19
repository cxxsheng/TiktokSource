package kotlin.jvm.internal;

import X.C1327540kXd;
import X.C1327550kXe;
import android.content.Context;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler;
import com.ss.android.ugc.aweme.profile.guide.flow.school.ProfileGuideFillFlowSchoolDialog;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS87S0210000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S0210000_28 aLambdaS87S0210000_28) {
        UgCommandDialogHandler ugCommandDialogHandler = (UgCommandDialogHandler) aLambdaS87S0210000_28.l1;
        boolean z = aLambdaS87S0210000_28.z2;
        Context context = (Context) aLambdaS87S0210000_28.l0;
        ugCommandDialogHandler.getClass();
        UgCommandDialogHandler.LIZIZ(context, z, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S0210000_28 aLambdaS87S0210000_28) {
        AVRouterIntentParse.LIZ.LJIIIIZZ(aLambdaS87S0210000_28.z2, (Context) aLambdaS87S0210000_28.l0, null, (Uri) aLambdaS87S0210000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S0210000_28 aLambdaS87S0210000_28) {
        List listEmptyList;
        RecyclerView recyclerView = ((ProfileGuideFillFlowSchoolDialog) aLambdaS87S0210000_28.l1).mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        boolean z = false;
        recyclerView.scrollToPosition(0);
        ((ProfileGuideFillFlowSchoolDialog) aLambdaS87S0210000_28.l1).log("onRefreshResult");
        C1327540kXd c1327540kXd = new C1327540kXd();
        List list = (List) aLambdaS87S0210000_28.l0;
        boolean z2 = aLambdaS87S0210000_28.z2;
        List<SchoolStruct.School> list2 = c1327540kXd.LIZ;
        if (list != null) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list2).addAll(listEmptyList);
        if (z2 && list != null && !list.isEmpty()) {
            z = true;
        }
        c1327540kXd.LIZJ = z;
        ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog = (ProfileGuideFillFlowSchoolDialog) aLambdaS87S0210000_28.l1;
        profileGuideFillFlowSchoolDialog.mNormalSchoolDataFlag = c1327540kXd;
        C1327550kXe c1327550kXe = profileGuideFillFlowSchoolDialog.mPoiSchoolDataFlag;
        if (c1327550kXe != null) {
            profileGuideFillFlowSchoolDialog.handleRefreshData(c1327550kXe, c1327540kXd);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS87S0210000_28 r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            java.lang.Object r0 = r10.l1
            com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent r0 = (com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent) r0
            com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment r0 = r0.LLIIII()
            if (r0 == 0) goto L10
            android.os.Bundle r9 = r0.getArguments()
            if (r9 != 0) goto L15
        L10:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
        L15:
            java.lang.Object r1 = r10.l0
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r10 = r10.z2
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Object r8 = r1.newInstance()
            java.lang.reflect.Field[] r7 = r1.getDeclaredFields()
            java.lang.String r0 = "getDeclaredFields(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r6 = r7.length
            r5 = 0
        L2f:
            if (r5 >= r6) goto L8d
            r3 = r7[r5]
            java.lang.Class<com.google.gson.annotations.SerializedName> r0 = com.google.gson.annotations.SerializedName.class
            java.lang.annotation.Annotation r0 = r3.getAnnotation(r0)     // Catch: java.lang.Throwable -> L77
            com.google.gson.annotations.SerializedName r0 = (com.google.gson.annotations.SerializedName) r0     // Catch: java.lang.Throwable -> L77
            r2 = 1
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.value()     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto L4c
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L77
            if (r0 <= 0) goto L4e
            r0 = 1
            goto L4f
        L4c:
            r1 = 0
            goto L51
        L4e:
            r0 = 0
        L4f:
            if (r0 == 0) goto L4c
        L51:
            if (r10 == 0) goto L71
            if (r1 == 0) goto L5d
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L5d
            r0 = 0
            goto L5e
        L5d:
            r0 = 1
        L5e:
            if (r0 != 0) goto L71
            java.lang.Object r1 = r9.get(r1)     // Catch: java.lang.Throwable -> L77
            boolean r0 = r3.isAccessible()     // Catch: java.lang.Throwable -> L77
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L77
            r3.set(r8, r1)     // Catch: java.lang.Throwable -> L77
            r3.setAccessible(r0)     // Catch: java.lang.Throwable -> L77
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L77
            goto L8a
        L77:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.ba.ut.mod3"
            java.lang.String r0 = "tmodv2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8a:
            int r5 = r5 + 1
            goto L2f
        L8d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS87S0210000_28.invoke$3(kotlin.jvm.internal.ALambdaS87S0210000_28):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0210000_28(ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog, ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog2, List<SchoolStruct.School> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = profileGuideFillFlowSchoolDialog;
        this.l0 = profileGuideFillFlowSchoolDialog2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0210000_28(UgCommandDialogHandler ugCommandDialogHandler, boolean z, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = ugCommandDialogHandler;
        this.z2 = z;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S0210000_28(TeenBaseFragmentComponent teenBaseFragmentComponent, TeenBaseFragmentComponent teenBaseFragmentComponent2, Class<Object> cls, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = teenBaseFragmentComponent;
        this.l0 = teenBaseFragmentComponent2;
        this.z2 = cls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0210000_28(Context context, Uri uri, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = uri;
        this.z2 = z;
    }
}
