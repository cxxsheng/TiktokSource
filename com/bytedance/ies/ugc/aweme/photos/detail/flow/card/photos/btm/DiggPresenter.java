package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm;

import X.AbstractC1068610do0;
import X.C1069460dpN;
import X.C1070920drj;
import X.C1075100dyT;
import X.C1075160dyZ;
import X.C21629419e5;
import X.C2277108pK;
import X.C2401111IsM;
import X.InterfaceC1068150dnG;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.repo.CardActRepository;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class DiggPresenter extends AbstractC1068610do0 implements Disposable {
    public View j;
    public DuxImageView k;
    public DuxTextView l;
    public boolean o;
    public int p;
    public long q;
    public boolean r;
    public final /* synthetic */ C1075160dyZ i = new C1075160dyZ();

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7742m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1070920drj.class), new ALambdaS855S0100000_24(this, 38), null);
    public final OwnerViewModelLazy n = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 39), null);

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.i.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.i.isDisposed();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        dispose();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        LJJJJL();
        ((C1070920drj) this.f7742m.getValue()).b.LJFF(getOwner(), new C2277108pK(new ALambdaS888S0100000_4(this, 97)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJII = LJJII(R.id.pk__res_0x7f0a67d7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS18S0200000_4(viewLJJII, this, 55));
        this.j = viewLJJII;
        this.k = (DuxImageView) LJJII(R.id.m8i);
        this.l = (DuxTextView) LJJII(R.id._2ks_res_0x7f0ab9be);
    }

    public final void LJJJJL() {
        long diggCount;
        Aweme awemeLJJJI = LJJJI();
        this.p = awemeLJJJI.getUserDigg();
        AwemeStatistics statistics = awemeLJJJI.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.q = diggCount;
        boolean z = true;
        if (this.p != 1) {
            z = false;
        }
        LJJJJJL(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 13) {
            return;
        }
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0 && Intrinsics.areEqual(str, LJJJI().getAid())) {
            LJJJJL();
        }
    }

    public final void LJJJJIZL(boolean z) {
        boolean z2;
        Aweme awemeLJJJI = LJJJI();
        boolean z3 = true;
        if (awemeLJJJI.getUserDigg() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.r) {
            if (z2) {
                if (!awemeLJJJI.isCanPlay() || awemeLJJJI.isDelete() || PrivacyPermissionService.LIZIZ.LIZ(awemeLJJJI)) {
                    return;
                }
                LJJJJJL(true);
                LJJJJI(1, z);
                return;
            }
        } else if (!z2) {
            LJJJJJL(false);
            LJJJJI(0, false);
            return;
        }
        if (awemeLJJJI.getUserDigg() != 1) {
            z3 = false;
        }
        this.r = z3;
        LJJJJJL(z3);
    }

    public final void LJJJJJL(boolean z) {
        long j;
        boolean z2;
        int i;
        boolean z3;
        this.r = z;
        DuxImageView duxImageView = this.k;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            duxImageView = null;
        }
        duxImageView.setSelected(z);
        if (z) {
            j = this.q;
            if (this.p == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j++;
            }
        } else {
            j = this.q;
            if (this.p == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                j--;
            }
        }
        DuxTextView duxTextView2 = this.l;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
            duxTextView2 = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS855S0100000_24(this, 40)));
        if (this.r) {
            i = R.string.__res_0x7f11842a;
        } else {
            i = R.string.__res_0x7f118432;
        }
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.l;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCount");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        view.setContentDescription(context.getString(i, objArr));
    }

    public final void LJJJJI(int i, boolean z) {
        String str;
        String str2;
        this.o = true;
        Disposable disposableLIZ = CardActRepository.Companion.LIZ(getContext(), new C1075100dyT(LJJIJL().getEventType(), LJJJI(), i), new ALambdaS126S0101000_24(this, i, 0), new ALambdaS908S0100000_24(this, 26));
        Intrinsics.checkNotNullParameter(disposableLIZ, "<this>");
        C1075160dyZ c1075160dyZ = this.i;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableLIZ);
        Aweme awemeLJJJI = LJJJI();
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        if (i == 1) {
            str = "like";
        } else {
            str = "like_cancel";
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(str);
        likeVideoEvent.LJJJJIZL(awemeLJJJI);
        String eventType = slidesDetailParamsLJJIJL.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        likeVideoEvent.LIZJ = eventType;
        String str3 = "click_double_like";
        if (z) {
            str2 = "click_double_like";
        } else {
            str2 = "click_like";
        }
        likeVideoEvent.LJJLIIIJ = str2;
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(awemeLJJJI, slidesDetailParamsLJJIJL.getEventType(), str, new ALambdaS961S0100000_24(likeVideoEvent, 1));
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClick");
            view = null;
        }
        EventTrackingUtils.mergeBtmReportParams(likeVideoEvent, "c993151.d326445", view);
        likeVideoEvent.LJIJJ(LJJIL(), new String[0]);
        likeVideoEvent.post();
        if (!z) {
            if (i == 1) {
                str3 = "click_single_like";
            } else {
                str3 = "click_cancel_like";
            }
        }
        C1069460dpN c1069460dpN = (C1069460dpN) this.n.getValue();
        c1069460dpN.getClass();
        c1069460dpN.c.setValue(str3);
    }
}
