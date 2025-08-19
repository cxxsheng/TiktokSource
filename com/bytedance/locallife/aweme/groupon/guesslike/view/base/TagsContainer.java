package com.bytedance.locallife.aweme.groupon.guesslike.view.base;

import X.C0XNL;
import X.C547560LSt;
import X.C835610WjU;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeTagItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TagsContainer extends LinearLayout {
    public boolean a;
    public boolean b;
    public List<GuessLikeTagItem> c;
    public ArrayList<SmartImageView> d;
    public boolean e;
    public Function1<? super Context, ? extends DuxTextView> f;
    public boolean g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ArrayList<SmartImageView> getAnimationViews() {
        return this.d;
    }

    public final boolean getAsyncLoadImg() {
        return this.b;
    }

    public final boolean getEnableSetCustomCache() {
        return this.a;
    }

    public final List<GuessLikeTagItem> getTags() {
        return this.c;
    }

    public final Function1<Context, DuxTextView> getTextViewProvider() {
        return this.f;
    }

    public final boolean getUseWrapContentForHeight() {
        return this.g;
    }

    public final void LIZIZ() {
        this.e = false;
        Iterator<SmartImageView> it = this.d.iterator();
        while (it.hasNext()) {
            SmartImageView next = it.next();
            if (C835610WjU.LIZ(next)) {
                next.stopAnimation();
            }
        }
    }

    public final void LIZ() {
        this.e = true;
        Iterator<SmartImageView> it = this.d.iterator();
        while (it.hasNext()) {
            SmartImageView next = it.next();
            if (C547560LSt.LIZLLL(Boolean.valueOf(next.isAnimatedReady()), false) && !C835610WjU.LIZ(next)) {
                next.setUserVisibleHint(true);
                next.setAttached(true);
                next.startAnimation();
            }
        }
    }

    public final void setAnimation(boolean z) {
        this.e = z;
    }

    public final void setAsyncLoadImg(boolean z) {
        this.b = z;
    }

    public final void setEnableSetCustomCache(boolean z) {
        this.a = z;
    }

    public final void setTags(List<GuessLikeTagItem> list) {
        this.c = list;
    }

    public final void setTextViewProvider(Function1<? super Context, ? extends DuxTextView> function1) {
        this.f = function1;
    }

    public final void setUseWrapContentForHeight(boolean z) {
        this.g = z;
    }

    public final void setAnimationViews(ArrayList<SmartImageView> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.d = arrayList;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.tag6", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_TagsContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List<com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeTagItem> r19) {
        /*
            Method dump skipped, instructions count: 1699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.base.TagsContainer.LIZJ(java.util.List):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagsContainer(Context context, boolean z, boolean z2) {
        this(context, (AttributeSet) null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = z;
        this.a = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagsContainer(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.d = new ArrayList<>();
    }
}
