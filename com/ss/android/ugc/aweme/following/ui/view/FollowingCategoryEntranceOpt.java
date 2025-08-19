package com.ss.android.ugc.aweme.following.ui.view;

import X.C0XL1;
import X.C0XNL;
import X.C0XO8;
import X.C0XO9;
import X.C0XOB;
import X.C0XOC;
import X.C0XOD;
import X.C0XOE;
import X.C0XOG;
import X.C1111604Gh;
import X.C1111704Gi;
import X.C19460310y6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView;
import defpackage.v2;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS124S0101000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingCategoryEntranceOpt extends C1111604Gh implements C0XOG {
    public C0XOD c;
    public C0XOB d;
    public C0XOC e;
    public C0XO8 f;
    public String g;

    @Override // X.C0XOG
    public final void LIZJ(int i) {
        C0XO8 c0xo8 = this.f;
        if (c0xo8 != null) {
            c0xo8.setCount(i);
        }
    }

    @Override // X.C0XOG
    public final void LIZ(C0XL1 model) {
        int count;
        Intrinsics.checkNotNullParameter(model, "model");
        C0XO8 c0xo8 = this.f;
        if (c0xo8 != null && (count = c0xo8.getCount()) > 0) {
            int i = model.LIZ;
            if (i != 0) {
                if (i == 2) {
                    count--;
                }
            } else {
                count++;
            }
            LIZJ(count);
        }
    }

    @Override // X.C1111604Gh, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.FollowingCategoryEntranceOpt", "com_ss_android_ugc_aweme_following_ui_view_FollowingCategoryEntranceOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C0XOG
    public final void LIZIZ(String insertUidsRecentUpdateCategoryItem) {
        Intrinsics.checkNotNullParameter(insertUidsRecentUpdateCategoryItem, "insertUidsRecentUpdateCategoryItem");
        this.g = insertUidsRecentUpdateCategoryItem;
        int i = 0;
        for (Object obj : C0XOE.LIZIZ.items()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0XO9 c0xo9 = (C0XO9) obj;
            ALambdaS124S0101000_20 aLambdaS124S0101000_20 = new ALambdaS124S0101000_20(c0xo9, i, 3);
            String strLJFF = c0xo9.LJFF();
            switch (strLJFF.hashCode()) {
                case -1102429527:
                    if (strLJFF.equals("living")) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0XOB c0xob = new C0XOB(context);
                        aLambdaS124S0101000_20.invoke(c0xob);
                        this.d = c0xob;
                        addView(c0xob, new C1111704Gi());
                        break;
                    }
                    break;
                case -934918565:
                    if (strLJFF.equals("recent")) {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C0XOD c0xod = new C0XOD(context2);
                        aLambdaS124S0101000_20.invoke(c0xod);
                        this.c = c0xod;
                        c0xod.setNeedInsertUids(this.g);
                        addView(this.c, new C1111704Gi());
                        break;
                    }
                    break;
                case -382454902:
                    if (strLJFF.equals("unfollow")) {
                        final Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        View view = new BaseFollowingCategoryItemView(context3) { // from class: X.0XOA
                            public final int h;
                            public final String i;

                            @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
                            public String getCategory() {
                                return this.i;
                            }

                            @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
                            public int getIconRes() {
                                return this.h;
                            }

                            @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
                            public final void LIZIZ() {
                                SmartRouter.buildRoute(getContext(), getMParams().LJ()).open();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context3, null, 0);
                                Intrinsics.checkNotNullParameter(context3, "context");
                                this.h = R.drawable.__res_0x7f082020;
                                this.i = "follow_manage";
                            }

                            @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.cat.FollowingUnfollowManageCategoryItemView", "com_ss_android_ugc_aweme_following_ui_view_category_FollowingUnfollowManageCategoryItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        aLambdaS124S0101000_20.invoke(view);
                        addView(view, new C1111704Gi());
                        break;
                    }
                    break;
                case 98629247:
                    if (strLJFF.equals("group")) {
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C0XO8 c0xo8 = new C0XO8(context4);
                        aLambdaS124S0101000_20.invoke(c0xo8);
                        this.f = c0xo8;
                        addView(c0xo8, new C1111704Gi());
                        break;
                    }
                    break;
                case 1743324417:
                    if (strLJFF.equals("purchase")) {
                        Context context5 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        C0XOC c0xoc = new C0XOC(context5);
                        aLambdaS124S0101000_20.invoke(c0xoc);
                        this.e = c0xoc;
                        addView(c0xoc, new C1111704Gi());
                        break;
                    }
                    break;
            }
            if (Intrinsics.areEqual(c0xo9.LJFF(), "living")) {
                Map<Integer, String> map = C19460310y6.LIZ;
                C19460310y6.LJIJJ(i2, c0xo9.LJFF());
            }
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingCategoryEntranceOpt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = "";
    }

    @Override // X.C0XOG
    public final void LIZLLL(int i, int i2, int i3) {
        C0XOD c0xod = this.c;
        if (c0xod != null) {
            c0xod.setCount(i);
        }
        C0XOB c0xob = this.d;
        if (c0xob != null) {
            c0xob.setCount(i2);
        }
        C0XOC c0xoc = this.e;
        if (c0xoc != null) {
            c0xoc.setCount(i3);
        }
    }
}
