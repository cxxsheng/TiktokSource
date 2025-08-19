package com.ss.android.ugc.aweme.teen.search.general.card.wiki;

import X.C0XNL;
import X.InterfaceC1310170k5c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WikiContentMobShowDetectView extends View implements InterfaceC1310170k5c {
    public TeenWikiCard a;

    @Override // X.InterfaceC1310170k5c
    public List<View> getMobShowDetectViews() {
        return null;
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        Intrinsics.checkNotNullParameter(this, "view");
        TeenTrackMobHelper.LIZ.trackEvent(this, "teen_encyclopedia_entrance_show", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "show_type", "pedia_id", "knowledge_keyword_id", "knowledge_keyword_title", "encyclopedia_type", "search_id", "search_attach_info"}));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.car.wiki.WikiContentMobShowDetectView", "com_ss_android_ugc_aweme_teen_search_general_card_wiki_WikiContentMobShowDetectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WikiContentMobShowDetectView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }
}
