package com.ss.android.ugc.aweme.familiar.notice.service;

import X.C00DM;
import X.C00DP;
import X.C00DR;
import X.C1023880cdr;
import X.C1024100ceD;
import X.C1024180ceL;
import X.C1024190ceM;
import X.C1024200ceN;
import X.C1024450cem;
import X.C158P;
import X.C19362310iI;
import X.C1D3Y;
import X.C1D4M;
import X.C1D4O;
import X.C20286214Jd;
import X.C216700lm;
import X.C2253971D3w;
import X.C2253981D3x;
import X.InterfaceC1024860cfR;
import X.InterfaceC2253951D3u;
import X.InterfaceC2254221D4v;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.familiar.notice.component.FamiliarCornerComponent;
import com.ss.android.ugc.aweme.familiar.notice.component.FamiliarDotTopComponent;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public final class FamiliarDotServiceImpl implements C158P, IAccountService.ILoginOrLogoutListener {
    public static final FamiliarDotServiceImpl a;
    public static final /* synthetic */ KProperty<Object>[] b;
    public static final Lazy c;
    public static List<String> d;
    public static final C1024180ceL e;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FamiliarDotServiceImpl";
    }

    @Override // X.C158P
    public final boolean LJIILL() {
        boolean z = C216700lm.LIZ;
        return C216700lm.LIZ;
    }

    @Override // X.C158P
    public final FamiliarDotType LJIILLIIL() {
        return C1D3Y.LIZ();
    }

    @Override // X.C158P
    public final boolean LJIJJ() {
        C20286214Jd.LIZ.getClass();
        return C20286214Jd.LIZLLL;
    }

    @Override // X.C158P
    public final String LJIILJJIL() {
        return e.LIZ(this, b[0]);
    }

    @Override // X.C158P
    public final long LIZJ() {
        C1D4O c1d4o = C1D4O.LIZ;
        c1d4o.getClass();
        return C1D4O.LIZJ.LIZ(c1d4o, C1D4O.LIZIZ[0]);
    }

    @Override // X.C158P
    public final String LIZLLL() {
        if (C1023880cdr.LIZ()) {
            return CollectionsKt___CollectionsKt.joinToString$default(d, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return null;
    }

    @Override // X.C158P
    public final long LJIIIZ() {
        C1D4O c1d4o = C1D4O.LIZ;
        c1d4o.getClass();
        return C1D4O.LIZLLL.LIZ(c1d4o, C1D4O.LIZIZ[1]);
    }

    @Override // X.C158P
    public final long LJIIJ() {
        C1D4O c1d4o = C1D4O.LIZ;
        c1d4o.getClass();
        return C1D4O.LJ.LIZ(c1d4o, C1D4O.LIZIZ[2]);
    }

    @Override // X.C158P
    public final String LJIILIIL() {
        String string = ((Keva) c.getValue()).getString("notice_api_log_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C158P
    public final List<BaseComponent<ViewModel>> LJIJI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FamiliarCornerComponent());
        if (BaseMainPageExperimentHelper.LIZ()) {
            arrayList.add(new FamiliarDotTopComponent());
        }
        return arrayList;
    }

    @Override // X.C158P
    public final InterfaceC2253951D3u LJIJJLI() {
        if (BaseMainPageExperimentHelper.LIZIZ()) {
            return C2253971D3w.a;
        }
        if (BaseMainPageExperimentHelper.LIZ()) {
            return C2253981D3x.a;
        }
        return null;
    }

    @Override // X.C158P
    public final boolean LJIJ() {
        if (ABManager.getInstance().getBooleanValue(true, "show_familiar_new_friend_number_outside", 31744, false) && C19362310iI.LIZIZ.LJIIIIZZ() && FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            return true;
        }
        return false;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarDotServiceImpl.class, "familiarCountCtx", "getFamiliarCountCtx()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        b = new KProperty[]{mutablePropertyReference1Impl};
        FamiliarDotServiceImpl familiarDotServiceImpl = new FamiliarDotServiceImpl();
        a = familiarDotServiceImpl;
        c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS346S0000000_48.get$arr$(136));
        d = new ArrayList();
        AccountService.LIZLLL().addLoginOrLogoutListener(familiarDotServiceImpl);
        e = new C1024180ceL(10, "familiar_count_context", true);
    }

    @Override // X.C158P
    public final boolean LJII() {
        List listLJFF = FTPortraitBuildManager.LJFF();
        boolean z = false;
        if (!(listLJFF instanceof Collection) || !listLJFF.isEmpty()) {
            Iterator it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1024860cfR interfaceC1024860cfR = (InterfaceC1024860cfR) it.next();
                if ((interfaceC1024860cfR instanceof InterfaceC2254221D4v) && ((InterfaceC2254221D4v) interfaceC1024860cfR).LIZJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dot request downgrade: ");
                    sb.append(interfaceC1024860cfR.getTag());
                    C1024100ceD.LIZ(StringBuilderCache.release(sb));
                    z = true;
                    break;
                }
            }
        }
        C1024100ceD.LIZ("isFTDotRequestDowngrade = " + z);
        return z;
    }

    @Override // X.C158P
    public final void LJIIJJI(String str) {
        if (str == null) {
            str = "";
        }
        e.LIZIZ(this, b[0], str);
    }

    @Override // X.C158P
    public final InterfaceC2253951D3u LJIIZILJ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return C2253981D3x.a;
        }
        return C2253971D3w.a;
    }

    @Override // X.C158P
    public final void LJFF(String str) {
        Keva keva = (Keva) c.getValue();
        if (str == null) {
            str = "";
        }
        keva.storeString("notice_api_log_id", str);
    }

    @Override // X.C158P
    public final void LJIL(final Integer num) {
        FamiliarDotNoticeSettingManager familiarDotNoticeSettingManager = FamiliarDotNoticeSettingManager.LIZ;
        familiarDotNoticeSettingManager.getClass();
        if (num != null) {
            num.intValue();
            FamiliarDotNoticeSettingManager.LIZJ.LIZIZ(familiarDotNoticeSettingManager, FamiliarDotNoticeSettingManager.LIZIZ[0], num.intValue());
            final int iIncrementAndGet = FamiliarDotNoticeSettingManager.LIZLLL.incrementAndGet();
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0UxV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (iIncrementAndGet != FamiliarDotNoticeSettingManager.LIZLLL.get()) {
                        return;
                    }
                    Integer num2 = num;
                    int value = FamiliarDotNoticeSettingManager.State.CLOSE.getValue();
                    if (num2 != null && num2.intValue() == value) {
                        Iterator<InterfaceC793350UxW> it = FamiliarDotNoticeSettingManager.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ();
                        }
                        return;
                    }
                    int value2 = FamiliarDotNoticeSettingManager.State.OPEN.getValue();
                    if (num2 != null && num2.intValue() == value2) {
                        Iterator<InterfaceC793350UxW> it2 = FamiliarDotNoticeSettingManager.LJ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZ();
                        }
                    }
                }
            });
        }
    }

    @Override // X.C158P
    public final Long LJI(int i) {
        FamiliarUnreadAvatarRequestHelper familiarUnreadAvatarRequestHelper = FamiliarUnreadAvatarRequestHelper.LIZ;
        familiarUnreadAvatarRequestHelper.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "ignore_invalid_exit_familiar_time_exp", 31744, false) && !StoryExpManager.LIZ()) {
            C1024200ceN c1024200ceN = FamiliarUnreadAvatarRequestHelper.LJIIIIZZ;
            KProperty<?>[] kPropertyArr = FamiliarUnreadAvatarRequestHelper.LIZIZ;
            if (c1024200ceN.LIZ(familiarUnreadAvatarRequestHelper, kPropertyArr[0]) != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLastValidLeaveTime ");
                sb.append(c1024200ceN.LIZ(familiarUnreadAvatarRequestHelper, kPropertyArr[0]));
                sb.append(", source ");
                sb.append(i);
                FamiliarUnreadAvatarRequestHelper.LJFF(StringBuilderCache.release(sb));
                return Long.valueOf(c1024200ceN.LIZ(familiarUnreadAvatarRequestHelper, kPropertyArr[0]));
            }
            return null;
        }
        return null;
    }

    @Override // X.C158P
    public final void LIZ(int i, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        C1024450cem.LJII = i;
        C1024450cem.LJIIIIZZ = logId;
    }

    @Override // X.C158P
    public final int LIZIZ(int i, boolean z) {
        C1D4M c1d4m = C1D4M.LIZ;
        c1d4m.getClass();
        if (i == 10) {
            return C00DP.LIZ;
        }
        if (i == 20) {
            return C00DR.LIZ;
        }
        if (i == 21) {
            return C00DM.LIZ;
        }
        C1024190ceM c1024190ceM = C1D4M.LIZJ;
        KProperty<?>[] kPropertyArr = C1D4M.LIZIZ;
        if (c1024190ceM.LIZ(c1d4m, kPropertyArr[0]) == 1) {
            return 1;
        }
        if (!z) {
            C1024200ceN c1024200ceN = C1D4M.LIZLLL;
            if (!DateUtils.isSameDay(c1024200ceN.LIZ(c1d4m, kPropertyArr[1])) && System.currentTimeMillis() - c1024200ceN.LIZ(c1d4m, kPropertyArr[1]) >= TimeUnit.HOURS.toMillis(8L)) {
                c1024190ceM.LIZIZ(c1d4m, kPropertyArr[0], 1);
                return c1024190ceM.LIZ(c1d4m, kPropertyArr[0]);
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (!z) {
            return;
        }
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        d = new ArrayList();
    }
}
