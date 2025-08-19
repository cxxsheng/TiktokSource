package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat;

import X.C03HE;
import X.C1847510y4I;
import X.C1849320y7D;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855920yHr;
import X.C1866710yZG;
import X.InterfaceC1855770yHc;
import Y.AObjectS173S0100000_36;
import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveChatEnterWhiteList;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class IncentiveMessageTabTopLogic extends BasicRipsLogic<C1847510y4I> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public volatile boolean incentiveChangeEventHasMobed;
    public boolean isLottieAnimShowing;
    public boolean mobGroupCanShow;
    public boolean mobPrivateCanShow;
    public boolean mobWalletCanShow;
    public final InterfaceC1855770yHc uidStore;

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IncentiveMessageTabTopLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final String getCommonResourcePathName() {
        String strLIZ;
        C1855920yHr c1855920yHrLJIILLIIL = C1855070yGU.LIZIZ.LJI().LJIILLIIL();
        if (c1855920yHrLJIILLIIL == null || (strLIZ = c1855920yHrLJIILLIIL.LIZ()) == null) {
            return "incentive_message_icon_lottie_anim_android";
        }
        return strLIZ;
    }

    public final boolean lottieAnmiCanshow() {
        C1855920yHr c1855920yHrLJIILLIIL = C1855070yGU.LIZIZ.LJI().LJIILLIIL();
        if (c1855920yHrLJIILLIIL == null || !c1855920yHrLJIILLIIL.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final int getShowType() {
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1855180yGf c1855180yGfLJIL = c1855070yGU.LJI().LJIL(false, false);
        if (c1855180yGfLJIL != null && c1855180yGfLJIL.LIZLLL()) {
            return 0;
        }
        C1855180yGf c1855180yGfLJIL2 = c1855070yGU.LJI().LJIL(true, false);
        if (c1855180yGfLJIL2 != null && c1855180yGfLJIL2.LIZLLL()) {
            return 0;
        }
        return 1;
    }

    public final boolean canShow() {
        boolean z;
        boolean zLJIILL;
        C1855180yGf c1855180yGfLJIL;
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1855180yGf c1855180yGfLJIL2 = c1855070yGU.LJI().LJIL(false, false);
        if (c1855180yGfLJIL2 != null && c1855180yGfLJIL2.LIZJ() && (c1855180yGfLJIL = c1855070yGU.LJI().LJIL(false, false)) != null && c1855180yGfLJIL.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (c1855070yGU.LIZJ().LIZIZ()) {
            zLJIILL = true;
        } else {
            zLJIILL = c1855070yGU.LIZJ().LJIILL(null, false);
        }
        boolean zLJJIJIIJI = c1855070yGU.LIZJ().LJJIJIIJI();
        this.mobPrivateCanShow = z;
        this.mobGroupCanShow = zLJIILL;
        this.mobWalletCanShow = zLJJIJIIJI;
        if (!z && !zLJIILL && !zLJJIJIIJI) {
            return false;
        }
        return true;
    }

    public final void click() {
        Integer numValueOf;
        mobClick();
        this.uidStore.LJII(0L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "red_packet");
        C1847510y4I state = getState();
        if (state != null && (numValueOf = Integer.valueOf(state.b)) != null && numValueOf.intValue() == 1) {
            C1855070yGU.LIZIZ.router().LIZIZ(3, linkedHashMap);
        } else {
            C1855070yGU.LIZIZ.router().LIZIZ(2, linkedHashMap);
        }
    }

    public final void mobClick() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("activity_type", "incentive_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobPrivateCanShow), "private_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobGroupCanShow), "group_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobWalletCanShow), "exit_chat");
        if (this.isLottieAnimShowing) {
            c1849320y7D.LJJIFFI("dynamic_status", "actived");
        }
        C1866710yZG.LJFF("incentive_chat_red_packet_click", c1849320y7D.builder());
    }

    public final void mobShow() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("activity_type", "incentive_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobPrivateCanShow), "private_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobGroupCanShow), "group_chat");
        c1849320y7D.LJIL(ObjectExtKt.toInt(this.mobWalletCanShow), "exit_chat");
        if (this.isLottieAnimShowing) {
            c1849320y7D.LJJIFFI("dynamic_status", "actived");
        }
        C1866710yZG.LJFF("incentive_chat_red_packet_show", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        c1855070yGU.LJI().LJJIII().observe(getOwner(), new AObjectS173S0100000_36(this, 52));
        c1855070yGU.LJI().LJ().observe(getOwner(), new AObjectS173S0100000_36(this, 53));
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03HE(new ALambdaS920S0100000_36(this, 323)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        Intent intent;
        String stringExtra;
        Long lValueOf;
        String stringExtra2;
        super.onResume();
        try {
            Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
            if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("task_enter_from")) == null || !ArraysKt___ArraysKt.contains((String[]) IMIncentiveChatEnterWhiteList.LIZIZ.getValue(), stringExtra)) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intent intent2 = activity.getIntent();
            if (intent2 != null && (stringExtra2 = intent2.getStringExtra("enter_from")) != null) {
                stringExtra = stringExtra2;
            }
            linkedHashMap.put("enter_from", stringExtra);
            Intent intent3 = activity.getIntent();
            if (intent3 != null) {
                lValueOf = Long.valueOf(intent3.getLongExtra("reward_num", 0L));
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("reward_num", String.valueOf(lValueOf));
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task_enter_from, ");
            sb.append(linkedHashMap);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C1855070yGU.LIZIZ.router().LIZIZ(2, linkedHashMap);
            Intent intent4 = activity.getIntent();
            if (intent4 != null) {
                intent4.removeExtra("task_enter_from");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.tit.inc.inc23", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ea A[PHI: r9
      0x00ea: PHI (r9v1 java.util.List) = (r9v0 java.util.List), (r9v2 java.util.List) binds: [B:14:0x0091, B:16:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean iconLottieAnimCanShow() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic.iconLottieAnimCanShow():boolean");
    }

    public final void setLottieAnimShowing(boolean z) {
        this.isLottieAnimShowing = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveMessageTabTopLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.uidStore = C1855070yGU.LIZIZ.storage();
    }
}
