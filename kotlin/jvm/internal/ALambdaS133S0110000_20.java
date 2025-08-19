package kotlin.jvm.internal;

import X.C842180Wu5;
import X.C842200Wu7;
import X.InterfaceC833600WgF;
import X.InterpolatorC300840Bjz;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.android.format.live.rips.forground.videomask.FormatLiveVideoMaskUI;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.CloseNotePage;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ChangeVideoHeight;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenCategory;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenLessonPage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.VideoHeightType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS133S0110000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        return new NoteOperationState(null, new CloseNotePage(false, (OrientationType) aLambdaS133S0110000_20.l0, aLambdaS133S0110000_20.z1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        C842200Wu7 c842200Wu7 = (C842200Wu7) aLambdaS133S0110000_20.l0;
        View view = c842200Wu7.o;
        if (view != null) {
            int i = 0;
            if (!aLambdaS133S0110000_20.z1 || C842180Wu5.LJIILIIL(c842200Wu7)) {
                i = 8;
            }
            view.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        int i;
        View view = ((C842200Wu7) aLambdaS133S0110000_20.l0).o;
        if (view != null) {
            if (aLambdaS133S0110000_20.z1) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        return new LessonOperationState(null, null, null, null, new ChangeVideoHeight((VideoHeightType) aLambdaS133S0110000_20.l0, aLambdaS133S0110000_20.z1), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        return new LessonOperationState(null, new OpenCategory(false, aLambdaS133S0110000_20.z1, (OrientationType) aLambdaS133S0110000_20.l0, System.currentTimeMillis()), null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        return new LessonOperationState(null, null, new OpenLessonPage(false, (OrientationType) aLambdaS133S0110000_20.l0, aLambdaS133S0110000_20.z1), null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        for (Map.Entry<InterfaceC833600WgF, String> entry : PrivacyDialogManager.LIZJ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), String.valueOf(System.identityHashCode((PrivacyPolicyDialogNew) aLambdaS133S0110000_20.l0))) || entry.getValue() == null) {
                entry.getKey().LIZLLL(aLambdaS133S0110000_20.z1, ((PrivacyPolicyDialogNew) aLambdaS133S0110000_20.l0).getMContext());
            }
        }
        ALog.i("PrivacyDialogNewManager", "onOnWindowFocusChanged");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S0110000_20 aLambdaS133S0110000_20) {
        Float fValueOf = null;
        if (aLambdaS133S0110000_20.z1) {
            View view = ((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask;
            if (view != null) {
                fValueOf = Float.valueOf(view.getAlpha());
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                View view2 = ((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(330L);
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f));
                objectAnimatorOfFloat.start();
            }
        } else {
            View view3 = ((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask;
            if (view3 != null) {
                fValueOf = Float.valueOf(view3.getAlpha());
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                View view4 = ((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((FormatLiveVideoMaskUI) aLambdaS133S0110000_20.l0).vMask, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(330L);
                objectAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f));
                objectAnimatorOfFloat2.setStartDelay(230L);
                objectAnimatorOfFloat2.start();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(boolean z, FormatLiveVideoMaskUI formatLiveVideoMaskUI, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = formatLiveVideoMaskUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(boolean z, OrientationType orientationType, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = orientationType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(OrientationType orientationType, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = orientationType;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(VideoHeightType videoHeightType, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoHeightType;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(C842200Wu7 c842200Wu7, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c842200Wu7;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0110000_20(PrivacyPolicyDialogNew privacyPolicyDialogNew, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = privacyPolicyDialogNew;
        this.z1 = z;
    }
}
