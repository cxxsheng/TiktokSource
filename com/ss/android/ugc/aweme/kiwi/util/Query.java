package com.ss.android.ugc.aweme.kiwi.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Query {
    public final SparseArray<View> holder = new SparseArray<>();
    public QContext qContext;
    public final View view;

    public final QContext getQContext() {
        return this.qContext;
    }

    public final Query gone() {
        visibility(8);
        return this;
    }

    public final Query invisible() {
        visibility(4);
        return this;
    }

    @Deprecated(message = "view 可能为空", replaceWith = @ReplaceWith(expression = "this.viewNullable()", imports = {}))
    public final <T extends View> T view() {
        T t2 = (T) this.view;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.kiwi.util.Query.view");
        return t2;
    }

    public final <T extends View> T viewNullable() {
        T t2 = (T) this.view;
        if (!(t2 instanceof View)) {
            return null;
        }
        return t2;
    }

    public final Query visible() {
        visibility(0);
        return this;
    }

    public final Object getTag() {
        View view = this.view;
        if (view != null) {
            return view.getTag();
        }
        return null;
    }

    public final CharSequence getText() {
        View view = this.view;
        if (view instanceof TextView) {
            return ((TextView) view).getText();
        }
        return null;
    }

    public final Query imageBitmapNull() {
        View view = this.view;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(null);
        }
        return this;
    }

    public final boolean isVisible() {
        View view = this.view;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setQContext(QContext qContext) {
        this.qContext = qContext;
    }

    private final Query create(View view) {
        return new Query(view);
    }

    public final void alpha(float f) {
        View view = this.view;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final Query backgroundColor(int i) {
        View view = this.view;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        return this;
    }

    public final Query clickListener(View.OnClickListener onClickListener) {
        View view = this.view;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
        }
        return this;
    }

    public final Query enabled(boolean z) {
        View view = this.view;
        if (view != null) {
            view.setEnabled(z);
        }
        return this;
    }

    public final Query longClickListener(View.OnLongClickListener onLongClickListener) {
        View view = this.view;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, onLongClickListener);
        }
        return this;
    }

    public final Query select(boolean z) {
        View view = this.view;
        if (view != null) {
            view.setSelected(z);
        }
        return this;
    }

    public Query(View view) {
        this.view = view;
    }

    public final Query image(Drawable drawable) {
        View view = this.view;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(drawable);
        }
        return this;
    }

    public final Query text(CharSequence charSequence) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        return this;
    }

    public final Query textColor(int i) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i);
        }
        return this;
    }

    public final Query textSize(float f) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(f);
        }
        return this;
    }

    public final Query visibility(int i) {
        View view = this.view;
        if (view != null && view.getVisibility() != i) {
            this.view.setVisibility(i);
        }
        return this;
    }

    public final Query backgroundColorId(int i) {
        View view = this.view;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), i));
        }
        return this;
    }

    public final Query checked(boolean z) {
        KeyEvent.Callback callback = this.view;
        if (callback instanceof Checkable) {
            Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type android.widget.Checkable");
            ((Checkable) callback).setChecked(z);
        }
        return this;
    }

    public final Query find(int i) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.holder.get(i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null && (view = this.view) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        this.holder.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return create(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final Object getTag(int i) {
        View view = this.view;
        if (view != null) {
            return view.getTag(i);
        }
        return null;
    }

    public final Query image(int i) {
        View view = this.view;
        if (view instanceof ImageView) {
            if (i == 0) {
                ((ImageView) view).setImageBitmap(null);
            } else {
                ((ImageView) view).setImageResource(i);
                return this;
            }
        }
        return this;
    }

    public final Query tag(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        View view = this.view;
        if (view != null) {
            view.setTag(tag);
        }
        return this;
    }

    public final Query text(int i) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setText(i);
        }
        return this;
    }

    public final Query textColorId(int i) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), i));
        }
        return this;
    }

    public final Query typeface(Typeface tf) {
        Intrinsics.checkNotNullParameter(tf, "tf");
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTypeface(tf);
        }
        return this;
    }

    public final Query image(Bitmap bitmap) {
        View view = this.view;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(bitmap);
        }
        return this;
    }

    public final Query textSize(int i) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(0, view.getContext().getResources().getDimension(i));
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if (r1.getId() != r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        r3 = (T) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0055, code lost:
    
        r3 = (T) com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends android.view.View> T findViewByIdFromParent(int r5) {
        /*
            r4 = this;
            android.util.SparseArray<android.view.View> r0 = r4.holder
            java.lang.Object r2 = r0.get(r5)
            boolean r0 = r2 instanceof android.view.View
            r3 = 0
            if (r0 == 0) goto L5e
            android.view.View r2 = (android.view.View) r2
            if (r2 != 0) goto L60
        Lf:
            android.view.View r1 = r4.view
            if (r1 == 0) goto L60
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 != 0) goto L18
            r1 = r3
        L18:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r4.qContext
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r0.getUiManager()
            if (r0 == 0) goto L5c
            android.view.View r2 = r0.rootView()
        L26:
            if (r1 == 0) goto L4f
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto L48
            int r0 = r1.getId()
            if (r0 == r5) goto L48
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L5a
            android.view.View r1 = (android.view.View) r1
        L3e:
            if (r2 == 0) goto L26
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L26
            if (r1 == 0) goto L4f
        L48:
            int r0 = r1.getId()
            if (r0 != r5) goto L55
            r3 = r1
        L4f:
            android.util.SparseArray<android.view.View> r0 = r4.holder
            r0.put(r5, r3)
            return r3
        L55:
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r5)
            goto L4f
        L5a:
            r1 = r3
            goto L3e
        L5c:
            r2 = r3
            goto L26
        L5e:
            r2 = r3
            goto Lf
        L60:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.util.Query.findViewByIdFromParent(int):android.view.View");
    }

    public final Query tag(int i, Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        View view = this.view;
        if (view != null) {
            view.setTag(i, tag);
        }
        return this;
    }

    public final Query textSize(int i, float f) {
        View view = this.view;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(i, f);
        }
        return this;
    }

    public final Query expandTouchSize(final int i, final int i2, final int i3, final int i4) {
        View view = this.view;
        if (view != null) {
            if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.view, rect);
                rect.top -= i2;
                rect.bottom += i4;
                rect.left -= i;
                rect.right += i3;
                TouchDelegate touchDelegate = new TouchDelegate(rect, this.view);
                if (View.class.isInstance(this.view.getParent())) {
                    Object parent = this.view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    ((View) parent).setTouchDelegate(touchDelegate);
                }
            } else {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0M0C
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                        view2.removeOnLayoutChangeListener(this);
                        Rect rect2 = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.view, rect2);
                        rect2.top -= i2;
                        rect2.bottom += i4;
                        rect2.left -= i;
                        rect2.right += i3;
                        TouchDelegate touchDelegate2 = new TouchDelegate(rect2, this.a.view);
                        if (View.class.isInstance(this.a.view.getParent())) {
                            Object parent2 = this.a.view.getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                            ((View) parent2).setTouchDelegate(touchDelegate2);
                        }
                    }
                });
                return this;
            }
        }
        return this;
    }
}
