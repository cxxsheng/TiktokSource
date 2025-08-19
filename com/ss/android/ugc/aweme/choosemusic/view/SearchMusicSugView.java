package com.ss.android.ugc.aweme.choosemusic.view;

import X.C0BDE;
import X.C0XNL;
import X.InterfaceC2141008Kf;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicSugView;
import com.ss.android.ugc.aweme.music.uipack.view.ShyConstraintLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SearchMusicSugView extends ShyConstraintLayout {
    public final Lazy b;
    public FragmentActivity c;
    public LifecycleOwner d;
    public SearchMusicIntermediateWrapper e;
    public Scene f;
    public final Lazy g;
    public boolean h;

    private final SearchMusicDataModel getModel() {
        return (SearchMusicDataModel) this.g.getValue();
    }

    public final C0BDE getAdapter() {
        return (C0BDE) this.b.getValue();
    }

    public final void D1() {
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.e;
        if (searchMusicIntermediateWrapper != null) {
            searchMusicIntermediateWrapper.setLastKeyWordInEditText("");
        }
        getModel().bl1();
    }

    public final void E1(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getModel().al1();
        getModel().z = text;
        getModel().A.run();
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.view.ShyConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.SearchMusicSugView", "com_ss_android_ugc_aweme_choosemusic_view_SearchMusicSugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicSugView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 281));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 70));
        addView(recyclerView, -1, -1);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(getAdapter());
        setOnDispatchTouchEventListener(new InterfaceC2141008Kf() { // from class: X.1DMU
            @Override // X.InterfaceC2141008Kf
            public void onDispatchTouchEvent(MotionEvent ev) {
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper;
                Intrinsics.checkNotNullParameter(ev, "ev");
                SearchMusicSugView searchMusicSugView = this.LIZ;
                if (ev.getActionMasked() == 0 && !searchMusicSugView.h && (searchMusicIntermediateWrapper = searchMusicSugView.e) != null) {
                    KeyboardUtils.dismissKeyboard(searchMusicIntermediateWrapper.getEditText());
                }
            }
        });
    }
}
