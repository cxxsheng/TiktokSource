package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1321470kNq;
import X.C14H4;
import X.C2125008Eb;
import X.C784110Uic;
import X.C816770VuC;
import X.InterfaceC1659530tB6;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS127S0100000_40;
import Y.AUListenerS211S0200000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedLiveReserveNoTimePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.api.LiveNotice;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedLiveReserveNoTimePresenter extends C14H4 {
    public static final Lazy<ArrayList<Long>> Q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(420));
    public final String L = "live_appointment";
    public final Lazy M = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(820));
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(313));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10038O = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(312));
    public final Lazy P = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(311));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        String aid;
        View viewLJJJZ;
        String aid2;
        if (C2125008Eb.LIZ(LJJIJLIJ())) {
            return;
        }
        int i = LJJJLIIL().getInt(this.f4149t, 0);
        Set<String> stringSet = LJJJLIIL().getStringSet(this.u, SetsKt__SetsKt.emptySet());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (!stringSet.contains(aid) && (viewLJJJZ = LJJJZ()) != null && viewLJJJZ.getVisibility() == 0) {
            int i2 = i + 1;
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 == null || (aid2 = awemeLJJIJLIJ2.getAid()) == null) {
                aid2 = "";
            }
            stringSet.add(aid2);
            LJJJLIIL().storeStringSet(this.u, stringSet);
            if (i2 == ((Number) this.f10038O.getValue()).intValue()) {
                LJJJLIIL().storeInt(this.f4149t, 0);
                LJJJLIIL().storeLong(this.v, System.currentTimeMillis());
                LJJJLIIL().storeStringSet(this.u, SetsKt__SetsKt.emptySet());
                return;
            }
            LJJJLIIL().storeInt(this.f4149t, i2);
        }
    }

    public final void LJJLIIIJILLIZJL() {
        long j;
        long j2;
        String aid;
        Long lSafeToLong;
        User author;
        String uid;
        long j3;
        User author2;
        String uid2;
        long jLongValue = 0;
        if (C2125008Eb.LIZ(LJJIJLIJ())) {
            if (this.E == null) {
                LiveNotice liveNotice = (LiveNotice) this.M.getValue();
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (author2 = awemeLJJIJLIJ.getAuthor()) != null && (uid2 = author2.getUid()) != null) {
                    j3 = Long.parseLong(uid2);
                } else {
                    j3 = 0;
                }
                LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
                if (liveAppointmentDetailLJJL != null) {
                    jLongValue = liveAppointmentDetailLJJL.lastStartTime;
                }
                this.E = liveNotice.checkNoTimeReserveNums(j3, jLongValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 107), 43), new AConsumerS127S0100000_40((Function1) new ALambdaS888S0100000_4(this, 225), 43));
            }
        } else if (this.E == null) {
            LiveNotice liveNotice2 = (LiveNotice) this.M.getValue();
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null && (uid = author.getUid()) != null) {
                j = Long.parseLong(uid);
            } else {
                j = 0;
            }
            LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
            if (liveAppointmentDetailLJJL2 != null) {
                j2 = liveAppointmentDetailLJJL2.lastStartTime;
            } else {
                j2 = 0;
            }
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (aid = awemeLJJIJLIJ3.getAid()) != null && (lSafeToLong = ExtKt.safeToLong(aid)) != null) {
                jLongValue = lSafeToLong.longValue();
            }
            this.E = liveNotice2.subscribeNoTime(j, j2, jLongValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 108), 43), new AConsumerS127S0100000_40((Function1) new ALambdaS888S0100000_4(this, 226), 43));
        }
        LJJLI(true);
        LJJLIIIIJ();
    }

    @Override // X.C14H4, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJJJI(fragment);
        if (shouldShow(LJJIZ()) && ((Number) this.N.getValue()).intValue() == this.B && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.p) != null) {
            qLiveData.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.14H5
                @Override // X.AbstractC1321470kNq
                public final void LIZ(String data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    View viewLJJJZ = this.a.LJJJZ();
                    if (viewLJJJZ != null && viewLJJJZ.getVisibility() == 0) {
                        return;
                    }
                    LiveAppointmentDetail liveAppointmentDetailLJJL = this.a.LJJL();
                    if ((liveAppointmentDetailLJJL != null && liveAppointmentDetailLJJL.status == 1) || this.a.LJJIJLIJ() == null) {
                        return;
                    }
                    FeedLiveReserveNoTimePresenter feedLiveReserveNoTimePresenter = this.a;
                    C816770VuC.LIZLLL(feedLiveReserveNoTimePresenter, feedLiveReserveNoTimePresenter.LJJIZ());
                }
            });
        }
    }

    @Override // X.C14H4, X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        View viewLJJJZ;
        if (i == 0 && (viewLJJJZ = LJJJZ()) != null && viewLJJJZ.getVisibility() == 8) {
            View viewLJJJZ2 = LJJJZ();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(this.w);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(viewLJJJZ2, this, 14));
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ih2);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
            LJJLI(false);
            LJJLIIIJ(false);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) throws Resources.NotFoundException {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Activity activityP;
        Aweme awemeLJJIJLIJ;
        Resources resources;
        View view = (View) this.G.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.H.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textViewLJJJLL = LJJJLL();
        if (textViewLJJJLL != null) {
            textViewLJJJLL.setVisibility(0);
        }
        String string = null;
        Long lValueOf = null;
        string = null;
        String string2 = null;
        string = null;
        string = null;
        if (C2125008Eb.LIZ(LJJIJLIJ()) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && awemeLJJIJLIJ.liveAppointmentReserveNums > 0) {
            TextView textViewLJJJLL2 = LJJJLL();
            if (textViewLJJJLL2 != null) {
                Context contextP = LJJIZ().mFeedContext.getContextP();
                if (contextP != null && (resources = contextP.getResources()) != null) {
                    Object[] objArr = new Object[1];
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        lValueOf = Long.valueOf(awemeLJJIJLIJ2.liveAppointmentReserveNums);
                    }
                    objArr[0] = lValueOf;
                    string2 = resources.getString(R.string.__res_0x7f111c76, objArr);
                }
                textViewLJJJLL2.setText(string2);
            }
        } else {
            TextView textViewLJJJLL3 = LJJJLL();
            if (textViewLJJJLL3 != null) {
                VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                if (videoItemParamsLJJIZ != null && (interfaceC1659530tB6 = videoItemParamsLJJIZ.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
                    string = activityP.getString(R.string.__res_0x7f111bfb);
                }
                textViewLJJJLL3.setText(string);
            }
        }
        View viewLJJJZ = LJJJZ();
        if (viewLJJJZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJZ, new ACListenerS42S0100000_4(this, 278));
        }
        if (((Number) this.N.getValue()).intValue() == this.C) {
            C816770VuC.LIZLLL(this, LJJIZ());
        } else {
            C816770VuC.LIZJ(this, 8);
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        long j;
        Boolean boolValueOf;
        List<InteractStickerStruct> interactStickerStructs;
        boolean z;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        Integer numLIZ = this.q.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, numLIZ, eventType, this.L) || LJJL() == null) {
            return false;
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
        if (liveAppointmentDetailLJJL != null) {
            j = liveAppointmentDetailLJJL.type;
        } else {
            j = 0;
        }
        if (j != this.A) {
            return false;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Long l = null;
        if (awemeLJJIJLIJ != null && (interactStickerStructs = awemeLJJIJLIJ.getInteractStickerStructs()) != null) {
            if ((interactStickerStructs instanceof Collection) && interactStickerStructs.isEmpty()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } else {
                Iterator<T> it = interactStickerStructs.iterator();
                while (it.hasNext()) {
                    if (((InteractStickerStruct) it.next()).getType() == 11) {
                        z = true;
                        break;
                    }
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        if (C2125008Eb.LIZ(LJJIJLIJ())) {
            return true;
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
        if (liveAppointmentDetailLJJL2 != null && liveAppointmentDetailLJJL2.status == 1) {
            return false;
        }
        if (System.currentTimeMillis() - LJJJLIIL().getLong(this.v, 0L) < UnitUtils.day2Mill(((Number) this.P.getValue()).intValue())) {
            return false;
        }
        ArrayList<Long> value = Q.getValue();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        }
        if (CollectionsKt___CollectionsKt.contains(value, l)) {
            return false;
        }
        return true;
    }
}
