package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal;

import X.C0XNL;
import X.C100K;
import X.C105J;
import X.C1918960zvX;
import X.C192315105m;
import X.C19320510bY;
import X.C19323110by;
import X.C19325210cJ;
import X.C19345910fe;
import X.C19357210hT;
import X.C19357310hU;
import X.C19358110hc;
import X.C19360110hw;
import X.C19362110iG;
import X.C19362210iH;
import X.C19362310iI;
import X.C19368510jI;
import X.C19373010k1;
import X.C19391710n2;
import X.C817760Vvn;
import X.InterfaceC19367210j5;
import X.InterfaceC19371610jn;
import X.InterfaceC19372810jz;
import X.InterfaceC19373110k2;
import X.InterfaceC19374710kI;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.FontStyleStruct;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendReasonStylePositionStruct;
import com.ss.ugc.aweme.RecommendReasonStyleStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RecUserMateCardView extends AbsRecUserItemView<RecUserUser> {
    public final View e;
    public final View f;
    public final TextView g;
    public final TextView h;
    public final C19323110by i;
    public RecUserUser j;
    public final RelationItemViewMobParams k;
    public C19362110iG l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11948m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    private final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> getAddMateComponent() {
        return (InterfaceC19374710kI) this.o.getValue();
    }

    private final InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> getAvatarComponent() {
        return (InterfaceC19374710kI) this.n.getValue();
    }

    private final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> getDislikeComponent() {
        return (InterfaceC19374710kI) this.p.getValue();
    }

    private final C105J getMateCardStyleParam() {
        return getRecUserContext().b.LJ.LJIILJJIL;
    }

    public final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.i.getValue();
    }

    public final C19368510jI getUserComponentContext() {
        return (C19368510jI) this.f11948m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        RecUserUser recUserUser = this.j;
        if (recUserUser != null && this.k.LJJIFFI.add(recUserUser.id())) {
            int i = this.k.LJJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewAttachToWindow: 上报展现，uid=");
            sb.append(recUserUser.getUid());
            C192315105m.LIZIZ(i, StringBuilderCache.release(sb));
            C19362310iI.LIZIZ.LJJIFFI().LIZ(LJ(recUserUser), AFLambdaS327S0000000_29.get$arr$(382));
            RecUserViewModel recUserViewModel = getRecUserViewModel();
            String uid = recUserUser.getUid();
            recUserViewModel.getClass();
            if (uid != null && !StringsKt__StringsKt.isBlank(uid)) {
                ((ArrayList) recUserViewModel.g).add(uid);
            }
        }
    }

    public final void LIZLLL(User user) {
        if (user == null) {
            return;
        }
        String strLIZIZ = UserNameUtils.LIZIZ(user, "");
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(strLIZIZ);
        }
        View view = this.f;
        if (view != null) {
            view.setContentDescription(strLIZIZ);
        }
    }

    public final C19357210hT LJ(RecUserUser recUserUser) {
        if (recUserUser != null) {
            return C19325210cJ.LIZJ(this.k, recUserUser, new ALambdaS511S0200000_38(this, recUserUser, 133));
        }
        return C19325210cJ.LIZLLL(this.k, AFLambdaS396S0000000_38.get$arr$(445));
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.rec97", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_RecUserMateCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RecUserMateCardView(X.C192285104i r8) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserMateCardView.<init>(X.104i):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K c100k) {
        RecommendReasonData recommendReasonData;
        List<RecommendReasonStyleStruct> list;
        RecommendReasonStylePositionStruct position;
        int start;
        int end;
        String color;
        RecUserUser data = (RecUserUser) c100k;
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = data;
        InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> avatarComponent = getAvatarComponent();
        if (avatarComponent != null) {
            avatarComponent.LIZIZ(new C1918960zvX(data));
        }
        InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> addMateComponent = getAddMateComponent();
        if (addMateComponent != null) {
            addMateComponent.LIZIZ(new C19360110hw(data));
        }
        InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> dislikeComponent = getDislikeComponent();
        if (dislikeComponent != null) {
            dislikeComponent.LIZIZ(new C19358110hc(data));
        }
        TextView textView = this.h;
        if (textView != null) {
            RecUserUser recUserUser = this.j;
            C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
            String strLJJIIJ = c19391710n2.LJJIIJ(recUserUser);
            c19391710n2.LJIJJ().LIZ();
            if (!TextUtils.equals("可能是你朋友", strLJJIIJ) && recUserUser != null && (recommendReasonData = recUserUser.getRecommendReasonData()) != null && (list = recommendReasonData.style) != null && list.size() != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJJIIJ);
                for (RecommendReasonStyleStruct recommendReasonStyleStruct : list) {
                    if (recommendReasonStyleStruct != null && (position = recommendReasonStyleStruct.getPosition()) != null && (start = position.getStart()) < (end = position.getEnd()) && start >= 0 && end <= strLJJIIJ.length()) {
                        try {
                            FontStyleStruct font = recommendReasonStyleStruct.getFont();
                            if (font != null) {
                                color = font.getColor();
                            } else {
                                color = null;
                            }
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color)), start, end, 33);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.rec97", "grep11rec2rea3", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                }
                strLJJIIJ = spannableStringBuilder;
            }
            textView.setText(strLJJIIJ);
        }
        LIZLLL(this.j);
        LifecycleOwner lifecycleOwner = getRecUserContext().c;
        if (lifecycleOwner != null) {
            getRecUserViewModel().getClass();
            this.l = new C19362110iG(lifecycleOwner, new C19362210iH(C817760Vvn.LJFF(R.string.__res_0x7f1184be), null), null, new ALambdaS511S0200000_38(this, data, 131), new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserMateCardView$bindSnackBarInfo$1$2
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj, List<? extends String> list2) {
                    C100K c100k2;
                    int iIntValue = num.intValue();
                    this.this$0.getRecUserViewModel().b = null;
                    RecUserMateCardView recUserMateCardView = this.this$0;
                    recUserMateCardView.getClass();
                    if ((obj instanceof C100K) && (c100k2 = (C100K) obj) != null) {
                        recUserMateCardView.getRecUserViewModel().Yk1(iIntValue, c100k2);
                        Function1<Pair<Integer, Integer>, Unit> revertListener = recUserMateCardView.getRevertListener();
                        if (revertListener != null) {
                            revertListener.invoke(new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(recUserMateCardView.getMeasuredHeight())));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, AFLambdaS336S0000000_38.get$arr$(626), new C19320510bY(Integer.valueOf(data.getImprOrder()), data, null, null));
        }
    }
}
