package com.ss.android.ugc.aweme.bigcard.mate.multiuser;

import X.AbstractC21647719h2;
import X.C08CP;
import X.C08CQ;
import X.C0XNL;
import X.C1163980gHp;
import X.C1363970lUO;
import X.C14HE;
import X.C19311410a5;
import X.C19344310fO;
import X.C19344610fR;
import X.C19357610hX;
import X.C19377810kn;
import X.C556160Lkp;
import X.C565630M0g;
import X.C920003bv;
import X.InterfaceC1675930tbY;
import X.RunnableC19344410fP;
import X.RunnableC838420Wo1;
import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.bigcard.experiment.FeedRecommendUserCardInsertSettings;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateMultiUserPagerView extends FrameLayout implements InterfaceC1675930tbY {
    public final Context a;
    public final FeedSwipeGuideView b;
    public final RecyclerView c;
    public final DuxButton d;
    public Aweme e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final FamiliarFeedMateListProvider i;
    public final RelationItemViewMobParams j;
    public final TransmitHandler k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC19344410fP f8691m;
    public final Lazy n;
    public final List<Function0<Unit>> o;
    public final C19344310fO p;
    public final Lazy q;
    public final String r;

    @Override // X.InterfaceC1675930tbY
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1675930tbY
    public final void W0(int i) {
    }

    @Override // X.InterfaceC1675930tbY
    public int getAwemeType() {
        return 4021;
    }

    @Override // X.InterfaceC1675930tbY
    public int getViewHolderType() {
        return 4;
    }

    @Override // X.InterfaceC1675930tbY
    public void setContext(C1163980gHp cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
    }

    @Override // X.InterfaceC1675930tbY
    public final void unBind() {
    }

    @Override // android.view.View, X.InterfaceC1675930tbY
    public String getTag() {
        return this.r;
    }

    @Override // X.InterfaceC1675930tbY
    public final void Y0() {
        this.h = false;
        this.f = false;
    }

    private final int getScreenHeight() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final AbstractC21647719h2 getStateManager() {
        return (AbstractC21647719h2) this.n.getValue();
    }

    public final int getBottomTabHeight() {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context = this.a;
        c14he.getClass();
        return C14HE.LJFF(context);
    }

    @Override // X.InterfaceC1675930tbY
    public String getMusicURL() {
        return RelationService.INSTANCE.abService().LJIILLIIL(getAwemeUniqueKey());
    }

    @Override // X.InterfaceC1675930tbY
    public final void X0() {
        if (!this.h) {
            this.h = true;
            this.f = true;
            this.k.postDelayed(this.f8691m, 500L);
        }
    }

    @Override // X.InterfaceC1675930tbY, X.InterfaceC19352610gj
    public String getAwemeUniqueKey() {
        HashMap<String, String> mobParams;
        String str;
        Aweme aweme = this.e;
        if (aweme == null || (mobParams = aweme.getMobParams()) == null || (str = mobParams.get("rec_user_large_card_unique_key")) == null) {
            return "";
        }
        return str;
    }

    public final int getBottomSpaceHeight() {
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id.bottom_space);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    public final int getDecorationOffset() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final boolean getNeedGuide() {
        HashMap<String, String> mobParams;
        String str;
        Aweme aweme = this.e;
        if (aweme == null || (mobParams = aweme.getMobParams()) == null || (str = mobParams.get("mate_need_guide")) == null || !Boolean.parseBoolean(str)) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        Collection<User> collection;
        if (!this.f || (collection = this.p.mItems) == null) {
            return;
        }
        QmiHandler.removeCallbacks2(this.k, this.f8691m);
        for (User user : collection) {
            FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
            if (!FamiliarFeedMateListProvider.LJI(user)) {
                LJII(user.getUid());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (((java.util.ArrayList) r1).size() == 2) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemCount() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider r0 = r5.i
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository r0 = (com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository) r0
            boolean r0 = r0.LIZLLL()
            r3 = 2
            r4 = 1
            if (r0 != 0) goto L3f
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider r0 = r5.i
            r0.getClass()
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r1 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZJ
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 == r4) goto L33
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider r0 = r5.i
            r0.getClass()
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 != r3) goto L3f
        L33:
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider r0 = r5.i
            r0.getClass()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r3 = r1.size()
        L3e:
            return r3
        L3f:
            r0 = 3
            int r1 = r5.LJ(r0)
            r0 = 185(0xb9, float:2.59E-43)
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r1 = r1 + r0
            int r0 = r5.getScreenHeight()
            if (r1 >= r0) goto L60
            r3 = 3
            return r3
        L60:
            int r1 = r5.LJ(r3)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r1 = r1 + r0
            int r0 = r5.getScreenHeight()
            if (r1 < r0) goto L3e
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView.getItemCount():int");
    }

    public final void LIZJ() {
        int iRoundToInt;
        int iRoundToInt2;
        int screenWidth = UIUtils.getScreenWidth(this.a);
        if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 440, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 390, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else if (screenWidth > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 334, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 310, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            iRoundToInt2 = screenWidth - iRoundToInt;
        }
        int iLJ = LJ(getItemCount());
        RecyclerView recyclerView = this.c;
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.width = iRoundToInt2;
        layoutParams.height = iLJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        DuxButton duxButton = this.d;
        ViewGroup.LayoutParams layoutParams2 = duxButton.getLayoutParams();
        layoutParams2.width = iRoundToInt2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton, layoutParams2);
    }

    public final void LJII(final String str) {
        if (str == null) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView$swapNextUser$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List<T> list;
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) this.this$0.i.LJ(1));
                if (objFirstOrNull != null) {
                    this.this$0.LJI(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull));
                }
                C19344310fO c19344310fO = this.this$0.p;
                String str2 = str;
                if (str2 == null) {
                    c19344310fO.getClass();
                } else {
                    int iLLLLZIL = c19344310fO.LLLLZIL(str2);
                    if (iLLLLZIL != -1 && (list = c19344310fO.mItems) != 0) {
                        try {
                            if (objFirstOrNull != null) {
                                list.remove(iLLLLZIL);
                                c19344310fO.notifyItemRemoved(iLLLLZIL);
                                list.add(iLLLLZIL, objFirstOrNull);
                                c19344310fO.notifyItemInserted(iLLLLZIL);
                            } else {
                                list.remove(iLLLLZIL);
                                if (list.size() != 0) {
                                    c19344310fO.notifyItemRemoved(iLLLLZIL);
                                } else {
                                    EventBusWrapper.post(new C19377810kn(1, "", AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1175a3), c19344310fO.y.LJIIIIZZ, c19344310fO.z));
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.mat31", "swaus", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("FeedRecommendMultiUserAdapter", e.getStackTrace().toString());
                        }
                    }
                }
                MateMultiUserPagerView mateMultiUserPagerView = this.this$0;
                DuxButton duxButton = mateMultiUserPagerView.d;
                if (duxButton != null) {
                    int i = 0;
                    if (!mateMultiUserPagerView.i.LJFF(false)) {
                        i = 4;
                    }
                    duxButton.setVisibility(i);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1675930tbY
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LIZJ();
        FeedSwipeGuideView feedSwipeGuideView = this.b;
        if (feedSwipeGuideView != null) {
            TimonTransmit.android_view_View_post(feedSwipeGuideView, new RunnableC838420Wo1(this, feedSwipeGuideView));
        }
    }

    public final boolean LIZLLL(String str) {
        if (str != null && str.length() != 0 && this.p.LLLLZIL(str) != -1) {
            return true;
        }
        return false;
    }

    public final int LJ(int i) {
        return i * ((getDecorationOffset() * 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 148.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void LJI(List<? extends User> list) {
        ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38((List) list, (List<? extends User>) this, (MateMultiUserPagerView) 4);
        if (this.g) {
            aLambdaS563S0200000_38.invoke();
        } else {
            ((ArrayList) this.o).add(aLambdaS563S0200000_38);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollowUnMateEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (!LIZLLL(uid)) {
            return;
        }
        LJII(uid);
    }

    @Override // X.InterfaceC1675930tbY
    public final void Z0(Boolean bool) {
        FragmentActivity fragmentActivity;
        this.g = false;
        if (!SettingsManager.getInstance().getBooleanValue("fix_multi_mate_swipe_switch", true)) {
            Context context = this.a;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).Ol1("", true);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.mat13", "com_ss_android_ugc_aweme_bigcard_mate_multiuser_MateMultiUserPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1675930tbY
    public final void bind(Aweme aweme) {
        User author;
        int i;
        this.e = aweme;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        int i2 = 0;
        if (author == null) {
            List listLJ = this.i.LJ(getItemCount());
            if (((ArrayList) listLJ).isEmpty()) {
                EventBusWrapper.post(new C19377810kn(1, "", "", null, getAwemeUniqueKey()));
            } else {
                this.p.setData(listLJ);
                if (aweme != null) {
                    aweme.setAuthor((User) CollectionsKt___CollectionsKt.first(listLJ));
                }
                LJI(listLJ);
                DuxButton duxButton = this.d;
                if (duxButton != null) {
                    if (!this.i.LJFF(false)) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    duxButton.setVisibility(i);
                }
                ((ArrayList) this.o).add(AFLambdaS336S0000000_38.get$arr$(58));
            }
        }
        FeedSwipeGuideView feedSwipeGuideView = this.b;
        if (feedSwipeGuideView != null) {
            if (!getNeedGuide()) {
                i2 = 8;
            }
            feedSwipeGuideView.setVisibility(i2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApplyMateEvent(ApplyMateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<C19311410a5> listLIZ = event.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZ) {
            if (LIZLLL(((C19311410a5) obj).LIZLLL())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJII(((C19311410a5) it.next()).LIZLLL());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC21647719h2 stateManager = getStateManager();
        if (stateManager != null) {
            stateManager.Ol1("MateMultiUserPagerView#onInterceptTouchEvent", false);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.mat13", "com_ss_android_ugc_aweme_bigcard_mate_multiuser_MateMultiUserPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1675930tbY
    public final void onViewHolderSelected(int i) {
        FragmentActivity fragmentActivity;
        this.g = true;
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        ((ArrayList) this.o).clear();
        if (!SettingsManager.getInstance().getBooleanValue("fix_multi_mate_swipe_switch", true)) {
            Context context = this.a;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).Ol1("", false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.10fP] */
    public MateMultiUserPagerView(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cbf, this);
        FeedSwipeGuideView feedSwipeGuideView = (FeedSwipeGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlw);
        this.b = feedSwipeGuideView;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vl0);
        this.c = recyclerView;
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlj);
        this.d = duxButton;
        this.f = true;
        this.i = FamiliarFeedMateListProvider.LIZ;
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "homepage_familiar";
        builder.LJJ = 53;
        builder.LJIIJ = 2403;
        builder.LJIILLIIL = 12;
        builder.LJJI = "big_card";
        RelationItemViewMobParams relationItemViewMobParams = new RelationItemViewMobParams(builder);
        this.j = relationItemViewMobParams;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MateMultiUserPagerView_<init>_handler");
        this.k = transmitHandler;
        this.l = new LinkedHashSet();
        this.f8691m = new Runnable() { // from class: X.10fP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String uid;
                MateMultiUserPagerView mateMultiUserPagerView = this.a;
                Collection<User> collection = mateMultiUserPagerView.p.mItems;
                if (collection != null) {
                    for (User user : collection) {
                        if (user != null && (uid = user.getUid()) != null) {
                            FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
                            if (!FamiliarFeedMateListProvider.LJI(user)) {
                                mateMultiUserPagerView.LJII(uid);
                            }
                        }
                    }
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 265));
        this.o = new ArrayList();
        C19344310fO c19344310fO = new C19344310fO(context, relationItemViewMobParams, getAwemeUniqueKey(), new MateMultiUserPagerView$mAdapter$1(this), new ALambdaS869S0100000_38(this, 51));
        c19344310fO.setShowFooter(false);
        this.p = c19344310fO;
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 264));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(FeedRecommendUserCardInsertSettings.LIZ());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.loadBitmap(new C19344610fR() { // from class: X.10fQ
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap == null) {
                    return;
                }
                this.a.setBackground(new BitmapDrawable(this.a.getResources(), bitmap));
            }
        });
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView$initView$2$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        recyclerView.setAdapter(c19344310fO);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0WUf
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, this.a.getDecorationOffset(), 0, this.a.getDecorationOffset());
            }
        });
        recyclerView.setItemAnimator(new C1363970lUO());
        recyclerView.setNestedScrollingEnabled(false);
        LIZJ();
        if (feedSwipeGuideView != null) {
            TimonTransmit.android_view_View_post(feedSwipeGuideView, new RunnableC838420Wo1(this, feedSwipeGuideView));
            feedSwipeGuideView.LIZ();
        }
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS75S0100000_38(this, 3));
        }
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 85));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS175S0100000_38(this, 11));
        iUserService.LJJJJZI(new AObjectS175S0100000_38(this, 12));
        iUserService.LJIJI(c08cqLIZ, new AObjectS175S0100000_38(this, 13));
        this.r = "NewFriendMultiUserPagerView";
    }
}
