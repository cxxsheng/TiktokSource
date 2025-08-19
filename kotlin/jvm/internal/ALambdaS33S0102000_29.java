package kotlin.jvm.internal;

import X.C1370950lfe;
import X.C1371030lfm;
import X.C19339210eZ;
import X.C556160Lkp;
import X.C693630R2o;
import X.C701120RVj;
import X.C741000SvH;
import X.C744450T2a;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS33S0102000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        String uid;
        String secUid;
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IUserService iUserService = C556160Lkp.LIZ;
        User user = ((PrivacyUserPermissionDialogFragment) aLambdaS33S0102000_29.l0).user;
        String str = "";
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        User user2 = ((PrivacyUserPermissionDialogFragment) aLambdaS33S0102000_29.l0).user;
        if (user2 != null && (secUid = user2.getSecUid()) != null) {
            str = secUid;
        }
        return iUserService.LJIILIIL(new C19339210eZ(uid, str, aLambdaS33S0102000_29.i1, aLambdaS33S0102000_29.i2, "PrivacyUserPermissionDialogFragment"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS33S0102000_29.l0), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i1)), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i2)), new C693630R2o(Boolean.TRUE), null, null, 3727);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS33S0102000_29.l0), new C693630R2o(C741000SvH.LIZLLL[aLambdaS33S0102000_29.i1]), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i2)), null, null, null, 3983);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS33S0102000_29.l0), new C693630R2o(C744450T2a.LIZIZ[aLambdaS33S0102000_29.i1]), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i2)), new C693630R2o(Boolean.TRUE), 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS33S0102000_29.l0), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i1)), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i2)), new C693630R2o(Boolean.TRUE), 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, null, new C693630R2o((TextStickerEditText.FillMode) aLambdaS33S0102000_29.l0), new C693630R2o(C744450T2a.LIZIZ[aLambdaS33S0102000_29.i1]), new C693630R2o(Integer.valueOf(aLambdaS33S0102000_29.i2)), null, 287);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0102000_29 aLambdaS33S0102000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_Id", ((C701120RVj) aLambdaS33S0102000_29.l0).LIZ.getEffectId());
        creativeMobEvent.appendParam("downloading_cnt", aLambdaS33S0102000_29.i2);
        creativeMobEvent.appendParam("core_pool_size", aLambdaS33S0102000_29.i1);
        creativeMobEvent.appendParam("concurrent_task_cnt", Runtime.getRuntime().availableProcessors());
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((C701120RVj) aLambdaS33S0102000_29.l0).LIZIZ));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0102000_29(PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragment, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = privacyUserPermissionDialogFragment;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0102000_29(C701120RVj c701120RVj, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = c701120RVj;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0102000_29(TextStickerEditText.FillMode fillMode, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = fillMode;
        this.i1 = i;
        this.i2 = i2;
    }
}
