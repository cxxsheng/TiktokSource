package kotlin.jvm.internal;

import X.C10HR;
import X.C15YB;
import X.C1920280zxf;
import X.C19295510Uc;
import X.C19366110iu;
import X.C19367010j3;
import X.C19412910qS;
import X.C2055407uf;
import X.C20581015Yn;
import X.C21087417Xh;
import X.C21236917wy;
import X.C21629519e6;
import X.C284160AyB;
import X.C374900Eg9;
import X.InterfaceC1477360oRH;
import X.InterfaceC19367210j5;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.profit.scoreboard.ScoreboardExternalServiceFacade;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.relation.logic.CloseFriendsChangeWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.RecommendMateVideoPositiveButtonText;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.MateButtonStyle;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryFunctionManagePage;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryServiceManagePage;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel;
import com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionTabHelper;
import com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionTabHelper$changeItemPrivacyStatus$1$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes33.dex */
public class ALambdaS614S0200000_38 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(CloseFriendsChangeWidget closeFriendsChangeWidget, User user, int i) {
        super(2);
        this.$t = i;
        this.l1 = closeFriendsChangeWidget;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(CardEntryFunctionManagePage cardEntryFunctionManagePage, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = cardEntryFunctionManagePage;
        this.l0 = runnable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((CloseFriendsChangeWidget) aLambdaS614S0200000_38.l1).LIZJ((User) aLambdaS614S0200000_38.l0);
        dialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(Fragment fragment, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = fragment;
        this.l0 = aweme;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!((C15YB) ((C20581015Yn) aLambdaS614S0200000_38.l0)).LJIILL.isEmpty()) {
            return (List) ((Map) aLambdaS614S0200000_38.l1).put(key, ((C15YB) ((C20581015Yn) aLambdaS614S0200000_38.l0)).LJIILL);
        }
        return (List) ((Map) aLambdaS614S0200000_38.l1).put(key, CollectionsKt__CollectionsJVMKt.listOf(value));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CardEntryFunctionManagePage cardEntryFunctionManagePage = (CardEntryFunctionManagePage) aLambdaS614S0200000_38.l1;
        cardEntryFunctionManagePage.xV((Runnable) aLambdaS614S0200000_38.l0);
        String str = cardEntryFunctionManagePage.B;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = cardEntryFunctionManagePage.C;
        if (str3 != null) {
            str2 = str3;
        }
        C19412910qS.LJFF("my_function", "pop", str, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CardEntryServiceManagePage cardEntryServiceManagePage = (CardEntryServiceManagePage) aLambdaS614S0200000_38.l1;
        cardEntryServiceManagePage.xV((Runnable) aLambdaS614S0200000_38.l0);
        String str = cardEntryServiceManagePage.w;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = cardEntryServiceManagePage.x;
        if (str3 != null) {
            str2 = str3;
        }
        C19412910qS.LJFF("my_service", "pop", str, str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(MateButton mateButton, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = mateButton;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        C19366110iu state = (C19366110iu) obj;
        InterfaceC19367210j5 view = (InterfaceC19367210j5) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(view, "view");
        int i = C19367010j3.LIZ[state.LIZIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                ((MateButton) aLambdaS614S0200000_38.l1).setStyle(MateButtonStyle.STYLE_STRONG);
            }
        } else {
            ((MateButton) aLambdaS614S0200000_38.l1).setStyle(MateButtonStyle.STYLE_STRONG);
            ((MateButton) aLambdaS614S0200000_38.l1).setText((String) RecommendMateVideoPositiveButtonText.LIZ.getValue());
            ((MateButton) aLambdaS614S0200000_38.l1).setBackground(R.drawable.__res_0x7f082135);
            TextView textView = ((MateButton) aLambdaS614S0200000_38.l1).getTextView();
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS614S0200000_38.l0, R.color.__res_0x7f0602d9));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        int i;
        String secUid;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Fragment fragment = (Fragment) aLambdaS614S0200000_38.l1;
        Aweme aweme = (Aweme) aLambdaS614S0200000_38.l0;
        if (C19295510Uc.LIZIZ(fragment)) {
            if (aweme.getMentionItemStatus() == 0) {
                i = 1;
            } else {
                i = 2;
            }
            MentionDetailFeedViewModel mentionDetailFeedViewModel = (MentionDetailFeedViewModel) ViewModelProviders.of(fragment).get(MentionDetailFeedViewModel.class);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new MentionTabHelper$changeItemPrivacyStatus$1$1(mentionDetailFeedViewModel, aweme, null), 3, null);
            String strLJFF = C21629519e6.LJFF(aweme);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getAid(...)");
            User user = C10HR.LIZ;
            if (user == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            C374900Eg9 c374900Eg9 = new C374900Eg9(strLJFF, i, secUid);
            MentionTabHelper.LIZ = true;
            mentionDetailFeedViewModel.bl1(c374900Eg9);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(CardEntryServiceManagePage cardEntryServiceManagePage, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = cardEntryServiceManagePage;
        this.l0 = runnable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS614S0200000_38 aLambdaS614S0200000_38, Object obj, Object obj2) {
        C1920280zxf c1920280zxf = (C1920280zxf) obj;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            InterfaceC1477360oRH interfaceC1477360oRH = (InterfaceC1477360oRH) aLambdaS614S0200000_38.l0;
            int iLIZ = C21236917wy.LIZ(th);
            String strLIZ = C284160AyB.LIZ(th);
            if (strLIZ == null && (strLIZ = th.getMessage()) == null) {
                strLIZ = "";
            }
            interfaceC1477360oRH.onFailed(iLIZ, strLIZ);
        } else {
            ((ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl) aLambdaS614S0200000_38.l1).i = Long.valueOf(c1920280zxf.LIZJ);
            InterfaceC1477360oRH interfaceC1477360oRH2 = (InterfaceC1477360oRH) aLambdaS614S0200000_38.l0;
            Intrinsics.checkNotNull(c1920280zxf);
            List<Long> durationChoices = c1920280zxf.LIZ.getDurationChoices();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(durationChoices, 10));
            Iterator<T> it = durationChoices.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
            }
            int i = c1920280zxf.LIZIZ;
            int i2 = 1;
            if (i != 0 && i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = -1;
                }
            }
            List<CounterRule> rules = c1920280zxf.LIZ.getRules();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rules, 10));
            Iterator<T> it2 = rules.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C21087417Xh.LIZ((CounterRule) it2.next()));
            }
            interfaceC1477360oRH2.LIZ(new C2055407uf(arrayList, i2, 0L, arrayList2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS614S0200000_38(InterfaceC1477360oRH interfaceC1477360oRH, ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl scoreboardExternalServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1477360oRH;
        this.l1 = scoreboardExternalServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS614S0200000_38(C20581015Yn c20581015Yn, C20581015Yn c20581015Yn2, Map<String, List<String>> map) {
        super(2);
        this.$t = map;
        this.l0 = c20581015Yn;
        this.l1 = c20581015Yn2;
    }
}
