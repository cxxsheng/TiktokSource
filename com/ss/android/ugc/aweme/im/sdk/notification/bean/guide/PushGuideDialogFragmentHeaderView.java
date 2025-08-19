package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C08U6;
import X.C0XNL;
import X.C15HE;
import X.InterfaceC20535215Gx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideDialogFragmentHeaderView extends FrameLayout implements C08U6 {
    public int a;
    public boolean b;
    public PushGuideMessage c;
    public List<PushGuideHeaderContentModel> d;
    public String e;
    public InterfaceC20535215Gx f;
    public C15HE g;

    public final int getSelectMark() {
        return this.a;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.PushGuideDialogFragmentHeaderView", "com_ss_android_ugc_aweme_im_sdk_notification_bean_guide_PushGuideDialogFragmentHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C08U6
    public final void onSelected(int i) {
        String selectionType;
        PushGuideSelection pushGuideSelection;
        PushGuideSelection pushGuideSelection2;
        String selectionType2;
        String confirmBtnText;
        PushGuideSelection pushGuideSelection3;
        PushGuideSelection pushGuideSelection4;
        PushGuideSelection pushGuideSelection5;
        String str = "";
        PushGuideMessage pushGuideMessage = null;
        if (this.b) {
            int i2 = this.a;
            this.a = i;
            PushGuideMessage pushGuideMessage2 = this.c;
            if (pushGuideMessage2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
                pushGuideMessage2 = null;
            }
            List<PushGuideSelection> selections = pushGuideMessage2.getSelections();
            if (selections != null && (pushGuideSelection5 = selections.get(i)) != null) {
                selectionType2 = pushGuideSelection5.getSelectionType();
            } else {
                selectionType2 = null;
            }
            PushGuideMessage pushGuideMessage3 = this.c;
            if (pushGuideMessage3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
                pushGuideMessage3 = null;
            }
            List<PushGuideSelection> selections2 = pushGuideMessage3.getSelections();
            if (selections2 != null && (pushGuideSelection4 = selections2.get(i)) != null) {
                confirmBtnText = pushGuideSelection4.getConfirmBtnText();
            } else {
                confirmBtnText = null;
            }
            C15HE c15he = this.g;
            if (c15he != null) {
                c15he.LIZ(i, selectionType2);
            }
            if (i2 > -1) {
                PushGuideMessage pushGuideMessage4 = this.c;
                if (pushGuideMessage4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
                } else {
                    pushGuideMessage = pushGuideMessage4;
                }
                List<PushGuideSelection> selections3 = pushGuideMessage.getSelections();
                if (selections3 != null && (pushGuideSelection3 = selections3.get(i2)) != null) {
                    pushGuideSelection3.setSelected(0);
                }
            }
            Intrinsics.areEqual(selectionType2, "cancel");
            InterfaceC20535215Gx interfaceC20535215Gx = this.f;
            if (interfaceC20535215Gx != null) {
                if (confirmBtnText != null) {
                    str = confirmBtnText;
                }
                interfaceC20535215Gx.LIZ(i2, str);
                return;
            }
            return;
        }
        int i3 = this.a;
        this.a = i;
        PushGuideMessage pushGuideMessage5 = this.c;
        if (pushGuideMessage5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
            pushGuideMessage5 = null;
        }
        List<PushGuideSelection> selections4 = pushGuideMessage5.getSelections();
        if (selections4 != null && (pushGuideSelection2 = selections4.get(i)) != null) {
            selectionType = pushGuideSelection2.getSelectionType();
        } else {
            selectionType = null;
        }
        C15HE c15he2 = this.g;
        if (c15he2 != null) {
            c15he2.LIZ(i, selectionType);
        }
        if (i3 > -1) {
            PushGuideMessage pushGuideMessage6 = this.c;
            if (pushGuideMessage6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
            } else {
                pushGuideMessage = pushGuideMessage6;
            }
            List<PushGuideSelection> selections5 = pushGuideMessage.getSelections();
            if (selections5 != null && (pushGuideSelection = selections5.get(i3)) != null) {
                pushGuideSelection.setSelected(0);
            }
        }
        InterfaceC20535215Gx interfaceC20535215Gx2 = this.f;
        if (interfaceC20535215Gx2 == null) {
            return;
        }
        interfaceC20535215Gx2.LIZ(i3, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushGuideDialogFragmentHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = "";
    }
}
