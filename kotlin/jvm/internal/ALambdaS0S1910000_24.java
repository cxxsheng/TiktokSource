package kotlin.jvm.internal;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS0S1910000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;
    public boolean z10;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1910000_24 aLambdaS0S1910000_24) {
        boolean z;
        if (PrivacyPermissionService.LIZIZ.LJII((Aweme) aLambdaS0S1910000_24.l2) && aLambdaS0S1910000_24.z10) {
            z = true;
        } else {
            z = false;
        }
        ((TakeMessageServiceImpl) aLambdaS0S1910000_24.l9).LJFF((List) aLambdaS0S1910000_24.l4, aLambdaS0S1910000_24.s0, (Context) aLambdaS0S1910000_24.l5, (SharePackage) aLambdaS0S1910000_24.l7, (IImShareCallback) aLambdaS0S1910000_24.l6, (ActionsManager) aLambdaS0S1910000_24.l1, (ITipParams) aLambdaS0S1910000_24.l8, (Function1) aLambdaS0S1910000_24.l3, (Aweme) aLambdaS0S1910000_24.l2, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1910000_24 aLambdaS0S1910000_24) {
        boolean z;
        if (PrivacyPermissionService.LIZIZ.LJII((Aweme) aLambdaS0S1910000_24.l1) && aLambdaS0S1910000_24.z10) {
            z = true;
        } else {
            z = false;
        }
        ((TakeMessageServiceImpl) aLambdaS0S1910000_24.l9).LJ((LongPressPanelParams) aLambdaS0S1910000_24.l5, (LongPressPanelContext) aLambdaS0S1910000_24.l4, (List) aLambdaS0S1910000_24.l3, aLambdaS0S1910000_24.s0, (SharePackage) aLambdaS0S1910000_24.l7, (IImShareCallback) aLambdaS0S1910000_24.l6, (ITipParams) aLambdaS0S1910000_24.l8, (Function1) aLambdaS0S1910000_24.l2, (Aweme) aLambdaS0S1910000_24.l1, z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1910000_24(Aweme aweme, Aweme aweme2, boolean z, TakeMessageServiceImpl takeMessageServiceImpl, List<IMContact> list, String str, Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, ActionsManager actionsManager, ITipParams iTipParams, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = aweme;
        this.z10 = aweme2;
        this.l9 = z;
        this.l4 = takeMessageServiceImpl;
        this.s0 = list;
        this.l5 = str;
        this.l7 = context;
        this.l6 = sharePackage;
        this.l1 = iImShareCallback;
        this.l8 = actionsManager;
        this.l3 = iTipParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1910000_24(Aweme aweme, Aweme aweme2, boolean z, TakeMessageServiceImpl takeMessageServiceImpl, LongPressPanelParams longPressPanelParams, LongPressPanelContext longPressPanelContext, List<IMContact> list, String str, SharePackage sharePackage, IImShareCallback iImShareCallback, ITipParams iTipParams, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = aweme;
        this.z10 = aweme2;
        this.l9 = z;
        this.l5 = takeMessageServiceImpl;
        this.l4 = longPressPanelParams;
        this.l3 = longPressPanelContext;
        this.s0 = list;
        this.l7 = str;
        this.l6 = sharePackage;
        this.l8 = iImShareCallback;
        this.l2 = iTipParams;
    }
}
