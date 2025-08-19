package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C0XNL;
import X.C0Y9S;
import X.C0YD0;
import X.C1181120gjT;
import X.C861320Xjr;
import X.C876030YIc;
import X.InterfaceC872350Y3y;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchPatchDataCardForLynx extends FrameLayout implements InterfaceC872350Y3y<Aweme> {
    public boolean a;
    public boolean b;
    public final Lazy c;

    public abstract void LJIIJJI(Aweme aweme);

    public abstract void LJIILLIIL(Aweme aweme);

    public abstract Integer getAwemeIndex();

    public abstract InterfaceC872350Y3y<Aweme> getDataObserver();

    public View getItemView() {
        return null;
    }

    public abstract int getLynxSessionId();

    public abstract Aweme getMAweme();

    public abstract a0 getMScrollStateManager();

    public abstract void setLynxSessionId(int i);

    public abstract void setMAweme(Aweme aweme);

    public abstract void setMScrollStateManager(a0 a0Var);

    private final C861320Xjr getMPatchDataCenterViewModel() {
        return (C861320Xjr) this.c.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C861320Xjr mPatchDataCenterViewModel;
        C0Y9S c0y9s;
        super.onDetachedFromWindow();
        if (this.b) {
            if (this.a) {
                C1181120gjT.LIZLLL("SearchLiveForLynx", "live card detached from window, origin is brief && current is brief");
            }
            View itemView = getItemView();
            if (itemView != null && (mPatchDataCenterViewModel = getMPatchDataCenterViewModel()) != null && (c0y9s = mPatchDataCenterViewModel.a) != null) {
                c0y9s.LIZIZ(itemView);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Integer awemeIndex;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        C861320Xjr mPatchDataCenterViewModel;
        C0Y9S c0y9s;
        super.onAttachedToWindow();
        if (this.a && (awemeIndex = getAwemeIndex()) != null) {
            int iIntValue = awemeIndex.intValue();
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live card attached to window: lynxSessionId=");
            sb.append(getLynxSessionId());
            C1181120gjT.LIZLLL("SearchLiveForLynx", StringBuilderCache.release(sb));
            if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                if (iIntValue >= awemeList.size()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("awemeIndex: ");
                    sb2.append(iIntValue);
                    sb2.append(", list size: ");
                    sb2.append(awemeList.size());
                    C1181120gjT.LIZLLL("SearchLiveForLynx", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("IndexOutOfRange: ");
                    sb3.append(iIntValue);
                    sb3.append(", size: ");
                    sb3.append(awemeList.size());
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    return;
                }
                Aweme aweme = awemeList.get(iIntValue);
                if (aweme.isBrief) {
                    View itemView = getItemView();
                    if (itemView == null || (mPatchDataCenterViewModel = getMPatchDataCenterViewModel()) == null || (c0y9s = mPatchDataCenterViewModel.a) == null) {
                        return;
                    }
                    c0y9s.LIZJ(itemView, this, aweme.fp);
                    return;
                }
                Intrinsics.checkNotNull(aweme);
                LJIIL(aweme);
            }
        }
    }

    public final void setCurrentBrief(boolean z) {
        this.a = z;
    }

    public final void setOriginBrief(boolean z) {
        this.b = z;
    }

    @Override // X.InterfaceC872350Y3y
    public final void LJI(Aweme aweme) {
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIL(data);
    }

    public final boolean LJIILJJIL(Aweme aweme) {
        String aid;
        Aweme mAweme;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = aweme.getAid();
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid = mAweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid) || this.a || (mAweme = getMAweme()) == null || aweme.getAwemeType() != mAweme.getAwemeType()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.SearchPatchDataCardForLynx", "com_ss_android_ugc_aweme_discover_mixfeed_SearchPatchDataCardForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJIIL(Aweme data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isBrief) {
            C1181120gjT.LIZLLL("SearchLiveForLynx", "live card handle patch data but data is Brief");
            return;
        }
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LIZIZ();
        }
        if (!SearchIterationCodeSettings.LIZIZ("fix_search_stagger_auto_play_live_black")) {
            InterfaceC872350Y3y<Aweme> dataObserver = getDataObserver();
            if (dataObserver != null) {
                dataObserver.LJI(data);
            }
            bind(data);
            this.a = false;
            return;
        }
        bind(data);
        this.a = false;
        InterfaceC872350Y3y<Aweme> dataObserver2 = getDataObserver();
        if (dataObserver2 == null) {
            return;
        }
        dataObserver2.LJI(data);
    }

    public void bind(Aweme aweme) {
        C0Y9S c0y9s;
        C0Y9S c0y9s2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILJJIL(aweme)) {
            return;
        }
        if (aweme.isBrief) {
            this.a = true;
            this.b = true;
            setMAweme(aweme);
            LJIIJJI(aweme);
            View itemView = getItemView();
            if (itemView != null) {
                C861320Xjr mPatchDataCenterViewModel = getMPatchDataCenterViewModel();
                if (mPatchDataCenterViewModel != null && (c0y9s2 = mPatchDataCenterViewModel.a) != null) {
                    c0y9s2.LIZIZ(itemView);
                }
                C861320Xjr mPatchDataCenterViewModel2 = getMPatchDataCenterViewModel();
                if (mPatchDataCenterViewModel2 != null && (c0y9s = mPatchDataCenterViewModel2.a) != null) {
                    c0y9s.LIZJ(itemView, this, aweme.fp);
                    return;
                }
                return;
            }
            return;
        }
        LJIILLIIL(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPatchDataCardForLynx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 331));
    }
}
