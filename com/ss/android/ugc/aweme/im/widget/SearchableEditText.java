package com.ss.android.ugc.aweme.im.widget;

import X.AbstractC1718640uiR;
import X.C0XNL;
import X.C1743950vNG;
import X.C1744300vNp;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.text.TextUtilsCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import java.util.Locale;

/* loaded from: classes29.dex */
public class SearchableEditText extends AbstractC1718640uiR {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f10910m;
    public Drawable n;

    public SearchableEditText() {
        throw null;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean showContextMenu() {
        IMLog.i("SearchableEditText", "showContextMenu: without params");
        return super.showContextMenu();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    public void setSearchDrawable(Drawable drawable) {
        this.n = drawable;
        drawable.setAutoMirrored(true);
    }

    public void setSearchable(boolean z) {
        Drawable drawable;
        this.l = z;
        if (z) {
            drawable = this.n;
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    public final boolean LJIILLIIL(boolean z) {
        Drawable drawable;
        if (!C1744300vNp.LJI) {
            return false;
        }
        if (this.l && z) {
            drawable = this.f10910m;
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        if (compoundDrawablesRelative[0] != null || compoundDrawablesRelative[1] != null || drawable != null || compoundDrawablesRelative[3] != null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1718640uiR, com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            Drawable drawable = getCompoundDrawablesRelative()[2];
            if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                if (drawable != null && motionEvent.getX() >= getLeft() + getPaddingLeft() && motionEvent.getX() <= getLeft() + getPaddingLeft() + drawable.getBounds().width()) {
                    setText("");
                }
            } else if (drawable != null && motionEvent.getX() <= getWidth() - getPaddingRight() && motionEvent.getX() >= (getWidth() - getPaddingRight()) - drawable.getBounds().width()) {
                setText("");
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.SearchableEditText", "com_ss_android_ugc_aweme_im_widget_SearchableEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public SearchableEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean showContextMenu(float f, float f2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showContextMenu: with params:");
        sb.append(f);
        IMLog.i("SearchableEditText", StringBuilderCache.release(sb));
        return super.showContextMenu(f, f2);
    }

    public SearchableEditText(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Drawable drawable = getResources().getDrawable(R.drawable.im_ic_clear_input);
        this.f10910m = drawable;
        this.n = getResources().getDrawable(R.drawable.im_ic_input_search);
        drawable.setAutoMirrored(true);
        this.n.setAutoMirrored(true);
        C1743950vNG.LIZ(this);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        boolean z2;
        Drawable drawable;
        super.onFocusChanged(z, i, rect);
        if (z && getText().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LJIILLIIL(z2)) {
            return;
        }
        if (this.l && z2) {
            drawable = this.f10910m;
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        setCompoundDrawablesRelativeWithIntrinsicBounds(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        Drawable drawable;
        super.onTextChanged(charSequence, i, i2, i3);
        if (isFocused() && charSequence.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (LJIILLIIL(z)) {
            return;
        }
        if (this.l && z) {
            drawable = this.f10910m;
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        setCompoundDrawablesRelativeWithIntrinsicBounds(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
    }
}
