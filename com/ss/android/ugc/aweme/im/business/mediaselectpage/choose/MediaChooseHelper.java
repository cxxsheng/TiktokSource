package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import X.C0M1H;
import X.C0M1J;
import X.C0M5T;
import X.C0M5U;
import X.C459910Hty;
import X.C559630LqQ;
import X.C566940M5h;
import X.C567100M5x;
import android.database.Cursor;
import android.net.Uri;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class MediaChooseHelper implements C0M1J {
    public final FragmentActivity a;
    public MediaChooseViewModel2 b;
    public final MediaChooseParameters c;
    public final MixMediaChooseFragment2 d;
    public final MediaChooseDialogFragment e;
    public MediaChooseViewModel2 f;
    public C0M5T g;
    public C567100M5x h;
    public boolean i;
    public Uri j;
    public ImImageView k;
    public ImImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f10532m;
    public ImImageView n;
    public RelativeLayout o;
    public final Lazy p;

    public final MediaChooseViewModel2 LIZIZ() {
        MediaChooseViewModel2 mediaChooseViewModel2 = this.f;
        if (mediaChooseViewModel2 != null) {
            return mediaChooseViewModel2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void LJ() {
        boolean zBooleanValue;
        C0M5U c0m5u;
        C0M5U c0m5u2;
        IMExtKt.LJIJJLI(new ALambdaS844S0100000_13(this, 458), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e2 = exc;
                Intrinsics.checkNotNullParameter(e2, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return Unit.INSTANCE;
            }
        });
        NextLiveData<Boolean> nextLiveData = LIZIZ().q;
        Boolean value = LIZIZ().q.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        nextLiveData.setValue(Boolean.valueOf(!zBooleanValue));
        C0M5T c0m5t = this.g;
        if (c0m5t != null && (c0m5u2 = c0m5t.LIZ) != null) {
            c0m5u2.LIZ();
        }
        MediaAlbum2 value2 = LIZIZ().tl1().getValue();
        if (value2 != null) {
            C0M5T c0m5t2 = this.g;
            if (c0m5t2 != null && (c0m5u = c0m5t2.LIZ) != null) {
                c0m5u.LIZLLL();
            }
            C0M5T c0m5t3 = this.g;
            if (c0m5t3 != null) {
                C0M5T.LIZ(c0m5t3, value2);
            }
        }
    }

    public final void LIZLLL() {
        boolean z;
        Cursor value;
        if (ImAlbumRefactorExp.LIZ() || ((value = LIZIZ().g.getValue()) != null && value.getCount() > 0)) {
            if (this.h == null) {
                this.h = new C567100M5x(this.a, LIZIZ(), this.e.getFragmentHeight() - ((Number) this.p.getValue()).intValue());
            }
            C567100M5x c567100M5x = this.h;
            if (c567100M5x != null && c567100M5x.isShowing()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C567100M5x c567100M5x2 = this.h;
                if (c567100M5x2 != null) {
                    C567100M5x.LIZIZ(c567100M5x2);
                }
                LIZ(false);
                IMLog iMLog = IMLog.LIZ;
                return;
            }
            if (this.o != null) {
                C567100M5x c567100M5x3 = this.h;
                if (c567100M5x3 != null) {
                    c567100M5x3.setHeight(this.e.getFragmentHeight() - ((Number) this.p.getValue()).intValue());
                }
                C567100M5x c567100M5x4 = this.h;
                if (c567100M5x4 != null) {
                    RelativeLayout relativeLayout = this.o;
                    Intrinsics.checkNotNull(relativeLayout);
                    MediaChooseDialogFragment.Companion.getClass();
                    c567100M5x4.LIZLLL(MediaChooseDialogFragment.FRAGMENT_TOP_MARGIN + ((Number) this.p.getValue()).intValue() + StatusBarUtils.getStatusBarHeight(this.a), relativeLayout);
                }
                LIZ(true);
                IMLog iMLog2 = IMLog.LIZ;
                return;
            }
            IMLog iMLog3 = IMLog.LIZ;
        }
    }

    public final void LIZJ() {
        Pair pair;
        C0M5U c0m5u;
        C0M5U c0m5u2;
        LIZIZ().k.observe(this.e, new C566940M5h(new ALambdaS897S0100000_13(this, 428)));
        LIZIZ().l.observe(this.e, new C566940M5h(new ALambdaS897S0100000_13(this, 429)));
        LIZIZ().tl1().observe(this.e, new C566940M5h(new ALambdaS897S0100000_13(this, 430)));
        LIZIZ().u.observe(this.e, new C566940M5h(AFLambdaS367S0000000_13.get$arr$(131)));
        C0M5T c0m5t = this.g;
        if (c0m5t != null && (c0m5u2 = c0m5t.LIZ) != null) {
            c0m5u2.LIZIZ();
        }
        if (this.b != null && LIZIZ().tl1().getValue() != null) {
            pair = TuplesKt.to(LIZIZ().tl1().getValue(), null);
        } else {
            MediaAlbum2 mediaAlbum2 = new MediaAlbum2(MediaAlbum2.k, MediaAlbum2.h, null, MediaAlbum2.i, 0L);
            mediaAlbum2.g = 80;
            pair = TuplesKt.to(mediaAlbum2, 5);
        }
        MediaAlbum2 mediaAlbum22 = (MediaAlbum2) pair.getFirst();
        if (mediaAlbum22 != null) {
            DmtTextView dmtTextView = this.f10532m;
            if (dmtTextView != null) {
                dmtTextView.setText(mediaAlbum22.LIZ(this.a));
            }
            if (ImAlbumRefactorExp.LIZ()) {
                LIZIZ().tl1().setValue(mediaAlbum22);
            }
            if (pair.getSecond() != null) {
                C0M5T c0m5t2 = this.g;
                if (c0m5t2 != null) {
                    Object second = pair.getSecond();
                    Intrinsics.checkNotNull(second);
                    int iIntValue = ((Number) second).intValue();
                    C0M5U c0m5u3 = c0m5t2.LIZ;
                    if (c0m5u3 != null) {
                        c0m5u3.LJI(mediaAlbum22, iIntValue);
                        return;
                    }
                    return;
                }
                return;
            }
            C0M5T c0m5t3 = this.g;
            if (c0m5t3 == null || (c0m5u = c0m5t3.LIZ) == null) {
                return;
            }
            c0m5u.LJI(mediaAlbum22, 2);
            return;
        }
        C559630LqQ.LJFF("error happen defaultAlbum is null", false, false, false, 14);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImMediaChangeEvent(C0M1H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        sg(event.LIZ);
    }

    @Override // X.C0M1J
    public final void sg(Uri uri) {
        ImImageView imImageView;
        C567100M5x c567100M5x = this.h;
        if (c567100M5x != null && c567100M5x.isShowing() && (imImageView = this.n) != null) {
            imImageView.performClick();
        }
        this.j = uri;
        if (C459910Hty.LIZ()) {
            LJ();
        } else {
            this.i = true;
        }
    }

    public final void LIZ(boolean z) {
        float f;
        float f2;
        if (z) {
            ImImageView imImageView = this.l;
            if (imImageView != null) {
                imImageView.setVisibility(8);
            }
            ImImageView imImageView2 = this.k;
            if (imImageView2 != null) {
                imImageView2.setVisibility(8);
            }
            f = 0.0f;
            f2 = 180.0f;
        } else {
            ImImageView imImageView3 = this.l;
            if (imImageView3 != null) {
                imImageView3.setVisibility(0);
            }
            ImImageView imImageView4 = this.k;
            if (imImageView4 != null) {
                imImageView4.setVisibility(0);
            }
            f = 180.0f;
            f2 = 0.0f;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(500L);
        rotateAnimation.setFillAfter(true);
        ImImageView imImageView5 = this.n;
        if (imImageView5 != null) {
            imImageView5.startAnimation(rotateAnimation);
        }
    }

    public MediaChooseHelper(FragmentActivity fragmentActivity, MediaChooseViewModel2 mediaChooseViewModel2, MediaChooseParameters mediaChooseParameters, MixMediaChooseFragment2 mixMediaChooseFragment2, MediaChooseDialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = fragmentActivity;
        this.b = mediaChooseViewModel2;
        this.c = mediaChooseParameters;
        this.d = mixMediaChooseFragment2;
        this.e = dialogFragment;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 457));
    }
}
