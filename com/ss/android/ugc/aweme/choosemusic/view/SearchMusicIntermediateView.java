package com.ss.android.ugc.aweme.choosemusic.view;

import X.AbstractC2239811Cem;
import X.C0XNL;
import X.C1324140kS9;
import X.C1DMG;
import X.C2239821Cen;
import X.C2258761DMh;
import X.C817760Vvn;
import X.InterfaceC2141008Kf;
import X.InterfaceC2258751DMg;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateView;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.uipack.view.ShyConstraintLayout;
import defpackage.v2;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SearchMusicIntermediateView extends ShyConstraintLayout {
    public SearchMusicIntermediateWrapper b;
    public final C1324140kS9 c;
    public final Lazy d;
    public FragmentActivity e;
    public LifecycleOwner f;
    public boolean g;
    public Scene h;
    public C1DMG i;
    public final String j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public ChooseMusicDataModel f8905m;
    public InterfaceC2258751DMg n;

    public final ChooseMusicDataModel getChooseMusicDataModel() {
        return this.f8905m;
    }

    public final C1DMG getPageDate() {
        return this.i;
    }

    public final C2258761DMh getAdapter() {
        return (C2258761DMh) this.d.getValue();
    }

    public final SearchMusicDataModel getModel() {
        return (SearchMusicDataModel) this.l.getValue();
    }

    public final AbstractC2239811Cem getSearchHistoryManager() {
        C2239821Cen c2239821CenLJII = C2239821Cen.LJII();
        Intrinsics.checkNotNullExpressionValue(c2239821CenLJII, "getInstance(...)");
        return c2239821CenLJII;
    }

    public final void E1() {
        getModel().bl1();
        getModel().al1();
        getModel().q.LIZ = getSearchHistoryManager().LIZLLL();
        getModel().il1();
    }

    public final void setChooseMusicDataModel(ChooseMusicDataModel chooseMusicDataModel) {
        this.f8905m = chooseMusicDataModel;
    }

    public final void setPageDate(C1DMG c1dmg) {
        this.i = c1dmg;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.SearchMusicIntermediateView", "com_ss_android_ugc_aweme_choosemusic_view_SearchMusicIntermediateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Integer D1(SearchMusicDataModel model, MusicSearchHistory history) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(history, "history");
        AbstractSequentialList abstractSequentialList = (AbstractSequentialList) ((LiveData) model.E.getValue()).getValue();
        if (abstractSequentialList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = abstractSequentialList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof MusicSearchHistory) {
                arrayList.add(next);
            }
        }
        return Integer.valueOf(arrayList.indexOf(history));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicIntermediateView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1324140kS9 c1324140kS9 = new C1324140kS9(context);
        this.c = c1324140kS9;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 67));
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f1160ba);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.j = string;
        this.k = -1;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 68));
        addView(c1324140kS9, -1, -1);
        c1324140kS9.setLayoutManager(new LinearLayoutManager(context, 1, false));
        c1324140kS9.setItemAnimator(null);
        c1324140kS9.setAdapter(getAdapter());
        setOnDispatchTouchEventListener(new InterfaceC2141008Kf() { // from class: X.1DMW
            @Override // X.InterfaceC2141008Kf
            public void onDispatchTouchEvent(MotionEvent ev) {
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper;
                Intrinsics.checkNotNullParameter(ev, "ev");
                SearchMusicIntermediateView searchMusicIntermediateView = this.LIZ;
                if (ev.getActionMasked() == 0 && (searchMusicIntermediateWrapper = searchMusicIntermediateView.b) != null) {
                    KeyboardUtils.dismissKeyboard(searchMusicIntermediateWrapper.getEditText());
                }
            }
        });
    }
}
