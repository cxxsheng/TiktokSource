package kotlin.jvm.internal;

import X.C10JY;
import X.C1675200taN;
import X.C19315810an;
import X.C19326910ca;
import X.C19345910fe;
import X.C19357210hT;
import X.C19362310iI;
import X.C19363210iR;
import X.C19366110iu;
import X.C19418810rP;
import X.C19420210rd;
import X.InterfaceC19357410hV;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserItemView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.RecCardFriendButtonView;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecUserPostAwemeConfig;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserMateCardView;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes33.dex */
public class ALambdaS1023S0100000_38 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(RecCardFriendButtonView recCardFriendButtonView, int i) {
        super(3);
        this.$t = i;
        this.l0 = recCardFriendButtonView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(SyncContactFriendNamesDialogFragment syncContactFriendNamesDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = syncContactFriendNamesDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(RecUserPostAwemeConfig recUserPostAwemeConfig, int i) {
        super(3);
        this.$t = i;
        this.l0 = recUserPostAwemeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(MateSingleUserCardView mateSingleUserCardView, int i) {
        super(3);
        this.$t = i;
        this.l0 = mateSingleUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(RecUserMateCardView recUserMateCardView, int i) {
        super(3);
        this.$t = i;
        this.l0 = recUserMateCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1023S0100000_38(Function0 function0, Function0<Unit> function02) {
        super(3);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(C19420210rd c19420210rd, int i) {
        super(3);
        this.$t = i;
        this.l0 = c19420210rd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = rawFamiliarFriendsViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(C19418810rP c19418810rP, int i) {
        super(3);
        this.$t = i;
        this.l0 = c19418810rP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1023S0100000_38(MateMultiUserItemView mateMultiUserItemView, int i) {
        super(3);
        this.$t = i;
        this.l0 = mateMultiUserItemView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        User user = (User) obj;
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(user, "user");
        C19363210iR.LIZIZ.LIZIZ(user, ((RecUserPostAwemeConfig) aLambdaS1023S0100000_38.l0).LIZ, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        C19362310iI.LIZIZ.LJJIFFI().LIZLLL(((MateMultiUserItemView) aLambdaS1023S0100000_38.l0).getMateMobParams(), AFLambdaS327S0000000_29.get$arr$(381));
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        InterfaceC19357410hV interfaceC19357410hVLJJIFFI = C19362310iI.LIZIZ.LJJIFFI();
        RecUserMateCardView recUserMateCardView = (RecUserMateCardView) aLambdaS1023S0100000_38.l0;
        interfaceC19357410hVLJJIFFI.LIZLLL(recUserMateCardView.LJ(recUserMateCardView.j), AFLambdaS327S0000000_29.get$arr$(381));
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        if (C19315810an.LJFF(((MateSingleUserCardView) aLambdaS1023S0100000_38.l0).getUser())) {
            C19363210iR.LIZIZ.LJIIJJI(((MateSingleUserCardView) aLambdaS1023S0100000_38.l0).getUser(), ((MateSingleUserCardView) aLambdaS1023S0100000_38.l0).getMobParams(), ((MateSingleUserCardView) aLambdaS1023S0100000_38.l0).getOrder());
        }
        C19362310iI.LIZIZ.LJJIFFI().LIZLLL(((MateSingleUserCardView) aLambdaS1023S0100000_38.l0).getMateMobParams(), AFLambdaS327S0000000_29.get$arr$(381));
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        if (C19315810an.LJFF(((RecCardFriendButtonView) aLambdaS1023S0100000_38.l0).getUser())) {
            C19363210iR.LIZIZ.LJIIJJI(((RecCardFriendButtonView) aLambdaS1023S0100000_38.l0).getUser(), ((RecCardFriendButtonView) aLambdaS1023S0100000_38.l0).getMobParams(), ((RecCardFriendButtonView) aLambdaS1023S0100000_38.l0).getOrder());
        }
        C19362310iI.LIZIZ.LJJIFFI().LIZLLL(((RecCardFriendButtonView) aLambdaS1023S0100000_38.l0).getMateMobParams(), AFLambdaS327S0000000_29.get$arr$(381));
        RecCardFriendButtonView recCardFriendButtonView = (RecCardFriendButtonView) aLambdaS1023S0100000_38.l0;
        recCardFriendButtonView.getClass();
        C1675200taN.LIZIZ(recCardFriendButtonView.getAweme(), recCardFriendButtonView.getMobParams().LIZ, "click_button", AlienCardClickEventType.COMMON_ENTER_CARD);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        User author;
        int iIntValue;
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        C19420210rd c19420210rd = (C19420210rd) aLambdaS1023S0100000_38.l0;
        c19420210rd.getClass();
        InterfaceC19357410hV interfaceC19357410hVLJJIFFI = C19362310iI.LIZIZ.LJJIFFI();
        Aweme awemeLJJIJLIJ = c19420210rd.LJJIJLIJ();
        String aid = null;
        if (awemeLJJIJLIJ != null) {
            author = awemeLJJIJLIJ.getAuthor();
        } else {
            author = null;
        }
        C19326910ca c19326910ca = new C19326910ca(author);
        String str = c19420210rd.h;
        if (str == null) {
            str = "";
        }
        c19326910ca.LIZJ = str;
        c19326910ca.LJ = "item";
        Map<String, Integer> mapLJIJJ = RelationService.INSTANCE.feedService().LJIJJ();
        Aweme awemeLJJIJLIJ2 = c19420210rd.LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            aid = awemeLJJIJLIJ2.getAid();
        }
        Integer num = mapLJIJJ.get(aid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c19326910ca.LJFF = iIntValue;
        c19326910ca.LJI = 0;
        c19326910ca.LJIIIZ = c19420210rd.LJJIJLIJ();
        interfaceC19357410hVLJJIFFI.LIZLLL(new C19357210hT(c19326910ca), AFLambdaS327S0000000_29.get$arr$(381));
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        User author;
        int iIntValue;
        Intrinsics.checkNotNullParameter((C19345910fe) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C19366110iu) obj3, "<unused var>");
        C19418810rP c19418810rP = (C19418810rP) aLambdaS1023S0100000_38.l0;
        c19418810rP.getClass();
        InterfaceC19357410hV interfaceC19357410hVLJJIFFI = C19362310iI.LIZIZ.LJJIFFI();
        Aweme aweme = c19418810rP.j;
        String aid = null;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        C19326910ca c19326910ca = new C19326910ca(author);
        String str = c19418810rP.h;
        if (str == null) {
            str = "";
        }
        c19326910ca.LIZJ = str;
        c19326910ca.LJ = "item";
        Map<String, Integer> mapLJIJJ = RelationService.INSTANCE.feedService().LJIJJ();
        Aweme aweme2 = c19418810rP.j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        Integer num = mapLJIJJ.get(aid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c19326910ca.LJFF = iIntValue;
        c19326910ca.LJI = 0;
        c19326910ca.LJIIIZ = c19418810rP.j;
        interfaceC19357410hVLJJIFFI.LIZLLL(new C19357210hT(c19326910ca), AFLambdaS327S0000000_29.get$arr$(381));
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1023S0100000_38 aLambdaS1023S0100000_38, Object obj, Object obj2, Object obj3) {
        Context context;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        List<String> list = (List) obj3;
        SyncContactFriendNamesDialogFragment syncContactFriendNamesDialogFragment = (SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0;
        syncContactFriendNamesDialogFragment.isSyncingContactNames = false;
        syncContactFriendNamesDialogFragment.dismissLoading();
        if (StringExtKt.isNotNullOrEmpty(str) && (context = ((SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0).getContext()) != null) {
            DuxToast.showText(context, str);
        }
        if (zBooleanValue) {
            if (list != null && !list.isEmpty()) {
                if (!list.isEmpty()) {
                    Function1<List<String>, Unit> removeExcludeUserIds = ((SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0).getRemoveExcludeUserIds();
                    if (removeExcludeUserIds != null) {
                        removeExcludeUserIds.invoke(list);
                    }
                    C10JY c10jy = ((SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0).selectHelper;
                    if (list == null) {
                        c10jy.getClass();
                    } else {
                        Iterator<String> it = c10jy.LIZIZ.iterator();
                        while (it.hasNext()) {
                            if (!list.contains(it.next())) {
                                it.remove();
                            }
                        }
                        c10jy.LIZ.postValue(null);
                    }
                }
            } else {
                ((SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0).dismissAllowingStateLoss();
                Function0<Unit> dismissCell = ((SyncContactFriendNamesDialogFragment) aLambdaS1023S0100000_38.l0).getDismissCell();
                if (dismissCell != null) {
                    dismissCell.invoke();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS1023S0100000_38 r14, java.lang.Object r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1023S0100000_38.invoke$9(kotlin.jvm.internal.ALambdaS1023S0100000_38, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0164 A[EDGE_INSN: B:153:0x0164->B:60:0x0164 BREAK  A[LOOP:0: B:19:0x00b7->B:51:0x0144], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS1023S0100000_38 r12, java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1023S0100000_38.invoke$6(kotlin.jvm.internal.ALambdaS1023S0100000_38, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
