package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C15JX;
import X.C15JY;
import X.C15JZ;
import X.C1882040yxz;
import X.C403960Flv;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.notification.IMPushSettingRepo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerNotification;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerSettingStyle2;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class TabPushBannerLogicV3 extends PriorityLogic<C15JX> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public Integer cacheImPushSetting;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final MessageTabPushBannerHandler handler;
    public boolean hiddenFalse;
    public boolean isResume;
    public final List<C15JY> mustSteps;
    public final List<C15JY> prioritySteps;

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final LifecycleOwner getLifeCycleOwner() {
        return (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refresh("onResume");
        this.isResume = true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TabPushBannerLogicV3.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        C15JX c15jx = (C15JX) getState();
        if (c15jx != null && c15jx.a) {
            setState(AFLambdaS401S0000000_42.get$arr$(68));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        C15JX c15jx = (C15JX) getState();
        if (c15jx != null && !c15jx.a) {
            setState(AFLambdaS401S0000000_42.get$arr$(69));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.PriorityLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public boolean requestToShow() {
        if (this.hiddenFalse) {
            Iterator it = ((ArrayList) this.handler.LIZJ).iterator();
            while (it.hasNext()) {
                ((C15JY) it.next()).show();
            }
            this.hiddenFalse = false;
        }
        return super.requestToShow();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        this.isResume = false;
        this.hiddenFalse = true;
        this.cacheImPushSetting = null;
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe(getLifeCycleOwner(), new C1882040yxz(new ALambdaS926S0100000_42(this, 272)));
        }
        ((LiveData) IMPushSettingRepo.LIZJ.getValue()).observe(getLifeCycleOwner(), new C1882040yxz(new ALambdaS926S0100000_42(this, 273)));
    }

    public final void clickClose(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        IMLog.i("click close");
        MessageTabPushBannerHandler messageTabPushBannerHandler = this.handler;
        messageTabPushBannerHandler.getClass();
        Iterator it = ((ArrayList) messageTabPushBannerHandler.LIZJ).iterator();
        while (it.hasNext()) {
            ((C15JY) it.next()).LIZIZ(view);
        }
        requestToHide();
    }

    public final void clickOpen(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MessageTabPushBannerHandler messageTabPushBannerHandler = this.handler;
        messageTabPushBannerHandler.getClass();
        Iterator it = ((ArrayList) messageTabPushBannerHandler.LIZJ).iterator();
        while (it.hasNext()) {
            ((C15JY) it.next()).LIZ(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    public TabPushBannerLogicV3(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        ArrayList arrayList = new ArrayList();
        if (C403960Flv.LIZIZ) {
            arrayList.add(new MessageTabPushBannerNotification() { // from class: X.15JW
                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerNotification
                public final void LIZLLL() {
                    if (C403960Flv.LJFF) {
                        PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("receive_push_range", 3)));
                        super.LIZLLL();
                    } else {
                        super.LIZLLL();
                    }
                }
            });
        } else {
            arrayList.add(new MessageTabPushBannerNotification());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C403960Flv.LIZJ) {
                arrayList.add(new MessageTabPushBannerSettingStyle2());
            } else {
                arrayList.add(new C15JZ());
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.prioritySteps = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C15JY() { // from class: X.0vao
            @Override // X.C15JY
            public final void show() {
            }

            @Override // X.C15JY
            public final boolean shouldShow() {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getSecurityCompliance().isTeenModeON()) {
                    IMLog2.LIZJ(IMModuleTag.INNER_PUSH, "shouldShow: teen mode not pass");
                    return false;
                }
                if (!platformAbility.getAccount().isLogin()) {
                    IMLog2.LIZJ(IMModuleTag.INNER_PUSH, "shouldShow: not login not pass");
                    return false;
                }
                return true;
            }

            @Override // X.C15JY
            public final void LIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.C15JY
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        });
        arrayList2.add(new C15JY() { // from class: X.0vaa
            public boolean LIZ;

            @Override // X.C15JY
            public final void LIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.C15JY
            public final void show() {
            }

            @Override // X.C15JY
            public final boolean shouldShow() {
                long jLongValue;
                Integer numLIZ;
                Long lLIZIZ;
                Long lLIZIZ2;
                if (this.LIZ) {
                    return false;
                }
                C400120Ffj c400120FfjLIZ = IMPushSettingRepo.LIZ();
                int i = C1865630yXW.LIZLLL;
                long jLongValue2 = 0;
                if (c400120FfjLIZ != null && (lLIZIZ2 = c400120FfjLIZ.LIZIZ()) != null) {
                    jLongValue = lLIZIZ2.longValue();
                } else {
                    jLongValue = 0;
                }
                if (LIZJ(i, jLongValue)) {
                    return true;
                }
                int i2 = C1865630yXW.LIZJ;
                if (c400120FfjLIZ != null && (lLIZIZ = c400120FfjLIZ.LIZIZ()) != null) {
                    jLongValue2 = lLIZIZ.longValue();
                }
                if (LIZJ(i2, jLongValue2) && (c400120FfjLIZ == null || (numLIZ = c400120FfjLIZ.LIZ()) == null || numLIZ.intValue() < 3)) {
                    return true;
                }
                this.LIZ = true;
                return false;
            }

            @Override // X.C15JY
            public final void LIZIZ(View view) {
                int iIntValue;
                Integer numLIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                C400120Ffj c400120FfjLIZ = IMPushSettingRepo.LIZ();
                int i = 0;
                if (c400120FfjLIZ != null && (numLIZ = c400120FfjLIZ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                    if (iIntValue < 3) {
                    }
                    IMPushSettingRepo.LIZJ(Integer.valueOf(i + 1), Long.valueOf(System.currentTimeMillis()));
                    this.LIZ = true;
                }
                iIntValue = 0;
                i = iIntValue;
                IMPushSettingRepo.LIZJ(Integer.valueOf(i + 1), Long.valueOf(System.currentTimeMillis()));
                this.LIZ = true;
            }

            public static boolean LIZJ(int i, long j) {
                long jCurrentTimeMillis = System.currentTimeMillis() + 28800000;
                TimeUnit timeUnit = TimeUnit.DAYS;
                if ((jCurrentTimeMillis / timeUnit.toMillis(1L)) - ((j + 28800000) / timeUnit.toMillis(1L)) > i) {
                    return true;
                }
                return false;
            }
        });
        this.mustSteps = arrayList2;
        this.handler = new MessageTabPushBannerHandler(arrayList2, arrayList);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.hiddenFalse = true;
    }

    public final void refresh(String str) {
        boolean z;
        MessageTabPushBannerHandler messageTabPushBannerHandler = this.handler;
        ((ArrayList) messageTabPushBannerHandler.LIZJ).clear();
        Iterator<T> it = messageTabPushBannerHandler.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!((C15JY) it.next()).shouldShow()) {
                    break;
                }
            } else {
                for (C15JY c15jy : messageTabPushBannerHandler.LIZIZ) {
                    if (c15jy.shouldShow()) {
                        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("push guide should show, cur step:");
                        sb.append(messageTabPushBannerHandler.LIZIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        ((ArrayList) messageTabPushBannerHandler.LIZJ).addAll(messageTabPushBannerHandler.LIZ);
                        ((ArrayList) messageTabPushBannerHandler.LIZJ).add(c15jy);
                        z = true;
                        break;
                    }
                }
            }
        }
        z = false;
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("message top bar refresh from ");
            sb2.append(str);
            sb2.append(" show");
            IMLog.i(StringBuilderCache.release(sb2));
            requestToShow();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("message top bar refresh from ");
        sb3.append(str);
        sb3.append(" hide");
        IMLog.i(StringBuilderCache.release(sb3));
        requestToHide();
    }
}
