package com.bytedance.ies.bullet.service.popup.ui.primary;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class PrimaryDialog extends AbsPopupDialog {
    public View card;
    public volatile Rect cardAreaWhenTouchDown;
    public final GestureDetector gestureDetector;

    private final Rect getCardArea() {
        if (this.card == null) {
            this.card = findViewById(R.id.csr);
        }
        View view = this.card;
        if (view != null) {
            int[] iArr = {(int) view.getX(), (int) view.getY()};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryDialog(Context context) {
        super(context, R.style.__res_0x7f12014a);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cardAreaWhenTouchDown = new Rect();
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0WUP
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Function0<Boolean> callbackIfMaskCancel;
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.cardAreaWhenTouchDown.contains((int) e.getRawX(), (int) e.getRawY()) || this.a.getCallbackIfMaskCancel() == null || (callbackIfMaskCancel = this.a.getCallbackIfMaskCancel()) == null || !callbackIfMaskCancel.invoke().booleanValue()) {
                    return false;
                }
                this.a.dismiss();
                return true;
            }
        });
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        Activity ownerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Rect cardArea = getCardArea();
        if (cardArea == null) {
            return super.dispatchTouchEvent(event);
        }
        if (event.getActionMasked() == 0) {
            this.cardAreaWhenTouchDown = cardArea;
        }
        if (!cardArea.contains((int) event.getRawX(), (int) event.getRawY()) && getClickThroughMask() && (ownerActivity = getOwnerActivity()) != null) {
            ownerActivity.dispatchTouchEvent(event);
        }
        if (!this.gestureDetector.onTouchEvent(event) && !super.dispatchTouchEvent(event)) {
            return false;
        }
        return true;
    }
}
