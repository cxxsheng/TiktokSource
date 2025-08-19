package kotlin.jvm.internal;

import X.C0MC6;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS18S1400000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1400000_13 aLambdaS18S1400000_13, Object obj) {
        DmtToast.makeNeutralToast((Context) aLambdaS18S1400000_13.l1, R.string.__res_0x7f117d7e).show();
        Function0 function0 = (Function0) aLambdaS18S1400000_13.l4;
        if (function0 != null) {
            function0.invoke();
        }
        C0MC6.LIZJ((Context) aLambdaS18S1400000_13.l1, (FavoritesFolderInfo) aLambdaS18S1400000_13.l2, (TextView) aLambdaS18S1400000_13.l3, aLambdaS18S1400000_13.s0, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS18S1400000_13 r16, java.lang.Object r17) {
        /*
            r3 = r17
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState r3 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = r16
            java.lang.Object r1 = r0.l4
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel r1 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel) r1
            java.util.Set<java.lang.String> r2 = r1.a
            java.lang.Object r1 = r0.l1
            com.ss.android.ugc.aweme.feed.model.MixStruct r1 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r1
            java.lang.String r1 = r1.mixId
            boolean r1 = kotlin.collections.CollectionsKt.contains(r2, r1)
            if (r1 != 0) goto L91
            java.lang.Object r5 = r0.l1
            com.ss.android.ugc.aweme.feed.model.MixStruct r5 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r5
            int r2 = r5.mixType
            r6 = 0
            if (r2 == 0) goto La3
            r1 = 2
            if (r2 == r1) goto L99
            r1 = 12
            if (r2 != r1) goto L7e
            java.lang.Object r1 = r0.l4
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel r1 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel) r1
            r1.getClass()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r4 = r1.getCurUserId()
            java.lang.String r7 = "livesdk_livevip_compilation_entrance_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.profile.model.User r1 = r5.author
            if (r1 == 0) goto L97
            java.lang.String r2 = r1.getUid()
        L4a:
            java.lang.String r1 = "author_id"
            r3.appendParam(r1, r2)
            java.lang.String r2 = "entrance_type"
            java.lang.String r1 = "profile"
            r3.appendParam(r2, r1)
            if (r4 == 0) goto L94
            com.ss.android.ugc.aweme.profile.model.User r1 = r5.author
            if (r1 == 0) goto L60
            java.lang.String r6 = r1.getUid()
        L60:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r1 == 0) goto L94
            java.lang.String r2 = "1"
        L68:
            java.lang.String r1 = "is_author"
            r3.appendParam(r1, r2)
            java.util.Map r8 = r3.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel"
            java.lang.String r10 = "com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel"
            java.lang.String r11 = "showVipCompilationEntranceEvent"
            java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        L7e:
            java.lang.Object r1 = r0.l4
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel r1 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel) r1
            java.util.Set<java.lang.String> r1 = r1.a
            java.lang.Object r0 = r0.l1
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r0
            java.lang.String r0 = r0.mixId
            if (r0 != 0) goto L8e
            java.lang.String r0 = ""
        L8e:
            r1.add(r0)
        L91:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L94:
            java.lang.String r2 = "0"
            goto L68
        L97:
            r2 = r6
            goto L4a
        L99:
            java.lang.Object r2 = r0.l4
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel r2 = (com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel) r2
            java.lang.String r1 = "show"
            r2.Yk1(r5, r1)
            goto L7e
        La3:
            java.lang.String r4 = r3.getEnterFrom()
            java.lang.Object r1 = r0.l1
            com.ss.android.ugc.aweme.feed.model.MixStruct r1 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r1
            java.lang.String r5 = r1.mixId
            com.ss.android.ugc.aweme.profile.model.User r1 = r1.author
            if (r1 == 0) goto Lb5
            java.lang.String r6 = r1.getUid()
        Lb5:
            r7 = 0
            java.lang.String r8 = "direct_click"
            java.lang.Object r10 = r0.l1
            com.ss.android.ugc.aweme.feed.model.MixStruct r10 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r10
            java.lang.Object r11 = r0.l2
            java.lang.Integer r11 = (java.lang.Integer) r11
            java.lang.String r12 = r0.s0
            java.lang.Object r13 = r0.l3
            java.lang.Long r13 = (java.lang.Long) r13
            r17 = 7208(0x1c28, float:1.01E-41)
            r9 = r7
            r14 = r7
            r15 = r7
            r16 = r7
            com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt.LJ(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS18S1400000_13.invoke$1(kotlin.jvm.internal.ALambdaS18S1400000_13, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1400000_13(MediaMixListViewModel mediaMixListViewModel, MixStruct mixStruct, Integer num, String str, Long l, int i) {
        super(1);
        this.$t = i;
        this.l4 = mediaMixListViewModel;
        this.l1 = mixStruct;
        this.l2 = num;
        this.s0 = str;
        this.l3 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S1400000_13(Context context, Context context2, Function0<Unit> function0, FavoritesFolderInfo favoritesFolderInfo, TextView textView, String str) {
        super(1);
        this.$t = str;
        this.l1 = context;
        this.l4 = context2;
        this.l2 = function0;
        this.l3 = favoritesFolderInfo;
        this.s0 = textView;
    }
}
