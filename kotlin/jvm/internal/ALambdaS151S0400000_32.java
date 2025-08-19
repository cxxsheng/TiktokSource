package kotlin.jvm.internal;

import X.C1295704vQ;
import X.C1582230rAQ;
import X.C1582920rBX;
import X.C1582970rBc;
import X.C1627370sLE;
import X.C1627470sLO;
import X.C1627600sLb;
import X.C1647940ssP;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.HorizontalScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.gift.platform.core.GiftServiceKt;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS151S0400000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        return ((GiftServiceKt) aLambdaS151S0400000_32.l3).initViewModelMap((C1647940ssP) aLambdaS151S0400000_32.l1, (LifecycleOwner) aLambdaS151S0400000_32.l2, (DataCenter) aLambdaS151S0400000_32.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        InteractivityContextInitHelper.LIZLLL((RoomContext) aLambdaS151S0400000_32.l3, (InteractivityContext) aLambdaS151S0400000_32.l2, (CompositeDisposable) aLambdaS151S0400000_32.l1, (DataCenter) aLambdaS151S0400000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        return RxViewAnimationExtensionKt.rangeFloatToCompletable(TuplesKt.to(((Pair) aLambdaS151S0400000_32.l3).getSecond(), ((Pair) aLambdaS151S0400000_32.l3).getFirst()), (Long) aLambdaS151S0400000_32.l1, (Interpolator) aLambdaS151S0400000_32.l2, false, (Function1) aLambdaS151S0400000_32.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        C1582970rBc c1582970rBc;
        View view;
        MentionSectionController mentionSectionController = ((C1582230rAQ) aLambdaS151S0400000_32.l0).LIZIZ;
        boolean z = false;
        if (mentionSectionController != null && mentionSectionController.l.LIZIZ) {
            ((LivePortraitInputDialogV3.AnonymousClass2) aLambdaS151S0400000_32.l2).LJJIJIIJI(true);
        } else {
            C1582920rBX c1582920rBX = (C1582920rBX) aLambdaS151S0400000_32.l1;
            if (c1582920rBX != null && (c1582970rBc = c1582920rBX.LIZIZ) != null && (view = c1582970rBc.a) != null && view.getVisibility() == 0) {
                z = true;
            }
            InputPanelSectionContainer inputPanelSectionContainer = ((LivePortraitInputDialogV3) aLambdaS151S0400000_32.l3).wordAssociateSectionContainer;
            if (inputPanelSectionContainer != null) {
                InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.WORD_ASSOCIATE, null, z, 2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        int[] iArr = {0, 0};
        HorizontalScrollView horizontalScrollView = ((PortraitShortTermIndicatorWidget) aLambdaS151S0400000_32.l3).l;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            horizontalScrollView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(horizontalScrollView, iArr);
        int iIntValue = (iArr[0] + ((Rect) aLambdaS151S0400000_32.l2).left) - ((Number) ((Function0) aLambdaS151S0400000_32.l0).invoke()).intValue();
        int i = iArr[1];
        return new C1627600sLb(new C1627470sLO((C1627370sLE) aLambdaS151S0400000_32.l1, new Rect(iIntValue, i, ((Rect) aLambdaS151S0400000_32.l2).width() + iIntValue, ((Rect) aLambdaS151S0400000_32.l2).height() + i)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS151S0400000_32 aLambdaS151S0400000_32) {
        FragmentManager supportFragmentManager;
        LikeEggImagePickerDialog.Companion companion = LikeEggImagePickerDialog.Companion;
        Context context = (Context) aLambdaS151S0400000_32.l2;
        Function1<? super String, Unit> function1 = (Function1) aLambdaS151S0400000_32.l1;
        Function0<Unit> function0 = (Function0) aLambdaS151S0400000_32.l0;
        DataCenter dataCenter = (DataCenter) aLambdaS151S0400000_32.l3;
        companion.getClass();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ == null || (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) == null) {
            ActivityUtil.LIZ.getClass();
            FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
            if (fragmentActivityLIZIZ2 != null) {
                supportFragmentManager = fragmentActivityLIZIZ2.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
        }
        if (supportFragmentManager == null) {
            ALogger.e("LikeEggImagePickerDialog", "fragmentManager is null");
        } else {
            LikeEggImagePickerDialog likeEggImagePickerDialog = new LikeEggImagePickerDialog();
            likeEggImagePickerDialog.mClickAction = function1;
            likeEggImagePickerDialog.cancelAction = function0;
            likeEggImagePickerDialog.dataCenter = dataCenter;
            likeEggImagePickerDialog.show(supportFragmentManager, "LikeEggImagePickerDialog");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S0400000_32(Context context, Context context2, Function1<? super String, Unit> function1, Function0<Unit> function0, DataCenter dataCenter) {
        super(0);
        this.$t = dataCenter;
        this.l2 = context;
        this.l1 = context2;
        this.l0 = function1;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0400000_32(C1582230rAQ c1582230rAQ, LivePortraitInputDialogV3.AnonymousClass2 anonymousClass2, C1582920rBX c1582920rBX, LivePortraitInputDialogV3 livePortraitInputDialogV3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1582230rAQ;
        this.l2 = anonymousClass2;
        this.l1 = c1582920rBX;
        this.l3 = livePortraitInputDialogV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S0400000_32(Pair pair, Pair<Float, Float> pair2, Long l, Interpolator interpolator, Function1<? super Float, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = pair;
        this.l1 = pair2;
        this.l2 = l;
        this.l0 = interpolator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0400000_32(RoomContext roomContext, InteractivityContext interactivityContext, CompositeDisposable compositeDisposable, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l3 = roomContext;
        this.l2 = interactivityContext;
        this.l1 = compositeDisposable;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S0400000_32(PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget, PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget2, Rect rect, Function0<Integer> function0, C1627370sLE c1627370sLE) {
        super(0);
        this.$t = c1627370sLE;
        this.l3 = portraitShortTermIndicatorWidget;
        this.l2 = portraitShortTermIndicatorWidget2;
        this.l0 = rect;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0400000_32(GiftServiceKt giftServiceKt, C1647940ssP c1647940ssP, LifecycleOwner lifecycleOwner, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l3 = giftServiceKt;
        this.l1 = c1647940ssP;
        this.l2 = lifecycleOwner;
        this.l0 = dataCenter;
    }
}
